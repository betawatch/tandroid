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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class oa5 implements View.OnClickListener {
    public final fw3 a = new fw3(this, (byte) 13);
    public final /* synthetic */ dd5 b;

    public oa5(dd5 dd5Var) {
        this.b = dd5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        fk5 fk5Var;
        int i;
        dd5 dd5Var = this.b;
        ma5 ma5Var = dd5Var.s1;
        msc mscVar = dd5Var.r1;
        k5 k5Var = dd5Var.j1;
        k79 k79Var = dd5Var.A2;
        if (dd5Var.P2 == null || (b = dd5Var.v3) == 3) {
            return;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (b == 5) {
            if (dd5Var.w3) {
                return;
            }
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            dd5Var.w3 = true;
            TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
            le2 le2Var = dd5Var.P2;
            startscheduledgroupcall.call = le2Var.h(le2Var.a);
            ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) { // from class: na5
                public final /* synthetic */ oa5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b2;
                    oa5 oa5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                yg7.s1(oa5Var.b.j1.a).X3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                yg7.s1(oa5Var.b.j1.a).X3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (b == 7 || b == 6) {
            if (b == 6 && (fk5Var = dd5Var.c2) != null) {
                fk5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            le2 le2Var2 = dd5Var.P2;
            togglegroupcallstartsubscription.call = le2Var2.h(le2Var2.a);
            TLRPC.GroupCall groupCall = dd5Var.P2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) { // from class: na5
                public final /* synthetic */ oa5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b3;
                    oa5 oa5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                yg7.s1(oa5Var.b.j1.a).X3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                yg7.s1(oa5Var.b.j1.a).X3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            dd5Var.C1(dd5Var.P2.b.schedule_start_subscribed ? 7 : 6, true);
            return;
        }
        if (VoIPService.getSharedInstance() == null || (i = dd5Var.I3) == 1 || i == 2 || i == 6 || i == 5) {
            return;
        }
        byte b4 = dd5Var.v3;
        if (b4 != 2 && b4 != 4) {
            try {
                if (b4 != 0) {
                    dd5Var.C1(0, true);
                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                    mscVar.performHapticFeedback(3, 2);
                    return;
                }
                LaunchActivity launchActivity = dd5Var.X1;
                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    h2f.c(R.raw.permission_request_microphone, 2131742921, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new ym0((byte) 15));
                    return;
                }
                dd5Var.C1(1, true);
                VoIPService.getSharedInstance().setMicMute(false, false, true);
                mscVar.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        if (dd5Var.b1() || dd5Var.B2) {
            return;
        }
        dd5Var.B2 = true;
        ol.A3(mscVar.getTextView());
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
        k79Var.L(b5);
        k79Var.O(b5 - 1, this.a);
        ma5Var.setAnimation(k79Var);
        k79Var.I(b2);
        ma5Var.d();
        if (dd5Var.v3 == 2) {
            long B1 = s87.B1(((TLRPC.GroupCallParticipant) dd5Var.P2.d.f(s87.B1(dd5Var.q2))).peer);
            VoIPService.getSharedInstance().editCallMember(uh3.D(B1) ? yg7.s1(k5Var.a).X1(Long.valueOf(B1)) : yg7.s1(k5Var.a).M0(Long.valueOf(-B1)), null, null, null, Boolean.TRUE, null);
            dd5Var.C1(4, true);
        }
    }
}
