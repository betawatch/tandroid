// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class rga implements iga {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rga(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // iga
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mga mgaVar = new mga();
                mgaVar.c = ((r26) obj).create(mgaVar, mgaVar);
                return mgaVar;
            default:
                return (Iterator) obj;
        }
    }
}
