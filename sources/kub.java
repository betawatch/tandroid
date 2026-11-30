// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kub extends h2 {
    public static final /* synthetic */ ui4 f;
    public static final /* synthetic */ ui4 h;
    public List e;

    static {
        d94 d94Var = new d94(kub.class, "TimeToSampleBox.java");
        d94Var.e(d94Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = d94Var.e(d94Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = d94Var.e(d94Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = zxd.a(wse.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new jub(wse.g(byteBuffer), wse.g(byteBuffer)));
        }
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (jub jubVar : this.e) {
            byteBuffer.putInt((int) jubVar.a);
            byteBuffer.putInt((int) jubVar.b);
        }
    }

    @Override // z1
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        i1d b = d94.b(h, this, this);
        je9.a().getClass();
        je9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
