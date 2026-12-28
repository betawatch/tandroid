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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class f9b extends jf9 {
    public int d;
    public int g0;
    public final /* synthetic */ z9b h0;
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
    public final du e0 = new du(0);
    public final du f0 = new du(0);

    public f9b(z9b z9bVar) {
        this.h0 = z9bVar;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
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
        du duVar = this.f0;
        duVar.clear();
        du duVar2 = this.e0;
        duVar2.clear();
        z9b z9bVar = this.h0;
        ArrayList arrayList = z9bVar.C0;
        ArrayList arrayList2 = z9bVar.T;
        ArrayList arrayList3 = z9bVar.U;
        ArrayList arrayList4 = z9bVar.S;
        if (z9bVar.f0) {
            if (z9bVar.K != null) {
                int i = this.g0;
                this.c = i;
                this.g0 = i + 2;
                this.d = i + 1;
            }
            m9b m9bVar = z9bVar.d;
            if (m9bVar != null && !m9bVar.l) {
                int i2 = this.g0;
                if (i2 > 0) {
                    this.g0 = i2 + 1;
                    duVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.g0;
                this.g0 = i3 + 1;
                this.e = i3;
            }
            m9b m9bVar2 = z9bVar.L;
            if (m9bVar2 != null && !m9bVar2.l) {
                int i4 = this.g0;
                if (i4 > 0) {
                    this.g0 = i4 + 1;
                    duVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.g0;
                this.g0 = i5 + 1;
                this.O = i5;
            }
            m9b m9bVar3 = z9bVar.M;
            if (m9bVar3 != null && !m9bVar3.l && !m9bVar3.a) {
                int i6 = this.g0;
                if (i6 > 0) {
                    this.g0 = i6 + 1;
                    duVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.g0;
                this.g0 = i7 + 1;
                this.P = i7;
            }
            m9b m9bVar4 = z9bVar.N;
            if (m9bVar4 != null && !m9bVar4.l && !m9bVar4.a) {
                int i8 = this.g0;
                if (i8 > 0) {
                    this.g0 = i8 + 1;
                    duVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.g0;
                this.g0 = i9 + 1;
                this.Q = i9;
            }
            m9b m9bVar5 = z9bVar.O;
            if (m9bVar5 != null && !m9bVar5.l && !m9bVar5.a) {
                int i10 = this.g0;
                if (i10 > 0) {
                    this.g0 = i10 + 1;
                    duVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.g0;
                this.g0 = i11 + 1;
                this.R = i11;
            }
            m9b m9bVar6 = z9bVar.P;
            if (m9bVar6 != null && !m9bVar6.l && !m9bVar6.a) {
                int i12 = this.g0;
                if (i12 > 0) {
                    this.g0 = i12 + 1;
                    duVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.g0;
                this.g0 = i13 + 1;
                this.S = i13;
            }
            m9b m9bVar7 = z9bVar.e;
            if (m9bVar7 != null && !m9bVar7.l && !m9bVar7.a) {
                int i14 = this.g0;
                if (i14 > 0) {
                    this.g0 = i14 + 1;
                    duVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.g0;
                this.g0 = i15 + 1;
                this.n = i15;
            }
            m9b m9bVar8 = z9bVar.Q;
            if (m9bVar8 != null && !m9bVar8.l && !m9bVar8.a) {
                int i16 = this.g0;
                if (i16 > 0) {
                    this.g0 = i16 + 1;
                    duVar2.add(Integer.valueOf(i16));
                }
                int i17 = this.g0;
                this.g0 = i17 + 1;
                this.T = i17;
            }
            if (arrayList4.size() > 0) {
                int i18 = this.g0;
                if (i18 > 0) {
                    this.g0 = i18 + 1;
                    duVar2.add(Integer.valueOf(i18));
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
                int size3 = z9bVar.R.size();
                int i21 = this.g0;
                if (size2 != size3) {
                    this.g0 = i21 + 1;
                    this.d0 = i21;
                } else {
                    this.g0 = i21 + 1;
                    duVar.add(Integer.valueOf(i21));
                }
            }
            if (arrayList3.size() > 0) {
                int i22 = this.g0;
                if (i22 > 0) {
                    this.g0 = i22 + 1;
                    duVar2.add(Integer.valueOf(i22));
                }
                int i23 = this.g0;
                int i24 = i23 + 1;
                this.X = i23;
                this.g0 = i23 + 2;
                this.Y = i24;
                int size4 = arrayList3.size() + i24;
                this.Z = size4 - 1;
                this.g0 = size4 + 1;
                duVar.add(Integer.valueOf(size4));
            }
            if (arrayList2.size() > 0) {
                int i25 = this.g0;
                if (i25 > 0) {
                    this.g0 = i25 + 1;
                    duVar2.add(Integer.valueOf(i25));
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
                duVar.add(Integer.valueOf(i28));
                int i29 = this.g0;
                this.g0 = i29 + 1;
                duVar2.add(Integer.valueOf(i29));
                return;
            }
            return;
        }
        if (z9bVar.f != null) {
            int i30 = this.g0;
            this.c = i30;
            this.g0 = i30 + 2;
            this.d = i30 + 1;
        }
        m9b m9bVar9 = z9bVar.d;
        if (m9bVar9 != null && !m9bVar9.l) {
            int i31 = this.g0;
            if (i31 > 0) {
                this.g0 = i31 + 1;
                duVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.g0;
            this.g0 = i32 + 1;
            this.e = i32;
        }
        m9b m9bVar10 = z9bVar.h;
        if (m9bVar10 != null && !m9bVar10.l) {
            int i33 = this.g0;
            if (i33 > 0) {
                this.g0 = i33 + 1;
                duVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.g0;
            this.g0 = i34 + 1;
            this.h = i34;
        }
        m9b m9bVar11 = z9bVar.y;
        if (m9bVar11 != null && !m9bVar11.l) {
            int i35 = this.g0;
            if (i35 > 0) {
                this.g0 = i35 + 1;
                duVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.g0;
            this.g0 = i36 + 1;
            this.H = i36;
        }
        m9b m9bVar12 = z9bVar.e;
        if (m9bVar12 != null && !m9bVar12.l) {
            int i37 = this.g0;
            if (i37 > 0) {
                this.g0 = i37 + 1;
                duVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.g0;
            this.g0 = i38 + 1;
            this.n = i38;
        }
        m9b m9bVar13 = z9bVar.s;
        if (m9bVar13 != null && !m9bVar13.l) {
            int i39 = this.g0;
            if (i39 > 0) {
                this.g0 = i39 + 1;
                duVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.g0;
            this.g0 = i40 + 1;
            this.w = i40;
        }
        m9b m9bVar14 = z9bVar.w;
        if (m9bVar14 != null && !m9bVar14.l) {
            int i41 = this.g0;
            if (i41 > 0) {
                this.g0 = i41 + 1;
                duVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.g0;
            this.g0 = i42 + 1;
            this.x = i42;
        }
        m9b m9bVar15 = z9bVar.x;
        if (m9bVar15 != null && !m9bVar15.l) {
            int i43 = this.g0;
            if (i43 > 0) {
                this.g0 = i43 + 1;
                duVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.g0;
            this.g0 = i44 + 1;
            this.y = i44;
        }
        m9b m9bVar16 = z9bVar.n;
        if (m9bVar16 != null && !m9bVar16.l) {
            int i45 = this.g0;
            if (i45 > 0) {
                this.g0 = i45 + 1;
                duVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.g0;
            this.g0 = i46 + 1;
            this.r = i46;
        }
        m9b m9bVar17 = z9bVar.r;
        if (m9bVar17 != null && !m9bVar17.k && !m9bVar17.a) {
            int i47 = this.g0;
            if (i47 > 0) {
                this.g0 = i47 + 1;
                duVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.g0;
            this.g0 = i48 + 1;
            this.s = i48;
        }
        m9b m9bVar18 = z9bVar.H;
        if (m9bVar18 != null && !m9bVar18.l && !m9bVar18.a) {
            int i49 = this.g0;
            if (i49 > 0) {
                this.g0 = i49 + 1;
                duVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.g0;
            this.g0 = i50 + 1;
            this.I = i50;
        }
        m9b m9bVar19 = z9bVar.I;
        if (m9bVar19 != null && !m9bVar19.l && !m9bVar19.a) {
            int i51 = this.g0;
            if (i51 > 0) {
                this.g0 = i51 + 1;
                duVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.g0;
            this.g0 = i52 + 1;
            this.J = i52;
        }
        m9b m9bVar20 = z9bVar.J;
        if (m9bVar20 != null && !m9bVar20.l && !m9bVar20.a) {
            int i53 = this.g0;
            if (i53 > 0) {
                this.g0 = i53 + 1;
                duVar2.add(Integer.valueOf(i53));
            }
            int i54 = this.g0;
            this.g0 = i54 + 1;
            this.K = i54;
        }
        int i55 = this.g0;
        this.g0 = i55 + 1;
        duVar2.add(Integer.valueOf(i55));
        if (arrayList.size() > 0) {
            int i56 = this.g0;
            int i57 = i56 + 1;
            this.L = i56;
            this.g0 = i56 + 2;
            this.M = i57;
            int size6 = arrayList.size() + i57;
            this.N = size6 - 1;
            this.g0 = size6;
            int size7 = z9bVar.z0.size();
            int size8 = z9bVar.y0.size();
            int i58 = this.g0;
            if (size7 != size8) {
                this.g0 = i58 + 1;
                this.f = i58;
            } else {
                this.g0 = i58 + 1;
                duVar.add(Integer.valueOf(i58));
            }
            int i59 = this.g0;
            this.g0 = i59 + 1;
            duVar2.add(Integer.valueOf(i59));
        }
    }

    @Override // of9
    public final int b() {
        return this.g0;
    }

    @Override // of9
    public final long c(int i) {
        if (i >= this.M && i < this.N) {
            return ((x9b) this.h0.C0.get(i - r0)).b();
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

    @Override // of9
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
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        xa7 xa7Var;
        float f;
        xa7 xa7Var2;
        x9b x9bVar;
        CharSequence charSequence;
        x9b x9bVar2;
        View view = kg9Var.a;
        z9b z9bVar = this.h0;
        ArrayList arrayList = z9bVar.C0;
        ArrayList arrayList2 = z9bVar.S;
        boolean z = z9bVar.f0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((l9b) view).e(this.e == i ? z9bVar.d : this.h == i ? z9bVar.h : this.r == i ? z9bVar.n : this.w == i ? z9bVar.s : this.x == i ? z9bVar.w : this.s == i ? z9bVar.r : this.n == i ? z9bVar.e : this.H == i ? z9bVar.y : this.I == i ? z9bVar.H : this.J == i ? z9bVar.I : this.K == i ? z9bVar.J : this.O == i ? z9bVar.L : this.P == i ? z9bVar.M : this.Q == i ? z9bVar.N : this.R == i ? z9bVar.O : this.S == i ? z9bVar.P : this.T == i ? z9bVar.Q : z9bVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                fm1 fm1Var = (fm1) view;
                fm1Var.c(true);
                fm1Var.b(z9bVar.j0, z9bVar.i0);
                fm1Var.setPadding(0, nm.M(16.0f), 0, nm.M(16.0f));
                if (i == this.c) {
                    fm1Var.setTitle(ki6.M0(2131744348, "StatisticOverview"));
                    return;
                }
                if (i == this.X) {
                    fm1Var.setTitle(ki6.M0(2131743483, "TopAdmins"));
                    return;
                }
                if (i == this.a0) {
                    fm1Var.setTitle(ki6.M0(2131743480, "TopInviters"));
                    return;
                } else {
                    if (i == this.U) {
                        fm1Var.setTitle(ki6.M0(2131743479, "TopMembers"));
                        return;
                    }
                    fm1Var.c(false);
                    fm1Var.setPadding(nm.M(2.0f), nm.M(15.0f), nm.M(2.0f), nm.M(6.0f));
                    fm1Var.setTitle(ki6.M0(2131745929, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((gq6) view).b(R.drawable.arrow_more, 5, ki6.G(z9bVar.R.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            u9b u9bVar = (u9b) view;
            if (z) {
                u9bVar.setData(z9bVar.K);
                return;
            }
            v9b v9bVar = z9bVar.f;
            TextView[] textViewArr = u9bVar.a;
            TextView[] textViewArr2 = u9bVar.c;
            TextView[] textViewArr3 = u9bVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(v9bVar.b);
                        textViewArr3[i2].setText(v9bVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(v9bVar.d ? aje.r6 : aje.j7));
                        textViewArr2[i2].setText(v9bVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(v9bVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(v9bVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(v9bVar.f);
                        textViewArr3[i2].setText(v9bVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(v9bVar.h ? aje.r6 : aje.j7));
                        textViewArr2[i2].setText(v9bVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(v9bVar.z);
                        textViewArr3[i2].setText(v9bVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(v9bVar.B ? aje.r6 : aje.j7));
                        textViewArr2[i2].setText(v9bVar.y);
                        if (!v9bVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(v9bVar.j);
                        textViewArr3[i2].setText(v9bVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(v9bVar.l ? aje.r6 : aje.j7));
                        textViewArr2[i2].setText(v9bVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(v9bVar.E);
                        textViewArr3[i2].setText(v9bVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(v9bVar.G ? aje.r6 : aje.j7));
                        textViewArr2[i2].setText(v9bVar.D);
                        if (!v9bVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(v9bVar.p);
                        textViewArr3[i2].setText(v9bVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(v9bVar.r ? aje.r6 : aje.j7));
                        textViewArr2[i2].setText(v9bVar.o);
                        if (!v9bVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(v9bVar.u);
                        textViewArr3[i2].setText(v9bVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(v9bVar.w ? aje.r6 : aje.j7));
                        textViewArr2[i2].setText(v9bVar.t);
                        if (!v9bVar.x) {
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
            for (int i4 = 0; i4 < u9bVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) u9bVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            u9bVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.Y;
            if (i >= i5 && i <= this.Z) {
                ((aab) view).setData((t9b) z9bVar.U.get(i - i5));
                return;
            }
            int i6 = this.V;
            if (i >= i6 && i <= this.W) {
                ((aab) view).setData((t9b) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.b0;
            if (i < i7 || i > this.c0) {
                return;
            }
            ((aab) view).setData((t9b) z9bVar.T.get(i - i7));
            return;
        }
        int i8 = i - this.M;
        x9b x9bVar3 = (x9b) arrayList.get(i8);
        aab aabVar = (aab) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = aabVar.f;
        TextView textView2 = aabVar.d;
        sd0 sd0Var = aabVar.n;
        vub vubVar = aabVar.x;
        tx5 tx5Var = aabVar.a;
        aabVar.w = x9bVar3;
        aabVar.y = !z2;
        xa7 xa7Var3 = x9bVar3.b;
        ArrayList arrayList3 = xa7Var3.p0;
        if (arrayList3 != null) {
            xa7Var = xa7Var3;
            f = 1.0f;
            tx5Var.i(yt5.f(og4.y(arrayList3, nm.b1(false), false, null, false), xa7Var3.n0), "50_50", yt5.f(og4.y(xa7Var3.p0, 50, false, null, false), xa7Var3.n0), "b1", 0, xa7Var);
            tx5Var.setRoundRadius(nm.M(9.0f));
            tx5Var.setScaleX(0.96f);
            tx5Var.setScaleY(0.96f);
        } else {
            xa7Var = xa7Var3;
            f = 1.0f;
            if (vubVar.chat_photo.sizes.size() <= 0) {
                xa7Var2 = xa7Var;
                x9bVar = x9bVar3;
                tub O0 = gj7.w1(b6f.w0).O0(Long.valueOf(vubVar.id));
                sd0Var.o(O0);
                tx5Var.g(O0, sd0Var);
                tx5Var.setRoundRadius(nm.M(46.0f) >> 1);
                tx5Var.setScaleX(1.0f);
                tx5Var.setScaleY(1.0f);
                if (xa7Var2.J4()) {
                    tx5Var.setScaleX(f);
                    tx5Var.setScaleY(f);
                    tx5Var.setRoundRadius(nm.M(46.0f) >> 1);
                }
                if (!xa7Var2.V3()) {
                    charSequence = rh4.r(xa7Var2.D1(true).trim(), ", ", xa7Var2.B1(true).trim());
                } else if (xa7Var2.J4()) {
                    charSequence = ki6.M0(2131744188, null);
                } else {
                    charSequence = xa7Var2.z;
                    if (charSequence == null) {
                        charSequence = xa7Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                aabVar.b.k(nm.O3(nm.O2(spannableStringBuilder), null));
                aabVar.c.setText(String.format(ki6.J0(x9bVar.d(), "Views"), nm.p0(x9bVar.d(), 0)));
                x9bVar2 = x9bVar;
                Date date = new Date((x9bVar2.b != null ? 0L : r6.k.date) * 1000);
                aabVar.e.setText(ki6.a0(null, null, 2131742129, ki6.D0().B0().format(date), ki6.D0().o0().format(date)));
                textView2.setText(nm.p0(x9bVar2.a(), 0));
                textView.setText(nm.p0(x9bVar2.c(), 0));
                textView2.setVisibility(x9bVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(x9bVar2.c() == 0 ? 8 : 0);
                aabVar.invalidate();
                if (x9bVar2.a instanceof bkc) {
                    aabVar.setImageViewAction(null);
                    return;
                } else {
                    aabVar.setImageViewAction(new zx8(this, x9bVar2, (byte) 24));
                    return;
                }
            }
            tx5Var.o(yt5.i(vubVar.chat_photo.sizes.get(0), vubVar.chat_photo), "50_50", null, null, aabVar.x);
            tx5Var.setRoundRadius(nm.M(46.0f) >> 1);
            tx5Var.setScaleX(0.96f);
            tx5Var.setScaleY(0.96f);
        }
        x9bVar = x9bVar3;
        xa7Var2 = xa7Var;
        if (xa7Var2.J4()) {
        }
        if (!xa7Var2.V3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        aabVar.b.k(nm.O3(nm.O2(spannableStringBuilder2), null));
        aabVar.c.setText(String.format(ki6.J0(x9bVar.d(), "Views"), nm.p0(x9bVar.d(), 0)));
        x9bVar2 = x9bVar;
        Date date2 = new Date((x9bVar2.b != null ? 0L : r6.k.date) * 1000);
        aabVar.e.setText(ki6.a0(null, null, 2131742129, ki6.D0().B0().format(date2), ki6.D0().o0().format(date2)));
        textView2.setText(nm.p0(x9bVar2.a(), 0));
        textView.setText(nm.p0(x9bVar2.c(), 0));
        textView2.setVisibility(x9bVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(x9bVar2.c() == 0 ? 8 : 0);
        aabVar.invalidate();
        if (x9bVar2.a instanceof bkc) {
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View ykaVar;
        int i2;
        z9b z9bVar = this.h0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) z9bVar).currentAccount;
            ykaVar = new c9b(z9bVar, context, i2, i, z9bVar.d0);
            ykaVar.setWillNotDraw(false);
        } else if (i == 9) {
            ykaVar = new d9b(viewGroup.getContext(), z9bVar.a, z9bVar.getResourceProvider());
            ykaVar.setWillNotDraw(false);
        } else if (i == 11) {
            ykaVar = new ph6(viewGroup.getContext());
        } else if (i == 12) {
            ykaVar = new y54(viewGroup.getContext(), nm.M(15.0f));
        } else if (i == 13) {
            e9b e9bVar = new e9b(viewGroup.getContext(), null);
            e9bVar.setWillNotDraw(false);
            e9bVar.setPadding(e9bVar.getPaddingLeft(), nm.M(16.0f), e9bVar.getRight(), nm.M(16.0f));
            ykaVar = e9bVar;
        } else if (i == 14) {
            ykaVar = new u9b(viewGroup.getContext(), z9bVar.f0 ? 2 : 4);
        } else if (i == 15) {
            gq6 gq6Var = new gq6(viewGroup.getContext(), null);
            gq6Var.a(aje.p6, aje.o6);
            ykaVar = gq6Var;
        } else {
            ykaVar = new yka(viewGroup.getContext(), 0, 0);
        }
        return ss6.i(ykaVar, ykaVar, -1, -2);
    }
}
