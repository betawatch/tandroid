// default package

import android.content.DialogInterface;
import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mv0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mv0(qw0 qw0Var, boolean[] zArr, ow0 ow0Var, String str) {
        this.a = (byte) 0;
        this.c = qw0Var;
        this.b = zArr;
        this.d = ow0Var;
        this.e = str;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        boolean[] zArr = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                qw0 qw0Var = (qw0) obj3;
                ow0 ow0Var = (ow0) obj2;
                String str = (String) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    qw0Var.u(ow0Var, "requested_chat_failed", qw0.x(str, "req_id"));
                    break;
                }
                break;
            case 1:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj3;
                my0[] my0VarArr = (my0[]) obj2;
                my0[] my0VarArr2 = (my0[]) obj;
                zArr[0] = true;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = inputtonconnectoauthsessionArr[0];
                if (inputtonconnectoauthsession != null) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    inputtonconnectoauthsessionArr[0] = null;
                }
                my0 my0Var = my0VarArr[0];
                if (my0Var != null) {
                    my0Var.dismiss();
                    my0VarArr[0] = null;
                }
                zs7.a = null;
                my0 my0Var2 = my0VarArr2[0];
                if (my0Var2 != null) {
                    my0Var2.dismiss();
                    my0VarArr2[0] = null;
                    break;
                }
                break;
            case 2:
                rfc rfcVar = (rfc) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                kfc kfcVar = (kfc) obj;
                if (rfcVar != null && !zArr[0]) {
                    rfcVar.a(Boolean.FALSE);
                    if (!zArr2[0]) {
                        kfcVar.a("cancelled", 0L);
                        zArr2[0] = true;
                        break;
                    }
                }
                break;
            default:
                rfc rfcVar2 = (rfc) obj3;
                boolean[] zArr3 = (boolean[]) obj2;
                rfc rfcVar3 = (rfc) obj;
                if (rfcVar2 != null && !zArr[0]) {
                    rfcVar2.a(Boolean.FALSE);
                    if (!zArr3[0] && rfcVar3 != null) {
                        rfcVar3.a("cancelled");
                        zArr3[0] = true;
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ mv0(e0b e0bVar, rfc rfcVar, boolean[] zArr, boolean[] zArr2, Object obj, byte b) {
        this.a = b;
        this.c = rfcVar;
        this.b = zArr;
        this.d = zArr2;
        this.e = obj;
    }

    public /* synthetic */ mv0(boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, my0[] my0VarArr, my0[] my0VarArr2) {
        this.a = (byte) 1;
        this.b = zArr;
        this.c = inputtonconnectoauthsessionArr;
        this.d = my0VarArr;
        this.e = my0VarArr2;
    }
}
