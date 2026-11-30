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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sx7 {
    public static final sx7 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final rn4 d;

    static {
        sx7 sx7Var = new sx7("roboto", "PhotoEditorTypefaceRoboto", new rn4((qx7) new gw7((byte) 2)));
        e = sx7Var;
        f = Arrays.asList(sx7Var, new sx7("italic", "PhotoEditorTypefaceItalic", new rn4((qx7) new gw7((byte) 3))), new sx7("serif", "PhotoEditorTypefaceSerif", new rn4((qx7) new gw7((byte) 4))), new sx7("condensed", "PhotoEditorTypefaceCondensed", new rn4((qx7) new gw7((byte) 5))), new sx7("mono", "PhotoEditorTypefaceMono", new rn4((qx7) new gw7((byte) 6))), new sx7("mw_bold", "PhotoEditorTypefaceMerriweather", new rn4((qx7) new gw7((byte) 7))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public sx7(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new rn4(new qx7() { // from class: nx7
            @Override // qx7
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
            Utilities.i.c(new uh6((byte) 11));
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
        px7 px7Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                px7 px7Var2 = null;
                px7Var2 = null;
                px7Var2 = null;
                px7Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font e2 = gw7.e(it.next());
                if (!e2.getFile().getName().contains("Noto")) {
                    File file = e2.getFile();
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
                                                        rx7 rx7Var = new rx7(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(rx7Var.b), rx7Var);
                                                    }
                                                    px7 px7Var3 = new px7();
                                                    px7Var3.a = e2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    px7Var3.b = e(randomAccessFile, i4, (rx7) hashMap2.get(1));
                                                    px7Var3.c = e(randomAccessFile, i4, (rx7) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    px7Var2 = px7Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    yc4.g(e, true);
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
                        } catch (Exception e4) {
                            e = e4;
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
                    if (px7Var2 != null) {
                        ox7 ox7Var = (ox7) hashMap.get(px7Var2.b);
                        if (ox7Var == null) {
                            ox7Var = new ox7();
                            ox7Var.a = new ArrayList();
                            hashMap.put(px7Var2.b, ox7Var);
                        }
                        ox7Var.a.add(px7Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                ox7 ox7Var2 = (ox7) hashMap.get((String) it2.next());
                if (ox7Var2 != null) {
                    ArrayList arrayList2 = ox7Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            px7Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((px7) arrayList2.get(i5)).c)) {
                                px7Var = (px7) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (px7Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                px7Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((px7) arrayList2.get(i6)).c)) {
                                    px7Var = (px7) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (px7Var == null && !arrayList2.isEmpty()) {
                            px7Var = (px7) arrayList2.get(0);
                        }
                    }
                    if (px7Var != null) {
                        arrayList.add(new sx7(px7Var.a, ("Regular".equals(px7Var.c) || TextUtils.isEmpty(px7Var.c)) ? px7Var.b : px7Var.b + " " + px7Var.c));
                    }
                }
            }
        }
        gl.d3(new re(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, rx7 rx7Var) {
        if (rx7Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + rx7Var.d);
        byte[] bArr = new byte[rx7Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, rx7Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        rn4 rn4Var = this.d;
        Typeface typeface = (Typeface) rn4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((qx7) rn4Var.b).a();
        rn4Var.c = a;
        return a;
    }

    public sx7(String str, String str2, rn4 rn4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = rn4Var;
    }
}
