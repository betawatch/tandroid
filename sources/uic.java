// default package

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uic implements tvc {
    public final /* synthetic */ fjc a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ uic(fjc fjcVar, String str, long j, Boolean bool) {
        this.a = fjcVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // tvc
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        jhc jhcVar = (jhc) obj2;
        fjc fjcVar = this.a;
        ArrayList arrayList2 = fjcVar.Q;
        fjcVar.R = 0;
        if (this.b.equals(fjcVar.P)) {
            if (this.c == fjcVar.b0) {
                if (Objects.equals(this.d, fjcVar.c0)) {
                    int size = arrayList.size();
                    boolean z = false;
                    int i = 0;
                    while (i < size) {
                        Object obj4 = arrayList.get(i);
                        i++;
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj4;
                        int size2 = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= size2) {
                                arrayList2.add(tL_forumTopic);
                                z = true;
                                break;
                            } else {
                                Object obj5 = arrayList2.get(i2);
                                i2++;
                                if (((TLRPC.TL_forumTopic) obj5).id == tL_forumTopic.id) {
                                    break;
                                }
                            }
                        }
                    }
                    fjcVar.T = jhcVar;
                    fjcVar.U = jhcVar == null || !z;
                    fjcVar.n();
                }
            }
        }
    }
}
