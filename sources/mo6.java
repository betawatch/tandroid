// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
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
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mo6 implements q25, j2a {
    public static final mo6[] h = new mo6[4];
    public static final mo6[] n = new mo6[4];
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public mo6(int i, qo6 qo6Var) {
        long[] jArr;
        this.a = (byte) 0;
        this.e = new HashMap();
        this.f = new LruCache(48);
        this.b = i;
        this.c = qo6Var;
        byte b = 6;
        ko6 c = qo6Var.c(qo6Var.j().index, new q56(qo6Var, b));
        byte[] g = c.g((int) c.c, 0L);
        if (g.length < 16 || !"MAPINDEX".equals(new String(g, 0, 8, StandardCharsets.US_ASCII))) {
            qf6.o("bad map index");
            throw null;
        }
        int w = w(8, g);
        int w2 = w(12, g);
        if (w != 1 || w2 < 0 || (w2 << 3) + 16 > g.length) {
            qf6.o(c50.h(w, w2, "unsupported map index ", "/"));
            throw null;
        }
        this.d = new long[w2];
        int i2 = 0;
        while (true) {
            jArr = (long[]) this.d;
            if (i2 >= w2) {
                break;
            }
            int i3 = i2 << 3;
            jArr[i2] = (w(i3 + 16, g) & 4294967295L) | (w(i3 + 20, g) << 32);
            i2++;
        }
        Arrays.sort(jArr);
        ko6 c2 = qo6Var.c(qo6Var.j().style, new q56(qo6Var, b));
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

    public static /* synthetic */ void o(mo6 mo6Var, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = mo6Var.b;
        }
        mo6Var.n(i, str, (i2 & 4) != 0 ? "" : "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
        throw null;
    }

    public static int w(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static mo6 x(int i) {
        qo6 d = qo6.d(i);
        int h2 = d.h();
        mo6[] mo6VarArr = h;
        synchronized (mo6VarArr) {
            mo6 mo6Var = mo6VarArr[i];
            if (mo6Var != null && mo6Var.b == h2) {
                return mo6Var;
            }
            mo6 mo6Var2 = new mo6(h2, d);
            synchronized (mo6VarArr) {
                mo6VarArr[i] = mo6Var2;
            }
            return mo6Var2;
        }
    }

    public final void A(int i, int i2) {
        int[] iArr = (int[]) this.f;
        int i3 = i << 2;
        iArr[i3] = i2;
        iArr[i3 + 1] = i2;
        iArr[i3 + 2] = i2;
        iArr[i3 + 3] = i2;
    }

    public final synchronized void B() {
        if (((ArrayDeque) this.f).isEmpty()) {
            pmf pmfVar = (pmf) this.e;
            s25 s25Var = (s25) this.d;
            Objects.requireNonNull(s25Var);
            pmfVar.f(new if1(s25Var, (byte) 1), true);
        } else {
            ((ArrayDeque) this.f).add(new uye(t25.e, Long.MIN_VALUE));
        }
    }

    @Override // q25
    public final synchronized void C() {
        uye uyeVar = (uye) ((ArrayDeque) this.f).poll();
        byte b = 1;
        if (uyeVar == null) {
            this.b++;
            return;
        }
        ((pmf) this.e).f(new hf1(this, uyeVar, (byte) 4), true);
        uye uyeVar2 = (uye) ((ArrayDeque) this.f).peek();
        if (uyeVar2 != null && uyeVar2.b == Long.MIN_VALUE) {
            pmf pmfVar = (pmf) this.e;
            s25 s25Var = (s25) this.d;
            Objects.requireNonNull(s25Var);
            pmfVar.f(new if1(s25Var, b), true);
            ((ArrayDeque) this.f).remove();
        }
    }

    public final int D() {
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

    public final boolean F() {
        int D = D();
        String str = (String) this.f;
        if (D >= str.length() || D == -1 || str.charAt(D) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    public final void G(char c) {
        int i = this.b;
        if (i > 0 && c == '\"') {
            try {
                this.b = i - 1;
                String l = l();
                this.b = i;
                if (lv5.a(l, "null")) {
                    n(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        p(fzg.a(c), true);
        throw null;
    }

    public final void H(int i) {
        int[] iArr = (int[]) this.e;
        if (iArr[i] != 0) {
            return;
        }
        iArr[i] = 1;
        for (upe upeVar : ((upe[][]) this.d)[i]) {
            H(upeVar.a.b);
            upe[] upeVarArr = (upe[]) this.c;
            int i2 = this.b;
            this.b = i2 - 1;
            upeVarArr[i2] = upeVar;
        }
        iArr[i] = 2;
    }

    public final int a(int i, CharSequence charSequence) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.e).append((char) (r(i + 3, charSequence) + (r(i, charSequence) << 12) + (r(i + 1, charSequence) << 8) + (r(i + 2, charSequence) << 4)));
            return i2;
        }
        this.b = i;
        if (i2 < charSequence.length()) {
            return a(this.b, charSequence);
        }
        o(this, "Unexpected EOF during unicode escape", 0, 6);
        throw null;
    }

    @Override // j2a
    public final void c(h48 h48Var) {
        yze yzeVar;
        yze yzeVar2;
        SparseArray sparseArray;
        int i;
        af1 af1Var;
        int i2;
        int i3;
        yze yzeVar3;
        SparseArray sparseArray2 = (SparseArray) this.d;
        SparseIntArray sparseIntArray = (SparseIntArray) this.e;
        af1 af1Var2 = (af1) this.c;
        kdf kdfVar = (kdf) this.f;
        SparseArray sparseArray3 = kdfVar.h;
        SparseBooleanArray sparseBooleanArray = kdfVar.i;
        pe peVar = kdfVar.f;
        List list = kdfVar.c;
        byte b = kdfVar.a;
        if (h48Var.A() == 2) {
            if (b == 1 || b == 2 || kdfVar.n == 1) {
                yzeVar = (yze) list.get(0);
            } else {
                yzeVar = new yze(((yze) list.get(0)).d());
                list.add(yzeVar);
            }
            if ((h48Var.A() & 128) != 0) {
                h48Var.O(1);
                int H = h48Var.H();
                h48Var.O(3);
                h48Var.k(0, 2, af1Var2.b);
                af1Var2.l(0);
                af1Var2.n(3);
                kdfVar.t = af1Var2.f(13);
                h48Var.k(0, 2, af1Var2.b);
                af1Var2.l(0);
                af1Var2.n(4);
                h48Var.O(af1Var2.f(12));
                if (b == 2 && kdfVar.r == null) {
                    ndf t = peVar.t(21, new r29(21, null, 0, null, pjf.b));
                    kdfVar.r = t;
                    if (t != null) {
                        t.e(yzeVar, kdfVar.m, new mdf(H, 21, TLObject.FLAG_13));
                    }
                }
                sparseArray2.clear();
                sparseIntArray.clear();
                int a = h48Var.a();
                while (a > 0) {
                    h48Var.k(0, 5, af1Var2.b);
                    af1Var2.l(0);
                    int f = af1Var2.f(8);
                    af1Var2.n(3);
                    int f2 = af1Var2.f(13);
                    af1Var2.n(4);
                    int f3 = af1Var2.f(12);
                    int i4 = h48Var.b;
                    int i5 = i4 + f3;
                    int i6 = -1;
                    String str = null;
                    ArrayList arrayList = null;
                    int i7 = 0;
                    int i8 = a;
                    while (true) {
                        if (h48Var.b >= i5) {
                            af1Var = af1Var2;
                            break;
                        }
                        int A = h48Var.A();
                        af1Var = af1Var2;
                        int A2 = h48Var.b + h48Var.A();
                        if (A2 > i5) {
                            break;
                        }
                        SparseArray sparseArray4 = sparseArray3;
                        if (A == 5) {
                            long C = h48Var.C();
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
                            yzeVar3 = yzeVar;
                        } else if (A == 106) {
                            i2 = A2;
                            i3 = H;
                            yzeVar3 = yzeVar;
                            i6 = 129;
                        } else if (A == 122) {
                            i3 = H;
                            yzeVar3 = yzeVar;
                            i6 = 135;
                            i2 = A2;
                        } else {
                            if (A == 127) {
                                int A3 = h48Var.A();
                                if (A3 != 21) {
                                    if (A3 == 14) {
                                        i6 = 136;
                                    } else if (A3 == 33) {
                                        i6 = ws7.U1;
                                    }
                                }
                                i6 = 172;
                            } else if (A == 123) {
                                i6 = 138;
                            } else if (A == 10) {
                                str = h48Var.y(3, StandardCharsets.UTF_8).trim();
                                i2 = A2;
                                i7 = h48Var.A();
                                i3 = H;
                                yzeVar3 = yzeVar;
                            } else if (A == 89) {
                                ArrayList arrayList2 = new ArrayList();
                                while (h48Var.b < A2) {
                                    String trim = h48Var.y(3, StandardCharsets.UTF_8).trim();
                                    h48Var.A();
                                    yze yzeVar4 = yzeVar;
                                    byte[] bArr = new byte[4];
                                    h48Var.k(0, 4, bArr);
                                    arrayList2.add(new ldf(trim, bArr));
                                    yzeVar = yzeVar4;
                                    A2 = A2;
                                    H = H;
                                }
                                i2 = A2;
                                i3 = H;
                                yzeVar3 = yzeVar;
                                arrayList = arrayList2;
                                i6 = 89;
                            } else {
                                i2 = A2;
                                i3 = H;
                                yzeVar3 = yzeVar;
                                if (A == 111) {
                                    i6 = 257;
                                }
                            }
                            i2 = A2;
                            i3 = H;
                            yzeVar3 = yzeVar;
                        }
                        h48Var.O(i2 - h48Var.b);
                        yzeVar = yzeVar3;
                        af1Var2 = af1Var;
                        sparseArray3 = sparseArray4;
                        H = i3;
                    }
                    SparseArray sparseArray5 = sparseArray3;
                    int i9 = H;
                    yze yzeVar5 = yzeVar;
                    h48Var.N(i5);
                    r29 r29Var = new r29(i6, str, i7, arrayList, Arrays.copyOfRange(h48Var.a, i4, i5));
                    if (f == 6 || f == 5) {
                        f = i6;
                    }
                    int i10 = i8 - (f3 + 5);
                    int i11 = b == 2 ? f : f2;
                    if (!sparseBooleanArray.get(i11)) {
                        ndf t2 = (b == 2 && f == 21) ? kdfVar.r : peVar.t(f, r29Var);
                        if (b != 2 || f2 < sparseIntArray.get(i11, TLObject.FLAG_13)) {
                            sparseIntArray.put(i11, f2);
                            sparseArray2.put(i11, t2);
                        }
                    }
                    a = i10;
                    yzeVar = yzeVar5;
                    af1Var2 = af1Var;
                    sparseArray3 = sparseArray5;
                    H = i9;
                }
                SparseArray sparseArray6 = sparseArray3;
                int i12 = H;
                yze yzeVar6 = yzeVar;
                int size = sparseIntArray.size();
                int i13 = 0;
                while (i13 < size) {
                    int keyAt = sparseIntArray.keyAt(i13);
                    int valueAt = sparseIntArray.valueAt(i13);
                    sparseBooleanArray.put(keyAt, true);
                    kdfVar.j.put(valueAt, true);
                    ndf ndfVar = (ndf) sparseArray2.valueAt(i13);
                    if (ndfVar != null) {
                        if (ndfVar != kdfVar.r) {
                            i = i12;
                            yzeVar2 = yzeVar6;
                            ndfVar.e(yzeVar2, kdfVar.m, new mdf(i, keyAt, TLObject.FLAG_13));
                        } else {
                            yzeVar2 = yzeVar6;
                            i = i12;
                        }
                        sparseArray = sparseArray6;
                        sparseArray.put(valueAt, ndfVar);
                    } else {
                        yzeVar2 = yzeVar6;
                        sparseArray = sparseArray6;
                        i = i12;
                    }
                    i13++;
                    sparseArray6 = sparseArray;
                    i12 = i;
                    yzeVar6 = yzeVar2;
                }
                SparseArray sparseArray7 = sparseArray6;
                if (b == 2) {
                    if (kdfVar.o) {
                        return;
                    }
                    kdfVar.m.O0();
                    kdfVar.n = 0;
                    kdfVar.o = true;
                    return;
                }
                sparseArray7.remove(this.b);
                int i14 = b == 1 ? 0 : kdfVar.n - 1;
                kdfVar.n = i14;
                if (i14 == 0) {
                    kdfVar.m.O0();
                    kdfVar.o = true;
                }
            }
        }
    }

    public final boolean d() {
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

    public final void f(rb9 rb9Var) {
        t9d t9dVar;
        o6a o6aVar = (o6a) this.f;
        LongSparseLongArray longSparseLongArray = (LongSparseLongArray) this.c;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.clear();
        for (int i = 0; i < rb9Var.getChildCount(); i++) {
            View childAt = rb9Var.getChildAt(i);
            long dialogId = childAt instanceof hh3 ? ((hh3) childAt).getDialogId() : childAt instanceof whf ? ((whf) childAt).getDialogId() : 0L;
            int i2 = this.b;
            if (dialogId > 0) {
                s8d b2 = gg7.w1(i2).b2(Long.valueOf(dialogId));
                if (b2 != null && !b2.bot && !b2.self && !b2.contact && (t9dVar = b2.status) != null && !(t9dVar instanceof u9d) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            } else {
                iqb O0 = gg7.w1(i2).O0(Long.valueOf(-dialogId));
                if (gd2.T(O0) && !gd2.p0(O0) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ((ArrayList) this.e).addAll(arrayList);
        pm.r(o6aVar);
        pm.i3(o6aVar, 300L);
    }

    public final void g(int i, String str) {
        String str2 = (String) this.f;
        if (str2.length() - i < str.length()) {
            o(this, "Unexpected end of boolean literal", 0, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                o(this, "Expected valid boolean literal prefix, but had '" + l() + '\'', 0, 6);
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
        int g = zfb.g(str2, '\"', i, 4);
        if (g == -1) {
            l();
            p((byte) 1, false);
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
                        int y = y(i2 + 1);
                        if (y == -1) {
                            o(this, "Expected escape sequence to continue, got EOF", 0, 6);
                            throw null;
                        }
                        int i4 = y + 1;
                        char charAt2 = str2.charAt(y);
                        if (charAt2 == 'u') {
                            i4 = a(i4, str2);
                        } else {
                            char c = charAt2 < 'u' ? uk1.a[charAt2] : (char) 0;
                            if (c == 0) {
                                o(this, "Invalid escaped char '" + charAt2 + '\'', 0, 6);
                                throw null;
                            }
                            sb.append(c);
                        }
                        i3 = y(i4);
                        if (i3 == -1) {
                            o(this, "Unexpected EOF", i3, 4);
                            throw null;
                        }
                    } else {
                        i2++;
                        if (i2 >= str2.length()) {
                            sb.append((CharSequence) str2, i3, i2);
                            i3 = y(i2);
                            if (i3 == -1) {
                                o(this, "Unexpected EOF", i3, 4);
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
            G(c);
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
                G(c);
                throw null;
            }
            i = i2;
        }
        this.b = -1;
        G(c);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0178, code lost:
    
        if (r10 == Long.MIN_VALUE) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x017b, code lost:
    
        return -r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x017c, code lost:
    
        o(r24, "Numeric value overflow", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0180, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x014d, code lost:
    
        o(r24, "Can't convert " + r1 + " to Long", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0164, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0165, code lost:
    
        o(r24, "Numeric value overflow", 0, 6);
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
    
        throw new gq2();
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0170, code lost:
    
        r10 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0181, code lost:
    
        o(r24, "Expected numeric literal", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0187, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x00f8, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00dc, code lost:
    
        o(r24, "Unexpected symbol '" + r5 + "' in numeric literal", 0, 6);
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
    
        o(r24, "Expected closing quotation mark", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0116, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0117, code lost:
    
        o(r24, "EOF", 0, 6);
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
        int y = y(D());
        String str = (String) this.f;
        int i = 6;
        if (y >= str.length() || y == -1) {
            o(this, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(y) == '\"') {
            y++;
            if (y == str.length()) {
                o(this, "EOF", 0, 6);
                throw null;
            }
            z = true;
        } else {
            z = false;
        }
        int i2 = y;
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
                    if (i2 == y) {
                        o(this, "Unexpected symbol '-' in numeric literal", 0, 6);
                        throw null;
                    }
                    i2++;
                    z2 = false;
                } else if (charAt != '+' || !z3) {
                    if (charAt != '-') {
                        if (fzg.a(charAt) != 0) {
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
                                o(this, "Numeric value overflow", 0, 6);
                                throw null;
                            }
                        }
                    } else {
                        if (i2 != y) {
                            o(this, "Unexpected symbol '-' in numeric literal", 0, 6);
                            throw null;
                        }
                        i2++;
                        j2 = j4;
                        i = 6;
                        z4 = true;
                    }
                } else {
                    if (i2 == y) {
                        o(this, "Unexpected symbol '+' in numeric literal", 0, 6);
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
                if (i2 == y) {
                    o(this, "Unexpected symbol " + charAt + " in numeric literal", 0, i);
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
        int D = D();
        if (D >= str2.length() || D == -1) {
            o(this, "EOF", D, 4);
            throw null;
        }
        byte a = fzg.a(str2.charAt(D));
        if (a == 1) {
            return k();
        }
        if (a != 0) {
            o(this, "Expected beginning of the string, but got " + str2.charAt(D), 0, 6);
            throw null;
        }
        boolean z = false;
        while (fzg.a(str2.charAt(D)) == 0) {
            D++;
            if (D >= str2.length()) {
                sb.append((CharSequence) str2, this.b, D);
                int y = y(D);
                if (y == -1) {
                    this.b = D;
                    sb.append((CharSequence) str2, 0, 0);
                    String sb2 = sb.toString();
                    sb.setLength(0);
                    return sb2;
                }
                D = y;
                z = true;
            }
        }
        int i = this.b;
        if (z) {
            sb.append((CharSequence) str2, i, D);
            String sb3 = sb.toString();
            sb.setLength(0);
            str = sb3;
        } else {
            str = str2.subSequence(i, D).toString();
        }
        this.b = D;
        return str;
    }

    public final void m(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        StaticLayout staticLayout;
        hc2 hc2Var = (hc2) this.c;
        boolean X4 = hc2Var.W5.X4();
        z77 z77Var = hc2Var.W5;
        if (z77Var.k.action instanceof gbc) {
            drawable = z77Var.c4() ? ave.I4 : ave.J4;
            if (((Drawable) this.f) == null) {
                this.f = hc2Var.getContext().getResources().getDrawable(hc2Var.W5.X4() ? R.drawable.filled_video_group : R.drawable.filled_calls_users).mutate();
            }
            int u0 = ave.u0(hc2Var.W5.c4() ? ave.Gb : ave.od, hc2Var.Dc);
            if (this.b != u0) {
                Drawable drawable3 = (Drawable) this.f;
                this.b = u0;
                drawable3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = (Drawable) this.f;
        } else if (z77Var.c4()) {
            drawable = ave.I4;
            if (hc2Var.W5.X4()) {
                hc2Var.M2();
                drawable2 = hc2Var.i2("drawableMsgOutCallVideo");
            } else {
                drawable2 = hc2Var.i2(hc2Var.M2() ? "drawableMsgOutCallAudioSelected" : "drawableMsgOutCallAudio");
            }
        } else {
            aoc aocVar = hc2Var.W5.k.action.reason;
            drawable = ((aocVar instanceof eoc) || (aocVar instanceof boc)) ? ave.J4 : ave.K4;
            drawable2 = hc2Var.M2() ? ave.B4[X4 ? 1 : 0] : ave.A4[X4 ? 1 : 0];
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (hc2Var.W5.c4()) {
            ave.I2.setColor(ave.u0(ave.Qc, hc2Var.Dc));
            ave.M2.setColor(ave.u0(hc2Var.M2() ? ave.Yb : ave.dc, hc2Var.Dc));
        } else {
            ave.I2.setColor(ave.u0(ave.Pc, hc2Var.Dc));
            ave.M2.setColor(ave.u0(hc2Var.M2() ? ave.Zd : ave.Yd, hc2Var.Dc));
        }
        hc2Var.oa = true;
        int M = hc2Var.W5.c4() ? pm.M(16.0f) + (hc2Var.l7 - hc2Var.j7) : hc2Var.q3() ? pm.M(74.0f) : pm.M(25.0f);
        hc2Var.Y3 = M;
        if (rf6.a0) {
            M = dd8.v(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i = M;
        if (hc2Var.r2 != null) {
            canvas.save();
            canvas.translate(i, pm.M(12.0f) + hc2Var.Gb);
            hc2Var.r2.draw(canvas);
            canvas.restore();
        }
        if (hc2Var.k3 != null) {
            canvas.save();
            canvas.translate(pm.M(rf6.a0 ? -19.0f : 19.0f) + i, pm.M(37.0f) + hc2Var.Gb);
            hc2Var.k3.draw(canvas);
            canvas.restore();
        }
        if (((ore) this.e) != null && ((ce0) this.d) != null) {
            canvas.save();
            canvas.translate(pm.M(6.0f) + pm.M(rf6.a0 ? -19.0f : 19.0f) + i + hc2Var.l3, pm.M(36.0f) + hc2Var.Gb);
            ((ce0) this.d).g(canvas);
            canvas.translate(((ce0) this.d).A + pm.M(5.0f), pm.M(8.0f));
            ((ore) this.e).c(0.0f, 0.0f, 1.0f, ave.M2.getColor(), canvas);
            canvas.restore();
        }
        bh0.q((i + ((!rf6.a0 || (staticLayout = hc2Var.k3) == null) ? 0 : staticLayout.getWidth() - drawable4.getIntrinsicWidth())) - pm.M(1.0f), pm.M(37.0f) + hc2Var.Gb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = hc2Var.M2[0];
        if (drawable6 != null && hc2Var.O2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = hc2Var.I;
        boolean z2 = hc2Var.H;
        if (z) {
            if (z2) {
                hc2Var.Z3 = pm.M(18.0f);
            } else {
                hc2Var.Z3 = pm.M(19.0f);
            }
        } else if (z2) {
            hc2Var.Z3 = pm.M(17.0f);
        } else {
            hc2Var.Z3 = pm.M(18.5f);
        }
        bh0.q(pm.M(!X4 ? 1 : 0) + hc2Var.Y3 + (rf6.a0 ? 0 : hc2Var.j7 - pm.M(70.0f)), hc2Var.Z3, drawable5);
        drawable5.draw(canvas);
    }

    public final void n(int i, String str, String str2) {
        str2.getClass();
        String concat = str2.length() == 0 ? "" : "\n".concat(str2);
        StringBuilder l = c50.l(str, " at path: ");
        l.append(((yq) this.c).n());
        l.append(concat);
        String sb = l.toString();
        String str3 = (String) this.f;
        str3.getClass();
        String str4 = sb + "\nJSON input: " + ((Object) v1i.b(i, str3));
        if (i >= 0) {
            str4 = "Unexpected JSON token at offset " + i + ": " + str4;
        }
        throw new i06(str4);
    }

    public final void p(byte b, boolean z) {
        String str = (String) this.f;
        String str2 = b == 1 ? "quotation mark '\"'" : b == 2 ? "string escape sequence '\\'" : b == 4 ? "comma ','" : b == 5 ? "colon ':'" : b == 6 ? "start of the object '{'" : b == 7 ? "end of the object '}'" : b == 8 ? "start of the array '['" : b == 9 ? "end of the array ']'" : b == 10 ? "end of the input" : b == Byte.MAX_VALUE ? "invalid token" : "valid token";
        int i = this.b;
        int i2 = z ? i - 1 : i;
        o(this, c50.j("Expected ", str2, ", but had '", (i == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' instead"), i2, 4);
        throw null;
    }

    public final void q() {
        LinkedHashMap linkedHashMap;
        HashMap hashMap;
        pm.r((xx3) this.f);
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        int i = 0;
        sc4.a(sc4.k.e(0, 0, elapsedRealtime, true));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            xc4 xc4Var = (xc4) obj;
            h4c j = sc4.j(this.b, xc4Var.c, 0L, xc4Var.a, xc4Var.b);
            if (j != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(xc4Var.c);
                sb.append(j instanceof k4c ? "/" + xc4Var.a + ":" + xc4Var.b : "");
                String sb2 = sb.toString();
                if (!linkedHashMap2.containsKey(sb2)) {
                    linkedHashMap2.put(sb2, new ArrayList());
                }
                ((ArrayList) linkedHashMap2.get(sb2)).add(xc4Var);
                hashMap2.put(sb2, j);
            }
        }
        arrayList.clear();
        Iterator it = linkedHashMap2.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            List list = (List) linkedHashMap2.get(str);
            ArrayList arrayList2 = new ArrayList();
            int i3 = i;
            while (i3 < list.size()) {
                int i4 = i3 + 100;
                arrayList2.add(list.subList(i3, Math.min(list.size(), i4)));
                i3 = i4;
            }
            int size2 = arrayList2.size();
            int i5 = i;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                xde xdeVar = new xde();
                xdeVar.metrics = new ArrayList<>();
                xdeVar.peer = (h4c) hashMap2.get(str);
                xdeVar.metrics = new ArrayList<>();
                for (xc4 xc4Var2 : (List) obj2) {
                    s3c s3cVar = new s3c();
                    int i6 = xc4Var2.e;
                    tc4 tc4Var = xc4Var2.j;
                    s3cVar.msg_id = i6;
                    Iterator it2 = it;
                    s3cVar.view_id = xc4Var2.d;
                    s3cVar.time_in_view_ms = xc4Var2.f;
                    s3cVar.active_time_in_view_ms = xc4Var2.g;
                    s3cVar.height_to_viewport_ratio_permille = xc4Var2.h;
                    s3cVar.seen_range_ratio_permille = xc4Var2.i;
                    s3cVar.flags = 24;
                    s3cVar.surface = xc4Var2.k;
                    s3cVar.event_time = xc4Var2.l;
                    if (tc4Var != null) {
                        String str2 = tc4Var.c;
                        int i7 = str2 != null ? 4 : 0;
                        Long l = tc4Var.a;
                        s3cVar.flags = 24 | i7 | (l != null ? 3 : 0);
                        long longValue = l != null ? l.longValue() : 0L;
                        linkedHashMap = linkedHashMap2;
                        hashMap = hashMap2;
                        s3cVar.recommendation_id = longValue;
                        s3cVar.recommendation_rank = tc4Var.b;
                        s3cVar.recommendation_role = str2;
                    } else {
                        linkedHashMap = linkedHashMap2;
                        hashMap = hashMap2;
                    }
                    xdeVar.metrics.add(s3cVar);
                    linkedHashMap2 = linkedHashMap;
                    hashMap2 = hashMap;
                    it = it2;
                }
                sc4.k((String) this.d, this.b, xdeVar, new mf1((byte) 2), elapsedRealtime + 3600);
                linkedHashMap2 = linkedHashMap2;
                hashMap2 = hashMap2;
                it = it;
            }
            i = 0;
        }
    }

    public final int r(int i, CharSequence charSequence) {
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
        o(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, 6);
        throw null;
    }

    public final byte[] s(int i, int i2, int i3) {
        long j;
        s08 s08Var;
        int i4 = i;
        while (true) {
            if (i4 < 0) {
                j = -1;
                break;
            }
            int i5 = i - i4;
            j = s08.e(i4, i2 >> i5, i3 >> i5);
            if (Arrays.binarySearch((long[]) this.d, j) >= 0) {
                break;
            }
            i4--;
        }
        if (j < 0) {
            return null;
        }
        synchronized (((LruCache) this.f)) {
            s08Var = (s08) ((LruCache) this.f).get(Long.valueOf(j));
            if (s08Var == null) {
                s08Var = new s08(((qo6) this.c).e(j));
                synchronized (((LruCache) this.f)) {
                    ((LruCache) this.f).put(Long.valueOf(j), s08Var);
                }
            }
        }
        return s08Var.a(i, i2, i3);
    }

    public final boolean t(mo6 mo6Var, int i) {
        return Objects.equals(((df9[]) this.c)[i], ((df9[]) mo6Var.c)[i]) && Objects.equals(((r84[]) this.d)[i], ((r84[]) mo6Var.d)[i]);
    }

    @Override // q25
    public final synchronized void t0() {
        this.b = 0;
        ((ArrayDeque) this.f).clear();
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                StringBuilder sb = new StringBuilder(ws7.d3);
                sb.append("<<\n mode: ");
                sb.append((dk7) this.c);
                sb.append("\n ecLevel: ");
                sb.append((x54) this.d);
                sb.append("\n version: ");
                sb.append((ilf) this.e);
                sb.append("\n maskPattern: ");
                sb.append(this.b);
                if (((b01) this.f) == null) {
                    sb.append("\n matrix: null\n");
                } else {
                    sb.append("\n matrix:\n");
                    sb.append((b01) this.f);
                }
                sb.append(">>\n");
                return sb.toString();
            case 8:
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

    public final boolean u(int i) {
        return ((df9[]) this.c)[i] != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(z77 z77Var, boolean z) {
        int min;
        float f;
        float f2;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ArrayList<bnc> arrayList;
        ore oreVar;
        float f3;
        hc2 hc2Var = (hc2) this.c;
        int i2 = hc2Var.g6;
        q99 q99Var = hc2Var.R;
        hc2Var.B0(0);
        hc2Var.Q9 = false;
        hc2Var.aa = false;
        hc2Var.R1 = false;
        int i3 = 52;
        if (pm.S1()) {
            int S0 = pm.S0();
            if (hc2Var.f7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(S0 - pm.M(i3 + 50), pm.M(270.0f));
            hc2Var.j7 = min;
        } else {
            int parentWidth = hc2Var.getParentWidth();
            if (hc2Var.f7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(parentWidth - pm.M(i3 + 50), pm.M(270.0f));
            hc2Var.j7 = min;
        }
        hc2Var.d7 = min - pm.M(31.0f);
        int maxNameWidth = hc2Var.getMaxNameWidth() - pm.M(50.0f);
        if (maxNameWidth < 0) {
            maxNameWidth = pm.M(10.0f);
        }
        String format = rf6.D0().o0().format(z77Var.k.date * 1000);
        gac gacVar = z77Var.k.action;
        if (gacVar instanceof rcc) {
            rcc rccVar = (rcc) gacVar;
            aoc aocVar = rccVar.reason;
            z4 = aocVar instanceof eoc;
            z3 = aocVar instanceof boc;
            f = 31.0f;
            z2 = rccVar.video;
            i = rccVar.duration;
            f2 = 50.0f;
        } else {
            f = 31.0f;
            if (gacVar instanceof gbc) {
                gbc gbcVar = (gbc) gacVar;
                z4 = gbcVar.missed;
                z3 = !gbcVar.active;
                boolean z5 = gbcVar.video;
                f2 = 50.0f;
                int i4 = gbcVar.duration;
                arrayList = gbcVar.other_participants;
                z2 = z5;
                i = i4;
                String M0 = !(gacVar instanceof gbc) ? z77Var.c4() ? rf6.M0(2131751749, null) : z4 ? rf6.M0(2131751753, null) : rf6.M0(2131751754, null) : z77Var.c4() ? z4 ? z2 ? rf6.M0(2131752551, null) : rf6.M0(2131752558, null) : z2 ? rf6.M0(2131752552, null) : rf6.M0(2131752559, null) : z4 ? z2 ? rf6.M0(2131752553, null) : rf6.M0(2131752560, null) : z3 ? z2 ? rf6.M0(2131752554, null) : rf6.M0(2131752561, null) : z2 ? rf6.M0(2131752556, null) : rf6.M0(2131752563, null);
                if (i > 0) {
                    format = format + ", " + rf6.o(i);
                }
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(M0, ave.I2, maxNameWidth, truncateAt);
                TextPaint textPaint = ave.I2;
                int M = pm.M(2.0f) + maxNameWidth;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                hc2Var.r2 = new StaticLayout(ellipsize, textPaint, M, alignment, 1.0f, 0.0f, false);
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(format, ave.M2, maxNameWidth - pm.M(19.0f), truncateAt), ave.M2, pm.M(2.0f) + maxNameWidth, alignment, 1.0f, 0.0f, false);
                hc2Var.k3 = staticLayout;
                hc2Var.l3 = (int) staticLayout.getLineWidth(0);
                if (arrayList != null || arrayList.size() <= 0) {
                    this.e = null;
                    oreVar = null;
                } else {
                    if (((ce0) this.d) == null) {
                        ce0 ce0Var = new ce0(hc2Var, false);
                        this.d = ce0Var;
                        ce0Var.s = pm.M(14.0f);
                        ((ce0) this.d).h(pm.M(18.0f));
                        ((ce0) this.d).p = pm.M(f2);
                        ((ce0) this.d).o = pm.M(16.0f);
                        if (hc2Var.R0) {
                            ((ce0) this.d).e();
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.add(Long.valueOf(z77.E0(hc2Var.W5.k)));
                    if (hc2Var.W5.c4()) {
                        hashSet.add(Long.valueOf(zhf.h(i2).e()));
                    }
                    for (int i5 = 0; i5 < Math.min(3, arrayList.size()); i5++) {
                        hashSet.add(Long.valueOf(nth.n(arrayList.get(i5))));
                    }
                    int min2 = Math.min(3, hashSet.size());
                    ((ce0) this.d).i(min2);
                    Iterator it = hashSet.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        ((ce0) this.d).j(i6, i2, gg7.w1(i2).f2(((Long) it.next()).longValue()));
                        i6++;
                        if (i6 >= min2) {
                            break;
                        }
                    }
                    ((ce0) this.d).a(false, true);
                    ore oreVar2 = new ore(rf6.H(',', "ConferenceCallOther", hashSet.size()), 13.0f, null);
                    this.e = oreVar2;
                    oreVar = oreVar2;
                }
                f3 = hc2Var.l3 + (oreVar != null ? 0.0f : oreVar.c);
                if (f3 > maxNameWidth - pm.M(49.0f)) {
                    int M2 = hc2Var.j7 + ((int) (f3 - (maxNameWidth - pm.M(49.0f))));
                    hc2Var.j7 = M2;
                    hc2Var.d7 = M2 - pm.M(f);
                }
                hc2Var.setMessageObjectInternal(z77Var);
                int M3 = pm.M(65.0f);
                int i7 = hc2Var.Gb;
                hc2Var.y0 = M3 + i7;
                if (hc2Var.L) {
                    hc2Var.Gb = i7 - pm.M(1.0f);
                }
                q99Var.getClass();
                if (q99Var.p) {
                    q99Var.o(hc2Var.j7 - pm.M(32.0f), 3);
                    q99Var.n = q99Var.m;
                    if ((hc2Var.j7 - pm.M(32.0f)) - q99Var.r < f3) {
                        q99Var.n = pm.M(12.0f) + q99Var.n;
                        q99Var.k += -pm.M(12.0f);
                    }
                    hc2Var.y0 = pm.M(6.0f) + q99Var.n + hc2Var.y0;
                    return;
                }
                return;
            }
            f2 = 50.0f;
            z2 = false;
            i = 0;
            z3 = false;
            z4 = false;
        }
        arrayList = null;
        if (!(gacVar instanceof gbc)) {
        }
        if (i > 0) {
        }
        TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
        CharSequence ellipsize2 = TextUtils.ellipsize(M0, ave.I2, maxNameWidth, truncateAt2);
        TextPaint textPaint2 = ave.I2;
        int M4 = pm.M(2.0f) + maxNameWidth;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        hc2Var.r2 = new StaticLayout(ellipsize2, textPaint2, M4, alignment2, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(format, ave.M2, maxNameWidth - pm.M(19.0f), truncateAt2), ave.M2, pm.M(2.0f) + maxNameWidth, alignment2, 1.0f, 0.0f, false);
        hc2Var.k3 = staticLayout2;
        hc2Var.l3 = (int) staticLayout2.getLineWidth(0);
        if (arrayList != null) {
        }
        this.e = null;
        oreVar = null;
        f3 = hc2Var.l3 + (oreVar != null ? 0.0f : oreVar.c);
        if (f3 > maxNameWidth - pm.M(49.0f)) {
        }
        hc2Var.setMessageObjectInternal(z77Var);
        int M32 = pm.M(65.0f);
        int i72 = hc2Var.Gb;
        hc2Var.y0 = M32 + i72;
        if (hc2Var.L) {
        }
        q99Var.getClass();
        if (q99Var.p) {
        }
    }

    public final int y(int i) {
        if (i < ((String) this.f).length()) {
            return i;
        }
        return -1;
    }

    public final synchronized void z(final t25 t25Var, final long j) {
        if (this.b > 0) {
            ((pmf) this.e).f(new omf() { // from class: tt4
                @Override // omf
                public final void run() {
                    mo6 mo6Var = mo6.this;
                    ((s25) mo6Var.d).c((m25) mo6Var.c, t25Var, j);
                }
            }, true);
            this.b--;
        } else {
            ((ArrayDeque) this.f).add(new uye(t25Var, j));
        }
    }

    @Override // q25
    public final void E(t25 t25Var) {
    }

    @Override // j2a
    public final void e(yze yzeVar, y94 y94Var, mdf mdfVar) {
    }

    public mo6(int i, byte b) {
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
                this.f = new o6a(this, (byte) 16);
                this.b = i;
                break;
        }
    }

    public mo6(hc2 hc2Var) {
        this.a = (byte) 4;
        this.c = hc2Var;
    }

    public /* synthetic */ mo6() {
        this.a = (byte) 7;
    }

    public mo6(m25 m25Var, s25 s25Var, pmf pmfVar) {
        this.a = (byte) 6;
        this.c = m25Var;
        this.d = s25Var;
        this.e = pmfVar;
        this.f = new ArrayDeque();
    }

    public mo6(df9[] df9VarArr, r84[] r84VarArr, t8f t8fVar, dx4 dx4Var) {
        this.a = (byte) 1;
        a7i.f(df9VarArr.length == r84VarArr.length);
        this.c = df9VarArr;
        this.d = (r84[]) r84VarArr.clone();
        this.e = t8fVar;
        this.f = dx4Var;
        this.b = df9VarArr.length;
    }

    public mo6(int i, String str) {
        this.a = (byte) 5;
        this.e = new ArrayList();
        this.f = new xx3((Object) this, (byte) 19);
        this.b = i;
        this.d = sc4.i(i);
        this.c = new ad4(new lq3((byte) 27), str, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public mo6(String str) {
        this.a = (byte) 8;
        str.getClass();
        yq yqVar = new yq((byte) 7, (boolean) (0 == true ? 1 : 0));
        yqVar.c = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        yqVar.d = iArr;
        yqVar.b = -1;
        this.c = yqVar;
        this.e = new StringBuilder();
        this.f = str;
    }

    public mo6(kdf kdfVar, int i) {
        this.a = (byte) 10;
        this.f = kdfVar;
        this.c = new af1(5, new byte[5]);
        this.d = new SparseArray();
        this.e = new SparseIntArray();
        this.b = i;
    }

    public mo6(wpe wpeVar, upe[] upeVarArr) {
        this.a = (byte) 9;
        this.f = wpeVar;
        int length = upeVarArr.length;
        this.c = new upe[length];
        this.b = length - 1;
        int e = wpeVar.e() + 1;
        upe[][] upeVarArr2 = new upe[e][];
        int[] iArr = new int[e];
        for (upe upeVar : upeVarArr) {
            int i = upeVar.a.a;
            iArr[i] = iArr[i] + 1;
        }
        for (int i2 = 0; i2 < e; i2++) {
            upeVarArr2[i2] = new upe[iArr[i2]];
        }
        Arrays.fill(iArr, 0);
        for (upe upeVar2 : upeVarArr) {
            int i3 = upeVar2.a.a;
            upe[] upeVarArr3 = upeVarArr2[i3];
            int i4 = iArr[i3];
            iArr[i3] = i4 + 1;
            upeVarArr3[i4] = upeVar2;
        }
        this.d = upeVarArr2;
        this.e = new int[((wpe) this.f).e() + 1];
    }
}
