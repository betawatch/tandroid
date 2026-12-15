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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class db5 implements jmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ db5(int i, c cVar, dr7 dr7Var, qb5 qb5Var, String str, byte[] bArr, byte[] bArr2, rxb rxbVar) {
        this.c = i;
        this.d = cVar;
        this.e = qb5Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                qb5 qb5Var = (qb5) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!qb5Var.e || qb5Var.d) {
                    if (sendtransfer != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(sendtransfer, new tc((byte) 0), new ym4(i, cVar, this.b, bArr, bArr2, sendtransfer, qb5Var));
                        break;
                    } else {
                        if (str == null) {
                            str = fi6.M0(2131742457, null);
                        }
                        m41.c0(str);
                        qb5Var.d = false;
                        if (!qb5Var.f) {
                            qb5Var.f = true;
                            qb5Var.b.a();
                        }
                        if (!qb5Var.e) {
                            qb5Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                n08 n08Var = (n08) obj6;
                Context context = (Context) obj5;
                rxb rxbVar = (rxb) obj4;
                m41 m41Var = (m41) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = a18.c;
                String str2 = this.b;
                int i2 = this.c;
                if (updates == null) {
                    hashMap.remove(str2);
                    a18.c();
                    s18.w(context, i2, rxbVar, m41Var, tL_error, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    a18.c();
                    ij7.s1(i2).Z3(updates, false);
                    if (n08Var != null) {
                        n08Var.run();
                    }
                    e41 Q = a18.h().Q(R.raw.contact_check, 36, fi6.M0(2131749530, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                rxb rxbVar2 = (rxb) obj4;
                x0b x0bVar = (x0b) obj3;
                u85 u85Var = (u85) obj;
                Boolean bool = (Boolean) obj2;
                u85Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                u85Var.i = tL_starGiftUnique;
                int i3 = this.c;
                r08 r08Var = new r08(context2, i3, tL_starGiftUnique, rxbVar2);
                String str3 = this.b;
                r08Var.b1(fi6.M0(bool.booleanValue() ? 2131749441 : 2131749442, null), fi6.a0(null, null, 2131749823, str3));
                r08Var.U1.g(fi6.M0(2131749468, null), s18.l(u85Var.b), null, null);
                r08Var.Y0(fi6.M0(2131750383, null));
                r08Var.l2 = 2131749543;
                r08Var.Z0(u85Var);
                r08Var.X0(new la6((Object) x0bVar, (Object) tL_starGiftUnique, (Object) str3, i3, (byte) 18), new j85(tL_starGiftUnique, str3, (byte) 16), new f18(context2, i3, rxbVar2, r08Var, bool, (byte) 1));
                r08Var.show();
                break;
        }
    }

    public /* synthetic */ db5(String str, int i, n08 n08Var, Context context, rxb rxbVar, m41 m41Var) {
        this.b = str;
        this.c = i;
        this.d = n08Var;
        this.e = context;
        this.f = rxbVar;
        this.g = m41Var;
    }

    public /* synthetic */ db5(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, rxb rxbVar, String str, x0b x0bVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = rxbVar;
        this.b = str;
        this.g = x0bVar;
    }
}
