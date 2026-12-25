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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class an8 {
    public static volatile an8 j;
    public final boolean a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public final Object e;
    public Object f;
    public Serializable g;
    public Serializable h;
    public Serializable i;

    public an8() {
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
                    rk4.g(e2, true);
                }
                try {
                    inputStream.close();
                } catch (Exception e3) {
                    rk4.g(e3, true);
                }
                this.g = Locale.getDefault().getCountry().toLowerCase();
                this.b = new HashMap(v28.d4);
                this.c = new HashMap(v28.d4);
                this.d = new HashMap(10);
                this.i = new HashMap(v28.d4);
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
                        rk4.g(e5, true);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e6) {
                        rk4.g(e6, true);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception e7) {
                        rk4.g(e7, true);
                    }
                }
                if (inputStream == null) {
                    throw th;
                }
                try {
                    inputStream.close();
                    throw th;
                } catch (Exception e8) {
                    rk4.g(e8, true);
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

    public static an8 g() {
        an8 an8Var;
        an8 an8Var2 = j;
        if (an8Var2 != null) {
            return an8Var2;
        }
        synchronized (an8.class) {
            an8Var = j;
            if (an8Var == null) {
                an8Var = new an8();
                j = an8Var;
            }
        }
        return an8Var;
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
        throw be8.b("The group ID " + str + " is associated with more than one pathway from variants", null);
    }

    public final yc1 a(String str) {
        Integer num;
        an8 an8Var = this;
        HashMap hashMap = an8Var.d;
        yc1 yc1Var = (yc1) hashMap.get(str);
        if (yc1Var != null || (num = (Integer) an8Var.b.get(str)) == null) {
            return yc1Var;
        }
        byte[] bArr = (byte[]) an8Var.e;
        int intValue = num.intValue();
        yc1 yc1Var2 = new yc1();
        yc1Var2.a = new ArrayList();
        yc1Var2.b = "";
        yc1Var2.c = new ArrayList();
        yc1Var2.d = new ArrayList();
        yc1Var2.e = new ArrayList();
        yc1Var2.b = str;
        yc1Var2.a = (ArrayList) an8Var.c.get(str);
        hashMap.put(str, yc1Var2);
        short k = an8Var.k(intValue);
        short k2 = an8Var.k(intValue + 4);
        short k3 = an8Var.k(intValue + 8);
        int i = intValue + 12;
        ArrayList arrayList = new ArrayList(5);
        while (true) {
            String m = an8Var.m(i);
            if (m.length() == 0) {
                break;
            }
            arrayList.add(m);
            i += m.length() + 1;
        }
        yc1Var2.c = arrayList;
        int i2 = i + 1;
        ArrayList arrayList2 = new ArrayList(5);
        while (true) {
            String m2 = an8Var.m(i2);
            if (m2.length() == 0) {
                break;
            }
            arrayList2.add(m2);
            i2 += m2.length() + 1;
        }
        yc1Var2.d = arrayList2;
        ArrayList arrayList3 = new ArrayList(k3);
        int i3 = intValue + k;
        int i4 = i3;
        int i5 = 0;
        while (i5 < k3) {
            x8a x8aVar = new x8a();
            x8aVar.b = new ArrayList();
            x8aVar.a = an8Var.k(i4);
            short k4 = an8Var.k(i4 + 2);
            i4 += 4;
            ArrayList arrayList4 = new ArrayList(k4);
            int i6 = 0;
            while (i6 < k4) {
                bn8 bn8Var = new bn8();
                bn8Var.a = an8Var.l(i4);
                bn8Var.b = an8Var.l(i4 + 4);
                byte b = bArr[i4 + 8];
                bn8Var.c = bArr[i4 + 9];
                byte b2 = bArr[i4 + 10];
                byte b3 = bArr[i4 + 11];
                bn8Var.d = bArr[i4 + 12];
                byte b4 = bArr[i4 + 13];
                short k5 = an8Var.k(i4 + 14);
                i4 += 16;
                String m3 = an8Var.m(i3 + k2 + k5);
                bn8Var.e = m3;
                int indexOf = m3.indexOf("[[");
                if (indexOf != -1) {
                    bn8Var.e = bn8Var.e.substring(0, indexOf).concat(bn8Var.e.substring(bn8Var.e.indexOf("]]") + 2));
                }
                arrayList4.add(bn8Var);
                i6++;
                an8Var = this;
            }
            x8aVar.b = arrayList4;
            arrayList3.add(x8aVar);
            i5++;
            an8Var = this;
        }
        yc1Var2.e = arrayList3;
        return yc1Var2;
    }

    public final x06 b(List list, HashMap hashMap) {
        boolean z;
        an8 an8Var;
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
            ot5 ot5Var = (ot5) list.get(i);
            Uri uri = ot5Var.a;
            wt5 wt5Var = new wt5(ot5Var.b, ot5Var.e, ot5Var.d);
            if (z && (str = (String) hashMap.get(ot5Var.c)) == null) {
                an8Var = this;
            } else {
                Uri uri2 = ot5Var.a;
                an8Var = this;
                an8Var.h(uri2, str, i, arrayList, wt5Var, hashMap2, hashMap3);
            }
            i++;
            this = an8Var;
        }
        an8 an8Var2 = this;
        if (z) {
            xt5 xt5Var = (xt5) ((x06) an8Var2.f).get(0);
            xt5Var.getClass();
            j16 a = xt5Var.a();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!((xt5) arrayList.get(i2)).a().equals(a)) {
                    throw be8.b("The set of available pathway IDs of a rendition redundant group is inconsistent with variant redundant groups", null);
                }
            }
        }
        return x06.q(arrayList);
    }

    public final x06 c(int i) {
        qt5 qt5Var = (qt5) this.e;
        d();
        if (i == 1) {
            x06 x06Var = (x06) this.g;
            if (x06Var != null) {
                return x06Var;
            }
            x06 b = b(qt5Var.f, this.b);
            this.g = b;
            return b;
        }
        if (i == 2) {
            x06 x06Var2 = (x06) this.h;
            if (x06Var2 != null) {
                return x06Var2;
            }
            x06 b2 = b(qt5Var.g, this.c);
            this.h = b2;
            return b2;
        }
        if (i != 3) {
            to6.k("Invalid type for creating rendition redundant group list");
            return null;
        }
        x06 x06Var3 = (x06) this.i;
        if (x06Var3 != null) {
            return x06Var3;
        }
        x06 b3 = b(qt5Var.h, this.d);
        this.i = b3;
        return b3;
    }

    public final void d() {
        boolean z;
        qt5 qt5Var = (qt5) this.e;
        if (((x06) this.f) == null) {
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            int i = 0;
            while (true) {
                int size = qt5Var.e.size();
                z = this.a;
                if (i >= size) {
                    break;
                }
                pt5 pt5Var = (pt5) qt5Var.e.get(i);
                an8 an8Var = this;
                String h = an8Var.h(pt5Var.a, pt5Var.g, i, arrayList, new wt5(pt5Var.b, pt5Var.h, null), hashMap, hashMap2);
                if (z) {
                    String str = pt5Var.c;
                    if (str != null) {
                        j(str, h, an8Var.b);
                    }
                    String str2 = pt5Var.d;
                    if (str2 != null) {
                        j(str2, h, an8Var.c);
                    }
                    String str3 = pt5Var.e;
                    if (str3 != null) {
                        j(str3, h, an8Var.d);
                    }
                }
                i++;
                this = an8Var;
            }
            an8 an8Var2 = this;
            x06 q = x06.q(arrayList);
            an8Var2.f = q;
            if (z) {
                xt5 xt5Var = (xt5) q.get(0);
                xt5Var.getClass();
                j16 a = xt5Var.a();
                for (int i2 = 1; i2 < ((x06) an8Var2.f).size(); i2++) {
                    if (!((xt5) ((x06) an8Var2.f).get(i2)).a().equals(a)) {
                        throw be8.b("The set of available pathway IDs is inconsistent among variant redundant groups", null);
                    }
                }
            }
        }
    }

    public final yc1 e(String str) {
        yc1 yc1Var = null;
        int i = 0;
        while (i < 3 && i < str.length()) {
            i++;
            yc1Var = a(str.substring(0, i));
            if (yc1Var != null) {
                break;
            }
        }
        return yc1Var;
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
                    yc1 e = e(substring);
                    if (e != null) {
                        return "+" + e.a(substring);
                    }
                } else {
                    yc1 a = a((String) this.h);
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
                        yc1 e2 = e(substring2);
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
                rk4.g(e3, true);
                return str;
            }
        }
        return str;
    }

    public final String h(Uri uri, String str, int i, ArrayList arrayList, wt5 wt5Var, HashMap hashMap, HashMap hashMap2) {
        int i2;
        String str2;
        Integer num = (Integer) hashMap.get(wt5Var);
        int i3 = 1;
        if (num == null) {
            if (str == null) {
                hashMap2.put(wt5Var, 1);
                str = ".";
            } else {
                hashMap2.put(wt5Var, 0);
            }
            xt5 xt5Var = new xt5(wt5Var, str, uri, i);
            hashMap.put(wt5Var, Integer.valueOf(arrayList.size()));
            arrayList.add(xt5Var);
            return str;
        }
        if (str == null) {
            Integer num2 = (Integer) hashMap2.get(wt5Var);
            num2.getClass();
            int intValue = num2.intValue();
            if (this.a && intValue >= 1) {
                throw be8.b("At most one playlist URL within an HlsRedundantGroup can have an undefined pathway when Content Steering is enabled", null);
            }
            int i4 = intValue + 1;
            if (i4 <= 1) {
                tjf.c(i4, "invalid count: %s", i4 >= 0);
                str2 = i4 == 0 ? "" : ".";
            } else {
                long j2 = i4;
                int i5 = (int) j2;
                if (i5 != j2) {
                    throw new ArrayIndexOutOfBoundsException(jz6.m(j2, "Required array size too large: "));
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
            hashMap2.put(wt5Var, Integer.valueOf(i4));
            str = str2;
        }
        xt5 xt5Var2 = (xt5) arrayList.get(num.intValue());
        Uri uri2 = (Uri) xt5Var2.b.get(str);
        if (uri2 == null || uri.equals(uri2)) {
            xt5Var2.b.put(str, uri);
            if (i != -1) {
                xt5Var2.c.add(Integer.valueOf(i));
            }
            return str;
        }
        throw be8.b("Different playlist URLs are found for pathway ID " + str + " within the HlsRedundantGroup", null);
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

    public an8(qt5 qt5Var) {
        this.e = qt5Var;
        this.a = qt5Var.n != null;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
