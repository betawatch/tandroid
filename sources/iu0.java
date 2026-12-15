// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class iu0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final pjc c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final ct0 n;
    public final /* synthetic */ ju0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iu0(ju0 ju0Var, Context context, int i) {
        super(context);
        int i2;
        rxb rxbVar;
        j45 j45Var;
        this.r = ju0Var;
        this.b = new ArrayList();
        this.d = "";
        this.n = new ct0(this, (byte) 2);
        this.a = i;
        setClipChildren(false);
        setClipToPadding(false);
        i2 = ((e) ju0Var).currentAccount;
        int classGuid = ju0Var.getClassGuid();
        c cVar = new c(this, (byte) 18);
        mh0 mh0Var = new mh0(this, (byte) 13);
        rxbVar = ((e) ju0Var).resourceProvider;
        pjc pjcVar = new pjc(context, i2, classGuid, true, cVar, mh0Var, null, rxbVar);
        this.c = pjcVar;
        pjcVar.z1(bm.M(12.0f), bm.M(16.0f), false);
        pjcVar.h3.r = false;
        pjcVar.setCaptureSectionsDecoratorAllowed(true);
        pjcVar.setClipToPadding(false);
        pjcVar.setOverScrollMode(0);
        addView(pjcVar, x2f.c(-1.0f, -1));
        j45Var = ((e) ju0Var).glassEngine;
        j45Var.b(pjcVar);
        pjcVar.k(new y(this, (byte) 8));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        ju0 ju0Var = this.r;
        if (ju0Var.P || this.e || this.f || this.h) {
            return;
        }
        this.e = true;
        TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
        tL_payments_getStarsTransactions.ton = true;
        int i4 = this.a;
        tL_payments_getStarsTransactions.inbound = i4 == 1;
        tL_payments_getStarsTransactions.outbound = i4 == 2;
        i = ((e) ju0Var).currentAccount;
        tL_payments_getStarsTransactions.peer = ij7.s1(i).j1(ju0Var.b);
        String str = this.d;
        tL_payments_getStarsTransactions.offset = str;
        tL_payments_getStarsTransactions.limit = 20;
        this.c.h3.O(false);
        i2 = ((e) ju0Var).currentAccount;
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsTransactions, new km(this, str, (byte) 6));
        i3 = ((e) ju0Var).currentAccount;
        ConnectionsManager.getInstance(i3).bindRequestToGuid(sendRequest, ju0Var.getClassGuid());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(this.n);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.n);
        super.onDetachedFromWindow();
    }
}
