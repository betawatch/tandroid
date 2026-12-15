// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class u1c extends h2 {
    public static final /* synthetic */ vl4 f;
    public static final /* synthetic */ vl4 h;
    public List e;

    static {
        pb4 pb4Var = new pb4(u1c.class, "TimeToSampleBox.java");
        pb4Var.e(pb4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = pb4Var.e(pb4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = d6e.a(w0f.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new t1c(w0f.g(byteBuffer), w0f.g(byteBuffer)));
        }
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (t1c t1cVar : this.e) {
            byteBuffer.putInt((int) t1cVar.a);
            byteBuffer.putInt((int) t1cVar.b);
        }
    }

    @Override // z1
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        wha b = pb4.b(h, this, this);
        yk9.a().getClass();
        yk9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
