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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class se5 extends xe9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final /* synthetic */ xe5 N;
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

    public se5(xe5 xe5Var, LaunchActivity launchActivity) {
        this.N = xe5Var;
        this.c = launchActivity;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        xe5 xe5Var = this.N;
        ArrayList arrayList = xe5Var.f2;
        te2 te2Var = xe5Var.P2;
        if (te2Var == null || te2Var.k() || xe5Var.h2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.G = 0;
        this.M = xe5Var.P2.d.h(ca7.C1(xe5Var.q2)) >= 0;
        if (xe5Var.b1()) {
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
        if (!arrayList.isEmpty() && xe5Var.B0() && xe5Var.P2.b.participants_count > li7.s1(xe5Var.j1.a).n4.W0.f()) {
            int i4 = this.G;
            this.G = i4 + 1;
            this.K = i4;
        }
        int i5 = this.G;
        this.d = i5;
        int size2 = xe5Var.P2.g.size() + i5;
        this.G = size2;
        this.e = size2;
        if (xe5Var.P2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.G;
            this.f = i6;
            int size3 = xe5Var.P2.j.size() + i6;
            this.G = size3;
            this.h = size3;
        }
        if (xe5Var.P2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.G;
            this.n = i7;
            int size4 = xe5Var.P2.m.size() + i7;
            this.G = size4;
            this.r = size4;
        }
        if (xe5Var.P2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.G;
            this.s = i8;
            int size5 = xe5Var.P2.l.size() + i8;
            this.G = size5;
            this.w = size5;
        }
        if (xe5Var.b1()) {
            int i9 = this.G;
            this.y = i9;
            this.G = i9 + 2;
            this.E = i9 + 1;
        } else if (((!ve2.T(xe5Var.O2) || ((chat2 = xe5Var.O2) != null && chat2.megagroup)) && ve2.B(xe5Var.O2)) || (ve2.T(xe5Var.O2) && (chat = xe5Var.O2) != null && !chat.megagroup && ve2.t0(chat))) {
            int i10 = this.G;
            this.G = i10 + 1;
            this.x = i10;
        }
        int i11 = this.G;
        this.G = i11 + 1;
        this.F = i11;
    }

    @Override // df9
    public final int b() {
        return this.G;
    }

    @Override // df9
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

    @Override // df9
    public final void f() {
        E();
        super.f();
    }

    @Override // df9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // df9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // df9
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // df9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // df9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // df9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ie5 ie5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        ue2 ue2Var;
        ie5 ie5Var2;
        xe5 xe5Var = this.N;
        ArrayList arrayList = xe5Var.t2;
        ArrayList arrayList2 = xe5Var.v2;
        ArrayList arrayList3 = xe5Var.f2;
        ArrayList arrayList4 = xe5Var.u2;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            gh5 gh5Var = (gh5) view;
            if (i == this.y) {
                int w0 = jwb.w0(jwb.v6, xe5Var.H0);
                gh5Var.a(w0, w0);
                gh5Var.b(R.drawable.msg_contact_add, jh6.M0(2131742996, null), true);
                return;
            } else {
                if (i == this.E) {
                    int w02 = jwb.w0(jwb.v6, xe5Var.H0);
                    gh5Var.a(w02, w02);
                    gh5Var.b(R.drawable.msg_link2, jh6.M0(2131742991, null), false);
                    return;
                }
                int T0 = am.T0(xe5Var.D1.getTag() != null ? 1.0f : 0.0f, 1.0f, jwb.x0(null, jwb.ah, false), jwb.x0(null, jwb.dh, false));
                gh5Var.a(T0, T0);
                if (!ve2.T(xe5Var.O2) || (chat = xe5Var.O2) == null || chat.megagroup || !ve2.t0(chat)) {
                    gh5Var.b(R.drawable.msg_contact_add, jh6.M0(2131742944, null), false);
                    return;
                } else {
                    gh5Var.b(R.drawable.msg_link, jh6.M0(2131742907, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            mh5 mh5Var = (mh5) view;
            int i3 = i - this.d;
            if (xe5Var.h2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < xe5Var.P2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) xe5Var.P2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long C1 = ca7.C1(groupCallParticipant.peer);
                long C12 = ca7.C1(xe5Var.q2);
                if (C1 == C12 && (ie5Var = xe5Var.X3) != null) {
                    fileLocation = ie5Var.c;
                }
                float f = fileLocation != null ? xe5Var.X3.a : 1.0f;
                boolean z4 = mh5Var.getParticipant() != null && ca7.C1(mh5Var.getParticipant().peer) == C1;
                mh5Var.e(xe5Var.j1, groupCallParticipant, xe5Var.P2, C12, fileLocation, z4);
                ih5 ih5Var = mh5Var.y;
                ih5Var.setProgress(f);
                if (f < 1.0f) {
                    am.W3(ih5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    am.W3(ih5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                ef5 ef5Var = (ef5) view;
                ue2 participant = ef5Var.getParticipant();
                int i4 = i - this.H;
                ef5Var.a = xe5Var.i1.i(i);
                if (xe5Var.h2) {
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        ue2Var = (ue2) arrayList4.get(i4);
                    }
                    ue2Var = null;
                } else {
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        ue2Var = (ue2) arrayList3.get(i4);
                    }
                    ue2Var = null;
                }
                if (ue2Var != null) {
                    if (ca7.C1(ue2Var.a.peer) == ca7.C1(xe5Var.q2) && (ie5Var2 = xe5Var.X3) != null) {
                        fileLocation = ie5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = xe5Var.X3.a;
                    }
                    if (ef5Var.getParticipant() != null) {
                        ef5Var.getParticipant().equals(ue2Var);
                    }
                    ef5Var.d = ue2Var;
                }
                if (participant == null || participant.equals(ue2Var) || !ef5Var.e || ef5Var.getRenderer() == null) {
                    return;
                }
                xe5Var.z0(ef5Var, false);
                xe5Var.z0(ef5Var, true);
                return;
            }
            return;
        }
        ff5 ff5Var = (ff5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= xe5Var.P2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= xe5Var.P2.l.size()) {
                if (xe5Var.h2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < xe5Var.P2.j.size()) {
                    l = (Long) xe5Var.P2.j.get(i5);
                    se2 se2Var = (se2) xe5Var.P2.k.get(l);
                    z = se2Var != null && se2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) xe5Var.P2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = xe5Var.a;
                kua kuaVar = ff5Var.c;
                kua kuaVar2 = ff5Var.b;
                lf0 lf0Var = ff5Var.a;
                TLRPC.User X1 = li7.s1(i8).X1(l);
                ff5Var.f = X1;
                zc0 zc0Var = ff5Var.e;
                if (X1 == null) {
                    zc0Var.f(21);
                } else {
                    zc0Var.q(X1);
                }
                kuaVar2.l(rjc.r(ff5Var.f), false);
                lf0Var.getImageReceiver().d = i8;
                lf0Var.g(ff5Var.f, zc0Var);
                kuaVar.l(jh6.M0(z3 ? 2131745113 : z2 ? 2131745114 : z ? 2131751783 : 2131748835, null), false);
                float f3 = 0.5f;
                lf0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                kuaVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                kuaVar.setAlpha(f3);
                ImageView imageView = ff5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) xe5Var.P2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new pe5(this, launchActivity);
            } else if (i == 2) {
                qe5 qe5Var = new qe5(launchActivity);
                qe5Var.n = jwb.gh;
                Paint paint = new Paint();
                qe5Var.h = paint;
                paint.setColor(jwb.x0(null, jwb.Vg, false));
                qe5Var.e = new zc0((ewb) null);
                lf0 lf0Var = new lf0(launchActivity);
                qe5Var.a = lf0Var;
                lf0Var.setRoundRadius(am.M(24.0f));
                boolean z = jh6.a0;
                qe5Var.addView(lf0Var, b1f.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                kua kuaVar = new kua(launchActivity);
                qe5Var.b = kuaVar;
                hxb.W(kuaVar, jwb.ch, null);
                kuaVar.setTypeface(am.o());
                kuaVar.setTextSize(16);
                kuaVar.setGravity((jh6.a0 ? 5 : 3) | 48);
                boolean z2 = jh6.a0;
                qe5Var.addView(kuaVar, b1f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                kua kuaVar2 = new kua(launchActivity);
                qe5Var.c = kuaVar2;
                kuaVar2.setTextSize(15);
                kuaVar2.setGravity((jh6.a0 ? 5 : 3) | 48);
                kuaVar2.setTextColor(jwb.x0(null, qe5Var.n, false));
                kuaVar2.l(jh6.M0(2131748835, null), false);
                boolean z3 = jh6.a0;
                qe5Var.addView(kuaVar2, b1f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                qe5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, am.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(jwb.x0(null, qe5Var.n, false), PorterDuff.Mode.MULTIPLY));
                qe5Var.addView(imageView, b1f.d(48, -1.0f, (jh6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                qe5Var.setWillNotDraw(false);
                qe5Var.setFocusable(true);
                view = qe5Var;
            } else if (i == 4) {
                view2 = new re5(this, launchActivity);
            } else if (i != 5) {
                xe5 xe5Var = this.N;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, am.M(10.0f));
                    boolean W = ve2.W(xe5Var.O2);
                    k5 k5Var = xe5Var.j1;
                    if (W) {
                        textView.setText(jh6.a0(null, null, 2131743020, jh6.G(li7.s1(k5Var.a).n4.W0.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(jh6.a0(null, null, 2131742796, jh6.G(li7.s1(k5Var.a).n4.W0.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (xe5Var.e2 == null) {
                        xe5Var.e2 = new le5();
                    }
                    view2 = new vb(launchActivity, xe5Var.e2);
                }
            } else {
                view = new n82(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            oe5 oe5Var = new oe5(launchActivity);
            oe5Var.h = 67;
            oe5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            oe5Var.r = paint2;
            paint2.setColor(jwb.x0(null, jwb.Vg, false));
            oe5Var.e = (byte) 23;
            kua kuaVar3 = new kua(launchActivity);
            oe5Var.a = kuaVar3;
            hxb.W(kuaVar3, jwb.G6, null);
            kuaVar3.setTextSize(16);
            kuaVar3.setGravity(jh6.a0 ? 5 : 3);
            kuaVar3.setImportantForAccessibility(2);
            oe5Var.addView(kuaVar3);
            kua kuaVar4 = new kua(launchActivity);
            oe5Var.b = kuaVar4;
            hxb.W(kuaVar4, jwb.I6, null);
            kuaVar4.setTextSize(16);
            kuaVar4.setGravity(jh6.a0 ? 3 : 5);
            kuaVar4.setImportantForAccessibility(2);
            oe5Var.addView(kuaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            oe5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            hxb.s(imageView2, jwb.m6, null, PorterDuff.Mode.MULTIPLY);
            oe5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            oe5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            oe5Var.addView(imageView3);
            oe5Var.setFocusable(true);
            view = oe5Var;
        }
        return xz6.h(view, view, -1, -2);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        rd5 rd5Var = this.N.D1;
        int i = zf9Var.f;
        View view = zf9Var.a;
        if (i == 1) {
            mh5 mh5Var = (mh5) view;
            int i2 = rd5Var.getTag() != null ? jwb.gh : jwb.bh;
            mh5Var.f(i2, jwb.x0(null, i2, false));
            mh5Var.setDrawDivider(zf9Var.b() != this.G - 2);
            return;
        }
        if (i == 2) {
            ff5 ff5Var = (ff5) view;
            int i3 = rd5Var.getTag() != null ? jwb.gh : jwb.bh;
            ff5Var.a(i3, jwb.x0(null, i3, false));
            ff5Var.setDrawDivider(zf9Var.b() != this.G - 2);
        }
    }
}
