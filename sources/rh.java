// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rh(int i, b61 b61Var, ly0 ly0Var, long j) {
        this.b = i;
        this.d = b61Var;
        this.e = ly0Var;
        this.c = j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.e;
        FrameLayout frameLayout = this.d;
        switch (b) {
            case 0:
                TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
                createconferencecall.random_id = Utilities.b.nextInt();
                int i = this.b;
                ConnectionsManager.getInstance(i).sendRequest(createconferencecall, new og(i, (b61) frameLayout, (ly0) obj, this.c));
                break;
            default:
                kk1 kk1Var = (kk1) frameLayout;
                Activity activity = (Activity) obj;
                if (view.isEnabled()) {
                    b61 b61Var = kk1Var.J0;
                    if (!b61Var.R) {
                        b61Var.setLoading(true);
                        TLRPC.TL_payments_getStarsRevenueAdsAccountUrl tL_payments_getStarsRevenueAdsAccountUrl = new TLRPC.TL_payments_getStarsRevenueAdsAccountUrl();
                        int i2 = this.b;
                        tL_payments_getStarsRevenueAdsAccountUrl.peer = ah7.s1(i2).j1(this.c);
                        ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsRevenueAdsAccountUrl, new yl(kk1Var, activity, (byte) 12));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rh(kk1 kk1Var, int i, long j, Activity activity) {
        this.d = kk1Var;
        this.b = i;
        this.c = j;
        this.e = activity;
    }
}
