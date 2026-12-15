// default package

import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class sf8 {
    public static volatile sf8 j;
    public final boolean a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public final Object e;
    public Object f;
    public Serializable g;
    public Serializable h;
    public Serializable i;

    public sf8() {
        InputStream inputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        this.a = false;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            inputStream = a.b.getAssets().open("PhoneFormats.dat");
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = inputStream.read(bArr, 0, 1024);
                    if (read == -1) {
                        break;
                    } else {
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                this.e = byteArray;
                ByteBuffer wrap = ByteBuffer.wrap(byteArray);
                this.f = wrap;
                wrap.order(ByteOrder.LITTLE_ENDIAN);
                try {
                    byteArrayOutputStream.close();
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
                try {
                    inputStream.close();
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
                this.g = Locale.getDefault().getCountry().toLowerCase();
                this.b = new HashMap(ov7.d4);
                this.c = new HashMap(ov7.d4);
                this.d = new HashMap(10);
                this.i = new HashMap(ov7.d4);
                int l = l(0);
                int i = 4;
                int i2 = (l * 12) + 4;
                for (int i3 = 0; i3 < l; i3++) {
                    String m = m(i);
                    String m2 = m(i + 4);
                    int l2 = l(i + 8) + i2;
                    i += 12;
                    if (m2.equals((String) this.g)) {
                        this.h = m;
                    }
                    ((HashMap) this.i).put(m2, m);
                    this.b.put(m, Integer.valueOf(l2));
                    ArrayList arrayList = (ArrayList) this.c.get(m);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        this.c.put(m, arrayList);
                    }
                    arrayList.add(m2);
                }
                String str = (String) this.h;
                if (str != null) {
                    a(str);
                }
                this.a = true;
            } catch (Exception e4) {
                e = e4;
                byteArrayOutputStream2 = byteArrayOutputStream;
                e.printStackTrace();
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception e5) {
                        zf4.g(e5, true);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e6) {
                        zf4.g(e6, true);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception e7) {
                        zf4.g(e7, true);
                    }
                }
                if (inputStream == null) {
                    throw th;
                }
                try {
                    inputStream.close();
                    throw th;
                } catch (Exception e8) {
                    zf4.g(e8, true);
                    throw th;
                }
            }
        } catch (Exception e9) {
            e = e9;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
    }

    public static sf8 g() {
        sf8 sf8Var;
        sf8 sf8Var2 = j;
        if (sf8Var2 != null) {
            return sf8Var2;
        }
        synchronized (sf8.class) {
            sf8Var = j;
            if (sf8Var == null) {
                sf8Var = new sf8();
                j = sf8Var;
            }
        }
        return sf8Var;
    }

    public static String i(String str, boolean z) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(str);
        String str2 = z ? "0123456789+" : "0123456789";
        for (int length = sb.length() - 1; length >= 0; length--) {
            if (!str2.contains(sb.substring(length, length + 1))) {
                sb.deleteCharAt(length);
            }
        }
        return sb.toString();
    }

    public static void j(String str, String str2, HashMap hashMap) {
        if (!hashMap.containsKey(str) || str2.equals(hashMap.get(str))) {
            hashMap.put(str, str2);
            return;
        }
        throw s68.b("The group ID " + str + " is associated with more than one pathway from variants", null);
    }

    public final kb1 a(String str) {
        Integer num;
        sf8 sf8Var = this;
        HashMap hashMap = sf8Var.d;
        kb1 kb1Var = (kb1) hashMap.get(str);
        if (kb1Var != null || (num = (Integer) sf8Var.b.get(str)) == null) {
            return kb1Var;
        }
        byte[] bArr = (byte[]) sf8Var.e;
        int intValue = num.intValue();
        kb1 kb1Var2 = new kb1();
        kb1Var2.a = new ArrayList();
        kb1Var2.b = "";
        kb1Var2.c = new ArrayList();
        kb1Var2.d = new ArrayList();
        kb1Var2.e = new ArrayList();
        kb1Var2.b = str;
        kb1Var2.a = (ArrayList) sf8Var.c.get(str);
        hashMap.put(str, kb1Var2);
        short k = sf8Var.k(intValue);
        short k2 = sf8Var.k(intValue + 4);
        short k3 = sf8Var.k(intValue + 8);
        int i = intValue + 12;
        ArrayList arrayList = new ArrayList(5);
        while (true) {
            String m = sf8Var.m(i);
            if (m.length() == 0) {
                break;
            }
            arrayList.add(m);
            i += m.length() + 1;
        }
        kb1Var2.c = arrayList;
        int i2 = i + 1;
        ArrayList arrayList2 = new ArrayList(5);
        while (true) {
            String m2 = sf8Var.m(i2);
            if (m2.length() == 0) {
                break;
            }
            arrayList2.add(m2);
            i2 += m2.length() + 1;
        }
        kb1Var2.d = arrayList2;
        ArrayList arrayList3 = new ArrayList(k3);
        int i3 = intValue + k;
        int i4 = i3;
        int i5 = 0;
        while (i5 < k3) {
            q0a q0aVar = new q0a();
            q0aVar.b = new ArrayList();
            q0aVar.a = sf8Var.k(i4);
            short k4 = sf8Var.k(i4 + 2);
            i4 += 4;
            ArrayList arrayList4 = new ArrayList(k4);
            int i6 = 0;
            while (i6 < k4) {
                tf8 tf8Var = new tf8();
                tf8Var.a = sf8Var.l(i4);
                tf8Var.b = sf8Var.l(i4 + 4);
                byte b = bArr[i4 + 8];
                tf8Var.c = bArr[i4 + 9];
                byte b2 = bArr[i4 + 10];
                byte b3 = bArr[i4 + 11];
                tf8Var.d = bArr[i4 + 12];
                byte b4 = bArr[i4 + 13];
                short k5 = sf8Var.k(i4 + 14);
                i4 += 16;
                String m3 = sf8Var.m(i3 + k2 + k5);
                tf8Var.e = m3;
                int indexOf = m3.indexOf("[[");
                if (indexOf != -1) {
                    tf8Var.e = tf8Var.e.substring(0, indexOf).concat(tf8Var.e.substring(tf8Var.e.indexOf("]]") + 2));
                }
                arrayList4.add(tf8Var);
                i6++;
                sf8Var = this;
            }
            q0aVar.b = arrayList4;
            arrayList3.add(q0aVar);
            i5++;
            sf8Var = this;
        }
        kb1Var2.e = arrayList3;
        return kb1Var2;
    }

    public final wu5 b(List list, HashMap hashMap) {
        boolean z;
        sf8 sf8Var;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        int i = 0;
        while (true) {
            int size = list.size();
            z = this.a;
            String str = null;
            if (i >= size) {
                break;
            }
            on5 on5Var = (on5) list.get(i);
            Uri uri = on5Var.a;
            wn5 wn5Var = new wn5(on5Var.b, on5Var.e, on5Var.d);
            if (z && (str = (String) hashMap.get(on5Var.c)) == null) {
                sf8Var = this;
            } else {
                Uri uri2 = on5Var.a;
                sf8Var = this;
                sf8Var.h(uri2, str, i, arrayList, wn5Var, hashMap2, hashMap3);
            }
            i++;
            this = sf8Var;
        }
        sf8 sf8Var2 = this;
        if (z) {
            xn5 xn5Var = (xn5) ((wu5) sf8Var2.f).get(0);
            xn5Var.getClass();
            iv5 a = xn5Var.a();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!((xn5) arrayList.get(i2)).a().equals(a)) {
                    throw s68.b("The set of available pathway IDs of a rendition redundant group is inconsistent with variant redundant groups", null);
                }
            }
        }
        return wu5.q(arrayList);
    }

    public final wu5 c(int i) {
        qn5 qn5Var = (qn5) this.e;
        d();
        if (i == 1) {
            wu5 wu5Var = (wu5) this.g;
            if (wu5Var != null) {
                return wu5Var;
            }
            wu5 b = b(qn5Var.f, this.b);
            this.g = b;
            return b;
        }
        if (i == 2) {
            wu5 wu5Var2 = (wu5) this.h;
            if (wu5Var2 != null) {
                return wu5Var2;
            }
            wu5 b2 = b(qn5Var.g, this.c);
            this.h = b2;
            return b2;
        }
        if (i != 3) {
            ei6.j("Invalid type for creating rendition redundant group list");
            return null;
        }
        wu5 wu5Var3 = (wu5) this.i;
        if (wu5Var3 != null) {
            return wu5Var3;
        }
        wu5 b3 = b(qn5Var.h, this.d);
        this.i = b3;
        return b3;
    }

    public final void d() {
        boolean z;
        qn5 qn5Var = (qn5) this.e;
        if (((wu5) this.f) == null) {
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            int i = 0;
            while (true) {
                int size = qn5Var.e.size();
                z = this.a;
                if (i >= size) {
                    break;
                }
                pn5 pn5Var = (pn5) qn5Var.e.get(i);
                sf8 sf8Var = this;
                String h = sf8Var.h(pn5Var.a, pn5Var.g, i, arrayList, new wn5(pn5Var.b, pn5Var.h, null), hashMap, hashMap2);
                if (z) {
                    String str = pn5Var.c;
                    if (str != null) {
                        j(str, h, sf8Var.b);
                    }
                    String str2 = pn5Var.d;
                    if (str2 != null) {
                        j(str2, h, sf8Var.c);
                    }
                    String str3 = pn5Var.e;
                    if (str3 != null) {
                        j(str3, h, sf8Var.d);
                    }
                }
                i++;
                this = sf8Var;
            }
            sf8 sf8Var2 = this;
            wu5 q = wu5.q(arrayList);
            sf8Var2.f = q;
            if (z) {
                xn5 xn5Var = (xn5) q.get(0);
                xn5Var.getClass();
                iv5 a = xn5Var.a();
                for (int i2 = 1; i2 < ((wu5) sf8Var2.f).size(); i2++) {
                    if (!((xn5) ((wu5) sf8Var2.f).get(i2)).a().equals(a)) {
                        throw s68.b("The set of available pathway IDs is inconsistent among variant redundant groups", null);
                    }
                }
            }
        }
    }

    public final kb1 e(String str) {
        kb1 kb1Var = null;
        int i = 0;
        while (i < 3 && i < str.length()) {
            i++;
            kb1Var = a(str.substring(0, i));
            if (kb1Var != null) {
                break;
            }
        }
        return kb1Var;
    }

    public final String f(String str) {
        String str2;
        if (this.a) {
            try {
                StringBuilder sb = new StringBuilder(str);
                for (int length = sb.length() - 1; length >= 0; length--) {
                    if (!"0123456789+*#".contains(sb.substring(length, length + 1))) {
                        sb.deleteCharAt(length);
                    }
                }
                String sb2 = sb.toString();
                if (sb2.startsWith("+")) {
                    String substring = sb2.substring(1);
                    kb1 e = e(substring);
                    if (e != null) {
                        return "+" + e.a(substring);
                    }
                } else {
                    kb1 a = a((String) this.h);
                    if (a != null) {
                        ArrayList arrayList = a.d;
                        int size = arrayList.size();
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                str2 = null;
                                break;
                            }
                            Object obj = arrayList.get(i);
                            i++;
                            str2 = (String) obj;
                            if (sb2.startsWith(str2)) {
                                break;
                            }
                        }
                        if (str2 == null) {
                            return a.a(sb2);
                        }
                        String substring2 = sb2.substring(str2.length());
                        kb1 e2 = e(substring2);
                        if (e2 != null) {
                            substring2 = e2.a(substring2);
                        }
                        if (substring2.length() == 0) {
                            return str2;
                        }
                        return str2 + " " + substring2;
                    }
                }
            } catch (Exception e3) {
                zf4.g(e3, true);
                return str;
            }
        }
        return str;
    }

    public final String h(Uri uri, String str, int i, ArrayList arrayList, wn5 wn5Var, HashMap hashMap, HashMap hashMap2) {
        int i2;
        String str2;
        Integer num = (Integer) hashMap.get(wn5Var);
        int i3 = 1;
        if (num == null) {
            if (str == null) {
                hashMap2.put(wn5Var, 1);
                str = ".";
            } else {
                hashMap2.put(wn5Var, 0);
            }
            xn5 xn5Var = new xn5(wn5Var, str, uri, i);
            hashMap.put(wn5Var, Integer.valueOf(arrayList.size()));
            arrayList.add(xn5Var);
            return str;
        }
        if (str == null) {
            Integer num2 = (Integer) hashMap2.get(wn5Var);
            num2.getClass();
            int intValue = num2.intValue();
            if (this.a && intValue >= 1) {
                throw s68.b("At most one playlist URL within an HlsRedundantGroup can have an undefined pathway when Content Steering is enabled", null);
            }
            int i4 = intValue + 1;
            if (i4 <= 1) {
                a7f.c(i4, "invalid count: %s", i4 >= 0);
                str2 = i4 == 0 ? "" : ".";
            } else {
                long j2 = i4;
                int i5 = (int) j2;
                if (i5 != j2) {
                    throw new ArrayIndexOutOfBoundsException(a37.n(j2, "Required array size too large: "));
                }
                char[] cArr = new char[i5];
                ".".getChars(0, 1, cArr, 0);
                while (true) {
                    i2 = i5 - i3;
                    if (i3 >= i2) {
                        break;
                    }
                    System.arraycopy(cArr, 0, cArr, i3, i3);
                    i3 <<= 1;
                }
                System.arraycopy(cArr, 0, cArr, i3, i2);
                str2 = new String(cArr);
            }
            hashMap2.put(wn5Var, Integer.valueOf(i4));
            str = str2;
        }
        xn5 xn5Var2 = (xn5) arrayList.get(num.intValue());
        Uri uri2 = (Uri) xn5Var2.b.get(str);
        if (uri2 == null || uri.equals(uri2)) {
            xn5Var2.b.put(str, uri);
            if (i != -1) {
                xn5Var2.c.add(Integer.valueOf(i));
            }
            return str;
        }
        throw s68.b("Different playlist URLs are found for pathway ID " + str + " within the HlsRedundantGroup", null);
    }

    public final short k(int i) {
        if (i + 2 > ((byte[]) this.e).length) {
            return (short) 0;
        }
        ((ByteBuffer) this.f).position(i);
        return ((ByteBuffer) this.f).getShort();
    }

    public final int l(int i) {
        if (i + 4 > ((byte[]) this.e).length) {
            return 0;
        }
        ((ByteBuffer) this.f).position(i);
        return ((ByteBuffer) this.f).getInt();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x000f, code lost:
    
        if (r5 != r1) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0011, code lost:
    
        return "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0017, code lost:
    
        return new java.lang.String(r2, r5, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x000e, code lost:
    
        r1 = r1 - r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m(int i) {
        int i2 = i;
        while (true) {
            try {
                byte[] bArr = (byte[]) this.e;
                if (i2 >= bArr.length) {
                    return "";
                }
                if (bArr[i2] == 0) {
                    break;
                }
                i2++;
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }
    }

    public sf8(qn5 qn5Var) {
        this.e = qn5Var;
        this.a = qn5Var.n != null;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
