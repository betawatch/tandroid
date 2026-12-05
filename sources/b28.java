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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class b28 {
    public static final b28 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final cq4 d;

    static {
        b28 b28Var = new b28("roboto", "PhotoEditorTypefaceRoboto", new cq4((z18) new ms7((byte) 16)));
        e = b28Var;
        f = Arrays.asList(b28Var, new b28("italic", "PhotoEditorTypefaceItalic", new cq4((z18) new ms7((byte) 17))), new b28("serif", "PhotoEditorTypefaceSerif", new cq4((z18) new ms7((byte) 18))), new b28("condensed", "PhotoEditorTypefaceCondensed", new cq4((z18) new ms7((byte) 19))), new b28("mono", "PhotoEditorTypefaceMono", new cq4((z18) new ms7((byte) 20))), new b28("mw_bold", "PhotoEditorTypefaceMerriweather", new cq4((z18) new ms7((byte) 21))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public b28(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new cq4(new z18() { // from class: w18
            @Override // z18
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
            Utilities.i.b(new cl6((byte) 11));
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
        y18 y18Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                y18 y18Var2 = null;
                y18Var2 = null;
                y18Var2 = null;
                y18Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font f2 = ms7.f(it.next());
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
                                                        a28 a28Var = new a28(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(a28Var.b), a28Var);
                                                    }
                                                    y18 y18Var3 = new y18();
                                                    y18Var3.a = f2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    y18Var3.b = e(randomAccessFile, i4, (a28) hashMap2.get(1));
                                                    y18Var3.c = e(randomAccessFile, i4, (a28) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    y18Var2 = y18Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    ef4.g(e, true);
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
                    if (y18Var2 != null) {
                        x18 x18Var = (x18) hashMap.get(y18Var2.b);
                        if (x18Var == null) {
                            x18Var = new x18();
                            x18Var.a = new ArrayList();
                            hashMap.put(y18Var2.b, x18Var);
                        }
                        x18Var.a.add(y18Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                x18 x18Var2 = (x18) hashMap.get((String) it2.next());
                if (x18Var2 != null) {
                    ArrayList arrayList2 = x18Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            y18Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((y18) arrayList2.get(i5)).c)) {
                                y18Var = (y18) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (y18Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                y18Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((y18) arrayList2.get(i6)).c)) {
                                    y18Var = (y18) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (y18Var == null && !arrayList2.isEmpty()) {
                            y18Var = (y18) arrayList2.get(0);
                        }
                    }
                    if (y18Var != null) {
                        arrayList.add(new b28(y18Var.a, ("Regular".equals(y18Var.c) || TextUtils.isEmpty(y18Var.c)) ? y18Var.b : y18Var.b + " " + y18Var.c));
                    }
                }
            }
        }
        pl.e3(new af(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, a28 a28Var) {
        if (a28Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + a28Var.d);
        byte[] bArr = new byte[a28Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, a28Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        cq4 cq4Var = this.d;
        Typeface typeface = (Typeface) cq4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((z18) cq4Var.b).a();
        cq4Var.c = a;
        return a;
    }

    public b28(String str, String str2, cq4 cq4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = cq4Var;
    }
}
