// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ng5 implements jhe {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ ng5(wg5 wg5Var, dg5 dg5Var, arc arcVar, TL_wallet.tonConnectRequest tonconnectrequest, String str, byte[] bArr, long j, int i) {
        this.d = wg5Var;
        this.e = dg5Var;
        this.f = arcVar;
        this.g = tonconnectrequest;
        this.h = str;
        this.i = bArr;
        this.c = j;
        this.b = i;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                wg5 wg5Var = (wg5) this.d;
                dg5 dg5Var = (dg5) this.e;
                arc arcVar = (arc) this.f;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) this.g;
                String str = (String) this.h;
                byte[] bArr = (byte[]) this.i;
                long j = this.c;
                int i = this.b;
                re5 re5Var = (re5) obj;
                String str2 = (String) obj2;
                wg5Var.getClass();
                if (re5Var != null && str2 == null) {
                    re5 b = re5Var.b();
                    Utilities.e.b(new uu0(wg5Var, arcVar, tonconnectrequest, b, str, bArr, new vi2(b, dg5Var, (byte) 25), j, i));
                    break;
                } else {
                    wg5Var.h = false;
                    if (str2 == null) {
                        str2 = "Recovery phrase is unavailable";
                    }
                    dg5Var.a(null, str2);
                    break;
                }
            default:
                geb gebVar = (geb) this.d;
                jbb jbbVar = (jbb) this.e;
                c cVar = (c) this.f;
                int i2 = this.b;
                long j2 = this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.g;
                kt2 kt2Var = (kt2) this.h;
                mn7 mn7Var = (mn7) this.i;
                qoc qocVar = (qoc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (qocVar != null) {
                    if (cVar.C() >= qocVar.amount) {
                        cVar.j(kq7.w1(i2).b2(Long.valueOf(j2)), cVar.g(tL_starGiftUnique), qocVar, new pu9(gebVar, jbbVar, (byte) 16), new aj1(gebVar, kt2Var, tL_starGiftUnique, mn7Var, i2, j2));
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gebVar.K0, gebVar.getContext());
                        alertDialog$Builder.a.V = qo6.M0(2131742508, null);
                        alertDialog$Builder.a.X = qo6.V(null, null, 2131742507, c.t(qocVar.amount, false));
                        alertDialog$Builder.g(qo6.M0(2131742506, null), null);
                        alertDialog$Builder.j(qo6.M0(2131742350, null), new qi(gebVar, i2, (byte) 22));
                        alertDialog$Builder.o();
                        jbbVar.run();
                        break;
                    }
                } else {
                    gebVar.U0().g0(tL_error, false);
                    jbbVar.run();
                    break;
                }
        }
    }

    public /* synthetic */ ng5(geb gebVar, jbb jbbVar, c cVar, int i, long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, kt2 kt2Var, mn7 mn7Var) {
        this.d = gebVar;
        this.e = jbbVar;
        this.f = cVar;
        this.b = i;
        this.c = j;
        this.g = tL_starGiftUnique;
        this.h = kt2Var;
        this.i = mn7Var;
    }
}
