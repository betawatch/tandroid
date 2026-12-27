// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lg5 implements xfe {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ lg5(ug5 ug5Var, bg5 bg5Var, spc spcVar, TL_wallet.tonConnectRequest tonconnectrequest, String str, byte[] bArr, long j, int i) {
        this.d = ug5Var;
        this.e = bg5Var;
        this.f = spcVar;
        this.g = tonconnectrequest;
        this.h = str;
        this.i = bArr;
        this.c = j;
        this.b = i;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ug5 ug5Var = (ug5) this.d;
                bg5 bg5Var = (bg5) this.e;
                spc spcVar = (spc) this.f;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) this.g;
                String str = (String) this.h;
                byte[] bArr = (byte[]) this.i;
                long j = this.c;
                int i = this.b;
                qe5 qe5Var = (qe5) obj;
                String str2 = (String) obj2;
                ug5Var.getClass();
                if (qe5Var != null && str2 == null) {
                    qe5 b = qe5Var.b();
                    Utilities.e.b(new uu0(ug5Var, spcVar, tonconnectrequest, b, str, bArr, new ui2(b, bg5Var, (byte) 25), j, i));
                    break;
                } else {
                    ug5Var.h = false;
                    if (str2 == null) {
                        str2 = "Recovery phrase is unavailable";
                    }
                    bg5Var.a(null, str2);
                    break;
                }
            default:
                hdb hdbVar = (hdb) this.d;
                uab uabVar = (uab) this.e;
                c cVar = (c) this.f;
                int i2 = this.b;
                long j2 = this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.g;
                jt2 jt2Var = (jt2) this.h;
                xm7 xm7Var = (xm7) this.i;
                inc incVar = (inc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (incVar != null) {
                    if (cVar.C() >= incVar.amount) {
                        cVar.j(wp7.w1(i2).b2(Long.valueOf(j2)), cVar.g(tL_starGiftUnique), incVar, new qt9(hdbVar, uabVar, (byte) 16), new zi1(hdbVar, jt2Var, tL_starGiftUnique, xm7Var, i2, j2));
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hdbVar.K0, hdbVar.getContext());
                        alertDialog$Builder.a.V = oo6.M0(2131742508, null);
                        alertDialog$Builder.a.X = oo6.V(null, null, 2131742507, c.t(incVar.amount, false));
                        alertDialog$Builder.g(oo6.M0(2131742506, null), null);
                        alertDialog$Builder.j(oo6.M0(2131742350, null), new qi(hdbVar, i2, (byte) 22));
                        alertDialog$Builder.o();
                        uabVar.run();
                        break;
                    }
                } else {
                    hdbVar.U0().g0(tL_error, false);
                    uabVar.run();
                    break;
                }
        }
    }

    public /* synthetic */ lg5(hdb hdbVar, uab uabVar, c cVar, int i, long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, jt2 jt2Var, xm7 xm7Var) {
        this.d = hdbVar;
        this.e = uabVar;
        this.f = cVar;
        this.b = i;
        this.c = j;
        this.g = tL_starGiftUnique;
        this.h = jt2Var;
        this.i = xm7Var;
    }
}
