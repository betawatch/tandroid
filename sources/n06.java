// default package

import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class n06 implements wv7 {
    public final /* synthetic */ byte a;

    @Override // o54
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new r54("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                xv7 xv7Var = (xv7) obj2;
                xv7Var.a(z19.f, entry.getKey());
                xv7Var.a(z19.g, entry.getValue());
                return;
            default:
                throw new r54("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
