// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class r81 extends na {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public r81(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // df9
    public final int b() {
        return this.e.size();
    }

    @Override // df9
    public final int d(int i) {
        return ((z81) this.e.get(i)).a;
    }
}
