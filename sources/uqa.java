// default package

import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class uqa implements lqa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uqa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // lqa
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pqa pqaVar = new pqa();
                pqaVar.c = ((j86) obj).create(pqaVar, pqaVar);
                return pqaVar;
            default:
                return (Iterator) obj;
        }
    }
}
