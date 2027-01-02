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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qb5 extends z79 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final /* synthetic */ vb5 Q;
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

    public qb5(vb5 vb5Var, LaunchActivity launchActivity) {
        this.Q = vb5Var;
        this.c = launchActivity;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        jlb jlbVar;
        jlb jlbVar2;
        vb5 vb5Var = this.Q;
        ArrayList arrayList = vb5Var.i2;
        jc2 jc2Var = vb5Var.S2;
        if (jc2Var == null || jc2Var.k() || vb5Var.k2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.J = 0;
        this.P = vb5Var.S2.d.h(n57.G1(vb5Var.t2)) >= 0;
        if (vb5Var.c1()) {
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
        if (!arrayList.isEmpty() && vb5Var.C0() && vb5Var.S2.b.participants_count > rd7.w1(vb5Var.m1.a).r4.e1.f()) {
            int i4 = this.J;
            this.J = i4 + 1;
            this.N = i4;
        }
        int i5 = this.J;
        this.d = i5;
        int size2 = vb5Var.S2.g.size() + i5;
        this.J = size2;
        this.e = size2;
        if (vb5Var.S2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.J;
            this.f = i6;
            int size3 = vb5Var.S2.j.size() + i6;
            this.J = size3;
            this.h = size3;
        }
        if (vb5Var.S2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.J;
            this.n = i7;
            int size4 = vb5Var.S2.m.size() + i7;
            this.J = size4;
            this.r = size4;
        }
        if (vb5Var.S2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.J;
            this.s = i8;
            int size5 = vb5Var.S2.l.size() + i8;
            this.J = size5;
            this.w = size5;
        }
        if (vb5Var.c1()) {
            int i9 = this.J;
            this.y = i9;
            this.J = i9 + 2;
            this.H = i9 + 1;
        } else if (((!lc2.T(vb5Var.R2) || ((jlbVar2 = vb5Var.R2) != null && jlbVar2.megagroup)) && lc2.B(vb5Var.R2)) || (lc2.T(vb5Var.R2) && (jlbVar = vb5Var.R2) != null && !jlbVar.megagroup && lc2.t0(jlbVar))) {
            int i10 = this.J;
            this.J = i10 + 1;
            this.x = i10;
        }
        int i11 = this.J;
        this.J = i11 + 1;
        this.I = i11;
    }

    @Override // d89
    public final int b() {
        return this.J;
    }

    @Override // d89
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

    @Override // d89
    public final void f() {
        E();
        super.f();
    }

    @Override // d89
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // d89
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // d89
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // d89
    public final void o(int i, int i2, Object obj) {
        E();
        super.o(i, i2, obj);
    }

    @Override // d89
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // d89
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        jlb jlbVar;
        pwb pwbVar;
        gb5 gb5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        kc2 kc2Var;
        gb5 gb5Var2;
        vb5 vb5Var = this.Q;
        ArrayList arrayList = vb5Var.w2;
        ArrayList arrayList2 = vb5Var.y2;
        ArrayList arrayList3 = vb5Var.i2;
        ArrayList arrayList4 = vb5Var.x2;
        int i2 = z89Var.f;
        View view = z89Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            td5 td5Var = (td5) view;
            if (i == this.y) {
                int u0 = eve.u0(eve.p6, vb5Var.K0);
                td5Var.a(u0, u0);
                td5Var.b(R.drawable.msg_contact_add, md6.M0(2131742771, null), true);
                return;
            } else {
                if (i == this.H) {
                    int u02 = eve.u0(eve.p6, vb5Var.K0);
                    td5Var.a(u02, u02);
                    td5Var.b(R.drawable.msg_link2, md6.M0(2131742766, null), false);
                    return;
                }
                int U0 = pm.U0(vb5Var.G1.getTag() != null ? 1.0f : 0.0f, 1.0f, eve.v0(null, eve.Ug, false), eve.v0(null, eve.Xg, false));
                td5Var.a(U0, U0);
                if (!lc2.T(vb5Var.R2) || (jlbVar = vb5Var.R2) == null || jlbVar.megagroup || !lc2.t0(jlbVar)) {
                    td5Var.b(R.drawable.msg_contact_add, md6.M0(2131742719, null), false);
                    return;
                } else {
                    td5Var.b(R.drawable.msg_link, md6.M0(2131742682, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            zd5 zd5Var = (zd5) view;
            int i3 = i - this.d;
            if (vb5Var.k2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    pwbVar = (pwb) arrayList.get(i3);
                }
                pwbVar = null;
            } else {
                if (i3 >= 0 && i3 < vb5Var.S2.g.size()) {
                    pwbVar = (pwb) vb5Var.S2.g.get(i3);
                }
                pwbVar = null;
            }
            if (pwbVar != null) {
                long G1 = n57.G1(pwbVar.peer);
                long G12 = n57.G1(vb5Var.t2);
                if (G1 == G12 && (gb5Var = vb5Var.a4) != null) {
                    fileLocation = gb5Var.c;
                }
                float f = fileLocation != null ? vb5Var.a4.a : 1.0f;
                boolean z4 = zd5Var.getParticipant() != null && n57.G1(zd5Var.getParticipant().peer) == G1;
                zd5Var.e(vb5Var.m1, pwbVar, vb5Var.S2, G12, fileLocation, z4);
                vd5 vd5Var = zd5Var.y;
                vd5Var.setProgress(f);
                if (f < 1.0f) {
                    pm.Y3(vd5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    pm.Y3(vd5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                bc5 bc5Var = (bc5) view;
                kc2 participant = bc5Var.getParticipant();
                int i4 = i - this.K;
                bc5Var.a = vb5Var.l1.i(i);
                if (vb5Var.k2) {
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        kc2Var = (kc2) arrayList4.get(i4);
                    }
                    kc2Var = null;
                } else {
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        kc2Var = (kc2) arrayList3.get(i4);
                    }
                    kc2Var = null;
                }
                if (kc2Var != null) {
                    if (n57.G1(kc2Var.a.peer) == n57.G1(vb5Var.t2) && (gb5Var2 = vb5Var.a4) != null) {
                        fileLocation = gb5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = vb5Var.a4.a;
                    }
                    if (bc5Var.getParticipant() != null) {
                        bc5Var.getParticipant().equals(kc2Var);
                    }
                    bc5Var.d = kc2Var;
                }
                if (participant == null || participant.equals(kc2Var) || !bc5Var.e || bc5Var.getRenderer() == null) {
                    return;
                }
                vb5Var.A0(bc5Var, false);
                vb5Var.A0(bc5Var, true);
                return;
            }
            return;
        }
        cc5 cc5Var = (cc5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= vb5Var.S2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= vb5Var.S2.l.size()) {
                if (vb5Var.k2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < vb5Var.S2.j.size()) {
                    l = (Long) vb5Var.S2.j.get(i5);
                    ic2 ic2Var = (ic2) vb5Var.S2.k.get(l);
                    z = ic2Var != null && ic2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) vb5Var.S2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = vb5Var.a;
                nka nkaVar = cc5Var.c;
                nka nkaVar2 = cc5Var.b;
                vf0 vf0Var = cc5Var.a;
                w8d b2 = rd7.w1(i8).b2(l);
                cc5Var.f = b2;
                md0 md0Var = cc5Var.e;
                if (b2 == null) {
                    md0Var.f(21);
                } else {
                    md0Var.p(b2);
                }
                nkaVar2.l(hif.r(cc5Var.f), false);
                vf0Var.getImageReceiver().d = i8;
                vf0Var.h(cc5Var.f, md0Var);
                nkaVar.l(md6.M0(z3 ? 2131744986 : z2 ? 2131744987 : z ? 2131751747 : 2131748747, null), false);
                float f3 = 0.5f;
                vf0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                nkaVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                nkaVar.setAlpha(f3);
                ImageView imageView = cc5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) vb5Var.S2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new nb5(this, launchActivity);
            } else if (i == 2) {
                ob5 ob5Var = new ob5(launchActivity);
                ob5Var.n = eve.ah;
                Paint paint = new Paint();
                ob5Var.h = paint;
                paint.setColor(eve.v0(null, eve.Pg, false));
                ob5Var.e = new md0((ave) null);
                vf0 vf0Var = new vf0(launchActivity);
                ob5Var.a = vf0Var;
                vf0Var.setRoundRadius(pm.M(24.0f));
                boolean z = md6.a0;
                ob5Var.addView(vf0Var, f2i.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                nka nkaVar = new nka(launchActivity);
                ob5Var.b = nkaVar;
                fwe.W(nkaVar, eve.Wg, null);
                nkaVar.setTypeface(pm.o());
                nkaVar.setTextSize(16);
                nkaVar.setGravity((md6.a0 ? 5 : 3) | 48);
                boolean z2 = md6.a0;
                ob5Var.addView(nkaVar, f2i.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                nka nkaVar2 = new nka(launchActivity);
                ob5Var.c = nkaVar2;
                nkaVar2.setTextSize(15);
                nkaVar2.setGravity((md6.a0 ? 5 : 3) | 48);
                nkaVar2.setTextColor(eve.v0(null, ob5Var.n, false));
                nkaVar2.l(md6.M0(2131748747, null), false);
                boolean z3 = md6.a0;
                ob5Var.addView(nkaVar2, f2i.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                ob5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, pm.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(eve.v0(null, ob5Var.n, false), PorterDuff.Mode.MULTIPLY));
                ob5Var.addView(imageView, f2i.d(48, -1.0f, (md6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                ob5Var.setWillNotDraw(false);
                ob5Var.setFocusable(true);
                view = ob5Var;
            } else if (i == 4) {
                view2 = new pb5(this, launchActivity);
            } else if (i != 5) {
                vb5 vb5Var = this.Q;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, pm.M(10.0f));
                    boolean W = lc2.W(vb5Var.R2);
                    l5 l5Var = vb5Var.m1;
                    if (W) {
                        textView.setText(md6.a0(null, null, 2131742795, md6.G(rd7.w1(l5Var.a).r4.e1.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(md6.a0(null, null, 2131742571, md6.G(rd7.w1(l5Var.a).r4.e1.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (vb5Var.h2 == null) {
                        vb5Var.h2 = new jb5();
                    }
                    view2 = new wb(launchActivity, vb5Var.h2);
                }
            } else {
                view = new m62(launchActivity, (byte) 10);
            }
            view = view2;
        } else {
            mb5 mb5Var = new mb5(launchActivity);
            mb5Var.h = 67;
            mb5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            mb5Var.r = paint2;
            paint2.setColor(eve.v0(null, eve.Pg, false));
            mb5Var.e = (byte) 23;
            nka nkaVar3 = new nka(launchActivity);
            mb5Var.a = nkaVar3;
            fwe.W(nkaVar3, eve.A6, null);
            nkaVar3.setTextSize(16);
            nkaVar3.setGravity(md6.a0 ? 5 : 3);
            nkaVar3.setImportantForAccessibility(2);
            mb5Var.addView(nkaVar3);
            nka nkaVar4 = new nka(launchActivity);
            mb5Var.b = nkaVar4;
            fwe.W(nkaVar4, eve.C6, null);
            nkaVar4.setTextSize(16);
            nkaVar4.setGravity(md6.a0 ? 3 : 5);
            nkaVar4.setImportantForAccessibility(2);
            mb5Var.addView(nkaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            mb5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            fwe.s(imageView2, eve.g6, null, PorterDuff.Mode.MULTIPLY);
            mb5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            mb5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            mb5Var.addView(imageView3);
            mb5Var.setFocusable(true);
            view = mb5Var;
        }
        return tm6.k(view, view, -1, -2);
    }

    @Override // d89
    public final void y(z89 z89Var) {
        kz0 kz0Var = this.Q.G1;
        int i = z89Var.f;
        View view = z89Var.a;
        if (i == 1) {
            zd5 zd5Var = (zd5) view;
            int i2 = kz0Var.getTag() != null ? eve.ah : eve.Vg;
            zd5Var.f(i2, eve.v0(null, i2, false));
            zd5Var.setDrawDivider(z89Var.b() != this.J - 2);
            return;
        }
        if (i == 2) {
            cc5 cc5Var = (cc5) view;
            int i3 = kz0Var.getTag() != null ? eve.ah : eve.Vg;
            cc5Var.a(i3, eve.v0(null, i3, false));
            cc5Var.setDrawDivider(z89Var.b() != this.J - 2);
        }
    }
}
