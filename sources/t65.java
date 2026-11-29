// default package

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t65 implements kfc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ t65(int i, c cVar, ym7 ym7Var, f75 f75Var, String str, byte[] bArr, byte[] bArr2, wqb wqbVar) {
        this.c = i;
        this.d = cVar;
        this.e = f75Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                f75 f75Var = (f75) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!f75Var.e || f75Var.d) {
                    if (sendtransfer != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(sendtransfer, new lc((byte) 0), new gk4(i, cVar, this.b, bArr, bArr2, sendtransfer, f75Var));
                        break;
                    } else {
                        if (str == null) {
                            str = nd6.M0(2131742585, null);
                        }
                        d41.c0(str);
                        f75Var.d = false;
                        if (!f75Var.f) {
                            f75Var.f = true;
                            f75Var.b.a();
                        }
                        if (!f75Var.e) {
                            f75Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                nu7 nu7Var = (nu7) obj6;
                Context context = (Context) obj5;
                wqb wqbVar = (wqb) obj4;
                d41 d41Var = (d41) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = av7.c;
                String str2 = this.b;
                int i2 = this.c;
                if (updates == null) {
                    hashMap.remove(str2);
                    av7.c();
                    nv7.u(context, i2, wqbVar, d41Var, tL_error, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    av7.c();
                    ye7.t1(i2).Z3(updates, false);
                    if (nu7Var != null) {
                        nu7Var.run();
                    }
                    v31 Q = av7.h().Q(R.raw.contact_check, 36, nd6.M0(2131749531, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                wqb wqbVar2 = (wqb) obj4;
                eua euaVar = (eua) obj3;
                t45 t45Var = (t45) obj;
                Boolean bool = (Boolean) obj2;
                t45Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                t45Var.i = tL_starGiftUnique;
                int i3 = this.c;
                ru7 ru7Var = new ru7(context2, i3, tL_starGiftUnique, wqbVar2);
                String str3 = this.b;
                ru7Var.h1(nd6.M0(bool.booleanValue() ? 2131749442 : 2131749443, null), nd6.a0(null, null, 2131749800, str3));
                ru7Var.Y1.g(nd6.M0(2131749469, null), nv7.j(t45Var.b), null, null);
                ru7Var.e1(nd6.M0(2131750361, null));
                ru7Var.p2 = 2131749544;
                ru7Var.f1(t45Var);
                ru7Var.d1(new v56((Object) euaVar, (Object) tL_starGiftUnique, (Object) str3, i3, (byte) 16), new i45(tL_starGiftUnique, str3, (byte) 14), new cv7(context2, i3, wqbVar2, ru7Var, bool, (byte) 1));
                ru7Var.show();
                break;
        }
    }

    public /* synthetic */ t65(String str, int i, nu7 nu7Var, Context context, wqb wqbVar, d41 d41Var) {
        this.b = str;
        this.c = i;
        this.d = nu7Var;
        this.e = context;
        this.f = wqbVar;
        this.g = d41Var;
    }

    public /* synthetic */ t65(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, wqb wqbVar, String str, eua euaVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = wqbVar;
        this.b = str;
        this.g = euaVar;
    }
}
