// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ba5 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ma5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ba5(ma5 ma5Var, Object obj, long j, int i, byte b) {
        this.a = b;
        this.b = ma5Var;
        this.e = obj;
        this.c = j;
        this.d = i;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        final long j;
        final int i;
        final TL_wallet.tonConnectRequest tonconnectrequest;
        TL_wallet.tonConnectSession tonconnectsession;
        byte b = this.a;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                final s95 s95Var = (s95) obj3;
                final TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                final ma5 ma5Var = this.b;
                c cVar = ma5Var.b;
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
                    if (tonconnectrequest != null && (tonconnectsession = tonconnectpending.session) != null && tonconnectsession.id == j && tonconnectrequest.expires > ma5Var.f.getCurrentTime()) {
                        final String y = cVar.y();
                        final byte[] bArr = cVar.E() != null ? (byte[]) cVar.E().clone() : null;
                        cVar.F(true, false, false, new zkc() { // from class: ca5
                            @Override // zkc
                            public final void a(Object obj4, Object obj5) {
                                ma5 ma5Var2 = ma5.this;
                                s95 s95Var2 = s95Var;
                                TL_wallet.tonConnectPending tonconnectpending2 = tonconnectpending;
                                TL_wallet.tonConnectRequest tonconnectrequest4 = tonconnectrequest;
                                String str = y;
                                byte[] bArr2 = bArr;
                                long j2 = j;
                                int i3 = i;
                                h85 h85Var = (h85) obj4;
                                String str2 = (String) obj5;
                                ma5Var2.getClass();
                                if (h85Var != null && str2 == null) {
                                    h85 b2 = h85Var.b();
                                    Utilities.e.b(new mt0(ma5Var2, tonconnectpending2, tonconnectrequest4, b2, str, bArr2, new pg2(b2, s95Var2, (byte) 24), j2, i3));
                                } else {
                                    ma5Var2.h = false;
                                    if (str2 == null) {
                                        str2 = "Recovery phrase is unavailable";
                                    }
                                    s95Var2.a(null, str2);
                                }
                            }
                        });
                        break;
                    } else {
                        ma5Var.h = false;
                        s95Var.a(null, "This request has expired or has already been answered");
                        break;
                    }
                } else {
                    ma5Var.h = false;
                    s95Var.a(null, ma5.z(tL_error, "getPending"));
                    break;
                }
                break;
            default:
                glc glcVar = (glc) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    glcVar.a(ma5.z(tL_error2, "closeSession"));
                    break;
                } else {
                    this.b.d(this.d, this.c, glcVar);
                    break;
                }
                break;
        }
    }
}
