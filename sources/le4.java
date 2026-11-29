// default package

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class le4 extends z1 {
    public static final /* synthetic */ tk3 d;
    public static final /* synthetic */ tk3 e;
    public String a;
    public long b;
    public LinkedList c;

    static {
        x94 x94Var = new x94(le4.class, "FileTypeBox.java");
        d = x94Var.e(x94Var.d("getMajorBrand", "com.coremedia.iso.boxes.FileTypeBox", "", "", "java.lang.String"));
        x94Var.e(x94Var.d("setMajorBrand", "com.coremedia.iso.boxes.FileTypeBox", "java.lang.String", "majorBrand", "void"));
        x94Var.e(x94Var.d("setMinorVersion", "com.coremedia.iso.boxes.FileTypeBox", "long", "minorVersion", "void"));
        e = x94Var.e(x94Var.d("getMinorVersion", "com.coremedia.iso.boxes.FileTypeBox", "", "", "long"));
        x94Var.e(x94Var.d("getCompatibleBrands", "com.coremedia.iso.boxes.FileTypeBox", "", "", "java.util.List"));
        x94Var.e(x94Var.d("setCompatibleBrands", "com.coremedia.iso.boxes.FileTypeBox", "java.util.List", "compatibleBrands", "void"));
    }

    @Override // z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        this.a = jte.b(byteBuffer);
        this.b = jte.g(byteBuffer);
        int remaining = byteBuffer.remaining() / 4;
        this.c = new LinkedList();
        for (int i = 0; i < remaining; i++) {
            this.c.add(jte.b(byteBuffer));
        }
    }

    @Override // z1
    public final void getContent(ByteBuffer byteBuffer) {
        byteBuffer.put(lv5.d(this.a));
        byteBuffer.putInt((int) this.b);
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            byteBuffer.put(lv5.d((String) it.next()));
        }
    }

    @Override // z1
    public final long getContentSize() {
        return (this.c.size() << 2) + 8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileTypeBox[majorBrand=");
        bq1.r(x94.b(d, this, this));
        sb.append(this.a);
        sb.append(";minorVersion=");
        bq1.r(x94.b(e, this, this));
        sb.append(this.b);
        for (String str : this.c) {
            sb.append(";compatibleBrand=");
            sb.append(str);
        }
        sb.append("]");
        return sb.toString();
    }
}
