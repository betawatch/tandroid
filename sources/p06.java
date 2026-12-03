// default package

import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class p06 implements xv7 {
    public final /* synthetic */ byte a;

    @Override // p54
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new s54("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                yv7 yv7Var = (yv7) obj2;
                yv7Var.a(a29.f, entry.getKey());
                yv7Var.a(a29.g, entry.getValue());
                return;
            default:
                throw new s54("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
