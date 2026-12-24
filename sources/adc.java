// default package

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class adc implements xpc {
    public final /* synthetic */ ldc a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ adc(ldc ldcVar, String str, long j, Boolean bool) {
        this.a = ldcVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // xpc
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        rbc rbcVar = (rbc) obj2;
        ldc ldcVar = this.a;
        ArrayList arrayList2 = ldcVar.N;
        ldcVar.O = 0;
        if (this.b.equals(ldcVar.M)) {
            if (this.c == ldcVar.V) {
                if (Objects.equals(this.d, ldcVar.W)) {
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
                    ldcVar.Q = rbcVar;
                    ldcVar.R = rbcVar == null || !z;
                    ldcVar.n();
                }
            }
        }
    }
}
