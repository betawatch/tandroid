// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gud extends g2 {
    public static final /* synthetic */ yo4 f;
    public static final /* synthetic */ yo4 h;
    public List e;

    static {
        bg4 bg4Var = new bg4(gud.class, "TimeToSampleBox.java");
        bg4Var.e(bg4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = bg4Var.e(bg4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = bg4Var.e(bg4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = x1g.a(owg.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new fud(owg.g(byteBuffer), owg.g(byteBuffer)));
        }
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (fud fudVar : this.e) {
            byteBuffer.putInt((int) fudVar.a);
            byteBuffer.putInt((int) fudVar.b);
        }
    }

    @Override // y1
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        e4f b = bg4.b(h, this, this);
        ms9.a().getClass();
        ms9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
