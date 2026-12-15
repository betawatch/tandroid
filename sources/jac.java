// default package

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jac implements umc {
    public final /* synthetic */ uac a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ jac(uac uacVar, String str, long j, Boolean bool) {
        this.a = uacVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // umc
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        a9c a9cVar = (a9c) obj2;
        uac uacVar = this.a;
        ArrayList arrayList2 = uacVar.N;
        uacVar.O = 0;
        if (this.b.equals(uacVar.M)) {
            if (this.c == uacVar.V) {
                if (Objects.equals(this.d, uacVar.W)) {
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
                    uacVar.Q = a9cVar;
                    uacVar.R = a9cVar == null || !z;
                    uacVar.n();
                }
            }
        }
    }
}
