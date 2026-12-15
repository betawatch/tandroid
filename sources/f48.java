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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class f48 {
    public static final f48 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final vt4 d;

    static {
        f48 f48Var = new f48("roboto", "PhotoEditorTypefaceRoboto", new vt4((d48) new ms7((byte) 17)));
        e = f48Var;
        f = Arrays.asList(f48Var, new f48("italic", "PhotoEditorTypefaceItalic", new vt4((d48) new ms7((byte) 18))), new f48("serif", "PhotoEditorTypefaceSerif", new vt4((d48) new ms7((byte) 19))), new f48("condensed", "PhotoEditorTypefaceCondensed", new vt4((d48) new ms7((byte) 20))), new f48("mono", "PhotoEditorTypefaceMono", new vt4((d48) new ms7((byte) 21))), new f48("mw_bold", "PhotoEditorTypefaceMerriweather", new vt4((d48) new ms7((byte) 22))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public f48(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new vt4(new d48() { // from class: a48
            @Override // d48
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
            Utilities.i.b(new in6((byte) 11));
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
        c48 c48Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                c48 c48Var2 = null;
                c48Var2 = null;
                c48Var2 = null;
                c48Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font g2 = ms7.g(it.next());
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
                                                        e48 e48Var = new e48(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(e48Var.b), e48Var);
                                                    }
                                                    c48 c48Var3 = new c48();
                                                    c48Var3.a = g2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    c48Var3.b = e(randomAccessFile, i4, (e48) hashMap2.get(1));
                                                    c48Var3.c = e(randomAccessFile, i4, (e48) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    c48Var2 = c48Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    zf4.g(e, true);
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
                    if (c48Var2 != null) {
                        b48 b48Var = (b48) hashMap.get(c48Var2.b);
                        if (b48Var == null) {
                            b48Var = new b48();
                            b48Var.a = new ArrayList();
                            hashMap.put(c48Var2.b, b48Var);
                        }
                        b48Var.a.add(c48Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                b48 b48Var2 = (b48) hashMap.get((String) it2.next());
                if (b48Var2 != null) {
                    ArrayList arrayList2 = b48Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            c48Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((c48) arrayList2.get(i5)).c)) {
                                c48Var = (c48) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (c48Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                c48Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((c48) arrayList2.get(i6)).c)) {
                                    c48Var = (c48) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (c48Var == null && !arrayList2.isEmpty()) {
                            c48Var = (c48) arrayList2.get(0);
                        }
                    }
                    if (c48Var != null) {
                        arrayList.add(new f48(c48Var.a, ("Regular".equals(c48Var.c) || TextUtils.isEmpty(c48Var.c)) ? c48Var.b : c48Var.b + " " + c48Var.c));
                    }
                }
            }
        }
        bm.f3(new nf(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, e48 e48Var) {
        if (e48Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + e48Var.d);
        byte[] bArr = new byte[e48Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, e48Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        vt4 vt4Var = this.d;
        Typeface typeface = (Typeface) vt4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((d48) vt4Var.b).a();
        vt4Var.c = a;
        return a;
    }

    public f48(String str, String str2, vt4 vt4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = vt4Var;
    }
}
