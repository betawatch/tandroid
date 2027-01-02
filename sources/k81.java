// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class k81 extends oa {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public k81(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // d89
    public final int b() {
        return this.e.size();
    }

    @Override // d89
    public final int d(int i) {
        return ((r81) this.e.get(i)).a;
    }
}
