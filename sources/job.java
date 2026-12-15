// default package

import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class job extends pc3 implements cob {
    public cob a;
    public long b;

    @Override // cob
    public final int b(long j) {
        cob cobVar = this.a;
        cobVar.getClass();
        return cobVar.b(j - this.b);
    }

    @Override // pc3, f21
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // cob
    public final long d(int i) {
        cob cobVar = this.a;
        cobVar.getClass();
        return cobVar.d(i) + this.b;
    }

    @Override // cob
    public final List g(long j) {
        cob cobVar = this.a;
        cobVar.getClass();
        return cobVar.g(j - this.b);
    }

    @Override // cob
    public final int h() {
        cob cobVar = this.a;
        cobVar.getClass();
        return cobVar.h();
    }
}
