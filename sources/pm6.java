// default package

import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pm6 implements gt4 {
    public final /* synthetic */ rm6 a;

    public pm6(rm6 rm6Var) {
        this.a = rm6Var;
    }

    @Override // gt4
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        rm6 rm6Var = this.a;
        rm6Var.getClass();
        entry.getClass();
        return new om6(entry, rm6Var);
    }
}
