// default package

import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_startScheduledGroupCall;
import org.telegram.tlgen.TLMethod_phone_toggleGroupCallStartSubscription;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fj5 implements View.OnClickListener {
    public final x04 a = new x04(this, (byte) 13);
    public final /* synthetic */ ul5 b;

    public fj5(ul5 ul5Var) {
        this.b = ul5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        ts5 ts5Var;
        int i;
        ul5 ul5Var = this.b;
        dj5 dj5Var = ul5Var.v1;
        i8d i8dVar = ul5Var.u1;
        k5 k5Var = ul5Var.m1;
        vi9 vi9Var = ul5Var.D2;
        if (ul5Var.S2 == null || (b = ul5Var.y3) == 3) {
            return;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (b == 5) {
            if (ul5Var.z3) {
                return;
            }
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            ul5Var.z3 = true;
            TLMethod_phone_startScheduledGroupCall tLMethod_phone_startScheduledGroupCall = new TLMethod_phone_startScheduledGroupCall();
            dh2 dh2Var = ul5Var.S2;
            tLMethod_phone_startScheduledGroupCall.call = dh2Var.h(dh2Var.a);
            ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_startScheduledGroupCall, new RequestDelegate(this) { // from class: ej5
                public final /* synthetic */ fj5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b2;
                    fj5 fj5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                cq7.w1(fj5Var.b.m1.a).e4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                cq7.w1(fj5Var.b.m1.a).e4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (b == 7 || b == 6) {
            if (b == 6 && (ts5Var = ul5Var.f2) != null) {
                ts5Var.a();
            }
            TLMethod_phone_toggleGroupCallStartSubscription tLMethod_phone_toggleGroupCallStartSubscription = new TLMethod_phone_toggleGroupCallStartSubscription();
            dh2 dh2Var2 = ul5Var.S2;
            tLMethod_phone_toggleGroupCallStartSubscription.call = dh2Var2.h(dh2Var2.a);
            TLRPC.GroupCall groupCall = ul5Var.S2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            tLMethod_phone_toggleGroupCallStartSubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_toggleGroupCallStartSubscription, new RequestDelegate(this) { // from class: ej5
                public final /* synthetic */ fj5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b3;
                    fj5 fj5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                cq7.w1(fj5Var.b.m1.a).e4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                cq7.w1(fj5Var.b.m1.a).e4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            ul5Var.D1(ul5Var.S2.b.schedule_start_subscribed ? 7 : 6, true);
            return;
        }
        if (VoIPService.getSharedInstance() == null || (i = ul5Var.L3) == 1 || i == 2 || i == 6 || i == 5) {
            return;
        }
        byte b4 = ul5Var.y3;
        if (b4 != 2 && b4 != 4) {
            try {
                if (b4 != 0) {
                    ul5Var.D1(0, true);
                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                    i8dVar.performHapticFeedback(3, 2);
                    return;
                }
                LaunchActivity launchActivity = ul5Var.a2;
                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    zif.c(R.raw.permission_request_microphone, 2131742728, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new zo0((byte) 15));
                    return;
                }
                ul5Var.D1(1, true);
                VoIPService.getSharedInstance().setMicMute(false, false, true);
                i8dVar.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        if (ul5Var.c1() || ul5Var.E2) {
            return;
        }
        ul5Var.E2 = true;
        cn.D3(i8dVar.getTextView());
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
        vi9Var.L(b5);
        vi9Var.O(b5 - 1, this.a);
        dj5Var.setAnimation(vi9Var);
        vi9Var.I(b2);
        dj5Var.d();
        if (ul5Var.y3 == 2) {
            long F1 = qh7.F1(((TLRPC.GroupCallParticipant) ul5Var.S2.d.f(qh7.F1(ul5Var.t2))).peer);
            VoIPService.getSharedInstance().editCallMember(im3.D(F1) ? cq7.w1(k5Var.a).b2(Long.valueOf(F1)) : cq7.w1(k5Var.a).O0(Long.valueOf(-F1)), null, null, null, Boolean.TRUE, null);
            ul5Var.D1(4, true);
        }
    }
}
