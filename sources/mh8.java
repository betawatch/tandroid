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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class mh8 {
    public static volatile mh8 j;
    public final boolean a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public final Object e;
    public Object f;
    public Serializable g;
    public Serializable h;
    public Serializable i;

    public mh8() {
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
                this.b = new HashMap(xw7.d4);
                this.c = new HashMap(xw7.d4);
                this.d = new HashMap(10);
                this.i = new HashMap(xw7.d4);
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

    public static mh8 g() {
        mh8 mh8Var;
        mh8 mh8Var2 = j;
        if (mh8Var2 != null) {
            return mh8Var2;
        }
        synchronized (mh8.class) {
            mh8Var = j;
            if (mh8Var == null) {
                mh8Var = new mh8();
                j = mh8Var;
            }
        }
        return mh8Var;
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
        throw p88.b("The group ID " + str + " is associated with more than one pathway from variants", null);
    }

    public final hb1 a(String str) {
        Integer num;
        mh8 mh8Var = this;
        HashMap hashMap = mh8Var.d;
        hb1 hb1Var = (hb1) hashMap.get(str);
        if (hb1Var != null || (num = (Integer) mh8Var.b.get(str)) == null) {
            return hb1Var;
        }
        byte[] bArr = (byte[]) mh8Var.e;
        int intValue = num.intValue();
        hb1 hb1Var2 = new hb1();
        hb1Var2.a = new ArrayList();
        hb1Var2.b = "";
        hb1Var2.c = new ArrayList();
        hb1Var2.d = new ArrayList();
        hb1Var2.e = new ArrayList();
        hb1Var2.b = str;
        hb1Var2.a = (ArrayList) mh8Var.c.get(str);
        hashMap.put(str, hb1Var2);
        short k = mh8Var.k(intValue);
        short k2 = mh8Var.k(intValue + 4);
        short k3 = mh8Var.k(intValue + 8);
        int i = intValue + 12;
        ArrayList arrayList = new ArrayList(5);
        while (true) {
            String m = mh8Var.m(i);
            if (m.length() == 0) {
                break;
            }
            arrayList.add(m);
            i += m.length() + 1;
        }
        hb1Var2.c = arrayList;
        int i2 = i + 1;
        ArrayList arrayList2 = new ArrayList(5);
        while (true) {
            String m2 = mh8Var.m(i2);
            if (m2.length() == 0) {
                break;
            }
            arrayList2.add(m2);
            i2 += m2.length() + 1;
        }
        hb1Var2.d = arrayList2;
        ArrayList arrayList3 = new ArrayList(k3);
        int i3 = intValue + k;
        int i4 = i3;
        int i5 = 0;
        while (i5 < k3) {
            q2a q2aVar = new q2a();
            q2aVar.b = new ArrayList();
            q2aVar.a = mh8Var.k(i4);
            short k4 = mh8Var.k(i4 + 2);
            i4 += 4;
            ArrayList arrayList4 = new ArrayList(k4);
            int i6 = 0;
            while (i6 < k4) {
                nh8 nh8Var = new nh8();
                nh8Var.a = mh8Var.l(i4);
                nh8Var.b = mh8Var.l(i4 + 4);
                byte b = bArr[i4 + 8];
                nh8Var.c = bArr[i4 + 9];
                byte b2 = bArr[i4 + 10];
                byte b3 = bArr[i4 + 11];
                nh8Var.d = bArr[i4 + 12];
                byte b4 = bArr[i4 + 13];
                short k5 = mh8Var.k(i4 + 14);
                i4 += 16;
                String m3 = mh8Var.m(i3 + k2 + k5);
                nh8Var.e = m3;
                int indexOf = m3.indexOf("[[");
                if (indexOf != -1) {
                    nh8Var.e = nh8Var.e.substring(0, indexOf).concat(nh8Var.e.substring(nh8Var.e.indexOf("]]") + 2));
                }
                arrayList4.add(nh8Var);
                i6++;
                mh8Var = this;
            }
            q2aVar.b = arrayList4;
            arrayList3.add(q2aVar);
            i5++;
            mh8Var = this;
        }
        hb1Var2.e = arrayList3;
        return hb1Var2;
    }

    public final lv5 b(List list, HashMap hashMap) {
        boolean z;
        mh8 mh8Var;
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
            eo5 eo5Var = (eo5) list.get(i);
            Uri uri = eo5Var.a;
            mo5 mo5Var = new mo5(eo5Var.b, eo5Var.e, eo5Var.d);
            if (z && (str = (String) hashMap.get(eo5Var.c)) == null) {
                mh8Var = this;
            } else {
                Uri uri2 = eo5Var.a;
                mh8Var = this;
                mh8Var.h(uri2, str, i, arrayList, mo5Var, hashMap2, hashMap3);
            }
            i++;
            this = mh8Var;
        }
        mh8 mh8Var2 = this;
        if (z) {
            no5 no5Var = (no5) ((lv5) mh8Var2.f).get(0);
            no5Var.getClass();
            xv5 a = no5Var.a();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!((no5) arrayList.get(i2)).a().equals(a)) {
                    throw p88.b("The set of available pathway IDs of a rendition redundant group is inconsistent with variant redundant groups", null);
                }
            }
        }
        return lv5.q(arrayList);
    }

    public final lv5 c(int i) {
        go5 go5Var = (go5) this.e;
        d();
        if (i == 1) {
            lv5 lv5Var = (lv5) this.g;
            if (lv5Var != null) {
                return lv5Var;
            }
            lv5 b = b(go5Var.f, this.b);
            this.g = b;
            return b;
        }
        if (i == 2) {
            lv5 lv5Var2 = (lv5) this.h;
            if (lv5Var2 != null) {
                return lv5Var2;
            }
            lv5 b2 = b(go5Var.g, this.c);
            this.h = b2;
            return b2;
        }
        if (i != 3) {
            vi6.i("Invalid type for creating rendition redundant group list");
            return null;
        }
        lv5 lv5Var3 = (lv5) this.i;
        if (lv5Var3 != null) {
            return lv5Var3;
        }
        lv5 b3 = b(go5Var.h, this.d);
        this.i = b3;
        return b3;
    }

    public final void d() {
        boolean z;
        go5 go5Var = (go5) this.e;
        if (((lv5) this.f) == null) {
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            int i = 0;
            while (true) {
                int size = go5Var.e.size();
                z = this.a;
                if (i >= size) {
                    break;
                }
                fo5 fo5Var = (fo5) go5Var.e.get(i);
                mh8 mh8Var = this;
                String h = mh8Var.h(fo5Var.a, fo5Var.g, i, arrayList, new mo5(fo5Var.b, fo5Var.h, null), hashMap, hashMap2);
                if (z) {
                    String str = fo5Var.c;
                    if (str != null) {
                        j(str, h, mh8Var.b);
                    }
                    String str2 = fo5Var.d;
                    if (str2 != null) {
                        j(str2, h, mh8Var.c);
                    }
                    String str3 = fo5Var.e;
                    if (str3 != null) {
                        j(str3, h, mh8Var.d);
                    }
                }
                i++;
                this = mh8Var;
            }
            mh8 mh8Var2 = this;
            lv5 q = lv5.q(arrayList);
            mh8Var2.f = q;
            if (z) {
                no5 no5Var = (no5) q.get(0);
                no5Var.getClass();
                xv5 a = no5Var.a();
                for (int i2 = 1; i2 < ((lv5) mh8Var2.f).size(); i2++) {
                    if (!((no5) ((lv5) mh8Var2.f).get(i2)).a().equals(a)) {
                        throw p88.b("The set of available pathway IDs is inconsistent among variant redundant groups", null);
                    }
                }
            }
        }
    }

    public final hb1 e(String str) {
        hb1 hb1Var = null;
        int i = 0;
        while (i < 3 && i < str.length()) {
            i++;
            hb1Var = a(str.substring(0, i));
            if (hb1Var != null) {
                break;
            }
        }
        return hb1Var;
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
                    hb1 e = e(substring);
                    if (e != null) {
                        return "+" + e.a(substring);
                    }
                } else {
                    hb1 a = a((String) this.h);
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
                        hb1 e2 = e(substring2);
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

    public final String h(Uri uri, String str, int i, ArrayList arrayList, mo5 mo5Var, HashMap hashMap, HashMap hashMap2) {
        int i2;
        String str2;
        Integer num = (Integer) hashMap.get(mo5Var);
        int i3 = 1;
        if (num == null) {
            if (str == null) {
                hashMap2.put(mo5Var, 1);
                str = ".";
            } else {
                hashMap2.put(mo5Var, 0);
            }
            no5 no5Var = new no5(mo5Var, str, uri, i);
            hashMap.put(mo5Var, Integer.valueOf(arrayList.size()));
            arrayList.add(no5Var);
            return str;
        }
        if (str == null) {
            Integer num2 = (Integer) hashMap2.get(mo5Var);
            num2.getClass();
            int intValue = num2.intValue();
            if (this.a && intValue >= 1) {
                throw p88.b("At most one playlist URL within an HlsRedundantGroup can have an undefined pathway when Content Steering is enabled", null);
            }
            int i4 = intValue + 1;
            if (i4 <= 1) {
                vaf.c(i4, "invalid count: %s", i4 >= 0);
                str2 = i4 == 0 ? "" : ".";
            } else {
                long j2 = i4;
                int i5 = (int) j2;
                if (i5 != j2) {
                    throw new ArrayIndexOutOfBoundsException(j47.n(j2, "Required array size too large: "));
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
            hashMap2.put(mo5Var, Integer.valueOf(i4));
            str = str2;
        }
        no5 no5Var2 = (no5) arrayList.get(num.intValue());
        Uri uri2 = (Uri) no5Var2.b.get(str);
        if (uri2 == null || uri.equals(uri2)) {
            no5Var2.b.put(str, uri);
            if (i != -1) {
                no5Var2.c.add(Integer.valueOf(i));
            }
            return str;
        }
        throw p88.b("Different playlist URLs are found for pathway ID " + str + " within the HlsRedundantGroup", null);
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

    public mh8(go5 go5Var) {
        this.e = go5Var;
        this.a = go5Var.n != null;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
