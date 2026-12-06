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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class i95 implements fkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ i95(int i, c cVar, mp7 mp7Var, u95 u95Var, String str, byte[] bArr, byte[] bArr2, nvb nvbVar) {
        this.c = i;
        this.d = cVar;
        this.e = u95Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                u95 u95Var = (u95) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!u95Var.e || u95Var.d) {
                    if (sendtransfer != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(sendtransfer, new sc((byte) 0), new gm4(i, cVar, this.b, bArr, bArr2, sendtransfer, u95Var));
                        break;
                    } else {
                        if (str == null) {
                            str = fg6.M0(2131742500, null);
                        }
                        h41.c0(str);
                        u95Var.d = false;
                        if (!u95Var.f) {
                            u95Var.f = true;
                            u95Var.b.a();
                        }
                        if (!u95Var.e) {
                            u95Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                wy7 wy7Var = (wy7) obj6;
                Context context = (Context) obj5;
                nvb nvbVar = (nvb) obj4;
                h41 h41Var = (h41) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = jz7.c;
                String str2 = this.b;
                int i2 = this.c;
                if (updates == null) {
                    hashMap.remove(str2);
                    jz7.c();
                    wz7.v(context, i2, nvbVar, h41Var, tL_error, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    jz7.c();
                    qh7.s1(i2).Z3(updates, false);
                    if (wy7Var != null) {
                        wy7Var.run();
                    }
                    z31 Q = jz7.h().Q(R.raw.contact_check, 36, fg6.M0(2131749556, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                nvb nvbVar2 = (nvb) obj4;
                yya yyaVar = (yya) obj3;
                z65 z65Var = (z65) obj;
                Boolean bool = (Boolean) obj2;
                z65Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                z65Var.i = tL_starGiftUnique;
                int i3 = this.c;
                az7 az7Var = new az7(context2, i3, tL_starGiftUnique, nvbVar2);
                String str3 = this.b;
                az7Var.b1(fg6.M0(bool.booleanValue() ? 2131749467 : 2131749468, null), fg6.a0(null, null, 2131749825, str3));
                az7Var.U1.g(fg6.M0(2131749494, null), wz7.k(z65Var.b), null, null);
                az7Var.Y0(fg6.M0(2131750386, null));
                az7Var.l2 = 2131749569;
                az7Var.Z0(z65Var);
                az7Var.X0(new l86((Object) yyaVar, (Object) tL_starGiftUnique, (Object) str3, i3, (byte) 17), new j75(tL_starGiftUnique, str3, (byte) 14), new lz7(context2, i3, nvbVar2, az7Var, bool, (byte) 1));
                az7Var.show();
                break;
        }
    }

    public /* synthetic */ i95(String str, int i, wy7 wy7Var, Context context, nvb nvbVar, h41 h41Var) {
        this.b = str;
        this.c = i;
        this.d = wy7Var;
        this.e = context;
        this.f = nvbVar;
        this.g = h41Var;
    }

    public /* synthetic */ i95(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, nvb nvbVar, String str, yya yyaVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = nvbVar;
        this.b = str;
        this.g = yyaVar;
    }
}
