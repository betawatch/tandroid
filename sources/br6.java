// default package

import java.io.File;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class br6 extends File {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ br6(File file, String str, byte b) {
        super(file, str);
        this.a = b;
    }

    @Override // java.io.File
    public final boolean delete() {
        switch (this.a) {
            case 0:
                if (r11.a) {
                    ae4.d("delete voice file (trimmed)");
                }
                break;
            default:
                if (r11.a) {
                    ae4.d("delete voice file (from resume)");
                }
                break;
        }
        return super.delete();
    }
}
