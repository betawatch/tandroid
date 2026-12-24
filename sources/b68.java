// default package

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.SystemFonts;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class b68 {
    public static final b68 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final xq4 d;

    static {
        b68 b68Var = new b68("roboto", "PhotoEditorTypefaceRoboto", new xq4((z58) new ut7((byte) 17)));
        e = b68Var;
        f = Arrays.asList(b68Var, new b68("italic", "PhotoEditorTypefaceItalic", new xq4((z58) new ut7((byte) 18))), new b68("serif", "PhotoEditorTypefaceSerif", new xq4((z58) new ut7((byte) 19))), new b68("condensed", "PhotoEditorTypefaceCondensed", new xq4((z58) new ut7((byte) 20))), new b68("mono", "PhotoEditorTypefaceMono", new xq4((z58) new ut7((byte) 21))), new b68("mw_bold", "PhotoEditorTypefaceMerriweather", new xq4((z58) new ut7((byte) 22))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public b68(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new xq4(new z58() { // from class: w58
            @Override // z58
            public final Typeface a() {
                Typeface createFromFile;
                createFromFile = Typeface.createFromFile(font.getFile());
                return createFromFile;
            }
        });
    }

    public static List a() {
        ArrayList arrayList = h;
        if (arrayList != null) {
            return arrayList;
        }
        if (arrayList == null && !i) {
            i = true;
            Utilities.i.b(new ft6((byte) 10));
        }
        return f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d4, code lost:
    
        if (r8 == null) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c() {
        y58 y58Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                y58 y58Var2 = null;
                y58Var2 = null;
                y58Var2 = null;
                y58Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font f2 = ut7.f(it.next());
                if (!f2.getFile().getName().contains("Noto")) {
                    File file = f2.getFile();
                    if (file != null) {
                        try {
                            randomAccessFile = new RandomAccessFile(file, "r");
                            try {
                                try {
                                    int readInt = randomAccessFile.readInt();
                                    if (readInt == 65536 || readInt == 1330926671) {
                                        int readUnsignedShort = randomAccessFile.readUnsignedShort();
                                        randomAccessFile.skipBytes(6);
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 < readUnsignedShort) {
                                                int readInt2 = randomAccessFile.readInt();
                                                randomAccessFile.skipBytes(4);
                                                int readInt3 = randomAccessFile.readInt();
                                                randomAccessFile.readInt();
                                                if (readInt2 == 1851878757) {
                                                    randomAccessFile.seek(readInt3 + 2);
                                                    int readUnsignedShort2 = randomAccessFile.readUnsignedShort();
                                                    int readUnsignedShort3 = randomAccessFile.readUnsignedShort();
                                                    HashMap hashMap2 = new HashMap();
                                                    for (int i3 = 0; i3 < readUnsignedShort2; i3++) {
                                                        a68 a68Var = new a68(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(a68Var.b), a68Var);
                                                    }
                                                    y58 y58Var3 = new y58();
                                                    y58Var3.a = f2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    y58Var3.b = e(randomAccessFile, i4, (a68) hashMap2.get(1));
                                                    y58Var3.c = e(randomAccessFile, i4, (a68) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    y58Var2 = y58Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    zf4.g(e, true);
                                }
                            } catch (Throwable th) {
                                th = th;
                                randomAccessFile2 = randomAccessFile;
                                if (randomAccessFile2 != null) {
                                    try {
                                        randomAccessFile2.close();
                                    } catch (Exception unused2) {
                                    }
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            randomAccessFile = null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        try {
                            randomAccessFile.close();
                            break;
                        } catch (Exception unused3) {
                        }
                    }
                    if (y58Var2 != null) {
                        x58 x58Var = (x58) hashMap.get(y58Var2.b);
                        if (x58Var == null) {
                            x58Var = new x58();
                            x58Var.a = new ArrayList();
                            hashMap.put(y58Var2.b, x58Var);
                        }
                        x58Var.a.add(y58Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                x58 x58Var2 = (x58) hashMap.get((String) it2.next());
                if (x58Var2 != null) {
                    ArrayList arrayList2 = x58Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            y58Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((y58) arrayList2.get(i5)).c)) {
                                y58Var = (y58) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (y58Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                y58Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((y58) arrayList2.get(i6)).c)) {
                                    y58Var = (y58) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (y58Var == null && !arrayList2.isEmpty()) {
                            y58Var = (y58) arrayList2.get(0);
                        }
                    }
                    if (y58Var != null) {
                        arrayList.add(new b68(y58Var.a, ("Regular".equals(y58Var.c) || TextUtils.isEmpty(y58Var.c)) ? y58Var.b : y58Var.b + " " + y58Var.c));
                    }
                }
            }
        }
        bm.g3(new nf(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, a68 a68Var) {
        if (a68Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + a68Var.d);
        byte[] bArr = new byte[a68Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, a68Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        xq4 xq4Var = this.d;
        Typeface typeface = (Typeface) xq4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((z58) xq4Var.b).a();
        xq4Var.c = a;
        return a;
    }

    public b68(String str, String str2, xq4 xq4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = xq4Var;
    }
}
