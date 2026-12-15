// default package

import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class tob extends pc3 implements mob {
    public mob a;
    public long b;

    @Override // mob
    public final int b(long j) {
        mob mobVar = this.a;
        mobVar.getClass();
        return mobVar.b(j - this.b);
    }

    @Override // pc3, f21
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // mob
    public final long d(int i) {
        mob mobVar = this.a;
        mobVar.getClass();
        return mobVar.d(i) + this.b;
    }

    @Override // mob
    public final List g(long j) {
        mob mobVar = this.a;
        mobVar.getClass();
        return mobVar.g(j - this.b);
    }

    @Override // mob
    public final int h() {
        mob mobVar = this.a;
        mobVar.getClass();
        return mobVar.h();
    }
}
