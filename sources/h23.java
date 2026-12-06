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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class h23 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final f23 g = new f23();
    public static final g23 h = new g23((byte) 0);
    public static final u03 i = new u03((byte) 3);
    public final AtomicInteger a = new AtomicInteger(0);
    public final ng4 b;
    public final md1 c;
    public final v03 d;

    public h23(ng4 ng4Var, md1 md1Var, v03 v03Var) {
        this.b = ng4Var;
        this.c = md1Var;
        this.d = v03Var;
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

    public final z13 a(String str, w90 w90Var) {
        String str2 = w90Var.b;
        return (Build.VERSION.SDK_INT < 37 || !(str2.equals("crash") || str2.equals("ndk-crash"))) ? w90Var : (z13) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new sh((byte) 4)).flatMap(new c10((byte) 5)).map(new jg1(w90Var, (byte) 1)).orElse(w90Var);
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        ng4 ng4Var = this.b;
        arrayList.addAll(ng4.g(((File) ng4Var.f).listFiles()));
        arrayList.addAll(ng4.g(((File) ng4Var.h).listFiles()));
        g23 g23Var = h;
        Collections.sort(arrayList, g23Var);
        List g2 = ng4.g(((File) ng4Var.e).listFiles());
        Collections.sort(g2, g23Var);
        arrayList.addAll(g2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(ng4.g(((File) this.b.d).list())).descendingSet();
    }

    public final void e(z13 z13Var, String str, boolean z) {
        ng4 ng4Var = this.b;
        int i2 = this.c.c().a.a;
        g.getClass();
        try {
            g(ng4Var.b(str, xg4.y("event", String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement())), z ? "_" : "")), f23.a.z(z13Var));
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        u03 u03Var = new u03((byte) 4);
        File file = new File((File) ng4Var.d, str);
        file.mkdirs();
        List<File> g2 = ng4.g(file.listFiles(u03Var));
        Collections.sort(g2, new g23((byte) 1));
        int size = g2.size();
        for (File file2 : g2) {
            if (size <= i2) {
                return;
            }
            ng4.f(file2);
            size--;
        }
    }
}
