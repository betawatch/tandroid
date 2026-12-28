// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.View;
import j$.util.Objects;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gxe implements j55, o6a {
    public static final gxe[] h = new gxe[4];
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public gxe(int i, byte b) {
        this.a = b;
        switch (b) {
            case 2:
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
                this.f = new k6f(this);
                this.b = i;
                break;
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

    public static /* synthetic */ void n(gxe gxeVar, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = gxeVar.b;
        }
        gxeVar.m(i, str, (i2 & 4) != 0 ? "" : "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
        throw null;
    }

    @Override // j55
    public final synchronized void C() {
        xme xmeVar = (xme) ((ArrayDeque) this.f).poll();
        byte b = 1;
        if (xmeVar == null) {
            this.b++;
            return;
        }
        ((qaf) this.e).f(new vf1(this, xmeVar, (byte) 4), true);
        xme xmeVar2 = (xme) ((ArrayDeque) this.f).peek();
        if (xmeVar2 != null && xmeVar2.b == Long.MIN_VALUE) {
            qaf qafVar = (qaf) this.e;
            l55 l55Var = (l55) this.d;
            Objects.requireNonNull(l55Var);
            qafVar.f(new wf1(l55Var, b), true);
            ((ArrayDeque) this.f).remove();
        }
    }

    @Override // j55
    public final synchronized void E0() {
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

    public final void d(kf9 kf9Var) {
        n0d n0dVar;
        k6f k6fVar = (k6f) this.f;
        LongSparseLongArray longSparseLongArray = (LongSparseLongArray) this.c;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.clear();
        for (int i = 0; i < kf9Var.getChildCount(); i++) {
            View childAt = kf9Var.getChildAt(i);
            long dialogId = childAt instanceof xi3 ? ((xi3) childAt).getDialogId() : childAt instanceof y5f ? ((y5f) childAt).getDialogId() : 0L;
            int i2 = this.b;
            if (dialogId > 0) {
                qzc b2 = gj7.w1(i2).b2(Long.valueOf(dialogId));
                if (b2 != null && !b2.bot && !b2.self && !b2.contact && (n0dVar = b2.status) != null && !(n0dVar instanceof o0d) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            } else {
                tub O0 = gj7.w1(i2).O0(Long.valueOf(-dialogId));
                if (pe2.T(O0) && !pe2.p0(O0) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ((ArrayList) this.e).addAll(arrayList);
        nm.r(k6fVar);
        nm.i3(k6fVar, 300L);
    }

    @Override // o6a
    public final void e(z68 z68Var) {
        aoe aoeVar;
        aoe aoeVar2;
        SparseArray sparseArray;
        int i;
        of1 of1Var;
        int i2;
        int i3;
        aoe aoeVar3;
        SparseArray sparseArray2 = (SparseArray) this.d;
        SparseIntArray sparseIntArray = (SparseIntArray) this.e;
        of1 of1Var2 = (of1) this.c;
        m1f m1fVar = (m1f) this.f;
        SparseArray sparseArray3 = m1fVar.h;
        SparseBooleanArray sparseBooleanArray = m1fVar.i;
        ne neVar = m1fVar.f;
        List list = m1fVar.c;
        byte b = m1fVar.a;
        if (z68Var.A() == 2) {
            if (b == 1 || b == 2 || m1fVar.n == 1) {
                aoeVar = (aoe) list.get(0);
            } else {
                aoeVar = new aoe(((aoe) list.get(0)).d());
                list.add(aoeVar);
            }
            if ((z68Var.A() & 128) != 0) {
                z68Var.O(1);
                int H = z68Var.H();
                z68Var.O(3);
                z68Var.k(0, 2, of1Var2.b);
                of1Var2.l(0);
                of1Var2.n(3);
                m1fVar.t = of1Var2.f(13);
                z68Var.k(0, 2, of1Var2.b);
                of1Var2.l(0);
                of1Var2.n(4);
                z68Var.O(of1Var2.f(12));
                if (b == 2 && m1fVar.r == null) {
                    p1f t = neVar.t(21, new h69(21, null, 0, null, t7f.b));
                    m1fVar.r = t;
                    if (t != null) {
                        t.f(aoeVar, m1fVar.m, new o1f(H, 21, TLObject.FLAG_13));
                    }
                }
                sparseArray2.clear();
                sparseIntArray.clear();
                int a = z68Var.a();
                while (a > 0) {
                    z68Var.k(0, 5, of1Var2.b);
                    of1Var2.l(0);
                    int f = of1Var2.f(8);
                    of1Var2.n(3);
                    int f2 = of1Var2.f(13);
                    of1Var2.n(4);
                    int f3 = of1Var2.f(12);
                    int i4 = z68Var.b;
                    int i5 = i4 + f3;
                    int i6 = -1;
                    String str = null;
                    ArrayList arrayList = null;
                    int i7 = 0;
                    int i8 = a;
                    while (true) {
                        if (z68Var.b >= i5) {
                            of1Var = of1Var2;
                            break;
                        }
                        int A = z68Var.A();
                        of1Var = of1Var2;
                        int A2 = z68Var.b + z68Var.A();
                        if (A2 > i5) {
                            break;
                        }
                        SparseArray sparseArray4 = sparseArray3;
                        if (A == 5) {
                            long C = z68Var.C();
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
                            aoeVar3 = aoeVar;
                        } else if (A == 106) {
                            i2 = A2;
                            i3 = H;
                            aoeVar3 = aoeVar;
                            i6 = 129;
                        } else if (A == 122) {
                            i3 = H;
                            aoeVar3 = aoeVar;
                            i6 = 135;
                            i2 = A2;
                        } else {
                            if (A == 127) {
                                int A3 = z68Var.A();
                                if (A3 != 21) {
                                    if (A3 == 14) {
                                        i6 = 136;
                                    } else if (A3 == 33) {
                                        i6 = yv7.U1;
                                    }
                                }
                                i6 = 172;
                            } else if (A == 123) {
                                i6 = 138;
                            } else if (A == 10) {
                                str = z68Var.y(3, StandardCharsets.UTF_8).trim();
                                i2 = A2;
                                i7 = z68Var.A();
                                i3 = H;
                                aoeVar3 = aoeVar;
                            } else if (A == 89) {
                                ArrayList arrayList2 = new ArrayList();
                                while (z68Var.b < A2) {
                                    String trim = z68Var.y(3, StandardCharsets.UTF_8).trim();
                                    z68Var.A();
                                    aoe aoeVar4 = aoeVar;
                                    byte[] bArr = new byte[4];
                                    z68Var.k(0, 4, bArr);
                                    arrayList2.add(new n1f(trim, bArr));
                                    aoeVar = aoeVar4;
                                    A2 = A2;
                                    H = H;
                                }
                                i2 = A2;
                                i3 = H;
                                aoeVar3 = aoeVar;
                                arrayList = arrayList2;
                                i6 = 89;
                            } else {
                                i2 = A2;
                                i3 = H;
                                aoeVar3 = aoeVar;
                                if (A == 111) {
                                    i6 = 257;
                                }
                            }
                            i2 = A2;
                            i3 = H;
                            aoeVar3 = aoeVar;
                        }
                        z68Var.O(i2 - z68Var.b);
                        aoeVar = aoeVar3;
                        of1Var2 = of1Var;
                        sparseArray3 = sparseArray4;
                        H = i3;
                    }
                    SparseArray sparseArray5 = sparseArray3;
                    int i9 = H;
                    aoe aoeVar5 = aoeVar;
                    z68Var.N(i5);
                    h69 h69Var = new h69(i6, str, i7, arrayList, Arrays.copyOfRange(z68Var.a, i4, i5));
                    if (f == 6 || f == 5) {
                        f = i6;
                    }
                    int i10 = i8 - (f3 + 5);
                    int i11 = b == 2 ? f : f2;
                    if (!sparseBooleanArray.get(i11)) {
                        p1f t2 = (b == 2 && f == 21) ? m1fVar.r : neVar.t(f, h69Var);
                        if (b != 2 || f2 < sparseIntArray.get(i11, TLObject.FLAG_13)) {
                            sparseIntArray.put(i11, f2);
                            sparseArray2.put(i11, t2);
                        }
                    }
                    a = i10;
                    aoeVar = aoeVar5;
                    of1Var2 = of1Var;
                    sparseArray3 = sparseArray5;
                    H = i9;
                }
                SparseArray sparseArray6 = sparseArray3;
                int i12 = H;
                aoe aoeVar6 = aoeVar;
                int size = sparseIntArray.size();
                int i13 = 0;
                while (i13 < size) {
                    int keyAt = sparseIntArray.keyAt(i13);
                    int valueAt = sparseIntArray.valueAt(i13);
                    sparseBooleanArray.put(keyAt, true);
                    m1fVar.j.put(valueAt, true);
                    p1f p1fVar = (p1f) sparseArray2.valueAt(i13);
                    if (p1fVar != null) {
                        if (p1fVar != m1fVar.r) {
                            i = i12;
                            aoeVar2 = aoeVar6;
                            p1fVar.f(aoeVar2, m1fVar.m, new o1f(i, keyAt, TLObject.FLAG_13));
                        } else {
                            aoeVar2 = aoeVar6;
                            i = i12;
                        }
                        sparseArray = sparseArray6;
                        sparseArray.put(valueAt, p1fVar);
                    } else {
                        aoeVar2 = aoeVar6;
                        sparseArray = sparseArray6;
                        i = i12;
                    }
                    i13++;
                    sparseArray6 = sparseArray;
                    i12 = i;
                    aoeVar6 = aoeVar2;
                }
                SparseArray sparseArray7 = sparseArray6;
                if (b == 2) {
                    if (m1fVar.o) {
                        return;
                    }
                    m1fVar.m.n0();
                    m1fVar.n = 0;
                    m1fVar.o = true;
                    return;
                }
                sparseArray7.remove(this.b);
                int i14 = b == 1 ? 0 : m1fVar.n - 1;
                m1fVar.n = i14;
                if (i14 == 0) {
                    m1fVar.m.n0();
                    m1fVar.o = true;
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
        int g = ilb.g(str2, '\"', i, 4);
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
                        int s = s(i2 + 1);
                        if (s == -1) {
                            n(this, "Expected escape sequence to continue, got EOF", 0, 6);
                            throw null;
                        }
                        int i4 = s + 1;
                        char charAt2 = str2.charAt(s);
                        if (charAt2 == 'u') {
                            i4 = a(i4, str2);
                        } else {
                            char c = charAt2 < 'u' ? ml1.a[charAt2] : (char) 0;
                            if (c == 0) {
                                n(this, "Invalid escaped char '" + charAt2 + '\'', 0, 6);
                                throw null;
                            }
                            sb.append(c);
                        }
                        i3 = s(i4);
                        if (i3 == -1) {
                            n(this, "Unexpected EOF", i3, 4);
                            throw null;
                        }
                    } else {
                        i2++;
                        if (i2 >= str2.length()) {
                            sb.append((CharSequence) str2, i3, i2);
                            i3 = s(i2);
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
            y(c);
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
                y(c);
                throw null;
            }
            i = i2;
        }
        this.b = -1;
        y(c);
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
    
        throw new vr2();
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
        int s = s(w());
        String str = (String) this.f;
        int i = 6;
        if (s >= str.length() || s == -1) {
            n(this, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(s) == '\"') {
            s++;
            if (s == str.length()) {
                n(this, "EOF", 0, 6);
                throw null;
            }
            z = true;
        } else {
            z = false;
        }
        int i2 = s;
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
                    if (i2 == s) {
                        n(this, "Unexpected symbol '-' in numeric literal", 0, 6);
                        throw null;
                    }
                    i2++;
                    z2 = false;
                } else if (charAt != '+' || !z3) {
                    if (charAt != '-') {
                        if (xng.a(charAt) != 0) {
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
                        if (i2 != s) {
                            n(this, "Unexpected symbol '-' in numeric literal", 0, 6);
                            throw null;
                        }
                        i2++;
                        j2 = j4;
                        i = 6;
                        z4 = true;
                    }
                } else {
                    if (i2 == s) {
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
                if (i2 == s) {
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
        int w = w();
        if (w >= str2.length() || w == -1) {
            n(this, "EOF", w, 4);
            throw null;
        }
        byte a = xng.a(str2.charAt(w));
        if (a == 1) {
            return k();
        }
        if (a != 0) {
            n(this, "Expected beginning of the string, but got " + str2.charAt(w), 0, 6);
            throw null;
        }
        boolean z = false;
        while (xng.a(str2.charAt(w)) == 0) {
            w++;
            if (w >= str2.length()) {
                sb.append((CharSequence) str2, this.b, w);
                int s = s(w);
                if (s == -1) {
                    this.b = w;
                    sb.append((CharSequence) str2, 0, 0);
                    String sb2 = sb.toString();
                    sb.setLength(0);
                    return sb2;
                }
                w = s;
                z = true;
            }
        }
        int i = this.b;
        if (z) {
            sb.append((CharSequence) str2, i, w);
            String sb3 = sb.toString();
            sb.setLength(0);
            str = sb3;
        } else {
            str = str2.subSequence(i, w).toString();
        }
        this.b = w;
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
        String str4 = sb + "\nJSON input: " + ((Object) uph.b(i, str3));
        if (i >= 0) {
            str4 = "Unexpected JSON token at offset " + i + ": " + str4;
        }
        throw new s36(str4);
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

    public final boolean q(gxe gxeVar, int i) {
        return Objects.equals(((vi9[]) this.c)[i], ((vi9[]) gxeVar.c)[i]) && Objects.equals(((ra4[]) this.d)[i], ((ra4[]) gxeVar.d)[i]);
    }

    public final boolean r(int i) {
        return ((vi9[]) this.c)[i] != null;
    }

    public final int s(int i) {
        if (i < ((String) this.f).length()) {
            return i;
        }
        return -1;
    }

    public final synchronized void t(final m55 m55Var, final long j) {
        if (this.b > 0) {
            ((qaf) this.e).f(new paf() { // from class: iw4
                @Override // paf
                public final void run() {
                    gxe gxeVar = gxe.this;
                    ((l55) gxeVar.d).c((f55) gxeVar.c, m55Var, j);
                }
            }, true);
            this.b--;
        } else {
            ((ArrayDeque) this.f).add(new xme(m55Var, j));
        }
    }

    public final String toString() {
        switch (this.a) {
            case 4:
                StringBuilder sb = new StringBuilder(yv7.d3);
                sb.append("<<\n mode: ");
                sb.append((en7) this.c);
                sb.append("\n ecLevel: ");
                sb.append((x74) this.d);
                sb.append("\n version: ");
                sb.append((l9f) this.e);
                sb.append("\n maskPattern: ");
                sb.append(this.b);
                if (((pl0) this.f) == null) {
                    sb.append("\n matrix: null\n");
                } else {
                    sb.append("\n matrix:\n");
                    sb.append((pl0) this.f);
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

    public final void u(int i, int i2) {
        int[] iArr = (int[]) this.f;
        int i3 = i << 2;
        iArr[i3] = i2;
        iArr[i3 + 1] = i2;
        iArr[i3 + 2] = i2;
        iArr[i3 + 3] = i2;
    }

    public final synchronized void v() {
        if (((ArrayDeque) this.f).isEmpty()) {
            qaf qafVar = (qaf) this.e;
            l55 l55Var = (l55) this.d;
            Objects.requireNonNull(l55Var);
            qafVar.f(new wf1(l55Var, (byte) 1), true);
        } else {
            ((ArrayDeque) this.f).add(new xme(m55.e, Long.MIN_VALUE));
        }
    }

    public final int w() {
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

    public final boolean x() {
        int w = w();
        String str = (String) this.f;
        if (w >= str.length() || w == -1 || str.charAt(w) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    public final void y(char c) {
        int i = this.b;
        if (i > 0 && c == '\"') {
            try {
                this.b = i - 1;
                String l = l();
                this.b = i;
                if (uy5.a(l, "null")) {
                    m(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        o(xng.a(c), true);
        throw null;
    }

    public final void z(int i) {
        int[] iArr = (int[]) this.e;
        if (iArr[i] != 0) {
            return;
        }
        iArr[i] = 1;
        for (vde vdeVar : ((vde[][]) this.d)[i]) {
            z(vdeVar.a.b);
            vde[] vdeVarArr = (vde[]) this.c;
            int i2 = this.b;
            this.b = i2 - 1;
            vdeVarArr[i2] = vdeVar;
        }
        iArr[i] = 2;
    }

    @Override // j55
    public final void I(m55 m55Var) {
    }

    @Override // o6a
    public final void f(aoe aoeVar, yb4 yb4Var, o1f o1fVar) {
    }

    public /* synthetic */ gxe() {
        this.a = (byte) 4;
    }

    public gxe(f55 f55Var, l55 l55Var, qaf qafVar) {
        this.a = (byte) 3;
        this.c = f55Var;
        this.d = l55Var;
        this.e = qafVar;
        this.f = new ArrayDeque();
    }

    public gxe(vi9[] vi9VarArr, ra4[] ra4VarArr, ixe ixeVar, sz4 sz4Var) {
        this.a = (byte) 0;
        evh.f(vi9VarArr.length == ra4VarArr.length);
        this.c = vi9VarArr;
        this.d = (ra4[]) ra4VarArr.clone();
        this.e = ixeVar;
        this.f = sz4Var;
        this.b = vi9VarArr.length;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public gxe(String str) {
        this.a = (byte) 5;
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

    public gxe(m1f m1fVar, int i) {
        this.a = (byte) 7;
        this.f = m1fVar;
        this.c = new of1(5, new byte[5]);
        this.d = new SparseArray();
        this.e = new SparseIntArray();
        this.b = i;
    }

    public gxe(xde xdeVar, vde[] vdeVarArr) {
        this.a = (byte) 6;
        this.f = xdeVar;
        int length = vdeVarArr.length;
        this.c = new vde[length];
        this.b = length - 1;
        int e = xdeVar.e() + 1;
        vde[][] vdeVarArr2 = new vde[e][];
        int[] iArr = new int[e];
        for (vde vdeVar : vdeVarArr) {
            int i = vdeVar.a.a;
            iArr[i] = iArr[i] + 1;
        }
        for (int i2 = 0; i2 < e; i2++) {
            vdeVarArr2[i2] = new vde[iArr[i2]];
        }
        Arrays.fill(iArr, 0);
        for (vde vdeVar2 : vdeVarArr) {
            int i3 = vdeVar2.a.a;
            vde[] vdeVarArr3 = vdeVarArr2[i3];
            int i4 = iArr[i3];
            iArr[i3] = i4 + 1;
            vdeVarArr3[i4] = vdeVar2;
        }
        this.d = vdeVarArr2;
        this.e = new int[((xde) this.f).e() + 1];
    }
}
