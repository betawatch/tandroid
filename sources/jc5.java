// default package

import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jc5 implements View.OnClickListener {
    public final ow3 a = new ow3(this, (byte) 13);
    public final /* synthetic */ xe5 b;

    public jc5(xe5 xe5Var) {
        this.b = xe5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        yl5 yl5Var;
        int i;
        xe5 xe5Var = this.b;
        hc5 hc5Var = xe5Var.s1;
        suc sucVar = xe5Var.r1;
        k5 k5Var = xe5Var.j1;
        z99 z99Var = xe5Var.A2;
        if (xe5Var.P2 == null || (b = xe5Var.v3) == 3) {
            return;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (b == 5) {
            if (xe5Var.w3) {
                return;
            }
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            xe5Var.w3 = true;
            TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
            te2 te2Var = xe5Var.P2;
            startscheduledgroupcall.call = te2Var.h(te2Var.a);
            ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) { // from class: ic5
                public final /* synthetic */ jc5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b2;
                    jc5 jc5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                li7.s1(jc5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                li7.s1(jc5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (b == 7 || b == 6) {
            if (b == 6 && (yl5Var = xe5Var.c2) != null) {
                yl5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            te2 te2Var2 = xe5Var.P2;
            togglegroupcallstartsubscription.call = te2Var2.h(te2Var2.a);
            TLRPC.GroupCall groupCall = xe5Var.P2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) { // from class: ic5
                public final /* synthetic */ jc5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b3;
                    jc5 jc5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                li7.s1(jc5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                li7.s1(jc5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            xe5Var.C1(xe5Var.P2.b.schedule_start_subscribed ? 7 : 6, true);
            return;
        }
        if (VoIPService.getSharedInstance() == null || (i = xe5Var.I3) == 1 || i == 2 || i == 6 || i == 5) {
            return;
        }
        byte b4 = xe5Var.v3;
        if (b4 != 2 && b4 != 4) {
            try {
                if (b4 != 0) {
                    xe5Var.C1(0, true);
                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                    sucVar.performHapticFeedback(3, 2);
                    return;
                }
                LaunchActivity launchActivity = xe5Var.X1;
                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    t4f.c(R.raw.permission_request_microphone, 2131742854, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new jn0((byte) 15));
                    return;
                }
                xe5Var.C1(1, true);
                VoIPService.getSharedInstance().setMicMute(false, false, true);
                sucVar.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        if (xe5Var.b1() || xe5Var.B2) {
            return;
        }
        xe5Var.B2 = true;
        am.C3(sucVar.getTextView());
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
        z99Var.L(b5);
        z99Var.O(b5 - 1, this.a);
        hc5Var.setAnimation(z99Var);
        z99Var.I(b2);
        hc5Var.d();
        if (xe5Var.v3 == 2) {
            long C1 = ca7.C1(((TLRPC.GroupCallParticipant) xe5Var.P2.d.f(ca7.C1(xe5Var.q2))).peer);
            VoIPService.getSharedInstance().editCallMember(fi3.D(C1) ? li7.s1(k5Var.a).X1(Long.valueOf(C1)) : li7.s1(k5Var.a).M0(Long.valueOf(-C1)), null, null, null, Boolean.TRUE, null);
            xe5Var.C1(4, true);
        }
    }
}
