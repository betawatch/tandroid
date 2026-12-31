// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fu0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final pgf c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final ct0 n;
    public final /* synthetic */ gu0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu0(gu0 gu0Var, Context context, int i) {
        super(context);
        int i2;
        wue wueVar;
        j35 j35Var;
        this.r = gu0Var;
        this.b = new ArrayList();
        this.d = "";
        this.n = new ct0(this, (byte) 3);
        this.a = i;
        setClipChildren(false);
        setClipToPadding(false);
        i2 = ((e) gu0Var).currentAccount;
        int classGuid = gu0Var.getClassGuid();
        d dVar = new d(this, (byte) 18);
        uf0 uf0Var = new uf0(this, (byte) 15);
        wueVar = ((e) gu0Var).resourceProvider;
        pgf pgfVar = new pgf(context, i2, classGuid, true, dVar, uf0Var, null, wueVar);
        this.c = pgfVar;
        pgfVar.A1(pm.M(12.0f), pm.M(16.0f), false);
        pgfVar.j3.r = false;
        pgfVar.setCaptureSectionsDecoratorAllowed(true);
        pgfVar.setClipToPadding(false);
        pgfVar.setOverScrollMode(0);
        addView(pgfVar, g2i.c(-1.0f, -1));
        j35Var = ((e) gu0Var).glassEngine;
        j35Var.b(pgfVar);
        pgfVar.l(new x(this, (byte) 9));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        gu0 gu0Var = this.r;
        if (gu0Var.S || this.e || this.f || this.h) {
            return;
        }
        this.e = true;
        lie lieVar = new lie();
        lieVar.ton = true;
        int i4 = this.a;
        lieVar.inbound = i4 == 1;
        lieVar.outbound = i4 == 2;
        i = ((e) gu0Var).currentAccount;
        lieVar.peer = gg7.w1(i).n1(gu0Var.b);
        String str = this.d;
        lieVar.offset = str;
        lieVar.limit = 20;
        this.c.j3.O(false);
        i2 = ((e) gu0Var).currentAccount;
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(lieVar, new ym(this, str, (byte) 6));
        i3 = ((e) gu0Var).currentAccount;
        ConnectionsManager.getInstance(i3).bindRequestToGuid(sendRequest, gu0Var.getClassGuid());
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
