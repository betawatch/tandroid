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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class m48 {
    public static final m48 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final yt4 d;

    static {
        m48 m48Var = new m48("roboto", "PhotoEditorTypefaceRoboto", new yt4((k48) new ss7((byte) 17)));
        e = m48Var;
        f = Arrays.asList(m48Var, new m48("italic", "PhotoEditorTypefaceItalic", new yt4((k48) new ss7((byte) 18))), new m48("serif", "PhotoEditorTypefaceSerif", new yt4((k48) new ss7((byte) 19))), new m48("condensed", "PhotoEditorTypefaceCondensed", new yt4((k48) new ss7((byte) 20))), new m48("mono", "PhotoEditorTypefaceMono", new yt4((k48) new ss7((byte) 21))), new m48("mw_bold", "PhotoEditorTypefaceMerriweather", new yt4((k48) new ss7((byte) 22))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public m48(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new yt4(new k48() { // from class: h48
            @Override // k48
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
            Utilities.i.b(new nn6((byte) 11));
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
        j48 j48Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                j48 j48Var2 = null;
                j48Var2 = null;
                j48Var2 = null;
                j48Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font g2 = ss7.g(it.next());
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
                                                        l48 l48Var = new l48(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(l48Var.b), l48Var);
                                                    }
                                                    j48 j48Var3 = new j48();
                                                    j48Var3.a = g2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    j48Var3.b = e(randomAccessFile, i4, (l48) hashMap2.get(1));
                                                    j48Var3.c = e(randomAccessFile, i4, (l48) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    j48Var2 = j48Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    cg4.g(e, true);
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
                    if (j48Var2 != null) {
                        i48 i48Var = (i48) hashMap.get(j48Var2.b);
                        if (i48Var == null) {
                            i48Var = new i48();
                            i48Var.a = new ArrayList();
                            hashMap.put(j48Var2.b, i48Var);
                        }
                        i48Var.a.add(j48Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                i48 i48Var2 = (i48) hashMap.get((String) it2.next());
                if (i48Var2 != null) {
                    ArrayList arrayList2 = i48Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            j48Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((j48) arrayList2.get(i5)).c)) {
                                j48Var = (j48) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (j48Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                j48Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((j48) arrayList2.get(i6)).c)) {
                                    j48Var = (j48) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (j48Var == null && !arrayList2.isEmpty()) {
                            j48Var = (j48) arrayList2.get(0);
                        }
                    }
                    if (j48Var != null) {
                        arrayList.add(new m48(j48Var.a, ("Regular".equals(j48Var.c) || TextUtils.isEmpty(j48Var.c)) ? j48Var.b : j48Var.b + " " + j48Var.c));
                    }
                }
            }
        }
        bm.f3(new nf(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, l48 l48Var) {
        if (l48Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + l48Var.d);
        byte[] bArr = new byte[l48Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, l48Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        yt4 yt4Var = this.d;
        Typeface typeface = (Typeface) yt4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((k48) yt4Var.b).a();
        yt4Var.c = a;
        return a;
    }

    public m48(String str, String str2, yt4 yt4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = yt4Var;
    }
}
