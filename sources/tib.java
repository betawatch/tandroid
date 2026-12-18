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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tib extends an9 {
    public int d;
    public int g0;
    public final /* synthetic */ njb h0;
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
    public final tt e0 = new tt(0);
    public final tt f0 = new tt(0);

    public tib(njb njbVar) {
        this.h0 = njbVar;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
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
        tt ttVar = this.f0;
        ttVar.clear();
        tt ttVar2 = this.e0;
        ttVar2.clear();
        njb njbVar = this.h0;
        ArrayList arrayList = njbVar.C0;
        ArrayList arrayList2 = njbVar.T;
        ArrayList arrayList3 = njbVar.U;
        ArrayList arrayList4 = njbVar.S;
        if (njbVar.f0) {
            if (njbVar.K != null) {
                int i = this.g0;
                this.c = i;
                this.g0 = i + 2;
                this.d = i + 1;
            }
            ajb ajbVar = njbVar.d;
            if (ajbVar != null && !ajbVar.l) {
                int i2 = this.g0;
                if (i2 > 0) {
                    this.g0 = i2 + 1;
                    ttVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.g0;
                this.g0 = i3 + 1;
                this.e = i3;
            }
            ajb ajbVar2 = njbVar.L;
            if (ajbVar2 != null && !ajbVar2.l) {
                int i4 = this.g0;
                if (i4 > 0) {
                    this.g0 = i4 + 1;
                    ttVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.g0;
                this.g0 = i5 + 1;
                this.O = i5;
            }
            ajb ajbVar3 = njbVar.M;
            if (ajbVar3 != null && !ajbVar3.l && !ajbVar3.a) {
                int i6 = this.g0;
                if (i6 > 0) {
                    this.g0 = i6 + 1;
                    ttVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.g0;
                this.g0 = i7 + 1;
                this.P = i7;
            }
            ajb ajbVar4 = njbVar.N;
            if (ajbVar4 != null && !ajbVar4.l && !ajbVar4.a) {
                int i8 = this.g0;
                if (i8 > 0) {
                    this.g0 = i8 + 1;
                    ttVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.g0;
                this.g0 = i9 + 1;
                this.Q = i9;
            }
            ajb ajbVar5 = njbVar.O;
            if (ajbVar5 != null && !ajbVar5.l && !ajbVar5.a) {
                int i10 = this.g0;
                if (i10 > 0) {
                    this.g0 = i10 + 1;
                    ttVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.g0;
                this.g0 = i11 + 1;
                this.R = i11;
            }
            ajb ajbVar6 = njbVar.P;
            if (ajbVar6 != null && !ajbVar6.l && !ajbVar6.a) {
                int i12 = this.g0;
                if (i12 > 0) {
                    this.g0 = i12 + 1;
                    ttVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.g0;
                this.g0 = i13 + 1;
                this.S = i13;
            }
            ajb ajbVar7 = njbVar.e;
            if (ajbVar7 != null && !ajbVar7.l && !ajbVar7.a) {
                int i14 = this.g0;
                if (i14 > 0) {
                    this.g0 = i14 + 1;
                    ttVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.g0;
                this.g0 = i15 + 1;
                this.n = i15;
            }
            ajb ajbVar8 = njbVar.Q;
            if (ajbVar8 != null && !ajbVar8.l && !ajbVar8.a) {
                int i16 = this.g0;
                if (i16 > 0) {
                    this.g0 = i16 + 1;
                    ttVar2.add(Integer.valueOf(i16));
                }
                int i17 = this.g0;
                this.g0 = i17 + 1;
                this.T = i17;
            }
            if (arrayList4.size() > 0) {
                int i18 = this.g0;
                if (i18 > 0) {
                    this.g0 = i18 + 1;
                    ttVar2.add(Integer.valueOf(i18));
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
                int size3 = njbVar.R.size();
                int i21 = this.g0;
                if (size2 != size3) {
                    this.g0 = i21 + 1;
                    this.d0 = i21;
                } else {
                    this.g0 = i21 + 1;
                    ttVar.add(Integer.valueOf(i21));
                }
            }
            if (arrayList3.size() > 0) {
                int i22 = this.g0;
                if (i22 > 0) {
                    this.g0 = i22 + 1;
                    ttVar2.add(Integer.valueOf(i22));
                }
                int i23 = this.g0;
                int i24 = i23 + 1;
                this.X = i23;
                this.g0 = i23 + 2;
                this.Y = i24;
                int size4 = arrayList3.size() + i24;
                this.Z = size4 - 1;
                this.g0 = size4 + 1;
                ttVar.add(Integer.valueOf(size4));
            }
            if (arrayList2.size() > 0) {
                int i25 = this.g0;
                if (i25 > 0) {
                    this.g0 = i25 + 1;
                    ttVar2.add(Integer.valueOf(i25));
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
                ttVar.add(Integer.valueOf(i28));
                int i29 = this.g0;
                this.g0 = i29 + 1;
                ttVar2.add(Integer.valueOf(i29));
                return;
            }
            return;
        }
        if (njbVar.f != null) {
            int i30 = this.g0;
            this.c = i30;
            this.g0 = i30 + 2;
            this.d = i30 + 1;
        }
        ajb ajbVar9 = njbVar.d;
        if (ajbVar9 != null && !ajbVar9.l) {
            int i31 = this.g0;
            if (i31 > 0) {
                this.g0 = i31 + 1;
                ttVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.g0;
            this.g0 = i32 + 1;
            this.e = i32;
        }
        ajb ajbVar10 = njbVar.h;
        if (ajbVar10 != null && !ajbVar10.l) {
            int i33 = this.g0;
            if (i33 > 0) {
                this.g0 = i33 + 1;
                ttVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.g0;
            this.g0 = i34 + 1;
            this.h = i34;
        }
        ajb ajbVar11 = njbVar.y;
        if (ajbVar11 != null && !ajbVar11.l) {
            int i35 = this.g0;
            if (i35 > 0) {
                this.g0 = i35 + 1;
                ttVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.g0;
            this.g0 = i36 + 1;
            this.H = i36;
        }
        ajb ajbVar12 = njbVar.e;
        if (ajbVar12 != null && !ajbVar12.l) {
            int i37 = this.g0;
            if (i37 > 0) {
                this.g0 = i37 + 1;
                ttVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.g0;
            this.g0 = i38 + 1;
            this.n = i38;
        }
        ajb ajbVar13 = njbVar.s;
        if (ajbVar13 != null && !ajbVar13.l) {
            int i39 = this.g0;
            if (i39 > 0) {
                this.g0 = i39 + 1;
                ttVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.g0;
            this.g0 = i40 + 1;
            this.w = i40;
        }
        ajb ajbVar14 = njbVar.w;
        if (ajbVar14 != null && !ajbVar14.l) {
            int i41 = this.g0;
            if (i41 > 0) {
                this.g0 = i41 + 1;
                ttVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.g0;
            this.g0 = i42 + 1;
            this.x = i42;
        }
        ajb ajbVar15 = njbVar.x;
        if (ajbVar15 != null && !ajbVar15.l) {
            int i43 = this.g0;
            if (i43 > 0) {
                this.g0 = i43 + 1;
                ttVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.g0;
            this.g0 = i44 + 1;
            this.y = i44;
        }
        ajb ajbVar16 = njbVar.n;
        if (ajbVar16 != null && !ajbVar16.l) {
            int i45 = this.g0;
            if (i45 > 0) {
                this.g0 = i45 + 1;
                ttVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.g0;
            this.g0 = i46 + 1;
            this.r = i46;
        }
        ajb ajbVar17 = njbVar.r;
        if (ajbVar17 != null && !ajbVar17.k && !ajbVar17.a) {
            int i47 = this.g0;
            if (i47 > 0) {
                this.g0 = i47 + 1;
                ttVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.g0;
            this.g0 = i48 + 1;
            this.s = i48;
        }
        ajb ajbVar18 = njbVar.H;
        if (ajbVar18 != null && !ajbVar18.l && !ajbVar18.a) {
            int i49 = this.g0;
            if (i49 > 0) {
                this.g0 = i49 + 1;
                ttVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.g0;
            this.g0 = i50 + 1;
            this.I = i50;
        }
        ajb ajbVar19 = njbVar.I;
        if (ajbVar19 != null && !ajbVar19.l && !ajbVar19.a) {
            int i51 = this.g0;
            if (i51 > 0) {
                this.g0 = i51 + 1;
                ttVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.g0;
            this.g0 = i52 + 1;
            this.J = i52;
        }
        ajb ajbVar20 = njbVar.J;
        if (ajbVar20 != null && !ajbVar20.l && !ajbVar20.a) {
            int i53 = this.g0;
            if (i53 > 0) {
                this.g0 = i53 + 1;
                ttVar2.add(Integer.valueOf(i53));
            }
            int i54 = this.g0;
            this.g0 = i54 + 1;
            this.K = i54;
        }
        int i55 = this.g0;
        this.g0 = i55 + 1;
        ttVar2.add(Integer.valueOf(i55));
        if (arrayList.size() > 0) {
            int i56 = this.g0;
            int i57 = i56 + 1;
            this.L = i56;
            this.g0 = i56 + 2;
            this.M = i57;
            int size6 = arrayList.size() + i57;
            this.N = size6 - 1;
            this.g0 = size6;
            int size7 = njbVar.z0.size();
            int size8 = njbVar.y0.size();
            int i58 = this.g0;
            if (size7 != size8) {
                this.g0 = i58 + 1;
                this.f = i58;
            } else {
                this.g0 = i58 + 1;
                ttVar.add(Integer.valueOf(i58));
            }
            int i59 = this.g0;
            this.g0 = i59 + 1;
            ttVar2.add(Integer.valueOf(i59));
        }
    }

    @Override // gn9
    public final int b() {
        return this.g0;
    }

    @Override // gn9
    public final long c(int i) {
        if (i >= this.M && i < this.N) {
            return ((ljb) this.h0.C0.get(i - r0)).b();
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

    @Override // gn9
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
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        ug7 ug7Var;
        float f;
        ug7 ug7Var2;
        ljb ljbVar;
        CharSequence charSequence;
        ljb ljbVar2;
        View view = co9Var.a;
        njb njbVar = this.h0;
        ArrayList arrayList = njbVar.C0;
        ArrayList arrayList2 = njbVar.S;
        boolean z = njbVar.f0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((zib) view).e(this.e == i ? njbVar.d : this.h == i ? njbVar.h : this.r == i ? njbVar.n : this.w == i ? njbVar.s : this.x == i ? njbVar.w : this.s == i ? njbVar.r : this.n == i ? njbVar.e : this.H == i ? njbVar.y : this.I == i ? njbVar.H : this.J == i ? njbVar.I : this.K == i ? njbVar.J : this.O == i ? njbVar.L : this.P == i ? njbVar.M : this.Q == i ? njbVar.N : this.R == i ? njbVar.O : this.S == i ? njbVar.P : this.T == i ? njbVar.Q : njbVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                ym1 ym1Var = (ym1) view;
                ym1Var.c(true);
                ym1Var.b(njbVar.j0, njbVar.i0);
                ym1Var.setPadding(0, cm.M(16.0f), 0, cm.M(16.0f));
                if (i == this.c) {
                    ym1Var.setTitle(on6.M0(2131744419, "StatisticOverview"));
                    return;
                }
                if (i == this.X) {
                    ym1Var.setTitle(on6.M0(2131743556, "TopAdmins"));
                    return;
                }
                if (i == this.a0) {
                    ym1Var.setTitle(on6.M0(2131743553, "TopInviters"));
                    return;
                } else {
                    if (i == this.U) {
                        ym1Var.setTitle(on6.M0(2131743552, "TopMembers"));
                        return;
                    }
                    ym1Var.c(false);
                    ym1Var.setPadding(cm.M(2.0f), cm.M(15.0f), cm.M(2.0f), cm.M(6.0f));
                    ym1Var.setTitle(on6.M0(2131745971, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((lv6) view).b(R.drawable.arrow_more, 5, on6.G(njbVar.R.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            ijb ijbVar = (ijb) view;
            if (z) {
                ijbVar.setData(njbVar.K);
                return;
            }
            jjb jjbVar = njbVar.f;
            TextView[] textViewArr = ijbVar.a;
            TextView[] textViewArr2 = ijbVar.c;
            TextView[] textViewArr3 = ijbVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(jjbVar.b);
                        textViewArr3[i2].setText(jjbVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(jjbVar.d ? j6c.r6 : j6c.j7));
                        textViewArr2[i2].setText(jjbVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(jjbVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(jjbVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(jjbVar.f);
                        textViewArr3[i2].setText(jjbVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(jjbVar.h ? j6c.r6 : j6c.j7));
                        textViewArr2[i2].setText(jjbVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(jjbVar.z);
                        textViewArr3[i2].setText(jjbVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(jjbVar.B ? j6c.r6 : j6c.j7));
                        textViewArr2[i2].setText(jjbVar.y);
                        if (!jjbVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(jjbVar.j);
                        textViewArr3[i2].setText(jjbVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(jjbVar.l ? j6c.r6 : j6c.j7));
                        textViewArr2[i2].setText(jjbVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(jjbVar.E);
                        textViewArr3[i2].setText(jjbVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(jjbVar.G ? j6c.r6 : j6c.j7));
                        textViewArr2[i2].setText(jjbVar.D);
                        if (!jjbVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(jjbVar.p);
                        textViewArr3[i2].setText(jjbVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(jjbVar.r ? j6c.r6 : j6c.j7));
                        textViewArr2[i2].setText(jjbVar.o);
                        if (!jjbVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(jjbVar.u);
                        textViewArr3[i2].setText(jjbVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(jjbVar.w ? j6c.r6 : j6c.j7));
                        textViewArr2[i2].setText(jjbVar.t);
                        if (!jjbVar.x) {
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
            for (int i4 = 0; i4 < ijbVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) ijbVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            ijbVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.Y;
            if (i >= i5 && i <= this.Z) {
                ((qjb) view).setData((hjb) njbVar.U.get(i - i5));
                return;
            }
            int i6 = this.V;
            if (i >= i6 && i <= this.W) {
                ((qjb) view).setData((hjb) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.b0;
            if (i < i7 || i > this.c0) {
                return;
            }
            ((qjb) view).setData((hjb) njbVar.T.get(i - i7));
            return;
        }
        int i8 = i - this.M;
        ljb ljbVar3 = (ljb) arrayList.get(i8);
        qjb qjbVar = (qjb) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = qjbVar.f;
        TextView textView2 = qjbVar.d;
        ld0 ld0Var = qjbVar.n;
        TLRPC.ChatFull chatFull = qjbVar.x;
        ojb ojbVar = qjbVar.a;
        qjbVar.w = ljbVar3;
        qjbVar.y = !z2;
        ug7 ug7Var3 = ljbVar3.b;
        ArrayList arrayList3 = ug7Var3.p0;
        if (arrayList3 != null) {
            ug7Var = ug7Var3;
            f = 1.0f;
            ojbVar.j(qy5.f(kj4.x(arrayList3, cm.a1(false), false, null, false), ug7Var3.n0), "50_50", qy5.f(kj4.x(ug7Var3.p0, 50, false, null, false), ug7Var3.n0), "b1", 0, ug7Var);
            ojbVar.setRoundRadius(cm.M(9.0f));
            ojbVar.setScaleX(0.96f);
            ojbVar.setScaleY(0.96f);
        } else {
            ug7Var = ug7Var3;
            f = 1.0f;
            if (chatFull.chat_photo.sizes.size() <= 0) {
                ug7Var2 = ug7Var;
                ljbVar = ljbVar3;
                TLRPC.Chat M0 = ep7.s1(ztc.w0).M0(Long.valueOf(chatFull.id));
                ld0Var.p(M0);
                ojbVar.g(M0, ld0Var);
                ojbVar.setRoundRadius(cm.M(46.0f) >> 1);
                ojbVar.setScaleX(1.0f);
                ojbVar.setScaleY(1.0f);
                if (ug7Var2.B4()) {
                    ojbVar.setScaleX(f);
                    ojbVar.setScaleY(f);
                    ojbVar.setRoundRadius(cm.M(46.0f) >> 1);
                }
                if (!ug7Var2.N3()) {
                    charSequence = nk4.r(ug7Var2.z1(true).trim(), ", ", ug7Var2.x1(true).trim());
                } else if (ug7Var2.B4()) {
                    charSequence = on6.M0(2131744259, null);
                } else {
                    charSequence = ug7Var2.z;
                    if (charSequence == null) {
                        charSequence = ug7Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                qjbVar.b.k(cm.M3(cm.M2(spannableStringBuilder), null));
                qjbVar.c.setText(String.format(on6.J0(ljbVar.d(), "Views"), cm.p0(ljbVar.d(), 0)));
                ljbVar2 = ljbVar;
                Date date = new Date((ljbVar2.b != null ? 0L : r6.k.date) * 1000);
                qjbVar.e.setText(on6.a0(null, null, 2131742202, on6.D0().B0().format(date), on6.D0().o0().format(date)));
                textView2.setText(cm.p0(ljbVar2.a(), 0));
                textView.setText(cm.p0(ljbVar2.c(), 0));
                textView2.setVisibility(ljbVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(ljbVar2.c() == 0 ? 8 : 0);
                qjbVar.invalidate();
                if (ljbVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
                    qjbVar.setImageViewAction(null);
                    return;
                } else {
                    qjbVar.setImageViewAction(new g59(this, ljbVar2, (byte) 24));
                    return;
                }
            }
            ojbVar.o(qy5.i(chatFull.chat_photo.sizes.get(0), chatFull.chat_photo), "50_50", null, null, qjbVar.x);
            ojbVar.setRoundRadius(cm.M(46.0f) >> 1);
            ojbVar.setScaleX(0.96f);
            ojbVar.setScaleY(0.96f);
        }
        ljbVar = ljbVar3;
        ug7Var2 = ug7Var;
        if (ug7Var2.B4()) {
        }
        if (!ug7Var2.N3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        qjbVar.b.k(cm.M3(cm.M2(spannableStringBuilder2), null));
        qjbVar.c.setText(String.format(on6.J0(ljbVar.d(), "Views"), cm.p0(ljbVar.d(), 0)));
        ljbVar2 = ljbVar;
        Date date2 = new Date((ljbVar2.b != null ? 0L : r6.k.date) * 1000);
        qjbVar.e.setText(on6.a0(null, null, 2131742202, on6.D0().B0().format(date2), on6.D0().o0().format(date2)));
        textView2.setText(cm.p0(ljbVar2.a(), 0));
        textView.setText(cm.p0(ljbVar2.c(), 0));
        textView2.setVisibility(ljbVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(ljbVar2.c() == 0 ? 8 : 0);
        qjbVar.invalidate();
        if (ljbVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View auaVar;
        int i2;
        njb njbVar = this.h0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) njbVar).currentAccount;
            auaVar = new qib(njbVar, context, i2, i, njbVar.d0);
            auaVar.setWillNotDraw(false);
        } else if (i == 9) {
            auaVar = new rib(viewGroup.getContext(), njbVar.a, njbVar.getResourceProvider());
            auaVar.setWillNotDraw(false);
        } else if (i == 11) {
            auaVar = new tm6(viewGroup.getContext());
        } else if (i == 12) {
            auaVar = new n84(viewGroup.getContext(), cm.M(15.0f));
        } else if (i == 13) {
            sib sibVar = new sib(viewGroup.getContext(), null);
            sibVar.setWillNotDraw(false);
            sibVar.setPadding(sibVar.getPaddingLeft(), cm.M(16.0f), sibVar.getRight(), cm.M(16.0f));
            auaVar = sibVar;
        } else if (i == 14) {
            auaVar = new ijb(viewGroup.getContext(), njbVar.f0 ? 2 : 4);
        } else if (i == 15) {
            lv6 lv6Var = new lv6(viewGroup.getContext(), null);
            lv6Var.a(j6c.p6, j6c.o6);
            auaVar = lv6Var;
        } else {
            auaVar = new aua(viewGroup.getContext(), 0, 0);
        }
        return ny6.g(auaVar, auaVar, -1, -2);
    }
}
