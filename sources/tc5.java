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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc5 implements w7f {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ tc5(int i, c cVar, or7 or7Var, fd5 fd5Var, String str, byte[] bArr, byte[] bArr2, wie wieVar) {
        this.c = i;
        this.d = cVar;
        this.e = fd5Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                fd5 fd5Var = (fd5) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                fce fceVar = (fce) obj;
                String str = (String) obj2;
                if (!fd5Var.e || fd5Var.d) {
                    if (fceVar != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(fceVar, new lc((byte) 0), new vn4(i, cVar, this.b, bArr, bArr2, fceVar, fd5Var));
                        break;
                    } else {
                        if (str == null) {
                            str = ki6.M0(2131742346, null);
                        }
                        u41.c0(str);
                        fd5Var.d = false;
                        if (!fd5Var.f) {
                            fd5Var.f = true;
                            fd5Var.b.a();
                        }
                        if (!fd5Var.e) {
                            fd5Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                y08 y08Var = (y08) obj6;
                Context context = (Context) obj5;
                wie wieVar = (wie) obj4;
                u41 u41Var = (u41) obj3;
                ezc ezcVar = (ezc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = l18.c;
                String str2 = this.b;
                int i2 = this.c;
                if (ezcVar == null) {
                    hashMap.remove(str2);
                    l18.c();
                    d28.w(context, i2, wieVar, u41Var, tL_error, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    l18.c();
                    gj7.w1(i2).f4(ezcVar, false);
                    if (y08Var != null) {
                        y08Var.run();
                    }
                    n41 Q = l18.h().Q(R.raw.contact_check, 36, ki6.M0(2131749463, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                wie wieVar2 = (wie) obj4;
                lza lzaVar = (lza) obj3;
                ma5 ma5Var = (ma5) obj;
                Boolean bool = (Boolean) obj2;
                ma5Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                ma5Var.i = tL_starGiftUnique;
                int i3 = this.c;
                c18 c18Var = new c18(context2, i3, tL_starGiftUnique, wieVar2);
                String str3 = this.b;
                c18Var.c1(ki6.M0(bool.booleanValue() ? 2131749374 : 2131749375, null), ki6.a0(null, null, 2131749752, str3));
                c18Var.X1.g(ki6.M0(2131749401, null), d28.l(ma5Var.b), null, null);
                c18Var.Z0(ki6.M0(2131750312, null));
                c18Var.o2 = 2131749476;
                c18Var.a1(ma5Var);
                c18Var.Y0(new ua6(lzaVar, tL_starGiftUnique, str3, i3, (byte) 16), new aa5(tL_starGiftUnique, str3, (byte) 18), new q18(context2, i3, wieVar2, c18Var, bool, (byte) 1));
                c18Var.show();
                break;
        }
    }

    public /* synthetic */ tc5(String str, int i, y08 y08Var, Context context, wie wieVar, u41 u41Var) {
        this.b = str;
        this.c = i;
        this.d = y08Var;
        this.e = context;
        this.f = wieVar;
        this.g = u41Var;
    }

    public /* synthetic */ tc5(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, wie wieVar, String str, lza lzaVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = wieVar;
        this.b = str;
        this.g = lzaVar;
    }
}
