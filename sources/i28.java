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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class i28 {
    public static final i28 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final et4 d;

    static {
        i28 i28Var = new i28("roboto", "PhotoEditorTypefaceRoboto", new et4((g28) new ts7((byte) 16)));
        e = i28Var;
        f = Arrays.asList(i28Var, new i28("italic", "PhotoEditorTypefaceItalic", new et4((g28) new ts7((byte) 17))), new i28("serif", "PhotoEditorTypefaceSerif", new et4((g28) new ts7((byte) 18))), new i28("condensed", "PhotoEditorTypefaceCondensed", new et4((g28) new ts7((byte) 19))), new i28("mono", "PhotoEditorTypefaceMono", new et4((g28) new ts7((byte) 20))), new i28("mw_bold", "PhotoEditorTypefaceMerriweather", new et4((g28) new ts7((byte) 21))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public i28(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new et4(new g28() { // from class: d28
            @Override // g28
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
            Utilities.i.b(new hl6((byte) 11));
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
        f28 f28Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                f28 f28Var2 = null;
                f28Var2 = null;
                f28Var2 = null;
                f28Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font f2 = ts7.f(it.next());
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
                                                        h28 h28Var = new h28(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(h28Var.b), h28Var);
                                                    }
                                                    f28 f28Var3 = new f28();
                                                    f28Var3.a = f2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    f28Var3.b = e(randomAccessFile, i4, (h28) hashMap2.get(1));
                                                    f28Var3.c = e(randomAccessFile, i4, (h28) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    f28Var2 = f28Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    if4.g(e, true);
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
                    if (f28Var2 != null) {
                        e28 e28Var = (e28) hashMap.get(f28Var2.b);
                        if (e28Var == null) {
                            e28Var = new e28();
                            e28Var.a = new ArrayList();
                            hashMap.put(f28Var2.b, e28Var);
                        }
                        e28Var.a.add(f28Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                e28 e28Var2 = (e28) hashMap.get((String) it2.next());
                if (e28Var2 != null) {
                    ArrayList arrayList2 = e28Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            f28Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((f28) arrayList2.get(i5)).c)) {
                                f28Var = (f28) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (f28Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                f28Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((f28) arrayList2.get(i6)).c)) {
                                    f28Var = (f28) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (f28Var == null && !arrayList2.isEmpty()) {
                            f28Var = (f28) arrayList2.get(0);
                        }
                    }
                    if (f28Var != null) {
                        arrayList.add(new i28(f28Var.a, ("Regular".equals(f28Var.c) || TextUtils.isEmpty(f28Var.c)) ? f28Var.b : f28Var.b + " " + f28Var.c));
                    }
                }
            }
        }
        ul.e3(new gf(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, h28 h28Var) {
        if (h28Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + h28Var.d);
        byte[] bArr = new byte[h28Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, h28Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        et4 et4Var = this.d;
        Typeface typeface = (Typeface) et4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((g28) et4Var.b).a();
        et4Var.c = a;
        return a;
    }

    public i28(String str, String str2, et4 et4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = et4Var;
    }
}
