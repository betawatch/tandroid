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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ka8 {
    public static volatile ka8 j;
    public final boolean a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public final Object e;
    public Object f;
    public Serializable g;
    public Serializable h;
    public Serializable i;

    public ka8() {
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
                    ed4.g(e2, true);
                }
                try {
                    inputStream.close();
                } catch (Exception e3) {
                    ed4.g(e3, true);
                }
                this.g = Locale.getDefault().getCountry().toLowerCase();
                this.b = new HashMap(lq7.d4);
                this.c = new HashMap(lq7.d4);
                this.d = new HashMap(10);
                this.i = new HashMap(lq7.d4);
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
                        ed4.g(e5, true);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e6) {
                        ed4.g(e6, true);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception e7) {
                        ed4.g(e7, true);
                    }
                }
                if (inputStream == null) {
                    throw th;
                }
                try {
                    inputStream.close();
                    throw th;
                } catch (Exception e8) {
                    ed4.g(e8, true);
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

    public static ka8 f() {
        ka8 ka8Var;
        ka8 ka8Var2 = j;
        if (ka8Var2 != null) {
            return ka8Var2;
        }
        synchronized (ka8.class) {
            ka8Var = j;
            if (ka8Var == null) {
                ka8Var = new ka8();
                j = ka8Var;
            }
        }
        return ka8Var;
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
        throw l18.b("The group ID " + str + " is associated with more than one pathway from variants", null);
    }

    public final y91 a(String str) {
        Integer num;
        ka8 ka8Var = this;
        HashMap hashMap = ka8Var.d;
        y91 y91Var = (y91) hashMap.get(str);
        if (y91Var != null || (num = (Integer) ka8Var.b.get(str)) == null) {
            return y91Var;
        }
        byte[] bArr = (byte[]) ka8Var.e;
        int intValue = num.intValue();
        y91 y91Var2 = new y91();
        y91Var2.a = "";
        y91Var2.b = new ArrayList();
        y91Var2.c = new ArrayList();
        y91Var2.d = new ArrayList();
        y91Var2.a = str;
        hashMap.put(str, y91Var2);
        short j2 = ka8Var.j(intValue);
        short j3 = ka8Var.j(intValue + 4);
        short j4 = ka8Var.j(intValue + 8);
        int i = intValue + 12;
        ArrayList arrayList = new ArrayList(5);
        while (true) {
            String l = ka8Var.l(i);
            if (l.length() == 0) {
                break;
            }
            arrayList.add(l);
            i += l.length() + 1;
        }
        y91Var2.b = arrayList;
        int i2 = i + 1;
        ArrayList arrayList2 = new ArrayList(5);
        while (true) {
            String l2 = ka8Var.l(i2);
            if (l2.length() == 0) {
                break;
            }
            arrayList2.add(l2);
            i2 += l2.length() + 1;
        }
        y91Var2.c = arrayList2;
        ArrayList arrayList3 = new ArrayList(j4);
        int i3 = intValue + j2;
        int i4 = i3;
        int i5 = 0;
        while (i5 < j4) {
            ov9 ov9Var = new ov9();
            ov9Var.b = new ArrayList();
            ov9Var.a = ka8Var.j(i4);
            short j5 = ka8Var.j(i4 + 2);
            i4 += 4;
            ArrayList arrayList4 = new ArrayList(j5);
            int i6 = 0;
            while (i6 < j5) {
                la8 la8Var = new la8();
                la8Var.a = ka8Var.k(i4);
                la8Var.b = ka8Var.k(i4 + 4);
                byte b = bArr[i4 + 8];
                la8Var.c = bArr[i4 + 9];
                byte b2 = bArr[i4 + 10];
                byte b3 = bArr[i4 + 11];
                la8Var.d = bArr[i4 + 12];
                byte b4 = bArr[i4 + 13];
                short j6 = ka8Var.j(i4 + 14);
                i4 += 16;
                String l3 = ka8Var.l(i3 + j3 + j6);
                la8Var.e = l3;
                int indexOf = l3.indexOf("[[");
                if (indexOf != -1) {
                    la8Var.e = la8Var.e.substring(0, indexOf).concat(la8Var.e.substring(la8Var.e.indexOf("]]") + 2));
                }
                arrayList4.add(la8Var);
                i6++;
                ka8Var = this;
            }
            ov9Var.b = arrayList4;
            arrayList3.add(ov9Var);
            i5++;
            ka8Var = this;
        }
        y91Var2.d = arrayList3;
        return y91Var2;
    }

    public final sq5 b(List list, HashMap hashMap) {
        boolean z;
        ka8 ka8Var;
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
            kj5 kj5Var = (kj5) list.get(i);
            Uri uri = kj5Var.a;
            sj5 sj5Var = new sj5(kj5Var.b, kj5Var.e, kj5Var.d);
            if (z && (str = (String) hashMap.get(kj5Var.c)) == null) {
                ka8Var = this;
            } else {
                Uri uri2 = kj5Var.a;
                ka8Var = this;
                ka8Var.g(uri2, str, i, arrayList, sj5Var, hashMap2, hashMap3);
            }
            i++;
            this = ka8Var;
        }
        ka8 ka8Var2 = this;
        if (z) {
            tj5 tj5Var = (tj5) ((sq5) ka8Var2.f).get(0);
            tj5Var.getClass();
            er5 a = tj5Var.a();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!((tj5) arrayList.get(i2)).a().equals(a)) {
                    throw l18.b("The set of available pathway IDs of a rendition redundant group is inconsistent with variant redundant groups", null);
                }
            }
        }
        return sq5.q(arrayList);
    }

    public final sq5 c(int i) {
        mj5 mj5Var = (mj5) this.e;
        d();
        if (i == 1) {
            sq5 sq5Var = (sq5) this.g;
            if (sq5Var != null) {
                return sq5Var;
            }
            sq5 b = b(mj5Var.f, this.b);
            this.g = b;
            return b;
        }
        if (i == 2) {
            sq5 sq5Var2 = (sq5) this.h;
            if (sq5Var2 != null) {
                return sq5Var2;
            }
            sq5 b2 = b(mj5Var.g, this.c);
            this.h = b2;
            return b2;
        }
        if (i != 3) {
            wd6.i("Invalid type for creating rendition redundant group list");
            return null;
        }
        sq5 sq5Var3 = (sq5) this.i;
        if (sq5Var3 != null) {
            return sq5Var3;
        }
        sq5 b3 = b(mj5Var.h, this.d);
        this.i = b3;
        return b3;
    }

    public final void d() {
        boolean z;
        mj5 mj5Var = (mj5) this.e;
        if (((sq5) this.f) == null) {
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            int i = 0;
            while (true) {
                int size = mj5Var.e.size();
                z = this.a;
                if (i >= size) {
                    break;
                }
                lj5 lj5Var = (lj5) mj5Var.e.get(i);
                ka8 ka8Var = this;
                String g = ka8Var.g(lj5Var.a, lj5Var.g, i, arrayList, new sj5(lj5Var.b, lj5Var.h, null), hashMap, hashMap2);
                if (z) {
                    String str = lj5Var.c;
                    if (str != null) {
                        i(str, g, ka8Var.b);
                    }
                    String str2 = lj5Var.d;
                    if (str2 != null) {
                        i(str2, g, ka8Var.c);
                    }
                    String str3 = lj5Var.e;
                    if (str3 != null) {
                        i(str3, g, ka8Var.d);
                    }
                }
                i++;
                this = ka8Var;
            }
            ka8 ka8Var2 = this;
            sq5 q = sq5.q(arrayList);
            ka8Var2.f = q;
            if (z) {
                tj5 tj5Var = (tj5) q.get(0);
                tj5Var.getClass();
                er5 a = tj5Var.a();
                for (int i2 = 1; i2 < ((sq5) ka8Var2.f).size(); i2++) {
                    if (!((tj5) ((sq5) ka8Var2.f).get(i2)).a().equals(a)) {
                        throw l18.b("The set of available pathway IDs is inconsistent among variant redundant groups", null);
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
                y91 y91Var = null;
                if (sb2.startsWith("+")) {
                    String substring = sb2.substring(1);
                    int i = 0;
                    while (i < 3 && i < substring.length()) {
                        i++;
                        y91Var = a(substring.substring(0, i));
                        if (y91Var != null) {
                            break;
                        }
                    }
                    if (y91Var != null) {
                        return "+" + y91Var.a(substring);
                    }
                } else {
                    y91 a = a((String) this.h);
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
                            y91Var = a(substring2.substring(0, i3));
                            if (y91Var != null) {
                                break;
                            }
                        }
                        if (y91Var != null) {
                            substring2 = y91Var.a(substring2);
                        }
                        if (substring2.length() == 0) {
                            return str2;
                        }
                        return str2 + " " + substring2;
                    }
                }
            } catch (Exception e) {
                ed4.g(e, true);
                return str;
            }
        }
        return str;
    }

    public final String g(Uri uri, String str, int i, ArrayList arrayList, sj5 sj5Var, HashMap hashMap, HashMap hashMap2) {
        int i2;
        String str2;
        Integer num = (Integer) hashMap.get(sj5Var);
        int i3 = 1;
        if (num == null) {
            if (str == null) {
                hashMap2.put(sj5Var, 1);
                str = ".";
            } else {
                hashMap2.put(sj5Var, 0);
            }
            tj5 tj5Var = new tj5(sj5Var, str, uri, i);
            hashMap.put(sj5Var, Integer.valueOf(arrayList.size()));
            arrayList.add(tj5Var);
            return str;
        }
        if (str == null) {
            Integer num2 = (Integer) hashMap2.get(sj5Var);
            num2.getClass();
            int intValue = num2.intValue();
            if (this.a && intValue >= 1) {
                throw l18.b("At most one playlist URL within an HlsRedundantGroup can have an undefined pathway when Content Steering is enabled", null);
            }
            int i4 = intValue + 1;
            if (i4 <= 1) {
                u0f.c(i4, "invalid count: %s", i4 >= 0);
                str2 = i4 == 0 ? "" : ".";
            } else {
                long j2 = i4;
                int i5 = (int) j2;
                if (i5 != j2) {
                    throw new ArrayIndexOutOfBoundsException(uv6.n(j2, "Required array size too large: "));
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
            hashMap2.put(sj5Var, Integer.valueOf(i4));
            str = str2;
        }
        tj5 tj5Var2 = (tj5) arrayList.get(num.intValue());
        Uri uri2 = (Uri) tj5Var2.b.get(str);
        if (uri2 == null || uri.equals(uri2)) {
            tj5Var2.b.put(str, uri);
            if (i != -1) {
                tj5Var2.c.add(Integer.valueOf(i));
            }
            return str;
        }
        throw l18.b("Different playlist URLs are found for pathway ID " + str + " within the HlsRedundantGroup", null);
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

    public ka8(mj5 mj5Var) {
        this.e = mj5Var;
        this.a = mj5Var.n != null;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
