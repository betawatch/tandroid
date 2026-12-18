// default package

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import java.lang.reflect.Constructor;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class gh3 implements qq9 {
    public final Context a;
    public final zk0 b;
    public boolean c = false;

    public gh3(Context context) {
        this.a = context;
        this.b = new zk0(context, false);
    }

    @Override // qq9
    public final void a(qi0 qi0Var) {
        byte b = qi0Var.b;
    }

    @Override // qq9
    public final qi0[] b(Handler handler, pc4 pc4Var, pc4 pc4Var2, pc4 pc4Var3, pc4 pc4Var4) {
        ArrayList arrayList = new ArrayList();
        e(this.a, this.c ? 1 : 0, handler, pc4Var, arrayList);
        Context context = this.a;
        c(this.a, this.c ? 1 : 0, d(context), handler, pc4Var2, arrayList);
        arrayList.add(new f4c(pc4Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new js7(pc4Var4, looper));
        }
        arrayList.add(new hc1());
        arrayList.add(new zy5(new rl0(context, (byte) 0)));
        return (qi0[]) arrayList.toArray(new qi0[0]);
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
    public void c(Context context, int i, r50 r50Var, Handler handler, pc4 pc4Var, ArrayList arrayList) {
        int i2;
        int i3;
        int i4;
        int i5;
        arrayList.add(new az6(context, this.b, handler, pc4Var, r50Var));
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
                        arrayList.add(size, (qi0) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class, Handler.class, h50.class, r50.class).newInstance(context, handler, pc4Var, r50Var));
                        v0e.f("DefaultRenderersFactory", "Loaded MidiRenderer.");
                    } catch (ClassNotFoundException unused2) {
                        size = i2;
                        i2 = size;
                        i3 = i2 + 1;
                        arrayList.add(i2, (qi0) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, h50.class, r50.class).newInstance(handler, pc4Var, r50Var));
                        v0e.f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                        i4 = i3 + 1;
                        arrayList.add(i3, (qi0) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, h50.class, r50.class).newInstance(handler, pc4Var, r50Var));
                        v0e.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                        try {
                            i5 = i4 + 1;
                        } catch (ClassNotFoundException unused3) {
                        }
                        try {
                            try {
                                arrayList.add(i4, (qi0) FfmpegAudioRenderer.class.getConstructor(Handler.class, h50.class, r50.class).newInstance(handler, pc4Var, r50Var));
                                v0e.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                            } catch (ClassNotFoundException unused4) {
                                i4 = i5;
                                i5 = i4;
                                Class<?> cls = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                                Object newInstance = cls.getConstructor(r50.class).newInstance(r50Var);
                                cls.getMethod("setEventHandlerAndListener", Handler.class, h50.class).invoke(newInstance, handler, pc4Var);
                                qi0 qi0Var = (qi0) cls.getMethod("build", null).invoke(newInstance, null);
                                qi0Var.getClass();
                                int i6 = i5 + 1;
                                arrayList.add(i5, qi0Var);
                                v0e.f("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                                arrayList.add(i6, (qi0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, h50.class, r50.class).newInstance(handler, pc4Var, r50Var));
                                v0e.f("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                                return;
                            }
                            Class<?> cls2 = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                            Object newInstance2 = cls2.getConstructor(r50.class).newInstance(r50Var);
                            cls2.getMethod("setEventHandlerAndListener", Handler.class, h50.class).invoke(newInstance2, handler, pc4Var);
                            qi0 qi0Var2 = (qi0) cls2.getMethod("build", null).invoke(newInstance2, null);
                            qi0Var2.getClass();
                            int i62 = i5 + 1;
                            arrayList.add(i5, qi0Var2);
                            v0e.f("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                            arrayList.add(i62, (qi0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, h50.class, r50.class).newInstance(handler, pc4Var, r50Var));
                            v0e.f("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                            return;
                        } catch (Exception e) {
                            au3.f("Error instantiating IAMF extension", e);
                            return;
                        }
                    }
                    try {
                        try {
                            arrayList.add(i2, (qi0) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, h50.class, r50.class).newInstance(handler, pc4Var, r50Var));
                            v0e.f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                        } catch (ClassNotFoundException unused5) {
                            i2 = i3;
                            i3 = i2;
                            i4 = i3 + 1;
                            arrayList.add(i3, (qi0) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, h50.class, r50.class).newInstance(handler, pc4Var, r50Var));
                            v0e.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                            i5 = i4 + 1;
                            arrayList.add(i4, (qi0) FfmpegAudioRenderer.class.getConstructor(Handler.class, h50.class, r50.class).newInstance(handler, pc4Var, r50Var));
                            v0e.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                            Class<?> cls22 = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                            Object newInstance22 = cls22.getConstructor(r50.class).newInstance(r50Var);
                            cls22.getMethod("setEventHandlerAndListener", Handler.class, h50.class).invoke(newInstance22, handler, pc4Var);
                            qi0 qi0Var22 = (qi0) cls22.getMethod("build", null).invoke(newInstance22, null);
                            qi0Var22.getClass();
                            int i622 = i5 + 1;
                            arrayList.add(i5, qi0Var22);
                            v0e.f("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                            arrayList.add(i622, (qi0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, h50.class, r50.class).newInstance(handler, pc4Var, r50Var));
                            v0e.f("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                            return;
                        }
                        i5 = i4 + 1;
                        arrayList.add(i4, (qi0) FfmpegAudioRenderer.class.getConstructor(Handler.class, h50.class, r50.class).newInstance(handler, pc4Var, r50Var));
                        v0e.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                        Class<?> cls222 = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                        Object newInstance222 = cls222.getConstructor(r50.class).newInstance(r50Var);
                        cls222.getMethod("setEventHandlerAndListener", Handler.class, h50.class).invoke(newInstance222, handler, pc4Var);
                        qi0 qi0Var222 = (qi0) cls222.getMethod("build", null).invoke(newInstance222, null);
                        qi0Var222.getClass();
                        int i6222 = i5 + 1;
                        arrayList.add(i5, qi0Var222);
                        v0e.f("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                        try {
                            arrayList.add(i6222, (qi0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, h50.class, r50.class).newInstance(handler, pc4Var, r50Var));
                            v0e.f("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                            return;
                        } catch (ClassNotFoundException unused6) {
                            return;
                        } catch (Exception e2) {
                            au3.f("Error instantiating MPEG-H extension", e2);
                            return;
                        }
                    } catch (Exception e3) {
                        au3.f("Error instantiating FFmpeg extension", e3);
                        return;
                    }
                    i4 = i3 + 1;
                    arrayList.add(i3, (qi0) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, h50.class, r50.class).newInstance(handler, pc4Var, r50Var));
                    v0e.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                } catch (Exception e4) {
                    au3.f("Error instantiating FLAC extension", e4);
                    return;
                }
                i3 = i2 + 1;
            } catch (Exception e5) {
                au3.f("Error instantiating Opus extension", e5);
            }
        } catch (Exception e6) {
            au3.f("Error instantiating MIDI extension", e6);
        }
    }

    public te3 d(Context context) {
        return new u40(context, (byte) 2).b();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    public void e(Context context, int i, Handler handler, pc4 pc4Var, ArrayList arrayList) {
        char c;
        int i2;
        Class<?> cls = Integer.TYPE;
        Class<?> cls2 = Long.TYPE;
        pz6 pz6Var = new pz6(context);
        pz6Var.c = this.b;
        pz6Var.d = (short) 5000;
        pz6Var.e = handler;
        pz6Var.f = pc4Var;
        pz6Var.g = (byte) 50;
        nif.q(!pz6Var.b);
        Handler handler2 = pz6Var.e;
        pc4 pc4Var2 = pz6Var.f;
        nif.q(handler2 != null ? pc4Var2 != null : pc4Var2 == null);
        pz6Var.b = true;
        arrayList.add(new rz6(pz6Var));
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
                            arrayList.add(size, (qi0) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, n0d.class, cls).newInstance(5000L, handler, pc4Var, 50));
                            v0e.f("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                        } catch (ClassNotFoundException unused) {
                            size = i2;
                            i2 = size;
                            try {
                                Class<?> cls3 = Class.forName("androidx.media3.decoder.av1.Libdav1dVideoRenderer");
                                Class<?>[] clsArr = new Class[4];
                                clsArr[0] = cls2;
                                clsArr[1] = Handler.class;
                                clsArr[c] = n0d.class;
                                clsArr[3] = cls;
                                Constructor<?> constructor = cls3.getConstructor(clsArr);
                                Object[] objArr = new Object[4];
                                objArr[0] = 5000L;
                                objArr[1] = handler;
                                objArr[c] = pc4Var;
                                objArr[3] = 50;
                                qi0 qi0Var = (qi0) constructor.newInstance(objArr);
                                int i3 = i2 + 1;
                                try {
                                    arrayList.add(i2, qi0Var);
                                    v0e.f("DefaultRenderersFactory", "Loaded Libdav1dVideoRenderer.");
                                } catch (ClassNotFoundException unused2) {
                                    i2 = i3;
                                    i3 = i2;
                                    int i4 = ExperimentalFfmpegVideoRenderer.B0;
                                    Class[] clsArr2 = new Class[4];
                                    clsArr2[0] = cls2;
                                    clsArr2[1] = Handler.class;
                                    clsArr2[c] = n0d.class;
                                    clsArr2[3] = cls;
                                    Constructor constructor2 = ExperimentalFfmpegVideoRenderer.class.getConstructor(clsArr2);
                                    Object[] objArr2 = new Object[4];
                                    objArr2[0] = 5000L;
                                    objArr2[1] = handler;
                                    objArr2[c] = pc4Var;
                                    objArr2[3] = 50;
                                    arrayList.add(i3, (qi0) constructor2.newInstance(objArr2));
                                    v0e.f("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                                }
                                int i42 = ExperimentalFfmpegVideoRenderer.B0;
                                Class[] clsArr22 = new Class[4];
                                clsArr22[0] = cls2;
                                clsArr22[1] = Handler.class;
                                clsArr22[c] = n0d.class;
                                clsArr22[3] = cls;
                                Constructor constructor22 = ExperimentalFfmpegVideoRenderer.class.getConstructor(clsArr22);
                                Object[] objArr22 = new Object[4];
                                objArr22[0] = 5000L;
                                objArr22[1] = handler;
                                objArr22[c] = pc4Var;
                                objArr22[3] = 50;
                                arrayList.add(i3, (qi0) constructor22.newInstance(objArr22));
                                v0e.f("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                            } catch (Exception e) {
                                au3.f("Error instantiating AV1 extension", e);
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
                    clsArr3[c] = n0d.class;
                    clsArr3[3] = cls;
                    Constructor<?> constructor3 = cls32.getConstructor(clsArr3);
                    Object[] objArr3 = new Object[4];
                    objArr3[0] = 5000L;
                    objArr3[1] = handler;
                    objArr3[c] = pc4Var;
                    objArr3[3] = 50;
                    qi0 qi0Var2 = (qi0) constructor3.newInstance(objArr3);
                    int i32 = i2 + 1;
                    arrayList.add(i2, qi0Var2);
                    v0e.f("DefaultRenderersFactory", "Loaded Libdav1dVideoRenderer.");
                } catch (ClassNotFoundException unused5) {
                }
                try {
                    int i422 = ExperimentalFfmpegVideoRenderer.B0;
                    Class[] clsArr222 = new Class[4];
                    clsArr222[0] = cls2;
                    clsArr222[1] = Handler.class;
                    clsArr222[c] = n0d.class;
                    clsArr222[3] = cls;
                    Constructor constructor222 = ExperimentalFfmpegVideoRenderer.class.getConstructor(clsArr222);
                    Object[] objArr222 = new Object[4];
                    objArr222[0] = 5000L;
                    objArr222[1] = handler;
                    objArr222[c] = pc4Var;
                    objArr222[3] = 50;
                    arrayList.add(i32, (qi0) constructor222.newInstance(objArr222));
                    v0e.f("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                } catch (ClassNotFoundException unused6) {
                } catch (Exception e2) {
                    au3.f("Error instantiating FFmpeg extension", e2);
                }
            } catch (Exception e3) {
                au3.f("Error instantiating VP9 extension", e3);
            }
        }
    }
}
