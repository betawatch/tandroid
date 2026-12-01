// default package

import java.util.Iterator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
