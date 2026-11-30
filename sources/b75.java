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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b75 implements ggc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ b75(int i, c cVar, fn7 fn7Var, n75 n75Var, String str, byte[] bArr, byte[] bArr2, trb trbVar) {
        this.c = i;
        this.d = cVar;
        this.e = n75Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                n75 n75Var = (n75) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!n75Var.e || n75Var.d) {
                    if (sendtransfer != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(sendtransfer, new ic((byte) 0), new ek4(i, cVar, this.b, bArr, bArr2, sendtransfer, n75Var));
                        break;
                    } else {
                        if (str == null) {
                            str = xd6.M0(2131742550, null);
                        }
                        e31.c0(str);
                        n75Var.d = false;
                        if (!n75Var.f) {
                            n75Var.f = true;
                            n75Var.b.a();
                        }
                        if (!n75Var.e) {
                            n75Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                lv7 lv7Var = (lv7) obj6;
                Context context = (Context) obj5;
                trb trbVar = (trb) obj4;
                e31 e31Var = (e31) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = yv7.c;
                String str2 = this.b;
                int i2 = this.c;
                if (updates == null) {
                    hashMap.remove(str2);
                    yv7.c();
                    lw7.u(context, i2, trbVar, e31Var, tL_error, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    yv7.c();
                    ef7.s1(i2).Y3(updates, false);
                    if (lv7Var != null) {
                        lv7Var.run();
                    }
                    w21 Q = yv7.h().Q(R.raw.contact_check, 36, xd6.M0(2131749555, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                trb trbVar2 = (trb) obj4;
                dva dvaVar = (dva) obj3;
                s45 s45Var = (s45) obj;
                Boolean bool = (Boolean) obj2;
                s45Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                s45Var.i = tL_starGiftUnique;
                int i3 = this.c;
                pv7 pv7Var = new pv7(context2, i3, tL_starGiftUnique, trbVar2);
                String str3 = this.b;
                pv7Var.h1(xd6.M0(bool.booleanValue() ? 2131749466 : 2131749467, null), xd6.a0(null, null, 2131749824, str3));
                pv7Var.Y1.g(xd6.M0(2131749493, null), lw7.j(s45Var.b), null, null);
                pv7Var.e1(xd6.M0(2131750385, null));
                pv7Var.p2 = 2131749568;
                pv7Var.f1(s45Var);
                pv7Var.d1(new d66((Object) dvaVar, (Object) tL_starGiftUnique, (Object) str3, i3, (byte) 15), new c55(tL_starGiftUnique, str3, (byte) 14), new aw7(context2, i3, trbVar2, pv7Var, bool, (byte) 1));
                pv7Var.show();
                break;
        }
    }

    public /* synthetic */ b75(String str, int i, lv7 lv7Var, Context context, trb trbVar, e31 e31Var) {
        this.b = str;
        this.c = i;
        this.d = lv7Var;
        this.e = context;
        this.f = trbVar;
        this.g = e31Var;
    }

    public /* synthetic */ b75(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, trb trbVar, String str, dva dvaVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = trbVar;
        this.b = str;
        this.g = dvaVar;
    }
}
