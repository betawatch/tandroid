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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class h8b extends sd9 {
    public int d;
    public int d0;
    public final /* synthetic */ c9b e0;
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
    public final et b0 = new et(0);
    public final et c0 = new et(0);

    public h8b(c9b c9bVar) {
        this.e0 = c9bVar;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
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
        et etVar = this.c0;
        etVar.clear();
        et etVar2 = this.b0;
        etVar2.clear();
        c9b c9bVar = this.e0;
        ArrayList arrayList = c9bVar.z0;
        ArrayList arrayList2 = c9bVar.Q;
        ArrayList arrayList3 = c9bVar.R;
        ArrayList arrayList4 = c9bVar.P;
        if (c9bVar.c0) {
            if (c9bVar.H != null) {
                int i = this.d0;
                this.c = i;
                this.d0 = i + 2;
                this.d = i + 1;
            }
            o8b o8bVar = c9bVar.d;
            if (o8bVar != null && !o8bVar.l) {
                int i2 = this.d0;
                if (i2 > 0) {
                    this.d0 = i2 + 1;
                    etVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.d0;
                this.d0 = i3 + 1;
                this.e = i3;
            }
            o8b o8bVar2 = c9bVar.I;
            if (o8bVar2 != null && !o8bVar2.l) {
                int i4 = this.d0;
                if (i4 > 0) {
                    this.d0 = i4 + 1;
                    etVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.L = i5;
            }
            o8b o8bVar3 = c9bVar.J;
            if (o8bVar3 != null && !o8bVar3.l && !o8bVar3.a) {
                int i6 = this.d0;
                if (i6 > 0) {
                    this.d0 = i6 + 1;
                    etVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.d0;
                this.d0 = i7 + 1;
                this.M = i7;
            }
            o8b o8bVar4 = c9bVar.K;
            if (o8bVar4 != null && !o8bVar4.l && !o8bVar4.a) {
                int i8 = this.d0;
                if (i8 > 0) {
                    this.d0 = i8 + 1;
                    etVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.d0;
                this.d0 = i9 + 1;
                this.N = i9;
            }
            o8b o8bVar5 = c9bVar.L;
            if (o8bVar5 != null && !o8bVar5.l && !o8bVar5.a) {
                int i10 = this.d0;
                if (i10 > 0) {
                    this.d0 = i10 + 1;
                    etVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.d0;
                this.d0 = i11 + 1;
                this.O = i11;
            }
            o8b o8bVar6 = c9bVar.M;
            if (o8bVar6 != null && !o8bVar6.l && !o8bVar6.a) {
                int i12 = this.d0;
                if (i12 > 0) {
                    this.d0 = i12 + 1;
                    etVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.d0;
                this.d0 = i13 + 1;
                this.P = i13;
            }
            o8b o8bVar7 = c9bVar.e;
            if (o8bVar7 != null && !o8bVar7.l && !o8bVar7.a) {
                int i14 = this.d0;
                if (i14 > 0) {
                    this.d0 = i14 + 1;
                    etVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.d0;
                this.d0 = i15 + 1;
                this.n = i15;
            }
            o8b o8bVar8 = c9bVar.N;
            if (o8bVar8 != null && !o8bVar8.l && !o8bVar8.a) {
                int i16 = this.d0;
                if (i16 > 0) {
                    this.d0 = i16 + 1;
                    etVar2.add(Integer.valueOf(i16));
                }
                int i17 = this.d0;
                this.d0 = i17 + 1;
                this.Q = i17;
            }
            if (arrayList4.size() > 0) {
                int i18 = this.d0;
                if (i18 > 0) {
                    this.d0 = i18 + 1;
                    etVar2.add(Integer.valueOf(i18));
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
                int size3 = c9bVar.O.size();
                int i21 = this.d0;
                if (size2 != size3) {
                    this.d0 = i21 + 1;
                    this.a0 = i21;
                } else {
                    this.d0 = i21 + 1;
                    etVar.add(Integer.valueOf(i21));
                }
            }
            if (arrayList3.size() > 0) {
                int i22 = this.d0;
                if (i22 > 0) {
                    this.d0 = i22 + 1;
                    etVar2.add(Integer.valueOf(i22));
                }
                int i23 = this.d0;
                int i24 = i23 + 1;
                this.U = i23;
                this.d0 = i23 + 2;
                this.V = i24;
                int size4 = arrayList3.size() + i24;
                this.W = size4 - 1;
                this.d0 = size4 + 1;
                etVar.add(Integer.valueOf(size4));
            }
            if (arrayList2.size() > 0) {
                int i25 = this.d0;
                if (i25 > 0) {
                    this.d0 = i25 + 1;
                    etVar2.add(Integer.valueOf(i25));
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
                etVar.add(Integer.valueOf(i28));
                int i29 = this.d0;
                this.d0 = i29 + 1;
                etVar2.add(Integer.valueOf(i29));
                return;
            }
            return;
        }
        if (c9bVar.f != null) {
            int i30 = this.d0;
            this.c = i30;
            this.d0 = i30 + 2;
            this.d = i30 + 1;
        }
        o8b o8bVar9 = c9bVar.d;
        if (o8bVar9 != null && !o8bVar9.l) {
            int i31 = this.d0;
            if (i31 > 0) {
                this.d0 = i31 + 1;
                etVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.d0;
            this.d0 = i32 + 1;
            this.e = i32;
        }
        o8b o8bVar10 = c9bVar.h;
        if (o8bVar10 != null && !o8bVar10.l) {
            int i33 = this.d0;
            if (i33 > 0) {
                this.d0 = i33 + 1;
                etVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.d0;
            this.d0 = i34 + 1;
            this.h = i34;
        }
        o8b o8bVar11 = c9bVar.y;
        if (o8bVar11 != null && !o8bVar11.l) {
            int i35 = this.d0;
            if (i35 > 0) {
                this.d0 = i35 + 1;
                etVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.d0;
            this.d0 = i36 + 1;
            this.E = i36;
        }
        o8b o8bVar12 = c9bVar.e;
        if (o8bVar12 != null && !o8bVar12.l) {
            int i37 = this.d0;
            if (i37 > 0) {
                this.d0 = i37 + 1;
                etVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.d0;
            this.d0 = i38 + 1;
            this.n = i38;
        }
        o8b o8bVar13 = c9bVar.s;
        if (o8bVar13 != null && !o8bVar13.l) {
            int i39 = this.d0;
            if (i39 > 0) {
                this.d0 = i39 + 1;
                etVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.d0;
            this.d0 = i40 + 1;
            this.w = i40;
        }
        o8b o8bVar14 = c9bVar.w;
        if (o8bVar14 != null && !o8bVar14.l) {
            int i41 = this.d0;
            if (i41 > 0) {
                this.d0 = i41 + 1;
                etVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.d0;
            this.d0 = i42 + 1;
            this.x = i42;
        }
        o8b o8bVar15 = c9bVar.x;
        if (o8bVar15 != null && !o8bVar15.l) {
            int i43 = this.d0;
            if (i43 > 0) {
                this.d0 = i43 + 1;
                etVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.d0;
            this.d0 = i44 + 1;
            this.y = i44;
        }
        o8b o8bVar16 = c9bVar.n;
        if (o8bVar16 != null && !o8bVar16.l) {
            int i45 = this.d0;
            if (i45 > 0) {
                this.d0 = i45 + 1;
                etVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.d0;
            this.d0 = i46 + 1;
            this.r = i46;
        }
        o8b o8bVar17 = c9bVar.r;
        if (o8bVar17 != null && !o8bVar17.k && !o8bVar17.a) {
            int i47 = this.d0;
            if (i47 > 0) {
                this.d0 = i47 + 1;
                etVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.d0;
            this.d0 = i48 + 1;
            this.s = i48;
        }
        o8b o8bVar18 = c9bVar.E;
        if (o8bVar18 != null && !o8bVar18.l && !o8bVar18.a) {
            int i49 = this.d0;
            if (i49 > 0) {
                this.d0 = i49 + 1;
                etVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.d0;
            this.d0 = i50 + 1;
            this.F = i50;
        }
        o8b o8bVar19 = c9bVar.F;
        if (o8bVar19 != null && !o8bVar19.l && !o8bVar19.a) {
            int i51 = this.d0;
            if (i51 > 0) {
                this.d0 = i51 + 1;
                etVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.d0;
            this.d0 = i52 + 1;
            this.G = i52;
        }
        o8b o8bVar20 = c9bVar.G;
        if (o8bVar20 != null && !o8bVar20.l && !o8bVar20.a) {
            int i53 = this.d0;
            if (i53 > 0) {
                this.d0 = i53 + 1;
                etVar2.add(Integer.valueOf(i53));
            }
            int i54 = this.d0;
            this.d0 = i54 + 1;
            this.H = i54;
        }
        int i55 = this.d0;
        this.d0 = i55 + 1;
        etVar2.add(Integer.valueOf(i55));
        if (arrayList.size() > 0) {
            int i56 = this.d0;
            int i57 = i56 + 1;
            this.I = i56;
            this.d0 = i56 + 2;
            this.J = i57;
            int size6 = arrayList.size() + i57;
            this.K = size6 - 1;
            this.d0 = size6;
            int size7 = c9bVar.w0.size();
            int size8 = c9bVar.v0.size();
            int i58 = this.d0;
            if (size7 != size8) {
                this.d0 = i58 + 1;
                this.f = i58;
            } else {
                this.d0 = i58 + 1;
                etVar.add(Integer.valueOf(i58));
            }
            int i59 = this.d0;
            this.d0 = i59 + 1;
            etVar2.add(Integer.valueOf(i59));
        }
    }

    @Override // yd9
    public final int b() {
        return this.d0;
    }

    @Override // yd9
    public final long c(int i) {
        if (i >= this.J && i < this.K) {
            return ((z8b) this.e0.z0.get(i - r0)).b();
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

    @Override // yd9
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
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        e97 e97Var;
        float f;
        e97 e97Var2;
        z8b z8bVar;
        CharSequence charSequence;
        z8b z8bVar2;
        View view = ue9Var.a;
        c9b c9bVar = this.e0;
        ArrayList arrayList = c9bVar.z0;
        ArrayList arrayList2 = c9bVar.P;
        boolean z = c9bVar.c0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((n8b) view).e(this.e == i ? c9bVar.d : this.h == i ? c9bVar.h : this.r == i ? c9bVar.n : this.w == i ? c9bVar.s : this.x == i ? c9bVar.w : this.s == i ? c9bVar.r : this.n == i ? c9bVar.e : this.E == i ? c9bVar.y : this.F == i ? c9bVar.E : this.G == i ? c9bVar.F : this.H == i ? c9bVar.G : this.L == i ? c9bVar.I : this.M == i ? c9bVar.J : this.N == i ? c9bVar.K : this.O == i ? c9bVar.L : this.P == i ? c9bVar.M : this.Q == i ? c9bVar.N : c9bVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                rl1 rl1Var = (rl1) view;
                rl1Var.c(true);
                rl1Var.b(c9bVar.g0, c9bVar.f0);
                rl1Var.setPadding(0, pl.M(16.0f), 0, pl.M(16.0f));
                if (i == this.c) {
                    rl1Var.setTitle(ag6.M0(2131744493, "StatisticOverview"));
                    return;
                }
                if (i == this.U) {
                    rl1Var.setTitle(ag6.M0(2131743630, "TopAdmins"));
                    return;
                }
                if (i == this.X) {
                    rl1Var.setTitle(ag6.M0(2131743627, "TopInviters"));
                    return;
                } else {
                    if (i == this.R) {
                        rl1Var.setTitle(ag6.M0(2131743626, "TopMembers"));
                        return;
                    }
                    rl1Var.c(false);
                    rl1Var.setPadding(pl.M(2.0f), pl.M(15.0f), pl.M(2.0f), pl.M(6.0f));
                    rl1Var.setTitle(ag6.M0(2131746039, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((tn6) view).b(R.drawable.arrow_more, 5, ag6.G(c9bVar.O.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            w8b w8bVar = (w8b) view;
            if (z) {
                w8bVar.setData(c9bVar.H);
                return;
            }
            x8b x8bVar = c9bVar.f;
            TextView[] textViewArr = w8bVar.a;
            TextView[] textViewArr2 = w8bVar.c;
            TextView[] textViewArr3 = w8bVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(x8bVar.b);
                        textViewArr3[i2].setText(x8bVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(x8bVar.d ? lvb.x6 : lvb.p7));
                        textViewArr2[i2].setText(x8bVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(x8bVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(x8bVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(x8bVar.f);
                        textViewArr3[i2].setText(x8bVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(x8bVar.h ? lvb.x6 : lvb.p7));
                        textViewArr2[i2].setText(x8bVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(x8bVar.z);
                        textViewArr3[i2].setText(x8bVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(x8bVar.B ? lvb.x6 : lvb.p7));
                        textViewArr2[i2].setText(x8bVar.y);
                        if (!x8bVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(x8bVar.j);
                        textViewArr3[i2].setText(x8bVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(x8bVar.l ? lvb.x6 : lvb.p7));
                        textViewArr2[i2].setText(x8bVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(x8bVar.E);
                        textViewArr3[i2].setText(x8bVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(x8bVar.G ? lvb.x6 : lvb.p7));
                        textViewArr2[i2].setText(x8bVar.D);
                        if (!x8bVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(x8bVar.p);
                        textViewArr3[i2].setText(x8bVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(x8bVar.r ? lvb.x6 : lvb.p7));
                        textViewArr2[i2].setText(x8bVar.o);
                        if (!x8bVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(x8bVar.u);
                        textViewArr3[i2].setText(x8bVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(x8bVar.w ? lvb.x6 : lvb.p7));
                        textViewArr2[i2].setText(x8bVar.t);
                        if (!x8bVar.x) {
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
            for (int i4 = 0; i4 < w8bVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) w8bVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            w8bVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.V;
            if (i >= i5 && i <= this.W) {
                ((f9b) view).setData((v8b) c9bVar.R.get(i - i5));
                return;
            }
            int i6 = this.S;
            if (i >= i6 && i <= this.T) {
                ((f9b) view).setData((v8b) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.Y;
            if (i < i7 || i > this.Z) {
                return;
            }
            ((f9b) view).setData((v8b) c9bVar.Q.get(i - i7));
            return;
        }
        int i8 = i - this.J;
        z8b z8bVar3 = (z8b) arrayList.get(i8);
        f9b f9bVar = (f9b) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = f9bVar.f;
        TextView textView2 = f9bVar.d;
        pc0 pc0Var = f9bVar.n;
        TLRPC.ChatFull chatFull = f9bVar.x;
        d9b d9bVar = f9bVar.a;
        f9bVar.w = z8bVar3;
        f9bVar.y = !z2;
        e97 e97Var3 = z8bVar3.b;
        ArrayList arrayList3 = e97Var3.p0;
        if (arrayList3 != null) {
            e97Var = e97Var3;
            f = 1.0f;
            d9bVar.j(lr5.f(ze4.x(arrayList3, pl.Z0(false), false, null, false), e97Var3.n0), "50_50", lr5.f(ze4.x(e97Var3.p0, 50, false, null, false), e97Var3.n0), "b1", 0, e97Var);
            d9bVar.setRoundRadius(pl.M(9.0f));
            d9bVar.setScaleX(0.96f);
            d9bVar.setScaleY(0.96f);
        } else {
            e97Var = e97Var3;
            f = 1.0f;
            if (chatFull.chat_photo.sizes.size() <= 0) {
                e97Var2 = e97Var;
                z8bVar = z8bVar3;
                TLRPC.Chat M0 = kh7.s1(nic.t0).M0(Long.valueOf(chatFull.id));
                pc0Var.p(M0);
                d9bVar.g(M0, pc0Var);
                d9bVar.setRoundRadius(pl.M(46.0f) >> 1);
                d9bVar.setScaleX(1.0f);
                d9bVar.setScaleY(1.0f);
                if (e97Var2.x4()) {
                    d9bVar.setScaleX(f);
                    d9bVar.setScaleY(f);
                    d9bVar.setRoundRadius(pl.M(46.0f) >> 1);
                }
                if (!e97Var2.J3()) {
                    charSequence = tg4.q(e97Var2.z1(true).trim(), ", ", e97Var2.x1(true).trim());
                } else if (e97Var2.x4()) {
                    charSequence = ag6.M0(2131744333, null);
                } else {
                    charSequence = e97Var2.z;
                    if (charSequence == null) {
                        charSequence = e97Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                f9bVar.b.k(pl.L3(pl.L2(spannableStringBuilder), null));
                f9bVar.c.setText(String.format(ag6.J0(z8bVar.d(), "Views"), pl.p0(z8bVar.d(), 0)));
                z8bVar2 = z8bVar;
                Date date = new Date((z8bVar2.b != null ? 0L : r6.k.date) * 1000);
                f9bVar.e.setText(ag6.a0(null, null, 2131742282, ag6.D0().B0().format(date), ag6.D0().o0().format(date)));
                textView2.setText(pl.p0(z8bVar2.a(), 0));
                textView.setText(pl.p0(z8bVar2.c(), 0));
                textView2.setVisibility(z8bVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(z8bVar2.c() == 0 ? 8 : 0);
                f9bVar.invalidate();
                if (z8bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
                    f9bVar.setImageViewAction(null);
                    return;
                } else {
                    f9bVar.setImageViewAction(new o39(this, z8bVar2, (byte) 24));
                    return;
                }
            }
            d9bVar.o(lr5.i(chatFull.chat_photo.sizes.get(0), chatFull.chat_photo), "50_50", null, null, f9bVar.x);
            d9bVar.setRoundRadius(pl.M(46.0f) >> 1);
            d9bVar.setScaleX(0.96f);
            d9bVar.setScaleY(0.96f);
        }
        z8bVar = z8bVar3;
        e97Var2 = e97Var;
        if (e97Var2.x4()) {
        }
        if (!e97Var2.J3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        f9bVar.b.k(pl.L3(pl.L2(spannableStringBuilder2), null));
        f9bVar.c.setText(String.format(ag6.J0(z8bVar.d(), "Views"), pl.p0(z8bVar.d(), 0)));
        z8bVar2 = z8bVar;
        Date date2 = new Date((z8bVar2.b != null ? 0L : r6.k.date) * 1000);
        f9bVar.e.setText(ag6.a0(null, null, 2131742282, ag6.D0().B0().format(date2), ag6.D0().o0().format(date2)));
        textView2.setText(pl.p0(z8bVar2.a(), 0));
        textView.setText(pl.p0(z8bVar2.c(), 0));
        textView2.setVisibility(z8bVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(z8bVar2.c() == 0 ? 8 : 0);
        f9bVar.invalidate();
        if (z8bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        c9b c9bVar = this.e0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) c9bVar).currentAccount;
            View e8bVar = new e8b(c9bVar, context, i2, i, c9bVar.a0);
            e8bVar.setWillNotDraw(false);
            view = e8bVar;
        } else if (i == 9) {
            View f8bVar = new f8b(viewGroup.getContext(), c9bVar.a, c9bVar.getResourceProvider());
            f8bVar.setWillNotDraw(false);
            view = f8bVar;
        } else if (i == 11) {
            view = new ff6(viewGroup.getContext());
        } else if (i == 12) {
            view = new x44(viewGroup.getContext(), pl.M(15.0f));
        } else if (i == 13) {
            View g8bVar = new g8b(viewGroup.getContext(), null);
            g8bVar.setWillNotDraw(false);
            g8bVar.setPadding(g8bVar.getPaddingLeft(), pl.M(16.0f), g8bVar.getRight(), pl.M(16.0f));
            view = g8bVar;
        } else if (i == 14) {
            view = new w8b(viewGroup.getContext(), c9bVar.c0 ? 2 : 4);
        } else if (i == 15) {
            tn6 tn6Var = new tn6(viewGroup.getContext());
            tn6Var.a(lvb.v6, lvb.u6);
            view = tn6Var;
        } else {
            view = new mja(viewGroup.getContext(), 0, 0);
        }
        return wx6.h(view, view, -1, -2);
    }
}
