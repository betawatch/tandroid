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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class i68 {
    public static final i68 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final kf4 d;

    static {
        i68 i68Var = new i68("roboto", "PhotoEditorTypefaceRoboto", new kf4((g68) new dn7((byte) 21)));
        e = i68Var;
        f = Arrays.asList(i68Var, new i68("italic", "PhotoEditorTypefaceItalic", new kf4((g68) new dn7((byte) 22))), new i68("serif", "PhotoEditorTypefaceSerif", new kf4((g68) new dn7((byte) 23))), new i68("condensed", "PhotoEditorTypefaceCondensed", new kf4((g68) new dn7((byte) 24))), new i68("mono", "PhotoEditorTypefaceMono", new kf4((g68) new dn7((byte) 25))), new i68("mw_bold", "PhotoEditorTypefaceMerriweather", new kf4((g68) new dn7((byte) 26))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public i68(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new kf4(new g68() { // from class: d68
            @Override // g68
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
            Utilities.i.b(new ln6((byte) 13));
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
        f68 f68Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                f68 f68Var2 = null;
                f68Var2 = null;
                f68Var2 = null;
                f68Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font h2 = dn7.h(it.next());
                if (!h2.getFile().getName().contains("Noto")) {
                    File file = h2.getFile();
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
                                                        h68 h68Var = new h68(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(h68Var.b), h68Var);
                                                    }
                                                    f68 f68Var3 = new f68();
                                                    f68Var3.a = h2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    f68Var3.b = e(randomAccessFile, i4, (h68) hashMap2.get(1));
                                                    f68Var3.c = e(randomAccessFile, i4, (h68) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    f68Var2 = f68Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    ug4.g(e, true);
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
                    if (f68Var2 != null) {
                        e68 e68Var = (e68) hashMap.get(f68Var2.b);
                        if (e68Var == null) {
                            e68Var = new e68();
                            e68Var.a = new ArrayList();
                            hashMap.put(f68Var2.b, e68Var);
                        }
                        e68Var.a.add(f68Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                e68 e68Var2 = (e68) hashMap.get((String) it2.next());
                if (e68Var2 != null) {
                    ArrayList arrayList2 = e68Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            f68Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((f68) arrayList2.get(i5)).c)) {
                                f68Var = (f68) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (f68Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                f68Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((f68) arrayList2.get(i6)).c)) {
                                    f68Var = (f68) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (f68Var == null && !arrayList2.isEmpty()) {
                            f68Var = (f68) arrayList2.get(0);
                        }
                    }
                    if (f68Var != null) {
                        arrayList.add(new i68(f68Var.a, ("Regular".equals(f68Var.c) || TextUtils.isEmpty(f68Var.c)) ? f68Var.b : f68Var.b + " " + f68Var.c));
                    }
                }
            }
        }
        nm.h3(new kg(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, h68 h68Var) {
        if (h68Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + h68Var.d);
        byte[] bArr = new byte[h68Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, h68Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        kf4 kf4Var = this.d;
        Typeface typeface = (Typeface) kf4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((g68) kf4Var.b).a();
        kf4Var.c = a;
        return a;
    }

    public i68(String str, String str2, kf4 kf4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = kf4Var;
    }
}
