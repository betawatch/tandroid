// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class s4c extends h2 {
    public static final /* synthetic */ gm3 f;
    public static final /* synthetic */ gm3 h;
    public List e;

    static {
        pb4 pb4Var = new pb4(s4c.class, "TimeToSampleBox.java");
        pb4Var.e(pb4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = pb4Var.e(pb4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = v9e.a(p4f.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new r4c(p4f.g(byteBuffer), p4f.g(byteBuffer)));
        }
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (r4c r4cVar : this.e) {
            byteBuffer.putInt((int) r4cVar.a);
            byteBuffer.putInt((int) r4cVar.b);
        }
    }

    @Override // z1
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        yja b = pb4.b(h, this, this);
        ym9.a().getClass();
        ym9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
