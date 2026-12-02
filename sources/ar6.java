// default package

import java.io.File;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ar6 extends File {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ar6(File file, String str, byte b) {
        super(file, str);
        this.a = b;
    }

    @Override // java.io.File
    public final boolean delete() {
        switch (this.a) {
            case 0:
                if (r11.a) {
                    zd4.d("delete voice file (trimmed)");
                }
                break;
            default:
                if (r11.a) {
                    zd4.d("delete voice file (from resume)");
                }
                break;
        }
        return super.delete();
    }
}
