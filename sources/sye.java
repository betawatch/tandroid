// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sye extends g2 {
    public static final /* synthetic */ lh3 f;
    public static final /* synthetic */ lh3 h;
    public List e;

    static {
        ma4 ma4Var = new ma4(sye.class, "TimeToSampleBox.java");
        ma4Var.e(ma4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = ma4Var.e(ma4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = ma4Var.e(ma4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = j7h.a(i1i.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new rye(i1i.g(byteBuffer), i1i.g(byteBuffer)));
        }
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (rye ryeVar : this.e) {
            byteBuffer.putInt((int) ryeVar.a);
            byteBuffer.putInt((int) ryeVar.b);
        }
    }

    @Override // y1
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        sca b = ma4.b(h, this, this);
        ng9.a().getClass();
        ng9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
