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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c95 implements yjc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ c95(int i, c cVar, gp7 gp7Var, o95 o95Var, String str, byte[] bArr, byte[] bArr2, hvb hvbVar) {
        this.c = i;
        this.d = cVar;
        this.e = o95Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                o95 o95Var = (o95) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!o95Var.e || o95Var.d) {
                    if (sendtransfer != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(sendtransfer, new qc((byte) 0), new em4(i, cVar, this.b, bArr, bArr2, sendtransfer, o95Var));
                        break;
                    } else {
                        if (str == null) {
                            str = ag6.M0(2131742499, null);
                        }
                        c41.c0(str);
                        o95Var.d = false;
                        if (!o95Var.f) {
                            o95Var.f = true;
                            o95Var.b.a();
                        }
                        if (!o95Var.e) {
                            o95Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                py7 py7Var = (py7) obj6;
                Context context = (Context) obj5;
                hvb hvbVar = (hvb) obj4;
                c41 c41Var = (c41) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = cz7.c;
                String str2 = this.b;
                int i2 = this.c;
                if (updates == null) {
                    hashMap.remove(str2);
                    cz7.c();
                    pz7.v(context, i2, hvbVar, c41Var, tL_error, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    cz7.c();
                    kh7.s1(i2).Z3(updates, false);
                    if (py7Var != null) {
                        py7Var.run();
                    }
                    u31 Q = cz7.h().Q(R.raw.contact_check, 36, ag6.M0(2131749555, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                hvb hvbVar2 = (hvb) obj4;
                pya pyaVar = (pya) obj3;
                t65 t65Var = (t65) obj;
                Boolean bool = (Boolean) obj2;
                t65Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                t65Var.i = tL_starGiftUnique;
                int i3 = this.c;
                ty7 ty7Var = new ty7(context2, i3, tL_starGiftUnique, hvbVar2);
                String str3 = this.b;
                ty7Var.b1(ag6.M0(bool.booleanValue() ? 2131749466 : 2131749467, null), ag6.a0(null, null, 2131749824, str3));
                ty7Var.U1.g(ag6.M0(2131749493, null), pz7.k(t65Var.b), null, null);
                ty7Var.Y0(ag6.M0(2131750385, null));
                ty7Var.l2 = 2131749568;
                ty7Var.Z0(t65Var);
                ty7Var.X0(new g86((Object) pyaVar, (Object) tL_starGiftUnique, (Object) str3, i3, (byte) 16), new d75(tL_starGiftUnique, str3, (byte) 14), new ez7(context2, i3, hvbVar2, ty7Var, bool, (byte) 1));
                ty7Var.show();
                break;
        }
    }

    public /* synthetic */ c95(String str, int i, py7 py7Var, Context context, hvb hvbVar, c41 c41Var) {
        this.b = str;
        this.c = i;
        this.d = py7Var;
        this.e = context;
        this.f = hvbVar;
        this.g = c41Var;
    }

    public /* synthetic */ c95(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, hvb hvbVar, String str, pya pyaVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = hvbVar;
        this.b = str;
        this.g = pyaVar;
    }
}
