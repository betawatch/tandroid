// default package

import android.graphics.Typeface;
import android.os.Debug;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.time.FastDateFormat;
import org.telegram.messenger.video.MediaCodecVideoConvertor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bg4 {
    public static boolean j = false;
    public static volatile bg4 k;
    public static long l;
    public OutputStreamWriter a;
    public FastDateFormat b;
    public FastDateFormat c;
    public sr3 d;
    public File e;
    public File f;
    public boolean g;
    public OutputStreamWriter h;
    public File i;

    public static void a() {
        File[] listFiles;
        h();
        File Q0 = bm.Q0();
        if (Q0 == null || (listFiles = Q0.listFiles()) == null) {
            return;
        }
        for (File file : listFiles) {
            if ((j().e == null || !file.getAbsolutePath().equals(j().e.getAbsolutePath())) && (j().f == null || !file.getAbsolutePath().equals(j().f.getAbsolutePath()))) {
                j();
                file.delete();
            }
        }
    }

    public static void b(String str) {
        if (o21.a) {
            h();
            Log.d("tmessages", str);
            if (j().a != null) {
                j().d.b(new ix2(str, (byte) 4));
            }
        }
    }

    public static void c(boolean z) {
        if (z || System.currentTimeMillis() - l >= 30000) {
            l = System.currentTimeMillis();
            try {
                Debug.dumpHprofData(new File(bm.Q0(), j().b.format(System.currentTimeMillis()) + "_heap.hprof").getAbsolutePath());
            } catch (Exception e) {
                g(e, true);
            }
        }
    }

    public static void d(String str) {
        if (o21.a) {
            h();
            Log.e("tmessages", str);
            if (j().a != null) {
                j().d.b(new ix2(str, (byte) 3));
            }
        }
    }

    public static void e(String str, Throwable th) {
        if (o21.a) {
            h();
            Log.e("tmessages", str, th);
            if (j().a != null) {
                j().d.b(new z24(str, th, (byte) 21));
            }
        }
    }

    public static void f(Throwable th) {
        g(th, true);
    }

    public static void g(Throwable th, boolean z) {
        if (o21.a) {
            if (!(th instanceof InterruptedException) && !(th instanceof MediaCodecVideoConvertor.ConversionCanceledException) && !(th instanceof ag4) && z) {
                Typeface typeface = bm.a;
                a.a(th);
            }
            byte b = 0;
            if (th.getMessage() != null && th.getMessage().contains("disk image is malformed") && !j) {
                b("copy malformed files");
                j = true;
                File file = new File(a.h(), "malformed_database/");
                file.mkdirs();
                zl7 a0 = zl7.a0(dlc.t0);
                ArrayList arrayList = new ArrayList();
                arrayList.add(a0.c);
                arrayList.add(a0.d);
                arrayList.add(a0.e);
                for (int i = 0; i < arrayList.size(); i++) {
                    try {
                        bm.E((File) arrayList.get(i), new File(file, ((File) arrayList.get(i)).getName()));
                    } catch (IOException e) {
                        g(e, true);
                    }
                }
            }
            h();
            th.printStackTrace();
            if (j().a != null) {
                j().d.b(new zf4(th, b));
            } else {
                th.printStackTrace();
            }
        }
    }

    public static void h() {
        j().k();
    }

    public static void i(Throwable th, boolean z) {
        if (o21.a) {
            if (th instanceof OutOfMemoryError) {
                j();
                c(false);
            }
            if (z && !(th instanceof InterruptedException) && !(th instanceof MediaCodecVideoConvertor.ConversionCanceledException) && !(th instanceof ag4)) {
                Typeface typeface = bm.a;
                a.a(th);
            }
            h();
            th.printStackTrace();
            if (j().a != null) {
                j().d.b(new zf4(th, (byte) 1));
            } else {
                th.printStackTrace();
            }
        }
    }

    public static bg4 j() {
        bg4 bg4Var;
        bg4 bg4Var2 = k;
        if (bg4Var2 != null) {
            return bg4Var2;
        }
        synchronized (bg4.class) {
            bg4Var = k;
            if (bg4Var == null) {
                bg4Var = new bg4();
                bg4Var.a = null;
                bg4Var.b = null;
                bg4Var.c = null;
                bg4Var.d = null;
                bg4Var.e = null;
                bg4Var.f = null;
                bg4Var.h = null;
                bg4Var.i = null;
                k = bg4Var;
                if (o21.a) {
                    bg4Var.k();
                }
            }
        }
        return bg4Var;
    }

    public static void l(String str) {
        if (o21.a) {
            h();
            Log.w("tmessages", str);
            if (j().a != null) {
                j().d.b(new ix2(str, (byte) 2));
            }
        }
    }

    public final void k() {
        File Q0;
        if (this.g) {
            return;
        }
        Locale locale = Locale.US;
        this.b = FastDateFormat.getInstance("dd_MM_yyyy_HH_mm_ss.SSS", locale);
        FastDateFormat fastDateFormat = FastDateFormat.getInstance("dd_MM_yyyy_HH_mm_ss", locale);
        this.c = fastDateFormat;
        String format = fastDateFormat.format(System.currentTimeMillis());
        try {
            Q0 = bm.Q0();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (Q0 == null) {
            return;
        }
        this.e = new File(Q0, format + ".txt");
        this.i = new File(Q0, format + "_mtproto.txt");
        try {
            this.d = new sr3("logQueue");
            this.e.createNewFile();
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(this.e));
            this.a = outputStreamWriter;
            outputStreamWriter.write("-----start log " + format + "-----\n");
            this.a.flush();
            OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(this.i));
            this.h = outputStreamWriter2;
            outputStreamWriter2.write("-----start log " + format + "-----\n");
            this.h.flush();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.g = true;
    }
}
