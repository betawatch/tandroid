// default package

import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class eba implements yaa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eba(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yaa
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zaa zaaVar = new zaa();
                zaaVar.c = ((kx5) obj).create(zaaVar, zaaVar);
                return zaaVar;
            default:
                return (Iterator) obj;
        }
    }
}
