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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fg0 implements wff {
    public int a;
    public boolean b;
    public final Object c;
    public final Serializable d;
    public final Object e;
    public Object f;

    /* JADX WARN: Type inference failed for: r0v6, types: [i55[], java.io.Serializable] */
    public fg0(String str, String str2) {
        int glCreateProgram = GLES20.glCreateProgram();
        this.a = glCreateProgram;
        agg.d();
        a(glCreateProgram, 35633, str);
        a(glCreateProgram, 35632, str2);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        agg.e("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(glCreateProgram), iArr[0] == 1);
        GLES20.glUseProgram(glCreateProgram);
        this.e = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35721, iArr2, 0);
        this.c = new h55[iArr2[0]];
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
            h55 h55Var = new h55(str3, GLES20.glGetAttribLocation(i2, str3));
            ((h55[]) this.c)[i] = h55Var;
            ((HashMap) this.e).put(str3, h55Var);
        }
        this.f = new HashMap();
        int[] iArr4 = new int[1];
        GLES20.glGetProgramiv(this.a, 35718, iArr4, 0);
        this.d = new i55[iArr4[0]];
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
            i55 i55Var = new i55(str4, GLES20.glGetUniformLocation(i6, str4), iArr6[0]);
            ((i55[]) this.d)[i5] = i55Var;
            ((HashMap) this.f).put(str4, i55Var);
        }
        agg.d();
    }

    public static void a(int i, int i2, String str) {
        int glCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        agg.e(GLES20.glGetShaderInfoLog(glCreateShader) + ", source: \n" + str, iArr[0] == 1);
        GLES20.glAttachShader(i, glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        agg.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        int i;
        for (h55 h55Var : (h55[]) this.c) {
            FloatBuffer floatBuffer = h55Var.b;
            wyh.l(floatBuffer, "call setBuffer before bind");
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(h55Var.a, (int) h55Var.c, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(h55Var.a);
            agg.d();
        }
        for (i55 i55Var : (i55[]) this.d) {
            boolean z = this.b;
            int[] iArr = i55Var.d;
            float[] fArr = i55Var.c;
            int i2 = i55Var.a;
            int i3 = i55Var.b;
            if (i3 == 5124) {
                GLES20.glUniform1iv(i2, 1, iArr, 0);
                agg.d();
            } else if (i3 != 5126) {
                if (i3 != 35815 && i3 != 36198) {
                    switch (i3) {
                        case 35664:
                            GLES20.glUniform2fv(i2, 1, fArr, 0);
                            agg.d();
                            continue;
                        case 35665:
                            GLES20.glUniform3fv(i2, 1, fArr, 0);
                            agg.d();
                            continue;
                        case 35666:
                            GLES20.glUniform4fv(i2, 1, fArr, 0);
                            agg.d();
                            continue;
                        case 35667:
                            GLES20.glUniform2iv(i2, 1, iArr, 0);
                            agg.d();
                            continue;
                        case 35668:
                            GLES20.glUniform3iv(i2, 1, iArr, 0);
                            agg.d();
                            continue;
                        case 35669:
                            GLES20.glUniform4iv(i2, 1, iArr, 0);
                            agg.d();
                            continue;
                        default:
                            switch (i3) {
                                case 35675:
                                    GLES20.glUniformMatrix3fv(i2, 1, false, fArr, 0);
                                    agg.d();
                                    continue;
                                case 35676:
                                    GLES20.glUniformMatrix4fv(i2, 1, false, fArr, 0);
                                    agg.d();
                                    continue;
                                default:
                                    switch (i3) {
                                        case 35678:
                                        case 35679:
                                            break;
                                        default:
                                            rfe.b(mob.j(i3, "Unexpected uniform type: "));
                                            return;
                                    }
                            }
                    }
                }
                if (i55Var.e == 0) {
                    rfe.b("No call to setSamplerTexId() before bind.");
                    return;
                }
                GLES20.glActiveTexture((i55Var.f ? 1 : 0) + 33984);
                agg.d();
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
                        rfe.b(mob.j(i3, "Unexpected sampler type: "));
                        return;
                }
                agg.b(i, i55Var.e, r7);
                if (i3 == 35678) {
                    if (i55Var.g == 9987) {
                        GLES20.glGenerateMipmap(3553);
                        agg.d();
                    }
                    GLES20.glTexParameteri(3553, 10241, i55Var.g);
                    agg.d();
                }
                GLES20.glUniform1i(i2, i55Var.f ? 1 : 0);
                agg.d();
            } else {
                GLES20.glUniform1fv(i2, 1, fArr, 0);
                agg.d();
            }
        }
    }

    public final void c() {
        if (Build.VERSION.SDK_INT == 28) {
            return;
        }
        GLES20.glDeleteProgram(this.a);
        agg.d();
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
        ahh ahhVar;
        uk2 uk2Var = (uk2) this.f;
        if (this.b) {
            rfe.b("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        zgi zgiVar = new zgi(uk2Var.b, uk2Var.c, this.a, (String) this.c, (ddh) this.d);
        oih oihVar = (oih) this.e;
        kzg kzgVar = new kzg(zgiVar, oihVar);
        Context context = uk2Var.i.a;
        byte b = 0;
        int i2 = oihVar != null ? oihVar.c : 0;
        boolean booleanValue = ((Boolean) idi.i.a()).booleanValue();
        b8g b8gVar = null;
        String str3 = zgiVar.h;
        int i3 = zgiVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = idi.e;
                    jcg jcgVar = (jcg) concurrentHashMap.get(str3);
                    if (jcgVar == null) {
                        sbg sbgVar = idi.c;
                        bhh f = bhh.f();
                        sbgVar.getClass();
                        deg degVar = new deg(sbgVar, str3, f);
                        jcgVar = (jcg) concurrentHashMap.putIfAbsent(str3, degVar);
                        if (jcgVar == null) {
                            jcgVar = degVar;
                        }
                    }
                    e = ((bhh) jcgVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ahh ahhVar2 = (ahh) it.next();
                    if (!ahhVar2.f() || ahhVar2.e() == 0 || ahhVar2.e() == i2) {
                        if (!idi.b(idi.a(idi.d(context), ahhVar2.g()), ahhVar2.h(), ahhVar2.i())) {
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
                if (context == null || !idi.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = idi.f;
                    jcg jcgVar2 = (jcg) hashMap.get(str3);
                    if (jcgVar2 == null) {
                        sbg sbgVar2 = idi.d;
                        sbgVar2.getClass();
                        sdg sdgVar = new sdg(sbgVar2, str3, b8gVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, sdgVar);
                        jcgVar2 = sdgVar;
                    }
                    str = (String) jcgVar2.a();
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
                            zgh j = ahh.j();
                            j.b();
                            ((ahh) j.b).k(str2);
                            j.b();
                            ((ahh) j.b).l(parseLong);
                            j.b();
                            ((ahh) j.b).m(parseLong2);
                            vog c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                rzg rzgVar = rzg.c;
                                rzgVar.getClass();
                                g = rzgVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new wr2();
                            }
                            ahhVar = (ahh) c;
                            if (ahhVar != null) {
                                z = idi.b(idi.a(idi.d(context), ahhVar.g()), ahhVar.h(), ahhVar.i());
                            }
                        }
                    }
                }
                ahhVar = null;
                if (ahhVar != null) {
                }
            }
        }
        if (!z) {
            new ybb(b8gVar, b).a(Status.e);
            return;
        }
        if4 if4Var = uk2Var.g;
        if4Var.getClass();
        if4Var.d(2, new whh(kzgVar, if4Var.i));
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
        h55 h55Var = (h55) ((HashMap) this.e).get(str);
        h55Var.getClass();
        h55Var.b = (FloatBuffer) ByteBuffer.allocateDirect(fArr.length << 2).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
        h55Var.c = (byte) 4;
    }

    public final void g(String str, float f) {
        i55 i55Var = (i55) ((HashMap) this.f).get(str);
        i55Var.getClass();
        i55Var.c[0] = f;
    }

    public final void h(String str, float[] fArr) {
        i55 i55Var = (i55) ((HashMap) this.f).get(str);
        i55Var.getClass();
        System.arraycopy(fArr, 0, i55Var.c, 0, fArr.length);
    }

    public final void i(int i, String str) {
        i55 i55Var = (i55) ((HashMap) this.f).get(str);
        i55Var.getClass();
        i55Var.d[0] = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(int i, int i2, String str) {
        i55 i55Var = (i55) ((HashMap) this.f).get(str);
        i55Var.getClass();
        i55Var.e = i;
        i55Var.f = i2;
    }

    @Override // wff
    public final void onError(yff yffVar, Exception exc) {
        ug4.g(exc, true);
    }

    @Override // wff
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

    @Override // wff
    public final void onStateChanged(boolean z, int i) {
        int i2 = this.a;
        MediaController mediaController = (MediaController) this.f;
        if (i2 != mediaController.q0) {
            return;
        }
        mediaController.F0((dc7) this.c, (int[]) this.d, this.b, z, i);
    }

    @Override // wff
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (((MediaController) this.f).I0 == null || !PhotoViewer.D0() || PhotoViewer.s0().V2 == null) {
            return false;
        }
        PhotoViewer.s0().W2 = surfaceTexture;
        return true;
    }

    @Override // wff
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        MediaController mediaController = (MediaController) this.f;
        float f2 = (((px9) this.e) != null || i2 == 0) ? 1.0f : (i * f) / i2;
        mediaController.S0 = f2;
        ry ryVar = mediaController.P0;
        if (ryVar != null) {
            ryVar.a(f2, 0);
        }
    }

    @Override // wff
    public final void onSeekFinished(al alVar) {
    }

    @Override // wff
    public final void onSeekStarted(al alVar) {
    }

    @Override // wff
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // wff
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
        this(lbf.U(context, i), lbf.U(context, i2));
    }

    public fg0(uk2 uk2Var, byte[] bArr) {
        this.f = uk2Var;
        this.a = uk2Var.e;
        this.c = uk2Var.d;
        this.d = uk2Var.f;
        oih oihVar = new oih();
        oihVar.a = 0L;
        oihVar.b = 0L;
        oihVar.c = 0;
        if (tih.a == null) {
            synchronized (hbh.a) {
                if (tih.a == null) {
                    tih.a = new tih[0];
                }
            }
        }
        oihVar.d = tih.a;
        byte[] bArr2 = fqg.b;
        oihVar.e = bArr2;
        oihVar.f = bArr2;
        oihVar.h = "";
        oihVar.n = "";
        oihVar.r = "";
        oihVar.s = 180000L;
        oihVar.w = bArr2;
        oihVar.x = "";
        oihVar.y = fqg.a;
        oihVar.H = false;
        this.e = oihVar;
        this.b = false;
        oihVar.H = lbg.a(uk2Var.a);
        uk2Var.h.getClass();
        oihVar.a = System.currentTimeMillis();
        uk2Var.h.getClass();
        oihVar.b = SystemClock.elapsedRealtime();
        oihVar.s = TimeZone.getDefault().getOffset(oihVar.a) / 1000;
        oihVar.f = bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public fg0(MediaController mediaController, int i, dc7 dc7Var, int[] iArr, boolean z, px9 px9Var) {
        this.f = mediaController;
        this.a = i;
        this.c = dc7Var;
        this.d = iArr;
        this.b = z;
        this.e = px9Var;
    }
}
