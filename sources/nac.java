// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nac extends g2 {
    public static final /* synthetic */ br4 f;
    public static final /* synthetic */ br4 h;
    public List e;

    static {
        ff4 ff4Var = new ff4(nac.class, "TimeToSampleBox.java");
        ff4Var.e(ff4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = ff4Var.e(ff4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = ff4Var.e(ff4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = jhe.a(dcf.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new mac(dcf.g(byteBuffer), dcf.g(byteBuffer)));
        }
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (mac macVar : this.e) {
            byteBuffer.putInt((int) macVar.a);
            byteBuffer.putInt((int) macVar.b);
        }
    }

    @Override // y1
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        zpa b = ff4.b(h, this, this);
        as9.a().getClass();
        as9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
