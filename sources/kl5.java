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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kl5 extends no9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final /* synthetic */ pl5 Q;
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

    public kl5(pl5 pl5Var, LaunchActivity launchActivity) {
        this.Q = pl5Var;
        this.c = launchActivity;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        pl5 pl5Var = this.Q;
        ArrayList arrayList = pl5Var.i2;
        wg2 wg2Var = pl5Var.S2;
        if (wg2Var == null || wg2Var.k() || pl5Var.k2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.J = 0;
        this.P = pl5Var.S2.d.h(vh7.F1(pl5Var.t2)) >= 0;
        if (pl5Var.c1()) {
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
        if (!arrayList.isEmpty() && pl5Var.C0() && pl5Var.S2.b.participants_count > kq7.w1(pl5Var.m1.a).r4.d1.f()) {
            int i4 = this.J;
            this.J = i4 + 1;
            this.N = i4;
        }
        int i5 = this.J;
        this.d = i5;
        int size2 = pl5Var.S2.g.size() + i5;
        this.J = size2;
        this.e = size2;
        if (pl5Var.S2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.J;
            this.f = i6;
            int size3 = pl5Var.S2.j.size() + i6;
            this.J = size3;
            this.h = size3;
        }
        if (pl5Var.S2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.J;
            this.n = i7;
            int size4 = pl5Var.S2.m.size() + i7;
            this.J = size4;
            this.r = size4;
        }
        if (pl5Var.S2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.J;
            this.s = i8;
            int size5 = pl5Var.S2.l.size() + i8;
            this.J = size5;
            this.w = size5;
        }
        if (pl5Var.c1()) {
            int i9 = this.J;
            this.y = i9;
            this.J = i9 + 2;
            this.H = i9 + 1;
        } else if (((!yg2.T(pl5Var.R2) || ((chat2 = pl5Var.R2) != null && chat2.megagroup)) && yg2.B(pl5Var.R2)) || (yg2.T(pl5Var.R2) && (chat = pl5Var.R2) != null && !chat.megagroup && yg2.t0(chat))) {
            int i10 = this.J;
            this.J = i10 + 1;
            this.x = i10;
        }
        int i11 = this.J;
        this.J = i11 + 1;
        this.I = i11;
    }

    @Override // to9
    public final int b() {
        return this.J;
    }

    @Override // to9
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

    @Override // to9
    public final void f() {
        E();
        super.f();
    }

    @Override // to9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // to9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // to9
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // to9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // to9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // to9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        al5 al5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        xg2 xg2Var;
        al5 al5Var2;
        pl5 pl5Var = this.Q;
        ArrayList arrayList = pl5Var.w2;
        ArrayList arrayList2 = pl5Var.y2;
        ArrayList arrayList3 = pl5Var.i2;
        ArrayList arrayList4 = pl5Var.x2;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            xn5 xn5Var = (xn5) view;
            if (i == this.y) {
                int u0 = ord.u0(ord.p6, pl5Var.K0);
                xn5Var.a(u0, u0);
                xn5Var.b(R.drawable.msg_contact_add, qo6.M0(2131742870, null), true);
                return;
            } else {
                if (i == this.H) {
                    int u02 = ord.u0(ord.p6, pl5Var.K0);
                    xn5Var.a(u02, u02);
                    xn5Var.b(R.drawable.msg_link2, qo6.M0(2131742865, null), false);
                    return;
                }
                int U0 = an.U0(pl5Var.G1.getTag() != null ? 1.0f : 0.0f, 1.0f, ord.v0(null, ord.Ug, false), ord.v0(null, ord.Xg, false));
                xn5Var.a(U0, U0);
                if (!yg2.T(pl5Var.R2) || (chat = pl5Var.R2) == null || chat.megagroup || !yg2.t0(chat)) {
                    xn5Var.b(R.drawable.msg_contact_add, qo6.M0(2131742818, null), false);
                    return;
                } else {
                    xn5Var.b(R.drawable.msg_link, qo6.M0(2131742781, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            do5 do5Var = (do5) view;
            int i3 = i - this.d;
            if (pl5Var.k2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < pl5Var.S2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) pl5Var.S2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long F1 = vh7.F1(groupCallParticipant.peer);
                long F12 = vh7.F1(pl5Var.t2);
                if (F1 == F12 && (al5Var = pl5Var.a4) != null) {
                    fileLocation = al5Var.c;
                }
                float f = fileLocation != null ? pl5Var.a4.a : 1.0f;
                boolean z4 = do5Var.getParticipant() != null && vh7.F1(do5Var.getParticipant().peer) == F1;
                do5Var.e(pl5Var.m1, groupCallParticipant, pl5Var.S2, F12, fileLocation, z4);
                zn5 zn5Var = do5Var.y;
                zn5Var.setProgress(f);
                if (f < 1.0f) {
                    an.Y3(zn5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    an.Y3(zn5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                wl5 wl5Var = (wl5) view;
                xg2 participant = wl5Var.getParticipant();
                int i4 = i - this.K;
                wl5Var.a = pl5Var.l1.i(i);
                if (pl5Var.k2) {
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        xg2Var = (xg2) arrayList4.get(i4);
                    }
                    xg2Var = null;
                } else {
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        xg2Var = (xg2) arrayList3.get(i4);
                    }
                    xg2Var = null;
                }
                if (xg2Var != null) {
                    if (vh7.F1(xg2Var.a.peer) == vh7.F1(pl5Var.t2) && (al5Var2 = pl5Var.a4) != null) {
                        fileLocation = al5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = pl5Var.a4.a;
                    }
                    if (wl5Var.getParticipant() != null) {
                        wl5Var.getParticipant().equals(xg2Var);
                    }
                    wl5Var.d = xg2Var;
                }
                if (participant == null || participant.equals(xg2Var) || !wl5Var.e || wl5Var.getRenderer() == null) {
                    return;
                }
                pl5Var.A0(wl5Var, false);
                pl5Var.A0(wl5Var, true);
                return;
            }
            return;
        }
        xl5 xl5Var = (xl5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= pl5Var.S2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= pl5Var.S2.l.size()) {
                if (pl5Var.k2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < pl5Var.S2.j.size()) {
                    l = (Long) pl5Var.S2.j.get(i5);
                    vg2 vg2Var = (vg2) pl5Var.S2.k.get(l);
                    z = vg2Var != null && vg2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) pl5Var.S2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = pl5Var.a;
                i5b i5bVar = xl5Var.c;
                i5b i5bVar2 = xl5Var.b;
                vg0 vg0Var = xl5Var.a;
                TLRPC.User b2 = kq7.w1(i8).b2(l);
                xl5Var.f = b2;
                je0 je0Var = xl5Var.e;
                if (b2 == null) {
                    je0Var.f(21);
                } else {
                    je0Var.q(b2);
                }
                i5bVar2.l(zfe.r(xl5Var.f), false);
                vg0Var.getImageReceiver().d = i8;
                vg0Var.g(xl5Var.f, je0Var);
                i5bVar.l(qo6.M0(z3 ? 2131745019 : z2 ? 2131745020 : z ? 2131751747 : 2131748747, null), false);
                float f3 = 0.5f;
                vg0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                i5bVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                i5bVar.setAlpha(f3);
                ImageView imageView = xl5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) pl5Var.S2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new hl5(this, launchActivity);
            } else if (i == 2) {
                il5 il5Var = new il5(launchActivity);
                il5Var.n = ord.ah;
                Paint paint = new Paint();
                il5Var.h = paint;
                paint.setColor(ord.v0(null, ord.Pg, false));
                il5Var.e = new je0((krd) null);
                vg0 vg0Var = new vg0(launchActivity);
                il5Var.a = vg0Var;
                vg0Var.setRoundRadius(an.M(24.0f));
                boolean z = qo6.a0;
                il5Var.addView(vg0Var, tzg.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                i5b i5bVar = new i5b(launchActivity);
                il5Var.b = i5bVar;
                qsd.W(i5bVar, ord.Wg, null);
                i5bVar.setTypeface(an.o());
                i5bVar.setTextSize(16);
                i5bVar.setGravity((qo6.a0 ? 5 : 3) | 48);
                boolean z2 = qo6.a0;
                il5Var.addView(i5bVar, tzg.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                i5b i5bVar2 = new i5b(launchActivity);
                il5Var.c = i5bVar2;
                i5bVar2.setTextSize(15);
                i5bVar2.setGravity((qo6.a0 ? 5 : 3) | 48);
                i5bVar2.setTextColor(ord.v0(null, il5Var.n, false));
                i5bVar2.l(qo6.M0(2131748747, null), false);
                boolean z3 = qo6.a0;
                il5Var.addView(i5bVar2, tzg.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                il5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, an.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(ord.v0(null, il5Var.n, false), PorterDuff.Mode.MULTIPLY));
                il5Var.addView(imageView, tzg.d(48, -1.0f, (qo6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                il5Var.setWillNotDraw(false);
                il5Var.setFocusable(true);
                view = il5Var;
            } else if (i == 4) {
                view2 = new jl5(this, launchActivity);
            } else if (i != 5) {
                pl5 pl5Var = this.Q;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, an.M(10.0f));
                    boolean W = yg2.W(pl5Var.R2);
                    k5 k5Var = pl5Var.m1;
                    if (W) {
                        textView.setText(qo6.a0(null, null, 2131742894, qo6.G(kq7.w1(k5Var.a).r4.d1.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(qo6.a0(null, null, 2131742670, qo6.G(kq7.w1(k5Var.a).r4.d1.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (pl5Var.h2 == null) {
                        pl5Var.h2 = new dl5();
                    }
                    view2 = new wb(launchActivity, pl5Var.h2);
                }
            } else {
                view = new ga2(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            gl5 gl5Var = new gl5(launchActivity);
            gl5Var.h = 67;
            gl5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            gl5Var.r = paint2;
            paint2.setColor(ord.v0(null, ord.Pg, false));
            gl5Var.e = (byte) 23;
            i5b i5bVar3 = new i5b(launchActivity);
            gl5Var.a = i5bVar3;
            qsd.W(i5bVar3, ord.A6, null);
            i5bVar3.setTextSize(16);
            i5bVar3.setGravity(qo6.a0 ? 5 : 3);
            i5bVar3.setImportantForAccessibility(2);
            gl5Var.addView(i5bVar3);
            i5b i5bVar4 = new i5b(launchActivity);
            gl5Var.b = i5bVar4;
            qsd.W(i5bVar4, ord.C6, null);
            i5bVar4.setTextSize(16);
            i5bVar4.setGravity(qo6.a0 ? 3 : 5);
            i5bVar4.setImportantForAccessibility(2);
            gl5Var.addView(i5bVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            gl5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            qsd.s(imageView2, ord.g6, null, PorterDuff.Mode.MULTIPLY);
            gl5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            gl5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            gl5Var.addView(imageView3);
            gl5Var.setFocusable(true);
            view = gl5Var;
        }
        return qz6.h(view, view, -1, -2);
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        ik5 ik5Var = this.Q.G1;
        int i = pp9Var.f;
        View view = pp9Var.a;
        if (i == 1) {
            do5 do5Var = (do5) view;
            int i2 = ik5Var.getTag() != null ? ord.ah : ord.Vg;
            do5Var.f(i2, ord.v0(null, i2, false));
            do5Var.setDrawDivider(pp9Var.b() != this.J - 2);
            return;
        }
        if (i == 2) {
            xl5 xl5Var = (xl5) view;
            int i3 = ik5Var.getTag() != null ? ord.ah : ord.Vg;
            xl5Var.a(i3, ord.v0(null, i3, false));
            xl5Var.setDrawDivider(pp9Var.b() != this.J - 2);
        }
    }
}
