// default package

import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class rjb extends ab3 implements kjb {
    public kjb a;
    public long b;

    @Override // ab3, i11
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // kjb
    public final int h(long j) {
        kjb kjbVar = this.a;
        kjbVar.getClass();
        return kjbVar.h(j - this.b);
    }

    @Override // kjb
    public final long u(int i) {
        kjb kjbVar = this.a;
        kjbVar.getClass();
        return kjbVar.u(i) + this.b;
    }

    @Override // kjb
    public final List w(long j) {
        kjb kjbVar = this.a;
        kjbVar.getClass();
        return kjbVar.w(j - this.b);
    }

    @Override // kjb
    public final int y() {
        kjb kjbVar = this.a;
        kjbVar.getClass();
        return kjbVar.y();
    }
}
