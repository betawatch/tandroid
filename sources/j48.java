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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class j48 {
    public static final j48 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final xt4 d;

    static {
        j48 j48Var = new j48("roboto", "PhotoEditorTypefaceRoboto", new xt4((h48) new ps7((byte) 17)));
        e = j48Var;
        f = Arrays.asList(j48Var, new j48("italic", "PhotoEditorTypefaceItalic", new xt4((h48) new ps7((byte) 18))), new j48("serif", "PhotoEditorTypefaceSerif", new xt4((h48) new ps7((byte) 19))), new j48("condensed", "PhotoEditorTypefaceCondensed", new xt4((h48) new ps7((byte) 20))), new j48("mono", "PhotoEditorTypefaceMono", new xt4((h48) new ps7((byte) 21))), new j48("mw_bold", "PhotoEditorTypefaceMerriweather", new xt4((h48) new ps7((byte) 22))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public j48(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new xt4(new h48() { // from class: e48
            @Override // h48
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
            Utilities.i.b(new kn6((byte) 11));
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
        g48 g48Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                g48 g48Var2 = null;
                g48Var2 = null;
                g48Var2 = null;
                g48Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font g2 = ps7.g(it.next());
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
                                                        i48 i48Var = new i48(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(i48Var.b), i48Var);
                                                    }
                                                    g48 g48Var3 = new g48();
                                                    g48Var3.a = g2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    g48Var3.b = e(randomAccessFile, i4, (i48) hashMap2.get(1));
                                                    g48Var3.c = e(randomAccessFile, i4, (i48) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    g48Var2 = g48Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    bg4.g(e, true);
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
                    if (g48Var2 != null) {
                        f48 f48Var = (f48) hashMap.get(g48Var2.b);
                        if (f48Var == null) {
                            f48Var = new f48();
                            f48Var.a = new ArrayList();
                            hashMap.put(g48Var2.b, f48Var);
                        }
                        f48Var.a.add(g48Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                f48 f48Var2 = (f48) hashMap.get((String) it2.next());
                if (f48Var2 != null) {
                    ArrayList arrayList2 = f48Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            g48Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((g48) arrayList2.get(i5)).c)) {
                                g48Var = (g48) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (g48Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                g48Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((g48) arrayList2.get(i6)).c)) {
                                    g48Var = (g48) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (g48Var == null && !arrayList2.isEmpty()) {
                            g48Var = (g48) arrayList2.get(0);
                        }
                    }
                    if (g48Var != null) {
                        arrayList.add(new j48(g48Var.a, ("Regular".equals(g48Var.c) || TextUtils.isEmpty(g48Var.c)) ? g48Var.b : g48Var.b + " " + g48Var.c));
                    }
                }
            }
        }
        bm.f3(new nf(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, i48 i48Var) {
        if (i48Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + i48Var.d);
        byte[] bArr = new byte[i48Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, i48Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        xt4 xt4Var = this.d;
        Typeface typeface = (Typeface) xt4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((h48) xt4Var.b).a();
        xt4Var.c = a;
        return a;
    }

    public j48(String str, String str2, xt4 xt4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = xt4Var;
    }
}
