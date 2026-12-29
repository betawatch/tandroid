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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jg5 extends bh9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final /* synthetic */ og5 Q;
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

    public jg5(og5 og5Var, LaunchActivity launchActivity) {
        this.Q = og5Var;
        this.c = launchActivity;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        bxb bxbVar;
        bxb bxbVar2;
        og5 og5Var = this.Q;
        ArrayList arrayList = og5Var.i2;
        oe2 oe2Var = og5Var.S2;
        if (oe2Var == null || oe2Var.k() || og5Var.k2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.J = 0;
        this.P = og5Var.S2.d.h(dc7.G1(og5Var.t2)) >= 0;
        if (og5Var.c1()) {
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
        if (!arrayList.isEmpty() && og5Var.C0() && og5Var.S2.b.participants_count > mk7.w1(og5Var.m1.a).r4.e1.f()) {
            int i4 = this.J;
            this.J = i4 + 1;
            this.N = i4;
        }
        int i5 = this.J;
        this.d = i5;
        int size2 = og5Var.S2.g.size() + i5;
        this.J = size2;
        this.e = size2;
        if (og5Var.S2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.J;
            this.f = i6;
            int size3 = og5Var.S2.j.size() + i6;
            this.J = size3;
            this.h = size3;
        }
        if (og5Var.S2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.J;
            this.n = i7;
            int size4 = og5Var.S2.m.size() + i7;
            this.J = size4;
            this.r = size4;
        }
        if (og5Var.S2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.J;
            this.s = i8;
            int size5 = og5Var.S2.l.size() + i8;
            this.J = size5;
            this.w = size5;
        }
        if (og5Var.c1()) {
            int i9 = this.J;
            this.y = i9;
            this.J = i9 + 2;
            this.H = i9 + 1;
        } else if (((!qe2.T(og5Var.R2) || ((bxbVar2 = og5Var.R2) != null && bxbVar2.megagroup)) && qe2.B(og5Var.R2)) || (qe2.T(og5Var.R2) && (bxbVar = og5Var.R2) != null && !bxbVar.megagroup && qe2.t0(bxbVar))) {
            int i10 = this.J;
            this.J = i10 + 1;
            this.x = i10;
        }
        int i11 = this.J;
        this.J = i11 + 1;
        this.I = i11;
    }

    @Override // gh9
    public final int b() {
        return this.J;
    }

    @Override // gh9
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

    @Override // gh9
    public final void f() {
        E();
        super.f();
    }

    @Override // gh9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // gh9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // gh9
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // gh9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // gh9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // gh9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        bxb bxbVar;
        u3c u3cVar;
        zf5 zf5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        pe2 pe2Var;
        zf5 zf5Var2;
        og5 og5Var = this.Q;
        ArrayList arrayList = og5Var.w2;
        ArrayList arrayList2 = og5Var.y2;
        ArrayList arrayList3 = og5Var.i2;
        ArrayList arrayList4 = og5Var.x2;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            oi5 oi5Var = (oi5) view;
            if (i == this.y) {
                int u0 = yle.u0(yle.p6, og5Var.K0);
                oi5Var.a(u0, u0);
                oi5Var.b(R.drawable.msg_contact_add, fj6.M0(2131742835, null), true);
                return;
            } else {
                if (i == this.H) {
                    int u02 = yle.u0(yle.p6, og5Var.K0);
                    oi5Var.a(u02, u02);
                    oi5Var.b(R.drawable.msg_link2, fj6.M0(2131742830, null), false);
                    return;
                }
                int U0 = nm.U0(og5Var.G1.getTag() != null ? 1.0f : 0.0f, 1.0f, yle.v0(null, yle.Ug, false), yle.v0(null, yle.Xg, false));
                oi5Var.a(U0, U0);
                if (!qe2.T(og5Var.R2) || (bxbVar = og5Var.R2) == null || bxbVar.megagroup || !qe2.t0(bxbVar)) {
                    oi5Var.b(R.drawable.msg_contact_add, fj6.M0(2131742783, null), false);
                    return;
                } else {
                    oi5Var.b(R.drawable.msg_link, fj6.M0(2131742746, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            ui5 ui5Var = (ui5) view;
            int i3 = i - this.d;
            if (og5Var.k2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    u3cVar = (u3c) arrayList.get(i3);
                }
                u3cVar = null;
            } else {
                if (i3 >= 0 && i3 < og5Var.S2.g.size()) {
                    u3cVar = (u3c) og5Var.S2.g.get(i3);
                }
                u3cVar = null;
            }
            if (u3cVar != null) {
                long G1 = dc7.G1(u3cVar.peer);
                long G12 = dc7.G1(og5Var.t2);
                if (G1 == G12 && (zf5Var = og5Var.a4) != null) {
                    fileLocation = zf5Var.c;
                }
                float f = fileLocation != null ? og5Var.a4.a : 1.0f;
                boolean z4 = ui5Var.getParticipant() != null && dc7.G1(ui5Var.getParticipant().peer) == G1;
                ui5Var.e(og5Var.m1, u3cVar, og5Var.S2, G12, fileLocation, z4);
                qi5 qi5Var = ui5Var.y;
                qi5Var.setProgress(f);
                if (f < 1.0f) {
                    nm.Y3(qi5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    nm.Y3(qi5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                ug5 ug5Var = (ug5) view;
                pe2 participant = ug5Var.getParticipant();
                int i4 = i - this.K;
                ug5Var.a = og5Var.l1.i(i);
                if (og5Var.k2) {
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        pe2Var = (pe2) arrayList4.get(i4);
                    }
                    pe2Var = null;
                } else {
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        pe2Var = (pe2) arrayList3.get(i4);
                    }
                    pe2Var = null;
                }
                if (pe2Var != null) {
                    if (dc7.G1(pe2Var.a.peer) == dc7.G1(og5Var.t2) && (zf5Var2 = og5Var.a4) != null) {
                        fileLocation = zf5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = og5Var.a4.a;
                    }
                    if (ug5Var.getParticipant() != null) {
                        ug5Var.getParticipant().equals(pe2Var);
                    }
                    ug5Var.d = pe2Var;
                }
                if (participant == null || participant.equals(pe2Var) || !ug5Var.e || ug5Var.getRenderer() == null) {
                    return;
                }
                og5Var.A0(ug5Var, false);
                og5Var.A0(ug5Var, true);
                return;
            }
            return;
        }
        vg5 vg5Var = (vg5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= og5Var.S2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= og5Var.S2.l.size()) {
                if (og5Var.k2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < og5Var.S2.j.size()) {
                    l = (Long) og5Var.S2.j.get(i5);
                    ne2 ne2Var = (ne2) og5Var.S2.k.get(l);
                    z = ne2Var != null && ne2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) og5Var.S2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = og5Var.a;
                bwa bwaVar = vg5Var.c;
                bwa bwaVar2 = vg5Var.b;
                cg0 cg0Var = vg5Var.a;
                k2d b2 = mk7.w1(i8).b2(l);
                vg5Var.f = b2;
                sd0 sd0Var = vg5Var.e;
                if (b2 == null) {
                    sd0Var.f(21);
                } else {
                    sd0Var.p(b2);
                }
                bwaVar2.l(faf.r(vg5Var.f), false);
                cg0Var.getImageReceiver().d = i8;
                cg0Var.g(vg5Var.f, sd0Var);
                bwaVar.l(fj6.M0(z3 ? 2131744986 : z2 ? 2131744987 : z ? 2131751747 : 2131748747, null), false);
                float f3 = 0.5f;
                cg0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                bwaVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                bwaVar.setAlpha(f3);
                ImageView imageView = vg5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) og5Var.S2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new gg5(this, launchActivity);
            } else if (i == 2) {
                hg5 hg5Var = new hg5(launchActivity);
                hg5Var.n = yle.ah;
                Paint paint = new Paint();
                hg5Var.h = paint;
                paint.setColor(yle.v0(null, yle.Pg, false));
                hg5Var.e = new sd0((ule) null);
                cg0 cg0Var = new cg0(launchActivity);
                hg5Var.a = cg0Var;
                cg0Var.setRoundRadius(nm.M(24.0f));
                boolean z = fj6.a0;
                hg5Var.addView(cg0Var, euh.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                bwa bwaVar = new bwa(launchActivity);
                hg5Var.b = bwaVar;
                ane.W(bwaVar, yle.Wg, null);
                bwaVar.setTypeface(nm.o());
                bwaVar.setTextSize(16);
                bwaVar.setGravity((fj6.a0 ? 5 : 3) | 48);
                boolean z2 = fj6.a0;
                hg5Var.addView(bwaVar, euh.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                bwa bwaVar2 = new bwa(launchActivity);
                hg5Var.c = bwaVar2;
                bwaVar2.setTextSize(15);
                bwaVar2.setGravity((fj6.a0 ? 5 : 3) | 48);
                bwaVar2.setTextColor(yle.v0(null, hg5Var.n, false));
                bwaVar2.l(fj6.M0(2131748747, null), false);
                boolean z3 = fj6.a0;
                hg5Var.addView(bwaVar2, euh.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                hg5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, nm.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(yle.v0(null, hg5Var.n, false), PorterDuff.Mode.MULTIPLY));
                hg5Var.addView(imageView, euh.d(48, -1.0f, (fj6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                hg5Var.setWillNotDraw(false);
                hg5Var.setFocusable(true);
                view = hg5Var;
            } else if (i == 4) {
                view2 = new ig5(this, launchActivity);
            } else if (i != 5) {
                og5 og5Var = this.Q;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, nm.M(10.0f));
                    boolean W = qe2.W(og5Var.R2);
                    j5 j5Var = og5Var.m1;
                    if (W) {
                        textView.setText(fj6.a0(null, null, 2131742859, fj6.G(mk7.w1(j5Var.a).r4.e1.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(fj6.a0(null, null, 2131742635, fj6.G(mk7.w1(j5Var.a).r4.e1.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (og5Var.h2 == null) {
                        og5Var.h2 = new cg5();
                    }
                    view2 = new ub(launchActivity, og5Var.h2);
                }
            } else {
                view = new h82(launchActivity, (byte) 10);
            }
            view = view2;
        } else {
            fg5 fg5Var = new fg5(launchActivity);
            fg5Var.h = 67;
            fg5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            fg5Var.r = paint2;
            paint2.setColor(yle.v0(null, yle.Pg, false));
            fg5Var.e = (byte) 23;
            bwa bwaVar3 = new bwa(launchActivity);
            fg5Var.a = bwaVar3;
            ane.W(bwaVar3, yle.A6, null);
            bwaVar3.setTextSize(16);
            bwaVar3.setGravity(fj6.a0 ? 5 : 3);
            bwaVar3.setImportantForAccessibility(2);
            fg5Var.addView(bwaVar3);
            bwa bwaVar4 = new bwa(launchActivity);
            fg5Var.b = bwaVar4;
            ane.W(bwaVar4, yle.C6, null);
            bwaVar4.setTextSize(16);
            bwaVar4.setGravity(fj6.a0 ? 3 : 5);
            bwaVar4.setImportantForAccessibility(2);
            fg5Var.addView(bwaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            fg5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            ane.s(imageView2, yle.g6, null, PorterDuff.Mode.MULTIPLY);
            fg5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            fg5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            fg5Var.addView(imageView3);
            fg5Var.setFocusable(true);
            view = fg5Var;
        }
        return zt6.i(view, view, -1, -2);
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        a01 a01Var = this.Q.G1;
        int i = ci9Var.f;
        View view = ci9Var.a;
        if (i == 1) {
            ui5 ui5Var = (ui5) view;
            int i2 = a01Var.getTag() != null ? yle.ah : yle.Vg;
            ui5Var.f(i2, yle.v0(null, i2, false));
            ui5Var.setDrawDivider(ci9Var.b() != this.J - 2);
            return;
        }
        if (i == 2) {
            vg5 vg5Var = (vg5) view;
            int i3 = a01Var.getTag() != null ? yle.ah : yle.Vg;
            vg5Var.a(i3, yle.v0(null, i3, false));
            vg5Var.setDrawDivider(ci9Var.b() != this.J - 2);
        }
    }
}
