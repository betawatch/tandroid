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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class iz7 {
    public static final iz7 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final nf3 d;

    static {
        byte b = 29;
        iz7 iz7Var = new iz7("roboto", "PhotoEditorTypefaceRoboto", new nf3(new ig7((byte) 21), b));
        e = iz7Var;
        f = Arrays.asList(iz7Var, new iz7("italic", "PhotoEditorTypefaceItalic", new nf3(new ig7((byte) 22), b)), new iz7("serif", "PhotoEditorTypefaceSerif", new nf3(new ig7((byte) 23), b)), new iz7("condensed", "PhotoEditorTypefaceCondensed", new nf3(new ig7((byte) 24), b)), new iz7("mono", "PhotoEditorTypefaceMono", new nf3(new ig7((byte) 25), b)), new iz7("mw_bold", "PhotoEditorTypefaceMerriweather", new nf3(new ig7((byte) 26), b)));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public iz7(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new nf3((Object) new gz7() { // from class: dz7
            @Override // gz7
            public final Typeface a() {
                Typeface createFromFile;
                createFromFile = Typeface.createFromFile(font.getFile());
                return createFromFile;
            }
        }, (byte) 29);
    }

    public static List a() {
        ArrayList arrayList = h;
        if (arrayList != null) {
            return arrayList;
        }
        if (arrayList == null && !i) {
            i = true;
            Utilities.i.b(new ph6((byte) 13));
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
        fz7 fz7Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                fz7 fz7Var2 = null;
                fz7Var2 = null;
                fz7Var2 = null;
                fz7Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font f2 = ig7.f(it.next());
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
                                                        hz7 hz7Var = new hz7(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(hz7Var.b), hz7Var);
                                                    }
                                                    fz7 fz7Var3 = new fz7();
                                                    fz7Var3.a = f2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    fz7Var3.b = e(randomAccessFile, i4, (hz7) hashMap2.get(1));
                                                    fz7Var3.c = e(randomAccessFile, i4, (hz7) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    fz7Var2 = fz7Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    xc4.g(e, true);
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
                    if (fz7Var2 != null) {
                        ez7 ez7Var = (ez7) hashMap.get(fz7Var2.b);
                        if (ez7Var == null) {
                            ez7Var = new ez7();
                            ez7Var.a = new ArrayList();
                            hashMap.put(fz7Var2.b, ez7Var);
                        }
                        ez7Var.a.add(fz7Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                ez7 ez7Var2 = (ez7) hashMap.get((String) it2.next());
                if (ez7Var2 != null) {
                    ArrayList arrayList2 = ez7Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            fz7Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((fz7) arrayList2.get(i5)).c)) {
                                fz7Var = (fz7) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (fz7Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                fz7Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((fz7) arrayList2.get(i6)).c)) {
                                    fz7Var = (fz7) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (fz7Var == null && !arrayList2.isEmpty()) {
                            fz7Var = (fz7) arrayList2.get(0);
                        }
                    }
                    if (fz7Var != null) {
                        arrayList.add(new iz7(fz7Var.a, ("Regular".equals(fz7Var.c) || TextUtils.isEmpty(fz7Var.c)) ? fz7Var.b : fz7Var.b + " " + fz7Var.c));
                    }
                }
            }
        }
        pm.h3(new og(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, hz7 hz7Var) {
        if (hz7Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + hz7Var.d);
        byte[] bArr = new byte[hz7Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, hz7Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        nf3 nf3Var = this.d;
        Typeface typeface = (Typeface) nf3Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((gz7) nf3Var.b).a();
        nf3Var.c = a;
        return a;
    }

    public iz7(String str, String str2, nf3 nf3Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = nf3Var;
    }
}
