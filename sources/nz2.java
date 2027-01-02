// default package

import android.os.Build;
import android.util.Log;
import j$.util.Optional;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nz2 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final lz2 g = new lz2();
    public static final mz2 h = new mz2((byte) 0);
    public static final ay2 i = new ay2((byte) 3);
    public final AtomicInteger a = new AtomicInteger(0);
    public final ee4 b;
    public final e09 c;
    public final by2 d;

    public nz2(ee4 ee4Var, e09 e09Var, by2 by2Var) {
        this.b = ee4Var;
        this.c = e09Var;
        this.d = by2Var;
    }

    public static void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public static String f(File file) {
        byte[] bArr = new byte[TLObject.FLAG_13];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int read = fileInputStream.read(bArr);
                if (read <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public static void g(File file, String str) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final fz2 a(String str, pa0 pa0Var) {
        String str2 = pa0Var.b;
        return (Build.VERSION.SDK_INT < 37 || !(str2.equals("crash") || str2.equals("ndk-crash"))) ? pa0Var : (fz2) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new of((byte) 4)).flatMap(new p10((byte) 5)).map(new zf1(pa0Var, (byte) 1)).orElse(pa0Var);
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        ee4 ee4Var = this.b;
        arrayList.addAll(ee4.e(((File) ee4Var.f).listFiles()));
        arrayList.addAll(ee4.e(((File) ee4Var.h).listFiles()));
        mz2 mz2Var = h;
        Collections.sort(arrayList, mz2Var);
        List e2 = ee4.e(((File) ee4Var.e).listFiles());
        Collections.sort(e2, mz2Var);
        arrayList.addAll(e2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(ee4.e(((File) this.b.d).list())).descendingSet();
    }

    public final void e(fz2 fz2Var, String str, boolean z) {
        ee4 ee4Var = this.b;
        int i2 = this.c.c().a.a;
        g.getClass();
        try {
            g(ee4Var.b(str, tm6.p("event", String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement())), z ? "_" : "")), lz2.a.X(fz2Var));
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        ay2 ay2Var = new ay2((byte) 4);
        File file = new File((File) ee4Var.d, str);
        file.mkdirs();
        List<File> e3 = ee4.e(file.listFiles(ay2Var));
        Collections.sort(e3, new mz2((byte) 1));
        int size = e3.size();
        for (File file2 : e3) {
            if (size <= i2) {
                return;
            }
            ee4.d(file2);
            size--;
        }
    }
}
