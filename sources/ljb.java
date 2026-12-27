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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ljb extends on9 {
    public int d;
    public int g0;
    public final /* synthetic */ fkb h0;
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
    public final ru e0 = new ru(0);
    public final ru f0 = new ru(0);

    public ljb(fkb fkbVar) {
        this.h0 = fkbVar;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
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
        ru ruVar = this.f0;
        ruVar.clear();
        ru ruVar2 = this.e0;
        ruVar2.clear();
        fkb fkbVar = this.h0;
        ArrayList arrayList = fkbVar.C0;
        ArrayList arrayList2 = fkbVar.T;
        ArrayList arrayList3 = fkbVar.U;
        ArrayList arrayList4 = fkbVar.S;
        if (fkbVar.f0) {
            if (fkbVar.K != null) {
                int i = this.g0;
                this.c = i;
                this.g0 = i + 2;
                this.d = i + 1;
            }
            sjb sjbVar = fkbVar.d;
            if (sjbVar != null && !sjbVar.l) {
                int i2 = this.g0;
                if (i2 > 0) {
                    this.g0 = i2 + 1;
                    ruVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.g0;
                this.g0 = i3 + 1;
                this.e = i3;
            }
            sjb sjbVar2 = fkbVar.L;
            if (sjbVar2 != null && !sjbVar2.l) {
                int i4 = this.g0;
                if (i4 > 0) {
                    this.g0 = i4 + 1;
                    ruVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.g0;
                this.g0 = i5 + 1;
                this.O = i5;
            }
            sjb sjbVar3 = fkbVar.M;
            if (sjbVar3 != null && !sjbVar3.l && !sjbVar3.a) {
                int i6 = this.g0;
                if (i6 > 0) {
                    this.g0 = i6 + 1;
                    ruVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.g0;
                this.g0 = i7 + 1;
                this.P = i7;
            }
            sjb sjbVar4 = fkbVar.N;
            if (sjbVar4 != null && !sjbVar4.l && !sjbVar4.a) {
                int i8 = this.g0;
                if (i8 > 0) {
                    this.g0 = i8 + 1;
                    ruVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.g0;
                this.g0 = i9 + 1;
                this.Q = i9;
            }
            sjb sjbVar5 = fkbVar.O;
            if (sjbVar5 != null && !sjbVar5.l && !sjbVar5.a) {
                int i10 = this.g0;
                if (i10 > 0) {
                    this.g0 = i10 + 1;
                    ruVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.g0;
                this.g0 = i11 + 1;
                this.R = i11;
            }
            sjb sjbVar6 = fkbVar.P;
            if (sjbVar6 != null && !sjbVar6.l && !sjbVar6.a) {
                int i12 = this.g0;
                if (i12 > 0) {
                    this.g0 = i12 + 1;
                    ruVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.g0;
                this.g0 = i13 + 1;
                this.S = i13;
            }
            sjb sjbVar7 = fkbVar.e;
            if (sjbVar7 != null && !sjbVar7.l && !sjbVar7.a) {
                int i14 = this.g0;
                if (i14 > 0) {
                    this.g0 = i14 + 1;
                    ruVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.g0;
                this.g0 = i15 + 1;
                this.n = i15;
            }
            sjb sjbVar8 = fkbVar.Q;
            if (sjbVar8 != null && !sjbVar8.l && !sjbVar8.a) {
                int i16 = this.g0;
                if (i16 > 0) {
                    this.g0 = i16 + 1;
                    ruVar2.add(Integer.valueOf(i16));
                }
                int i17 = this.g0;
                this.g0 = i17 + 1;
                this.T = i17;
            }
            if (arrayList4.size() > 0) {
                int i18 = this.g0;
                if (i18 > 0) {
                    this.g0 = i18 + 1;
                    ruVar2.add(Integer.valueOf(i18));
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
                int size3 = fkbVar.R.size();
                int i21 = this.g0;
                if (size2 != size3) {
                    this.g0 = i21 + 1;
                    this.d0 = i21;
                } else {
                    this.g0 = i21 + 1;
                    ruVar.add(Integer.valueOf(i21));
                }
            }
            if (arrayList3.size() > 0) {
                int i22 = this.g0;
                if (i22 > 0) {
                    this.g0 = i22 + 1;
                    ruVar2.add(Integer.valueOf(i22));
                }
                int i23 = this.g0;
                int i24 = i23 + 1;
                this.X = i23;
                this.g0 = i23 + 2;
                this.Y = i24;
                int size4 = arrayList3.size() + i24;
                this.Z = size4 - 1;
                this.g0 = size4 + 1;
                ruVar.add(Integer.valueOf(size4));
            }
            if (arrayList2.size() > 0) {
                int i25 = this.g0;
                if (i25 > 0) {
                    this.g0 = i25 + 1;
                    ruVar2.add(Integer.valueOf(i25));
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
                ruVar.add(Integer.valueOf(i28));
                int i29 = this.g0;
                this.g0 = i29 + 1;
                ruVar2.add(Integer.valueOf(i29));
                return;
            }
            return;
        }
        if (fkbVar.f != null) {
            int i30 = this.g0;
            this.c = i30;
            this.g0 = i30 + 2;
            this.d = i30 + 1;
        }
        sjb sjbVar9 = fkbVar.d;
        if (sjbVar9 != null && !sjbVar9.l) {
            int i31 = this.g0;
            if (i31 > 0) {
                this.g0 = i31 + 1;
                ruVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.g0;
            this.g0 = i32 + 1;
            this.e = i32;
        }
        sjb sjbVar10 = fkbVar.h;
        if (sjbVar10 != null && !sjbVar10.l) {
            int i33 = this.g0;
            if (i33 > 0) {
                this.g0 = i33 + 1;
                ruVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.g0;
            this.g0 = i34 + 1;
            this.h = i34;
        }
        sjb sjbVar11 = fkbVar.y;
        if (sjbVar11 != null && !sjbVar11.l) {
            int i35 = this.g0;
            if (i35 > 0) {
                this.g0 = i35 + 1;
                ruVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.g0;
            this.g0 = i36 + 1;
            this.H = i36;
        }
        sjb sjbVar12 = fkbVar.e;
        if (sjbVar12 != null && !sjbVar12.l) {
            int i37 = this.g0;
            if (i37 > 0) {
                this.g0 = i37 + 1;
                ruVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.g0;
            this.g0 = i38 + 1;
            this.n = i38;
        }
        sjb sjbVar13 = fkbVar.s;
        if (sjbVar13 != null && !sjbVar13.l) {
            int i39 = this.g0;
            if (i39 > 0) {
                this.g0 = i39 + 1;
                ruVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.g0;
            this.g0 = i40 + 1;
            this.w = i40;
        }
        sjb sjbVar14 = fkbVar.w;
        if (sjbVar14 != null && !sjbVar14.l) {
            int i41 = this.g0;
            if (i41 > 0) {
                this.g0 = i41 + 1;
                ruVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.g0;
            this.g0 = i42 + 1;
            this.x = i42;
        }
        sjb sjbVar15 = fkbVar.x;
        if (sjbVar15 != null && !sjbVar15.l) {
            int i43 = this.g0;
            if (i43 > 0) {
                this.g0 = i43 + 1;
                ruVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.g0;
            this.g0 = i44 + 1;
            this.y = i44;
        }
        sjb sjbVar16 = fkbVar.n;
        if (sjbVar16 != null && !sjbVar16.l) {
            int i45 = this.g0;
            if (i45 > 0) {
                this.g0 = i45 + 1;
                ruVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.g0;
            this.g0 = i46 + 1;
            this.r = i46;
        }
        sjb sjbVar17 = fkbVar.r;
        if (sjbVar17 != null && !sjbVar17.k && !sjbVar17.a) {
            int i47 = this.g0;
            if (i47 > 0) {
                this.g0 = i47 + 1;
                ruVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.g0;
            this.g0 = i48 + 1;
            this.s = i48;
        }
        sjb sjbVar18 = fkbVar.H;
        if (sjbVar18 != null && !sjbVar18.l && !sjbVar18.a) {
            int i49 = this.g0;
            if (i49 > 0) {
                this.g0 = i49 + 1;
                ruVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.g0;
            this.g0 = i50 + 1;
            this.I = i50;
        }
        sjb sjbVar19 = fkbVar.I;
        if (sjbVar19 != null && !sjbVar19.l && !sjbVar19.a) {
            int i51 = this.g0;
            if (i51 > 0) {
                this.g0 = i51 + 1;
                ruVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.g0;
            this.g0 = i52 + 1;
            this.J = i52;
        }
        sjb sjbVar20 = fkbVar.J;
        if (sjbVar20 != null && !sjbVar20.l && !sjbVar20.a) {
            int i53 = this.g0;
            if (i53 > 0) {
                this.g0 = i53 + 1;
                ruVar2.add(Integer.valueOf(i53));
            }
            int i54 = this.g0;
            this.g0 = i54 + 1;
            this.K = i54;
        }
        int i55 = this.g0;
        this.g0 = i55 + 1;
        ruVar2.add(Integer.valueOf(i55));
        if (arrayList.size() > 0) {
            int i56 = this.g0;
            int i57 = i56 + 1;
            this.L = i56;
            this.g0 = i56 + 2;
            this.M = i57;
            int size6 = arrayList.size() + i57;
            this.N = size6 - 1;
            this.g0 = size6;
            int size7 = fkbVar.z0.size();
            int size8 = fkbVar.y0.size();
            int i58 = this.g0;
            if (size7 != size8) {
                this.g0 = i58 + 1;
                this.f = i58;
            } else {
                this.g0 = i58 + 1;
                ruVar.add(Integer.valueOf(i58));
            }
            int i59 = this.g0;
            this.g0 = i59 + 1;
            ruVar2.add(Integer.valueOf(i59));
        }
    }

    @Override // un9
    public final int b() {
        return this.g0;
    }

    @Override // un9
    public final long c(int i) {
        if (i >= this.M && i < this.N) {
            return ((dkb) this.h0.C0.get(i - r0)).b();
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

    @Override // un9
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
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        hh7 hh7Var;
        float f;
        hh7 hh7Var2;
        dkb dkbVar;
        CharSequence charSequence;
        dkb dkbVar2;
        View view = qo9Var.a;
        fkb fkbVar = this.h0;
        ArrayList arrayList = fkbVar.C0;
        ArrayList arrayList2 = fkbVar.S;
        boolean z = fkbVar.f0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((rjb) view).e(this.e == i ? fkbVar.d : this.h == i ? fkbVar.h : this.r == i ? fkbVar.n : this.w == i ? fkbVar.s : this.x == i ? fkbVar.w : this.s == i ? fkbVar.r : this.n == i ? fkbVar.e : this.H == i ? fkbVar.y : this.I == i ? fkbVar.H : this.J == i ? fkbVar.I : this.K == i ? fkbVar.J : this.O == i ? fkbVar.L : this.P == i ? fkbVar.M : this.Q == i ? fkbVar.N : this.R == i ? fkbVar.O : this.S == i ? fkbVar.P : this.T == i ? fkbVar.Q : fkbVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                pn1 pn1Var = (pn1) view;
                pn1Var.c(true);
                pn1Var.b(fkbVar.j0, fkbVar.i0);
                pn1Var.setPadding(0, an.M(16.0f), 0, an.M(16.0f));
                if (i == this.c) {
                    pn1Var.setTitle(oo6.M0(2131744348, "StatisticOverview"));
                    return;
                }
                if (i == this.X) {
                    pn1Var.setTitle(oo6.M0(2131743483, "TopAdmins"));
                    return;
                }
                if (i == this.a0) {
                    pn1Var.setTitle(oo6.M0(2131743480, "TopInviters"));
                    return;
                } else {
                    if (i == this.U) {
                        pn1Var.setTitle(oo6.M0(2131743479, "TopMembers"));
                        return;
                    }
                    pn1Var.c(false);
                    pn1Var.setPadding(an.M(2.0f), an.M(15.0f), an.M(2.0f), an.M(6.0f));
                    pn1Var.setTitle(oo6.M0(2131745929, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((mw6) view).b(R.drawable.arrow_more, 5, oo6.G(fkbVar.R.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            akb akbVar = (akb) view;
            if (z) {
                akbVar.setData(fkbVar.K);
                return;
            }
            bkb bkbVar = fkbVar.f;
            TextView[] textViewArr = akbVar.a;
            TextView[] textViewArr2 = akbVar.c;
            TextView[] textViewArr3 = akbVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(bkbVar.b);
                        textViewArr3[i2].setText(bkbVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(bkbVar.d ? fqd.r6 : fqd.j7));
                        textViewArr2[i2].setText(bkbVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(bkbVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(bkbVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(bkbVar.f);
                        textViewArr3[i2].setText(bkbVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(bkbVar.h ? fqd.r6 : fqd.j7));
                        textViewArr2[i2].setText(bkbVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(bkbVar.z);
                        textViewArr3[i2].setText(bkbVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(bkbVar.B ? fqd.r6 : fqd.j7));
                        textViewArr2[i2].setText(bkbVar.y);
                        if (!bkbVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(bkbVar.j);
                        textViewArr3[i2].setText(bkbVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(bkbVar.l ? fqd.r6 : fqd.j7));
                        textViewArr2[i2].setText(bkbVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(bkbVar.E);
                        textViewArr3[i2].setText(bkbVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(bkbVar.G ? fqd.r6 : fqd.j7));
                        textViewArr2[i2].setText(bkbVar.D);
                        if (!bkbVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(bkbVar.p);
                        textViewArr3[i2].setText(bkbVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(bkbVar.r ? fqd.r6 : fqd.j7));
                        textViewArr2[i2].setText(bkbVar.o);
                        if (!bkbVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(bkbVar.u);
                        textViewArr3[i2].setText(bkbVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(bkbVar.w ? fqd.r6 : fqd.j7));
                        textViewArr2[i2].setText(bkbVar.t);
                        if (!bkbVar.x) {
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
            for (int i4 = 0; i4 < akbVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) akbVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            akbVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.Y;
            if (i >= i5 && i <= this.Z) {
                ((ikb) view).setData((zjb) fkbVar.U.get(i - i5));
                return;
            }
            int i6 = this.V;
            if (i >= i6 && i <= this.W) {
                ((ikb) view).setData((zjb) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.b0;
            if (i < i7 || i > this.c0) {
                return;
            }
            ((ikb) view).setData((zjb) fkbVar.T.get(i - i7));
            return;
        }
        int i8 = i - this.M;
        dkb dkbVar3 = (dkb) arrayList.get(i8);
        ikb ikbVar = (ikb) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = ikbVar.f;
        TextView textView2 = ikbVar.d;
        je0 je0Var = ikbVar.n;
        TLRPC.ChatFull chatFull = ikbVar.x;
        gkb gkbVar = ikbVar.a;
        ikbVar.w = dkbVar3;
        ikbVar.y = !z2;
        hh7 hh7Var3 = dkbVar3.b;
        ArrayList arrayList3 = hh7Var3.p0;
        if (arrayList3 != null) {
            hh7Var = hh7Var3;
            f = 1.0f;
            gkbVar.j(mz5.f(gk4.y(arrayList3, an.b1(false), false, null, false), hh7Var3.n0), "50_50", mz5.f(gk4.y(hh7Var3.p0, 50, false, null, false), hh7Var3.n0), "b1", 0, hh7Var);
            gkbVar.setRoundRadius(an.M(9.0f));
            gkbVar.setScaleX(0.96f);
            gkbVar.setScaleY(0.96f);
        } else {
            hh7Var = hh7Var3;
            f = 1.0f;
            if (chatFull.chat_photo.sizes.size() <= 0) {
                hh7Var2 = hh7Var;
                dkbVar = dkbVar3;
                TLRPC.Chat O0 = wp7.w1(aee.w0).O0(Long.valueOf(chatFull.id));
                je0Var.p(O0);
                gkbVar.g(O0, je0Var);
                gkbVar.setRoundRadius(an.M(46.0f) >> 1);
                gkbVar.setScaleX(1.0f);
                gkbVar.setScaleY(1.0f);
                if (hh7Var2.I4()) {
                    gkbVar.setScaleX(f);
                    gkbVar.setScaleY(f);
                    gkbVar.setRoundRadius(an.M(46.0f) >> 1);
                }
                if (!hh7Var2.U3()) {
                    charSequence = jl4.r(hh7Var2.C1(true).trim(), ", ", hh7Var2.A1(true).trim());
                } else if (hh7Var2.I4()) {
                    charSequence = oo6.M0(2131744188, null);
                } else {
                    charSequence = hh7Var2.z;
                    if (charSequence == null) {
                        charSequence = hh7Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                ikbVar.b.k(an.O3(an.O2(spannableStringBuilder), null));
                ikbVar.c.setText(String.format(oo6.J0(dkbVar.d(), "Views"), an.p0(dkbVar.d(), 0)));
                dkbVar2 = dkbVar;
                Date date = new Date((dkbVar2.b != null ? 0L : r6.k.date) * 1000);
                ikbVar.e.setText(oo6.a0(null, null, 2131742129, oo6.D0().B0().format(date), oo6.D0().o0().format(date)));
                textView2.setText(an.p0(dkbVar2.a(), 0));
                textView.setText(an.p0(dkbVar2.c(), 0));
                textView2.setVisibility(dkbVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(dkbVar2.c() == 0 ? 8 : 0);
                ikbVar.invalidate();
                if (dkbVar2.a instanceof u5c) {
                    ikbVar.setImageViewAction(null);
                    return;
                } else {
                    ikbVar.setImageViewAction(new o59(this, dkbVar2, (byte) 24));
                    return;
                }
            }
            gkbVar.o(mz5.i(chatFull.chat_photo.sizes.get(0), chatFull.chat_photo), "50_50", null, null, ikbVar.x);
            gkbVar.setRoundRadius(an.M(46.0f) >> 1);
            gkbVar.setScaleX(0.96f);
            gkbVar.setScaleY(0.96f);
        }
        dkbVar = dkbVar3;
        hh7Var2 = hh7Var;
        if (hh7Var2.I4()) {
        }
        if (!hh7Var2.U3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        ikbVar.b.k(an.O3(an.O2(spannableStringBuilder2), null));
        ikbVar.c.setText(String.format(oo6.J0(dkbVar.d(), "Views"), an.p0(dkbVar.d(), 0)));
        dkbVar2 = dkbVar;
        Date date2 = new Date((dkbVar2.b != null ? 0L : r6.k.date) * 1000);
        ikbVar.e.setText(oo6.a0(null, null, 2131742129, oo6.D0().B0().format(date2), oo6.D0().o0().format(date2)));
        textView2.setText(an.p0(dkbVar2.a(), 0));
        textView.setText(an.p0(dkbVar2.c(), 0));
        textView2.setVisibility(dkbVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(dkbVar2.c() == 0 ? 8 : 0);
        ikbVar.invalidate();
        if (dkbVar2.a instanceof u5c) {
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View iuaVar;
        int i2;
        fkb fkbVar = this.h0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) fkbVar).currentAccount;
            iuaVar = new ijb(fkbVar, context, i2, i, fkbVar.d0);
            iuaVar.setWillNotDraw(false);
        } else if (i == 9) {
            iuaVar = new jjb(viewGroup.getContext(), fkbVar.a, fkbVar.getResourceProvider());
            iuaVar.setWillNotDraw(false);
        } else if (i == 11) {
            iuaVar = new tn6(viewGroup.getContext());
        } else if (i == 12) {
            iuaVar = new n94(viewGroup.getContext(), an.M(15.0f));
        } else if (i == 13) {
            kjb kjbVar = new kjb(viewGroup.getContext(), null);
            kjbVar.setWillNotDraw(false);
            kjbVar.setPadding(kjbVar.getPaddingLeft(), an.M(16.0f), kjbVar.getRight(), an.M(16.0f));
            iuaVar = kjbVar;
        } else if (i == 14) {
            iuaVar = new akb(viewGroup.getContext(), fkbVar.f0 ? 2 : 4);
        } else if (i == 15) {
            mw6 mw6Var = new mw6(viewGroup.getContext(), null);
            mw6Var.a(fqd.p6, fqd.o6);
            iuaVar = mw6Var;
        } else {
            iuaVar = new iua(viewGroup.getContext(), 0, 0);
        }
        return cz6.h(iuaVar, iuaVar, -1, -2);
    }
}
