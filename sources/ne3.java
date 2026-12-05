// default package

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import java.lang.reflect.Constructor;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class ne3 {
    public final Context a;
    public final g43 b;
    public boolean c = false;

    public ne3(Context context) {
        this.a = context;
        this.b = new g43(context, (byte) 1);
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
    public void a(Context context, int i, v40 v40Var, Handler handler, o84 o84Var, ArrayList arrayList) {
        int i2;
        int i3;
        int i4;
        int i5;
        arrayList.add(new vq6(context, this.b, handler, o84Var, v40Var));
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
                        arrayList.add(size, (th0) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class, Handler.class, m40.class, v40.class).newInstance(context, handler, o84Var, v40Var));
                        qnd.e("DefaultRenderersFactory", "Loaded MidiRenderer.");
                    } catch (ClassNotFoundException unused2) {
                        size = i2;
                        i2 = size;
                        i3 = i2 + 1;
                        arrayList.add(i2, (th0) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, m40.class, v40.class).newInstance(handler, o84Var, v40Var));
                        qnd.e("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                        i4 = i3 + 1;
                        arrayList.add(i3, (th0) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, m40.class, v40.class).newInstance(handler, o84Var, v40Var));
                        qnd.e("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                        try {
                            i5 = i4 + 1;
                        } catch (ClassNotFoundException unused3) {
                        }
                        try {
                            try {
                                arrayList.add(i4, (th0) FfmpegAudioRenderer.class.getConstructor(Handler.class, m40.class, v40.class).newInstance(handler, o84Var, v40Var));
                                qnd.e("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                            } catch (ClassNotFoundException unused4) {
                                i4 = i5;
                                i5 = i4;
                                Class<?> cls = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                                Object newInstance = cls.getConstructor(v40.class).newInstance(v40Var);
                                cls.getMethod("setEventHandlerAndListener", Handler.class, m40.class).invoke(newInstance, handler, o84Var);
                                th0 th0Var = (th0) cls.getMethod("build", null).invoke(newInstance, null);
                                th0Var.getClass();
                                int i6 = i5 + 1;
                                arrayList.add(i5, th0Var);
                                qnd.e("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                                arrayList.add(i6, (th0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, m40.class, v40.class).newInstance(handler, o84Var, v40Var));
                                qnd.e("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                                return;
                            }
                            Class<?> cls2 = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                            Object newInstance2 = cls2.getConstructor(v40.class).newInstance(v40Var);
                            cls2.getMethod("setEventHandlerAndListener", Handler.class, m40.class).invoke(newInstance2, handler, o84Var);
                            th0 th0Var2 = (th0) cls2.getMethod("build", null).invoke(newInstance2, null);
                            th0Var2.getClass();
                            int i62 = i5 + 1;
                            arrayList.add(i5, th0Var2);
                            qnd.e("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                            arrayList.add(i62, (th0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, m40.class, v40.class).newInstance(handler, o84Var, v40Var));
                            qnd.e("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                            return;
                        } catch (Exception e) {
                            zt3.f("Error instantiating IAMF extension", e);
                            return;
                        }
                    }
                    try {
                        try {
                            arrayList.add(i2, (th0) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, m40.class, v40.class).newInstance(handler, o84Var, v40Var));
                            qnd.e("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                        } catch (ClassNotFoundException unused5) {
                            i2 = i3;
                            i3 = i2;
                            i4 = i3 + 1;
                            arrayList.add(i3, (th0) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, m40.class, v40.class).newInstance(handler, o84Var, v40Var));
                            qnd.e("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                            i5 = i4 + 1;
                            arrayList.add(i4, (th0) FfmpegAudioRenderer.class.getConstructor(Handler.class, m40.class, v40.class).newInstance(handler, o84Var, v40Var));
                            qnd.e("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                            Class<?> cls22 = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                            Object newInstance22 = cls22.getConstructor(v40.class).newInstance(v40Var);
                            cls22.getMethod("setEventHandlerAndListener", Handler.class, m40.class).invoke(newInstance22, handler, o84Var);
                            th0 th0Var22 = (th0) cls22.getMethod("build", null).invoke(newInstance22, null);
                            th0Var22.getClass();
                            int i622 = i5 + 1;
                            arrayList.add(i5, th0Var22);
                            qnd.e("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                            arrayList.add(i622, (th0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, m40.class, v40.class).newInstance(handler, o84Var, v40Var));
                            qnd.e("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                            return;
                        }
                        i5 = i4 + 1;
                        arrayList.add(i4, (th0) FfmpegAudioRenderer.class.getConstructor(Handler.class, m40.class, v40.class).newInstance(handler, o84Var, v40Var));
                        qnd.e("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                        Class<?> cls222 = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                        Object newInstance222 = cls222.getConstructor(v40.class).newInstance(v40Var);
                        cls222.getMethod("setEventHandlerAndListener", Handler.class, m40.class).invoke(newInstance222, handler, o84Var);
                        th0 th0Var222 = (th0) cls222.getMethod("build", null).invoke(newInstance222, null);
                        th0Var222.getClass();
                        int i6222 = i5 + 1;
                        arrayList.add(i5, th0Var222);
                        qnd.e("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                        try {
                            arrayList.add(i6222, (th0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, m40.class, v40.class).newInstance(handler, o84Var, v40Var));
                            qnd.e("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                            return;
                        } catch (ClassNotFoundException unused6) {
                            return;
                        } catch (Exception e2) {
                            zt3.f("Error instantiating MPEG-H extension", e2);
                            return;
                        }
                    } catch (Exception e3) {
                        zt3.f("Error instantiating FFmpeg extension", e3);
                        return;
                    }
                    i4 = i3 + 1;
                    arrayList.add(i3, (th0) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, m40.class, v40.class).newInstance(handler, o84Var, v40Var));
                    qnd.e("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                } catch (Exception e4) {
                    zt3.f("Error instantiating FLAC extension", e4);
                    return;
                }
                i3 = i2 + 1;
            } catch (Exception e5) {
                zt3.f("Error instantiating Opus extension", e5);
            }
        } catch (Exception e6) {
            zt3.f("Error instantiating MIDI extension", e6);
        }
    }

    public ic3 b(Context context) {
        return new a40(context, (byte) 2).b();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    public void c(Context context, int i, Handler handler, o84 o84Var, ArrayList arrayList) {
        char c;
        int i2;
        Class<?> cls = Integer.TYPE;
        Class<?> cls2 = Long.TYPE;
        kr6 kr6Var = new kr6(context);
        kr6Var.c = this.b;
        kr6Var.d = (short) 5000;
        kr6Var.e = handler;
        kr6Var.f = o84Var;
        kr6Var.g = (byte) 50;
        q4f.p(!kr6Var.b);
        Handler handler2 = kr6Var.e;
        o84 o84Var2 = kr6Var.f;
        q4f.p(handler2 != null ? o84Var2 != null : o84Var2 == null);
        kr6Var.b = true;
        arrayList.add(new mr6(kr6Var));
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
                            arrayList.add(size, (th0) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, mnc.class, cls).newInstance(5000L, handler, o84Var, 50));
                            qnd.e("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                        } catch (ClassNotFoundException unused) {
                            size = i2;
                            i2 = size;
                            try {
                                Class<?> cls3 = Class.forName("androidx.media3.decoder.av1.Libdav1dVideoRenderer");
                                Class<?>[] clsArr = new Class[4];
                                clsArr[0] = cls2;
                                clsArr[1] = Handler.class;
                                clsArr[c] = mnc.class;
                                clsArr[3] = cls;
                                Constructor<?> constructor = cls3.getConstructor(clsArr);
                                Object[] objArr = new Object[4];
                                objArr[0] = 5000L;
                                objArr[1] = handler;
                                objArr[c] = o84Var;
                                objArr[3] = 50;
                                th0 th0Var = (th0) constructor.newInstance(objArr);
                                int i3 = i2 + 1;
                                try {
                                    arrayList.add(i2, th0Var);
                                    qnd.e("DefaultRenderersFactory", "Loaded Libdav1dVideoRenderer.");
                                } catch (ClassNotFoundException unused2) {
                                    i2 = i3;
                                    i3 = i2;
                                    int i4 = ExperimentalFfmpegVideoRenderer.y0;
                                    Class[] clsArr2 = new Class[4];
                                    clsArr2[0] = cls2;
                                    clsArr2[1] = Handler.class;
                                    clsArr2[c] = mnc.class;
                                    clsArr2[3] = cls;
                                    Constructor constructor2 = ExperimentalFfmpegVideoRenderer.class.getConstructor(clsArr2);
                                    Object[] objArr2 = new Object[4];
                                    objArr2[0] = 5000L;
                                    objArr2[1] = handler;
                                    objArr2[c] = o84Var;
                                    objArr2[3] = 50;
                                    arrayList.add(i3, (th0) constructor2.newInstance(objArr2));
                                    qnd.e("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                                }
                                int i42 = ExperimentalFfmpegVideoRenderer.y0;
                                Class[] clsArr22 = new Class[4];
                                clsArr22[0] = cls2;
                                clsArr22[1] = Handler.class;
                                clsArr22[c] = mnc.class;
                                clsArr22[3] = cls;
                                Constructor constructor22 = ExperimentalFfmpegVideoRenderer.class.getConstructor(clsArr22);
                                Object[] objArr22 = new Object[4];
                                objArr22[0] = 5000L;
                                objArr22[1] = handler;
                                objArr22[c] = o84Var;
                                objArr22[3] = 50;
                                arrayList.add(i3, (th0) constructor22.newInstance(objArr22));
                                qnd.e("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                            } catch (Exception e) {
                                zt3.f("Error instantiating AV1 extension", e);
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
                    clsArr3[c] = mnc.class;
                    clsArr3[3] = cls;
                    Constructor<?> constructor3 = cls32.getConstructor(clsArr3);
                    Object[] objArr3 = new Object[4];
                    objArr3[0] = 5000L;
                    objArr3[1] = handler;
                    objArr3[c] = o84Var;
                    objArr3[3] = 50;
                    th0 th0Var2 = (th0) constructor3.newInstance(objArr3);
                    int i32 = i2 + 1;
                    arrayList.add(i2, th0Var2);
                    qnd.e("DefaultRenderersFactory", "Loaded Libdav1dVideoRenderer.");
                } catch (ClassNotFoundException unused5) {
                }
                try {
                    int i422 = ExperimentalFfmpegVideoRenderer.y0;
                    Class[] clsArr222 = new Class[4];
                    clsArr222[0] = cls2;
                    clsArr222[1] = Handler.class;
                    clsArr222[c] = mnc.class;
                    clsArr222[3] = cls;
                    Constructor constructor222 = ExperimentalFfmpegVideoRenderer.class.getConstructor(clsArr222);
                    Object[] objArr222 = new Object[4];
                    objArr222[0] = 5000L;
                    objArr222[1] = handler;
                    objArr222[c] = o84Var;
                    objArr222[3] = 50;
                    arrayList.add(i32, (th0) constructor222.newInstance(objArr222));
                    qnd.e("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                } catch (ClassNotFoundException unused6) {
                } catch (Exception e2) {
                    zt3.f("Error instantiating FFmpeg extension", e2);
                }
            } catch (Exception e3) {
                zt3.f("Error instantiating VP9 extension", e3);
            }
        }
    }

    public final th0[] d(Handler handler, o84 o84Var, o84 o84Var2, o84 o84Var3, o84 o84Var4) {
        ArrayList arrayList = new ArrayList();
        c(this.a, this.c ? 1 : 0, handler, o84Var, arrayList);
        Context context = this.a;
        a(this.a, this.c ? 1 : 0, b(context), handler, o84Var2, arrayList);
        arrayList.add(new htb(o84Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new qk7(o84Var4, looper));
        }
        arrayList.add(new db1());
        uk0 uk0Var = new uk0();
        context.getClass();
        uk0Var.a = context;
        arrayList.add(new vr5(uk0Var));
        return (th0[]) arrayList.toArray(new th0[0]);
    }
}
