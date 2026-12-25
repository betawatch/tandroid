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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sjb extends tn9 {
    public int d;
    public int g0;
    public final /* synthetic */ mkb h0;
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
    public int b0 = -1;
    public int c0 = -1;
    public int d0 = -1;
    public final tu e0 = new tu(0);
    public final tu f0 = new tu(0);

    public sjb(mkb mkbVar) {
        this.h0 = mkbVar;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return i == 9 || i == 15;
    }

    public final void E() {
        this.e = -1;
        this.h = -1;
        this.r = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.M = -1;
        this.N = -1;
        this.f = -1;
        this.L = -1;
        this.s = -1;
        this.n = -1;
        this.H = -1;
        this.K = -1;
        this.J = -1;
        this.I = -1;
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
        this.b0 = -1;
        this.c0 = -1;
        this.d0 = -1;
        this.g0 = 0;
        tu tuVar = this.f0;
        tuVar.clear();
        tu tuVar2 = this.e0;
        tuVar2.clear();
        mkb mkbVar = this.h0;
        ArrayList arrayList = mkbVar.C0;
        ArrayList arrayList2 = mkbVar.T;
        ArrayList arrayList3 = mkbVar.U;
        ArrayList arrayList4 = mkbVar.S;
        if (mkbVar.f0) {
            if (mkbVar.K != null) {
                int i = this.g0;
                this.c = i;
                this.g0 = i + 2;
                this.d = i + 1;
            }
            zjb zjbVar = mkbVar.d;
            if (zjbVar != null && !zjbVar.l) {
                int i2 = this.g0;
                if (i2 > 0) {
                    this.g0 = i2 + 1;
                    tuVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.g0;
                this.g0 = i3 + 1;
                this.e = i3;
            }
            zjb zjbVar2 = mkbVar.L;
            if (zjbVar2 != null && !zjbVar2.l) {
                int i4 = this.g0;
                if (i4 > 0) {
                    this.g0 = i4 + 1;
                    tuVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.g0;
                this.g0 = i5 + 1;
                this.O = i5;
            }
            zjb zjbVar3 = mkbVar.M;
            if (zjbVar3 != null && !zjbVar3.l && !zjbVar3.a) {
                int i6 = this.g0;
                if (i6 > 0) {
                    this.g0 = i6 + 1;
                    tuVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.g0;
                this.g0 = i7 + 1;
                this.P = i7;
            }
            zjb zjbVar4 = mkbVar.N;
            if (zjbVar4 != null && !zjbVar4.l && !zjbVar4.a) {
                int i8 = this.g0;
                if (i8 > 0) {
                    this.g0 = i8 + 1;
                    tuVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.g0;
                this.g0 = i9 + 1;
                this.Q = i9;
            }
            zjb zjbVar5 = mkbVar.O;
            if (zjbVar5 != null && !zjbVar5.l && !zjbVar5.a) {
                int i10 = this.g0;
                if (i10 > 0) {
                    this.g0 = i10 + 1;
                    tuVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.g0;
                this.g0 = i11 + 1;
                this.R = i11;
            }
            zjb zjbVar6 = mkbVar.P;
            if (zjbVar6 != null && !zjbVar6.l && !zjbVar6.a) {
                int i12 = this.g0;
                if (i12 > 0) {
                    this.g0 = i12 + 1;
                    tuVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.g0;
                this.g0 = i13 + 1;
                this.S = i13;
            }
            zjb zjbVar7 = mkbVar.e;
            if (zjbVar7 != null && !zjbVar7.l && !zjbVar7.a) {
                int i14 = this.g0;
                if (i14 > 0) {
                    this.g0 = i14 + 1;
                    tuVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.g0;
                this.g0 = i15 + 1;
                this.n = i15;
            }
            zjb zjbVar8 = mkbVar.Q;
            if (zjbVar8 != null && !zjbVar8.l && !zjbVar8.a) {
                int i16 = this.g0;
                if (i16 > 0) {
                    this.g0 = i16 + 1;
                    tuVar2.add(Integer.valueOf(i16));
                }
                int i17 = this.g0;
                this.g0 = i17 + 1;
                this.T = i17;
            }
            if (arrayList4.size() > 0) {
                int i18 = this.g0;
                if (i18 > 0) {
                    this.g0 = i18 + 1;
                    tuVar2.add(Integer.valueOf(i18));
                }
                int i19 = this.g0;
                int i20 = i19 + 1;
                this.U = i19;
                this.g0 = i19 + 2;
                this.V = i20;
                int size = arrayList4.size() + i20;
                this.W = size - 1;
                this.g0 = size;
                int size2 = arrayList4.size();
                int size3 = mkbVar.R.size();
                int i21 = this.g0;
                if (size2 != size3) {
                    this.g0 = i21 + 1;
                    this.d0 = i21;
                } else {
                    this.g0 = i21 + 1;
                    tuVar.add(Integer.valueOf(i21));
                }
            }
            if (arrayList3.size() > 0) {
                int i22 = this.g0;
                if (i22 > 0) {
                    this.g0 = i22 + 1;
                    tuVar2.add(Integer.valueOf(i22));
                }
                int i23 = this.g0;
                int i24 = i23 + 1;
                this.X = i23;
                this.g0 = i23 + 2;
                this.Y = i24;
                int size4 = arrayList3.size() + i24;
                this.Z = size4 - 1;
                this.g0 = size4 + 1;
                tuVar.add(Integer.valueOf(size4));
            }
            if (arrayList2.size() > 0) {
                int i25 = this.g0;
                if (i25 > 0) {
                    this.g0 = i25 + 1;
                    tuVar2.add(Integer.valueOf(i25));
                }
                int i26 = this.g0;
                int i27 = i26 + 1;
                this.a0 = i26;
                this.g0 = i26 + 2;
                this.b0 = i27;
                int size5 = arrayList2.size() + i27;
                this.c0 = size5 - 1;
                this.g0 = size5;
            }
            int i28 = this.g0;
            if (i28 > 0) {
                this.g0 = i28 + 1;
                tuVar.add(Integer.valueOf(i28));
                int i29 = this.g0;
                this.g0 = i29 + 1;
                tuVar2.add(Integer.valueOf(i29));
                return;
            }
            return;
        }
        if (mkbVar.f != null) {
            int i30 = this.g0;
            this.c = i30;
            this.g0 = i30 + 2;
            this.d = i30 + 1;
        }
        zjb zjbVar9 = mkbVar.d;
        if (zjbVar9 != null && !zjbVar9.l) {
            int i31 = this.g0;
            if (i31 > 0) {
                this.g0 = i31 + 1;
                tuVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.g0;
            this.g0 = i32 + 1;
            this.e = i32;
        }
        zjb zjbVar10 = mkbVar.h;
        if (zjbVar10 != null && !zjbVar10.l) {
            int i33 = this.g0;
            if (i33 > 0) {
                this.g0 = i33 + 1;
                tuVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.g0;
            this.g0 = i34 + 1;
            this.h = i34;
        }
        zjb zjbVar11 = mkbVar.y;
        if (zjbVar11 != null && !zjbVar11.l) {
            int i35 = this.g0;
            if (i35 > 0) {
                this.g0 = i35 + 1;
                tuVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.g0;
            this.g0 = i36 + 1;
            this.H = i36;
        }
        zjb zjbVar12 = mkbVar.e;
        if (zjbVar12 != null && !zjbVar12.l) {
            int i37 = this.g0;
            if (i37 > 0) {
                this.g0 = i37 + 1;
                tuVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.g0;
            this.g0 = i38 + 1;
            this.n = i38;
        }
        zjb zjbVar13 = mkbVar.s;
        if (zjbVar13 != null && !zjbVar13.l) {
            int i39 = this.g0;
            if (i39 > 0) {
                this.g0 = i39 + 1;
                tuVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.g0;
            this.g0 = i40 + 1;
            this.w = i40;
        }
        zjb zjbVar14 = mkbVar.w;
        if (zjbVar14 != null && !zjbVar14.l) {
            int i41 = this.g0;
            if (i41 > 0) {
                this.g0 = i41 + 1;
                tuVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.g0;
            this.g0 = i42 + 1;
            this.x = i42;
        }
        zjb zjbVar15 = mkbVar.x;
        if (zjbVar15 != null && !zjbVar15.l) {
            int i43 = this.g0;
            if (i43 > 0) {
                this.g0 = i43 + 1;
                tuVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.g0;
            this.g0 = i44 + 1;
            this.y = i44;
        }
        zjb zjbVar16 = mkbVar.n;
        if (zjbVar16 != null && !zjbVar16.l) {
            int i45 = this.g0;
            if (i45 > 0) {
                this.g0 = i45 + 1;
                tuVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.g0;
            this.g0 = i46 + 1;
            this.r = i46;
        }
        zjb zjbVar17 = mkbVar.r;
        if (zjbVar17 != null && !zjbVar17.k && !zjbVar17.a) {
            int i47 = this.g0;
            if (i47 > 0) {
                this.g0 = i47 + 1;
                tuVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.g0;
            this.g0 = i48 + 1;
            this.s = i48;
        }
        zjb zjbVar18 = mkbVar.H;
        if (zjbVar18 != null && !zjbVar18.l && !zjbVar18.a) {
            int i49 = this.g0;
            if (i49 > 0) {
                this.g0 = i49 + 1;
                tuVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.g0;
            this.g0 = i50 + 1;
            this.I = i50;
        }
        zjb zjbVar19 = mkbVar.I;
        if (zjbVar19 != null && !zjbVar19.l && !zjbVar19.a) {
            int i51 = this.g0;
            if (i51 > 0) {
                this.g0 = i51 + 1;
                tuVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.g0;
            this.g0 = i52 + 1;
            this.J = i52;
        }
        zjb zjbVar20 = mkbVar.J;
        if (zjbVar20 != null && !zjbVar20.l && !zjbVar20.a) {
            int i53 = this.g0;
            if (i53 > 0) {
                this.g0 = i53 + 1;
                tuVar2.add(Integer.valueOf(i53));
            }
            int i54 = this.g0;
            this.g0 = i54 + 1;
            this.K = i54;
        }
        int i55 = this.g0;
        this.g0 = i55 + 1;
        tuVar2.add(Integer.valueOf(i55));
        if (arrayList.size() > 0) {
            int i56 = this.g0;
            int i57 = i56 + 1;
            this.L = i56;
            this.g0 = i56 + 2;
            this.M = i57;
            int size6 = arrayList.size() + i57;
            this.N = size6 - 1;
            this.g0 = size6;
            int size7 = mkbVar.z0.size();
            int size8 = mkbVar.y0.size();
            int i58 = this.g0;
            if (size7 != size8) {
                this.g0 = i58 + 1;
                this.f = i58;
            } else {
                this.g0 = i58 + 1;
                tuVar.add(Integer.valueOf(i58));
            }
            int i59 = this.g0;
            this.g0 = i59 + 1;
            tuVar2.add(Integer.valueOf(i59));
        }
    }

    @Override // zn9
    public final int b() {
        return this.g0;
    }

    @Override // zn9
    public final long c(int i) {
        if (i >= this.M && i < this.N) {
            return ((kkb) this.h0.C0.get(i - r0)).b();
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
        if (i == this.H) {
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
        if (i == this.O) {
            return 10L;
        }
        if (i == this.P) {
            return 11L;
        }
        if (i == this.Q) {
            return 12L;
        }
        if (i == this.R) {
            return 13L;
        }
        if (i == this.S) {
            return 14L;
        }
        if (i == this.T) {
            return 15L;
        }
        if (i == this.I) {
            return 16L;
        }
        if (i == this.J) {
            return 17L;
        }
        return i == this.K ? 18L : -1L;
    }

    @Override // zn9
    public final int d(int i) {
        if (i == this.e || i == this.h || i == this.n || i == this.H || i == this.S || i == this.O) {
            return 0;
        }
        if (i == this.r || i == this.s || i == this.J) {
            return 1;
        }
        if (i == this.w || i == this.x || i == this.P || i == this.R || i == this.I || i == this.K) {
            return 2;
        }
        if (i == this.y || i == this.Q || i == this.T) {
            return 4;
        }
        if (i >= this.M && i <= this.N) {
            return 9;
        }
        if (i == this.f) {
            return 11;
        }
        if (this.f0.contains(Integer.valueOf(i))) {
            return 12;
        }
        if (i == this.L || i == this.c || i == this.X || i == this.U || i == this.a0) {
            return 13;
        }
        if (i == this.d) {
            return 14;
        }
        if (i >= this.Y && i <= this.Z) {
            return 9;
        }
        if (i >= this.V && i <= this.W) {
            return 9;
        }
        if (i < this.b0 || i > this.c0) {
            return i == this.d0 ? 15 : 10;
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
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        qh7 qh7Var;
        float f;
        qh7 qh7Var2;
        kkb kkbVar;
        CharSequence charSequence;
        kkb kkbVar2;
        View view = vo9Var.a;
        mkb mkbVar = this.h0;
        ArrayList arrayList = mkbVar.C0;
        ArrayList arrayList2 = mkbVar.S;
        boolean z = mkbVar.f0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((yjb) view).e(this.e == i ? mkbVar.d : this.h == i ? mkbVar.h : this.r == i ? mkbVar.n : this.w == i ? mkbVar.s : this.x == i ? mkbVar.w : this.s == i ? mkbVar.r : this.n == i ? mkbVar.e : this.H == i ? mkbVar.y : this.I == i ? mkbVar.H : this.J == i ? mkbVar.I : this.K == i ? mkbVar.J : this.O == i ? mkbVar.L : this.P == i ? mkbVar.M : this.Q == i ? mkbVar.N : this.R == i ? mkbVar.O : this.S == i ? mkbVar.P : this.T == i ? mkbVar.Q : mkbVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                un1 un1Var = (un1) view;
                un1Var.c(true);
                un1Var.b(mkbVar.j0, mkbVar.i0);
                un1Var.setPadding(0, cn.M(16.0f), 0, cn.M(16.0f));
                if (i == this.c) {
                    un1Var.setTitle(uo6.M0(2131744348, "StatisticOverview"));
                    return;
                }
                if (i == this.X) {
                    un1Var.setTitle(uo6.M0(2131743483, "TopAdmins"));
                    return;
                }
                if (i == this.a0) {
                    un1Var.setTitle(uo6.M0(2131743480, "TopInviters"));
                    return;
                } else {
                    if (i == this.U) {
                        un1Var.setTitle(uo6.M0(2131743479, "TopMembers"));
                        return;
                    }
                    un1Var.c(false);
                    un1Var.setPadding(cn.M(2.0f), cn.M(15.0f), cn.M(2.0f), cn.M(6.0f));
                    un1Var.setTitle(uo6.M0(2131745929, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((sw6) view).b(R.drawable.arrow_more, 5, uo6.G(mkbVar.R.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            hkb hkbVar = (hkb) view;
            if (z) {
                hkbVar.setData(mkbVar.K);
                return;
            }
            ikb ikbVar = mkbVar.f;
            TextView[] textViewArr = hkbVar.a;
            TextView[] textViewArr2 = hkbVar.c;
            TextView[] textViewArr3 = hkbVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(ikbVar.b);
                        textViewArr3[i2].setText(ikbVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(ikbVar.d ? d7c.r6 : d7c.j7));
                        textViewArr2[i2].setText(ikbVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(ikbVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(ikbVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(ikbVar.f);
                        textViewArr3[i2].setText(ikbVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(ikbVar.h ? d7c.r6 : d7c.j7));
                        textViewArr2[i2].setText(ikbVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(ikbVar.z);
                        textViewArr3[i2].setText(ikbVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(ikbVar.B ? d7c.r6 : d7c.j7));
                        textViewArr2[i2].setText(ikbVar.y);
                        if (!ikbVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(ikbVar.j);
                        textViewArr3[i2].setText(ikbVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(ikbVar.l ? d7c.r6 : d7c.j7));
                        textViewArr2[i2].setText(ikbVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(ikbVar.E);
                        textViewArr3[i2].setText(ikbVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(ikbVar.G ? d7c.r6 : d7c.j7));
                        textViewArr2[i2].setText(ikbVar.D);
                        if (!ikbVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(ikbVar.p);
                        textViewArr3[i2].setText(ikbVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(ikbVar.r ? d7c.r6 : d7c.j7));
                        textViewArr2[i2].setText(ikbVar.o);
                        if (!ikbVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(ikbVar.u);
                        textViewArr3[i2].setText(ikbVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(ikbVar.w ? d7c.r6 : d7c.j7));
                        textViewArr2[i2].setText(ikbVar.t);
                        if (!ikbVar.x) {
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
            for (int i4 = 0; i4 < hkbVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) hkbVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            hkbVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.Y;
            if (i >= i5 && i <= this.Z) {
                ((pkb) view).setData((gkb) mkbVar.U.get(i - i5));
                return;
            }
            int i6 = this.V;
            if (i >= i6 && i <= this.W) {
                ((pkb) view).setData((gkb) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.b0;
            if (i < i7 || i > this.c0) {
                return;
            }
            ((pkb) view).setData((gkb) mkbVar.T.get(i - i7));
            return;
        }
        int i8 = i - this.M;
        kkb kkbVar3 = (kkb) arrayList.get(i8);
        pkb pkbVar = (pkb) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = pkbVar.f;
        TextView textView2 = pkbVar.d;
        le0 le0Var = pkbVar.n;
        TLRPC.ChatFull chatFull = pkbVar.x;
        nkb nkbVar = pkbVar.a;
        pkbVar.w = kkbVar3;
        pkbVar.y = !z2;
        qh7 qh7Var3 = kkbVar3.b;
        ArrayList arrayList3 = qh7Var3.p0;
        if (arrayList3 != null) {
            qh7Var = qh7Var3;
            f = 1.0f;
            nkbVar.j(tz5.f(mk4.y(arrayList3, cn.b1(false), false, null, false), qh7Var3.n0), "50_50", tz5.f(mk4.y(qh7Var3.p0, 50, false, null, false), qh7Var3.n0), "b1", 0, qh7Var);
            nkbVar.setRoundRadius(cn.M(9.0f));
            nkbVar.setScaleX(0.96f);
            nkbVar.setScaleY(0.96f);
        } else {
            qh7Var = qh7Var3;
            f = 1.0f;
            if (chatFull.chat_photo.sizes.size() <= 0) {
                qh7Var2 = qh7Var;
                kkbVar = kkbVar3;
                TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(Long.valueOf(chatFull.id));
                le0Var.p(O0);
                nkbVar.g(O0, le0Var);
                nkbVar.setRoundRadius(cn.M(46.0f) >> 1);
                nkbVar.setScaleX(1.0f);
                nkbVar.setScaleY(1.0f);
                if (qh7Var2.I4()) {
                    nkbVar.setScaleX(f);
                    nkbVar.setScaleY(f);
                    nkbVar.setRoundRadius(cn.M(46.0f) >> 1);
                }
                if (!qh7Var2.U3()) {
                    charSequence = pl4.r(qh7Var2.C1(true).trim(), ", ", qh7Var2.A1(true).trim());
                } else if (qh7Var2.I4()) {
                    charSequence = uo6.M0(2131744188, null);
                } else {
                    charSequence = qh7Var2.z;
                    if (charSequence == null) {
                        charSequence = qh7Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                pkbVar.b.k(cn.N3(cn.N2(spannableStringBuilder), null));
                pkbVar.c.setText(String.format(uo6.J0(kkbVar.d(), "Views"), cn.p0(kkbVar.d(), 0)));
                kkbVar2 = kkbVar;
                Date date = new Date((kkbVar2.b != null ? 0L : r6.k.date) * 1000);
                pkbVar.e.setText(uo6.a0(null, null, 2131742129, uo6.D0().B0().format(date), uo6.D0().o0().format(date)));
                textView2.setText(cn.p0(kkbVar2.a(), 0));
                textView.setText(cn.p0(kkbVar2.c(), 0));
                textView2.setVisibility(kkbVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(kkbVar2.c() == 0 ? 8 : 0);
                pkbVar.invalidate();
                if (kkbVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
                    pkbVar.setImageViewAction(null);
                    return;
                } else {
                    pkbVar.setImageViewAction(new t59(this, kkbVar2, (byte) 24));
                    return;
                }
            }
            nkbVar.o(tz5.i(chatFull.chat_photo.sizes.get(0), chatFull.chat_photo), "50_50", null, null, pkbVar.x);
            nkbVar.setRoundRadius(cn.M(46.0f) >> 1);
            nkbVar.setScaleX(0.96f);
            nkbVar.setScaleY(0.96f);
        }
        kkbVar = kkbVar3;
        qh7Var2 = qh7Var;
        if (qh7Var2.I4()) {
        }
        if (!qh7Var2.U3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        pkbVar.b.k(cn.N3(cn.N2(spannableStringBuilder2), null));
        pkbVar.c.setText(String.format(uo6.J0(kkbVar.d(), "Views"), cn.p0(kkbVar.d(), 0)));
        kkbVar2 = kkbVar;
        Date date2 = new Date((kkbVar2.b != null ? 0L : r6.k.date) * 1000);
        pkbVar.e.setText(uo6.a0(null, null, 2131742129, uo6.D0().B0().format(date2), uo6.D0().o0().format(date2)));
        textView2.setText(cn.p0(kkbVar2.a(), 0));
        textView.setText(cn.p0(kkbVar2.c(), 0));
        textView2.setVisibility(kkbVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(kkbVar2.c() == 0 ? 8 : 0);
        pkbVar.invalidate();
        if (kkbVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View quaVar;
        int i2;
        mkb mkbVar = this.h0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) mkbVar).currentAccount;
            quaVar = new pjb(mkbVar, context, i2, i, mkbVar.d0);
            quaVar.setWillNotDraw(false);
        } else if (i == 9) {
            quaVar = new qjb(viewGroup.getContext(), mkbVar.a, mkbVar.getResourceProvider());
            quaVar.setWillNotDraw(false);
        } else if (i == 11) {
            quaVar = new zn6(viewGroup.getContext());
        } else if (i == 12) {
            quaVar = new s94(viewGroup.getContext(), cn.M(15.0f));
        } else if (i == 13) {
            rjb rjbVar = new rjb(viewGroup.getContext(), null);
            rjbVar.setWillNotDraw(false);
            rjbVar.setPadding(rjbVar.getPaddingLeft(), cn.M(16.0f), rjbVar.getRight(), cn.M(16.0f));
            quaVar = rjbVar;
        } else if (i == 14) {
            quaVar = new hkb(viewGroup.getContext(), mkbVar.f0 ? 2 : 4);
        } else if (i == 15) {
            sw6 sw6Var = new sw6(viewGroup.getContext(), null);
            sw6Var.a(d7c.p6, d7c.o6);
            quaVar = sw6Var;
        } else {
            quaVar = new qua(viewGroup.getContext(), 0, 0);
        }
        return jz6.h(quaVar, quaVar, -1, -2);
    }
}
