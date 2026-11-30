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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gb5 extends qa9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final /* synthetic */ lb5 N;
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

    public gb5(lb5 lb5Var, LaunchActivity launchActivity) {
        this.N = lb5Var;
        this.c = launchActivity;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        lb5 lb5Var = this.N;
        ArrayList arrayList = lb5Var.j2;
        ed2 ed2Var = lb5Var.T2;
        if (ed2Var == null || ed2Var.k() || lb5Var.l2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.G = 0;
        this.M = lb5Var.T2.d.h(a77.B1(lb5Var.u2)) >= 0;
        if (lb5Var.h1()) {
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
        if (!arrayList.isEmpty() && lb5Var.H0() && lb5Var.T2.b.participants_count > ef7.s1(lb5Var.n1.a).l4.V0.f()) {
            int i4 = this.G;
            this.G = i4 + 1;
            this.K = i4;
        }
        int i5 = this.G;
        this.d = i5;
        int size2 = lb5Var.T2.g.size() + i5;
        this.G = size2;
        this.e = size2;
        if (lb5Var.T2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.G;
            this.f = i6;
            int size3 = lb5Var.T2.j.size() + i6;
            this.G = size3;
            this.h = size3;
        }
        if (lb5Var.T2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.G;
            this.n = i7;
            int size4 = lb5Var.T2.m.size() + i7;
            this.G = size4;
            this.r = size4;
        }
        if (lb5Var.T2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.G;
            this.s = i8;
            int size5 = lb5Var.T2.l.size() + i8;
            this.G = size5;
            this.w = size5;
        }
        if (lb5Var.h1()) {
            int i9 = this.G;
            this.y = i9;
            this.G = i9 + 2;
            this.E = i9 + 1;
        } else if (((!gd2.T(lb5Var.S2) || ((chat2 = lb5Var.S2) != null && chat2.megagroup)) && gd2.B(lb5Var.S2)) || (gd2.T(lb5Var.S2) && (chat = lb5Var.S2) != null && !chat.megagroup && gd2.t0(chat))) {
            int i10 = this.G;
            this.G = i10 + 1;
            this.x = i10;
        }
        int i11 = this.G;
        this.G = i11 + 1;
        this.F = i11;
    }

    @Override // xa9
    public final int b() {
        return this.G;
    }

    @Override // xa9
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

    @Override // xa9
    public final void f() {
        E();
        super.f();
    }

    @Override // xa9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // xa9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // xa9
    public final void l(int i, int i2) {
        E();
        super.l(i, i2);
    }

    @Override // xa9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // xa9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // xa9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        wa5 wa5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        fd2 fd2Var;
        wa5 wa5Var2;
        lb5 lb5Var = this.N;
        ArrayList arrayList = lb5Var.x2;
        ArrayList arrayList2 = lb5Var.z2;
        ArrayList arrayList3 = lb5Var.j2;
        ArrayList arrayList4 = lb5Var.y2;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            vd5 vd5Var = (vd5) view;
            if (i == this.y) {
                int v0 = xrb.v0(xrb.v6, lb5Var.J0);
                vd5Var.a(v0, v0);
                vd5Var.b(R.drawable.msg_contact_add, xd6.M0(2131743069, null), true);
                return;
            } else {
                if (i == this.E) {
                    int v02 = xrb.v0(xrb.v6, lb5Var.J0);
                    vd5Var.a(v02, v02);
                    vd5Var.b(R.drawable.msg_link2, xd6.M0(2131743064, null), false);
                    return;
                }
                int S0 = hl.S0(lb5Var.H1.getTag() != null ? 1.0f : 0.0f, 1.0f, xrb.w0(null, xrb.ch, false), xrb.w0(null, xrb.fh, false));
                vd5Var.a(S0, S0);
                if (!gd2.T(lb5Var.S2) || (chat = lb5Var.S2) == null || chat.megagroup || !gd2.t0(chat)) {
                    vd5Var.b(R.drawable.msg_contact_add, xd6.M0(2131743017, null), false);
                    return;
                } else {
                    vd5Var.b(R.drawable.msg_link, xd6.M0(2131742980, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            be5 be5Var = (be5) view;
            int i3 = i - this.d;
            if (lb5Var.l2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < lb5Var.T2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) lb5Var.T2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long B1 = a77.B1(groupCallParticipant.peer);
                long B12 = a77.B1(lb5Var.u2);
                if (B1 == B12 && (wa5Var = lb5Var.b4) != null) {
                    fileLocation = wa5Var.c;
                }
                float f = fileLocation != null ? lb5Var.b4.a : 1.0f;
                boolean z4 = be5Var.getParticipant() != null && a77.B1(be5Var.getParticipant().peer) == B1;
                be5Var.e(lb5Var.n1, groupCallParticipant, lb5Var.T2, B12, fileLocation, z4);
                xd5 xd5Var = be5Var.y;
                xd5Var.setProgress(f);
                if (f < 1.0f) {
                    hl.U3(xd5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    hl.U3(xd5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                sb5 sb5Var = (sb5) view;
                fd2 participant = sb5Var.getParticipant();
                int i4 = i - this.H;
                sb5Var.a = lb5Var.m1.i(i);
                if (lb5Var.l2) {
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
                    if (a77.B1(fd2Var.a.peer) == a77.B1(lb5Var.u2) && (wa5Var2 = lb5Var.b4) != null) {
                        fileLocation = wa5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = lb5Var.b4.a;
                    }
                    if (sb5Var.getParticipant() != null) {
                        sb5Var.getParticipant().equals(fd2Var);
                    }
                    sb5Var.d = fd2Var;
                }
                if (participant == null || participant.equals(fd2Var) || !sb5Var.e || sb5Var.getRenderer() == null) {
                    return;
                }
                lb5Var.F0(sb5Var, false);
                lb5Var.F0(sb5Var, true);
                return;
            }
            return;
        }
        tb5 tb5Var = (tb5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= lb5Var.T2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= lb5Var.T2.l.size()) {
                if (lb5Var.l2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < lb5Var.T2.j.size()) {
                    l = (Long) lb5Var.T2.j.get(i5);
                    dd2 dd2Var = (dd2) lb5Var.T2.k.get(l);
                    z = dd2Var != null && dd2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) lb5Var.T2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = lb5Var.a;
                xpa xpaVar = tb5Var.c;
                xpa xpaVar2 = tb5Var.b;
                de0 de0Var = tb5Var.a;
                TLRPC.User X1 = ef7.s1(i8).X1(l);
                tb5Var.f = X1;
                rb0 rb0Var = tb5Var.e;
                if (X1 == null) {
                    rb0Var.f(21);
                } else {
                    rb0Var.q(X1);
                }
                xpaVar2.l(jfc.r(tb5Var.f), false);
                de0Var.getImageReceiver().d = i8;
                de0Var.g(tb5Var.f, rb0Var);
                xpaVar.l(xd6.M0(z3 ? 2131745183 : z2 ? 2131745184 : z ? 2131751781 : 2131748851, null), false);
                float f3 = 0.5f;
                de0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                xpaVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                xpaVar.setAlpha(f3);
                ImageView imageView = tb5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) lb5Var.T2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new db5(this, launchActivity);
            } else if (i == 2) {
                eb5 eb5Var = new eb5(launchActivity);
                eb5Var.n = xrb.ih;
                Paint paint = new Paint();
                eb5Var.h = paint;
                paint.setColor(xrb.w0(null, xrb.Xg, false));
                eb5Var.e = new rb0((trb) null);
                de0 de0Var = new de0(launchActivity);
                eb5Var.a = de0Var;
                de0Var.setRoundRadius(hl.M(24.0f));
                boolean z = xd6.a0;
                eb5Var.addView(de0Var, rwe.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                xpa xpaVar = new xpa(launchActivity);
                eb5Var.b = xpaVar;
                vsb.W(xpaVar, xrb.eh, null);
                xpaVar.setTypeface(hl.o());
                xpaVar.setTextSize(16);
                xpaVar.setGravity((xd6.a0 ? 5 : 3) | 48);
                boolean z2 = xd6.a0;
                eb5Var.addView(xpaVar, rwe.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                xpa xpaVar2 = new xpa(launchActivity);
                eb5Var.c = xpaVar2;
                xpaVar2.setTextSize(15);
                xpaVar2.setGravity((xd6.a0 ? 5 : 3) | 48);
                xpaVar2.setTextColor(xrb.w0(null, eb5Var.n, false));
                xpaVar2.l(xd6.M0(2131748851, null), false);
                boolean z3 = xd6.a0;
                eb5Var.addView(xpaVar2, rwe.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                eb5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, hl.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(xrb.w0(null, eb5Var.n, false), PorterDuff.Mode.MULTIPLY));
                eb5Var.addView(imageView, rwe.d(48, -1.0f, (xd6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                eb5Var.setWillNotDraw(false);
                eb5Var.setFocusable(true);
                view = eb5Var;
            } else if (i == 4) {
                view2 = new fb5(this, launchActivity);
            } else if (i != 5) {
                lb5 lb5Var = this.N;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, hl.M(10.0f));
                    boolean W = gd2.W(lb5Var.S2);
                    k5 k5Var = lb5Var.n1;
                    if (W) {
                        textView.setText(xd6.a0(null, null, 2131743093, xd6.G(ef7.s1(k5Var.a).l4.V0.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(xd6.a0(null, null, 2131742869, xd6.G(ef7.s1(k5Var.a).l4.V0.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (lb5Var.i2 == null) {
                        lb5Var.i2 = new za5();
                    }
                    view2 = new tb(launchActivity, lb5Var.i2);
                }
            } else {
                view = new a72(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            cb5 cb5Var = new cb5(launchActivity);
            cb5Var.h = 67;
            cb5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            cb5Var.r = paint2;
            paint2.setColor(xrb.w0(null, xrb.Xg, false));
            cb5Var.e = (byte) 23;
            xpa xpaVar3 = new xpa(launchActivity);
            cb5Var.a = xpaVar3;
            vsb.W(xpaVar3, xrb.G6, null);
            xpaVar3.setTextSize(16);
            xpaVar3.setGravity(xd6.a0 ? 5 : 3);
            xpaVar3.setImportantForAccessibility(2);
            cb5Var.addView(xpaVar3);
            xpa xpaVar4 = new xpa(launchActivity);
            cb5Var.b = xpaVar4;
            vsb.W(xpaVar4, xrb.I6, null);
            xpaVar4.setTextSize(16);
            xpaVar4.setGravity(xd6.a0 ? 3 : 5);
            xpaVar4.setImportantForAccessibility(2);
            cb5Var.addView(xpaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            cb5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            vsb.s(imageView2, xrb.m6, null, PorterDuff.Mode.MULTIPLY);
            cb5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            cb5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            cb5Var.addView(imageView3);
            cb5Var.setFocusable(true);
            view = cb5Var;
        }
        return uv6.h(view, view, -1, -2);
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        fa5 fa5Var = this.N.H1;
        int i = ub9Var.f;
        View view = ub9Var.a;
        if (i == 1) {
            be5 be5Var = (be5) view;
            int i2 = fa5Var.getTag() != null ? xrb.ih : xrb.dh;
            be5Var.f(i2, xrb.w0(null, i2, false));
            be5Var.setDrawDivider(ub9Var.b() != this.G - 2);
            return;
        }
        if (i == 2) {
            tb5 tb5Var = (tb5) view;
            int i3 = fa5Var.getTag() != null ? xrb.ih : xrb.dh;
            tb5Var.a(i3, xrb.w0(null, i3, false));
            tb5Var.setDrawDivider(ub9Var.b() != this.G - 2);
        }
    }
}
