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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class h9b extends xe9 {
    public int d;
    public int d0;
    public final /* synthetic */ cab e0;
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

    public h9b(cab cabVar) {
        this.e0 = cabVar;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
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
        cab cabVar = this.e0;
        ArrayList arrayList = cabVar.z0;
        ArrayList arrayList2 = cabVar.Q;
        ArrayList arrayList3 = cabVar.R;
        ArrayList arrayList4 = cabVar.P;
        if (cabVar.c0) {
            if (cabVar.H != null) {
                int i = this.d0;
                this.c = i;
                this.d0 = i + 2;
                this.d = i + 1;
            }
            o9b o9bVar = cabVar.d;
            if (o9bVar != null && !o9bVar.l) {
                int i2 = this.d0;
                if (i2 > 0) {
                    this.d0 = i2 + 1;
                    qtVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.d0;
                this.d0 = i3 + 1;
                this.e = i3;
            }
            o9b o9bVar2 = cabVar.I;
            if (o9bVar2 != null && !o9bVar2.l) {
                int i4 = this.d0;
                if (i4 > 0) {
                    this.d0 = i4 + 1;
                    qtVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.L = i5;
            }
            o9b o9bVar3 = cabVar.J;
            if (o9bVar3 != null && !o9bVar3.l && !o9bVar3.a) {
                int i6 = this.d0;
                if (i6 > 0) {
                    this.d0 = i6 + 1;
                    qtVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.d0;
                this.d0 = i7 + 1;
                this.M = i7;
            }
            o9b o9bVar4 = cabVar.K;
            if (o9bVar4 != null && !o9bVar4.l && !o9bVar4.a) {
                int i8 = this.d0;
                if (i8 > 0) {
                    this.d0 = i8 + 1;
                    qtVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.d0;
                this.d0 = i9 + 1;
                this.N = i9;
            }
            o9b o9bVar5 = cabVar.L;
            if (o9bVar5 != null && !o9bVar5.l && !o9bVar5.a) {
                int i10 = this.d0;
                if (i10 > 0) {
                    this.d0 = i10 + 1;
                    qtVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.d0;
                this.d0 = i11 + 1;
                this.O = i11;
            }
            o9b o9bVar6 = cabVar.M;
            if (o9bVar6 != null && !o9bVar6.l && !o9bVar6.a) {
                int i12 = this.d0;
                if (i12 > 0) {
                    this.d0 = i12 + 1;
                    qtVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.d0;
                this.d0 = i13 + 1;
                this.P = i13;
            }
            o9b o9bVar7 = cabVar.e;
            if (o9bVar7 != null && !o9bVar7.l && !o9bVar7.a) {
                int i14 = this.d0;
                if (i14 > 0) {
                    this.d0 = i14 + 1;
                    qtVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.d0;
                this.d0 = i15 + 1;
                this.n = i15;
            }
            o9b o9bVar8 = cabVar.N;
            if (o9bVar8 != null && !o9bVar8.l && !o9bVar8.a) {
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
                int size3 = cabVar.O.size();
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
        if (cabVar.f != null) {
            int i30 = this.d0;
            this.c = i30;
            this.d0 = i30 + 2;
            this.d = i30 + 1;
        }
        o9b o9bVar9 = cabVar.d;
        if (o9bVar9 != null && !o9bVar9.l) {
            int i31 = this.d0;
            if (i31 > 0) {
                this.d0 = i31 + 1;
                qtVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.d0;
            this.d0 = i32 + 1;
            this.e = i32;
        }
        o9b o9bVar10 = cabVar.h;
        if (o9bVar10 != null && !o9bVar10.l) {
            int i33 = this.d0;
            if (i33 > 0) {
                this.d0 = i33 + 1;
                qtVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.d0;
            this.d0 = i34 + 1;
            this.h = i34;
        }
        o9b o9bVar11 = cabVar.y;
        if (o9bVar11 != null && !o9bVar11.l) {
            int i35 = this.d0;
            if (i35 > 0) {
                this.d0 = i35 + 1;
                qtVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.d0;
            this.d0 = i36 + 1;
            this.E = i36;
        }
        o9b o9bVar12 = cabVar.e;
        if (o9bVar12 != null && !o9bVar12.l) {
            int i37 = this.d0;
            if (i37 > 0) {
                this.d0 = i37 + 1;
                qtVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.d0;
            this.d0 = i38 + 1;
            this.n = i38;
        }
        o9b o9bVar13 = cabVar.s;
        if (o9bVar13 != null && !o9bVar13.l) {
            int i39 = this.d0;
            if (i39 > 0) {
                this.d0 = i39 + 1;
                qtVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.d0;
            this.d0 = i40 + 1;
            this.w = i40;
        }
        o9b o9bVar14 = cabVar.w;
        if (o9bVar14 != null && !o9bVar14.l) {
            int i41 = this.d0;
            if (i41 > 0) {
                this.d0 = i41 + 1;
                qtVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.d0;
            this.d0 = i42 + 1;
            this.x = i42;
        }
        o9b o9bVar15 = cabVar.x;
        if (o9bVar15 != null && !o9bVar15.l) {
            int i43 = this.d0;
            if (i43 > 0) {
                this.d0 = i43 + 1;
                qtVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.d0;
            this.d0 = i44 + 1;
            this.y = i44;
        }
        o9b o9bVar16 = cabVar.n;
        if (o9bVar16 != null && !o9bVar16.l) {
            int i45 = this.d0;
            if (i45 > 0) {
                this.d0 = i45 + 1;
                qtVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.d0;
            this.d0 = i46 + 1;
            this.r = i46;
        }
        o9b o9bVar17 = cabVar.r;
        if (o9bVar17 != null && !o9bVar17.k && !o9bVar17.a) {
            int i47 = this.d0;
            if (i47 > 0) {
                this.d0 = i47 + 1;
                qtVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.d0;
            this.d0 = i48 + 1;
            this.s = i48;
        }
        o9b o9bVar18 = cabVar.E;
        if (o9bVar18 != null && !o9bVar18.l && !o9bVar18.a) {
            int i49 = this.d0;
            if (i49 > 0) {
                this.d0 = i49 + 1;
                qtVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.d0;
            this.d0 = i50 + 1;
            this.F = i50;
        }
        o9b o9bVar19 = cabVar.F;
        if (o9bVar19 != null && !o9bVar19.l && !o9bVar19.a) {
            int i51 = this.d0;
            if (i51 > 0) {
                this.d0 = i51 + 1;
                qtVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.d0;
            this.d0 = i52 + 1;
            this.G = i52;
        }
        o9b o9bVar20 = cabVar.G;
        if (o9bVar20 != null && !o9bVar20.l && !o9bVar20.a) {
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
            int size7 = cabVar.w0.size();
            int size8 = cabVar.v0.size();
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

    @Override // df9
    public final int b() {
        return this.d0;
    }

    @Override // df9
    public final long c(int i) {
        if (i >= this.J && i < this.K) {
            return ((z9b) this.e0.z0.get(i - r0)).b();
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

    @Override // df9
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
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        ca7 ca7Var;
        float f;
        ca7 ca7Var2;
        z9b z9bVar;
        CharSequence charSequence;
        z9b z9bVar2;
        View view = zf9Var.a;
        cab cabVar = this.e0;
        ArrayList arrayList = cabVar.z0;
        ArrayList arrayList2 = cabVar.P;
        boolean z = cabVar.c0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((n9b) view).e(this.e == i ? cabVar.d : this.h == i ? cabVar.h : this.r == i ? cabVar.n : this.w == i ? cabVar.s : this.x == i ? cabVar.w : this.s == i ? cabVar.r : this.n == i ? cabVar.e : this.E == i ? cabVar.y : this.F == i ? cabVar.E : this.G == i ? cabVar.F : this.H == i ? cabVar.G : this.L == i ? cabVar.I : this.M == i ? cabVar.J : this.N == i ? cabVar.K : this.O == i ? cabVar.L : this.P == i ? cabVar.M : this.Q == i ? cabVar.N : cabVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                zl1 zl1Var = (zl1) view;
                zl1Var.c(true);
                zl1Var.b(cabVar.g0, cabVar.f0);
                zl1Var.setPadding(0, am.M(16.0f), 0, am.M(16.0f));
                if (i == this.c) {
                    zl1Var.setTitle(jh6.M0(2131744471, "StatisticOverview"));
                    return;
                }
                if (i == this.U) {
                    zl1Var.setTitle(jh6.M0(2131743608, "TopAdmins"));
                    return;
                }
                if (i == this.X) {
                    zl1Var.setTitle(jh6.M0(2131743605, "TopInviters"));
                    return;
                } else {
                    if (i == this.R) {
                        zl1Var.setTitle(jh6.M0(2131743604, "TopMembers"));
                        return;
                    }
                    zl1Var.c(false);
                    zl1Var.setPadding(am.M(2.0f), am.M(15.0f), am.M(2.0f), am.M(6.0f));
                    zl1Var.setTitle(jh6.M0(2131746023, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((fp6) view).b(R.drawable.arrow_more, 5, jh6.G(cabVar.O.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            w9b w9bVar = (w9b) view;
            if (z) {
                w9bVar.setData(cabVar.H);
                return;
            }
            x9b x9bVar = cabVar.f;
            TextView[] textViewArr = w9bVar.a;
            TextView[] textViewArr2 = w9bVar.c;
            TextView[] textViewArr3 = w9bVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(x9bVar.b);
                        textViewArr3[i2].setText(x9bVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(x9bVar.d ? jwb.x6 : jwb.p7));
                        textViewArr2[i2].setText(x9bVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(x9bVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(x9bVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(x9bVar.f);
                        textViewArr3[i2].setText(x9bVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(x9bVar.h ? jwb.x6 : jwb.p7));
                        textViewArr2[i2].setText(x9bVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(x9bVar.z);
                        textViewArr3[i2].setText(x9bVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(x9bVar.B ? jwb.x6 : jwb.p7));
                        textViewArr2[i2].setText(x9bVar.y);
                        if (!x9bVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(x9bVar.j);
                        textViewArr3[i2].setText(x9bVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(x9bVar.l ? jwb.x6 : jwb.p7));
                        textViewArr2[i2].setText(x9bVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(x9bVar.E);
                        textViewArr3[i2].setText(x9bVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(x9bVar.G ? jwb.x6 : jwb.p7));
                        textViewArr2[i2].setText(x9bVar.D);
                        if (!x9bVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(x9bVar.p);
                        textViewArr3[i2].setText(x9bVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(x9bVar.r ? jwb.x6 : jwb.p7));
                        textViewArr2[i2].setText(x9bVar.o);
                        if (!x9bVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(x9bVar.u);
                        textViewArr3[i2].setText(x9bVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(x9bVar.w ? jwb.x6 : jwb.p7));
                        textViewArr2[i2].setText(x9bVar.t);
                        if (!x9bVar.x) {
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
            for (int i4 = 0; i4 < w9bVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) w9bVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            w9bVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.V;
            if (i >= i5 && i <= this.W) {
                ((fab) view).setData((v9b) cabVar.R.get(i - i5));
                return;
            }
            int i6 = this.S;
            if (i >= i6 && i <= this.T) {
                ((fab) view).setData((v9b) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.Y;
            if (i < i7 || i > this.Z) {
                return;
            }
            ((fab) view).setData((v9b) cabVar.Q.get(i - i7));
            return;
        }
        int i8 = i - this.J;
        z9b z9bVar3 = (z9b) arrayList.get(i8);
        fab fabVar = (fab) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = fabVar.f;
        TextView textView2 = fabVar.d;
        zc0 zc0Var = fabVar.n;
        TLRPC.ChatFull chatFull = fabVar.x;
        dab dabVar = fabVar.a;
        fabVar.w = z9bVar3;
        fabVar.y = !z2;
        ca7 ca7Var3 = z9bVar3.b;
        ArrayList arrayList3 = ca7Var3.p0;
        if (arrayList3 != null) {
            ca7Var = ca7Var3;
            f = 1.0f;
            dabVar.j(vs5.f(gf4.x(arrayList3, am.a1(false), false, null, false), ca7Var3.n0), "50_50", vs5.f(gf4.x(ca7Var3.p0, 50, false, null, false), ca7Var3.n0), "b1", 0, ca7Var);
            dabVar.setRoundRadius(am.M(9.0f));
            dabVar.setScaleX(0.96f);
            dabVar.setScaleY(0.96f);
        } else {
            ca7Var = ca7Var3;
            f = 1.0f;
            if (chatFull.chat_photo.sizes.size() <= 0) {
                ca7Var2 = ca7Var;
                z9bVar = z9bVar3;
                TLRPC.Chat M0 = li7.s1(djc.t0).M0(Long.valueOf(chatFull.id));
                zc0Var.p(M0);
                dabVar.g(M0, zc0Var);
                dabVar.setRoundRadius(am.M(46.0f) >> 1);
                dabVar.setScaleX(1.0f);
                dabVar.setScaleY(1.0f);
                if (ca7Var2.x4()) {
                    dabVar.setScaleX(f);
                    dabVar.setScaleY(f);
                    dabVar.setRoundRadius(am.M(46.0f) >> 1);
                }
                if (!ca7Var2.J3()) {
                    charSequence = ah4.p(ca7Var2.z1(true).trim(), ", ", ca7Var2.x1(true).trim());
                } else if (ca7Var2.x4()) {
                    charSequence = jh6.M0(2131744311, null);
                } else {
                    charSequence = ca7Var2.z;
                    if (charSequence == null) {
                        charSequence = ca7Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                fabVar.b.k(am.M3(am.M2(spannableStringBuilder), null));
                fabVar.c.setText(String.format(jh6.J0(z9bVar.d(), "Views"), am.p0(z9bVar.d(), 0)));
                z9bVar2 = z9bVar;
                Date date = new Date((z9bVar2.b != null ? 0L : r6.k.date) * 1000);
                fabVar.e.setText(jh6.a0(null, null, 2131742260, jh6.D0().B0().format(date), jh6.D0().o0().format(date)));
                textView2.setText(am.p0(z9bVar2.a(), 0));
                textView.setText(am.p0(z9bVar2.c(), 0));
                textView2.setVisibility(z9bVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(z9bVar2.c() == 0 ? 8 : 0);
                fabVar.invalidate();
                if (z9bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
                    fabVar.setImageViewAction(null);
                    return;
                } else {
                    fabVar.setImageViewAction(new gx8(this, z9bVar2, (byte) 25));
                    return;
                }
            }
            dabVar.o(vs5.i(chatFull.chat_photo.sizes.get(0), chatFull.chat_photo), "50_50", null, null, fabVar.x);
            dabVar.setRoundRadius(am.M(46.0f) >> 1);
            dabVar.setScaleX(0.96f);
            dabVar.setScaleY(0.96f);
        }
        z9bVar = z9bVar3;
        ca7Var2 = ca7Var;
        if (ca7Var2.x4()) {
        }
        if (!ca7Var2.J3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        fabVar.b.k(am.M3(am.M2(spannableStringBuilder2), null));
        fabVar.c.setText(String.format(jh6.J0(z9bVar.d(), "Views"), am.p0(z9bVar.d(), 0)));
        z9bVar2 = z9bVar;
        Date date2 = new Date((z9bVar2.b != null ? 0L : r6.k.date) * 1000);
        fabVar.e.setText(jh6.a0(null, null, 2131742260, jh6.D0().B0().format(date2), jh6.D0().o0().format(date2)));
        textView2.setText(am.p0(z9bVar2.a(), 0));
        textView.setText(am.p0(z9bVar2.c(), 0));
        textView2.setVisibility(z9bVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(z9bVar2.c() == 0 ? 8 : 0);
        fabVar.invalidate();
        if (z9bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View mkaVar;
        int i2;
        cab cabVar = this.e0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) cabVar).currentAccount;
            mkaVar = new e9b(cabVar, context, i2, i, cabVar.a0);
            mkaVar.setWillNotDraw(false);
        } else if (i == 9) {
            mkaVar = new f9b(viewGroup.getContext(), cabVar.a, cabVar.getResourceProvider());
            mkaVar.setWillNotDraw(false);
        } else if (i == 11) {
            mkaVar = new og6(viewGroup.getContext());
        } else if (i == 12) {
            mkaVar = new d54(viewGroup.getContext(), am.M(15.0f));
        } else if (i == 13) {
            g9b g9bVar = new g9b(viewGroup.getContext(), null);
            g9bVar.setWillNotDraw(false);
            g9bVar.setPadding(g9bVar.getPaddingLeft(), am.M(16.0f), g9bVar.getRight(), am.M(16.0f));
            mkaVar = g9bVar;
        } else if (i == 14) {
            mkaVar = new w9b(viewGroup.getContext(), cabVar.c0 ? 2 : 4);
        } else if (i == 15) {
            fp6 fp6Var = new fp6(viewGroup.getContext(), null);
            fp6Var.a(jwb.v6, jwb.u6);
            mkaVar = fp6Var;
        } else {
            mkaVar = new mka(viewGroup.getContext(), 0, 0);
        }
        return xz6.h(mkaVar, mkaVar, -1, -2);
    }
}
