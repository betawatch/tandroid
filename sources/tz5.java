// default package

import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class tz5 implements hv7 {
    public final /* synthetic */ byte a;

    @Override // t44
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new w44("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                iv7 iv7Var = (iv7) obj2;
                iv7Var.a(j19.f, entry.getKey());
                iv7Var.a(j19.g, entry.getValue());
                return;
            default:
                throw new w44("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
