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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class fg0 implements acf {
    public int a;
    public boolean b;
    public final Object c;
    public final Serializable d;
    public final Object e;
    public Object f;

    /* JADX WARN: Type inference failed for: r0v6, types: [h55[], java.io.Serializable] */
    public fg0(String str, String str2) {
        int glCreateProgram = GLES20.glCreateProgram();
        this.a = glCreateProgram;
        ncg.d();
        a(glCreateProgram, 35633, str);
        a(glCreateProgram, 35632, str2);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        ncg.e("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(glCreateProgram), iArr[0] == 1);
        GLES20.glUseProgram(glCreateProgram);
        this.e = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35721, iArr2, 0);
        this.c = new g55[iArr2[0]];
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
            g55 g55Var = new g55(str3, GLES20.glGetAttribLocation(i2, str3));
            ((g55[]) this.c)[i] = g55Var;
            ((HashMap) this.e).put(str3, g55Var);
        }
        this.f = new HashMap();
        int[] iArr4 = new int[1];
        GLES20.glGetProgramiv(this.a, 35718, iArr4, 0);
        this.d = new h55[iArr4[0]];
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
            h55 h55Var = new h55(str4, GLES20.glGetUniformLocation(i6, str4), iArr6[0]);
            ((h55[]) this.d)[i5] = h55Var;
            ((HashMap) this.f).put(str4, h55Var);
        }
        ncg.d();
    }

    public static void a(int i, int i2, String str) {
        int glCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        ncg.e(GLES20.glGetShaderInfoLog(glCreateShader) + ", source: \n" + str, iArr[0] == 1);
        GLES20.glAttachShader(i, glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        ncg.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        int i;
        for (g55 g55Var : (g55[]) this.c) {
            FloatBuffer floatBuffer = g55Var.b;
            evh.l(floatBuffer, "call setBuffer before bind");
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(g55Var.a, (int) g55Var.c, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(g55Var.a);
            ncg.d();
        }
        for (h55 h55Var : (h55[]) this.d) {
            boolean z = this.b;
            int[] iArr = h55Var.d;
            float[] fArr = h55Var.c;
            int i2 = h55Var.a;
            int i3 = h55Var.b;
            if (i3 == 5124) {
                GLES20.glUniform1iv(i2, 1, iArr, 0);
                ncg.d();
            } else if (i3 != 5126) {
                if (i3 != 35815 && i3 != 36198) {
                    switch (i3) {
                        case 35664:
                            GLES20.glUniform2fv(i2, 1, fArr, 0);
                            ncg.d();
                            continue;
                        case 35665:
                            GLES20.glUniform3fv(i2, 1, fArr, 0);
                            ncg.d();
                            continue;
                        case 35666:
                            GLES20.glUniform4fv(i2, 1, fArr, 0);
                            ncg.d();
                            continue;
                        case 35667:
                            GLES20.glUniform2iv(i2, 1, iArr, 0);
                            ncg.d();
                            continue;
                        case 35668:
                            GLES20.glUniform3iv(i2, 1, iArr, 0);
                            ncg.d();
                            continue;
                        case 35669:
                            GLES20.glUniform4iv(i2, 1, iArr, 0);
                            ncg.d();
                            continue;
                        default:
                            switch (i3) {
                                case 35675:
                                    GLES20.glUniformMatrix3fv(i2, 1, false, fArr, 0);
                                    ncg.d();
                                    continue;
                                case 35676:
                                    GLES20.glUniformMatrix4fv(i2, 1, false, fArr, 0);
                                    ncg.d();
                                    continue;
                                default:
                                    switch (i3) {
                                        case 35678:
                                        case 35679:
                                            break;
                                        default:
                                            vce.b(emb.j(i3, "Unexpected uniform type: "));
                                            return;
                                    }
                            }
                    }
                }
                if (h55Var.e == 0) {
                    vce.b("No call to setSamplerTexId() before bind.");
                    return;
                }
                GLES20.glActiveTexture((h55Var.f ? 1 : 0) + 33984);
                ncg.d();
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
                        vce.b(emb.j(i3, "Unexpected sampler type: "));
                        return;
                }
                ncg.b(i, h55Var.e, r7);
                if (i3 == 35678) {
                    if (h55Var.g == 9987) {
                        GLES20.glGenerateMipmap(3553);
                        ncg.d();
                    }
                    GLES20.glTexParameteri(3553, 10241, h55Var.g);
                    ncg.d();
                }
                GLES20.glUniform1i(i2, h55Var.f ? 1 : 0);
                ncg.d();
            } else {
                GLES20.glUniform1fv(i2, 1, fArr, 0);
                ncg.d();
            }
        }
    }

    public final void c() {
        if (Build.VERSION.SDK_INT == 28) {
            return;
        }
        GLES20.glDeleteProgram(this.a);
        ncg.d();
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
        gdh gdhVar;
        tk2 tk2Var = (tk2) this.f;
        if (this.b) {
            vce.b("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        fdi fdiVar = new fdi(tk2Var.b, tk2Var.c, this.a, (String) this.c, (j9h) this.d);
        ueh uehVar = (ueh) this.e;
        qvg qvgVar = new qvg(fdiVar, uehVar);
        Context context = tk2Var.i.a;
        byte b = 0;
        int i2 = uehVar != null ? uehVar.c : 0;
        boolean booleanValue = ((Boolean) p9i.i.a()).booleanValue();
        h4g h4gVar = null;
        String str3 = fdiVar.h;
        int i3 = fdiVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = p9i.e;
                    p8g p8gVar = (p8g) concurrentHashMap.get(str3);
                    if (p8gVar == null) {
                        y7g y7gVar = p9i.c;
                        hdh f = hdh.f();
                        y7gVar.getClass();
                        jag jagVar = new jag(y7gVar, str3, f);
                        p8gVar = (p8g) concurrentHashMap.putIfAbsent(str3, jagVar);
                        if (p8gVar == null) {
                            p8gVar = jagVar;
                        }
                    }
                    e = ((hdh) p8gVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    gdh gdhVar2 = (gdh) it.next();
                    if (!gdhVar2.f() || gdhVar2.e() == 0 || gdhVar2.e() == i2) {
                        if (!p9i.b(p9i.a(p9i.d(context), gdhVar2.g()), gdhVar2.h(), gdhVar2.i())) {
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
                if (context == null || !p9i.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = p9i.f;
                    p8g p8gVar2 = (p8g) hashMap.get(str3);
                    if (p8gVar2 == null) {
                        y7g y7gVar2 = p9i.d;
                        y7gVar2.getClass();
                        y9g y9gVar = new y9g(y7gVar2, str3, h4gVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, y9gVar);
                        p8gVar2 = y9gVar;
                    }
                    str = (String) p8gVar2.a();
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
                            fdh j = gdh.j();
                            j.b();
                            ((gdh) j.b).k(str2);
                            j.b();
                            ((gdh) j.b).l(parseLong);
                            j.b();
                            ((gdh) j.b).m(parseLong2);
                            blg c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                xvg xvgVar = xvg.c;
                                xvgVar.getClass();
                                g = xvgVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new vr2();
                            }
                            gdhVar = (gdh) c;
                            if (gdhVar != null) {
                                z = p9i.b(p9i.a(p9i.d(context), gdhVar.g()), gdhVar.h(), gdhVar.i());
                            }
                        }
                    }
                }
                gdhVar = null;
                if (gdhVar != null) {
                }
            }
        }
        if (!z) {
            new fab(h4gVar, b).a(Status.e);
            return;
        }
        hf4 hf4Var = tk2Var.g;
        hf4Var.getClass();
        hf4Var.d(2, new ceh(qvgVar, hf4Var.i));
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
        g55 g55Var = (g55) ((HashMap) this.e).get(str);
        g55Var.getClass();
        g55Var.b = (FloatBuffer) ByteBuffer.allocateDirect(fArr.length << 2).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
        g55Var.c = (byte) 4;
    }

    public final void g(String str, float f) {
        h55 h55Var = (h55) ((HashMap) this.f).get(str);
        h55Var.getClass();
        h55Var.c[0] = f;
    }

    public final void h(String str, float[] fArr) {
        h55 h55Var = (h55) ((HashMap) this.f).get(str);
        h55Var.getClass();
        System.arraycopy(fArr, 0, h55Var.c, 0, fArr.length);
    }

    public final void i(int i, String str) {
        h55 h55Var = (h55) ((HashMap) this.f).get(str);
        h55Var.getClass();
        h55Var.d[0] = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(int i, int i2, String str) {
        h55 h55Var = (h55) ((HashMap) this.f).get(str);
        h55Var.getClass();
        h55Var.e = i;
        h55Var.f = i2;
    }

    @Override // acf
    public final void onError(ccf ccfVar, Exception exc) {
        tg4.g(exc, true);
    }

    @Override // acf
    public final void onRenderedFirstFrame() {
        MediaController mediaController = (MediaController) this.f;
        ConcurrentHashMap concurrentHashMap = MediaController.N1;
        mediaController.E();
        ry ryVar = mediaController.P0;
        if (ryVar != null && !ryVar.d) {
            mediaController.Q0 = true;
            ryVar.setDrawingReady(true);
            mediaController.R0.setTag(1);
        }
        if (mediaController.I0 == null || !sp.w()) {
            return;
        }
        mediaController.I0.s0(true);
    }

    @Override // acf
    public final void onStateChanged(boolean z, int i) {
        int i2 = this.a;
        MediaController mediaController = (MediaController) this.f;
        if (i2 != mediaController.q0) {
            return;
        }
        mediaController.F0((xa7) this.c, (int[]) this.d, this.b, z, i);
    }

    @Override // acf
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (((MediaController) this.f).I0 == null || !PhotoViewer.D0() || PhotoViewer.s0().V2 == null) {
            return false;
        }
        PhotoViewer.s0().W2 = surfaceTexture;
        return true;
    }

    @Override // acf
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        MediaController mediaController = (MediaController) this.f;
        float f2 = (((vv9) this.e) != null || i2 == 0) ? 1.0f : (i * f) / i2;
        mediaController.S0 = f2;
        ry ryVar = mediaController.P0;
        if (ryVar != null) {
            ryVar.a(f2, 0);
        }
    }

    @Override // acf
    public final void onSeekFinished(al alVar) {
    }

    @Override // acf
    public final void onSeekStarted(al alVar) {
    }

    @Override // acf
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // acf
    public final void onRenderedFirstFrame(al alVar) {
    }

    public fg0(ArrayList arrayList) {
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

    public fg0(Context context, int i, int i2) {
        this(t7f.U(context, i), t7f.U(context, i2));
    }

    public fg0(tk2 tk2Var, byte[] bArr) {
        this.f = tk2Var;
        this.a = tk2Var.e;
        this.c = tk2Var.d;
        this.d = tk2Var.f;
        ueh uehVar = new ueh();
        uehVar.a = 0L;
        uehVar.b = 0L;
        uehVar.c = 0;
        if (zeh.a == null) {
            synchronized (n7h.a) {
                if (zeh.a == null) {
                    zeh.a = new zeh[0];
                }
            }
        }
        uehVar.d = zeh.a;
        byte[] bArr2 = rmg.b;
        uehVar.e = bArr2;
        uehVar.f = bArr2;
        uehVar.h = "";
        uehVar.n = "";
        uehVar.r = "";
        uehVar.s = 180000L;
        uehVar.w = bArr2;
        uehVar.x = "";
        uehVar.y = rmg.a;
        uehVar.H = false;
        this.e = uehVar;
        this.b = false;
        uehVar.H = r7g.a(tk2Var.a);
        tk2Var.h.getClass();
        uehVar.a = System.currentTimeMillis();
        tk2Var.h.getClass();
        uehVar.b = SystemClock.elapsedRealtime();
        uehVar.s = TimeZone.getDefault().getOffset(uehVar.a) / 1000;
        uehVar.f = bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public fg0(MediaController mediaController, int i, xa7 xa7Var, int[] iArr, boolean z, vv9 vv9Var) {
        this.f = mediaController;
        this.a = i;
        this.c = xa7Var;
        this.d = iArr;
        this.b = z;
        this.e = vv9Var;
    }
}
