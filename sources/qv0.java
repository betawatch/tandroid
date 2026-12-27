// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qv0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final qce c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final lu0 n;
    public final /* synthetic */ rv0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv0(rv0 rv0Var, Context context, int i) {
        super(context);
        int i2;
        bqd bqdVar;
        da5 da5Var;
        this.r = rv0Var;
        this.b = new ArrayList();
        this.d = "";
        this.n = new lu0(this, (byte) 3);
        this.a = i;
        setClipChildren(false);
        setClipToPadding(false);
        i2 = ((e) rv0Var).currentAccount;
        int classGuid = rv0Var.getClassGuid();
        d dVar = new d(this, (byte) 18);
        tg0 tg0Var = new tg0(this, (byte) 15);
        bqdVar = ((e) rv0Var).resourceProvider;
        qce qceVar = new qce(context, i2, classGuid, true, dVar, tg0Var, null, bqdVar);
        this.c = qceVar;
        qceVar.A1(an.M(12.0f), an.M(16.0f), false);
        qceVar.j3.r = false;
        qceVar.setCaptureSectionsDecoratorAllowed(true);
        qceVar.setClipToPadding(false);
        qceVar.setOverScrollMode(0);
        addView(qceVar, hyg.c(-1.0f, -1));
        da5Var = ((e) rv0Var).glassEngine;
        da5Var.b(qceVar);
        qceVar.l(new x(this, (byte) 9));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        rv0 rv0Var = this.r;
        if (rv0Var.S || this.e || this.f || this.h) {
            return;
        }
        this.e = true;
        fdd fddVar = new fdd();
        fddVar.ton = true;
        int i4 = this.a;
        fddVar.inbound = i4 == 1;
        fddVar.outbound = i4 == 2;
        i = ((e) rv0Var).currentAccount;
        fddVar.peer = wp7.w1(i).n1(rv0Var.b);
        String str = this.d;
        fddVar.offset = str;
        fddVar.limit = 20;
        this.c.j3.O(false);
        i2 = ((e) rv0Var).currentAccount;
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(fddVar, new jn(this, str, (byte) 6));
        i3 = ((e) rv0Var).currentAccount;
        ConnectionsManager.getInstance(i3).bindRequestToGuid(sendRequest, rv0Var.getClassGuid());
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
