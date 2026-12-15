// default package

import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lha implements fha {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lha(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fha
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gha ghaVar = new gha();
                ghaVar.c = ((b26) obj).create(ghaVar, ghaVar);
                return ghaVar;
            default:
                return (Iterator) obj;
        }
    }
}
