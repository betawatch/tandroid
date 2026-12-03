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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class u6b extends lc9 {
    public int d;
    public int d0;
    public final /* synthetic */ p7b e0;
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
    public final dt b0 = new dt(0);
    public final dt c0 = new dt(0);

    public u6b(p7b p7bVar) {
        this.e0 = p7bVar;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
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
        dt dtVar = this.c0;
        dtVar.clear();
        dt dtVar2 = this.b0;
        dtVar2.clear();
        p7b p7bVar = this.e0;
        ArrayList arrayList = p7bVar.z0;
        ArrayList arrayList2 = p7bVar.Q;
        ArrayList arrayList3 = p7bVar.R;
        ArrayList arrayList4 = p7bVar.P;
        if (p7bVar.c0) {
            if (p7bVar.H != null) {
                int i = this.d0;
                this.c = i;
                this.d0 = i + 2;
                this.d = i + 1;
            }
            b7b b7bVar = p7bVar.d;
            if (b7bVar != null && !b7bVar.l) {
                int i2 = this.d0;
                if (i2 > 0) {
                    this.d0 = i2 + 1;
                    dtVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.d0;
                this.d0 = i3 + 1;
                this.e = i3;
            }
            b7b b7bVar2 = p7bVar.I;
            if (b7bVar2 != null && !b7bVar2.l) {
                int i4 = this.d0;
                if (i4 > 0) {
                    this.d0 = i4 + 1;
                    dtVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.L = i5;
            }
            b7b b7bVar3 = p7bVar.J;
            if (b7bVar3 != null && !b7bVar3.l && !b7bVar3.a) {
                int i6 = this.d0;
                if (i6 > 0) {
                    this.d0 = i6 + 1;
                    dtVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.d0;
                this.d0 = i7 + 1;
                this.M = i7;
            }
            b7b b7bVar4 = p7bVar.K;
            if (b7bVar4 != null && !b7bVar4.l && !b7bVar4.a) {
                int i8 = this.d0;
                if (i8 > 0) {
                    this.d0 = i8 + 1;
                    dtVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.d0;
                this.d0 = i9 + 1;
                this.N = i9;
            }
            b7b b7bVar5 = p7bVar.L;
            if (b7bVar5 != null && !b7bVar5.l && !b7bVar5.a) {
                int i10 = this.d0;
                if (i10 > 0) {
                    this.d0 = i10 + 1;
                    dtVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.d0;
                this.d0 = i11 + 1;
                this.O = i11;
            }
            b7b b7bVar6 = p7bVar.M;
            if (b7bVar6 != null && !b7bVar6.l && !b7bVar6.a) {
                int i12 = this.d0;
                if (i12 > 0) {
                    this.d0 = i12 + 1;
                    dtVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.d0;
                this.d0 = i13 + 1;
                this.P = i13;
            }
            b7b b7bVar7 = p7bVar.e;
            if (b7bVar7 != null && !b7bVar7.l && !b7bVar7.a) {
                int i14 = this.d0;
                if (i14 > 0) {
                    this.d0 = i14 + 1;
                    dtVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.d0;
                this.d0 = i15 + 1;
                this.n = i15;
            }
            b7b b7bVar8 = p7bVar.N;
            if (b7bVar8 != null && !b7bVar8.l && !b7bVar8.a) {
                int i16 = this.d0;
                if (i16 > 0) {
                    this.d0 = i16 + 1;
                    dtVar2.add(Integer.valueOf(i16));
                }
                int i17 = this.d0;
                this.d0 = i17 + 1;
                this.Q = i17;
            }
            if (arrayList4.size() > 0) {
                int i18 = this.d0;
                if (i18 > 0) {
                    this.d0 = i18 + 1;
                    dtVar2.add(Integer.valueOf(i18));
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
                int size3 = p7bVar.O.size();
                int i21 = this.d0;
                if (size2 != size3) {
                    this.d0 = i21 + 1;
                    this.a0 = i21;
                } else {
                    this.d0 = i21 + 1;
                    dtVar.add(Integer.valueOf(i21));
                }
            }
            if (arrayList3.size() > 0) {
                int i22 = this.d0;
                if (i22 > 0) {
                    this.d0 = i22 + 1;
                    dtVar2.add(Integer.valueOf(i22));
                }
                int i23 = this.d0;
                int i24 = i23 + 1;
                this.U = i23;
                this.d0 = i23 + 2;
                this.V = i24;
                int size4 = arrayList3.size() + i24;
                this.W = size4 - 1;
                this.d0 = size4 + 1;
                dtVar.add(Integer.valueOf(size4));
            }
            if (arrayList2.size() > 0) {
                int i25 = this.d0;
                if (i25 > 0) {
                    this.d0 = i25 + 1;
                    dtVar2.add(Integer.valueOf(i25));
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
                dtVar.add(Integer.valueOf(i28));
                int i29 = this.d0;
                this.d0 = i29 + 1;
                dtVar2.add(Integer.valueOf(i29));
                return;
            }
            return;
        }
        if (p7bVar.f != null) {
            int i30 = this.d0;
            this.c = i30;
            this.d0 = i30 + 2;
            this.d = i30 + 1;
        }
        b7b b7bVar9 = p7bVar.d;
        if (b7bVar9 != null && !b7bVar9.l) {
            int i31 = this.d0;
            if (i31 > 0) {
                this.d0 = i31 + 1;
                dtVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.d0;
            this.d0 = i32 + 1;
            this.e = i32;
        }
        b7b b7bVar10 = p7bVar.h;
        if (b7bVar10 != null && !b7bVar10.l) {
            int i33 = this.d0;
            if (i33 > 0) {
                this.d0 = i33 + 1;
                dtVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.d0;
            this.d0 = i34 + 1;
            this.h = i34;
        }
        b7b b7bVar11 = p7bVar.y;
        if (b7bVar11 != null && !b7bVar11.l) {
            int i35 = this.d0;
            if (i35 > 0) {
                this.d0 = i35 + 1;
                dtVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.d0;
            this.d0 = i36 + 1;
            this.E = i36;
        }
        b7b b7bVar12 = p7bVar.e;
        if (b7bVar12 != null && !b7bVar12.l) {
            int i37 = this.d0;
            if (i37 > 0) {
                this.d0 = i37 + 1;
                dtVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.d0;
            this.d0 = i38 + 1;
            this.n = i38;
        }
        b7b b7bVar13 = p7bVar.s;
        if (b7bVar13 != null && !b7bVar13.l) {
            int i39 = this.d0;
            if (i39 > 0) {
                this.d0 = i39 + 1;
                dtVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.d0;
            this.d0 = i40 + 1;
            this.w = i40;
        }
        b7b b7bVar14 = p7bVar.w;
        if (b7bVar14 != null && !b7bVar14.l) {
            int i41 = this.d0;
            if (i41 > 0) {
                this.d0 = i41 + 1;
                dtVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.d0;
            this.d0 = i42 + 1;
            this.x = i42;
        }
        b7b b7bVar15 = p7bVar.x;
        if (b7bVar15 != null && !b7bVar15.l) {
            int i43 = this.d0;
            if (i43 > 0) {
                this.d0 = i43 + 1;
                dtVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.d0;
            this.d0 = i44 + 1;
            this.y = i44;
        }
        b7b b7bVar16 = p7bVar.n;
        if (b7bVar16 != null && !b7bVar16.l) {
            int i45 = this.d0;
            if (i45 > 0) {
                this.d0 = i45 + 1;
                dtVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.d0;
            this.d0 = i46 + 1;
            this.r = i46;
        }
        b7b b7bVar17 = p7bVar.r;
        if (b7bVar17 != null && !b7bVar17.k && !b7bVar17.a) {
            int i47 = this.d0;
            if (i47 > 0) {
                this.d0 = i47 + 1;
                dtVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.d0;
            this.d0 = i48 + 1;
            this.s = i48;
        }
        b7b b7bVar18 = p7bVar.E;
        if (b7bVar18 != null && !b7bVar18.l && !b7bVar18.a) {
            int i49 = this.d0;
            if (i49 > 0) {
                this.d0 = i49 + 1;
                dtVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.d0;
            this.d0 = i50 + 1;
            this.F = i50;
        }
        b7b b7bVar19 = p7bVar.F;
        if (b7bVar19 != null && !b7bVar19.l && !b7bVar19.a) {
            int i51 = this.d0;
            if (i51 > 0) {
                this.d0 = i51 + 1;
                dtVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.d0;
            this.d0 = i52 + 1;
            this.G = i52;
        }
        b7b b7bVar20 = p7bVar.G;
        if (b7bVar20 != null && !b7bVar20.l && !b7bVar20.a) {
            int i53 = this.d0;
            if (i53 > 0) {
                this.d0 = i53 + 1;
                dtVar2.add(Integer.valueOf(i53));
            }
            int i54 = this.d0;
            this.d0 = i54 + 1;
            this.H = i54;
        }
        int i55 = this.d0;
        this.d0 = i55 + 1;
        dtVar2.add(Integer.valueOf(i55));
        if (arrayList.size() > 0) {
            int i56 = this.d0;
            int i57 = i56 + 1;
            this.I = i56;
            this.d0 = i56 + 2;
            this.J = i57;
            int size6 = arrayList.size() + i57;
            this.K = size6 - 1;
            this.d0 = size6;
            int size7 = p7bVar.w0.size();
            int size8 = p7bVar.v0.size();
            int i58 = this.d0;
            if (size7 != size8) {
                this.d0 = i58 + 1;
                this.f = i58;
            } else {
                this.d0 = i58 + 1;
                dtVar.add(Integer.valueOf(i58));
            }
            int i59 = this.d0;
            this.d0 = i59 + 1;
            dtVar2.add(Integer.valueOf(i59));
        }
    }

    @Override // sc9
    public final int b() {
        return this.d0;
    }

    @Override // sc9
    public final long c(int i) {
        if (i >= this.J && i < this.K) {
            return ((m7b) this.e0.z0.get(i - r0)).b();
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

    @Override // sc9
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
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        t87 t87Var;
        float f;
        t87 t87Var2;
        m7b m7bVar;
        CharSequence charSequence;
        m7b m7bVar2;
        View view = pd9Var.a;
        p7b p7bVar = this.e0;
        ArrayList arrayList = p7bVar.z0;
        ArrayList arrayList2 = p7bVar.P;
        boolean z = p7bVar.c0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((a7b) view).e(this.e == i ? p7bVar.d : this.h == i ? p7bVar.h : this.r == i ? p7bVar.n : this.w == i ? p7bVar.s : this.x == i ? p7bVar.w : this.s == i ? p7bVar.r : this.n == i ? p7bVar.e : this.E == i ? p7bVar.y : this.F == i ? p7bVar.E : this.G == i ? p7bVar.F : this.H == i ? p7bVar.G : this.L == i ? p7bVar.I : this.M == i ? p7bVar.J : this.N == i ? p7bVar.K : this.O == i ? p7bVar.L : this.P == i ? p7bVar.M : this.Q == i ? p7bVar.N : p7bVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                rl1 rl1Var = (rl1) view;
                rl1Var.c(true);
                rl1Var.b(p7bVar.g0, p7bVar.f0);
                rl1Var.setPadding(0, ol.M(16.0f), 0, ol.M(16.0f));
                if (i == this.c) {
                    rl1Var.setTitle(pf6.M0(2131744538, "StatisticOverview"));
                    return;
                }
                if (i == this.U) {
                    rl1Var.setTitle(pf6.M0(2131743675, "TopAdmins"));
                    return;
                }
                if (i == this.X) {
                    rl1Var.setTitle(pf6.M0(2131743672, "TopInviters"));
                    return;
                } else {
                    if (i == this.R) {
                        rl1Var.setTitle(pf6.M0(2131743671, "TopMembers"));
                        return;
                    }
                    rl1Var.c(false);
                    rl1Var.setPadding(ol.M(2.0f), ol.M(15.0f), ol.M(2.0f), ol.M(6.0f));
                    rl1Var.setTitle(pf6.M0(2131746079, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((in6) view).b(R.drawable.arrow_more, 5, pf6.G(p7bVar.O.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            j7b j7bVar = (j7b) view;
            if (z) {
                j7bVar.setData(p7bVar.H);
                return;
            }
            k7b k7bVar = p7bVar.f;
            TextView[] textViewArr = j7bVar.a;
            TextView[] textViewArr2 = j7bVar.c;
            TextView[] textViewArr3 = j7bVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(k7bVar.b);
                        textViewArr3[i2].setText(k7bVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(k7bVar.d ? xtb.x6 : xtb.p7));
                        textViewArr2[i2].setText(k7bVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(k7bVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(k7bVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(k7bVar.f);
                        textViewArr3[i2].setText(k7bVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(k7bVar.h ? xtb.x6 : xtb.p7));
                        textViewArr2[i2].setText(k7bVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(k7bVar.z);
                        textViewArr3[i2].setText(k7bVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(k7bVar.B ? xtb.x6 : xtb.p7));
                        textViewArr2[i2].setText(k7bVar.y);
                        if (!k7bVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(k7bVar.j);
                        textViewArr3[i2].setText(k7bVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(k7bVar.l ? xtb.x6 : xtb.p7));
                        textViewArr2[i2].setText(k7bVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(k7bVar.E);
                        textViewArr3[i2].setText(k7bVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(k7bVar.G ? xtb.x6 : xtb.p7));
                        textViewArr2[i2].setText(k7bVar.D);
                        if (!k7bVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(k7bVar.p);
                        textViewArr3[i2].setText(k7bVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(k7bVar.r ? xtb.x6 : xtb.p7));
                        textViewArr2[i2].setText(k7bVar.o);
                        if (!k7bVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(k7bVar.u);
                        textViewArr3[i2].setText(k7bVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(k7bVar.w ? xtb.x6 : xtb.p7));
                        textViewArr2[i2].setText(k7bVar.t);
                        if (!k7bVar.x) {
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
            for (int i4 = 0; i4 < j7bVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) j7bVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            j7bVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.V;
            if (i >= i5 && i <= this.W) {
                ((s7b) view).setData((i7b) p7bVar.R.get(i - i5));
                return;
            }
            int i6 = this.S;
            if (i >= i6 && i <= this.T) {
                ((s7b) view).setData((i7b) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.Y;
            if (i < i7 || i > this.Z) {
                return;
            }
            ((s7b) view).setData((i7b) p7bVar.Q.get(i - i7));
            return;
        }
        int i8 = i - this.J;
        m7b m7bVar3 = (m7b) arrayList.get(i8);
        s7b s7bVar = (s7b) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = s7bVar.f;
        TextView textView2 = s7bVar.d;
        oc0 oc0Var = s7bVar.n;
        TLRPC.ChatFull chatFull = s7bVar.x;
        q7b q7bVar = s7bVar.a;
        s7bVar.w = m7bVar3;
        s7bVar.y = !z2;
        t87 t87Var3 = m7bVar3.b;
        ArrayList arrayList3 = t87Var3.p0;
        if (arrayList3 != null) {
            t87Var = t87Var3;
            f = 1.0f;
            q7bVar.j(dr5.f(qe4.x(arrayList3, ol.Z0(false), false, null, false), t87Var3.n0), "50_50", dr5.f(qe4.x(t87Var3.p0, 50, false, null, false), t87Var3.n0), "b1", 0, t87Var);
            q7bVar.setRoundRadius(ol.M(9.0f));
            q7bVar.setScaleX(0.96f);
            q7bVar.setScaleY(0.96f);
        } else {
            t87Var = t87Var3;
            f = 1.0f;
            if (chatFull.chat_photo.sizes.size() <= 0) {
                t87Var2 = t87Var;
                m7bVar = m7bVar3;
                TLRPC.Chat M0 = zg7.s1(ygc.t0).M0(Long.valueOf(chatFull.id));
                oc0Var.p(M0);
                q7bVar.g(M0, oc0Var);
                q7bVar.setRoundRadius(ol.M(46.0f) >> 1);
                q7bVar.setScaleX(1.0f);
                q7bVar.setScaleY(1.0f);
                if (t87Var2.w4()) {
                    q7bVar.setScaleX(f);
                    q7bVar.setScaleY(f);
                    q7bVar.setRoundRadius(ol.M(46.0f) >> 1);
                }
                if (!t87Var2.I3()) {
                    charSequence = jg4.p(t87Var2.y1(true).trim(), ", ", t87Var2.w1(true).trim());
                } else if (t87Var2.w4()) {
                    charSequence = pf6.M0(2131744378, null);
                } else {
                    charSequence = t87Var2.z;
                    if (charSequence == null) {
                        charSequence = t87Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                s7bVar.b.k(ol.K3(ol.K2(spannableStringBuilder), null));
                s7bVar.c.setText(String.format(pf6.J0(m7bVar.d(), "Views"), ol.p0(m7bVar.d(), 0)));
                m7bVar2 = m7bVar;
                Date date = new Date((m7bVar2.b != null ? 0L : r6.k.date) * 1000);
                s7bVar.e.setText(pf6.a0(null, null, 2131742327, pf6.D0().B0().format(date), pf6.D0().o0().format(date)));
                textView2.setText(ol.p0(m7bVar2.a(), 0));
                textView.setText(ol.p0(m7bVar2.c(), 0));
                textView2.setVisibility(m7bVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(m7bVar2.c() == 0 ? 8 : 0);
                s7bVar.invalidate();
                if (m7bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
                    s7bVar.setImageViewAction(null);
                    return;
                } else {
                    s7bVar.setImageViewAction(new w29(this, m7bVar2, (byte) 23));
                    return;
                }
            }
            q7bVar.o(dr5.i(chatFull.chat_photo.sizes.get(0), chatFull.chat_photo), "50_50", null, null, s7bVar.x);
            q7bVar.setRoundRadius(ol.M(46.0f) >> 1);
            q7bVar.setScaleX(0.96f);
            q7bVar.setScaleY(0.96f);
        }
        m7bVar = m7bVar3;
        t87Var2 = t87Var;
        if (t87Var2.w4()) {
        }
        if (!t87Var2.I3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        s7bVar.b.k(ol.K3(ol.K2(spannableStringBuilder2), null));
        s7bVar.c.setText(String.format(pf6.J0(m7bVar.d(), "Views"), ol.p0(m7bVar.d(), 0)));
        m7bVar2 = m7bVar;
        Date date2 = new Date((m7bVar2.b != null ? 0L : r6.k.date) * 1000);
        s7bVar.e.setText(pf6.a0(null, null, 2131742327, pf6.D0().B0().format(date2), pf6.D0().o0().format(date2)));
        textView2.setText(ol.p0(m7bVar2.a(), 0));
        textView.setText(ol.p0(m7bVar2.c(), 0));
        textView2.setVisibility(m7bVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(m7bVar2.c() == 0 ? 8 : 0);
        s7bVar.invalidate();
        if (m7bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        p7b p7bVar = this.e0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) p7bVar).currentAccount;
            View r6bVar = new r6b(p7bVar, context, i2, i, p7bVar.a0);
            r6bVar.setWillNotDraw(false);
            view = r6bVar;
        } else if (i == 9) {
            View s6bVar = new s6b(viewGroup.getContext(), p7bVar.a, p7bVar.getResourceProvider());
            s6bVar.setWillNotDraw(false);
            view = s6bVar;
        } else if (i == 11) {
            view = new ue6(viewGroup.getContext());
        } else if (i == 12) {
            view = new w44(viewGroup.getContext(), ol.M(15.0f));
        } else if (i == 13) {
            View t6bVar = new t6b(viewGroup.getContext(), null);
            t6bVar.setWillNotDraw(false);
            t6bVar.setPadding(t6bVar.getPaddingLeft(), ol.M(16.0f), t6bVar.getRight(), ol.M(16.0f));
            view = t6bVar;
        } else if (i == 14) {
            view = new j7b(viewGroup.getContext(), p7bVar.c0 ? 2 : 4);
        } else if (i == 15) {
            in6 in6Var = new in6(viewGroup.getContext());
            in6Var.a(xtb.v6, xtb.u6);
            view = in6Var;
        } else {
            view = new fia(viewGroup.getContext(), 0, 0);
        }
        return ny6.h(view, view, -1, -2);
    }
}
