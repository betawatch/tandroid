// default package

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nf5 extends zf9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final /* synthetic */ sf5 N;
    public final LaunchActivity c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public nf5(sf5 sf5Var, LaunchActivity launchActivity) {
        this.N = sf5Var;
        this.c = launchActivity;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        sf5 sf5Var = this.N;
        ArrayList arrayList = sf5Var.f2;
        ze2 ze2Var = sf5Var.P2;
        if (ze2Var == null || ze2Var.k() || sf5Var.h2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.G = 0;
        this.M = sf5Var.P2.d.h(xa7.C1(sf5Var.q2)) >= 0;
        if (sf5Var.b1()) {
            int i = this.G;
            this.G = i + 1;
            this.L = i;
        }
        int i2 = this.G;
        this.H = i2;
        int size = arrayList.size() + i2;
        this.G = size;
        this.I = size;
        if (arrayList.size() > 0) {
            int i3 = this.G;
            this.G = i3 + 1;
            this.J = i3;
        }
        if (!arrayList.isEmpty() && sf5Var.B0() && sf5Var.P2.b.participants_count > ij7.s1(sf5Var.j1.a).n4.V0.f()) {
            int i4 = this.G;
            this.G = i4 + 1;
            this.K = i4;
        }
        int i5 = this.G;
        this.d = i5;
        int size2 = sf5Var.P2.g.size() + i5;
        this.G = size2;
        this.e = size2;
        if (sf5Var.P2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.G;
            this.f = i6;
            int size3 = sf5Var.P2.j.size() + i6;
            this.G = size3;
            this.h = size3;
        }
        if (sf5Var.P2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.G;
            this.n = i7;
            int size4 = sf5Var.P2.m.size() + i7;
            this.G = size4;
            this.r = size4;
        }
        if (sf5Var.P2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.G;
            this.s = i8;
            int size5 = sf5Var.P2.l.size() + i8;
            this.G = size5;
            this.w = size5;
        }
        if (sf5Var.b1()) {
            int i9 = this.G;
            this.y = i9;
            this.G = i9 + 2;
            this.E = i9 + 1;
        } else if (((!bf2.T(sf5Var.O2) || ((chat2 = sf5Var.O2) != null && chat2.megagroup)) && bf2.B(sf5Var.O2)) || (bf2.T(sf5Var.O2) && (chat = sf5Var.O2) != null && !chat.megagroup && bf2.t0(chat))) {
            int i10 = this.G;
            this.G = i10 + 1;
            this.x = i10;
        }
        int i11 = this.G;
        this.G = i11 + 1;
        this.F = i11;
    }

    @Override // fg9
    public final int b() {
        return this.G;
    }

    @Override // fg9
    public final int d(int i) {
        if (i == this.F) {
            return 3;
        }
        if (i == this.x || i == this.y || i == this.E) {
            return 0;
        }
        if (i == this.J) {
            return 5;
        }
        if (i >= this.d && i < this.e) {
            return 1;
        }
        if (i >= this.H && i < this.I) {
            return 4;
        }
        if (i == this.K) {
            return 6;
        }
        return i == this.L ? 7 : 2;
    }

    @Override // fg9
    public final void f() {
        E();
        super.f();
    }

    @Override // fg9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // fg9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // fg9
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // fg9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // fg9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // fg9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        df5 df5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        af2 af2Var;
        df5 df5Var2;
        sf5 sf5Var = this.N;
        ArrayList arrayList = sf5Var.t2;
        ArrayList arrayList2 = sf5Var.v2;
        ArrayList arrayList3 = sf5Var.f2;
        ArrayList arrayList4 = sf5Var.u2;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            bi5 bi5Var = (bi5) view;
            if (i == this.y) {
                int u0 = vxb.u0(vxb.p6, sf5Var.H0);
                bi5Var.a(u0, u0);
                bi5Var.b(R.drawable.msg_contact_add, fi6.M0(2131742979, null), true);
                return;
            } else {
                if (i == this.E) {
                    int u02 = vxb.u0(vxb.p6, sf5Var.H0);
                    bi5Var.a(u02, u02);
                    bi5Var.b(R.drawable.msg_link2, fi6.M0(2131742974, null), false);
                    return;
                }
                int T0 = bm.T0(sf5Var.D1.getTag() != null ? 1.0f : 0.0f, 1.0f, vxb.v0(null, vxb.Ug, false), vxb.v0(null, vxb.Xg, false));
                bi5Var.a(T0, T0);
                if (!bf2.T(sf5Var.O2) || (chat = sf5Var.O2) == null || chat.megagroup || !bf2.t0(chat)) {
                    bi5Var.b(R.drawable.msg_contact_add, fi6.M0(2131742927, null), false);
                    return;
                } else {
                    bi5Var.b(R.drawable.msg_link, fi6.M0(2131742890, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            hi5 hi5Var = (hi5) view;
            int i3 = i - this.d;
            if (sf5Var.h2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < sf5Var.P2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) sf5Var.P2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long C1 = xa7.C1(groupCallParticipant.peer);
                long C12 = xa7.C1(sf5Var.q2);
                if (C1 == C12 && (df5Var = sf5Var.X3) != null) {
                    fileLocation = df5Var.c;
                }
                float f = fileLocation != null ? sf5Var.X3.a : 1.0f;
                boolean z4 = hi5Var.getParticipant() != null && xa7.C1(hi5Var.getParticipant().peer) == C1;
                hi5Var.e(sf5Var.j1, groupCallParticipant, sf5Var.P2, C12, fileLocation, z4);
                di5 di5Var = hi5Var.y;
                di5Var.setProgress(f);
                if (f < 1.0f) {
                    bm.W3(di5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    bm.W3(di5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                zf5 zf5Var = (zf5) view;
                af2 participant = zf5Var.getParticipant();
                int i4 = i - this.H;
                zf5Var.a = sf5Var.i1.i(i);
                if (sf5Var.h2) {
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        af2Var = (af2) arrayList4.get(i4);
                    }
                    af2Var = null;
                } else {
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        af2Var = (af2) arrayList3.get(i4);
                    }
                    af2Var = null;
                }
                if (af2Var != null) {
                    if (xa7.C1(af2Var.a.peer) == xa7.C1(sf5Var.q2) && (df5Var2 = sf5Var.X3) != null) {
                        fileLocation = df5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = sf5Var.X3.a;
                    }
                    if (zf5Var.getParticipant() != null) {
                        zf5Var.getParticipant().equals(af2Var);
                    }
                    zf5Var.d = af2Var;
                }
                if (participant == null || participant.equals(af2Var) || !zf5Var.e || zf5Var.getRenderer() == null) {
                    return;
                }
                sf5Var.z0(zf5Var, false);
                sf5Var.z0(zf5Var, true);
                return;
            }
            return;
        }
        ag5 ag5Var = (ag5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= sf5Var.P2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= sf5Var.P2.l.size()) {
                if (sf5Var.h2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < sf5Var.P2.j.size()) {
                    l = (Long) sf5Var.P2.j.get(i5);
                    ye2 ye2Var = (ye2) sf5Var.P2.k.get(l);
                    z = ye2Var != null && ye2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) sf5Var.P2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = sf5Var.a;
                sva svaVar = ag5Var.c;
                sva svaVar2 = ag5Var.b;
                mf0 mf0Var = ag5Var.a;
                TLRPC.User X1 = ij7.s1(i8).X1(l);
                ag5Var.f = X1;
                ad0 ad0Var = ag5Var.e;
                if (X1 == null) {
                    ad0Var.f(21);
                } else {
                    ad0Var.q(X1);
                }
                svaVar2.l(klc.r(ag5Var.f), false);
                mf0Var.getImageReceiver().d = i8;
                mf0Var.g(ag5Var.f, ad0Var);
                svaVar.l(fi6.M0(z3 ? 2131745097 : z2 ? 2131745098 : z ? 2131751783 : 2131748826, null), false);
                float f3 = 0.5f;
                mf0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                svaVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                svaVar.setAlpha(f3);
                ImageView imageView = ag5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) sf5Var.P2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new kf5(this, launchActivity);
            } else if (i == 2) {
                lf5 lf5Var = new lf5(launchActivity);
                lf5Var.n = vxb.ah;
                Paint paint = new Paint();
                lf5Var.h = paint;
                paint.setColor(vxb.v0(null, vxb.Pg, false));
                lf5Var.e = new ad0((rxb) null);
                mf0 mf0Var = new mf0(launchActivity);
                lf5Var.a = mf0Var;
                mf0Var.setRoundRadius(bm.M(24.0f));
                boolean z = fi6.a0;
                lf5Var.addView(mf0Var, x2f.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                sva svaVar = new sva(launchActivity);
                lf5Var.b = svaVar;
                xyb.W(svaVar, vxb.Wg, null);
                svaVar.setTypeface(bm.o());
                svaVar.setTextSize(16);
                svaVar.setGravity((fi6.a0 ? 5 : 3) | 48);
                boolean z2 = fi6.a0;
                lf5Var.addView(svaVar, x2f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                sva svaVar2 = new sva(launchActivity);
                lf5Var.c = svaVar2;
                svaVar2.setTextSize(15);
                svaVar2.setGravity((fi6.a0 ? 5 : 3) | 48);
                svaVar2.setTextColor(vxb.v0(null, lf5Var.n, false));
                svaVar2.l(fi6.M0(2131748826, null), false);
                boolean z3 = fi6.a0;
                lf5Var.addView(svaVar2, x2f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                lf5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, bm.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(vxb.v0(null, lf5Var.n, false), PorterDuff.Mode.MULTIPLY));
                lf5Var.addView(imageView, x2f.d(48, -1.0f, (fi6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                lf5Var.setWillNotDraw(false);
                lf5Var.setFocusable(true);
                view = lf5Var;
            } else if (i == 4) {
                view2 = new mf5(this, launchActivity);
            } else if (i != 5) {
                sf5 sf5Var = this.N;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, bm.M(10.0f));
                    boolean W = bf2.W(sf5Var.O2);
                    k5 k5Var = sf5Var.j1;
                    if (W) {
                        textView.setText(fi6.a0(null, null, 2131743003, fi6.G(ij7.s1(k5Var.a).n4.V0.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(fi6.a0(null, null, 2131742779, fi6.G(ij7.s1(k5Var.a).n4.V0.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (sf5Var.e2 == null) {
                        sf5Var.e2 = new gf5();
                    }
                    view2 = new wb(launchActivity, sf5Var.e2);
                }
            } else {
                view = new n82(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            jf5 jf5Var = new jf5(launchActivity);
            jf5Var.h = 67;
            jf5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            jf5Var.r = paint2;
            paint2.setColor(vxb.v0(null, vxb.Pg, false));
            jf5Var.e = (byte) 23;
            sva svaVar3 = new sva(launchActivity);
            jf5Var.a = svaVar3;
            xyb.W(svaVar3, vxb.A6, null);
            svaVar3.setTextSize(16);
            svaVar3.setGravity(fi6.a0 ? 5 : 3);
            svaVar3.setImportantForAccessibility(2);
            jf5Var.addView(svaVar3);
            sva svaVar4 = new sva(launchActivity);
            jf5Var.b = svaVar4;
            xyb.W(svaVar4, vxb.C6, null);
            svaVar4.setTextSize(16);
            svaVar4.setGravity(fi6.a0 ? 3 : 5);
            svaVar4.setImportantForAccessibility(2);
            jf5Var.addView(svaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            jf5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            xyb.s(imageView2, vxb.g6, null, PorterDuff.Mode.MULTIPLY);
            jf5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            jf5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            jf5Var.addView(imageView3);
            jf5Var.setFocusable(true);
            view = jf5Var;
        }
        return a37.h(view, view, -1, -2);
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        me5 me5Var = this.N.D1;
        int i = bh9Var.f;
        View view = bh9Var.a;
        if (i == 1) {
            hi5 hi5Var = (hi5) view;
            int i2 = me5Var.getTag() != null ? vxb.ah : vxb.Vg;
            hi5Var.f(i2, vxb.v0(null, i2, false));
            hi5Var.setDrawDivider(bh9Var.b() != this.G - 2);
            return;
        }
        if (i == 2) {
            ag5 ag5Var = (ag5) view;
            int i3 = me5Var.getTag() != null ? vxb.ah : vxb.Vg;
            ag5Var.a(i3, vxb.v0(null, i3, false));
            ag5Var.setDrawDivider(bh9Var.b() != this.G - 2);
        }
    }
}
