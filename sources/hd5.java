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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hd5 implements View.OnClickListener {
    public final ex3 a = new ex3(this, (byte) 13);
    public final /* synthetic */ vf5 b;

    public hd5(vf5 vf5Var) {
        this.b = vf5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        wm5 wm5Var;
        int i;
        vf5 vf5Var = this.b;
        fd5 fd5Var = vf5Var.s1;
        wwc wwcVar = vf5Var.r1;
        k5 k5Var = vf5Var.j1;
        eb9 eb9Var = vf5Var.A2;
        if (vf5Var.P2 == null || (b = vf5Var.v3) == 3) {
            return;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (b == 5) {
            if (vf5Var.w3) {
                return;
            }
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            vf5Var.w3 = true;
            TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
            ze2 ze2Var = vf5Var.P2;
            startscheduledgroupcall.call = ze2Var.h(ze2Var.a);
            ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) { // from class: gd5
                public final /* synthetic */ hd5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b2;
                    hd5 hd5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                mj7.s1(hd5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                mj7.s1(hd5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (b == 7 || b == 6) {
            if (b == 6 && (wm5Var = vf5Var.c2) != null) {
                wm5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            ze2 ze2Var2 = vf5Var.P2;
            togglegroupcallstartsubscription.call = ze2Var2.h(ze2Var2.a);
            TLRPC.GroupCall groupCall = vf5Var.P2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) { // from class: gd5
                public final /* synthetic */ hd5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b3;
                    hd5 hd5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                mj7.s1(hd5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                mj7.s1(hd5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            vf5Var.C1(vf5Var.P2.b.schedule_start_subscribed ? 7 : 6, true);
            return;
        }
        if (VoIPService.getSharedInstance() == null || (i = vf5Var.I3) == 1 || i == 2 || i == 6 || i == 5) {
            return;
        }
        byte b4 = vf5Var.v3;
        if (b4 != 2 && b4 != 4) {
            try {
                if (b4 != 0) {
                    vf5Var.C1(0, true);
                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                    wwcVar.performHapticFeedback(3, 2);
                    return;
                }
                LaunchActivity launchActivity = vf5Var.X1;
                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    z6f.c(R.raw.permission_request_microphone, 2131742837, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new jn0((byte) 15));
                    return;
                }
                vf5Var.C1(1, true);
                VoIPService.getSharedInstance().setMicMute(false, false, true);
                wwcVar.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        if (vf5Var.b1() || vf5Var.B2) {
            return;
        }
        vf5Var.B2 = true;
        bm.C3(wwcVar.getTextView());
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
        eb9Var.L(b5);
        eb9Var.O(b5 - 1, this.a);
        fd5Var.setAnimation(eb9Var);
        eb9Var.I(b2);
        fd5Var.d();
        if (vf5Var.v3 == 2) {
            long C1 = bb7.C1(((TLRPC.GroupCallParticipant) vf5Var.P2.d.f(bb7.C1(vf5Var.q2))).peer);
            VoIPService.getSharedInstance().editCallMember(si3.D(C1) ? mj7.s1(k5Var.a).X1(Long.valueOf(C1)) : mj7.s1(k5Var.a).M0(Long.valueOf(-C1)), null, null, null, Boolean.TRUE, null);
            vf5Var.C1(4, true);
        }
    }
}
