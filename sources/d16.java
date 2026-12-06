// default package

import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class d16 implements nx7 {
    public final /* synthetic */ byte a;

    @Override // t54
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new w54("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                ox7 ox7Var = (ox7) obj2;
                ox7Var.a(q39.f, entry.getKey());
                ox7Var.a(q39.g, entry.getValue());
                return;
            default:
                throw new w54("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
