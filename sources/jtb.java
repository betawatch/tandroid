// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jtb implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rtb b;

    public /* synthetic */ jtb(rtb rtbVar, byte b) {
        this.a = b;
        this.b = rtbVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        rtb rtbVar = this.b;
        switch (b) {
            case 0:
                wtb wtbVar = rtbVar.d0;
                wtbVar.l1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = wtbVar.t1;
                hashSet.clear();
                if (wtbVar.D1 && wtbVar.z1) {
                    wtbVar.z1 = false;
                }
                kyc kycVar = wtbVar.P1;
                if (kycVar != null) {
                    kycVar.a(wtbVar.l1);
                }
                dub dubVar = wtbVar.Q1;
                if (dubVar != null) {
                    dubVar.a(new HashSet(hashSet));
                }
                rtbVar.h(true);
                break;
            case 1:
                wtb wtbVar2 = rtbVar.d0;
                int i = wtb.W1;
                wtbVar2.C0(new utb(5, wtbVar2.a, (ArrayList) obj), new xm8(wtbVar2, b2), false);
                break;
            case 2:
                wtb wtbVar3 = rtbVar.d0;
                HashSet hashSet2 = wtbVar3.t1;
                hashSet2.add(Integer.valueOf(((npb) obj).a));
                rtbVar.h(true);
                dub dubVar2 = wtbVar3.Q1;
                if (dubVar2 != null) {
                    dubVar2.a(new HashSet(hashSet2));
                    break;
                }
                break;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                rtbVar.M = str;
                rtbVar.h(false);
                break;
        }
    }
}
