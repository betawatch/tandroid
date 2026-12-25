// default package

import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class q96 implements k68 {
    public final /* synthetic */ byte a;

    @Override // la4
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new qa4("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                l68 l68Var = (l68) obj2;
                l68Var.a(jd9.f, entry.getKey());
                l68Var.a(jd9.g, entry.getValue());
                return;
            default:
                throw new qa4("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
