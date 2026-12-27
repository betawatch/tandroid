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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class il5 extends on9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final /* synthetic */ nl5 Q;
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

    public il5(nl5 nl5Var, LaunchActivity launchActivity) {
        this.Q = nl5Var;
        this.c = launchActivity;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        nl5 nl5Var = this.Q;
        ArrayList arrayList = nl5Var.i2;
        vg2 vg2Var = nl5Var.S2;
        if (vg2Var == null || vg2Var.k() || nl5Var.k2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.J = 0;
        this.P = nl5Var.S2.d.h(hh7.F1(nl5Var.t2)) >= 0;
        if (nl5Var.c1()) {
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
        if (!arrayList.isEmpty() && nl5Var.C0() && nl5Var.S2.b.participants_count > wp7.w1(nl5Var.m1.a).r4.c1.f()) {
            int i4 = this.J;
            this.J = i4 + 1;
            this.N = i4;
        }
        int i5 = this.J;
        this.d = i5;
        int size2 = nl5Var.S2.g.size() + i5;
        this.J = size2;
        this.e = size2;
        if (nl5Var.S2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.J;
            this.f = i6;
            int size3 = nl5Var.S2.j.size() + i6;
            this.J = size3;
            this.h = size3;
        }
        if (nl5Var.S2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.J;
            this.n = i7;
            int size4 = nl5Var.S2.m.size() + i7;
            this.J = size4;
            this.r = size4;
        }
        if (nl5Var.S2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.J;
            this.s = i8;
            int size5 = nl5Var.S2.l.size() + i8;
            this.J = size5;
            this.w = size5;
        }
        if (nl5Var.c1()) {
            int i9 = this.J;
            this.y = i9;
            this.J = i9 + 2;
            this.H = i9 + 1;
        } else if (((!xg2.T(nl5Var.R2) || ((chat2 = nl5Var.R2) != null && chat2.megagroup)) && xg2.B(nl5Var.R2)) || (xg2.T(nl5Var.R2) && (chat = nl5Var.R2) != null && !chat.megagroup && xg2.t0(chat))) {
            int i10 = this.J;
            this.J = i10 + 1;
            this.x = i10;
        }
        int i11 = this.J;
        this.J = i11 + 1;
        this.I = i11;
    }

    @Override // un9
    public final int b() {
        return this.J;
    }

    @Override // un9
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

    @Override // un9
    public final void f() {
        E();
        super.f();
    }

    @Override // un9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // un9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // un9
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // un9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // un9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // un9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        yk5 yk5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        wg2 wg2Var;
        yk5 yk5Var2;
        nl5 nl5Var = this.Q;
        ArrayList arrayList = nl5Var.w2;
        ArrayList arrayList2 = nl5Var.y2;
        ArrayList arrayList3 = nl5Var.i2;
        ArrayList arrayList4 = nl5Var.x2;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            vn5 vn5Var = (vn5) view;
            if (i == this.y) {
                int u0 = fqd.u0(fqd.p6, nl5Var.K0);
                vn5Var.a(u0, u0);
                vn5Var.b(R.drawable.msg_contact_add, oo6.M0(2131742870, null), true);
                return;
            } else {
                if (i == this.H) {
                    int u02 = fqd.u0(fqd.p6, nl5Var.K0);
                    vn5Var.a(u02, u02);
                    vn5Var.b(R.drawable.msg_link2, oo6.M0(2131742865, null), false);
                    return;
                }
                int U0 = an.U0(nl5Var.G1.getTag() != null ? 1.0f : 0.0f, 1.0f, fqd.v0(null, fqd.Ug, false), fqd.v0(null, fqd.Xg, false));
                vn5Var.a(U0, U0);
                if (!xg2.T(nl5Var.R2) || (chat = nl5Var.R2) == null || chat.megagroup || !xg2.t0(chat)) {
                    vn5Var.b(R.drawable.msg_contact_add, oo6.M0(2131742818, null), false);
                    return;
                } else {
                    vn5Var.b(R.drawable.msg_link, oo6.M0(2131742781, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            bo5 bo5Var = (bo5) view;
            int i3 = i - this.d;
            if (nl5Var.k2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < nl5Var.S2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) nl5Var.S2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long F1 = hh7.F1(groupCallParticipant.peer);
                long F12 = hh7.F1(nl5Var.t2);
                if (F1 == F12 && (yk5Var = nl5Var.a4) != null) {
                    fileLocation = yk5Var.c;
                }
                float f = fileLocation != null ? nl5Var.a4.a : 1.0f;
                boolean z4 = bo5Var.getParticipant() != null && hh7.F1(bo5Var.getParticipant().peer) == F1;
                bo5Var.e(nl5Var.m1, groupCallParticipant, nl5Var.S2, F12, fileLocation, z4);
                xn5 xn5Var = bo5Var.y;
                xn5Var.setProgress(f);
                if (f < 1.0f) {
                    an.Y3(xn5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    an.Y3(xn5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                ul5 ul5Var = (ul5) view;
                wg2 participant = ul5Var.getParticipant();
                int i4 = i - this.K;
                ul5Var.a = nl5Var.l1.i(i);
                if (nl5Var.k2) {
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        wg2Var = (wg2) arrayList4.get(i4);
                    }
                    wg2Var = null;
                } else {
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        wg2Var = (wg2) arrayList3.get(i4);
                    }
                    wg2Var = null;
                }
                if (wg2Var != null) {
                    if (hh7.F1(wg2Var.a.peer) == hh7.F1(nl5Var.t2) && (yk5Var2 = nl5Var.a4) != null) {
                        fileLocation = yk5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = nl5Var.a4.a;
                    }
                    if (ul5Var.getParticipant() != null) {
                        ul5Var.getParticipant().equals(wg2Var);
                    }
                    ul5Var.d = wg2Var;
                }
                if (participant == null || participant.equals(wg2Var) || !ul5Var.e || ul5Var.getRenderer() == null) {
                    return;
                }
                nl5Var.A0(ul5Var, false);
                nl5Var.A0(ul5Var, true);
                return;
            }
            return;
        }
        vl5 vl5Var = (vl5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= nl5Var.S2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= nl5Var.S2.l.size()) {
                if (nl5Var.k2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < nl5Var.S2.j.size()) {
                    l = (Long) nl5Var.S2.j.get(i5);
                    ug2 ug2Var = (ug2) nl5Var.S2.k.get(l);
                    z = ug2Var != null && ug2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) nl5Var.S2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = nl5Var.a;
                j4b j4bVar = vl5Var.c;
                j4b j4bVar2 = vl5Var.b;
                vg0 vg0Var = vl5Var.a;
                TLRPC.User b2 = wp7.w1(i8).b2(l);
                vl5Var.f = b2;
                je0 je0Var = vl5Var.e;
                if (b2 == null) {
                    je0Var.f(21);
                } else {
                    je0Var.q(b2);
                }
                j4bVar2.l(nee.r(vl5Var.f), false);
                vg0Var.getImageReceiver().d = i8;
                vg0Var.g(vl5Var.f, je0Var);
                j4bVar.l(oo6.M0(z3 ? 2131745019 : z2 ? 2131745020 : z ? 2131751747 : 2131748747, null), false);
                float f3 = 0.5f;
                vg0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                j4bVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                j4bVar.setAlpha(f3);
                ImageView imageView = vl5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) nl5Var.S2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new fl5(this, launchActivity);
            } else if (i == 2) {
                gl5 gl5Var = new gl5(launchActivity);
                gl5Var.n = fqd.ah;
                Paint paint = new Paint();
                gl5Var.h = paint;
                paint.setColor(fqd.v0(null, fqd.Pg, false));
                gl5Var.e = new je0((bqd) null);
                vg0 vg0Var = new vg0(launchActivity);
                gl5Var.a = vg0Var;
                vg0Var.setRoundRadius(an.M(24.0f));
                boolean z = oo6.a0;
                gl5Var.addView(vg0Var, hyg.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                j4b j4bVar = new j4b(launchActivity);
                gl5Var.b = j4bVar;
                hrd.W(j4bVar, fqd.Wg, null);
                j4bVar.setTypeface(an.o());
                j4bVar.setTextSize(16);
                j4bVar.setGravity((oo6.a0 ? 5 : 3) | 48);
                boolean z2 = oo6.a0;
                gl5Var.addView(j4bVar, hyg.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                j4b j4bVar2 = new j4b(launchActivity);
                gl5Var.c = j4bVar2;
                j4bVar2.setTextSize(15);
                j4bVar2.setGravity((oo6.a0 ? 5 : 3) | 48);
                j4bVar2.setTextColor(fqd.v0(null, gl5Var.n, false));
                j4bVar2.l(oo6.M0(2131748747, null), false);
                boolean z3 = oo6.a0;
                gl5Var.addView(j4bVar2, hyg.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                gl5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, an.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(fqd.v0(null, gl5Var.n, false), PorterDuff.Mode.MULTIPLY));
                gl5Var.addView(imageView, hyg.d(48, -1.0f, (oo6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                gl5Var.setWillNotDraw(false);
                gl5Var.setFocusable(true);
                view = gl5Var;
            } else if (i == 4) {
                view2 = new hl5(this, launchActivity);
            } else if (i != 5) {
                nl5 nl5Var = this.Q;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, an.M(10.0f));
                    boolean W = xg2.W(nl5Var.R2);
                    k5 k5Var = nl5Var.m1;
                    if (W) {
                        textView.setText(oo6.a0(null, null, 2131742894, oo6.G(wp7.w1(k5Var.a).r4.c1.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(oo6.a0(null, null, 2131742670, oo6.G(wp7.w1(k5Var.a).r4.c1.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (nl5Var.h2 == null) {
                        nl5Var.h2 = new bl5();
                    }
                    view2 = new wb(launchActivity, nl5Var.h2);
                }
            } else {
                view = new fa2(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            el5 el5Var = new el5(launchActivity);
            el5Var.h = 67;
            el5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            el5Var.r = paint2;
            paint2.setColor(fqd.v0(null, fqd.Pg, false));
            el5Var.e = (byte) 23;
            j4b j4bVar3 = new j4b(launchActivity);
            el5Var.a = j4bVar3;
            hrd.W(j4bVar3, fqd.A6, null);
            j4bVar3.setTextSize(16);
            j4bVar3.setGravity(oo6.a0 ? 5 : 3);
            j4bVar3.setImportantForAccessibility(2);
            el5Var.addView(j4bVar3);
            j4b j4bVar4 = new j4b(launchActivity);
            el5Var.b = j4bVar4;
            hrd.W(j4bVar4, fqd.C6, null);
            j4bVar4.setTextSize(16);
            j4bVar4.setGravity(oo6.a0 ? 3 : 5);
            j4bVar4.setImportantForAccessibility(2);
            el5Var.addView(j4bVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            el5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            hrd.s(imageView2, fqd.g6, null, PorterDuff.Mode.MULTIPLY);
            el5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            el5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            el5Var.addView(imageView3);
            el5Var.setFocusable(true);
            view = el5Var;
        }
        return cz6.h(view, view, -1, -2);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        gk5 gk5Var = this.Q.G1;
        int i = qo9Var.f;
        View view = qo9Var.a;
        if (i == 1) {
            bo5 bo5Var = (bo5) view;
            int i2 = gk5Var.getTag() != null ? fqd.ah : fqd.Vg;
            bo5Var.f(i2, fqd.v0(null, i2, false));
            bo5Var.setDrawDivider(qo9Var.b() != this.J - 2);
            return;
        }
        if (i == 2) {
            vl5 vl5Var = (vl5) view;
            int i3 = gk5Var.getTag() != null ? fqd.ah : fqd.Vg;
            vl5Var.a(i3, fqd.v0(null, i3, false));
            vl5Var.setDrawDivider(qo9Var.b() != this.J - 2);
        }
    }
}
