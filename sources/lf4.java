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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lf4 {
    public static boolean j = false;
    public static volatile lf4 k;
    public static long l;
    public OutputStreamWriter a;
    public FastDateFormat b;
    public FastDateFormat c;
    public cr3 d;
    public File e;
    public File f;
    public boolean g;
    public OutputStreamWriter h;
    public File i;

    public static void a() {
        File[] listFiles;
        h();
        File Q0 = am.Q0();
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
                j().d.b(new vw2(str, (byte) 4));
            }
        }
    }

    public static void c(boolean z) {
        if (z || System.currentTimeMillis() - l >= 30000) {
            l = System.currentTimeMillis();
            try {
                Debug.dumpHprofData(new File(am.Q0(), j().b.format(System.currentTimeMillis()) + "_heap.hprof").getAbsolutePath());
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
                j().d.b(new vw2(str, (byte) 3));
            }
        }
    }

    public static void e(String str, Throwable th) {
        if (o21.a) {
            h();
            Log.e("tmessages", str, th);
            if (j().a != null) {
                j().d.b(new g04(str, th, (byte) 23));
            }
        }
    }

    public static void f(Throwable th) {
        g(th, true);
    }

    public static void g(Throwable th, boolean z) {
        if (o21.a) {
            if (!(th instanceof InterruptedException) && !(th instanceof MediaCodecVideoConvertor.ConversionCanceledException) && !(th instanceof kf4) && z) {
                Typeface typeface = am.a;
                a.a(th);
            }
            byte b = 0;
            if (th.getMessage() != null && th.getMessage().contains("disk image is malformed") && !j) {
                b("copy malformed files");
                j = true;
                File file = new File(a.h(), "malformed_database/");
                file.mkdirs();
                zk7 a0 = zk7.a0(djc.t0);
                ArrayList arrayList = new ArrayList();
                arrayList.add(a0.c);
                arrayList.add(a0.d);
                arrayList.add(a0.e);
                for (int i = 0; i < arrayList.size(); i++) {
                    try {
                        am.E((File) arrayList.get(i), new File(file, ((File) arrayList.get(i)).getName()));
                    } catch (IOException e) {
                        g(e, true);
                    }
                }
            }
            h();
            th.printStackTrace();
            if (j().a != null) {
                j().d.b(new jf4(th, b));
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
            if (z && !(th instanceof InterruptedException) && !(th instanceof MediaCodecVideoConvertor.ConversionCanceledException) && !(th instanceof kf4)) {
                Typeface typeface = am.a;
                a.a(th);
            }
            h();
            th.printStackTrace();
            if (j().a != null) {
                j().d.b(new jf4(th, (byte) 1));
            } else {
                th.printStackTrace();
            }
        }
    }

    public static lf4 j() {
        lf4 lf4Var;
        lf4 lf4Var2 = k;
        if (lf4Var2 != null) {
            return lf4Var2;
        }
        synchronized (lf4.class) {
            lf4Var = k;
            if (lf4Var == null) {
                lf4Var = new lf4();
                lf4Var.a = null;
                lf4Var.b = null;
                lf4Var.c = null;
                lf4Var.d = null;
                lf4Var.e = null;
                lf4Var.f = null;
                lf4Var.h = null;
                lf4Var.i = null;
                k = lf4Var;
                if (o21.a) {
                    lf4Var.k();
                }
            }
        }
        return lf4Var;
    }

    public static void l(String str) {
        if (o21.a) {
            h();
            Log.w("tmessages", str);
            if (j().a != null) {
                j().d.b(new vw2(str, (byte) 2));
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
            Q0 = am.Q0();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (Q0 == null) {
            return;
        }
        this.e = new File(Q0, format + ".txt");
        this.i = new File(Q0, format + "_mtproto.txt");
        try {
            this.d = new cr3("logQueue");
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
