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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class b6b extends tb9 {
    public int d;
    public int d0;
    public final /* synthetic */ w6b e0;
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

    public b6b(w6b w6bVar) {
        this.e0 = w6bVar;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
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
        w6b w6bVar = this.e0;
        ArrayList arrayList = w6bVar.z0;
        ArrayList arrayList2 = w6bVar.Q;
        ArrayList arrayList3 = w6bVar.R;
        ArrayList arrayList4 = w6bVar.P;
        if (w6bVar.c0) {
            if (w6bVar.H != null) {
                int i = this.d0;
                this.c = i;
                this.d0 = i + 2;
                this.d = i + 1;
            }
            i6b i6bVar = w6bVar.d;
            if (i6bVar != null && !i6bVar.l) {
                int i2 = this.d0;
                if (i2 > 0) {
                    this.d0 = i2 + 1;
                    qsVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.d0;
                this.d0 = i3 + 1;
                this.e = i3;
            }
            i6b i6bVar2 = w6bVar.I;
            if (i6bVar2 != null && !i6bVar2.l) {
                int i4 = this.d0;
                if (i4 > 0) {
                    this.d0 = i4 + 1;
                    qsVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.L = i5;
            }
            i6b i6bVar3 = w6bVar.J;
            if (i6bVar3 != null && !i6bVar3.l && !i6bVar3.a) {
                int i6 = this.d0;
                if (i6 > 0) {
                    this.d0 = i6 + 1;
                    qsVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.d0;
                this.d0 = i7 + 1;
                this.M = i7;
            }
            i6b i6bVar4 = w6bVar.K;
            if (i6bVar4 != null && !i6bVar4.l && !i6bVar4.a) {
                int i8 = this.d0;
                if (i8 > 0) {
                    this.d0 = i8 + 1;
                    qsVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.d0;
                this.d0 = i9 + 1;
                this.N = i9;
            }
            i6b i6bVar5 = w6bVar.L;
            if (i6bVar5 != null && !i6bVar5.l && !i6bVar5.a) {
                int i10 = this.d0;
                if (i10 > 0) {
                    this.d0 = i10 + 1;
                    qsVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.d0;
                this.d0 = i11 + 1;
                this.O = i11;
            }
            i6b i6bVar6 = w6bVar.M;
            if (i6bVar6 != null && !i6bVar6.l && !i6bVar6.a) {
                int i12 = this.d0;
                if (i12 > 0) {
                    this.d0 = i12 + 1;
                    qsVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.d0;
                this.d0 = i13 + 1;
                this.P = i13;
            }
            i6b i6bVar7 = w6bVar.e;
            if (i6bVar7 != null && !i6bVar7.l && !i6bVar7.a) {
                int i14 = this.d0;
                if (i14 > 0) {
                    this.d0 = i14 + 1;
                    qsVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.d0;
                this.d0 = i15 + 1;
                this.n = i15;
            }
            i6b i6bVar8 = w6bVar.N;
            if (i6bVar8 != null && !i6bVar8.l && !i6bVar8.a) {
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
                int size3 = w6bVar.O.size();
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
        if (w6bVar.f != null) {
            int i30 = this.d0;
            this.c = i30;
            this.d0 = i30 + 2;
            this.d = i30 + 1;
        }
        i6b i6bVar9 = w6bVar.d;
        if (i6bVar9 != null && !i6bVar9.l) {
            int i31 = this.d0;
            if (i31 > 0) {
                this.d0 = i31 + 1;
                qsVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.d0;
            this.d0 = i32 + 1;
            this.e = i32;
        }
        i6b i6bVar10 = w6bVar.h;
        if (i6bVar10 != null && !i6bVar10.l) {
            int i33 = this.d0;
            if (i33 > 0) {
                this.d0 = i33 + 1;
                qsVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.d0;
            this.d0 = i34 + 1;
            this.h = i34;
        }
        i6b i6bVar11 = w6bVar.y;
        if (i6bVar11 != null && !i6bVar11.l) {
            int i35 = this.d0;
            if (i35 > 0) {
                this.d0 = i35 + 1;
                qsVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.d0;
            this.d0 = i36 + 1;
            this.E = i36;
        }
        i6b i6bVar12 = w6bVar.e;
        if (i6bVar12 != null && !i6bVar12.l) {
            int i37 = this.d0;
            if (i37 > 0) {
                this.d0 = i37 + 1;
                qsVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.d0;
            this.d0 = i38 + 1;
            this.n = i38;
        }
        i6b i6bVar13 = w6bVar.s;
        if (i6bVar13 != null && !i6bVar13.l) {
            int i39 = this.d0;
            if (i39 > 0) {
                this.d0 = i39 + 1;
                qsVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.d0;
            this.d0 = i40 + 1;
            this.w = i40;
        }
        i6b i6bVar14 = w6bVar.w;
        if (i6bVar14 != null && !i6bVar14.l) {
            int i41 = this.d0;
            if (i41 > 0) {
                this.d0 = i41 + 1;
                qsVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.d0;
            this.d0 = i42 + 1;
            this.x = i42;
        }
        i6b i6bVar15 = w6bVar.x;
        if (i6bVar15 != null && !i6bVar15.l) {
            int i43 = this.d0;
            if (i43 > 0) {
                this.d0 = i43 + 1;
                qsVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.d0;
            this.d0 = i44 + 1;
            this.y = i44;
        }
        i6b i6bVar16 = w6bVar.n;
        if (i6bVar16 != null && !i6bVar16.l) {
            int i45 = this.d0;
            if (i45 > 0) {
                this.d0 = i45 + 1;
                qsVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.d0;
            this.d0 = i46 + 1;
            this.r = i46;
        }
        i6b i6bVar17 = w6bVar.r;
        if (i6bVar17 != null && !i6bVar17.k && !i6bVar17.a) {
            int i47 = this.d0;
            if (i47 > 0) {
                this.d0 = i47 + 1;
                qsVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.d0;
            this.d0 = i48 + 1;
            this.s = i48;
        }
        i6b i6bVar18 = w6bVar.E;
        if (i6bVar18 != null && !i6bVar18.l && !i6bVar18.a) {
            int i49 = this.d0;
            if (i49 > 0) {
                this.d0 = i49 + 1;
                qsVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.d0;
            this.d0 = i50 + 1;
            this.F = i50;
        }
        i6b i6bVar19 = w6bVar.F;
        if (i6bVar19 != null && !i6bVar19.l && !i6bVar19.a) {
            int i51 = this.d0;
            if (i51 > 0) {
                this.d0 = i51 + 1;
                qsVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.d0;
            this.d0 = i52 + 1;
            this.G = i52;
        }
        i6b i6bVar20 = w6bVar.G;
        if (i6bVar20 != null && !i6bVar20.l && !i6bVar20.a) {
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
            int size7 = w6bVar.w0.size();
            int size8 = w6bVar.v0.size();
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

    @Override // cc9
    public final int b() {
        return this.d0;
    }

    @Override // cc9
    public final long c(int i) {
        if (i >= this.J && i < this.K) {
            return ((t6b) this.e0.z0.get(i - r0)).b();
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

    @Override // cc9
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
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        z77 z77Var;
        float f;
        z77 z77Var2;
        t6b t6bVar;
        CharSequence charSequence;
        t6b t6bVar2;
        View view = zc9Var.a;
        w6b w6bVar = this.e0;
        ArrayList arrayList = w6bVar.z0;
        ArrayList arrayList2 = w6bVar.P;
        boolean z = w6bVar.c0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((h6b) view).e(this.e == i ? w6bVar.d : this.h == i ? w6bVar.h : this.r == i ? w6bVar.n : this.w == i ? w6bVar.s : this.x == i ? w6bVar.w : this.s == i ? w6bVar.r : this.n == i ? w6bVar.e : this.E == i ? w6bVar.y : this.F == i ? w6bVar.E : this.G == i ? w6bVar.F : this.H == i ? w6bVar.G : this.L == i ? w6bVar.I : this.M == i ? w6bVar.J : this.N == i ? w6bVar.K : this.O == i ? w6bVar.L : this.P == i ? w6bVar.M : this.Q == i ? w6bVar.N : w6bVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                el1 el1Var = (el1) view;
                el1Var.c(true);
                el1Var.b(w6bVar.g0, w6bVar.f0);
                el1Var.setPadding(0, gl.M(16.0f), 0, gl.M(16.0f));
                if (i == this.c) {
                    el1Var.setTitle(ue6.M0(2131744539, "StatisticOverview"));
                    return;
                }
                if (i == this.U) {
                    el1Var.setTitle(ue6.M0(2131743676, "TopAdmins"));
                    return;
                }
                if (i == this.X) {
                    el1Var.setTitle(ue6.M0(2131743673, "TopInviters"));
                    return;
                } else {
                    if (i == this.R) {
                        el1Var.setTitle(ue6.M0(2131743672, "TopMembers"));
                        return;
                    }
                    el1Var.c(false);
                    el1Var.setPadding(gl.M(2.0f), gl.M(15.0f), gl.M(2.0f), gl.M(6.0f));
                    el1Var.setTitle(ue6.M0(2131746079, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((om6) view).b(R.drawable.arrow_more, 5, ue6.G(w6bVar.O.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            q6b q6bVar = (q6b) view;
            if (z) {
                q6bVar.setData(w6bVar.H);
                return;
            }
            r6b r6bVar = w6bVar.f;
            TextView[] textViewArr = q6bVar.a;
            TextView[] textViewArr2 = q6bVar.c;
            TextView[] textViewArr3 = q6bVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(r6bVar.b);
                        textViewArr3[i2].setText(r6bVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(r6bVar.d ? etb.x6 : etb.p7));
                        textViewArr2[i2].setText(r6bVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(r6bVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(r6bVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(r6bVar.f);
                        textViewArr3[i2].setText(r6bVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(r6bVar.h ? etb.x6 : etb.p7));
                        textViewArr2[i2].setText(r6bVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(r6bVar.z);
                        textViewArr3[i2].setText(r6bVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(r6bVar.B ? etb.x6 : etb.p7));
                        textViewArr2[i2].setText(r6bVar.y);
                        if (!r6bVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(r6bVar.j);
                        textViewArr3[i2].setText(r6bVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(r6bVar.l ? etb.x6 : etb.p7));
                        textViewArr2[i2].setText(r6bVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(r6bVar.E);
                        textViewArr3[i2].setText(r6bVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(r6bVar.G ? etb.x6 : etb.p7));
                        textViewArr2[i2].setText(r6bVar.D);
                        if (!r6bVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(r6bVar.p);
                        textViewArr3[i2].setText(r6bVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(r6bVar.r ? etb.x6 : etb.p7));
                        textViewArr2[i2].setText(r6bVar.o);
                        if (!r6bVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(r6bVar.u);
                        textViewArr3[i2].setText(r6bVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(r6bVar.w ? etb.x6 : etb.p7));
                        textViewArr2[i2].setText(r6bVar.t);
                        if (!r6bVar.x) {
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
            for (int i4 = 0; i4 < q6bVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) q6bVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            q6bVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.V;
            if (i >= i5 && i <= this.W) {
                ((z6b) view).setData((p6b) w6bVar.R.get(i - i5));
                return;
            }
            int i6 = this.S;
            if (i >= i6 && i <= this.T) {
                ((z6b) view).setData((p6b) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.Y;
            if (i < i7 || i > this.Z) {
                return;
            }
            ((z6b) view).setData((p6b) w6bVar.Q.get(i - i7));
            return;
        }
        int i8 = i - this.J;
        t6b t6bVar3 = (t6b) arrayList.get(i8);
        z6b z6bVar = (z6b) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = z6bVar.f;
        TextView textView2 = z6bVar.d;
        bc0 bc0Var = z6bVar.n;
        TLRPC.ChatFull chatFull = z6bVar.x;
        x6b x6bVar = z6bVar.a;
        z6bVar.w = t6bVar3;
        z6bVar.y = !z2;
        z77 z77Var3 = t6bVar3.b;
        ArrayList arrayList3 = z77Var3.p0;
        if (arrayList3 != null) {
            z77Var = z77Var3;
            f = 1.0f;
            x6bVar.j(iq5.f(ud4.x(arrayList3, gl.Z0(false), false, null, false), z77Var3.n0), "50_50", iq5.f(ud4.x(z77Var3.p0, 50, false, null, false), z77Var3.n0), "b1", 0, z77Var);
            x6bVar.setRoundRadius(gl.M(9.0f));
            x6bVar.setScaleX(0.96f);
            x6bVar.setScaleY(0.96f);
        } else {
            z77Var = z77Var3;
            f = 1.0f;
            if (chatFull.chat_photo.sizes.size() <= 0) {
                z77Var2 = z77Var;
                t6bVar = t6bVar3;
                TLRPC.Chat M0 = fg7.s1(dgc.t0).M0(Long.valueOf(chatFull.id));
                bc0Var.p(M0);
                x6bVar.g(M0, bc0Var);
                x6bVar.setRoundRadius(gl.M(46.0f) >> 1);
                x6bVar.setScaleX(1.0f);
                x6bVar.setScaleY(1.0f);
                if (z77Var2.w4()) {
                    x6bVar.setScaleX(f);
                    x6bVar.setScaleY(f);
                    x6bVar.setRoundRadius(gl.M(46.0f) >> 1);
                }
                if (!z77Var2.I3()) {
                    charSequence = nf4.q(z77Var2.y1(true).trim(), ", ", z77Var2.w1(true).trim());
                } else if (z77Var2.w4()) {
                    charSequence = ue6.M0(2131744379, null);
                } else {
                    charSequence = z77Var2.z;
                    if (charSequence == null) {
                        charSequence = z77Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                z6bVar.b.k(gl.K3(gl.K2(spannableStringBuilder), null));
                z6bVar.c.setText(String.format(ue6.J0(t6bVar.d(), "Views"), gl.p0(t6bVar.d(), 0)));
                t6bVar2 = t6bVar;
                Date date = new Date((t6bVar2.b != null ? 0L : r6.k.date) * 1000);
                z6bVar.e.setText(ue6.a0(null, null, 2131742328, ue6.D0().B0().format(date), ue6.D0().o0().format(date)));
                textView2.setText(gl.p0(t6bVar2.a(), 0));
                textView.setText(gl.p0(t6bVar2.c(), 0));
                textView2.setVisibility(t6bVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(t6bVar2.c() == 0 ? 8 : 0);
                z6bVar.invalidate();
                if (t6bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
                    z6bVar.setImageViewAction(null);
                    return;
                } else {
                    z6bVar.setImageViewAction(new f29(this, t6bVar2, (byte) 23));
                    return;
                }
            }
            x6bVar.o(iq5.i(chatFull.chat_photo.sizes.get(0), chatFull.chat_photo), "50_50", null, null, z6bVar.x);
            x6bVar.setRoundRadius(gl.M(46.0f) >> 1);
            x6bVar.setScaleX(0.96f);
            x6bVar.setScaleY(0.96f);
        }
        t6bVar = t6bVar3;
        z77Var2 = z77Var;
        if (z77Var2.w4()) {
        }
        if (!z77Var2.I3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        z6bVar.b.k(gl.K3(gl.K2(spannableStringBuilder2), null));
        z6bVar.c.setText(String.format(ue6.J0(t6bVar.d(), "Views"), gl.p0(t6bVar.d(), 0)));
        t6bVar2 = t6bVar;
        Date date2 = new Date((t6bVar2.b != null ? 0L : r6.k.date) * 1000);
        z6bVar.e.setText(ue6.a0(null, null, 2131742328, ue6.D0().B0().format(date2), ue6.D0().o0().format(date2)));
        textView2.setText(gl.p0(t6bVar2.a(), 0));
        textView.setText(gl.p0(t6bVar2.c(), 0));
        textView2.setVisibility(t6bVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(t6bVar2.c() == 0 ? 8 : 0);
        z6bVar.invalidate();
        if (t6bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        w6b w6bVar = this.e0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) w6bVar).currentAccount;
            View y5bVar = new y5b(w6bVar, context, i2, i, w6bVar.a0);
            y5bVar.setWillNotDraw(false);
            view = y5bVar;
        } else if (i == 9) {
            View z5bVar = new z5b(viewGroup.getContext(), w6bVar.a, w6bVar.getResourceProvider());
            z5bVar.setWillNotDraw(false);
            view = z5bVar;
        } else if (i == 11) {
            view = new zd6(viewGroup.getContext());
        } else if (i == 12) {
            view = new b44(viewGroup.getContext(), gl.M(15.0f));
        } else if (i == 13) {
            View a6bVar = new a6b(viewGroup.getContext(), null);
            a6bVar.setWillNotDraw(false);
            a6bVar.setPadding(a6bVar.getPaddingLeft(), gl.M(16.0f), a6bVar.getRight(), gl.M(16.0f));
            view = a6bVar;
        } else if (i == 14) {
            view = new q6b(viewGroup.getContext(), w6bVar.c0 ? 2 : 4);
        } else if (i == 15) {
            om6 om6Var = new om6(viewGroup.getContext());
            om6Var.a(etb.v6, etb.u6);
            view = om6Var;
        } else {
            view = new pha(viewGroup.getContext(), 0, 0);
        }
        return rw6.h(view, view, -1, -2);
    }
}
