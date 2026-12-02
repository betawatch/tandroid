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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class pb8 {
    public static volatile pb8 j;
    public final boolean a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public final Object e;
    public Object f;
    public Serializable g;
    public Serializable h;
    public Serializable i;

    public pb8() {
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
                    zd4.g(e2, true);
                }
                try {
                    inputStream.close();
                } catch (Exception e3) {
                    zd4.g(e3, true);
                }
                this.g = Locale.getDefault().getCountry().toLowerCase();
                this.b = new HashMap(or7.d4);
                this.c = new HashMap(or7.d4);
                this.d = new HashMap(10);
                this.i = new HashMap(or7.d4);
                int k = k(0);
                int i = 4;
                int i2 = (k * 12) + 4;
                for (int i3 = 0; i3 < k; i3++) {
                    String l = l(i);
                    String l2 = l(i + 4);
                    int k2 = k(i + 8) + i2;
                    i += 12;
                    if (l2.equals((String) this.g)) {
                        this.h = l;
                    }
                    ((HashMap) this.i).put(l2, l);
                    this.b.put(l, Integer.valueOf(k2));
                    ArrayList arrayList = (ArrayList) this.c.get(l);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        this.c.put(l, arrayList);
                    }
                    arrayList.add(l2);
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
                        zd4.g(e5, true);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e6) {
                        zd4.g(e6, true);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception e7) {
                        zd4.g(e7, true);
                    }
                }
                if (inputStream == null) {
                    throw th;
                }
                try {
                    inputStream.close();
                    throw th;
                } catch (Exception e8) {
                    zd4.g(e8, true);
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

    public static pb8 f() {
        pb8 pb8Var;
        pb8 pb8Var2 = j;
        if (pb8Var2 != null) {
            return pb8Var2;
        }
        synchronized (pb8.class) {
            pb8Var = j;
            if (pb8Var == null) {
                pb8Var = new pb8();
                j = pb8Var;
            }
        }
        return pb8Var;
    }

    public static String h(String str, boolean z) {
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

    public static void i(String str, String str2, HashMap hashMap) {
        if (!hashMap.containsKey(str) || str2.equals(hashMap.get(str))) {
            hashMap.put(str, str2);
            return;
        }
        throw q28.b("The group ID " + str + " is associated with more than one pathway from variants", null);
    }

    public final ka1 a(String str) {
        Integer num;
        pb8 pb8Var = this;
        HashMap hashMap = pb8Var.d;
        ka1 ka1Var = (ka1) hashMap.get(str);
        if (ka1Var != null || (num = (Integer) pb8Var.b.get(str)) == null) {
            return ka1Var;
        }
        byte[] bArr = (byte[]) pb8Var.e;
        int intValue = num.intValue();
        ka1 ka1Var2 = new ka1();
        ka1Var2.a = "";
        ka1Var2.b = new ArrayList();
        ka1Var2.c = new ArrayList();
        ka1Var2.d = new ArrayList();
        ka1Var2.a = str;
        hashMap.put(str, ka1Var2);
        short j2 = pb8Var.j(intValue);
        short j3 = pb8Var.j(intValue + 4);
        short j4 = pb8Var.j(intValue + 8);
        int i = intValue + 12;
        ArrayList arrayList = new ArrayList(5);
        while (true) {
            String l = pb8Var.l(i);
            if (l.length() == 0) {
                break;
            }
            arrayList.add(l);
            i += l.length() + 1;
        }
        ka1Var2.b = arrayList;
        int i2 = i + 1;
        ArrayList arrayList2 = new ArrayList(5);
        while (true) {
            String l2 = pb8Var.l(i2);
            if (l2.length() == 0) {
                break;
            }
            arrayList2.add(l2);
            i2 += l2.length() + 1;
        }
        ka1Var2.c = arrayList2;
        ArrayList arrayList3 = new ArrayList(j4);
        int i3 = intValue + j2;
        int i4 = i3;
        int i5 = 0;
        while (i5 < j4) {
            rw9 rw9Var = new rw9();
            rw9Var.b = new ArrayList();
            rw9Var.a = pb8Var.j(i4);
            short j5 = pb8Var.j(i4 + 2);
            i4 += 4;
            ArrayList arrayList4 = new ArrayList(j5);
            int i6 = 0;
            while (i6 < j5) {
                qb8 qb8Var = new qb8();
                qb8Var.a = pb8Var.k(i4);
                qb8Var.b = pb8Var.k(i4 + 4);
                byte b = bArr[i4 + 8];
                qb8Var.c = bArr[i4 + 9];
                byte b2 = bArr[i4 + 10];
                byte b3 = bArr[i4 + 11];
                qb8Var.d = bArr[i4 + 12];
                byte b4 = bArr[i4 + 13];
                short j6 = pb8Var.j(i4 + 14);
                i4 += 16;
                String l3 = pb8Var.l(i3 + j3 + j6);
                qb8Var.e = l3;
                int indexOf = l3.indexOf("[[");
                if (indexOf != -1) {
                    qb8Var.e = qb8Var.e.substring(0, indexOf).concat(qb8Var.e.substring(qb8Var.e.indexOf("]]") + 2));
                }
                arrayList4.add(qb8Var);
                i6++;
                pb8Var = this;
            }
            rw9Var.b = arrayList4;
            arrayList3.add(rw9Var);
            i5++;
            pb8Var = this;
        }
        ka1Var2.d = arrayList3;
        return ka1Var2;
    }

    public final or5 b(List list, HashMap hashMap) {
        boolean z;
        pb8 pb8Var;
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
            hk5 hk5Var = (hk5) list.get(i);
            Uri uri = hk5Var.a;
            pk5 pk5Var = new pk5(hk5Var.b, hk5Var.e, hk5Var.d);
            if (z && (str = (String) hashMap.get(hk5Var.c)) == null) {
                pb8Var = this;
            } else {
                Uri uri2 = hk5Var.a;
                pb8Var = this;
                pb8Var.g(uri2, str, i, arrayList, pk5Var, hashMap2, hashMap3);
            }
            i++;
            this = pb8Var;
        }
        pb8 pb8Var2 = this;
        if (z) {
            qk5 qk5Var = (qk5) ((or5) pb8Var2.f).get(0);
            qk5Var.getClass();
            as5 a = qk5Var.a();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!((qk5) arrayList.get(i2)).a().equals(a)) {
                    throw q28.b("The set of available pathway IDs of a rendition redundant group is inconsistent with variant redundant groups", null);
                }
            }
        }
        return or5.q(arrayList);
    }

    public final or5 c(int i) {
        jk5 jk5Var = (jk5) this.e;
        d();
        if (i == 1) {
            or5 or5Var = (or5) this.g;
            if (or5Var != null) {
                return or5Var;
            }
            or5 b = b(jk5Var.f, this.b);
            this.g = b;
            return b;
        }
        if (i == 2) {
            or5 or5Var2 = (or5) this.h;
            if (or5Var2 != null) {
                return or5Var2;
            }
            or5 b2 = b(jk5Var.g, this.c);
            this.h = b2;
            return b2;
        }
        if (i != 3) {
            te6.i("Invalid type for creating rendition redundant group list");
            return null;
        }
        or5 or5Var3 = (or5) this.i;
        if (or5Var3 != null) {
            return or5Var3;
        }
        or5 b3 = b(jk5Var.h, this.d);
        this.i = b3;
        return b3;
    }

    public final void d() {
        boolean z;
        jk5 jk5Var = (jk5) this.e;
        if (((or5) this.f) == null) {
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            int i = 0;
            while (true) {
                int size = jk5Var.e.size();
                z = this.a;
                if (i >= size) {
                    break;
                }
                ik5 ik5Var = (ik5) jk5Var.e.get(i);
                pb8 pb8Var = this;
                String g = pb8Var.g(ik5Var.a, ik5Var.g, i, arrayList, new pk5(ik5Var.b, ik5Var.h, null), hashMap, hashMap2);
                if (z) {
                    String str = ik5Var.c;
                    if (str != null) {
                        i(str, g, pb8Var.b);
                    }
                    String str2 = ik5Var.d;
                    if (str2 != null) {
                        i(str2, g, pb8Var.c);
                    }
                    String str3 = ik5Var.e;
                    if (str3 != null) {
                        i(str3, g, pb8Var.d);
                    }
                }
                i++;
                this = pb8Var;
            }
            pb8 pb8Var2 = this;
            or5 q = or5.q(arrayList);
            pb8Var2.f = q;
            if (z) {
                qk5 qk5Var = (qk5) q.get(0);
                qk5Var.getClass();
                as5 a = qk5Var.a();
                for (int i2 = 1; i2 < ((or5) pb8Var2.f).size(); i2++) {
                    if (!((qk5) ((or5) pb8Var2.f).get(i2)).a().equals(a)) {
                        throw q28.b("The set of available pathway IDs is inconsistent among variant redundant groups", null);
                    }
                }
            }
        }
    }

    public final String e(String str) {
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
                ka1 ka1Var = null;
                if (sb2.startsWith("+")) {
                    String substring = sb2.substring(1);
                    int i = 0;
                    while (i < 3 && i < substring.length()) {
                        i++;
                        ka1Var = a(substring.substring(0, i));
                        if (ka1Var != null) {
                            break;
                        }
                    }
                    if (ka1Var != null) {
                        return "+" + ka1Var.a(substring);
                    }
                } else {
                    ka1 a = a((String) this.h);
                    if (a != null) {
                        ArrayList arrayList = a.c;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= size) {
                                str2 = null;
                                break;
                            }
                            Object obj = arrayList.get(i2);
                            i2++;
                            str2 = (String) obj;
                            if (sb2.startsWith(str2)) {
                                break;
                            }
                        }
                        if (str2 == null) {
                            return a.a(sb2);
                        }
                        String substring2 = sb2.substring(str2.length());
                        int i3 = 0;
                        while (i3 < 3 && i3 < substring2.length()) {
                            i3++;
                            ka1Var = a(substring2.substring(0, i3));
                            if (ka1Var != null) {
                                break;
                            }
                        }
                        if (ka1Var != null) {
                            substring2 = ka1Var.a(substring2);
                        }
                        if (substring2.length() == 0) {
                            return str2;
                        }
                        return str2 + " " + substring2;
                    }
                }
            } catch (Exception e) {
                zd4.g(e, true);
                return str;
            }
        }
        return str;
    }

    public final String g(Uri uri, String str, int i, ArrayList arrayList, pk5 pk5Var, HashMap hashMap, HashMap hashMap2) {
        int i2;
        String str2;
        Integer num = (Integer) hashMap.get(pk5Var);
        int i3 = 1;
        if (num == null) {
            if (str == null) {
                hashMap2.put(pk5Var, 1);
                str = ".";
            } else {
                hashMap2.put(pk5Var, 0);
            }
            qk5 qk5Var = new qk5(pk5Var, str, uri, i);
            hashMap.put(pk5Var, Integer.valueOf(arrayList.size()));
            arrayList.add(qk5Var);
            return str;
        }
        if (str == null) {
            Integer num2 = (Integer) hashMap2.get(pk5Var);
            num2.getClass();
            int intValue = num2.intValue();
            if (this.a && intValue >= 1) {
                throw q28.b("At most one playlist URL within an HlsRedundantGroup can have an undefined pathway when Content Steering is enabled", null);
            }
            int i4 = intValue + 1;
            if (i4 <= 1) {
                y1f.c(i4, "invalid count: %s", i4 >= 0);
                str2 = i4 == 0 ? "" : ".";
            } else {
                long j2 = i4;
                int i5 = (int) j2;
                if (i5 != j2) {
                    throw new ArrayIndexOutOfBoundsException(rw6.n(j2, "Required array size too large: "));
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
            hashMap2.put(pk5Var, Integer.valueOf(i4));
            str = str2;
        }
        qk5 qk5Var2 = (qk5) arrayList.get(num.intValue());
        Uri uri2 = (Uri) qk5Var2.b.get(str);
        if (uri2 == null || uri.equals(uri2)) {
            qk5Var2.b.put(str, uri);
            if (i != -1) {
                qk5Var2.c.add(Integer.valueOf(i));
            }
            return str;
        }
        throw q28.b("Different playlist URLs are found for pathway ID " + str + " within the HlsRedundantGroup", null);
    }

    public final short j(int i) {
        if (i + 2 > ((byte[]) this.e).length) {
            return (short) 0;
        }
        ((ByteBuffer) this.f).position(i);
        return ((ByteBuffer) this.f).getShort();
    }

    public final int k(int i) {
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
    public final String l(int i) {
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

    public pb8(jk5 jk5Var) {
        this.e = jk5Var;
        this.a = jk5Var.n != null;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
