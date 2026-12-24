// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pcc extends g2 {
    public static final /* synthetic */ up4 f;
    public static final /* synthetic */ up4 h;
    public List e;

    static {
        jg4 jg4Var = new jg4(pcc.class, "TimeToSampleBox.java");
        jg4Var.e(jg4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = jg4Var.e(jg4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = jg4Var.e(jg4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = zje.a(qef.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new occ(qef.g(byteBuffer), qef.g(byteBuffer)));
        }
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (occ occVar : this.e) {
            byteBuffer.putInt((int) occVar.a);
            byteBuffer.putInt((int) occVar.b);
        }
    }

    @Override // y1
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        qra b = jg4.b(h, this, this);
        st9.a().getClass();
        st9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
