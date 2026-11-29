// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v3b extends t99 {
    public int d;
    public int d0;
    public final /* synthetic */ q4b e0;
    public int c = -1;
    public int e = -1;
    public int f = -1;
    public int h = -1;
    public int n = -1;
    public int r = -1;
    public int s = -1;
    public int w = -1;
    public int x = -1;
    public int y = -1;
    public int E = -1;
    public int F = -1;
    public int G = -1;
    public int H = -1;
    public int I = -1;
    public int J = -1;
    public int K = -1;
    public int L = -1;
    public int M = -1;
    public int N = -1;
    public int O = -1;
    public int P = -1;
    public int Q = -1;
    public int R = -1;
    public int S = -1;
    public int T = -1;
    public int U = -1;
    public int V = -1;
    public int W = -1;
    public int X = -1;
    public int Y = -1;
    public int Z = -1;
    public int a0 = -1;
    public final st b0 = new st(0);
    public final st c0 = new st(0);

    public v3b(q4b q4bVar) {
        this.e0 = q4bVar;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 9 || i == 15;
    }

    public final void E() {
        this.e = -1;
        this.h = -1;
        this.r = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.J = -1;
        this.K = -1;
        this.f = -1;
        this.I = -1;
        this.s = -1;
        this.n = -1;
        this.E = -1;
        this.H = -1;
        this.G = -1;
        this.F = -1;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.S = -1;
        this.T = -1;
        this.U = -1;
        this.V = -1;
        this.W = -1;
        this.X = -1;
        this.Y = -1;
        this.Z = -1;
        this.a0 = -1;
        this.d0 = 0;
        st stVar = this.c0;
        stVar.clear();
        st stVar2 = this.b0;
        stVar2.clear();
        q4b q4bVar = this.e0;
        ArrayList arrayList = q4bVar.z0;
        ArrayList arrayList2 = q4bVar.Q;
        ArrayList arrayList3 = q4bVar.R;
        ArrayList arrayList4 = q4bVar.P;
        if (q4bVar.c0) {
            if (q4bVar.H != null) {
                int i = this.d0;
                this.c = i;
                this.d0 = i + 2;
                this.d = i + 1;
            }
            c4b c4bVar = q4bVar.d;
            if (c4bVar != null && !c4bVar.l) {
                int i2 = this.d0;
                if (i2 > 0) {
                    this.d0 = i2 + 1;
                    stVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.d0;
                this.d0 = i3 + 1;
                this.e = i3;
            }
            c4b c4bVar2 = q4bVar.I;
            if (c4bVar2 != null && !c4bVar2.l) {
                int i4 = this.d0;
                if (i4 > 0) {
                    this.d0 = i4 + 1;
                    stVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.L = i5;
            }
            c4b c4bVar3 = q4bVar.J;
            if (c4bVar3 != null && !c4bVar3.l && !c4bVar3.a) {
                int i6 = this.d0;
                if (i6 > 0) {
                    this.d0 = i6 + 1;
                    stVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.d0;
                this.d0 = i7 + 1;
                this.M = i7;
            }
            c4b c4bVar4 = q4bVar.K;
            if (c4bVar4 != null && !c4bVar4.l && !c4bVar4.a) {
                int i8 = this.d0;
                if (i8 > 0) {
                    this.d0 = i8 + 1;
                    stVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.d0;
                this.d0 = i9 + 1;
                this.N = i9;
            }
            c4b c4bVar5 = q4bVar.L;
            if (c4bVar5 != null && !c4bVar5.l && !c4bVar5.a) {
                int i10 = this.d0;
                if (i10 > 0) {
                    this.d0 = i10 + 1;
                    stVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.d0;
                this.d0 = i11 + 1;
                this.O = i11;
            }
            c4b c4bVar6 = q4bVar.M;
            if (c4bVar6 != null && !c4bVar6.l && !c4bVar6.a) {
                int i12 = this.d0;
                if (i12 > 0) {
                    this.d0 = i12 + 1;
                    stVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.d0;
                this.d0 = i13 + 1;
                this.P = i13;
            }
            c4b c4bVar7 = q4bVar.e;
            if (c4bVar7 != null && !c4bVar7.l && !c4bVar7.a) {
                int i14 = this.d0;
                if (i14 > 0) {
                    this.d0 = i14 + 1;
                    stVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.d0;
                this.d0 = i15 + 1;
                this.n = i15;
            }
            c4b c4bVar8 = q4bVar.N;
            if (c4bVar8 != null && !c4bVar8.l && !c4bVar8.a) {
                int i16 = this.d0;
                if (i16 > 0) {
                    this.d0 = i16 + 1;
                    stVar2.add(Integer.valueOf(i16));
                }
                int i17 = this.d0;
                this.d0 = i17 + 1;
                this.Q = i17;
            }
            if (arrayList4.size() > 0) {
                int i18 = this.d0;
                if (i18 > 0) {
                    this.d0 = i18 + 1;
                    stVar2.add(Integer.valueOf(i18));
                }
                int i19 = this.d0;
                int i20 = i19 + 1;
                this.R = i19;
                this.d0 = i19 + 2;
                this.S = i20;
                int size = arrayList4.size() + i20;
                this.T = size - 1;
                this.d0 = size;
                int size2 = arrayList4.size();
                int size3 = q4bVar.O.size();
                int i21 = this.d0;
                if (size2 != size3) {
                    this.d0 = i21 + 1;
                    this.a0 = i21;
                } else {
                    this.d0 = i21 + 1;
                    stVar.add(Integer.valueOf(i21));
                }
            }
            if (arrayList3.size() > 0) {
                int i22 = this.d0;
                if (i22 > 0) {
                    this.d0 = i22 + 1;
                    stVar2.add(Integer.valueOf(i22));
                }
                int i23 = this.d0;
                int i24 = i23 + 1;
                this.U = i23;
                this.d0 = i23 + 2;
                this.V = i24;
                int size4 = arrayList3.size() + i24;
                this.W = size4 - 1;
                this.d0 = size4 + 1;
                stVar.add(Integer.valueOf(size4));
            }
            if (arrayList2.size() > 0) {
                int i25 = this.d0;
                if (i25 > 0) {
                    this.d0 = i25 + 1;
                    stVar2.add(Integer.valueOf(i25));
                }
                int i26 = this.d0;
                int i27 = i26 + 1;
                this.X = i26;
                this.d0 = i26 + 2;
                this.Y = i27;
                int size5 = arrayList2.size() + i27;
                this.Z = size5 - 1;
                this.d0 = size5;
            }
            int i28 = this.d0;
            if (i28 > 0) {
                this.d0 = i28 + 1;
                stVar.add(Integer.valueOf(i28));
                int i29 = this.d0;
                this.d0 = i29 + 1;
                stVar2.add(Integer.valueOf(i29));
                return;
            }
            return;
        }
        if (q4bVar.f != null) {
            int i30 = this.d0;
            this.c = i30;
            this.d0 = i30 + 2;
            this.d = i30 + 1;
        }
        c4b c4bVar9 = q4bVar.d;
        if (c4bVar9 != null && !c4bVar9.l) {
            int i31 = this.d0;
            if (i31 > 0) {
                this.d0 = i31 + 1;
                stVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.d0;
            this.d0 = i32 + 1;
            this.e = i32;
        }
        c4b c4bVar10 = q4bVar.h;
        if (c4bVar10 != null && !c4bVar10.l) {
            int i33 = this.d0;
            if (i33 > 0) {
                this.d0 = i33 + 1;
                stVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.d0;
            this.d0 = i34 + 1;
            this.h = i34;
        }
        c4b c4bVar11 = q4bVar.y;
        if (c4bVar11 != null && !c4bVar11.l) {
            int i35 = this.d0;
            if (i35 > 0) {
                this.d0 = i35 + 1;
                stVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.d0;
            this.d0 = i36 + 1;
            this.E = i36;
        }
        c4b c4bVar12 = q4bVar.e;
        if (c4bVar12 != null && !c4bVar12.l) {
            int i37 = this.d0;
            if (i37 > 0) {
                this.d0 = i37 + 1;
                stVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.d0;
            this.d0 = i38 + 1;
            this.n = i38;
        }
        c4b c4bVar13 = q4bVar.s;
        if (c4bVar13 != null && !c4bVar13.l) {
            int i39 = this.d0;
            if (i39 > 0) {
                this.d0 = i39 + 1;
                stVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.d0;
            this.d0 = i40 + 1;
            this.w = i40;
        }
        c4b c4bVar14 = q4bVar.w;
        if (c4bVar14 != null && !c4bVar14.l) {
            int i41 = this.d0;
            if (i41 > 0) {
                this.d0 = i41 + 1;
                stVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.d0;
            this.d0 = i42 + 1;
            this.x = i42;
        }
        c4b c4bVar15 = q4bVar.x;
        if (c4bVar15 != null && !c4bVar15.l) {
            int i43 = this.d0;
            if (i43 > 0) {
                this.d0 = i43 + 1;
                stVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.d0;
            this.d0 = i44 + 1;
            this.y = i44;
        }
        c4b c4bVar16 = q4bVar.n;
        if (c4bVar16 != null && !c4bVar16.l) {
            int i45 = this.d0;
            if (i45 > 0) {
                this.d0 = i45 + 1;
                stVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.d0;
            this.d0 = i46 + 1;
            this.r = i46;
        }
        c4b c4bVar17 = q4bVar.r;
        if (c4bVar17 != null && !c4bVar17.k && !c4bVar17.a) {
            int i47 = this.d0;
            if (i47 > 0) {
                this.d0 = i47 + 1;
                stVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.d0;
            this.d0 = i48 + 1;
            this.s = i48;
        }
        c4b c4bVar18 = q4bVar.E;
        if (c4bVar18 != null && !c4bVar18.l && !c4bVar18.a) {
            int i49 = this.d0;
            if (i49 > 0) {
                this.d0 = i49 + 1;
                stVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.d0;
            this.d0 = i50 + 1;
            this.F = i50;
        }
        c4b c4bVar19 = q4bVar.F;
        if (c4bVar19 != null && !c4bVar19.l && !c4bVar19.a) {
            int i51 = this.d0;
            if (i51 > 0) {
                this.d0 = i51 + 1;
                stVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.d0;
            this.d0 = i52 + 1;
            this.G = i52;
        }
        c4b c4bVar20 = q4bVar.G;
        if (c4bVar20 != null && !c4bVar20.l && !c4bVar20.a) {
            int i53 = this.d0;
            if (i53 > 0) {
                this.d0 = i53 + 1;
                stVar2.add(Integer.valueOf(i53));
            }
            int i54 = this.d0;
            this.d0 = i54 + 1;
            this.H = i54;
        }
        int i55 = this.d0;
        this.d0 = i55 + 1;
        stVar2.add(Integer.valueOf(i55));
        if (arrayList.size() > 0) {
            int i56 = this.d0;
            int i57 = i56 + 1;
            this.I = i56;
            this.d0 = i56 + 2;
            this.J = i57;
            int size6 = arrayList.size() + i57;
            this.K = size6 - 1;
            this.d0 = size6;
            int size7 = q4bVar.w0.size();
            int size8 = q4bVar.v0.size();
            int i58 = this.d0;
            if (size7 != size8) {
                this.d0 = i58 + 1;
                this.f = i58;
            } else {
                this.d0 = i58 + 1;
                stVar.add(Integer.valueOf(i58));
            }
            int i59 = this.d0;
            this.d0 = i59 + 1;
            stVar2.add(Integer.valueOf(i59));
        }
    }

    @Override // aa9
    public final int b() {
        return this.d0;
    }

    @Override // aa9
    public final long c(int i) {
        if (i >= this.J && i < this.K) {
            return ((n4b) this.e0.z0.get(i - r0)).b();
        }
        if (i == this.e) {
            return 1L;
        }
        if (i == this.h) {
            return 2L;
        }
        if (i == this.n) {
            return 3L;
        }
        if (i == this.r) {
            return 4L;
        }
        if (i == this.E) {
            return 5L;
        }
        if (i == this.s) {
            return 6L;
        }
        if (i == this.w) {
            return 7L;
        }
        if (i == this.x) {
            return 8L;
        }
        if (i == this.y) {
            return 9L;
        }
        if (i == this.L) {
            return 10L;
        }
        if (i == this.M) {
            return 11L;
        }
        if (i == this.N) {
            return 12L;
        }
        if (i == this.O) {
            return 13L;
        }
        if (i == this.P) {
            return 14L;
        }
        if (i == this.Q) {
            return 15L;
        }
        if (i == this.F) {
            return 16L;
        }
        if (i == this.G) {
            return 17L;
        }
        return i == this.H ? 18L : -1L;
    }

    @Override // aa9
    public final int d(int i) {
        if (i == this.e || i == this.h || i == this.n || i == this.E || i == this.P || i == this.L) {
            return 0;
        }
        if (i == this.r || i == this.s || i == this.G) {
            return 1;
        }
        if (i == this.w || i == this.x || i == this.M || i == this.O || i == this.F || i == this.H) {
            return 2;
        }
        if (i == this.y || i == this.N || i == this.Q) {
            return 4;
        }
        if (i >= this.J && i <= this.K) {
            return 9;
        }
        if (i == this.f) {
            return 11;
        }
        if (this.c0.contains(Integer.valueOf(i))) {
            return 12;
        }
        if (i == this.I || i == this.c || i == this.U || i == this.R || i == this.X) {
            return 13;
        }
        if (i == this.d) {
            return 14;
        }
        if (i >= this.V && i <= this.W) {
            return 9;
        }
        if (i >= this.S && i <= this.T) {
            return 9;
        }
        if (i < this.Y || i > this.Z) {
            return i == this.a0 ? 15 : 10;
        }
        return 9;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x021b A[LOOP:0: B:100:0x0219->B:101:0x021b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0207  */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        s67 s67Var;
        float f;
        s67 s67Var2;
        n4b n4bVar;
        CharSequence charSequence;
        n4b n4bVar2;
        View view = xa9Var.a;
        q4b q4bVar = this.e0;
        ArrayList arrayList = q4bVar.z0;
        ArrayList arrayList2 = q4bVar.P;
        boolean z = q4bVar.c0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((b4b) view).e(this.e == i ? q4bVar.d : this.h == i ? q4bVar.h : this.r == i ? q4bVar.n : this.w == i ? q4bVar.s : this.x == i ? q4bVar.w : this.s == i ? q4bVar.r : this.n == i ? q4bVar.e : this.E == i ? q4bVar.y : this.F == i ? q4bVar.E : this.G == i ? q4bVar.F : this.H == i ? q4bVar.G : this.L == i ? q4bVar.I : this.M == i ? q4bVar.J : this.N == i ? q4bVar.K : this.O == i ? q4bVar.L : this.P == i ? q4bVar.M : this.Q == i ? q4bVar.N : q4bVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                ql1 ql1Var = (ql1) view;
                ql1Var.c(true);
                ql1Var.b(q4bVar.g0, q4bVar.f0);
                ql1Var.setPadding(0, hm.L(16.0f), 0, hm.L(16.0f));
                if (i == this.c) {
                    ql1Var.setTitle(nd6.M0(2131744520, "StatisticOverview"));
                    return;
                }
                if (i == this.U) {
                    ql1Var.setTitle(nd6.M0(2131743657, "TopAdmins"));
                    return;
                }
                if (i == this.X) {
                    ql1Var.setTitle(nd6.M0(2131743654, "TopInviters"));
                    return;
                } else {
                    if (i == this.R) {
                        ql1Var.setTitle(nd6.M0(2131743653, "TopMembers"));
                        return;
                    }
                    ql1Var.c(false);
                    ql1Var.setPadding(hm.L(2.0f), hm.L(15.0f), hm.L(2.0f), hm.L(6.0f));
                    ql1Var.setTitle(nd6.M0(2131746060, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((il6) view).b(R.drawable.arrow_more, 5, nd6.G(q4bVar.O.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            k4b k4bVar = (k4b) view;
            if (z) {
                k4bVar.setData(q4bVar.H);
                return;
            }
            l4b l4bVar = q4bVar.f;
            TextView[] textViewArr = k4bVar.a;
            TextView[] textViewArr2 = k4bVar.c;
            TextView[] textViewArr3 = k4bVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(l4bVar.b);
                        textViewArr3[i2].setText(l4bVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(l4bVar.d ? brb.x6 : brb.p7));
                        textViewArr2[i2].setText(l4bVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(l4bVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(l4bVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(l4bVar.f);
                        textViewArr3[i2].setText(l4bVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(l4bVar.h ? brb.x6 : brb.p7));
                        textViewArr2[i2].setText(l4bVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(l4bVar.z);
                        textViewArr3[i2].setText(l4bVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(l4bVar.B ? brb.x6 : brb.p7));
                        textViewArr2[i2].setText(l4bVar.y);
                        if (!l4bVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(l4bVar.j);
                        textViewArr3[i2].setText(l4bVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(l4bVar.l ? brb.x6 : brb.p7));
                        textViewArr2[i2].setText(l4bVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(l4bVar.E);
                        textViewArr3[i2].setText(l4bVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(l4bVar.G ? brb.x6 : brb.p7));
                        textViewArr2[i2].setText(l4bVar.D);
                        if (!l4bVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(l4bVar.p);
                        textViewArr3[i2].setText(l4bVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(l4bVar.r ? brb.x6 : brb.p7));
                        textViewArr2[i2].setText(l4bVar.o);
                        if (!l4bVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(l4bVar.u);
                        textViewArr3[i2].setText(l4bVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(l4bVar.w ? brb.x6 : brb.p7));
                        textViewArr2[i2].setText(l4bVar.t);
                        if (!l4bVar.x) {
                            break;
                        }
                        i2++;
                        break;
                }
            }
            while (i2 < textViewArr.length) {
                ((ViewGroup) textViewArr2[i2].getParent()).setVisibility(8);
                i2++;
            }
            for (int i4 = 0; i4 < k4bVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) k4bVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            k4bVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.V;
            if (i >= i5 && i <= this.W) {
                ((t4b) view).setData((j4b) q4bVar.R.get(i - i5));
                return;
            }
            int i6 = this.S;
            if (i >= i6 && i <= this.T) {
                ((t4b) view).setData((j4b) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.Y;
            if (i < i7 || i > this.Z) {
                return;
            }
            ((t4b) view).setData((j4b) q4bVar.Q.get(i - i7));
            return;
        }
        int i8 = i - this.J;
        n4b n4bVar3 = (n4b) arrayList.get(i8);
        t4b t4bVar = (t4b) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = t4bVar.f;
        TextView textView2 = t4bVar.d;
        rc0 rc0Var = t4bVar.n;
        TLRPC.ChatFull chatFull = t4bVar.x;
        r4b r4bVar = t4bVar.a;
        t4bVar.w = n4bVar3;
        t4bVar.y = !z2;
        s67 s67Var3 = n4bVar3.b;
        ArrayList arrayList3 = s67Var3.p0;
        if (arrayList3 != null) {
            s67Var = s67Var3;
            f = 1.0f;
            r4bVar.j(ep5.f(ad4.w(arrayList3, hm.Y0(false), false, null, false), s67Var3.n0), "50_50", ep5.f(ad4.w(s67Var3.p0, 50, false, null, false), s67Var3.n0), "b1", 0, s67Var);
            r4bVar.setRoundRadius(hm.L(9.0f));
            r4bVar.setScaleX(0.96f);
            r4bVar.setScaleY(0.96f);
        } else {
            s67Var = s67Var3;
            f = 1.0f;
            if (chatFull.chat_photo.sizes.size() <= 0) {
                s67Var2 = s67Var;
                n4bVar = n4bVar3;
                TLRPC.Chat N0 = ye7.t1(aec.t0).N0(Long.valueOf(chatFull.id));
                rc0Var.p(N0);
                r4bVar.g(N0, rc0Var);
                r4bVar.setRoundRadius(hm.L(46.0f) >> 1);
                r4bVar.setScaleX(1.0f);
                r4bVar.setScaleY(1.0f);
                if (s67Var2.w4()) {
                    r4bVar.setScaleX(f);
                    r4bVar.setScaleY(f);
                    r4bVar.setRoundRadius(hm.L(46.0f) >> 1);
                }
                if (!s67Var2.I3()) {
                    charSequence = te4.p(s67Var2.y1(true).trim(), ", ", s67Var2.w1(true).trim());
                } else if (s67Var2.w4()) {
                    charSequence = nd6.M0(2131744360, null);
                } else {
                    charSequence = s67Var2.z;
                    if (charSequence == null) {
                        charSequence = s67Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                t4bVar.b.k(hm.J3(hm.J2(spannableStringBuilder), null));
                t4bVar.c.setText(String.format(nd6.J0(n4bVar.d(), "Views"), hm.o0(n4bVar.d(), 0)));
                n4bVar2 = n4bVar;
                Date date = new Date((n4bVar2.b != null ? 0L : r6.k.date) * 1000);
                t4bVar.e.setText(nd6.a0(null, null, 2131742382, nd6.D0().B0().format(date), nd6.D0().o0().format(date)));
                textView2.setText(hm.o0(n4bVar2.a(), 0));
                textView.setText(hm.o0(n4bVar2.c(), 0));
                textView2.setVisibility(n4bVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(n4bVar2.c() == 0 ? 8 : 0);
                t4bVar.invalidate();
                if (n4bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
                    t4bVar.setImageViewAction(null);
                    return;
                } else {
                    t4bVar.setImageViewAction(new y09(this, n4bVar2, (byte) 21));
                    return;
                }
            }
            r4bVar.o(ep5.i(chatFull.chat_photo.sizes.get(0), chatFull.chat_photo), "50_50", null, null, t4bVar.x);
            r4bVar.setRoundRadius(hm.L(46.0f) >> 1);
            r4bVar.setScaleX(0.96f);
            r4bVar.setScaleY(0.96f);
        }
        n4bVar = n4bVar3;
        s67Var2 = s67Var;
        if (s67Var2.w4()) {
        }
        if (!s67Var2.I3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        t4bVar.b.k(hm.J3(hm.J2(spannableStringBuilder2), null));
        t4bVar.c.setText(String.format(nd6.J0(n4bVar.d(), "Views"), hm.o0(n4bVar.d(), 0)));
        n4bVar2 = n4bVar;
        Date date2 = new Date((n4bVar2.b != null ? 0L : r6.k.date) * 1000);
        t4bVar.e.setText(nd6.a0(null, null, 2131742382, nd6.D0().B0().format(date2), nd6.D0().o0().format(date2)));
        textView2.setText(hm.o0(n4bVar2.a(), 0));
        textView.setText(hm.o0(n4bVar2.c(), 0));
        textView2.setVisibility(n4bVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(n4bVar2.c() == 0 ? 8 : 0);
        t4bVar.invalidate();
        if (n4bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        q4b q4bVar = this.e0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) q4bVar).currentAccount;
            View s3bVar = new s3b(q4bVar, context, i2, i, q4bVar.a0);
            s3bVar.setWillNotDraw(false);
            view = s3bVar;
        } else if (i == 9) {
            View t3bVar = new t3b(viewGroup.getContext(), q4bVar.a, q4bVar.getResourceProvider());
            t3bVar.setWillNotDraw(false);
            view = t3bVar;
        } else if (i == 11) {
            view = new tc6(viewGroup.getContext());
        } else if (i == 12) {
            view = new y34(viewGroup.getContext(), hm.L(15.0f));
        } else if (i == 13) {
            View u3bVar = new u3b(viewGroup.getContext(), null);
            u3bVar.setWillNotDraw(false);
            u3bVar.setPadding(u3bVar.getPaddingLeft(), hm.L(16.0f), u3bVar.getRight(), hm.L(16.0f));
            view = u3bVar;
        } else if (i == 14) {
            view = new k4b(viewGroup.getContext(), q4bVar.c0 ? 2 : 4);
        } else if (i == 15) {
            il6 il6Var = new il6(viewGroup.getContext());
            il6Var.a(brb.v6, brb.u6);
            view = il6Var;
        } else {
            view = new kfa(viewGroup.getContext(), 0, 0);
        }
        return ow6.h(view, view, -1, -2);
    }
}
