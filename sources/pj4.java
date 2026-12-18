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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pj4 {
    public static boolean j = false;
    public static volatile pj4 k;
    public static long l;
    public OutputStreamWriter a;
    public FastDateFormat b;
    public FastDateFormat c;
    public iu3 d;
    public File e;
    public File f;
    public boolean g;
    public OutputStreamWriter h;
    public File i;

    public static void a() {
        File[] listFiles;
        h();
        File Q0 = cm.Q0();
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
        if (g31.a) {
            h();
            Log.d("tmessages", str);
            if (j().a != null) {
                j().d.b(new my2(str, (byte) 4));
            }
        }
    }

    public static void c(boolean z) {
        if (z || System.currentTimeMillis() - l >= 30000) {
            l = System.currentTimeMillis();
            try {
                Debug.dumpHprofData(new File(cm.Q0(), j().b.format(System.currentTimeMillis()) + "_heap.hprof").getAbsolutePath());
            } catch (Exception e) {
                g(e, true);
            }
        }
    }

    public static void d(String str) {
        if (g31.a) {
            h();
            Log.e("tmessages", str);
            if (j().a != null) {
                j().d.b(new my2(str, (byte) 3));
            }
        }
    }

    public static void e(String str, Throwable th) {
        if (g31.a) {
            h();
            Log.e("tmessages", str, th);
            if (j().a != null) {
                j().d.b(new s34(str, th, (byte) 24));
            }
        }
    }

    public static void f(Throwable th) {
        g(th, true);
    }

    public static void g(Throwable th, boolean z) {
        if (g31.a) {
            if (!(th instanceof InterruptedException) && !(th instanceof MediaCodecVideoConvertor.ConversionCanceledException) && !(th instanceof oj4) && z) {
                Typeface typeface = cm.a;
                a.a(th);
            }
            byte b = 0;
            if (th.getMessage() != null && th.getMessage().contains("disk image is malformed") && !j) {
                b("copy malformed files");
                j = true;
                File file = new File(a.h(), "malformed_database/");
                file.mkdirs();
                sr7 a0 = sr7.a0(ztc.w0);
                ArrayList arrayList = new ArrayList();
                arrayList.add(a0.c);
                arrayList.add(a0.d);
                arrayList.add(a0.e);
                for (int i = 0; i < arrayList.size(); i++) {
                    try {
                        cm.E((File) arrayList.get(i), new File(file, ((File) arrayList.get(i)).getName()));
                    } catch (IOException e) {
                        g(e, true);
                    }
                }
            }
            h();
            th.printStackTrace();
            if (j().a != null) {
                j().d.b(new nj4(th, b));
            } else {
                th.printStackTrace();
            }
        }
    }

    public static void h() {
        j().k();
    }

    public static void i(Throwable th, boolean z) {
        if (g31.a) {
            if (th instanceof OutOfMemoryError) {
                j();
                c(false);
            }
            if (z && !(th instanceof InterruptedException) && !(th instanceof MediaCodecVideoConvertor.ConversionCanceledException) && !(th instanceof oj4)) {
                Typeface typeface = cm.a;
                a.a(th);
            }
            h();
            th.printStackTrace();
            if (j().a != null) {
                j().d.b(new nj4(th, (byte) 1));
            } else {
                th.printStackTrace();
            }
        }
    }

    public static pj4 j() {
        pj4 pj4Var;
        pj4 pj4Var2 = k;
        if (pj4Var2 != null) {
            return pj4Var2;
        }
        synchronized (pj4.class) {
            pj4Var = k;
            if (pj4Var == null) {
                pj4Var = new pj4();
                pj4Var.a = null;
                pj4Var.b = null;
                pj4Var.c = null;
                pj4Var.d = null;
                pj4Var.e = null;
                pj4Var.f = null;
                pj4Var.h = null;
                pj4Var.i = null;
                k = pj4Var;
                if (g31.a) {
                    pj4Var.k();
                }
            }
        }
        return pj4Var;
    }

    public static void l(String str) {
        if (g31.a) {
            h();
            Log.w("tmessages", str);
            if (j().a != null) {
                j().d.b(new my2(str, (byte) 2));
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
            Q0 = cm.Q0();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (Q0 == null) {
            return;
        }
        this.e = new File(Q0, format + ".txt");
        this.i = new File(Q0, format + "_mtproto.txt");
        try {
            this.d = new iu3("logQueue");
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
