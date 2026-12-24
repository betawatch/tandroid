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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nc8 {
    public static final nc8 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final ct4 d;

    static {
        byte b = 17;
        nc8 nc8Var = new nc8("roboto", "PhotoEditorTypefaceRoboto", new ct4(new ft7((byte) 22), b));
        e = nc8Var;
        f = Arrays.asList(nc8Var, new nc8("italic", "PhotoEditorTypefaceItalic", new ct4(new ft7((byte) 23), b)), new nc8("serif", "PhotoEditorTypefaceSerif", new ct4(new ft7((byte) 24), b)), new nc8("condensed", "PhotoEditorTypefaceCondensed", new ct4(new ft7((byte) 25), b)), new nc8("mono", "PhotoEditorTypefaceMono", new ct4(new ft7((byte) 26), b)), new nc8("mw_bold", "PhotoEditorTypefaceMerriweather", new ct4(new ft7((byte) 27), b)));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public nc8(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new ct4((Object) new lc8() { // from class: ic8
            @Override // lc8
            public final Typeface a() {
                Typeface createFromFile;
                createFromFile = Typeface.createFromFile(font.getFile());
                return createFromFile;
            }
        }, (byte) 17);
    }

    public static List a() {
        ArrayList arrayList = h;
        if (arrayList != null) {
            return arrayList;
        }
        if (arrayList == null && !i) {
            i = true;
            Utilities.i.b(new hz6((byte) 10));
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
        kc8 kc8Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                kc8 kc8Var2 = null;
                kc8Var2 = null;
                kc8Var2 = null;
                kc8Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font f2 = ft7.f(it.next());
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
                                                        mc8 mc8Var = new mc8(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(mc8Var.b), mc8Var);
                                                    }
                                                    kc8 kc8Var3 = new kc8();
                                                    kc8Var3.a = f2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    kc8Var3.b = e(randomAccessFile, i4, (mc8) hashMap2.get(1));
                                                    kc8Var3.c = e(randomAccessFile, i4, (mc8) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    kc8Var2 = kc8Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    tk4.g(e, true);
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
                    if (kc8Var2 != null) {
                        jc8 jc8Var = (jc8) hashMap.get(kc8Var2.b);
                        if (jc8Var == null) {
                            jc8Var = new jc8();
                            jc8Var.a = new ArrayList();
                            hashMap.put(kc8Var2.b, jc8Var);
                        }
                        jc8Var.a.add(kc8Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                jc8 jc8Var2 = (jc8) hashMap.get((String) it2.next());
                if (jc8Var2 != null) {
                    ArrayList arrayList2 = jc8Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            kc8Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((kc8) arrayList2.get(i5)).c)) {
                                kc8Var = (kc8) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (kc8Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                kc8Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((kc8) arrayList2.get(i6)).c)) {
                                    kc8Var = (kc8) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (kc8Var == null && !arrayList2.isEmpty()) {
                            kc8Var = (kc8) arrayList2.get(0);
                        }
                    }
                    if (kc8Var != null) {
                        arrayList.add(new nc8(kc8Var.a, ("Regular".equals(kc8Var.c) || TextUtils.isEmpty(kc8Var.c)) ? kc8Var.b : kc8Var.b + " " + kc8Var.c));
                    }
                }
            }
        }
        cn.g3(new og(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, mc8 mc8Var) {
        if (mc8Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + mc8Var.d);
        byte[] bArr = new byte[mc8Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, mc8Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        ct4 ct4Var = this.d;
        Typeface typeface = (Typeface) ct4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((lc8) ct4Var.b).a();
        ct4Var.c = a;
        return a;
    }

    public nc8(String str, String str2, ct4 ct4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = ct4Var;
    }
}
