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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class abb extends fg9 {
    public int d;
    public int d0;
    public final /* synthetic */ vbb e0;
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

    public abb(vbb vbbVar) {
        this.e0 = vbbVar;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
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
        vbb vbbVar = this.e0;
        ArrayList arrayList = vbbVar.z0;
        ArrayList arrayList2 = vbbVar.Q;
        ArrayList arrayList3 = vbbVar.R;
        ArrayList arrayList4 = vbbVar.P;
        if (vbbVar.c0) {
            if (vbbVar.H != null) {
                int i = this.d0;
                this.c = i;
                this.d0 = i + 2;
                this.d = i + 1;
            }
            hbb hbbVar = vbbVar.d;
            if (hbbVar != null && !hbbVar.l) {
                int i2 = this.d0;
                if (i2 > 0) {
                    this.d0 = i2 + 1;
                    rtVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.d0;
                this.d0 = i3 + 1;
                this.e = i3;
            }
            hbb hbbVar2 = vbbVar.I;
            if (hbbVar2 != null && !hbbVar2.l) {
                int i4 = this.d0;
                if (i4 > 0) {
                    this.d0 = i4 + 1;
                    rtVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.L = i5;
            }
            hbb hbbVar3 = vbbVar.J;
            if (hbbVar3 != null && !hbbVar3.l && !hbbVar3.a) {
                int i6 = this.d0;
                if (i6 > 0) {
                    this.d0 = i6 + 1;
                    rtVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.d0;
                this.d0 = i7 + 1;
                this.M = i7;
            }
            hbb hbbVar4 = vbbVar.K;
            if (hbbVar4 != null && !hbbVar4.l && !hbbVar4.a) {
                int i8 = this.d0;
                if (i8 > 0) {
                    this.d0 = i8 + 1;
                    rtVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.d0;
                this.d0 = i9 + 1;
                this.N = i9;
            }
            hbb hbbVar5 = vbbVar.L;
            if (hbbVar5 != null && !hbbVar5.l && !hbbVar5.a) {
                int i10 = this.d0;
                if (i10 > 0) {
                    this.d0 = i10 + 1;
                    rtVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.d0;
                this.d0 = i11 + 1;
                this.O = i11;
            }
            hbb hbbVar6 = vbbVar.M;
            if (hbbVar6 != null && !hbbVar6.l && !hbbVar6.a) {
                int i12 = this.d0;
                if (i12 > 0) {
                    this.d0 = i12 + 1;
                    rtVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.d0;
                this.d0 = i13 + 1;
                this.P = i13;
            }
            hbb hbbVar7 = vbbVar.e;
            if (hbbVar7 != null && !hbbVar7.l && !hbbVar7.a) {
                int i14 = this.d0;
                if (i14 > 0) {
                    this.d0 = i14 + 1;
                    rtVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.d0;
                this.d0 = i15 + 1;
                this.n = i15;
            }
            hbb hbbVar8 = vbbVar.N;
            if (hbbVar8 != null && !hbbVar8.l && !hbbVar8.a) {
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
                int size3 = vbbVar.O.size();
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
        if (vbbVar.f != null) {
            int i30 = this.d0;
            this.c = i30;
            this.d0 = i30 + 2;
            this.d = i30 + 1;
        }
        hbb hbbVar9 = vbbVar.d;
        if (hbbVar9 != null && !hbbVar9.l) {
            int i31 = this.d0;
            if (i31 > 0) {
                this.d0 = i31 + 1;
                rtVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.d0;
            this.d0 = i32 + 1;
            this.e = i32;
        }
        hbb hbbVar10 = vbbVar.h;
        if (hbbVar10 != null && !hbbVar10.l) {
            int i33 = this.d0;
            if (i33 > 0) {
                this.d0 = i33 + 1;
                rtVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.d0;
            this.d0 = i34 + 1;
            this.h = i34;
        }
        hbb hbbVar11 = vbbVar.y;
        if (hbbVar11 != null && !hbbVar11.l) {
            int i35 = this.d0;
            if (i35 > 0) {
                this.d0 = i35 + 1;
                rtVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.d0;
            this.d0 = i36 + 1;
            this.E = i36;
        }
        hbb hbbVar12 = vbbVar.e;
        if (hbbVar12 != null && !hbbVar12.l) {
            int i37 = this.d0;
            if (i37 > 0) {
                this.d0 = i37 + 1;
                rtVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.d0;
            this.d0 = i38 + 1;
            this.n = i38;
        }
        hbb hbbVar13 = vbbVar.s;
        if (hbbVar13 != null && !hbbVar13.l) {
            int i39 = this.d0;
            if (i39 > 0) {
                this.d0 = i39 + 1;
                rtVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.d0;
            this.d0 = i40 + 1;
            this.w = i40;
        }
        hbb hbbVar14 = vbbVar.w;
        if (hbbVar14 != null && !hbbVar14.l) {
            int i41 = this.d0;
            if (i41 > 0) {
                this.d0 = i41 + 1;
                rtVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.d0;
            this.d0 = i42 + 1;
            this.x = i42;
        }
        hbb hbbVar15 = vbbVar.x;
        if (hbbVar15 != null && !hbbVar15.l) {
            int i43 = this.d0;
            if (i43 > 0) {
                this.d0 = i43 + 1;
                rtVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.d0;
            this.d0 = i44 + 1;
            this.y = i44;
        }
        hbb hbbVar16 = vbbVar.n;
        if (hbbVar16 != null && !hbbVar16.l) {
            int i45 = this.d0;
            if (i45 > 0) {
                this.d0 = i45 + 1;
                rtVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.d0;
            this.d0 = i46 + 1;
            this.r = i46;
        }
        hbb hbbVar17 = vbbVar.r;
        if (hbbVar17 != null && !hbbVar17.k && !hbbVar17.a) {
            int i47 = this.d0;
            if (i47 > 0) {
                this.d0 = i47 + 1;
                rtVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.d0;
            this.d0 = i48 + 1;
            this.s = i48;
        }
        hbb hbbVar18 = vbbVar.E;
        if (hbbVar18 != null && !hbbVar18.l && !hbbVar18.a) {
            int i49 = this.d0;
            if (i49 > 0) {
                this.d0 = i49 + 1;
                rtVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.d0;
            this.d0 = i50 + 1;
            this.F = i50;
        }
        hbb hbbVar19 = vbbVar.F;
        if (hbbVar19 != null && !hbbVar19.l && !hbbVar19.a) {
            int i51 = this.d0;
            if (i51 > 0) {
                this.d0 = i51 + 1;
                rtVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.d0;
            this.d0 = i52 + 1;
            this.G = i52;
        }
        hbb hbbVar20 = vbbVar.G;
        if (hbbVar20 != null && !hbbVar20.l && !hbbVar20.a) {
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
            int size7 = vbbVar.w0.size();
            int size8 = vbbVar.v0.size();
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

    @Override // lg9
    public final int b() {
        return this.d0;
    }

    @Override // lg9
    public final long c(int i) {
        if (i >= this.J && i < this.K) {
            return ((sbb) this.e0.z0.get(i - r0)).b();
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

    @Override // lg9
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
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        db7 db7Var;
        float f;
        db7 db7Var2;
        sbb sbbVar;
        CharSequence charSequence;
        sbb sbbVar2;
        View view = hh9Var.a;
        vbb vbbVar = this.e0;
        ArrayList arrayList = vbbVar.z0;
        ArrayList arrayList2 = vbbVar.P;
        boolean z = vbbVar.c0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((gbb) view).e(this.e == i ? vbbVar.d : this.h == i ? vbbVar.h : this.r == i ? vbbVar.n : this.w == i ? vbbVar.s : this.x == i ? vbbVar.w : this.s == i ? vbbVar.r : this.n == i ? vbbVar.e : this.E == i ? vbbVar.y : this.F == i ? vbbVar.E : this.G == i ? vbbVar.F : this.H == i ? vbbVar.G : this.L == i ? vbbVar.I : this.M == i ? vbbVar.J : this.N == i ? vbbVar.K : this.O == i ? vbbVar.L : this.P == i ? vbbVar.M : this.Q == i ? vbbVar.N : vbbVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                cm1 cm1Var = (cm1) view;
                cm1Var.c(true);
                cm1Var.b(vbbVar.g0, vbbVar.f0);
                cm1Var.setPadding(0, bm.M(16.0f), 0, bm.M(16.0f));
                if (i == this.c) {
                    cm1Var.setTitle(ki6.M0(2131744455, "StatisticOverview"));
                    return;
                }
                if (i == this.U) {
                    cm1Var.setTitle(ki6.M0(2131743592, "TopAdmins"));
                    return;
                }
                if (i == this.X) {
                    cm1Var.setTitle(ki6.M0(2131743589, "TopInviters"));
                    return;
                } else {
                    if (i == this.R) {
                        cm1Var.setTitle(ki6.M0(2131743588, "TopMembers"));
                        return;
                    }
                    cm1Var.c(false);
                    cm1Var.setPadding(bm.M(2.0f), bm.M(15.0f), bm.M(2.0f), bm.M(6.0f));
                    cm1Var.setTitle(ki6.M0(2131746007, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((eq6) view).b(R.drawable.arrow_more, 5, ki6.G(vbbVar.O.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            pbb pbbVar = (pbb) view;
            if (z) {
                pbbVar.setData(vbbVar.H);
                return;
            }
            qbb qbbVar = vbbVar.f;
            TextView[] textViewArr = pbbVar.a;
            TextView[] textViewArr2 = pbbVar.c;
            TextView[] textViewArr3 = pbbVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(qbbVar.b);
                        textViewArr3[i2].setText(qbbVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(qbbVar.d ? gyb.r6 : gyb.j7));
                        textViewArr2[i2].setText(qbbVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(qbbVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(qbbVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(qbbVar.f);
                        textViewArr3[i2].setText(qbbVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(qbbVar.h ? gyb.r6 : gyb.j7));
                        textViewArr2[i2].setText(qbbVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(qbbVar.z);
                        textViewArr3[i2].setText(qbbVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(qbbVar.B ? gyb.r6 : gyb.j7));
                        textViewArr2[i2].setText(qbbVar.y);
                        if (!qbbVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(qbbVar.j);
                        textViewArr3[i2].setText(qbbVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(qbbVar.l ? gyb.r6 : gyb.j7));
                        textViewArr2[i2].setText(qbbVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(qbbVar.E);
                        textViewArr3[i2].setText(qbbVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(qbbVar.G ? gyb.r6 : gyb.j7));
                        textViewArr2[i2].setText(qbbVar.D);
                        if (!qbbVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(qbbVar.p);
                        textViewArr3[i2].setText(qbbVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(qbbVar.r ? gyb.r6 : gyb.j7));
                        textViewArr2[i2].setText(qbbVar.o);
                        if (!qbbVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(qbbVar.u);
                        textViewArr3[i2].setText(qbbVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(qbbVar.w ? gyb.r6 : gyb.j7));
                        textViewArr2[i2].setText(qbbVar.t);
                        if (!qbbVar.x) {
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
            for (int i4 = 0; i4 < pbbVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) pbbVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            pbbVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.V;
            if (i >= i5 && i <= this.W) {
                ((ybb) view).setData((obb) vbbVar.R.get(i - i5));
                return;
            }
            int i6 = this.S;
            if (i >= i6 && i <= this.T) {
                ((ybb) view).setData((obb) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.Y;
            if (i < i7 || i > this.Z) {
                return;
            }
            ((ybb) view).setData((obb) vbbVar.Q.get(i - i7));
            return;
        }
        int i8 = i - this.J;
        sbb sbbVar3 = (sbb) arrayList.get(i8);
        ybb ybbVar = (ybb) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = ybbVar.f;
        TextView textView2 = ybbVar.d;
        ad0 ad0Var = ybbVar.n;
        TLRPC.ChatFull chatFull = ybbVar.x;
        wbb wbbVar = ybbVar.a;
        ybbVar.w = sbbVar3;
        ybbVar.y = !z2;
        db7 db7Var3 = sbbVar3.b;
        ArrayList arrayList3 = db7Var3.p0;
        if (arrayList3 != null) {
            db7Var = db7Var3;
            f = 1.0f;
            wbbVar.j(vt5.f(xf4.x(arrayList3, bm.a1(false), false, null, false), db7Var3.n0), "50_50", vt5.f(xf4.x(db7Var3.p0, 50, false, null, false), db7Var3.n0), "b1", 0, db7Var);
            wbbVar.setRoundRadius(bm.M(9.0f));
            wbbVar.setScaleX(0.96f);
            wbbVar.setScaleY(0.96f);
        } else {
            db7Var = db7Var3;
            f = 1.0f;
            if (chatFull.chat_photo.sizes.size() <= 0) {
                db7Var2 = db7Var;
                sbbVar = sbbVar3;
                TLRPC.Chat M0 = oj7.s1(ilc.t0).M0(Long.valueOf(chatFull.id));
                ad0Var.p(M0);
                wbbVar.g(M0, ad0Var);
                wbbVar.setRoundRadius(bm.M(46.0f) >> 1);
                wbbVar.setScaleX(1.0f);
                wbbVar.setScaleY(1.0f);
                if (db7Var2.y4()) {
                    wbbVar.setScaleX(f);
                    wbbVar.setScaleY(f);
                    wbbVar.setRoundRadius(bm.M(46.0f) >> 1);
                }
                if (!db7Var2.K3()) {
                    charSequence = jo4.p(db7Var2.z1(true).trim(), ", ", db7Var2.x1(true).trim());
                } else if (db7Var2.y4()) {
                    charSequence = ki6.M0(2131744295, null);
                } else {
                    charSequence = db7Var2.z;
                    if (charSequence == null) {
                        charSequence = db7Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                ybbVar.b.k(bm.M3(bm.M2(spannableStringBuilder), null));
                ybbVar.c.setText(String.format(ki6.J0(sbbVar.d(), "Views"), bm.p0(sbbVar.d(), 0)));
                sbbVar2 = sbbVar;
                Date date = new Date((sbbVar2.b != null ? 0L : r6.k.date) * 1000);
                ybbVar.e.setText(ki6.a0(null, null, 2131742240, ki6.D0().B0().format(date), ki6.D0().o0().format(date)));
                textView2.setText(bm.p0(sbbVar2.a(), 0));
                textView.setText(bm.p0(sbbVar2.c(), 0));
                textView2.setVisibility(sbbVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(sbbVar2.c() == 0 ? 8 : 0);
                ybbVar.invalidate();
                if (sbbVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
                    ybbVar.setImageViewAction(null);
                    return;
                } else {
                    ybbVar.setImageViewAction(new ny8(this, sbbVar2, (byte) 24));
                    return;
                }
            }
            wbbVar.o(vt5.i(chatFull.chat_photo.sizes.get(0), chatFull.chat_photo), "50_50", null, null, ybbVar.x);
            wbbVar.setRoundRadius(bm.M(46.0f) >> 1);
            wbbVar.setScaleX(0.96f);
            wbbVar.setScaleY(0.96f);
        }
        sbbVar = sbbVar3;
        db7Var2 = db7Var;
        if (db7Var2.y4()) {
        }
        if (!db7Var2.K3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        ybbVar.b.k(bm.M3(bm.M2(spannableStringBuilder2), null));
        ybbVar.c.setText(String.format(ki6.J0(sbbVar.d(), "Views"), bm.p0(sbbVar.d(), 0)));
        sbbVar2 = sbbVar;
        Date date2 = new Date((sbbVar2.b != null ? 0L : r6.k.date) * 1000);
        ybbVar.e.setText(ki6.a0(null, null, 2131742240, ki6.D0().B0().format(date2), ki6.D0().o0().format(date2)));
        textView2.setText(bm.p0(sbbVar2.a(), 0));
        textView.setText(bm.p0(sbbVar2.c(), 0));
        textView2.setVisibility(sbbVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(sbbVar2.c() == 0 ? 8 : 0);
        ybbVar.invalidate();
        if (sbbVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View cmaVar;
        int i2;
        vbb vbbVar = this.e0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) vbbVar).currentAccount;
            cmaVar = new xab(vbbVar, context, i2, i, vbbVar.a0);
            cmaVar.setWillNotDraw(false);
        } else if (i == 9) {
            cmaVar = new yab(viewGroup.getContext(), vbbVar.a, vbbVar.getResourceProvider());
            cmaVar.setWillNotDraw(false);
        } else if (i == 11) {
            cmaVar = new ph6(viewGroup.getContext());
        } else if (i == 12) {
            cmaVar = new u54(viewGroup.getContext(), bm.M(15.0f));
        } else if (i == 13) {
            zab zabVar = new zab(viewGroup.getContext(), null);
            zabVar.setWillNotDraw(false);
            zabVar.setPadding(zabVar.getPaddingLeft(), bm.M(16.0f), zabVar.getRight(), bm.M(16.0f));
            cmaVar = zabVar;
        } else if (i == 14) {
            cmaVar = new pbb(viewGroup.getContext(), vbbVar.c0 ? 2 : 4);
        } else if (i == 15) {
            eq6 eq6Var = new eq6(viewGroup.getContext(), null);
            eq6Var.a(gyb.p6, gyb.o6);
            cmaVar = eq6Var;
        } else {
            cmaVar = new cma(viewGroup.getContext(), 0, 0);
        }
        return g37.h(cmaVar, cmaVar, -1, -2);
    }
}
