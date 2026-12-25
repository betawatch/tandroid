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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ob8 {
    public static final ob8 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final at4 d;

    static {
        byte b = 17;
        ob8 ob8Var = new ob8("roboto", "PhotoEditorTypefaceRoboto", new at4(new rs7((byte) 22), b));
        e = ob8Var;
        f = Arrays.asList(ob8Var, new ob8("italic", "PhotoEditorTypefaceItalic", new at4(new rs7((byte) 23), b)), new ob8("serif", "PhotoEditorTypefaceSerif", new at4(new rs7((byte) 24), b)), new ob8("condensed", "PhotoEditorTypefaceCondensed", new at4(new rs7((byte) 25), b)), new ob8("mono", "PhotoEditorTypefaceMono", new at4(new rs7((byte) 26), b)), new ob8("mw_bold", "PhotoEditorTypefaceMerriweather", new at4(new rs7((byte) 27), b)));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public ob8(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new at4((Object) new mb8() { // from class: jb8
            @Override // mb8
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
            Utilities.i.b(new sy6((byte) 10));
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
        lb8 lb8Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                lb8 lb8Var2 = null;
                lb8Var2 = null;
                lb8Var2 = null;
                lb8Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font f2 = rs7.f(it.next());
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
                                                        nb8 nb8Var = new nb8(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(nb8Var.b), nb8Var);
                                                    }
                                                    lb8 lb8Var3 = new lb8();
                                                    lb8Var3.a = f2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    lb8Var3.b = e(randomAccessFile, i4, (nb8) hashMap2.get(1));
                                                    lb8Var3.c = e(randomAccessFile, i4, (nb8) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    lb8Var2 = lb8Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    rk4.g(e, true);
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
                    if (lb8Var2 != null) {
                        kb8 kb8Var = (kb8) hashMap.get(lb8Var2.b);
                        if (kb8Var == null) {
                            kb8Var = new kb8();
                            kb8Var.a = new ArrayList();
                            hashMap.put(lb8Var2.b, kb8Var);
                        }
                        kb8Var.a.add(lb8Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                kb8 kb8Var2 = (kb8) hashMap.get((String) it2.next());
                if (kb8Var2 != null) {
                    ArrayList arrayList2 = kb8Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            lb8Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((lb8) arrayList2.get(i5)).c)) {
                                lb8Var = (lb8) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (lb8Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                lb8Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((lb8) arrayList2.get(i6)).c)) {
                                    lb8Var = (lb8) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (lb8Var == null && !arrayList2.isEmpty()) {
                            lb8Var = (lb8) arrayList2.get(0);
                        }
                    }
                    if (lb8Var != null) {
                        arrayList.add(new ob8(lb8Var.a, ("Regular".equals(lb8Var.c) || TextUtils.isEmpty(lb8Var.c)) ? lb8Var.b : lb8Var.b + " " + lb8Var.c));
                    }
                }
            }
        }
        cn.g3(new og(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, nb8 nb8Var) {
        if (nb8Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + nb8Var.d);
        byte[] bArr = new byte[nb8Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, nb8Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        at4 at4Var = this.d;
        Typeface typeface = (Typeface) at4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((mb8) at4Var.b).a();
        at4Var.c = a;
        return a;
    }

    public ob8(String str, String str2, at4 at4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = at4Var;
    }
}
