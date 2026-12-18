// default package

import android.util.LruCache;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import j$.util.Objects;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class sw6 implements i85, afa {
    public static final sw6[] h = new sw6[4];
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public sw6(int i, xw6 xw6Var) {
        long[] jArr;
        byte b = 0;
        this.a = (byte) 0;
        this.e = new HashMap();
        this.f = new LruCache(48);
        this.b = i;
        this.c = xw6Var;
        qw6 c = xw6Var.c(xw6Var.j().index, new vw6(xw6Var, b));
        byte[] g = c.g((int) c.c, 0L);
        if (g.length < 16 || !"MAPINDEX".equals(new String(g, 0, 8, StandardCharsets.US_ASCII))) {
            nn6.o("bad map index");
            throw null;
        }
        int s = s(8, g);
        int s2 = s(12, g);
        if (s != 1 || s2 < 0 || (s2 << 3) + 16 > g.length) {
            nn6.o(y40.h(s, s2, "unsupported map index ", "/"));
            throw null;
        }
        this.d = new long[s2];
        int i2 = 0;
        while (true) {
            jArr = (long[]) this.d;
            if (i2 >= s2) {
                break;
            }
            int i3 = i2 << 3;
            jArr[i2] = (s(i3 + 16, g) & 4294967295L) | (s(i3 + 20, g) << 32);
            i2++;
        }
        Arrays.sort(jArr);
        qw6 c2 = xw6Var.c(xw6Var.j().style, new vw6(xw6Var, b));
        ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(c2.g((int) c2.c, 0L)));
        try {
            byte[] bArr = new byte[TLObject.FLAG_13];
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    zipInputStream.close();
                    return;
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    int read = zipInputStream.read(bArr);
                    if (read > 0) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                }
                ((HashMap) this.e).put(nextEntry.getName(), byteArrayOutputStream.toString("UTF-8"));
            }
        } catch (Throwable th) {
            try {
                zipInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void d(float[] fArr, int i, float f, float f2, float f3, float f4) {
        int i2 = i << 3;
        fArr[i2] = f;
        fArr[i2 + 1] = f2;
        fArr[i2 + 2] = f3;
        fArr[i2 + 3] = f2;
        fArr[i2 + 4] = f3;
        fArr[i2 + 5] = f4;
        fArr[i2 + 6] = f;
        fArr[i2 + 7] = f4;
    }

    public static /* synthetic */ void m(sw6 sw6Var, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = sw6Var.b;
        }
        sw6Var.l(i, str, (i2 & 4) != 0 ? "" : "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
        throw null;
    }

    public static int s(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static sw6 t(int i) {
        xw6 d = xw6.d(i);
        int h2 = d.h();
        sw6[] sw6VarArr = h;
        synchronized (sw6VarArr) {
            sw6 sw6Var = sw6VarArr[i];
            if (sw6Var != null && sw6Var.b == h2) {
                return sw6Var;
            }
            sw6 sw6Var2 = new sw6(h2, d);
            synchronized (sw6VarArr) {
                sw6VarArr[i] = sw6Var2;
            }
            return sw6Var2;
        }
    }

    public final void A(char c) {
        int i = this.b;
        if (i > 0 && c == '\"') {
            try {
                this.b = i - 1;
                String k = k();
                this.b = i;
                if (j36.a(k, "null")) {
                    l(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        n(kbe.a(c), true);
        throw null;
    }

    public final void B(int i) {
        int[] iArr = (int[]) this.e;
        if (iArr[i] != 0) {
            return;
        }
        iArr[i] = 1;
        for (x0c x0cVar : ((x0c[][]) this.d)[i]) {
            B(x0cVar.a.b);
            x0c[] x0cVarArr = (x0c[]) this.c;
            int i2 = this.b;
            this.b = i2 - 1;
            x0cVarArr[i2] = x0cVar;
        }
        iArr[i] = 2;
    }

    @Override // i85
    public final synchronized void G() {
        pac pacVar = (pac) ((ArrayDeque) this.f).poll();
        byte b = 1;
        if (pacVar == null) {
            this.b++;
            return;
        }
        ((pyc) this.e).f(new mg1(this, pacVar, (byte) 4), true);
        pac pacVar2 = (pac) ((ArrayDeque) this.f).peek();
        if (pacVar2 != null && pacVar2.b == Long.MIN_VALUE) {
            pyc pycVar = (pyc) this.e;
            k85 k85Var = (k85) this.d;
            Objects.requireNonNull(k85Var);
            pycVar.f(new ng1(k85Var, b), true);
            ((ArrayDeque) this.f).remove();
        }
    }

    @Override // i85
    public final synchronized void O0() {
        this.b = 0;
        ((ArrayDeque) this.f).clear();
    }

    public final int a(int i, CharSequence charSequence) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.e).append((char) (o(i + 3, charSequence) + (o(i, charSequence) << 12) + (o(i + 1, charSequence) << 8) + (o(i + 2, charSequence) << 4)));
            return i2;
        }
        this.b = i;
        if (i2 < charSequence.length()) {
            return a(this.b, charSequence);
        }
        m(this, "Unexpected EOF during unicode escape", 0, 6);
        throw null;
    }

    @Override // afa
    public final void b(jd8 jd8Var) {
        pbc pbcVar;
        pbc pbcVar2;
        SparseArray sparseArray;
        int i;
        eg1 eg1Var;
        int i2;
        int i3;
        pbc pbcVar3;
        SparseArray sparseArray2 = (SparseArray) this.d;
        SparseIntArray sparseIntArray = (SparseIntArray) this.e;
        eg1 eg1Var2 = (eg1) this.c;
        kpc kpcVar = (kpc) this.f;
        SparseArray sparseArray3 = kpcVar.h;
        SparseBooleanArray sparseBooleanArray = kpcVar.i;
        rd rdVar = kpcVar.f;
        List list = kpcVar.c;
        byte b = kpcVar.a;
        if (jd8Var.A() == 2) {
            if (b == 1 || b == 2 || kpcVar.n == 1) {
                pbcVar = (pbc) list.get(0);
            } else {
                pbcVar = new pbc(((pbc) list.get(0)).d());
                list.add(pbcVar);
            }
            if ((jd8Var.A() & 128) != 0) {
                jd8Var.O(1);
                int H = jd8Var.H();
                jd8Var.O(3);
                jd8Var.k(0, 2, eg1Var2.b);
                eg1Var2.l(0);
                eg1Var2.n(3);
                kpcVar.t = eg1Var2.f(13);
                jd8Var.k(0, 2, eg1Var2.b);
                eg1Var2.l(0);
                eg1Var2.n(4);
                jd8Var.O(eg1Var2.f(12));
                if (b == 2 && kpcVar.r == null) {
                    npc h0 = rdVar.h0(21, new sd9(21, null, 0, null, ovc.b));
                    kpcVar.r = h0;
                    if (h0 != null) {
                        h0.c(pbcVar, kpcVar.m, new mpc(H, 21, TLObject.FLAG_13));
                    }
                }
                sparseArray2.clear();
                sparseIntArray.clear();
                int a = jd8Var.a();
                while (a > 0) {
                    jd8Var.k(0, 5, eg1Var2.b);
                    eg1Var2.l(0);
                    int f = eg1Var2.f(8);
                    eg1Var2.n(3);
                    int f2 = eg1Var2.f(13);
                    eg1Var2.n(4);
                    int f3 = eg1Var2.f(12);
                    int i4 = jd8Var.b;
                    int i5 = i4 + f3;
                    int i6 = -1;
                    String str = null;
                    ArrayList arrayList = null;
                    int i7 = 0;
                    int i8 = a;
                    while (true) {
                        if (jd8Var.b >= i5) {
                            eg1Var = eg1Var2;
                            break;
                        }
                        int A = jd8Var.A();
                        eg1Var = eg1Var2;
                        int A2 = jd8Var.b + jd8Var.A();
                        if (A2 > i5) {
                            break;
                        }
                        SparseArray sparseArray4 = sparseArray3;
                        if (A == 5) {
                            long C = jd8Var.C();
                            if (C == 1094921523) {
                                i6 = 129;
                            } else if (C == 1161904947) {
                                i6 = 135;
                            } else {
                                if (C != 1094921524) {
                                    if (C == 1212503619) {
                                        i6 = 36;
                                    }
                                }
                                i6 = 172;
                            }
                            i2 = A2;
                            i3 = H;
                            pbcVar3 = pbcVar;
                        } else if (A == 106) {
                            i2 = A2;
                            i3 = H;
                            pbcVar3 = pbcVar;
                            i6 = 129;
                        } else if (A == 122) {
                            i3 = H;
                            pbcVar3 = pbcVar;
                            i6 = 135;
                            i2 = A2;
                        } else {
                            if (A == 127) {
                                int A3 = jd8Var.A();
                                if (A3 != 21) {
                                    if (A3 == 14) {
                                        i6 = 136;
                                    } else if (A3 == 33) {
                                        i6 = v18.U1;
                                    }
                                }
                                i6 = 172;
                            } else if (A == 123) {
                                i6 = 138;
                            } else if (A == 10) {
                                str = jd8Var.y(3, StandardCharsets.UTF_8).trim();
                                i2 = A2;
                                i7 = jd8Var.A();
                                i3 = H;
                                pbcVar3 = pbcVar;
                            } else if (A == 89) {
                                ArrayList arrayList2 = new ArrayList();
                                while (jd8Var.b < A2) {
                                    String trim = jd8Var.y(3, StandardCharsets.UTF_8).trim();
                                    jd8Var.A();
                                    pbc pbcVar4 = pbcVar;
                                    byte[] bArr = new byte[4];
                                    jd8Var.k(0, 4, bArr);
                                    arrayList2.add(new lpc(trim, bArr));
                                    pbcVar = pbcVar4;
                                    A2 = A2;
                                    H = H;
                                }
                                i2 = A2;
                                i3 = H;
                                pbcVar3 = pbcVar;
                                arrayList = arrayList2;
                                i6 = 89;
                            } else {
                                i2 = A2;
                                i3 = H;
                                pbcVar3 = pbcVar;
                                if (A == 111) {
                                    i6 = 257;
                                }
                            }
                            i2 = A2;
                            i3 = H;
                            pbcVar3 = pbcVar;
                        }
                        jd8Var.O(i2 - jd8Var.b);
                        pbcVar = pbcVar3;
                        eg1Var2 = eg1Var;
                        sparseArray3 = sparseArray4;
                        H = i3;
                    }
                    SparseArray sparseArray5 = sparseArray3;
                    int i9 = H;
                    pbc pbcVar5 = pbcVar;
                    jd8Var.N(i5);
                    sd9 sd9Var = new sd9(i6, str, i7, arrayList, Arrays.copyOfRange(jd8Var.a, i4, i5));
                    if (f == 6 || f == 5) {
                        f = i6;
                    }
                    int i10 = i8 - (f3 + 5);
                    int i11 = b == 2 ? f : f2;
                    if (!sparseBooleanArray.get(i11)) {
                        npc h02 = (b == 2 && f == 21) ? kpcVar.r : rdVar.h0(f, sd9Var);
                        if (b != 2 || f2 < sparseIntArray.get(i11, TLObject.FLAG_13)) {
                            sparseIntArray.put(i11, f2);
                            sparseArray2.put(i11, h02);
                        }
                    }
                    a = i10;
                    pbcVar = pbcVar5;
                    eg1Var2 = eg1Var;
                    sparseArray3 = sparseArray5;
                    H = i9;
                }
                SparseArray sparseArray6 = sparseArray3;
                int i12 = H;
                pbc pbcVar6 = pbcVar;
                int size = sparseIntArray.size();
                int i13 = 0;
                while (i13 < size) {
                    int keyAt = sparseIntArray.keyAt(i13);
                    int valueAt = sparseIntArray.valueAt(i13);
                    sparseBooleanArray.put(keyAt, true);
                    kpcVar.j.put(valueAt, true);
                    npc npcVar = (npc) sparseArray2.valueAt(i13);
                    if (npcVar != null) {
                        if (npcVar != kpcVar.r) {
                            i = i12;
                            pbcVar2 = pbcVar6;
                            npcVar.c(pbcVar2, kpcVar.m, new mpc(i, keyAt, TLObject.FLAG_13));
                        } else {
                            pbcVar2 = pbcVar6;
                            i = i12;
                        }
                        sparseArray = sparseArray6;
                        sparseArray.put(valueAt, npcVar);
                    } else {
                        pbcVar2 = pbcVar6;
                        sparseArray = sparseArray6;
                        i = i12;
                    }
                    i13++;
                    sparseArray6 = sparseArray;
                    i12 = i;
                    pbcVar6 = pbcVar2;
                }
                SparseArray sparseArray7 = sparseArray6;
                if (b == 2) {
                    if (kpcVar.o) {
                        return;
                    }
                    kpcVar.m.E0();
                    kpcVar.n = 0;
                    kpcVar.o = true;
                    return;
                }
                sparseArray7.remove(this.b);
                int i14 = b == 1 ? 0 : kpcVar.n - 1;
                kpcVar.n = i14;
                if (i14 == 0) {
                    kpcVar.m.E0();
                    kpcVar.o = true;
                }
            }
        }
    }

    public final boolean e() {
        int i = this.b;
        if (i == -1) {
            return false;
        }
        String str = (String) this.f;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.b = i;
                return (charAt == ',' || charAt == ':' || charAt == ']' || charAt == '}') ? false : true;
            }
            i++;
        }
        this.b = i;
        return false;
    }

    public final void f(int i, String str) {
        String str2 = (String) this.f;
        if (str2.length() - i < str.length()) {
            m(this, "Unexpected end of boolean literal", 0, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                m(this, "Expected valid boolean literal prefix, but had '" + k() + '\'', 0, 6);
                throw null;
            }
        }
        this.b = str.length() + i;
    }

    public final String g() {
        String str;
        StringBuilder sb = (StringBuilder) this.e;
        String str2 = (String) this.f;
        h('\"');
        int i = this.b;
        int g = cvb.g(str2, '\"', i, 4);
        if (g == -1) {
            k();
            n((byte) 1, false);
            throw null;
        }
        int i2 = i;
        while (i2 < g) {
            if (str2.charAt(i2) == '\\') {
                int i3 = this.b;
                char charAt = str2.charAt(i2);
                boolean z = false;
                while (charAt != '\"') {
                    if (charAt == '\\') {
                        sb.append((CharSequence) str2, i3, i2);
                        int u = u(i2 + 1);
                        if (u == -1) {
                            m(this, "Expected escape sequence to continue, got EOF", 0, 6);
                            throw null;
                        }
                        int i4 = u + 1;
                        char charAt2 = str2.charAt(u);
                        if (charAt2 == 'u') {
                            i4 = a(i4, str2);
                        } else {
                            char c = charAt2 < 'u' ? fm1.a[charAt2] : (char) 0;
                            if (c == 0) {
                                m(this, "Invalid escaped char '" + charAt2 + '\'', 0, 6);
                                throw null;
                            }
                            sb.append(c);
                        }
                        i3 = u(i4);
                        if (i3 == -1) {
                            m(this, "Unexpected EOF", i3, 4);
                            throw null;
                        }
                    } else {
                        i2++;
                        if (i2 >= str2.length()) {
                            sb.append((CharSequence) str2, i3, i2);
                            i3 = u(i2);
                            if (i3 == -1) {
                                m(this, "Unexpected EOF", i3, 4);
                                throw null;
                            }
                        } else {
                            continue;
                            charAt = str2.charAt(i2);
                        }
                    }
                    i2 = i3;
                    z = true;
                    charAt = str2.charAt(i2);
                }
                if (z) {
                    sb.append((CharSequence) str2, i3, i2);
                    String sb2 = sb.toString();
                    sb.setLength(0);
                    str = sb2;
                } else {
                    str = str2.subSequence(i3, i2).toString();
                }
                this.b = i2 + 1;
                return str;
            }
            i2++;
        }
        this.b = g + 1;
        return str2.substring(i, g);
    }

    public final void h(char c) {
        int i = this.b;
        if (i == -1) {
            A(c);
            throw null;
        }
        String str = (String) this.f;
        while (i < str.length()) {
            int i2 = i + 1;
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.b = i2;
                if (charAt == c) {
                    return;
                }
                A(c);
                throw null;
            }
            i = i2;
        }
        this.b = -1;
        A(c);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0178, code lost:
    
        if (r10 == Long.MIN_VALUE) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x017b, code lost:
    
        return -r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x017c, code lost:
    
        m(r24, "Numeric value overflow", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0180, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x014d, code lost:
    
        m(r24, "Can't convert " + r1 + " to Long", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0164, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0165, code lost:
    
        m(r24, "Numeric value overflow", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0169, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x012f, code lost:
    
        if (r11 != true) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0131, code lost:
    
        r3 = java.lang.Math.pow(10.0d, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x016f, code lost:
    
        throw new pt2();
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0170, code lost:
    
        r10 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0181, code lost:
    
        m(r24, "Expected numeric literal", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0187, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x00f8, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00dc, code lost:
    
        m(r24, "Unexpected symbol '" + r5 + "' in numeric literal", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00f3, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00f4, code lost:
    
        if (r12 == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00f6, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00f9, code lost:
    
        if (r1 == r12) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00fb, code lost:
    
        if (r14 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00ff, code lost:
    
        if (r1 == (r12 - 1)) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0101, code lost:
    
        if (r3 == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0103, code lost:
    
        if (r5 == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x010b, code lost:
    
        if (r2.charAt(r12) != '\"') goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x010d, code lost:
    
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0110, code lost:
    
        m(r24, "Expected closing quotation mark", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0116, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0117, code lost:
    
        m(r24, "EOF", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x011b, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x011c, code lost:
    
        r24.b = r12;
        r1 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0120, code lost:
    
        if (r13 == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0122, code lost:
    
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0125, code lost:
    
        if (r11 != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0127, code lost:
    
        r3 = java.lang.Math.pow(10.0d, -r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0136, code lost:
    
        r1 = r1 * r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x013b, code lost:
    
        if (r1 > 9.223372036854776E18d) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0141, code lost:
    
        if (r1 < (-9.223372036854776E18d)) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0149, code lost:
    
        if (java.lang.Math.floor(r1) != r1) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x014b, code lost:
    
        r10 = (long) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0171, code lost:
    
        if (r14 == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0173, code lost:
    
        return r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long i() {
        boolean z;
        int u = u(y());
        String str = (String) this.f;
        int i = 6;
        if (u >= str.length() || u == -1) {
            m(this, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(u) == '\"') {
            u++;
            if (u == str.length()) {
                m(this, "EOF", 0, 6);
                throw null;
            }
            z = true;
        } else {
            z = false;
        }
        int i2 = u;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        while (true) {
            long j4 = j2;
            if (i2 == str.length()) {
                break;
            }
            char charAt = str.charAt(i2);
            if ((charAt != 'e' && charAt != 'E') || z3) {
                if (charAt == '-' && z3) {
                    if (i2 == u) {
                        m(this, "Unexpected symbol '-' in numeric literal", 0, 6);
                        throw null;
                    }
                    i2++;
                    z2 = false;
                } else if (charAt != '+' || !z3) {
                    if (charAt != '-') {
                        if (kbe.a(charAt) != 0) {
                            break;
                        }
                        i2++;
                        int i3 = charAt - '0';
                        if (i3 < 0 || i3 >= 10) {
                            break;
                        }
                        if (z3) {
                            j = (j * 10) + i3;
                        } else {
                            j3 = (j3 * 10) - i3;
                            if (j3 > j4) {
                                m(this, "Numeric value overflow", 0, 6);
                                throw null;
                            }
                        }
                    } else {
                        if (i2 != u) {
                            m(this, "Unexpected symbol '-' in numeric literal", 0, 6);
                            throw null;
                        }
                        i2++;
                        j2 = j4;
                        i = 6;
                        z4 = true;
                    }
                } else {
                    if (i2 == u) {
                        m(this, "Unexpected symbol '+' in numeric literal", 0, 6);
                        throw null;
                    }
                    i2++;
                    j2 = j4;
                    i = 6;
                    z2 = true;
                }
                j2 = j4;
                i = 6;
            } else {
                if (i2 == u) {
                    m(this, "Unexpected symbol " + charAt + " in numeric literal", 0, i);
                    throw null;
                }
                i2++;
                j2 = j4;
                z2 = true;
                z3 = true;
            }
        }
    }

    public final String j() {
        String str = (String) this.d;
        if (str == null) {
            return g();
        }
        str.getClass();
        this.d = null;
        return str;
    }

    public final String k() {
        String str;
        StringBuilder sb = (StringBuilder) this.e;
        String str2 = (String) this.f;
        String str3 = (String) this.d;
        if (str3 != null) {
            str3.getClass();
            this.d = null;
            return str3;
        }
        int y = y();
        if (y >= str2.length() || y == -1) {
            m(this, "EOF", y, 4);
            throw null;
        }
        byte a = kbe.a(str2.charAt(y));
        if (a == 1) {
            return j();
        }
        if (a != 0) {
            m(this, "Expected beginning of the string, but got " + str2.charAt(y), 0, 6);
            throw null;
        }
        boolean z = false;
        while (kbe.a(str2.charAt(y)) == 0) {
            y++;
            if (y >= str2.length()) {
                sb.append((CharSequence) str2, this.b, y);
                int u = u(y);
                if (u == -1) {
                    this.b = y;
                    sb.append((CharSequence) str2, 0, 0);
                    String sb2 = sb.toString();
                    sb.setLength(0);
                    return sb2;
                }
                y = u;
                z = true;
            }
        }
        int i = this.b;
        if (z) {
            sb.append((CharSequence) str2, i, y);
            String sb3 = sb.toString();
            sb.setLength(0);
            str = sb3;
        } else {
            str = str2.subSequence(i, y).toString();
        }
        this.b = y;
        return str;
    }

    public final void l(int i, String str, String str2) {
        str2.getClass();
        String concat = str2.length() == 0 ? "" : "\n".concat(str2);
        StringBuilder l = y40.l(str, " at path: ");
        l.append(((lq) this.c).n());
        l.append(concat);
        String sb = l.toString();
        String str3 = (String) this.f;
        str3.getClass();
        String str4 = sb + "\nJSON input: " + ((Object) edf.b(i, str3));
        if (i >= 0) {
            str4 = "Unexpected JSON token at offset " + i + ": " + str4;
        }
        throw new p86(str4);
    }

    public final void n(byte b, boolean z) {
        String str = (String) this.f;
        String str2 = b == 1 ? "quotation mark '\"'" : b == 2 ? "string escape sequence '\\'" : b == 4 ? "comma ','" : b == 5 ? "colon ':'" : b == 6 ? "start of the object '{'" : b == 7 ? "end of the object '}'" : b == 8 ? "start of the array '['" : b == 9 ? "end of the array ']'" : b == 10 ? "end of the input" : b == Byte.MAX_VALUE ? "invalid token" : "valid token";
        int i = this.b;
        int i2 = z ? i - 1 : i;
        m(this, y40.j("Expected ", str2, ", but had '", (i == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' instead"), i2, 4);
        throw null;
    }

    public final int o(int i, CharSequence charSequence) {
        char charAt = charSequence.charAt(i);
        if ('0' <= charAt && charAt < ':') {
            return charAt - '0';
        }
        if ('a' <= charAt && charAt < 'g') {
            return charAt - 'W';
        }
        if ('A' <= charAt && charAt < 'G') {
            return charAt - '7';
        }
        m(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, 6);
        throw null;
    }

    public final byte[] p(int i, int i2, int i3) {
        long j;
        r98 r98Var;
        int i4 = i;
        while (true) {
            if (i4 < 0) {
                j = -1;
                break;
            }
            int i5 = i - i4;
            j = r98.e(i4, i2 >> i5, i3 >> i5);
            if (Arrays.binarySearch((long[]) this.d, j) >= 0) {
                break;
            }
            i4--;
        }
        if (j < 0) {
            return null;
        }
        synchronized (((LruCache) this.f)) {
            r98Var = (r98) ((LruCache) this.f).get(Long.valueOf(j));
            if (r98Var == null) {
                r98Var = new r98(((xw6) this.c).e(j));
                synchronized (((LruCache) this.f)) {
                    ((LruCache) this.f).put(Long.valueOf(j), r98Var);
                }
            }
        }
        return r98Var.a(i, i2, i3);
    }

    public final boolean q(sw6 sw6Var, int i) {
        return Objects.equals(((oq9[]) this.c)[i], ((oq9[]) sw6Var.c)[i]) && Objects.equals(((id4[]) this.d)[i], ((id4[]) sw6Var.d)[i]);
    }

    public final boolean r(int i) {
        return ((oq9[]) this.c)[i] != null;
    }

    public final String toString() {
        switch (this.a) {
            case 4:
                StringBuilder sb = new StringBuilder(v18.d3);
                sb.append("<<\n mode: ");
                sb.append((zs7) this.c);
                sb.append("\n ecLevel: ");
                sb.append((ma4) this.d);
                sb.append("\n version: ");
                sb.append((jxc) this.e);
                sb.append("\n maskPattern: ");
                sb.append(this.b);
                if (((t01) this.f) == null) {
                    sb.append("\n matrix: null\n");
                } else {
                    sb.append("\n matrix:\n");
                    sb.append((t01) this.f);
                }
                sb.append(">>\n");
                return sb.toString();
            case 5:
                StringBuilder sb2 = new StringBuilder("JsonReader(source='");
                sb2.append(this.f);
                sb2.append("', currentPosition=");
                sb2.append(this.b);
                sb2.append(')');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public final int u(int i) {
        if (i < ((String) this.f).length()) {
            return i;
        }
        return -1;
    }

    public final synchronized void v(final l85 l85Var, final long j) {
        if (this.b > 0) {
            ((pyc) this.e).f(new oyc() { // from class: jz4
                @Override // oyc
                public final void run() {
                    sw6 sw6Var = sw6.this;
                    ((k85) sw6Var.d).c((e85) sw6Var.c, l85Var, j);
                }
            }, true);
            this.b--;
        } else {
            ((ArrayDeque) this.f).add(new pac(l85Var, j));
        }
    }

    public final void w(int i, int i2) {
        int[] iArr = (int[]) this.f;
        int i3 = i << 2;
        iArr[i3] = i2;
        iArr[i3 + 1] = i2;
        iArr[i3 + 2] = i2;
        iArr[i3 + 3] = i2;
    }

    public final synchronized void x() {
        if (((ArrayDeque) this.f).isEmpty()) {
            pyc pycVar = (pyc) this.e;
            k85 k85Var = (k85) this.d;
            Objects.requireNonNull(k85Var);
            pycVar.f(new ng1(k85Var, (byte) 1), true);
        } else {
            ((ArrayDeque) this.f).add(new pac(l85.e, Long.MIN_VALUE));
        }
    }

    public final int y() {
        char charAt;
        int i = this.b;
        if (i == -1) {
            return i;
        }
        String str = (String) this.f;
        while (i < str.length() && ((charAt = str.charAt(i)) == ' ' || charAt == '\n' || charAt == '\r' || charAt == '\t')) {
            i++;
        }
        this.b = i;
        return i;
    }

    public final boolean z() {
        int y = y();
        String str = (String) this.f;
        if (y >= str.length() || y == -1 || str.charAt(y) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    @Override // i85
    public final void g0(l85 l85Var) {
    }

    @Override // afa
    public final void c(pbc pbcVar, re4 re4Var, mpc mpcVar) {
    }

    public /* synthetic */ sw6() {
        this.a = (byte) 4;
    }

    public sw6(int i) {
        this.a = (byte) 2;
        this.b = i;
        int i2 = i << 3;
        this.c = new float[i2];
        this.d = new float[i2];
        this.e = new short[i * 6];
        this.f = new int[i << 2];
        for (short s = 0; s < i; s = (short) (s + 1)) {
            int i3 = s * 6;
            int i4 = s << 2;
            short[] sArr = (short[]) this.e;
            short s2 = (short) i4;
            sArr[i3] = s2;
            sArr[i3 + 1] = (short) (i4 + 1);
            short s3 = (short) (i4 + 2);
            sArr[i3 + 2] = s3;
            sArr[i3 + 3] = s3;
            sArr[i3 + 4] = (short) (i4 + 3);
            sArr[i3 + 5] = s2;
        }
    }

    public sw6(e85 e85Var, k85 k85Var, pyc pycVar) {
        this.a = (byte) 3;
        this.c = e85Var;
        this.d = k85Var;
        this.e = pycVar;
        this.f = new ArrayDeque();
    }

    public sw6(oq9[] oq9VarArr, id4[] id4VarArr, ykc ykcVar, u25 u25Var) {
        this.a = (byte) 1;
        nif.f(oq9VarArr.length == id4VarArr.length);
        this.c = oq9VarArr;
        this.d = (id4[]) id4VarArr.clone();
        this.e = ykcVar;
        this.f = u25Var;
        this.b = oq9VarArr.length;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public sw6(String str) {
        this.a = (byte) 5;
        str.getClass();
        lq lqVar = new lq((byte) 7, (boolean) (0 == true ? 1 : 0));
        lqVar.c = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        lqVar.d = iArr;
        lqVar.b = -1;
        this.c = lqVar;
        this.e = new StringBuilder();
        this.f = str;
    }

    public sw6(kpc kpcVar, int i) {
        this.a = (byte) 7;
        this.f = kpcVar;
        this.c = new eg1(5, new byte[5]);
        this.d = new SparseArray();
        this.e = new SparseIntArray();
        this.b = i;
    }

    public sw6(z0c z0cVar, x0c[] x0cVarArr) {
        this.a = (byte) 6;
        this.f = z0cVar;
        int length = x0cVarArr.length;
        this.c = new x0c[length];
        this.b = length - 1;
        int e = z0cVar.e() + 1;
        x0c[][] x0cVarArr2 = new x0c[e][];
        int[] iArr = new int[e];
        for (x0c x0cVar : x0cVarArr) {
            int i = x0cVar.a.a;
            iArr[i] = iArr[i] + 1;
        }
        for (int i2 = 0; i2 < e; i2++) {
            x0cVarArr2[i2] = new x0c[iArr[i2]];
        }
        Arrays.fill(iArr, 0);
        for (x0c x0cVar2 : x0cVarArr) {
            int i3 = x0cVar2.a.a;
            x0c[] x0cVarArr3 = x0cVarArr2[i3];
            int i4 = iArr[i3];
            iArr[i3] = i4 + 1;
            x0cVarArr3[i4] = x0cVar2;
        }
        this.d = x0cVarArr2;
        this.e = new int[((z0c) this.f).e() + 1];
    }
}
