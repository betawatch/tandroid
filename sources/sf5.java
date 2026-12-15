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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sf5 extends fg9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final /* synthetic */ xf5 N;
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

    public sf5(xf5 xf5Var, LaunchActivity launchActivity) {
        this.N = xf5Var;
        this.c = launchActivity;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        xf5 xf5Var = this.N;
        ArrayList arrayList = xf5Var.f2;
        ze2 ze2Var = xf5Var.P2;
        if (ze2Var == null || ze2Var.k() || xf5Var.h2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.G = 0;
        this.M = xf5Var.P2.d.h(db7.C1(xf5Var.q2)) >= 0;
        if (xf5Var.b1()) {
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
        if (!arrayList.isEmpty() && xf5Var.B0() && xf5Var.P2.b.participants_count > oj7.s1(xf5Var.j1.a).n4.V0.f()) {
            int i4 = this.G;
            this.G = i4 + 1;
            this.K = i4;
        }
        int i5 = this.G;
        this.d = i5;
        int size2 = xf5Var.P2.g.size() + i5;
        this.G = size2;
        this.e = size2;
        if (xf5Var.P2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.G;
            this.f = i6;
            int size3 = xf5Var.P2.j.size() + i6;
            this.G = size3;
            this.h = size3;
        }
        if (xf5Var.P2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.G;
            this.n = i7;
            int size4 = xf5Var.P2.m.size() + i7;
            this.G = size4;
            this.r = size4;
        }
        if (xf5Var.P2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.G;
            this.s = i8;
            int size5 = xf5Var.P2.l.size() + i8;
            this.G = size5;
            this.w = size5;
        }
        if (xf5Var.b1()) {
            int i9 = this.G;
            this.y = i9;
            this.G = i9 + 2;
            this.E = i9 + 1;
        } else if (((!bf2.T(xf5Var.O2) || ((chat2 = xf5Var.O2) != null && chat2.megagroup)) && bf2.B(xf5Var.O2)) || (bf2.T(xf5Var.O2) && (chat = xf5Var.O2) != null && !chat.megagroup && bf2.t0(chat))) {
            int i10 = this.G;
            this.G = i10 + 1;
            this.x = i10;
        }
        int i11 = this.G;
        this.G = i11 + 1;
        this.F = i11;
    }

    @Override // lg9
    public final int b() {
        return this.G;
    }

    @Override // lg9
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

    @Override // lg9
    public final void f() {
        E();
        super.f();
    }

    @Override // lg9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // lg9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // lg9
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // lg9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // lg9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // lg9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        if5 if5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        af2 af2Var;
        if5 if5Var2;
        xf5 xf5Var = this.N;
        ArrayList arrayList = xf5Var.t2;
        ArrayList arrayList2 = xf5Var.v2;
        ArrayList arrayList3 = xf5Var.f2;
        ArrayList arrayList4 = xf5Var.u2;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            gi5 gi5Var = (gi5) view;
            if (i == this.y) {
                int u0 = gyb.u0(gyb.p6, xf5Var.H0);
                gi5Var.a(u0, u0);
                gi5Var.b(R.drawable.msg_contact_add, ki6.M0(2131742979, null), true);
                return;
            } else {
                if (i == this.E) {
                    int u02 = gyb.u0(gyb.p6, xf5Var.H0);
                    gi5Var.a(u02, u02);
                    gi5Var.b(R.drawable.msg_link2, ki6.M0(2131742974, null), false);
                    return;
                }
                int T0 = bm.T0(xf5Var.D1.getTag() != null ? 1.0f : 0.0f, 1.0f, gyb.v0(null, gyb.Ug, false), gyb.v0(null, gyb.Xg, false));
                gi5Var.a(T0, T0);
                if (!bf2.T(xf5Var.O2) || (chat = xf5Var.O2) == null || chat.megagroup || !bf2.t0(chat)) {
                    gi5Var.b(R.drawable.msg_contact_add, ki6.M0(2131742927, null), false);
                    return;
                } else {
                    gi5Var.b(R.drawable.msg_link, ki6.M0(2131742890, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            mi5 mi5Var = (mi5) view;
            int i3 = i - this.d;
            if (xf5Var.h2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < xf5Var.P2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) xf5Var.P2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long C1 = db7.C1(groupCallParticipant.peer);
                long C12 = db7.C1(xf5Var.q2);
                if (C1 == C12 && (if5Var = xf5Var.X3) != null) {
                    fileLocation = if5Var.c;
                }
                float f = fileLocation != null ? xf5Var.X3.a : 1.0f;
                boolean z4 = mi5Var.getParticipant() != null && db7.C1(mi5Var.getParticipant().peer) == C1;
                mi5Var.e(xf5Var.j1, groupCallParticipant, xf5Var.P2, C12, fileLocation, z4);
                ii5 ii5Var = mi5Var.y;
                ii5Var.setProgress(f);
                if (f < 1.0f) {
                    bm.W3(ii5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    bm.W3(ii5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                eg5 eg5Var = (eg5) view;
                af2 participant = eg5Var.getParticipant();
                int i4 = i - this.H;
                eg5Var.a = xf5Var.i1.i(i);
                if (xf5Var.h2) {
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
                    if (db7.C1(af2Var.a.peer) == db7.C1(xf5Var.q2) && (if5Var2 = xf5Var.X3) != null) {
                        fileLocation = if5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = xf5Var.X3.a;
                    }
                    if (eg5Var.getParticipant() != null) {
                        eg5Var.getParticipant().equals(af2Var);
                    }
                    eg5Var.d = af2Var;
                }
                if (participant == null || participant.equals(af2Var) || !eg5Var.e || eg5Var.getRenderer() == null) {
                    return;
                }
                xf5Var.z0(eg5Var, false);
                xf5Var.z0(eg5Var, true);
                return;
            }
            return;
        }
        fg5 fg5Var = (fg5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= xf5Var.P2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= xf5Var.P2.l.size()) {
                if (xf5Var.h2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < xf5Var.P2.j.size()) {
                    l = (Long) xf5Var.P2.j.get(i5);
                    ye2 ye2Var = (ye2) xf5Var.P2.k.get(l);
                    z = ye2Var != null && ye2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) xf5Var.P2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = xf5Var.a;
                yva yvaVar = fg5Var.c;
                yva yvaVar2 = fg5Var.b;
                mf0 mf0Var = fg5Var.a;
                TLRPC.User X1 = oj7.s1(i8).X1(l);
                fg5Var.f = X1;
                ad0 ad0Var = fg5Var.e;
                if (X1 == null) {
                    ad0Var.f(21);
                } else {
                    ad0Var.q(X1);
                }
                yvaVar2.l(wlc.r(fg5Var.f), false);
                mf0Var.getImageReceiver().d = i8;
                mf0Var.g(fg5Var.f, ad0Var);
                yvaVar.l(ki6.M0(z3 ? 2131745097 : z2 ? 2131745098 : z ? 2131751783 : 2131748826, null), false);
                float f3 = 0.5f;
                mf0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                yvaVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                yvaVar.setAlpha(f3);
                ImageView imageView = fg5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) xf5Var.P2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new pf5(this, launchActivity);
            } else if (i == 2) {
                qf5 qf5Var = new qf5(launchActivity);
                qf5Var.n = gyb.ah;
                Paint paint = new Paint();
                qf5Var.h = paint;
                paint.setColor(gyb.v0(null, gyb.Pg, false));
                qf5Var.e = new ad0((cyb) null);
                mf0 mf0Var = new mf0(launchActivity);
                qf5Var.a = mf0Var;
                mf0Var.setRoundRadius(bm.M(24.0f));
                boolean z = ki6.a0;
                qf5Var.addView(mf0Var, l3f.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                yva yvaVar = new yva(launchActivity);
                qf5Var.b = yvaVar;
                izb.W(yvaVar, gyb.Wg, null);
                yvaVar.setTypeface(bm.o());
                yvaVar.setTextSize(16);
                yvaVar.setGravity((ki6.a0 ? 5 : 3) | 48);
                boolean z2 = ki6.a0;
                qf5Var.addView(yvaVar, l3f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                yva yvaVar2 = new yva(launchActivity);
                qf5Var.c = yvaVar2;
                yvaVar2.setTextSize(15);
                yvaVar2.setGravity((ki6.a0 ? 5 : 3) | 48);
                yvaVar2.setTextColor(gyb.v0(null, qf5Var.n, false));
                yvaVar2.l(ki6.M0(2131748826, null), false);
                boolean z3 = ki6.a0;
                qf5Var.addView(yvaVar2, l3f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                qf5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, bm.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(gyb.v0(null, qf5Var.n, false), PorterDuff.Mode.MULTIPLY));
                qf5Var.addView(imageView, l3f.d(48, -1.0f, (ki6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                qf5Var.setWillNotDraw(false);
                qf5Var.setFocusable(true);
                view = qf5Var;
            } else if (i == 4) {
                view2 = new rf5(this, launchActivity);
            } else if (i != 5) {
                xf5 xf5Var = this.N;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, bm.M(10.0f));
                    boolean W = bf2.W(xf5Var.O2);
                    k5 k5Var = xf5Var.j1;
                    if (W) {
                        textView.setText(ki6.a0(null, null, 2131743003, ki6.G(oj7.s1(k5Var.a).n4.V0.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(ki6.a0(null, null, 2131742779, ki6.G(oj7.s1(k5Var.a).n4.V0.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (xf5Var.e2 == null) {
                        xf5Var.e2 = new lf5();
                    }
                    view2 = new wb(launchActivity, xf5Var.e2);
                }
            } else {
                view = new n82(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            of5 of5Var = new of5(launchActivity);
            of5Var.h = 67;
            of5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            of5Var.r = paint2;
            paint2.setColor(gyb.v0(null, gyb.Pg, false));
            of5Var.e = (byte) 23;
            yva yvaVar3 = new yva(launchActivity);
            of5Var.a = yvaVar3;
            izb.W(yvaVar3, gyb.A6, null);
            yvaVar3.setTextSize(16);
            yvaVar3.setGravity(ki6.a0 ? 5 : 3);
            yvaVar3.setImportantForAccessibility(2);
            of5Var.addView(yvaVar3);
            yva yvaVar4 = new yva(launchActivity);
            of5Var.b = yvaVar4;
            izb.W(yvaVar4, gyb.C6, null);
            yvaVar4.setTextSize(16);
            yvaVar4.setGravity(ki6.a0 ? 3 : 5);
            yvaVar4.setImportantForAccessibility(2);
            of5Var.addView(yvaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            of5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            izb.s(imageView2, gyb.g6, null, PorterDuff.Mode.MULTIPLY);
            of5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            of5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            of5Var.addView(imageView3);
            of5Var.setFocusable(true);
            view = of5Var;
        }
        return g37.h(view, view, -1, -2);
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        re5 re5Var = this.N.D1;
        int i = hh9Var.f;
        View view = hh9Var.a;
        if (i == 1) {
            mi5 mi5Var = (mi5) view;
            int i2 = re5Var.getTag() != null ? gyb.ah : gyb.Vg;
            mi5Var.f(i2, gyb.v0(null, i2, false));
            mi5Var.setDrawDivider(hh9Var.b() != this.G - 2);
            return;
        }
        if (i == 2) {
            fg5 fg5Var = (fg5) view;
            int i3 = re5Var.getTag() != null ? gyb.ah : gyb.Vg;
            fg5Var.a(i3, gyb.v0(null, i3, false));
            fg5Var.setDrawDivider(hh9Var.b() != this.G - 2);
        }
    }
}
