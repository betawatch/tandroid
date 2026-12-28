// default package

import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class te5 implements View.OnClickListener {
    public final qu3 a = new qu3(this, (byte) 14);
    public final /* synthetic */ mg5 b;

    public te5(mg5 mg5Var) {
        this.b = mg5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        zm5 zm5Var;
        int i;
        mg5 mg5Var = this.b;
        qj1 qj1Var = mg5Var.v1;
        mjf mjfVar = mg5Var.u1;
        j5 j5Var = mg5Var.m1;
        pa9 pa9Var = mg5Var.D2;
        if (mg5Var.S2 == null || (b = mg5Var.y3) == 3) {
            return;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (b == 5) {
            if (mg5Var.z3) {
                return;
            }
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            mg5Var.z3 = true;
            w8e w8eVar = new w8e();
            ne2 ne2Var = mg5Var.S2;
            w8eVar.call = ne2Var.h(ne2Var.a);
            ConnectionsManager.getInstance(j5Var.a).sendRequest(w8eVar, new RequestDelegate(this) { // from class: se5
                public final /* synthetic */ te5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b2;
                    te5 te5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                gj7.w1(te5Var.b.m1.a).f4((ezc) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                gj7.w1(te5Var.b.m1.a).f4((ezc) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (b == 7 || b == 6) {
            if (b == 6 && (zm5Var = mg5Var.f2) != null) {
                zm5Var.a();
            }
            z8e z8eVar = new z8e();
            ne2 ne2Var2 = mg5Var.S2;
            z8eVar.call = ne2Var2.h(ne2Var2.a);
            a1c a1cVar = mg5Var.S2.b;
            boolean z = !a1cVar.schedule_start_subscribed;
            a1cVar.schedule_start_subscribed = z;
            z8eVar.subscribed = z;
            ConnectionsManager.getInstance(j5Var.a).sendRequest(z8eVar, new RequestDelegate(this) { // from class: se5
                public final /* synthetic */ te5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b3;
                    te5 te5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                gj7.w1(te5Var.b.m1.a).f4((ezc) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                gj7.w1(te5Var.b.m1.a).f4((ezc) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            mg5Var.D1(mg5Var.S2.b.schedule_start_subscribed ? 7 : 6, true);
            return;
        }
        if (VoIPService.getSharedInstance() == null || (i = mg5Var.L3) == 1 || i == 2 || i == 6 || i == 5) {
            return;
        }
        byte b4 = mg5Var.y3;
        if (b4 != 2 && b4 != 4) {
            try {
                if (b4 != 0) {
                    mg5Var.D1(0, true);
                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                    mjfVar.performHapticFeedback(3, 2);
                    return;
                }
                LaunchActivity launchActivity = mg5Var.a2;
                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    nuh.c(R.raw.permission_request_microphone, 2131742728, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new ao0((byte) 15));
                    return;
                }
                mg5Var.D1(1, true);
                VoIPService.getSharedInstance().setMicMute(false, false, true);
                mjfVar.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        if (mg5Var.c1() || mg5Var.E2) {
            return;
        }
        mg5Var.E2 = true;
        nm.E3(mjfVar.getTextView());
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
        pa9Var.L(b5);
        pa9Var.O(b5 - 1, this.a);
        qj1Var.setAnimation(pa9Var);
        pa9Var.I(b2);
        qj1Var.d();
        if (mg5Var.y3 == 2) {
            long G1 = xa7.G1(((d1c) mg5Var.S2.d.f(xa7.G1(mg5Var.t2))).peer);
            VoIPService.getSharedInstance().editCallMember(fj3.D(G1) ? gj7.w1(j5Var.a).b2(Long.valueOf(G1)) : gj7.w1(j5Var.a).O0(Long.valueOf(-G1)), null, null, null, Boolean.TRUE, null);
            mg5Var.D1(4, true);
        }
    }
}
