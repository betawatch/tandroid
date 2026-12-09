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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m9b extends gf9 {
    public int d;
    public int d0;
    public final /* synthetic */ hab e0;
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
    public final qt b0 = new qt(0);
    public final qt c0 = new qt(0);

    public m9b(hab habVar) {
        this.e0 = habVar;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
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
        qt qtVar = this.c0;
        qtVar.clear();
        qt qtVar2 = this.b0;
        qtVar2.clear();
        hab habVar = this.e0;
        ArrayList arrayList = habVar.z0;
        ArrayList arrayList2 = habVar.Q;
        ArrayList arrayList3 = habVar.R;
        ArrayList arrayList4 = habVar.P;
        if (habVar.c0) {
            if (habVar.H != null) {
                int i = this.d0;
                this.c = i;
                this.d0 = i + 2;
                this.d = i + 1;
            }
            t9b t9bVar = habVar.d;
            if (t9bVar != null && !t9bVar.l) {
                int i2 = this.d0;
                if (i2 > 0) {
                    this.d0 = i2 + 1;
                    qtVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.d0;
                this.d0 = i3 + 1;
                this.e = i3;
            }
            t9b t9bVar2 = habVar.I;
            if (t9bVar2 != null && !t9bVar2.l) {
                int i4 = this.d0;
                if (i4 > 0) {
                    this.d0 = i4 + 1;
                    qtVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.L = i5;
            }
            t9b t9bVar3 = habVar.J;
            if (t9bVar3 != null && !t9bVar3.l && !t9bVar3.a) {
                int i6 = this.d0;
                if (i6 > 0) {
                    this.d0 = i6 + 1;
                    qtVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.d0;
                this.d0 = i7 + 1;
                this.M = i7;
            }
            t9b t9bVar4 = habVar.K;
            if (t9bVar4 != null && !t9bVar4.l && !t9bVar4.a) {
                int i8 = this.d0;
                if (i8 > 0) {
                    this.d0 = i8 + 1;
                    qtVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.d0;
                this.d0 = i9 + 1;
                this.N = i9;
            }
            t9b t9bVar5 = habVar.L;
            if (t9bVar5 != null && !t9bVar5.l && !t9bVar5.a) {
                int i10 = this.d0;
                if (i10 > 0) {
                    this.d0 = i10 + 1;
                    qtVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.d0;
                this.d0 = i11 + 1;
                this.O = i11;
            }
            t9b t9bVar6 = habVar.M;
            if (t9bVar6 != null && !t9bVar6.l && !t9bVar6.a) {
                int i12 = this.d0;
                if (i12 > 0) {
                    this.d0 = i12 + 1;
                    qtVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.d0;
                this.d0 = i13 + 1;
                this.P = i13;
            }
            t9b t9bVar7 = habVar.e;
            if (t9bVar7 != null && !t9bVar7.l && !t9bVar7.a) {
                int i14 = this.d0;
                if (i14 > 0) {
                    this.d0 = i14 + 1;
                    qtVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.d0;
                this.d0 = i15 + 1;
                this.n = i15;
            }
            t9b t9bVar8 = habVar.N;
            if (t9bVar8 != null && !t9bVar8.l && !t9bVar8.a) {
                int i16 = this.d0;
                if (i16 > 0) {
                    this.d0 = i16 + 1;
                    qtVar2.add(Integer.valueOf(i16));
                }
                int i17 = this.d0;
                this.d0 = i17 + 1;
                this.Q = i17;
            }
            if (arrayList4.size() > 0) {
                int i18 = this.d0;
                if (i18 > 0) {
                    this.d0 = i18 + 1;
                    qtVar2.add(Integer.valueOf(i18));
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
                int size3 = habVar.O.size();
                int i21 = this.d0;
                if (size2 != size3) {
                    this.d0 = i21 + 1;
                    this.a0 = i21;
                } else {
                    this.d0 = i21 + 1;
                    qtVar.add(Integer.valueOf(i21));
                }
            }
            if (arrayList3.size() > 0) {
                int i22 = this.d0;
                if (i22 > 0) {
                    this.d0 = i22 + 1;
                    qtVar2.add(Integer.valueOf(i22));
                }
                int i23 = this.d0;
                int i24 = i23 + 1;
                this.U = i23;
                this.d0 = i23 + 2;
                this.V = i24;
                int size4 = arrayList3.size() + i24;
                this.W = size4 - 1;
                this.d0 = size4 + 1;
                qtVar.add(Integer.valueOf(size4));
            }
            if (arrayList2.size() > 0) {
                int i25 = this.d0;
                if (i25 > 0) {
                    this.d0 = i25 + 1;
                    qtVar2.add(Integer.valueOf(i25));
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
                qtVar.add(Integer.valueOf(i28));
                int i29 = this.d0;
                this.d0 = i29 + 1;
                qtVar2.add(Integer.valueOf(i29));
                return;
            }
            return;
        }
        if (habVar.f != null) {
            int i30 = this.d0;
            this.c = i30;
            this.d0 = i30 + 2;
            this.d = i30 + 1;
        }
        t9b t9bVar9 = habVar.d;
        if (t9bVar9 != null && !t9bVar9.l) {
            int i31 = this.d0;
            if (i31 > 0) {
                this.d0 = i31 + 1;
                qtVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.d0;
            this.d0 = i32 + 1;
            this.e = i32;
        }
        t9b t9bVar10 = habVar.h;
        if (t9bVar10 != null && !t9bVar10.l) {
            int i33 = this.d0;
            if (i33 > 0) {
                this.d0 = i33 + 1;
                qtVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.d0;
            this.d0 = i34 + 1;
            this.h = i34;
        }
        t9b t9bVar11 = habVar.y;
        if (t9bVar11 != null && !t9bVar11.l) {
            int i35 = this.d0;
            if (i35 > 0) {
                this.d0 = i35 + 1;
                qtVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.d0;
            this.d0 = i36 + 1;
            this.E = i36;
        }
        t9b t9bVar12 = habVar.e;
        if (t9bVar12 != null && !t9bVar12.l) {
            int i37 = this.d0;
            if (i37 > 0) {
                this.d0 = i37 + 1;
                qtVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.d0;
            this.d0 = i38 + 1;
            this.n = i38;
        }
        t9b t9bVar13 = habVar.s;
        if (t9bVar13 != null && !t9bVar13.l) {
            int i39 = this.d0;
            if (i39 > 0) {
                this.d0 = i39 + 1;
                qtVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.d0;
            this.d0 = i40 + 1;
            this.w = i40;
        }
        t9b t9bVar14 = habVar.w;
        if (t9bVar14 != null && !t9bVar14.l) {
            int i41 = this.d0;
            if (i41 > 0) {
                this.d0 = i41 + 1;
                qtVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.d0;
            this.d0 = i42 + 1;
            this.x = i42;
        }
        t9b t9bVar15 = habVar.x;
        if (t9bVar15 != null && !t9bVar15.l) {
            int i43 = this.d0;
            if (i43 > 0) {
                this.d0 = i43 + 1;
                qtVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.d0;
            this.d0 = i44 + 1;
            this.y = i44;
        }
        t9b t9bVar16 = habVar.n;
        if (t9bVar16 != null && !t9bVar16.l) {
            int i45 = this.d0;
            if (i45 > 0) {
                this.d0 = i45 + 1;
                qtVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.d0;
            this.d0 = i46 + 1;
            this.r = i46;
        }
        t9b t9bVar17 = habVar.r;
        if (t9bVar17 != null && !t9bVar17.k && !t9bVar17.a) {
            int i47 = this.d0;
            if (i47 > 0) {
                this.d0 = i47 + 1;
                qtVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.d0;
            this.d0 = i48 + 1;
            this.s = i48;
        }
        t9b t9bVar18 = habVar.E;
        if (t9bVar18 != null && !t9bVar18.l && !t9bVar18.a) {
            int i49 = this.d0;
            if (i49 > 0) {
                this.d0 = i49 + 1;
                qtVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.d0;
            this.d0 = i50 + 1;
            this.F = i50;
        }
        t9b t9bVar19 = habVar.F;
        if (t9bVar19 != null && !t9bVar19.l && !t9bVar19.a) {
            int i51 = this.d0;
            if (i51 > 0) {
                this.d0 = i51 + 1;
                qtVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.d0;
            this.d0 = i52 + 1;
            this.G = i52;
        }
        t9b t9bVar20 = habVar.G;
        if (t9bVar20 != null && !t9bVar20.l && !t9bVar20.a) {
            int i53 = this.d0;
            if (i53 > 0) {
                this.d0 = i53 + 1;
                qtVar2.add(Integer.valueOf(i53));
            }
            int i54 = this.d0;
            this.d0 = i54 + 1;
            this.H = i54;
        }
        int i55 = this.d0;
        this.d0 = i55 + 1;
        qtVar2.add(Integer.valueOf(i55));
        if (arrayList.size() > 0) {
            int i56 = this.d0;
            int i57 = i56 + 1;
            this.I = i56;
            this.d0 = i56 + 2;
            this.J = i57;
            int size6 = arrayList.size() + i57;
            this.K = size6 - 1;
            this.d0 = size6;
            int size7 = habVar.w0.size();
            int size8 = habVar.v0.size();
            int i58 = this.d0;
            if (size7 != size8) {
                this.d0 = i58 + 1;
                this.f = i58;
            } else {
                this.d0 = i58 + 1;
                qtVar.add(Integer.valueOf(i58));
            }
            int i59 = this.d0;
            this.d0 = i59 + 1;
            qtVar2.add(Integer.valueOf(i59));
        }
    }

    @Override // mf9
    public final int b() {
        return this.d0;
    }

    @Override // mf9
    public final long c(int i) {
        if (i >= this.J && i < this.K) {
            return ((eab) this.e0.z0.get(i - r0)).b();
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

    @Override // mf9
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
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        pa7 pa7Var;
        float f;
        pa7 pa7Var2;
        eab eabVar;
        CharSequence charSequence;
        eab eabVar2;
        View view = ig9Var.a;
        hab habVar = this.e0;
        ArrayList arrayList = habVar.z0;
        ArrayList arrayList2 = habVar.P;
        boolean z = habVar.c0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((s9b) view).e(this.e == i ? habVar.d : this.h == i ? habVar.h : this.r == i ? habVar.n : this.w == i ? habVar.s : this.x == i ? habVar.w : this.s == i ? habVar.r : this.n == i ? habVar.e : this.E == i ? habVar.y : this.F == i ? habVar.E : this.G == i ? habVar.F : this.H == i ? habVar.G : this.L == i ? habVar.I : this.M == i ? habVar.J : this.N == i ? habVar.K : this.O == i ? habVar.L : this.P == i ? habVar.M : this.Q == i ? habVar.N : habVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                cm1 cm1Var = (cm1) view;
                cm1Var.c(true);
                cm1Var.b(habVar.g0, habVar.f0);
                cm1Var.setPadding(0, bm.M(16.0f), 0, bm.M(16.0f));
                if (i == this.c) {
                    cm1Var.setTitle(kh6.M0(2131744485, "StatisticOverview"));
                    return;
                }
                if (i == this.U) {
                    cm1Var.setTitle(kh6.M0(2131743622, "TopAdmins"));
                    return;
                }
                if (i == this.X) {
                    cm1Var.setTitle(kh6.M0(2131743619, "TopInviters"));
                    return;
                } else {
                    if (i == this.R) {
                        cm1Var.setTitle(kh6.M0(2131743618, "TopMembers"));
                        return;
                    }
                    cm1Var.c(false);
                    cm1Var.setPadding(bm.M(2.0f), bm.M(15.0f), bm.M(2.0f), bm.M(6.0f));
                    cm1Var.setTitle(kh6.M0(2131746031, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((gp6) view).b(R.drawable.arrow_more, 5, kh6.G(habVar.O.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            bab babVar = (bab) view;
            if (z) {
                babVar.setData(habVar.H);
                return;
            }
            cab cabVar = habVar.f;
            TextView[] textViewArr = babVar.a;
            TextView[] textViewArr2 = babVar.c;
            TextView[] textViewArr3 = babVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(cabVar.b);
                        textViewArr3[i2].setText(cabVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(cabVar.d ? nwb.x6 : nwb.p7));
                        textViewArr2[i2].setText(cabVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(cabVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(cabVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(cabVar.f);
                        textViewArr3[i2].setText(cabVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(cabVar.h ? nwb.x6 : nwb.p7));
                        textViewArr2[i2].setText(cabVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(cabVar.z);
                        textViewArr3[i2].setText(cabVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(cabVar.B ? nwb.x6 : nwb.p7));
                        textViewArr2[i2].setText(cabVar.y);
                        if (!cabVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(cabVar.j);
                        textViewArr3[i2].setText(cabVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(cabVar.l ? nwb.x6 : nwb.p7));
                        textViewArr2[i2].setText(cabVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(cabVar.E);
                        textViewArr3[i2].setText(cabVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(cabVar.G ? nwb.x6 : nwb.p7));
                        textViewArr2[i2].setText(cabVar.D);
                        if (!cabVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(cabVar.p);
                        textViewArr3[i2].setText(cabVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(cabVar.r ? nwb.x6 : nwb.p7));
                        textViewArr2[i2].setText(cabVar.o);
                        if (!cabVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(cabVar.u);
                        textViewArr3[i2].setText(cabVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(cabVar.w ? nwb.x6 : nwb.p7));
                        textViewArr2[i2].setText(cabVar.t);
                        if (!cabVar.x) {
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
            for (int i4 = 0; i4 < babVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) babVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            babVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.V;
            if (i >= i5 && i <= this.W) {
                ((kab) view).setData((aab) habVar.R.get(i - i5));
                return;
            }
            int i6 = this.S;
            if (i >= i6 && i <= this.T) {
                ((kab) view).setData((aab) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.Y;
            if (i < i7 || i > this.Z) {
                return;
            }
            ((kab) view).setData((aab) habVar.Q.get(i - i7));
            return;
        }
        int i8 = i - this.J;
        eab eabVar3 = (eab) arrayList.get(i8);
        kab kabVar = (kab) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = kabVar.f;
        TextView textView2 = kabVar.d;
        zc0 zc0Var = kabVar.n;
        TLRPC.ChatFull chatFull = kabVar.x;
        iab iabVar = kabVar.a;
        kabVar.w = eabVar3;
        kabVar.y = !z2;
        pa7 pa7Var3 = eabVar3.b;
        ArrayList arrayList3 = pa7Var3.p0;
        if (arrayList3 != null) {
            pa7Var = pa7Var3;
            f = 1.0f;
            iabVar.j(ws5.f(hf4.x(arrayList3, bm.a1(false), false, null, false), pa7Var3.n0), "50_50", ws5.f(hf4.x(pa7Var3.p0, 50, false, null, false), pa7Var3.n0), "b1", 0, pa7Var);
            iabVar.setRoundRadius(bm.M(9.0f));
            iabVar.setScaleX(0.96f);
            iabVar.setScaleY(0.96f);
        } else {
            pa7Var = pa7Var3;
            f = 1.0f;
            if (chatFull.chat_photo.sizes.size() <= 0) {
                pa7Var2 = pa7Var;
                eabVar = eabVar3;
                TLRPC.Chat M0 = xi7.s1(njc.t0).M0(Long.valueOf(chatFull.id));
                zc0Var.p(M0);
                iabVar.g(M0, zc0Var);
                iabVar.setRoundRadius(bm.M(46.0f) >> 1);
                iabVar.setScaleX(1.0f);
                iabVar.setScaleY(1.0f);
                if (pa7Var2.x4()) {
                    iabVar.setScaleX(f);
                    iabVar.setScaleY(f);
                    iabVar.setRoundRadius(bm.M(46.0f) >> 1);
                }
                if (!pa7Var2.J3()) {
                    charSequence = bh4.p(pa7Var2.z1(true).trim(), ", ", pa7Var2.x1(true).trim());
                } else if (pa7Var2.x4()) {
                    charSequence = kh6.M0(2131744325, null);
                } else {
                    charSequence = pa7Var2.z;
                    if (charSequence == null) {
                        charSequence = pa7Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                kabVar.b.k(bm.M3(bm.M2(spannableStringBuilder), null));
                kabVar.c.setText(String.format(kh6.J0(eabVar.d(), "Views"), bm.p0(eabVar.d(), 0)));
                eabVar2 = eabVar;
                Date date = new Date((eabVar2.b != null ? 0L : r6.k.date) * 1000);
                kabVar.e.setText(kh6.a0(null, null, 2131742274, kh6.D0().B0().format(date), kh6.D0().o0().format(date)));
                textView2.setText(bm.p0(eabVar2.a(), 0));
                textView.setText(bm.p0(eabVar2.c(), 0));
                textView2.setVisibility(eabVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(eabVar2.c() == 0 ? 8 : 0);
                kabVar.invalidate();
                if (eabVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
                    kabVar.setImageViewAction(null);
                    return;
                } else {
                    kabVar.setImageViewAction(new px8(this, eabVar2, (byte) 26));
                    return;
                }
            }
            iabVar.o(ws5.i(chatFull.chat_photo.sizes.get(0), chatFull.chat_photo), "50_50", null, null, kabVar.x);
            iabVar.setRoundRadius(bm.M(46.0f) >> 1);
            iabVar.setScaleX(0.96f);
            iabVar.setScaleY(0.96f);
        }
        eabVar = eabVar3;
        pa7Var2 = pa7Var;
        if (pa7Var2.x4()) {
        }
        if (!pa7Var2.J3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        kabVar.b.k(bm.M3(bm.M2(spannableStringBuilder2), null));
        kabVar.c.setText(String.format(kh6.J0(eabVar.d(), "Views"), bm.p0(eabVar.d(), 0)));
        eabVar2 = eabVar;
        Date date2 = new Date((eabVar2.b != null ? 0L : r6.k.date) * 1000);
        kabVar.e.setText(kh6.a0(null, null, 2131742274, kh6.D0().B0().format(date2), kh6.D0().o0().format(date2)));
        textView2.setText(bm.p0(eabVar2.a(), 0));
        textView.setText(bm.p0(eabVar2.c(), 0));
        textView2.setVisibility(eabVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(eabVar2.c() == 0 ? 8 : 0);
        kabVar.invalidate();
        if (eabVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View skaVar;
        int i2;
        hab habVar = this.e0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) habVar).currentAccount;
            skaVar = new j9b(habVar, context, i2, i, habVar.a0);
            skaVar.setWillNotDraw(false);
        } else if (i == 9) {
            skaVar = new k9b(viewGroup.getContext(), habVar.a, habVar.getResourceProvider());
            skaVar.setWillNotDraw(false);
        } else if (i == 11) {
            skaVar = new pg6(viewGroup.getContext());
        } else if (i == 12) {
            skaVar = new f54(viewGroup.getContext(), bm.M(15.0f));
        } else if (i == 13) {
            l9b l9bVar = new l9b(viewGroup.getContext(), null);
            l9bVar.setWillNotDraw(false);
            l9bVar.setPadding(l9bVar.getPaddingLeft(), bm.M(16.0f), l9bVar.getRight(), bm.M(16.0f));
            skaVar = l9bVar;
        } else if (i == 14) {
            skaVar = new bab(viewGroup.getContext(), habVar.c0 ? 2 : 4);
        } else if (i == 15) {
            gp6 gp6Var = new gp6(viewGroup.getContext(), null);
            gp6Var.a(nwb.v6, nwb.u6);
            skaVar = gp6Var;
        } else {
            skaVar = new ska(viewGroup.getContext(), 0, 0);
        }
        return j07.h(skaVar, skaVar, -1, -2);
    }
}
