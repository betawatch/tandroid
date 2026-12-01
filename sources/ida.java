// default package

import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ida implements cda {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ida(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cda
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                dda ddaVar = new dda();
                ddaVar.c = ((ry5) obj).create(ddaVar, ddaVar);
                return ddaVar;
            default:
                return (Iterator) obj;
        }
    }
}
