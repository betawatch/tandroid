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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jc8 {
    public static final jc8 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final us4 d;

    static {
        byte b = 17;
        jc8 jc8Var = new jc8("roboto", "PhotoEditorTypefaceRoboto", new us4(new bt7((byte) 22), b));
        e = jc8Var;
        f = Arrays.asList(jc8Var, new jc8("italic", "PhotoEditorTypefaceItalic", new us4(new bt7((byte) 23), b)), new jc8("serif", "PhotoEditorTypefaceSerif", new us4(new bt7((byte) 24), b)), new jc8("condensed", "PhotoEditorTypefaceCondensed", new us4(new bt7((byte) 25), b)), new jc8("mono", "PhotoEditorTypefaceMono", new us4(new bt7((byte) 26), b)), new jc8("mw_bold", "PhotoEditorTypefaceMerriweather", new us4(new bt7((byte) 27), b)));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public jc8(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new us4((Object) new hc8() { // from class: ec8
            @Override // hc8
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
            Utilities.i.b(new w07((byte) 9));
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
        gc8 gc8Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                gc8 gc8Var2 = null;
                gc8Var2 = null;
                gc8Var2 = null;
                gc8Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font h2 = bt7.h(it.next());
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
                                                        ic8 ic8Var = new ic8(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(ic8Var.b), ic8Var);
                                                    }
                                                    gc8 gc8Var3 = new gc8();
                                                    gc8Var3.a = h2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    gc8Var3.b = e(randomAccessFile, i4, (ic8) hashMap2.get(1));
                                                    gc8Var3.c = e(randomAccessFile, i4, (ic8) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    gc8Var2 = gc8Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    mk4.g(e, true);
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
                    if (gc8Var2 != null) {
                        fc8 fc8Var = (fc8) hashMap.get(gc8Var2.b);
                        if (fc8Var == null) {
                            fc8Var = new fc8();
                            fc8Var.a = new ArrayList();
                            hashMap.put(gc8Var2.b, fc8Var);
                        }
                        fc8Var.a.add(gc8Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                fc8 fc8Var2 = (fc8) hashMap.get((String) it2.next());
                if (fc8Var2 != null) {
                    ArrayList arrayList2 = fc8Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            gc8Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((gc8) arrayList2.get(i5)).c)) {
                                gc8Var = (gc8) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (gc8Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                gc8Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((gc8) arrayList2.get(i6)).c)) {
                                    gc8Var = (gc8) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (gc8Var == null && !arrayList2.isEmpty()) {
                            gc8Var = (gc8) arrayList2.get(0);
                        }
                    }
                    if (gc8Var != null) {
                        arrayList.add(new jc8(gc8Var.a, ("Regular".equals(gc8Var.c) || TextUtils.isEmpty(gc8Var.c)) ? gc8Var.b : gc8Var.b + " " + gc8Var.c));
                    }
                }
            }
        }
        an.h3(new ng(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, ic8 ic8Var) {
        if (ic8Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + ic8Var.d);
        byte[] bArr = new byte[ic8Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, ic8Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        us4 us4Var = this.d;
        Typeface typeface = (Typeface) us4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((hc8) us4Var.b).a();
        us4Var.c = a;
        return a;
    }

    public jc8(String str, String str2, us4 us4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = us4Var;
    }
}
