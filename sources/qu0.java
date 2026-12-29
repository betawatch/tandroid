// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qu0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final l8f c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final nt0 n;
    public final /* synthetic */ ru0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu0(ru0 ru0Var, Context context, int i) {
        super(context);
        int i2;
        ule uleVar;
        d65 d65Var;
        this.r = ru0Var;
        this.b = new ArrayList();
        this.d = "";
        this.n = new nt0(this, (byte) 3);
        this.a = i;
        setClipChildren(false);
        setClipToPadding(false);
        i2 = ((e) ru0Var).currentAccount;
        int classGuid = ru0Var.getClassGuid();
        d dVar = new d(this, (byte) 18);
        ag0 ag0Var = new ag0(this, (byte) 15);
        uleVar = ((e) ru0Var).resourceProvider;
        l8f l8fVar = new l8f(context, i2, classGuid, true, dVar, ag0Var, null, uleVar);
        this.c = l8fVar;
        l8fVar.A1(nm.M(12.0f), nm.M(16.0f), false);
        l8fVar.j3.r = false;
        l8fVar.setCaptureSectionsDecoratorAllowed(true);
        l8fVar.setClipToPadding(false);
        l8fVar.setOverScrollMode(0);
        addView(l8fVar, euh.c(-1.0f, -1));
        d65Var = ((e) ru0Var).glassEngine;
        d65Var.b(l8fVar);
        l8fVar.l(new x(this, (byte) 9));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        ru0 ru0Var = this.r;
        if (ru0Var.S || this.e || this.f || this.h) {
            return;
        }
        this.e = true;
        k9e k9eVar = new k9e();
        k9eVar.ton = true;
        int i4 = this.a;
        k9eVar.inbound = i4 == 1;
        k9eVar.outbound = i4 == 2;
        i = ((e) ru0Var).currentAccount;
        k9eVar.peer = mk7.w1(i).n1(ru0Var.b);
        String str = this.d;
        k9eVar.offset = str;
        k9eVar.limit = 20;
        this.c.j3.O(false);
        i2 = ((e) ru0Var).currentAccount;
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(k9eVar, new wm(this, str, (byte) 6));
        i3 = ((e) ru0Var).currentAccount;
        ConnectionsManager.getInstance(i3).bindRequestToGuid(sendRequest, ru0Var.getClassGuid());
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
