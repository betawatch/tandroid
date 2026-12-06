// default package

import android.content.DialogInterface;
import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qv0(uw0 uw0Var, boolean[] zArr, sw0 sw0Var, String str) {
        this.a = (byte) 0;
        this.c = uw0Var;
        this.b = zArr;
        this.d = sw0Var;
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
                uw0 uw0Var = (uw0) obj3;
                sw0 sw0Var = (sw0) obj2;
                String str = (String) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    uw0Var.u(sw0Var, "requested_chat_failed", uw0.x(str, "req_id"));
                    break;
                }
                break;
            case 1:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj3;
                qy0[] qy0VarArr = (qy0[]) obj2;
                qy0[] qy0VarArr2 = (qy0[]) obj;
                zArr[0] = true;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = inputtonconnectoauthsessionArr[0];
                if (inputtonconnectoauthsession != null) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    inputtonconnectoauthsessionArr[0] = null;
                }
                qy0 qy0Var = qy0VarArr[0];
                if (qy0Var != null) {
                    qy0Var.dismiss();
                    qy0VarArr[0] = null;
                }
                ix7.a = null;
                qy0 qy0Var2 = qy0VarArr2[0];
                if (qy0Var2 != null) {
                    qy0Var2.dismiss();
                    qy0VarArr2[0] = null;
                    break;
                }
                break;
            case 2:
                mkc mkcVar = (mkc) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                fkc fkcVar = (fkc) obj;
                if (mkcVar != null && !zArr[0]) {
                    mkcVar.a(Boolean.FALSE);
                    if (!zArr2[0]) {
                        fkcVar.a("cancelled", 0L);
                        zArr2[0] = true;
                        break;
                    }
                }
                break;
            default:
                mkc mkcVar2 = (mkc) obj3;
                boolean[] zArr3 = (boolean[]) obj2;
                mkc mkcVar3 = (mkc) obj;
                if (mkcVar2 != null && !zArr[0]) {
                    mkcVar2.a(Boolean.FALSE);
                    if (!zArr3[0] && mkcVar3 != null) {
                        mkcVar3.a("cancelled");
                        zArr3[0] = true;
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ qv0(x4b x4bVar, mkc mkcVar, boolean[] zArr, boolean[] zArr2, Object obj, byte b) {
        this.a = b;
        this.c = mkcVar;
        this.b = zArr;
        this.d = zArr2;
        this.e = obj;
    }

    public /* synthetic */ qv0(boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, qy0[] qy0VarArr, qy0[] qy0VarArr2) {
        this.a = (byte) 1;
        this.b = zArr;
        this.c = inputtonconnectoauthsessionArr;
        this.d = qy0VarArr;
        this.e = qy0VarArr2;
    }
}
