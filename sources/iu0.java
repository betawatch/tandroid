// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class iu0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final whc c;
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
        ewb ewbVar;
        y35 y35Var;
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
        ewbVar = ((e) ju0Var).resourceProvider;
        whc whcVar = new whc(context, i2, classGuid, true, cVar, mh0Var, null, ewbVar);
        this.c = whcVar;
        whcVar.z1(am.M(12.0f), am.M(16.0f), false);
        whcVar.h3.r = false;
        whcVar.setCaptureSectionsDecoratorAllowed(true);
        whcVar.setClipToPadding(false);
        whcVar.setOverScrollMode(0);
        addView(whcVar, b1f.c(-1.0f, -1));
        y35Var = ((e) ju0Var).glassEngine;
        y35Var.b(whcVar);
        whcVar.j(new y(this, (byte) 8));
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
        tL_payments_getStarsTransactions.peer = li7.s1(i).j1(ju0Var.b);
        String str = this.d;
        tL_payments_getStarsTransactions.offset = str;
        tL_payments_getStarsTransactions.limit = 20;
        this.c.h3.O(false);
        i2 = ((e) ju0Var).currentAccount;
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsTransactions, new jm(this, str, (byte) 6));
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
