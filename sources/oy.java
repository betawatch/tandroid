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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class oy implements fu6, pk9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;
    public Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public oy(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 9;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            zf4.g(e, true);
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
                zf4.g(e2, true);
            }
        }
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

    @Override // pk9
    public final void accept(Object obj, Object obj2) {
        df6 df6Var;
        boolean z;
        v6e v6eVar = (v6e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            df6Var = ((ff6) this.c).b;
            z = this.b;
            ((ff6) this.c).b = null;
        }
        if (df6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            gxf.S3(v6eVar, df6Var, z, taskCompletionSource);
        }
    }

    @Override // fu6
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final py b(eq eqVar) {
        MediaCodec mediaCodec;
        iu6 ryVar;
        int i;
        py pyVar;
        String str = ((ku6) eqVar.a).a;
        py pyVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (!this.b || Build.VERSION.SDK_INT < 36) {
                    ryVar = new ry(mediaCodec, (HandlerThread) ((ny) this.d).get());
                    i = 0;
                } else {
                    ryVar = new hm8(mediaCodec, (byte) 24);
                    i = 4;
                }
                pyVar = new py(mediaCodec, (HandlerThread) ((ny) this.c).get(), ryVar, (qp6) eqVar.f);
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodec = null;
        }
        try {
            Trace.endSection();
            Surface surface = (Surface) eqVar.d;
            if (surface == null && ((ku6) eqVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            pyVar.b((MediaFormat) eqVar.b, surface, (MediaCrypto) eqVar.e, i);
            return pyVar;
        } catch (Exception e3) {
            e = e3;
            pyVar2 = pyVar;
            if (pyVar2 != null) {
                pyVar2.release();
            } else if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        pn4 pn4Var = (pn4) this.c;
        float f5 = ((gn) this.d).c;
        if (f5 <= 0.0f || f2 <= f) {
            return;
        }
        TextPaint textPaint = pn4Var.a;
        TextPaint textPaint2 = pn4Var.a;
        if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
            pn4Var.w(f4);
        }
        pn4Var.u(i);
        float c = pn4Var.c();
        if (c > 0.0f) {
            float min = Math.min(1.0f, (f2 - f) / c);
            int ceil = (int) Math.ceil(f4);
            if (wi6.a0) {
                f = f2 - (c * min);
            }
            canvas.save();
            canvas.translate(f, f3);
            canvas.scale(min, min);
            pn4Var.setBounds(0, -ceil, bm.M(4000.0f), ceil);
            pn4Var.C = (int) (i2 * f5);
            Shader shader2 = textPaint2.getShader();
            if (shader != null) {
                textPaint2.setShader(shader);
            }
            pn4Var.draw(canvas);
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
        p4a p4aVar = (p4a) this.c;
        oa6 m = p4aVar.m();
        if (m.b != da6.b) {
            cub.b("Restarter must be created only during owner's initialization stage");
            return;
        }
        m.a(new xg9(p4aVar, (byte) 0));
        final op opVar = (op) this.d;
        if (opVar.c) {
            cub.b("SavedStateRegistry was already attached.");
            return;
        }
        m.a(new ja6() { // from class: m4a
            @Override // ja6
            public final void b(ma6 ma6Var, ca6 ca6Var) {
                ca6 ca6Var2 = ca6.ON_START;
                op opVar2 = op.this;
                if (ca6Var == ca6Var2) {
                    opVar2.e = true;
                } else if (ca6Var == ca6.ON_STOP) {
                    opVar2.e = false;
                }
            }
        });
        opVar.c = true;
        this.b = true;
    }

    public final void g(Bundle bundle) {
        if (!this.b) {
            f();
        }
        oa6 m = ((p4a) this.c).m();
        if (m.b.compareTo(da6.d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + m.b).toString());
        }
        op opVar = (op) this.d;
        if (!opVar.c) {
            cub.b("You must call performAttach() before calling performRestore(Bundle).");
        } else if (opVar.d) {
            cub.b("SavedStateRegistry was already restored.");
        } else {
            opVar.a = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
            opVar.d = true;
        }
    }

    public final void h(Bundle bundle) {
        op opVar = (op) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) opVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        h3a h3aVar = (h3a) opVar.f;
        f3a f3aVar = new f3a(h3aVar);
        h3aVar.c.put(f3aVar, Boolean.FALSE);
        while (f3aVar.hasNext()) {
            Map.Entry entry = (Map.Entry) f3aVar.next();
            bundle2.putBundle((String) entry.getKey(), ((o4a) entry.getValue()).c());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public final void i(CharSequence charSequence, boolean z) {
        pn4 pn4Var = (pn4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        if (!isEmpty) {
            pn4Var.t(charSequence, z && this.b && !wi6.a0, true);
        }
        if (this.b != z2) {
            this.b = z2;
            if (!z) {
                ((gn) this.d).g(z2, true);
            }
        }
        pn4Var.invalidateSelf();
    }

    public final synchronized ff6 j() {
        return (ff6) this.c;
    }

    public final byte[] k() {
        trd trdVar;
        m08 m08Var;
        z3e z3eVar;
        m08 m08Var2;
        v1e v1eVar;
        m08 m08Var3;
        switch (this.a) {
            case 13:
                lif lifVar = lif.h;
                xcd xcdVar = (xcd) this.c;
                ((sbf) this.d).h = false;
                sbf sbfVar = (sbf) this.d;
                sbfVar.f = Boolean.FALSE;
                xcdVar.a = new ecf(sbfVar);
                try {
                    lif.m();
                    j1f j1fVar = new j1f(xcdVar);
                    bsd bsdVar = new bsd((byte) 0);
                    lifVar.a(bsdVar);
                    HashMap hashMap = new HashMap(bsdVar.b);
                    HashMap hashMap2 = new HashMap(bsdVar.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        trdVar = new trd(byteArrayOutputStream, hashMap, hashMap2);
                        m08Var = (m08) hashMap.get(j1f.class);
                    } catch (IOException unused) {
                    }
                    if (m08Var == null) {
                        throw new n64("No encoder for ".concat(String.valueOf(j1f.class)));
                    }
                    m08Var.a(j1fVar, trdVar);
                    return byteArrayOutputStream.toByteArray();
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                nm5 nm5Var = nm5.r;
                eq eqVar = (eq) this.c;
                ((sbf) this.d).h = false;
                sbf sbfVar2 = (sbf) this.d;
                sbfVar2.f = Boolean.FALSE;
                eqVar.a = new gkf(sbfVar2);
                try {
                    rof.C0();
                    scf scfVar = new scf(eqVar);
                    bsd bsdVar2 = new bsd((byte) 2);
                    nm5Var.d(bsdVar2);
                    HashMap hashMap3 = new HashMap(bsdVar2.b);
                    HashMap hashMap4 = new HashMap(bsdVar2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        z3eVar = new z3e(byteArrayOutputStream2, hashMap3, hashMap4);
                        m08Var2 = (m08) hashMap3.get(scf.class);
                    } catch (IOException unused2) {
                    }
                    if (m08Var2 == null) {
                        throw new n64("No encoder for ".concat(String.valueOf(scf.class)));
                    }
                    m08Var2.a(scfVar, z3eVar);
                    return byteArrayOutputStream2.toByteArray();
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                eyf eyfVar = eyf.E;
                qac qacVar = (qac) this.c;
                ((sbf) this.d).h = false;
                sbf sbfVar3 = (sbf) this.d;
                sbfVar3.f = Boolean.FALSE;
                qacVar.b = new dwf(sbfVar3);
                try {
                    eyf.V();
                    uof uofVar = new uof(qacVar);
                    bsd bsdVar3 = new bsd((byte) 1);
                    eyfVar.A(bsdVar3);
                    HashMap hashMap5 = new HashMap(bsdVar3.b);
                    HashMap hashMap6 = new HashMap(bsdVar3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        v1eVar = new v1e(byteArrayOutputStream3, hashMap5, hashMap6);
                        m08Var3 = (m08) hashMap5.get(uof.class);
                    } catch (IOException unused3) {
                    }
                    if (m08Var3 == null) {
                        throw new n64("No encoder for ".concat(String.valueOf(uof.class)));
                    }
                    m08Var3.a(uofVar, v1eVar);
                    return byteArrayOutputStream3.toByteArray();
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    public oy(ne4 ne4Var, ff6 ff6Var) {
        this.a = (byte) 12;
        this.d = ne4Var;
        this.b = true;
        this.c = ff6Var;
    }

    public /* synthetic */ oy(pya pyaVar, Object obj, byte b) {
        this.a = b;
        this.d = pyaVar;
        this.c = obj;
    }

    public oy(String str, String str2, boolean z) {
        this.a = (byte) 15;
        this.d = str;
        this.c = str2;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public oy(eq eqVar, int i) {
        this.a = (byte) 14;
        this.d = new sbf();
        this.c = eqVar;
        rof.C0();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public oy(qac qacVar, int i) {
        this.a = (byte) 16;
        this.d = new sbf();
        this.c = qacVar;
        eyf.V();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public oy(xcd xcdVar, int i) {
        this.a = (byte) 13;
        this.d = new sbf();
        this.c = xcdVar;
        lif.m();
        this.b = i;
    }

    public /* synthetic */ oy() {
        this.a = (byte) 5;
    }

    public oy(p4a p4aVar) {
        this.a = (byte) 8;
        this.c = p4aVar;
        this.d = new op();
    }

    public oy(View view, float f) {
        this.a = (byte) 3;
        pn4 pn4Var = new pn4(view, (byte) 0);
        this.c = pn4Var;
        pn4Var.w(f);
        a73 a73Var = a73.h;
        pn4Var.m(0.3f, 420L, 6.0f, a73Var);
        pn4Var.B = 0.2f;
        pn4Var.K = true;
        pn4Var.N = bm.M(4000.0f);
        pn4Var.L = true;
        gn gnVar = new gn(view, 0L, 220L, a73Var);
        this.d = gnVar;
        gnVar.f(true, 0.0f);
    }

    public oy(ws2 ws2Var, ps2 ps2Var) {
        this.a = (byte) 4;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public oy(bi0 bi0Var) {
        this.a = (byte) 2;
        bi0Var.getClass();
        this.c = bi0Var;
        this.d = new d07();
    }

    public oy(String str) {
        this.a = (byte) 11;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public oy(ny nyVar, ny nyVar2) {
        this.a = (byte) 0;
        this.c = nyVar;
        this.d = nyVar2;
        this.b = true;
    }

    public oy(byte[] bArr) {
        this.a = (byte) 11;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public oy(cw1 cw1Var, mn0 mn0Var) {
        this.a = (byte) 1;
        this.c = cw1Var;
        this.d = mn0Var;
    }

    public oy(h1d h1dVar) {
        this.a = (byte) 10;
        this.d = h1dVar;
        this.c = new int[2];
    }
}
