// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class du0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final mhc c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final ys0 n;
    public final /* synthetic */ eu0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public du0(eu0 eu0Var, Context context, int i) {
        super(context);
        int i2;
        nvb nvbVar;
        t25 t25Var;
        this.r = eu0Var;
        this.b = new ArrayList();
        this.d = "";
        this.n = new ys0(this, (byte) 1);
        this.a = i;
        setClipChildren(false);
        setClipToPadding(false);
        i2 = ((e) eu0Var).currentAccount;
        int classGuid = eu0Var.getClassGuid();
        c cVar = new c(this, (byte) 18);
        wh0 wh0Var = new wh0(this, (byte) 12);
        nvbVar = ((e) eu0Var).resourceProvider;
        mhc mhcVar = new mhc(context, i2, classGuid, true, cVar, wh0Var, null, nvbVar);
        this.c = mhcVar;
        mhcVar.z1(ul.M(12.0f), ul.M(16.0f), false);
        mhcVar.h3.r = false;
        mhcVar.setCaptureSectionsDecoratorAllowed(true);
        mhcVar.setClipToPadding(false);
        mhcVar.setOverScrollMode(0);
        addView(mhcVar, n0f.c(-1.0f, -1));
        t25Var = ((e) eu0Var).glassEngine;
        t25Var.b(mhcVar);
        mhcVar.j(new y(this, (byte) 8));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        eu0 eu0Var = this.r;
        if (eu0Var.P || this.e || this.f || this.h) {
            return;
        }
        this.e = true;
        TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
        tL_payments_getStarsTransactions.ton = true;
        int i4 = this.a;
        tL_payments_getStarsTransactions.inbound = i4 == 1;
        tL_payments_getStarsTransactions.outbound = i4 == 2;
        i = ((e) eu0Var).currentAccount;
        tL_payments_getStarsTransactions.peer = qh7.s1(i).j1(eu0Var.b);
        String str = this.d;
        tL_payments_getStarsTransactions.offset = str;
        tL_payments_getStarsTransactions.limit = 20;
        this.c.h3.O(false);
        i2 = ((e) eu0Var).currentAccount;
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsTransactions, new dm(this, str, (byte) 6));
        i3 = ((e) eu0Var).currentAccount;
        ConnectionsManager.getInstance(i3).bindRequestToGuid(sendRequest, eu0Var.getClassGuid());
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
