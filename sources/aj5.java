// default package

import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class aj5 implements View.OnClickListener {
    public final u04 a = new u04(this, (byte) 13);
    public final /* synthetic */ pl5 b;

    public aj5(pl5 pl5Var) {
        this.b = pl5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        os5 os5Var;
        int i;
        pl5 pl5Var = this.b;
        yi5 yi5Var = pl5Var.v1;
        ate ateVar = pl5Var.u1;
        k5 k5Var = pl5Var.m1;
        qj9 qj9Var = pl5Var.D2;
        if (pl5Var.S2 == null || (b = pl5Var.y3) == 3) {
            return;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (b == 5) {
            if (pl5Var.z3) {
                return;
            }
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            pl5Var.z3 = true;
            ygd ygdVar = new ygd();
            wg2 wg2Var = pl5Var.S2;
            ygdVar.call = wg2Var.h(wg2Var.a);
            ConnectionsManager.getInstance(k5Var.a).sendRequest(ygdVar, new RequestDelegate(this) { // from class: zi5
                public final /* synthetic */ aj5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b2;
                    aj5 aj5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                kq7.w1(aj5Var.b.m1.a).f4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                kq7.w1(aj5Var.b.m1.a).f4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (b == 7 || b == 6) {
            if (b == 6 && (os5Var = pl5Var.f2) != null) {
                os5Var.a();
            }
            bhd bhdVar = new bhd();
            wg2 wg2Var2 = pl5Var.S2;
            bhdVar.call = wg2Var2.h(wg2Var2.a);
            TLRPC.GroupCall groupCall = pl5Var.S2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            bhdVar.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(bhdVar, new RequestDelegate(this) { // from class: zi5
                public final /* synthetic */ aj5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b3;
                    aj5 aj5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                kq7.w1(aj5Var.b.m1.a).f4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                kq7.w1(aj5Var.b.m1.a).f4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            pl5Var.D1(pl5Var.S2.b.schedule_start_subscribed ? 7 : 6, true);
            return;
        }
        if (VoIPService.getSharedInstance() == null || (i = pl5Var.L3) == 1 || i == 2 || i == 6 || i == 5) {
            return;
        }
        byte b4 = pl5Var.y3;
        if (b4 != 2 && b4 != 4) {
            try {
                if (b4 != 0) {
                    pl5Var.D1(0, true);
                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                    ateVar.performHapticFeedback(3, 2);
                    return;
                }
                LaunchActivity launchActivity = pl5Var.a2;
                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    o3h.c(R.raw.permission_request_microphone, 2131742728, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new wo0((byte) 15));
                    return;
                }
                pl5Var.D1(1, true);
                VoIPService.getSharedInstance().setMicMute(false, false, true);
                ateVar.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        if (pl5Var.c1() || pl5Var.E2) {
            return;
        }
        pl5Var.E2 = true;
        an.E3(ateVar.getTextView());
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused3) {
        }
        int nextInt = Utilities.b.nextInt(100);
        byte b5 = 120;
        if (nextInt >= 32) {
            b2 = 240;
            if (nextInt >= 64) {
                b5 = 420;
                if (nextInt >= 97) {
                    b2 = 540;
                    if (nextInt != 98) {
                        b5 = 720;
                    }
                }
            }
            byte b6 = b2;
            b2 = b5;
            b5 = b6;
        }
        qj9Var.L(b5);
        qj9Var.O(b5 - 1, this.a);
        yi5Var.setAnimation(qj9Var);
        qj9Var.I(b2);
        yi5Var.d();
        if (pl5Var.y3 == 2) {
            long F1 = vh7.F1(((TLRPC.GroupCallParticipant) pl5Var.S2.d.f(vh7.F1(pl5Var.t2))).peer);
            VoIPService.getSharedInstance().editCallMember(dm3.D(F1) ? kq7.w1(k5Var.a).b2(Long.valueOf(F1)) : kq7.w1(k5Var.a).O0(Long.valueOf(-F1)), null, null, null, Boolean.TRUE, null);
            pl5Var.D1(4, true);
        }
    }
}
