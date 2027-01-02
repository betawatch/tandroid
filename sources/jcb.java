// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class jcb extends f93 implements ccb {
    public ccb a;
    public long b;

    @Override // ccb
    public final List Q(long j) {
        ccb ccbVar = this.a;
        ccbVar.getClass();
        return ccbVar.Q(j - this.b);
    }

    @Override // ccb
    public final int T() {
        ccb ccbVar = this.a;
        ccbVar.getClass();
        return ccbVar.T();
    }

    @Override // ccb
    public final int a(long j) {
        ccb ccbVar = this.a;
        ccbVar.getClass();
        return ccbVar.a(j - this.b);
    }

    @Override // f93, y11
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // ccb
    public final long v(int i) {
        ccb ccbVar = this.a;
        ccbVar.getClass();
        return ccbVar.v(i) + this.b;
    }
}
