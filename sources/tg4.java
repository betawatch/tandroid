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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tg4 {
    public static boolean j = false;
    public static volatile tg4 k;
    public static long l;
    public OutputStreamWriter a;
    public FastDateFormat b;
    public FastDateFormat c;
    public is3 d;
    public File e;
    public File f;
    public boolean g;
    public OutputStreamWriter h;
    public File i;

    public static void a() {
        File[] listFiles;
        h();
        File R0 = nm.R0();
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
        if (y21.a) {
            h();
            Log.d("tmessages", str);
            if (j().a != null) {
                j().d.b(new nw2(str, (byte) 4));
            }
        }
    }

    public static void c(boolean z) {
        if (z || System.currentTimeMillis() - l >= 30000) {
            l = System.currentTimeMillis();
            try {
                Debug.dumpHprofData(new File(nm.R0(), j().b.format(System.currentTimeMillis()) + "_heap.hprof").getAbsolutePath());
            } catch (Exception e) {
                g(e, true);
            }
        }
    }

    public static void d(String str) {
        if (y21.a) {
            h();
            Log.e("tmessages", str);
            if (j().a != null) {
                j().d.b(new nw2(str, (byte) 3));
            }
        }
    }

    public static void e(String str, Throwable th) {
        if (y21.a) {
            h();
            Log.e("tmessages", str, th);
            if (j().a != null) {
                j().d.b(new b04(str, th, (byte) 25));
            }
        }
    }

    public static void f(Throwable th) {
        g(th, true);
    }

    public static void g(Throwable th, boolean z) {
        if (y21.a) {
            if (!(th instanceof InterruptedException) && !(th instanceof MediaCodecVideoConvertor.ConversionCanceledException) && !(th instanceof sg4) && z) {
                Typeface typeface = nm.a;
                a.a(th);
            }
            byte b = 0;
            if (th.getMessage() != null && th.getMessage().contains("disk image is malformed") && !j) {
                b("copy malformed files");
                j = true;
                File file = new File(a.h(), "malformed_database/");
                file.mkdirs();
                xl7 b0 = xl7.b0(b6f.w0);
                ArrayList arrayList = new ArrayList();
                arrayList.add(b0.c);
                arrayList.add(b0.d);
                arrayList.add(b0.e);
                for (int i = 0; i < arrayList.size(); i++) {
                    try {
                        nm.E((File) arrayList.get(i), new File(file, ((File) arrayList.get(i)).getName()));
                    } catch (IOException e) {
                        g(e, true);
                    }
                }
            }
            h();
            th.printStackTrace();
            if (j().a != null) {
                j().d.b(new rg4(th, b));
            } else {
                th.printStackTrace();
            }
        }
    }

    public static void h() {
        j().k();
    }

    public static void i(Throwable th, boolean z) {
        if (y21.a) {
            if (th instanceof OutOfMemoryError) {
                j();
                c(false);
            }
            if (z && !(th instanceof InterruptedException) && !(th instanceof MediaCodecVideoConvertor.ConversionCanceledException) && !(th instanceof sg4)) {
                Typeface typeface = nm.a;
                a.a(th);
            }
            h();
            th.printStackTrace();
            if (j().a != null) {
                j().d.b(new rg4(th, (byte) 1));
            } else {
                th.printStackTrace();
            }
        }
    }

    public static tg4 j() {
        tg4 tg4Var;
        tg4 tg4Var2 = k;
        if (tg4Var2 != null) {
            return tg4Var2;
        }
        synchronized (tg4.class) {
            tg4Var = k;
            if (tg4Var == null) {
                tg4Var = new tg4();
                tg4Var.a = null;
                tg4Var.b = null;
                tg4Var.c = null;
                tg4Var.d = null;
                tg4Var.e = null;
                tg4Var.f = null;
                tg4Var.h = null;
                tg4Var.i = null;
                k = tg4Var;
                if (y21.a) {
                    tg4Var.k();
                }
            }
        }
        return tg4Var;
    }

    public static void l(String str) {
        if (y21.a) {
            h();
            Log.w("tmessages", str);
            if (j().a != null) {
                j().d.b(new nw2(str, (byte) 2));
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
            R0 = nm.R0();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (R0 == null) {
            return;
        }
        this.e = new File(R0, format + ".txt");
        this.i = new File(R0, format + "_mtproto.txt");
        try {
            this.d = new is3("logQueue");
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
