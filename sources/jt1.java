// default package

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jt1 extends qte {
    public final SparseArray p0;
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public final /* synthetic */ byte w0;
    public Object x0;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jt1(f67 f67Var) {
        this((byte) 0);
        this.w0 = (byte) 1;
        this.x0 = f67Var;
        this.g0 = f67Var.g0.J;
    }

    @Override // qte
    public final boolean B() {
        lte lteVar;
        al9 al9Var;
        CharSequence q;
        String str;
        if (!this.u0 || (lteVar = this.W) == null || ((nb2) lteVar).getMessageObject() == null || (al9Var = ((nb2) this.W).getMessageObject().z2) == null || al9Var.n.isEmpty() || (q = q()) == null || q.length() == 0) {
            return false;
        }
        try {
            str = al9Var.v(this.u, this.v);
        } catch (Exception e) {
            xc4.g(e, true);
            str = null;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        pm.f(q, str);
        return true;
    }

    @Override // qte
    public final void D(boolean z) {
        lte lteVar = this.W;
        if (lteVar == null || !((nb2) lteVar).N2() || z) {
            return;
        }
        nb2 nb2Var = (nb2) this.W;
        int j1 = nb2Var.getMessageObject().j1();
        SparseArray sparseArray = this.p0;
        Animator animator = (Animator) sparseArray.get(j1);
        if (animator != null) {
            animator.removeAllListeners();
            animator.cancel();
        }
        nb2Var.setSelectedBackgroundProgress(0.01f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
        ofFloat.addUpdateListener(new dy0(nb2Var, j1, (byte) 4));
        ofFloat.addListener(new za2(nb2Var, (byte) 1));
        ofFloat.setDuration(300L);
        ofFloat.start();
        sparseArray.put(j1, ofFloat);
    }

    @Override // qte
    public final void H(int i, int i2, n57 n57Var) {
        a aVar;
        a aVar2;
        i57 d7;
        bu1 bu1Var;
        n57 n57Var2;
        switch (this.w0) {
            case 0:
                ku1 ku1Var = (ku1) this.x0;
                if (ku1Var != null) {
                    int min = Math.min(i2, ku1Var.getMessagesController().r4.f2.f() + i);
                    if (n57Var.h1() != 0 && (d7 = ((ku1) this.x0).d7(n57Var.h1())) != null && !d7.i) {
                        n57Var = d7.h;
                    }
                    if (n57Var != null) {
                        bu1 b = bu1.b(i, min, n57Var);
                        if (b.i != null) {
                            pr1 pr1Var = ((ku1) this.x0).e0;
                            if (pr1Var != null && pr1Var.getVisibility() == 0) {
                                aVar = ((e) ((ku1) this.x0)).actionBar;
                                if (aVar != null) {
                                    aVar2 = ((e) ((ku1) this.x0)).actionBar;
                                    if (aVar2.D()) {
                                        ((ku1) this.x0).S5(false);
                                    }
                                }
                                ((ku1) this.x0).vc(n57Var, b);
                                pr1 pr1Var2 = ((ku1) this.x0).e0;
                                if (pr1Var2 != null) {
                                    pr1Var2.v1();
                                    break;
                                }
                            } else {
                                ku1 ku1Var2 = (ku1) this.x0;
                                ku1Var2.I5 = b;
                                ku1Var2.K5 = n57Var;
                                ku1Var2.C5 = new r57(ku1Var2.h != null, ku1Var2.i8(), lc2.p0(((ku1) this.x0).e));
                                ku1 ku1Var3 = (ku1) this.x0;
                                ku1Var3.C5.f(ku1Var3.K5, ku1Var3.d7(n57Var.h1()), ((ku1) this.x0).a(), ((ku1) this.x0).I5);
                                Bundle l = vd4.l(3, "onlySelect", "dialogsType", true);
                                l.putBoolean("quote", true);
                                l.putInt("messagesCount", 1);
                                l.putBoolean("canSelectTopics", true);
                                dk3 dk3Var = new dk3(l);
                                ku1 ku1Var4 = (ku1) this.x0;
                                dk3Var.H2 = ku1Var4;
                                ku1Var4.presentFragment(dk3Var);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                f67 f67Var = (f67) this.x0;
                jt1 jt1Var = f67Var.e;
                int i3 = jt1Var.v - jt1Var.u;
                k67 k67Var = f67Var.g0;
                if (i3 <= rd7.w1(k67Var.x).r4.f2.f()) {
                    r57 r57Var = k67Var.d;
                    r57Var.e = jt1Var.u;
                    r57Var.f = jt1Var.v;
                    n57 a = f67Var.a(n57Var);
                    if (a != null && ((bu1Var = k67Var.d.d) == null || bu1Var.m || (n57Var2 = bu1Var.a) == null || n57Var2.j1() != a.j1())) {
                        k67Var.d.d = bu1.b(i, i2, a);
                    }
                    k67Var.b();
                    k67Var.a(true);
                    break;
                } else {
                    f67Var.f();
                    break;
                }
                break;
        }
    }

    @Override // qte
    public final void K(lte lteVar, lte lteVar2) {
        nb2 nb2Var = (nb2) lteVar;
        nb2 nb2Var2 = (nb2) lteVar2;
        boolean z = nb2Var2 == null || !(nb2Var2.getMessageObject() == null || nb2Var2.getMessageObject().j1() == nb2Var.getMessageObject().j1());
        this.w = nb2Var.getMessageObject().j1();
        try {
            int i = nb2Var.getMessageObject().k.edit_date;
        } catch (Exception unused) {
        }
        this.U = 0.0f;
        this.q0 = this.r0;
        this.s0 = this.t0;
        this.u0 = this.v0;
        int i2 = this.w;
        SparseArray sparseArray = this.p0;
        Animator animator = (Animator) sparseArray.get(i2);
        if (animator != null) {
            animator.removeAllListeners();
            animator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new y30(this, z, (byte) 10));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            nb2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = yda.a;
        SharedPreferences.Editor edit = rd7.g1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(n57 n57Var) {
        try {
            int i = n57Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == n57Var.j1()) {
            e(true);
        }
    }

    public final void W(n57 n57Var, k57 k57Var, Canvas canvas) {
        n57 messageObject;
        lte lteVar = this.W;
        if (lteVar == null || ((nb2) lteVar).getMessageObject() == null || this.q0 || this.s0 || this.u0 || (messageObject = ((nb2) this.W).getMessageObject()) == null || messageObject.C2 == null || n57Var.j1() != this.w) {
            return;
        }
        int i = this.u;
        int i2 = k57Var.n;
        int i3 = this.v - i2;
        int i4 = 0;
        int j = Utilities.j(i - i2, k57Var.e.getText().length(), 0);
        int j2 = Utilities.j(i3, k57Var.e.getText().length(), 0);
        if (j != j2) {
            boolean c4 = messageObject.c4();
            Paint paint = this.p;
            Paint paint2 = this.o;
            if (c4) {
                int i5 = eve.Gc;
                paint2.setColor(s(i5));
                paint.setColor(s(i5));
            } else {
                int i6 = eve.fg;
                paint2.setColor(s(i6));
                paint.setColor(s(i6));
            }
            if (k57Var.M) {
                i4 = pm.M(10.0f);
            } else if (k57Var.L) {
                i4 = pm.M(0.0f);
            }
            g(canvas, k57Var.e, j, j2, true, true, i4);
        }
    }

    public final void X(n57 n57Var, k57 k57Var, Canvas canvas) {
        lte lteVar;
        if (n57Var == null || this.q0 || this.s0 || this.u0 || (lteVar = this.W) == null || ((nb2) lteVar).getMessageObject() == null || ((nb2) this.W).getMessageObject().j1() != n57Var.j1()) {
            return;
        }
        int i = this.u;
        int i2 = k57Var.n;
        int i3 = this.v - i2;
        int i4 = 0;
        int j = Utilities.j(i - i2, k57Var.e.getText().length(), 0);
        int j2 = Utilities.j(i3, k57Var.e.getText().length(), 0);
        if (j != j2) {
            boolean c4 = n57Var.c4();
            Paint paint = this.p;
            Paint paint2 = this.o;
            if (c4) {
                int i5 = eve.Gc;
                paint2.setColor(s(i5));
                paint.setColor(s(i5));
            } else {
                int i6 = eve.fg;
                paint2.setColor(s(i6));
                paint.setColor(s(i6));
            }
            if (k57Var.M) {
                i4 = pm.M(10.0f);
            } else if (k57Var.L) {
                i4 = pm.M(0.0f);
            }
            g(canvas, k57Var.e, j, j2, true, true, i4);
        }
    }

    public final void Y(boolean z, StaticLayout staticLayout, Canvas canvas) {
        if (this.q0) {
            Paint paint = this.p;
            Paint paint2 = this.o;
            if (z) {
                int i = eve.Gc;
                paint2.setColor(s(i));
                paint.setColor(s(i));
            } else {
                int i2 = eve.fg;
                paint2.setColor(s(i2));
                paint.setColor(s(i2));
            }
            g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
        }
    }

    public final void Z(n57 n57Var, al9 al9Var, Canvas canvas) {
        jt1 jt1Var;
        Canvas canvas2;
        if (!this.u0 || al9Var == null) {
            return;
        }
        ArrayList arrayList = al9Var.n;
        lte lteVar = this.W;
        if (lteVar == null || ((nb2) lteVar).getMessageObject() == null || ((nb2) this.W).getMessageObject().j1() != n57Var.j1()) {
            return;
        }
        boolean c4 = n57Var.c4();
        Paint paint = this.p;
        Paint paint2 = this.o;
        if (c4) {
            int i = eve.Gc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = eve.fg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        int i3 = 0;
        while (i3 < arrayList.size()) {
            Layout a = ((ote) arrayList.get(i3)).a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) al9Var.o.get(i3)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(this.u - intValue, length, 0);
                int j2 = Utilities.j(this.v - intValue, length, 0);
                if (j != j2) {
                    boolean z = this.u >= intValue;
                    boolean z2 = this.v <= intValue + length;
                    canvas.save();
                    canvas.translate(r2.getX(), r2.getY());
                    jt1Var = this;
                    canvas2 = canvas;
                    jt1Var.g(canvas2, a, j, j2, z, z2, 0.0f);
                    canvas2.restore();
                    i3++;
                    this = jt1Var;
                    canvas = canvas2;
                }
            }
            jt1Var = this;
            canvas2 = canvas;
            i3++;
            this = jt1Var;
            canvas = canvas2;
        }
    }

    @Override // qte
    public final boolean a() {
        ku1 ku1Var;
        lte lteVar;
        r57 r57Var;
        n57 a;
        a9c a9cVar;
        switch (this.w0) {
            case 0:
                ku1 ku1Var2 = (ku1) this.x0;
                if ((ku1Var2 == null || ku1Var2.a() != 489000) && (ku1Var = (ku1) this.x0) != null) {
                    if ((!pth.B(ku1Var.a()) && ((ku1) this.x0).i8()) || ((lteVar = this.W) != null && ((nb2) lteVar).getMessageObject() != null && ((nb2) this.W).getMessageObject().k != null && ((nb2) this.W).getMessageObject().k.noforwards)) {
                        break;
                    }
                }
                break;
            default:
                f67 f67Var = (f67) this.x0;
                if ((f67Var.a == 0 && (a = f67Var.a(null)) != null && (a9cVar = a.k) != null && a9cVar.rich_message != null) || ((r57Var = f67Var.g0.d) != null && r57Var.s)) {
                    break;
                }
                break;
        }
        return false;
    }

    public final void a0() {
        super.v();
        lte lteVar = this.W;
        if (lteVar != null && ((nb2) lteVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        lte lteVar2 = this.W;
        if (lteVar2 != null) {
            if (this.s0 || this.t0) {
                ((nb2) lteVar2).B2();
            }
        }
    }

    public final void b0(nb2 nb2Var, int i, int i2) {
        if (nb2Var == null) {
            return;
        }
        this.W = nb2Var;
        this.w = nb2Var.getMessageObject().j1();
        boolean z = ((nb2) this.W).getMessageObject().D == 36 && ((nb2) this.W).getMessageObject().z2 != null;
        this.u0 = z;
        if (z) {
            this.q0 = false;
            this.s0 = false;
        }
        this.u = i;
        this.v = i2;
        v();
        xdi xdiVar = this.D;
        if (xdiVar != null) {
            xdiVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        pte pteVar = this.C;
        if (pteVar != null) {
            pteVar.setVisibility(0);
        }
        S();
    }

    public final void c0(ku1 ku1Var) {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.p0;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                e(false);
                this.C = null;
                this.x0 = ku1Var;
                return;
            }
            ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            i++;
        }
    }

    @Override // qte
    public final boolean d() {
        lte lteVar;
        ku1 ku1Var;
        jlb jlbVar;
        n57 a;
        a9c a9cVar;
        switch (this.w0) {
            case 0:
                ku1 ku1Var2 = (ku1) this.x0;
                if (ku1Var2 == null || ku1Var2.a() != 489000) {
                    ku1 ku1Var3 = (ku1) this.x0;
                    boolean z = (ku1Var3 != null && ku1Var3.i8()) || !((lteVar = this.W) == null || ((nb2) lteVar).getMessageObject() == null || ((nb2) this.W).getMessageObject().k == null || !((nb2) this.W).getMessageObject().k.noforwards);
                    if (!this.s0 && (ku1Var = (ku1) this.x0) != null && ku1Var.h == null) {
                        lte lteVar2 = this.W;
                        if (lteVar2 != null) {
                            if (((nb2) lteVar2).getMessageObject() != null && ((nb2) this.W).getMessageObject().D != 23) {
                                if (((nb2) this.W).getMessageObject().h5()) {
                                    n57 messageObject = ((nb2) this.W).getMessageObject();
                                    if (n57.K2(messageObject.k) && !messageObject.M2 && messageObject.h5()) {
                                        a9c a9cVar2 = messageObject.k;
                                        if (!TextUtils.equals(a9cVar2.message, a9cVar2.voiceTranscription)) {
                                        }
                                    }
                                }
                                if (!((nb2) this.W).getMessageObject().N3()) {
                                    if (((nb2) this.W).getMessageObject().z2 == null || el9.c(((nb2) this.W).getMessageObject())) {
                                        ku1Var = (ku1) this.x0;
                                        if (ku1Var.D9.q0) {
                                        }
                                    }
                                }
                            }
                        }
                        if (!ku1Var.getMessagesController().o4.F(((ku1) this.x0).q6) && !hif.C(((ku1) this.x0).q6)) {
                            if (!z || (jlbVar = ((ku1) this.x0).e) == null || lc2.B(jlbVar)) {
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                f67 f67Var = (f67) this.x0;
                int i = f67Var.a;
                if (i == 0 && !f67Var.g0.d.i) {
                    if (i != 0 || (a = f67Var.a(null)) == null || (a9cVar = a.k) == null || a9cVar.rich_message == null || el9.c(f67Var.a(null))) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    public final void d0(nb2 nb2Var) {
        ArrayList arrayList;
        al9 al9Var;
        this.X = nb2Var;
        n57 messageObject = nb2Var.getMessageObject();
        tb2 tb2Var = nb2Var.Vb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && nb2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, nb2Var.getDescriptionlayout().getWidth() + i, nb2Var.getDescriptionlayout().getHeight() + this.d);
            return;
        }
        if (this.t0 && nb2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, nb2Var.getFactCheckLayout().getWidth() + i2, nb2Var.getFactCheckLayout().getHeight() + this.d);
            return;
        }
        if (this.v0 && messageObject != null && (al9Var = messageObject.z2) != null && !al9Var.n.isEmpty()) {
            al9 al9Var2 = messageObject.z2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, al9Var2.C + i3, al9Var2.t() + i4);
            return;
        }
        if (nb2Var.o2() && nb2Var.getCaptionLayout().f.size() > 0) {
            k57 k57Var = (k57) b50.g(1, nb2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, k57Var.e.getWidth() + i5, (int) (k57Var.t(nb2Var.getCaptionLayout().f, tb2Var) + this.d + k57Var.f + k57Var.e.getHeight()));
        } else {
            if (messageObject == null || (arrayList = messageObject.C2) == null || arrayList.size() <= 0) {
                this.X = null;
                return;
            }
            k57 k57Var2 = (k57) b50.g(1, messageObject.C2);
            int i6 = this.c;
            rect.set(i6, this.d, k57Var2.e.getWidth() + i6, (int) (k57Var2.t(messageObject.C2, tb2Var) + this.d + k57Var2.f + k57Var2.e.getHeight()));
        }
    }

    @Override // qte
    public final void e(boolean z) {
        super.e(z);
        this.q0 = false;
        this.s0 = false;
        this.u0 = false;
    }

    public final void e0(int i, int i2) {
        if (this.a == i && this.b == i2) {
            return;
        }
        this.a = i;
        this.b = i2;
        v();
    }

    @Override // qte
    public final void h(int i, oi2 oi2Var, boolean z) {
        nb2 nb2Var = (nb2) (z ? this.X : this.W);
        if (nb2Var == null) {
            oi2Var.d = null;
            return;
        }
        n57 messageObject = nb2Var.getMessageObject();
        if (this.q0) {
            oi2Var.d = nb2Var.getDescriptionlayout();
            oi2Var.b = 0.0f;
            oi2Var.c = 0.0f;
            oi2Var.a = 0;
            return;
        }
        if (this.s0) {
            oi2Var.d = nb2Var.getFactCheckLayout();
            oi2Var.b = 0.0f;
            oi2Var.c = 0.0f;
            oi2Var.a = 0;
            return;
        }
        if (this.u0) {
            al9 al9Var = messageObject != null ? messageObject.z2 : null;
            if (al9Var != null) {
                ArrayList arrayList = al9Var.o;
                ArrayList arrayList2 = al9Var.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (r4 >= arrayList2.size()) {
                            r4 = -1;
                            break;
                        }
                        int intValue = ((Integer) arrayList.get(r4)).intValue();
                        int length = ((ote) arrayList2.get(r4)).a().getText().length();
                        if (i >= intValue && i <= intValue + length) {
                            break;
                        } else {
                            r4++;
                        }
                    }
                    if (r4 < 0) {
                        r4 = arrayList2.size() - 1;
                    }
                    oi2Var.d = ((ote) arrayList2.get(r4)).a();
                    oi2Var.b = r9.getY();
                    oi2Var.c = r9.getX();
                    oi2Var.a = ((Integer) arrayList.get(r4)).intValue();
                    return;
                }
            }
            oi2Var.d = null;
            return;
        }
        if (nb2Var.o2()) {
            ArrayList arrayList3 = nb2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                oi2Var.d = ((k57) arrayList3.get(0)).e;
                oi2Var.b = r10.f;
                k57 k57Var = (k57) arrayList3.get(0);
                float f = -(k57Var.p() ? ((int) Math.ceil(r9.e)) - (k57Var.M ? pm.M(10.0f) : 0) : 0);
                oi2Var.c = f;
                if (k57Var.L && !k57Var.M) {
                    oi2Var.c = f + (k57Var.Y ? pm.M(14.0f) : pm.M(8.0f));
                }
                oi2Var.a = 0;
                return;
            }
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                k57 k57Var2 = (k57) arrayList3.get(i2);
                int i3 = i - k57Var2.n;
                if (i3 >= 0 && i3 <= k57Var2.e.getText().length()) {
                    oi2Var.d = k57Var2.e;
                    oi2Var.b = k57Var2.s(arrayList3) + k57Var2.f;
                    float f2 = -(k57Var2.p() ? ((int) Math.ceil(r9.e)) - (k57Var2.M ? pm.M(10.0f) : 0) : 0);
                    oi2Var.c = f2;
                    if (k57Var2.L && !k57Var2.M) {
                        oi2Var.c = f2 + (k57Var2.Y ? pm.M(14.0f) : pm.M(8.0f));
                    }
                    oi2Var.a = k57Var2.n;
                    return;
                }
            }
            oi2Var.d = null;
            return;
        }
        ArrayList arrayList4 = messageObject.C2;
        if (arrayList4 == null) {
            oi2Var.d = null;
            return;
        }
        if (arrayList4.size() == 1) {
            oi2Var.d = ((k57) messageObject.C2.get(0)).e;
            oi2Var.b = r9.f;
            k57 k57Var3 = (k57) messageObject.C2.get(0);
            float f3 = -(k57Var3.p() ? ((int) Math.ceil(messageObject.y2)) - (k57Var3.M ? pm.M(10.0f) : 0) : 0);
            oi2Var.c = f3;
            if (k57Var3.L && !k57Var3.M) {
                oi2Var.c = f3 + (k57Var3.Y ? pm.M(14.0f) : pm.M(8.0f));
            }
            oi2Var.a = 0;
            return;
        }
        for (int i4 = 0; i4 < messageObject.C2.size(); i4++) {
            k57 k57Var4 = (k57) messageObject.C2.get(i4);
            int i5 = i - k57Var4.n;
            if (i5 >= 0 && i5 <= k57Var4.e.getText().length()) {
                oi2Var.d = k57Var4.e;
                oi2Var.b = k57Var4.s(messageObject.C2) + k57Var4.f;
                float f4 = -(k57Var4.p() ? ((int) Math.ceil(messageObject.y2)) - (k57Var4.M ? pm.M(10.0f) : 0) : 0);
                oi2Var.c = f4;
                if (k57Var4.L && !k57Var4.M) {
                    oi2Var.c = f4 + (k57Var4.Y ? pm.M(14.0f) : pm.M(8.0f));
                }
                oi2Var.a = k57Var4.n;
                return;
            }
        }
        oi2Var.d = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x02f0, code lost:
    
        r2 = pm.M(14.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02fb, code lost:
    
        r7.c = r0 + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x02f6, code lost:
    
        r2 = pm.M(8.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02fe, code lost:
    
        r7.a = r1.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x02df, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x02c7, code lost:
    
        if (r1.L == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02c9, code lost:
    
        r0 = pm.M(0.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x02ce, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0303, code lost:
    
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x010c, code lost:
    
        if (r6 == null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x010e, code lost:
    
        r0 = r6.z2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0112, code lost:
    
        if (r0 == null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0114, code lost:
    
        r1 = r0.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x011a, code lost:
    
        if (r1.isEmpty() != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x011c, code lost:
    
        r6 = org.telegram.tgnet.TLObject.FLAG_31;
        r8 = 0;
        r9 = -1;
        r12 = -1;
        r13 = org.telegram.tgnet.ConnectionsManager.DEFAULT_DATACENTER_ID;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0128, code lost:
    
        if (r8 >= r1.size()) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x012a, code lost:
    
        r14 = (ote) r1.get(r8);
        r15 = r14.getY();
        r2 = r14.a().getHeight() + r15;
        r5 = r14.getX();
        r10 = r14.a().getWidth() + r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x014c, code lost:
    
        if (r4 < r15) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x014e, code lost:
    
        if (r4 >= r2) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0150, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0153, code lost:
    
        if (r3 < r5) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0155, code lost:
    
        if (r3 >= r10) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0157, code lost:
    
        r15 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x015a, code lost:
    
        r14.a().getText();
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0161, code lost:
    
        if (r2 == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0163, code lost:
    
        if (r5 > r3) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0165, code lost:
    
        if (r5 <= r6) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0167, code lost:
    
        r6 = r5;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0169, code lost:
    
        if (r15 == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x016b, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x017d, code lost:
    
        if (r2 >= r13) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x017f, code lost:
    
        r13 = r2;
        r12 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0181, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x016d, code lost:
    
        r2 = java.lang.Math.min(java.lang.Math.abs(r3 - r5), java.lang.Math.abs(r3 - r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0159, code lost:
    
        r15 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0152, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0184, code lost:
    
        r19 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0186, code lost:
    
        if (r9 >= 0) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0188, code lost:
    
        r9 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0189, code lost:
    
        if (r9 >= 0) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x018b, code lost:
    
        r2 = 0;
        r5 = org.telegram.tgnet.ConnectionsManager.DEFAULT_DATACENTER_ID;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0194, code lost:
    
        if (r2 >= r1.size()) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0196, code lost:
    
        r6 = (ote) r1.get(r2);
        r8 = r6.getY();
        r6 = java.lang.Math.min(java.lang.Math.abs(r4 - r8), java.lang.Math.abs(r4 - (r6.a().getHeight() + r8)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x01b9, code lost:
    
        if (r6 >= r5) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x01bb, code lost:
    
        r9 = r2;
        r5 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x01bd, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x01c0, code lost:
    
        r7.d = ((ote) r1.get(r9)).a();
        r7.b = r1.getY();
        r7.c = r1.getX();
        r7.a = ((java.lang.Integer) r0.o.get(r9)).intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x01ea, code lost:
    
        r19 = -1;
        r7.d = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0111, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x010a, code lost:
    
        if (r18.u0 != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e0, code lost:
    
        if (r18.v0 != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x01f0, code lost:
    
        r19 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x01fc, code lost:
    
        if (r1.o2() == false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x01fe, code lost:
    
        r0 = r1.getCaptionLayout();
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0203, code lost:
    
        r6 = r0.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0209, code lost:
    
        if (r1 >= r6.size()) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x020b, code lost:
    
        r9 = (k57) r6.get(r1);
        r11 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0218, code lost:
    
        if (r11 < r9.s(r6)) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x022a, code lost:
    
        if (r11 > ((r9.s(r6) + r9.f) + r9.n(r5))) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x022c, code lost:
    
        r7.d = r9.e;
        r7.b = r9.s(r6) + r9.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x023c, code lost:
    
        if (r9.M == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x023e, code lost:
    
        r1 = pm.M(10.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0248, code lost:
    
        if (r9.p() == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x024a, code lost:
    
        r0 = ((int) java.lang.Math.ceil(r0.e)) - r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0255, code lost:
    
        r0 = -r0;
        r7.c = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x025b, code lost:
    
        if (r9.L == false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x025f, code lost:
    
        if (r9.M != false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0263, code lost:
    
        if (r9.Y == false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0265, code lost:
    
        r1 = pm.M(14.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0270, code lost:
    
        r7.c = r0 + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x026b, code lost:
    
        r1 = pm.M(8.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0273, code lost:
    
        r7.a = r9.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0254, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0243, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0279, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x027c, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0283, code lost:
    
        if (r0 >= r6.C2.size()) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0285, code lost:
    
        r1 = (k57) r6.C2.get(r0);
        r11 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0296, code lost:
    
        if (r11 < r1.s(r6.C2)) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x02aa, code lost:
    
        if (r11 > ((r1.s(r6.C2) + r1.f) + r1.n(r5))) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x02ac, code lost:
    
        r7.d = r1.e;
        r7.b = r1.s(r6.C2) + r1.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x02be, code lost:
    
        if (r1.M == false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02c0, code lost:
    
        r0 = pm.M(10.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x02d3, code lost:
    
        if (r1.p() == false) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x02d5, code lost:
    
        r5 = ((int) java.lang.Math.ceil(r6.y2)) - r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02e0, code lost:
    
        r0 = -r5;
        r7.c = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02e6, code lost:
    
        if (r1.L == false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02ea, code lost:
    
        if (r1.M != false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x02ee, code lost:
    
        if (r1.Y == false) goto L152;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b9  */
    @Override // qte
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int j(int i, int i2, int i3, int i4, lte lteVar, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        Layout layout;
        float s;
        int i5;
        float f;
        float f2;
        Layout layout2;
        int i6;
        nb2 nb2Var = (nb2) lteVar;
        if (nb2Var == null) {
            return 0;
        }
        int i7 = i - i3;
        int i8 = i2 - i4;
        if (z) {
            z2 = this.r0;
            z3 = this.t0;
            z4 = this.v0;
        } else {
            z2 = this.q0;
            z3 = this.s0;
            z4 = this.u0;
        }
        if (z2) {
            layout2 = nb2Var.getDescriptionlayout();
        } else {
            if (!z3) {
                if (z4) {
                    al9 al9Var = nb2Var.getMessageObject() != null ? nb2Var.getMessageObject().z2 : null;
                    if (al9Var != null) {
                        ArrayList arrayList = al9Var.n;
                        if (!arrayList.isEmpty()) {
                            ote oteVar = (ote) b50.g(1, arrayList);
                            layout = oteVar.a();
                            f = oteVar.getY();
                        }
                    }
                    return -1;
                }
                if (nb2Var.o2()) {
                    k57 k57Var = (k57) nb2Var.getCaptionLayout().f.get(nb2Var.getCaptionLayout().f.size() - 1);
                    layout = k57Var.e;
                    s = k57Var.s(nb2Var.getCaptionLayout().f);
                    i5 = k57Var.f;
                } else {
                    k57 k57Var2 = (k57) nb2Var.getMessageObject().C2.get(nb2Var.getMessageObject().C2.size() - 1);
                    layout = k57Var2.e;
                    s = k57Var2.s(nb2Var.getMessageObject().C2);
                    i5 = k57Var2.f;
                }
                f = i5 + s;
                Layout layout3 = layout;
                f2 = f;
                layout2 = layout3;
                if (layout2 != null) {
                    if (i8 < 0) {
                        i8 = 1;
                    }
                    int lineBottom = (int) (f2 + layout2.getLineBottom(layout2.getLineCount() - 1));
                    if (i8 > lineBottom) {
                        i8 = lineBottom - 1;
                    }
                    tb2 tb2Var = nb2Var.Vb;
                    n57 messageObject = nb2Var.getMessageObject();
                    oi2 oi2Var = this.a0;
                    if (z) {
                        if (!this.r0) {
                            if (!this.t0) {
                            }
                            oi2Var.d = nb2Var.getFactCheckLayout();
                            oi2Var.c = 0.0f;
                            oi2Var.b = 0.0f;
                            oi2Var.a = 0;
                            i6 = -1;
                        }
                        oi2Var.d = nb2Var.getDescriptionlayout();
                        oi2Var.c = 0.0f;
                        oi2Var.b = 0.0f;
                        oi2Var.a = 0;
                        i6 = -1;
                    } else {
                        if (!this.q0) {
                            if (!this.s0) {
                            }
                            oi2Var.d = nb2Var.getFactCheckLayout();
                            oi2Var.c = 0.0f;
                            oi2Var.b = 0.0f;
                            oi2Var.a = 0;
                            i6 = -1;
                        }
                        oi2Var.d = nb2Var.getDescriptionlayout();
                        oi2Var.c = 0.0f;
                        oi2Var.b = 0.0f;
                        oi2Var.a = 0;
                        i6 = -1;
                    }
                    Layout layout4 = (Layout) oi2Var.d;
                    if (layout4 == null) {
                        return i6;
                    }
                    int i9 = (int) (i7 - oi2Var.c);
                    int i10 = 0;
                    while (true) {
                        if (i10 >= layout4.getLineCount()) {
                            i10 = i6;
                            break;
                        }
                        float f3 = i8;
                        if (f3 > oi2Var.b + layout4.getLineTop(i10) && f3 < oi2Var.b + layout4.getLineBottom(i10)) {
                            break;
                        }
                        i10++;
                    }
                    if (i10 >= 0) {
                        return layout4.getOffsetForHorizontal(i10, i9) + oi2Var.a;
                    }
                    return i6;
                }
                return -1;
            }
            layout2 = nb2Var.getFactCheckLayout();
        }
        f2 = 0.0f;
        if (layout2 != null) {
        }
        return -1;
    }

    @Override // qte
    public final int l() {
        Layout layout;
        lte lteVar = this.W;
        if (lteVar != null && ((nb2) lteVar).getMessageObject() != null) {
            n57 messageObject = ((nb2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((nb2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((nb2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                al9 al9Var = messageObject != null ? messageObject.z2 : null;
                if (al9Var != null) {
                    ArrayList arrayList = al9Var.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((ote) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((nb2) this.W).o2()) {
                layout = ((k57) ((nb2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.C2;
                if (arrayList2 != null) {
                    layout = ((k57) arrayList2.get(0)).e;
                }
                layout = null;
            }
            if (layout != null) {
                return layout.getLineBottom(0) - layout.getLineTop(0);
            }
        }
        return 0;
    }

    @Override // qte
    public final int n() {
        switch (this.w0) {
            case 0:
                ku1 ku1Var = (ku1) this.x0;
                if (ku1Var == null) {
                    return 0;
                }
                return ku1Var.kb;
            default:
                return super.n();
        }
    }

    @Override // qte
    public final int o() {
        switch (this.w0) {
            case 0:
                ku1 ku1Var = (ku1) this.x0;
                if (ku1Var == null) {
                    return 0;
                }
                return (int) ku1Var.Y9;
            default:
                return super.o();
        }
    }

    @Override // qte
    public final ave p() {
        switch (this.w0) {
            case 0:
                ku1 ku1Var = (ku1) this.x0;
                if (ku1Var != null) {
                    return ku1Var.Na;
                }
                return null;
            default:
                return this.g0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0016, code lost:
    
        if (r1.v0 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        if (r2.o2() == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        return r2.getCaptionLayout().a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
    
        return r2.getMessageObject().v;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        r1 = r2.getMessageObject().z2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        if (r1 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
    
        return r1.q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0042, code lost:
    
        return "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0035, code lost:
    
        if (r1.u0 != false) goto L24;
     */
    @Override // qte
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence r(lte lteVar, boolean z) {
        nb2 nb2Var = (nb2) lteVar;
        if (nb2Var == null || nb2Var.getMessageObject() == null) {
            return null;
        }
        if (z) {
            if (!this.r0) {
                if (!this.t0) {
                }
                return nb2Var.getFactCheckLayout().getText();
            }
            return nb2Var.getDescriptionlayout().getText();
        }
        if (!this.q0) {
            if (!this.s0) {
            }
            return nb2Var.getFactCheckLayout().getText();
        }
        return nb2Var.getDescriptionlayout().getText();
    }

    @Override // qte
    public final int s(int i) {
        switch (this.w0) {
            case 0:
                return eve.u0(i, ((ku1) this.x0).Na);
            default:
                return super.s(i);
        }
    }

    @Override // qte
    public final void v() {
        switch (this.w0) {
            case 1:
                a0();
                pv pvVar = ((f67) this.x0).f;
                if (pvVar != null) {
                    pvVar.invalidate();
                    break;
                }
                break;
            default:
                a0();
                break;
        }
    }

    @Override // qte
    public final boolean y(n57 n57Var) {
        switch (this.w0) {
            case 1:
                f67 f67Var = (f67) this.x0;
                return f67Var.a == 0 && !f67Var.g0.d.i && w();
            default:
                return super.y(n57Var);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jt1() {
        this((byte) 0);
        this.w0 = (byte) 0;
    }

    public jt1(byte b) {
        this.p0 = new SparseArray();
    }
}
