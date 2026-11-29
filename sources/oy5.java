// default package

import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class oy5 implements et7 {
    public final /* synthetic */ byte a;

    @Override // q44
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new t44("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                ft7 ft7Var = (ft7) obj2;
                ft7Var.a(fz8.f, entry.getKey());
                ft7Var.a(fz8.g, entry.getValue());
                return;
            default:
                throw new t44("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
