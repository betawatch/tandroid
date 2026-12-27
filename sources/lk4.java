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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lk4 {
    public static boolean j = false;
    public static volatile lk4 k;
    public static long l;
    public OutputStreamWriter a;
    public FastDateFormat b;
    public FastDateFormat c;
    public iv3 d;
    public File e;
    public File f;
    public boolean g;
    public OutputStreamWriter h;
    public File i;

    public static void a() {
        File[] listFiles;
        h();
        File R0 = an.R0();
        if (R0 == null || (listFiles = R0.listFiles()) == null) {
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
        if (z31.a) {
            h();
            Log.d("tmessages", str);
            if (j().a != null) {
                j().d.b(new gz2(str, (byte) 4));
            }
        }
    }

    public static void c(boolean z) {
        if (z || System.currentTimeMillis() - l >= 30000) {
            l = System.currentTimeMillis();
            try {
                Debug.dumpHprofData(new File(an.R0(), j().b.format(System.currentTimeMillis()) + "_heap.hprof").getAbsolutePath());
            } catch (Exception e) {
                g(e, true);
            }
        }
    }

    public static void d(String str) {
        if (z31.a) {
            h();
            Log.e("tmessages", str);
            if (j().a != null) {
                j().d.b(new gz2(str, (byte) 3));
            }
        }
    }

    public static void e(String str, Throwable th) {
        if (z31.a) {
            h();
            Log.e("tmessages", str, th);
            if (j().a != null) {
                j().d.b(new d34(str, th, (byte) 25));
            }
        }
    }

    public static void f(Throwable th) {
        g(th, true);
    }

    public static void g(Throwable th, boolean z) {
        if (z31.a) {
            if (!(th instanceof InterruptedException) && !(th instanceof MediaCodecVideoConvertor.ConversionCanceledException) && !(th instanceof kk4) && z) {
                Typeface typeface = an.a;
                a.a(th);
            }
            byte b = 0;
            if (th.getMessage() != null && th.getMessage().contains("disk image is malformed") && !j) {
                b("copy malformed files");
                j = true;
                File file = new File(a.h(), "malformed_database/");
                file.mkdirs();
                ms7 b0 = ms7.b0(aee.w0);
                ArrayList arrayList = new ArrayList();
                arrayList.add(b0.c);
                arrayList.add(b0.d);
                arrayList.add(b0.e);
                for (int i = 0; i < arrayList.size(); i++) {
                    try {
                        an.E((File) arrayList.get(i), new File(file, ((File) arrayList.get(i)).getName()));
                    } catch (IOException e) {
                        g(e, true);
                    }
                }
            }
            h();
            th.printStackTrace();
            if (j().a != null) {
                j().d.b(new jk4(th, b));
            } else {
                th.printStackTrace();
            }
        }
    }

    public static void h() {
        j().k();
    }

    public static void i(Throwable th, boolean z) {
        if (z31.a) {
            if (th instanceof OutOfMemoryError) {
                j();
                c(false);
            }
            if (z && !(th instanceof InterruptedException) && !(th instanceof MediaCodecVideoConvertor.ConversionCanceledException) && !(th instanceof kk4)) {
                Typeface typeface = an.a;
                a.a(th);
            }
            h();
            th.printStackTrace();
            if (j().a != null) {
                j().d.b(new jk4(th, (byte) 1));
            } else {
                th.printStackTrace();
            }
        }
    }

    public static lk4 j() {
        lk4 lk4Var;
        lk4 lk4Var2 = k;
        if (lk4Var2 != null) {
            return lk4Var2;
        }
        synchronized (lk4.class) {
            lk4Var = k;
            if (lk4Var == null) {
                lk4Var = new lk4();
                lk4Var.a = null;
                lk4Var.b = null;
                lk4Var.c = null;
                lk4Var.d = null;
                lk4Var.e = null;
                lk4Var.f = null;
                lk4Var.h = null;
                lk4Var.i = null;
                k = lk4Var;
                if (z31.a) {
                    lk4Var.k();
                }
            }
        }
        return lk4Var;
    }

    public static void l(String str) {
        if (z31.a) {
            h();
            Log.w("tmessages", str);
            if (j().a != null) {
                j().d.b(new gz2(str, (byte) 2));
            }
        }
    }

    public final void k() {
        File R0;
        if (this.g) {
            return;
        }
        Locale locale = Locale.US;
        this.b = FastDateFormat.getInstance("dd_MM_yyyy_HH_mm_ss.SSS", locale);
        FastDateFormat fastDateFormat = FastDateFormat.getInstance("dd_MM_yyyy_HH_mm_ss", locale);
        this.c = fastDateFormat;
        String format = fastDateFormat.format(System.currentTimeMillis());
        try {
            R0 = an.R0();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (R0 == null) {
            return;
        }
        this.e = new File(R0, format + ".txt");
        this.i = new File(R0, format + "_mtproto.txt");
        try {
            this.d = new iv3("logQueue");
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
