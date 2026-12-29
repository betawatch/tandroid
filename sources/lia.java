// default package

import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lia implements cia {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lia(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cia
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gia giaVar = new gia();
                giaVar.c = ((s26) obj).create(giaVar, giaVar);
                return giaVar;
            default:
                return (Iterator) obj;
        }
    }
}
