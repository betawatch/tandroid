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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class td5 implements View.OnClickListener {
    public final gx3 a = new gx3(this, (byte) 13);
    public final /* synthetic */ jg5 b;

    public td5(jg5 jg5Var) {
        this.b = jg5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        jn5 jn5Var;
        int i;
        jg5 jg5Var = this.b;
        rd5 rd5Var = jg5Var.s1;
        f0d f0dVar = jg5Var.r1;
        k5 k5Var = jg5Var.j1;
        cd9 cd9Var = jg5Var.A2;
        if (jg5Var.P2 == null || (b = jg5Var.v3) == 3) {
            return;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (b == 5) {
            if (jg5Var.w3) {
                return;
            }
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            jg5Var.w3 = true;
            TLMethod_phone_startScheduledGroupCall tLMethod_phone_startScheduledGroupCall = new TLMethod_phone_startScheduledGroupCall();
            ze2 ze2Var = jg5Var.P2;
            tLMethod_phone_startScheduledGroupCall.call = ze2Var.h(ze2Var.a);
            ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_startScheduledGroupCall, new RequestDelegate(this) { // from class: sd5
                public final /* synthetic */ td5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b2;
                    td5 td5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                pk7.u1(td5Var.b.j1.a).b4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                pk7.u1(td5Var.b.j1.a).b4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (b == 7 || b == 6) {
            if (b == 6 && (jn5Var = jg5Var.c2) != null) {
                jn5Var.a();
            }
            TLMethod_phone_toggleGroupCallStartSubscription tLMethod_phone_toggleGroupCallStartSubscription = new TLMethod_phone_toggleGroupCallStartSubscription();
            ze2 ze2Var2 = jg5Var.P2;
            tLMethod_phone_toggleGroupCallStartSubscription.call = ze2Var2.h(ze2Var2.a);
            TLRPC.GroupCall groupCall = jg5Var.P2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            tLMethod_phone_toggleGroupCallStartSubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_toggleGroupCallStartSubscription, new RequestDelegate(this) { // from class: sd5
                public final /* synthetic */ td5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b3;
                    td5 td5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                pk7.u1(td5Var.b.j1.a).b4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                pk7.u1(td5Var.b.j1.a).b4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            jg5Var.D1(jg5Var.P2.b.schedule_start_subscribed ? 7 : 6, true);
            return;
        }
        if (VoIPService.getSharedInstance() == null || (i = jg5Var.I3) == 1 || i == 2 || i == 6 || i == 5) {
            return;
        }
        byte b4 = jg5Var.v3;
        if (b4 != 2 && b4 != 4) {
            try {
                if (b4 != 0) {
                    jg5Var.D1(0, true);
                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                    f0dVar.performHapticFeedback(3, 2);
                    return;
                }
                LaunchActivity launchActivity = jg5Var.X1;
                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    iaf.c(R.raw.permission_request_microphone, 2131742756, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new hn0((byte) 15));
                    return;
                }
                jg5Var.D1(1, true);
                VoIPService.getSharedInstance().setMicMute(false, false, true);
                f0dVar.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        if (jg5Var.c1() || jg5Var.B2) {
            return;
        }
        jg5Var.B2 = true;
        bm.D3(f0dVar.getTextView());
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
        cd9Var.L(b5);
        cd9Var.O(b5 - 1, this.a);
        rd5Var.setAnimation(cd9Var);
        cd9Var.I(b2);
        rd5Var.d();
        if (jg5Var.v3 == 2) {
            long F1 = fc7.F1(((TLRPC.GroupCallParticipant) jg5Var.P2.d.f(fc7.F1(jg5Var.q2))).peer);
            VoIPService.getSharedInstance().editCallMember(qi3.D(F1) ? pk7.u1(k5Var.a).Z1(Long.valueOf(F1)) : pk7.u1(k5Var.a).M0(Long.valueOf(-F1)), null, null, null, Boolean.TRUE, null);
            jg5Var.D1(4, true);
        }
    }
}
