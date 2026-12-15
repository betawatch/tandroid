// default package

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aac implements lmc {
    public final /* synthetic */ lac a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ aac(lac lacVar, String str, long j, Boolean bool) {
        this.a = lacVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // lmc
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        r8c r8cVar = (r8c) obj2;
        lac lacVar = this.a;
        ArrayList arrayList2 = lacVar.N;
        lacVar.O = 0;
        if (this.b.equals(lacVar.M)) {
            if (this.c == lacVar.V) {
                if (Objects.equals(this.d, lacVar.W)) {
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
                    lacVar.Q = r8cVar;
                    lacVar.R = r8cVar == null || !z;
                    lacVar.n();
                }
            }
        }
    }
}
