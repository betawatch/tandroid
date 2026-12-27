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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jb8 {
    public static final jb8 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final ts4 d;

    static {
        byte b = 17;
        jb8 jb8Var = new jb8("roboto", "PhotoEditorTypefaceRoboto", new ts4(new ns7((byte) 22), b));
        e = jb8Var;
        f = Arrays.asList(jb8Var, new jb8("italic", "PhotoEditorTypefaceItalic", new ts4(new ns7((byte) 23), b)), new jb8("serif", "PhotoEditorTypefaceSerif", new ts4(new ns7((byte) 24), b)), new jb8("condensed", "PhotoEditorTypefaceCondensed", new ts4(new ns7((byte) 25), b)), new jb8("mono", "PhotoEditorTypefaceMono", new ts4(new ns7((byte) 26), b)), new jb8("mw_bold", "PhotoEditorTypefaceMerriweather", new ts4(new ns7((byte) 27), b)));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public jb8(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new ts4((Object) new hb8() { // from class: eb8
            @Override // hb8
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
            Utilities.i.b(new i07((byte) 9));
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
        gb8 gb8Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                gb8 gb8Var2 = null;
                gb8Var2 = null;
                gb8Var2 = null;
                gb8Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font h2 = ns7.h(it.next());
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
                                                        ib8 ib8Var = new ib8(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(ib8Var.b), ib8Var);
                                                    }
                                                    gb8 gb8Var3 = new gb8();
                                                    gb8Var3.a = h2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    gb8Var3.b = e(randomAccessFile, i4, (ib8) hashMap2.get(1));
                                                    gb8Var3.c = e(randomAccessFile, i4, (ib8) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    gb8Var2 = gb8Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    lk4.g(e, true);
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
                    if (gb8Var2 != null) {
                        fb8 fb8Var = (fb8) hashMap.get(gb8Var2.b);
                        if (fb8Var == null) {
                            fb8Var = new fb8();
                            fb8Var.a = new ArrayList();
                            hashMap.put(gb8Var2.b, fb8Var);
                        }
                        fb8Var.a.add(gb8Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                fb8 fb8Var2 = (fb8) hashMap.get((String) it2.next());
                if (fb8Var2 != null) {
                    ArrayList arrayList2 = fb8Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            gb8Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((gb8) arrayList2.get(i5)).c)) {
                                gb8Var = (gb8) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (gb8Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                gb8Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((gb8) arrayList2.get(i6)).c)) {
                                    gb8Var = (gb8) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (gb8Var == null && !arrayList2.isEmpty()) {
                            gb8Var = (gb8) arrayList2.get(0);
                        }
                    }
                    if (gb8Var != null) {
                        arrayList.add(new jb8(gb8Var.a, ("Regular".equals(gb8Var.c) || TextUtils.isEmpty(gb8Var.c)) ? gb8Var.b : gb8Var.b + " " + gb8Var.c));
                    }
                }
            }
        }
        an.h3(new ng(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, ib8 ib8Var) {
        if (ib8Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + ib8Var.d);
        byte[] bArr = new byte[ib8Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, ib8Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        ts4 ts4Var = this.d;
        Typeface typeface = (Typeface) ts4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((hb8) ts4Var.b).a();
        ts4Var.c = a;
        return a;
    }

    public jb8(String str, String str2, ts4 ts4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = ts4Var;
    }
}
