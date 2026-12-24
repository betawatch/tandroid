// default package

import java.util.Iterator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class kja implements eja {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kja(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // eja
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fja fjaVar = new fja();
                fjaVar.c = ((p26) obj).create(fjaVar, fjaVar);
                return fjaVar;
            default:
                return (Iterator) obj;
        }
    }
}
