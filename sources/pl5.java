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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pl5 extends tn9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final /* synthetic */ ul5 Q;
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

    public pl5(ul5 ul5Var, LaunchActivity launchActivity) {
        this.Q = ul5Var;
        this.c = launchActivity;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        ul5 ul5Var = this.Q;
        ArrayList arrayList = ul5Var.i2;
        dh2 dh2Var = ul5Var.S2;
        if (dh2Var == null || dh2Var.k() || ul5Var.k2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.J = 0;
        this.P = ul5Var.S2.d.h(qh7.F1(ul5Var.t2)) >= 0;
        if (ul5Var.c1()) {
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
        if (!arrayList.isEmpty() && ul5Var.C0() && ul5Var.S2.b.participants_count > cq7.w1(ul5Var.m1.a).r4.b1.f()) {
            int i4 = this.J;
            this.J = i4 + 1;
            this.N = i4;
        }
        int i5 = this.J;
        this.d = i5;
        int size2 = ul5Var.S2.g.size() + i5;
        this.J = size2;
        this.e = size2;
        if (ul5Var.S2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.J;
            this.f = i6;
            int size3 = ul5Var.S2.j.size() + i6;
            this.J = size3;
            this.h = size3;
        }
        if (ul5Var.S2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.J;
            this.n = i7;
            int size4 = ul5Var.S2.m.size() + i7;
            this.J = size4;
            this.r = size4;
        }
        if (ul5Var.S2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.J;
            this.s = i8;
            int size5 = ul5Var.S2.l.size() + i8;
            this.J = size5;
            this.w = size5;
        }
        if (ul5Var.c1()) {
            int i9 = this.J;
            this.y = i9;
            this.J = i9 + 2;
            this.H = i9 + 1;
        } else if (((!fh2.T(ul5Var.R2) || ((chat2 = ul5Var.R2) != null && chat2.megagroup)) && fh2.B(ul5Var.R2)) || (fh2.T(ul5Var.R2) && (chat = ul5Var.R2) != null && !chat.megagroup && fh2.t0(chat))) {
            int i10 = this.J;
            this.J = i10 + 1;
            this.x = i10;
        }
        int i11 = this.J;
        this.J = i11 + 1;
        this.I = i11;
    }

    @Override // zn9
    public final int b() {
        return this.J;
    }

    @Override // zn9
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

    @Override // zn9
    public final void f() {
        E();
        super.f();
    }

    @Override // zn9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // zn9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // zn9
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // zn9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // zn9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // zn9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        fl5 fl5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        eh2 eh2Var;
        fl5 fl5Var2;
        ul5 ul5Var = this.Q;
        ArrayList arrayList = ul5Var.w2;
        ArrayList arrayList2 = ul5Var.y2;
        ArrayList arrayList3 = ul5Var.i2;
        ArrayList arrayList4 = ul5Var.x2;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            co5 co5Var = (co5) view;
            if (i == this.y) {
                int u0 = d7c.u0(d7c.p6, ul5Var.K0);
                co5Var.a(u0, u0);
                co5Var.b(R.drawable.msg_contact_add, uo6.M0(2131742870, null), true);
                return;
            } else {
                if (i == this.H) {
                    int u02 = d7c.u0(d7c.p6, ul5Var.K0);
                    co5Var.a(u02, u02);
                    co5Var.b(R.drawable.msg_link2, uo6.M0(2131742865, null), false);
                    return;
                }
                int U0 = cn.U0(ul5Var.G1.getTag() != null ? 1.0f : 0.0f, 1.0f, d7c.v0(null, d7c.Ug, false), d7c.v0(null, d7c.Xg, false));
                co5Var.a(U0, U0);
                if (!fh2.T(ul5Var.R2) || (chat = ul5Var.R2) == null || chat.megagroup || !fh2.t0(chat)) {
                    co5Var.b(R.drawable.msg_contact_add, uo6.M0(2131742818, null), false);
                    return;
                } else {
                    co5Var.b(R.drawable.msg_link, uo6.M0(2131742781, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            io5 io5Var = (io5) view;
            int i3 = i - this.d;
            if (ul5Var.k2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < ul5Var.S2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) ul5Var.S2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long F1 = qh7.F1(groupCallParticipant.peer);
                long F12 = qh7.F1(ul5Var.t2);
                if (F1 == F12 && (fl5Var = ul5Var.a4) != null) {
                    fileLocation = fl5Var.c;
                }
                float f = fileLocation != null ? ul5Var.a4.a : 1.0f;
                boolean z4 = io5Var.getParticipant() != null && qh7.F1(io5Var.getParticipant().peer) == F1;
                io5Var.e(ul5Var.m1, groupCallParticipant, ul5Var.S2, F12, fileLocation, z4);
                eo5 eo5Var = io5Var.y;
                eo5Var.setProgress(f);
                if (f < 1.0f) {
                    cn.X3(eo5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    cn.X3(eo5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                bm5 bm5Var = (bm5) view;
                eh2 participant = bm5Var.getParticipant();
                int i4 = i - this.K;
                bm5Var.a = ul5Var.l1.i(i);
                if (ul5Var.k2) {
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        eh2Var = (eh2) arrayList4.get(i4);
                    }
                    eh2Var = null;
                } else {
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        eh2Var = (eh2) arrayList3.get(i4);
                    }
                    eh2Var = null;
                }
                if (eh2Var != null) {
                    if (qh7.F1(eh2Var.a.peer) == qh7.F1(ul5Var.t2) && (fl5Var2 = ul5Var.a4) != null) {
                        fileLocation = fl5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = ul5Var.a4.a;
                    }
                    if (bm5Var.getParticipant() != null) {
                        bm5Var.getParticipant().equals(eh2Var);
                    }
                    bm5Var.d = eh2Var;
                }
                if (participant == null || participant.equals(eh2Var) || !bm5Var.e || bm5Var.getRenderer() == null) {
                    return;
                }
                ul5Var.A0(bm5Var, false);
                ul5Var.A0(bm5Var, true);
                return;
            }
            return;
        }
        cm5 cm5Var = (cm5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= ul5Var.S2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= ul5Var.S2.l.size()) {
                if (ul5Var.k2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < ul5Var.S2.j.size()) {
                    l = (Long) ul5Var.S2.j.get(i5);
                    ch2 ch2Var = (ch2) ul5Var.S2.k.get(l);
                    z = ch2Var != null && ch2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) ul5Var.S2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = ul5Var.a;
                q4b q4bVar = cm5Var.c;
                q4b q4bVar2 = cm5Var.b;
                yg0 yg0Var = cm5Var.a;
                TLRPC.User b2 = cq7.w1(i8).b2(l);
                cm5Var.f = b2;
                le0 le0Var = cm5Var.e;
                if (b2 == null) {
                    le0Var.f(21);
                } else {
                    le0Var.q(b2);
                }
                q4bVar2.l(lvc.r(cm5Var.f), false);
                yg0Var.getImageReceiver().d = i8;
                yg0Var.g(cm5Var.f, le0Var);
                q4bVar.l(uo6.M0(z3 ? 2131745019 : z2 ? 2131745020 : z ? 2131751747 : 2131748747, null), false);
                float f3 = 0.5f;
                yg0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                q4bVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                q4bVar.setAlpha(f3);
                ImageView imageView = cm5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) ul5Var.S2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new ml5(this, launchActivity);
            } else if (i == 2) {
                nl5 nl5Var = new nl5(launchActivity);
                nl5Var.n = d7c.ah;
                Paint paint = new Paint();
                nl5Var.h = paint;
                paint.setColor(d7c.v0(null, d7c.Pg, false));
                nl5Var.e = new le0((z6c) null);
                yg0 yg0Var = new yg0(launchActivity);
                nl5Var.a = yg0Var;
                yg0Var.setRoundRadius(cn.M(24.0f));
                boolean z = uo6.a0;
                nl5Var.addView(yg0Var, eff.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                q4b q4bVar = new q4b(launchActivity);
                nl5Var.b = q4bVar;
                f8c.W(q4bVar, d7c.Wg, null);
                q4bVar.setTypeface(cn.o());
                q4bVar.setTextSize(16);
                q4bVar.setGravity((uo6.a0 ? 5 : 3) | 48);
                boolean z2 = uo6.a0;
                nl5Var.addView(q4bVar, eff.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                q4b q4bVar2 = new q4b(launchActivity);
                nl5Var.c = q4bVar2;
                q4bVar2.setTextSize(15);
                q4bVar2.setGravity((uo6.a0 ? 5 : 3) | 48);
                q4bVar2.setTextColor(d7c.v0(null, nl5Var.n, false));
                q4bVar2.l(uo6.M0(2131748747, null), false);
                boolean z3 = uo6.a0;
                nl5Var.addView(q4bVar2, eff.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                nl5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, cn.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(d7c.v0(null, nl5Var.n, false), PorterDuff.Mode.MULTIPLY));
                nl5Var.addView(imageView, eff.d(48, -1.0f, (uo6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                nl5Var.setWillNotDraw(false);
                nl5Var.setFocusable(true);
                view = nl5Var;
            } else if (i == 4) {
                view2 = new ol5(this, launchActivity);
            } else if (i != 5) {
                ul5 ul5Var = this.Q;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, cn.M(10.0f));
                    boolean W = fh2.W(ul5Var.R2);
                    k5 k5Var = ul5Var.m1;
                    if (W) {
                        textView.setText(uo6.a0(null, null, 2131742894, uo6.G(cq7.w1(k5Var.a).r4.b1.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(uo6.a0(null, null, 2131742670, uo6.G(cq7.w1(k5Var.a).r4.b1.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (ul5Var.h2 == null) {
                        ul5Var.h2 = new il5();
                    }
                    view2 = new wb(launchActivity, ul5Var.h2);
                }
            } else {
                view = new la2(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            ll5 ll5Var = new ll5(launchActivity);
            ll5Var.h = 67;
            ll5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            ll5Var.r = paint2;
            paint2.setColor(d7c.v0(null, d7c.Pg, false));
            ll5Var.e = (byte) 23;
            q4b q4bVar3 = new q4b(launchActivity);
            ll5Var.a = q4bVar3;
            f8c.W(q4bVar3, d7c.A6, null);
            q4bVar3.setTextSize(16);
            q4bVar3.setGravity(uo6.a0 ? 5 : 3);
            q4bVar3.setImportantForAccessibility(2);
            ll5Var.addView(q4bVar3);
            q4b q4bVar4 = new q4b(launchActivity);
            ll5Var.b = q4bVar4;
            f8c.W(q4bVar4, d7c.C6, null);
            q4bVar4.setTextSize(16);
            q4bVar4.setGravity(uo6.a0 ? 3 : 5);
            q4bVar4.setImportantForAccessibility(2);
            ll5Var.addView(q4bVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            ll5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            f8c.s(imageView2, d7c.g6, null, PorterDuff.Mode.MULTIPLY);
            ll5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            ll5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            ll5Var.addView(imageView3);
            ll5Var.setFocusable(true);
            view = ll5Var;
        }
        return jz6.h(view, view, -1, -2);
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        nk5 nk5Var = this.Q.G1;
        int i = vo9Var.f;
        View view = vo9Var.a;
        if (i == 1) {
            io5 io5Var = (io5) view;
            int i2 = nk5Var.getTag() != null ? d7c.ah : d7c.Vg;
            io5Var.f(i2, d7c.v0(null, i2, false));
            io5Var.setDrawDivider(vo9Var.b() != this.J - 2);
            return;
        }
        if (i == 2) {
            cm5 cm5Var = (cm5) view;
            int i3 = nk5Var.getTag() != null ? d7c.ah : d7c.Vg;
            cm5Var.a(i3, d7c.v0(null, i3, false));
            cm5Var.setDrawDivider(vo9Var.b() != this.J - 2);
        }
    }
}
