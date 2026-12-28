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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cz implements dt6, an0, xh9 {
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
            tg4.g(e, true);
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
                tg4.g(e2, true);
            }
        }
    }

    @Override // an0
    public final int D0() {
        return this.b ? 620756991 : 385875968;
    }

    @Override // an0
    public final int M1() {
        return ((sr1) this.c).M1();
    }

    @Override // an0
    public final int O0() {
        int O0 = ((sr1) this.c).O0();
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

    @Override // xh9
    public final void accept(Object obj, Object obj2) {
        te6 te6Var;
        boolean z;
        vpg vpgVar = (vpg) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            te6Var = ((ve6) this.c).b;
            z = this.b;
            ((ve6) this.c).b = null;
        }
        if (te6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            kl2.T5(vpgVar, te6Var, z, taskCompletionSource);
        }
    }

    @Override // dt6
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final dz b(qq qqVar) {
        MediaCodec mediaCodec;
        gt6 fzVar;
        int i;
        dz dzVar;
        String str = ((it6) qqVar.a).a;
        dz dzVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (!this.b || Build.VERSION.SDK_INT < 36) {
                    fzVar = new fz(mediaCodec, (HandlerThread) ((bz) this.d).get());
                    i = 0;
                } else {
                    fzVar = new ph8((Object) mediaCodec, (byte) 24);
                    i = 4;
                }
                dzVar = new dz(mediaCodec, (HandlerThread) ((bz) this.c).get(), fzVar, (dp6) qqVar.f);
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
            if (surface == null && ((it6) qqVar.a).h && Build.VERSION.SDK_INT >= 35) {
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
        mo4 mo4Var = (mo4) this.c;
        float f5 = ((sn) this.d).c;
        if (f5 <= 0.0f || f2 <= f) {
            return;
        }
        TextPaint textPaint = mo4Var.a;
        TextPaint textPaint2 = mo4Var.a;
        if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
            mo4Var.w(f4);
        }
        mo4Var.u(i);
        float c = mo4Var.c();
        if (c > 0.0f) {
            float min = Math.min(1.0f, (f2 - f) / c);
            int ceil = (int) Math.ceil(f4);
            if (ki6.a0) {
                f = f2 - (c * min);
            }
            canvas.save();
            canvas.translate(f, f3);
            canvas.scale(min, min);
            mo4Var.setBounds(0, -ceil, nm.M(4000.0f), ceil);
            mo4Var.C = (int) (i2 * f5);
            Shader shader2 = textPaint2.getShader();
            if (shader != null) {
                textPaint2.setShader(shader);
            }
            mo4Var.draw(canvas);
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
        a2a a2aVar = (a2a) this.c;
        fa6 m = a2aVar.m();
        if (m.b != u96.b) {
            vce.b("Restarter must be created only during owner's initialization stage");
            return;
        }
        m.a(new he9(a2aVar, (byte) 0));
        final aq aqVar = (aq) this.d;
        if (aqVar.c) {
            vce.b("SavedStateRegistry was already attached.");
            return;
        }
        m.a(new aa6() { // from class: x1a
            @Override // aa6
            public final void b(da6 da6Var, t96 t96Var) {
                t96 t96Var2 = t96.ON_START;
                aq aqVar2 = aq.this;
                if (t96Var == t96Var2) {
                    aqVar2.e = true;
                } else if (t96Var == t96.ON_STOP) {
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
        fa6 m = ((a2a) this.c).m();
        if (m.b.compareTo(u96.d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + m.b).toString());
        }
        aq aqVar = (aq) this.d;
        if (!aqVar.c) {
            vce.b("You must call performAttach() before calling performRestore(Bundle).");
        } else if (aqVar.d) {
            vce.b("SavedStateRegistry was already restored.");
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
        r0a r0aVar = (r0a) aqVar.f;
        p0a p0aVar = new p0a(r0aVar);
        r0aVar.c.put(p0aVar, Boolean.FALSE);
        while (p0aVar.hasNext()) {
            Map.Entry entry = (Map.Entry) p0aVar.next();
            bundle2.putBundle((String) entry.getKey(), ((z1a) entry.getValue()).c());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public final void i(CharSequence charSequence, boolean z) {
        mo4 mo4Var = (mo4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        if (!isEmpty) {
            mo4Var.t(charSequence, z && this.b && !ki6.a0, true);
        }
        if (this.b != z2) {
            this.b = z2;
            if (!z) {
                ((sn) this.d).g(z2, true);
            }
        }
        mo4Var.invalidateSelf();
    }

    public final synchronized ve6 j() {
        return (ve6) this.c;
    }

    public final byte[] k() {
        xag xagVar;
        mz7 mz7Var;
        zmg zmgVar;
        mz7 mz7Var2;
        vkg vkgVar;
        mz7 mz7Var3;
        switch (this.a) {
            case 13:
                q7i q7iVar = q7i.h;
                ewf ewfVar = (ewf) this.c;
                ((quh) this.d).h = false;
                quh quhVar = (quh) this.d;
                quhVar.f = Boolean.FALSE;
                ewfVar.b = new cvh(quhVar);
                try {
                    k1i.l();
                    ikh ikhVar = new ikh(ewfVar);
                    ebg ebgVar = new ebg((byte) 0);
                    q7iVar.v1(ebgVar);
                    HashMap hashMap = new HashMap(ebgVar.b);
                    HashMap hashMap2 = new HashMap(ebgVar.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        xagVar = new xag(byteArrayOutputStream, hashMap, hashMap2);
                        mz7Var = (mz7) hashMap.get(ikh.class);
                    } catch (IOException unused) {
                    }
                    if (mz7Var == null) {
                        throw new w64("No encoder for ".concat(String.valueOf(ikh.class)));
                    }
                    mz7Var.a(ikhVar, xagVar);
                    return byteArrayOutputStream.toByteArray();
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                g8h g8hVar = g8h.n;
                qq qqVar = (qq) this.c;
                ((quh) this.d).h = false;
                quh quhVar2 = (quh) this.d;
                quhVar2.f = Boolean.FALSE;
                qqVar.a = new f3i(quhVar2);
                try {
                    q7i.H1();
                    qvh qvhVar = new qvh(qqVar);
                    ebg ebgVar2 = new ebg((byte) 2);
                    g8hVar.g(ebgVar2);
                    HashMap hashMap3 = new HashMap(ebgVar2.b);
                    HashMap hashMap4 = new HashMap(ebgVar2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        zmgVar = new zmg(byteArrayOutputStream2, hashMap3, hashMap4);
                        mz7Var2 = (mz7) hashMap3.get(qvh.class);
                    } catch (IOException unused2) {
                    }
                    if (mz7Var2 == null) {
                        throw new w64("No encoder for ".concat(String.valueOf(qvh.class)));
                    }
                    mz7Var2.a(qvhVar, zmgVar);
                    return byteArrayOutputStream2.toByteArray();
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                dm5 dm5Var = dm5.y;
                rse rseVar = (rse) this.c;
                ((quh) this.d).h = false;
                quh quhVar3 = (quh) this.d;
                quhVar3.f = Boolean.FALSE;
                rseVar.b = new bfi(quhVar3);
                try {
                    chi.A2();
                    t7i t7iVar = new t7i(rseVar);
                    ebg ebgVar3 = new ebg((byte) 1);
                    dm5Var.c(ebgVar3);
                    HashMap hashMap5 = new HashMap(ebgVar3.b);
                    HashMap hashMap6 = new HashMap(ebgVar3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        vkgVar = new vkg(byteArrayOutputStream3, hashMap5, hashMap6);
                        mz7Var3 = (mz7) hashMap5.get(t7i.class);
                    } catch (IOException unused3) {
                    }
                    if (mz7Var3 == null) {
                        throw new w64("No encoder for ".concat(String.valueOf(t7i.class)));
                    }
                    mz7Var3.a(t7iVar, vkgVar);
                    return byteArrayOutputStream3.toByteArray();
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    @Override // an0
    public final int l() {
        int l = ((sr1) this.c).l();
        boolean z = this.b;
        float f = ChatActivityEnterView.s9;
        return ro2.f(((s) this.d).O2.getAlpha(), ro2.p(l, Math.max(Color.alpha(l), z ? yv7.D3 : yv7.I3)), z ? -394624370 : -253104912);
    }

    @Override // an0
    public final int l0() {
        int l0 = ((sr1) this.c).l0();
        return Color.alpha(l0) != 0 ? l0 : this.b ? 536870911 : 1308622847;
    }

    @Override // an0
    public final float u1() {
        return Math.max(1.0f, nm.O(0.5f));
    }

    @Override // an0
    public final int v1() {
        return 0;
    }

    public cz(hf4 hf4Var, ve6 ve6Var) {
        this.a = (byte) 12;
        this.d = hf4Var;
        this.b = true;
        this.c = ve6Var;
    }

    public /* synthetic */ cz(ava avaVar, Object obj, byte b) {
        this.a = b;
        this.d = avaVar;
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
        this.d = new quh();
        this.c = qqVar;
        q7i.H1();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cz(rse rseVar, int i) {
        this.a = (byte) 16;
        this.d = new quh();
        this.c = rseVar;
        chi.A2();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cz(ewf ewfVar, int i) {
        this.a = (byte) 13;
        this.d = new quh();
        this.c = ewfVar;
        k1i.l();
        this.b = i;
    }

    public /* synthetic */ cz() {
        this.a = (byte) 4;
    }

    public cz(a2a a2aVar) {
        this.a = (byte) 8;
        this.c = a2aVar;
        this.d = new aq();
    }

    public cz(View view, float f) {
        this.a = (byte) 2;
        mo4 mo4Var = new mo4(view, (byte) 0);
        this.c = mo4Var;
        mo4Var.w(f);
        h63 h63Var = h63.h;
        mo4Var.m(0.3f, 420L, 6.0f, h63Var);
        mo4Var.B = 0.2f;
        mo4Var.K = true;
        mo4Var.N = nm.M(4000.0f);
        mo4Var.L = true;
        sn snVar = new sn(view, 0L, 220L, h63Var);
        this.d = snVar;
        snVar.f(true, 0.0f);
    }

    public cz(js2 js2Var, cs2 cs2Var) {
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

    public cz(nkf nkfVar) {
        this.a = (byte) 10;
        this.d = nkfVar;
        this.c = new int[2];
    }
}
