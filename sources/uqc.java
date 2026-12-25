// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class uqc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TwoStepVerificationActivity b;

    public /* synthetic */ uqc(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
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
                cn.g3(new Runnable() { // from class: sqc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b4) {
                            case 0:
                                twoStepVerificationActivity2.B0();
                                if (!(tLObject2 instanceof TL_account.resetPasswordOk)) {
                                    if (!(tLObject2 instanceof TL_account.resetPasswordRequestedWait)) {
                                        if (tLObject2 instanceof TL_account.resetPasswordFailedWait) {
                                            int currentTime = ((TL_account.resetPasswordFailedWait) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                            twoStepVerificationActivity2.J0(uo6.M0(2131745654, null), uo6.a0("ResetPasswordWait", null, 2131745653, currentTime > 86400 ? uo6.G(currentTime / 86400, "Days", new Object[0]) : currentTime > 3600 ? uo6.G(currentTime / 86400, "Hours", new Object[0]) : currentTime > 60 ? uo6.G(currentTime / 60, "Minutes", new Object[0]) : uo6.G(Math.max(1, currentTime), "Seconds", new Object[0])));
                                            break;
                                        }
                                    } else {
                                        twoStepVerificationActivity2.H.pending_reset_date = ((TL_account.resetPasswordRequestedWait) tLObject2).until_date;
                                        twoStepVerificationActivity2.L0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(uo6.M0(2131747396, null), null);
                                    String M0 = uo6.M0(2131745654, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    efVar.X = uo6.M0(2131745628, null);
                                    twoStepVerificationActivity2.showDialog(efVar, new fq8(twoStepVerificationActivity2, (byte) 14));
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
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
                cn.g3(new Runnable() { // from class: tqc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b4) {
                            case 0:
                                twoStepVerificationActivity2.t0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.n0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 2:
                twoStepVerificationActivity.getClass();
                final byte b4 = 2;
                cn.g3(new Runnable() { // from class: tqc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.t0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.n0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 3:
                twoStepVerificationActivity.getClass();
                final byte b5 = 3;
                cn.g3(new Runnable() { // from class: tqc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b5;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.t0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.n0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 4:
                twoStepVerificationActivity.getClass();
                cn.g3(new Runnable() { // from class: tqc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.t0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.n0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 5:
                twoStepVerificationActivity.getClass();
                final byte b6 = 4;
                cn.g3(new Runnable() { // from class: tqc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b6;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.t0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.n0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                cn.g3(new Runnable() { // from class: sqc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b3;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.B0();
                                if (!(tLObject2 instanceof TL_account.resetPasswordOk)) {
                                    if (!(tLObject2 instanceof TL_account.resetPasswordRequestedWait)) {
                                        if (tLObject2 instanceof TL_account.resetPasswordFailedWait) {
                                            int currentTime = ((TL_account.resetPasswordFailedWait) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                            twoStepVerificationActivity2.J0(uo6.M0(2131745654, null), uo6.a0("ResetPasswordWait", null, 2131745653, currentTime > 86400 ? uo6.G(currentTime / 86400, "Days", new Object[0]) : currentTime > 3600 ? uo6.G(currentTime / 86400, "Hours", new Object[0]) : currentTime > 60 ? uo6.G(currentTime / 60, "Minutes", new Object[0]) : uo6.G(Math.max(1, currentTime), "Seconds", new Object[0])));
                                            break;
                                        }
                                    } else {
                                        twoStepVerificationActivity2.H.pending_reset_date = ((TL_account.resetPasswordRequestedWait) tLObject2).until_date;
                                        twoStepVerificationActivity2.L0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(uo6.M0(2131747396, null), null);
                                    String M0 = uo6.M0(2131745654, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    efVar.X = uo6.M0(2131745628, null);
                                    twoStepVerificationActivity2.showDialog(efVar, new fq8(twoStepVerificationActivity2, (byte) 14));
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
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
