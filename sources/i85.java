// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i85 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t85 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ i85(t85 t85Var, Object obj, long j, int i, byte b) {
        this.a = b;
        this.b = t85Var;
        this.e = obj;
        this.c = j;
        this.d = i;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        final long j;
        final int i;
        final TL_wallet.tonConnectRequest tonconnectrequest;
        TL_wallet.tonConnectSession tonconnectsession;
        byte b = this.a;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                final z75 z75Var = (z75) obj3;
                final TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                final t85 t85Var = this.b;
                c cVar = t85Var.b;
                if (tL_error == null && tonconnectpending != null) {
                    ArrayList<TL_wallet.tonConnectRequest> arrayList = tonconnectpending.requests;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        j = this.c;
                        i = this.d;
                        if (i2 < size) {
                            TL_wallet.tonConnectRequest tonconnectrequest2 = arrayList.get(i2);
                            i2++;
                            TL_wallet.tonConnectRequest tonconnectrequest3 = tonconnectrequest2;
                            if (tonconnectrequest3.session_id == j && tonconnectrequest3.msg_id == i) {
                                tonconnectrequest = tonconnectrequest3;
                            }
                        } else {
                            tonconnectrequest = null;
                        }
                    }
                    if (tonconnectrequest != null && (tonconnectsession = tonconnectpending.session) != null && tonconnectsession.id == j && tonconnectrequest.expires > t85Var.f.getCurrentTime()) {
                        final String y = cVar.y();
                        final byte[] bArr = cVar.E() != null ? (byte[]) cVar.E().clone() : null;
                        cVar.F(true, false, false, new jic() { // from class: j85
                            @Override // jic
                            public final void a(Object obj4, Object obj5) {
                                t85 t85Var2 = t85.this;
                                z75 z75Var2 = z75Var;
                                TL_wallet.tonConnectPending tonconnectpending2 = tonconnectpending;
                                TL_wallet.tonConnectRequest tonconnectrequest4 = tonconnectrequest;
                                String str = y;
                                byte[] bArr2 = bArr;
                                long j2 = j;
                                int i3 = i;
                                n65 n65Var = (n65) obj4;
                                String str2 = (String) obj5;
                                t85Var2.getClass();
                                if (n65Var != null && str2 == null) {
                                    n65 b2 = n65Var.b();
                                    Utilities.e.b(new ct0(t85Var2, tonconnectpending2, tonconnectrequest4, b2, str, bArr2, new hg2(b2, z75Var2, (byte) 24), j2, i3));
                                } else {
                                    t85Var2.h = false;
                                    if (str2 == null) {
                                        str2 = "Recovery phrase is unavailable";
                                    }
                                    z75Var2.a(null, str2);
                                }
                            }
                        });
                        break;
                    } else {
                        t85Var.h = false;
                        z75Var.a(null, "This request has expired or has already been answered");
                        break;
                    }
                } else {
                    t85Var.h = false;
                    z75Var.a(null, t85.z(tL_error, "getPending"));
                    break;
                }
                break;
            default:
                qic qicVar = (qic) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    qicVar.a(t85.z(tL_error2, "closeSession"));
                    break;
                } else {
                    this.b.d(this.d, this.c, qicVar);
                    break;
                }
                break;
        }
    }
}
