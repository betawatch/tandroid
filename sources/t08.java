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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t08 {
    public static final t08 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final sp4 d;

    static {
        t08 t08Var = new t08("roboto", "PhotoEditorTypefaceRoboto", new sp4((r08) new qt7((byte) 11)));
        e = t08Var;
        f = Arrays.asList(t08Var, new t08("italic", "PhotoEditorTypefaceItalic", new sp4((r08) new qt7((byte) 12))), new t08("serif", "PhotoEditorTypefaceSerif", new sp4((r08) new qt7((byte) 13))), new t08("condensed", "PhotoEditorTypefaceCondensed", new sp4((r08) new qt7((byte) 14))), new t08("mono", "PhotoEditorTypefaceMono", new sp4((r08) new qt7((byte) 15))), new t08("mw_bold", "PhotoEditorTypefaceMerriweather", new sp4((r08) new qt7((byte) 16))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public t08(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new sp4(new r08() { // from class: o08
            @Override // r08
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
            Utilities.i.c(new qk6((byte) 11));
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
        q08 q08Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                q08 q08Var2 = null;
                q08Var2 = null;
                q08Var2 = null;
                q08Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font f2 = qt7.f(it.next());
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
                                                        s08 s08Var = new s08(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(s08Var.b), s08Var);
                                                    }
                                                    q08 q08Var3 = new q08();
                                                    q08Var3.a = f2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    q08Var3.b = e(randomAccessFile, i4, (s08) hashMap2.get(1));
                                                    q08Var3.c = e(randomAccessFile, i4, (s08) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    q08Var2 = q08Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    ue4.g(e, true);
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
                    if (q08Var2 != null) {
                        p08 p08Var = (p08) hashMap.get(q08Var2.b);
                        if (p08Var == null) {
                            p08Var = new p08();
                            p08Var.a = new ArrayList();
                            hashMap.put(q08Var2.b, p08Var);
                        }
                        p08Var.a.add(q08Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                p08 p08Var2 = (p08) hashMap.get((String) it2.next());
                if (p08Var2 != null) {
                    ArrayList arrayList2 = p08Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            q08Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((q08) arrayList2.get(i5)).c)) {
                                q08Var = (q08) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (q08Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                q08Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((q08) arrayList2.get(i6)).c)) {
                                    q08Var = (q08) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (q08Var == null && !arrayList2.isEmpty()) {
                            q08Var = (q08) arrayList2.get(0);
                        }
                    }
                    if (q08Var != null) {
                        arrayList.add(new t08(q08Var.a, ("Regular".equals(q08Var.c) || TextUtils.isEmpty(q08Var.c)) ? q08Var.b : q08Var.b + " " + q08Var.c));
                    }
                }
            }
        }
        ol.d3(new ze(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, s08 s08Var) {
        if (s08Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + s08Var.d);
        byte[] bArr = new byte[s08Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, s08Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        sp4 sp4Var = this.d;
        Typeface typeface = (Typeface) sp4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((r08) sp4Var.b).a();
        sp4Var.c = a;
        return a;
    }

    public t08(String str, String str2, sp4 sp4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = sp4Var;
    }
}
