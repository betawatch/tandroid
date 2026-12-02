// default package

import java.util.Map;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
