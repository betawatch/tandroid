// default package

import android.graphics.Canvas;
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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ey implements iq6, cf9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;
    public Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public ey(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 9;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            ve4.g(e, true);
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
                ve4.g(e2, true);
            }
        }
    }

    @Override // cf9
    public final void accept(Object obj, Object obj2) {
        xb6 xb6Var;
        boolean z;
        azd azdVar = (azd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            xb6Var = ((zb6) this.c).b;
            z = this.b;
            ((zb6) this.c).b = null;
        }
        if (xb6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            lpf.U3(azdVar, xb6Var, z, taskCompletionSource);
        }
    }

    public final void b(int i) {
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

    @Override // iq6
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final fy a(rp rpVar) {
        MediaCodec mediaCodec;
        lq6 hyVar;
        int i;
        fy fyVar;
        String str = ((nq6) rpVar.a).a;
        fy fyVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (!this.b || Build.VERSION.SDK_INT < 36) {
                    hyVar = new hy(mediaCodec, (HandlerThread) ((dy) this.d).get());
                    i = 0;
                } else {
                    hyVar = new yc9((Object) mediaCodec, (byte) 14);
                    i = 4;
                }
                fyVar = new fy(mediaCodec, (HandlerThread) ((dy) this.c).get(), hyVar, (hm6) rpVar.f);
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodec = null;
        }
        try {
            Trace.endSection();
            Surface surface = (Surface) rpVar.d;
            if (surface == null && ((nq6) rpVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            fyVar.p((MediaFormat) rpVar.b, surface, (MediaCrypto) rpVar.e, i);
            return fyVar;
        } catch (Exception e3) {
            e = e3;
            fyVar2 = fyVar;
            if (fyVar2 != null) {
                fyVar2.release();
            } else if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        nm4 nm4Var = (nm4) this.c;
        float f5 = ((um) this.d).c;
        if (f5 <= 0.0f || f2 <= f) {
            return;
        }
        TextPaint textPaint = nm4Var.a;
        TextPaint textPaint2 = nm4Var.a;
        if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
            nm4Var.w(f4);
        }
        nm4Var.u(i);
        float c = nm4Var.c();
        if (c > 0.0f) {
            float min = Math.min(1.0f, (f2 - f) / c);
            int ceil = (int) Math.ceil(f4);
            if (qf6.a0) {
                f = f2 - (c * min);
            }
            canvas.save();
            canvas.translate(f, f3);
            canvas.scale(min, min);
            nm4Var.setBounds(0, -ceil, pl.M(4000.0f), ceil);
            nm4Var.C = (int) (i2 * f5);
            Shader shader2 = textPaint2.getShader();
            if (shader != null) {
                textPaint2.setShader(shader);
            }
            nm4Var.draw(canvas);
            if (shader != null) {
                textPaint2.setShader(shader2);
            }
            canvas.restore();
        }
    }

    public final float e() {
        return ((otc) this.d).d.getTextSize();
    }

    public final void f() {
        switch (this.a) {
            case 6:
                this.b = false;
                break;
            default:
                this.b = false;
                break;
        }
    }

    public final void g() {
        fz9 fz9Var = (fz9) this.c;
        i76 m = fz9Var.m();
        if (m.b != x66.b) {
            knb.g("Restarter must be created only during owner's initialization stage");
            return;
        }
        m.a(new ib9(fz9Var, (byte) 0));
        final bp bpVar = (bp) this.d;
        if (bpVar.c) {
            knb.g("SavedStateRegistry was already attached.");
            return;
        }
        m.a(new d76() { // from class: cz9
            @Override // d76
            public final void b(g76 g76Var, w66 w66Var) {
                w66 w66Var2 = w66.ON_START;
                bp bpVar2 = bp.this;
                if (w66Var == w66Var2) {
                    bpVar2.e = true;
                } else if (w66Var == w66.ON_STOP) {
                    bpVar2.e = false;
                }
            }
        });
        bpVar.c = true;
        this.b = true;
    }

    public final void h(Bundle bundle) {
        if (!this.b) {
            g();
        }
        i76 m = ((fz9) this.c).m();
        if (m.b.compareTo(x66.d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + m.b).toString());
        }
        bp bpVar = (bp) this.d;
        if (!bpVar.c) {
            knb.g("You must call performAttach() before calling performRestore(Bundle).");
        } else if (bpVar.d) {
            knb.g("SavedStateRegistry was already restored.");
        } else {
            bpVar.a = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
            bpVar.d = true;
        }
    }

    public final void i(Bundle bundle) {
        bp bpVar = (bp) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) bpVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        yx9 yx9Var = (yx9) bpVar.f;
        wx9 wx9Var = new wx9(yx9Var);
        yx9Var.c.put(wx9Var, Boolean.FALSE);
        while (wx9Var.hasNext()) {
            Map.Entry entry = (Map.Entry) wx9Var.next();
            bundle2.putBundle((String) entry.getKey(), ((ez9) entry.getValue()).c());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public final void j(CharSequence charSequence, boolean z) {
        nm4 nm4Var = (nm4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        if (!isEmpty) {
            nm4Var.t(charSequence, z && this.b && !qf6.a0, true);
        }
        if (this.b != z2) {
            this.b = z2;
            if (!z) {
                ((um) this.d).f(z2, true);
            }
        }
        nm4Var.invalidateSelf();
    }

    public final synchronized zb6 k() {
        return (zb6) this.c;
    }

    public final byte[] l() {
        yjd yjdVar;
        xv7 xv7Var;
        cwd cwdVar;
        xv7 xv7Var2;
        ytd ytdVar;
        xv7 xv7Var3;
        switch (this.a) {
            case 13:
                qaf qafVar = qaf.h;
                hea heaVar = (hea) this.c;
                ((w3f) this.d).h = false;
                w3f w3fVar = (w3f) this.d;
                w3fVar.f = Boolean.FALSE;
                heaVar.a = new i4f(w3fVar);
                try {
                    qaf.n();
                    ote oteVar = new ote(heaVar);
                    gkd gkdVar = new gkd((byte) 0);
                    qafVar.a(gkdVar);
                    HashMap hashMap = new HashMap(gkdVar.b);
                    HashMap hashMap2 = new HashMap(gkdVar.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        yjdVar = new yjd(byteArrayOutputStream, hashMap, hashMap2);
                        xv7Var = (xv7) hashMap.get(ote.class);
                    } catch (IOException unused) {
                    }
                    if (xv7Var == null) {
                        throw new s54("No encoder for ".concat(String.valueOf(ote.class)));
                    }
                    xv7Var.a(oteVar, yjdVar);
                    return byteArrayOutputStream.toByteArray();
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                lj5 lj5Var = lj5.r;
                rp rpVar = (rp) this.c;
                ((w3f) this.d).h = false;
                w3f w3fVar2 = (w3f) this.d;
                w3fVar2.f = Boolean.FALSE;
                rpVar.a = new lcf(w3fVar2);
                try {
                    wgf.D0();
                    w4f w4fVar = new w4f(rpVar);
                    gkd gkdVar2 = new gkd((byte) 2);
                    lj5Var.i(gkdVar2);
                    HashMap hashMap3 = new HashMap(gkdVar2.b);
                    HashMap hashMap4 = new HashMap(gkdVar2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        cwdVar = new cwd(byteArrayOutputStream2, hashMap3, hashMap4);
                        xv7Var2 = (xv7) hashMap3.get(w4f.class);
                    } catch (IOException unused2) {
                    }
                    if (xv7Var2 == null) {
                        throw new s54("No encoder for ".concat(String.valueOf(w4f.class)));
                    }
                    xv7Var2.a(w4fVar, cwdVar);
                    return byteArrayOutputStream2.toByteArray();
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                jqf jqfVar = jqf.E;
                ag4 ag4Var = (ag4) this.c;
                ((w3f) this.d).h = false;
                w3f w3fVar3 = (w3f) this.d;
                w3fVar3.f = Boolean.FALSE;
                ag4Var.a = new iof(w3fVar3);
                try {
                    jqf.T();
                    zgf zgfVar = new zgf(ag4Var);
                    gkd gkdVar3 = new gkd((byte) 1);
                    jqfVar.A(gkdVar3);
                    HashMap hashMap5 = new HashMap(gkdVar3.b);
                    HashMap hashMap6 = new HashMap(gkdVar3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        ytdVar = new ytd(byteArrayOutputStream3, hashMap5, hashMap6);
                        xv7Var3 = (xv7) hashMap5.get(zgf.class);
                    } catch (IOException unused3) {
                    }
                    if (xv7Var3 == null) {
                        throw new s54("No encoder for ".concat(String.valueOf(zgf.class)));
                    }
                    xv7Var3.a(zgfVar, ytdVar);
                    return byteArrayOutputStream3.toByteArray();
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    public ey(jd4 jd4Var, zb6 zb6Var) {
        this.a = (byte) 12;
        this.d = jd4Var;
        this.b = true;
        this.c = zb6Var;
    }

    public /* synthetic */ ey(qsa qsaVar, Object obj, byte b) {
        this.a = b;
        this.d = qsaVar;
        this.c = obj;
    }

    public ey(String str, String str2, boolean z) {
        this.a = (byte) 15;
        this.d = str;
        this.c = str2;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ey(rp rpVar, int i) {
        this.a = (byte) 14;
        this.d = new w3f();
        this.c = rpVar;
        wgf.D0();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ey(ag4 ag4Var, int i) {
        this.a = (byte) 16;
        this.d = new w3f();
        this.c = ag4Var;
        jqf.T();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ey(hea heaVar, int i) {
        this.a = (byte) 13;
        this.d = new w3f();
        this.c = heaVar;
        qaf.n();
        this.b = i;
    }

    public /* synthetic */ ey() {
        this.a = (byte) 5;
    }

    public ey(fz9 fz9Var) {
        this.a = (byte) 8;
        this.c = fz9Var;
        this.d = new bp();
    }

    public ey(View view, float f) {
        this.a = (byte) 3;
        nm4 nm4Var = new nm4(view, (byte) 0);
        this.c = nm4Var;
        nm4Var.w(f);
        k63 k63Var = k63.h;
        nm4Var.m(0.3f, 420L, 6.0f, k63Var);
        nm4Var.B = 0.2f;
        nm4Var.K = true;
        nm4Var.N = pl.M(4000.0f);
        nm4Var.L = true;
        um umVar = new um(view, 0L, 220L, k63Var);
        this.d = umVar;
        umVar.e(true, 0.0f);
    }

    public ey(es2 es2Var, xr2 xr2Var) {
        this.a = (byte) 4;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public ey(qh0 qh0Var) {
        this.a = (byte) 2;
        qh0Var.getClass();
        this.c = qh0Var;
        this.d = new rw6();
    }

    public ey(String str) {
        this.a = (byte) 11;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public ey(dy dyVar, dy dyVar2) {
        this.a = (byte) 0;
        this.c = dyVar;
        this.d = dyVar2;
        this.b = true;
    }

    public ey(byte[] bArr) {
        this.a = (byte) 11;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public ey(ew1 ew1Var, dn0 dn0Var) {
        this.a = (byte) 1;
        this.c = ew1Var;
        this.d = dn0Var;
    }

    public ey(otc otcVar) {
        this.a = (byte) 10;
        this.d = otcVar;
        this.c = new int[2];
    }
}
