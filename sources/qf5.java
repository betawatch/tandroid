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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qf5 extends dg9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final /* synthetic */ vf5 N;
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

    public qf5(vf5 vf5Var, LaunchActivity launchActivity) {
        this.N = vf5Var;
        this.c = launchActivity;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        vf5 vf5Var = this.N;
        ArrayList arrayList = vf5Var.f2;
        ze2 ze2Var = vf5Var.P2;
        if (ze2Var == null || ze2Var.k() || vf5Var.h2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.G = 0;
        this.M = vf5Var.P2.d.h(bb7.C1(vf5Var.q2)) >= 0;
        if (vf5Var.b1()) {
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
        if (!arrayList.isEmpty() && vf5Var.B0() && vf5Var.P2.b.participants_count > mj7.s1(vf5Var.j1.a).n4.V0.f()) {
            int i4 = this.G;
            this.G = i4 + 1;
            this.K = i4;
        }
        int i5 = this.G;
        this.d = i5;
        int size2 = vf5Var.P2.g.size() + i5;
        this.G = size2;
        this.e = size2;
        if (vf5Var.P2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.G;
            this.f = i6;
            int size3 = vf5Var.P2.j.size() + i6;
            this.G = size3;
            this.h = size3;
        }
        if (vf5Var.P2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.G;
            this.n = i7;
            int size4 = vf5Var.P2.m.size() + i7;
            this.G = size4;
            this.r = size4;
        }
        if (vf5Var.P2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.G;
            this.s = i8;
            int size5 = vf5Var.P2.l.size() + i8;
            this.G = size5;
            this.w = size5;
        }
        if (vf5Var.b1()) {
            int i9 = this.G;
            this.y = i9;
            this.G = i9 + 2;
            this.E = i9 + 1;
        } else if (((!bf2.T(vf5Var.O2) || ((chat2 = vf5Var.O2) != null && chat2.megagroup)) && bf2.B(vf5Var.O2)) || (bf2.T(vf5Var.O2) && (chat = vf5Var.O2) != null && !chat.megagroup && bf2.t0(chat))) {
            int i10 = this.G;
            this.G = i10 + 1;
            this.x = i10;
        }
        int i11 = this.G;
        this.G = i11 + 1;
        this.F = i11;
    }

    @Override // jg9
    public final int b() {
        return this.G;
    }

    @Override // jg9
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

    @Override // jg9
    public final void f() {
        E();
        super.f();
    }

    @Override // jg9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // jg9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // jg9
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // jg9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // jg9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // jg9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // jg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(fh9 fh9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        gf5 gf5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        af2 af2Var;
        gf5 gf5Var2;
        vf5 vf5Var = this.N;
        ArrayList arrayList = vf5Var.t2;
        ArrayList arrayList2 = vf5Var.v2;
        ArrayList arrayList3 = vf5Var.f2;
        ArrayList arrayList4 = vf5Var.u2;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            ei5 ei5Var = (ei5) view;
            if (i == this.y) {
                int u0 = eyb.u0(eyb.p6, vf5Var.H0);
                ei5Var.a(u0, u0);
                ei5Var.b(R.drawable.msg_contact_add, ii6.M0(2131742979, null), true);
                return;
            } else {
                if (i == this.E) {
                    int u02 = eyb.u0(eyb.p6, vf5Var.H0);
                    ei5Var.a(u02, u02);
                    ei5Var.b(R.drawable.msg_link2, ii6.M0(2131742974, null), false);
                    return;
                }
                int T0 = bm.T0(vf5Var.D1.getTag() != null ? 1.0f : 0.0f, 1.0f, eyb.v0(null, eyb.Ug, false), eyb.v0(null, eyb.Xg, false));
                ei5Var.a(T0, T0);
                if (!bf2.T(vf5Var.O2) || (chat = vf5Var.O2) == null || chat.megagroup || !bf2.t0(chat)) {
                    ei5Var.b(R.drawable.msg_contact_add, ii6.M0(2131742927, null), false);
                    return;
                } else {
                    ei5Var.b(R.drawable.msg_link, ii6.M0(2131742890, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            ki5 ki5Var = (ki5) view;
            int i3 = i - this.d;
            if (vf5Var.h2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < vf5Var.P2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) vf5Var.P2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long C1 = bb7.C1(groupCallParticipant.peer);
                long C12 = bb7.C1(vf5Var.q2);
                if (C1 == C12 && (gf5Var = vf5Var.X3) != null) {
                    fileLocation = gf5Var.c;
                }
                float f = fileLocation != null ? vf5Var.X3.a : 1.0f;
                boolean z4 = ki5Var.getParticipant() != null && bb7.C1(ki5Var.getParticipant().peer) == C1;
                ki5Var.e(vf5Var.j1, groupCallParticipant, vf5Var.P2, C12, fileLocation, z4);
                gi5 gi5Var = ki5Var.y;
                gi5Var.setProgress(f);
                if (f < 1.0f) {
                    bm.W3(gi5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    bm.W3(gi5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                cg5 cg5Var = (cg5) view;
                af2 participant = cg5Var.getParticipant();
                int i4 = i - this.H;
                cg5Var.a = vf5Var.i1.i(i);
                if (vf5Var.h2) {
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
                    if (bb7.C1(af2Var.a.peer) == bb7.C1(vf5Var.q2) && (gf5Var2 = vf5Var.X3) != null) {
                        fileLocation = gf5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = vf5Var.X3.a;
                    }
                    if (cg5Var.getParticipant() != null) {
                        cg5Var.getParticipant().equals(af2Var);
                    }
                    cg5Var.d = af2Var;
                }
                if (participant == null || participant.equals(af2Var) || !cg5Var.e || cg5Var.getRenderer() == null) {
                    return;
                }
                vf5Var.z0(cg5Var, false);
                vf5Var.z0(cg5Var, true);
                return;
            }
            return;
        }
        dg5 dg5Var = (dg5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= vf5Var.P2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= vf5Var.P2.l.size()) {
                if (vf5Var.h2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < vf5Var.P2.j.size()) {
                    l = (Long) vf5Var.P2.j.get(i5);
                    ye2 ye2Var = (ye2) vf5Var.P2.k.get(l);
                    z = ye2Var != null && ye2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) vf5Var.P2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = vf5Var.a;
                wva wvaVar = dg5Var.c;
                wva wvaVar2 = dg5Var.b;
                mf0 mf0Var = dg5Var.a;
                TLRPC.User X1 = mj7.s1(i8).X1(l);
                dg5Var.f = X1;
                ad0 ad0Var = dg5Var.e;
                if (X1 == null) {
                    ad0Var.f(21);
                } else {
                    ad0Var.q(X1);
                }
                wvaVar2.l(tlc.r(dg5Var.f), false);
                mf0Var.getImageReceiver().d = i8;
                mf0Var.g(dg5Var.f, ad0Var);
                wvaVar.l(ii6.M0(z3 ? 2131745097 : z2 ? 2131745098 : z ? 2131751783 : 2131748826, null), false);
                float f3 = 0.5f;
                mf0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                wvaVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                wvaVar.setAlpha(f3);
                ImageView imageView = dg5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) vf5Var.P2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new nf5(this, launchActivity);
            } else if (i == 2) {
                of5 of5Var = new of5(launchActivity);
                of5Var.n = eyb.ah;
                Paint paint = new Paint();
                of5Var.h = paint;
                paint.setColor(eyb.v0(null, eyb.Pg, false));
                of5Var.e = new ad0((ayb) null);
                mf0 mf0Var = new mf0(launchActivity);
                of5Var.a = mf0Var;
                mf0Var.setRoundRadius(bm.M(24.0f));
                boolean z = ii6.a0;
                of5Var.addView(mf0Var, j3f.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                wva wvaVar = new wva(launchActivity);
                of5Var.b = wvaVar;
                gzb.W(wvaVar, eyb.Wg, null);
                wvaVar.setTypeface(bm.o());
                wvaVar.setTextSize(16);
                wvaVar.setGravity((ii6.a0 ? 5 : 3) | 48);
                boolean z2 = ii6.a0;
                of5Var.addView(wvaVar, j3f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                wva wvaVar2 = new wva(launchActivity);
                of5Var.c = wvaVar2;
                wvaVar2.setTextSize(15);
                wvaVar2.setGravity((ii6.a0 ? 5 : 3) | 48);
                wvaVar2.setTextColor(eyb.v0(null, of5Var.n, false));
                wvaVar2.l(ii6.M0(2131748826, null), false);
                boolean z3 = ii6.a0;
                of5Var.addView(wvaVar2, j3f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                of5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, bm.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(eyb.v0(null, of5Var.n, false), PorterDuff.Mode.MULTIPLY));
                of5Var.addView(imageView, j3f.d(48, -1.0f, (ii6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                of5Var.setWillNotDraw(false);
                of5Var.setFocusable(true);
                view = of5Var;
            } else if (i == 4) {
                view2 = new pf5(this, launchActivity);
            } else if (i != 5) {
                vf5 vf5Var = this.N;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, bm.M(10.0f));
                    boolean W = bf2.W(vf5Var.O2);
                    k5 k5Var = vf5Var.j1;
                    if (W) {
                        textView.setText(ii6.a0(null, null, 2131743003, ii6.G(mj7.s1(k5Var.a).n4.V0.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(ii6.a0(null, null, 2131742779, ii6.G(mj7.s1(k5Var.a).n4.V0.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (vf5Var.e2 == null) {
                        vf5Var.e2 = new jf5();
                    }
                    view2 = new wb(launchActivity, vf5Var.e2);
                }
            } else {
                view = new n82(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            mf5 mf5Var = new mf5(launchActivity);
            mf5Var.h = 67;
            mf5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            mf5Var.r = paint2;
            paint2.setColor(eyb.v0(null, eyb.Pg, false));
            mf5Var.e = (byte) 23;
            wva wvaVar3 = new wva(launchActivity);
            mf5Var.a = wvaVar3;
            gzb.W(wvaVar3, eyb.A6, null);
            wvaVar3.setTextSize(16);
            wvaVar3.setGravity(ii6.a0 ? 5 : 3);
            wvaVar3.setImportantForAccessibility(2);
            mf5Var.addView(wvaVar3);
            wva wvaVar4 = new wva(launchActivity);
            mf5Var.b = wvaVar4;
            gzb.W(wvaVar4, eyb.C6, null);
            wvaVar4.setTextSize(16);
            wvaVar4.setGravity(ii6.a0 ? 3 : 5);
            wvaVar4.setImportantForAccessibility(2);
            mf5Var.addView(wvaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            mf5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            gzb.s(imageView2, eyb.g6, null, PorterDuff.Mode.MULTIPLY);
            mf5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            mf5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            mf5Var.addView(imageView3);
            mf5Var.setFocusable(true);
            view = mf5Var;
        }
        return e37.h(view, view, -1, -2);
    }

    @Override // jg9
    public final void y(fh9 fh9Var) {
        pe5 pe5Var = this.N.D1;
        int i = fh9Var.f;
        View view = fh9Var.a;
        if (i == 1) {
            ki5 ki5Var = (ki5) view;
            int i2 = pe5Var.getTag() != null ? eyb.ah : eyb.Vg;
            ki5Var.f(i2, eyb.v0(null, i2, false));
            ki5Var.setDrawDivider(fh9Var.b() != this.G - 2);
            return;
        }
        if (i == 2) {
            dg5 dg5Var = (dg5) view;
            int i3 = pe5Var.getTag() != null ? eyb.ah : eyb.Vg;
            dg5Var.a(i3, eyb.v0(null, i3, false));
            dg5Var.setDrawDivider(fh9Var.b() != this.G - 2);
        }
    }
}
