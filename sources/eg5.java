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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class eg5 extends ai9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final /* synthetic */ jg5 N;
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

    public eg5(jg5 jg5Var, LaunchActivity launchActivity) {
        this.N = jg5Var;
        this.c = launchActivity;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        jg5 jg5Var = this.N;
        ArrayList arrayList = jg5Var.f2;
        ze2 ze2Var = jg5Var.P2;
        if (ze2Var == null || ze2Var.k() || jg5Var.h2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.G = 0;
        this.M = jg5Var.P2.d.h(fc7.F1(jg5Var.q2)) >= 0;
        if (jg5Var.c1()) {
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
        if (!arrayList.isEmpty() && jg5Var.C0() && jg5Var.P2.b.participants_count > pk7.u1(jg5Var.j1.a).n4.b1.f()) {
            int i4 = this.G;
            this.G = i4 + 1;
            this.K = i4;
        }
        int i5 = this.G;
        this.d = i5;
        int size2 = jg5Var.P2.g.size() + i5;
        this.G = size2;
        this.e = size2;
        if (jg5Var.P2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.G;
            this.f = i6;
            int size3 = jg5Var.P2.j.size() + i6;
            this.G = size3;
            this.h = size3;
        }
        if (jg5Var.P2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.G;
            this.n = i7;
            int size4 = jg5Var.P2.m.size() + i7;
            this.G = size4;
            this.r = size4;
        }
        if (jg5Var.P2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.G;
            this.s = i8;
            int size5 = jg5Var.P2.l.size() + i8;
            this.G = size5;
            this.w = size5;
        }
        if (jg5Var.c1()) {
            int i9 = this.G;
            this.y = i9;
            this.G = i9 + 2;
            this.E = i9 + 1;
        } else if (((!bf2.T(jg5Var.O2) || ((chat2 = jg5Var.O2) != null && chat2.megagroup)) && bf2.B(jg5Var.O2)) || (bf2.T(jg5Var.O2) && (chat = jg5Var.O2) != null && !chat.megagroup && bf2.t0(chat))) {
            int i10 = this.G;
            this.G = i10 + 1;
            this.x = i10;
        }
        int i11 = this.G;
        this.G = i11 + 1;
        this.F = i11;
    }

    @Override // gi9
    public final int b() {
        return this.G;
    }

    @Override // gi9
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

    @Override // gi9
    public final void f() {
        E();
        super.f();
    }

    @Override // gi9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // gi9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // gi9
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // gi9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // gi9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // gi9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        tf5 tf5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        af2 af2Var;
        tf5 tf5Var2;
        jg5 jg5Var = this.N;
        ArrayList arrayList = jg5Var.t2;
        ArrayList arrayList2 = jg5Var.v2;
        ArrayList arrayList3 = jg5Var.f2;
        ArrayList arrayList4 = jg5Var.u2;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            ri5 ri5Var = (ri5) view;
            if (i == this.y) {
                int u0 = p0c.u0(p0c.p6, jg5Var.H0);
                ri5Var.a(u0, u0);
                ri5Var.b(R.drawable.msg_contact_add, wi6.M0(2131742898, null), true);
                return;
            } else {
                if (i == this.E) {
                    int u02 = p0c.u0(p0c.p6, jg5Var.H0);
                    ri5Var.a(u02, u02);
                    ri5Var.b(R.drawable.msg_link2, wi6.M0(2131742893, null), false);
                    return;
                }
                int U0 = bm.U0(jg5Var.D1.getTag() != null ? 1.0f : 0.0f, 1.0f, p0c.v0(null, p0c.Ug, false), p0c.v0(null, p0c.Xg, false));
                ri5Var.a(U0, U0);
                if (!bf2.T(jg5Var.O2) || (chat = jg5Var.O2) == null || chat.megagroup || !bf2.t0(chat)) {
                    ri5Var.b(R.drawable.msg_contact_add, wi6.M0(2131742846, null), false);
                    return;
                } else {
                    ri5Var.b(R.drawable.msg_link, wi6.M0(2131742809, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            xi5 xi5Var = (xi5) view;
            int i3 = i - this.d;
            if (jg5Var.h2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < jg5Var.P2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) jg5Var.P2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long F1 = fc7.F1(groupCallParticipant.peer);
                long F12 = fc7.F1(jg5Var.q2);
                if (F1 == F12 && (tf5Var = jg5Var.X3) != null) {
                    fileLocation = tf5Var.c;
                }
                float f = fileLocation != null ? jg5Var.X3.a : 1.0f;
                boolean z4 = xi5Var.getParticipant() != null && fc7.F1(xi5Var.getParticipant().peer) == F1;
                xi5Var.e(jg5Var.j1, groupCallParticipant, jg5Var.P2, F12, fileLocation, z4);
                ti5 ti5Var = xi5Var.y;
                ti5Var.setProgress(f);
                if (f < 1.0f) {
                    bm.X3(ti5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    bm.X3(ti5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                qg5 qg5Var = (qg5) view;
                af2 participant = qg5Var.getParticipant();
                int i4 = i - this.H;
                qg5Var.a = jg5Var.i1.i(i);
                if (jg5Var.h2) {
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
                    if (fc7.F1(af2Var.a.peer) == fc7.F1(jg5Var.q2) && (tf5Var2 = jg5Var.X3) != null) {
                        fileLocation = tf5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = jg5Var.X3.a;
                    }
                    if (qg5Var.getParticipant() != null) {
                        qg5Var.getParticipant().equals(af2Var);
                    }
                    qg5Var.d = af2Var;
                }
                if (participant == null || participant.equals(af2Var) || !qg5Var.e || qg5Var.getRenderer() == null) {
                    return;
                }
                jg5Var.A0(qg5Var, false);
                jg5Var.A0(qg5Var, true);
                return;
            }
            return;
        }
        rg5 rg5Var = (rg5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= jg5Var.P2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= jg5Var.P2.l.size()) {
                if (jg5Var.h2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < jg5Var.P2.j.size()) {
                    l = (Long) jg5Var.P2.j.get(i5);
                    ye2 ye2Var = (ye2) jg5Var.P2.k.get(l);
                    z = ye2Var != null && ye2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) jg5Var.P2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = jg5Var.a;
                xxa xxaVar = rg5Var.c;
                xxa xxaVar2 = rg5Var.b;
                mf0 mf0Var = rg5Var.a;
                TLRPC.User Z1 = pk7.u1(i8).Z1(l);
                rg5Var.f = Z1;
                ad0 ad0Var = rg5Var.e;
                if (Z1 == null) {
                    ad0Var.f(21);
                } else {
                    ad0Var.q(Z1);
                }
                xxaVar2.l(moc.r(rg5Var.f), false);
                mf0Var.getImageReceiver().d = i8;
                mf0Var.g(rg5Var.f, ad0Var);
                xxaVar.l(wi6.M0(z3 ? 2131745047 : z2 ? 2131745048 : z ? 2131751780 : 2131748777, null), false);
                float f3 = 0.5f;
                mf0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                xxaVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                xxaVar.setAlpha(f3);
                ImageView imageView = rg5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) jg5Var.P2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new bg5(this, launchActivity);
            } else if (i == 2) {
                cg5 cg5Var = new cg5(launchActivity);
                cg5Var.n = p0c.ah;
                Paint paint = new Paint();
                cg5Var.h = paint;
                paint.setColor(p0c.v0(null, p0c.Pg, false));
                cg5Var.e = new ad0((k0c) null);
                mf0 mf0Var = new mf0(launchActivity);
                cg5Var.a = mf0Var;
                mf0Var.setRoundRadius(bm.M(24.0f));
                boolean z = wi6.a0;
                cg5Var.addView(mf0Var, n6f.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                xxa xxaVar = new xxa(launchActivity);
                cg5Var.b = xxaVar;
                r1c.W(xxaVar, p0c.Wg, null);
                xxaVar.setTypeface(bm.o());
                xxaVar.setTextSize(16);
                xxaVar.setGravity((wi6.a0 ? 5 : 3) | 48);
                boolean z2 = wi6.a0;
                cg5Var.addView(xxaVar, n6f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                xxa xxaVar2 = new xxa(launchActivity);
                cg5Var.c = xxaVar2;
                xxaVar2.setTextSize(15);
                xxaVar2.setGravity((wi6.a0 ? 5 : 3) | 48);
                xxaVar2.setTextColor(p0c.v0(null, cg5Var.n, false));
                xxaVar2.l(wi6.M0(2131748777, null), false);
                boolean z3 = wi6.a0;
                cg5Var.addView(xxaVar2, n6f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                cg5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, bm.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(p0c.v0(null, cg5Var.n, false), PorterDuff.Mode.MULTIPLY));
                cg5Var.addView(imageView, n6f.d(48, -1.0f, (wi6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                cg5Var.setWillNotDraw(false);
                cg5Var.setFocusable(true);
                view = cg5Var;
            } else if (i == 4) {
                view2 = new dg5(this, launchActivity);
            } else if (i != 5) {
                jg5 jg5Var = this.N;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, bm.M(10.0f));
                    boolean W = bf2.W(jg5Var.O2);
                    k5 k5Var = jg5Var.j1;
                    if (W) {
                        textView.setText(wi6.a0(null, null, 2131742922, wi6.G(pk7.u1(k5Var.a).n4.b1.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(wi6.a0(null, null, 2131742698, wi6.G(pk7.u1(k5Var.a).n4.b1.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (jg5Var.e2 == null) {
                        jg5Var.e2 = new xf5();
                    }
                    view2 = new wb(launchActivity, jg5Var.e2);
                }
            } else {
                view = new i82(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            ag5 ag5Var = new ag5(launchActivity);
            ag5Var.h = 67;
            ag5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            ag5Var.r = paint2;
            paint2.setColor(p0c.v0(null, p0c.Pg, false));
            ag5Var.e = (byte) 23;
            xxa xxaVar3 = new xxa(launchActivity);
            ag5Var.a = xxaVar3;
            r1c.W(xxaVar3, p0c.A6, null);
            xxaVar3.setTextSize(16);
            xxaVar3.setGravity(wi6.a0 ? 5 : 3);
            xxaVar3.setImportantForAccessibility(2);
            ag5Var.addView(xxaVar3);
            xxa xxaVar4 = new xxa(launchActivity);
            ag5Var.b = xxaVar4;
            r1c.W(xxaVar4, p0c.C6, null);
            xxaVar4.setTextSize(16);
            xxaVar4.setGravity(wi6.a0 ? 3 : 5);
            xxaVar4.setImportantForAccessibility(2);
            ag5Var.addView(xxaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            ag5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            r1c.s(imageView2, p0c.g6, null, PorterDuff.Mode.MULTIPLY);
            ag5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            ag5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            ag5Var.addView(imageView3);
            ag5Var.setFocusable(true);
            view = ag5Var;
        }
        return j47.h(view, view, -1, -2);
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        bf5 bf5Var = this.N.D1;
        int i = cj9Var.f;
        View view = cj9Var.a;
        if (i == 1) {
            xi5 xi5Var = (xi5) view;
            int i2 = bf5Var.getTag() != null ? p0c.ah : p0c.Vg;
            xi5Var.f(i2, p0c.v0(null, i2, false));
            xi5Var.setDrawDivider(cj9Var.b() != this.G - 2);
            return;
        }
        if (i == 2) {
            rg5 rg5Var = (rg5) view;
            int i3 = bf5Var.getTag() != null ? p0c.ah : p0c.Vg;
            rg5Var.a(i3, p0c.v0(null, i3, false));
            rg5Var.setDrawDivider(cj9Var.b() != this.G - 2);
        }
    }
}
