// default package

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import java.lang.reflect.Constructor;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class hf3 implements xi9 {
    public final Context a;
    public final sl0 b;
    public boolean c = false;

    public hf3(Context context) {
        this.a = context;
        this.b = new sl0(context, false);
    }

    @Override // xi9
    public final void a(ui0 ui0Var) {
        byte b = ui0Var.b;
    }

    @Override // xi9
    public final ui0[] b(Handler handler, y94 y94Var, y94 y94Var2, y94 y94Var3, y94 y94Var4) {
        ArrayList arrayList = new ArrayList();
        e(this.a, this.c ? 1 : 0, handler, y94Var, arrayList);
        Context context = this.a;
        c(this.a, this.c ? 1 : 0, d(context), handler, y94Var2, arrayList);
        arrayList.add(new xge(y94Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new om7(y94Var4, looper));
        }
        arrayList.add(new sb1());
        sl0 sl0Var = new sl0();
        context.getClass();
        sl0Var.a = context;
        arrayList.add(new iu5(sl0Var));
        return (ui0[]) arrayList.toArray(new ui0[0]);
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
    public void c(Context context, int i, a60 a60Var, Handler handler, y94 y94Var, ArrayList arrayList) {
        int i2;
        int i3;
        int i4;
        int i5;
        arrayList.add(new ft6(context, this.b, handler, y94Var, a60Var));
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
                        arrayList.add(size, (ui0) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class, Handler.class, q50.class, a60.class).newInstance(context, handler, y94Var, a60Var));
                        cdg.f("DefaultRenderersFactory", "Loaded MidiRenderer.");
                    } catch (ClassNotFoundException unused2) {
                        size = i2;
                        i2 = size;
                        i3 = i2 + 1;
                        arrayList.add(i2, (ui0) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, q50.class, a60.class).newInstance(handler, y94Var, a60Var));
                        cdg.f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                        i4 = i3 + 1;
                        arrayList.add(i3, (ui0) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, q50.class, a60.class).newInstance(handler, y94Var, a60Var));
                        cdg.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                        try {
                            i5 = i4 + 1;
                        } catch (ClassNotFoundException unused3) {
                        }
                        try {
                            try {
                                arrayList.add(i4, (ui0) FfmpegAudioRenderer.class.getConstructor(Handler.class, q50.class, a60.class).newInstance(handler, y94Var, a60Var));
                                cdg.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                            } catch (ClassNotFoundException unused4) {
                                i4 = i5;
                                i5 = i4;
                                Class<?> cls = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                                Object newInstance = cls.getConstructor(a60.class).newInstance(a60Var);
                                cls.getMethod("setEventHandlerAndListener", Handler.class, q50.class).invoke(newInstance, handler, y94Var);
                                ui0 ui0Var = (ui0) cls.getMethod("build", null).invoke(newInstance, null);
                                ui0Var.getClass();
                                int i6 = i5 + 1;
                                arrayList.add(i5, ui0Var);
                                cdg.f("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                                arrayList.add(i6, (ui0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, q50.class, a60.class).newInstance(handler, y94Var, a60Var));
                                cdg.f("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                                return;
                            }
                            Class<?> cls2 = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                            Object newInstance2 = cls2.getConstructor(a60.class).newInstance(a60Var);
                            cls2.getMethod("setEventHandlerAndListener", Handler.class, q50.class).invoke(newInstance2, handler, y94Var);
                            ui0 ui0Var2 = (ui0) cls2.getMethod("build", null).invoke(newInstance2, null);
                            ui0Var2.getClass();
                            int i62 = i5 + 1;
                            arrayList.add(i5, ui0Var2);
                            cdg.f("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                            arrayList.add(i62, (ui0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, q50.class, a60.class).newInstance(handler, y94Var, a60Var));
                            cdg.f("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                            return;
                        } catch (Exception e) {
                            as3.e("Error instantiating IAMF extension", e);
                            return;
                        }
                    }
                    try {
                        try {
                            arrayList.add(i2, (ui0) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, q50.class, a60.class).newInstance(handler, y94Var, a60Var));
                            cdg.f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                        } catch (ClassNotFoundException unused5) {
                            i2 = i3;
                            i3 = i2;
                            i4 = i3 + 1;
                            arrayList.add(i3, (ui0) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, q50.class, a60.class).newInstance(handler, y94Var, a60Var));
                            cdg.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                            i5 = i4 + 1;
                            arrayList.add(i4, (ui0) FfmpegAudioRenderer.class.getConstructor(Handler.class, q50.class, a60.class).newInstance(handler, y94Var, a60Var));
                            cdg.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                            Class<?> cls22 = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                            Object newInstance22 = cls22.getConstructor(a60.class).newInstance(a60Var);
                            cls22.getMethod("setEventHandlerAndListener", Handler.class, q50.class).invoke(newInstance22, handler, y94Var);
                            ui0 ui0Var22 = (ui0) cls22.getMethod("build", null).invoke(newInstance22, null);
                            ui0Var22.getClass();
                            int i622 = i5 + 1;
                            arrayList.add(i5, ui0Var22);
                            cdg.f("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                            arrayList.add(i622, (ui0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, q50.class, a60.class).newInstance(handler, y94Var, a60Var));
                            cdg.f("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                            return;
                        }
                        i5 = i4 + 1;
                        arrayList.add(i4, (ui0) FfmpegAudioRenderer.class.getConstructor(Handler.class, q50.class, a60.class).newInstance(handler, y94Var, a60Var));
                        cdg.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                        Class<?> cls222 = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                        Object newInstance222 = cls222.getConstructor(a60.class).newInstance(a60Var);
                        cls222.getMethod("setEventHandlerAndListener", Handler.class, q50.class).invoke(newInstance222, handler, y94Var);
                        ui0 ui0Var222 = (ui0) cls222.getMethod("build", null).invoke(newInstance222, null);
                        ui0Var222.getClass();
                        int i6222 = i5 + 1;
                        arrayList.add(i5, ui0Var222);
                        cdg.f("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                        try {
                            arrayList.add(i6222, (ui0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, q50.class, a60.class).newInstance(handler, y94Var, a60Var));
                            cdg.f("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                            return;
                        } catch (ClassNotFoundException unused6) {
                            return;
                        } catch (Exception e2) {
                            as3.e("Error instantiating MPEG-H extension", e2);
                            return;
                        }
                    } catch (Exception e3) {
                        as3.e("Error instantiating FFmpeg extension", e3);
                        return;
                    }
                    i4 = i3 + 1;
                    arrayList.add(i3, (ui0) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, q50.class, a60.class).newInstance(handler, y94Var, a60Var));
                    cdg.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                } catch (Exception e4) {
                    as3.e("Error instantiating FLAC extension", e4);
                    return;
                }
                i3 = i2 + 1;
            } catch (Exception e5) {
                as3.e("Error instantiating Opus extension", e5);
            }
        } catch (Exception e6) {
            as3.e("Error instantiating MIDI extension", e6);
        }
    }

    public rc3 d(Context context) {
        return new d50(context, (byte) 2).b();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    public void e(Context context, int i, Handler handler, y94 y94Var, ArrayList arrayList) {
        char c;
        int i2;
        Class<?> cls = Integer.TYPE;
        Class<?> cls2 = Long.TYPE;
        ut6 ut6Var = new ut6(context);
        ut6Var.c = this.b;
        ut6Var.d = (short) 5000;
        ut6Var.e = handler;
        ut6Var.f = y94Var;
        ut6Var.g = (byte) 50;
        evh.q(!ut6Var.b);
        Handler handler2 = ut6Var.e;
        y94 y94Var2 = ut6Var.f;
        evh.q(handler2 != null ? y94Var2 != null : y94Var2 == null);
        ut6Var.b = true;
        arrayList.add(new wt6(ut6Var));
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
                            arrayList.add(size, (ui0) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, pcf.class, cls).newInstance(5000L, handler, y94Var, 50));
                            cdg.f("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                        } catch (ClassNotFoundException unused) {
                            size = i2;
                            i2 = size;
                            try {
                                Class<?> cls3 = Class.forName("androidx.media3.decoder.av1.Libdav1dVideoRenderer");
                                Class<?>[] clsArr = new Class[4];
                                clsArr[0] = cls2;
                                clsArr[1] = Handler.class;
                                clsArr[c] = pcf.class;
                                clsArr[3] = cls;
                                Constructor<?> constructor = cls3.getConstructor(clsArr);
                                Object[] objArr = new Object[4];
                                objArr[0] = 5000L;
                                objArr[1] = handler;
                                objArr[c] = y94Var;
                                objArr[3] = 50;
                                ui0 ui0Var = (ui0) constructor.newInstance(objArr);
                                int i3 = i2 + 1;
                                try {
                                    arrayList.add(i2, ui0Var);
                                    cdg.f("DefaultRenderersFactory", "Loaded Libdav1dVideoRenderer.");
                                } catch (ClassNotFoundException unused2) {
                                    i2 = i3;
                                    i3 = i2;
                                    int i4 = ExperimentalFfmpegVideoRenderer.B0;
                                    Class[] clsArr2 = new Class[4];
                                    clsArr2[0] = cls2;
                                    clsArr2[1] = Handler.class;
                                    clsArr2[c] = pcf.class;
                                    clsArr2[3] = cls;
                                    Constructor constructor2 = ExperimentalFfmpegVideoRenderer.class.getConstructor(clsArr2);
                                    Object[] objArr2 = new Object[4];
                                    objArr2[0] = 5000L;
                                    objArr2[1] = handler;
                                    objArr2[c] = y94Var;
                                    objArr2[3] = 50;
                                    arrayList.add(i3, (ui0) constructor2.newInstance(objArr2));
                                    cdg.f("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                                }
                                int i42 = ExperimentalFfmpegVideoRenderer.B0;
                                Class[] clsArr22 = new Class[4];
                                clsArr22[0] = cls2;
                                clsArr22[1] = Handler.class;
                                clsArr22[c] = pcf.class;
                                clsArr22[3] = cls;
                                Constructor constructor22 = ExperimentalFfmpegVideoRenderer.class.getConstructor(clsArr22);
                                Object[] objArr22 = new Object[4];
                                objArr22[0] = 5000L;
                                objArr22[1] = handler;
                                objArr22[c] = y94Var;
                                objArr22[3] = 50;
                                arrayList.add(i3, (ui0) constructor22.newInstance(objArr22));
                                cdg.f("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                            } catch (Exception e) {
                                as3.e("Error instantiating AV1 extension", e);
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
                    clsArr3[c] = pcf.class;
                    clsArr3[3] = cls;
                    Constructor<?> constructor3 = cls32.getConstructor(clsArr3);
                    Object[] objArr3 = new Object[4];
                    objArr3[0] = 5000L;
                    objArr3[1] = handler;
                    objArr3[c] = y94Var;
                    objArr3[3] = 50;
                    ui0 ui0Var2 = (ui0) constructor3.newInstance(objArr3);
                    int i32 = i2 + 1;
                    arrayList.add(i2, ui0Var2);
                    cdg.f("DefaultRenderersFactory", "Loaded Libdav1dVideoRenderer.");
                } catch (ClassNotFoundException unused5) {
                }
                try {
                    int i422 = ExperimentalFfmpegVideoRenderer.B0;
                    Class[] clsArr222 = new Class[4];
                    clsArr222[0] = cls2;
                    clsArr222[1] = Handler.class;
                    clsArr222[c] = pcf.class;
                    clsArr222[3] = cls;
                    Constructor constructor222 = ExperimentalFfmpegVideoRenderer.class.getConstructor(clsArr222);
                    Object[] objArr222 = new Object[4];
                    objArr222[0] = 5000L;
                    objArr222[1] = handler;
                    objArr222[c] = y94Var;
                    objArr222[3] = 50;
                    arrayList.add(i32, (ui0) constructor222.newInstance(objArr222));
                    cdg.f("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                } catch (ClassNotFoundException unused6) {
                } catch (Exception e2) {
                    as3.e("Error instantiating FFmpeg extension", e2);
                }
            } catch (Exception e3) {
                as3.e("Error instantiating VP9 extension", e3);
            }
        }
    }
}
