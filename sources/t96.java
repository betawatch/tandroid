// default package

import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class t96 implements y68 {
    public final /* synthetic */ byte a;

    @Override // na4
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new sa4("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                z68 z68Var = (z68) obj2;
                z68Var.a(ie9.f, entry.getKey());
                z68Var.a(ie9.g, entry.getValue());
                return;
            default:
                throw new sa4("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
