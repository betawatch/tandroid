// default package

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ojc implements xwc {
    public final /* synthetic */ zjc a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ ojc(zjc zjcVar, String str, long j, Boolean bool) {
        this.a = zjcVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // xwc
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        fic ficVar = (fic) obj2;
        zjc zjcVar = this.a;
        ArrayList arrayList2 = zjcVar.Q;
        zjcVar.R = 0;
        if (this.b.equals(zjcVar.P)) {
            if (this.c == zjcVar.b0) {
                if (Objects.equals(this.d, zjcVar.c0)) {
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
                    zjcVar.T = ficVar;
                    zjcVar.U = ficVar == null || !z;
                    zjcVar.n();
                }
            }
        }
    }
}
