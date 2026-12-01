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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class d08 {
    public static final d08 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final ap4 d;

    static {
        d08 d08Var = new d08("roboto", "PhotoEditorTypefaceRoboto", new ap4((b08) new at7((byte) 12)));
        e = d08Var;
        f = Arrays.asList(d08Var, new d08("italic", "PhotoEditorTypefaceItalic", new ap4((b08) new at7((byte) 13))), new d08("serif", "PhotoEditorTypefaceSerif", new ap4((b08) new at7((byte) 14))), new d08("condensed", "PhotoEditorTypefaceCondensed", new ap4((b08) new at7((byte) 15))), new d08("mono", "PhotoEditorTypefaceMono", new ap4((b08) new at7((byte) 16))), new d08("mw_bold", "PhotoEditorTypefaceMerriweather", new ap4((b08) new at7((byte) 17))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public d08(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new ap4(new b08() { // from class: yz7
            @Override // b08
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
            Utilities.i.c(new xj6((byte) 11));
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
        a08 a08Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                a08 a08Var2 = null;
                a08Var2 = null;
                a08Var2 = null;
                a08Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font h2 = at7.h(it.next());
                if (!h2.getFile().getName().contains("Noto")) {
                    File file = h2.getFile();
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
                                                        c08 c08Var = new c08(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(c08Var.b), c08Var);
                                                    }
                                                    a08 a08Var3 = new a08();
                                                    a08Var3.a = h2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    a08Var3.b = e(randomAccessFile, i4, (c08) hashMap2.get(1));
                                                    a08Var3.c = e(randomAccessFile, i4, (c08) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    a08Var2 = a08Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    ae4.g(e, true);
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
                    if (a08Var2 != null) {
                        zz7 zz7Var = (zz7) hashMap.get(a08Var2.b);
                        if (zz7Var == null) {
                            zz7Var = new zz7();
                            zz7Var.a = new ArrayList();
                            hashMap.put(a08Var2.b, zz7Var);
                        }
                        zz7Var.a.add(a08Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                zz7 zz7Var2 = (zz7) hashMap.get((String) it2.next());
                if (zz7Var2 != null) {
                    ArrayList arrayList2 = zz7Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            a08Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((a08) arrayList2.get(i5)).c)) {
                                a08Var = (a08) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (a08Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                a08Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((a08) arrayList2.get(i6)).c)) {
                                    a08Var = (a08) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (a08Var == null && !arrayList2.isEmpty()) {
                            a08Var = (a08) arrayList2.get(0);
                        }
                    }
                    if (a08Var != null) {
                        arrayList.add(new d08(a08Var.a, ("Regular".equals(a08Var.c) || TextUtils.isEmpty(a08Var.c)) ? a08Var.b : a08Var.b + " " + a08Var.c));
                    }
                }
            }
        }
        gl.d3(new re(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, c08 c08Var) {
        if (c08Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + c08Var.d);
        byte[] bArr = new byte[c08Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, c08Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        ap4 ap4Var = this.d;
        Typeface typeface = (Typeface) ap4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((b08) ap4Var.b).a();
        ap4Var.c = a;
        return a;
    }

    public d08(String str, String str2, ap4 ap4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = ap4Var;
    }
}
