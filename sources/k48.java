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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class k48 {
    public static final k48 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final yt4 d;

    static {
        k48 k48Var = new k48("roboto", "PhotoEditorTypefaceRoboto", new yt4((i48) new qs7((byte) 17)));
        e = k48Var;
        f = Arrays.asList(k48Var, new k48("italic", "PhotoEditorTypefaceItalic", new yt4((i48) new qs7((byte) 18))), new k48("serif", "PhotoEditorTypefaceSerif", new yt4((i48) new qs7((byte) 19))), new k48("condensed", "PhotoEditorTypefaceCondensed", new yt4((i48) new qs7((byte) 20))), new k48("mono", "PhotoEditorTypefaceMono", new yt4((i48) new qs7((byte) 21))), new k48("mw_bold", "PhotoEditorTypefaceMerriweather", new yt4((i48) new qs7((byte) 22))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public k48(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new yt4(new i48() { // from class: f48
            @Override // i48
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
            Utilities.i.b(new ln6((byte) 11));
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
        h48 h48Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                h48 h48Var2 = null;
                h48Var2 = null;
                h48Var2 = null;
                h48Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font g2 = qs7.g(it.next());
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
                                                        j48 j48Var = new j48(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(j48Var.b), j48Var);
                                                    }
                                                    h48 h48Var3 = new h48();
                                                    h48Var3.a = g2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    h48Var3.b = e(randomAccessFile, i4, (j48) hashMap2.get(1));
                                                    h48Var3.c = e(randomAccessFile, i4, (j48) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    h48Var2 = h48Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    cg4.g(e, true);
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
                    if (h48Var2 != null) {
                        g48 g48Var = (g48) hashMap.get(h48Var2.b);
                        if (g48Var == null) {
                            g48Var = new g48();
                            g48Var.a = new ArrayList();
                            hashMap.put(h48Var2.b, g48Var);
                        }
                        g48Var.a.add(h48Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                g48 g48Var2 = (g48) hashMap.get((String) it2.next());
                if (g48Var2 != null) {
                    ArrayList arrayList2 = g48Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            h48Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((h48) arrayList2.get(i5)).c)) {
                                h48Var = (h48) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (h48Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                h48Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((h48) arrayList2.get(i6)).c)) {
                                    h48Var = (h48) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (h48Var == null && !arrayList2.isEmpty()) {
                            h48Var = (h48) arrayList2.get(0);
                        }
                    }
                    if (h48Var != null) {
                        arrayList.add(new k48(h48Var.a, ("Regular".equals(h48Var.c) || TextUtils.isEmpty(h48Var.c)) ? h48Var.b : h48Var.b + " " + h48Var.c));
                    }
                }
            }
        }
        bm.f3(new nf(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, j48 j48Var) {
        if (j48Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + j48Var.d);
        byte[] bArr = new byte[j48Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, j48Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        yt4 yt4Var = this.d;
        Typeface typeface = (Typeface) yt4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((i48) yt4Var.b).a();
        yt4Var.c = a;
        return a;
    }

    public k48(String str, String str2, yt4 yt4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = yt4Var;
    }
}
