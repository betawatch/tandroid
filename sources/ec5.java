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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ec5 extends tb9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final /* synthetic */ jc5 N;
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

    public ec5(jc5 jc5Var, LaunchActivity launchActivity) {
        this.N = jc5Var;
        this.c = launchActivity;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        jc5 jc5Var = this.N;
        ArrayList arrayList = jc5Var.f2;
        yd2 yd2Var = jc5Var.P2;
        if (yd2Var == null || yd2Var.k() || jc5Var.h2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.G = 0;
        this.M = jc5Var.P2.d.h(z77.B1(jc5Var.q2)) >= 0;
        if (jc5Var.b1()) {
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
        if (!arrayList.isEmpty() && jc5Var.B0() && jc5Var.P2.b.participants_count > fg7.s1(jc5Var.j1.a).l4.V0.f()) {
            int i4 = this.G;
            this.G = i4 + 1;
            this.K = i4;
        }
        int i5 = this.G;
        this.d = i5;
        int size2 = jc5Var.P2.g.size() + i5;
        this.G = size2;
        this.e = size2;
        if (jc5Var.P2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.G;
            this.f = i6;
            int size3 = jc5Var.P2.j.size() + i6;
            this.G = size3;
            this.h = size3;
        }
        if (jc5Var.P2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.G;
            this.n = i7;
            int size4 = jc5Var.P2.m.size() + i7;
            this.G = size4;
            this.r = size4;
        }
        if (jc5Var.P2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.G;
            this.s = i8;
            int size5 = jc5Var.P2.l.size() + i8;
            this.G = size5;
            this.w = size5;
        }
        if (jc5Var.b1()) {
            int i9 = this.G;
            this.y = i9;
            this.G = i9 + 2;
            this.E = i9 + 1;
        } else if (((!ae2.T(jc5Var.O2) || ((chat2 = jc5Var.O2) != null && chat2.megagroup)) && ae2.B(jc5Var.O2)) || (ae2.T(jc5Var.O2) && (chat = jc5Var.O2) != null && !chat.megagroup && ae2.t0(chat))) {
            int i10 = this.G;
            this.G = i10 + 1;
            this.x = i10;
        }
        int i11 = this.G;
        this.G = i11 + 1;
        this.F = i11;
    }

    @Override // cc9
    public final int b() {
        return this.G;
    }

    @Override // cc9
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

    @Override // cc9
    public final void f() {
        E();
        super.f();
    }

    @Override // cc9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // cc9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // cc9
    public final void l(int i, int i2) {
        E();
        super.l(i, i2);
    }

    @Override // cc9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // cc9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // cc9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ub5 ub5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        zd2 zd2Var;
        ub5 ub5Var2;
        jc5 jc5Var = this.N;
        ArrayList arrayList = jc5Var.t2;
        ArrayList arrayList2 = jc5Var.v2;
        ArrayList arrayList3 = jc5Var.f2;
        ArrayList arrayList4 = jc5Var.u2;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            te5 te5Var = (te5) view;
            if (i == this.y) {
                int v0 = etb.v0(etb.v6, jc5Var.H0);
                te5Var.a(v0, v0);
                te5Var.b(R.drawable.msg_contact_add, ue6.M0(2131743064, null), true);
                return;
            } else {
                if (i == this.E) {
                    int v02 = etb.v0(etb.v6, jc5Var.H0);
                    te5Var.a(v02, v02);
                    te5Var.b(R.drawable.msg_link2, ue6.M0(2131743059, null), false);
                    return;
                }
                int S0 = gl.S0(jc5Var.D1.getTag() != null ? 1.0f : 0.0f, 1.0f, etb.w0(null, etb.ch, false), etb.w0(null, etb.fh, false));
                te5Var.a(S0, S0);
                if (!ae2.T(jc5Var.O2) || (chat = jc5Var.O2) == null || chat.megagroup || !ae2.t0(chat)) {
                    te5Var.b(R.drawable.msg_contact_add, ue6.M0(2131743012, null), false);
                    return;
                } else {
                    te5Var.b(R.drawable.msg_link, ue6.M0(2131742975, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            ze5 ze5Var = (ze5) view;
            int i3 = i - this.d;
            if (jc5Var.h2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < jc5Var.P2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) jc5Var.P2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long B1 = z77.B1(groupCallParticipant.peer);
                long B12 = z77.B1(jc5Var.q2);
                if (B1 == B12 && (ub5Var = jc5Var.X3) != null) {
                    fileLocation = ub5Var.c;
                }
                float f = fileLocation != null ? jc5Var.X3.a : 1.0f;
                boolean z4 = ze5Var.getParticipant() != null && z77.B1(ze5Var.getParticipant().peer) == B1;
                ze5Var.e(jc5Var.j1, groupCallParticipant, jc5Var.P2, B12, fileLocation, z4);
                ve5 ve5Var = ze5Var.y;
                ve5Var.setProgress(f);
                if (f < 1.0f) {
                    gl.U3(ve5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    gl.U3(ve5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                qc5 qc5Var = (qc5) view;
                zd2 participant = qc5Var.getParticipant();
                int i4 = i - this.H;
                qc5Var.a = jc5Var.i1.i(i);
                if (jc5Var.h2) {
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        zd2Var = (zd2) arrayList4.get(i4);
                    }
                    zd2Var = null;
                } else {
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        zd2Var = (zd2) arrayList3.get(i4);
                    }
                    zd2Var = null;
                }
                if (zd2Var != null) {
                    if (z77.B1(zd2Var.a.peer) == z77.B1(jc5Var.q2) && (ub5Var2 = jc5Var.X3) != null) {
                        fileLocation = ub5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = jc5Var.X3.a;
                    }
                    if (qc5Var.getParticipant() != null) {
                        qc5Var.getParticipant().equals(zd2Var);
                    }
                    qc5Var.d = zd2Var;
                }
                if (participant == null || participant.equals(zd2Var) || !qc5Var.e || qc5Var.getRenderer() == null) {
                    return;
                }
                jc5Var.z0(qc5Var, false);
                jc5Var.z0(qc5Var, true);
                return;
            }
            return;
        }
        rc5 rc5Var = (rc5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= jc5Var.P2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= jc5Var.P2.l.size()) {
                if (jc5Var.h2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < jc5Var.P2.j.size()) {
                    l = (Long) jc5Var.P2.j.get(i5);
                    xd2 xd2Var = (xd2) jc5Var.P2.k.get(l);
                    z = xd2Var != null && xd2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) jc5Var.P2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = jc5Var.a;
                era eraVar = rc5Var.c;
                era eraVar2 = rc5Var.b;
                ne0 ne0Var = rc5Var.a;
                TLRPC.User X1 = fg7.s1(i8).X1(l);
                rc5Var.f = X1;
                bc0 bc0Var = rc5Var.e;
                if (X1 == null) {
                    bc0Var.f(21);
                } else {
                    bc0Var.q(X1);
                }
                eraVar2.l(rgc.r(rc5Var.f), false);
                ne0Var.getImageReceiver().d = i8;
                ne0Var.g(rc5Var.f, bc0Var);
                eraVar.l(ue6.M0(z3 ? 2131745178 : z2 ? 2131745179 : z ? 2131751781 : 2131748851, null), false);
                float f3 = 0.5f;
                ne0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                eraVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                eraVar.setAlpha(f3);
                ImageView imageView = rc5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) jc5Var.P2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new bc5(this, launchActivity);
            } else if (i == 2) {
                cc5 cc5Var = new cc5(launchActivity);
                cc5Var.n = etb.ih;
                Paint paint = new Paint();
                cc5Var.h = paint;
                paint.setColor(etb.w0(null, etb.Xg, false));
                cc5Var.e = new bc0((atb) null);
                ne0 ne0Var = new ne0(launchActivity);
                cc5Var.a = ne0Var;
                ne0Var.setRoundRadius(gl.M(24.0f));
                boolean z = ue6.a0;
                cc5Var.addView(ne0Var, vxe.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                era eraVar = new era(launchActivity);
                cc5Var.b = eraVar;
                cub.W(eraVar, etb.eh, null);
                eraVar.setTypeface(gl.o());
                eraVar.setTextSize(16);
                eraVar.setGravity((ue6.a0 ? 5 : 3) | 48);
                boolean z2 = ue6.a0;
                cc5Var.addView(eraVar, vxe.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                era eraVar2 = new era(launchActivity);
                cc5Var.c = eraVar2;
                eraVar2.setTextSize(15);
                eraVar2.setGravity((ue6.a0 ? 5 : 3) | 48);
                eraVar2.setTextColor(etb.w0(null, cc5Var.n, false));
                eraVar2.l(ue6.M0(2131748851, null), false);
                boolean z3 = ue6.a0;
                cc5Var.addView(eraVar2, vxe.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                cc5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, gl.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(etb.w0(null, cc5Var.n, false), PorterDuff.Mode.MULTIPLY));
                cc5Var.addView(imageView, vxe.d(48, -1.0f, (ue6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                cc5Var.setWillNotDraw(false);
                cc5Var.setFocusable(true);
                view = cc5Var;
            } else if (i == 4) {
                view2 = new dc5(this, launchActivity);
            } else if (i != 5) {
                jc5 jc5Var = this.N;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, gl.M(10.0f));
                    boolean W = ae2.W(jc5Var.O2);
                    k5 k5Var = jc5Var.j1;
                    if (W) {
                        textView.setText(ue6.a0(null, null, 2131743088, ue6.G(fg7.s1(k5Var.a).l4.V0.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(ue6.a0(null, null, 2131742864, ue6.G(fg7.s1(k5Var.a).l4.V0.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (jc5Var.e2 == null) {
                        jc5Var.e2 = new xb5();
                    }
                    view2 = new sb(launchActivity, jc5Var.e2);
                }
            } else {
                view = new u72(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            ac5 ac5Var = new ac5(launchActivity);
            ac5Var.h = 67;
            ac5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            ac5Var.r = paint2;
            paint2.setColor(etb.w0(null, etb.Xg, false));
            ac5Var.e = (byte) 23;
            era eraVar3 = new era(launchActivity);
            ac5Var.a = eraVar3;
            cub.W(eraVar3, etb.G6, null);
            eraVar3.setTextSize(16);
            eraVar3.setGravity(ue6.a0 ? 5 : 3);
            eraVar3.setImportantForAccessibility(2);
            ac5Var.addView(eraVar3);
            era eraVar4 = new era(launchActivity);
            ac5Var.b = eraVar4;
            cub.W(eraVar4, etb.I6, null);
            eraVar4.setTextSize(16);
            eraVar4.setGravity(ue6.a0 ? 3 : 5);
            eraVar4.setImportantForAccessibility(2);
            ac5Var.addView(eraVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            ac5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            cub.s(imageView2, etb.m6, null, PorterDuff.Mode.MULTIPLY);
            ac5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            ac5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            ac5Var.addView(imageView3);
            ac5Var.setFocusable(true);
            view = ac5Var;
        }
        return rw6.h(view, view, -1, -2);
    }

    @Override // cc9
    public final void y(zc9 zc9Var) {
        cb5 cb5Var = this.N.D1;
        int i = zc9Var.f;
        View view = zc9Var.a;
        if (i == 1) {
            ze5 ze5Var = (ze5) view;
            int i2 = cb5Var.getTag() != null ? etb.ih : etb.dh;
            ze5Var.f(i2, etb.w0(null, i2, false));
            ze5Var.setDrawDivider(zc9Var.b() != this.G - 2);
            return;
        }
        if (i == 2) {
            rc5 rc5Var = (rc5) view;
            int i3 = cb5Var.getTag() != null ? etb.ih : etb.dh;
            rc5Var.a(i3, etb.w0(null, i3, false));
            rc5Var.setDrawDivider(zc9Var.b() != this.G - 2);
        }
    }
}
