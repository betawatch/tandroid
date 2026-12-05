// default package

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class lg4 extends z1 {
    public static final /* synthetic */ qj4 d;
    public static final /* synthetic */ qj4 e;
    public String a;
    public long b;
    public LinkedList c;

    static {
        ua4 ua4Var = new ua4(lg4.class, "FileTypeBox.java");
        d = ua4Var.e(ua4Var.d("getMajorBrand", "com.coremedia.iso.boxes.FileTypeBox", "", "", "java.lang.String"));
        ua4Var.e(ua4Var.d("setMajorBrand", "com.coremedia.iso.boxes.FileTypeBox", "java.lang.String", "majorBrand", "void"));
        ua4Var.e(ua4Var.d("setMinorVersion", "com.coremedia.iso.boxes.FileTypeBox", "long", "minorVersion", "void"));
        e = ua4Var.e(ua4Var.d("getMinorVersion", "com.coremedia.iso.boxes.FileTypeBox", "", "", "long"));
        ua4Var.e(ua4Var.d("getCompatibleBrands", "com.coremedia.iso.boxes.FileTypeBox", "", "", "java.util.List"));
        ua4Var.e(ua4Var.d("setCompatibleBrands", "com.coremedia.iso.boxes.FileTypeBox", "java.util.List", "compatibleBrands", "void"));
    }

    @Override // z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        this.a = lye.b(byteBuffer);
        this.b = lye.g(byteBuffer);
        int remaining = byteBuffer.remaining() / 4;
        this.c = new LinkedList();
        for (int i = 0; i < remaining; i++) {
            this.c.add(lye.b(byteBuffer));
        }
    }

    @Override // z1
    public final void getContent(ByteBuffer byteBuffer) {
        byteBuffer.put(vx5.d(this.a));
        byteBuffer.putInt((int) this.b);
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            byteBuffer.put(vx5.d((String) it.next()));
        }
    }

    @Override // z1
    public final long getContentSize() {
        return (this.c.size() << 2) + 8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileTypeBox[majorBrand=");
        cq1.s(ua4.b(d, this, this));
        sb.append(this.a);
        sb.append(";minorVersion=");
        cq1.s(ua4.b(e, this, this));
        sb.append(this.b);
        for (String str : this.c) {
            sb.append(";compatibleBrand=");
            sb.append(str);
        }
        sb.append("]");
        return sb.toString();
    }
}
