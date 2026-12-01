// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n75 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y75 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ n75(y75 y75Var, Object obj, long j, int i, byte b) {
        this.a = b;
        this.b = y75Var;
        this.e = obj;
        this.c = j;
        this.d = i;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        final long j;
        final int i;
        final TL_wallet.tonConnectRequest tonconnectrequest;
        TL_wallet.tonConnectSession tonconnectsession;
        byte b = this.a;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                final e75 e75Var = (e75) obj3;
                final TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                final y75 y75Var = this.b;
                c cVar = y75Var.b;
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
                    if (tonconnectrequest != null && (tonconnectsession = tonconnectpending.session) != null && tonconnectsession.id == j && tonconnectrequest.expires > y75Var.f.getCurrentTime()) {
                        final String y = cVar.y();
                        final byte[] bArr = cVar.E() != null ? (byte[]) cVar.E().clone() : null;
                        cVar.F(true, false, false, new lhc() { // from class: o75
                            @Override // lhc
                            public final void a(Object obj4, Object obj5) {
                                y75 y75Var2 = y75.this;
                                e75 e75Var2 = e75Var;
                                TL_wallet.tonConnectPending tonconnectpending2 = tonconnectpending;
                                TL_wallet.tonConnectRequest tonconnectrequest4 = tonconnectrequest;
                                String str = y;
                                byte[] bArr2 = bArr;
                                long j2 = j;
                                int i3 = i;
                                s55 s55Var = (s55) obj4;
                                String str2 = (String) obj5;
                                y75Var2.getClass();
                                if (s55Var != null && str2 == null) {
                                    s55 b2 = s55Var.b();
                                    Utilities.e.c(new ps0(y75Var2, tonconnectpending2, tonconnectrequest4, b2, str, bArr2, new tf2(b2, e75Var2, (byte) 24), j2, i3));
                                } else {
                                    y75Var2.h = false;
                                    if (str2 == null) {
                                        str2 = "Recovery phrase is unavailable";
                                    }
                                    e75Var2.a(null, str2);
                                }
                            }
                        });
                        break;
                    } else {
                        y75Var.h = false;
                        e75Var.a(null, "This request has expired or has already been answered");
                        break;
                    }
                } else {
                    y75Var.h = false;
                    e75Var.a(null, y75.z(tL_error, "getPending"));
                    break;
                }
                break;
            default:
                shc shcVar = (shc) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    shcVar.a(y75.z(tL_error2, "closeSession"));
                    break;
                } else {
                    this.b.d(this.d, this.c, shcVar);
                    break;
                }
                break;
        }
    }
}
