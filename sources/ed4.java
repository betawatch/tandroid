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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ed4 {
    public static boolean j = false;
    public static volatile ed4 k;
    public static long l;
    public OutputStreamWriter a;
    public FastDateFormat b;
    public FastDateFormat c;
    public gp3 d;
    public File e;
    public File f;
    public boolean g;
    public OutputStreamWriter h;
    public File i;

    public static void a() {
        File[] listFiles;
        h();
        File P0 = hl.P0();
        if (P0 == null || (listFiles = P0.listFiles()) == null) {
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
        if (g11.a) {
            h();
            Log.d("tmessages", str);
            if (j().a != null) {
                j().d.c(new bv2(str, (byte) 4));
            }
        }
    }

    public static void c(boolean z) {
        if (z || System.currentTimeMillis() - l >= 30000) {
            l = System.currentTimeMillis();
            try {
                Debug.dumpHprofData(new File(hl.P0(), j().b.format(System.currentTimeMillis()) + "_heap.hprof").getAbsolutePath());
            } catch (Exception e) {
                g(e, true);
            }
        }
    }

    public static void d(String str) {
        if (g11.a) {
            h();
            Log.e("tmessages", str);
            if (j().a != null) {
                j().d.c(new bv2(str, (byte) 3));
            }
        }
    }

    public static void e(String str, Throwable th) {
        if (g11.a) {
            h();
            Log.e("tmessages", str, th);
            if (j().a != null) {
                j().d.c(new hy3(str, th, (byte) 21));
            }
        }
    }

    public static void f(Throwable th) {
        g(th, true);
    }

    public static void g(Throwable th, boolean z) {
        if (g11.a) {
            if (!(th instanceof InterruptedException) && !(th instanceof MediaCodecVideoConvertor.ConversionCanceledException) && !(th instanceof dd4) && z) {
                Typeface typeface = hl.a;
                a.a(th);
            }
            byte b = 0;
            if (th.getMessage() != null && th.getMessage().contains("disk image is malformed") && !j) {
                b("copy malformed files");
                j = true;
                File file = new File(a.h(), "malformed_database/");
                file.mkdirs();
                uh7 a0 = uh7.a0(wec.t0);
                ArrayList arrayList = new ArrayList();
                arrayList.add(a0.c);
                arrayList.add(a0.d);
                arrayList.add(a0.e);
                for (int i = 0; i < arrayList.size(); i++) {
                    try {
                        hl.E((File) arrayList.get(i), new File(file, ((File) arrayList.get(i)).getName()));
                    } catch (IOException e) {
                        g(e, true);
                    }
                }
            }
            h();
            th.printStackTrace();
            if (j().a != null) {
                j().d.c(new cd4(th, b));
            } else {
                th.printStackTrace();
            }
        }
    }

    public static void h() {
        j().k();
    }

    public static void i(Throwable th, boolean z) {
        if (g11.a) {
            if (th instanceof OutOfMemoryError) {
                j();
                c(false);
            }
            if (z && !(th instanceof InterruptedException) && !(th instanceof MediaCodecVideoConvertor.ConversionCanceledException) && !(th instanceof dd4)) {
                Typeface typeface = hl.a;
                a.a(th);
            }
            h();
            th.printStackTrace();
            if (j().a != null) {
                j().d.c(new cd4(th, (byte) 1));
            } else {
                th.printStackTrace();
            }
        }
    }

    public static ed4 j() {
        ed4 ed4Var;
        ed4 ed4Var2 = k;
        if (ed4Var2 != null) {
            return ed4Var2;
        }
        synchronized (ed4.class) {
            ed4Var = k;
            if (ed4Var == null) {
                ed4Var = new ed4();
                ed4Var.a = null;
                ed4Var.b = null;
                ed4Var.c = null;
                ed4Var.d = null;
                ed4Var.e = null;
                ed4Var.f = null;
                ed4Var.h = null;
                ed4Var.i = null;
                k = ed4Var;
                if (g11.a) {
                    ed4Var.k();
                }
            }
        }
        return ed4Var;
    }

    public static void l(String str) {
        if (g11.a) {
            h();
            Log.w("tmessages", str);
            if (j().a != null) {
                j().d.c(new bv2(str, (byte) 2));
            }
        }
    }

    public final void k() {
        File P0;
        if (this.g) {
            return;
        }
        Locale locale = Locale.US;
        this.b = FastDateFormat.getInstance("dd_MM_yyyy_HH_mm_ss.SSS", locale);
        FastDateFormat fastDateFormat = FastDateFormat.getInstance("dd_MM_yyyy_HH_mm_ss", locale);
        this.c = fastDateFormat;
        String format = fastDateFormat.format(System.currentTimeMillis());
        try {
            P0 = hl.P0();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (P0 == null) {
            return;
        }
        this.e = new File(P0, format + ".txt");
        this.i = new File(P0, format + "_mtproto.txt");
        try {
            this.d = new gp3("logQueue");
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
