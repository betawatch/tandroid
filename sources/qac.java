// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qac implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TwoStepVerificationActivity b;

    public /* synthetic */ qac(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                hl.d3(new Runnable() { // from class: tac
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b4) {
                            case 0:
                                twoStepVerificationActivity2.s0();
                                if (!(tLObject2 instanceof TL_account.resetPasswordOk)) {
                                    if (!(tLObject2 instanceof TL_account.resetPasswordRequestedWait)) {
                                        if (tLObject2 instanceof TL_account.resetPasswordFailedWait) {
                                            int currentTime = ((TL_account.resetPasswordFailedWait) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                            twoStepVerificationActivity2.A0(xd6.M0(2131745812, null), xd6.a0("ResetPasswordWait", null, 2131745811, currentTime > 86400 ? xd6.G(currentTime / 86400, "Days", new Object[0]) : currentTime > 3600 ? xd6.G(currentTime / 86400, "Hours", new Object[0]) : currentTime > 60 ? xd6.G(currentTime / 60, "Minutes", new Object[0]) : xd6.G(Math.max(1, currentTime), "Seconds", new Object[0])));
                                            break;
                                        }
                                    } else {
                                        twoStepVerificationActivity2.J.pending_reset_date = ((TL_account.resetPasswordRequestedWait) tLObject2).until_date;
                                        twoStepVerificationActivity2.C0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(xd6.M0(2131747550, null), null);
                                    String M0 = xd6.M0(2131745812, null);
                                    id idVar = alertDialog$Builder.a;
                                    idVar.S = M0;
                                    idVar.U = xd6.M0(2131745786, null);
                                    twoStepVerificationActivity2.showDialog(idVar, new oo8(twoStepVerificationActivity2, (byte) 13));
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    twoStepVerificationActivity2.J.pending_reset_date = 0;
                                    twoStepVerificationActivity2.C0();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                hl.d3(new Runnable() { // from class: uac
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b4) {
                            case 0:
                                twoStepVerificationActivity2.l0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.f0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.g0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 2:
                hl.d3(new Runnable() { // from class: tac
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b4) {
                            case 0:
                                twoStepVerificationActivity2.s0();
                                if (!(tLObject2 instanceof TL_account.resetPasswordOk)) {
                                    if (!(tLObject2 instanceof TL_account.resetPasswordRequestedWait)) {
                                        if (tLObject2 instanceof TL_account.resetPasswordFailedWait) {
                                            int currentTime = ((TL_account.resetPasswordFailedWait) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                            twoStepVerificationActivity2.A0(xd6.M0(2131745812, null), xd6.a0("ResetPasswordWait", null, 2131745811, currentTime > 86400 ? xd6.G(currentTime / 86400, "Days", new Object[0]) : currentTime > 3600 ? xd6.G(currentTime / 86400, "Hours", new Object[0]) : currentTime > 60 ? xd6.G(currentTime / 60, "Minutes", new Object[0]) : xd6.G(Math.max(1, currentTime), "Seconds", new Object[0])));
                                            break;
                                        }
                                    } else {
                                        twoStepVerificationActivity2.J.pending_reset_date = ((TL_account.resetPasswordRequestedWait) tLObject2).until_date;
                                        twoStepVerificationActivity2.C0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(xd6.M0(2131747550, null), null);
                                    String M0 = xd6.M0(2131745812, null);
                                    id idVar = alertDialog$Builder.a;
                                    idVar.S = M0;
                                    idVar.U = xd6.M0(2131745786, null);
                                    twoStepVerificationActivity2.showDialog(idVar, new oo8(twoStepVerificationActivity2, (byte) 13));
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    twoStepVerificationActivity2.J.pending_reset_date = 0;
                                    twoStepVerificationActivity2.C0();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 3:
                twoStepVerificationActivity.getClass();
                hl.d3(new Runnable() { // from class: uac
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b4) {
                            case 0:
                                twoStepVerificationActivity2.l0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.f0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.g0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 4:
                twoStepVerificationActivity.getClass();
                final byte b4 = 3;
                hl.d3(new Runnable() { // from class: uac
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.l0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.f0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.g0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 5:
                twoStepVerificationActivity.getClass();
                final byte b5 = 2;
                hl.d3(new Runnable() { // from class: uac
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b5;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.l0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.f0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.g0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                twoStepVerificationActivity.getClass();
                final byte b6 = 4;
                hl.d3(new Runnable() { // from class: uac
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b6;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.l0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.f0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.g0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
