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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class o98 {
    public static volatile o98 j;
    public final boolean a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public final Object e;
    public Object f;
    public Serializable g;
    public Serializable h;
    public Serializable i;

    public o98() {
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
                    fd4.g(e2, true);
                }
                try {
                    inputStream.close();
                } catch (Exception e3) {
                    fd4.g(e3, true);
                }
                this.g = Locale.getDefault().getCountry().toLowerCase();
                this.b = new HashMap(op7.d4);
                this.c = new HashMap(op7.d4);
                this.d = new HashMap(10);
                this.i = new HashMap(op7.d4);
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
                        fd4.g(e5, true);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e6) {
                        fd4.g(e6, true);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception e7) {
                        fd4.g(e7, true);
                    }
                }
                if (inputStream == null) {
                    throw th;
                }
                try {
                    inputStream.close();
                    throw th;
                } catch (Exception e8) {
                    fd4.g(e8, true);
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

    public static o98 f() {
        o98 o98Var;
        o98 o98Var2 = j;
        if (o98Var2 != null) {
            return o98Var2;
        }
        synchronized (o98.class) {
            o98Var = j;
            if (o98Var == null) {
                o98Var = new o98();
                j = o98Var;
            }
        }
        return o98Var;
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
        throw q08.b("The group ID " + str + " is associated with more than one pathway from variants", null);
    }

    public final ya1 a(String str) {
        Integer num;
        o98 o98Var = this;
        HashMap hashMap = o98Var.d;
        ya1 ya1Var = (ya1) hashMap.get(str);
        if (ya1Var != null || (num = (Integer) o98Var.b.get(str)) == null) {
            return ya1Var;
        }
        byte[] bArr = (byte[]) o98Var.e;
        int intValue = num.intValue();
        ya1 ya1Var2 = new ya1();
        ya1Var2.a = "";
        ya1Var2.b = new ArrayList();
        ya1Var2.c = new ArrayList();
        ya1Var2.d = new ArrayList();
        ya1Var2.a = str;
        hashMap.put(str, ya1Var2);
        short j2 = o98Var.j(intValue);
        short j3 = o98Var.j(intValue + 4);
        short j4 = o98Var.j(intValue + 8);
        int i = intValue + 12;
        ArrayList arrayList = new ArrayList(5);
        while (true) {
            String l = o98Var.l(i);
            if (l.length() == 0) {
                break;
            }
            arrayList.add(l);
            i += l.length() + 1;
        }
        ya1Var2.b = arrayList;
        int i2 = i + 1;
        ArrayList arrayList2 = new ArrayList(5);
        while (true) {
            String l2 = o98Var.l(i2);
            if (l2.length() == 0) {
                break;
            }
            arrayList2.add(l2);
            i2 += l2.length() + 1;
        }
        ya1Var2.c = arrayList2;
        ArrayList arrayList3 = new ArrayList(j4);
        int i3 = intValue + j2;
        int i4 = i3;
        int i5 = 0;
        while (i5 < j4) {
            qu9 qu9Var = new qu9();
            qu9Var.b = new ArrayList();
            qu9Var.a = o98Var.j(i4);
            short j5 = o98Var.j(i4 + 2);
            i4 += 4;
            ArrayList arrayList4 = new ArrayList(j5);
            int i6 = 0;
            while (i6 < j5) {
                p98 p98Var = new p98();
                p98Var.a = o98Var.k(i4);
                p98Var.b = o98Var.k(i4 + 4);
                byte b = bArr[i4 + 8];
                p98Var.c = bArr[i4 + 9];
                byte b2 = bArr[i4 + 10];
                byte b3 = bArr[i4 + 11];
                p98Var.d = bArr[i4 + 12];
                byte b4 = bArr[i4 + 13];
                short j6 = o98Var.j(i4 + 14);
                i4 += 16;
                String l3 = o98Var.l(i3 + j3 + j6);
                p98Var.e = l3;
                int indexOf = l3.indexOf("[[");
                if (indexOf != -1) {
                    p98Var.e = p98Var.e.substring(0, indexOf).concat(p98Var.e.substring(p98Var.e.indexOf("]]") + 2));
                }
                arrayList4.add(p98Var);
                i6++;
                o98Var = this;
            }
            qu9Var.b = arrayList4;
            arrayList3.add(qu9Var);
            i5++;
            o98Var = this;
        }
        ya1Var2.d = arrayList3;
        return ya1Var2;
    }

    public final kq5 b(List list, HashMap hashMap) {
        boolean z;
        o98 o98Var;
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
            bj5 bj5Var = (bj5) list.get(i);
            Uri uri = bj5Var.a;
            jj5 jj5Var = new jj5(bj5Var.b, bj5Var.e, bj5Var.d);
            if (z && (str = (String) hashMap.get(bj5Var.c)) == null) {
                o98Var = this;
            } else {
                Uri uri2 = bj5Var.a;
                o98Var = this;
                o98Var.g(uri2, str, i, arrayList, jj5Var, hashMap2, hashMap3);
            }
            i++;
            this = o98Var;
        }
        o98 o98Var2 = this;
        if (z) {
            kj5 kj5Var = (kj5) ((kq5) o98Var2.f).get(0);
            kj5Var.getClass();
            wq5 a = kj5Var.a();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!((kj5) arrayList.get(i2)).a().equals(a)) {
                    throw q08.b("The set of available pathway IDs of a rendition redundant group is inconsistent with variant redundant groups", null);
                }
            }
        }
        return kq5.q(arrayList);
    }

    public final kq5 c(int i) {
        dj5 dj5Var = (dj5) this.e;
        d();
        if (i == 1) {
            kq5 kq5Var = (kq5) this.g;
            if (kq5Var != null) {
                return kq5Var;
            }
            kq5 b = b(dj5Var.f, this.b);
            this.g = b;
            return b;
        }
        if (i == 2) {
            kq5 kq5Var2 = (kq5) this.h;
            if (kq5Var2 != null) {
                return kq5Var2;
            }
            kq5 b2 = b(dj5Var.g, this.c);
            this.h = b2;
            return b2;
        }
        if (i != 3) {
            no5.i("Invalid type for creating rendition redundant group list");
            return null;
        }
        kq5 kq5Var3 = (kq5) this.i;
        if (kq5Var3 != null) {
            return kq5Var3;
        }
        kq5 b3 = b(dj5Var.h, this.d);
        this.i = b3;
        return b3;
    }

    public final void d() {
        boolean z;
        dj5 dj5Var = (dj5) this.e;
        if (((kq5) this.f) == null) {
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            int i = 0;
            while (true) {
                int size = dj5Var.e.size();
                z = this.a;
                if (i >= size) {
                    break;
                }
                cj5 cj5Var = (cj5) dj5Var.e.get(i);
                o98 o98Var = this;
                String g = o98Var.g(cj5Var.a, cj5Var.g, i, arrayList, new jj5(cj5Var.b, cj5Var.h, null), hashMap, hashMap2);
                if (z) {
                    String str = cj5Var.c;
                    if (str != null) {
                        i(str, g, o98Var.b);
                    }
                    String str2 = cj5Var.d;
                    if (str2 != null) {
                        i(str2, g, o98Var.c);
                    }
                    String str3 = cj5Var.e;
                    if (str3 != null) {
                        i(str3, g, o98Var.d);
                    }
                }
                i++;
                this = o98Var;
            }
            o98 o98Var2 = this;
            kq5 q = kq5.q(arrayList);
            o98Var2.f = q;
            if (z) {
                kj5 kj5Var = (kj5) q.get(0);
                kj5Var.getClass();
                wq5 a = kj5Var.a();
                for (int i2 = 1; i2 < ((kq5) o98Var2.f).size(); i2++) {
                    if (!((kj5) ((kq5) o98Var2.f).get(i2)).a().equals(a)) {
                        throw q08.b("The set of available pathway IDs is inconsistent among variant redundant groups", null);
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
                ya1 ya1Var = null;
                if (sb2.startsWith("+")) {
                    String substring = sb2.substring(1);
                    int i = 0;
                    while (i < 3 && i < substring.length()) {
                        i++;
                        ya1Var = a(substring.substring(0, i));
                        if (ya1Var != null) {
                            break;
                        }
                    }
                    if (ya1Var != null) {
                        return "+" + ya1Var.a(substring);
                    }
                } else {
                    ya1 a = a((String) this.h);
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
                            ya1Var = a(substring2.substring(0, i3));
                            if (ya1Var != null) {
                                break;
                            }
                        }
                        if (ya1Var != null) {
                            substring2 = ya1Var.a(substring2);
                        }
                        if (substring2.length() == 0) {
                            return str2;
                        }
                        return str2 + " " + substring2;
                    }
                }
            } catch (Exception e) {
                fd4.g(e, true);
                return str;
            }
        }
        return str;
    }

    public final String g(Uri uri, String str, int i, ArrayList arrayList, jj5 jj5Var, HashMap hashMap, HashMap hashMap2) {
        int i2;
        String str2;
        Integer num = (Integer) hashMap.get(jj5Var);
        int i3 = 1;
        if (num == null) {
            if (str == null) {
                hashMap2.put(jj5Var, 1);
                str = ".";
            } else {
                hashMap2.put(jj5Var, 0);
            }
            kj5 kj5Var = new kj5(jj5Var, str, uri, i);
            hashMap.put(jj5Var, Integer.valueOf(arrayList.size()));
            arrayList.add(kj5Var);
            return str;
        }
        if (str == null) {
            Integer num2 = (Integer) hashMap2.get(jj5Var);
            num2.getClass();
            int intValue = num2.intValue();
            if (this.a && intValue >= 1) {
                throw q08.b("At most one playlist URL within an HlsRedundantGroup can have an undefined pathway when Content Steering is enabled", null);
            }
            int i4 = intValue + 1;
            if (i4 <= 1) {
                kze.c(i4, "invalid count: %s", i4 >= 0);
                str2 = i4 == 0 ? "" : ".";
            } else {
                long j2 = i4;
                int i5 = (int) j2;
                if (i5 != j2) {
                    throw new ArrayIndexOutOfBoundsException(ow6.n(j2, "Required array size too large: "));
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
            hashMap2.put(jj5Var, Integer.valueOf(i4));
            str = str2;
        }
        kj5 kj5Var2 = (kj5) arrayList.get(num.intValue());
        Uri uri2 = (Uri) kj5Var2.b.get(str);
        if (uri2 == null || uri.equals(uri2)) {
            kj5Var2.b.put(str, uri);
            if (i != -1) {
                kj5Var2.c.add(Integer.valueOf(i));
            }
            return str;
        }
        throw q08.b("Different playlist URLs are found for pathway ID " + str + " within the HlsRedundantGroup", null);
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

    public o98(dj5 dj5Var) {
        this.e = dj5Var;
        this.a = dj5Var.n != null;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
