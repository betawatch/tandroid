// default package

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c4e implements lhe {
    public final /* synthetic */ n4e a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ c4e(n4e n4eVar, String str, long j, Boolean bool) {
        this.a = n4eVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // lhe
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        t2e t2eVar = (t2e) obj2;
        n4e n4eVar = this.a;
        ArrayList arrayList2 = n4eVar.Q;
        n4eVar.R = 0;
        if (this.b.equals(n4eVar.P)) {
            if (this.c == n4eVar.b0) {
                if (Objects.equals(this.d, n4eVar.c0)) {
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
                    n4eVar.T = t2eVar;
                    n4eVar.U = t2eVar == null || !z;
                    n4eVar.n();
                }
            }
        }
    }
}
