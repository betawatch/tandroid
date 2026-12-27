// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dsb implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lsb b;

    public /* synthetic */ dsb(lsb lsbVar, byte b) {
        this.a = b;
        this.b = lsbVar;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        lsb lsbVar = this.b;
        switch (b) {
            case 0:
                qsb qsbVar = lsbVar.d0;
                qsbVar.l1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = qsbVar.t1;
                hashSet.clear();
                if (qsbVar.D1 && qsbVar.z1) {
                    qsbVar.z1 = false;
                }
                ege egeVar = qsbVar.P1;
                if (egeVar != null) {
                    egeVar.a(qsbVar.l1);
                }
                wsb wsbVar = qsbVar.Q1;
                if (wsbVar != null) {
                    wsbVar.a(new HashSet(hashSet));
                }
                lsbVar.h(true);
                break;
            case 1:
                qsb qsbVar2 = lsbVar.d0;
                int i = qsb.W1;
                qsbVar2.C0(new osb(5, qsbVar2.a, (ArrayList) obj), new tl8(qsbVar2, b2), false);
                break;
            case 2:
                qsb qsbVar3 = lsbVar.d0;
                HashSet hashSet2 = qsbVar3.t1;
                hashSet2.add(Integer.valueOf(((hob) obj).a));
                lsbVar.h(true);
                wsb wsbVar2 = qsbVar3.Q1;
                if (wsbVar2 != null) {
                    wsbVar2.a(new HashSet(hashSet2));
                    break;
                }
                break;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                lsbVar.M = str;
                lsbVar.h(false);
                break;
        }
    }
}
