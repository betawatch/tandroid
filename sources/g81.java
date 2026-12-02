// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class g81 extends la {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public g81(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // sc9
    public final int b() {
        return this.e.size();
    }

    @Override // sc9
    public final int d(int i) {
        return ((n81) this.e.get(i)).a;
    }
}
