// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cu0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final ogf c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final zs0 n;
    public final /* synthetic */ du0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu0(du0 du0Var, Context context, int i) {
        super(context);
        int i2;
        ave aveVar;
        n15 n15Var;
        this.r = du0Var;
        this.b = new ArrayList();
        this.d = "";
        this.n = new zs0(this, (byte) 3);
        this.a = i;
        setClipChildren(false);
        setClipToPadding(false);
        i2 = ((e) du0Var).currentAccount;
        int classGuid = du0Var.getClassGuid();
        d dVar = new d(this, (byte) 18);
        tf0 tf0Var = new tf0(this, (byte) 15);
        aveVar = ((e) du0Var).resourceProvider;
        ogf ogfVar = new ogf(context, i2, classGuid, true, dVar, tf0Var, null, aveVar);
        this.c = ogfVar;
        ogfVar.A1(pm.M(12.0f), pm.M(16.0f), false);
        ogfVar.j3.r = false;
        ogfVar.setCaptureSectionsDecoratorAllowed(true);
        ogfVar.setClipToPadding(false);
        ogfVar.setOverScrollMode(0);
        addView(ogfVar, f2i.c(-1.0f, -1));
        n15Var = ((e) du0Var).glassEngine;
        n15Var.b(ogfVar);
        ogfVar.l(new x(this, (byte) 9));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        du0 du0Var = this.r;
        if (du0Var.S || this.e || this.f || this.h) {
            return;
        }
        this.e = true;
        tie tieVar = new tie();
        tieVar.ton = true;
        int i4 = this.a;
        tieVar.inbound = i4 == 1;
        tieVar.outbound = i4 == 2;
        i = ((e) du0Var).currentAccount;
        tieVar.peer = rd7.w1(i).n1(du0Var.b);
        String str = this.d;
        tieVar.offset = str;
        tieVar.limit = 20;
        this.c.j3.O(false);
        i2 = ((e) du0Var).currentAccount;
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tieVar, new ym(this, str, (byte) 6));
        i3 = ((e) du0Var).currentAccount;
        ConnectionsManager.getInstance(i3).bindRequestToGuid(sendRequest, du0Var.getClassGuid());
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
