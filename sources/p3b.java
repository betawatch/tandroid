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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class p3b extends k99 {
    public int d;
    public int d0;
    public final /* synthetic */ k4b e0;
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
    public final rs b0 = new rs(0);
    public final rs c0 = new rs(0);

    public p3b(k4b k4bVar) {
        this.e0 = k4bVar;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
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
        rs rsVar = this.c0;
        rsVar.clear();
        rs rsVar2 = this.b0;
        rsVar2.clear();
        k4b k4bVar = this.e0;
        ArrayList arrayList = k4bVar.z0;
        ArrayList arrayList2 = k4bVar.Q;
        ArrayList arrayList3 = k4bVar.R;
        ArrayList arrayList4 = k4bVar.P;
        if (k4bVar.c0) {
            if (k4bVar.H != null) {
                int i = this.d0;
                this.c = i;
                this.d0 = i + 2;
                this.d = i + 1;
            }
            w3b w3bVar = k4bVar.d;
            if (w3bVar != null && !w3bVar.l) {
                int i2 = this.d0;
                if (i2 > 0) {
                    this.d0 = i2 + 1;
                    rsVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.d0;
                this.d0 = i3 + 1;
                this.e = i3;
            }
            w3b w3bVar2 = k4bVar.I;
            if (w3bVar2 != null && !w3bVar2.l) {
                int i4 = this.d0;
                if (i4 > 0) {
                    this.d0 = i4 + 1;
                    rsVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.L = i5;
            }
            w3b w3bVar3 = k4bVar.J;
            if (w3bVar3 != null && !w3bVar3.l && !w3bVar3.a) {
                int i6 = this.d0;
                if (i6 > 0) {
                    this.d0 = i6 + 1;
                    rsVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.d0;
                this.d0 = i7 + 1;
                this.M = i7;
            }
            w3b w3bVar4 = k4bVar.K;
            if (w3bVar4 != null && !w3bVar4.l && !w3bVar4.a) {
                int i8 = this.d0;
                if (i8 > 0) {
                    this.d0 = i8 + 1;
                    rsVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.d0;
                this.d0 = i9 + 1;
                this.N = i9;
            }
            w3b w3bVar5 = k4bVar.L;
            if (w3bVar5 != null && !w3bVar5.l && !w3bVar5.a) {
                int i10 = this.d0;
                if (i10 > 0) {
                    this.d0 = i10 + 1;
                    rsVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.d0;
                this.d0 = i11 + 1;
                this.O = i11;
            }
            w3b w3bVar6 = k4bVar.M;
            if (w3bVar6 != null && !w3bVar6.l && !w3bVar6.a) {
                int i12 = this.d0;
                if (i12 > 0) {
                    this.d0 = i12 + 1;
                    rsVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.d0;
                this.d0 = i13 + 1;
                this.P = i13;
            }
            w3b w3bVar7 = k4bVar.e;
            if (w3bVar7 != null && !w3bVar7.l && !w3bVar7.a) {
                int i14 = this.d0;
                if (i14 > 0) {
                    this.d0 = i14 + 1;
                    rsVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.d0;
                this.d0 = i15 + 1;
                this.n = i15;
            }
            w3b w3bVar8 = k4bVar.N;
            if (w3bVar8 != null && !w3bVar8.l && !w3bVar8.a) {
                int i16 = this.d0;
                if (i16 > 0) {
                    this.d0 = i16 + 1;
                    rsVar2.add(Integer.valueOf(i16));
                }
                int i17 = this.d0;
                this.d0 = i17 + 1;
                this.Q = i17;
            }
            if (arrayList4.size() > 0) {
                int i18 = this.d0;
                if (i18 > 0) {
                    this.d0 = i18 + 1;
                    rsVar2.add(Integer.valueOf(i18));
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
                int size3 = k4bVar.O.size();
                int i21 = this.d0;
                if (size2 != size3) {
                    this.d0 = i21 + 1;
                    this.a0 = i21;
                } else {
                    this.d0 = i21 + 1;
                    rsVar.add(Integer.valueOf(i21));
                }
            }
            if (arrayList3.size() > 0) {
                int i22 = this.d0;
                if (i22 > 0) {
                    this.d0 = i22 + 1;
                    rsVar2.add(Integer.valueOf(i22));
                }
                int i23 = this.d0;
                int i24 = i23 + 1;
                this.U = i23;
                this.d0 = i23 + 2;
                this.V = i24;
                int size4 = arrayList3.size() + i24;
                this.W = size4 - 1;
                this.d0 = size4 + 1;
                rsVar.add(Integer.valueOf(size4));
            }
            if (arrayList2.size() > 0) {
                int i25 = this.d0;
                if (i25 > 0) {
                    this.d0 = i25 + 1;
                    rsVar2.add(Integer.valueOf(i25));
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
                rsVar.add(Integer.valueOf(i28));
                int i29 = this.d0;
                this.d0 = i29 + 1;
                rsVar2.add(Integer.valueOf(i29));
                return;
            }
            return;
        }
        if (k4bVar.f != null) {
            int i30 = this.d0;
            this.c = i30;
            this.d0 = i30 + 2;
            this.d = i30 + 1;
        }
        w3b w3bVar9 = k4bVar.d;
        if (w3bVar9 != null && !w3bVar9.l) {
            int i31 = this.d0;
            if (i31 > 0) {
                this.d0 = i31 + 1;
                rsVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.d0;
            this.d0 = i32 + 1;
            this.e = i32;
        }
        w3b w3bVar10 = k4bVar.h;
        if (w3bVar10 != null && !w3bVar10.l) {
            int i33 = this.d0;
            if (i33 > 0) {
                this.d0 = i33 + 1;
                rsVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.d0;
            this.d0 = i34 + 1;
            this.h = i34;
        }
        w3b w3bVar11 = k4bVar.y;
        if (w3bVar11 != null && !w3bVar11.l) {
            int i35 = this.d0;
            if (i35 > 0) {
                this.d0 = i35 + 1;
                rsVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.d0;
            this.d0 = i36 + 1;
            this.E = i36;
        }
        w3b w3bVar12 = k4bVar.e;
        if (w3bVar12 != null && !w3bVar12.l) {
            int i37 = this.d0;
            if (i37 > 0) {
                this.d0 = i37 + 1;
                rsVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.d0;
            this.d0 = i38 + 1;
            this.n = i38;
        }
        w3b w3bVar13 = k4bVar.s;
        if (w3bVar13 != null && !w3bVar13.l) {
            int i39 = this.d0;
            if (i39 > 0) {
                this.d0 = i39 + 1;
                rsVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.d0;
            this.d0 = i40 + 1;
            this.w = i40;
        }
        w3b w3bVar14 = k4bVar.w;
        if (w3bVar14 != null && !w3bVar14.l) {
            int i41 = this.d0;
            if (i41 > 0) {
                this.d0 = i41 + 1;
                rsVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.d0;
            this.d0 = i42 + 1;
            this.x = i42;
        }
        w3b w3bVar15 = k4bVar.x;
        if (w3bVar15 != null && !w3bVar15.l) {
            int i43 = this.d0;
            if (i43 > 0) {
                this.d0 = i43 + 1;
                rsVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.d0;
            this.d0 = i44 + 1;
            this.y = i44;
        }
        w3b w3bVar16 = k4bVar.n;
        if (w3bVar16 != null && !w3bVar16.l) {
            int i45 = this.d0;
            if (i45 > 0) {
                this.d0 = i45 + 1;
                rsVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.d0;
            this.d0 = i46 + 1;
            this.r = i46;
        }
        w3b w3bVar17 = k4bVar.r;
        if (w3bVar17 != null && !w3bVar17.k && !w3bVar17.a) {
            int i47 = this.d0;
            if (i47 > 0) {
                this.d0 = i47 + 1;
                rsVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.d0;
            this.d0 = i48 + 1;
            this.s = i48;
        }
        w3b w3bVar18 = k4bVar.E;
        if (w3bVar18 != null && !w3bVar18.l && !w3bVar18.a) {
            int i49 = this.d0;
            if (i49 > 0) {
                this.d0 = i49 + 1;
                rsVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.d0;
            this.d0 = i50 + 1;
            this.F = i50;
        }
        w3b w3bVar19 = k4bVar.F;
        if (w3bVar19 != null && !w3bVar19.l && !w3bVar19.a) {
            int i51 = this.d0;
            if (i51 > 0) {
                this.d0 = i51 + 1;
                rsVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.d0;
            this.d0 = i52 + 1;
            this.G = i52;
        }
        w3b w3bVar20 = k4bVar.G;
        if (w3bVar20 != null && !w3bVar20.l && !w3bVar20.a) {
            int i53 = this.d0;
            if (i53 > 0) {
                this.d0 = i53 + 1;
                rsVar2.add(Integer.valueOf(i53));
            }
            int i54 = this.d0;
            this.d0 = i54 + 1;
            this.H = i54;
        }
        int i55 = this.d0;
        this.d0 = i55 + 1;
        rsVar2.add(Integer.valueOf(i55));
        if (arrayList.size() > 0) {
            int i56 = this.d0;
            int i57 = i56 + 1;
            this.I = i56;
            this.d0 = i56 + 2;
            this.J = i57;
            int size6 = arrayList.size() + i57;
            this.K = size6 - 1;
            this.d0 = size6;
            int size7 = k4bVar.w0.size();
            int size8 = k4bVar.v0.size();
            int i58 = this.d0;
            if (size7 != size8) {
                this.d0 = i58 + 1;
                this.f = i58;
            } else {
                this.d0 = i58 + 1;
                rsVar.add(Integer.valueOf(i58));
            }
            int i59 = this.d0;
            this.d0 = i59 + 1;
            rsVar2.add(Integer.valueOf(i59));
        }
    }

    @Override // r99
    public final int b() {
        return this.d0;
    }

    @Override // r99
    public final long c(int i) {
        if (i >= this.J && i < this.K) {
            return ((h4b) this.e0.z0.get(i - r0)).b();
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

    @Override // r99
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
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        y57 y57Var;
        float f;
        y57 y57Var2;
        h4b h4bVar;
        CharSequence charSequence;
        h4b h4bVar2;
        View view = na9Var.a;
        k4b k4bVar = this.e0;
        ArrayList arrayList = k4bVar.z0;
        ArrayList arrayList2 = k4bVar.P;
        boolean z = k4bVar.c0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((v3b) view).e(this.e == i ? k4bVar.d : this.h == i ? k4bVar.h : this.r == i ? k4bVar.n : this.w == i ? k4bVar.s : this.x == i ? k4bVar.w : this.s == i ? k4bVar.r : this.n == i ? k4bVar.e : this.E == i ? k4bVar.y : this.F == i ? k4bVar.E : this.G == i ? k4bVar.F : this.H == i ? k4bVar.G : this.L == i ? k4bVar.I : this.M == i ? k4bVar.J : this.N == i ? k4bVar.K : this.O == i ? k4bVar.L : this.P == i ? k4bVar.M : this.Q == i ? k4bVar.N : k4bVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                sk1 sk1Var = (sk1) view;
                sk1Var.c(true);
                sk1Var.b(k4bVar.g0, k4bVar.f0);
                sk1Var.setPadding(0, gl.M(16.0f), 0, gl.M(16.0f));
                if (i == this.c) {
                    sk1Var.setTitle(sc6.M0(2131744544, "StatisticOverview"));
                    return;
                }
                if (i == this.U) {
                    sk1Var.setTitle(sc6.M0(2131743681, "TopAdmins"));
                    return;
                }
                if (i == this.X) {
                    sk1Var.setTitle(sc6.M0(2131743678, "TopInviters"));
                    return;
                } else {
                    if (i == this.R) {
                        sk1Var.setTitle(sc6.M0(2131743677, "TopMembers"));
                        return;
                    }
                    sk1Var.c(false);
                    sk1Var.setPadding(gl.M(2.0f), gl.M(15.0f), gl.M(2.0f), gl.M(6.0f));
                    sk1Var.setTitle(sc6.M0(2131746084, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((nk6) view).b(R.drawable.arrow_more, 5, sc6.G(k4bVar.O.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            e4b e4bVar = (e4b) view;
            if (z) {
                e4bVar.setData(k4bVar.H);
                return;
            }
            f4b f4bVar = k4bVar.f;
            TextView[] textViewArr = e4bVar.a;
            TextView[] textViewArr2 = e4bVar.c;
            TextView[] textViewArr3 = e4bVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(f4bVar.b);
                        textViewArr3[i2].setText(f4bVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(f4bVar.d ? pqb.x6 : pqb.p7));
                        textViewArr2[i2].setText(f4bVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(f4bVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(f4bVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(f4bVar.f);
                        textViewArr3[i2].setText(f4bVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(f4bVar.h ? pqb.x6 : pqb.p7));
                        textViewArr2[i2].setText(f4bVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(f4bVar.z);
                        textViewArr3[i2].setText(f4bVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(f4bVar.B ? pqb.x6 : pqb.p7));
                        textViewArr2[i2].setText(f4bVar.y);
                        if (!f4bVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(f4bVar.j);
                        textViewArr3[i2].setText(f4bVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(f4bVar.l ? pqb.x6 : pqb.p7));
                        textViewArr2[i2].setText(f4bVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(f4bVar.E);
                        textViewArr3[i2].setText(f4bVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(f4bVar.G ? pqb.x6 : pqb.p7));
                        textViewArr2[i2].setText(f4bVar.D);
                        if (!f4bVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(f4bVar.p);
                        textViewArr3[i2].setText(f4bVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(f4bVar.r ? pqb.x6 : pqb.p7));
                        textViewArr2[i2].setText(f4bVar.o);
                        if (!f4bVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(f4bVar.u);
                        textViewArr3[i2].setText(f4bVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(f4bVar.w ? pqb.x6 : pqb.p7));
                        textViewArr2[i2].setText(f4bVar.t);
                        if (!f4bVar.x) {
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
            for (int i4 = 0; i4 < e4bVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) e4bVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            e4bVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.V;
            if (i >= i5 && i <= this.W) {
                ((n4b) view).setData((d4b) k4bVar.R.get(i - i5));
                return;
            }
            int i6 = this.S;
            if (i >= i6 && i <= this.T) {
                ((n4b) view).setData((d4b) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.Y;
            if (i < i7 || i > this.Z) {
                return;
            }
            ((n4b) view).setData((d4b) k4bVar.Q.get(i - i7));
            return;
        }
        int i8 = i - this.J;
        h4b h4bVar3 = (h4b) arrayList.get(i8);
        n4b n4bVar = (n4b) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = n4bVar.f;
        TextView textView2 = n4bVar.d;
        rb0 rb0Var = n4bVar.n;
        TLRPC.ChatFull chatFull = n4bVar.x;
        l4b l4bVar = n4bVar.a;
        n4bVar.w = h4bVar3;
        n4bVar.y = !z2;
        y57 y57Var3 = h4bVar3.b;
        ArrayList arrayList3 = y57Var3.p0;
        if (arrayList3 != null) {
            y57Var = y57Var3;
            f = 1.0f;
            l4bVar.j(io5.f(tc4.x(arrayList3, gl.Z0(false), false, null, false), y57Var3.n0), "50_50", io5.f(tc4.x(y57Var3.p0, 50, false, null, false), y57Var3.n0), "b1", 0, y57Var);
            l4bVar.setRoundRadius(gl.M(9.0f));
            l4bVar.setScaleX(0.96f);
            l4bVar.setScaleY(0.96f);
        } else {
            y57Var = y57Var3;
            f = 1.0f;
            if (chatFull.chat_photo.sizes.size() <= 0) {
                y57Var2 = y57Var;
                h4bVar = h4bVar3;
                TLRPC.Chat M0 = ce7.s1(pdc.t0).M0(Long.valueOf(chatFull.id));
                rb0Var.p(M0);
                l4bVar.g(M0, rb0Var);
                l4bVar.setRoundRadius(gl.M(46.0f) >> 1);
                l4bVar.setScaleX(1.0f);
                l4bVar.setScaleY(1.0f);
                if (y57Var2.w4()) {
                    l4bVar.setScaleX(f);
                    l4bVar.setScaleY(f);
                    l4bVar.setRoundRadius(gl.M(46.0f) >> 1);
                }
                if (!y57Var2.I3()) {
                    charSequence = me4.p(y57Var2.y1(true).trim(), ", ", y57Var2.w1(true).trim());
                } else if (y57Var2.w4()) {
                    charSequence = sc6.M0(2131744384, null);
                } else {
                    charSequence = y57Var2.z;
                    if (charSequence == null) {
                        charSequence = y57Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                n4bVar.b.k(gl.K3(gl.K2(spannableStringBuilder), null));
                n4bVar.c.setText(String.format(sc6.J0(h4bVar.d(), "Views"), gl.p0(h4bVar.d(), 0)));
                h4bVar2 = h4bVar;
                Date date = new Date((h4bVar2.b != null ? 0L : r6.k.date) * 1000);
                n4bVar.e.setText(sc6.a0(null, null, 2131742406, sc6.D0().B0().format(date), sc6.D0().o0().format(date)));
                textView2.setText(gl.p0(h4bVar2.a(), 0));
                textView.setText(gl.p0(h4bVar2.c(), 0));
                textView2.setVisibility(h4bVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(h4bVar2.c() == 0 ? 8 : 0);
                n4bVar.invalidate();
                if (h4bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
                    n4bVar.setImageViewAction(null);
                    return;
                } else {
                    n4bVar.setImageViewAction(new sz8(this, h4bVar2, (byte) 22));
                    return;
                }
            }
            l4bVar.o(io5.i(chatFull.chat_photo.sizes.get(0), chatFull.chat_photo), "50_50", null, null, n4bVar.x);
            l4bVar.setRoundRadius(gl.M(46.0f) >> 1);
            l4bVar.setScaleX(0.96f);
            l4bVar.setScaleY(0.96f);
        }
        h4bVar = h4bVar3;
        y57Var2 = y57Var;
        if (y57Var2.w4()) {
        }
        if (!y57Var2.I3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        n4bVar.b.k(gl.K3(gl.K2(spannableStringBuilder2), null));
        n4bVar.c.setText(String.format(sc6.J0(h4bVar.d(), "Views"), gl.p0(h4bVar.d(), 0)));
        h4bVar2 = h4bVar;
        Date date2 = new Date((h4bVar2.b != null ? 0L : r6.k.date) * 1000);
        n4bVar.e.setText(sc6.a0(null, null, 2131742406, sc6.D0().B0().format(date2), sc6.D0().o0().format(date2)));
        textView2.setText(gl.p0(h4bVar2.a(), 0));
        textView.setText(gl.p0(h4bVar2.c(), 0));
        textView2.setVisibility(h4bVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(h4bVar2.c() == 0 ? 8 : 0);
        n4bVar.invalidate();
        if (h4bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        k4b k4bVar = this.e0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) k4bVar).currentAccount;
            View m3bVar = new m3b(k4bVar, context, i2, i, k4bVar.a0);
            m3bVar.setWillNotDraw(false);
            view = m3bVar;
        } else if (i == 9) {
            View n3bVar = new n3b(viewGroup.getContext(), k4bVar.a, k4bVar.getResourceProvider());
            n3bVar.setWillNotDraw(false);
            view = n3bVar;
        } else if (i == 11) {
            view = new yb6(viewGroup.getContext());
        } else if (i == 12) {
            view = new c34(viewGroup.getContext(), gl.M(15.0f));
        } else if (i == 13) {
            View o3bVar = new o3b(viewGroup.getContext(), null);
            o3bVar.setWillNotDraw(false);
            o3bVar.setPadding(o3bVar.getPaddingLeft(), gl.M(16.0f), o3bVar.getRight(), gl.M(16.0f));
            view = o3bVar;
        } else if (i == 14) {
            view = new e4b(viewGroup.getContext(), k4bVar.c0 ? 2 : 4);
        } else if (i == 15) {
            nk6 nk6Var = new nk6(viewGroup.getContext());
            nk6Var.a(pqb.v6, pqb.u6);
            view = nk6Var;
        } else {
            view = new efa(viewGroup.getContext(), 0, 0);
        }
        return uv6.h(view, view, -1, -2);
    }
}
