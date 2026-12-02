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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class e08 {
    public static final e08 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final zo4 d;

    static {
        e08 e08Var = new e08("roboto", "PhotoEditorTypefaceRoboto", new zo4((c08) new bt7((byte) 12)));
        e = e08Var;
        f = Arrays.asList(e08Var, new e08("italic", "PhotoEditorTypefaceItalic", new zo4((c08) new bt7((byte) 13))), new e08("serif", "PhotoEditorTypefaceSerif", new zo4((c08) new bt7((byte) 14))), new e08("condensed", "PhotoEditorTypefaceCondensed", new zo4((c08) new bt7((byte) 15))), new e08("mono", "PhotoEditorTypefaceMono", new zo4((c08) new bt7((byte) 16))), new e08("mw_bold", "PhotoEditorTypefaceMerriweather", new zo4((c08) new bt7((byte) 17))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public e08(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new zo4(new c08() { // from class: zz7
            @Override // c08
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
            Utilities.i.c(new wj6((byte) 11));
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
        b08 b08Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                b08 b08Var2 = null;
                b08Var2 = null;
                b08Var2 = null;
                b08Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font g2 = bt7.g(it.next());
                if (!g2.getFile().getName().contains("Noto")) {
                    File file = g2.getFile();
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
                                                        d08 d08Var = new d08(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(d08Var.b), d08Var);
                                                    }
                                                    b08 b08Var3 = new b08();
                                                    b08Var3.a = g2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    b08Var3.b = e(randomAccessFile, i4, (d08) hashMap2.get(1));
                                                    b08Var3.c = e(randomAccessFile, i4, (d08) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    b08Var2 = b08Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    zd4.g(e, true);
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
                    if (b08Var2 != null) {
                        a08 a08Var = (a08) hashMap.get(b08Var2.b);
                        if (a08Var == null) {
                            a08Var = new a08();
                            a08Var.a = new ArrayList();
                            hashMap.put(b08Var2.b, a08Var);
                        }
                        a08Var.a.add(b08Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                a08 a08Var2 = (a08) hashMap.get((String) it2.next());
                if (a08Var2 != null) {
                    ArrayList arrayList2 = a08Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            b08Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((b08) arrayList2.get(i5)).c)) {
                                b08Var = (b08) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (b08Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                b08Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((b08) arrayList2.get(i6)).c)) {
                                    b08Var = (b08) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (b08Var == null && !arrayList2.isEmpty()) {
                            b08Var = (b08) arrayList2.get(0);
                        }
                    }
                    if (b08Var != null) {
                        arrayList.add(new e08(b08Var.a, ("Regular".equals(b08Var.c) || TextUtils.isEmpty(b08Var.c)) ? b08Var.b : b08Var.b + " " + b08Var.c));
                    }
                }
            }
        }
        gl.d3(new re(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, d08 d08Var) {
        if (d08Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + d08Var.d);
        byte[] bArr = new byte[d08Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, d08Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        zo4 zo4Var = this.d;
        Typeface typeface = (Typeface) zo4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((c08) zo4Var.b).a();
        zo4Var.c = a;
        return a;
    }

    public e08(String str, String str2, zo4 zo4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = zo4Var;
    }
}
