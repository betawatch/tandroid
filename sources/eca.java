// default package

import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class eca implements yba {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eca(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yba
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zba zbaVar = new zba();
                zbaVar.c = ((sx5) obj).create(zbaVar, zbaVar);
                return zbaVar;
            default:
                return (Iterator) obj;
        }
    }
}
