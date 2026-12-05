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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class id5 extends sd9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final /* synthetic */ nd5 N;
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

    public id5(nd5 nd5Var, LaunchActivity launchActivity) {
        this.N = nd5Var;
        this.c = launchActivity;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        nd5 nd5Var = this.N;
        ArrayList arrayList = nd5Var.f2;
        le2 le2Var = nd5Var.P2;
        if (le2Var == null || le2Var.k() || nd5Var.h2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.G = 0;
        this.M = nd5Var.P2.d.h(e97.C1(nd5Var.q2)) >= 0;
        if (nd5Var.b1()) {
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
        if (!arrayList.isEmpty() && nd5Var.B0() && nd5Var.P2.b.participants_count > kh7.s1(nd5Var.j1.a).n4.X0.f()) {
            int i4 = this.G;
            this.G = i4 + 1;
            this.K = i4;
        }
        int i5 = this.G;
        this.d = i5;
        int size2 = nd5Var.P2.g.size() + i5;
        this.G = size2;
        this.e = size2;
        if (nd5Var.P2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.G;
            this.f = i6;
            int size3 = nd5Var.P2.j.size() + i6;
            this.G = size3;
            this.h = size3;
        }
        if (nd5Var.P2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.G;
            this.n = i7;
            int size4 = nd5Var.P2.m.size() + i7;
            this.G = size4;
            this.r = size4;
        }
        if (nd5Var.P2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.G;
            this.s = i8;
            int size5 = nd5Var.P2.l.size() + i8;
            this.G = size5;
            this.w = size5;
        }
        if (nd5Var.b1()) {
            int i9 = this.G;
            this.y = i9;
            this.G = i9 + 2;
            this.E = i9 + 1;
        } else if (((!ne2.T(nd5Var.O2) || ((chat2 = nd5Var.O2) != null && chat2.megagroup)) && ne2.B(nd5Var.O2)) || (ne2.T(nd5Var.O2) && (chat = nd5Var.O2) != null && !chat.megagroup && ne2.t0(chat))) {
            int i10 = this.G;
            this.G = i10 + 1;
            this.x = i10;
        }
        int i11 = this.G;
        this.G = i11 + 1;
        this.F = i11;
    }

    @Override // yd9
    public final int b() {
        return this.G;
    }

    @Override // yd9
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

    @Override // yd9
    public final void f() {
        E();
        super.f();
    }

    @Override // yd9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // yd9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // yd9
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // yd9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // yd9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // yd9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        yc5 yc5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        me2 me2Var;
        yc5 yc5Var2;
        nd5 nd5Var = this.N;
        ArrayList arrayList = nd5Var.t2;
        ArrayList arrayList2 = nd5Var.v2;
        ArrayList arrayList3 = nd5Var.f2;
        ArrayList arrayList4 = nd5Var.u2;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            wf5 wf5Var = (wf5) view;
            if (i == this.y) {
                int v0 = lvb.v0(lvb.v6, nd5Var.H0);
                wf5Var.a(v0, v0);
                wf5Var.b(R.drawable.msg_contact_add, ag6.M0(2131743018, null), true);
                return;
            } else {
                if (i == this.E) {
                    int v02 = lvb.v0(lvb.v6, nd5Var.H0);
                    wf5Var.a(v02, v02);
                    wf5Var.b(R.drawable.msg_link2, ag6.M0(2131743013, null), false);
                    return;
                }
                int S0 = pl.S0(nd5Var.D1.getTag() != null ? 1.0f : 0.0f, 1.0f, lvb.w0(null, lvb.ch, false), lvb.w0(null, lvb.fh, false));
                wf5Var.a(S0, S0);
                if (!ne2.T(nd5Var.O2) || (chat = nd5Var.O2) == null || chat.megagroup || !ne2.t0(chat)) {
                    wf5Var.b(R.drawable.msg_contact_add, ag6.M0(2131742966, null), false);
                    return;
                } else {
                    wf5Var.b(R.drawable.msg_link, ag6.M0(2131742929, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            cg5 cg5Var = (cg5) view;
            int i3 = i - this.d;
            if (nd5Var.h2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < nd5Var.P2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) nd5Var.P2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long C1 = e97.C1(groupCallParticipant.peer);
                long C12 = e97.C1(nd5Var.q2);
                if (C1 == C12 && (yc5Var = nd5Var.X3) != null) {
                    fileLocation = yc5Var.c;
                }
                float f = fileLocation != null ? nd5Var.X3.a : 1.0f;
                boolean z4 = cg5Var.getParticipant() != null && e97.C1(cg5Var.getParticipant().peer) == C1;
                cg5Var.e(nd5Var.j1, groupCallParticipant, nd5Var.P2, C12, fileLocation, z4);
                yf5 yf5Var = cg5Var.y;
                yf5Var.setProgress(f);
                if (f < 1.0f) {
                    pl.V3(yf5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    pl.V3(yf5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                ud5 ud5Var = (ud5) view;
                me2 participant = ud5Var.getParticipant();
                int i4 = i - this.H;
                ud5Var.a = nd5Var.i1.i(i);
                if (nd5Var.h2) {
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        me2Var = (me2) arrayList4.get(i4);
                    }
                    me2Var = null;
                } else {
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        me2Var = (me2) arrayList3.get(i4);
                    }
                    me2Var = null;
                }
                if (me2Var != null) {
                    if (e97.C1(me2Var.a.peer) == e97.C1(nd5Var.q2) && (yc5Var2 = nd5Var.X3) != null) {
                        fileLocation = yc5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = nd5Var.X3.a;
                    }
                    if (ud5Var.getParticipant() != null) {
                        ud5Var.getParticipant().equals(me2Var);
                    }
                    ud5Var.d = me2Var;
                }
                if (participant == null || participant.equals(me2Var) || !ud5Var.e || ud5Var.getRenderer() == null) {
                    return;
                }
                nd5Var.z0(ud5Var, false);
                nd5Var.z0(ud5Var, true);
                return;
            }
            return;
        }
        vd5 vd5Var = (vd5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= nd5Var.P2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= nd5Var.P2.l.size()) {
                if (nd5Var.h2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < nd5Var.P2.j.size()) {
                    l = (Long) nd5Var.P2.j.get(i5);
                    ke2 ke2Var = (ke2) nd5Var.P2.k.get(l);
                    z = ke2Var != null && ke2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) nd5Var.P2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = nd5Var.a;
                gta gtaVar = vd5Var.c;
                gta gtaVar2 = vd5Var.b;
                bf0 bf0Var = vd5Var.a;
                TLRPC.User X1 = kh7.s1(i8).X1(l);
                vd5Var.f = X1;
                pc0 pc0Var = vd5Var.e;
                if (X1 == null) {
                    pc0Var.f(21);
                } else {
                    pc0Var.q(X1);
                }
                gtaVar2.l(bjc.r(vd5Var.f), false);
                bf0Var.getImageReceiver().d = i8;
                bf0Var.g(vd5Var.f, pc0Var);
                gtaVar.l(ag6.M0(z3 ? 2131745135 : z2 ? 2131745136 : z ? 2131751781 : 2131748851, null), false);
                float f3 = 0.5f;
                bf0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                gtaVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                gtaVar.setAlpha(f3);
                ImageView imageView = vd5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) nd5Var.P2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new fd5(this, launchActivity);
            } else if (i == 2) {
                gd5 gd5Var = new gd5(launchActivity);
                gd5Var.n = lvb.ih;
                Paint paint = new Paint();
                gd5Var.h = paint;
                paint.setColor(lvb.w0(null, lvb.Xg, false));
                gd5Var.e = new pc0((hvb) null);
                bf0 bf0Var = new bf0(launchActivity);
                gd5Var.a = bf0Var;
                bf0Var.setRoundRadius(pl.M(24.0f));
                boolean z = ag6.a0;
                gd5Var.addView(bf0Var, j0f.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                gta gtaVar = new gta(launchActivity);
                gd5Var.b = gtaVar;
                jwb.W(gtaVar, lvb.eh, null);
                gtaVar.setTypeface(pl.o());
                gtaVar.setTextSize(16);
                gtaVar.setGravity((ag6.a0 ? 5 : 3) | 48);
                boolean z2 = ag6.a0;
                gd5Var.addView(gtaVar, j0f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                gta gtaVar2 = new gta(launchActivity);
                gd5Var.c = gtaVar2;
                gtaVar2.setTextSize(15);
                gtaVar2.setGravity((ag6.a0 ? 5 : 3) | 48);
                gtaVar2.setTextColor(lvb.w0(null, gd5Var.n, false));
                gtaVar2.l(ag6.M0(2131748851, null), false);
                boolean z3 = ag6.a0;
                gd5Var.addView(gtaVar2, j0f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                gd5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, pl.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(lvb.w0(null, gd5Var.n, false), PorterDuff.Mode.MULTIPLY));
                gd5Var.addView(imageView, j0f.d(48, -1.0f, (ag6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                gd5Var.setWillNotDraw(false);
                gd5Var.setFocusable(true);
                view = gd5Var;
            } else if (i == 4) {
                view2 = new hd5(this, launchActivity);
            } else if (i != 5) {
                nd5 nd5Var = this.N;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, pl.M(10.0f));
                    boolean W = ne2.W(nd5Var.O2);
                    k5 k5Var = nd5Var.j1;
                    if (W) {
                        textView.setText(ag6.a0(null, null, 2131743042, ag6.G(kh7.s1(k5Var.a).n4.X0.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(ag6.a0(null, null, 2131742818, ag6.G(kh7.s1(k5Var.a).n4.X0.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (nd5Var.e2 == null) {
                        nd5Var.e2 = new bd5();
                    }
                    view2 = new tb(launchActivity, nd5Var.e2);
                }
            } else {
                view = new h82(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            ed5 ed5Var = new ed5(launchActivity);
            ed5Var.h = 67;
            ed5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            ed5Var.r = paint2;
            paint2.setColor(lvb.w0(null, lvb.Xg, false));
            ed5Var.e = (byte) 23;
            gta gtaVar3 = new gta(launchActivity);
            ed5Var.a = gtaVar3;
            jwb.W(gtaVar3, lvb.G6, null);
            gtaVar3.setTextSize(16);
            gtaVar3.setGravity(ag6.a0 ? 5 : 3);
            gtaVar3.setImportantForAccessibility(2);
            ed5Var.addView(gtaVar3);
            gta gtaVar4 = new gta(launchActivity);
            ed5Var.b = gtaVar4;
            jwb.W(gtaVar4, lvb.I6, null);
            gtaVar4.setTextSize(16);
            gtaVar4.setGravity(ag6.a0 ? 3 : 5);
            gtaVar4.setImportantForAccessibility(2);
            ed5Var.addView(gtaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            ed5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            jwb.s(imageView2, lvb.m6, null, PorterDuff.Mode.MULTIPLY);
            ed5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            ed5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            ed5Var.addView(imageView3);
            ed5Var.setFocusable(true);
            view = ed5Var;
        }
        return wx6.h(view, view, -1, -2);
    }

    @Override // yd9
    public final void y(ue9 ue9Var) {
        gc5 gc5Var = this.N.D1;
        int i = ue9Var.f;
        View view = ue9Var.a;
        if (i == 1) {
            cg5 cg5Var = (cg5) view;
            int i2 = gc5Var.getTag() != null ? lvb.ih : lvb.dh;
            cg5Var.f(i2, lvb.w0(null, i2, false));
            cg5Var.setDrawDivider(ue9Var.b() != this.G - 2);
            return;
        }
        if (i == 2) {
            vd5 vd5Var = (vd5) view;
            int i3 = gc5Var.getTag() != null ? lvb.ih : lvb.dh;
            vd5Var.a(i3, lvb.w0(null, i3, false));
            vd5Var.setDrawDivider(ue9Var.b() != this.G - 2);
        }
    }
}
