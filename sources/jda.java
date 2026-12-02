// default package

import java.util.Iterator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class jda implements dda {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jda(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // dda
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                eda edaVar = new eda();
                edaVar.c = ((qy5) obj).create(edaVar, edaVar);
                return edaVar;
            default:
                return (Iterator) obj;
        }
    }
}
