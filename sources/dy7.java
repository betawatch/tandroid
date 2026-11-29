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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dy7 {
    public static final dy7 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final do4 d;

    static {
        dy7 dy7Var = new dy7("roboto", "PhotoEditorTypefaceRoboto", new do4((by7) new pw7((byte) 7)));
        e = dy7Var;
        f = Arrays.asList(dy7Var, new dy7("italic", "PhotoEditorTypefaceItalic", new do4((by7) new pw7((byte) 8))), new dy7("serif", "PhotoEditorTypefaceSerif", new do4((by7) new pw7((byte) 9))), new dy7("condensed", "PhotoEditorTypefaceCondensed", new do4((by7) new pw7((byte) 10))), new dy7("mono", "PhotoEditorTypefaceMono", new do4((by7) new pw7((byte) 11))), new dy7("mw_bold", "PhotoEditorTypefaceMerriweather", new do4((by7) new pw7((byte) 12))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public dy7(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new do4(new by7() { // from class: yx7
            @Override // by7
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
            Utilities.i.c(new qi6((byte) 11));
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
        ay7 ay7Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                ay7 ay7Var2 = null;
                ay7Var2 = null;
                ay7Var2 = null;
                ay7Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font g2 = pw7.g(it.next());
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
                                                        cy7 cy7Var = new cy7(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(cy7Var.b), cy7Var);
                                                    }
                                                    ay7 ay7Var3 = new ay7();
                                                    ay7Var3.a = g2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    ay7Var3.b = e(randomAccessFile, i4, (cy7) hashMap2.get(1));
                                                    ay7Var3.c = e(randomAccessFile, i4, (cy7) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    ay7Var2 = ay7Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    fd4.g(e, true);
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
                    if (ay7Var2 != null) {
                        zx7 zx7Var = (zx7) hashMap.get(ay7Var2.b);
                        if (zx7Var == null) {
                            zx7Var = new zx7();
                            zx7Var.a = new ArrayList();
                            hashMap.put(ay7Var2.b, zx7Var);
                        }
                        zx7Var.a.add(ay7Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                zx7 zx7Var2 = (zx7) hashMap.get((String) it2.next());
                if (zx7Var2 != null) {
                    ArrayList arrayList2 = zx7Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            ay7Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((ay7) arrayList2.get(i5)).c)) {
                                ay7Var = (ay7) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (ay7Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                ay7Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((ay7) arrayList2.get(i6)).c)) {
                                    ay7Var = (ay7) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (ay7Var == null && !arrayList2.isEmpty()) {
                            ay7Var = (ay7) arrayList2.get(0);
                        }
                    }
                    if (ay7Var != null) {
                        arrayList.add(new dy7(ay7Var.a, ("Regular".equals(ay7Var.c) || TextUtils.isEmpty(ay7Var.c)) ? ay7Var.b : ay7Var.b + " " + ay7Var.c));
                    }
                }
            }
        }
        hm.c3(new tf(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, cy7 cy7Var) {
        if (cy7Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + cy7Var.d);
        byte[] bArr = new byte[cy7Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, cy7Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        do4 do4Var = this.d;
        Typeface typeface = (Typeface) do4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((by7) do4Var.b).a();
        do4Var.c = a;
        return a;
    }

    public dy7(String str, String str2, do4 do4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = do4Var;
    }
}
