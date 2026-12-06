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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q8b extends be9 {
    public int d;
    public int d0;
    public final /* synthetic */ l9b e0;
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
    public final kt b0 = new kt(0);
    public final kt c0 = new kt(0);

    public q8b(l9b l9bVar) {
        this.e0 = l9bVar;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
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
        kt ktVar = this.c0;
        ktVar.clear();
        kt ktVar2 = this.b0;
        ktVar2.clear();
        l9b l9bVar = this.e0;
        ArrayList arrayList = l9bVar.z0;
        ArrayList arrayList2 = l9bVar.Q;
        ArrayList arrayList3 = l9bVar.R;
        ArrayList arrayList4 = l9bVar.P;
        if (l9bVar.c0) {
            if (l9bVar.H != null) {
                int i = this.d0;
                this.c = i;
                this.d0 = i + 2;
                this.d = i + 1;
            }
            x8b x8bVar = l9bVar.d;
            if (x8bVar != null && !x8bVar.l) {
                int i2 = this.d0;
                if (i2 > 0) {
                    this.d0 = i2 + 1;
                    ktVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.d0;
                this.d0 = i3 + 1;
                this.e = i3;
            }
            x8b x8bVar2 = l9bVar.I;
            if (x8bVar2 != null && !x8bVar2.l) {
                int i4 = this.d0;
                if (i4 > 0) {
                    this.d0 = i4 + 1;
                    ktVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.L = i5;
            }
            x8b x8bVar3 = l9bVar.J;
            if (x8bVar3 != null && !x8bVar3.l && !x8bVar3.a) {
                int i6 = this.d0;
                if (i6 > 0) {
                    this.d0 = i6 + 1;
                    ktVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.d0;
                this.d0 = i7 + 1;
                this.M = i7;
            }
            x8b x8bVar4 = l9bVar.K;
            if (x8bVar4 != null && !x8bVar4.l && !x8bVar4.a) {
                int i8 = this.d0;
                if (i8 > 0) {
                    this.d0 = i8 + 1;
                    ktVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.d0;
                this.d0 = i9 + 1;
                this.N = i9;
            }
            x8b x8bVar5 = l9bVar.L;
            if (x8bVar5 != null && !x8bVar5.l && !x8bVar5.a) {
                int i10 = this.d0;
                if (i10 > 0) {
                    this.d0 = i10 + 1;
                    ktVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.d0;
                this.d0 = i11 + 1;
                this.O = i11;
            }
            x8b x8bVar6 = l9bVar.M;
            if (x8bVar6 != null && !x8bVar6.l && !x8bVar6.a) {
                int i12 = this.d0;
                if (i12 > 0) {
                    this.d0 = i12 + 1;
                    ktVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.d0;
                this.d0 = i13 + 1;
                this.P = i13;
            }
            x8b x8bVar7 = l9bVar.e;
            if (x8bVar7 != null && !x8bVar7.l && !x8bVar7.a) {
                int i14 = this.d0;
                if (i14 > 0) {
                    this.d0 = i14 + 1;
                    ktVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.d0;
                this.d0 = i15 + 1;
                this.n = i15;
            }
            x8b x8bVar8 = l9bVar.N;
            if (x8bVar8 != null && !x8bVar8.l && !x8bVar8.a) {
                int i16 = this.d0;
                if (i16 > 0) {
                    this.d0 = i16 + 1;
                    ktVar2.add(Integer.valueOf(i16));
                }
                int i17 = this.d0;
                this.d0 = i17 + 1;
                this.Q = i17;
            }
            if (arrayList4.size() > 0) {
                int i18 = this.d0;
                if (i18 > 0) {
                    this.d0 = i18 + 1;
                    ktVar2.add(Integer.valueOf(i18));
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
                int size3 = l9bVar.O.size();
                int i21 = this.d0;
                if (size2 != size3) {
                    this.d0 = i21 + 1;
                    this.a0 = i21;
                } else {
                    this.d0 = i21 + 1;
                    ktVar.add(Integer.valueOf(i21));
                }
            }
            if (arrayList3.size() > 0) {
                int i22 = this.d0;
                if (i22 > 0) {
                    this.d0 = i22 + 1;
                    ktVar2.add(Integer.valueOf(i22));
                }
                int i23 = this.d0;
                int i24 = i23 + 1;
                this.U = i23;
                this.d0 = i23 + 2;
                this.V = i24;
                int size4 = arrayList3.size() + i24;
                this.W = size4 - 1;
                this.d0 = size4 + 1;
                ktVar.add(Integer.valueOf(size4));
            }
            if (arrayList2.size() > 0) {
                int i25 = this.d0;
                if (i25 > 0) {
                    this.d0 = i25 + 1;
                    ktVar2.add(Integer.valueOf(i25));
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
                ktVar.add(Integer.valueOf(i28));
                int i29 = this.d0;
                this.d0 = i29 + 1;
                ktVar2.add(Integer.valueOf(i29));
                return;
            }
            return;
        }
        if (l9bVar.f != null) {
            int i30 = this.d0;
            this.c = i30;
            this.d0 = i30 + 2;
            this.d = i30 + 1;
        }
        x8b x8bVar9 = l9bVar.d;
        if (x8bVar9 != null && !x8bVar9.l) {
            int i31 = this.d0;
            if (i31 > 0) {
                this.d0 = i31 + 1;
                ktVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.d0;
            this.d0 = i32 + 1;
            this.e = i32;
        }
        x8b x8bVar10 = l9bVar.h;
        if (x8bVar10 != null && !x8bVar10.l) {
            int i33 = this.d0;
            if (i33 > 0) {
                this.d0 = i33 + 1;
                ktVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.d0;
            this.d0 = i34 + 1;
            this.h = i34;
        }
        x8b x8bVar11 = l9bVar.y;
        if (x8bVar11 != null && !x8bVar11.l) {
            int i35 = this.d0;
            if (i35 > 0) {
                this.d0 = i35 + 1;
                ktVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.d0;
            this.d0 = i36 + 1;
            this.E = i36;
        }
        x8b x8bVar12 = l9bVar.e;
        if (x8bVar12 != null && !x8bVar12.l) {
            int i37 = this.d0;
            if (i37 > 0) {
                this.d0 = i37 + 1;
                ktVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.d0;
            this.d0 = i38 + 1;
            this.n = i38;
        }
        x8b x8bVar13 = l9bVar.s;
        if (x8bVar13 != null && !x8bVar13.l) {
            int i39 = this.d0;
            if (i39 > 0) {
                this.d0 = i39 + 1;
                ktVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.d0;
            this.d0 = i40 + 1;
            this.w = i40;
        }
        x8b x8bVar14 = l9bVar.w;
        if (x8bVar14 != null && !x8bVar14.l) {
            int i41 = this.d0;
            if (i41 > 0) {
                this.d0 = i41 + 1;
                ktVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.d0;
            this.d0 = i42 + 1;
            this.x = i42;
        }
        x8b x8bVar15 = l9bVar.x;
        if (x8bVar15 != null && !x8bVar15.l) {
            int i43 = this.d0;
            if (i43 > 0) {
                this.d0 = i43 + 1;
                ktVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.d0;
            this.d0 = i44 + 1;
            this.y = i44;
        }
        x8b x8bVar16 = l9bVar.n;
        if (x8bVar16 != null && !x8bVar16.l) {
            int i45 = this.d0;
            if (i45 > 0) {
                this.d0 = i45 + 1;
                ktVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.d0;
            this.d0 = i46 + 1;
            this.r = i46;
        }
        x8b x8bVar17 = l9bVar.r;
        if (x8bVar17 != null && !x8bVar17.k && !x8bVar17.a) {
            int i47 = this.d0;
            if (i47 > 0) {
                this.d0 = i47 + 1;
                ktVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.d0;
            this.d0 = i48 + 1;
            this.s = i48;
        }
        x8b x8bVar18 = l9bVar.E;
        if (x8bVar18 != null && !x8bVar18.l && !x8bVar18.a) {
            int i49 = this.d0;
            if (i49 > 0) {
                this.d0 = i49 + 1;
                ktVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.d0;
            this.d0 = i50 + 1;
            this.F = i50;
        }
        x8b x8bVar19 = l9bVar.F;
        if (x8bVar19 != null && !x8bVar19.l && !x8bVar19.a) {
            int i51 = this.d0;
            if (i51 > 0) {
                this.d0 = i51 + 1;
                ktVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.d0;
            this.d0 = i52 + 1;
            this.G = i52;
        }
        x8b x8bVar20 = l9bVar.G;
        if (x8bVar20 != null && !x8bVar20.l && !x8bVar20.a) {
            int i53 = this.d0;
            if (i53 > 0) {
                this.d0 = i53 + 1;
                ktVar2.add(Integer.valueOf(i53));
            }
            int i54 = this.d0;
            this.d0 = i54 + 1;
            this.H = i54;
        }
        int i55 = this.d0;
        this.d0 = i55 + 1;
        ktVar2.add(Integer.valueOf(i55));
        if (arrayList.size() > 0) {
            int i56 = this.d0;
            int i57 = i56 + 1;
            this.I = i56;
            this.d0 = i56 + 2;
            this.J = i57;
            int size6 = arrayList.size() + i57;
            this.K = size6 - 1;
            this.d0 = size6;
            int size7 = l9bVar.w0.size();
            int size8 = l9bVar.v0.size();
            int i58 = this.d0;
            if (size7 != size8) {
                this.d0 = i58 + 1;
                this.f = i58;
            } else {
                this.d0 = i58 + 1;
                ktVar.add(Integer.valueOf(i58));
            }
            int i59 = this.d0;
            this.d0 = i59 + 1;
            ktVar2.add(Integer.valueOf(i59));
        }
    }

    @Override // ie9
    public final int b() {
        return this.d0;
    }

    @Override // ie9
    public final long c(int i) {
        if (i >= this.J && i < this.K) {
            return ((i9b) this.e0.z0.get(i - r0)).b();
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

    @Override // ie9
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
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        k97 k97Var;
        float f;
        k97 k97Var2;
        i9b i9bVar;
        CharSequence charSequence;
        i9b i9bVar2;
        View view = ef9Var.a;
        l9b l9bVar = this.e0;
        ArrayList arrayList = l9bVar.z0;
        ArrayList arrayList2 = l9bVar.P;
        boolean z = l9bVar.c0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((w8b) view).e(this.e == i ? l9bVar.d : this.h == i ? l9bVar.h : this.r == i ? l9bVar.n : this.w == i ? l9bVar.s : this.x == i ? l9bVar.w : this.s == i ? l9bVar.r : this.n == i ? l9bVar.e : this.E == i ? l9bVar.y : this.F == i ? l9bVar.E : this.G == i ? l9bVar.F : this.H == i ? l9bVar.G : this.L == i ? l9bVar.I : this.M == i ? l9bVar.J : this.N == i ? l9bVar.K : this.O == i ? l9bVar.L : this.P == i ? l9bVar.M : this.Q == i ? l9bVar.N : l9bVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                xl1 xl1Var = (xl1) view;
                xl1Var.c(true);
                xl1Var.b(l9bVar.g0, l9bVar.f0);
                xl1Var.setPadding(0, ul.M(16.0f), 0, ul.M(16.0f));
                if (i == this.c) {
                    xl1Var.setTitle(fg6.M0(2131744494, "StatisticOverview"));
                    return;
                }
                if (i == this.U) {
                    xl1Var.setTitle(fg6.M0(2131743631, "TopAdmins"));
                    return;
                }
                if (i == this.X) {
                    xl1Var.setTitle(fg6.M0(2131743628, "TopInviters"));
                    return;
                } else {
                    if (i == this.R) {
                        xl1Var.setTitle(fg6.M0(2131743627, "TopMembers"));
                        return;
                    }
                    xl1Var.c(false);
                    xl1Var.setPadding(ul.M(2.0f), ul.M(15.0f), ul.M(2.0f), ul.M(6.0f));
                    xl1Var.setTitle(fg6.M0(2131746040, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((zn6) view).b(R.drawable.arrow_more, 5, fg6.G(l9bVar.O.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            f9b f9bVar = (f9b) view;
            if (z) {
                f9bVar.setData(l9bVar.H);
                return;
            }
            g9b g9bVar = l9bVar.f;
            TextView[] textViewArr = f9bVar.a;
            TextView[] textViewArr2 = f9bVar.c;
            TextView[] textViewArr3 = f9bVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(g9bVar.b);
                        textViewArr3[i2].setText(g9bVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(g9bVar.d ? svb.x6 : svb.p7));
                        textViewArr2[i2].setText(g9bVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(g9bVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(g9bVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(g9bVar.f);
                        textViewArr3[i2].setText(g9bVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(g9bVar.h ? svb.x6 : svb.p7));
                        textViewArr2[i2].setText(g9bVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(g9bVar.z);
                        textViewArr3[i2].setText(g9bVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(g9bVar.B ? svb.x6 : svb.p7));
                        textViewArr2[i2].setText(g9bVar.y);
                        if (!g9bVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(g9bVar.j);
                        textViewArr3[i2].setText(g9bVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(g9bVar.l ? svb.x6 : svb.p7));
                        textViewArr2[i2].setText(g9bVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(g9bVar.E);
                        textViewArr3[i2].setText(g9bVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(g9bVar.G ? svb.x6 : svb.p7));
                        textViewArr2[i2].setText(g9bVar.D);
                        if (!g9bVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(g9bVar.p);
                        textViewArr3[i2].setText(g9bVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(g9bVar.r ? svb.x6 : svb.p7));
                        textViewArr2[i2].setText(g9bVar.o);
                        if (!g9bVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(g9bVar.u);
                        textViewArr3[i2].setText(g9bVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(g9bVar.w ? svb.x6 : svb.p7));
                        textViewArr2[i2].setText(g9bVar.t);
                        if (!g9bVar.x) {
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
            for (int i4 = 0; i4 < f9bVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) f9bVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            f9bVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.V;
            if (i >= i5 && i <= this.W) {
                ((o9b) view).setData((e9b) l9bVar.R.get(i - i5));
                return;
            }
            int i6 = this.S;
            if (i >= i6 && i <= this.T) {
                ((o9b) view).setData((e9b) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.Y;
            if (i < i7 || i > this.Z) {
                return;
            }
            ((o9b) view).setData((e9b) l9bVar.Q.get(i - i7));
            return;
        }
        int i8 = i - this.J;
        i9b i9bVar3 = (i9b) arrayList.get(i8);
        o9b o9bVar = (o9b) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = o9bVar.f;
        TextView textView2 = o9bVar.d;
        uc0 uc0Var = o9bVar.n;
        TLRPC.ChatFull chatFull = o9bVar.x;
        m9b m9bVar = o9bVar.a;
        o9bVar.w = i9bVar3;
        o9bVar.y = !z2;
        k97 k97Var3 = i9bVar3.b;
        ArrayList arrayList3 = k97Var3.p0;
        if (arrayList3 != null) {
            k97Var = k97Var3;
            f = 1.0f;
            m9bVar.j(sr5.f(df4.x(arrayList3, ul.Z0(false), false, null, false), k97Var3.n0), "50_50", sr5.f(df4.x(k97Var3.p0, 50, false, null, false), k97Var3.n0), "b1", 0, k97Var);
            m9bVar.setRoundRadius(ul.M(9.0f));
            m9bVar.setScaleX(0.96f);
            m9bVar.setScaleY(0.96f);
        } else {
            k97Var = k97Var3;
            f = 1.0f;
            if (chatFull.chat_photo.sizes.size() <= 0) {
                k97Var2 = k97Var;
                i9bVar = i9bVar3;
                TLRPC.Chat M0 = qh7.s1(uic.t0).M0(Long.valueOf(chatFull.id));
                uc0Var.p(M0);
                m9bVar.g(M0, uc0Var);
                m9bVar.setRoundRadius(ul.M(46.0f) >> 1);
                m9bVar.setScaleX(1.0f);
                m9bVar.setScaleY(1.0f);
                if (k97Var2.x4()) {
                    m9bVar.setScaleX(f);
                    m9bVar.setScaleY(f);
                    m9bVar.setRoundRadius(ul.M(46.0f) >> 1);
                }
                if (!k97Var2.J3()) {
                    charSequence = xg4.p(k97Var2.z1(true).trim(), ", ", k97Var2.x1(true).trim());
                } else if (k97Var2.x4()) {
                    charSequence = fg6.M0(2131744334, null);
                } else {
                    charSequence = k97Var2.z;
                    if (charSequence == null) {
                        charSequence = k97Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                o9bVar.b.k(ul.L3(ul.L2(spannableStringBuilder), null));
                o9bVar.c.setText(String.format(fg6.J0(i9bVar.d(), "Views"), ul.p0(i9bVar.d(), 0)));
                i9bVar2 = i9bVar;
                Date date = new Date((i9bVar2.b != null ? 0L : r6.k.date) * 1000);
                o9bVar.e.setText(fg6.a0(null, null, 2131742283, fg6.D0().B0().format(date), fg6.D0().o0().format(date)));
                textView2.setText(ul.p0(i9bVar2.a(), 0));
                textView.setText(ul.p0(i9bVar2.c(), 0));
                textView2.setVisibility(i9bVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(i9bVar2.c() == 0 ? 8 : 0);
                o9bVar.invalidate();
                if (i9bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
                    o9bVar.setImageViewAction(null);
                    return;
                } else {
                    o9bVar.setImageViewAction(new x39(this, i9bVar2, (byte) 24));
                    return;
                }
            }
            m9bVar.o(sr5.i(chatFull.chat_photo.sizes.get(0), chatFull.chat_photo), "50_50", null, null, o9bVar.x);
            m9bVar.setRoundRadius(ul.M(46.0f) >> 1);
            m9bVar.setScaleX(0.96f);
            m9bVar.setScaleY(0.96f);
        }
        i9bVar = i9bVar3;
        k97Var2 = k97Var;
        if (k97Var2.x4()) {
        }
        if (!k97Var2.J3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        o9bVar.b.k(ul.L3(ul.L2(spannableStringBuilder2), null));
        o9bVar.c.setText(String.format(fg6.J0(i9bVar.d(), "Views"), ul.p0(i9bVar.d(), 0)));
        i9bVar2 = i9bVar;
        Date date2 = new Date((i9bVar2.b != null ? 0L : r6.k.date) * 1000);
        o9bVar.e.setText(fg6.a0(null, null, 2131742283, fg6.D0().B0().format(date2), fg6.D0().o0().format(date2)));
        textView2.setText(ul.p0(i9bVar2.a(), 0));
        textView.setText(ul.p0(i9bVar2.c(), 0));
        textView2.setVisibility(i9bVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(i9bVar2.c() == 0 ? 8 : 0);
        o9bVar.invalidate();
        if (i9bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View xjaVar;
        int i2;
        l9b l9bVar = this.e0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) l9bVar).currentAccount;
            xjaVar = new n8b(l9bVar, context, i2, i, l9bVar.a0);
            xjaVar.setWillNotDraw(false);
        } else if (i == 9) {
            xjaVar = new o8b(viewGroup.getContext(), l9bVar.a, l9bVar.getResourceProvider());
            xjaVar.setWillNotDraw(false);
        } else if (i == 11) {
            xjaVar = new kf6(viewGroup.getContext());
        } else if (i == 12) {
            xjaVar = new b54(viewGroup.getContext(), ul.M(15.0f));
        } else if (i == 13) {
            p8b p8bVar = new p8b(viewGroup.getContext(), null);
            p8bVar.setWillNotDraw(false);
            p8bVar.setPadding(p8bVar.getPaddingLeft(), ul.M(16.0f), p8bVar.getRight(), ul.M(16.0f));
            xjaVar = p8bVar;
        } else if (i == 14) {
            xjaVar = new f9b(viewGroup.getContext(), l9bVar.c0 ? 2 : 4);
        } else if (i == 15) {
            zn6 zn6Var = new zn6(viewGroup.getContext(), null);
            zn6Var.a(svb.v6, svb.u6);
            xjaVar = zn6Var;
        } else {
            xjaVar = new xja(viewGroup.getContext(), 0, 0);
        }
        return ez6.h(xjaVar, xjaVar, -1, -2);
    }
}
