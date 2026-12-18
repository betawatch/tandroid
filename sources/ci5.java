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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ci5 implements View.OnClickListener {
    public final rz3 a = new rz3(this, (byte) 13);
    public final /* synthetic */ rk5 b;

    public ci5(rk5 rk5Var) {
        this.b = rk5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        qr5 qr5Var;
        int i;
        rk5 rk5Var = this.b;
        ai5 ai5Var = rk5Var.v1;
        h7d h7dVar = rk5Var.u1;
        k5 k5Var = rk5Var.m1;
        bi9 bi9Var = rk5Var.D2;
        if (rk5Var.S2 == null || (b = rk5Var.y3) == 3) {
            return;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (b == 5) {
            if (rk5Var.z3) {
                return;
            }
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            rk5Var.z3 = true;
            TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
            bg2 bg2Var = rk5Var.S2;
            startscheduledgroupcall.call = bg2Var.h(bg2Var.a);
            ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) { // from class: bi5
                public final /* synthetic */ ci5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b2;
                    ci5 ci5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                ep7.s1(ci5Var.b.m1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                ep7.s1(ci5Var.b.m1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (b == 7 || b == 6) {
            if (b == 6 && (qr5Var = rk5Var.f2) != null) {
                qr5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            bg2 bg2Var2 = rk5Var.S2;
            togglegroupcallstartsubscription.call = bg2Var2.h(bg2Var2.a);
            TLRPC.GroupCall groupCall = rk5Var.S2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) { // from class: bi5
                public final /* synthetic */ ci5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b3;
                    ci5 ci5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                ep7.s1(ci5Var.b.m1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                ep7.s1(ci5Var.b.m1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            rk5Var.C1(rk5Var.S2.b.schedule_start_subscribed ? 7 : 6, true);
            return;
        }
        if (VoIPService.getSharedInstance() == null || (i = rk5Var.L3) == 1 || i == 2 || i == 6 || i == 5) {
            return;
        }
        byte b4 = rk5Var.y3;
        if (b4 != 2 && b4 != 4) {
            try {
                if (b4 != 0) {
                    rk5Var.C1(0, true);
                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                    h7dVar.performHapticFeedback(3, 2);
                    return;
                }
                LaunchActivity launchActivity = rk5Var.a2;
                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    uhf.c(R.raw.permission_request_microphone, 2131742801, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new ao0((byte) 15));
                    return;
                }
                rk5Var.C1(1, true);
                VoIPService.getSharedInstance().setMicMute(false, false, true);
                h7dVar.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        if (rk5Var.b1() || rk5Var.E2) {
            return;
        }
        rk5Var.E2 = true;
        cm.C3(h7dVar.getTextView());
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
        bi9Var.L(b5);
        bi9Var.O(b5 - 1, this.a);
        ai5Var.setAnimation(bi9Var);
        bi9Var.I(b2);
        ai5Var.d();
        if (rk5Var.y3 == 2) {
            long C1 = ug7.C1(((TLRPC.GroupCallParticipant) rk5Var.S2.d.f(ug7.C1(rk5Var.t2))).peer);
            VoIPService.getSharedInstance().editCallMember(gl3.D(C1) ? ep7.s1(k5Var.a).X1(Long.valueOf(C1)) : ep7.s1(k5Var.a).M0(Long.valueOf(-C1)), null, null, null, Boolean.TRUE, null);
            rk5Var.C1(4, true);
        }
    }
}
