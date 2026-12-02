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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class u08 {
    public static final u08 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final tp4 d;

    static {
        u08 u08Var = new u08("roboto", "PhotoEditorTypefaceRoboto", new tp4((s08) new rt7((byte) 11)));
        e = u08Var;
        f = Arrays.asList(u08Var, new u08("italic", "PhotoEditorTypefaceItalic", new tp4((s08) new rt7((byte) 12))), new u08("serif", "PhotoEditorTypefaceSerif", new tp4((s08) new rt7((byte) 13))), new u08("condensed", "PhotoEditorTypefaceCondensed", new tp4((s08) new rt7((byte) 14))), new u08("mono", "PhotoEditorTypefaceMono", new tp4((s08) new rt7((byte) 15))), new u08("mw_bold", "PhotoEditorTypefaceMerriweather", new tp4((s08) new rt7((byte) 16))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public u08(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new tp4(new s08() { // from class: p08
            @Override // s08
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
            Utilities.i.c(new rk6((byte) 11));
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
        r08 r08Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                r08 r08Var2 = null;
                r08Var2 = null;
                r08Var2 = null;
                r08Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font f2 = rt7.f(it.next());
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
                                                        t08 t08Var = new t08(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(t08Var.b), t08Var);
                                                    }
                                                    r08 r08Var3 = new r08();
                                                    r08Var3.a = f2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    r08Var3.b = e(randomAccessFile, i4, (t08) hashMap2.get(1));
                                                    r08Var3.c = e(randomAccessFile, i4, (t08) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    r08Var2 = r08Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    ve4.g(e, true);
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
                    if (r08Var2 != null) {
                        q08 q08Var = (q08) hashMap.get(r08Var2.b);
                        if (q08Var == null) {
                            q08Var = new q08();
                            q08Var.a = new ArrayList();
                            hashMap.put(r08Var2.b, q08Var);
                        }
                        q08Var.a.add(r08Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                q08 q08Var2 = (q08) hashMap.get((String) it2.next());
                if (q08Var2 != null) {
                    ArrayList arrayList2 = q08Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            r08Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((r08) arrayList2.get(i5)).c)) {
                                r08Var = (r08) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (r08Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                r08Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((r08) arrayList2.get(i6)).c)) {
                                    r08Var = (r08) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (r08Var == null && !arrayList2.isEmpty()) {
                            r08Var = (r08) arrayList2.get(0);
                        }
                    }
                    if (r08Var != null) {
                        arrayList.add(new u08(r08Var.a, ("Regular".equals(r08Var.c) || TextUtils.isEmpty(r08Var.c)) ? r08Var.b : r08Var.b + " " + r08Var.c));
                    }
                }
            }
        }
        ol.d3(new ze(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, t08 t08Var) {
        if (t08Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + t08Var.d);
        byte[] bArr = new byte[t08Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, t08Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        tp4 tp4Var = this.d;
        Typeface typeface = (Typeface) tp4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((s08) tp4Var.b).a();
        tp4Var.c = a;
        return a;
    }

    public u08(String str, String str2, tp4 tp4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = tp4Var;
    }
}
