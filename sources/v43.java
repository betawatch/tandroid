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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class v43 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final t43 g = new t43();
    public static final u43 h = new u43((byte) 0);
    public static final h33 i = new h33((byte) 3);
    public final AtomicInteger a = new AtomicInteger(0);
    public final sl4 b;
    public final ef1 c;
    public final i33 d;

    public v43(sl4 sl4Var, ef1 ef1Var, i33 i33Var) {
        this.b = sl4Var;
        this.c = ef1Var;
        this.d = i33Var;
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

    public final n43 a(String str, lb0 lb0Var) {
        String str2 = lb0Var.b;
        return (Build.VERSION.SDK_INT < 37 || !(str2.equals("crash") || str2.equals("ndk-crash"))) ? lb0Var : (n43) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new yi((byte) 4)).flatMap(new k20((byte) 5)).map(new ai1(lb0Var, (byte) 1)).orElse(lb0Var);
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        sl4 sl4Var = this.b;
        arrayList.addAll(sl4.e(((File) sl4Var.f).listFiles()));
        arrayList.addAll(sl4.e(((File) sl4Var.h).listFiles()));
        u43 u43Var = h;
        Collections.sort(arrayList, u43Var);
        List e2 = sl4.e(((File) sl4Var.e).listFiles());
        Collections.sort(e2, u43Var);
        arrayList.addAll(e2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(sl4.e(((File) this.b.d).list())).descendingSet();
    }

    public final void e(n43 n43Var, String str, boolean z) {
        sl4 sl4Var = this.b;
        int i2 = this.c.c().a.a;
        g.getClass();
        try {
            g(sl4Var.b(str, cz6.n("event", String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement())), z ? "_" : "")), t43.a.m(n43Var));
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        h33 h33Var = new h33((byte) 4);
        File file = new File((File) sl4Var.d, str);
        file.mkdirs();
        List<File> e3 = sl4.e(file.listFiles(h33Var));
        Collections.sort(e3, new u43((byte) 1));
        int size = e3.size();
        for (File file2 : e3) {
            if (size <= i2) {
                return;
            }
            sl4.d(file2);
            size--;
        }
    }
}
