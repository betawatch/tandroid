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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class pa5 implements View.OnClickListener {
    public final fw3 a = new fw3(this, (byte) 13);
    public final /* synthetic */ ed5 b;

    public pa5(ed5 ed5Var) {
        this.b = ed5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        gk5 gk5Var;
        int i;
        ed5 ed5Var = this.b;
        na5 na5Var = ed5Var.s1;
        nsc nscVar = ed5Var.r1;
        k5 k5Var = ed5Var.j1;
        l79 l79Var = ed5Var.A2;
        if (ed5Var.P2 == null || (b = ed5Var.v3) == 3) {
            return;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (b == 5) {
            if (ed5Var.w3) {
                return;
            }
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            ed5Var.w3 = true;
            TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
            le2 le2Var = ed5Var.P2;
            startscheduledgroupcall.call = le2Var.h(le2Var.a);
            ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) { // from class: oa5
                public final /* synthetic */ pa5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b2;
                    pa5 pa5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                zg7.s1(pa5Var.b.j1.a).X3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                zg7.s1(pa5Var.b.j1.a).X3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (b == 7 || b == 6) {
            if (b == 6 && (gk5Var = ed5Var.c2) != null) {
                gk5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            le2 le2Var2 = ed5Var.P2;
            togglegroupcallstartsubscription.call = le2Var2.h(le2Var2.a);
            TLRPC.GroupCall groupCall = ed5Var.P2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) { // from class: oa5
                public final /* synthetic */ pa5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b3;
                    pa5 pa5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                zg7.s1(pa5Var.b.j1.a).X3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                zg7.s1(pa5Var.b.j1.a).X3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            ed5Var.C1(ed5Var.P2.b.schedule_start_subscribed ? 7 : 6, true);
            return;
        }
        if (VoIPService.getSharedInstance() == null || (i = ed5Var.I3) == 1 || i == 2 || i == 6 || i == 5) {
            return;
        }
        byte b4 = ed5Var.v3;
        if (b4 != 2 && b4 != 4) {
            try {
                if (b4 != 0) {
                    ed5Var.C1(0, true);
                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                    nscVar.performHapticFeedback(3, 2);
                    return;
                }
                LaunchActivity launchActivity = ed5Var.X1;
                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    i2f.c(R.raw.permission_request_microphone, 2131742921, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new ym0((byte) 15));
                    return;
                }
                ed5Var.C1(1, true);
                VoIPService.getSharedInstance().setMicMute(false, false, true);
                nscVar.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        if (ed5Var.b1() || ed5Var.B2) {
            return;
        }
        ed5Var.B2 = true;
        ol.A3(nscVar.getTextView());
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
        l79Var.K(b5);
        l79Var.N(b5 - 1, this.a);
        na5Var.setAnimation(l79Var);
        l79Var.H(b2);
        na5Var.d();
        if (ed5Var.v3 == 2) {
            long B1 = t87.B1(((TLRPC.GroupCallParticipant) ed5Var.P2.d.f(t87.B1(ed5Var.q2))).peer);
            VoIPService.getSharedInstance().editCallMember(uh3.D(B1) ? zg7.s1(k5Var.a).X1(Long.valueOf(B1)) : zg7.s1(k5Var.a).M0(Long.valueOf(-B1)), null, null, null, Boolean.TRUE, null);
            ed5Var.C1(4, true);
        }
    }
}
