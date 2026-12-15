// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jhc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TwoStepVerificationActivity b;

    public /* synthetic */ jhc(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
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
                bm.f3(new Runnable() { // from class: hhc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b4) {
                            case 0:
                                twoStepVerificationActivity2.u0();
                                if (!(tLObject2 instanceof TL_account.resetPasswordOk)) {
                                    if (!(tLObject2 instanceof TL_account.resetPasswordRequestedWait)) {
                                        if (tLObject2 instanceof TL_account.resetPasswordFailedWait) {
                                            int currentTime = ((TL_account.resetPasswordFailedWait) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                            twoStepVerificationActivity2.C0(ki6.M0(2131745732, null), ki6.a0("ResetPasswordWait", null, 2131745731, currentTime > 86400 ? ki6.G(currentTime / 86400, "Days", new Object[0]) : currentTime > 3600 ? ki6.G(currentTime / 86400, "Hours", new Object[0]) : currentTime > 60 ? ki6.G(currentTime / 60, "Minutes", new Object[0]) : ki6.G(Math.max(1, currentTime), "Seconds", new Object[0])));
                                            break;
                                        }
                                    } else {
                                        twoStepVerificationActivity2.E.pending_reset_date = ((TL_account.resetPasswordRequestedWait) tLObject2).until_date;
                                        twoStepVerificationActivity2.E0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(ki6.M0(2131747473, null), null);
                                    String M0 = ki6.M0(2131745732, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = ki6.M0(2131745706, null);
                                    twoStepVerificationActivity2.showDialog(deVar, new bj8(twoStepVerificationActivity2, (byte) 14));
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    twoStepVerificationActivity2.E.pending_reset_date = 0;
                                    twoStepVerificationActivity2.E0();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                bm.f3(new Runnable() { // from class: ihc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b4) {
                            case 0:
                                twoStepVerificationActivity2.n0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.j0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.i0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 2:
                twoStepVerificationActivity.getClass();
                final byte b4 = 2;
                bm.f3(new Runnable() { // from class: ihc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.n0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.j0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.i0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 3:
                twoStepVerificationActivity.getClass();
                final byte b5 = 3;
                bm.f3(new Runnable() { // from class: ihc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b5;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.n0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.j0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.i0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 4:
                twoStepVerificationActivity.getClass();
                bm.f3(new Runnable() { // from class: ihc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.n0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.j0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.i0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 5:
                twoStepVerificationActivity.getClass();
                final byte b6 = 4;
                bm.f3(new Runnable() { // from class: ihc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b6;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.n0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.j0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.i0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                bm.f3(new Runnable() { // from class: hhc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b3;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.u0();
                                if (!(tLObject2 instanceof TL_account.resetPasswordOk)) {
                                    if (!(tLObject2 instanceof TL_account.resetPasswordRequestedWait)) {
                                        if (tLObject2 instanceof TL_account.resetPasswordFailedWait) {
                                            int currentTime = ((TL_account.resetPasswordFailedWait) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                            twoStepVerificationActivity2.C0(ki6.M0(2131745732, null), ki6.a0("ResetPasswordWait", null, 2131745731, currentTime > 86400 ? ki6.G(currentTime / 86400, "Days", new Object[0]) : currentTime > 3600 ? ki6.G(currentTime / 86400, "Hours", new Object[0]) : currentTime > 60 ? ki6.G(currentTime / 60, "Minutes", new Object[0]) : ki6.G(Math.max(1, currentTime), "Seconds", new Object[0])));
                                            break;
                                        }
                                    } else {
                                        twoStepVerificationActivity2.E.pending_reset_date = ((TL_account.resetPasswordRequestedWait) tLObject2).until_date;
                                        twoStepVerificationActivity2.E0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(ki6.M0(2131747473, null), null);
                                    String M0 = ki6.M0(2131745732, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = ki6.M0(2131745706, null);
                                    twoStepVerificationActivity2.showDialog(deVar, new bj8(twoStepVerificationActivity2, (byte) 14));
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    twoStepVerificationActivity2.E.pending_reset_date = 0;
                                    twoStepVerificationActivity2.E0();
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
