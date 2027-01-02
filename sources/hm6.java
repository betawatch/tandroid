// default package

import android.animation.ValueAnimator;
import android.content.Context;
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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hm6 implements u05, r79, zx9 {
    public static final hm6[] h = new hm6[4];
    public static final hm6[] n = new hm6[4];
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public hm6(int i, lm6 lm6Var) {
        long[] jArr;
        this.a = (byte) 0;
        this.e = new HashMap();
        this.f = new LruCache(48);
        this.b = i;
        this.c = lm6Var;
        byte b = 6;
        fm6 c = lm6Var.c(lm6Var.j().index, new l36(lm6Var, b));
        byte[] g = c.g((int) c.c, 0L);
        if (g.length < 16 || !"MAPINDEX".equals(new String(g, 0, 8, StandardCharsets.US_ASCII))) {
            ld6.o("bad map index");
            throw null;
        }
        int B = B(8, g);
        int B2 = B(12, g);
        if (B != 1 || B2 < 0 || (B2 << 3) + 16 > g.length) {
            ld6.o(b50.h(B, B2, "unsupported map index ", "/"));
            throw null;
        }
        this.d = new long[B2];
        int i2 = 0;
        while (true) {
            jArr = (long[]) this.d;
            if (i2 >= B2) {
                break;
            }
            int i3 = i2 << 3;
            jArr[i2] = (B(i3 + 16, g) & 4294967295L) | (B(i3 + 20, g) << 32);
            i2++;
        }
        Arrays.sort(jArr);
        fm6 c2 = lm6Var.c(lm6Var.j().style, new l36(lm6Var, b));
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

    public static int B(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static hm6 C(int i) {
        lm6 d = lm6.d(i);
        int h2 = d.h();
        hm6[] hm6VarArr = h;
        synchronized (hm6VarArr) {
            hm6 hm6Var = hm6VarArr[i];
            if (hm6Var != null && hm6Var.b == h2) {
                return hm6Var;
            }
            hm6 hm6Var2 = new hm6(h2, d);
            synchronized (hm6VarArr) {
                hm6VarArr[i] = hm6Var2;
            }
            return hm6Var2;
        }
    }

    public static void c(float f, float f2, float f3, float f4, int i, float[] fArr) {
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

    public static /* synthetic */ void s(hm6 hm6Var, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = hm6Var.b;
        }
        hm6Var.r(i, str, (i2 & 4) != 0 ? "" : "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
        throw null;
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
    public final void A(n57 n57Var, boolean z) {
        int min;
        float f;
        float f2;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ArrayList<ylc> arrayList;
        tre treVar;
        float f3;
        nb2 nb2Var = (nb2) this.c;
        int i2 = nb2Var.g6;
        b69 b69Var = nb2Var.R;
        nb2Var.B0(0);
        nb2Var.Q9 = false;
        nb2Var.aa = false;
        nb2Var.R1 = false;
        int i3 = 52;
        if (pm.S1()) {
            int S0 = pm.S0();
            if (nb2Var.f7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(S0 - pm.M(i3 + 50), pm.M(270.0f));
            nb2Var.j7 = min;
        } else {
            int parentWidth = nb2Var.getParentWidth();
            if (nb2Var.f7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(parentWidth - pm.M(i3 + 50), pm.M(270.0f));
            nb2Var.j7 = min;
        }
        nb2Var.d7 = min - pm.M(31.0f);
        int maxNameWidth = nb2Var.getMaxNameWidth() - pm.M(50.0f);
        if (maxNameWidth < 0) {
            maxNameWidth = pm.M(10.0f);
        }
        String format = md6.D0().o0().format(n57Var.k.date * 1000);
        b9c b9cVar = n57Var.k.action;
        if (b9cVar instanceof lbc) {
            lbc lbcVar = (lbc) b9cVar;
            ymc ymcVar = lbcVar.reason;
            z4 = ymcVar instanceof cnc;
            z3 = ymcVar instanceof zmc;
            f = 31.0f;
            z2 = lbcVar.video;
            i = lbcVar.duration;
            f2 = 50.0f;
        } else {
            f = 31.0f;
            if (b9cVar instanceof bac) {
                bac bacVar = (bac) b9cVar;
                z4 = bacVar.missed;
                z3 = !bacVar.active;
                boolean z5 = bacVar.video;
                f2 = 50.0f;
                int i4 = bacVar.duration;
                arrayList = bacVar.other_participants;
                z2 = z5;
                i = i4;
                String M0 = !(b9cVar instanceof bac) ? n57Var.c4() ? md6.M0(2131751749, null) : z4 ? md6.M0(2131751753, null) : md6.M0(2131751754, null) : n57Var.c4() ? z4 ? z2 ? md6.M0(2131752551, null) : md6.M0(2131752558, null) : z2 ? md6.M0(2131752552, null) : md6.M0(2131752559, null) : z4 ? z2 ? md6.M0(2131752553, null) : md6.M0(2131752560, null) : z3 ? z2 ? md6.M0(2131752554, null) : md6.M0(2131752561, null) : z2 ? md6.M0(2131752556, null) : md6.M0(2131752563, null);
                if (i > 0) {
                    format = format + ", " + md6.o(i);
                }
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(M0, eve.I2, maxNameWidth, truncateAt);
                TextPaint textPaint = eve.I2;
                int M = pm.M(2.0f) + maxNameWidth;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                nb2Var.r2 = new StaticLayout(ellipsize, textPaint, M, alignment, 1.0f, 0.0f, false);
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(format, eve.M2, maxNameWidth - pm.M(19.0f), truncateAt), eve.M2, pm.M(2.0f) + maxNameWidth, alignment, 1.0f, 0.0f, false);
                nb2Var.k3 = staticLayout;
                nb2Var.l3 = (int) staticLayout.getLineWidth(0);
                if (arrayList != null || arrayList.size() <= 0) {
                    this.e = null;
                    treVar = null;
                } else {
                    if (((be0) this.d) == null) {
                        be0 be0Var = new be0(nb2Var, false);
                        this.d = be0Var;
                        be0Var.s = pm.M(14.0f);
                        ((be0) this.d).h(pm.M(18.0f));
                        ((be0) this.d).p = pm.M(f2);
                        ((be0) this.d).o = pm.M(16.0f);
                        if (nb2Var.R0) {
                            ((be0) this.d).e();
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.add(Long.valueOf(n57.E0(nb2Var.W5.k)));
                    if (nb2Var.W5.c4()) {
                        hashSet.add(Long.valueOf(yhf.h(i2).e()));
                    }
                    for (int i5 = 0; i5 < Math.min(3, arrayList.size()); i5++) {
                        hashSet.add(Long.valueOf(pth.n(arrayList.get(i5))));
                    }
                    int min2 = Math.min(3, hashSet.size());
                    ((be0) this.d).i(min2);
                    Iterator it = hashSet.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        ((be0) this.d).j(i6, i2, rd7.w1(i2).f2(((Long) it.next()).longValue()));
                        i6++;
                        if (i6 >= min2) {
                            break;
                        }
                    }
                    ((be0) this.d).a(false, true);
                    tre treVar2 = new tre(md6.H(',', "ConferenceCallOther", hashSet.size()), 13.0f, null);
                    this.e = treVar2;
                    treVar = treVar2;
                }
                f3 = nb2Var.l3 + (treVar != null ? 0.0f : treVar.c);
                if (f3 > maxNameWidth - pm.M(49.0f)) {
                    int M2 = nb2Var.j7 + ((int) (f3 - (maxNameWidth - pm.M(49.0f))));
                    nb2Var.j7 = M2;
                    nb2Var.d7 = M2 - pm.M(f);
                }
                nb2Var.setMessageObjectInternal(n57Var);
                int M3 = pm.M(65.0f);
                int i7 = nb2Var.Gb;
                nb2Var.y0 = M3 + i7;
                if (nb2Var.L) {
                    nb2Var.Gb = i7 - pm.M(1.0f);
                }
                b69Var.getClass();
                if (b69Var.p) {
                    b69Var.o(nb2Var.j7 - pm.M(32.0f), 3);
                    b69Var.n = b69Var.m;
                    if ((nb2Var.j7 - pm.M(32.0f)) - b69Var.r < f3) {
                        b69Var.n = pm.M(12.0f) + b69Var.n;
                        b69Var.k += -pm.M(12.0f);
                    }
                    nb2Var.y0 = pm.M(6.0f) + b69Var.n + nb2Var.y0;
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
        if (!(b9cVar instanceof bac)) {
        }
        if (i > 0) {
        }
        TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
        CharSequence ellipsize2 = TextUtils.ellipsize(M0, eve.I2, maxNameWidth, truncateAt2);
        TextPaint textPaint2 = eve.I2;
        int M4 = pm.M(2.0f) + maxNameWidth;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        nb2Var.r2 = new StaticLayout(ellipsize2, textPaint2, M4, alignment2, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(format, eve.M2, maxNameWidth - pm.M(19.0f), truncateAt2), eve.M2, pm.M(2.0f) + maxNameWidth, alignment2, 1.0f, 0.0f, false);
        nb2Var.k3 = staticLayout2;
        nb2Var.l3 = (int) staticLayout2.getLineWidth(0);
        if (arrayList != null) {
        }
        this.e = null;
        treVar = null;
        f3 = nb2Var.l3 + (treVar != null ? 0.0f : treVar.c);
        if (f3 > maxNameWidth - pm.M(49.0f)) {
        }
        nb2Var.setMessageObjectInternal(n57Var);
        int M32 = pm.M(65.0f);
        int i72 = nb2Var.Gb;
        nb2Var.y0 = M32 + i72;
        if (nb2Var.L) {
        }
        b69Var.getClass();
        if (b69Var.p) {
        }
    }

    public final int D(int i) {
        if (i < ((String) this.f).length()) {
            return i;
        }
        return -1;
    }

    public final synchronized void E(final x05 x05Var, final long j) {
        if (this.b > 0) {
            ((pmf) this.e).f(new omf() { // from class: zr4
                @Override // omf
                public final void run() {
                    hm6 hm6Var = hm6.this;
                    ((w05) hm6Var.d).c((q05) hm6Var.c, x05Var, j);
                }
            }, true);
            this.b--;
        } else {
            ((ArrayDeque) this.f).add(new yye(x05Var, j));
        }
    }

    public final void F(int i, int i2) {
        int[] iArr = (int[]) this.f;
        int i3 = i << 2;
        iArr[i3] = i2;
        iArr[i3 + 1] = i2;
        iArr[i3 + 2] = i2;
        iArr[i3 + 3] = i2;
    }

    public final synchronized void G() {
        if (((ArrayDeque) this.f).isEmpty()) {
            pmf pmfVar = (pmf) this.e;
            w05 w05Var = (w05) this.d;
            Objects.requireNonNull(w05Var);
            pmfVar.f(new cf1(w05Var, (byte) 1), true);
        } else {
            ((ArrayDeque) this.f).add(new yye(x05.e, Long.MIN_VALUE));
        }
    }

    public final int H() {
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

    public final boolean I() {
        int H = H();
        String str = (String) this.f;
        if (H >= str.length() || H == -1 || str.charAt(H) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    public final void J(char c) {
        int i = this.b;
        if (i > 0 && c == '\"') {
            try {
                this.b = i - 1;
                String p = p();
                this.b = i;
                if (mt5.a(p, "null")) {
                    r(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        t(yyg.a(c), true);
        throw null;
    }

    public final void K(int i) {
        int[] iArr = (int[]) this.e;
        if (iArr[i] != 0) {
            return;
        }
        iArr[i] = 1;
        for (zpe zpeVar : ((zpe[][]) this.d)[i]) {
            K(zpeVar.a.b);
            zpe[] zpeVarArr = (zpe[]) this.c;
            int i2 = this.b;
            this.b = i2 - 1;
            zpeVarArr[i2] = zpeVar;
        }
        iArr[i] = 2;
    }

    @Override // u05
    public final synchronized void N() {
        this.b = 0;
        ((ArrayDeque) this.f).clear();
    }

    @Override // zx9
    public final void a(r18 r18Var) {
        c0f c0fVar;
        c0f c0fVar2;
        SparseArray sparseArray;
        int i;
        ue1 ue1Var;
        int i2;
        int i3;
        c0f c0fVar3;
        SparseArray sparseArray2 = (SparseArray) this.d;
        SparseIntArray sparseIntArray = (SparseIntArray) this.e;
        ue1 ue1Var2 = (ue1) this.c;
        jdf jdfVar = (jdf) this.f;
        SparseArray sparseArray3 = jdfVar.h;
        SparseBooleanArray sparseBooleanArray = jdfVar.i;
        pe peVar = jdfVar.f;
        List list = jdfVar.c;
        byte b = jdfVar.a;
        if (r18Var.A() == 2) {
            if (b == 1 || b == 2 || jdfVar.n == 1) {
                c0fVar = (c0f) list.get(0);
            } else {
                c0fVar = new c0f(((c0f) list.get(0)).d());
                list.add(c0fVar);
            }
            if ((r18Var.A() & 128) != 0) {
                r18Var.O(1);
                int H = r18Var.H();
                r18Var.O(3);
                r18Var.k(0, 2, ue1Var2.b);
                ue1Var2.l(0);
                ue1Var2.n(3);
                jdfVar.t = ue1Var2.f(13);
                r18Var.k(0, 2, ue1Var2.b);
                ue1Var2.l(0);
                ue1Var2.n(4);
                r18Var.O(ue1Var2.f(12));
                if (b == 2 && jdfVar.r == null) {
                    mdf G = peVar.G(21, new iz8(21, null, 0, null, ojf.b));
                    jdfVar.r = G;
                    if (G != null) {
                        G.e(c0fVar, jdfVar.m, new ldf(H, 21, TLObject.FLAG_13));
                    }
                }
                sparseArray2.clear();
                sparseIntArray.clear();
                int a = r18Var.a();
                while (a > 0) {
                    r18Var.k(0, 5, ue1Var2.b);
                    ue1Var2.l(0);
                    int f = ue1Var2.f(8);
                    ue1Var2.n(3);
                    int f2 = ue1Var2.f(13);
                    ue1Var2.n(4);
                    int f3 = ue1Var2.f(12);
                    int i4 = r18Var.b;
                    int i5 = i4 + f3;
                    int i6 = -1;
                    String str = null;
                    ArrayList arrayList = null;
                    int i7 = 0;
                    int i8 = a;
                    while (true) {
                        if (r18Var.b >= i5) {
                            ue1Var = ue1Var2;
                            break;
                        }
                        int A = r18Var.A();
                        ue1Var = ue1Var2;
                        int A2 = r18Var.b + r18Var.A();
                        if (A2 > i5) {
                            break;
                        }
                        SparseArray sparseArray4 = sparseArray3;
                        if (A == 5) {
                            long C = r18Var.C();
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
                            c0fVar3 = c0fVar;
                        } else if (A == 106) {
                            i2 = A2;
                            i3 = H;
                            c0fVar3 = c0fVar;
                            i6 = 129;
                        } else if (A == 122) {
                            i3 = H;
                            c0fVar3 = c0fVar;
                            i6 = 135;
                            i2 = A2;
                        } else {
                            if (A == 127) {
                                int A3 = r18Var.A();
                                if (A3 != 21) {
                                    if (A3 == 14) {
                                        i6 = 136;
                                    } else if (A3 == 33) {
                                        i6 = jq7.U1;
                                    }
                                }
                                i6 = 172;
                            } else if (A == 123) {
                                i6 = 138;
                            } else if (A == 10) {
                                str = r18Var.y(3, StandardCharsets.UTF_8).trim();
                                i2 = A2;
                                i7 = r18Var.A();
                                i3 = H;
                                c0fVar3 = c0fVar;
                            } else if (A == 89) {
                                ArrayList arrayList2 = new ArrayList();
                                while (r18Var.b < A2) {
                                    String trim = r18Var.y(3, StandardCharsets.UTF_8).trim();
                                    r18Var.A();
                                    c0f c0fVar4 = c0fVar;
                                    byte[] bArr = new byte[4];
                                    r18Var.k(0, 4, bArr);
                                    arrayList2.add(new kdf(trim, bArr));
                                    c0fVar = c0fVar4;
                                    A2 = A2;
                                    H = H;
                                }
                                i2 = A2;
                                i3 = H;
                                c0fVar3 = c0fVar;
                                arrayList = arrayList2;
                                i6 = 89;
                            } else {
                                i2 = A2;
                                i3 = H;
                                c0fVar3 = c0fVar;
                                if (A == 111) {
                                    i6 = 257;
                                }
                            }
                            i2 = A2;
                            i3 = H;
                            c0fVar3 = c0fVar;
                        }
                        r18Var.O(i2 - r18Var.b);
                        c0fVar = c0fVar3;
                        ue1Var2 = ue1Var;
                        sparseArray3 = sparseArray4;
                        H = i3;
                    }
                    SparseArray sparseArray5 = sparseArray3;
                    int i9 = H;
                    c0f c0fVar5 = c0fVar;
                    r18Var.N(i5);
                    iz8 iz8Var = new iz8(i6, str, i7, arrayList, Arrays.copyOfRange(r18Var.a, i4, i5));
                    if (f == 6 || f == 5) {
                        f = i6;
                    }
                    int i10 = i8 - (f3 + 5);
                    int i11 = b == 2 ? f : f2;
                    if (!sparseBooleanArray.get(i11)) {
                        mdf G2 = (b == 2 && f == 21) ? jdfVar.r : peVar.G(f, iz8Var);
                        if (b != 2 || f2 < sparseIntArray.get(i11, TLObject.FLAG_13)) {
                            sparseIntArray.put(i11, f2);
                            sparseArray2.put(i11, G2);
                        }
                    }
                    a = i10;
                    c0fVar = c0fVar5;
                    ue1Var2 = ue1Var;
                    sparseArray3 = sparseArray5;
                    H = i9;
                }
                SparseArray sparseArray6 = sparseArray3;
                int i12 = H;
                c0f c0fVar6 = c0fVar;
                int size = sparseIntArray.size();
                int i13 = 0;
                while (i13 < size) {
                    int keyAt = sparseIntArray.keyAt(i13);
                    int valueAt = sparseIntArray.valueAt(i13);
                    sparseBooleanArray.put(keyAt, true);
                    jdfVar.j.put(valueAt, true);
                    mdf mdfVar = (mdf) sparseArray2.valueAt(i13);
                    if (mdfVar != null) {
                        if (mdfVar != jdfVar.r) {
                            i = i12;
                            c0fVar2 = c0fVar6;
                            mdfVar.e(c0fVar2, jdfVar.m, new ldf(i, keyAt, TLObject.FLAG_13));
                        } else {
                            c0fVar2 = c0fVar6;
                            i = i12;
                        }
                        sparseArray = sparseArray6;
                        sparseArray.put(valueAt, mdfVar);
                    } else {
                        c0fVar2 = c0fVar6;
                        sparseArray = sparseArray6;
                        i = i12;
                    }
                    i13++;
                    sparseArray6 = sparseArray;
                    i12 = i;
                    c0fVar6 = c0fVar2;
                }
                SparseArray sparseArray7 = sparseArray6;
                if (b == 2) {
                    if (jdfVar.o) {
                        return;
                    }
                    jdfVar.m.J0();
                    jdfVar.n = 0;
                    jdfVar.o = true;
                    return;
                }
                sparseArray7.remove(this.b);
                int i14 = b == 1 ? 0 : jdfVar.n - 1;
                jdfVar.n = i14;
                if (i14 == 0) {
                    jdfVar.m.J0();
                    jdfVar.o = true;
                }
            }
        }
    }

    public final int b(int i, CharSequence charSequence) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.e).append((char) (v(i + 3, charSequence) + (v(i, charSequence) << 12) + (v(i + 1, charSequence) << 8) + (v(i + 2, charSequence) << 4)));
            return i2;
        }
        this.b = i;
        if (i2 < charSequence.length()) {
            return b(this.b, charSequence);
        }
        s(this, "Unexpected EOF during unicode escape", 0, 6);
        throw null;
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

    public final void f(a89 a89Var) {
        x9d x9dVar;
        wq9 wq9Var = (wq9) this.f;
        LongSparseLongArray longSparseLongArray = (LongSparseLongArray) this.c;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.clear();
        for (int i = 0; i < a89Var.getChildCount(); i++) {
            View childAt = a89Var.getChildAt(i);
            long dialogId = childAt instanceof fg3 ? ((fg3) childAt).getDialogId() : childAt instanceof vhf ? ((vhf) childAt).getDialogId() : 0L;
            int i2 = this.b;
            if (dialogId > 0) {
                w8d b2 = rd7.w1(i2).b2(Long.valueOf(dialogId));
                if (b2 != null && !b2.bot && !b2.self && !b2.contact && (x9dVar = b2.status) != null && !(x9dVar instanceof y9d) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            } else {
                jlb O0 = rd7.w1(i2).O0(Long.valueOf(-dialogId));
                if (lc2.T(O0) && !lc2.p0(O0) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ((ArrayList) this.e).addAll(arrayList);
        pm.r(wq9Var);
        pm.i3(wq9Var, 300L);
    }

    @Override // r79
    public final boolean g(float f, float f2, int i, View view) {
        d1a d1aVar = (d1a) this.f;
        int i2 = d1aVar.c0;
        int i3 = this.b;
        if (i3 != 11 && i3 != 13 && d1aVar.l1 && (view instanceof n0a)) {
            if (i3 == 1 || i3 == 8) {
                d1aVar.j();
                try {
                    d1aVar.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                n0a n0aVar = (n0a) view;
                if (!n0aVar.r && !yhf.h(i2).p()) {
                    pn pnVar = n0aVar.e;
                    dsb dsbVar = pnVar.document;
                    if (dsbVar == null) {
                        dsbVar = en.e(i2, pnVar.documentId);
                    }
                    d1aVar.n(n0aVar, Long.valueOf(n0aVar.e.documentId), dsbVar, n0aVar.s, null);
                    return true;
                }
                d1aVar.W0 = n0aVar;
                d1aVar.Y0 = 0.0f;
                d1aVar.X0 = false;
                if (n0aVar.r) {
                    d1aVar.setBigReactionAnimatedEmoji(null);
                    tfb tfbVar = (tfb) ut6.e0(i2).r.get(d1aVar.W0.x.f);
                    if (tfbVar != null) {
                        d1aVar.Z0.X(vo5.b(tfbVar.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", d1aVar.W0.x, 0);
                    }
                } else {
                    d1aVar.setBigReactionAnimatedEmoji(new en(4, i2, d1aVar.W0.e.documentId));
                }
                d1aVar.l0.invalidate();
                d1aVar.k();
                return true;
            }
            n0a n0aVar2 = (n0a) view;
            if (n0aVar2.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                vz9 vz9Var = new vz9(this, (Context) this.c, d1aVar.Y1, d1aVar, n0aVar2, (ave) this.d, view, n0aVar2.s);
                d1aVar.b1 = vz9Var;
                vz9Var.show();
                try {
                    view.performHapticFeedback(0, 1);
                } catch (Exception unused2) {
                }
                return true;
            }
        }
        return false;
    }

    @Override // r79
    public final void h() {
        d1a d1aVar = (d1a) this.f;
        if (d1aVar.W0 != null) {
            d1aVar.X0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(d1aVar.Y0, 0.0f);
            ofFloat.addUpdateListener(new vx9(this, (byte) 1));
            ofFloat.addListener(new yp8((Object) this, (byte) 19));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(q33.f);
            ofFloat.start();
        }
    }

    public final void i(int i, String str) {
        String str2 = (String) this.f;
        if (str2.length() - i < str.length()) {
            s(this, "Unexpected end of boolean literal", 0, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                s(this, "Expected valid boolean literal prefix, but had '" + p() + '\'', 0, 6);
                throw null;
            }
        }
        this.b = str.length() + i;
    }

    @Override // u05
    public final synchronized void j() {
        yye yyeVar = (yye) ((ArrayDeque) this.f).poll();
        byte b = 1;
        if (yyeVar == null) {
            this.b++;
            return;
        }
        ((pmf) this.e).f(new bf1(this, yyeVar, (byte) 4), true);
        yye yyeVar2 = (yye) ((ArrayDeque) this.f).peek();
        if (yyeVar2 != null && yyeVar2.b == Long.MIN_VALUE) {
            pmf pmfVar = (pmf) this.e;
            w05 w05Var = (w05) this.d;
            Objects.requireNonNull(w05Var);
            pmfVar.f(new cf1(w05Var, b), true);
            ((ArrayDeque) this.f).remove();
        }
    }

    public final String k() {
        String str;
        StringBuilder sb = (StringBuilder) this.e;
        String str2 = (String) this.f;
        l('\"');
        int i = this.b;
        int g = qab.g(str2, '\"', i, 4);
        if (g == -1) {
            p();
            t((byte) 1, false);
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
                        int D = D(i2 + 1);
                        if (D == -1) {
                            s(this, "Expected escape sequence to continue, got EOF", 0, 6);
                            throw null;
                        }
                        int i4 = D + 1;
                        char charAt2 = str2.charAt(D);
                        if (charAt2 == 'u') {
                            i4 = b(i4, str2);
                        } else {
                            char c = charAt2 < 'u' ? nk1.a[charAt2] : (char) 0;
                            if (c == 0) {
                                s(this, "Invalid escaped char '" + charAt2 + '\'', 0, 6);
                                throw null;
                            }
                            sb.append(c);
                        }
                        i3 = D(i4);
                        if (i3 == -1) {
                            s(this, "Unexpected EOF", i3, 4);
                            throw null;
                        }
                    } else {
                        i2++;
                        if (i2 >= str2.length()) {
                            sb.append((CharSequence) str2, i3, i2);
                            i3 = D(i2);
                            if (i3 == -1) {
                                s(this, "Unexpected EOF", i3, 4);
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

    public final void l(char c) {
        int i = this.b;
        if (i == -1) {
            J(c);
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
                J(c);
                throw null;
            }
            i = i2;
        }
        this.b = -1;
        J(c);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0178, code lost:
    
        if (r10 == Long.MIN_VALUE) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x017b, code lost:
    
        return -r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x017c, code lost:
    
        s(r24, "Numeric value overflow", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0180, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x014d, code lost:
    
        s(r24, "Can't convert " + r1 + " to Long", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0164, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0165, code lost:
    
        s(r24, "Numeric value overflow", 0, 6);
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
    
        throw new kp2();
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0170, code lost:
    
        r10 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0181, code lost:
    
        s(r24, "Expected numeric literal", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0187, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x00f8, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00dc, code lost:
    
        s(r24, "Unexpected symbol '" + r5 + "' in numeric literal", 0, 6);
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
    
        s(r24, "Expected closing quotation mark", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0116, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0117, code lost:
    
        s(r24, "EOF", 0, 6);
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
    public final long n() {
        boolean z;
        int D = D(H());
        String str = (String) this.f;
        int i = 6;
        if (D >= str.length() || D == -1) {
            s(this, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(D) == '\"') {
            D++;
            if (D == str.length()) {
                s(this, "EOF", 0, 6);
                throw null;
            }
            z = true;
        } else {
            z = false;
        }
        int i2 = D;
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
                    if (i2 == D) {
                        s(this, "Unexpected symbol '-' in numeric literal", 0, 6);
                        throw null;
                    }
                    i2++;
                    z2 = false;
                } else if (charAt != '+' || !z3) {
                    if (charAt != '-') {
                        if (yyg.a(charAt) != 0) {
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
                                s(this, "Numeric value overflow", 0, 6);
                                throw null;
                            }
                        }
                    } else {
                        if (i2 != D) {
                            s(this, "Unexpected symbol '-' in numeric literal", 0, 6);
                            throw null;
                        }
                        i2++;
                        j2 = j4;
                        i = 6;
                        z4 = true;
                    }
                } else {
                    if (i2 == D) {
                        s(this, "Unexpected symbol '+' in numeric literal", 0, 6);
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
                if (i2 == D) {
                    s(this, "Unexpected symbol " + charAt + " in numeric literal", 0, i);
                    throw null;
                }
                i2++;
                j2 = j4;
                z2 = true;
                z3 = true;
            }
        }
    }

    public final String o() {
        String str = (String) this.d;
        if (str == null) {
            return k();
        }
        str.getClass();
        this.d = null;
        return str;
    }

    public final String p() {
        String str;
        StringBuilder sb = (StringBuilder) this.e;
        String str2 = (String) this.f;
        String str3 = (String) this.d;
        if (str3 != null) {
            str3.getClass();
            this.d = null;
            return str3;
        }
        int H = H();
        if (H >= str2.length() || H == -1) {
            s(this, "EOF", H, 4);
            throw null;
        }
        byte a = yyg.a(str2.charAt(H));
        if (a == 1) {
            return o();
        }
        if (a != 0) {
            s(this, "Expected beginning of the string, but got " + str2.charAt(H), 0, 6);
            throw null;
        }
        boolean z = false;
        while (yyg.a(str2.charAt(H)) == 0) {
            H++;
            if (H >= str2.length()) {
                sb.append((CharSequence) str2, this.b, H);
                int D = D(H);
                if (D == -1) {
                    this.b = H;
                    sb.append((CharSequence) str2, 0, 0);
                    String sb2 = sb.toString();
                    sb.setLength(0);
                    return sb2;
                }
                H = D;
                z = true;
            }
        }
        int i = this.b;
        if (z) {
            sb.append((CharSequence) str2, i, H);
            String sb3 = sb.toString();
            sb.setLength(0);
            str = sb3;
        } else {
            str = str2.subSequence(i, H).toString();
        }
        this.b = H;
        return str;
    }

    public final void q(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        StaticLayout staticLayout;
        nb2 nb2Var = (nb2) this.c;
        boolean X4 = nb2Var.W5.X4();
        n57 n57Var = nb2Var.W5;
        if (n57Var.k.action instanceof bac) {
            drawable = n57Var.c4() ? eve.I4 : eve.J4;
            if (((Drawable) this.f) == null) {
                this.f = nb2Var.getContext().getResources().getDrawable(nb2Var.W5.X4() ? R.drawable.filled_video_group : R.drawable.filled_calls_users).mutate();
            }
            int u0 = eve.u0(nb2Var.W5.c4() ? eve.Gb : eve.od, nb2Var.Dc);
            if (this.b != u0) {
                Drawable drawable3 = (Drawable) this.f;
                this.b = u0;
                drawable3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = (Drawable) this.f;
        } else if (n57Var.c4()) {
            drawable = eve.I4;
            if (nb2Var.W5.X4()) {
                nb2Var.M2();
                drawable2 = nb2Var.i2("drawableMsgOutCallVideo");
            } else {
                drawable2 = nb2Var.i2(nb2Var.M2() ? "drawableMsgOutCallAudioSelected" : "drawableMsgOutCallAudio");
            }
        } else {
            ymc ymcVar = nb2Var.W5.k.action.reason;
            drawable = ((ymcVar instanceof cnc) || (ymcVar instanceof zmc)) ? eve.J4 : eve.K4;
            drawable2 = nb2Var.M2() ? eve.B4[X4 ? 1 : 0] : eve.A4[X4 ? 1 : 0];
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (nb2Var.W5.c4()) {
            eve.I2.setColor(eve.u0(eve.Qc, nb2Var.Dc));
            eve.M2.setColor(eve.u0(nb2Var.M2() ? eve.Yb : eve.dc, nb2Var.Dc));
        } else {
            eve.I2.setColor(eve.u0(eve.Pc, nb2Var.Dc));
            eve.M2.setColor(eve.u0(nb2Var.M2() ? eve.Zd : eve.Yd, nb2Var.Dc));
        }
        nb2Var.oa = true;
        int M = nb2Var.W5.c4() ? pm.M(16.0f) + (nb2Var.l7 - nb2Var.j7) : nb2Var.q3() ? pm.M(74.0f) : pm.M(25.0f);
        nb2Var.Y3 = M;
        if (md6.a0) {
            M = s98.u(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i = M;
        if (nb2Var.r2 != null) {
            canvas.save();
            canvas.translate(i, pm.M(12.0f) + nb2Var.Gb);
            nb2Var.r2.draw(canvas);
            canvas.restore();
        }
        if (nb2Var.k3 != null) {
            canvas.save();
            canvas.translate(pm.M(md6.a0 ? -19.0f : 19.0f) + i, pm.M(37.0f) + nb2Var.Gb);
            nb2Var.k3.draw(canvas);
            canvas.restore();
        }
        if (((tre) this.e) != null && ((be0) this.d) != null) {
            canvas.save();
            canvas.translate(pm.M(6.0f) + pm.M(md6.a0 ? -19.0f : 19.0f) + i + nb2Var.l3, pm.M(36.0f) + nb2Var.Gb);
            ((be0) this.d).g(canvas);
            canvas.translate(((be0) this.d).A + pm.M(5.0f), pm.M(8.0f));
            ((tre) this.e).c(0.0f, 0.0f, 1.0f, eve.M2.getColor(), canvas);
            canvas.restore();
        }
        ah0.q((i + ((!md6.a0 || (staticLayout = nb2Var.k3) == null) ? 0 : staticLayout.getWidth() - drawable4.getIntrinsicWidth())) - pm.M(1.0f), pm.M(37.0f) + nb2Var.Gb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = nb2Var.M2[0];
        if (drawable6 != null && nb2Var.O2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = nb2Var.I;
        boolean z2 = nb2Var.H;
        if (z) {
            if (z2) {
                nb2Var.Z3 = pm.M(18.0f);
            } else {
                nb2Var.Z3 = pm.M(19.0f);
            }
        } else if (z2) {
            nb2Var.Z3 = pm.M(17.0f);
        } else {
            nb2Var.Z3 = pm.M(18.5f);
        }
        ah0.q(pm.M(!X4 ? 1 : 0) + nb2Var.Y3 + (md6.a0 ? 0 : nb2Var.j7 - pm.M(70.0f)), nb2Var.Z3, drawable5);
        drawable5.draw(canvas);
    }

    public final void r(int i, String str, String str2) {
        str2.getClass();
        String concat = str2.length() == 0 ? "" : "\n".concat(str2);
        StringBuilder l = b50.l(str, " at path: ");
        l.append(((yq) this.c).v());
        l.append(concat);
        String sb = l.toString();
        String str3 = (String) this.f;
        str3.getClass();
        String str4 = sb + "\nJSON input: " + ((Object) t1i.b(i, str3));
        if (i >= 0) {
            str4 = "Unexpected JSON token at offset " + i + ": " + str4;
        }
        throw new gy5(str4);
    }

    public final void t(byte b, boolean z) {
        String str = (String) this.f;
        String str2 = b == 1 ? "quotation mark '\"'" : b == 2 ? "string escape sequence '\\'" : b == 4 ? "comma ','" : b == 5 ? "colon ':'" : b == 6 ? "start of the object '{'" : b == 7 ? "end of the object '}'" : b == 8 ? "start of the array '['" : b == 9 ? "end of the array ']'" : b == 10 ? "end of the input" : b == Byte.MAX_VALUE ? "invalid token" : "valid token";
        int i = this.b;
        int i2 = z ? i - 1 : i;
        s(this, b50.j("Expected ", str2, ", but had '", (i == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' instead"), i2, 4);
        throw null;
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                StringBuilder sb = new StringBuilder(jq7.d3);
                sb.append("<<\n mode: ");
                sb.append((oh7) this.c);
                sb.append("\n ecLevel: ");
                sb.append((g44) this.d);
                sb.append("\n version: ");
                sb.append((hlf) this.e);
                sb.append("\n maskPattern: ");
                sb.append(this.b);
                if (((wz0) this.f) == null) {
                    sb.append("\n matrix: null\n");
                } else {
                    sb.append("\n matrix:\n");
                    sb.append((wz0) this.f);
                }
                sb.append(">>\n");
                return sb.toString();
            case 8:
            default:
                return super.toString();
            case 9:
                StringBuilder sb2 = new StringBuilder("JsonReader(source='");
                sb2.append(this.f);
                sb2.append("', currentPosition=");
                sb2.append(this.b);
                sb2.append(')');
                return sb2.toString();
        }
    }

    public final void u() {
        LinkedHashMap linkedHashMap;
        HashMap hashMap;
        pm.r((mw3) this.f);
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        int i = 0;
        ab4.a(ab4.k.n0(0, 0, elapsedRealtime, true));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            eb4 eb4Var = (eb4) obj;
            r2c j = ab4.j(this.b, eb4Var.c, 0L, eb4Var.a, eb4Var.b);
            if (j != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(eb4Var.c);
                sb.append(j instanceof u2c ? "/" + eb4Var.a + ":" + eb4Var.b : "");
                String sb2 = sb.toString();
                if (!linkedHashMap2.containsKey(sb2)) {
                    linkedHashMap2.put(sb2, new ArrayList());
                }
                ((ArrayList) linkedHashMap2.get(sb2)).add(eb4Var);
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
                dee deeVar = new dee();
                deeVar.metrics = new ArrayList<>();
                deeVar.peer = (r2c) hashMap2.get(str);
                deeVar.metrics = new ArrayList<>();
                for (eb4 eb4Var2 : (List) obj2) {
                    c2c c2cVar = new c2c();
                    int i6 = eb4Var2.e;
                    bb4 bb4Var = eb4Var2.j;
                    c2cVar.msg_id = i6;
                    Iterator it2 = it;
                    c2cVar.view_id = eb4Var2.d;
                    c2cVar.time_in_view_ms = eb4Var2.f;
                    c2cVar.active_time_in_view_ms = eb4Var2.g;
                    c2cVar.height_to_viewport_ratio_permille = eb4Var2.h;
                    c2cVar.seen_range_ratio_permille = eb4Var2.i;
                    c2cVar.flags = 24;
                    c2cVar.surface = eb4Var2.k;
                    c2cVar.event_time = eb4Var2.l;
                    if (bb4Var != null) {
                        String str2 = bb4Var.c;
                        int i7 = str2 != null ? 4 : 0;
                        Long l = bb4Var.a;
                        c2cVar.flags = 24 | i7 | (l != null ? 3 : 0);
                        long longValue = l != null ? l.longValue() : 0L;
                        linkedHashMap = linkedHashMap2;
                        hashMap = hashMap2;
                        c2cVar.recommendation_id = longValue;
                        c2cVar.recommendation_rank = bb4Var.b;
                        c2cVar.recommendation_role = str2;
                    } else {
                        linkedHashMap = linkedHashMap2;
                        hashMap = hashMap2;
                    }
                    deeVar.metrics.add(c2cVar);
                    linkedHashMap2 = linkedHashMap;
                    hashMap2 = hashMap;
                    it = it2;
                }
                ab4.k((String) this.d, this.b, deeVar, new gf1((byte) 2), elapsedRealtime + 3600);
                linkedHashMap2 = linkedHashMap2;
                hashMap2 = hashMap2;
                it = it;
            }
            i = 0;
        }
    }

    public final int v(int i, CharSequence charSequence) {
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
        s(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, 6);
        throw null;
    }

    public final byte[] w(int i, int i2, int i3) {
        long j;
        cy7 cy7Var;
        int i4 = i;
        while (true) {
            if (i4 < 0) {
                j = -1;
                break;
            }
            int i5 = i - i4;
            j = cy7.e(i4, i2 >> i5, i3 >> i5);
            if (Arrays.binarySearch((long[]) this.d, j) >= 0) {
                break;
            }
            i4--;
        }
        if (j < 0) {
            return null;
        }
        synchronized (((LruCache) this.f)) {
            cy7Var = (cy7) ((LruCache) this.f).get(Long.valueOf(j));
            if (cy7Var == null) {
                cy7Var = new cy7(((lm6) this.c).e(j));
                synchronized (((LruCache) this.f)) {
                    ((LruCache) this.f).put(Long.valueOf(j), cy7Var);
                }
            }
        }
        return cy7Var.a(i, i2, i3);
    }

    public final boolean x(hm6 hm6Var, int i) {
        return Objects.equals(((kb9[]) this.c)[i], ((kb9[]) hm6Var.c)[i]) && Objects.equals(((z64[]) this.d)[i], ((z64[]) hm6Var.d)[i]);
    }

    public final boolean z(int i) {
        return ((kb9[]) this.c)[i] != null;
    }

    @Override // r79
    public final void m(float f) {
    }

    @Override // u05
    public final void y(x05 x05Var) {
    }

    @Override // zx9
    public final void e(c0f c0fVar, g84 g84Var, ldf ldfVar) {
    }

    public hm6(int i, byte b) {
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
                this.f = new wq9(this, (byte) 20);
                this.b = i;
                break;
        }
    }

    public hm6(nb2 nb2Var) {
        this.a = (byte) 4;
        this.c = nb2Var;
    }

    public /* synthetic */ hm6() {
        this.a = (byte) 7;
    }

    public hm6(q05 q05Var, w05 w05Var, pmf pmfVar) {
        this.a = (byte) 6;
        this.c = q05Var;
        this.d = w05Var;
        this.e = pmfVar;
        this.f = new ArrayDeque();
    }

    public hm6(kb9[] kb9VarArr, z64[] z64VarArr, w8f w8fVar, jv4 jv4Var) {
        this.a = (byte) 1;
        d7i.f(kb9VarArr.length == z64VarArr.length);
        this.c = kb9VarArr;
        this.d = (z64[]) z64VarArr.clone();
        this.e = w8fVar;
        this.f = jv4Var;
        this.b = kb9VarArr.length;
    }

    public hm6(int i, String str) {
        this.a = (byte) 5;
        this.e = new ArrayList();
        this.f = new mw3((Object) this, (byte) 19);
        this.b = i;
        this.d = ab4.i(i);
        this.c = new hb4(new cp3((byte) 27), str, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public hm6(String str) {
        this.a = (byte) 9;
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

    public hm6(jdf jdfVar, int i) {
        this.a = (byte) 11;
        this.f = jdfVar;
        this.c = new ue1(5, new byte[5]);
        this.d = new SparseArray();
        this.e = new SparseIntArray();
        this.b = i;
    }

    public hm6(d1a d1aVar, int i, Context context, ave aveVar, Integer num) {
        this.a = (byte) 8;
        this.f = d1aVar;
        this.b = i;
        this.c = context;
        this.d = aveVar;
        this.e = num;
    }

    public hm6(bqe bqeVar, zpe[] zpeVarArr) {
        this.a = (byte) 10;
        this.f = bqeVar;
        int length = zpeVarArr.length;
        this.c = new zpe[length];
        this.b = length - 1;
        int e = bqeVar.e() + 1;
        zpe[][] zpeVarArr2 = new zpe[e][];
        int[] iArr = new int[e];
        for (zpe zpeVar : zpeVarArr) {
            int i = zpeVar.a.a;
            iArr[i] = iArr[i] + 1;
        }
        for (int i2 = 0; i2 < e; i2++) {
            zpeVarArr2[i2] = new zpe[iArr[i2]];
        }
        Arrays.fill(iArr, 0);
        for (zpe zpeVar2 : zpeVarArr) {
            int i3 = zpeVar2.a.a;
            zpe[] zpeVarArr3 = zpeVarArr2[i3];
            int i4 = iArr[i3];
            iArr[i3] = i4 + 1;
            zpeVarArr3[i4] = zpeVar2;
        }
        this.d = zpeVarArr2;
        this.e = new int[((bqe) this.f).e() + 1];
    }
}
