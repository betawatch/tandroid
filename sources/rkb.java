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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rkb extends to9 {
    public int d;
    public int g0;
    public final /* synthetic */ llb h0;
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

    public rkb(llb llbVar) {
        this.h0 = llbVar;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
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
        llb llbVar = this.h0;
        ArrayList arrayList = llbVar.C0;
        ArrayList arrayList2 = llbVar.T;
        ArrayList arrayList3 = llbVar.U;
        ArrayList arrayList4 = llbVar.S;
        if (llbVar.f0) {
            if (llbVar.K != null) {
                int i = this.g0;
                this.c = i;
                this.g0 = i + 2;
                this.d = i + 1;
            }
            ykb ykbVar = llbVar.d;
            if (ykbVar != null && !ykbVar.l) {
                int i2 = this.g0;
                if (i2 > 0) {
                    this.g0 = i2 + 1;
                    tuVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.g0;
                this.g0 = i3 + 1;
                this.e = i3;
            }
            ykb ykbVar2 = llbVar.L;
            if (ykbVar2 != null && !ykbVar2.l) {
                int i4 = this.g0;
                if (i4 > 0) {
                    this.g0 = i4 + 1;
                    tuVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.g0;
                this.g0 = i5 + 1;
                this.O = i5;
            }
            ykb ykbVar3 = llbVar.M;
            if (ykbVar3 != null && !ykbVar3.l && !ykbVar3.a) {
                int i6 = this.g0;
                if (i6 > 0) {
                    this.g0 = i6 + 1;
                    tuVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.g0;
                this.g0 = i7 + 1;
                this.P = i7;
            }
            ykb ykbVar4 = llbVar.N;
            if (ykbVar4 != null && !ykbVar4.l && !ykbVar4.a) {
                int i8 = this.g0;
                if (i8 > 0) {
                    this.g0 = i8 + 1;
                    tuVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.g0;
                this.g0 = i9 + 1;
                this.Q = i9;
            }
            ykb ykbVar5 = llbVar.O;
            if (ykbVar5 != null && !ykbVar5.l && !ykbVar5.a) {
                int i10 = this.g0;
                if (i10 > 0) {
                    this.g0 = i10 + 1;
                    tuVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.g0;
                this.g0 = i11 + 1;
                this.R = i11;
            }
            ykb ykbVar6 = llbVar.P;
            if (ykbVar6 != null && !ykbVar6.l && !ykbVar6.a) {
                int i12 = this.g0;
                if (i12 > 0) {
                    this.g0 = i12 + 1;
                    tuVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.g0;
                this.g0 = i13 + 1;
                this.S = i13;
            }
            ykb ykbVar7 = llbVar.e;
            if (ykbVar7 != null && !ykbVar7.l && !ykbVar7.a) {
                int i14 = this.g0;
                if (i14 > 0) {
                    this.g0 = i14 + 1;
                    tuVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.g0;
                this.g0 = i15 + 1;
                this.n = i15;
            }
            ykb ykbVar8 = llbVar.Q;
            if (ykbVar8 != null && !ykbVar8.l && !ykbVar8.a) {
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
                int size3 = llbVar.R.size();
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
        if (llbVar.f != null) {
            int i30 = this.g0;
            this.c = i30;
            this.g0 = i30 + 2;
            this.d = i30 + 1;
        }
        ykb ykbVar9 = llbVar.d;
        if (ykbVar9 != null && !ykbVar9.l) {
            int i31 = this.g0;
            if (i31 > 0) {
                this.g0 = i31 + 1;
                tuVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.g0;
            this.g0 = i32 + 1;
            this.e = i32;
        }
        ykb ykbVar10 = llbVar.h;
        if (ykbVar10 != null && !ykbVar10.l) {
            int i33 = this.g0;
            if (i33 > 0) {
                this.g0 = i33 + 1;
                tuVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.g0;
            this.g0 = i34 + 1;
            this.h = i34;
        }
        ykb ykbVar11 = llbVar.y;
        if (ykbVar11 != null && !ykbVar11.l) {
            int i35 = this.g0;
            if (i35 > 0) {
                this.g0 = i35 + 1;
                tuVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.g0;
            this.g0 = i36 + 1;
            this.H = i36;
        }
        ykb ykbVar12 = llbVar.e;
        if (ykbVar12 != null && !ykbVar12.l) {
            int i37 = this.g0;
            if (i37 > 0) {
                this.g0 = i37 + 1;
                tuVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.g0;
            this.g0 = i38 + 1;
            this.n = i38;
        }
        ykb ykbVar13 = llbVar.s;
        if (ykbVar13 != null && !ykbVar13.l) {
            int i39 = this.g0;
            if (i39 > 0) {
                this.g0 = i39 + 1;
                tuVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.g0;
            this.g0 = i40 + 1;
            this.w = i40;
        }
        ykb ykbVar14 = llbVar.w;
        if (ykbVar14 != null && !ykbVar14.l) {
            int i41 = this.g0;
            if (i41 > 0) {
                this.g0 = i41 + 1;
                tuVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.g0;
            this.g0 = i42 + 1;
            this.x = i42;
        }
        ykb ykbVar15 = llbVar.x;
        if (ykbVar15 != null && !ykbVar15.l) {
            int i43 = this.g0;
            if (i43 > 0) {
                this.g0 = i43 + 1;
                tuVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.g0;
            this.g0 = i44 + 1;
            this.y = i44;
        }
        ykb ykbVar16 = llbVar.n;
        if (ykbVar16 != null && !ykbVar16.l) {
            int i45 = this.g0;
            if (i45 > 0) {
                this.g0 = i45 + 1;
                tuVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.g0;
            this.g0 = i46 + 1;
            this.r = i46;
        }
        ykb ykbVar17 = llbVar.r;
        if (ykbVar17 != null && !ykbVar17.k && !ykbVar17.a) {
            int i47 = this.g0;
            if (i47 > 0) {
                this.g0 = i47 + 1;
                tuVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.g0;
            this.g0 = i48 + 1;
            this.s = i48;
        }
        ykb ykbVar18 = llbVar.H;
        if (ykbVar18 != null && !ykbVar18.l && !ykbVar18.a) {
            int i49 = this.g0;
            if (i49 > 0) {
                this.g0 = i49 + 1;
                tuVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.g0;
            this.g0 = i50 + 1;
            this.I = i50;
        }
        ykb ykbVar19 = llbVar.I;
        if (ykbVar19 != null && !ykbVar19.l && !ykbVar19.a) {
            int i51 = this.g0;
            if (i51 > 0) {
                this.g0 = i51 + 1;
                tuVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.g0;
            this.g0 = i52 + 1;
            this.J = i52;
        }
        ykb ykbVar20 = llbVar.J;
        if (ykbVar20 != null && !ykbVar20.l && !ykbVar20.a) {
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
            int size7 = llbVar.z0.size();
            int size8 = llbVar.y0.size();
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

    @Override // zo9
    public final int b() {
        return this.g0;
    }

    @Override // zo9
    public final long c(int i) {
        if (i >= this.M && i < this.N) {
            return ((jlb) this.h0.C0.get(i - r0)).b();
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

    @Override // zo9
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
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        fi7 fi7Var;
        float f;
        fi7 fi7Var2;
        jlb jlbVar;
        CharSequence charSequence;
        jlb jlbVar2;
        View view = vp9Var.a;
        llb llbVar = this.h0;
        ArrayList arrayList = llbVar.C0;
        ArrayList arrayList2 = llbVar.S;
        boolean z = llbVar.f0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((xkb) view).e(this.e == i ? llbVar.d : this.h == i ? llbVar.h : this.r == i ? llbVar.n : this.w == i ? llbVar.s : this.x == i ? llbVar.w : this.s == i ? llbVar.r : this.n == i ? llbVar.e : this.H == i ? llbVar.y : this.I == i ? llbVar.H : this.J == i ? llbVar.I : this.K == i ? llbVar.J : this.O == i ? llbVar.L : this.P == i ? llbVar.M : this.Q == i ? llbVar.N : this.R == i ? llbVar.O : this.S == i ? llbVar.P : this.T == i ? llbVar.Q : llbVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                wn1 wn1Var = (wn1) view;
                wn1Var.c(true);
                wn1Var.b(llbVar.j0, llbVar.i0);
                wn1Var.setPadding(0, cn.M(16.0f), 0, cn.M(16.0f));
                if (i == this.c) {
                    wn1Var.setTitle(xo6.M0(2131744345, "StatisticOverview"));
                    return;
                }
                if (i == this.X) {
                    wn1Var.setTitle(xo6.M0(2131743480, "TopAdmins"));
                    return;
                }
                if (i == this.a0) {
                    wn1Var.setTitle(xo6.M0(2131743477, "TopInviters"));
                    return;
                } else {
                    if (i == this.U) {
                        wn1Var.setTitle(xo6.M0(2131743476, "TopMembers"));
                        return;
                    }
                    wn1Var.c(false);
                    wn1Var.setPadding(cn.M(2.0f), cn.M(15.0f), cn.M(2.0f), cn.M(6.0f));
                    wn1Var.setTitle(xo6.M0(2131745926, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((vw6) view).b(R.drawable.arrow_more, 5, xo6.G(llbVar.R.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            glb glbVar = (glb) view;
            if (z) {
                glbVar.setData(llbVar.K);
                return;
            }
            hlb hlbVar = llbVar.f;
            TextView[] textViewArr = glbVar.a;
            TextView[] textViewArr2 = glbVar.c;
            TextView[] textViewArr3 = glbVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(hlbVar.b);
                        textViewArr3[i2].setText(hlbVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(hlbVar.d ? l8c.r6 : l8c.j7));
                        textViewArr2[i2].setText(hlbVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(hlbVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(hlbVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(hlbVar.f);
                        textViewArr3[i2].setText(hlbVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(hlbVar.h ? l8c.r6 : l8c.j7));
                        textViewArr2[i2].setText(hlbVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(hlbVar.z);
                        textViewArr3[i2].setText(hlbVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(hlbVar.B ? l8c.r6 : l8c.j7));
                        textViewArr2[i2].setText(hlbVar.y);
                        if (!hlbVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(hlbVar.j);
                        textViewArr3[i2].setText(hlbVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(hlbVar.l ? l8c.r6 : l8c.j7));
                        textViewArr2[i2].setText(hlbVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(hlbVar.E);
                        textViewArr3[i2].setText(hlbVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(hlbVar.G ? l8c.r6 : l8c.j7));
                        textViewArr2[i2].setText(hlbVar.D);
                        if (!hlbVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(hlbVar.p);
                        textViewArr3[i2].setText(hlbVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(hlbVar.r ? l8c.r6 : l8c.j7));
                        textViewArr2[i2].setText(hlbVar.o);
                        if (!hlbVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(hlbVar.u);
                        textViewArr3[i2].setText(hlbVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(hlbVar.w ? l8c.r6 : l8c.j7));
                        textViewArr2[i2].setText(hlbVar.t);
                        if (!hlbVar.x) {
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
            for (int i4 = 0; i4 < glbVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) glbVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            glbVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.Y;
            if (i >= i5 && i <= this.Z) {
                ((olb) view).setData((flb) llbVar.U.get(i - i5));
                return;
            }
            int i6 = this.V;
            if (i >= i6 && i <= this.W) {
                ((olb) view).setData((flb) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.b0;
            if (i < i7 || i > this.c0) {
                return;
            }
            ((olb) view).setData((flb) llbVar.T.get(i - i7));
            return;
        }
        int i8 = i - this.M;
        jlb jlbVar3 = (jlb) arrayList.get(i8);
        olb olbVar = (olb) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = olbVar.f;
        TextView textView2 = olbVar.d;
        le0 le0Var = olbVar.n;
        TLRPC.ChatFull chatFull = olbVar.x;
        mlb mlbVar = olbVar.a;
        olbVar.w = jlbVar3;
        olbVar.y = !z2;
        fi7 fi7Var3 = jlbVar3.b;
        ArrayList arrayList3 = fi7Var3.p0;
        if (arrayList3 != null) {
            fi7Var = fi7Var3;
            f = 1.0f;
            mlbVar.j(xz5.f(ok4.y(arrayList3, cn.b1(false), false, null, false), fi7Var3.n0), "50_50", xz5.f(ok4.y(fi7Var3.p0, 50, false, null, false), fi7Var3.n0), "b1", 0, fi7Var);
            mlbVar.setRoundRadius(cn.M(9.0f));
            mlbVar.setScaleX(0.96f);
            mlbVar.setScaleY(0.96f);
        } else {
            fi7Var = fi7Var3;
            f = 1.0f;
            if (chatFull.chat_photo.sizes.size() <= 0) {
                fi7Var2 = fi7Var;
                jlbVar = jlbVar3;
                TLRPC.Chat N0 = pq7.v1(hwc.w0).N0(Long.valueOf(chatFull.id));
                le0Var.p(N0);
                mlbVar.g(N0, le0Var);
                mlbVar.setRoundRadius(cn.M(46.0f) >> 1);
                mlbVar.setScaleX(1.0f);
                mlbVar.setScaleY(1.0f);
                if (fi7Var2.I4()) {
                    mlbVar.setScaleX(f);
                    mlbVar.setScaleY(f);
                    mlbVar.setRoundRadius(cn.M(46.0f) >> 1);
                }
                if (!fi7Var2.U3()) {
                    charSequence = rl4.r(fi7Var2.C1(true).trim(), ", ", fi7Var2.A1(true).trim());
                } else if (fi7Var2.I4()) {
                    charSequence = xo6.M0(2131744185, null);
                } else {
                    charSequence = fi7Var2.z;
                    if (charSequence == null) {
                        charSequence = fi7Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                olbVar.b.k(cn.N3(cn.N2(spannableStringBuilder), null));
                olbVar.c.setText(String.format(xo6.J0(jlbVar.d(), "Views"), cn.p0(jlbVar.d(), 0)));
                jlbVar2 = jlbVar;
                Date date = new Date((jlbVar2.b != null ? 0L : r6.k.date) * 1000);
                olbVar.e.setText(xo6.a0(null, null, 2131742126, xo6.D0().B0().format(date), xo6.D0().o0().format(date)));
                textView2.setText(cn.p0(jlbVar2.a(), 0));
                textView.setText(cn.p0(jlbVar2.c(), 0));
                textView2.setVisibility(jlbVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(jlbVar2.c() == 0 ? 8 : 0);
                olbVar.invalidate();
                if (jlbVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
                    olbVar.setImageViewAction(null);
                    return;
                } else {
                    olbVar.setImageViewAction(new s69(this, jlbVar2, (byte) 24));
                    return;
                }
            }
            mlbVar.o(xz5.i(chatFull.chat_photo.sizes.get(0), chatFull.chat_photo), "50_50", null, null, olbVar.x);
            mlbVar.setRoundRadius(cn.M(46.0f) >> 1);
            mlbVar.setScaleX(0.96f);
            mlbVar.setScaleY(0.96f);
        }
        jlbVar = jlbVar3;
        fi7Var2 = fi7Var;
        if (fi7Var2.I4()) {
        }
        if (!fi7Var2.U3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        olbVar.b.k(cn.N3(cn.N2(spannableStringBuilder2), null));
        olbVar.c.setText(String.format(xo6.J0(jlbVar.d(), "Views"), cn.p0(jlbVar.d(), 0)));
        jlbVar2 = jlbVar;
        Date date2 = new Date((jlbVar2.b != null ? 0L : r6.k.date) * 1000);
        olbVar.e.setText(xo6.a0(null, null, 2131742126, xo6.D0().B0().format(date2), xo6.D0().o0().format(date2)));
        textView2.setText(cn.p0(jlbVar2.a(), 0));
        textView.setText(cn.p0(jlbVar2.c(), 0));
        textView2.setVisibility(jlbVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(jlbVar2.c() == 0 ? 8 : 0);
        olbVar.invalidate();
        if (jlbVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View qvaVar;
        int i2;
        llb llbVar = this.h0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) llbVar).currentAccount;
            qvaVar = new okb(llbVar, context, i2, i, llbVar.d0);
            qvaVar.setWillNotDraw(false);
        } else if (i == 9) {
            qvaVar = new pkb(viewGroup.getContext(), llbVar.a, llbVar.getResourceProvider());
            qvaVar.setWillNotDraw(false);
        } else if (i == 11) {
            qvaVar = new co6(viewGroup.getContext());
        } else if (i == 12) {
            qvaVar = new u94(viewGroup.getContext(), cn.M(15.0f));
        } else if (i == 13) {
            qkb qkbVar = new qkb(viewGroup.getContext(), null);
            qkbVar.setWillNotDraw(false);
            qkbVar.setPadding(qkbVar.getPaddingLeft(), cn.M(16.0f), qkbVar.getRight(), cn.M(16.0f));
            qvaVar = qkbVar;
        } else if (i == 14) {
            qvaVar = new glb(viewGroup.getContext(), llbVar.f0 ? 2 : 4);
        } else if (i == 15) {
            vw6 vw6Var = new vw6(viewGroup.getContext(), null);
            vw6Var.a(l8c.p6, l8c.o6);
            qvaVar = vw6Var;
        } else {
            qvaVar = new qva(viewGroup.getContext(), 0, 0);
        }
        return yz6.g(qvaVar, qvaVar, -1, -2);
    }
}
