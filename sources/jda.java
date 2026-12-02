// default package

import java.util.Iterator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class jda implements dda {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jda(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // dda
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                eda edaVar = new eda();
                edaVar.c = ((qy5) obj).create(edaVar, edaVar);
                return edaVar;
            default:
                return (Iterator) obj;
        }
    }
}
