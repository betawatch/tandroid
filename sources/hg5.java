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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hg5 extends jf9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final /* synthetic */ mg5 Q;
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

    public hg5(mg5 mg5Var, LaunchActivity launchActivity) {
        this.Q = mg5Var;
        this.c = launchActivity;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        tub tubVar;
        tub tubVar2;
        mg5 mg5Var = this.Q;
        ArrayList arrayList = mg5Var.i2;
        ne2 ne2Var = mg5Var.S2;
        if (ne2Var == null || ne2Var.k() || mg5Var.k2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.J = 0;
        this.P = mg5Var.S2.d.h(xa7.G1(mg5Var.t2)) >= 0;
        if (mg5Var.c1()) {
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
        if (!arrayList.isEmpty() && mg5Var.C0() && mg5Var.S2.b.participants_count > gj7.w1(mg5Var.m1.a).r4.c1.f()) {
            int i4 = this.J;
            this.J = i4 + 1;
            this.N = i4;
        }
        int i5 = this.J;
        this.d = i5;
        int size2 = mg5Var.S2.g.size() + i5;
        this.J = size2;
        this.e = size2;
        if (mg5Var.S2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.J;
            this.f = i6;
            int size3 = mg5Var.S2.j.size() + i6;
            this.J = size3;
            this.h = size3;
        }
        if (mg5Var.S2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.J;
            this.n = i7;
            int size4 = mg5Var.S2.m.size() + i7;
            this.J = size4;
            this.r = size4;
        }
        if (mg5Var.S2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.J;
            this.s = i8;
            int size5 = mg5Var.S2.l.size() + i8;
            this.J = size5;
            this.w = size5;
        }
        if (mg5Var.c1()) {
            int i9 = this.J;
            this.y = i9;
            this.J = i9 + 2;
            this.H = i9 + 1;
        } else if (((!pe2.T(mg5Var.R2) || ((tubVar2 = mg5Var.R2) != null && tubVar2.megagroup)) && pe2.B(mg5Var.R2)) || (pe2.T(mg5Var.R2) && (tubVar = mg5Var.R2) != null && !tubVar.megagroup && pe2.t0(tubVar))) {
            int i10 = this.J;
            this.J = i10 + 1;
            this.x = i10;
        }
        int i11 = this.J;
        this.J = i11 + 1;
        this.I = i11;
    }

    @Override // of9
    public final int b() {
        return this.J;
    }

    @Override // of9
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

    @Override // of9
    public final void f() {
        E();
        super.f();
    }

    @Override // of9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // of9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // of9
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // of9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // of9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // of9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        tub tubVar;
        d1c d1cVar;
        xf5 xf5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        oe2 oe2Var;
        xf5 xf5Var2;
        mg5 mg5Var = this.Q;
        ArrayList arrayList = mg5Var.w2;
        ArrayList arrayList2 = mg5Var.y2;
        ArrayList arrayList3 = mg5Var.i2;
        ArrayList arrayList4 = mg5Var.x2;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            mi5 mi5Var = (mi5) view;
            if (i == this.y) {
                int u0 = aje.u0(aje.p6, mg5Var.K0);
                mi5Var.a(u0, u0);
                mi5Var.b(R.drawable.msg_contact_add, ki6.M0(2131742870, null), true);
                return;
            } else {
                if (i == this.H) {
                    int u02 = aje.u0(aje.p6, mg5Var.K0);
                    mi5Var.a(u02, u02);
                    mi5Var.b(R.drawable.msg_link2, ki6.M0(2131742865, null), false);
                    return;
                }
                int U0 = nm.U0(mg5Var.G1.getTag() != null ? 1.0f : 0.0f, 1.0f, aje.v0(null, aje.Ug, false), aje.v0(null, aje.Xg, false));
                mi5Var.a(U0, U0);
                if (!pe2.T(mg5Var.R2) || (tubVar = mg5Var.R2) == null || tubVar.megagroup || !pe2.t0(tubVar)) {
                    mi5Var.b(R.drawable.msg_contact_add, ki6.M0(2131742818, null), false);
                    return;
                } else {
                    mi5Var.b(R.drawable.msg_link, ki6.M0(2131742781, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            si5 si5Var = (si5) view;
            int i3 = i - this.d;
            if (mg5Var.k2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    d1cVar = (d1c) arrayList.get(i3);
                }
                d1cVar = null;
            } else {
                if (i3 >= 0 && i3 < mg5Var.S2.g.size()) {
                    d1cVar = (d1c) mg5Var.S2.g.get(i3);
                }
                d1cVar = null;
            }
            if (d1cVar != null) {
                long G1 = xa7.G1(d1cVar.peer);
                long G12 = xa7.G1(mg5Var.t2);
                if (G1 == G12 && (xf5Var = mg5Var.a4) != null) {
                    fileLocation = xf5Var.c;
                }
                float f = fileLocation != null ? mg5Var.a4.a : 1.0f;
                boolean z4 = si5Var.getParticipant() != null && xa7.G1(si5Var.getParticipant().peer) == G1;
                si5Var.e(mg5Var.m1, d1cVar, mg5Var.S2, G12, fileLocation, z4);
                oi5 oi5Var = si5Var.y;
                oi5Var.setProgress(f);
                if (f < 1.0f) {
                    nm.Y3(oi5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    nm.Y3(oi5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                sg5 sg5Var = (sg5) view;
                oe2 participant = sg5Var.getParticipant();
                int i4 = i - this.K;
                sg5Var.a = mg5Var.l1.i(i);
                if (mg5Var.k2) {
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        oe2Var = (oe2) arrayList4.get(i4);
                    }
                    oe2Var = null;
                } else {
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        oe2Var = (oe2) arrayList3.get(i4);
                    }
                    oe2Var = null;
                }
                if (oe2Var != null) {
                    if (xa7.G1(oe2Var.a.peer) == xa7.G1(mg5Var.t2) && (xf5Var2 = mg5Var.a4) != null) {
                        fileLocation = xf5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = mg5Var.a4.a;
                    }
                    if (sg5Var.getParticipant() != null) {
                        sg5Var.getParticipant().equals(oe2Var);
                    }
                    sg5Var.d = oe2Var;
                }
                if (participant == null || participant.equals(oe2Var) || !sg5Var.e || sg5Var.getRenderer() == null) {
                    return;
                }
                mg5Var.A0(sg5Var, false);
                mg5Var.A0(sg5Var, true);
                return;
            }
            return;
        }
        tg5 tg5Var = (tg5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= mg5Var.S2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= mg5Var.S2.l.size()) {
                if (mg5Var.k2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < mg5Var.S2.j.size()) {
                    l = (Long) mg5Var.S2.j.get(i5);
                    me2 me2Var = (me2) mg5Var.S2.k.get(l);
                    z = me2Var != null && me2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) mg5Var.S2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = mg5Var.a;
                hua huaVar = tg5Var.c;
                hua huaVar2 = tg5Var.b;
                cg0 cg0Var = tg5Var.a;
                qzc b2 = gj7.w1(i8).b2(l);
                tg5Var.f = b2;
                sd0 sd0Var = tg5Var.e;
                if (b2 == null) {
                    sd0Var.f(21);
                } else {
                    sd0Var.p(b2);
                }
                huaVar2.l(n6f.r(tg5Var.f), false);
                cg0Var.getImageReceiver().d = i8;
                cg0Var.g(tg5Var.f, sd0Var);
                huaVar.l(ki6.M0(z3 ? 2131745019 : z2 ? 2131745020 : z ? 2131751747 : 2131748747, null), false);
                float f3 = 0.5f;
                cg0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                huaVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                huaVar.setAlpha(f3);
                ImageView imageView = tg5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) mg5Var.S2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new eg5(this, launchActivity);
            } else if (i == 2) {
                fg5 fg5Var = new fg5(launchActivity);
                fg5Var.n = aje.ah;
                Paint paint = new Paint();
                fg5Var.h = paint;
                paint.setColor(aje.v0(null, aje.Pg, false));
                fg5Var.e = new sd0((wie) null);
                cg0 cg0Var = new cg0(launchActivity);
                fg5Var.a = cg0Var;
                cg0Var.setRoundRadius(nm.M(24.0f));
                boolean z = ki6.a0;
                fg5Var.addView(cg0Var, nqh.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                hua huaVar = new hua(launchActivity);
                fg5Var.b = huaVar;
                cke.W(huaVar, aje.Wg, null);
                huaVar.setTypeface(nm.o());
                huaVar.setTextSize(16);
                huaVar.setGravity((ki6.a0 ? 5 : 3) | 48);
                boolean z2 = ki6.a0;
                fg5Var.addView(huaVar, nqh.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                hua huaVar2 = new hua(launchActivity);
                fg5Var.c = huaVar2;
                huaVar2.setTextSize(15);
                huaVar2.setGravity((ki6.a0 ? 5 : 3) | 48);
                huaVar2.setTextColor(aje.v0(null, fg5Var.n, false));
                huaVar2.l(ki6.M0(2131748747, null), false);
                boolean z3 = ki6.a0;
                fg5Var.addView(huaVar2, nqh.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                fg5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, nm.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(aje.v0(null, fg5Var.n, false), PorterDuff.Mode.MULTIPLY));
                fg5Var.addView(imageView, nqh.d(48, -1.0f, (ki6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                fg5Var.setWillNotDraw(false);
                fg5Var.setFocusable(true);
                view = fg5Var;
            } else if (i == 4) {
                view2 = new gg5(this, launchActivity);
            } else if (i != 5) {
                mg5 mg5Var = this.Q;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, nm.M(10.0f));
                    boolean W = pe2.W(mg5Var.R2);
                    j5 j5Var = mg5Var.m1;
                    if (W) {
                        textView.setText(ki6.a0(null, null, 2131742894, ki6.G(gj7.w1(j5Var.a).r4.c1.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(ki6.a0(null, null, 2131742670, ki6.G(gj7.w1(j5Var.a).r4.c1.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (mg5Var.h2 == null) {
                        mg5Var.h2 = new ag5();
                    }
                    view2 = new ub(launchActivity, mg5Var.h2);
                }
            } else {
                view = new g82(launchActivity, (byte) 10);
            }
            view = view2;
        } else {
            dg5 dg5Var = new dg5(launchActivity);
            dg5Var.h = 67;
            dg5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            dg5Var.r = paint2;
            paint2.setColor(aje.v0(null, aje.Pg, false));
            dg5Var.e = (byte) 23;
            hua huaVar3 = new hua(launchActivity);
            dg5Var.a = huaVar3;
            cke.W(huaVar3, aje.A6, null);
            huaVar3.setTextSize(16);
            huaVar3.setGravity(ki6.a0 ? 5 : 3);
            huaVar3.setImportantForAccessibility(2);
            dg5Var.addView(huaVar3);
            hua huaVar4 = new hua(launchActivity);
            dg5Var.b = huaVar4;
            cke.W(huaVar4, aje.C6, null);
            huaVar4.setTextSize(16);
            huaVar4.setGravity(ki6.a0 ? 3 : 5);
            huaVar4.setImportantForAccessibility(2);
            dg5Var.addView(huaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            dg5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            cke.s(imageView2, aje.g6, null, PorterDuff.Mode.MULTIPLY);
            dg5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            dg5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            dg5Var.addView(imageView3);
            dg5Var.setFocusable(true);
            view = dg5Var;
        }
        return ss6.i(view, view, -1, -2);
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        a01 a01Var = this.Q.G1;
        int i = kg9Var.f;
        View view = kg9Var.a;
        if (i == 1) {
            si5 si5Var = (si5) view;
            int i2 = a01Var.getTag() != null ? aje.ah : aje.Vg;
            si5Var.f(i2, aje.v0(null, i2, false));
            si5Var.setDrawDivider(kg9Var.b() != this.J - 2);
            return;
        }
        if (i == 2) {
            tg5 tg5Var = (tg5) view;
            int i3 = a01Var.getTag() != null ? aje.ah : aje.Vg;
            tg5Var.a(i3, aje.v0(null, i3, false));
            tg5Var.setDrawDivider(kg9Var.b() != this.J - 2);
        }
    }
}
