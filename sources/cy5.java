// default package

import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class cy5 implements vt7 {
    public final /* synthetic */ byte a;

    @Override // c34
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new h34("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                wt7 wt7Var = (wt7) obj2;
                wt7Var.a(jy8.f, entry.getKey());
                wt7Var.a(jy8.g, entry.getValue());
                return;
            default:
                throw new h34("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
