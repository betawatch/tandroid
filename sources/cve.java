// default package

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cve implements y7f {
    public final /* synthetic */ nve a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ cve(nve nveVar, String str, long j, Boolean bool) {
        this.a = nveVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // y7f
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        ste steVar = (ste) obj2;
        nve nveVar = this.a;
        ArrayList arrayList2 = nveVar.Q;
        nveVar.R = 0;
        if (this.b.equals(nveVar.P)) {
            if (this.c == nveVar.b0) {
                if (Objects.equals(this.d, nveVar.c0)) {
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
                    nveVar.T = steVar;
                    nveVar.U = steVar == null || !z;
                    nveVar.n();
                }
            }
        }
    }
}
