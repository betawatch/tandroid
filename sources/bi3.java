// default package

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import java.lang.reflect.Constructor;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class bi3 implements cs9 {
    public final Context a;
    public final qa3 b;
    public boolean c = false;

    public bi3(Context context) {
        this.a = context;
        this.b = new qa3(context);
    }

    @Override // cs9
    public final void a(nj0 nj0Var) {
        byte b = nj0Var.b;
    }

    @Override // cs9
    public final nj0[] b(Handler handler, nd4 nd4Var, nd4 nd4Var2, nd4 nd4Var3, nd4 nd4Var4) {
        ArrayList arrayList = new ArrayList();
        e(this.a, this.c ? 1 : 0, handler, nd4Var, arrayList);
        Context context = this.a;
        c(this.a, this.c ? 1 : 0, d(context), handler, nd4Var2, arrayList);
        arrayList.add(new lpd(nd4Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new rt7(nd4Var4, looper));
        }
        arrayList.add(new ad1());
        arrayList.add(new yz5(new om0(context, (byte) 0)));
        return (nj0[]) arrayList.toArray(new nj0[0]);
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
    public void c(Context context, int i, p60 p60Var, Handler handler, nd4 nd4Var, ArrayList arrayList) {
        int i2;
        int i3;
        int i4;
        int i5;
        arrayList.add(new d07(context, this.b, handler, nd4Var, p60Var));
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
                        arrayList.add(size, (nj0) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class, Handler.class, f60.class, p60.class).newInstance(context, handler, nd4Var, p60Var));
                        rmf.f("DefaultRenderersFactory", "Loaded MidiRenderer.");
                    } catch (ClassNotFoundException unused2) {
                        size = i2;
                        i2 = size;
                        i3 = i2 + 1;
                        arrayList.add(i2, (nj0) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, f60.class, p60.class).newInstance(handler, nd4Var, p60Var));
                        rmf.f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                        i4 = i3 + 1;
                        arrayList.add(i3, (nj0) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, f60.class, p60.class).newInstance(handler, nd4Var, p60Var));
                        rmf.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                        try {
                            i5 = i4 + 1;
                        } catch (ClassNotFoundException unused3) {
                        }
                        try {
                            try {
                                arrayList.add(i4, (nj0) FfmpegAudioRenderer.class.getConstructor(Handler.class, f60.class, p60.class).newInstance(handler, nd4Var, p60Var));
                                rmf.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                            } catch (ClassNotFoundException unused4) {
                                i4 = i5;
                                i5 = i4;
                                Class<?> cls = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                                Object newInstance = cls.getConstructor(p60.class).newInstance(p60Var);
                                cls.getMethod("setEventHandlerAndListener", Handler.class, f60.class).invoke(newInstance, handler, nd4Var);
                                nj0 nj0Var = (nj0) cls.getMethod("build", null).invoke(newInstance, null);
                                nj0Var.getClass();
                                int i6 = i5 + 1;
                                arrayList.add(i5, nj0Var);
                                rmf.f("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                                arrayList.add(i6, (nj0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, f60.class, p60.class).newInstance(handler, nd4Var, p60Var));
                                rmf.f("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                                return;
                            }
                            Class<?> cls2 = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                            Object newInstance2 = cls2.getConstructor(p60.class).newInstance(p60Var);
                            cls2.getMethod("setEventHandlerAndListener", Handler.class, f60.class).invoke(newInstance2, handler, nd4Var);
                            nj0 nj0Var2 = (nj0) cls2.getMethod("build", null).invoke(newInstance2, null);
                            nj0Var2.getClass();
                            int i62 = i5 + 1;
                            arrayList.add(i5, nj0Var2);
                            rmf.f("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                            arrayList.add(i62, (nj0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, f60.class, p60.class).newInstance(handler, nd4Var, p60Var));
                            rmf.f("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                            return;
                        } catch (Exception e) {
                            bv3.e("Error instantiating IAMF extension", e);
                            return;
                        }
                    }
                    try {
                        try {
                            arrayList.add(i2, (nj0) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, f60.class, p60.class).newInstance(handler, nd4Var, p60Var));
                            rmf.f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                        } catch (ClassNotFoundException unused5) {
                            i2 = i3;
                            i3 = i2;
                            i4 = i3 + 1;
                            arrayList.add(i3, (nj0) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, f60.class, p60.class).newInstance(handler, nd4Var, p60Var));
                            rmf.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                            i5 = i4 + 1;
                            arrayList.add(i4, (nj0) FfmpegAudioRenderer.class.getConstructor(Handler.class, f60.class, p60.class).newInstance(handler, nd4Var, p60Var));
                            rmf.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                            Class<?> cls22 = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                            Object newInstance22 = cls22.getConstructor(p60.class).newInstance(p60Var);
                            cls22.getMethod("setEventHandlerAndListener", Handler.class, f60.class).invoke(newInstance22, handler, nd4Var);
                            nj0 nj0Var22 = (nj0) cls22.getMethod("build", null).invoke(newInstance22, null);
                            nj0Var22.getClass();
                            int i622 = i5 + 1;
                            arrayList.add(i5, nj0Var22);
                            rmf.f("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                            arrayList.add(i622, (nj0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, f60.class, p60.class).newInstance(handler, nd4Var, p60Var));
                            rmf.f("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                            return;
                        }
                        i5 = i4 + 1;
                        arrayList.add(i4, (nj0) FfmpegAudioRenderer.class.getConstructor(Handler.class, f60.class, p60.class).newInstance(handler, nd4Var, p60Var));
                        rmf.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                        Class<?> cls222 = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                        Object newInstance222 = cls222.getConstructor(p60.class).newInstance(p60Var);
                        cls222.getMethod("setEventHandlerAndListener", Handler.class, f60.class).invoke(newInstance222, handler, nd4Var);
                        nj0 nj0Var222 = (nj0) cls222.getMethod("build", null).invoke(newInstance222, null);
                        nj0Var222.getClass();
                        int i6222 = i5 + 1;
                        arrayList.add(i5, nj0Var222);
                        rmf.f("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                        try {
                            arrayList.add(i6222, (nj0) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, f60.class, p60.class).newInstance(handler, nd4Var, p60Var));
                            rmf.f("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                            return;
                        } catch (ClassNotFoundException unused6) {
                            return;
                        } catch (Exception e2) {
                            bv3.e("Error instantiating MPEG-H extension", e2);
                            return;
                        }
                    } catch (Exception e3) {
                        bv3.e("Error instantiating FFmpeg extension", e3);
                        return;
                    }
                    i4 = i3 + 1;
                    arrayList.add(i3, (nj0) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, f60.class, p60.class).newInstance(handler, nd4Var, p60Var));
                    rmf.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                } catch (Exception e4) {
                    bv3.e("Error instantiating FLAC extension", e4);
                    return;
                }
                i3 = i2 + 1;
            } catch (Exception e5) {
                bv3.e("Error instantiating Opus extension", e5);
            }
        } catch (Exception e6) {
            bv3.e("Error instantiating MIDI extension", e6);
        }
    }

    public of3 d(Context context) {
        return new s50(context, (byte) 2).b();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    public void e(Context context, int i, Handler handler, nd4 nd4Var, ArrayList arrayList) {
        char c;
        int i2;
        Class<?> cls = Integer.TYPE;
        Class<?> cls2 = Long.TYPE;
        s07 s07Var = new s07(context);
        s07Var.c = this.b;
        s07Var.d = (short) 5000;
        s07Var.e = handler;
        s07Var.f = nd4Var;
        s07Var.g = (byte) 50;
        i4h.q(!s07Var.b);
        Handler handler2 = s07Var.e;
        nd4 nd4Var2 = s07Var.f;
        i4h.q(handler2 != null ? nd4Var2 != null : nd4Var2 == null);
        s07Var.b = true;
        arrayList.add(new u07(s07Var));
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
                            arrayList.add(size, (nj0) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, dme.class, cls).newInstance(5000L, handler, nd4Var, 50));
                            rmf.f("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                        } catch (ClassNotFoundException unused) {
                            size = i2;
                            i2 = size;
                            try {
                                Class<?> cls3 = Class.forName("androidx.media3.decoder.av1.Libdav1dVideoRenderer");
                                Class<?>[] clsArr = new Class[4];
                                clsArr[0] = cls2;
                                clsArr[1] = Handler.class;
                                clsArr[c] = dme.class;
                                clsArr[3] = cls;
                                Constructor<?> constructor = cls3.getConstructor(clsArr);
                                Object[] objArr = new Object[4];
                                objArr[0] = 5000L;
                                objArr[1] = handler;
                                objArr[c] = nd4Var;
                                objArr[3] = 50;
                                nj0 nj0Var = (nj0) constructor.newInstance(objArr);
                                int i3 = i2 + 1;
                                try {
                                    arrayList.add(i2, nj0Var);
                                    rmf.f("DefaultRenderersFactory", "Loaded Libdav1dVideoRenderer.");
                                } catch (ClassNotFoundException unused2) {
                                    i2 = i3;
                                    i3 = i2;
                                    int i4 = ExperimentalFfmpegVideoRenderer.B0;
                                    Class[] clsArr2 = new Class[4];
                                    clsArr2[0] = cls2;
                                    clsArr2[1] = Handler.class;
                                    clsArr2[c] = dme.class;
                                    clsArr2[3] = cls;
                                    Constructor constructor2 = ExperimentalFfmpegVideoRenderer.class.getConstructor(clsArr2);
                                    Object[] objArr2 = new Object[4];
                                    objArr2[0] = 5000L;
                                    objArr2[1] = handler;
                                    objArr2[c] = nd4Var;
                                    objArr2[3] = 50;
                                    arrayList.add(i3, (nj0) constructor2.newInstance(objArr2));
                                    rmf.f("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                                }
                                int i42 = ExperimentalFfmpegVideoRenderer.B0;
                                Class[] clsArr22 = new Class[4];
                                clsArr22[0] = cls2;
                                clsArr22[1] = Handler.class;
                                clsArr22[c] = dme.class;
                                clsArr22[3] = cls;
                                Constructor constructor22 = ExperimentalFfmpegVideoRenderer.class.getConstructor(clsArr22);
                                Object[] objArr22 = new Object[4];
                                objArr22[0] = 5000L;
                                objArr22[1] = handler;
                                objArr22[c] = nd4Var;
                                objArr22[3] = 50;
                                arrayList.add(i3, (nj0) constructor22.newInstance(objArr22));
                                rmf.f("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                            } catch (Exception e) {
                                bv3.e("Error instantiating AV1 extension", e);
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
                    clsArr3[c] = dme.class;
                    clsArr3[3] = cls;
                    Constructor<?> constructor3 = cls32.getConstructor(clsArr3);
                    Object[] objArr3 = new Object[4];
                    objArr3[0] = 5000L;
                    objArr3[1] = handler;
                    objArr3[c] = nd4Var;
                    objArr3[3] = 50;
                    nj0 nj0Var2 = (nj0) constructor3.newInstance(objArr3);
                    int i32 = i2 + 1;
                    arrayList.add(i2, nj0Var2);
                    rmf.f("DefaultRenderersFactory", "Loaded Libdav1dVideoRenderer.");
                } catch (ClassNotFoundException unused5) {
                }
                try {
                    int i422 = ExperimentalFfmpegVideoRenderer.B0;
                    Class[] clsArr222 = new Class[4];
                    clsArr222[0] = cls2;
                    clsArr222[1] = Handler.class;
                    clsArr222[c] = dme.class;
                    clsArr222[3] = cls;
                    Constructor constructor222 = ExperimentalFfmpegVideoRenderer.class.getConstructor(clsArr222);
                    Object[] objArr222 = new Object[4];
                    objArr222[0] = 5000L;
                    objArr222[1] = handler;
                    objArr222[c] = nd4Var;
                    objArr222[3] = 50;
                    arrayList.add(i32, (nj0) constructor222.newInstance(objArr222));
                    rmf.f("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                } catch (ClassNotFoundException unused6) {
                } catch (Exception e2) {
                    bv3.e("Error instantiating FFmpeg extension", e2);
                }
            } catch (Exception e3) {
                bv3.e("Error instantiating VP9 extension", e3);
            }
        }
    }
}
