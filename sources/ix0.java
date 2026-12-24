// default package

import android.content.DialogInterface;
import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ix0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ix0(my0 my0Var, boolean[] zArr, jy0 jy0Var, String str) {
        this.a = (byte) 0;
        this.c = my0Var;
        this.b = zArr;
        this.d = jy0Var;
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
                my0 my0Var = (my0) obj3;
                jy0 jy0Var = (jy0) obj2;
                String str = (String) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    my0Var.u(jy0Var, "requested_chat_failed", my0.x(str, "req_id"));
                    break;
                }
                break;
            case 1:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj3;
                i01[] i01VarArr = (i01[]) obj2;
                i01[] i01VarArr2 = (i01[]) obj;
                zArr[0] = true;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = inputtonconnectoauthsessionArr[0];
                if (inputtonconnectoauthsession != null) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    inputtonconnectoauthsessionArr[0] = null;
                }
                i01 i01Var = i01VarArr[0];
                if (i01Var != null) {
                    i01Var.dismiss();
                    i01VarArr[0] = null;
                }
                t68.a = null;
                i01 i01Var2 = i01VarArr2[0];
                if (i01Var2 != null) {
                    i01Var2.dismiss();
                    i01VarArr2[0] = null;
                    break;
                }
                break;
            case 2:
                kyc kycVar = (kyc) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                dyc dycVar = (dyc) obj;
                if (kycVar != null && !zArr[0]) {
                    kycVar.a(Boolean.FALSE);
                    if (!zArr2[0]) {
                        dycVar.a("cancelled", 0L);
                        zArr2[0] = true;
                        break;
                    }
                }
                break;
            default:
                kyc kycVar2 = (kyc) obj3;
                boolean[] zArr3 = (boolean[]) obj2;
                kyc kycVar3 = (kyc) obj;
                if (kycVar2 != null && !zArr[0]) {
                    kycVar2.a(Boolean.FALSE);
                    if (!zArr3[0] && kycVar3 != null) {
                        kycVar3.a("cancelled");
                        zArr3[0] = true;
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ix0(ygb ygbVar, kyc kycVar, boolean[] zArr, boolean[] zArr2, Object obj, byte b) {
        this.a = b;
        this.c = kycVar;
        this.b = zArr;
        this.d = zArr2;
        this.e = obj;
    }

    public /* synthetic */ ix0(boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, i01[] i01VarArr, i01[] i01VarArr2) {
        this.a = (byte) 1;
        this.b = zArr;
        this.c = inputtonconnectoauthsessionArr;
        this.d = i01VarArr;
        this.e = i01VarArr2;
    }
}
