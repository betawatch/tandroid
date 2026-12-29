// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class s5f implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TwoStepVerificationActivity b;

    public /* synthetic */ s5f(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() { // from class: q5f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b4) {
                            case 0:
                                twoStepVerificationActivity2.B0();
                                if (!(tLObject2 instanceof r6d)) {
                                    if (!(tLObject2 instanceof s6d)) {
                                        if (tLObject2 instanceof q6d) {
                                            int currentTime = ((q6d) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                            twoStepVerificationActivity2.J0(fj6.M0(2131745621, null), fj6.a0("ResetPasswordWait", null, 2131745620, currentTime > 86400 ? fj6.G(currentTime / 86400, "Days", new Object[0]) : currentTime > 3600 ? fj6.G(currentTime / 86400, "Hours", new Object[0]) : currentTime > 60 ? fj6.G(currentTime / 60, "Minutes", new Object[0]) : fj6.G(Math.max(1, currentTime), "Seconds", new Object[0])));
                                            break;
                                        }
                                    } else {
                                        twoStepVerificationActivity2.H.pending_reset_date = ((s6d) tLObject2).until_date;
                                        twoStepVerificationActivity2.L0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(fj6.M0(2131747363, null), null);
                                    String M0 = fj6.M0(2131745621, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M0;
                                    zeVar.X = fj6.M0(2131745595, null);
                                    twoStepVerificationActivity2.showDialog(zeVar, new jk8(twoStepVerificationActivity2, (byte) 14));
                                    break;
                                }
                                break;
                            default:
                                if (mob.d(psb.b, tLObject2)) {
                                    twoStepVerificationActivity2.H.pending_reset_date = 0;
                                    twoStepVerificationActivity2.L0();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                nm.h3(new Runnable() { // from class: r5f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b4) {
                            case 0:
                                twoStepVerificationActivity2.u0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 2:
                twoStepVerificationActivity.getClass();
                final byte b4 = 2;
                nm.h3(new Runnable() { // from class: r5f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.u0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 3:
                twoStepVerificationActivity.getClass();
                final byte b5 = 3;
                nm.h3(new Runnable() { // from class: r5f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b5;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.u0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 4:
                twoStepVerificationActivity.getClass();
                nm.h3(new Runnable() { // from class: r5f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.u0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 5:
                twoStepVerificationActivity.getClass();
                final byte b6 = 4;
                nm.h3(new Runnable() { // from class: r5f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b6;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.u0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                nm.h3(new Runnable() { // from class: q5f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b3;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.B0();
                                if (!(tLObject2 instanceof r6d)) {
                                    if (!(tLObject2 instanceof s6d)) {
                                        if (tLObject2 instanceof q6d) {
                                            int currentTime = ((q6d) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                            twoStepVerificationActivity2.J0(fj6.M0(2131745621, null), fj6.a0("ResetPasswordWait", null, 2131745620, currentTime > 86400 ? fj6.G(currentTime / 86400, "Days", new Object[0]) : currentTime > 3600 ? fj6.G(currentTime / 86400, "Hours", new Object[0]) : currentTime > 60 ? fj6.G(currentTime / 60, "Minutes", new Object[0]) : fj6.G(Math.max(1, currentTime), "Seconds", new Object[0])));
                                            break;
                                        }
                                    } else {
                                        twoStepVerificationActivity2.H.pending_reset_date = ((s6d) tLObject2).until_date;
                                        twoStepVerificationActivity2.L0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(fj6.M0(2131747363, null), null);
                                    String M0 = fj6.M0(2131745621, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M0;
                                    zeVar.X = fj6.M0(2131745595, null);
                                    twoStepVerificationActivity2.showDialog(zeVar, new jk8(twoStepVerificationActivity2, (byte) 14));
                                    break;
                                }
                                break;
                            default:
                                if (mob.d(psb.b, tLObject2)) {
                                    twoStepVerificationActivity2.H.pending_reset_date = 0;
                                    twoStepVerificationActivity2.L0();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
