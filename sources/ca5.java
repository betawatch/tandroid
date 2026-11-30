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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ca5 extends k99 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final /* synthetic */ ha5 N;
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

    public ca5(ha5 ha5Var, LaunchActivity launchActivity) {
        this.N = ha5Var;
        this.c = launchActivity;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        ha5 ha5Var = this.N;
        ArrayList arrayList = ha5Var.j2;
        dd2 dd2Var = ha5Var.T2;
        if (dd2Var == null || dd2Var.k() || ha5Var.l2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.G = 0;
        this.M = ha5Var.T2.d.h(y57.B1(ha5Var.u2)) >= 0;
        if (ha5Var.h1()) {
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
        if (!arrayList.isEmpty() && ha5Var.H0() && ha5Var.T2.b.participants_count > ce7.s1(ha5Var.n1.a).l4.U0.f()) {
            int i4 = this.G;
            this.G = i4 + 1;
            this.K = i4;
        }
        int i5 = this.G;
        this.d = i5;
        int size2 = ha5Var.T2.g.size() + i5;
        this.G = size2;
        this.e = size2;
        if (ha5Var.T2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.G;
            this.f = i6;
            int size3 = ha5Var.T2.j.size() + i6;
            this.G = size3;
            this.h = size3;
        }
        if (ha5Var.T2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.G;
            this.n = i7;
            int size4 = ha5Var.T2.m.size() + i7;
            this.G = size4;
            this.r = size4;
        }
        if (ha5Var.T2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.G;
            this.s = i8;
            int size5 = ha5Var.T2.l.size() + i8;
            this.G = size5;
            this.w = size5;
        }
        if (ha5Var.h1()) {
            int i9 = this.G;
            this.y = i9;
            this.G = i9 + 2;
            this.E = i9 + 1;
        } else if (((!fd2.T(ha5Var.S2) || ((chat2 = ha5Var.S2) != null && chat2.megagroup)) && fd2.B(ha5Var.S2)) || (fd2.T(ha5Var.S2) && (chat = ha5Var.S2) != null && !chat.megagroup && fd2.t0(chat))) {
            int i10 = this.G;
            this.G = i10 + 1;
            this.x = i10;
        }
        int i11 = this.G;
        this.G = i11 + 1;
        this.F = i11;
    }

    @Override // r99
    public final int b() {
        return this.G;
    }

    @Override // r99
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

    @Override // r99
    public final void f() {
        E();
        super.f();
    }

    @Override // r99
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // r99
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // r99
    public final void l(int i, int i2) {
        E();
        super.l(i, i2);
    }

    @Override // r99
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // r99
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // r99
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        s95 s95Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        ed2 ed2Var;
        s95 s95Var2;
        ha5 ha5Var = this.N;
        ArrayList arrayList = ha5Var.x2;
        ArrayList arrayList2 = ha5Var.z2;
        ArrayList arrayList3 = ha5Var.j2;
        ArrayList arrayList4 = ha5Var.y2;
        int i2 = na9Var.f;
        View view = na9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            rc5 rc5Var = (rc5) view;
            if (i == this.y) {
                int v0 = pqb.v0(pqb.v6, ha5Var.J0);
                rc5Var.a(v0, v0);
                rc5Var.b(R.drawable.msg_contact_add, sc6.M0(2131743069, null), true);
                return;
            } else {
                if (i == this.E) {
                    int v02 = pqb.v0(pqb.v6, ha5Var.J0);
                    rc5Var.a(v02, v02);
                    rc5Var.b(R.drawable.msg_link2, sc6.M0(2131743064, null), false);
                    return;
                }
                int S0 = gl.S0(ha5Var.H1.getTag() != null ? 1.0f : 0.0f, 1.0f, pqb.w0(null, pqb.ch, false), pqb.w0(null, pqb.fh, false));
                rc5Var.a(S0, S0);
                if (!fd2.T(ha5Var.S2) || (chat = ha5Var.S2) == null || chat.megagroup || !fd2.t0(chat)) {
                    rc5Var.b(R.drawable.msg_contact_add, sc6.M0(2131743017, null), false);
                    return;
                } else {
                    rc5Var.b(R.drawable.msg_link, sc6.M0(2131742980, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            xc5 xc5Var = (xc5) view;
            int i3 = i - this.d;
            if (ha5Var.l2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < ha5Var.T2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) ha5Var.T2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long B1 = y57.B1(groupCallParticipant.peer);
                long B12 = y57.B1(ha5Var.u2);
                if (B1 == B12 && (s95Var = ha5Var.b4) != null) {
                    fileLocation = s95Var.c;
                }
                float f = fileLocation != null ? ha5Var.b4.a : 1.0f;
                boolean z4 = xc5Var.getParticipant() != null && y57.B1(xc5Var.getParticipant().peer) == B1;
                xc5Var.e(ha5Var.n1, groupCallParticipant, ha5Var.T2, B12, fileLocation, z4);
                tc5 tc5Var = xc5Var.y;
                tc5Var.setProgress(f);
                if (f < 1.0f) {
                    gl.U3(tc5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    gl.U3(tc5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                oa5 oa5Var = (oa5) view;
                ed2 participant = oa5Var.getParticipant();
                int i4 = i - this.H;
                oa5Var.a = ha5Var.m1.i(i);
                if (ha5Var.l2) {
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        ed2Var = (ed2) arrayList4.get(i4);
                    }
                    ed2Var = null;
                } else {
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        ed2Var = (ed2) arrayList3.get(i4);
                    }
                    ed2Var = null;
                }
                if (ed2Var != null) {
                    if (y57.B1(ed2Var.a.peer) == y57.B1(ha5Var.u2) && (s95Var2 = ha5Var.b4) != null) {
                        fileLocation = s95Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = ha5Var.b4.a;
                    }
                    if (oa5Var.getParticipant() != null) {
                        oa5Var.getParticipant().equals(ed2Var);
                    }
                    oa5Var.d = ed2Var;
                }
                if (participant == null || participant.equals(ed2Var) || !oa5Var.e || oa5Var.getRenderer() == null) {
                    return;
                }
                ha5Var.F0(oa5Var, false);
                ha5Var.F0(oa5Var, true);
                return;
            }
            return;
        }
        pa5 pa5Var = (pa5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= ha5Var.T2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= ha5Var.T2.l.size()) {
                if (ha5Var.l2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < ha5Var.T2.j.size()) {
                    l = (Long) ha5Var.T2.j.get(i5);
                    cd2 cd2Var = (cd2) ha5Var.T2.k.get(l);
                    z = cd2Var != null && cd2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) ha5Var.T2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = ha5Var.a;
                qoa qoaVar = pa5Var.c;
                qoa qoaVar2 = pa5Var.b;
                de0 de0Var = pa5Var.a;
                TLRPC.User X1 = ce7.s1(i8).X1(l);
                pa5Var.f = X1;
                rb0 rb0Var = pa5Var.e;
                if (X1 == null) {
                    rb0Var.f(21);
                } else {
                    rb0Var.q(X1);
                }
                qoaVar2.l(cec.r(pa5Var.f), false);
                de0Var.getImageReceiver().d = i8;
                de0Var.g(pa5Var.f, rb0Var);
                qoaVar.l(sc6.M0(z3 ? 2131745183 : z2 ? 2131745184 : z ? 2131751781 : 2131748851, null), false);
                float f3 = 0.5f;
                de0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                qoaVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                qoaVar.setAlpha(f3);
                ImageView imageView = pa5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) ha5Var.T2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new z95(this, launchActivity);
            } else if (i == 2) {
                aa5 aa5Var = new aa5(launchActivity);
                aa5Var.n = pqb.ih;
                Paint paint = new Paint();
                aa5Var.h = paint;
                paint.setColor(pqb.w0(null, pqb.Xg, false));
                aa5Var.e = new rb0((kqb) null);
                de0 de0Var = new de0(launchActivity);
                aa5Var.a = de0Var;
                de0Var.setRoundRadius(gl.M(24.0f));
                boolean z = sc6.a0;
                aa5Var.addView(de0Var, que.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                qoa qoaVar = new qoa(launchActivity);
                aa5Var.b = qoaVar;
                nrb.W(qoaVar, pqb.eh, null);
                qoaVar.setTypeface(gl.o());
                qoaVar.setTextSize(16);
                qoaVar.setGravity((sc6.a0 ? 5 : 3) | 48);
                boolean z2 = sc6.a0;
                aa5Var.addView(qoaVar, que.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                qoa qoaVar2 = new qoa(launchActivity);
                aa5Var.c = qoaVar2;
                qoaVar2.setTextSize(15);
                qoaVar2.setGravity((sc6.a0 ? 5 : 3) | 48);
                qoaVar2.setTextColor(pqb.w0(null, aa5Var.n, false));
                qoaVar2.l(sc6.M0(2131748851, null), false);
                boolean z3 = sc6.a0;
                aa5Var.addView(qoaVar2, que.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                aa5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, gl.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(pqb.w0(null, aa5Var.n, false), PorterDuff.Mode.MULTIPLY));
                aa5Var.addView(imageView, que.d(48, -1.0f, (sc6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                aa5Var.setWillNotDraw(false);
                aa5Var.setFocusable(true);
                view = aa5Var;
            } else if (i == 4) {
                view2 = new ba5(this, launchActivity);
            } else if (i != 5) {
                ha5 ha5Var = this.N;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, gl.M(10.0f));
                    boolean W = fd2.W(ha5Var.S2);
                    k5 k5Var = ha5Var.n1;
                    if (W) {
                        textView.setText(sc6.a0(null, null, 2131743093, sc6.G(ce7.s1(k5Var.a).l4.U0.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(sc6.a0(null, null, 2131742869, sc6.G(ce7.s1(k5Var.a).l4.U0.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (ha5Var.i2 == null) {
                        ha5Var.i2 = new v95();
                    }
                    view2 = new sb(launchActivity, ha5Var.i2);
                }
            } else {
                view = new z62(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            y95 y95Var = new y95(launchActivity);
            y95Var.h = 67;
            y95Var.n = (byte) 18;
            Paint paint2 = new Paint();
            y95Var.r = paint2;
            paint2.setColor(pqb.w0(null, pqb.Xg, false));
            y95Var.e = (byte) 23;
            qoa qoaVar3 = new qoa(launchActivity);
            y95Var.a = qoaVar3;
            nrb.W(qoaVar3, pqb.G6, null);
            qoaVar3.setTextSize(16);
            qoaVar3.setGravity(sc6.a0 ? 5 : 3);
            qoaVar3.setImportantForAccessibility(2);
            y95Var.addView(qoaVar3);
            qoa qoaVar4 = new qoa(launchActivity);
            y95Var.b = qoaVar4;
            nrb.W(qoaVar4, pqb.I6, null);
            qoaVar4.setTextSize(16);
            qoaVar4.setGravity(sc6.a0 ? 3 : 5);
            qoaVar4.setImportantForAccessibility(2);
            y95Var.addView(qoaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            y95Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            nrb.s(imageView2, pqb.m6, null, PorterDuff.Mode.MULTIPLY);
            y95Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            y95Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            y95Var.addView(imageView3);
            y95Var.setFocusable(true);
            view = y95Var;
        }
        return uv6.h(view, view, -1, -2);
    }

    @Override // r99
    public final void y(na9 na9Var) {
        b95 b95Var = this.N.H1;
        int i = na9Var.f;
        View view = na9Var.a;
        if (i == 1) {
            xc5 xc5Var = (xc5) view;
            int i2 = b95Var.getTag() != null ? pqb.ih : pqb.dh;
            xc5Var.f(i2, pqb.w0(null, i2, false));
            xc5Var.setDrawDivider(na9Var.b() != this.G - 2);
            return;
        }
        if (i == 2) {
            pa5 pa5Var = (pa5) view;
            int i3 = b95Var.getTag() != null ? pqb.ih : pqb.dh;
            pa5Var.a(i3, pqb.w0(null, i3, false));
            pa5Var.setDrawDivider(na9Var.b() != this.G - 2);
        }
    }
}
