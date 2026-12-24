// default package

import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cra implements tqa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cra(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // tqa
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xqa xqaVar = new xqa();
                xqaVar.c = ((r86) obj).create(xqaVar, xqaVar);
                return xqaVar;
            default:
                return (Iterator) obj;
        }
    }
}
