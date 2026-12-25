// default package

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import java.lang.reflect.Constructor;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class ii3 implements ir9 {
    public final Context a;
    public final zl0 b;
    public boolean c = false;

    public ii3(Context context) {
        this.a = context;
        this.b = new zl0(context, false);
    }

    @Override // ir9
    public final void a(qj0 qj0Var) {
        byte b = qj0Var.b;
    }

    @Override // ir9
    public final qj0[] b(Handler handler, sd4 sd4Var, sd4 sd4Var2, sd4 sd4Var3, sd4 sd4Var4) {
        ArrayList arrayList = new ArrayList();
        e(this.a, this.c ? 1 : 0, handler, sd4Var, arrayList);
        Context context = this.a;
        c(this.a, this.c ? 1 : 0, d(context), handler, sd4Var2, arrayList);
        arrayList.add(new a5c(sd4Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new ht7(sd4Var4, looper));
        }
        arrayList.add(new ed1());
        arrayList.add(new c06(new rm0(context, (byte) 0)));
        return (qj0[]) arrayList.toArray(new qj0[0]);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:(2:10|11)|12|13|14|(12:(2:15|16)|23|24|25|26|27|28|29|30|31|32|(3:34|35|37))|17|18|19|20|21) */
    /* JADX WARN: Can't wrap try/catch for region: R(24:75|76|12|13|14|15|16|17|18|19|20|21|23|24|25|(2:26|27)|28|29|30|31|32|34|35|37) */
    /* JADX WARN: Can't wrap try/catch for region: R(28:3|(1:5)|6|7|8|9|10|11|12|13|14|(2:15|16)|17|18|19|20|21|23|24|25|26|27|28|29|30|31|32|(3:34|35|37)) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:(2:10|11)|(12:(2:15|16)|23|24|25|26|27|28|29|30|31|32|(3:34|35|37))|17|18|19|20|21) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x014a, code lost:
    
        r14 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0154, code lost:
    
        r9 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00c7, code lost:
    
        r14 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00d1, code lost:
    
        r9 = r14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(Context context, int i, r60 r60Var, Handler handler, sd4 sd4Var, ArrayList arrayList) {
        int i2;
        int i3;
        int i4;
        int i5;
        arrayList.add(new wz6(context, this.b, handler, sd4Var, r60Var));
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            try {
                i2 = size + 1;
            } catch (ClassNotFoundException unused) {
            }
            try {
                try {
                    try {
                        arrayList.add(size, (qj0) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class, Handler.class, h60.class, r60.class).newInstance(context, handler, sd4Var, r60Var));
                        b2e.f("DefaultRenderersFactory", "Loaded MidiRenderer.");
                    } catch (ClassNotFoundException unused2) {
                        size = i2;
                        i2 = size;
                        i3 = i2 + 1;
                        arrayList.add(i2, (qj0) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, h60.class, r60.class).newInstance(handler, sd4Var, r60Var));
                        b2e.f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                        i4 = i3 + 1;
                        arrayList.add(i3, (qj0) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, h60.class, r60.class).newInstance(handler, sd4Var, r60Var));
                        b2e.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                        try {
                            i5 = i4 + 1;
                        } catch (ClassNotFoundException unused3) {
                        }
                        try {
                            try {
                                arrayList.add(i4, (qj0) FfmpegAudioRenderer.class.getConstructor(Handler.class, h60.class, r60.class).newInstance(handler, sd4Var, r60Var));
                                b2e.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                            } catch (ClassNotFoundException unused4) {
                                i4 = i5;
                                i5 = i4;
                                Class<?> cls = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                                Object newInstance = cls.getConstructor(r60.class).newInstance(r60Var);
                                cls.getMethod("setEventHandlerAndListener", Handler.class, h60.class).invoke(newInstance, handler, sd4Var);
                                qj0 qj0Var = (qj0) cls.getMethod("build", null).invoke(newInstance, null);
                                qj0Var.getClass();
                                int i6 = i5 + 1;
                                arrayList.add(i5, qj0Var);
                                b2e.f("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                                arrayList.add(i6, (qj0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, h60.class, r60.class).newInstance(handler, sd4Var, r60Var));
                                b2e.f("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                                return;
                            }
                            Class<?> cls2 = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                            Object newInstance2 = cls2.getConstructor(r60.class).newInstance(r60Var);
                            cls2.getMethod("setEventHandlerAndListener", Handler.class, h60.class).invoke(newInstance2, handler, sd4Var);
                            qj0 qj0Var2 = (qj0) cls2.getMethod("build", null).invoke(newInstance2, null);
                            qj0Var2.getClass();
                            int i62 = i5 + 1;
                            arrayList.add(i5, qj0Var2);
                            b2e.f("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                            arrayList.add(i62, (qj0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, h60.class, r60.class).newInstance(handler, sd4Var, r60Var));
                            b2e.f("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                            return;
                        } catch (Exception e) {
                            fv3.f("Error instantiating IAMF extension", e);
                            return;
                        }
                    }
                    try {
                        try {
                            arrayList.add(i2, (qj0) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, h60.class, r60.class).newInstance(handler, sd4Var, r60Var));
                            b2e.f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                        } catch (ClassNotFoundException unused5) {
                            i2 = i3;
                            i3 = i2;
                            i4 = i3 + 1;
                            arrayList.add(i3, (qj0) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, h60.class, r60.class).newInstance(handler, sd4Var, r60Var));
                            b2e.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                            i5 = i4 + 1;
                            arrayList.add(i4, (qj0) FfmpegAudioRenderer.class.getConstructor(Handler.class, h60.class, r60.class).newInstance(handler, sd4Var, r60Var));
                            b2e.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                            Class<?> cls22 = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                            Object newInstance22 = cls22.getConstructor(r60.class).newInstance(r60Var);
                            cls22.getMethod("setEventHandlerAndListener", Handler.class, h60.class).invoke(newInstance22, handler, sd4Var);
                            qj0 qj0Var22 = (qj0) cls22.getMethod("build", null).invoke(newInstance22, null);
                            qj0Var22.getClass();
                            int i622 = i5 + 1;
                            arrayList.add(i5, qj0Var22);
                            b2e.f("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                            arrayList.add(i622, (qj0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, h60.class, r60.class).newInstance(handler, sd4Var, r60Var));
                            b2e.f("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                            return;
                        }
                        i5 = i4 + 1;
                        arrayList.add(i4, (qj0) FfmpegAudioRenderer.class.getConstructor(Handler.class, h60.class, r60.class).newInstance(handler, sd4Var, r60Var));
                        b2e.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                        Class<?> cls222 = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                        Object newInstance222 = cls222.getConstructor(r60.class).newInstance(r60Var);
                        cls222.getMethod("setEventHandlerAndListener", Handler.class, h60.class).invoke(newInstance222, handler, sd4Var);
                        qj0 qj0Var222 = (qj0) cls222.getMethod("build", null).invoke(newInstance222, null);
                        qj0Var222.getClass();
                        int i6222 = i5 + 1;
                        arrayList.add(i5, qj0Var222);
                        b2e.f("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                        try {
                            arrayList.add(i6222, (qj0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, h60.class, r60.class).newInstance(handler, sd4Var, r60Var));
                            b2e.f("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                            return;
                        } catch (ClassNotFoundException unused6) {
                            return;
                        } catch (Exception e2) {
                            fv3.f("Error instantiating MPEG-H extension", e2);
                            return;
                        }
                    } catch (Exception e3) {
                        fv3.f("Error instantiating FFmpeg extension", e3);
                        return;
                    }
                    i4 = i3 + 1;
                    arrayList.add(i3, (qj0) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, h60.class, r60.class).newInstance(handler, sd4Var, r60Var));
                    b2e.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                } catch (Exception e4) {
                    fv3.f("Error instantiating FLAC extension", e4);
                    return;
                }
                i3 = i2 + 1;
            } catch (Exception e5) {
                fv3.f("Error instantiating Opus extension", e5);
            }
        } catch (Exception e6) {
            fv3.f("Error instantiating MIDI extension", e6);
        }
    }

    public uf3 d(Context context) {
        return new u50(context, (byte) 2).b();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    public void e(Context context, int i, Handler handler, sd4 sd4Var, ArrayList arrayList) {
        char c;
        int i2;
        Class<?> cls = Integer.TYPE;
        Class<?> cls2 = Long.TYPE;
        l07 l07Var = new l07(context);
        l07Var.c = this.b;
        l07Var.d = (short) 5000;
        l07Var.e = handler;
        l07Var.f = sd4Var;
        l07Var.g = (byte) 50;
        tjf.q(!l07Var.b);
        Handler handler2 = l07Var.e;
        sd4 sd4Var2 = l07Var.f;
        tjf.q(handler2 != null ? sd4Var2 != null : sd4Var2 == null);
        l07Var.b = true;
        arrayList.add(new n07(l07Var));
        if (i != 0) {
            int size = arrayList.size();
            if (i == 2) {
                size--;
            }
            try {
                try {
                    c = 2;
                    try {
                        i2 = size + 1;
                        try {
                            arrayList.add(size, (qj0) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, m1d.class, cls).newInstance(5000L, handler, sd4Var, 50));
                            b2e.f("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                        } catch (ClassNotFoundException unused) {
                            size = i2;
                            i2 = size;
                            try {
                                Class<?> cls3 = Class.forName("androidx.media3.decoder.av1.Libdav1dVideoRenderer");
                                Class<?>[] clsArr = new Class[4];
                                clsArr[0] = cls2;
                                clsArr[1] = Handler.class;
                                clsArr[c] = m1d.class;
                                clsArr[3] = cls;
                                Constructor<?> constructor = cls3.getConstructor(clsArr);
                                Object[] objArr = new Object[4];
                                objArr[0] = 5000L;
                                objArr[1] = handler;
                                objArr[c] = sd4Var;
                                objArr[3] = 50;
                                qj0 qj0Var = (qj0) constructor.newInstance(objArr);
                                int i3 = i2 + 1;
                                try {
                                    arrayList.add(i2, qj0Var);
                                    b2e.f("DefaultRenderersFactory", "Loaded Libdav1dVideoRenderer.");
                                } catch (ClassNotFoundException unused2) {
                                    i2 = i3;
                                    i3 = i2;
                                    int i4 = ExperimentalFfmpegVideoRenderer.B0;
                                    Class[] clsArr2 = new Class[4];
                                    clsArr2[0] = cls2;
                                    clsArr2[1] = Handler.class;
                                    clsArr2[c] = m1d.class;
                                    clsArr2[3] = cls;
                                    Constructor constructor2 = ExperimentalFfmpegVideoRenderer.class.getConstructor(clsArr2);
                                    Object[] objArr2 = new Object[4];
                                    objArr2[0] = 5000L;
                                    objArr2[1] = handler;
                                    objArr2[c] = sd4Var;
                                    objArr2[3] = 50;
                                    arrayList.add(i3, (qj0) constructor2.newInstance(objArr2));
                                    b2e.f("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                                }
                                int i42 = ExperimentalFfmpegVideoRenderer.B0;
                                Class[] clsArr22 = new Class[4];
                                clsArr22[0] = cls2;
                                clsArr22[1] = Handler.class;
                                clsArr22[c] = m1d.class;
                                clsArr22[3] = cls;
                                Constructor constructor22 = ExperimentalFfmpegVideoRenderer.class.getConstructor(clsArr22);
                                Object[] objArr22 = new Object[4];
                                objArr22[0] = 5000L;
                                objArr22[1] = handler;
                                objArr22[c] = sd4Var;
                                objArr22[3] = 50;
                                arrayList.add(i3, (qj0) constructor22.newInstance(objArr22));
                                b2e.f("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                            } catch (Exception e) {
                                fv3.f("Error instantiating AV1 extension", e);
                                return;
                            }
                        }
                    } catch (ClassNotFoundException unused3) {
                    }
                } catch (ClassNotFoundException unused4) {
                    c = 2;
                }
                try {
                    Class<?> cls32 = Class.forName("androidx.media3.decoder.av1.Libdav1dVideoRenderer");
                    Class<?>[] clsArr3 = new Class[4];
                    clsArr3[0] = cls2;
                    clsArr3[1] = Handler.class;
                    clsArr3[c] = m1d.class;
                    clsArr3[3] = cls;
                    Constructor<?> constructor3 = cls32.getConstructor(clsArr3);
                    Object[] objArr3 = new Object[4];
                    objArr3[0] = 5000L;
                    objArr3[1] = handler;
                    objArr3[c] = sd4Var;
                    objArr3[3] = 50;
                    qj0 qj0Var2 = (qj0) constructor3.newInstance(objArr3);
                    int i32 = i2 + 1;
                    arrayList.add(i2, qj0Var2);
                    b2e.f("DefaultRenderersFactory", "Loaded Libdav1dVideoRenderer.");
                } catch (ClassNotFoundException unused5) {
                }
                try {
                    int i422 = ExperimentalFfmpegVideoRenderer.B0;
                    Class[] clsArr222 = new Class[4];
                    clsArr222[0] = cls2;
                    clsArr222[1] = Handler.class;
                    clsArr222[c] = m1d.class;
                    clsArr222[3] = cls;
                    Constructor constructor222 = ExperimentalFfmpegVideoRenderer.class.getConstructor(clsArr222);
                    Object[] objArr222 = new Object[4];
                    objArr222[0] = 5000L;
                    objArr222[1] = handler;
                    objArr222[c] = sd4Var;
                    objArr222[3] = 50;
                    arrayList.add(i32, (qj0) constructor222.newInstance(objArr222));
                    b2e.f("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                } catch (ClassNotFoundException unused6) {
                } catch (Exception e2) {
                    fv3.f("Error instantiating FFmpeg extension", e2);
                }
            } catch (Exception e3) {
                fv3.f("Error instantiating VP9 extension", e3);
            }
        }
    }
}
