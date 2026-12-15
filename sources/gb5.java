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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gb5 implements smc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ gb5(int i, c cVar, hr7 hr7Var, tb5 tb5Var, String str, byte[] bArr, byte[] bArr2, ayb aybVar) {
        this.c = i;
        this.d = cVar;
        this.e = tb5Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // smc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                tb5 tb5Var = (tb5) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!tb5Var.e || tb5Var.d) {
                    if (sendtransfer != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(sendtransfer, new tc((byte) 0), new bn4(i, cVar, this.b, bArr, bArr2, sendtransfer, tb5Var));
                        break;
                    } else {
                        if (str == null) {
                            str = ii6.M0(2131742457, null);
                        }
                        m41.c0(str);
                        tb5Var.d = false;
                        if (!tb5Var.f) {
                            tb5Var.f = true;
                            tb5Var.b.a();
                        }
                        if (!tb5Var.e) {
                            tb5Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                r08 r08Var = (r08) obj6;
                Context context = (Context) obj5;
                ayb aybVar = (ayb) obj4;
                m41 m41Var = (m41) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = e18.c;
                String str2 = this.b;
                int i2 = this.c;
                if (updates == null) {
                    hashMap.remove(str2);
                    e18.c();
                    w18.w(context, i2, aybVar, m41Var, tL_error, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    e18.c();
                    mj7.s1(i2).Z3(updates, false);
                    if (r08Var != null) {
                        r08Var.run();
                    }
                    e41 Q = e18.h().Q(R.raw.contact_check, 36, ii6.M0(2131749530, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                ayb aybVar2 = (ayb) obj4;
                b1b b1bVar = (b1b) obj3;
                x85 x85Var = (x85) obj;
                Boolean bool = (Boolean) obj2;
                x85Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                x85Var.i = tL_starGiftUnique;
                int i3 = this.c;
                v08 v08Var = new v08(context2, i3, tL_starGiftUnique, aybVar2);
                String str3 = this.b;
                v08Var.b1(ii6.M0(bool.booleanValue() ? 2131749441 : 2131749442, null), ii6.a0(null, null, 2131749823, str3));
                v08Var.U1.g(ii6.M0(2131749468, null), w18.l(x85Var.b), null, null);
                v08Var.Y0(ii6.M0(2131750383, null));
                v08Var.l2 = 2131749543;
                v08Var.Z0(x85Var);
                v08Var.X0(new oa6((Object) b1bVar, (Object) tL_starGiftUnique, (Object) str3, i3, (byte) 18), new m85(tL_starGiftUnique, str3, (byte) 16), new j18(context2, i3, aybVar2, v08Var, bool, (byte) 1));
                v08Var.show();
                break;
        }
    }

    public /* synthetic */ gb5(String str, int i, r08 r08Var, Context context, ayb aybVar, m41 m41Var) {
        this.b = str;
        this.c = i;
        this.d = r08Var;
        this.e = context;
        this.f = aybVar;
        this.g = m41Var;
    }

    public /* synthetic */ gb5(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, ayb aybVar, String str, b1b b1bVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = aybVar;
        this.b = str;
        this.g = b1bVar;
    }
}
