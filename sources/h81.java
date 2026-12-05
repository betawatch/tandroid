// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class h81 extends la {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public h81(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // yd9
    public final int b() {
        return this.e.size();
    }

    @Override // yd9
    public final int d(int i) {
        return ((o81) this.e.get(i)).a;
    }
}
