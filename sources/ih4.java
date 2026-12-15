// default package

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ih4 extends z1 {
    public static final /* synthetic */ xl4 d;
    public static final /* synthetic */ xl4 e;
    public String a;
    public long b;
    public LinkedList c;

    static {
        rb4 rb4Var = new rb4(ih4.class, "FileTypeBox.java");
        d = rb4Var.e(rb4Var.d("getMajorBrand", "com.coremedia.iso.boxes.FileTypeBox", "", "", "java.lang.String"));
        rb4Var.e(rb4Var.d("setMajorBrand", "com.coremedia.iso.boxes.FileTypeBox", "java.lang.String", "majorBrand", "void"));
        rb4Var.e(rb4Var.d("setMinorVersion", "com.coremedia.iso.boxes.FileTypeBox", "long", "minorVersion", "void"));
        e = rb4Var.e(rb4Var.d("getMinorVersion", "com.coremedia.iso.boxes.FileTypeBox", "", "", "long"));
        rb4Var.e(rb4Var.d("getCompatibleBrands", "com.coremedia.iso.boxes.FileTypeBox", "", "", "java.util.List"));
        rb4Var.e(rb4Var.d("setCompatibleBrands", "com.coremedia.iso.boxes.FileTypeBox", "java.util.List", "compatibleBrands", "void"));
    }

    @Override // z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        this.a = g1f.b(byteBuffer);
        this.b = g1f.g(byteBuffer);
        int remaining = byteBuffer.remaining() / 4;
        this.c = new LinkedList();
        for (int i = 0; i < remaining; i++) {
            this.c.add(g1f.b(byteBuffer));
        }
    }

    @Override // z1
    public final void getContent(ByteBuffer byteBuffer) {
        byteBuffer.put(b06.d(this.a));
        byteBuffer.putInt((int) this.b);
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            byteBuffer.put(b06.d((String) it.next()));
        }
    }

    @Override // z1
    public final long getContentSize() {
        return (this.c.size() << 2) + 8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileTypeBox[majorBrand=");
        ds1.s(rb4.b(d, this, this));
        sb.append(this.a);
        sb.append(";minorVersion=");
        ds1.s(rb4.b(e, this, this));
        sb.append(this.b);
        for (String str : this.c) {
            sb.append(";compatibleBrand=");
            sb.append(str);
        }
        sb.append("]");
        return sb.toString();
    }
}
