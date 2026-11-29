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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fd4 {
    public static boolean j = false;
    public static volatile fd4 k;
    public static long l;
    public OutputStreamWriter a;
    public FastDateFormat b;
    public FastDateFormat c;
    public aq3 d;
    public File e;
    public File f;
    public boolean g;
    public OutputStreamWriter h;
    public File i;

    public static void a() {
        File[] listFiles;
        h();
        File O0 = hm.O0();
        if (O0 == null || (listFiles = O0.listFiles()) == null) {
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
        if (f21.a) {
            h();
            Log.d("tmessages", str);
            if (j().a != null) {
                j().d.c(new wv2(str, (byte) 4));
            }
        }
    }

    public static void c(boolean z) {
        if (z || System.currentTimeMillis() - l >= 30000) {
            l = System.currentTimeMillis();
            try {
                Debug.dumpHprofData(new File(hm.O0(), j().b.format(System.currentTimeMillis()) + "_heap.hprof").getAbsolutePath());
            } catch (Exception e) {
                g(e, true);
            }
        }
    }

    public static void d(String str) {
        if (f21.a) {
            h();
            Log.e("tmessages", str);
            if (j().a != null) {
                j().d.c(new wv2(str, (byte) 3));
            }
        }
    }

    public static void e(String str, Throwable th) {
        if (f21.a) {
            h();
            Log.e("tmessages", str, th);
            if (j().a != null) {
                j().d.c(new lx3(str, th, (byte) 22));
            }
        }
    }

    public static void f(Throwable th) {
        g(th, true);
    }

    public static void g(Throwable th, boolean z) {
        if (f21.a) {
            if (!(th instanceof InterruptedException) && !(th instanceof MediaCodecVideoConvertor.ConversionCanceledException) && !(th instanceof ed4) && z) {
                Typeface typeface = hm.a;
                a.a(th);
            }
            byte b = 0;
            if (th.getMessage() != null && th.getMessage().contains("disk image is malformed") && !j) {
                b("copy malformed files");
                j = true;
                File file = new File(a.h(), "malformed_database/");
                file.mkdirs();
                nh7 a0 = nh7.a0(aec.t0);
                ArrayList arrayList = new ArrayList();
                arrayList.add(a0.c);
                arrayList.add(a0.d);
                arrayList.add(a0.e);
                for (int i = 0; i < arrayList.size(); i++) {
                    try {
                        hm.E((File) arrayList.get(i), new File(file, ((File) arrayList.get(i)).getName()));
                    } catch (IOException e) {
                        g(e, true);
                    }
                }
            }
            h();
            th.printStackTrace();
            if (j().a != null) {
                j().d.c(new dd4(th, b));
            } else {
                th.printStackTrace();
            }
        }
    }

    public static void h() {
        j().k();
    }

    public static void i(Throwable th, boolean z) {
        if (f21.a) {
            if (th instanceof OutOfMemoryError) {
                j();
                c(false);
            }
            if (z && !(th instanceof InterruptedException) && !(th instanceof MediaCodecVideoConvertor.ConversionCanceledException) && !(th instanceof ed4)) {
                Typeface typeface = hm.a;
                a.a(th);
            }
            h();
            th.printStackTrace();
            if (j().a != null) {
                j().d.c(new dd4(th, (byte) 1));
            } else {
                th.printStackTrace();
            }
        }
    }

    public static fd4 j() {
        fd4 fd4Var;
        fd4 fd4Var2 = k;
        if (fd4Var2 != null) {
            return fd4Var2;
        }
        synchronized (fd4.class) {
            fd4Var = k;
            if (fd4Var == null) {
                fd4Var = new fd4();
                fd4Var.a = null;
                fd4Var.b = null;
                fd4Var.c = null;
                fd4Var.d = null;
                fd4Var.e = null;
                fd4Var.f = null;
                fd4Var.h = null;
                fd4Var.i = null;
                k = fd4Var;
                if (f21.a) {
                    fd4Var.k();
                }
            }
        }
        return fd4Var;
    }

    public static void l(String str) {
        if (f21.a) {
            h();
            Log.w("tmessages", str);
            if (j().a != null) {
                j().d.c(new wv2(str, (byte) 2));
            }
        }
    }

    public final void k() {
        File O0;
        if (this.g) {
            return;
        }
        Locale locale = Locale.US;
        this.b = FastDateFormat.getInstance("dd_MM_yyyy_HH_mm_ss.SSS", locale);
        FastDateFormat fastDateFormat = FastDateFormat.getInstance("dd_MM_yyyy_HH_mm_ss", locale);
        this.c = fastDateFormat;
        String format = fastDateFormat.format(System.currentTimeMillis());
        try {
            O0 = hm.O0();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (O0 == null) {
            return;
        }
        this.e = new File(O0, format + ".txt");
        this.i = new File(O0, format + "_mtproto.txt");
        try {
            this.d = new aq3("logQueue");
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
