// default package

import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class lga implements fga {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lga(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fga
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gga ggaVar = new gga();
                ggaVar.c = ((f16) obj).create(ggaVar, ggaVar);
                return ggaVar;
            default:
                return (Iterator) obj;
        }
    }
}
