// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.RectF;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.xml.parsers.SAXParserFactory;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class n6d {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static volatile File b;

    public static ArrayList a(String str) {
        byte[] v = Utilities.v(str);
        int length = v.length / 52;
        SerializedData serializedData = new SerializedData(v);
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            float readFloat = serializedData.readFloat(true);
            float readFloat2 = serializedData.readFloat(true);
            float readFloat3 = serializedData.readFloat(true);
            float readFloat4 = serializedData.readFloat(true);
            float[] fArr = {serializedData.readFloat(true), serializedData.readFloat(true), serializedData.readFloat(true), serializedData.readFloat(true), serializedData.readFloat(true), serializedData.readFloat(true), serializedData.readFloat(true), serializedData.readFloat(true), serializedData.readFloat(true)};
            RectF rectF = new RectF(readFloat, readFloat2, readFloat3 + readFloat, readFloat4 + readFloat2);
            Matrix matrix = new Matrix();
            matrix.setValues(fArr);
            arrayList.add(new i6d(rectF, matrix));
        }
        serializedData.cleanup();
        return arrayList;
    }

    public static File b(zo5 zo5Var) {
        File file = b;
        if (file == null) {
            file = new File(a.b.getCacheDir(), "wallpaper/mask");
            b = file;
            Pattern pattern = f6d.a;
            SharedPreferences e1 = mj7.e1();
            if (e1.getInt("wallpaperFilesCleanup", 0) < 1) {
                Utilities.e.b(new b3d(e1, (byte) 5));
            }
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, zo5Var.a());
    }

    public static z5d c() {
        Point point = bm.q;
        return e(new zo5("r-default_pattern", Math.min(1440, Math.min(point.x, point.y))), new pfc((byte) 18));
    }

    public static z5d d(String str) {
        z5d g;
        Object putIfAbsent;
        if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(str)) {
            return c();
        }
        zo5 c = zo5.c(str);
        String a2 = c.a();
        ConcurrentHashMap concurrentHashMap = a;
        Object obj = concurrentHashMap.get(a2);
        if (obj == null && (putIfAbsent = concurrentHashMap.putIfAbsent(a2, (obj = new Object()))) != null) {
            obj = putIfAbsent;
        }
        synchronized (obj) {
            g = g(b(c));
        }
        return g;
    }

    public static z5d e(zo5 zo5Var, m6d m6dVar) {
        Object putIfAbsent;
        String a2 = zo5Var.a();
        ConcurrentHashMap concurrentHashMap = a;
        Object obj = concurrentHashMap.get(a2);
        if (obj == null && (putIfAbsent = concurrentHashMap.putIfAbsent(a2, (obj = new Object()))) != null) {
            obj = putIfAbsent;
        }
        synchronized (obj) {
            File b2 = b(zo5Var);
            z5d g = g(b2);
            if (g != null) {
                return g;
            }
            z5d f = f(zo5Var, m6dVar);
            if (f != null) {
                i(b2, f);
            }
            return f;
        }
    }

    public static z5d f(zo5 zo5Var, m6d m6dVar) {
        jqb jqbVar;
        Bitmap extractAlpha;
        try {
            InputStream a2 = m6dVar.a();
            if (a2 != null) {
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(a2, 65536);
                    byte[] bArr = new byte[4];
                    bufferedInputStream.mark(4);
                    int read = bufferedInputStream.read(bArr);
                    bufferedInputStream.reset();
                    if (read >= 4) {
                        boolean z = false;
                        byte b2 = bArr[0];
                        boolean z2 = b2 == -119 && bArr[1] == 80 && bArr[2] == 78 && bArr[3] == 71;
                        if (b2 == -1 && bArr[1] == -40) {
                            z = true;
                        }
                        if (z2 || z) {
                            int i = zo5Var.b;
                            Bitmap decodeStream = BitmapFactory.decodeStream(bufferedInputStream);
                            if (decodeStream == null) {
                                extractAlpha = null;
                            } else {
                                if (decodeStream.getWidth() != i) {
                                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeStream, i, Math.max(1, Math.round((i / decodeStream.getWidth()) * decodeStream.getHeight())), true);
                                    if (createScaledBitmap != decodeStream) {
                                        decodeStream.recycle();
                                        decodeStream = createScaledBitmap;
                                    }
                                }
                                extractAlpha = decodeStream.extractAlpha();
                                decodeStream.recycle();
                            }
                            z5d z5dVar = extractAlpha != null ? new z5d(extractAlpha, 1, null) : null;
                            a2.close();
                            return z5dVar;
                        }
                    }
                    int i2 = zo5Var.b;
                    double[] dArr = mqb.a;
                    try {
                        XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                        jqbVar = new jqb(i2, i2, null, false, 1.0f, 2);
                        jqbVar.F = true;
                        xMLReader.setContentHandler(jqbVar);
                        xMLReader.parse(new InputSource(bufferedInputStream));
                    } catch (Exception e) {
                        cg4.g(e, true);
                        jqbVar = null;
                    }
                    Bitmap bitmap = jqbVar != null ? jqbVar.b : null;
                    if (bitmap != null) {
                        z5d z5dVar2 = new z5d(bitmap, 1, jqbVar.K);
                        a2.close();
                        return z5dVar2;
                    }
                    a2.close();
                } finally {
                }
            } else if (a2 != null) {
                a2.close();
                return null;
            }
            return null;
        } catch (Throwable th) {
            cg4.g(th, true);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static z5d g(File file) {
        Bitmap bitmap;
        ArrayList arrayList;
        if (file.exists()) {
            try {
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(fileInputStream, 65536);
                            try {
                                ArrayList arrayList2 = new ArrayList(1);
                                bitmap = s6f.d(gZIPInputStream, arrayList2);
                                do {
                                    try {
                                    } catch (Throwable th) {
                                        th = th;
                                        arrayList = null;
                                    }
                                } while (gZIPInputStream.read() != -1);
                                int size = arrayList2.size();
                                arrayList = null;
                                for (int i = 0; i < size; i++) {
                                    try {
                                        String str = (String) arrayList2.get(i);
                                        if (str.startsWith("patterns = ")) {
                                            arrayList = a(str.substring(11));
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        try {
                                            gZIPInputStream.close();
                                        } catch (Throwable th3) {
                                            th.addSuppressed(th3);
                                        }
                                        throw th;
                                    }
                                }
                                gZIPInputStream.close();
                                fileInputStream.close();
                            } catch (Throwable th4) {
                                th = th4;
                                bitmap = null;
                                arrayList = null;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            bitmap = null;
                            arrayList = null;
                            try {
                                fileInputStream.close();
                            } catch (Throwable th6) {
                                th.addSuppressed(th6);
                            }
                            throw th;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        fileInputStream.close();
                        throw th;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    cg4.g(th, true);
                    if (bitmap != null) {
                        bitmap.recycle();
                        bitmap = null;
                    }
                    file.delete();
                    if (bitmap != null) {
                    }
                    return null;
                }
            } catch (Throwable th9) {
                th = th9;
                bitmap = null;
                arrayList = null;
                cg4.g(th, true);
                if (bitmap != null) {
                }
                file.delete();
                if (bitmap != null) {
                }
                return null;
            }
            if (bitmap != null) {
                return new z5d(bitmap, 1, arrayList);
            }
        }
        return null;
    }

    public static String h(List list) {
        SerializedData serializedData = new SerializedData(list.size() * 52);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            i6d i6dVar = (i6d) list.get(i);
            RectF rectF = i6dVar.a;
            serializedData.writeFloat(rectF.left);
            serializedData.writeFloat(rectF.top);
            serializedData.writeFloat(rectF.width());
            serializedData.writeFloat(rectF.height());
            float[] fArr = new float[9];
            i6dVar.b.getValues(fArr);
            for (int i2 = 0; i2 < 9; i2++) {
                serializedData.writeFloat(fArr[i2]);
            }
        }
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        return f;
    }

    public static void i(File file, z5d z5dVar) {
        Bitmap bitmap;
        FileOutputStream fileOutputStream;
        Bitmap bitmap2 = z5dVar.a;
        File file2 = new File(file.getParentFile(), file.getName() + ".tmp");
        Bitmap bitmap3 = null;
        r3 = null;
        List singletonList = null;
        try {
            List list = z5dVar.b;
            if (bitmap2.getConfig() == Bitmap.Config.ALPHA_8) {
                bitmap = null;
            } else {
                bitmap2 = bitmap2.extractAlpha();
                bitmap = bitmap2;
            }
            if (list != null) {
                try {
                    if (!list.isEmpty()) {
                        singletonList = Collections.singletonList("patterns = ".concat(h(list)));
                    }
                } catch (Throwable th) {
                    th = th;
                    bitmap3 = bitmap;
                    try {
                        cg4.g(th, true);
                    } finally {
                        if (bitmap3 != null) {
                            bitmap3.recycle();
                        }
                        file2.delete();
                    }
                }
            }
            fileOutputStream = new FileOutputStream(file2);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(new BufferedOutputStream(fileOutputStream, 65536));
            s6f.e(bitmap2, gZIPOutputStream, singletonList);
            gZIPOutputStream.finish();
            gZIPOutputStream.flush();
            fileOutputStream.getFD().sync();
            fileOutputStream.close();
            boolean renameTo = file2.renameTo(file);
            if (bitmap != null) {
                bitmap.recycle();
            }
            if (renameTo) {
            }
        } finally {
        }
    }
}
