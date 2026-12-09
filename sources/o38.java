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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class o38 {
    public static final o38 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final kt4 d;

    static {
        o38 o38Var = new o38("roboto", "PhotoEditorTypefaceRoboto", new kt4((m38) new yt7((byte) 16)));
        e = o38Var;
        f = Arrays.asList(o38Var, new o38("italic", "PhotoEditorTypefaceItalic", new kt4((m38) new yt7((byte) 17))), new o38("serif", "PhotoEditorTypefaceSerif", new kt4((m38) new yt7((byte) 18))), new o38("condensed", "PhotoEditorTypefaceCondensed", new kt4((m38) new yt7((byte) 19))), new o38("mono", "PhotoEditorTypefaceMono", new kt4((m38) new yt7((byte) 20))), new o38("mw_bold", "PhotoEditorTypefaceMerriweather", new kt4((m38) new yt7((byte) 21))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public o38(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new kt4(new m38() { // from class: j38
            @Override // m38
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
            Utilities.i.b(new lm6((byte) 12));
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
        l38 l38Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                l38 l38Var2 = null;
                l38Var2 = null;
                l38Var2 = null;
                l38Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font g2 = yt7.g(it.next());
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
                                                        n38 n38Var = new n38(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(n38Var.b), n38Var);
                                                    }
                                                    l38 l38Var3 = new l38();
                                                    l38Var3.a = g2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    l38Var3.b = e(randomAccessFile, i4, (n38) hashMap2.get(1));
                                                    l38Var3.c = e(randomAccessFile, i4, (n38) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    l38Var2 = l38Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    mf4.g(e, true);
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
                    if (l38Var2 != null) {
                        k38 k38Var = (k38) hashMap.get(l38Var2.b);
                        if (k38Var == null) {
                            k38Var = new k38();
                            k38Var.a = new ArrayList();
                            hashMap.put(l38Var2.b, k38Var);
                        }
                        k38Var.a.add(l38Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                k38 k38Var2 = (k38) hashMap.get((String) it2.next());
                if (k38Var2 != null) {
                    ArrayList arrayList2 = k38Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            l38Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((l38) arrayList2.get(i5)).c)) {
                                l38Var = (l38) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (l38Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                l38Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((l38) arrayList2.get(i6)).c)) {
                                    l38Var = (l38) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (l38Var == null && !arrayList2.isEmpty()) {
                            l38Var = (l38) arrayList2.get(0);
                        }
                    }
                    if (l38Var != null) {
                        arrayList.add(new o38(l38Var.a, ("Regular".equals(l38Var.c) || TextUtils.isEmpty(l38Var.c)) ? l38Var.b : l38Var.b + " " + l38Var.c));
                    }
                }
            }
        }
        bm.f3(new nf(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, n38 n38Var) {
        if (n38Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + n38Var.d);
        byte[] bArr = new byte[n38Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, n38Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        kt4 kt4Var = this.d;
        Typeface typeface = (Typeface) kt4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((m38) kt4Var.b).a();
        kt4Var.c = a;
        return a;
    }

    public o38(String str, String str2, kt4 kt4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = kt4Var;
    }
}
