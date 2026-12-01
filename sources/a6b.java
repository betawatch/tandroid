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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class a6b extends sb9 {
    public int d;
    public int d0;
    public final /* synthetic */ v6b e0;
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
    public final qs b0 = new qs(0);
    public final qs c0 = new qs(0);

    public a6b(v6b v6bVar) {
        this.e0 = v6bVar;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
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
        qs qsVar = this.c0;
        qsVar.clear();
        qs qsVar2 = this.b0;
        qsVar2.clear();
        v6b v6bVar = this.e0;
        ArrayList arrayList = v6bVar.z0;
        ArrayList arrayList2 = v6bVar.Q;
        ArrayList arrayList3 = v6bVar.R;
        ArrayList arrayList4 = v6bVar.P;
        if (v6bVar.c0) {
            if (v6bVar.H != null) {
                int i = this.d0;
                this.c = i;
                this.d0 = i + 2;
                this.d = i + 1;
            }
            h6b h6bVar = v6bVar.d;
            if (h6bVar != null && !h6bVar.l) {
                int i2 = this.d0;
                if (i2 > 0) {
                    this.d0 = i2 + 1;
                    qsVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.d0;
                this.d0 = i3 + 1;
                this.e = i3;
            }
            h6b h6bVar2 = v6bVar.I;
            if (h6bVar2 != null && !h6bVar2.l) {
                int i4 = this.d0;
                if (i4 > 0) {
                    this.d0 = i4 + 1;
                    qsVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.L = i5;
            }
            h6b h6bVar3 = v6bVar.J;
            if (h6bVar3 != null && !h6bVar3.l && !h6bVar3.a) {
                int i6 = this.d0;
                if (i6 > 0) {
                    this.d0 = i6 + 1;
                    qsVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.d0;
                this.d0 = i7 + 1;
                this.M = i7;
            }
            h6b h6bVar4 = v6bVar.K;
            if (h6bVar4 != null && !h6bVar4.l && !h6bVar4.a) {
                int i8 = this.d0;
                if (i8 > 0) {
                    this.d0 = i8 + 1;
                    qsVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.d0;
                this.d0 = i9 + 1;
                this.N = i9;
            }
            h6b h6bVar5 = v6bVar.L;
            if (h6bVar5 != null && !h6bVar5.l && !h6bVar5.a) {
                int i10 = this.d0;
                if (i10 > 0) {
                    this.d0 = i10 + 1;
                    qsVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.d0;
                this.d0 = i11 + 1;
                this.O = i11;
            }
            h6b h6bVar6 = v6bVar.M;
            if (h6bVar6 != null && !h6bVar6.l && !h6bVar6.a) {
                int i12 = this.d0;
                if (i12 > 0) {
                    this.d0 = i12 + 1;
                    qsVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.d0;
                this.d0 = i13 + 1;
                this.P = i13;
            }
            h6b h6bVar7 = v6bVar.e;
            if (h6bVar7 != null && !h6bVar7.l && !h6bVar7.a) {
                int i14 = this.d0;
                if (i14 > 0) {
                    this.d0 = i14 + 1;
                    qsVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.d0;
                this.d0 = i15 + 1;
                this.n = i15;
            }
            h6b h6bVar8 = v6bVar.N;
            if (h6bVar8 != null && !h6bVar8.l && !h6bVar8.a) {
                int i16 = this.d0;
                if (i16 > 0) {
                    this.d0 = i16 + 1;
                    qsVar2.add(Integer.valueOf(i16));
                }
                int i17 = this.d0;
                this.d0 = i17 + 1;
                this.Q = i17;
            }
            if (arrayList4.size() > 0) {
                int i18 = this.d0;
                if (i18 > 0) {
                    this.d0 = i18 + 1;
                    qsVar2.add(Integer.valueOf(i18));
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
                int size3 = v6bVar.O.size();
                int i21 = this.d0;
                if (size2 != size3) {
                    this.d0 = i21 + 1;
                    this.a0 = i21;
                } else {
                    this.d0 = i21 + 1;
                    qsVar.add(Integer.valueOf(i21));
                }
            }
            if (arrayList3.size() > 0) {
                int i22 = this.d0;
                if (i22 > 0) {
                    this.d0 = i22 + 1;
                    qsVar2.add(Integer.valueOf(i22));
                }
                int i23 = this.d0;
                int i24 = i23 + 1;
                this.U = i23;
                this.d0 = i23 + 2;
                this.V = i24;
                int size4 = arrayList3.size() + i24;
                this.W = size4 - 1;
                this.d0 = size4 + 1;
                qsVar.add(Integer.valueOf(size4));
            }
            if (arrayList2.size() > 0) {
                int i25 = this.d0;
                if (i25 > 0) {
                    this.d0 = i25 + 1;
                    qsVar2.add(Integer.valueOf(i25));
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
                qsVar.add(Integer.valueOf(i28));
                int i29 = this.d0;
                this.d0 = i29 + 1;
                qsVar2.add(Integer.valueOf(i29));
                return;
            }
            return;
        }
        if (v6bVar.f != null) {
            int i30 = this.d0;
            this.c = i30;
            this.d0 = i30 + 2;
            this.d = i30 + 1;
        }
        h6b h6bVar9 = v6bVar.d;
        if (h6bVar9 != null && !h6bVar9.l) {
            int i31 = this.d0;
            if (i31 > 0) {
                this.d0 = i31 + 1;
                qsVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.d0;
            this.d0 = i32 + 1;
            this.e = i32;
        }
        h6b h6bVar10 = v6bVar.h;
        if (h6bVar10 != null && !h6bVar10.l) {
            int i33 = this.d0;
            if (i33 > 0) {
                this.d0 = i33 + 1;
                qsVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.d0;
            this.d0 = i34 + 1;
            this.h = i34;
        }
        h6b h6bVar11 = v6bVar.y;
        if (h6bVar11 != null && !h6bVar11.l) {
            int i35 = this.d0;
            if (i35 > 0) {
                this.d0 = i35 + 1;
                qsVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.d0;
            this.d0 = i36 + 1;
            this.E = i36;
        }
        h6b h6bVar12 = v6bVar.e;
        if (h6bVar12 != null && !h6bVar12.l) {
            int i37 = this.d0;
            if (i37 > 0) {
                this.d0 = i37 + 1;
                qsVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.d0;
            this.d0 = i38 + 1;
            this.n = i38;
        }
        h6b h6bVar13 = v6bVar.s;
        if (h6bVar13 != null && !h6bVar13.l) {
            int i39 = this.d0;
            if (i39 > 0) {
                this.d0 = i39 + 1;
                qsVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.d0;
            this.d0 = i40 + 1;
            this.w = i40;
        }
        h6b h6bVar14 = v6bVar.w;
        if (h6bVar14 != null && !h6bVar14.l) {
            int i41 = this.d0;
            if (i41 > 0) {
                this.d0 = i41 + 1;
                qsVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.d0;
            this.d0 = i42 + 1;
            this.x = i42;
        }
        h6b h6bVar15 = v6bVar.x;
        if (h6bVar15 != null && !h6bVar15.l) {
            int i43 = this.d0;
            if (i43 > 0) {
                this.d0 = i43 + 1;
                qsVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.d0;
            this.d0 = i44 + 1;
            this.y = i44;
        }
        h6b h6bVar16 = v6bVar.n;
        if (h6bVar16 != null && !h6bVar16.l) {
            int i45 = this.d0;
            if (i45 > 0) {
                this.d0 = i45 + 1;
                qsVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.d0;
            this.d0 = i46 + 1;
            this.r = i46;
        }
        h6b h6bVar17 = v6bVar.r;
        if (h6bVar17 != null && !h6bVar17.k && !h6bVar17.a) {
            int i47 = this.d0;
            if (i47 > 0) {
                this.d0 = i47 + 1;
                qsVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.d0;
            this.d0 = i48 + 1;
            this.s = i48;
        }
        h6b h6bVar18 = v6bVar.E;
        if (h6bVar18 != null && !h6bVar18.l && !h6bVar18.a) {
            int i49 = this.d0;
            if (i49 > 0) {
                this.d0 = i49 + 1;
                qsVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.d0;
            this.d0 = i50 + 1;
            this.F = i50;
        }
        h6b h6bVar19 = v6bVar.F;
        if (h6bVar19 != null && !h6bVar19.l && !h6bVar19.a) {
            int i51 = this.d0;
            if (i51 > 0) {
                this.d0 = i51 + 1;
                qsVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.d0;
            this.d0 = i52 + 1;
            this.G = i52;
        }
        h6b h6bVar20 = v6bVar.G;
        if (h6bVar20 != null && !h6bVar20.l && !h6bVar20.a) {
            int i53 = this.d0;
            if (i53 > 0) {
                this.d0 = i53 + 1;
                qsVar2.add(Integer.valueOf(i53));
            }
            int i54 = this.d0;
            this.d0 = i54 + 1;
            this.H = i54;
        }
        int i55 = this.d0;
        this.d0 = i55 + 1;
        qsVar2.add(Integer.valueOf(i55));
        if (arrayList.size() > 0) {
            int i56 = this.d0;
            int i57 = i56 + 1;
            this.I = i56;
            this.d0 = i56 + 2;
            this.J = i57;
            int size6 = arrayList.size() + i57;
            this.K = size6 - 1;
            this.d0 = size6;
            int size7 = v6bVar.w0.size();
            int size8 = v6bVar.v0.size();
            int i58 = this.d0;
            if (size7 != size8) {
                this.d0 = i58 + 1;
                this.f = i58;
            } else {
                this.d0 = i58 + 1;
                qsVar.add(Integer.valueOf(i58));
            }
            int i59 = this.d0;
            this.d0 = i59 + 1;
            qsVar2.add(Integer.valueOf(i59));
        }
    }

    @Override // bc9
    public final int b() {
        return this.d0;
    }

    @Override // bc9
    public final long c(int i) {
        if (i >= this.J && i < this.K) {
            return ((s6b) this.e0.z0.get(i - r0)).b();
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

    @Override // bc9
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
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        a87 a87Var;
        float f;
        a87 a87Var2;
        s6b s6bVar;
        CharSequence charSequence;
        s6b s6bVar2;
        View view = yc9Var.a;
        v6b v6bVar = this.e0;
        ArrayList arrayList = v6bVar.z0;
        ArrayList arrayList2 = v6bVar.P;
        boolean z = v6bVar.c0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((g6b) view).e(this.e == i ? v6bVar.d : this.h == i ? v6bVar.h : this.r == i ? v6bVar.n : this.w == i ? v6bVar.s : this.x == i ? v6bVar.w : this.s == i ? v6bVar.r : this.n == i ? v6bVar.e : this.E == i ? v6bVar.y : this.F == i ? v6bVar.E : this.G == i ? v6bVar.F : this.H == i ? v6bVar.G : this.L == i ? v6bVar.I : this.M == i ? v6bVar.J : this.N == i ? v6bVar.K : this.O == i ? v6bVar.L : this.P == i ? v6bVar.M : this.Q == i ? v6bVar.N : v6bVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                el1 el1Var = (el1) view;
                el1Var.c(true);
                el1Var.b(v6bVar.g0, v6bVar.f0);
                el1Var.setPadding(0, gl.M(16.0f), 0, gl.M(16.0f));
                if (i == this.c) {
                    el1Var.setTitle(ve6.M0(2131744544, "StatisticOverview"));
                    return;
                }
                if (i == this.U) {
                    el1Var.setTitle(ve6.M0(2131743681, "TopAdmins"));
                    return;
                }
                if (i == this.X) {
                    el1Var.setTitle(ve6.M0(2131743678, "TopInviters"));
                    return;
                } else {
                    if (i == this.R) {
                        el1Var.setTitle(ve6.M0(2131743677, "TopMembers"));
                        return;
                    }
                    el1Var.c(false);
                    el1Var.setPadding(gl.M(2.0f), gl.M(15.0f), gl.M(2.0f), gl.M(6.0f));
                    el1Var.setTitle(ve6.M0(2131746084, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((pm6) view).b(R.drawable.arrow_more, 5, ve6.G(v6bVar.O.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            p6b p6bVar = (p6b) view;
            if (z) {
                p6bVar.setData(v6bVar.H);
                return;
            }
            q6b q6bVar = v6bVar.f;
            TextView[] textViewArr = p6bVar.a;
            TextView[] textViewArr2 = p6bVar.c;
            TextView[] textViewArr3 = p6bVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(q6bVar.b);
                        textViewArr3[i2].setText(q6bVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(q6bVar.d ? ctb.x6 : ctb.p7));
                        textViewArr2[i2].setText(q6bVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(q6bVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(q6bVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(q6bVar.f);
                        textViewArr3[i2].setText(q6bVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(q6bVar.h ? ctb.x6 : ctb.p7));
                        textViewArr2[i2].setText(q6bVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(q6bVar.z);
                        textViewArr3[i2].setText(q6bVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(q6bVar.B ? ctb.x6 : ctb.p7));
                        textViewArr2[i2].setText(q6bVar.y);
                        if (!q6bVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(q6bVar.j);
                        textViewArr3[i2].setText(q6bVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(q6bVar.l ? ctb.x6 : ctb.p7));
                        textViewArr2[i2].setText(q6bVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(q6bVar.E);
                        textViewArr3[i2].setText(q6bVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(q6bVar.G ? ctb.x6 : ctb.p7));
                        textViewArr2[i2].setText(q6bVar.D);
                        if (!q6bVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(q6bVar.p);
                        textViewArr3[i2].setText(q6bVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(q6bVar.r ? ctb.x6 : ctb.p7));
                        textViewArr2[i2].setText(q6bVar.o);
                        if (!q6bVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(q6bVar.u);
                        textViewArr3[i2].setText(q6bVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(q6bVar.w ? ctb.x6 : ctb.p7));
                        textViewArr2[i2].setText(q6bVar.t);
                        if (!q6bVar.x) {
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
            for (int i4 = 0; i4 < p6bVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) p6bVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            p6bVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.V;
            if (i >= i5 && i <= this.W) {
                ((y6b) view).setData((o6b) v6bVar.R.get(i - i5));
                return;
            }
            int i6 = this.S;
            if (i >= i6 && i <= this.T) {
                ((y6b) view).setData((o6b) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.Y;
            if (i < i7 || i > this.Z) {
                return;
            }
            ((y6b) view).setData((o6b) v6bVar.Q.get(i - i7));
            return;
        }
        int i8 = i - this.J;
        s6b s6bVar3 = (s6b) arrayList.get(i8);
        y6b y6bVar = (y6b) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = y6bVar.f;
        TextView textView2 = y6bVar.d;
        bc0 bc0Var = y6bVar.n;
        TLRPC.ChatFull chatFull = y6bVar.x;
        w6b w6bVar = y6bVar.a;
        y6bVar.w = s6bVar3;
        y6bVar.y = !z2;
        a87 a87Var3 = s6bVar3.b;
        ArrayList arrayList3 = a87Var3.p0;
        if (arrayList3 != null) {
            a87Var = a87Var3;
            f = 1.0f;
            w6bVar.j(jq5.f(vd4.x(arrayList3, gl.Z0(false), false, null, false), a87Var3.n0), "50_50", jq5.f(vd4.x(a87Var3.p0, 50, false, null, false), a87Var3.n0), "b1", 0, a87Var);
            w6bVar.setRoundRadius(gl.M(9.0f));
            w6bVar.setScaleX(0.96f);
            w6bVar.setScaleY(0.96f);
        } else {
            a87Var = a87Var3;
            f = 1.0f;
            if (chatFull.chat_photo.sizes.size() <= 0) {
                a87Var2 = a87Var;
                s6bVar = s6bVar3;
                TLRPC.Chat M0 = fg7.s1(bgc.t0).M0(Long.valueOf(chatFull.id));
                bc0Var.p(M0);
                w6bVar.g(M0, bc0Var);
                w6bVar.setRoundRadius(gl.M(46.0f) >> 1);
                w6bVar.setScaleX(1.0f);
                w6bVar.setScaleY(1.0f);
                if (a87Var2.w4()) {
                    w6bVar.setScaleX(f);
                    w6bVar.setScaleY(f);
                    w6bVar.setRoundRadius(gl.M(46.0f) >> 1);
                }
                if (!a87Var2.I3()) {
                    charSequence = of4.q(a87Var2.y1(true).trim(), ", ", a87Var2.w1(true).trim());
                } else if (a87Var2.w4()) {
                    charSequence = ve6.M0(2131744384, null);
                } else {
                    charSequence = a87Var2.z;
                    if (charSequence == null) {
                        charSequence = a87Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                y6bVar.b.k(gl.K3(gl.K2(spannableStringBuilder), null));
                y6bVar.c.setText(String.format(ve6.J0(s6bVar.d(), "Views"), gl.p0(s6bVar.d(), 0)));
                s6bVar2 = s6bVar;
                Date date = new Date((s6bVar2.b != null ? 0L : r6.k.date) * 1000);
                y6bVar.e.setText(ve6.a0(null, null, 2131742333, ve6.D0().B0().format(date), ve6.D0().o0().format(date)));
                textView2.setText(gl.p0(s6bVar2.a(), 0));
                textView.setText(gl.p0(s6bVar2.c(), 0));
                textView2.setVisibility(s6bVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(s6bVar2.c() == 0 ? 8 : 0);
                y6bVar.invalidate();
                if (s6bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
                    y6bVar.setImageViewAction(null);
                    return;
                } else {
                    y6bVar.setImageViewAction(new e29(this, s6bVar2, (byte) 23));
                    return;
                }
            }
            w6bVar.o(jq5.i(chatFull.chat_photo.sizes.get(0), chatFull.chat_photo), "50_50", null, null, y6bVar.x);
            w6bVar.setRoundRadius(gl.M(46.0f) >> 1);
            w6bVar.setScaleX(0.96f);
            w6bVar.setScaleY(0.96f);
        }
        s6bVar = s6bVar3;
        a87Var2 = a87Var;
        if (a87Var2.w4()) {
        }
        if (!a87Var2.I3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        y6bVar.b.k(gl.K3(gl.K2(spannableStringBuilder2), null));
        y6bVar.c.setText(String.format(ve6.J0(s6bVar.d(), "Views"), gl.p0(s6bVar.d(), 0)));
        s6bVar2 = s6bVar;
        Date date2 = new Date((s6bVar2.b != null ? 0L : r6.k.date) * 1000);
        y6bVar.e.setText(ve6.a0(null, null, 2131742333, ve6.D0().B0().format(date2), ve6.D0().o0().format(date2)));
        textView2.setText(gl.p0(s6bVar2.a(), 0));
        textView.setText(gl.p0(s6bVar2.c(), 0));
        textView2.setVisibility(s6bVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(s6bVar2.c() == 0 ? 8 : 0);
        y6bVar.invalidate();
        if (s6bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        v6b v6bVar = this.e0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) v6bVar).currentAccount;
            View x5bVar = new x5b(v6bVar, context, i2, i, v6bVar.a0);
            x5bVar.setWillNotDraw(false);
            view = x5bVar;
        } else if (i == 9) {
            View y5bVar = new y5b(viewGroup.getContext(), v6bVar.a, v6bVar.getResourceProvider());
            y5bVar.setWillNotDraw(false);
            view = y5bVar;
        } else if (i == 11) {
            view = new ae6(viewGroup.getContext());
        } else if (i == 12) {
            view = new c44(viewGroup.getContext(), gl.M(15.0f));
        } else if (i == 13) {
            View z5bVar = new z5b(viewGroup.getContext(), null);
            z5bVar.setWillNotDraw(false);
            z5bVar.setPadding(z5bVar.getPaddingLeft(), gl.M(16.0f), z5bVar.getRight(), gl.M(16.0f));
            view = z5bVar;
        } else if (i == 14) {
            view = new p6b(viewGroup.getContext(), v6bVar.c0 ? 2 : 4);
        } else if (i == 15) {
            pm6 pm6Var = new pm6(viewGroup.getContext());
            pm6Var.a(ctb.v6, ctb.u6);
            view = pm6Var;
        } else {
            view = new oha(viewGroup.getContext(), 0, 0);
        }
        return sw6.h(view, view, -1, -2);
    }
}
