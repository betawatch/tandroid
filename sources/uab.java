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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class uab extends zf9 {
    public int d;
    public int d0;
    public final /* synthetic */ pbb e0;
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
    public final rt b0 = new rt(0);
    public final rt c0 = new rt(0);

    public uab(pbb pbbVar) {
        this.e0 = pbbVar;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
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
        rt rtVar = this.c0;
        rtVar.clear();
        rt rtVar2 = this.b0;
        rtVar2.clear();
        pbb pbbVar = this.e0;
        ArrayList arrayList = pbbVar.z0;
        ArrayList arrayList2 = pbbVar.Q;
        ArrayList arrayList3 = pbbVar.R;
        ArrayList arrayList4 = pbbVar.P;
        if (pbbVar.c0) {
            if (pbbVar.H != null) {
                int i = this.d0;
                this.c = i;
                this.d0 = i + 2;
                this.d = i + 1;
            }
            bbb bbbVar = pbbVar.d;
            if (bbbVar != null && !bbbVar.l) {
                int i2 = this.d0;
                if (i2 > 0) {
                    this.d0 = i2 + 1;
                    rtVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.d0;
                this.d0 = i3 + 1;
                this.e = i3;
            }
            bbb bbbVar2 = pbbVar.I;
            if (bbbVar2 != null && !bbbVar2.l) {
                int i4 = this.d0;
                if (i4 > 0) {
                    this.d0 = i4 + 1;
                    rtVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.L = i5;
            }
            bbb bbbVar3 = pbbVar.J;
            if (bbbVar3 != null && !bbbVar3.l && !bbbVar3.a) {
                int i6 = this.d0;
                if (i6 > 0) {
                    this.d0 = i6 + 1;
                    rtVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.d0;
                this.d0 = i7 + 1;
                this.M = i7;
            }
            bbb bbbVar4 = pbbVar.K;
            if (bbbVar4 != null && !bbbVar4.l && !bbbVar4.a) {
                int i8 = this.d0;
                if (i8 > 0) {
                    this.d0 = i8 + 1;
                    rtVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.d0;
                this.d0 = i9 + 1;
                this.N = i9;
            }
            bbb bbbVar5 = pbbVar.L;
            if (bbbVar5 != null && !bbbVar5.l && !bbbVar5.a) {
                int i10 = this.d0;
                if (i10 > 0) {
                    this.d0 = i10 + 1;
                    rtVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.d0;
                this.d0 = i11 + 1;
                this.O = i11;
            }
            bbb bbbVar6 = pbbVar.M;
            if (bbbVar6 != null && !bbbVar6.l && !bbbVar6.a) {
                int i12 = this.d0;
                if (i12 > 0) {
                    this.d0 = i12 + 1;
                    rtVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.d0;
                this.d0 = i13 + 1;
                this.P = i13;
            }
            bbb bbbVar7 = pbbVar.e;
            if (bbbVar7 != null && !bbbVar7.l && !bbbVar7.a) {
                int i14 = this.d0;
                if (i14 > 0) {
                    this.d0 = i14 + 1;
                    rtVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.d0;
                this.d0 = i15 + 1;
                this.n = i15;
            }
            bbb bbbVar8 = pbbVar.N;
            if (bbbVar8 != null && !bbbVar8.l && !bbbVar8.a) {
                int i16 = this.d0;
                if (i16 > 0) {
                    this.d0 = i16 + 1;
                    rtVar2.add(Integer.valueOf(i16));
                }
                int i17 = this.d0;
                this.d0 = i17 + 1;
                this.Q = i17;
            }
            if (arrayList4.size() > 0) {
                int i18 = this.d0;
                if (i18 > 0) {
                    this.d0 = i18 + 1;
                    rtVar2.add(Integer.valueOf(i18));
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
                int size3 = pbbVar.O.size();
                int i21 = this.d0;
                if (size2 != size3) {
                    this.d0 = i21 + 1;
                    this.a0 = i21;
                } else {
                    this.d0 = i21 + 1;
                    rtVar.add(Integer.valueOf(i21));
                }
            }
            if (arrayList3.size() > 0) {
                int i22 = this.d0;
                if (i22 > 0) {
                    this.d0 = i22 + 1;
                    rtVar2.add(Integer.valueOf(i22));
                }
                int i23 = this.d0;
                int i24 = i23 + 1;
                this.U = i23;
                this.d0 = i23 + 2;
                this.V = i24;
                int size4 = arrayList3.size() + i24;
                this.W = size4 - 1;
                this.d0 = size4 + 1;
                rtVar.add(Integer.valueOf(size4));
            }
            if (arrayList2.size() > 0) {
                int i25 = this.d0;
                if (i25 > 0) {
                    this.d0 = i25 + 1;
                    rtVar2.add(Integer.valueOf(i25));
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
                rtVar.add(Integer.valueOf(i28));
                int i29 = this.d0;
                this.d0 = i29 + 1;
                rtVar2.add(Integer.valueOf(i29));
                return;
            }
            return;
        }
        if (pbbVar.f != null) {
            int i30 = this.d0;
            this.c = i30;
            this.d0 = i30 + 2;
            this.d = i30 + 1;
        }
        bbb bbbVar9 = pbbVar.d;
        if (bbbVar9 != null && !bbbVar9.l) {
            int i31 = this.d0;
            if (i31 > 0) {
                this.d0 = i31 + 1;
                rtVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.d0;
            this.d0 = i32 + 1;
            this.e = i32;
        }
        bbb bbbVar10 = pbbVar.h;
        if (bbbVar10 != null && !bbbVar10.l) {
            int i33 = this.d0;
            if (i33 > 0) {
                this.d0 = i33 + 1;
                rtVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.d0;
            this.d0 = i34 + 1;
            this.h = i34;
        }
        bbb bbbVar11 = pbbVar.y;
        if (bbbVar11 != null && !bbbVar11.l) {
            int i35 = this.d0;
            if (i35 > 0) {
                this.d0 = i35 + 1;
                rtVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.d0;
            this.d0 = i36 + 1;
            this.E = i36;
        }
        bbb bbbVar12 = pbbVar.e;
        if (bbbVar12 != null && !bbbVar12.l) {
            int i37 = this.d0;
            if (i37 > 0) {
                this.d0 = i37 + 1;
                rtVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.d0;
            this.d0 = i38 + 1;
            this.n = i38;
        }
        bbb bbbVar13 = pbbVar.s;
        if (bbbVar13 != null && !bbbVar13.l) {
            int i39 = this.d0;
            if (i39 > 0) {
                this.d0 = i39 + 1;
                rtVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.d0;
            this.d0 = i40 + 1;
            this.w = i40;
        }
        bbb bbbVar14 = pbbVar.w;
        if (bbbVar14 != null && !bbbVar14.l) {
            int i41 = this.d0;
            if (i41 > 0) {
                this.d0 = i41 + 1;
                rtVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.d0;
            this.d0 = i42 + 1;
            this.x = i42;
        }
        bbb bbbVar15 = pbbVar.x;
        if (bbbVar15 != null && !bbbVar15.l) {
            int i43 = this.d0;
            if (i43 > 0) {
                this.d0 = i43 + 1;
                rtVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.d0;
            this.d0 = i44 + 1;
            this.y = i44;
        }
        bbb bbbVar16 = pbbVar.n;
        if (bbbVar16 != null && !bbbVar16.l) {
            int i45 = this.d0;
            if (i45 > 0) {
                this.d0 = i45 + 1;
                rtVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.d0;
            this.d0 = i46 + 1;
            this.r = i46;
        }
        bbb bbbVar17 = pbbVar.r;
        if (bbbVar17 != null && !bbbVar17.k && !bbbVar17.a) {
            int i47 = this.d0;
            if (i47 > 0) {
                this.d0 = i47 + 1;
                rtVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.d0;
            this.d0 = i48 + 1;
            this.s = i48;
        }
        bbb bbbVar18 = pbbVar.E;
        if (bbbVar18 != null && !bbbVar18.l && !bbbVar18.a) {
            int i49 = this.d0;
            if (i49 > 0) {
                this.d0 = i49 + 1;
                rtVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.d0;
            this.d0 = i50 + 1;
            this.F = i50;
        }
        bbb bbbVar19 = pbbVar.F;
        if (bbbVar19 != null && !bbbVar19.l && !bbbVar19.a) {
            int i51 = this.d0;
            if (i51 > 0) {
                this.d0 = i51 + 1;
                rtVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.d0;
            this.d0 = i52 + 1;
            this.G = i52;
        }
        bbb bbbVar20 = pbbVar.G;
        if (bbbVar20 != null && !bbbVar20.l && !bbbVar20.a) {
            int i53 = this.d0;
            if (i53 > 0) {
                this.d0 = i53 + 1;
                rtVar2.add(Integer.valueOf(i53));
            }
            int i54 = this.d0;
            this.d0 = i54 + 1;
            this.H = i54;
        }
        int i55 = this.d0;
        this.d0 = i55 + 1;
        rtVar2.add(Integer.valueOf(i55));
        if (arrayList.size() > 0) {
            int i56 = this.d0;
            int i57 = i56 + 1;
            this.I = i56;
            this.d0 = i56 + 2;
            this.J = i57;
            int size6 = arrayList.size() + i57;
            this.K = size6 - 1;
            this.d0 = size6;
            int size7 = pbbVar.w0.size();
            int size8 = pbbVar.v0.size();
            int i58 = this.d0;
            if (size7 != size8) {
                this.d0 = i58 + 1;
                this.f = i58;
            } else {
                this.d0 = i58 + 1;
                rtVar.add(Integer.valueOf(i58));
            }
            int i59 = this.d0;
            this.d0 = i59 + 1;
            rtVar2.add(Integer.valueOf(i59));
        }
    }

    @Override // fg9
    public final int b() {
        return this.d0;
    }

    @Override // fg9
    public final long c(int i) {
        if (i >= this.J && i < this.K) {
            return ((mbb) this.e0.z0.get(i - r0)).b();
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

    @Override // fg9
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
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        xa7 xa7Var;
        float f;
        xa7 xa7Var2;
        mbb mbbVar;
        CharSequence charSequence;
        mbb mbbVar2;
        View view = bh9Var.a;
        pbb pbbVar = this.e0;
        ArrayList arrayList = pbbVar.z0;
        ArrayList arrayList2 = pbbVar.P;
        boolean z = pbbVar.c0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((abb) view).e(this.e == i ? pbbVar.d : this.h == i ? pbbVar.h : this.r == i ? pbbVar.n : this.w == i ? pbbVar.s : this.x == i ? pbbVar.w : this.s == i ? pbbVar.r : this.n == i ? pbbVar.e : this.E == i ? pbbVar.y : this.F == i ? pbbVar.E : this.G == i ? pbbVar.F : this.H == i ? pbbVar.G : this.L == i ? pbbVar.I : this.M == i ? pbbVar.J : this.N == i ? pbbVar.K : this.O == i ? pbbVar.L : this.P == i ? pbbVar.M : this.Q == i ? pbbVar.N : pbbVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                cm1 cm1Var = (cm1) view;
                cm1Var.c(true);
                cm1Var.b(pbbVar.g0, pbbVar.f0);
                cm1Var.setPadding(0, bm.M(16.0f), 0, bm.M(16.0f));
                if (i == this.c) {
                    cm1Var.setTitle(fi6.M0(2131744455, "StatisticOverview"));
                    return;
                }
                if (i == this.U) {
                    cm1Var.setTitle(fi6.M0(2131743592, "TopAdmins"));
                    return;
                }
                if (i == this.X) {
                    cm1Var.setTitle(fi6.M0(2131743589, "TopInviters"));
                    return;
                } else {
                    if (i == this.R) {
                        cm1Var.setTitle(fi6.M0(2131743588, "TopMembers"));
                        return;
                    }
                    cm1Var.c(false);
                    cm1Var.setPadding(bm.M(2.0f), bm.M(15.0f), bm.M(2.0f), bm.M(6.0f));
                    cm1Var.setTitle(fi6.M0(2131746007, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((zp6) view).b(R.drawable.arrow_more, 5, fi6.G(pbbVar.O.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            jbb jbbVar = (jbb) view;
            if (z) {
                jbbVar.setData(pbbVar.H);
                return;
            }
            kbb kbbVar = pbbVar.f;
            TextView[] textViewArr = jbbVar.a;
            TextView[] textViewArr2 = jbbVar.c;
            TextView[] textViewArr3 = jbbVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(kbbVar.b);
                        textViewArr3[i2].setText(kbbVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(kbbVar.d ? vxb.r6 : vxb.j7));
                        textViewArr2[i2].setText(kbbVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(kbbVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(kbbVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(kbbVar.f);
                        textViewArr3[i2].setText(kbbVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(kbbVar.h ? vxb.r6 : vxb.j7));
                        textViewArr2[i2].setText(kbbVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(kbbVar.z);
                        textViewArr3[i2].setText(kbbVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(kbbVar.B ? vxb.r6 : vxb.j7));
                        textViewArr2[i2].setText(kbbVar.y);
                        if (!kbbVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(kbbVar.j);
                        textViewArr3[i2].setText(kbbVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(kbbVar.l ? vxb.r6 : vxb.j7));
                        textViewArr2[i2].setText(kbbVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(kbbVar.E);
                        textViewArr3[i2].setText(kbbVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(kbbVar.G ? vxb.r6 : vxb.j7));
                        textViewArr2[i2].setText(kbbVar.D);
                        if (!kbbVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(kbbVar.p);
                        textViewArr3[i2].setText(kbbVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(kbbVar.r ? vxb.r6 : vxb.j7));
                        textViewArr2[i2].setText(kbbVar.o);
                        if (!kbbVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(kbbVar.u);
                        textViewArr3[i2].setText(kbbVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(kbbVar.w ? vxb.r6 : vxb.j7));
                        textViewArr2[i2].setText(kbbVar.t);
                        if (!kbbVar.x) {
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
            for (int i4 = 0; i4 < jbbVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) jbbVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            jbbVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.V;
            if (i >= i5 && i <= this.W) {
                ((sbb) view).setData((ibb) pbbVar.R.get(i - i5));
                return;
            }
            int i6 = this.S;
            if (i >= i6 && i <= this.T) {
                ((sbb) view).setData((ibb) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.Y;
            if (i < i7 || i > this.Z) {
                return;
            }
            ((sbb) view).setData((ibb) pbbVar.Q.get(i - i7));
            return;
        }
        int i8 = i - this.J;
        mbb mbbVar3 = (mbb) arrayList.get(i8);
        sbb sbbVar = (sbb) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = sbbVar.f;
        TextView textView2 = sbbVar.d;
        ad0 ad0Var = sbbVar.n;
        TLRPC.ChatFull chatFull = sbbVar.x;
        qbb qbbVar = sbbVar.a;
        sbbVar.w = mbbVar3;
        sbbVar.y = !z2;
        xa7 xa7Var3 = mbbVar3.b;
        ArrayList arrayList3 = xa7Var3.p0;
        if (arrayList3 != null) {
            xa7Var = xa7Var3;
            f = 1.0f;
            qbbVar.j(qt5.f(uf4.x(arrayList3, bm.a1(false), false, null, false), xa7Var3.n0), "50_50", qt5.f(uf4.x(xa7Var3.p0, 50, false, null, false), xa7Var3.n0), "b1", 0, xa7Var);
            qbbVar.setRoundRadius(bm.M(9.0f));
            qbbVar.setScaleX(0.96f);
            qbbVar.setScaleY(0.96f);
        } else {
            xa7Var = xa7Var3;
            f = 1.0f;
            if (chatFull.chat_photo.sizes.size() <= 0) {
                xa7Var2 = xa7Var;
                mbbVar = mbbVar3;
                TLRPC.Chat M0 = ij7.s1(wkc.t0).M0(Long.valueOf(chatFull.id));
                ad0Var.p(M0);
                qbbVar.g(M0, ad0Var);
                qbbVar.setRoundRadius(bm.M(46.0f) >> 1);
                qbbVar.setScaleX(1.0f);
                qbbVar.setScaleY(1.0f);
                if (xa7Var2.y4()) {
                    qbbVar.setScaleX(f);
                    qbbVar.setScaleY(f);
                    qbbVar.setRoundRadius(bm.M(46.0f) >> 1);
                }
                if (!xa7Var2.K3()) {
                    charSequence = go4.p(xa7Var2.z1(true).trim(), ", ", xa7Var2.x1(true).trim());
                } else if (xa7Var2.y4()) {
                    charSequence = fi6.M0(2131744295, null);
                } else {
                    charSequence = xa7Var2.z;
                    if (charSequence == null) {
                        charSequence = xa7Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                sbbVar.b.k(bm.M3(bm.M2(spannableStringBuilder), null));
                sbbVar.c.setText(String.format(fi6.J0(mbbVar.d(), "Views"), bm.p0(mbbVar.d(), 0)));
                mbbVar2 = mbbVar;
                Date date = new Date((mbbVar2.b != null ? 0L : r6.k.date) * 1000);
                sbbVar.e.setText(fi6.a0(null, null, 2131742240, fi6.D0().B0().format(date), fi6.D0().o0().format(date)));
                textView2.setText(bm.p0(mbbVar2.a(), 0));
                textView.setText(bm.p0(mbbVar2.c(), 0));
                textView2.setVisibility(mbbVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(mbbVar2.c() == 0 ? 8 : 0);
                sbbVar.invalidate();
                if (mbbVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
                    sbbVar.setImageViewAction(null);
                    return;
                } else {
                    sbbVar.setImageViewAction(new gy8(this, mbbVar2, (byte) 24));
                    return;
                }
            }
            qbbVar.o(qt5.i(chatFull.chat_photo.sizes.get(0), chatFull.chat_photo), "50_50", null, null, sbbVar.x);
            qbbVar.setRoundRadius(bm.M(46.0f) >> 1);
            qbbVar.setScaleX(0.96f);
            qbbVar.setScaleY(0.96f);
        }
        mbbVar = mbbVar3;
        xa7Var2 = xa7Var;
        if (xa7Var2.y4()) {
        }
        if (!xa7Var2.K3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        sbbVar.b.k(bm.M3(bm.M2(spannableStringBuilder2), null));
        sbbVar.c.setText(String.format(fi6.J0(mbbVar.d(), "Views"), bm.p0(mbbVar.d(), 0)));
        mbbVar2 = mbbVar;
        Date date2 = new Date((mbbVar2.b != null ? 0L : r6.k.date) * 1000);
        sbbVar.e.setText(fi6.a0(null, null, 2131742240, fi6.D0().B0().format(date2), fi6.D0().o0().format(date2)));
        textView2.setText(bm.p0(mbbVar2.a(), 0));
        textView.setText(bm.p0(mbbVar2.c(), 0));
        textView2.setVisibility(mbbVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(mbbVar2.c() == 0 ? 8 : 0);
        sbbVar.invalidate();
        if (mbbVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View wlaVar;
        int i2;
        pbb pbbVar = this.e0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) pbbVar).currentAccount;
            wlaVar = new rab(pbbVar, context, i2, i, pbbVar.a0);
            wlaVar.setWillNotDraw(false);
        } else if (i == 9) {
            wlaVar = new sab(viewGroup.getContext(), pbbVar.a, pbbVar.getResourceProvider());
            wlaVar.setWillNotDraw(false);
        } else if (i == 11) {
            wlaVar = new kh6(viewGroup.getContext());
        } else if (i == 12) {
            wlaVar = new r54(viewGroup.getContext(), bm.M(15.0f));
        } else if (i == 13) {
            tab tabVar = new tab(viewGroup.getContext(), null);
            tabVar.setWillNotDraw(false);
            tabVar.setPadding(tabVar.getPaddingLeft(), bm.M(16.0f), tabVar.getRight(), bm.M(16.0f));
            wlaVar = tabVar;
        } else if (i == 14) {
            wlaVar = new jbb(viewGroup.getContext(), pbbVar.c0 ? 2 : 4);
        } else if (i == 15) {
            zp6 zp6Var = new zp6(viewGroup.getContext(), null);
            zp6Var.a(vxb.p6, vxb.o6);
            wlaVar = zp6Var;
        } else {
            wlaVar = new wla(viewGroup.getContext(), 0, 0);
        }
        return a37.h(wlaVar, wlaVar, -1, -2);
    }
}
