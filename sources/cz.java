// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.graphics.Shader;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Trace;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.Deflater;
import org.telegram.messenger.a;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class cz implements ku6, an0, pj9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;
    public Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public cz(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 9;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (((File) this.d) != null) {
            try {
                byte[] array = byteBuffer.array();
                FileOutputStream fileOutputStream = new FileOutputStream((File) this.d);
                Deflater deflater = new Deflater(1, true);
                deflater.setInput(array, byteBuffer.arrayOffset(), byteBuffer.remaining());
                deflater.finish();
                byte[] bArr = new byte[1024];
                while (!deflater.finished()) {
                    fileOutputStream.write(bArr, 0, deflater.deflate(bArr));
                }
                deflater.end();
                fileOutputStream.close();
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
        }
    }

    @Override // an0
    public final int D0() {
        return this.b ? 620756991 : 385875968;
    }

    @Override // an0
    public final int N1() {
        return ((ur1) this.c).N1();
    }

    @Override // an0
    public final int O0() {
        int O0 = ((ur1) this.c).O0();
        return Color.alpha(O0) != 0 ? O0 : this.b ? 318767103 : 788529151;
    }

    @Override // an0
    public final float Q0() {
        return -1.0f;
    }

    @Override // an0
    public final float R0() {
        return -1.0f;
    }

    public final void a(int i) {
        boolean z = this.b;
        if (i == z) {
            return;
        }
        StringBuilder sb = new StringBuilder("Wrong data accessor type detected. ");
        sb.append(z ? !z ? "Unknown" : "ArrayBuffer" : "String");
        sb.append(" expected, but got ");
        sb.append(i != 0 ? i != 1 ? "Unknown" : "ArrayBuffer" : "String");
        throw new IllegalStateException(sb.toString());
    }

    @Override // pj9
    public final void accept(Object obj, Object obj2) {
        xe6 xe6Var;
        boolean z;
        qtg qtgVar = (qtg) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            xe6Var = ((ze6) this.c).b;
            z = this.b;
            ((ze6) this.c).b = null;
        }
        if (xe6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            ll2.T5(qtgVar, xe6Var, z, taskCompletionSource);
        }
    }

    @Override // ku6
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final dz b(qq qqVar) {
        MediaCodec mediaCodec;
        nu6 fzVar;
        int i;
        dz dzVar;
        String str = ((pu6) qqVar.a).a;
        dz dzVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (!this.b || Build.VERSION.SDK_INT < 36) {
                    fzVar = new fz(mediaCodec, (HandlerThread) ((bz) this.d).get());
                    i = 0;
                } else {
                    fzVar = new hj8((Object) mediaCodec, (byte) 24);
                    i = 4;
                }
                dzVar = new dz(mediaCodec, (HandlerThread) ((bz) this.c).get(), fzVar, (yp6) qqVar.f);
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodec = null;
        }
        try {
            Trace.endSection();
            Surface surface = (Surface) qqVar.d;
            if (surface == null && ((pu6) qqVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            dzVar.b((MediaFormat) qqVar.b, surface, (MediaCrypto) qqVar.e, i);
            return dzVar;
        } catch (Exception e3) {
            e = e3;
            dzVar2 = dzVar;
            if (dzVar2 != null) {
                dzVar2.release();
            } else if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        no4 no4Var = (no4) this.c;
        float f5 = ((sn) this.d).c;
        if (f5 <= 0.0f || f2 <= f) {
            return;
        }
        TextPaint textPaint = no4Var.a;
        TextPaint textPaint2 = no4Var.a;
        if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
            no4Var.w(f4);
        }
        no4Var.u(i);
        float c = no4Var.c();
        if (c > 0.0f) {
            float min = Math.min(1.0f, (f2 - f) / c);
            int ceil = (int) Math.ceil(f4);
            if (fj6.a0) {
                f = f2 - (c * min);
            }
            canvas.save();
            canvas.translate(f, f3);
            canvas.scale(min, min);
            no4Var.setBounds(0, -ceil, nm.M(4000.0f), ceil);
            no4Var.C = (int) (i2 * f5);
            Shader shader2 = textPaint2.getShader();
            if (shader != null) {
                textPaint2.setShader(shader);
            }
            no4Var.draw(canvas);
            if (shader != null) {
                textPaint2.setShader(shader2);
            }
            canvas.restore();
        }
    }

    public final void e() {
        switch (this.a) {
            case 6:
                this.b = false;
                break;
            default:
                this.b = false;
                break;
        }
    }

    public final void f() {
        v3a v3aVar = (v3a) this.c;
        ja6 m = v3aVar.m();
        if (m.b != y96.b) {
            rfe.b("Restarter must be created only during owner's initialization stage");
            return;
        }
        m.a(new zf9(v3aVar, (byte) 0));
        final aq aqVar = (aq) this.d;
        if (aqVar.c) {
            rfe.b("SavedStateRegistry was already attached.");
            return;
        }
        m.a(new ea6() { // from class: s3a
            @Override // ea6
            public final void b(ha6 ha6Var, x96 x96Var) {
                x96 x96Var2 = x96.ON_START;
                aq aqVar2 = aq.this;
                if (x96Var == x96Var2) {
                    aqVar2.e = true;
                } else if (x96Var == x96.ON_STOP) {
                    aqVar2.e = false;
                }
            }
        });
        aqVar.c = true;
        this.b = true;
    }

    public final void g(Bundle bundle) {
        if (!this.b) {
            f();
        }
        ja6 m = ((v3a) this.c).m();
        if (m.b.compareTo(y96.d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + m.b).toString());
        }
        aq aqVar = (aq) this.d;
        if (!aqVar.c) {
            rfe.b("You must call performAttach() before calling performRestore(Bundle).");
        } else if (aqVar.d) {
            rfe.b("SavedStateRegistry was already restored.");
        } else {
            aqVar.a = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
            aqVar.d = true;
        }
    }

    public final void h(Bundle bundle) {
        aq aqVar = (aq) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) aqVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        k2a k2aVar = (k2a) aqVar.f;
        i2a i2aVar = new i2a(k2aVar);
        k2aVar.c.put(i2aVar, Boolean.FALSE);
        while (i2aVar.hasNext()) {
            Map.Entry entry = (Map.Entry) i2aVar.next();
            bundle2.putBundle((String) entry.getKey(), ((u3a) entry.getValue()).c());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public final void i(CharSequence charSequence, boolean z) {
        no4 no4Var = (no4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        if (!isEmpty) {
            no4Var.t(charSequence, z && this.b && !fj6.a0, true);
        }
        if (this.b != z2) {
            this.b = z2;
            if (!z) {
                ((sn) this.d).g(z2, true);
            }
        }
        no4Var.invalidateSelf();
    }

    public final synchronized ze6 j() {
        return (ze6) this.c;
    }

    public final byte[] k() {
        reg regVar;
        s08 s08Var;
        tqg tqgVar;
        s08 s08Var2;
        pog pogVar;
        s08 s08Var3;
        switch (this.a) {
            case 13:
                jbi jbiVar = jbi.h;
                zzf zzfVar = (zzf) this.c;
                ((odf) this.d).i = false;
                odf odfVar = (odf) this.d;
                odfVar.g = Boolean.FALSE;
                zzfVar.b = new vyh(odfVar);
                try {
                    d5i.l();
                    coh cohVar = new coh(zzfVar);
                    yeg yegVar = new yeg((byte) 0);
                    jbiVar.w1(yegVar);
                    HashMap hashMap = new HashMap(yegVar.b);
                    HashMap hashMap2 = new HashMap(yegVar.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        regVar = new reg(byteArrayOutputStream, hashMap, hashMap2);
                        s08Var = (s08) hashMap.get(coh.class);
                    } catch (IOException unused) {
                    }
                    if (s08Var == null) {
                        throw new x64("No encoder for ".concat(String.valueOf(coh.class)));
                    }
                    s08Var.a(cohVar, regVar);
                    return byteArrayOutputStream.toByteArray();
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                ach achVar = ach.n;
                qq qqVar = (qq) this.c;
                ((odf) this.d).i = false;
                odf odfVar2 = (odf) this.d;
                odfVar2.g = Boolean.FALSE;
                qqVar.a = new y6i(odfVar2);
                try {
                    jbi.I1();
                    jzh jzhVar = new jzh(qqVar);
                    yeg yegVar2 = new yeg((byte) 2);
                    achVar.g(yegVar2);
                    HashMap hashMap3 = new HashMap(yegVar2.b);
                    HashMap hashMap4 = new HashMap(yegVar2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        tqgVar = new tqg(byteArrayOutputStream2, hashMap3, hashMap4);
                        s08Var2 = (s08) hashMap3.get(jzh.class);
                    } catch (IOException unused2) {
                    }
                    if (s08Var2 == null) {
                        throw new x64("No encoder for ".concat(String.valueOf(jzh.class)));
                    }
                    s08Var2.a(jzhVar, tqgVar);
                    return byteArrayOutputStream2.toByteArray();
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                fm5 fm5Var = fm5.y;
                sve sveVar = (sve) this.c;
                ((odf) this.d).i = false;
                odf odfVar3 = (odf) this.d;
                odfVar3.g = Boolean.FALSE;
                sveVar.b = new vii(odfVar3);
                try {
                    wki.A2();
                    mbi mbiVar = new mbi(sveVar);
                    yeg yegVar3 = new yeg((byte) 1);
                    fm5Var.c(yegVar3);
                    HashMap hashMap5 = new HashMap(yegVar3.b);
                    HashMap hashMap6 = new HashMap(yegVar3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        pogVar = new pog(byteArrayOutputStream3, hashMap5, hashMap6);
                        s08Var3 = (s08) hashMap5.get(mbi.class);
                    } catch (IOException unused3) {
                    }
                    if (s08Var3 == null) {
                        throw new x64("No encoder for ".concat(String.valueOf(mbi.class)));
                    }
                    s08Var3.a(mbiVar, pogVar);
                    return byteArrayOutputStream3.toByteArray();
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    @Override // an0
    public final int k0() {
        int k0 = ((ur1) this.c).k0();
        return Color.alpha(k0) != 0 ? k0 : this.b ? 536870911 : 1308622847;
    }

    @Override // an0
    public final int l() {
        int l = ((ur1) this.c).l();
        boolean z = this.b;
        float f = ChatActivityEnterView.s9;
        return so2.f(((s) this.d).P2.getAlpha(), so2.p(l, Math.max(Color.alpha(l), z ? ex7.D3 : ex7.I3)), z ? -394624370 : -253104912);
    }

    @Override // an0
    public final float u1() {
        return Math.max(1.0f, nm.O(0.5f));
    }

    @Override // an0
    public final int v1() {
        return 0;
    }

    public cz(if4 if4Var, ze6 ze6Var) {
        this.a = (byte) 12;
        this.d = if4Var;
        this.b = true;
        this.c = ze6Var;
    }

    public /* synthetic */ cz(vwa vwaVar, Object obj, byte b) {
        this.a = b;
        this.d = vwaVar;
        this.c = obj;
    }

    public /* synthetic */ cz(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cz(qq qqVar, int i) {
        this.a = (byte) 14;
        this.d = new odf();
        this.c = qqVar;
        jbi.I1();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cz(sve sveVar, int i) {
        this.a = (byte) 16;
        this.d = new odf();
        this.c = sveVar;
        wki.A2();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cz(zzf zzfVar, int i) {
        this.a = (byte) 13;
        this.d = new odf();
        this.c = zzfVar;
        d5i.l();
        this.b = i;
    }

    public /* synthetic */ cz() {
        this.a = (byte) 4;
    }

    public cz(v3a v3aVar) {
        this.a = (byte) 8;
        this.c = v3aVar;
        this.d = new aq();
    }

    public cz(View view, float f) {
        this.a = (byte) 2;
        no4 no4Var = new no4(view, (byte) 0);
        this.c = no4Var;
        no4Var.w(f);
        i63 i63Var = i63.h;
        no4Var.m(0.3f, 420L, 6.0f, i63Var);
        no4Var.B = 0.2f;
        no4Var.K = true;
        no4Var.N = nm.M(4000.0f);
        no4Var.L = true;
        sn snVar = new sn(view, 0L, 220L, i63Var);
        this.d = snVar;
        snVar.f(true, 0.0f);
    }

    public cz(ks2 ks2Var, ds2 ds2Var) {
        this.a = (byte) 3;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public cz(String str) {
        this.a = (byte) 11;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public cz(bz bzVar, bz bzVar2) {
        this.a = (byte) 0;
        this.c = bzVar;
        this.d = bzVar2;
        this.b = true;
    }

    public cz(byte[] bArr) {
        this.a = (byte) 11;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public cz(bw1 bw1Var, fo0 fo0Var) {
        this.a = (byte) 1;
        this.c = bw1Var;
        this.d = fo0Var;
    }

    public cz(iof iofVar) {
        this.a = (byte) 10;
        this.d = iofVar;
        this.c = new int[2];
    }
}
