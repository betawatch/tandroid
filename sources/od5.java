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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class od5 extends be9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final /* synthetic */ td5 N;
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

    public od5(td5 td5Var, LaunchActivity launchActivity) {
        this.N = td5Var;
        this.c = launchActivity;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        td5 td5Var = this.N;
        ArrayList arrayList = td5Var.f2;
        qe2 qe2Var = td5Var.P2;
        if (qe2Var == null || qe2Var.k() || td5Var.h2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.G = 0;
        this.M = td5Var.P2.d.h(k97.C1(td5Var.q2)) >= 0;
        if (td5Var.b1()) {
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
        if (!arrayList.isEmpty() && td5Var.B0() && td5Var.P2.b.participants_count > qh7.s1(td5Var.j1.a).n4.X0.f()) {
            int i4 = this.G;
            this.G = i4 + 1;
            this.K = i4;
        }
        int i5 = this.G;
        this.d = i5;
        int size2 = td5Var.P2.g.size() + i5;
        this.G = size2;
        this.e = size2;
        if (td5Var.P2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.G;
            this.f = i6;
            int size3 = td5Var.P2.j.size() + i6;
            this.G = size3;
            this.h = size3;
        }
        if (td5Var.P2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.G;
            this.n = i7;
            int size4 = td5Var.P2.m.size() + i7;
            this.G = size4;
            this.r = size4;
        }
        if (td5Var.P2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.G;
            this.s = i8;
            int size5 = td5Var.P2.l.size() + i8;
            this.G = size5;
            this.w = size5;
        }
        if (td5Var.b1()) {
            int i9 = this.G;
            this.y = i9;
            this.G = i9 + 2;
            this.E = i9 + 1;
        } else if (((!se2.T(td5Var.O2) || ((chat2 = td5Var.O2) != null && chat2.megagroup)) && se2.B(td5Var.O2)) || (se2.T(td5Var.O2) && (chat = td5Var.O2) != null && !chat.megagroup && se2.t0(chat))) {
            int i10 = this.G;
            this.G = i10 + 1;
            this.x = i10;
        }
        int i11 = this.G;
        this.G = i11 + 1;
        this.F = i11;
    }

    @Override // ie9
    public final int b() {
        return this.G;
    }

    @Override // ie9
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

    @Override // ie9
    public final void f() {
        E();
        super.f();
    }

    @Override // ie9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // ie9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // ie9
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // ie9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // ie9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // ie9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ed5 ed5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        re2 re2Var;
        ed5 ed5Var2;
        td5 td5Var = this.N;
        ArrayList arrayList = td5Var.t2;
        ArrayList arrayList2 = td5Var.v2;
        ArrayList arrayList3 = td5Var.f2;
        ArrayList arrayList4 = td5Var.u2;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            cg5 cg5Var = (cg5) view;
            if (i == this.y) {
                int w0 = svb.w0(svb.v6, td5Var.H0);
                cg5Var.a(w0, w0);
                cg5Var.b(R.drawable.msg_contact_add, fg6.M0(2131743019, null), true);
                return;
            } else {
                if (i == this.E) {
                    int w02 = svb.w0(svb.v6, td5Var.H0);
                    cg5Var.a(w02, w02);
                    cg5Var.b(R.drawable.msg_link2, fg6.M0(2131743014, null), false);
                    return;
                }
                int S0 = ul.S0(td5Var.D1.getTag() != null ? 1.0f : 0.0f, 1.0f, svb.x0(null, svb.ah, false), svb.x0(null, svb.dh, false));
                cg5Var.a(S0, S0);
                if (!se2.T(td5Var.O2) || (chat = td5Var.O2) == null || chat.megagroup || !se2.t0(chat)) {
                    cg5Var.b(R.drawable.msg_contact_add, fg6.M0(2131742967, null), false);
                    return;
                } else {
                    cg5Var.b(R.drawable.msg_link, fg6.M0(2131742930, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            ig5 ig5Var = (ig5) view;
            int i3 = i - this.d;
            if (td5Var.h2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < td5Var.P2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) td5Var.P2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long C1 = k97.C1(groupCallParticipant.peer);
                long C12 = k97.C1(td5Var.q2);
                if (C1 == C12 && (ed5Var = td5Var.X3) != null) {
                    fileLocation = ed5Var.c;
                }
                float f = fileLocation != null ? td5Var.X3.a : 1.0f;
                boolean z4 = ig5Var.getParticipant() != null && k97.C1(ig5Var.getParticipant().peer) == C1;
                ig5Var.e(td5Var.j1, groupCallParticipant, td5Var.P2, C12, fileLocation, z4);
                eg5 eg5Var = ig5Var.y;
                eg5Var.setProgress(f);
                if (f < 1.0f) {
                    ul.V3(eg5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    ul.V3(eg5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                ae5 ae5Var = (ae5) view;
                re2 participant = ae5Var.getParticipant();
                int i4 = i - this.H;
                ae5Var.a = td5Var.i1.i(i);
                if (td5Var.h2) {
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        re2Var = (re2) arrayList4.get(i4);
                    }
                    re2Var = null;
                } else {
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        re2Var = (re2) arrayList3.get(i4);
                    }
                    re2Var = null;
                }
                if (re2Var != null) {
                    if (k97.C1(re2Var.a.peer) == k97.C1(td5Var.q2) && (ed5Var2 = td5Var.X3) != null) {
                        fileLocation = ed5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = td5Var.X3.a;
                    }
                    if (ae5Var.getParticipant() != null) {
                        ae5Var.getParticipant().equals(re2Var);
                    }
                    ae5Var.d = re2Var;
                }
                if (participant == null || participant.equals(re2Var) || !ae5Var.e || ae5Var.getRenderer() == null) {
                    return;
                }
                td5Var.z0(ae5Var, false);
                td5Var.z0(ae5Var, true);
                return;
            }
            return;
        }
        be5 be5Var = (be5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= td5Var.P2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= td5Var.P2.l.size()) {
                if (td5Var.h2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < td5Var.P2.j.size()) {
                    l = (Long) td5Var.P2.j.get(i5);
                    pe2 pe2Var = (pe2) td5Var.P2.k.get(l);
                    z = pe2Var != null && pe2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) td5Var.P2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = td5Var.a;
                tta ttaVar = be5Var.c;
                tta ttaVar2 = be5Var.b;
                gf0 gf0Var = be5Var.a;
                TLRPC.User X1 = qh7.s1(i8).X1(l);
                be5Var.f = X1;
                uc0 uc0Var = be5Var.e;
                if (X1 == null) {
                    uc0Var.f(21);
                } else {
                    uc0Var.q(X1);
                }
                ttaVar2.l(ijc.r(be5Var.f), false);
                gf0Var.getImageReceiver().d = i8;
                gf0Var.g(be5Var.f, uc0Var);
                ttaVar.l(fg6.M0(z3 ? 2131745136 : z2 ? 2131745137 : z ? 2131751782 : 2131748852, null), false);
                float f3 = 0.5f;
                gf0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                ttaVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                ttaVar.setAlpha(f3);
                ImageView imageView = be5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) td5Var.P2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new ld5(this, launchActivity);
            } else if (i == 2) {
                md5 md5Var = new md5(launchActivity);
                md5Var.n = svb.gh;
                Paint paint = new Paint();
                md5Var.h = paint;
                paint.setColor(svb.x0(null, svb.Vg, false));
                md5Var.e = new uc0((nvb) null);
                gf0 gf0Var = new gf0(launchActivity);
                md5Var.a = gf0Var;
                gf0Var.setRoundRadius(ul.M(24.0f));
                boolean z = fg6.a0;
                md5Var.addView(gf0Var, n0f.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                tta ttaVar = new tta(launchActivity);
                md5Var.b = ttaVar;
                qwb.W(ttaVar, svb.ch, null);
                ttaVar.setTypeface(ul.o());
                ttaVar.setTextSize(16);
                ttaVar.setGravity((fg6.a0 ? 5 : 3) | 48);
                boolean z2 = fg6.a0;
                md5Var.addView(ttaVar, n0f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                tta ttaVar2 = new tta(launchActivity);
                md5Var.c = ttaVar2;
                ttaVar2.setTextSize(15);
                ttaVar2.setGravity((fg6.a0 ? 5 : 3) | 48);
                ttaVar2.setTextColor(svb.x0(null, md5Var.n, false));
                ttaVar2.l(fg6.M0(2131748852, null), false);
                boolean z3 = fg6.a0;
                md5Var.addView(ttaVar2, n0f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                md5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, ul.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(svb.x0(null, md5Var.n, false), PorterDuff.Mode.MULTIPLY));
                md5Var.addView(imageView, n0f.d(48, -1.0f, (fg6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                md5Var.setWillNotDraw(false);
                md5Var.setFocusable(true);
                view = md5Var;
            } else if (i == 4) {
                view2 = new nd5(this, launchActivity);
            } else if (i != 5) {
                td5 td5Var = this.N;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, ul.M(10.0f));
                    boolean W = se2.W(td5Var.O2);
                    k5 k5Var = td5Var.j1;
                    if (W) {
                        textView.setText(fg6.a0(null, null, 2131743043, fg6.G(qh7.s1(k5Var.a).n4.X0.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(fg6.a0(null, null, 2131742819, fg6.G(qh7.s1(k5Var.a).n4.X0.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (td5Var.e2 == null) {
                        td5Var.e2 = new hd5();
                    }
                    view2 = new vb(launchActivity, td5Var.e2);
                }
            } else {
                view = new m82(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            kd5 kd5Var = new kd5(launchActivity);
            kd5Var.h = 67;
            kd5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            kd5Var.r = paint2;
            paint2.setColor(svb.x0(null, svb.Vg, false));
            kd5Var.e = (byte) 23;
            tta ttaVar3 = new tta(launchActivity);
            kd5Var.a = ttaVar3;
            qwb.W(ttaVar3, svb.G6, null);
            ttaVar3.setTextSize(16);
            ttaVar3.setGravity(fg6.a0 ? 5 : 3);
            ttaVar3.setImportantForAccessibility(2);
            kd5Var.addView(ttaVar3);
            tta ttaVar4 = new tta(launchActivity);
            kd5Var.b = ttaVar4;
            qwb.W(ttaVar4, svb.I6, null);
            ttaVar4.setTextSize(16);
            ttaVar4.setGravity(fg6.a0 ? 3 : 5);
            ttaVar4.setImportantForAccessibility(2);
            kd5Var.addView(ttaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            kd5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            qwb.s(imageView2, svb.m6, null, PorterDuff.Mode.MULTIPLY);
            kd5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            kd5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            kd5Var.addView(imageView3);
            kd5Var.setFocusable(true);
            view = kd5Var;
        }
        return ez6.h(view, view, -1, -2);
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        mc5 mc5Var = this.N.D1;
        int i = ef9Var.f;
        View view = ef9Var.a;
        if (i == 1) {
            ig5 ig5Var = (ig5) view;
            int i2 = mc5Var.getTag() != null ? svb.gh : svb.bh;
            ig5Var.f(i2, svb.x0(null, i2, false));
            ig5Var.setDrawDivider(ef9Var.b() != this.G - 2);
            return;
        }
        if (i == 2) {
            be5 be5Var = (be5) view;
            int i3 = mc5Var.getTag() != null ? svb.gh : svb.bh;
            be5Var.a(i3, svb.x0(null, i3, false));
            be5Var.setDrawDivider(ef9Var.b() != this.G - 2);
        }
    }
}
