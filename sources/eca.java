// default package

import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class eca implements vba {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eca(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vba
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zba zbaVar = new zba();
                zbaVar.c = ((hz5) obj).create(zbaVar, zbaVar);
                return zbaVar;
            default:
                return (Iterator) obj;
        }
    }
}
