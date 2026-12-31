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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class md5 extends qb9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final /* synthetic */ rd5 Q;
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

    public md5(rd5 rd5Var, LaunchActivity launchActivity) {
        this.Q = rd5Var;
        this.c = launchActivity;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        iqb iqbVar;
        iqb iqbVar2;
        rd5 rd5Var = this.Q;
        ArrayList arrayList = rd5Var.i2;
        ed2 ed2Var = rd5Var.S2;
        if (ed2Var == null || ed2Var.k() || rd5Var.k2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.J = 0;
        this.P = rd5Var.S2.d.h(z77.G1(rd5Var.t2)) >= 0;
        if (rd5Var.c1()) {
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
        if (!arrayList.isEmpty() && rd5Var.B0() && rd5Var.S2.b.participants_count > gg7.w1(rd5Var.m1.a).r4.e1.f()) {
            int i4 = this.J;
            this.J = i4 + 1;
            this.N = i4;
        }
        int i5 = this.J;
        this.d = i5;
        int size2 = rd5Var.S2.g.size() + i5;
        this.J = size2;
        this.e = size2;
        if (rd5Var.S2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.J;
            this.f = i6;
            int size3 = rd5Var.S2.j.size() + i6;
            this.J = size3;
            this.h = size3;
        }
        if (rd5Var.S2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.J;
            this.n = i7;
            int size4 = rd5Var.S2.m.size() + i7;
            this.J = size4;
            this.r = size4;
        }
        if (rd5Var.S2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.J;
            this.s = i8;
            int size5 = rd5Var.S2.l.size() + i8;
            this.J = size5;
            this.w = size5;
        }
        if (rd5Var.c1()) {
            int i9 = this.J;
            this.y = i9;
            this.J = i9 + 2;
            this.H = i9 + 1;
        } else if (((!gd2.T(rd5Var.R2) || ((iqbVar2 = rd5Var.R2) != null && iqbVar2.megagroup)) && gd2.B(rd5Var.R2)) || (gd2.T(rd5Var.R2) && (iqbVar = rd5Var.R2) != null && !iqbVar.megagroup && gd2.t0(iqbVar))) {
            int i10 = this.J;
            this.J = i10 + 1;
            this.x = i10;
        }
        int i11 = this.J;
        this.J = i11 + 1;
        this.I = i11;
    }

    @Override // vb9
    public final int b() {
        return this.J;
    }

    @Override // vb9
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

    @Override // vb9
    public final void f() {
        E();
        super.f();
    }

    @Override // vb9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // vb9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // vb9
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // vb9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // vb9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // vb9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        iqb iqbVar;
        xyb xybVar;
        cd5 cd5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        fd2 fd2Var;
        cd5 cd5Var2;
        rd5 rd5Var = this.Q;
        ArrayList arrayList = rd5Var.w2;
        ArrayList arrayList2 = rd5Var.y2;
        ArrayList arrayList3 = rd5Var.i2;
        ArrayList arrayList4 = rd5Var.x2;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            pf5 pf5Var = (pf5) view;
            if (i == this.y) {
                int u0 = ave.u0(ave.p6, rd5Var.K0);
                pf5Var.a(u0, u0);
                pf5Var.b(R.drawable.msg_contact_add, rf6.M0(2131742833, null), true);
                return;
            } else {
                if (i == this.H) {
                    int u02 = ave.u0(ave.p6, rd5Var.K0);
                    pf5Var.a(u02, u02);
                    pf5Var.b(R.drawable.msg_link2, rf6.M0(2131742828, null), false);
                    return;
                }
                int U0 = pm.U0(rd5Var.G1.getTag() != null ? 1.0f : 0.0f, 1.0f, ave.v0(null, ave.Ug, false), ave.v0(null, ave.Xg, false));
                pf5Var.a(U0, U0);
                if (!gd2.T(rd5Var.R2) || (iqbVar = rd5Var.R2) == null || iqbVar.megagroup || !gd2.t0(iqbVar)) {
                    pf5Var.b(R.drawable.msg_contact_add, rf6.M0(2131742781, null), false);
                    return;
                } else {
                    pf5Var.b(R.drawable.msg_link, rf6.M0(2131742744, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            vf5 vf5Var = (vf5) view;
            int i3 = i - this.d;
            if (rd5Var.k2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    xybVar = (xyb) arrayList.get(i3);
                }
                xybVar = null;
            } else {
                if (i3 >= 0 && i3 < rd5Var.S2.g.size()) {
                    xybVar = (xyb) rd5Var.S2.g.get(i3);
                }
                xybVar = null;
            }
            if (xybVar != null) {
                long G1 = z77.G1(xybVar.peer);
                long G12 = z77.G1(rd5Var.t2);
                if (G1 == G12 && (cd5Var = rd5Var.a4) != null) {
                    fileLocation = cd5Var.c;
                }
                float f = fileLocation != null ? rd5Var.a4.a : 1.0f;
                boolean z4 = vf5Var.getParticipant() != null && z77.G1(vf5Var.getParticipant().peer) == G1;
                vf5Var.e(rd5Var.m1, xybVar, rd5Var.S2, G12, fileLocation, z4);
                rf5 rf5Var = vf5Var.y;
                rf5Var.setProgress(f);
                if (f < 1.0f) {
                    pm.Y3(rf5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    pm.Y3(rf5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                xd5 xd5Var = (xd5) view;
                fd2 participant = xd5Var.getParticipant();
                int i4 = i - this.K;
                xd5Var.a = rd5Var.l1.i(i);
                if (rd5Var.k2) {
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        fd2Var = (fd2) arrayList4.get(i4);
                    }
                    fd2Var = null;
                } else {
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        fd2Var = (fd2) arrayList3.get(i4);
                    }
                    fd2Var = null;
                }
                if (fd2Var != null) {
                    if (z77.G1(fd2Var.a.peer) == z77.G1(rd5Var.t2) && (cd5Var2 = rd5Var.a4) != null) {
                        fileLocation = cd5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = rd5Var.a4.a;
                    }
                    if (xd5Var.getParticipant() != null) {
                        xd5Var.getParticipant().equals(fd2Var);
                    }
                    xd5Var.d = fd2Var;
                }
                if (participant == null || participant.equals(fd2Var) || !xd5Var.e || xd5Var.getRenderer() == null) {
                    return;
                }
                rd5Var.z0(xd5Var, false);
                rd5Var.z0(xd5Var, true);
                return;
            }
            return;
        }
        yd5 yd5Var = (yd5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= rd5Var.S2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= rd5Var.S2.l.size()) {
                if (rd5Var.k2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < rd5Var.S2.j.size()) {
                    l = (Long) rd5Var.S2.j.get(i5);
                    dd2 dd2Var = (dd2) rd5Var.S2.k.get(l);
                    z = dd2Var != null && dd2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) rd5Var.S2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = rd5Var.a;
                kpa kpaVar = yd5Var.c;
                kpa kpaVar2 = yd5Var.b;
                wf0 wf0Var = yd5Var.a;
                s8d b2 = gg7.w1(i8).b2(l);
                yd5Var.f = b2;
                nd0 nd0Var = yd5Var.e;
                if (b2 == null) {
                    nd0Var.f(21);
                } else {
                    nd0Var.p(b2);
                }
                kpaVar2.l(iif.r(yd5Var.f), false);
                wf0Var.getImageReceiver().d = i8;
                wf0Var.g(yd5Var.f, nd0Var);
                kpaVar.l(rf6.M0(z3 ? 2131744986 : z2 ? 2131744987 : z ? 2131751747 : 2131748747, null), false);
                float f3 = 0.5f;
                wf0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                kpaVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                kpaVar.setAlpha(f3);
                ImageView imageView = yd5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) rd5Var.S2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new jd5(this, launchActivity);
            } else if (i == 2) {
                kd5 kd5Var = new kd5(launchActivity);
                kd5Var.n = ave.ah;
                Paint paint = new Paint();
                kd5Var.h = paint;
                paint.setColor(ave.v0(null, ave.Pg, false));
                kd5Var.e = new nd0((wue) null);
                wf0 wf0Var = new wf0(launchActivity);
                kd5Var.a = wf0Var;
                wf0Var.setRoundRadius(pm.M(24.0f));
                boolean z = rf6.a0;
                kd5Var.addView(wf0Var, g2i.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                kpa kpaVar = new kpa(launchActivity);
                kd5Var.b = kpaVar;
                bwe.W(kpaVar, ave.Wg, null);
                kpaVar.setTypeface(pm.o());
                kpaVar.setTextSize(16);
                kpaVar.setGravity((rf6.a0 ? 5 : 3) | 48);
                boolean z2 = rf6.a0;
                kd5Var.addView(kpaVar, g2i.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                kpa kpaVar2 = new kpa(launchActivity);
                kd5Var.c = kpaVar2;
                kpaVar2.setTextSize(15);
                kpaVar2.setGravity((rf6.a0 ? 5 : 3) | 48);
                kpaVar2.setTextColor(ave.v0(null, kd5Var.n, false));
                kpaVar2.l(rf6.M0(2131748747, null), false);
                boolean z3 = rf6.a0;
                kd5Var.addView(kpaVar2, g2i.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                kd5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, pm.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(ave.v0(null, kd5Var.n, false), PorterDuff.Mode.MULTIPLY));
                kd5Var.addView(imageView, g2i.d(48, -1.0f, (rf6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                kd5Var.setWillNotDraw(false);
                kd5Var.setFocusable(true);
                view = kd5Var;
            } else if (i == 4) {
                view2 = new ld5(this, launchActivity);
            } else if (i != 5) {
                rd5 rd5Var = this.Q;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, pm.M(10.0f));
                    boolean W = gd2.W(rd5Var.R2);
                    l5 l5Var = rd5Var.m1;
                    if (W) {
                        textView.setText(rf6.a0(null, null, 2131742857, rf6.G(gg7.w1(l5Var.a).r4.e1.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(rf6.a0(null, null, 2131742633, rf6.G(gg7.w1(l5Var.a).r4.e1.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (rd5Var.h2 == null) {
                        rd5Var.h2 = new fd5();
                    }
                    view2 = new wb(launchActivity, rd5Var.h2);
                }
            } else {
                view = new b72(launchActivity, (byte) 10);
            }
            view = view2;
        } else {
            id5 id5Var = new id5(launchActivity);
            id5Var.h = 67;
            id5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            id5Var.r = paint2;
            paint2.setColor(ave.v0(null, ave.Pg, false));
            id5Var.e = (byte) 23;
            kpa kpaVar3 = new kpa(launchActivity);
            id5Var.a = kpaVar3;
            bwe.W(kpaVar3, ave.A6, null);
            kpaVar3.setTextSize(16);
            kpaVar3.setGravity(rf6.a0 ? 5 : 3);
            kpaVar3.setImportantForAccessibility(2);
            id5Var.addView(kpaVar3);
            kpa kpaVar4 = new kpa(launchActivity);
            id5Var.b = kpaVar4;
            bwe.W(kpaVar4, ave.C6, null);
            kpaVar4.setTextSize(16);
            kpaVar4.setGravity(rf6.a0 ? 3 : 5);
            kpaVar4.setImportantForAccessibility(2);
            id5Var.addView(kpaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            id5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            bwe.s(imageView2, ave.g6, null, PorterDuff.Mode.MULTIPLY);
            id5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            id5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            id5Var.addView(imageView3);
            id5Var.setFocusable(true);
            view = id5Var;
        }
        return zo6.j(view, view, -1, -2);
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        pz0 pz0Var = this.Q.G1;
        int i = rc9Var.f;
        View view = rc9Var.a;
        if (i == 1) {
            vf5 vf5Var = (vf5) view;
            int i2 = pz0Var.getTag() != null ? ave.ah : ave.Vg;
            vf5Var.f(i2, ave.v0(null, i2, false));
            vf5Var.setDrawDivider(rc9Var.b() != this.J - 2);
            return;
        }
        if (i == 2) {
            yd5 yd5Var = (yd5) view;
            int i3 = pz0Var.getTag() != null ? ave.ah : ave.Vg;
            yd5Var.a(i3, ave.v0(null, i3, false));
            yd5Var.setDrawDivider(rc9Var.b() != this.J - 2);
        }
    }
}
