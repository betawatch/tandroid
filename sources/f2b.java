// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class f2b {
    public final vk a;
    public final afd b;
    public final uk c;

    public f2b(vk vkVar, afd afdVar) {
        long j;
        this.a = vkVar;
        this.b = afdVar;
        o5b[][] o5bVarArr = o5b.S;
        if (afdVar != null) {
            ArrayList<mac> arrayList = afdVar.invoice.prices;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                mac macVar = arrayList.get(i);
                i++;
                j += macVar.amount;
            }
        } else {
            j = 0;
        }
        vk vkVar2 = vk.a;
        if (vkVar == vkVar2) {
            this.c = uk.h(j, vkVar2);
            return;
        }
        vk vkVar3 = vk.b;
        if (vkVar == vkVar3) {
            this.c = uk.j(j, vkVar3);
        } else {
            this.c = uk.j(0L, vkVar2);
        }
    }
}
