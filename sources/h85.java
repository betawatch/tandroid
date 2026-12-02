// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h85 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s85 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ h85(s85 s85Var, Object obj, long j, int i, byte b) {
        this.a = b;
        this.b = s85Var;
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
                final y75 y75Var = (y75) obj3;
                final TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                final s85 s85Var = this.b;
                c cVar = s85Var.b;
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
                    if (tonconnectrequest != null && (tonconnectsession = tonconnectpending.session) != null && tonconnectsession.id == j && tonconnectrequest.expires > s85Var.f.getCurrentTime()) {
                        final String y = cVar.y();
                        final byte[] bArr = cVar.E() != null ? (byte[]) cVar.E().clone() : null;
                        cVar.F(true, false, false, new jic() { // from class: i85
                            @Override // jic
                            public final void a(Object obj4, Object obj5) {
                                s85 s85Var2 = s85.this;
                                y75 y75Var2 = y75Var;
                                TL_wallet.tonConnectPending tonconnectpending2 = tonconnectpending;
                                TL_wallet.tonConnectRequest tonconnectrequest4 = tonconnectrequest;
                                String str = y;
                                byte[] bArr2 = bArr;
                                long j2 = j;
                                int i3 = i;
                                m65 m65Var = (m65) obj4;
                                String str2 = (String) obj5;
                                s85Var2.getClass();
                                if (m65Var != null && str2 == null) {
                                    m65 b2 = m65Var.b();
                                    Utilities.e.c(new bt0(s85Var2, tonconnectpending2, tonconnectrequest4, b2, str, bArr2, new gg2(b2, y75Var2, (byte) 24), j2, i3));
                                } else {
                                    s85Var2.h = false;
                                    if (str2 == null) {
                                        str2 = "Recovery phrase is unavailable";
                                    }
                                    y75Var2.a(null, str2);
                                }
                            }
                        });
                        break;
                    } else {
                        s85Var.h = false;
                        y75Var.a(null, "This request has expired or has already been answered");
                        break;
                    }
                } else {
                    s85Var.h = false;
                    y75Var.a(null, s85.z(tL_error, "getPending"));
                    break;
                }
                break;
            default:
                qic qicVar = (qic) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    qicVar.a(s85.z(tL_error2, "closeSession"));
                    break;
                } else {
                    this.b.d(this.d, this.c, qicVar);
                    break;
                }
                break;
        }
    }
}
