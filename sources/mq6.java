// default package

import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mq6 implements nv4 {
    public final /* synthetic */ oq6 a;

    public mq6(oq6 oq6Var) {
        this.a = oq6Var;
    }

    @Override // nv4
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        oq6 oq6Var = this.a;
        oq6Var.getClass();
        entry.getClass();
        return new lq6(entry, oq6Var);
    }
}
