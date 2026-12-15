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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fb5 implements qmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ fb5(int i, c cVar, gr7 gr7Var, sb5 sb5Var, String str, byte[] bArr, byte[] bArr2, yxb yxbVar) {
        this.c = i;
        this.d = cVar;
        this.e = sb5Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // qmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                sb5 sb5Var = (sb5) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!sb5Var.e || sb5Var.d) {
                    if (sendtransfer != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(sendtransfer, new tc((byte) 0), new an4(i, cVar, this.b, bArr, bArr2, sendtransfer, sb5Var));
                        break;
                    } else {
                        if (str == null) {
                            str = hi6.M0(2131742457, null);
                        }
                        m41.c0(str);
                        sb5Var.d = false;
                        if (!sb5Var.f) {
                            sb5Var.f = true;
                            sb5Var.b.a();
                        }
                        if (!sb5Var.e) {
                            sb5Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                q08 q08Var = (q08) obj6;
                Context context = (Context) obj5;
                yxb yxbVar = (yxb) obj4;
                m41 m41Var = (m41) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = d18.c;
                String str2 = this.b;
                int i2 = this.c;
                if (updates == null) {
                    hashMap.remove(str2);
                    d18.c();
                    v18.w(context, i2, yxbVar, m41Var, tL_error, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    d18.c();
                    lj7.s1(i2).Z3(updates, false);
                    if (q08Var != null) {
                        q08Var.run();
                    }
                    e41 Q = d18.h().Q(R.raw.contact_check, 36, hi6.M0(2131749530, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                yxb yxbVar2 = (yxb) obj4;
                a1b a1bVar = (a1b) obj3;
                w85 w85Var = (w85) obj;
                Boolean bool = (Boolean) obj2;
                w85Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                w85Var.i = tL_starGiftUnique;
                int i3 = this.c;
                u08 u08Var = new u08(context2, i3, tL_starGiftUnique, yxbVar2);
                String str3 = this.b;
                u08Var.b1(hi6.M0(bool.booleanValue() ? 2131749441 : 2131749442, null), hi6.a0(null, null, 2131749823, str3));
                u08Var.U1.g(hi6.M0(2131749468, null), v18.l(w85Var.b), null, null);
                u08Var.Y0(hi6.M0(2131750383, null));
                u08Var.l2 = 2131749543;
                u08Var.Z0(w85Var);
                u08Var.X0(new na6((Object) a1bVar, (Object) tL_starGiftUnique, (Object) str3, i3, (byte) 18), new l85(tL_starGiftUnique, str3, (byte) 16), new i18(context2, i3, yxbVar2, u08Var, bool, (byte) 1));
                u08Var.show();
                break;
        }
    }

    public /* synthetic */ fb5(String str, int i, q08 q08Var, Context context, yxb yxbVar, m41 m41Var) {
        this.b = str;
        this.c = i;
        this.d = q08Var;
        this.e = context;
        this.f = yxbVar;
        this.g = m41Var;
    }

    public /* synthetic */ fb5(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, yxb yxbVar, String str, a1b a1bVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = yxbVar;
        this.b = str;
        this.g = a1bVar;
    }
}
