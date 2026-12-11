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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c38 {
    public static final c38 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final it4 d;

    static {
        c38 c38Var = new c38("roboto", "PhotoEditorTypefaceRoboto", new it4((a38) new mt7((byte) 16)));
        e = c38Var;
        f = Arrays.asList(c38Var, new c38("italic", "PhotoEditorTypefaceItalic", new it4((a38) new mt7((byte) 17))), new c38("serif", "PhotoEditorTypefaceSerif", new it4((a38) new mt7((byte) 18))), new c38("condensed", "PhotoEditorTypefaceCondensed", new it4((a38) new mt7((byte) 19))), new c38("mono", "PhotoEditorTypefaceMono", new it4((a38) new mt7((byte) 20))), new c38("mw_bold", "PhotoEditorTypefaceMerriweather", new it4((a38) new mt7((byte) 21))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public c38(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new it4(new a38() { // from class: x28
            @Override // a38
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
            Utilities.i.b(new km6((byte) 12));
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
        z28 z28Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                z28 z28Var2 = null;
                z28Var2 = null;
                z28Var2 = null;
                z28Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font g2 = mt7.g(it.next());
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
                                                        b38 b38Var = new b38(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(b38Var.b), b38Var);
                                                    }
                                                    z28 z28Var3 = new z28();
                                                    z28Var3.a = g2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    z28Var3.b = e(randomAccessFile, i4, (b38) hashMap2.get(1));
                                                    z28Var3.c = e(randomAccessFile, i4, (b38) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    z28Var2 = z28Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    lf4.g(e, true);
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
                    if (z28Var2 != null) {
                        y28 y28Var = (y28) hashMap.get(z28Var2.b);
                        if (y28Var == null) {
                            y28Var = new y28();
                            y28Var.a = new ArrayList();
                            hashMap.put(z28Var2.b, y28Var);
                        }
                        y28Var.a.add(z28Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                y28 y28Var2 = (y28) hashMap.get((String) it2.next());
                if (y28Var2 != null) {
                    ArrayList arrayList2 = y28Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            z28Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((z28) arrayList2.get(i5)).c)) {
                                z28Var = (z28) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (z28Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                z28Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((z28) arrayList2.get(i6)).c)) {
                                    z28Var = (z28) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (z28Var == null && !arrayList2.isEmpty()) {
                            z28Var = (z28) arrayList2.get(0);
                        }
                    }
                    if (z28Var != null) {
                        arrayList.add(new c38(z28Var.a, ("Regular".equals(z28Var.c) || TextUtils.isEmpty(z28Var.c)) ? z28Var.b : z28Var.b + " " + z28Var.c));
                    }
                }
            }
        }
        am.f3(new mf(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, b38 b38Var) {
        if (b38Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + b38Var.d);
        byte[] bArr = new byte[b38Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, b38Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        it4 it4Var = this.d;
        Typeface typeface = (Typeface) it4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((a38) it4Var.b).a();
        it4Var.c = a;
        return a;
    }

    public c38(String str, String str2, it4 it4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = it4Var;
    }
}
