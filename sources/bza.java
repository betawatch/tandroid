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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bza extends z79 {
    public int d;
    public int g0;
    public final /* synthetic */ tza h0;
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

    public bza(tza tzaVar) {
        this.h0 = tzaVar;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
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
        tza tzaVar = this.h0;
        ArrayList arrayList = tzaVar.C0;
        ArrayList arrayList2 = tzaVar.T;
        ArrayList arrayList3 = tzaVar.U;
        ArrayList arrayList4 = tzaVar.S;
        if (tzaVar.f0) {
            if (tzaVar.K != null) {
                int i = this.g0;
                this.c = i;
                this.g0 = i + 2;
                this.d = i + 1;
            }
            hza hzaVar = tzaVar.d;
            if (hzaVar != null && !hzaVar.l) {
                int i2 = this.g0;
                if (i2 > 0) {
                    this.g0 = i2 + 1;
                    euVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.g0;
                this.g0 = i3 + 1;
                this.e = i3;
            }
            hza hzaVar2 = tzaVar.L;
            if (hzaVar2 != null && !hzaVar2.l) {
                int i4 = this.g0;
                if (i4 > 0) {
                    this.g0 = i4 + 1;
                    euVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.g0;
                this.g0 = i5 + 1;
                this.O = i5;
            }
            hza hzaVar3 = tzaVar.M;
            if (hzaVar3 != null && !hzaVar3.l && !hzaVar3.a) {
                int i6 = this.g0;
                if (i6 > 0) {
                    this.g0 = i6 + 1;
                    euVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.g0;
                this.g0 = i7 + 1;
                this.P = i7;
            }
            hza hzaVar4 = tzaVar.N;
            if (hzaVar4 != null && !hzaVar4.l && !hzaVar4.a) {
                int i8 = this.g0;
                if (i8 > 0) {
                    this.g0 = i8 + 1;
                    euVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.g0;
                this.g0 = i9 + 1;
                this.Q = i9;
            }
            hza hzaVar5 = tzaVar.O;
            if (hzaVar5 != null && !hzaVar5.l && !hzaVar5.a) {
                int i10 = this.g0;
                if (i10 > 0) {
                    this.g0 = i10 + 1;
                    euVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.g0;
                this.g0 = i11 + 1;
                this.R = i11;
            }
            hza hzaVar6 = tzaVar.P;
            if (hzaVar6 != null && !hzaVar6.l && !hzaVar6.a) {
                int i12 = this.g0;
                if (i12 > 0) {
                    this.g0 = i12 + 1;
                    euVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.g0;
                this.g0 = i13 + 1;
                this.S = i13;
            }
            hza hzaVar7 = tzaVar.e;
            if (hzaVar7 != null && !hzaVar7.l && !hzaVar7.a) {
                int i14 = this.g0;
                if (i14 > 0) {
                    this.g0 = i14 + 1;
                    euVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.g0;
                this.g0 = i15 + 1;
                this.n = i15;
            }
            hza hzaVar8 = tzaVar.Q;
            if (hzaVar8 != null && !hzaVar8.l && !hzaVar8.a) {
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
                int size3 = tzaVar.R.size();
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
        if (tzaVar.f != null) {
            int i30 = this.g0;
            this.c = i30;
            this.g0 = i30 + 2;
            this.d = i30 + 1;
        }
        hza hzaVar9 = tzaVar.d;
        if (hzaVar9 != null && !hzaVar9.l) {
            int i31 = this.g0;
            if (i31 > 0) {
                this.g0 = i31 + 1;
                euVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.g0;
            this.g0 = i32 + 1;
            this.e = i32;
        }
        hza hzaVar10 = tzaVar.h;
        if (hzaVar10 != null && !hzaVar10.l) {
            int i33 = this.g0;
            if (i33 > 0) {
                this.g0 = i33 + 1;
                euVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.g0;
            this.g0 = i34 + 1;
            this.h = i34;
        }
        hza hzaVar11 = tzaVar.y;
        if (hzaVar11 != null && !hzaVar11.l) {
            int i35 = this.g0;
            if (i35 > 0) {
                this.g0 = i35 + 1;
                euVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.g0;
            this.g0 = i36 + 1;
            this.H = i36;
        }
        hza hzaVar12 = tzaVar.e;
        if (hzaVar12 != null && !hzaVar12.l) {
            int i37 = this.g0;
            if (i37 > 0) {
                this.g0 = i37 + 1;
                euVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.g0;
            this.g0 = i38 + 1;
            this.n = i38;
        }
        hza hzaVar13 = tzaVar.s;
        if (hzaVar13 != null && !hzaVar13.l) {
            int i39 = this.g0;
            if (i39 > 0) {
                this.g0 = i39 + 1;
                euVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.g0;
            this.g0 = i40 + 1;
            this.w = i40;
        }
        hza hzaVar14 = tzaVar.w;
        if (hzaVar14 != null && !hzaVar14.l) {
            int i41 = this.g0;
            if (i41 > 0) {
                this.g0 = i41 + 1;
                euVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.g0;
            this.g0 = i42 + 1;
            this.x = i42;
        }
        hza hzaVar15 = tzaVar.x;
        if (hzaVar15 != null && !hzaVar15.l) {
            int i43 = this.g0;
            if (i43 > 0) {
                this.g0 = i43 + 1;
                euVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.g0;
            this.g0 = i44 + 1;
            this.y = i44;
        }
        hza hzaVar16 = tzaVar.n;
        if (hzaVar16 != null && !hzaVar16.l) {
            int i45 = this.g0;
            if (i45 > 0) {
                this.g0 = i45 + 1;
                euVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.g0;
            this.g0 = i46 + 1;
            this.r = i46;
        }
        hza hzaVar17 = tzaVar.r;
        if (hzaVar17 != null && !hzaVar17.k && !hzaVar17.a) {
            int i47 = this.g0;
            if (i47 > 0) {
                this.g0 = i47 + 1;
                euVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.g0;
            this.g0 = i48 + 1;
            this.s = i48;
        }
        hza hzaVar18 = tzaVar.H;
        if (hzaVar18 != null && !hzaVar18.l && !hzaVar18.a) {
            int i49 = this.g0;
            if (i49 > 0) {
                this.g0 = i49 + 1;
                euVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.g0;
            this.g0 = i50 + 1;
            this.I = i50;
        }
        hza hzaVar19 = tzaVar.I;
        if (hzaVar19 != null && !hzaVar19.l && !hzaVar19.a) {
            int i51 = this.g0;
            if (i51 > 0) {
                this.g0 = i51 + 1;
                euVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.g0;
            this.g0 = i52 + 1;
            this.J = i52;
        }
        hza hzaVar20 = tzaVar.J;
        if (hzaVar20 != null && !hzaVar20.l && !hzaVar20.a) {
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
            int size7 = tzaVar.z0.size();
            int size8 = tzaVar.y0.size();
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

    @Override // d89
    public final int b() {
        return this.g0;
    }

    @Override // d89
    public final long c(int i) {
        if (i >= this.M && i < this.N) {
            return ((rza) this.h0.C0.get(i - r0)).b();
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

    @Override // d89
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
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        n57 n57Var;
        float f;
        n57 n57Var2;
        rza rzaVar;
        CharSequence charSequence;
        rza rzaVar2;
        View view = z89Var.a;
        tza tzaVar = this.h0;
        ArrayList arrayList = tzaVar.C0;
        ArrayList arrayList2 = tzaVar.S;
        boolean z = tzaVar.f0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((yya) view).e(this.e == i ? tzaVar.d : this.h == i ? tzaVar.h : this.r == i ? tzaVar.n : this.w == i ? tzaVar.s : this.x == i ? tzaVar.w : this.s == i ? tzaVar.r : this.n == i ? tzaVar.e : this.H == i ? tzaVar.y : this.I == i ? tzaVar.H : this.J == i ? tzaVar.I : this.K == i ? tzaVar.J : this.O == i ? tzaVar.L : this.P == i ? tzaVar.M : this.Q == i ? tzaVar.N : this.R == i ? tzaVar.O : this.S == i ? tzaVar.P : this.T == i ? tzaVar.Q : tzaVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                gl1 gl1Var = (gl1) view;
                gl1Var.c(true);
                gl1Var.b(tzaVar.j0, tzaVar.i0);
                gl1Var.setPadding(0, pm.M(16.0f), 0, pm.M(16.0f));
                if (i == this.c) {
                    gl1Var.setTitle(md6.M0(2131744303, "StatisticOverview"));
                    return;
                }
                if (i == this.X) {
                    gl1Var.setTitle(md6.M0(2131743385, "TopAdmins"));
                    return;
                }
                if (i == this.a0) {
                    gl1Var.setTitle(md6.M0(2131743382, "TopInviters"));
                    return;
                } else {
                    if (i == this.U) {
                        gl1Var.setTitle(md6.M0(2131743381, "TopMembers"));
                        return;
                    }
                    gl1Var.c(false);
                    gl1Var.setPadding(pm.M(2.0f), pm.M(15.0f), pm.M(2.0f), pm.M(6.0f));
                    gl1Var.setTitle(md6.M0(2131745896, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((fl6) view).b(R.drawable.arrow_more, 5, md6.G(tzaVar.R.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            oza ozaVar = (oza) view;
            if (z) {
                ozaVar.setData(tzaVar.K);
                return;
            }
            pza pzaVar = tzaVar.f;
            TextView[] textViewArr = ozaVar.a;
            TextView[] textViewArr2 = ozaVar.c;
            TextView[] textViewArr3 = ozaVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(pzaVar.b);
                        textViewArr3[i2].setText(pzaVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(pzaVar.d ? eve.r6 : eve.j7));
                        textViewArr2[i2].setText(pzaVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(pzaVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(pzaVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(pzaVar.f);
                        textViewArr3[i2].setText(pzaVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(pzaVar.h ? eve.r6 : eve.j7));
                        textViewArr2[i2].setText(pzaVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(pzaVar.z);
                        textViewArr3[i2].setText(pzaVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(pzaVar.B ? eve.r6 : eve.j7));
                        textViewArr2[i2].setText(pzaVar.y);
                        if (!pzaVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(pzaVar.j);
                        textViewArr3[i2].setText(pzaVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(pzaVar.l ? eve.r6 : eve.j7));
                        textViewArr2[i2].setText(pzaVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(pzaVar.E);
                        textViewArr3[i2].setText(pzaVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(pzaVar.G ? eve.r6 : eve.j7));
                        textViewArr2[i2].setText(pzaVar.D);
                        if (!pzaVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(pzaVar.p);
                        textViewArr3[i2].setText(pzaVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(pzaVar.r ? eve.r6 : eve.j7));
                        textViewArr2[i2].setText(pzaVar.o);
                        if (!pzaVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(pzaVar.u);
                        textViewArr3[i2].setText(pzaVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(pzaVar.w ? eve.r6 : eve.j7));
                        textViewArr2[i2].setText(pzaVar.t);
                        if (!pzaVar.x) {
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
            for (int i4 = 0; i4 < ozaVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) ozaVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            ozaVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.Y;
            if (i >= i5 && i <= this.Z) {
                ((uza) view).setData((nza) tzaVar.U.get(i - i5));
                return;
            }
            int i6 = this.V;
            if (i >= i6 && i <= this.W) {
                ((uza) view).setData((nza) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.b0;
            if (i < i7 || i > this.c0) {
                return;
            }
            ((uza) view).setData((nza) tzaVar.T.get(i - i7));
            return;
        }
        int i8 = i - this.M;
        rza rzaVar3 = (rza) arrayList.get(i8);
        uza uzaVar = (uza) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = uzaVar.f;
        TextView textView2 = uzaVar.d;
        md0 md0Var = uzaVar.n;
        nlb nlbVar = uzaVar.x;
        ls5 ls5Var = uzaVar.a;
        uzaVar.w = rzaVar3;
        uzaVar.y = !z2;
        n57 n57Var3 = rzaVar3.b;
        ArrayList arrayList3 = n57Var3.p0;
        if (arrayList3 != null) {
            n57Var = n57Var3;
            f = 1.0f;
            ls5Var.j(vo5.f(sc4.y(arrayList3, pm.b1(false), false, null, false), n57Var3.n0), "50_50", vo5.f(sc4.y(n57Var3.p0, 50, false, null, false), n57Var3.n0), "b1", 0, n57Var);
            ls5Var.setRoundRadius(pm.M(9.0f));
            ls5Var.setScaleX(0.96f);
            ls5Var.setScaleY(0.96f);
        } else {
            n57Var = n57Var3;
            f = 1.0f;
            if (nlbVar.chat_photo.sizes.size() <= 0) {
                n57Var2 = n57Var;
                rzaVar = rzaVar3;
                jlb O0 = rd7.w1(yhf.w0).O0(Long.valueOf(nlbVar.id));
                md0Var.o(O0);
                ls5Var.h(O0, md0Var);
                ls5Var.setRoundRadius(pm.M(46.0f) >> 1);
                ls5Var.setScaleX(1.0f);
                ls5Var.setScaleY(1.0f);
                if (n57Var2.K4()) {
                    ls5Var.setScaleX(f);
                    ls5Var.setScaleY(f);
                    ls5Var.setRoundRadius(pm.M(46.0f) >> 1);
                }
                if (!n57Var2.W3()) {
                    charSequence = vd4.s(n57Var2.D1(true).trim(), ", ", n57Var2.B1(true).trim());
                } else if (n57Var2.K4()) {
                    charSequence = md6.M0(2131744118, null);
                } else {
                    charSequence = n57Var2.z;
                    if (charSequence == null) {
                        charSequence = n57Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                uzaVar.b.k(pm.O3(pm.O2(spannableStringBuilder), null));
                uzaVar.c.setText(String.format(md6.J0(rzaVar.d(), "Views"), pm.p0(rzaVar.d(), 0)));
                rzaVar2 = rzaVar;
                Date date = new Date((rzaVar2.b != null ? 0L : r6.k.date) * 1000);
                uzaVar.e.setText(md6.a0(null, null, 2131742030, md6.D0().B0().format(date), md6.D0().o0().format(date)));
                textView2.setText(pm.p0(rzaVar2.a(), 0));
                textView.setText(pm.p0(rzaVar2.c(), 0));
                textView2.setVisibility(rzaVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(rzaVar2.c() == 0 ? 8 : 0);
                uzaVar.invalidate();
                if (rzaVar2.a instanceof yoc) {
                    uzaVar.setImageViewAction(null);
                    return;
                } else {
                    uzaVar.setImageViewAction(new pr8(this, rzaVar2, (byte) 23));
                    return;
                }
            }
            ls5Var.n(vo5.h(nlbVar.chat_photo.sizes.get(0), nlbVar.chat_photo), "50_50", null, null, uzaVar.x);
            ls5Var.setRoundRadius(pm.M(46.0f) >> 1);
            ls5Var.setScaleX(0.96f);
            ls5Var.setScaleY(0.96f);
        }
        rzaVar = rzaVar3;
        n57Var2 = n57Var;
        if (n57Var2.K4()) {
        }
        if (!n57Var2.W3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        uzaVar.b.k(pm.O3(pm.O2(spannableStringBuilder2), null));
        uzaVar.c.setText(String.format(md6.J0(rzaVar.d(), "Views"), pm.p0(rzaVar.d(), 0)));
        rzaVar2 = rzaVar;
        Date date2 = new Date((rzaVar2.b != null ? 0L : r6.k.date) * 1000);
        uzaVar.e.setText(md6.a0(null, null, 2131742030, md6.D0().B0().format(date2), md6.D0().o0().format(date2)));
        textView2.setText(pm.p0(rzaVar2.a(), 0));
        textView.setText(pm.p0(rzaVar2.c(), 0));
        textView2.setVisibility(rzaVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(rzaVar2.c() == 0 ? 8 : 0);
        uzaVar.invalidate();
        if (rzaVar2.a instanceof yoc) {
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        tza tzaVar = this.h0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) tzaVar).currentAccount;
            View yyaVar = new yya(this, context, i2, i, tzaVar.d0);
            yyaVar.setWillNotDraw(false);
            view = yyaVar;
        } else if (i == 9) {
            View zyaVar = new zya(viewGroup.getContext(), tzaVar.a, tzaVar.getResourceProvider());
            zyaVar.setWillNotDraw(false);
            view = zyaVar;
        } else if (i == 11) {
            view = new dc6(viewGroup.getContext());
        } else if (i == 12) {
            view = new i24(viewGroup.getContext(), pm.M(15.0f));
        } else if (i == 13) {
            View azaVar = new aza(viewGroup.getContext(), null);
            azaVar.setWillNotDraw(false);
            azaVar.setPadding(azaVar.getPaddingLeft(), pm.M(16.0f), azaVar.getRight(), pm.M(16.0f));
            view = azaVar;
        } else if (i == 14) {
            view = new oza(viewGroup.getContext(), tzaVar.f0 ? 2 : 4);
        } else if (i == 15) {
            fl6 fl6Var = new fl6(viewGroup.getContext(), null);
            fl6Var.a(eve.p6, eve.o6);
            view = fl6Var;
        } else {
            view = new uba(viewGroup.getContext(), 0, 0);
        }
        return tm6.k(view, view, -1, -2);
    }
}
