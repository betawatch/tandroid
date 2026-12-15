// default package

import java.util.Iterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class iha implements cha {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iha(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cha
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                dha dhaVar = new dha();
                dhaVar.c = ((z16) obj).create(dhaVar, dhaVar);
                return dhaVar;
            default:
                return (Iterator) obj;
        }
    }
}
