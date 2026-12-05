// default package

import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ffa implements zea {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ffa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zea
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                afa afaVar = new afa();
                afaVar.c = ((wz5) obj).create(afaVar, afaVar);
                return afaVar;
            default:
                return (Iterator) obj;
        }
    }
}
