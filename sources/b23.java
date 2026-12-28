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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class b23 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final z13 g = new z13();
    public static final a23 h = new a23((byte) 0);
    public static final n03 i = new n03((byte) 3);
    public final AtomicInteger a = new AtomicInteger(0);
    public final ai4 b;
    public final wd1 c;
    public final o03 d;

    public b23(ai4 ai4Var, wd1 wd1Var, o03 o03Var) {
        this.b = ai4Var;
        this.c = wd1Var;
        this.d = o03Var;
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

    public final t13 a(String str, va0 va0Var) {
        String str2 = va0Var.b;
        return (Build.VERSION.SDK_INT < 37 || !(str2.equals("crash") || str2.equals("ndk-crash"))) ? va0Var : (t13) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new nf((byte) 4)).flatMap(new v10((byte) 5)).map(new tg1(va0Var, (byte) 1)).orElse(va0Var);
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        ai4 ai4Var = this.b;
        arrayList.addAll(ai4.e(((File) ai4Var.f).listFiles()));
        arrayList.addAll(ai4.e(((File) ai4Var.h).listFiles()));
        a23 a23Var = h;
        Collections.sort(arrayList, a23Var);
        List e2 = ai4.e(((File) ai4Var.e).listFiles());
        Collections.sort(e2, a23Var);
        arrayList.addAll(e2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(ai4.e(((File) this.b.d).list())).descendingSet();
    }

    public final void e(t13 t13Var, String str, boolean z) {
        ai4 ai4Var = this.b;
        int i2 = this.c.c().a.a;
        g.getClass();
        try {
            g(ai4Var.b(str, ss6.o("event", String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement())), z ? "_" : "")), z13.a.t0(t13Var));
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        n03 n03Var = new n03((byte) 4);
        File file = new File((File) ai4Var.d, str);
        file.mkdirs();
        List<File> e3 = ai4.e(file.listFiles(n03Var));
        Collections.sort(e3, new a23((byte) 1));
        int size = e3.size();
        for (File file2 : e3) {
            if (size <= i2) {
                return;
            }
            ai4.d(file2);
            size--;
        }
    }
}
