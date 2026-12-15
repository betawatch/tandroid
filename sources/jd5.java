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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jd5 implements View.OnClickListener {
    public final ex3 a = new ex3(this, (byte) 13);
    public final /* synthetic */ xf5 b;

    public jd5(xf5 xf5Var) {
        this.b = xf5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        ym5 ym5Var;
        int i;
        xf5 xf5Var = this.b;
        hd5 hd5Var = xf5Var.s1;
        ywc ywcVar = xf5Var.r1;
        k5 k5Var = xf5Var.j1;
        gb9 gb9Var = xf5Var.A2;
        if (xf5Var.P2 == null || (b = xf5Var.v3) == 3) {
            return;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (b == 5) {
            if (xf5Var.w3) {
                return;
            }
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            xf5Var.w3 = true;
            TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
            ze2 ze2Var = xf5Var.P2;
            startscheduledgroupcall.call = ze2Var.h(ze2Var.a);
            ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) { // from class: id5
                public final /* synthetic */ jd5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b2;
                    jd5 jd5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                oj7.s1(jd5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                oj7.s1(jd5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (b == 7 || b == 6) {
            if (b == 6 && (ym5Var = xf5Var.c2) != null) {
                ym5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            ze2 ze2Var2 = xf5Var.P2;
            togglegroupcallstartsubscription.call = ze2Var2.h(ze2Var2.a);
            TLRPC.GroupCall groupCall = xf5Var.P2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) { // from class: id5
                public final /* synthetic */ jd5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b3;
                    jd5 jd5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                oj7.s1(jd5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                oj7.s1(jd5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            xf5Var.C1(xf5Var.P2.b.schedule_start_subscribed ? 7 : 6, true);
            return;
        }
        if (VoIPService.getSharedInstance() == null || (i = xf5Var.I3) == 1 || i == 2 || i == 6 || i == 5) {
            return;
        }
        byte b4 = xf5Var.v3;
        if (b4 != 2 && b4 != 4) {
            try {
                if (b4 != 0) {
                    xf5Var.C1(0, true);
                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                    ywcVar.performHapticFeedback(3, 2);
                    return;
                }
                LaunchActivity launchActivity = xf5Var.X1;
                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    b7f.c(R.raw.permission_request_microphone, 2131742837, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new jn0((byte) 15));
                    return;
                }
                xf5Var.C1(1, true);
                VoIPService.getSharedInstance().setMicMute(false, false, true);
                ywcVar.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        if (xf5Var.b1() || xf5Var.B2) {
            return;
        }
        xf5Var.B2 = true;
        bm.C3(ywcVar.getTextView());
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
        gb9Var.L(b5);
        gb9Var.O(b5 - 1, this.a);
        hd5Var.setAnimation(gb9Var);
        gb9Var.I(b2);
        hd5Var.d();
        if (xf5Var.v3 == 2) {
            long C1 = db7.C1(((TLRPC.GroupCallParticipant) xf5Var.P2.d.f(db7.C1(xf5Var.q2))).peer);
            VoIPService.getSharedInstance().editCallMember(si3.D(C1) ? oj7.s1(k5Var.a).X1(Long.valueOf(C1)) : oj7.s1(k5Var.a).M0(Long.valueOf(-C1)), null, null, null, Boolean.TRUE, null);
            xf5Var.C1(4, true);
        }
    }
}
