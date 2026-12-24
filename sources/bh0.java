// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.Serializable;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.TimeZone;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bh0 implements k2d {
    public int a;
    public boolean b;
    public final Object c;
    public final Serializable d;
    public final Object e;
    public Object f;

    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Serializable, p95[]] */
    public bh0(String str, String str2) {
        int glCreateProgram = GLES20.glCreateProgram();
        this.a = glCreateProgram;
        q2e.d();
        a(glCreateProgram, 35633, str);
        a(glCreateProgram, 35632, str2);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        q2e.e("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(glCreateProgram), iArr[0] == 1);
        GLES20.glUseProgram(glCreateProgram);
        this.e = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35721, iArr2, 0);
        this.c = new o95[iArr2[0]];
        for (int i = 0; i < iArr2[0]; i++) {
            int i2 = this.a;
            int[] iArr3 = new int[1];
            GLES20.glGetProgramiv(i2, 35722, iArr3, 0);
            int i3 = iArr3[0];
            byte[] bArr = new byte[i3];
            GLES20.glGetActiveAttrib(i2, i, i3, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    break;
                }
                if (bArr[i4] == 0) {
                    i3 = i4;
                    break;
                }
                i4++;
            }
            String str3 = new String(bArr, 0, i3);
            o95 o95Var = new o95(str3, GLES20.glGetAttribLocation(i2, str3));
            ((o95[]) this.c)[i] = o95Var;
            ((HashMap) this.e).put(str3, o95Var);
        }
        this.f = new HashMap();
        int[] iArr4 = new int[1];
        GLES20.glGetProgramiv(this.a, 35718, iArr4, 0);
        this.d = new p95[iArr4[0]];
        for (int i5 = 0; i5 < iArr4[0]; i5++) {
            int i6 = this.a;
            int[] iArr5 = new int[1];
            GLES20.glGetProgramiv(i6, 35719, iArr5, 0);
            int[] iArr6 = new int[1];
            int i7 = iArr5[0];
            byte[] bArr2 = new byte[i7];
            GLES20.glGetActiveUniform(i6, i5, i7, new int[1], 0, new int[1], 0, iArr6, 0, bArr2, 0);
            int i8 = 0;
            while (true) {
                if (i8 >= i7) {
                    break;
                }
                if (bArr2[i8] == 0) {
                    i7 = i8;
                    break;
                }
                i8++;
            }
            String str4 = new String(bArr2, 0, i7);
            p95 p95Var = new p95(str4, GLES20.glGetUniformLocation(i6, str4), iArr6[0]);
            ((p95[]) this.d)[i5] = p95Var;
            ((HashMap) this.f).put(str4, p95Var);
        }
        q2e.d();
    }

    public static void a(int i, int i2, String str) {
        int glCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        q2e.e(GLES20.glGetShaderInfoLog(glCreateShader) + ", source: \n" + str, iArr[0] == 1);
        GLES20.glAttachShader(i, glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        q2e.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        int i;
        for (o95 o95Var : (o95[]) this.c) {
            FloatBuffer floatBuffer = o95Var.b;
            alf.l(floatBuffer, "call setBuffer before bind");
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(o95Var.a, (int) o95Var.c, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(o95Var.a);
            q2e.d();
        }
        for (p95 p95Var : (p95[]) this.d) {
            boolean z = this.b;
            int[] iArr = p95Var.d;
            float[] fArr = p95Var.c;
            int i2 = p95Var.a;
            int i3 = p95Var.b;
            if (i3 == 5124) {
                GLES20.glUniform1iv(i2, 1, iArr, 0);
                q2e.d();
            } else if (i3 != 5126) {
                if (i3 != 35815 && i3 != 36198) {
                    switch (i3) {
                        case 35664:
                            GLES20.glUniform2fv(i2, 1, fArr, 0);
                            q2e.d();
                            continue;
                        case 35665:
                            GLES20.glUniform3fv(i2, 1, fArr, 0);
                            q2e.d();
                            continue;
                        case 35666:
                            GLES20.glUniform4fv(i2, 1, fArr, 0);
                            q2e.d();
                            continue;
                        case 35667:
                            GLES20.glUniform2iv(i2, 1, iArr, 0);
                            q2e.d();
                            continue;
                        case 35668:
                            GLES20.glUniform3iv(i2, 1, iArr, 0);
                            q2e.d();
                            continue;
                        case 35669:
                            GLES20.glUniform4iv(i2, 1, iArr, 0);
                            q2e.d();
                            continue;
                        default:
                            switch (i3) {
                                case 35675:
                                    GLES20.glUniformMatrix3fv(i2, 1, false, fArr, 0);
                                    q2e.d();
                                    continue;
                                case 35676:
                                    GLES20.glUniformMatrix4fv(i2, 1, false, fArr, 0);
                                    q2e.d();
                                    continue;
                                default:
                                    switch (i3) {
                                        case 35678:
                                        case 35679:
                                            break;
                                        default:
                                            w5c.h(dg9.m(i3, "Unexpected uniform type: "));
                                            return;
                                    }
                            }
                    }
                }
                if (p95Var.e == 0) {
                    w5c.h("No call to setSamplerTexId() before bind.");
                    return;
                }
                GLES20.glActiveTexture((p95Var.f ? 1 : 0) + 33984);
                q2e.d();
                switch (i3) {
                    case 35678:
                        i = 3553;
                        break;
                    case 35679:
                        i = 32879;
                        break;
                    case 35815:
                    case 36198:
                        r7 = z ? 9728 : 9729;
                        i = 36197;
                        break;
                    default:
                        w5c.h(dg9.m(i3, "Unexpected sampler type: "));
                        return;
                }
                q2e.b(i, p95Var.e, r7);
                if (i3 == 35678) {
                    if (p95Var.g == 9987) {
                        GLES20.glGenerateMipmap(3553);
                        q2e.d();
                    }
                    GLES20.glTexParameteri(3553, 10241, p95Var.g);
                    q2e.d();
                }
                GLES20.glUniform1i(i2, p95Var.f ? 1 : 0);
                q2e.d();
            } else {
                GLES20.glUniform1fv(i2, 1, fArr, 0);
                q2e.d();
            }
        }
    }

    public final void c() {
        if (Build.VERSION.SDK_INT == 28) {
            return;
        }
        GLES20.glDeleteProgram(this.a);
        q2e.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        List e;
        String str;
        String str2;
        int i;
        long parseLong;
        long parseLong2;
        boolean g;
        t3f t3fVar;
        rn2 rn2Var = (rn2) this.f;
        if (this.b) {
            w5c.h("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        r3g r3gVar = new r3g(rn2Var.b, rn2Var.c, this.a, (String) this.c, (vze) this.d);
        h5f h5fVar = (h5f) this.e;
        dme dmeVar = new dme(r3gVar, h5fVar);
        Context context = rn2Var.i.a;
        byte b = 0;
        int i2 = h5fVar != null ? h5fVar.c : 0;
        boolean booleanValue = ((Boolean) b0g.i.a()).booleanValue();
        rud rudVar = null;
        String str3 = r3gVar.h;
        int i3 = r3gVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = b0g.e;
                    bzd bzdVar = (bzd) concurrentHashMap.get(str3);
                    if (bzdVar == null) {
                        xh8 xh8Var = b0g.c;
                        u3f f = u3f.f();
                        xh8Var.getClass();
                        v0e v0eVar = new v0e(xh8Var, str3, f);
                        bzdVar = (bzd) concurrentHashMap.putIfAbsent(str3, v0eVar);
                        if (bzdVar == null) {
                            bzdVar = v0eVar;
                        }
                    }
                    e = ((u3f) bzdVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    t3f t3fVar2 = (t3f) it.next();
                    if (!t3fVar2.f() || t3fVar2.e() == 0 || t3fVar2.e() == i2) {
                        if (!b0g.b(b0g.a(b0g.d(context), t3fVar2.g()), t3fVar2.h(), t3fVar2.i())) {
                            z = false;
                            break;
                        }
                    }
                }
            }
        } else {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null || !b0g.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = b0g.f;
                    bzd bzdVar2 = (bzd) hashMap.get(str3);
                    if (bzdVar2 == null) {
                        xh8 xh8Var2 = b0g.d;
                        xh8Var2.getClass();
                        k0e k0eVar = new k0e(xh8Var2, str3, rudVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, k0eVar);
                        bzdVar2 = k0eVar;
                    }
                    str = (String) bzdVar2.a();
                }
                if (str != null) {
                    int indexOf = str.indexOf(44);
                    if (indexOf >= 0) {
                        str2 = str.substring(0, indexOf);
                        i = indexOf + 1;
                    } else {
                        str2 = "";
                        i = 0;
                    }
                    int indexOf2 = str.indexOf(47, i);
                    if (indexOf2 <= 0) {
                        Log.e("LogSamplerImpl", str.length() != 0 ? "Failed to parse the rule: ".concat(str) : new String("Failed to parse the rule: "));
                    } else {
                        try {
                            parseLong = Long.parseLong(str.substring(i, indexOf2));
                            parseLong2 = Long.parseLong(str.substring(indexOf2 + 1));
                        } catch (NumberFormatException e2) {
                            Log.e("LogSamplerImpl", str.length() != 0 ? "parseLong() failed while parsing: ".concat(str) : new String("parseLong() failed while parsing: "), e2);
                        }
                        if (parseLong < 0 || parseLong2 < 0) {
                            StringBuilder sb = new StringBuilder(72);
                            sb.append("negative values not supported: ");
                            sb.append(parseLong);
                            sb.append("/");
                            sb.append(parseLong2);
                            Log.e("LogSamplerImpl", sb.toString());
                        } else {
                            s3f j = t3f.j();
                            j.b();
                            ((t3f) j.b).k(str2);
                            j.b();
                            ((t3f) j.b).l(parseLong);
                            j.b();
                            ((t3f) j.b).m(parseLong2);
                            mbe c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                kme kmeVar = kme.c;
                                kmeVar.getClass();
                                g = kmeVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new su2();
                            }
                            t3fVar = (t3f) c;
                            if (t3fVar != null) {
                                z = b0g.b(b0g.a(b0g.d(context), t3fVar.g()), t3fVar.h(), t3fVar.i());
                            }
                        }
                    }
                }
                t3fVar = null;
                if (t3fVar != null) {
                }
            }
        }
        if (!z) {
            new ulb(rudVar, b).a(Status.e);
            return;
        }
        hj4 hj4Var = rn2Var.g;
        hj4Var.getClass();
        hj4Var.d(2, new p4f(dmeVar, hj4Var.i));
    }

    public final Object e() {
        ArrayList arrayList = (ArrayList) this.d;
        if (((ArrayList) this.c).isEmpty()) {
            return null;
        }
        Object obj = this.f;
        if (this.a >= arrayList.size()) {
            if (this.b) {
                Collections.shuffle(arrayList, (Random) this.e);
                this.a = 0;
            } else {
                this.a = 0;
            }
        }
        int i = this.a;
        this.a = i + 1;
        this.f = arrayList.get(i);
        return obj;
    }

    public final void f(String str, float[] fArr) {
        o95 o95Var = (o95) ((HashMap) this.e).get(str);
        o95Var.getClass();
        o95Var.b = (FloatBuffer) ByteBuffer.allocateDirect(fArr.length << 2).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
        o95Var.c = (byte) 4;
    }

    public final void g(String str, float f) {
        p95 p95Var = (p95) ((HashMap) this.f).get(str);
        p95Var.getClass();
        p95Var.c[0] = f;
    }

    public final void h(String str, float[] fArr) {
        p95 p95Var = (p95) ((HashMap) this.f).get(str);
        p95Var.getClass();
        System.arraycopy(fArr, 0, p95Var.c, 0, fArr.length);
    }

    public final void i(int i, String str) {
        p95 p95Var = (p95) ((HashMap) this.f).get(str);
        p95Var.getClass();
        p95Var.d[0] = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(int i, int i2, String str) {
        p95 p95Var = (p95) ((HashMap) this.f).get(str);
        p95Var.getClass();
        p95Var.e = i;
        p95Var.f = i2;
    }

    @Override // k2d
    public final void onError(m2d m2dVar, Exception exc) {
        tk4.g(exc, true);
    }

    @Override // k2d
    public final void onRenderedFirstFrame() {
        MediaController mediaController = (MediaController) this.f;
        ConcurrentHashMap concurrentHashMap = MediaController.N1;
        mediaController.E();
        iz izVar = mediaController.P0;
        if (izVar != null && !izVar.d) {
            mediaController.Q0 = true;
            izVar.setDrawingReady(true);
            mediaController.R0.setTag(1);
        }
        if (mediaController.I0 == null || !hq.w()) {
            return;
        }
        mediaController.I0.s0(true);
    }

    @Override // k2d
    public final void onStateChanged(boolean z, int i) {
        int i2 = this.a;
        MediaController mediaController = (MediaController) this.f;
        if (i2 != mediaController.q0) {
            return;
        }
        mediaController.F0((fi7) this.c, (int[]) this.d, this.b, z, i);
    }

    @Override // k2d
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (((MediaController) this.f).I0 == null || !PhotoViewer.D0() || PhotoViewer.r0().V2 == null) {
            return false;
        }
        PhotoViewer.r0().W2 = surfaceTexture;
        return true;
    }

    @Override // k2d
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        MediaController mediaController = (MediaController) this.f;
        float f2 = (((l5a) this.e) != null || i2 == 0) ? 1.0f : (i * f) / i2;
        mediaController.S0 = f2;
        iz izVar = mediaController.P0;
        if (izVar != null) {
            izVar.a(f2, 0);
        }
    }

    @Override // k2d
    public final void onSeekFinished(pl plVar) {
    }

    @Override // k2d
    public final void onSeekStarted(pl plVar) {
    }

    @Override // k2d
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // k2d
    public final void onRenderedFirstFrame(pl plVar) {
    }

    public bh0(ArrayList arrayList) {
        this.b = true;
        ArrayList arrayList2 = new ArrayList(arrayList == null ? new ArrayList() : arrayList);
        this.c = arrayList2;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        this.d = arrayList3;
        this.a = 0;
        Random random = new Random();
        this.e = random;
        Collections.shuffle(arrayList3, random);
        this.a = 0;
        e();
    }

    public bh0(Context context, int i, int i2) {
        this(ayc.U(context, i), ayc.U(context, i2));
    }

    public bh0(rn2 rn2Var, byte[] bArr) {
        this.f = rn2Var;
        this.a = rn2Var.e;
        this.c = rn2Var.d;
        this.d = rn2Var.f;
        h5f h5fVar = new h5f();
        h5fVar.a = 0L;
        h5fVar.b = 0L;
        h5fVar.c = 0;
        if (m5f.a == null) {
            synchronized (zxe.a) {
                if (m5f.a == null) {
                    m5f.a = new m5f[0];
                }
            }
        }
        h5fVar.d = m5f.a;
        byte[] bArr2 = qce.b;
        h5fVar.e = bArr2;
        h5fVar.f = bArr2;
        h5fVar.h = "";
        h5fVar.n = "";
        h5fVar.r = "";
        h5fVar.s = 180000L;
        h5fVar.w = bArr2;
        h5fVar.x = "";
        h5fVar.y = qce.a;
        h5fVar.H = false;
        this.e = h5fVar;
        this.b = false;
        h5fVar.H = eyd.a(rn2Var.a);
        rn2Var.h.getClass();
        h5fVar.a = System.currentTimeMillis();
        rn2Var.h.getClass();
        h5fVar.b = SystemClock.elapsedRealtime();
        h5fVar.s = TimeZone.getDefault().getOffset(h5fVar.a) / 1000;
        h5fVar.f = bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public bh0(MediaController mediaController, int i, fi7 fi7Var, int[] iArr, boolean z, l5a l5aVar) {
        this.f = mediaController;
        this.a = i;
        this.c = fi7Var;
        this.d = iArr;
        this.b = z;
        this.e = l5aVar;
    }
}
