// default package

import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
