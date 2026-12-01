// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class lt0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final vec c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final gs0 n;
    public final /* synthetic */ mt0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt0(mt0 mt0Var, Context context, int i) {
        super(context);
        int i2;
        atb atbVar;
        j15 j15Var;
        this.r = mt0Var;
        this.b = new ArrayList();
        this.d = "";
        this.n = new gs0(this, (byte) 1);
        this.a = i;
        setClipChildren(false);
        setClipToPadding(false);
        i2 = ((e) mt0Var).currentAccount;
        int classGuid = mt0Var.getClassGuid();
        c cVar = new c(this, (byte) 18);
        ng0 ng0Var = new ng0(this, (byte) 13);
        atbVar = ((e) mt0Var).resourceProvider;
        vec vecVar = new vec(context, i2, classGuid, true, cVar, ng0Var, null, atbVar);
        this.c = vecVar;
        vecVar.y1(gl.M(12.0f), gl.M(16.0f), false);
        vecVar.g3.r = false;
        vecVar.setCaptureSectionsDecoratorAllowed(true);
        vecVar.setClipToPadding(false);
        vecVar.setOverScrollMode(0);
        addView(vecVar, vxe.c(-1.0f, -1));
        j15Var = ((e) mt0Var).glassEngine;
        j15Var.b(vecVar);
        vecVar.j(new y(this, (byte) 8));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        mt0 mt0Var = this.r;
        if (mt0Var.P || this.e || this.f || this.h) {
            return;
        }
        this.e = true;
        TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
        tL_payments_getStarsTransactions.ton = true;
        int i4 = this.a;
        tL_payments_getStarsTransactions.inbound = i4 == 1;
        tL_payments_getStarsTransactions.outbound = i4 == 2;
        i = ((e) mt0Var).currentAccount;
        tL_payments_getStarsTransactions.peer = fg7.s1(i).j1(mt0Var.b);
        String str = this.d;
        tL_payments_getStarsTransactions.offset = str;
        tL_payments_getStarsTransactions.limit = 20;
        this.c.g3.O(false);
        i2 = ((e) mt0Var).currentAccount;
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsTransactions, new pl(this, str, (byte) 6));
        i3 = ((e) mt0Var).currentAccount;
        ConnectionsManager.getInstance(i3).bindRequestToGuid(sendRequest, mt0Var.getClassGuid());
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
