// default package

import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mha implements gha {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mha(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // gha
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hha hhaVar = new hha();
                hhaVar.c = ((c26) obj).create(hhaVar, hhaVar);
                return hhaVar;
            default:
                return (Iterator) obj;
        }
    }
}
