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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t85 implements jic {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ t85(int i, c cVar, vo7 vo7Var, f95 f95Var, String str, byte[] bArr, byte[] bArr2, stb stbVar) {
        this.c = i;
        this.d = cVar;
        this.e = f95Var;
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
                f95 f95Var = (f95) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!f95Var.e || f95Var.d) {
                    if (sendtransfer != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(sendtransfer, new pc((byte) 0), new ul4(i, cVar, this.b, bArr, bArr2, sendtransfer, f95Var));
                        break;
                    } else {
                        if (str == null) {
                            str = pf6.M0(2131742544, null);
                        }
                        b41.c0(str);
                        f95Var.d = false;
                        if (!f95Var.f) {
                            f95Var.f = true;
                            f95Var.b.a();
                        }
                        if (!f95Var.e) {
                            f95Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                gx7 gx7Var = (gx7) obj6;
                Context context = (Context) obj5;
                stb stbVar = (stb) obj4;
                b41 b41Var = (b41) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = tx7.c;
                String str2 = this.b;
                int i2 = this.c;
                if (updates == null) {
                    hashMap.remove(str2);
                    tx7.c();
                    gy7.u(context, i2, stbVar, b41Var, tL_error, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    tx7.c();
                    zg7.s1(i2).X3(updates, false);
                    if (gx7Var != null) {
                        gx7Var.run();
                    }
                    t31 Q = tx7.h().Q(R.raw.contact_check, 36, pf6.M0(2131749555, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                stb stbVar2 = (stb) obj4;
                bxa bxaVar = (bxa) obj3;
                k65 k65Var = (k65) obj;
                Boolean bool = (Boolean) obj2;
                k65Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                k65Var.i = tL_starGiftUnique;
                int i3 = this.c;
                kx7 kx7Var = new kx7(context2, i3, tL_starGiftUnique, stbVar2);
                String str3 = this.b;
                kx7Var.b1(pf6.M0(bool.booleanValue() ? 2131749466 : 2131749467, null), pf6.a0(null, null, 2131749824, str3));
                kx7Var.U1.g(pf6.M0(2131749493, null), gy7.j(k65Var.b), null, null);
                kx7Var.Y0(pf6.M0(2131750385, null));
                kx7Var.l2 = 2131749568;
                kx7Var.Z0(k65Var);
                kx7Var.X0(new v76((Object) bxaVar, (Object) tL_starGiftUnique, (Object) str3, i3, (byte) 16), new u65(tL_starGiftUnique, str3, (byte) 14), new vx7(context2, i3, stbVar2, kx7Var, bool, (byte) 1));
                kx7Var.show();
                break;
        }
    }

    public /* synthetic */ t85(String str, int i, gx7 gx7Var, Context context, stb stbVar, b41 b41Var) {
        this.b = str;
        this.c = i;
        this.d = gx7Var;
        this.e = context;
        this.f = stbVar;
        this.g = b41Var;
    }

    public /* synthetic */ t85(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, stb stbVar, String str, bxa bxaVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = stbVar;
        this.b = str;
        this.g = bxaVar;
    }
}
