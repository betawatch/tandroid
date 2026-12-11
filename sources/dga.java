// default package

import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dga implements xfa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dga(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xfa
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yfa yfaVar = new yfa();
                yfaVar.c = ((d16) obj).create(yfaVar, yfaVar);
                return yfaVar;
            default:
                return (Iterator) obj;
        }
    }
}
