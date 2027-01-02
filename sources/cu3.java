// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.media.session.MediaController;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.util.Log;
import android.view.View;
import androidx.core.graphics.drawable.IconCompat;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cu3 implements mu3, v18, zm4, ib9, mc6, r66, n59, ny8, a68, f25 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public cu3(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                break;
            case 24:
                this.b = new AtomicInteger();
                this.c = new AtomicInteger();
                break;
            default:
                int i = jq5.c;
                this.c = new yka(-2);
                this.b = new vp5(4);
                break;
        }
    }

    @Override // a68
    public final boolean A(String str, String str2, boolean z, p2c p2cVar, xlc xlcVar) {
        String str3;
        m mVar = (m) this.c;
        mVar.C0 = xlcVar;
        mVar.A0 = str;
        mVar.Y0 = z;
        mVar.B0 = str2;
        mVar.N0 = p2cVar;
        hse[] hseVarArr = mVar.c0;
        hse hseVar = hseVarArr[0];
        if (hseVar != null) {
            hseVar.setVisibility(0);
            hse hseVar2 = hseVarArr[0];
            String str4 = mVar.B0;
            if (str4 == null || str4.length() <= 1) {
                str3 = mVar.B0;
            } else {
                str3 = mVar.B0.substring(0, 1).toUpperCase() + mVar.B0.substring(1);
            }
            hseVar2.b(R.drawable.msg_payment_card, str3, md6.M0(2131746946, null), true);
            hse hseVar3 = hseVarArr[1];
            if (hseVar3 != null) {
                hseVar3.setVisibility(0);
            }
        }
        Runnable runnable = (Runnable) this.b;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    public final void B(boolean z) {
        b37 b37Var = (b37) this.c;
        u27 u27Var = b37Var.f;
        if (b37Var.getNeededLayoutManager() != b37Var.getCurrentLayoutManager() && b37Var.a()) {
            if (u27Var.Q0 > 0) {
                b37Var.S = true;
                b37Var.o(false);
                return;
            }
            b37Var.b.setLayoutManager(b37Var.getNeededLayoutManager());
        }
        if (z && !b37Var.a()) {
            z = false;
        }
        b37Var.o((!z || u27Var.K() > 0) ? z : false);
    }

    @Override // r66
    public final void C() {
        ul6 ul6Var = (ul6) ((st) this.c).e;
        ul6Var.p0 = new ou5(((s66) this.b).getContext(), ul6Var.e, ul6Var.d, ul6Var.o0, ul6Var, ul6Var.n, true, ul6Var.h);
        ul6Var.p0.show();
    }

    public final void E(boolean z) {
        ((b37) this.c).l(z);
    }

    public final void F() {
        b37 b37Var = (b37) this.c;
        ht6 ht6Var = b37Var.O;
        if (b37Var.b.getLayoutManager() == b37Var.d || !b37Var.N) {
            return;
        }
        pm.r(ht6Var);
        pm.i3(ht6Var, ((e) this.b).getFragmentBeginToShow() ? 0L : 100L);
    }

    public final void G(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        a98 a98Var = (a98) this.c;
        v9b v9bVar = a98Var.e;
        v9b.E1 = f;
        u9b u9bVar = v9bVar.D0;
        if (u9bVar != null) {
            u9bVar.setSpeed(f);
        }
        f98 f98Var = a98Var.x;
        int i = f98.I3;
        f98Var.a1(z);
        if (!z2 || actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() == null) {
            return;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
    }

    public final void H(String str, boolean z) {
        ArrayList arrayList = (ArrayList) this.b;
        d24 d24Var = (d24) this.c;
        int i = d24Var.g1;
        String p = tm6.p("gif_search_", str, "_");
        if (z && d24Var.p0.containsKey(p)) {
            return;
        }
        String str2 = str;
        mj1 mj1Var = new mj1((Object) this, (Object) str2, z, (Object) p, (byte) 5);
        if (z) {
            arrayList.add(p);
            hg7.c0(i).P(p, mj1Var);
            return;
        }
        rd7 w1 = rd7.w1(i);
        TLObject g2 = w1.g2(w1.u3);
        if (g2 instanceof w8d) {
            arrayList.add(p);
            xae xaeVar = new xae();
            if (str2 == null) {
                str2 = "";
            }
            xaeVar.query = str2;
            xaeVar.bot = w1.u1((w8d) g2);
            xaeVar.offset = "";
            xaeVar.peer = new z2c();
            ConnectionsManager.getInstance(i).sendRequest(xaeVar, mj1Var, 2);
        }
    }

    public final void J(fw6 fw6Var) {
        if (fw6Var == null) {
            ld6.l("callback must not be null");
            return;
        }
        if (!((Set) this.c).add(fw6Var)) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
            return;
        }
        Handler handler = new Handler();
        fw6Var.f(handler);
        a aVar = (a) this.b;
        aVar.a.registerCallback(fw6Var.a, handler);
        synchronized (aVar.b) {
            if (aVar.e.a() != null) {
                eq6 eq6Var = new eq6(fw6Var);
                aVar.d.put(fw6Var, eq6Var);
                fw6Var.c = eq6Var;
                try {
                    aVar.e.a().F(eq6Var);
                    fw6Var.e(13, null, null);
                } catch (RemoteException e) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                }
            } else {
                fw6Var.c = null;
                aVar.c.add(fw6Var);
            }
        }
    }

    public final void K() {
        kh2 kh2Var = (kh2) this.b;
        kh2Var.getClass();
        try {
            qzh qzhVar = (qzh) kh2Var.a;
            qzhVar.V(qzhVar.R(), 1);
            ((t35) this.c).c.remove(kh2Var);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    @Override // ib9
    public final void L() {
        ((lc8) this.b).run();
    }

    public final void M(int i) {
        kh2 kh2Var = (kh2) this.b;
        kh2Var.getClass();
        try {
            qzh qzhVar = (qzh) kh2Var.a;
            Parcel R = qzhVar.R();
            R.writeInt(i);
            qzhVar.V(R, 11);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    @Override // ib9
    public final void N() {
        wb wbVar = ((ue8) this.c).B0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    public final void O(double d) {
        kh2 kh2Var = (kh2) this.b;
        kh2Var.getClass();
        try {
            qzh qzhVar = (qzh) kh2Var.a;
            Parcel R = qzhVar.R();
            R.writeDouble(d);
            qzhVar.V(R, 5);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    public final void P(int i) {
        kh2 kh2Var = (kh2) this.b;
        kh2Var.getClass();
        try {
            qzh qzhVar = (qzh) kh2Var.a;
            Parcel R = qzhVar.R();
            R.writeInt(i);
            qzhVar.V(R, 9);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    @Override // n59
    public final void R(View view, a69 a69Var, boolean z, boolean z2) {
        byte b;
        long j;
        boolean z3;
        boolean z4;
        a69 a69Var2 = a69Var;
        e eVar = (e) this.b;
        h77 h77Var = (h77) this.c;
        if (a69Var2 != null) {
            a77 a77Var = h77Var.h0;
            y67 y67Var = h77Var.d0;
            int i = h77Var.c;
            if (a77Var != null) {
                boolean z5 = !yhf.h(i).p() && a69Var2.d;
                nb2 nb2Var = h77Var.T;
                if (nb2Var != null) {
                    n57 messageObject = nb2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    a9c a9cVar = messageObject.k;
                    long j2 = a9cVar.effect;
                    long j3 = a69Var2.c;
                    b = 4;
                    int i2 = a9cVar.flags2;
                    if (j3 == j2) {
                        a9cVar.flags2 = i2 & (-5);
                        a9cVar.effect = 0L;
                        z4 = true;
                    } else {
                        a9cVar.flags2 = i2 | 4;
                        a9cVar.effect = j3;
                        z4 = false;
                    }
                    if (!z5) {
                        h77Var.T.O3(messageObject, h77Var.j(messageObject), h77Var.Q.size() > 1, false, false);
                        h77Var.h0.setSelectedReactionAnimated(z4 ? null : a69Var2);
                        if (h77Var.h0.getReactionsWindow() != null && h77Var.h0.getReactionsWindow().m != null) {
                            wh1 wh1Var = h77Var.h0.getReactionsWindow().m;
                            if (z4) {
                                a69Var2 = null;
                            }
                            wh1Var.setSelectedReaction(a69Var2);
                            h77Var.h0.getReactionsWindow().a.invalidate();
                        }
                    }
                    y67Var.c();
                    if (!z4) {
                        y67Var.n(h77Var.T, 0, false, false);
                    }
                    if (z5) {
                        a9c a9cVar2 = messageObject.k;
                        a9cVar2.effect = j2;
                        if (j2 == 0) {
                            a9cVar2.flags2 &= -5;
                        }
                    }
                    z67 z67Var = h77Var.a0;
                    if (z67Var != null) {
                        z67Var.setEffect(messageObject.k.effect);
                    }
                    h77Var.m(messageObject.k.effect);
                } else {
                    b = 4;
                    if (h77Var.o0 != null) {
                        long j4 = a69Var2.c;
                        if (j4 == h77Var.L) {
                            h77Var.L = 0L;
                            z3 = true;
                            j = 0;
                        } else {
                            h77Var.L = j4;
                            j = j4;
                            z3 = false;
                        }
                        z67 z67Var2 = h77Var.a0;
                        if (z67Var2 != null) {
                            z67Var2.setEffect(j);
                        }
                        h77Var.m(h77Var.L);
                        if (!z5) {
                            sfb b1 = h77Var.L == 0 ? null : rd7.w1(i).b1(h77Var.L);
                            cn cnVar = h77Var.M;
                            if (cnVar != null) {
                                if (h77Var.L == 0 || b1 == null) {
                                    cnVar.i(null, true);
                                } else {
                                    cnVar.i(lw3.g(b1.emoticon), true);
                                }
                            }
                            h77Var.h0.setSelectedReactionAnimated(z3 ? null : a69Var2);
                            if (h77Var.h0.getReactionsWindow() != null && h77Var.h0.getReactionsWindow().m != null) {
                                wh1 wh1Var2 = h77Var.h0.getReactionsWindow().m;
                                if (z3) {
                                    a69Var2 = null;
                                }
                                wh1Var2.setSelectedReaction(a69Var2);
                                h77Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        y67Var.c();
                        if (!z3) {
                            lgc lgcVar = new lgc();
                            long j5 = h77Var.L;
                            lgcVar.effect = j5;
                            if (j5 != 0) {
                                lgcVar.flags2 |= 4;
                            }
                            h77Var.d0.d(null, 0, null, new n57(i, lgcVar, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z5 && eVar != null) {
                    new d41(h77Var.J, h77Var.b).Q(R.raw.star_premium_2, 36, pm.S2(md6.M0(2131754206, null), -1, 2, new qh0(eVar, b), null)).j();
                }
                h77Var.K.invalidate();
            }
        }
    }

    public final void S(fw6 fw6Var) {
        if (fw6Var == null) {
            ld6.l("callback must not be null");
        } else {
            if (!((Set) this.c).remove(fw6Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(fw6Var);
            } finally {
                fw6Var.f(null);
            }
        }
    }

    @Override // ib9
    public final void V() {
        ue8 ue8Var = (ue8) this.c;
        if (ue8Var.O0) {
            ue8Var.O0 = false;
        } else {
            ue8Var.X0.b(1);
            ue8Var.s((x11) x11.a.get(0));
        }
    }

    @Override // mc6
    public final void a(String str) {
        nc6 nc6Var = (nc6) this.b;
        if (str != null) {
            nc6Var.a(str, true);
            return;
        }
        nc6Var.n = true;
        if (nc6Var.r) {
            pm.r(nc6Var);
        }
        nc6Var.r = false;
        ((pc6) this.c).c(null);
    }

    @Override // n59
    public final boolean a0() {
        return true;
    }

    @Override // ib9
    public final void a1() {
        ue8 ue8Var = (ue8) this.c;
        ue8Var.j0.a.o();
        ue8Var.P0.setViewHidden(false);
    }

    @Override // mc6
    public final void b(String str) {
        ((nc6) this.b).a(str, false);
    }

    @Override // n59
    public final boolean b0() {
        return false;
    }

    public final t98 c() {
        t98 t98Var = new t98();
        t98Var.a = (String) this.b;
        t98Var.b = (IconCompat) this.c;
        t98Var.c = null;
        t98Var.d = null;
        t98Var.e = false;
        t98Var.f = false;
        return t98Var;
    }

    public final void e(sp4 sp4Var, boolean z) {
        sp4 sp4Var2 = ((uq4) this.b).y;
        if (sp4Var2 != null) {
            sp4Var2.p().o.e(sp4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                o7f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // n59
    public final boolean e1() {
        return false;
    }

    @Override // f25
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        jn8 jn8Var = premiumPreviewFragment.q0;
        if (premiumPreviewFragment.l0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(eve.U6));
            canvas.drawRect(f, f2, f3, f4, paint);
        } else {
            jn8Var.d(0, (-premiumPreviewFragment.h0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.f0, 0, premiumPreviewFragment.h0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.h0.getMeasuredHeight());
            canvas.drawRect(f, f2, f3, f4, jn8Var.f);
        }
    }

    public final void g(sp4 sp4Var, boolean z) {
        uq4 uq4Var = (uq4) this.b;
        Context context = uq4Var.w.b;
        sp4 sp4Var2 = uq4Var.y;
        if (sp4Var2 != null) {
            sp4Var2.p().o.g(sp4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                o7f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // ny8
    public final Object get() {
        return new ug7((Context) ((kg4) this.b).a, (qg2) ((f13) this.c).get());
    }

    public final void h(sp4 sp4Var, boolean z) {
        sp4 sp4Var2 = ((uq4) this.b).y;
        if (sp4Var2 != null) {
            sp4Var2.p().o.h(sp4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                o7f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // ib9
    public final boolean h0() {
        ue8 ue8Var = (ue8) this.c;
        boolean z = ue8Var.w0 == null;
        if (!z) {
            ue8Var.n0(null, true);
        }
        return z;
    }

    @Override // mu3
    public final void i() {
        ((eu3) this.c).b(((ou3) this.b).getText());
    }

    @Override // v18
    public final Object j(Uri uri, t63 t63Var) {
        zg4 zg4Var = (zg4) ((v18) this.b).j(uri, t63Var);
        List list = (List) this.c;
        return (list == null || list.isEmpty()) ? zg4Var : (zg4) zg4Var.a(list);
    }

    public final void k(sp4 sp4Var, boolean z) {
        sp4 sp4Var2 = ((uq4) this.b).y;
        if (sp4Var2 != null) {
            sp4Var2.p().o.k(sp4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                o7f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void l(sp4 sp4Var, boolean z) {
        sp4 sp4Var2 = ((uq4) this.b).y;
        if (sp4Var2 != null) {
            sp4Var2.p().o.l(sp4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                o7f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void m(sp4 sp4Var, boolean z) {
        sp4 sp4Var2 = ((uq4) this.b).y;
        if (sp4Var2 != null) {
            sp4Var2.p().o.m(sp4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                o7f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void n(sp4 sp4Var, boolean z) {
        uq4 uq4Var = (uq4) this.b;
        Context context = uq4Var.w.b;
        sp4 sp4Var2 = uq4Var.y;
        if (sp4Var2 != null) {
            sp4Var2.p().o.n(sp4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                o7f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void o(sp4 sp4Var, boolean z) {
        sp4 sp4Var2 = ((uq4) this.b).y;
        if (sp4Var2 != null) {
            sp4Var2.p().o.o(sp4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                o7f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a1, code lost:
    
        if (r11 != r3) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0090  */
    @Override // zm4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(an4 an4Var, iw2 iw2Var) {
        gn4 gn4Var;
        int i;
        Throwable th;
        mn4 mn4Var;
        int i2;
        jn4 jn4Var;
        byte b = this.a;
        egf egfVar = egf.a;
        Object obj = dx2.a;
        switch (b) {
            case 9:
                if (iw2Var instanceof gn4) {
                    gn4Var = (gn4) iw2Var;
                    int i3 = gn4Var.b;
                    if ((i3 & TLObject.FLAG_31) != 0) {
                        gn4Var.b = i3 - TLObject.FLAG_31;
                        Object obj2 = gn4Var.a;
                        i = gn4Var.b;
                        if (i != 0) {
                            d8i.b(obj2);
                            zm4 zm4Var = (zm4) this.b;
                            gn4Var.d = this;
                            gn4Var.e = an4Var;
                            gn4Var.b = 1;
                            obj2 = uxh.a(zm4Var, an4Var, gn4Var);
                            break;
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    d8i.b(obj2);
                                    return egfVar;
                                }
                                fce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            an4Var = gn4Var.e;
                            this = gn4Var.d;
                            d8i.b(obj2);
                        }
                        th = (Throwable) obj2;
                        if (th != null) {
                            return egfVar;
                        }
                        lha lhaVar = (lha) this.c;
                        gn4Var.d = null;
                        gn4Var.e = null;
                        gn4Var.b = 2;
                        if (lhaVar.a(an4Var, th, gn4Var) != obj) {
                            return egfVar;
                        }
                        return obj;
                    }
                }
                gn4Var = new gn4(this, iw2Var);
                Object obj22 = gn4Var.a;
                i = gn4Var.b;
                if (i != 0) {
                }
                th = (Throwable) obj22;
                if (th != null) {
                }
            default:
                if (iw2Var instanceof mn4) {
                    mn4Var = (mn4) iw2Var;
                    int i4 = mn4Var.b;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        mn4Var.b = i4 - TLObject.FLAG_31;
                        Object obj3 = mn4Var.a;
                        i2 = mn4Var.b;
                        if (i2 != 0) {
                            d8i.b(obj3);
                            nf3 nf3Var = (nf3) this.b;
                            jn4 jn4Var2 = new jn4((d73) this.c, an4Var);
                            try {
                                mn4Var.d = jn4Var2;
                                mn4Var.b = 1;
                                return nf3Var.q(jn4Var2, mn4Var) == obj ? obj : egfVar;
                            } catch (i1 e) {
                                e = e;
                                jn4Var = jn4Var2;
                            }
                        } else {
                            if (i2 != 1) {
                                fce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            jn4Var = mn4Var.d;
                            try {
                                d8i.b(obj3);
                                return egfVar;
                            } catch (i1 e2) {
                                e = e2;
                            }
                        }
                        if (e.a != jn4Var) {
                            return egfVar;
                        }
                        throw e;
                    }
                }
                mn4Var = new mn4(this, iw2Var);
                Object obj32 = mn4Var.a;
                i2 = mn4Var.b;
                if (i2 != 0) {
                }
                if (e.a != jn4Var) {
                }
        }
    }

    public final void r(sp4 sp4Var, boolean z) {
        sp4 sp4Var2 = ((uq4) this.b).y;
        if (sp4Var2 != null) {
            sp4Var2.p().o.r(sp4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                o7f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // r66
    public final void s() {
        ((ul6) ((st) this.c).e).s0();
    }

    public final void t(sp4 sp4Var, Bundle bundle, boolean z) {
        sp4 sp4Var2 = ((uq4) this.b).y;
        if (sp4Var2 != null) {
            sp4Var2.p().o.t(sp4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                o7f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void u(sp4 sp4Var, boolean z) {
        sp4 sp4Var2 = ((uq4) this.b).y;
        if (sp4Var2 != null) {
            sp4Var2.p().o.u(sp4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                o7f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // ib9
    public final void u1() {
        ue8 ue8Var = (ue8) this.c;
        if (ue8Var.w0 != null) {
            ue8Var.n0(null, true);
        }
        ue8Var.P0.setViewHidden(true);
    }

    public final void v(sp4 sp4Var, boolean z) {
        sp4 sp4Var2 = ((uq4) this.b).y;
        if (sp4Var2 != null) {
            sp4Var2.p().o.v(sp4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                o7f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void w(sp4 sp4Var, boolean z) {
        sp4 sp4Var2 = ((uq4) this.b).y;
        if (sp4Var2 != null) {
            sp4Var2.p().o.w(sp4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                o7f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final byte[] x(t44 t44Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(t44Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(t44Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(t44Var.c);
            dataOutputStream.writeLong(t44Var.d);
            dataOutputStream.write(t44Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            o7f.i(e);
            return null;
        }
    }

    public final jq6 y() {
        MediaController.TransportControls transportControls = ((a) this.b).a.getTransportControls();
        int i = Build.VERSION.SDK_INT;
        return i >= 29 ? new lq6(transportControls) : i >= 24 ? new kq6(transportControls) : new jq6(transportControls);
    }

    @Override // n59
    public final void D0() {
    }

    @Override // r66
    public final void Q() {
    }

    @Override // r66
    public final void p() {
    }

    @Override // a68
    public final void z() {
    }

    @Override // a68
    public final void D(oed oedVar) {
    }

    @Override // a68
    public final void Z(nje njeVar) {
    }

    public /* synthetic */ cu3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ cu3(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public cu3(uq4 uq4Var) {
        this.a = (byte) 11;
        this.b = uq4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public cu3(String str) {
        this.a = (byte) 6;
        this.c = null;
        this.b = str;
    }

    public cu3(Set set) {
        this.a = (byte) 1;
        d7i.q(!set.isEmpty());
        d7i.p("trackTypes must only contain TRACK_TYPE_AUDIO and/or TRACK_TYPE_VIDEO.", jv3.e.containsAll(set));
        this.c = jq5.q(set);
        this.b = new vp5(4);
    }

    public cu3(List list) {
        this.a = (byte) 1;
        int i = jq5.c;
        this.c = new yka(-2);
        vp5 vp5Var = new vp5(4);
        vp5Var.d(list);
        this.b = vp5Var;
    }

    public /* synthetic */ cu3(byte b, boolean z) {
        this.a = b;
    }

    public cu3(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.a = (byte) 18;
        if (mediaSessionCompat$Token != null) {
            this.c = DesugarCollections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.b = new hq6(context, mediaSessionCompat$Token);
                return;
            } else {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            }
        }
        ld6.l("sessionToken must not be null");
        throw null;
    }

    public cu3(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 29;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    public cu3(py3 py3Var) {
        this.a = (byte) 2;
        this.c = py3Var;
    }

    public cu3(d24 d24Var) {
        this.a = (byte) 3;
        this.c = d24Var;
        this.b = new ArrayList();
    }

    @Override // n59
    public final void z0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
