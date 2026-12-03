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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ad5 extends lc9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final /* synthetic */ fd5 N;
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

    public ad5(fd5 fd5Var, LaunchActivity launchActivity) {
        this.N = fd5Var;
        this.c = launchActivity;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        fd5 fd5Var = this.N;
        ArrayList arrayList = fd5Var.f2;
        me2 me2Var = fd5Var.P2;
        if (me2Var == null || me2Var.k() || fd5Var.h2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.G = 0;
        this.M = fd5Var.P2.d.h(u87.C1(fd5Var.q2)) >= 0;
        if (fd5Var.b1()) {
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
        if (!arrayList.isEmpty() && fd5Var.B0() && fd5Var.P2.b.participants_count > ah7.s1(fd5Var.j1.a).n4.W0.f()) {
            int i4 = this.G;
            this.G = i4 + 1;
            this.K = i4;
        }
        int i5 = this.G;
        this.d = i5;
        int size2 = fd5Var.P2.g.size() + i5;
        this.G = size2;
        this.e = size2;
        if (fd5Var.P2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.G;
            this.f = i6;
            int size3 = fd5Var.P2.j.size() + i6;
            this.G = size3;
            this.h = size3;
        }
        if (fd5Var.P2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.G;
            this.n = i7;
            int size4 = fd5Var.P2.m.size() + i7;
            this.G = size4;
            this.r = size4;
        }
        if (fd5Var.P2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.G;
            this.s = i8;
            int size5 = fd5Var.P2.l.size() + i8;
            this.G = size5;
            this.w = size5;
        }
        if (fd5Var.b1()) {
            int i9 = this.G;
            this.y = i9;
            this.G = i9 + 2;
            this.E = i9 + 1;
        } else if (((!oe2.T(fd5Var.O2) || ((chat2 = fd5Var.O2) != null && chat2.megagroup)) && oe2.B(fd5Var.O2)) || (oe2.T(fd5Var.O2) && (chat = fd5Var.O2) != null && !chat.megagroup && oe2.t0(chat))) {
            int i10 = this.G;
            this.G = i10 + 1;
            this.x = i10;
        }
        int i11 = this.G;
        this.G = i11 + 1;
        this.F = i11;
    }

    @Override // sc9
    public final int b() {
        return this.G;
    }

    @Override // sc9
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

    @Override // sc9
    public final void f() {
        E();
        super.f();
    }

    @Override // sc9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // sc9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // sc9
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // sc9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // sc9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // sc9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        pc5 pc5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        ne2 ne2Var;
        pc5 pc5Var2;
        fd5 fd5Var = this.N;
        ArrayList arrayList = fd5Var.t2;
        ArrayList arrayList2 = fd5Var.v2;
        ArrayList arrayList3 = fd5Var.f2;
        ArrayList arrayList4 = fd5Var.u2;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            pf5 pf5Var = (pf5) view;
            if (i == this.y) {
                int v0 = wtb.v0(wtb.v6, fd5Var.H0);
                pf5Var.a(v0, v0);
                pf5Var.b(R.drawable.msg_contact_add, qf6.M0(2131743061, null), true);
                return;
            } else {
                if (i == this.E) {
                    int v02 = wtb.v0(wtb.v6, fd5Var.H0);
                    pf5Var.a(v02, v02);
                    pf5Var.b(R.drawable.msg_link2, qf6.M0(2131743056, null), false);
                    return;
                }
                int S0 = pl.S0(fd5Var.D1.getTag() != null ? 1.0f : 0.0f, 1.0f, wtb.w0(null, wtb.ch, false), wtb.w0(null, wtb.fh, false));
                pf5Var.a(S0, S0);
                if (!oe2.T(fd5Var.O2) || (chat = fd5Var.O2) == null || chat.megagroup || !oe2.t0(chat)) {
                    pf5Var.b(R.drawable.msg_contact_add, qf6.M0(2131743009, null), false);
                    return;
                } else {
                    pf5Var.b(R.drawable.msg_link, qf6.M0(2131742972, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            vf5 vf5Var = (vf5) view;
            int i3 = i - this.d;
            if (fd5Var.h2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < fd5Var.P2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) fd5Var.P2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long C1 = u87.C1(groupCallParticipant.peer);
                long C12 = u87.C1(fd5Var.q2);
                if (C1 == C12 && (pc5Var = fd5Var.X3) != null) {
                    fileLocation = pc5Var.c;
                }
                float f = fileLocation != null ? fd5Var.X3.a : 1.0f;
                boolean z4 = vf5Var.getParticipant() != null && u87.C1(vf5Var.getParticipant().peer) == C1;
                vf5Var.e(fd5Var.j1, groupCallParticipant, fd5Var.P2, C12, fileLocation, z4);
                rf5 rf5Var = vf5Var.y;
                rf5Var.setProgress(f);
                if (f < 1.0f) {
                    pl.V3(rf5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    pl.V3(rf5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                md5 md5Var = (md5) view;
                ne2 participant = md5Var.getParticipant();
                int i4 = i - this.H;
                md5Var.a = fd5Var.i1.i(i);
                if (fd5Var.h2) {
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        ne2Var = (ne2) arrayList4.get(i4);
                    }
                    ne2Var = null;
                } else {
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        ne2Var = (ne2) arrayList3.get(i4);
                    }
                    ne2Var = null;
                }
                if (ne2Var != null) {
                    if (u87.C1(ne2Var.a.peer) == u87.C1(fd5Var.q2) && (pc5Var2 = fd5Var.X3) != null) {
                        fileLocation = pc5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = fd5Var.X3.a;
                    }
                    if (md5Var.getParticipant() != null) {
                        md5Var.getParticipant().equals(ne2Var);
                    }
                    md5Var.d = ne2Var;
                }
                if (participant == null || participant.equals(ne2Var) || !md5Var.e || md5Var.getRenderer() == null) {
                    return;
                }
                fd5Var.z0(md5Var, false);
                fd5Var.z0(md5Var, true);
                return;
            }
            return;
        }
        nd5 nd5Var = (nd5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= fd5Var.P2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= fd5Var.P2.l.size()) {
                if (fd5Var.h2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < fd5Var.P2.j.size()) {
                    l = (Long) fd5Var.P2.j.get(i5);
                    le2 le2Var = (le2) fd5Var.P2.k.get(l);
                    z = le2Var != null && le2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) fd5Var.P2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = fd5Var.a;
                ura uraVar = nd5Var.c;
                ura uraVar2 = nd5Var.b;
                bf0 bf0Var = nd5Var.a;
                TLRPC.User X1 = ah7.s1(i8).X1(l);
                nd5Var.f = X1;
                pc0 pc0Var = nd5Var.e;
                if (X1 == null) {
                    pc0Var.f(21);
                } else {
                    pc0Var.q(X1);
                }
                uraVar2.l(mhc.r(nd5Var.f), false);
                bf0Var.getImageReceiver().d = i8;
                bf0Var.g(nd5Var.f, pc0Var);
                uraVar.l(qf6.M0(z3 ? 2131745176 : z2 ? 2131745177 : z ? 2131751781 : 2131748851, null), false);
                float f3 = 0.5f;
                bf0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                uraVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                uraVar.setAlpha(f3);
                ImageView imageView = nd5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) fd5Var.P2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new xc5(this, launchActivity);
            } else if (i == 2) {
                yc5 yc5Var = new yc5(launchActivity);
                yc5Var.n = wtb.ih;
                Paint paint = new Paint();
                yc5Var.h = paint;
                paint.setColor(wtb.w0(null, wtb.Xg, false));
                yc5Var.e = new pc0((stb) null);
                bf0 bf0Var = new bf0(launchActivity);
                yc5Var.a = bf0Var;
                bf0Var.setRoundRadius(pl.M(24.0f));
                boolean z = qf6.a0;
                yc5Var.addView(bf0Var, sye.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                ura uraVar = new ura(launchActivity);
                yc5Var.b = uraVar;
                uub.W(uraVar, wtb.eh, null);
                uraVar.setTypeface(pl.o());
                uraVar.setTextSize(16);
                uraVar.setGravity((qf6.a0 ? 5 : 3) | 48);
                boolean z2 = qf6.a0;
                yc5Var.addView(uraVar, sye.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                ura uraVar2 = new ura(launchActivity);
                yc5Var.c = uraVar2;
                uraVar2.setTextSize(15);
                uraVar2.setGravity((qf6.a0 ? 5 : 3) | 48);
                uraVar2.setTextColor(wtb.w0(null, yc5Var.n, false));
                uraVar2.l(qf6.M0(2131748851, null), false);
                boolean z3 = qf6.a0;
                yc5Var.addView(uraVar2, sye.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                yc5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, pl.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(wtb.w0(null, yc5Var.n, false), PorterDuff.Mode.MULTIPLY));
                yc5Var.addView(imageView, sye.d(48, -1.0f, (qf6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                yc5Var.setWillNotDraw(false);
                yc5Var.setFocusable(true);
                view = yc5Var;
            } else if (i == 4) {
                view2 = new zc5(this, launchActivity);
            } else if (i != 5) {
                fd5 fd5Var = this.N;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, pl.M(10.0f));
                    boolean W = oe2.W(fd5Var.O2);
                    k5 k5Var = fd5Var.j1;
                    if (W) {
                        textView.setText(qf6.a0(null, null, 2131743085, qf6.G(ah7.s1(k5Var.a).n4.W0.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(qf6.a0(null, null, 2131742861, qf6.G(ah7.s1(k5Var.a).n4.W0.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (fd5Var.e2 == null) {
                        fd5Var.e2 = new tc5();
                    }
                    view2 = new tb(launchActivity, fd5Var.e2);
                }
            } else {
                view = new i82(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            wc5 wc5Var = new wc5(launchActivity);
            wc5Var.h = 67;
            wc5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            wc5Var.r = paint2;
            paint2.setColor(wtb.w0(null, wtb.Xg, false));
            wc5Var.e = (byte) 23;
            ura uraVar3 = new ura(launchActivity);
            wc5Var.a = uraVar3;
            uub.W(uraVar3, wtb.G6, null);
            uraVar3.setTextSize(16);
            uraVar3.setGravity(qf6.a0 ? 5 : 3);
            uraVar3.setImportantForAccessibility(2);
            wc5Var.addView(uraVar3);
            ura uraVar4 = new ura(launchActivity);
            wc5Var.b = uraVar4;
            uub.W(uraVar4, wtb.I6, null);
            uraVar4.setTextSize(16);
            uraVar4.setGravity(qf6.a0 ? 3 : 5);
            uraVar4.setImportantForAccessibility(2);
            wc5Var.addView(uraVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            wc5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            uub.s(imageView2, wtb.m6, null, PorterDuff.Mode.MULTIPLY);
            wc5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            wc5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            wc5Var.addView(imageView3);
            wc5Var.setFocusable(true);
            view = wc5Var;
        }
        return x07.h(view, view, -1, -2);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        yb5 yb5Var = this.N.D1;
        int i = pd9Var.f;
        View view = pd9Var.a;
        if (i == 1) {
            vf5 vf5Var = (vf5) view;
            int i2 = yb5Var.getTag() != null ? wtb.ih : wtb.dh;
            vf5Var.f(i2, wtb.w0(null, i2, false));
            vf5Var.setDrawDivider(pd9Var.b() != this.G - 2);
            return;
        }
        if (i == 2) {
            nd5 nd5Var = (nd5) view;
            int i3 = yb5Var.getTag() != null ? wtb.ih : wtb.dh;
            nd5Var.a(i3, wtb.w0(null, i3, false));
            nd5Var.setDrawDivider(pd9Var.b() != this.G - 2);
        }
    }
}
