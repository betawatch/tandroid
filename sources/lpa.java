// default package

import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lpa implements cpa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lpa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cpa
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gpa gpaVar = new gpa();
                gpaVar.c = ((j76) obj).create(gpaVar, gpaVar);
                return gpaVar;
            default:
                return (Iterator) obj;
        }
    }
}
