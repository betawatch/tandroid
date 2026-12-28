// default package

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mw3 {
    public static final ArrayList c = new ArrayList();
    public final CharsetEncoder[] a;
    public final int b;

    static {
        String[] strArr = {"IBM437", "ISO-8859-2", "ISO-8859-3", "ISO-8859-4", "ISO-8859-5", "ISO-8859-6", "ISO-8859-7", "ISO-8859-8", "ISO-8859-9", "ISO-8859-10", "ISO-8859-11", "ISO-8859-13", "ISO-8859-14", "ISO-8859-15", "ISO-8859-16", "windows-1250", "windows-1251", "windows-1252", "windows-1256", "Shift_JIS"};
        for (int i = 0; i < 20; i++) {
            String str = strArr[i];
            yl1 yl1Var = (yl1) yl1.e.get(str);
            if (yl1Var != null && yl1Var.b == null && !Charset.isSupported(yl1Var.name())) {
                yl1Var = null;
            }
            if (yl1Var != null) {
                try {
                    c.add(Charset.forName(str).newEncoder());
                } catch (UnsupportedCharsetException unused) {
                }
            }
        }
    }

    public mw3(String str, Charset charset) {
        int i;
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.add(StandardCharsets.ISO_8859_1.newEncoder());
        int i2 = 0;
        boolean z2 = charset != null && charset.name().startsWith("UTF");
        int i3 = 0;
        while (true) {
            i = -1;
            if (i3 >= str.length()) {
                break;
            }
            char charAt = str.charAt(i3);
            boolean c2 = c(i3, str);
            String substring = c2 ? str.substring(i3, i3 + 2) : null;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                CharsetEncoder charsetEncoder = (CharsetEncoder) obj;
                if (substring == null) {
                    if (charAt != 65535 && !b(charsetEncoder, charAt)) {
                    }
                    z = true;
                    break;
                } else if (charsetEncoder.canEncode(substring)) {
                    z = true;
                    break;
                }
            }
            z = false;
            if (!z) {
                ArrayList arrayList2 = c;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList2.get(i5);
                    i5++;
                    CharsetEncoder charsetEncoder2 = (CharsetEncoder) obj2;
                    if (substring != null) {
                        if (charsetEncoder2.canEncode(substring)) {
                            arrayList.add(charsetEncoder2);
                            z = true;
                            break;
                        }
                    } else if (b(charsetEncoder2, charAt)) {
                        arrayList.add(charsetEncoder2);
                        z = true;
                        break;
                    }
                }
            }
            z2 = z ? z2 : true;
            if (c2) {
                i3++;
            }
            i3++;
        }
        if (arrayList.size() != 1 || z2) {
            this.a = new CharsetEncoder[arrayList.size() + 2];
            int size3 = arrayList.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size3) {
                Object obj3 = arrayList.get(i7);
                i7++;
                this.a[i6] = (CharsetEncoder) obj3;
                i6++;
            }
            this.a[i6] = StandardCharsets.UTF_8.newEncoder();
            this.a[i6 + 1] = StandardCharsets.UTF_16BE.newEncoder();
        } else {
            this.a = new CharsetEncoder[]{(CharsetEncoder) arrayList.get(0)};
        }
        if (charset != null) {
            while (true) {
                CharsetEncoder[] charsetEncoderArr = this.a;
                if (i2 < charsetEncoderArr.length) {
                    if (charsetEncoderArr[i2] != null && charset.name().equals(this.a[i2].charset().name())) {
                        i = i2;
                        break;
                    }
                    i2++;
                } else {
                    break;
                }
            }
        }
        this.b = i;
    }

    public static boolean b(CharsetEncoder charsetEncoder, char c2) {
        if (!charsetEncoder.canEncode(c2)) {
            return false;
        }
        Charset charset = charsetEncoder.charset();
        if (!charset.equals(glb.b)) {
            return true;
        }
        if (c2 != '\\' && c2 != '~' && c2 != 165 && c2 != 8254) {
            return true;
        }
        String valueOf = String.valueOf(c2);
        return valueOf.equals(new String(valueOf.getBytes(charset), charset));
    }

    public static boolean c(int i, String str) {
        int i2 = i + 1;
        return i2 < str.length() && Character.isHighSurrogate(str.charAt(i)) && Character.isLowSurrogate(str.charAt(i2));
    }

    public final boolean a(int i, String str) {
        int length = str.length();
        CharsetEncoder[] charsetEncoderArr = this.a;
        return length == 1 ? b(charsetEncoderArr[i], str.charAt(0)) : charsetEncoderArr[i].canEncode(str);
    }
}
