// default package

import android.content.DialogInterface;
import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jw0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jw0(nx0 nx0Var, boolean[] zArr, kx0 kx0Var, String str) {
        this.a = (byte) 0;
        this.c = nx0Var;
        this.b = zArr;
        this.d = kx0Var;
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
                nx0 nx0Var = (nx0) obj3;
                kx0 kx0Var = (kx0) obj2;
                String str = (String) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    nx0Var.u(kx0Var, "requested_chat_failed", nx0.x(str, "req_id"));
                    break;
                }
                break;
            case 1:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj3;
                jz0[] jz0VarArr = (jz0[]) obj2;
                jz0[] jz0VarArr2 = (jz0[]) obj;
                zArr[0] = true;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = inputtonconnectoauthsessionArr[0];
                if (inputtonconnectoauthsession != null) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    inputtonconnectoauthsessionArr[0] = null;
                }
                jz0 jz0Var = jz0VarArr[0];
                if (jz0Var != null) {
                    jz0Var.dismiss();
                    jz0VarArr[0] = null;
                }
                e58.a = null;
                jz0 jz0Var2 = jz0VarArr2[0];
                if (jz0Var2 != null) {
                    jz0Var2.dismiss();
                    jz0VarArr2[0] = null;
                    break;
                }
                break;
            case 2:
                yvc yvcVar = (yvc) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                rvc rvcVar = (rvc) obj;
                if (yvcVar != null && !zArr[0]) {
                    yvcVar.a(Boolean.FALSE);
                    if (!zArr2[0]) {
                        rvcVar.a("cancelled", 0L);
                        zArr2[0] = true;
                        break;
                    }
                }
                break;
            default:
                yvc yvcVar2 = (yvc) obj3;
                boolean[] zArr3 = (boolean[]) obj2;
                yvc yvcVar3 = (yvc) obj;
                if (yvcVar2 != null && !zArr[0]) {
                    yvcVar2.a(Boolean.FALSE);
                    if (!zArr3[0] && yvcVar3 != null) {
                        yvcVar3.a("cancelled");
                        zArr3[0] = true;
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ jw0(afb afbVar, yvc yvcVar, boolean[] zArr, boolean[] zArr2, Object obj, byte b) {
        this.a = b;
        this.c = yvcVar;
        this.b = zArr;
        this.d = zArr2;
        this.e = obj;
    }

    public /* synthetic */ jw0(boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, jz0[] jz0VarArr, jz0[] jz0VarArr2) {
        this.a = (byte) 1;
        this.b = zArr;
        this.c = inputtonconnectoauthsessionArr;
        this.d = jz0VarArr;
        this.e = jz0VarArr2;
    }
}
