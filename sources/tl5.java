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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tl5 extends to9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final /* synthetic */ yl5 Q;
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

    public tl5(yl5 yl5Var, LaunchActivity launchActivity) {
        this.Q = yl5Var;
        this.c = launchActivity;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        yl5 yl5Var = this.Q;
        ArrayList arrayList = yl5Var.i2;
        fh2 fh2Var = yl5Var.S2;
        if (fh2Var == null || fh2Var.k() || yl5Var.k2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.J = 0;
        this.P = yl5Var.S2.d.h(fi7.F1(yl5Var.t2)) >= 0;
        if (yl5Var.c1()) {
            int i = this.J;
            this.J = i + 1;
            this.O = i;
        }
        int i2 = this.J;
        this.K = i2;
        int size = arrayList.size() + i2;
        this.J = size;
        this.L = size;
        if (arrayList.size() > 0) {
            int i3 = this.J;
            this.J = i3 + 1;
            this.M = i3;
        }
        if (!arrayList.isEmpty() && yl5Var.C0() && yl5Var.S2.b.participants_count > pq7.v1(yl5Var.m1.a).r4.b1.f()) {
            int i4 = this.J;
            this.J = i4 + 1;
            this.N = i4;
        }
        int i5 = this.J;
        this.d = i5;
        int size2 = yl5Var.S2.g.size() + i5;
        this.J = size2;
        this.e = size2;
        if (yl5Var.S2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.J;
            this.f = i6;
            int size3 = yl5Var.S2.j.size() + i6;
            this.J = size3;
            this.h = size3;
        }
        if (yl5Var.S2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.J;
            this.n = i7;
            int size4 = yl5Var.S2.m.size() + i7;
            this.J = size4;
            this.r = size4;
        }
        if (yl5Var.S2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.J;
            this.s = i8;
            int size5 = yl5Var.S2.l.size() + i8;
            this.J = size5;
            this.w = size5;
        }
        if (yl5Var.c1()) {
            int i9 = this.J;
            this.y = i9;
            this.J = i9 + 2;
            this.H = i9 + 1;
        } else if (((!hh2.T(yl5Var.R2) || ((chat2 = yl5Var.R2) != null && chat2.megagroup)) && hh2.B(yl5Var.R2)) || (hh2.T(yl5Var.R2) && (chat = yl5Var.R2) != null && !chat.megagroup && hh2.t0(chat))) {
            int i10 = this.J;
            this.J = i10 + 1;
            this.x = i10;
        }
        int i11 = this.J;
        this.J = i11 + 1;
        this.I = i11;
    }

    @Override // zo9
    public final int b() {
        return this.J;
    }

    @Override // zo9
    public final int d(int i) {
        if (i == this.I) {
            return 3;
        }
        if (i == this.x || i == this.y || i == this.H) {
            return 0;
        }
        if (i == this.M) {
            return 5;
        }
        if (i >= this.d && i < this.e) {
            return 1;
        }
        if (i >= this.K && i < this.L) {
            return 4;
        }
        if (i == this.N) {
            return 6;
        }
        return i == this.O ? 7 : 2;
    }

    @Override // zo9
    public final void f() {
        E();
        super.f();
    }

    @Override // zo9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // zo9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // zo9
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // zo9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // zo9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // zo9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        jl5 jl5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        gh2 gh2Var;
        jl5 jl5Var2;
        yl5 yl5Var = this.Q;
        ArrayList arrayList = yl5Var.w2;
        ArrayList arrayList2 = yl5Var.y2;
        ArrayList arrayList3 = yl5Var.i2;
        ArrayList arrayList4 = yl5Var.x2;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            go5 go5Var = (go5) view;
            if (i == this.y) {
                int u0 = l8c.u0(l8c.p6, yl5Var.K0);
                go5Var.a(u0, u0);
                go5Var.b(R.drawable.msg_contact_add, xo6.M0(2131742867, null), true);
                return;
            } else {
                if (i == this.H) {
                    int u02 = l8c.u0(l8c.p6, yl5Var.K0);
                    go5Var.a(u02, u02);
                    go5Var.b(R.drawable.msg_link2, xo6.M0(2131742862, null), false);
                    return;
                }
                int U0 = cn.U0(yl5Var.G1.getTag() != null ? 1.0f : 0.0f, 1.0f, l8c.v0(null, l8c.Ug, false), l8c.v0(null, l8c.Xg, false));
                go5Var.a(U0, U0);
                if (!hh2.T(yl5Var.R2) || (chat = yl5Var.R2) == null || chat.megagroup || !hh2.t0(chat)) {
                    go5Var.b(R.drawable.msg_contact_add, xo6.M0(2131742815, null), false);
                    return;
                } else {
                    go5Var.b(R.drawable.msg_link, xo6.M0(2131742778, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            mo5 mo5Var = (mo5) view;
            int i3 = i - this.d;
            if (yl5Var.k2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < yl5Var.S2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) yl5Var.S2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long F1 = fi7.F1(groupCallParticipant.peer);
                long F12 = fi7.F1(yl5Var.t2);
                if (F1 == F12 && (jl5Var = yl5Var.a4) != null) {
                    fileLocation = jl5Var.c;
                }
                float f = fileLocation != null ? yl5Var.a4.a : 1.0f;
                boolean z4 = mo5Var.getParticipant() != null && fi7.F1(mo5Var.getParticipant().peer) == F1;
                mo5Var.e(yl5Var.m1, groupCallParticipant, yl5Var.S2, F12, fileLocation, z4);
                io5 io5Var = mo5Var.y;
                io5Var.setProgress(f);
                if (f < 1.0f) {
                    cn.X3(io5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    cn.X3(io5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                fm5 fm5Var = (fm5) view;
                gh2 participant = fm5Var.getParticipant();
                int i4 = i - this.K;
                fm5Var.a = yl5Var.l1.i(i);
                if (yl5Var.k2) {
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        gh2Var = (gh2) arrayList4.get(i4);
                    }
                    gh2Var = null;
                } else {
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        gh2Var = (gh2) arrayList3.get(i4);
                    }
                    gh2Var = null;
                }
                if (gh2Var != null) {
                    if (fi7.F1(gh2Var.a.peer) == fi7.F1(yl5Var.t2) && (jl5Var2 = yl5Var.a4) != null) {
                        fileLocation = jl5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = yl5Var.a4.a;
                    }
                    if (fm5Var.getParticipant() != null) {
                        fm5Var.getParticipant().equals(gh2Var);
                    }
                    fm5Var.d = gh2Var;
                }
                if (participant == null || participant.equals(gh2Var) || !fm5Var.e || fm5Var.getRenderer() == null) {
                    return;
                }
                yl5Var.A0(fm5Var, false);
                yl5Var.A0(fm5Var, true);
                return;
            }
            return;
        }
        gm5 gm5Var = (gm5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= yl5Var.S2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= yl5Var.S2.l.size()) {
                if (yl5Var.k2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < yl5Var.S2.j.size()) {
                    l = (Long) yl5Var.S2.j.get(i5);
                    eh2 eh2Var = (eh2) yl5Var.S2.k.get(l);
                    z = eh2Var != null && eh2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) yl5Var.S2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = yl5Var.a;
                p5b p5bVar = gm5Var.c;
                p5b p5bVar2 = gm5Var.b;
                yg0 yg0Var = gm5Var.a;
                TLRPC.User a2 = pq7.v1(i8).a2(l);
                gm5Var.f = a2;
                le0 le0Var = gm5Var.e;
                if (a2 == null) {
                    le0Var.f(21);
                } else {
                    le0Var.q(a2);
                }
                p5bVar2.l(uwc.r(gm5Var.f), false);
                yg0Var.getImageReceiver().d = i8;
                yg0Var.g(gm5Var.f, le0Var);
                p5bVar.l(xo6.M0(z3 ? 2131745016 : z2 ? 2131745017 : z ? 2131751747 : 2131748744, null), false);
                float f3 = 0.5f;
                yg0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                p5bVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                p5bVar.setAlpha(f3);
                ImageView imageView = gm5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) yl5Var.S2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new ql5(this, launchActivity);
            } else if (i == 2) {
                rl5 rl5Var = new rl5(launchActivity);
                rl5Var.n = l8c.ah;
                Paint paint = new Paint();
                rl5Var.h = paint;
                paint.setColor(l8c.v0(null, l8c.Pg, false));
                rl5Var.e = new le0((h8c) null);
                yg0 yg0Var = new yg0(launchActivity);
                rl5Var.a = yg0Var;
                yg0Var.setRoundRadius(cn.M(24.0f));
                boolean z = xo6.a0;
                rl5Var.addView(yg0Var, mgf.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                p5b p5bVar = new p5b(launchActivity);
                rl5Var.b = p5bVar;
                n9c.W(p5bVar, l8c.Wg, null);
                p5bVar.setTypeface(cn.o());
                p5bVar.setTextSize(16);
                p5bVar.setGravity((xo6.a0 ? 5 : 3) | 48);
                boolean z2 = xo6.a0;
                rl5Var.addView(p5bVar, mgf.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                p5b p5bVar2 = new p5b(launchActivity);
                rl5Var.c = p5bVar2;
                p5bVar2.setTextSize(15);
                p5bVar2.setGravity((xo6.a0 ? 5 : 3) | 48);
                p5bVar2.setTextColor(l8c.v0(null, rl5Var.n, false));
                p5bVar2.l(xo6.M0(2131748744, null), false);
                boolean z3 = xo6.a0;
                rl5Var.addView(p5bVar2, mgf.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                rl5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, cn.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(l8c.v0(null, rl5Var.n, false), PorterDuff.Mode.MULTIPLY));
                rl5Var.addView(imageView, mgf.d(48, -1.0f, (xo6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                rl5Var.setWillNotDraw(false);
                rl5Var.setFocusable(true);
                view = rl5Var;
            } else if (i == 4) {
                view2 = new sl5(this, launchActivity);
            } else if (i != 5) {
                yl5 yl5Var = this.Q;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, cn.M(10.0f));
                    boolean W = hh2.W(yl5Var.R2);
                    k5 k5Var = yl5Var.m1;
                    if (W) {
                        textView.setText(xo6.a0(null, null, 2131742891, xo6.G(pq7.v1(k5Var.a).r4.b1.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(xo6.a0(null, null, 2131742667, xo6.G(pq7.v1(k5Var.a).r4.b1.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (yl5Var.h2 == null) {
                        yl5Var.h2 = new ml5();
                    }
                    view2 = new wb(launchActivity, yl5Var.h2);
                }
            } else {
                view = new na2(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            pl5 pl5Var = new pl5(launchActivity);
            pl5Var.h = 67;
            pl5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            pl5Var.r = paint2;
            paint2.setColor(l8c.v0(null, l8c.Pg, false));
            pl5Var.e = (byte) 23;
            p5b p5bVar3 = new p5b(launchActivity);
            pl5Var.a = p5bVar3;
            n9c.W(p5bVar3, l8c.A6, null);
            p5bVar3.setTextSize(16);
            p5bVar3.setGravity(xo6.a0 ? 5 : 3);
            p5bVar3.setImportantForAccessibility(2);
            pl5Var.addView(p5bVar3);
            p5b p5bVar4 = new p5b(launchActivity);
            pl5Var.b = p5bVar4;
            n9c.W(p5bVar4, l8c.C6, null);
            p5bVar4.setTextSize(16);
            p5bVar4.setGravity(xo6.a0 ? 3 : 5);
            p5bVar4.setImportantForAccessibility(2);
            pl5Var.addView(p5bVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            pl5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            n9c.s(imageView2, l8c.g6, null, PorterDuff.Mode.MULTIPLY);
            pl5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            pl5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            pl5Var.addView(imageView3);
            pl5Var.setFocusable(true);
            view = pl5Var;
        }
        return yz6.g(view, view, -1, -2);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        rk5 rk5Var = this.Q.G1;
        int i = vp9Var.f;
        View view = vp9Var.a;
        if (i == 1) {
            mo5 mo5Var = (mo5) view;
            int i2 = rk5Var.getTag() != null ? l8c.ah : l8c.Vg;
            mo5Var.f(i2, l8c.v0(null, i2, false));
            mo5Var.setDrawDivider(vp9Var.b() != this.J - 2);
            return;
        }
        if (i == 2) {
            gm5 gm5Var = (gm5) view;
            int i3 = rk5Var.getTag() != null ? l8c.ah : l8c.Vg;
            gm5Var.a(i3, l8c.v0(null, i3, false));
            gm5Var.setDrawDivider(vp9Var.b() != this.J - 2);
        }
    }
}
