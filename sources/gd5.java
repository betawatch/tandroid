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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gd5 implements View.OnClickListener {
    public final dx3 a = new dx3(this, (byte) 13);
    public final /* synthetic */ uf5 b;

    public gd5(uf5 uf5Var) {
        this.b = uf5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        vm5 vm5Var;
        int i;
        uf5 uf5Var = this.b;
        ed5 ed5Var = uf5Var.s1;
        twc twcVar = uf5Var.r1;
        k5 k5Var = uf5Var.j1;
        db9 db9Var = uf5Var.A2;
        if (uf5Var.P2 == null || (b = uf5Var.v3) == 3) {
            return;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (b == 5) {
            if (uf5Var.w3) {
                return;
            }
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            uf5Var.w3 = true;
            TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
            ze2 ze2Var = uf5Var.P2;
            startscheduledgroupcall.call = ze2Var.h(ze2Var.a);
            ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) { // from class: fd5
                public final /* synthetic */ gd5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b2;
                    gd5 gd5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                lj7.s1(gd5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                lj7.s1(gd5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (b == 7 || b == 6) {
            if (b == 6 && (vm5Var = uf5Var.c2) != null) {
                vm5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            ze2 ze2Var2 = uf5Var.P2;
            togglegroupcallstartsubscription.call = ze2Var2.h(ze2Var2.a);
            TLRPC.GroupCall groupCall = uf5Var.P2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) { // from class: fd5
                public final /* synthetic */ gd5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b3;
                    gd5 gd5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                lj7.s1(gd5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                lj7.s1(gd5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            uf5Var.C1(uf5Var.P2.b.schedule_start_subscribed ? 7 : 6, true);
            return;
        }
        if (VoIPService.getSharedInstance() == null || (i = uf5Var.I3) == 1 || i == 2 || i == 6 || i == 5) {
            return;
        }
        byte b4 = uf5Var.v3;
        if (b4 != 2 && b4 != 4) {
            try {
                if (b4 != 0) {
                    uf5Var.C1(0, true);
                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                    twcVar.performHapticFeedback(3, 2);
                    return;
                }
                LaunchActivity launchActivity = uf5Var.X1;
                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    x6f.c(R.raw.permission_request_microphone, 2131742837, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new jn0((byte) 15));
                    return;
                }
                uf5Var.C1(1, true);
                VoIPService.getSharedInstance().setMicMute(false, false, true);
                twcVar.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        if (uf5Var.b1() || uf5Var.B2) {
            return;
        }
        uf5Var.B2 = true;
        bm.C3(twcVar.getTextView());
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
        db9Var.L(b5);
        db9Var.O(b5 - 1, this.a);
        ed5Var.setAnimation(db9Var);
        db9Var.I(b2);
        ed5Var.d();
        if (uf5Var.v3 == 2) {
            long C1 = ab7.C1(((TLRPC.GroupCallParticipant) uf5Var.P2.d.f(ab7.C1(uf5Var.q2))).peer);
            VoIPService.getSharedInstance().editCallMember(si3.D(C1) ? lj7.s1(k5Var.a).X1(Long.valueOf(C1)) : lj7.s1(k5Var.a).M0(Long.valueOf(-C1)), null, null, null, Boolean.TRUE, null);
            uf5Var.C1(4, true);
        }
    }
}
