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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bh0 implements y0d {
    public int a;
    public boolean b;
    public final Object c;
    public final Serializable d;
    public final Object e;
    public Object f;

    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Serializable, n95[]] */
    public bh0(String str, String str2) {
        int glCreateProgram = GLES20.glCreateProgram();
        this.a = glCreateProgram;
        i1e.d();
        a(glCreateProgram, 35633, str);
        a(glCreateProgram, 35632, str2);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        i1e.e("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(glCreateProgram), iArr[0] == 1);
        GLES20.glUseProgram(glCreateProgram);
        this.e = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35721, iArr2, 0);
        this.c = new m95[iArr2[0]];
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
            m95 m95Var = new m95(str3, GLES20.glGetAttribLocation(i2, str3));
            ((m95[]) this.c)[i] = m95Var;
            ((HashMap) this.e).put(str3, m95Var);
        }
        this.f = new HashMap();
        int[] iArr4 = new int[1];
        GLES20.glGetProgramiv(this.a, 35718, iArr4, 0);
        this.d = new n95[iArr4[0]];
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
            n95 n95Var = new n95(str4, GLES20.glGetUniformLocation(i6, str4), iArr6[0]);
            ((n95[]) this.d)[i5] = n95Var;
            ((HashMap) this.f).put(str4, n95Var);
        }
        i1e.d();
    }

    public static void a(int i, int i2, String str) {
        int glCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        i1e.e(GLES20.glGetShaderInfoLog(glCreateShader) + ", source: \n" + str, iArr[0] == 1);
        GLES20.glAttachShader(i, glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        i1e.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        int i;
        for (m95 m95Var : (m95[]) this.c) {
            FloatBuffer floatBuffer = m95Var.b;
            tjf.l(floatBuffer, "call setBuffer before bind");
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(m95Var.a, (int) m95Var.c, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(m95Var.a);
            i1e.d();
        }
        for (n95 n95Var : (n95[]) this.d) {
            boolean z = this.b;
            int[] iArr = n95Var.d;
            float[] fArr = n95Var.c;
            int i2 = n95Var.a;
            int i3 = n95Var.b;
            if (i3 == 5124) {
                GLES20.glUniform1iv(i2, 1, iArr, 0);
                i1e.d();
            } else if (i3 != 5126) {
                if (i3 != 35815 && i3 != 36198) {
                    switch (i3) {
                        case 35664:
                            GLES20.glUniform2fv(i2, 1, fArr, 0);
                            i1e.d();
                            continue;
                        case 35665:
                            GLES20.glUniform3fv(i2, 1, fArr, 0);
                            i1e.d();
                            continue;
                        case 35666:
                            GLES20.glUniform4fv(i2, 1, fArr, 0);
                            i1e.d();
                            continue;
                        case 35667:
                            GLES20.glUniform2iv(i2, 1, iArr, 0);
                            i1e.d();
                            continue;
                        case 35668:
                            GLES20.glUniform3iv(i2, 1, iArr, 0);
                            i1e.d();
                            continue;
                        case 35669:
                            GLES20.glUniform4iv(i2, 1, iArr, 0);
                            i1e.d();
                            continue;
                        default:
                            switch (i3) {
                                case 35675:
                                    GLES20.glUniformMatrix3fv(i2, 1, false, fArr, 0);
                                    i1e.d();
                                    continue;
                                case 35676:
                                    GLES20.glUniformMatrix4fv(i2, 1, false, fArr, 0);
                                    i1e.d();
                                    continue;
                                default:
                                    switch (i3) {
                                        case 35678:
                                        case 35679:
                                            break;
                                        default:
                                            qac.g(bxb.i(i3, "Unexpected uniform type: "));
                                            return;
                                    }
                            }
                    }
                }
                if (n95Var.e == 0) {
                    qac.g("No call to setSamplerTexId() before bind.");
                    return;
                }
                GLES20.glActiveTexture((n95Var.f ? 1 : 0) + 33984);
                i1e.d();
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
                        qac.g(bxb.i(i3, "Unexpected sampler type: "));
                        return;
                }
                i1e.b(i, n95Var.e, r7);
                if (i3 == 35678) {
                    if (n95Var.g == 9987) {
                        GLES20.glGenerateMipmap(3553);
                        i1e.d();
                    }
                    GLES20.glTexParameteri(3553, 10241, n95Var.g);
                    i1e.d();
                }
                GLES20.glUniform1i(i2, n95Var.f ? 1 : 0);
                i1e.d();
            } else {
                GLES20.glUniform1fv(i2, 1, fArr, 0);
                i1e.d();
            }
        }
    }

    public final void c() {
        if (Build.VERSION.SDK_INT == 28) {
            return;
        }
        GLES20.glDeleteProgram(this.a);
        i1e.d();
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
        k2f k2fVar;
        pn2 pn2Var = (pn2) this.f;
        if (this.b) {
            qac.g("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        i2g i2gVar = new i2g(pn2Var.b, pn2Var.c, this.a, (String) this.c, (mye) this.d);
        y3f y3fVar = (y3f) this.e;
        uke ukeVar = new uke(i2gVar, y3fVar);
        Context context = pn2Var.i.a;
        byte b = 0;
        int i2 = y3fVar != null ? y3fVar.c : 0;
        boolean booleanValue = ((Boolean) syf.i.a()).booleanValue();
        itd itdVar = null;
        String str3 = i2gVar.h;
        int i3 = i2gVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = syf.e;
                    sxd sxdVar = (sxd) concurrentHashMap.get(str3);
                    if (sxdVar == null) {
                        xg8 xg8Var = syf.c;
                        l2f f = l2f.f();
                        xg8Var.getClass();
                        mzd mzdVar = new mzd(xg8Var, str3, f);
                        sxdVar = (sxd) concurrentHashMap.putIfAbsent(str3, mzdVar);
                        if (sxdVar == null) {
                            sxdVar = mzdVar;
                        }
                    }
                    e = ((l2f) sxdVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    k2f k2fVar2 = (k2f) it.next();
                    if (!k2fVar2.f() || k2fVar2.e() == 0 || k2fVar2.e() == i2) {
                        if (!syf.b(syf.a(syf.d(context), k2fVar2.g()), k2fVar2.h(), k2fVar2.i())) {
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
                if (context == null || !syf.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = syf.f;
                    sxd sxdVar2 = (sxd) hashMap.get(str3);
                    if (sxdVar2 == null) {
                        xg8 xg8Var2 = syf.d;
                        xg8Var2.getClass();
                        bzd bzdVar = new bzd(xg8Var2, str3, itdVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, bzdVar);
                        sxdVar2 = bzdVar;
                    }
                    str = (String) sxdVar2.a();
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
                            j2f j = k2f.j();
                            j.b();
                            ((k2f) j.b).k(str2);
                            j.b();
                            ((k2f) j.b).l(parseLong);
                            j.b();
                            ((k2f) j.b).m(parseLong2);
                            eae c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                ble bleVar = ble.c;
                                bleVar.getClass();
                                g = bleVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new qu2();
                            }
                            k2fVar = (k2f) c;
                            if (k2fVar != null) {
                                z = syf.b(syf.a(syf.d(context), k2fVar.g()), k2fVar.h(), k2fVar.i());
                            }
                        }
                    }
                }
                k2fVar = null;
                if (k2fVar != null) {
                }
            }
        }
        if (!z) {
            new vkb(itdVar, b).a(Status.e);
            return;
        }
        fj4 fj4Var = pn2Var.g;
        fj4Var.getClass();
        fj4Var.d(2, new g3f(ukeVar, fj4Var.i));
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
        m95 m95Var = (m95) ((HashMap) this.e).get(str);
        m95Var.getClass();
        m95Var.b = (FloatBuffer) ByteBuffer.allocateDirect(fArr.length << 2).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
        m95Var.c = (byte) 4;
    }

    public final void g(String str, float f) {
        n95 n95Var = (n95) ((HashMap) this.f).get(str);
        n95Var.getClass();
        n95Var.c[0] = f;
    }

    public final void h(String str, float[] fArr) {
        n95 n95Var = (n95) ((HashMap) this.f).get(str);
        n95Var.getClass();
        System.arraycopy(fArr, 0, n95Var.c, 0, fArr.length);
    }

    public final void i(int i, String str) {
        n95 n95Var = (n95) ((HashMap) this.f).get(str);
        n95Var.getClass();
        n95Var.d[0] = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(int i, int i2, String str) {
        n95 n95Var = (n95) ((HashMap) this.f).get(str);
        n95Var.getClass();
        n95Var.e = i;
        n95Var.f = i2;
    }

    @Override // y0d
    public final void onError(a1d a1dVar, Exception exc) {
        rk4.g(exc, true);
    }

    @Override // y0d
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

    @Override // y0d
    public final void onStateChanged(boolean z, int i) {
        int i2 = this.a;
        MediaController mediaController = (MediaController) this.f;
        if (i2 != mediaController.q0) {
            return;
        }
        mediaController.F0((qh7) this.c, (int[]) this.d, this.b, z, i);
    }

    @Override // y0d
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (((MediaController) this.f).I0 == null || !PhotoViewer.D0() || PhotoViewer.r0().V2 == null) {
            return false;
        }
        PhotoViewer.r0().W2 = surfaceTexture;
        return true;
    }

    @Override // y0d
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        MediaController mediaController = (MediaController) this.f;
        float f2 = (((k4a) this.e) != null || i2 == 0) ? 1.0f : (i * f) / i2;
        mediaController.S0 = f2;
        iz izVar = mediaController.P0;
        if (izVar != null) {
            izVar.a(f2, 0);
        }
    }

    @Override // y0d
    public final void onSeekFinished(pl plVar) {
    }

    @Override // y0d
    public final void onSeekStarted(pl plVar) {
    }

    @Override // y0d
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // y0d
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
        this(swc.U(context, i), swc.U(context, i2));
    }

    public bh0(pn2 pn2Var, byte[] bArr) {
        this.f = pn2Var;
        this.a = pn2Var.e;
        this.c = pn2Var.d;
        this.d = pn2Var.f;
        y3f y3fVar = new y3f();
        y3fVar.a = 0L;
        y3fVar.b = 0L;
        y3fVar.c = 0;
        if (d4f.a == null) {
            synchronized (qwe.a) {
                if (d4f.a == null) {
                    d4f.a = new d4f[0];
                }
            }
        }
        y3fVar.d = d4f.a;
        byte[] bArr2 = obe.b;
        y3fVar.e = bArr2;
        y3fVar.f = bArr2;
        y3fVar.h = "";
        y3fVar.n = "";
        y3fVar.r = "";
        y3fVar.s = 180000L;
        y3fVar.w = bArr2;
        y3fVar.x = "";
        y3fVar.y = obe.a;
        y3fVar.H = false;
        this.e = y3fVar;
        this.b = false;
        y3fVar.H = vwd.a(pn2Var.a);
        pn2Var.h.getClass();
        y3fVar.a = System.currentTimeMillis();
        pn2Var.h.getClass();
        y3fVar.b = SystemClock.elapsedRealtime();
        y3fVar.s = TimeZone.getDefault().getOffset(y3fVar.a) / 1000;
        y3fVar.f = bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public bh0(MediaController mediaController, int i, qh7 qh7Var, int[] iArr, boolean z, k4a k4aVar) {
        this.f = mediaController;
        this.a = i;
        this.c = qh7Var;
        this.d = iArr;
        this.b = z;
        this.e = k4aVar;
    }
}
