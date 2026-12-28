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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class p48 {
    public static final p48 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final jf4 d;

    static {
        p48 p48Var = new p48("roboto", "PhotoEditorTypefaceRoboto", new jf4((n48) new yl7((byte) 22)));
        e = p48Var;
        f = Arrays.asList(p48Var, new p48("italic", "PhotoEditorTypefaceItalic", new jf4((n48) new yl7((byte) 23))), new p48("serif", "PhotoEditorTypefaceSerif", new jf4((n48) new yl7((byte) 24))), new p48("condensed", "PhotoEditorTypefaceCondensed", new jf4((n48) new yl7((byte) 25))), new p48("mono", "PhotoEditorTypefaceMono", new jf4((n48) new yl7((byte) 26))), new p48("mw_bold", "PhotoEditorTypefaceMerriweather", new jf4((n48) new yl7((byte) 27))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public p48(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new jf4(new n48() { // from class: k48
            @Override // n48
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
            Utilities.i.b(new yt6((byte) 9));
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
        m48 m48Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                m48 m48Var2 = null;
                m48Var2 = null;
                m48Var2 = null;
                m48Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font h2 = yl7.h(it.next());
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
                                                        o48 o48Var = new o48(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(o48Var.b), o48Var);
                                                    }
                                                    m48 m48Var3 = new m48();
                                                    m48Var3.a = h2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    m48Var3.b = e(randomAccessFile, i4, (o48) hashMap2.get(1));
                                                    m48Var3.c = e(randomAccessFile, i4, (o48) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    m48Var2 = m48Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    tg4.g(e, true);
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
                    if (m48Var2 != null) {
                        l48 l48Var = (l48) hashMap.get(m48Var2.b);
                        if (l48Var == null) {
                            l48Var = new l48();
                            l48Var.a = new ArrayList();
                            hashMap.put(m48Var2.b, l48Var);
                        }
                        l48Var.a.add(m48Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                l48 l48Var2 = (l48) hashMap.get((String) it2.next());
                if (l48Var2 != null) {
                    ArrayList arrayList2 = l48Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            m48Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((m48) arrayList2.get(i5)).c)) {
                                m48Var = (m48) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (m48Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                m48Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((m48) arrayList2.get(i6)).c)) {
                                    m48Var = (m48) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (m48Var == null && !arrayList2.isEmpty()) {
                            m48Var = (m48) arrayList2.get(0);
                        }
                    }
                    if (m48Var != null) {
                        arrayList.add(new p48(m48Var.a, ("Regular".equals(m48Var.c) || TextUtils.isEmpty(m48Var.c)) ? m48Var.b : m48Var.b + " " + m48Var.c));
                    }
                }
            }
        }
        nm.h3(new kg(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, o48 o48Var) {
        if (o48Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + o48Var.d);
        byte[] bArr = new byte[o48Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, o48Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        jf4 jf4Var = this.d;
        Typeface typeface = (Typeface) jf4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((n48) jf4Var.b).a();
        jf4Var.c = a;
        return a;
    }

    public p48(String str, String str2, jf4 jf4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = jf4Var;
    }
}
