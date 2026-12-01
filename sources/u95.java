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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class u95 implements View.OnClickListener {
    public final lv3 a = new lv3(this, (byte) 13);
    public final /* synthetic */ jc5 b;

    public u95(jc5 jc5Var) {
        this.b = jc5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        lj5 lj5Var;
        int i;
        jc5 jc5Var = this.b;
        s95 s95Var = jc5Var.s1;
        src srcVar = jc5Var.r1;
        k5 k5Var = jc5Var.j1;
        t69 t69Var = jc5Var.A2;
        if (jc5Var.P2 == null || (b = jc5Var.v3) == 3) {
            return;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (b == 5) {
            if (jc5Var.w3) {
                return;
            }
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            jc5Var.w3 = true;
            TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
            yd2 yd2Var = jc5Var.P2;
            startscheduledgroupcall.call = yd2Var.h(yd2Var.a);
            ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) { // from class: t95
                public final /* synthetic */ u95 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b2;
                    u95 u95Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                fg7.s1(u95Var.b.j1.a).Y3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                fg7.s1(u95Var.b.j1.a).Y3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (b == 7 || b == 6) {
            if (b == 6 && (lj5Var = jc5Var.c2) != null) {
                lj5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            yd2 yd2Var2 = jc5Var.P2;
            togglegroupcallstartsubscription.call = yd2Var2.h(yd2Var2.a);
            TLRPC.GroupCall groupCall = jc5Var.P2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) { // from class: t95
                public final /* synthetic */ u95 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b3;
                    u95 u95Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                fg7.s1(u95Var.b.j1.a).Y3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                fg7.s1(u95Var.b.j1.a).Y3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            jc5Var.C1(jc5Var.P2.b.schedule_start_subscribed ? 7 : 6, true);
            return;
        }
        if (VoIPService.getSharedInstance() == null || (i = jc5Var.I3) == 1 || i == 2 || i == 6 || i == 5) {
            return;
        }
        byte b4 = jc5Var.v3;
        if (b4 != 2 && b4 != 4) {
            try {
                if (b4 != 0) {
                    jc5Var.C1(0, true);
                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                    srcVar.performHapticFeedback(3, 2);
                    return;
                }
                LaunchActivity launchActivity = jc5Var.X1;
                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    k1f.c(R.raw.permission_request_microphone, 2131742925, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new mm0((byte) 15));
                    return;
                }
                jc5Var.C1(1, true);
                VoIPService.getSharedInstance().setMicMute(false, false, true);
                srcVar.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        if (jc5Var.b1() || jc5Var.B2) {
            return;
        }
        jc5Var.B2 = true;
        gl.A3(srcVar.getTextView());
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
        t69Var.K(b5);
        t69Var.N(b5 - 1, this.a);
        s95Var.setAnimation(t69Var);
        t69Var.H(b2);
        s95Var.d();
        if (jc5Var.v3 == 2) {
            long B1 = z77.B1(((TLRPC.GroupCallParticipant) jc5Var.P2.d.f(z77.B1(jc5Var.q2))).peer);
            VoIPService.getSharedInstance().editCallMember(bh3.D(B1) ? fg7.s1(k5Var.a).X1(Long.valueOf(B1)) : fg7.s1(k5Var.a).M0(Long.valueOf(-B1)), null, null, null, Boolean.TRUE, null);
            jc5Var.C1(4, true);
        }
    }
}
