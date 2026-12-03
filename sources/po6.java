// default package

import java.util.Map;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class po6 implements wu4 {
    public final /* synthetic */ ro6 a;

    public po6(ro6 ro6Var) {
        this.a = ro6Var;
    }

    @Override // wu4
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        ro6 ro6Var = this.a;
        ro6Var.getClass();
        entry.getClass();
        return new oo6(entry, ro6Var);
    }
}
