// default package

import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class g26 implements fy7 {
    public final /* synthetic */ byte a;

    @Override // v54
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new y54("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                gy7 gy7Var = (gy7) obj2;
                gy7Var.a(q49.f, entry.getKey());
                gy7Var.a(q49.g, entry.getValue());
                return;
            default:
                throw new y54("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
