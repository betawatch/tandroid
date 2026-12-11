// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kt2 extends h2 {
    public static final /* synthetic */ fj4 f;
    public List e;

    static {
        bb4 bb4Var = new bb4(kt2.class, "CompositionTimeToSample.java");
        bb4Var.e(bb4Var.d("getEntries", "com.coremedia.iso.boxes.CompositionTimeToSample", "", "", "java.util.List"));
        f = bb4Var.e(bb4Var.d("setEntries", "com.coremedia.iso.boxes.CompositionTimeToSample", "java.util.List", "entries", "void"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = l4e.a(cze.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new jt2(l4e.a(cze.g(byteBuffer)), byteBuffer.getInt()));
        }
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (jt2 jt2Var : this.e) {
            byteBuffer.putInt(jt2Var.a);
            byteBuffer.putInt(jt2Var.b);
        }
    }

    @Override // z1
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }
}
