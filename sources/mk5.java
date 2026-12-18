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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mk5 extends an9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final /* synthetic */ rk5 Q;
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

    public mk5(rk5 rk5Var, LaunchActivity launchActivity) {
        this.Q = rk5Var;
        this.c = launchActivity;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        rk5 rk5Var = this.Q;
        ArrayList arrayList = rk5Var.i2;
        bg2 bg2Var = rk5Var.S2;
        if (bg2Var == null || bg2Var.k() || rk5Var.k2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.J = 0;
        this.P = rk5Var.S2.d.h(ug7.C1(rk5Var.t2)) >= 0;
        if (rk5Var.b1()) {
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
        if (!arrayList.isEmpty() && rk5Var.B0() && rk5Var.S2.b.participants_count > ep7.s1(rk5Var.m1.a).q4.W0.f()) {
            int i4 = this.J;
            this.J = i4 + 1;
            this.N = i4;
        }
        int i5 = this.J;
        this.d = i5;
        int size2 = rk5Var.S2.g.size() + i5;
        this.J = size2;
        this.e = size2;
        if (rk5Var.S2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.J;
            this.f = i6;
            int size3 = rk5Var.S2.j.size() + i6;
            this.J = size3;
            this.h = size3;
        }
        if (rk5Var.S2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.J;
            this.n = i7;
            int size4 = rk5Var.S2.m.size() + i7;
            this.J = size4;
            this.r = size4;
        }
        if (rk5Var.S2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.J;
            this.s = i8;
            int size5 = rk5Var.S2.l.size() + i8;
            this.J = size5;
            this.w = size5;
        }
        if (rk5Var.b1()) {
            int i9 = this.J;
            this.y = i9;
            this.J = i9 + 2;
            this.H = i9 + 1;
        } else if (((!dg2.T(rk5Var.R2) || ((chat2 = rk5Var.R2) != null && chat2.megagroup)) && dg2.B(rk5Var.R2)) || (dg2.T(rk5Var.R2) && (chat = rk5Var.R2) != null && !chat.megagroup && dg2.t0(chat))) {
            int i10 = this.J;
            this.J = i10 + 1;
            this.x = i10;
        }
        int i11 = this.J;
        this.J = i11 + 1;
        this.I = i11;
    }

    @Override // gn9
    public final int b() {
        return this.J;
    }

    @Override // gn9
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

    @Override // gn9
    public final void f() {
        E();
        super.f();
    }

    @Override // gn9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // gn9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // gn9
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // gn9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // gn9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // gn9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        bk5 bk5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        cg2 cg2Var;
        bk5 bk5Var2;
        rk5 rk5Var = this.Q;
        ArrayList arrayList = rk5Var.w2;
        ArrayList arrayList2 = rk5Var.y2;
        ArrayList arrayList3 = rk5Var.i2;
        ArrayList arrayList4 = rk5Var.x2;
        int i2 = co9Var.f;
        View view = co9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            zm5 zm5Var = (zm5) view;
            if (i == this.y) {
                int u0 = j6c.u0(j6c.p6, rk5Var.K0);
                zm5Var.a(u0, u0);
                zm5Var.b(R.drawable.msg_contact_add, on6.M0(2131742943, null), true);
                return;
            } else {
                if (i == this.H) {
                    int u02 = j6c.u0(j6c.p6, rk5Var.K0);
                    zm5Var.a(u02, u02);
                    zm5Var.b(R.drawable.msg_link2, on6.M0(2131742938, null), false);
                    return;
                }
                int T0 = cm.T0(rk5Var.G1.getTag() != null ? 1.0f : 0.0f, 1.0f, j6c.v0(null, j6c.Ug, false), j6c.v0(null, j6c.Xg, false));
                zm5Var.a(T0, T0);
                if (!dg2.T(rk5Var.R2) || (chat = rk5Var.R2) == null || chat.megagroup || !dg2.t0(chat)) {
                    zm5Var.b(R.drawable.msg_contact_add, on6.M0(2131742891, null), false);
                    return;
                } else {
                    zm5Var.b(R.drawable.msg_link, on6.M0(2131742854, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            fn5 fn5Var = (fn5) view;
            int i3 = i - this.d;
            if (rk5Var.k2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < rk5Var.S2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) rk5Var.S2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long C1 = ug7.C1(groupCallParticipant.peer);
                long C12 = ug7.C1(rk5Var.t2);
                if (C1 == C12 && (bk5Var = rk5Var.a4) != null) {
                    fileLocation = bk5Var.c;
                }
                float f = fileLocation != null ? rk5Var.a4.a : 1.0f;
                boolean z4 = fn5Var.getParticipant() != null && ug7.C1(fn5Var.getParticipant().peer) == C1;
                fn5Var.e(rk5Var.m1, groupCallParticipant, rk5Var.S2, C12, fileLocation, z4);
                bn5 bn5Var = fn5Var.y;
                bn5Var.setProgress(f);
                if (f < 1.0f) {
                    cm.W3(bn5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    cm.W3(bn5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                yk5 yk5Var = (yk5) view;
                cg2 participant = yk5Var.getParticipant();
                int i4 = i - this.K;
                yk5Var.a = rk5Var.l1.i(i);
                if (rk5Var.k2) {
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        cg2Var = (cg2) arrayList4.get(i4);
                    }
                    cg2Var = null;
                } else {
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        cg2Var = (cg2) arrayList3.get(i4);
                    }
                    cg2Var = null;
                }
                if (cg2Var != null) {
                    if (ug7.C1(cg2Var.a.peer) == ug7.C1(rk5Var.t2) && (bk5Var2 = rk5Var.a4) != null) {
                        fileLocation = bk5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = rk5Var.a4.a;
                    }
                    if (yk5Var.getParticipant() != null) {
                        yk5Var.getParticipant().equals(cg2Var);
                    }
                    yk5Var.d = cg2Var;
                }
                if (participant == null || participant.equals(cg2Var) || !yk5Var.e || yk5Var.getRenderer() == null) {
                    return;
                }
                rk5Var.y0(yk5Var, false);
                rk5Var.y0(yk5Var, true);
                return;
            }
            return;
        }
        zk5 zk5Var = (zk5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= rk5Var.S2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= rk5Var.S2.l.size()) {
                if (rk5Var.k2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < rk5Var.S2.j.size()) {
                    l = (Long) rk5Var.S2.j.get(i5);
                    ag2 ag2Var = (ag2) rk5Var.S2.k.get(l);
                    z = ag2Var != null && ag2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) rk5Var.S2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = rk5Var.a;
                t3b t3bVar = zk5Var.c;
                t3b t3bVar2 = zk5Var.b;
                xf0 xf0Var = zk5Var.a;
                TLRPC.User X1 = ep7.s1(i8).X1(l);
                zk5Var.f = X1;
                ld0 ld0Var = zk5Var.e;
                if (X1 == null) {
                    ld0Var.f(21);
                } else {
                    ld0Var.q(X1);
                }
                t3bVar2.l(muc.r(zk5Var.f), false);
                xf0Var.getImageReceiver().d = i8;
                xf0Var.g(zk5Var.f, ld0Var);
                t3bVar.l(on6.M0(z3 ? 2131745061 : z2 ? 2131745062 : z ? 2131751783 : 2131748790, null), false);
                float f3 = 0.5f;
                xf0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                t3bVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                t3bVar.setAlpha(f3);
                ImageView imageView = zk5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) rk5Var.S2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new jk5(this, launchActivity);
            } else if (i == 2) {
                kk5 kk5Var = new kk5(launchActivity);
                kk5Var.n = j6c.ah;
                Paint paint = new Paint();
                kk5Var.h = paint;
                paint.setColor(j6c.v0(null, j6c.Pg, false));
                kk5Var.e = new ld0((f6c) null);
                xf0 xf0Var = new xf0(launchActivity);
                kk5Var.a = xf0Var;
                xf0Var.setRoundRadius(cm.M(24.0f));
                boolean z = on6.a0;
                kk5Var.addView(xf0Var, zdf.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                t3b t3bVar = new t3b(launchActivity);
                kk5Var.b = t3bVar;
                m7c.W(t3bVar, j6c.Wg, null);
                t3bVar.setTypeface(cm.o());
                t3bVar.setTextSize(16);
                t3bVar.setGravity((on6.a0 ? 5 : 3) | 48);
                boolean z2 = on6.a0;
                kk5Var.addView(t3bVar, zdf.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                t3b t3bVar2 = new t3b(launchActivity);
                kk5Var.c = t3bVar2;
                t3bVar2.setTextSize(15);
                t3bVar2.setGravity((on6.a0 ? 5 : 3) | 48);
                t3bVar2.setTextColor(j6c.v0(null, kk5Var.n, false));
                t3bVar2.l(on6.M0(2131748790, null), false);
                boolean z3 = on6.a0;
                kk5Var.addView(t3bVar2, zdf.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                kk5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, cm.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(j6c.v0(null, kk5Var.n, false), PorterDuff.Mode.MULTIPLY));
                kk5Var.addView(imageView, zdf.d(48, -1.0f, (on6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                kk5Var.setWillNotDraw(false);
                kk5Var.setFocusable(true);
                view = kk5Var;
            } else if (i == 4) {
                view2 = new lk5(this, launchActivity);
            } else if (i != 5) {
                rk5 rk5Var = this.Q;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, cm.M(10.0f));
                    boolean W = dg2.W(rk5Var.R2);
                    k5 k5Var = rk5Var.m1;
                    if (W) {
                        textView.setText(on6.a0(null, null, 2131742967, on6.G(ep7.s1(k5Var.a).q4.W0.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(on6.a0(null, null, 2131742743, on6.G(ep7.s1(k5Var.a).q4.W0.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (rk5Var.h2 == null) {
                        rk5Var.h2 = new fk5();
                    }
                    view2 = new wb(launchActivity, rk5Var.h2);
                }
            } else {
                view = new q92(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            ik5 ik5Var = new ik5(launchActivity);
            ik5Var.h = 67;
            ik5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            ik5Var.r = paint2;
            paint2.setColor(j6c.v0(null, j6c.Pg, false));
            ik5Var.e = (byte) 23;
            t3b t3bVar3 = new t3b(launchActivity);
            ik5Var.a = t3bVar3;
            m7c.W(t3bVar3, j6c.A6, null);
            t3bVar3.setTextSize(16);
            t3bVar3.setGravity(on6.a0 ? 5 : 3);
            t3bVar3.setImportantForAccessibility(2);
            ik5Var.addView(t3bVar3);
            t3b t3bVar4 = new t3b(launchActivity);
            ik5Var.b = t3bVar4;
            m7c.W(t3bVar4, j6c.C6, null);
            t3bVar4.setTextSize(16);
            t3bVar4.setGravity(on6.a0 ? 3 : 5);
            t3bVar4.setImportantForAccessibility(2);
            ik5Var.addView(t3bVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            ik5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            m7c.s(imageView2, j6c.g6, null, PorterDuff.Mode.MULTIPLY);
            ik5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            ik5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            ik5Var.addView(imageView3);
            ik5Var.setFocusable(true);
            view = ik5Var;
        }
        return ny6.g(view, view, -1, -2);
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        kj5 kj5Var = this.Q.G1;
        int i = co9Var.f;
        View view = co9Var.a;
        if (i == 1) {
            fn5 fn5Var = (fn5) view;
            int i2 = kj5Var.getTag() != null ? j6c.ah : j6c.Vg;
            fn5Var.f(i2, j6c.v0(null, i2, false));
            fn5Var.setDrawDivider(co9Var.b() != this.J - 2);
            return;
        }
        if (i == 2) {
            zk5 zk5Var = (zk5) view;
            int i3 = kj5Var.getTag() != null ? j6c.ah : j6c.Vg;
            zk5Var.a(i3, j6c.v0(null, i3, false));
            zk5Var.setDrawDivider(co9Var.b() != this.J - 2);
        }
    }
}
