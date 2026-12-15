// default package

import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class oha implements iha {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oha(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // iha
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                jha jhaVar = new jha();
                jhaVar.c = ((e26) obj).create(jhaVar, jhaVar);
                return jhaVar;
            default:
                return (Iterator) obj;
        }
    }
}
