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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jb5 implements vmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ jb5(int i, c cVar, jr7 jr7Var, wb5 wb5Var, String str, byte[] bArr, byte[] bArr2, cyb cybVar) {
        this.c = i;
        this.d = cVar;
        this.e = wb5Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                wb5 wb5Var = (wb5) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!wb5Var.e || wb5Var.d) {
                    if (sendtransfer != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(sendtransfer, new tc((byte) 0), new bn4(i, cVar, this.b, bArr, bArr2, sendtransfer, wb5Var));
                        break;
                    } else {
                        if (str == null) {
                            str = ki6.M0(2131742457, null);
                        }
                        m41.c0(str);
                        wb5Var.d = false;
                        if (!wb5Var.f) {
                            wb5Var.f = true;
                            wb5Var.b.a();
                        }
                        if (!wb5Var.e) {
                            wb5Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                t08 t08Var = (t08) obj6;
                Context context = (Context) obj5;
                cyb cybVar = (cyb) obj4;
                m41 m41Var = (m41) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = g18.c;
                String str2 = this.b;
                int i2 = this.c;
                if (updates == null) {
                    hashMap.remove(str2);
                    g18.c();
                    y18.w(context, i2, cybVar, m41Var, tL_error, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    g18.c();
                    oj7.s1(i2).Z3(updates, false);
                    if (t08Var != null) {
                        t08Var.run();
                    }
                    e41 Q = g18.h().Q(R.raw.contact_check, 36, ki6.M0(2131749530, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                cyb cybVar2 = (cyb) obj4;
                d1b d1bVar = (d1b) obj3;
                z85 z85Var = (z85) obj;
                Boolean bool = (Boolean) obj2;
                z85Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                z85Var.i = tL_starGiftUnique;
                int i3 = this.c;
                x08 x08Var = new x08(context2, i3, tL_starGiftUnique, cybVar2);
                String str3 = this.b;
                x08Var.b1(ki6.M0(bool.booleanValue() ? 2131749441 : 2131749442, null), ki6.a0(null, null, 2131749823, str3));
                x08Var.U1.g(ki6.M0(2131749468, null), y18.l(z85Var.b), null, null);
                x08Var.Y0(ki6.M0(2131750383, null));
                x08Var.l2 = 2131749543;
                x08Var.Z0(z85Var);
                x08Var.X0(new qa6((Object) d1bVar, (Object) tL_starGiftUnique, (Object) str3, i3, (byte) 18), new o85(tL_starGiftUnique, str3, (byte) 16), new l18(context2, i3, cybVar2, x08Var, bool, (byte) 1));
                x08Var.show();
                break;
        }
    }

    public /* synthetic */ jb5(String str, int i, t08 t08Var, Context context, cyb cybVar, m41 m41Var) {
        this.b = str;
        this.c = i;
        this.d = t08Var;
        this.e = context;
        this.f = cybVar;
        this.g = m41Var;
    }

    public /* synthetic */ jb5(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, cyb cybVar, String str, d1b d1bVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = cybVar;
        this.b = str;
        this.g = d1bVar;
    }
}
