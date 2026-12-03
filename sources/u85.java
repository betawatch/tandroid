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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u85 implements jic {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ u85(int i, c cVar, vo7 vo7Var, g95 g95Var, String str, byte[] bArr, byte[] bArr2, stb stbVar) {
        this.c = i;
        this.d = cVar;
        this.e = g95Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                g95 g95Var = (g95) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!g95Var.e || g95Var.d) {
                    if (sendtransfer != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(sendtransfer, new qc((byte) 0), new ul4(i, cVar, this.b, bArr, bArr2, sendtransfer, g95Var));
                        break;
                    } else {
                        if (str == null) {
                            str = qf6.M0(2131742541, null);
                        }
                        c41.c0(str);
                        g95Var.d = false;
                        if (!g95Var.f) {
                            g95Var.f = true;
                            g95Var.b.a();
                        }
                        if (!g95Var.e) {
                            g95Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                gx7 gx7Var = (gx7) obj6;
                Context context = (Context) obj5;
                stb stbVar = (stb) obj4;
                c41 c41Var = (c41) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = tx7.c;
                String str2 = this.b;
                int i2 = this.c;
                if (updates == null) {
                    hashMap.remove(str2);
                    tx7.c();
                    gy7.v(context, i2, stbVar, c41Var, tL_error, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    tx7.c();
                    ah7.s1(i2).Z3(updates, false);
                    if (gx7Var != null) {
                        gx7Var.run();
                    }
                    u31 Q = tx7.h().Q(R.raw.contact_check, 36, qf6.M0(2131749555, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                stb stbVar2 = (stb) obj4;
                bxa bxaVar = (bxa) obj3;
                l65 l65Var = (l65) obj;
                Boolean bool = (Boolean) obj2;
                l65Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                l65Var.i = tL_starGiftUnique;
                int i3 = this.c;
                kx7 kx7Var = new kx7(context2, i3, tL_starGiftUnique, stbVar2);
                String str3 = this.b;
                kx7Var.b1(qf6.M0(bool.booleanValue() ? 2131749466 : 2131749467, null), qf6.a0(null, null, 2131749824, str3));
                kx7Var.U1.g(qf6.M0(2131749493, null), gy7.k(l65Var.b), null, null);
                kx7Var.Y0(qf6.M0(2131750385, null));
                kx7Var.l2 = 2131749568;
                kx7Var.Z0(l65Var);
                kx7Var.X0(new w76((Object) bxaVar, (Object) tL_starGiftUnique, (Object) str3, i3, (byte) 16), new v65(tL_starGiftUnique, str3, (byte) 14), new vx7(context2, i3, stbVar2, kx7Var, bool, (byte) 1));
                kx7Var.show();
                break;
        }
    }

    public /* synthetic */ u85(String str, int i, gx7 gx7Var, Context context, stb stbVar, c41 c41Var) {
        this.b = str;
        this.c = i;
        this.d = gx7Var;
        this.e = context;
        this.f = stbVar;
        this.g = c41Var;
    }

    public /* synthetic */ u85(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, stb stbVar, String str, bxa bxaVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = stbVar;
        this.b = str;
        this.g = bxaVar;
    }
}
