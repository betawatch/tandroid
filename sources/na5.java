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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class na5 implements zkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ na5(int i, c cVar, uq7 uq7Var, za5 za5Var, String str, byte[] bArr, byte[] bArr2, iwb iwbVar) {
        this.c = i;
        this.d = cVar;
        this.e = za5Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                za5 za5Var = (za5) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!za5Var.e || za5Var.d) {
                    if (sendtransfer != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(sendtransfer, new tc((byte) 0), new km4(i, cVar, this.b, bArr, bArr2, sendtransfer, za5Var));
                        break;
                    } else {
                        if (str == null) {
                            str = kh6.M0(2131742491, null);
                        }
                        m41.c0(str);
                        za5Var.d = false;
                        if (!za5Var.f) {
                            za5Var.f = true;
                            za5Var.b.a();
                        }
                        if (!za5Var.e) {
                            za5Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                b08 b08Var = (b08) obj6;
                Context context = (Context) obj5;
                iwb iwbVar = (iwb) obj4;
                m41 m41Var = (m41) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = o08.c;
                String str2 = this.b;
                int i2 = this.c;
                if (updates == null) {
                    hashMap.remove(str2);
                    o08.c();
                    b18.v(context, i2, iwbVar, m41Var, tL_error, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    o08.c();
                    xi7.s1(i2).Z3(updates, false);
                    if (b08Var != null) {
                        b08Var.run();
                    }
                    e41 Q = o08.h().Q(R.raw.contact_check, 36, kh6.M0(2131749547, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                iwb iwbVar2 = (iwb) obj4;
                tza tzaVar = (tza) obj3;
                f85 f85Var = (f85) obj;
                Boolean bool = (Boolean) obj2;
                f85Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                f85Var.i = tL_starGiftUnique;
                int i3 = this.c;
                f08 f08Var = new f08(context2, i3, tL_starGiftUnique, iwbVar2);
                String str3 = this.b;
                f08Var.b1(kh6.M0(bool.booleanValue() ? 2131749458 : 2131749459, null), kh6.a0(null, null, 2131749826, str3));
                f08Var.U1.g(kh6.M0(2131749485, null), b18.k(f85Var.b), null, null);
                f08Var.Y0(kh6.M0(2131750386, null));
                f08Var.l2 = 2131749560;
                f08Var.Z0(f85Var);
                f08Var.X0(new r96((Object) tzaVar, (Object) tL_starGiftUnique, (Object) str3, i3, (byte) 18), new u75(tL_starGiftUnique, str3, (byte) 15), new q08(context2, i3, iwbVar2, f08Var, bool, (byte) 1));
                f08Var.show();
                break;
        }
    }

    public /* synthetic */ na5(String str, int i, b08 b08Var, Context context, iwb iwbVar, m41 m41Var) {
        this.b = str;
        this.c = i;
        this.d = b08Var;
        this.e = context;
        this.f = iwbVar;
        this.g = m41Var;
    }

    public /* synthetic */ na5(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, iwb iwbVar, String str, tza tzaVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = iwbVar;
        this.b = str;
        this.g = tzaVar;
    }
}
