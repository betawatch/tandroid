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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t6b extends kc9 {
    public int d;
    public int d0;
    public final /* synthetic */ o7b e0;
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

    public t6b(o7b o7bVar) {
        this.e0 = o7bVar;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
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
        o7b o7bVar = this.e0;
        ArrayList arrayList = o7bVar.z0;
        ArrayList arrayList2 = o7bVar.Q;
        ArrayList arrayList3 = o7bVar.R;
        ArrayList arrayList4 = o7bVar.P;
        if (o7bVar.c0) {
            if (o7bVar.H != null) {
                int i = this.d0;
                this.c = i;
                this.d0 = i + 2;
                this.d = i + 1;
            }
            a7b a7bVar = o7bVar.d;
            if (a7bVar != null && !a7bVar.l) {
                int i2 = this.d0;
                if (i2 > 0) {
                    this.d0 = i2 + 1;
                    dtVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.d0;
                this.d0 = i3 + 1;
                this.e = i3;
            }
            a7b a7bVar2 = o7bVar.I;
            if (a7bVar2 != null && !a7bVar2.l) {
                int i4 = this.d0;
                if (i4 > 0) {
                    this.d0 = i4 + 1;
                    dtVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.L = i5;
            }
            a7b a7bVar3 = o7bVar.J;
            if (a7bVar3 != null && !a7bVar3.l && !a7bVar3.a) {
                int i6 = this.d0;
                if (i6 > 0) {
                    this.d0 = i6 + 1;
                    dtVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.d0;
                this.d0 = i7 + 1;
                this.M = i7;
            }
            a7b a7bVar4 = o7bVar.K;
            if (a7bVar4 != null && !a7bVar4.l && !a7bVar4.a) {
                int i8 = this.d0;
                if (i8 > 0) {
                    this.d0 = i8 + 1;
                    dtVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.d0;
                this.d0 = i9 + 1;
                this.N = i9;
            }
            a7b a7bVar5 = o7bVar.L;
            if (a7bVar5 != null && !a7bVar5.l && !a7bVar5.a) {
                int i10 = this.d0;
                if (i10 > 0) {
                    this.d0 = i10 + 1;
                    dtVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.d0;
                this.d0 = i11 + 1;
                this.O = i11;
            }
            a7b a7bVar6 = o7bVar.M;
            if (a7bVar6 != null && !a7bVar6.l && !a7bVar6.a) {
                int i12 = this.d0;
                if (i12 > 0) {
                    this.d0 = i12 + 1;
                    dtVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.d0;
                this.d0 = i13 + 1;
                this.P = i13;
            }
            a7b a7bVar7 = o7bVar.e;
            if (a7bVar7 != null && !a7bVar7.l && !a7bVar7.a) {
                int i14 = this.d0;
                if (i14 > 0) {
                    this.d0 = i14 + 1;
                    dtVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.d0;
                this.d0 = i15 + 1;
                this.n = i15;
            }
            a7b a7bVar8 = o7bVar.N;
            if (a7bVar8 != null && !a7bVar8.l && !a7bVar8.a) {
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
                int size3 = o7bVar.O.size();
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
        if (o7bVar.f != null) {
            int i30 = this.d0;
            this.c = i30;
            this.d0 = i30 + 2;
            this.d = i30 + 1;
        }
        a7b a7bVar9 = o7bVar.d;
        if (a7bVar9 != null && !a7bVar9.l) {
            int i31 = this.d0;
            if (i31 > 0) {
                this.d0 = i31 + 1;
                dtVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.d0;
            this.d0 = i32 + 1;
            this.e = i32;
        }
        a7b a7bVar10 = o7bVar.h;
        if (a7bVar10 != null && !a7bVar10.l) {
            int i33 = this.d0;
            if (i33 > 0) {
                this.d0 = i33 + 1;
                dtVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.d0;
            this.d0 = i34 + 1;
            this.h = i34;
        }
        a7b a7bVar11 = o7bVar.y;
        if (a7bVar11 != null && !a7bVar11.l) {
            int i35 = this.d0;
            if (i35 > 0) {
                this.d0 = i35 + 1;
                dtVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.d0;
            this.d0 = i36 + 1;
            this.E = i36;
        }
        a7b a7bVar12 = o7bVar.e;
        if (a7bVar12 != null && !a7bVar12.l) {
            int i37 = this.d0;
            if (i37 > 0) {
                this.d0 = i37 + 1;
                dtVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.d0;
            this.d0 = i38 + 1;
            this.n = i38;
        }
        a7b a7bVar13 = o7bVar.s;
        if (a7bVar13 != null && !a7bVar13.l) {
            int i39 = this.d0;
            if (i39 > 0) {
                this.d0 = i39 + 1;
                dtVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.d0;
            this.d0 = i40 + 1;
            this.w = i40;
        }
        a7b a7bVar14 = o7bVar.w;
        if (a7bVar14 != null && !a7bVar14.l) {
            int i41 = this.d0;
            if (i41 > 0) {
                this.d0 = i41 + 1;
                dtVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.d0;
            this.d0 = i42 + 1;
            this.x = i42;
        }
        a7b a7bVar15 = o7bVar.x;
        if (a7bVar15 != null && !a7bVar15.l) {
            int i43 = this.d0;
            if (i43 > 0) {
                this.d0 = i43 + 1;
                dtVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.d0;
            this.d0 = i44 + 1;
            this.y = i44;
        }
        a7b a7bVar16 = o7bVar.n;
        if (a7bVar16 != null && !a7bVar16.l) {
            int i45 = this.d0;
            if (i45 > 0) {
                this.d0 = i45 + 1;
                dtVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.d0;
            this.d0 = i46 + 1;
            this.r = i46;
        }
        a7b a7bVar17 = o7bVar.r;
        if (a7bVar17 != null && !a7bVar17.k && !a7bVar17.a) {
            int i47 = this.d0;
            if (i47 > 0) {
                this.d0 = i47 + 1;
                dtVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.d0;
            this.d0 = i48 + 1;
            this.s = i48;
        }
        a7b a7bVar18 = o7bVar.E;
        if (a7bVar18 != null && !a7bVar18.l && !a7bVar18.a) {
            int i49 = this.d0;
            if (i49 > 0) {
                this.d0 = i49 + 1;
                dtVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.d0;
            this.d0 = i50 + 1;
            this.F = i50;
        }
        a7b a7bVar19 = o7bVar.F;
        if (a7bVar19 != null && !a7bVar19.l && !a7bVar19.a) {
            int i51 = this.d0;
            if (i51 > 0) {
                this.d0 = i51 + 1;
                dtVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.d0;
            this.d0 = i52 + 1;
            this.G = i52;
        }
        a7b a7bVar20 = o7bVar.G;
        if (a7bVar20 != null && !a7bVar20.l && !a7bVar20.a) {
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
            int size7 = o7bVar.w0.size();
            int size8 = o7bVar.v0.size();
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

    @Override // rc9
    public final int b() {
        return this.d0;
    }

    @Override // rc9
    public final long c(int i) {
        if (i >= this.J && i < this.K) {
            return ((l7b) this.e0.z0.get(i - r0)).b();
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

    @Override // rc9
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
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        s87 s87Var;
        float f;
        s87 s87Var2;
        l7b l7bVar;
        CharSequence charSequence;
        l7b l7bVar2;
        View view = od9Var.a;
        o7b o7bVar = this.e0;
        ArrayList arrayList = o7bVar.z0;
        ArrayList arrayList2 = o7bVar.P;
        boolean z = o7bVar.c0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((z6b) view).e(this.e == i ? o7bVar.d : this.h == i ? o7bVar.h : this.r == i ? o7bVar.n : this.w == i ? o7bVar.s : this.x == i ? o7bVar.w : this.s == i ? o7bVar.r : this.n == i ? o7bVar.e : this.E == i ? o7bVar.y : this.F == i ? o7bVar.E : this.G == i ? o7bVar.F : this.H == i ? o7bVar.G : this.L == i ? o7bVar.I : this.M == i ? o7bVar.J : this.N == i ? o7bVar.K : this.O == i ? o7bVar.L : this.P == i ? o7bVar.M : this.Q == i ? o7bVar.N : o7bVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                rl1 rl1Var = (rl1) view;
                rl1Var.c(true);
                rl1Var.b(o7bVar.g0, o7bVar.f0);
                rl1Var.setPadding(0, ol.M(16.0f), 0, ol.M(16.0f));
                if (i == this.c) {
                    rl1Var.setTitle(of6.M0(2131744538, "StatisticOverview"));
                    return;
                }
                if (i == this.U) {
                    rl1Var.setTitle(of6.M0(2131743675, "TopAdmins"));
                    return;
                }
                if (i == this.X) {
                    rl1Var.setTitle(of6.M0(2131743672, "TopInviters"));
                    return;
                } else {
                    if (i == this.R) {
                        rl1Var.setTitle(of6.M0(2131743671, "TopMembers"));
                        return;
                    }
                    rl1Var.c(false);
                    rl1Var.setPadding(ol.M(2.0f), ol.M(15.0f), ol.M(2.0f), ol.M(6.0f));
                    rl1Var.setTitle(of6.M0(2131746079, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((hn6) view).b(R.drawable.arrow_more, 5, of6.G(o7bVar.O.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            i7b i7bVar = (i7b) view;
            if (z) {
                i7bVar.setData(o7bVar.H);
                return;
            }
            j7b j7bVar = o7bVar.f;
            TextView[] textViewArr = i7bVar.a;
            TextView[] textViewArr2 = i7bVar.c;
            TextView[] textViewArr3 = i7bVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(j7bVar.b);
                        textViewArr3[i2].setText(j7bVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(j7bVar.d ? wtb.x6 : wtb.p7));
                        textViewArr2[i2].setText(j7bVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(j7bVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(j7bVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(j7bVar.f);
                        textViewArr3[i2].setText(j7bVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(j7bVar.h ? wtb.x6 : wtb.p7));
                        textViewArr2[i2].setText(j7bVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(j7bVar.z);
                        textViewArr3[i2].setText(j7bVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(j7bVar.B ? wtb.x6 : wtb.p7));
                        textViewArr2[i2].setText(j7bVar.y);
                        if (!j7bVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(j7bVar.j);
                        textViewArr3[i2].setText(j7bVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(j7bVar.l ? wtb.x6 : wtb.p7));
                        textViewArr2[i2].setText(j7bVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(j7bVar.E);
                        textViewArr3[i2].setText(j7bVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(j7bVar.G ? wtb.x6 : wtb.p7));
                        textViewArr2[i2].setText(j7bVar.D);
                        if (!j7bVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(j7bVar.p);
                        textViewArr3[i2].setText(j7bVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(j7bVar.r ? wtb.x6 : wtb.p7));
                        textViewArr2[i2].setText(j7bVar.o);
                        if (!j7bVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(j7bVar.u);
                        textViewArr3[i2].setText(j7bVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(j7bVar.w ? wtb.x6 : wtb.p7));
                        textViewArr2[i2].setText(j7bVar.t);
                        if (!j7bVar.x) {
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
            for (int i4 = 0; i4 < i7bVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) i7bVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            i7bVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.V;
            if (i >= i5 && i <= this.W) {
                ((r7b) view).setData((h7b) o7bVar.R.get(i - i5));
                return;
            }
            int i6 = this.S;
            if (i >= i6 && i <= this.T) {
                ((r7b) view).setData((h7b) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.Y;
            if (i < i7 || i > this.Z) {
                return;
            }
            ((r7b) view).setData((h7b) o7bVar.Q.get(i - i7));
            return;
        }
        int i8 = i - this.J;
        l7b l7bVar3 = (l7b) arrayList.get(i8);
        r7b r7bVar = (r7b) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = r7bVar.f;
        TextView textView2 = r7bVar.d;
        oc0 oc0Var = r7bVar.n;
        TLRPC.ChatFull chatFull = r7bVar.x;
        p7b p7bVar = r7bVar.a;
        r7bVar.w = l7bVar3;
        r7bVar.y = !z2;
        s87 s87Var3 = l7bVar3.b;
        ArrayList arrayList3 = s87Var3.p0;
        if (arrayList3 != null) {
            s87Var = s87Var3;
            f = 1.0f;
            p7bVar.j(cr5.f(pe4.x(arrayList3, ol.Z0(false), false, null, false), s87Var3.n0), "50_50", cr5.f(pe4.x(s87Var3.p0, 50, false, null, false), s87Var3.n0), "b1", 0, s87Var);
            p7bVar.setRoundRadius(ol.M(9.0f));
            p7bVar.setScaleX(0.96f);
            p7bVar.setScaleY(0.96f);
        } else {
            s87Var = s87Var3;
            f = 1.0f;
            if (chatFull.chat_photo.sizes.size() <= 0) {
                s87Var2 = s87Var;
                l7bVar = l7bVar3;
                TLRPC.Chat M0 = yg7.s1(xgc.t0).M0(Long.valueOf(chatFull.id));
                oc0Var.p(M0);
                p7bVar.g(M0, oc0Var);
                p7bVar.setRoundRadius(ol.M(46.0f) >> 1);
                p7bVar.setScaleX(1.0f);
                p7bVar.setScaleY(1.0f);
                if (s87Var2.w4()) {
                    p7bVar.setScaleX(f);
                    p7bVar.setScaleY(f);
                    p7bVar.setRoundRadius(ol.M(46.0f) >> 1);
                }
                if (!s87Var2.I3()) {
                    charSequence = ig4.p(s87Var2.y1(true).trim(), ", ", s87Var2.w1(true).trim());
                } else if (s87Var2.w4()) {
                    charSequence = of6.M0(2131744378, null);
                } else {
                    charSequence = s87Var2.z;
                    if (charSequence == null) {
                        charSequence = s87Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                r7bVar.b.k(ol.K3(ol.K2(spannableStringBuilder), null));
                r7bVar.c.setText(String.format(of6.J0(l7bVar.d(), "Views"), ol.p0(l7bVar.d(), 0)));
                l7bVar2 = l7bVar;
                Date date = new Date((l7bVar2.b != null ? 0L : r6.k.date) * 1000);
                r7bVar.e.setText(of6.a0(null, null, 2131742327, of6.D0().B0().format(date), of6.D0().o0().format(date)));
                textView2.setText(ol.p0(l7bVar2.a(), 0));
                textView.setText(ol.p0(l7bVar2.c(), 0));
                textView2.setVisibility(l7bVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(l7bVar2.c() == 0 ? 8 : 0);
                r7bVar.invalidate();
                if (l7bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
                    r7bVar.setImageViewAction(null);
                    return;
                } else {
                    r7bVar.setImageViewAction(new v29(this, l7bVar2, (byte) 23));
                    return;
                }
            }
            p7bVar.o(cr5.i(chatFull.chat_photo.sizes.get(0), chatFull.chat_photo), "50_50", null, null, r7bVar.x);
            p7bVar.setRoundRadius(ol.M(46.0f) >> 1);
            p7bVar.setScaleX(0.96f);
            p7bVar.setScaleY(0.96f);
        }
        l7bVar = l7bVar3;
        s87Var2 = s87Var;
        if (s87Var2.w4()) {
        }
        if (!s87Var2.I3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        r7bVar.b.k(ol.K3(ol.K2(spannableStringBuilder2), null));
        r7bVar.c.setText(String.format(of6.J0(l7bVar.d(), "Views"), ol.p0(l7bVar.d(), 0)));
        l7bVar2 = l7bVar;
        Date date2 = new Date((l7bVar2.b != null ? 0L : r6.k.date) * 1000);
        r7bVar.e.setText(of6.a0(null, null, 2131742327, of6.D0().B0().format(date2), of6.D0().o0().format(date2)));
        textView2.setText(ol.p0(l7bVar2.a(), 0));
        textView.setText(ol.p0(l7bVar2.c(), 0));
        textView2.setVisibility(l7bVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(l7bVar2.c() == 0 ? 8 : 0);
        r7bVar.invalidate();
        if (l7bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        o7b o7bVar = this.e0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) o7bVar).currentAccount;
            View q6bVar = new q6b(o7bVar, context, i2, i, o7bVar.a0);
            q6bVar.setWillNotDraw(false);
            view = q6bVar;
        } else if (i == 9) {
            View r6bVar = new r6b(viewGroup.getContext(), o7bVar.a, o7bVar.getResourceProvider());
            r6bVar.setWillNotDraw(false);
            view = r6bVar;
        } else if (i == 11) {
            view = new te6(viewGroup.getContext());
        } else if (i == 12) {
            view = new w44(viewGroup.getContext(), ol.M(15.0f));
        } else if (i == 13) {
            View s6bVar = new s6b(viewGroup.getContext(), null);
            s6bVar.setWillNotDraw(false);
            s6bVar.setPadding(s6bVar.getPaddingLeft(), ol.M(16.0f), s6bVar.getRight(), ol.M(16.0f));
            view = s6bVar;
        } else if (i == 14) {
            view = new i7b(viewGroup.getContext(), o7bVar.c0 ? 2 : 4);
        } else if (i == 15) {
            hn6 hn6Var = new hn6(viewGroup.getContext());
            hn6Var.a(wtb.v6, wtb.u6);
            view = hn6Var;
        } else {
            view = new eia(viewGroup.getContext(), 0, 0);
        }
        return my6.h(view, view, -1, -2);
    }
}
