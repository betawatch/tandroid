// default package

import android.util.LruCache;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.View;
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
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fs6 implements k55, j8a {
    public static final fs6[] h = new fs6[4];
    public static final fs6[] n = new fs6[4];
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public fs6(int i, js6 js6Var) {
        long[] jArr;
        this.a = (byte) 0;
        this.e = new HashMap();
        this.f = new LruCache(48);
        this.b = i;
        this.c = js6Var;
        byte b = 6;
        ds6 c = js6Var.c(js6Var.j().index, new b96(js6Var, b));
        byte[] g = c.g((int) c.c, 0L);
        if (g.length < 16 || !"MAPINDEX".equals(new String(g, 0, 8, StandardCharsets.US_ASCII))) {
            ej6.n("bad map index");
            throw null;
        }
        int t = t(8, g);
        int t2 = t(12, g);
        if (t != 1 || t2 < 0 || (t2 << 3) + 16 > g.length) {
            ej6.n(h50.h(t, t2, "unsupported map index ", "/"));
            throw null;
        }
        this.d = new long[t2];
        int i2 = 0;
        while (true) {
            jArr = (long[]) this.d;
            if (i2 >= t2) {
                break;
            }
            int i3 = i2 << 3;
            jArr[i2] = (t(i3 + 16, g) & 4294967295L) | (t(i3 + 20, g) << 32);
            i2++;
        }
        Arrays.sort(jArr);
        ds6 c2 = js6Var.c(js6Var.j().style, new b96(js6Var, b));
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

    public static void b(float f, float f2, float f3, float f4, int i, float[] fArr) {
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

    public static /* synthetic */ void n(fs6 fs6Var, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = fs6Var.b;
        }
        fs6Var.m(i, str, (i2 & 4) != 0 ? "" : "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
        throw null;
    }

    public static int t(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static fs6 u(int i) {
        js6 d = js6.d(i);
        int h2 = d.h();
        fs6[] fs6VarArr = h;
        synchronized (fs6VarArr) {
            fs6 fs6Var = fs6VarArr[i];
            if (fs6Var != null && fs6Var.b == h2) {
                return fs6Var;
            }
            fs6 fs6Var2 = new fs6(h2, d);
            synchronized (fs6VarArr) {
                fs6VarArr[i] = fs6Var2;
            }
            return fs6Var2;
        }
    }

    public final boolean A() {
        int z = z();
        String str = (String) this.f;
        if (z >= str.length() || z == -1 || str.charAt(z) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    public final void B(char c) {
        int i = this.b;
        if (i > 0 && c == '\"') {
            try {
                this.b = i - 1;
                String l = l();
                this.b = i;
                if (vy5.a(l, "null")) {
                    m(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        o(nrg.a(c), true);
        throw null;
    }

    @Override // k55
    public final synchronized void C() {
        ype ypeVar = (ype) ((ArrayDeque) this.f).poll();
        byte b = 1;
        if (ypeVar == null) {
            this.b++;
            return;
        }
        ((mef) this.e).f(new wf1(this, ypeVar, (byte) 4), true);
        ype ypeVar2 = (ype) ((ArrayDeque) this.f).peek();
        if (ypeVar2 != null && ypeVar2.b == Long.MIN_VALUE) {
            mef mefVar = (mef) this.e;
            m55 m55Var = (m55) this.d;
            Objects.requireNonNull(m55Var);
            mefVar.f(new xf1(m55Var, b), true);
            ((ArrayDeque) this.f).remove();
        }
    }

    public final void D(int i) {
        int[] iArr = (int[]) this.e;
        if (iArr[i] != 0) {
            return;
        }
        iArr[i] = 1;
        for (rge rgeVar : ((rge[][]) this.d)[i]) {
            D(rgeVar.a.b);
            rge[] rgeVarArr = (rge[]) this.c;
            int i2 = this.b;
            this.b = i2 - 1;
            rgeVarArr[i2] = rgeVar;
        }
        iArr[i] = 2;
    }

    @Override // k55
    public final synchronized void F0() {
        this.b = 0;
        ((ArrayDeque) this.f).clear();
    }

    public final int a(int i, CharSequence charSequence) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.e).append((char) (p(i + 3, charSequence) + (p(i, charSequence) << 12) + (p(i + 1, charSequence) << 8) + (p(i + 2, charSequence) << 4)));
            return i2;
        }
        this.b = i;
        if (i2 < charSequence.length()) {
            return a(this.b, charSequence);
        }
        n(this, "Unexpected EOF during unicode escape", 0, 6);
        throw null;
    }

    public final boolean c() {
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

    public final void d(ch9 ch9Var) {
        h3d h3dVar;
        caf cafVar = (caf) this.f;
        LongSparseLongArray longSparseLongArray = (LongSparseLongArray) this.c;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.clear();
        for (int i = 0; i < ch9Var.getChildCount(); i++) {
            View childAt = ch9Var.getChildAt(i);
            long dialogId = childAt instanceof yi3 ? ((yi3) childAt).getDialogId() : childAt instanceof q9f ? ((q9f) childAt).getDialogId() : 0L;
            int i2 = this.b;
            if (dialogId > 0) {
                k2d b2 = mk7.w1(i2).b2(Long.valueOf(dialogId));
                if (b2 != null && !b2.bot && !b2.self && !b2.contact && (h3dVar = b2.status) != null && !(h3dVar instanceof i3d) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            } else {
                bxb O0 = mk7.w1(i2).O0(Long.valueOf(-dialogId));
                if (qe2.T(O0) && !qe2.p0(O0) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ((ArrayList) this.e).addAll(arrayList);
        nm.r(cafVar);
        nm.i3(cafVar, 300L);
    }

    @Override // j8a
    public final void e(r88 r88Var) {
        bre breVar;
        bre breVar2;
        SparseArray sparseArray;
        int i;
        pf1 pf1Var;
        int i2;
        int i3;
        bre breVar3;
        SparseArray sparseArray2 = (SparseArray) this.d;
        SparseIntArray sparseIntArray = (SparseIntArray) this.e;
        pf1 pf1Var2 = (pf1) this.c;
        e5f e5fVar = (e5f) this.f;
        SparseArray sparseArray3 = e5fVar.h;
        SparseBooleanArray sparseBooleanArray = e5fVar.i;
        ne neVar = e5fVar.f;
        List list = e5fVar.c;
        byte b = e5fVar.a;
        if (r88Var.A() == 2) {
            if (b == 1 || b == 2 || e5fVar.n == 1) {
                breVar = (bre) list.get(0);
            } else {
                breVar = new bre(((bre) list.get(0)).d());
                list.add(breVar);
            }
            if ((r88Var.A() & 128) != 0) {
                r88Var.O(1);
                int H = r88Var.H();
                r88Var.O(3);
                r88Var.k(0, 2, pf1Var2.b);
                pf1Var2.l(0);
                pf1Var2.n(3);
                e5fVar.t = pf1Var2.f(13);
                r88Var.k(0, 2, pf1Var2.b);
                pf1Var2.l(0);
                pf1Var2.n(4);
                r88Var.O(pf1Var2.f(12));
                if (b == 2 && e5fVar.r == null) {
                    h5f t = neVar.t(21, new a89(21, null, 0, null, lbf.b));
                    e5fVar.r = t;
                    if (t != null) {
                        t.f(breVar, e5fVar.m, new g5f(H, 21, TLObject.FLAG_13));
                    }
                }
                sparseArray2.clear();
                sparseIntArray.clear();
                int a = r88Var.a();
                while (a > 0) {
                    r88Var.k(0, 5, pf1Var2.b);
                    pf1Var2.l(0);
                    int f = pf1Var2.f(8);
                    pf1Var2.n(3);
                    int f2 = pf1Var2.f(13);
                    pf1Var2.n(4);
                    int f3 = pf1Var2.f(12);
                    int i4 = r88Var.b;
                    int i5 = i4 + f3;
                    int i6 = -1;
                    String str = null;
                    ArrayList arrayList = null;
                    int i7 = 0;
                    int i8 = a;
                    while (true) {
                        if (r88Var.b >= i5) {
                            pf1Var = pf1Var2;
                            break;
                        }
                        int A = r88Var.A();
                        pf1Var = pf1Var2;
                        int A2 = r88Var.b + r88Var.A();
                        if (A2 > i5) {
                            break;
                        }
                        SparseArray sparseArray4 = sparseArray3;
                        if (A == 5) {
                            long C = r88Var.C();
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
                            breVar3 = breVar;
                        } else if (A == 106) {
                            i2 = A2;
                            i3 = H;
                            breVar3 = breVar;
                            i6 = 129;
                        } else if (A == 122) {
                            i3 = H;
                            breVar3 = breVar;
                            i6 = 135;
                            i2 = A2;
                        } else {
                            if (A == 127) {
                                int A3 = r88Var.A();
                                if (A3 != 21) {
                                    if (A3 == 14) {
                                        i6 = 136;
                                    } else if (A3 == 33) {
                                        i6 = ex7.U1;
                                    }
                                }
                                i6 = 172;
                            } else if (A == 123) {
                                i6 = 138;
                            } else if (A == 10) {
                                str = r88Var.y(3, StandardCharsets.UTF_8).trim();
                                i2 = A2;
                                i7 = r88Var.A();
                                i3 = H;
                                breVar3 = breVar;
                            } else if (A == 89) {
                                ArrayList arrayList2 = new ArrayList();
                                while (r88Var.b < A2) {
                                    String trim = r88Var.y(3, StandardCharsets.UTF_8).trim();
                                    r88Var.A();
                                    bre breVar4 = breVar;
                                    byte[] bArr = new byte[4];
                                    r88Var.k(0, 4, bArr);
                                    arrayList2.add(new f5f(trim, bArr));
                                    breVar = breVar4;
                                    A2 = A2;
                                    H = H;
                                }
                                i2 = A2;
                                i3 = H;
                                breVar3 = breVar;
                                arrayList = arrayList2;
                                i6 = 89;
                            } else {
                                i2 = A2;
                                i3 = H;
                                breVar3 = breVar;
                                if (A == 111) {
                                    i6 = 257;
                                }
                            }
                            i2 = A2;
                            i3 = H;
                            breVar3 = breVar;
                        }
                        r88Var.O(i2 - r88Var.b);
                        breVar = breVar3;
                        pf1Var2 = pf1Var;
                        sparseArray3 = sparseArray4;
                        H = i3;
                    }
                    SparseArray sparseArray5 = sparseArray3;
                    int i9 = H;
                    bre breVar5 = breVar;
                    r88Var.N(i5);
                    a89 a89Var = new a89(i6, str, i7, arrayList, Arrays.copyOfRange(r88Var.a, i4, i5));
                    if (f == 6 || f == 5) {
                        f = i6;
                    }
                    int i10 = i8 - (f3 + 5);
                    int i11 = b == 2 ? f : f2;
                    if (!sparseBooleanArray.get(i11)) {
                        h5f t2 = (b == 2 && f == 21) ? e5fVar.r : neVar.t(f, a89Var);
                        if (b != 2 || f2 < sparseIntArray.get(i11, TLObject.FLAG_13)) {
                            sparseIntArray.put(i11, f2);
                            sparseArray2.put(i11, t2);
                        }
                    }
                    a = i10;
                    breVar = breVar5;
                    pf1Var2 = pf1Var;
                    sparseArray3 = sparseArray5;
                    H = i9;
                }
                SparseArray sparseArray6 = sparseArray3;
                int i12 = H;
                bre breVar6 = breVar;
                int size = sparseIntArray.size();
                int i13 = 0;
                while (i13 < size) {
                    int keyAt = sparseIntArray.keyAt(i13);
                    int valueAt = sparseIntArray.valueAt(i13);
                    sparseBooleanArray.put(keyAt, true);
                    e5fVar.j.put(valueAt, true);
                    h5f h5fVar = (h5f) sparseArray2.valueAt(i13);
                    if (h5fVar != null) {
                        if (h5fVar != e5fVar.r) {
                            i = i12;
                            breVar2 = breVar6;
                            h5fVar.f(breVar2, e5fVar.m, new g5f(i, keyAt, TLObject.FLAG_13));
                        } else {
                            breVar2 = breVar6;
                            i = i12;
                        }
                        sparseArray = sparseArray6;
                        sparseArray.put(valueAt, h5fVar);
                    } else {
                        breVar2 = breVar6;
                        sparseArray = sparseArray6;
                        i = i12;
                    }
                    i13++;
                    sparseArray6 = sparseArray;
                    i12 = i;
                    breVar6 = breVar2;
                }
                SparseArray sparseArray7 = sparseArray6;
                if (b == 2) {
                    if (e5fVar.o) {
                        return;
                    }
                    e5fVar.m.z0();
                    e5fVar.n = 0;
                    e5fVar.o = true;
                    return;
                }
                sparseArray7.remove(this.b);
                int i14 = b == 1 ? 0 : e5fVar.n - 1;
                e5fVar.n = i14;
                if (i14 == 0) {
                    e5fVar.m.z0();
                    e5fVar.o = true;
                }
            }
        }
    }

    public final void g(int i, String str) {
        String str2 = (String) this.f;
        if (str2.length() - i < str.length()) {
            n(this, "Unexpected end of boolean literal", 0, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                n(this, "Expected valid boolean literal prefix, but had '" + l() + '\'', 0, 6);
                throw null;
            }
        }
        this.b = str.length() + i;
    }

    public final String h() {
        String str;
        StringBuilder sb = (StringBuilder) this.e;
        String str2 = (String) this.f;
        i('\"');
        int i = this.b;
        int g = inb.g(str2, '\"', i, 4);
        if (g == -1) {
            l();
            o((byte) 1, false);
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
                        int v = v(i2 + 1);
                        if (v == -1) {
                            n(this, "Expected escape sequence to continue, got EOF", 0, 6);
                            throw null;
                        }
                        int i4 = v + 1;
                        char charAt2 = str2.charAt(v);
                        if (charAt2 == 'u') {
                            i4 = a(i4, str2);
                        } else {
                            char c = charAt2 < 'u' ? nl1.a[charAt2] : (char) 0;
                            if (c == 0) {
                                n(this, "Invalid escaped char '" + charAt2 + '\'', 0, 6);
                                throw null;
                            }
                            sb.append(c);
                        }
                        i3 = v(i4);
                        if (i3 == -1) {
                            n(this, "Unexpected EOF", i3, 4);
                            throw null;
                        }
                    } else {
                        i2++;
                        if (i2 >= str2.length()) {
                            sb.append((CharSequence) str2, i3, i2);
                            i3 = v(i2);
                            if (i3 == -1) {
                                n(this, "Unexpected EOF", i3, 4);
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

    public final void i(char c) {
        int i = this.b;
        if (i == -1) {
            B(c);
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
                B(c);
                throw null;
            }
            i = i2;
        }
        this.b = -1;
        B(c);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0178, code lost:
    
        if (r10 == Long.MIN_VALUE) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x017b, code lost:
    
        return -r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x017c, code lost:
    
        n(r24, "Numeric value overflow", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0180, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x014d, code lost:
    
        n(r24, "Can't convert " + r1 + " to Long", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0164, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0165, code lost:
    
        n(r24, "Numeric value overflow", 0, 6);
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
    
        throw new wr2();
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0170, code lost:
    
        r10 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0181, code lost:
    
        n(r24, "Expected numeric literal", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0187, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x00f8, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00dc, code lost:
    
        n(r24, "Unexpected symbol '" + r5 + "' in numeric literal", 0, 6);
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
    
        n(r24, "Expected closing quotation mark", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0116, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0117, code lost:
    
        n(r24, "EOF", 0, 6);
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
    public final long j() {
        boolean z;
        int v = v(z());
        String str = (String) this.f;
        int i = 6;
        if (v >= str.length() || v == -1) {
            n(this, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(v) == '\"') {
            v++;
            if (v == str.length()) {
                n(this, "EOF", 0, 6);
                throw null;
            }
            z = true;
        } else {
            z = false;
        }
        int i2 = v;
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
                    if (i2 == v) {
                        n(this, "Unexpected symbol '-' in numeric literal", 0, 6);
                        throw null;
                    }
                    i2++;
                    z2 = false;
                } else if (charAt != '+' || !z3) {
                    if (charAt != '-') {
                        if (nrg.a(charAt) != 0) {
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
                                n(this, "Numeric value overflow", 0, 6);
                                throw null;
                            }
                        }
                    } else {
                        if (i2 != v) {
                            n(this, "Unexpected symbol '-' in numeric literal", 0, 6);
                            throw null;
                        }
                        i2++;
                        j2 = j4;
                        i = 6;
                        z4 = true;
                    }
                } else {
                    if (i2 == v) {
                        n(this, "Unexpected symbol '+' in numeric literal", 0, 6);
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
                if (i2 == v) {
                    n(this, "Unexpected symbol " + charAt + " in numeric literal", 0, i);
                    throw null;
                }
                i2++;
                j2 = j4;
                z2 = true;
                z3 = true;
            }
        }
    }

    public final String k() {
        String str = (String) this.d;
        if (str == null) {
            return h();
        }
        str.getClass();
        this.d = null;
        return str;
    }

    public final String l() {
        String str;
        StringBuilder sb = (StringBuilder) this.e;
        String str2 = (String) this.f;
        String str3 = (String) this.d;
        if (str3 != null) {
            str3.getClass();
            this.d = null;
            return str3;
        }
        int z = z();
        if (z >= str2.length() || z == -1) {
            n(this, "EOF", z, 4);
            throw null;
        }
        byte a = nrg.a(str2.charAt(z));
        if (a == 1) {
            return k();
        }
        if (a != 0) {
            n(this, "Expected beginning of the string, but got " + str2.charAt(z), 0, 6);
            throw null;
        }
        boolean z2 = false;
        while (nrg.a(str2.charAt(z)) == 0) {
            z++;
            if (z >= str2.length()) {
                sb.append((CharSequence) str2, this.b, z);
                int v = v(z);
                if (v == -1) {
                    this.b = z;
                    sb.append((CharSequence) str2, 0, 0);
                    String sb2 = sb.toString();
                    sb.setLength(0);
                    return sb2;
                }
                z = v;
                z2 = true;
            }
        }
        int i = this.b;
        if (z2) {
            sb.append((CharSequence) str2, i, z);
            String sb3 = sb.toString();
            sb.setLength(0);
            str = sb3;
        } else {
            str = str2.subSequence(i, z).toString();
        }
        this.b = z;
        return str;
    }

    public final void m(int i, String str, String str2) {
        str2.getClass();
        String concat = str2.length() == 0 ? "" : "\n".concat(str2);
        StringBuilder l = h50.l(str, " at path: ");
        l.append(((wq) this.c).m());
        l.append(concat);
        String sb = l.toString();
        String str3 = (String) this.f;
        str3.getClass();
        String str4 = sb + "\nJSON input: " + ((Object) nth.b(i, str3));
        if (i >= 0) {
            str4 = "Unexpected JSON token at offset " + i + ": " + str4;
        }
        throw new t36(str4);
    }

    public final void o(byte b, boolean z) {
        String str = (String) this.f;
        String str2 = b == 1 ? "quotation mark '\"'" : b == 2 ? "string escape sequence '\\'" : b == 4 ? "comma ','" : b == 5 ? "colon ':'" : b == 6 ? "start of the object '{'" : b == 7 ? "end of the object '}'" : b == 8 ? "start of the array '['" : b == 9 ? "end of the array ']'" : b == 10 ? "end of the input" : b == Byte.MAX_VALUE ? "invalid token" : "valid token";
        int i = this.b;
        int i2 = z ? i - 1 : i;
        n(this, h50.j("Expected ", str2, ", but had '", (i == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' instead"), i2, 4);
        throw null;
    }

    public final int p(int i, CharSequence charSequence) {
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
        n(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, 6);
        throw null;
    }

    public final byte[] q(int i, int i2, int i3) {
        long j;
        c58 c58Var;
        int i4 = i;
        while (true) {
            if (i4 < 0) {
                j = -1;
                break;
            }
            int i5 = i - i4;
            j = c58.e(i4, i2 >> i5, i3 >> i5);
            if (Arrays.binarySearch((long[]) this.d, j) >= 0) {
                break;
            }
            i4--;
        }
        if (j < 0) {
            return null;
        }
        synchronized (((LruCache) this.f)) {
            c58Var = (c58) ((LruCache) this.f).get(Long.valueOf(j));
            if (c58Var == null) {
                c58Var = new c58(((js6) this.c).e(j));
                synchronized (((LruCache) this.f)) {
                    ((LruCache) this.f).put(Long.valueOf(j), c58Var);
                }
            }
        }
        return c58Var.a(i, i2, i3);
    }

    public final boolean r(fs6 fs6Var, int i) {
        return Objects.equals(((nk9[]) this.c)[i], ((nk9[]) fs6Var.c)[i]) && Objects.equals(((sa4[]) this.d)[i], ((sa4[]) fs6Var.d)[i]);
    }

    public final boolean s(int i) {
        return ((nk9[]) this.c)[i] != null;
    }

    public final String toString() {
        switch (this.a) {
            case 5:
                StringBuilder sb = new StringBuilder(ex7.d3);
                sb.append("<<\n mode: ");
                sb.append((jo7) this.c);
                sb.append("\n ecLevel: ");
                sb.append((y74) this.d);
                sb.append("\n version: ");
                sb.append((fdf) this.e);
                sb.append("\n maskPattern: ");
                sb.append(this.b);
                if (((m01) this.f) == null) {
                    sb.append("\n matrix: null\n");
                } else {
                    sb.append("\n matrix:\n");
                    sb.append((m01) this.f);
                }
                sb.append(">>\n");
                return sb.toString();
            case 6:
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

    public final int v(int i) {
        if (i < ((String) this.f).length()) {
            return i;
        }
        return -1;
    }

    public final synchronized void w(final n55 n55Var, final long j) {
        if (this.b > 0) {
            ((mef) this.e).f(new lef() { // from class: jw4
                @Override // lef
                public final void run() {
                    fs6 fs6Var = fs6.this;
                    ((m55) fs6Var.d).c((g55) fs6Var.c, n55Var, j);
                }
            }, true);
            this.b--;
        } else {
            ((ArrayDeque) this.f).add(new ype(n55Var, j));
        }
    }

    public final void x(int i, int i2) {
        int[] iArr = (int[]) this.f;
        int i3 = i << 2;
        iArr[i3] = i2;
        iArr[i3 + 1] = i2;
        iArr[i3 + 2] = i2;
        iArr[i3 + 3] = i2;
    }

    public final synchronized void y() {
        if (((ArrayDeque) this.f).isEmpty()) {
            mef mefVar = (mef) this.e;
            m55 m55Var = (m55) this.d;
            Objects.requireNonNull(m55Var);
            mefVar.f(new xf1(m55Var, (byte) 1), true);
        } else {
            ((ArrayDeque) this.f).add(new ype(n55.e, Long.MIN_VALUE));
        }
    }

    public final int z() {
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

    @Override // k55
    public final void I(n55 n55Var) {
    }

    @Override // j8a
    public final void f(bre breVar, zb4 zb4Var, g5f g5fVar) {
    }

    public fs6(int i, byte b) {
        this.a = b;
        switch (b) {
            case 3:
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
                break;
            default:
                this.c = new LongSparseLongArray();
                this.d = new ArrayList();
                this.e = new ArrayList();
                this.f = new caf(this);
                this.b = i;
                break;
        }
    }

    public /* synthetic */ fs6() {
        this.a = (byte) 5;
    }

    public fs6(g55 g55Var, m55 m55Var, mef mefVar) {
        this.a = (byte) 4;
        this.c = g55Var;
        this.d = m55Var;
        this.e = mefVar;
        this.f = new ArrayDeque();
    }

    public fs6(nk9[] nk9VarArr, sa4[] sa4VarArr, l0f l0fVar, tz4 tz4Var) {
        this.a = (byte) 1;
        wyh.f(nk9VarArr.length == sa4VarArr.length);
        this.c = nk9VarArr;
        this.d = (sa4[]) sa4VarArr.clone();
        this.e = l0fVar;
        this.f = tz4Var;
        this.b = nk9VarArr.length;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public fs6(String str) {
        this.a = (byte) 6;
        str.getClass();
        wq wqVar = new wq((byte) 7, (boolean) (0 == true ? 1 : 0));
        wqVar.c = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        wqVar.d = iArr;
        wqVar.b = -1;
        this.c = wqVar;
        this.e = new StringBuilder();
        this.f = str;
    }

    public fs6(e5f e5fVar, int i) {
        this.a = (byte) 8;
        this.f = e5fVar;
        this.c = new pf1(5, new byte[5]);
        this.d = new SparseArray();
        this.e = new SparseIntArray();
        this.b = i;
    }

    public fs6(tge tgeVar, rge[] rgeVarArr) {
        this.a = (byte) 7;
        this.f = tgeVar;
        int length = rgeVarArr.length;
        this.c = new rge[length];
        this.b = length - 1;
        int e = tgeVar.e() + 1;
        rge[][] rgeVarArr2 = new rge[e][];
        int[] iArr = new int[e];
        for (rge rgeVar : rgeVarArr) {
            int i = rgeVar.a.a;
            iArr[i] = iArr[i] + 1;
        }
        for (int i2 = 0; i2 < e; i2++) {
            rgeVarArr2[i2] = new rge[iArr[i2]];
        }
        Arrays.fill(iArr, 0);
        for (rge rgeVar2 : rgeVarArr) {
            int i3 = rgeVar2.a.a;
            rge[] rgeVarArr3 = rgeVarArr2[i3];
            int i4 = iArr[i3];
            iArr[i3] = i4 + 1;
            rgeVarArr3[i4] = rgeVar2;
        }
        this.d = rgeVarArr2;
        this.e = new int[((tge) this.f).e() + 1];
    }
}
