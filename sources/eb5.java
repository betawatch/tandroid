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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class eb5 implements View.OnClickListener {
    public final lw3 a = new lw3(this, (byte) 13);
    public final /* synthetic */ td5 b;

    public eb5(td5 td5Var) {
        this.b = td5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        vk5 vk5Var;
        int i;
        td5 td5Var = this.b;
        cb5 cb5Var = td5Var.s1;
        juc jucVar = td5Var.r1;
        k5 k5Var = td5Var.j1;
        d99 d99Var = td5Var.A2;
        if (td5Var.P2 == null || (b = td5Var.v3) == 3) {
            return;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (b == 5) {
            if (td5Var.w3) {
                return;
            }
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            td5Var.w3 = true;
            TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
            qe2 qe2Var = td5Var.P2;
            startscheduledgroupcall.call = qe2Var.h(qe2Var.a);
            ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) { // from class: db5
                public final /* synthetic */ eb5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b2;
                    eb5 eb5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                qh7.s1(eb5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                qh7.s1(eb5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (b == 7 || b == 6) {
            if (b == 6 && (vk5Var = td5Var.c2) != null) {
                vk5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            qe2 qe2Var2 = td5Var.P2;
            togglegroupcallstartsubscription.call = qe2Var2.h(qe2Var2.a);
            TLRPC.GroupCall groupCall = td5Var.P2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) { // from class: db5
                public final /* synthetic */ eb5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b3;
                    eb5 eb5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                qh7.s1(eb5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                qh7.s1(eb5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            td5Var.C1(td5Var.P2.b.schedule_start_subscribed ? 7 : 6, true);
            return;
        }
        if (VoIPService.getSharedInstance() == null || (i = td5Var.I3) == 1 || i == 2 || i == 6 || i == 5) {
            return;
        }
        byte b4 = td5Var.v3;
        if (b4 != 2 && b4 != 4) {
            try {
                if (b4 != 0) {
                    td5Var.C1(0, true);
                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                    jucVar.performHapticFeedback(3, 2);
                    return;
                }
                LaunchActivity launchActivity = td5Var.X1;
                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    h4f.c(R.raw.permission_request_microphone, 2131742877, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new en0((byte) 15));
                    return;
                }
                td5Var.C1(1, true);
                VoIPService.getSharedInstance().setMicMute(false, false, true);
                jucVar.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        if (td5Var.b1() || td5Var.B2) {
            return;
        }
        td5Var.B2 = true;
        ul.B3(jucVar.getTextView());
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
        d99Var.L(b5);
        d99Var.O(b5 - 1, this.a);
        cb5Var.setAnimation(d99Var);
        d99Var.I(b2);
        cb5Var.d();
        if (td5Var.v3 == 2) {
            long C1 = k97.C1(((TLRPC.GroupCallParticipant) td5Var.P2.d.f(k97.C1(td5Var.q2))).peer);
            VoIPService.getSharedInstance().editCallMember(ai3.D(C1) ? qh7.s1(k5Var.a).X1(Long.valueOf(C1)) : qh7.s1(k5Var.a).M0(Long.valueOf(-C1)), null, null, null, Boolean.TRUE, null);
            td5Var.C1(4, true);
        }
    }
}
