// default package

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gye implements pbf {
    public final /* synthetic */ rye a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ gye(rye ryeVar, String str, long j, Boolean bool) {
        this.a = ryeVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // pbf
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        vwe vweVar = (vwe) obj2;
        rye ryeVar = this.a;
        ArrayList arrayList2 = ryeVar.Q;
        ryeVar.R = 0;
        if (this.b.equals(ryeVar.P)) {
            if (this.c == ryeVar.b0) {
                if (Objects.equals(this.d, ryeVar.c0)) {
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
                    ryeVar.T = vweVar;
                    ryeVar.U = vweVar == null || !z;
                    ryeVar.n();
                }
            }
        }
    }
}
