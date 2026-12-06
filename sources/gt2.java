// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gt2 extends h2 {
    public static final /* synthetic */ xu4 f;
    public List e;

    static {
        ya4 ya4Var = new ya4(gt2.class, "CompositionTimeToSample.java");
        ya4Var.e(ya4Var.d("getEntries", "com.coremedia.iso.boxes.CompositionTimeToSample", "", "", "java.util.List"));
        f = ya4Var.e(ya4Var.d("setEntries", "com.coremedia.iso.boxes.CompositionTimeToSample", "java.util.List", "entries", "void"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = z3e.a(pye.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new ft2(z3e.a(pye.g(byteBuffer)), byteBuffer.getInt()));
        }
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (ft2 ft2Var : this.e) {
            byteBuffer.putInt(ft2Var.a);
            byteBuffer.putInt(ft2Var.b);
        }
    }

    @Override // z1
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }
}
