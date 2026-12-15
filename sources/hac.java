// default package

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hac implements smc {
    public final /* synthetic */ sac a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ hac(sac sacVar, String str, long j, Boolean bool) {
        this.a = sacVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // smc
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        y8c y8cVar = (y8c) obj2;
        sac sacVar = this.a;
        ArrayList arrayList2 = sacVar.N;
        sacVar.O = 0;
        if (this.b.equals(sacVar.M)) {
            if (this.c == sacVar.V) {
                if (Objects.equals(this.d, sacVar.W)) {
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
                    sacVar.Q = y8cVar;
                    sacVar.R = y8cVar == null || !z;
                    sacVar.n();
                }
            }
        }
    }
}
