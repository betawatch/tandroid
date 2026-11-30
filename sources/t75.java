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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class t75 implements View.OnClickListener {
    public final i04 a = new i04(this, (byte) 11);
    public final /* synthetic */ ha5 b;

    public t75(ha5 ha5Var) {
        this.b = ha5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        kh5 kh5Var;
        int i;
        ha5 ha5Var = this.b;
        r75 r75Var = ha5Var.w1;
        dpc dpcVar = ha5Var.v1;
        k5 k5Var = ha5Var.n1;
        j49 j49Var = ha5Var.E2;
        if (ha5Var.T2 == null || (b = ha5Var.z3) == 3) {
            return;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (b == 5) {
            if (ha5Var.A3) {
                return;
            }
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            ha5Var.A3 = true;
            TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
            dd2 dd2Var = ha5Var.T2;
            startscheduledgroupcall.call = dd2Var.h(dd2Var.a);
            ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) { // from class: s75
                public final /* synthetic */ t75 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b2;
                    t75 t75Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                ce7.s1(t75Var.b.n1.a).Y3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                ce7.s1(t75Var.b.n1.a).Y3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (b == 7 || b == 6) {
            if (b == 6 && (kh5Var = ha5Var.g2) != null) {
                kh5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            dd2 dd2Var2 = ha5Var.T2;
            togglegroupcallstartsubscription.call = dd2Var2.h(dd2Var2.a);
            TLRPC.GroupCall groupCall = ha5Var.T2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) { // from class: s75
                public final /* synthetic */ t75 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b3;
                    t75 t75Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                ce7.s1(t75Var.b.n1.a).Y3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                ce7.s1(t75Var.b.n1.a).Y3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            ha5Var.I1(ha5Var.T2.b.schedule_start_subscribed ? 7 : 6, true);
            return;
        }
        if (VoIPService.getSharedInstance() == null || (i = ha5Var.M3) == 1 || i == 2 || i == 6 || i == 5) {
            return;
        }
        byte b4 = ha5Var.z3;
        if (b4 != 2 && b4 != 4) {
            try {
                if (b4 != 0) {
                    ha5Var.I1(0, true);
                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                    dpcVar.performHapticFeedback(3, 2);
                    return;
                }
                LaunchActivity launchActivity = ha5Var.b2;
                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    kye.c(R.raw.permission_request_microphone, 2131742927, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new bm0((byte) 15));
                    return;
                }
                ha5Var.I1(1, true);
                VoIPService.getSharedInstance().setMicMute(false, false, true);
                dpcVar.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        if (ha5Var.h1() || ha5Var.F2) {
            return;
        }
        ha5Var.F2 = true;
        gl.A3(dpcVar.getTextView());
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
        j49Var.K(b5);
        j49Var.N(b5 - 1, this.a);
        r75Var.setAnimation(j49Var);
        j49Var.H(b2);
        r75Var.d();
        if (ha5Var.z3 == 2) {
            long B1 = y57.B1(((TLRPC.GroupCallParticipant) ha5Var.T2.d.f(y57.B1(ha5Var.u2))).peer);
            VoIPService.getSharedInstance().editCallMember(fg3.D(B1) ? ce7.s1(k5Var.a).X1(Long.valueOf(B1)) : ce7.s1(k5Var.a).M0(Long.valueOf(-B1)), null, null, null, Boolean.TRUE, null);
            ha5Var.I1(4, true);
        }
    }
}
