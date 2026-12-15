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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pf5 extends cg9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final /* synthetic */ uf5 N;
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

    public pf5(uf5 uf5Var, LaunchActivity launchActivity) {
        this.N = uf5Var;
        this.c = launchActivity;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        uf5 uf5Var = this.N;
        ArrayList arrayList = uf5Var.f2;
        ze2 ze2Var = uf5Var.P2;
        if (ze2Var == null || ze2Var.k() || uf5Var.h2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.G = 0;
        this.M = uf5Var.P2.d.h(ab7.C1(uf5Var.q2)) >= 0;
        if (uf5Var.b1()) {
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
        if (!arrayList.isEmpty() && uf5Var.B0() && uf5Var.P2.b.participants_count > lj7.s1(uf5Var.j1.a).n4.V0.f()) {
            int i4 = this.G;
            this.G = i4 + 1;
            this.K = i4;
        }
        int i5 = this.G;
        this.d = i5;
        int size2 = uf5Var.P2.g.size() + i5;
        this.G = size2;
        this.e = size2;
        if (uf5Var.P2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.G;
            this.f = i6;
            int size3 = uf5Var.P2.j.size() + i6;
            this.G = size3;
            this.h = size3;
        }
        if (uf5Var.P2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.G;
            this.n = i7;
            int size4 = uf5Var.P2.m.size() + i7;
            this.G = size4;
            this.r = size4;
        }
        if (uf5Var.P2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.G;
            this.s = i8;
            int size5 = uf5Var.P2.l.size() + i8;
            this.G = size5;
            this.w = size5;
        }
        if (uf5Var.b1()) {
            int i9 = this.G;
            this.y = i9;
            this.G = i9 + 2;
            this.E = i9 + 1;
        } else if (((!bf2.T(uf5Var.O2) || ((chat2 = uf5Var.O2) != null && chat2.megagroup)) && bf2.B(uf5Var.O2)) || (bf2.T(uf5Var.O2) && (chat = uf5Var.O2) != null && !chat.megagroup && bf2.t0(chat))) {
            int i10 = this.G;
            this.G = i10 + 1;
            this.x = i10;
        }
        int i11 = this.G;
        this.G = i11 + 1;
        this.F = i11;
    }

    @Override // ig9
    public final int b() {
        return this.G;
    }

    @Override // ig9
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

    @Override // ig9
    public final void f() {
        E();
        super.f();
    }

    @Override // ig9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // ig9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // ig9
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // ig9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // ig9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // ig9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ff5 ff5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        af2 af2Var;
        ff5 ff5Var2;
        uf5 uf5Var = this.N;
        ArrayList arrayList = uf5Var.t2;
        ArrayList arrayList2 = uf5Var.v2;
        ArrayList arrayList3 = uf5Var.f2;
        ArrayList arrayList4 = uf5Var.u2;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            di5 di5Var = (di5) view;
            if (i == this.y) {
                int u0 = cyb.u0(cyb.p6, uf5Var.H0);
                di5Var.a(u0, u0);
                di5Var.b(R.drawable.msg_contact_add, hi6.M0(2131742979, null), true);
                return;
            } else {
                if (i == this.E) {
                    int u02 = cyb.u0(cyb.p6, uf5Var.H0);
                    di5Var.a(u02, u02);
                    di5Var.b(R.drawable.msg_link2, hi6.M0(2131742974, null), false);
                    return;
                }
                int T0 = bm.T0(uf5Var.D1.getTag() != null ? 1.0f : 0.0f, 1.0f, cyb.v0(null, cyb.Ug, false), cyb.v0(null, cyb.Xg, false));
                di5Var.a(T0, T0);
                if (!bf2.T(uf5Var.O2) || (chat = uf5Var.O2) == null || chat.megagroup || !bf2.t0(chat)) {
                    di5Var.b(R.drawable.msg_contact_add, hi6.M0(2131742927, null), false);
                    return;
                } else {
                    di5Var.b(R.drawable.msg_link, hi6.M0(2131742890, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            ji5 ji5Var = (ji5) view;
            int i3 = i - this.d;
            if (uf5Var.h2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < uf5Var.P2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) uf5Var.P2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long C1 = ab7.C1(groupCallParticipant.peer);
                long C12 = ab7.C1(uf5Var.q2);
                if (C1 == C12 && (ff5Var = uf5Var.X3) != null) {
                    fileLocation = ff5Var.c;
                }
                float f = fileLocation != null ? uf5Var.X3.a : 1.0f;
                boolean z4 = ji5Var.getParticipant() != null && ab7.C1(ji5Var.getParticipant().peer) == C1;
                ji5Var.e(uf5Var.j1, groupCallParticipant, uf5Var.P2, C12, fileLocation, z4);
                fi5 fi5Var = ji5Var.y;
                fi5Var.setProgress(f);
                if (f < 1.0f) {
                    bm.W3(fi5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    bm.W3(fi5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                bg5 bg5Var = (bg5) view;
                af2 participant = bg5Var.getParticipant();
                int i4 = i - this.H;
                bg5Var.a = uf5Var.i1.i(i);
                if (uf5Var.h2) {
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        af2Var = (af2) arrayList4.get(i4);
                    }
                    af2Var = null;
                } else {
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        af2Var = (af2) arrayList3.get(i4);
                    }
                    af2Var = null;
                }
                if (af2Var != null) {
                    if (ab7.C1(af2Var.a.peer) == ab7.C1(uf5Var.q2) && (ff5Var2 = uf5Var.X3) != null) {
                        fileLocation = ff5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = uf5Var.X3.a;
                    }
                    if (bg5Var.getParticipant() != null) {
                        bg5Var.getParticipant().equals(af2Var);
                    }
                    bg5Var.d = af2Var;
                }
                if (participant == null || participant.equals(af2Var) || !bg5Var.e || bg5Var.getRenderer() == null) {
                    return;
                }
                uf5Var.z0(bg5Var, false);
                uf5Var.z0(bg5Var, true);
                return;
            }
            return;
        }
        cg5 cg5Var = (cg5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= uf5Var.P2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= uf5Var.P2.l.size()) {
                if (uf5Var.h2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < uf5Var.P2.j.size()) {
                    l = (Long) uf5Var.P2.j.get(i5);
                    ye2 ye2Var = (ye2) uf5Var.P2.k.get(l);
                    z = ye2Var != null && ye2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) uf5Var.P2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = uf5Var.a;
                vva vvaVar = cg5Var.c;
                vva vvaVar2 = cg5Var.b;
                mf0 mf0Var = cg5Var.a;
                TLRPC.User X1 = lj7.s1(i8).X1(l);
                cg5Var.f = X1;
                ad0 ad0Var = cg5Var.e;
                if (X1 == null) {
                    ad0Var.f(21);
                } else {
                    ad0Var.q(X1);
                }
                vvaVar2.l(rlc.r(cg5Var.f), false);
                mf0Var.getImageReceiver().d = i8;
                mf0Var.g(cg5Var.f, ad0Var);
                vvaVar.l(hi6.M0(z3 ? 2131745097 : z2 ? 2131745098 : z ? 2131751783 : 2131748826, null), false);
                float f3 = 0.5f;
                mf0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                vvaVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                vvaVar.setAlpha(f3);
                ImageView imageView = cg5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) uf5Var.P2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new mf5(this, launchActivity);
            } else if (i == 2) {
                nf5 nf5Var = new nf5(launchActivity);
                nf5Var.n = cyb.ah;
                Paint paint = new Paint();
                nf5Var.h = paint;
                paint.setColor(cyb.v0(null, cyb.Pg, false));
                nf5Var.e = new ad0((yxb) null);
                mf0 mf0Var = new mf0(launchActivity);
                nf5Var.a = mf0Var;
                mf0Var.setRoundRadius(bm.M(24.0f));
                boolean z = hi6.a0;
                nf5Var.addView(mf0Var, h3f.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                vva vvaVar = new vva(launchActivity);
                nf5Var.b = vvaVar;
                ezb.W(vvaVar, cyb.Wg, null);
                vvaVar.setTypeface(bm.o());
                vvaVar.setTextSize(16);
                vvaVar.setGravity((hi6.a0 ? 5 : 3) | 48);
                boolean z2 = hi6.a0;
                nf5Var.addView(vvaVar, h3f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                vva vvaVar2 = new vva(launchActivity);
                nf5Var.c = vvaVar2;
                vvaVar2.setTextSize(15);
                vvaVar2.setGravity((hi6.a0 ? 5 : 3) | 48);
                vvaVar2.setTextColor(cyb.v0(null, nf5Var.n, false));
                vvaVar2.l(hi6.M0(2131748826, null), false);
                boolean z3 = hi6.a0;
                nf5Var.addView(vvaVar2, h3f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                nf5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, bm.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(cyb.v0(null, nf5Var.n, false), PorterDuff.Mode.MULTIPLY));
                nf5Var.addView(imageView, h3f.d(48, -1.0f, (hi6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                nf5Var.setWillNotDraw(false);
                nf5Var.setFocusable(true);
                view = nf5Var;
            } else if (i == 4) {
                view2 = new of5(this, launchActivity);
            } else if (i != 5) {
                uf5 uf5Var = this.N;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, bm.M(10.0f));
                    boolean W = bf2.W(uf5Var.O2);
                    k5 k5Var = uf5Var.j1;
                    if (W) {
                        textView.setText(hi6.a0(null, null, 2131743003, hi6.G(lj7.s1(k5Var.a).n4.V0.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(hi6.a0(null, null, 2131742779, hi6.G(lj7.s1(k5Var.a).n4.V0.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (uf5Var.e2 == null) {
                        uf5Var.e2 = new if5();
                    }
                    view2 = new wb(launchActivity, uf5Var.e2);
                }
            } else {
                view = new n82(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            lf5 lf5Var = new lf5(launchActivity);
            lf5Var.h = 67;
            lf5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            lf5Var.r = paint2;
            paint2.setColor(cyb.v0(null, cyb.Pg, false));
            lf5Var.e = (byte) 23;
            vva vvaVar3 = new vva(launchActivity);
            lf5Var.a = vvaVar3;
            ezb.W(vvaVar3, cyb.A6, null);
            vvaVar3.setTextSize(16);
            vvaVar3.setGravity(hi6.a0 ? 5 : 3);
            vvaVar3.setImportantForAccessibility(2);
            lf5Var.addView(vvaVar3);
            vva vvaVar4 = new vva(launchActivity);
            lf5Var.b = vvaVar4;
            ezb.W(vvaVar4, cyb.C6, null);
            vvaVar4.setTextSize(16);
            vvaVar4.setGravity(hi6.a0 ? 3 : 5);
            vvaVar4.setImportantForAccessibility(2);
            lf5Var.addView(vvaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            lf5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            ezb.s(imageView2, cyb.g6, null, PorterDuff.Mode.MULTIPLY);
            lf5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            lf5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            lf5Var.addView(imageView3);
            lf5Var.setFocusable(true);
            view = lf5Var;
        }
        return d37.h(view, view, -1, -2);
    }

    @Override // ig9
    public final void y(eh9 eh9Var) {
        oe5 oe5Var = this.N.D1;
        int i = eh9Var.f;
        View view = eh9Var.a;
        if (i == 1) {
            ji5 ji5Var = (ji5) view;
            int i2 = oe5Var.getTag() != null ? cyb.ah : cyb.Vg;
            ji5Var.f(i2, cyb.v0(null, i2, false));
            ji5Var.setDrawDivider(eh9Var.b() != this.G - 2);
            return;
        }
        if (i == 2) {
            cg5 cg5Var = (cg5) view;
            int i3 = oe5Var.getTag() != null ? cyb.ah : cyb.Vg;
            cg5Var.a(i3, cyb.v0(null, i3, false));
            cg5Var.setDrawDivider(eh9Var.b() != this.G - 2);
        }
    }
}
