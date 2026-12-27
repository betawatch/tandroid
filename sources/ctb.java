// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ctb implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ktb b;

    public /* synthetic */ ctb(ktb ktbVar, byte b) {
        this.a = b;
        this.b = ktbVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        ktb ktbVar = this.b;
        switch (b) {
            case 0:
                ptb ptbVar = ktbVar.d0;
                ptbVar.l1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = ptbVar.t1;
                hashSet.clear();
                if (ptbVar.D1 && ptbVar.z1) {
                    ptbVar.z1 = false;
                }
                qhe qheVar = ptbVar.P1;
                if (qheVar != null) {
                    qheVar.a(ptbVar.l1);
                }
                vtb vtbVar = ptbVar.Q1;
                if (vtbVar != null) {
                    vtbVar.a(new HashSet(hashSet));
                }
                ktbVar.h(true);
                break;
            case 1:
                ptb ptbVar2 = ktbVar.d0;
                int i = ptb.W1;
                ptbVar2.C0(new ntb(5, ptbVar2.a, (ArrayList) obj), new tm8(ptbVar2, b2), false);
                break;
            case 2:
                ptb ptbVar3 = ktbVar.d0;
                HashSet hashSet2 = ptbVar3.t1;
                hashSet2.add(Integer.valueOf(((gpb) obj).a));
                ktbVar.h(true);
                vtb vtbVar2 = ptbVar3.Q1;
                if (vtbVar2 != null) {
                    vtbVar2.a(new HashSet(hashSet2));
                    break;
                }
                break;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                ktbVar.M = str;
                ktbVar.h(false);
                break;
        }
    }
}
