// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class js2 extends h2 {
    public static final /* synthetic */ mi4 f;
    public List e;

    static {
        ba4 ba4Var = new ba4(js2.class, "CompositionTimeToSample.java");
        ba4Var.e(ba4Var.d("getEntries", "com.coremedia.iso.boxes.CompositionTimeToSample", "", "", "java.util.List"));
        f = ba4Var.e(ba4Var.d("setEntries", "com.coremedia.iso.boxes.CompositionTimeToSample", "java.util.List", "entries", "void"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = e1e.a(wve.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new is2(e1e.a(wve.g(byteBuffer)), byteBuffer.getInt()));
        }
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (is2 is2Var : this.e) {
            byteBuffer.putInt(is2Var.a);
            byteBuffer.putInt(is2Var.b);
        }
    }

    @Override // z1
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }
}
