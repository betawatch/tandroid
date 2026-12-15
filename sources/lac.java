// default package

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lac implements xmc {
    public final /* synthetic */ wac a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ lac(wac wacVar, String str, long j, Boolean bool) {
        this.a = wacVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // xmc
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        c9c c9cVar = (c9c) obj2;
        wac wacVar = this.a;
        ArrayList arrayList2 = wacVar.N;
        wacVar.O = 0;
        if (this.b.equals(wacVar.M)) {
            if (this.c == wacVar.V) {
                if (Objects.equals(this.d, wacVar.W)) {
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
                    wacVar.Q = c9cVar;
                    wacVar.R = c9cVar == null || !z;
                    wacVar.n();
                }
            }
        }
    }
}
