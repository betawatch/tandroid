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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a4b extends qb9 {
    public int d;
    public int g0;
    public final /* synthetic */ t4b h0;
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
    public final eu e0 = new eu(0);
    public final eu f0 = new eu(0);

    public a4b(t4b t4bVar) {
        this.h0 = t4bVar;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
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
        eu euVar = this.f0;
        euVar.clear();
        eu euVar2 = this.e0;
        euVar2.clear();
        t4b t4bVar = this.h0;
        ArrayList arrayList = t4bVar.C0;
        ArrayList arrayList2 = t4bVar.T;
        ArrayList arrayList3 = t4bVar.U;
        ArrayList arrayList4 = t4bVar.S;
        if (t4bVar.f0) {
            if (t4bVar.K != null) {
                int i = this.g0;
                this.c = i;
                this.g0 = i + 2;
                this.d = i + 1;
            }
            g4b g4bVar = t4bVar.d;
            if (g4bVar != null && !g4bVar.l) {
                int i2 = this.g0;
                if (i2 > 0) {
                    this.g0 = i2 + 1;
                    euVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.g0;
                this.g0 = i3 + 1;
                this.e = i3;
            }
            g4b g4bVar2 = t4bVar.L;
            if (g4bVar2 != null && !g4bVar2.l) {
                int i4 = this.g0;
                if (i4 > 0) {
                    this.g0 = i4 + 1;
                    euVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.g0;
                this.g0 = i5 + 1;
                this.O = i5;
            }
            g4b g4bVar3 = t4bVar.M;
            if (g4bVar3 != null && !g4bVar3.l && !g4bVar3.a) {
                int i6 = this.g0;
                if (i6 > 0) {
                    this.g0 = i6 + 1;
                    euVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.g0;
                this.g0 = i7 + 1;
                this.P = i7;
            }
            g4b g4bVar4 = t4bVar.N;
            if (g4bVar4 != null && !g4bVar4.l && !g4bVar4.a) {
                int i8 = this.g0;
                if (i8 > 0) {
                    this.g0 = i8 + 1;
                    euVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.g0;
                this.g0 = i9 + 1;
                this.Q = i9;
            }
            g4b g4bVar5 = t4bVar.O;
            if (g4bVar5 != null && !g4bVar5.l && !g4bVar5.a) {
                int i10 = this.g0;
                if (i10 > 0) {
                    this.g0 = i10 + 1;
                    euVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.g0;
                this.g0 = i11 + 1;
                this.R = i11;
            }
            g4b g4bVar6 = t4bVar.P;
            if (g4bVar6 != null && !g4bVar6.l && !g4bVar6.a) {
                int i12 = this.g0;
                if (i12 > 0) {
                    this.g0 = i12 + 1;
                    euVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.g0;
                this.g0 = i13 + 1;
                this.S = i13;
            }
            g4b g4bVar7 = t4bVar.e;
            if (g4bVar7 != null && !g4bVar7.l && !g4bVar7.a) {
                int i14 = this.g0;
                if (i14 > 0) {
                    this.g0 = i14 + 1;
                    euVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.g0;
                this.g0 = i15 + 1;
                this.n = i15;
            }
            g4b g4bVar8 = t4bVar.Q;
            if (g4bVar8 != null && !g4bVar8.l && !g4bVar8.a) {
                int i16 = this.g0;
                if (i16 > 0) {
                    this.g0 = i16 + 1;
                    euVar2.add(Integer.valueOf(i16));
                }
                int i17 = this.g0;
                this.g0 = i17 + 1;
                this.T = i17;
            }
            if (arrayList4.size() > 0) {
                int i18 = this.g0;
                if (i18 > 0) {
                    this.g0 = i18 + 1;
                    euVar2.add(Integer.valueOf(i18));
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
                int size3 = t4bVar.R.size();
                int i21 = this.g0;
                if (size2 != size3) {
                    this.g0 = i21 + 1;
                    this.d0 = i21;
                } else {
                    this.g0 = i21 + 1;
                    euVar.add(Integer.valueOf(i21));
                }
            }
            if (arrayList3.size() > 0) {
                int i22 = this.g0;
                if (i22 > 0) {
                    this.g0 = i22 + 1;
                    euVar2.add(Integer.valueOf(i22));
                }
                int i23 = this.g0;
                int i24 = i23 + 1;
                this.X = i23;
                this.g0 = i23 + 2;
                this.Y = i24;
                int size4 = arrayList3.size() + i24;
                this.Z = size4 - 1;
                this.g0 = size4 + 1;
                euVar.add(Integer.valueOf(size4));
            }
            if (arrayList2.size() > 0) {
                int i25 = this.g0;
                if (i25 > 0) {
                    this.g0 = i25 + 1;
                    euVar2.add(Integer.valueOf(i25));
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
                euVar.add(Integer.valueOf(i28));
                int i29 = this.g0;
                this.g0 = i29 + 1;
                euVar2.add(Integer.valueOf(i29));
                return;
            }
            return;
        }
        if (t4bVar.f != null) {
            int i30 = this.g0;
            this.c = i30;
            this.g0 = i30 + 2;
            this.d = i30 + 1;
        }
        g4b g4bVar9 = t4bVar.d;
        if (g4bVar9 != null && !g4bVar9.l) {
            int i31 = this.g0;
            if (i31 > 0) {
                this.g0 = i31 + 1;
                euVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.g0;
            this.g0 = i32 + 1;
            this.e = i32;
        }
        g4b g4bVar10 = t4bVar.h;
        if (g4bVar10 != null && !g4bVar10.l) {
            int i33 = this.g0;
            if (i33 > 0) {
                this.g0 = i33 + 1;
                euVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.g0;
            this.g0 = i34 + 1;
            this.h = i34;
        }
        g4b g4bVar11 = t4bVar.y;
        if (g4bVar11 != null && !g4bVar11.l) {
            int i35 = this.g0;
            if (i35 > 0) {
                this.g0 = i35 + 1;
                euVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.g0;
            this.g0 = i36 + 1;
            this.H = i36;
        }
        g4b g4bVar12 = t4bVar.e;
        if (g4bVar12 != null && !g4bVar12.l) {
            int i37 = this.g0;
            if (i37 > 0) {
                this.g0 = i37 + 1;
                euVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.g0;
            this.g0 = i38 + 1;
            this.n = i38;
        }
        g4b g4bVar13 = t4bVar.s;
        if (g4bVar13 != null && !g4bVar13.l) {
            int i39 = this.g0;
            if (i39 > 0) {
                this.g0 = i39 + 1;
                euVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.g0;
            this.g0 = i40 + 1;
            this.w = i40;
        }
        g4b g4bVar14 = t4bVar.w;
        if (g4bVar14 != null && !g4bVar14.l) {
            int i41 = this.g0;
            if (i41 > 0) {
                this.g0 = i41 + 1;
                euVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.g0;
            this.g0 = i42 + 1;
            this.x = i42;
        }
        g4b g4bVar15 = t4bVar.x;
        if (g4bVar15 != null && !g4bVar15.l) {
            int i43 = this.g0;
            if (i43 > 0) {
                this.g0 = i43 + 1;
                euVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.g0;
            this.g0 = i44 + 1;
            this.y = i44;
        }
        g4b g4bVar16 = t4bVar.n;
        if (g4bVar16 != null && !g4bVar16.l) {
            int i45 = this.g0;
            if (i45 > 0) {
                this.g0 = i45 + 1;
                euVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.g0;
            this.g0 = i46 + 1;
            this.r = i46;
        }
        g4b g4bVar17 = t4bVar.r;
        if (g4bVar17 != null && !g4bVar17.k && !g4bVar17.a) {
            int i47 = this.g0;
            if (i47 > 0) {
                this.g0 = i47 + 1;
                euVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.g0;
            this.g0 = i48 + 1;
            this.s = i48;
        }
        g4b g4bVar18 = t4bVar.H;
        if (g4bVar18 != null && !g4bVar18.l && !g4bVar18.a) {
            int i49 = this.g0;
            if (i49 > 0) {
                this.g0 = i49 + 1;
                euVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.g0;
            this.g0 = i50 + 1;
            this.I = i50;
        }
        g4b g4bVar19 = t4bVar.I;
        if (g4bVar19 != null && !g4bVar19.l && !g4bVar19.a) {
            int i51 = this.g0;
            if (i51 > 0) {
                this.g0 = i51 + 1;
                euVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.g0;
            this.g0 = i52 + 1;
            this.J = i52;
        }
        g4b g4bVar20 = t4bVar.J;
        if (g4bVar20 != null && !g4bVar20.l && !g4bVar20.a) {
            int i53 = this.g0;
            if (i53 > 0) {
                this.g0 = i53 + 1;
                euVar2.add(Integer.valueOf(i53));
            }
            int i54 = this.g0;
            this.g0 = i54 + 1;
            this.K = i54;
        }
        int i55 = this.g0;
        this.g0 = i55 + 1;
        euVar2.add(Integer.valueOf(i55));
        if (arrayList.size() > 0) {
            int i56 = this.g0;
            int i57 = i56 + 1;
            this.L = i56;
            this.g0 = i56 + 2;
            this.M = i57;
            int size6 = arrayList.size() + i57;
            this.N = size6 - 1;
            this.g0 = size6;
            int size7 = t4bVar.z0.size();
            int size8 = t4bVar.y0.size();
            int i58 = this.g0;
            if (size7 != size8) {
                this.g0 = i58 + 1;
                this.f = i58;
            } else {
                this.g0 = i58 + 1;
                euVar.add(Integer.valueOf(i58));
            }
            int i59 = this.g0;
            this.g0 = i59 + 1;
            euVar2.add(Integer.valueOf(i59));
        }
    }

    @Override // vb9
    public final int b() {
        return this.g0;
    }

    @Override // vb9
    public final long c(int i) {
        if (i >= this.M && i < this.N) {
            return ((r4b) this.h0.C0.get(i - r0)).b();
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

    @Override // vb9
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
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        z77 z77Var;
        float f;
        z77 z77Var2;
        r4b r4bVar;
        CharSequence charSequence;
        r4b r4bVar2;
        View view = rc9Var.a;
        t4b t4bVar = this.h0;
        ArrayList arrayList = t4bVar.C0;
        ArrayList arrayList2 = t4bVar.S;
        boolean z = t4bVar.f0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((x3b) view).e(this.e == i ? t4bVar.d : this.h == i ? t4bVar.h : this.r == i ? t4bVar.n : this.w == i ? t4bVar.s : this.x == i ? t4bVar.w : this.s == i ? t4bVar.r : this.n == i ? t4bVar.e : this.H == i ? t4bVar.y : this.I == i ? t4bVar.H : this.J == i ? t4bVar.I : this.K == i ? t4bVar.J : this.O == i ? t4bVar.L : this.P == i ? t4bVar.M : this.Q == i ? t4bVar.N : this.R == i ? t4bVar.O : this.S == i ? t4bVar.P : this.T == i ? t4bVar.Q : t4bVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                nl1 nl1Var = (nl1) view;
                nl1Var.c(true);
                nl1Var.b(t4bVar.j0, t4bVar.i0);
                nl1Var.setPadding(0, pm.M(16.0f), 0, pm.M(16.0f));
                if (i == this.c) {
                    nl1Var.setTitle(rf6.M0(2131744313, "StatisticOverview"));
                    return;
                }
                if (i == this.X) {
                    nl1Var.setTitle(rf6.M0(2131743447, "TopAdmins"));
                    return;
                }
                if (i == this.a0) {
                    nl1Var.setTitle(rf6.M0(2131743444, "TopInviters"));
                    return;
                } else {
                    if (i == this.U) {
                        nl1Var.setTitle(rf6.M0(2131743443, "TopMembers"));
                        return;
                    }
                    nl1Var.c(false);
                    nl1Var.setPadding(pm.M(2.0f), pm.M(15.0f), pm.M(2.0f), pm.M(6.0f));
                    nl1Var.setTitle(rf6.M0(2131745896, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((kn6) view).b(R.drawable.arrow_more, 5, rf6.G(t4bVar.R.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            o4b o4bVar = (o4b) view;
            if (z) {
                o4bVar.setData(t4bVar.K);
                return;
            }
            p4b p4bVar = t4bVar.f;
            TextView[] textViewArr = o4bVar.a;
            TextView[] textViewArr2 = o4bVar.c;
            TextView[] textViewArr3 = o4bVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(p4bVar.b);
                        textViewArr3[i2].setText(p4bVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(p4bVar.d ? ave.r6 : ave.j7));
                        textViewArr2[i2].setText(p4bVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(p4bVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(p4bVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(p4bVar.f);
                        textViewArr3[i2].setText(p4bVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(p4bVar.h ? ave.r6 : ave.j7));
                        textViewArr2[i2].setText(p4bVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(p4bVar.z);
                        textViewArr3[i2].setText(p4bVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(p4bVar.B ? ave.r6 : ave.j7));
                        textViewArr2[i2].setText(p4bVar.y);
                        if (!p4bVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(p4bVar.j);
                        textViewArr3[i2].setText(p4bVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(p4bVar.l ? ave.r6 : ave.j7));
                        textViewArr2[i2].setText(p4bVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(p4bVar.E);
                        textViewArr3[i2].setText(p4bVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(p4bVar.G ? ave.r6 : ave.j7));
                        textViewArr2[i2].setText(p4bVar.D);
                        if (!p4bVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(p4bVar.p);
                        textViewArr3[i2].setText(p4bVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(p4bVar.r ? ave.r6 : ave.j7));
                        textViewArr2[i2].setText(p4bVar.o);
                        if (!p4bVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(p4bVar.u);
                        textViewArr3[i2].setText(p4bVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(p4bVar.w ? ave.r6 : ave.j7));
                        textViewArr2[i2].setText(p4bVar.t);
                        if (!p4bVar.x) {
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
            for (int i4 = 0; i4 < o4bVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) o4bVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            o4bVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.Y;
            if (i >= i5 && i <= this.Z) {
                ((u4b) view).setData((n4b) t4bVar.U.get(i - i5));
                return;
            }
            int i6 = this.V;
            if (i >= i6 && i <= this.W) {
                ((u4b) view).setData((n4b) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.b0;
            if (i < i7 || i > this.c0) {
                return;
            }
            ((u4b) view).setData((n4b) t4bVar.T.get(i - i7));
            return;
        }
        int i8 = i - this.M;
        r4b r4bVar3 = (r4b) arrayList.get(i8);
        u4b u4bVar = (u4b) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = u4bVar.f;
        TextView textView2 = u4bVar.d;
        nd0 nd0Var = u4bVar.n;
        lqb lqbVar = u4bVar.x;
        ku5 ku5Var = u4bVar.a;
        u4bVar.w = r4bVar3;
        u4bVar.y = !z2;
        z77 z77Var3 = r4bVar3.b;
        ArrayList arrayList3 = z77Var3.p0;
        if (arrayList3 != null) {
            z77Var = z77Var3;
            f = 1.0f;
            ku5Var.j(tq5.f(le4.y(arrayList3, pm.b1(false), false, null, false), z77Var3.n0), "50_50", tq5.f(le4.y(z77Var3.p0, 50, false, null, false), z77Var3.n0), "b1", 0, z77Var);
            ku5Var.setRoundRadius(pm.M(9.0f));
            ku5Var.setScaleX(0.96f);
            ku5Var.setScaleY(0.96f);
        } else {
            z77Var = z77Var3;
            f = 1.0f;
            if (lqbVar.chat_photo.sizes.size() <= 0) {
                z77Var2 = z77Var;
                r4bVar = r4bVar3;
                iqb O0 = gg7.w1(zhf.w0).O0(Long.valueOf(lqbVar.id));
                nd0Var.o(O0);
                ku5Var.g(O0, nd0Var);
                ku5Var.setRoundRadius(pm.M(46.0f) >> 1);
                ku5Var.setScaleX(1.0f);
                ku5Var.setScaleY(1.0f);
                if (z77Var2.K4()) {
                    ku5Var.setScaleX(f);
                    ku5Var.setScaleY(f);
                    ku5Var.setRoundRadius(pm.M(46.0f) >> 1);
                }
                if (!z77Var2.W3()) {
                    charSequence = of4.s(z77Var2.D1(true).trim(), ", ", z77Var2.B1(true).trim());
                } else if (z77Var2.K4()) {
                    charSequence = rf6.M0(2131744153, null);
                } else {
                    charSequence = z77Var2.z;
                    if (charSequence == null) {
                        charSequence = z77Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                u4bVar.b.k(pm.O3(pm.O2(spannableStringBuilder), null));
                u4bVar.c.setText(String.format(rf6.J0(r4bVar.d(), "Views"), pm.p0(r4bVar.d(), 0)));
                r4bVar2 = r4bVar;
                Date date = new Date((r4bVar2.b != null ? 0L : r6.k.date) * 1000);
                u4bVar.e.setText(rf6.a0(null, null, 2131742092, rf6.D0().B0().format(date), rf6.D0().o0().format(date)));
                textView2.setText(pm.p0(r4bVar2.a(), 0));
                textView.setText(pm.p0(r4bVar2.c(), 0));
                textView2.setVisibility(r4bVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(r4bVar2.c() == 0 ? 8 : 0);
                u4bVar.invalidate();
                if (r4bVar2.a instanceof ppc) {
                    u4bVar.setImageViewAction(null);
                    return;
                } else {
                    u4bVar.setImageViewAction(new su8(this, r4bVar2, (byte) 23));
                    return;
                }
            }
            ku5Var.o(tq5.j(lqbVar.chat_photo.sizes.get(0), lqbVar.chat_photo), "50_50", null, null, u4bVar.x);
            ku5Var.setRoundRadius(pm.M(46.0f) >> 1);
            ku5Var.setScaleX(0.96f);
            ku5Var.setScaleY(0.96f);
        }
        r4bVar = r4bVar3;
        z77Var2 = z77Var;
        if (z77Var2.K4()) {
        }
        if (!z77Var2.W3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        u4bVar.b.k(pm.O3(pm.O2(spannableStringBuilder2), null));
        u4bVar.c.setText(String.format(rf6.J0(r4bVar.d(), "Views"), pm.p0(r4bVar.d(), 0)));
        r4bVar2 = r4bVar;
        Date date2 = new Date((r4bVar2.b != null ? 0L : r6.k.date) * 1000);
        u4bVar.e.setText(rf6.a0(null, null, 2131742092, rf6.D0().B0().format(date2), rf6.D0().o0().format(date2)));
        textView2.setText(pm.p0(r4bVar2.a(), 0));
        textView.setText(pm.p0(r4bVar2.c(), 0));
        textView2.setVisibility(r4bVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(r4bVar2.c() == 0 ? 8 : 0);
        u4bVar.invalidate();
        if (r4bVar2.a instanceof ppc) {
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        t4b t4bVar = this.h0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) t4bVar).currentAccount;
            View x3bVar = new x3b(this, context, i2, i, t4bVar.d0);
            x3bVar.setWillNotDraw(false);
            view = x3bVar;
        } else if (i == 9) {
            View y3bVar = new y3b(viewGroup.getContext(), t4bVar.a, t4bVar.getResourceProvider());
            y3bVar.setWillNotDraw(false);
            view = y3bVar;
        } else if (i == 11) {
            view = new fe6(viewGroup.getContext());
        } else if (i == 12) {
            view = new b44(viewGroup.getContext(), pm.M(15.0f));
        } else if (i == 13) {
            View z3bVar = new z3b(viewGroup.getContext(), null);
            z3bVar.setWillNotDraw(false);
            z3bVar.setPadding(z3bVar.getPaddingLeft(), pm.M(16.0f), z3bVar.getRight(), pm.M(16.0f));
            view = z3bVar;
        } else if (i == 14) {
            view = new o4b(viewGroup.getContext(), t4bVar.f0 ? 2 : 4);
        } else if (i == 15) {
            kn6 kn6Var = new kn6(viewGroup.getContext(), null);
            kn6Var.a(ave.p6, ave.o6);
            view = kn6Var;
        } else {
            view = new iga(viewGroup.getContext(), 0, 0);
        }
        return zo6.j(view, view, -1, -2);
    }
}
