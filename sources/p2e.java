// default package

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p2e implements zfe {
    public final /* synthetic */ a3e a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ p2e(a3e a3eVar, String str, long j, Boolean bool) {
        this.a = a3eVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // zfe
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        g1e g1eVar = (g1e) obj2;
        a3e a3eVar = this.a;
        ArrayList arrayList2 = a3eVar.Q;
        a3eVar.R = 0;
        if (this.b.equals(a3eVar.P)) {
            if (this.c == a3eVar.b0) {
                if (Objects.equals(this.d, a3eVar.c0)) {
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
                    a3eVar.T = g1eVar;
                    a3eVar.U = g1eVar == null || !z;
                    a3eVar.n();
                }
            }
        }
    }
}
