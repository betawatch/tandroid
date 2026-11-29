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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class o85 implements View.OnClickListener {
    public final e14 a = new e14(this, (byte) 11);
    public final /* synthetic */ db5 b;

    public o85(db5 db5Var) {
        this.b = db5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        fi5 fi5Var;
        int i;
        db5 db5Var = this.b;
        m85 m85Var = db5Var.w1;
        npc npcVar = db5Var.v1;
        k5 k5Var = db5Var.n1;
        q49 q49Var = db5Var.E2;
        if (db5Var.T2 == null || (b = db5Var.z3) == 3) {
            return;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (b == 5) {
            if (db5Var.A3) {
                return;
            }
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            db5Var.A3 = true;
            TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
            be2 be2Var = db5Var.T2;
            startscheduledgroupcall.call = be2Var.h(be2Var.a);
            ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) { // from class: n85
                public final /* synthetic */ o85 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b2;
                    o85 o85Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                ye7.t1(o85Var.b.n1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                ye7.t1(o85Var.b.n1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (b == 7 || b == 6) {
            if (b == 6 && (fi5Var = db5Var.g2) != null) {
                fi5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            be2 be2Var2 = db5Var.T2;
            togglegroupcallstartsubscription.call = be2Var2.h(be2Var2.a);
            TLRPC.GroupCall groupCall = db5Var.T2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) { // from class: n85
                public final /* synthetic */ o85 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b3;
                    o85 o85Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                ye7.t1(o85Var.b.n1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                ye7.t1(o85Var.b.n1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            db5Var.I1(db5Var.T2.b.schedule_start_subscribed ? 7 : 6, true);
            return;
        }
        if (VoIPService.getSharedInstance() == null || (i = db5Var.M3) == 1 || i == 2 || i == 6 || i == 5) {
            return;
        }
        byte b4 = db5Var.z3;
        if (b4 != 2 && b4 != 4) {
            try {
                if (b4 != 0) {
                    db5Var.I1(0, true);
                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                    npcVar.performHapticFeedback(3, 2);
                    return;
                }
                LaunchActivity launchActivity = db5Var.b2;
                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    wye.c(R.raw.permission_request_microphone, 2131742903, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new bn0((byte) 15));
                    return;
                }
                db5Var.I1(1, true);
                VoIPService.getSharedInstance().setMicMute(false, false, true);
                npcVar.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        if (db5Var.h1() || db5Var.F2) {
            return;
        }
        db5Var.F2 = true;
        hm.z3(npcVar.getTextView());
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
        q49Var.K(b5);
        q49Var.N(b5 - 1, this.a);
        m85Var.setAnimation(q49Var);
        q49Var.H(b2);
        m85Var.d();
        if (db5Var.z3 == 2) {
            long B1 = s67.B1(((TLRPC.GroupCallParticipant) db5Var.T2.d.f(s67.B1(db5Var.u2))).peer);
            VoIPService.getSharedInstance().editCallMember(fh3.D(B1) ? ye7.t1(k5Var.a).Y1(Long.valueOf(B1)) : ye7.t1(k5Var.a).N0(Long.valueOf(-B1)), null, null, null, Boolean.TRUE, null);
            db5Var.I1(4, true);
        }
    }
}
