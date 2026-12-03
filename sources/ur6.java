// default package

import java.io.File;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ur6 extends File {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ur6(File file, String str, byte b) {
        super(file, str);
        this.a = b;
    }

    @Override // java.io.File
    public final boolean delete() {
        switch (this.a) {
            case 0:
                if (d21.a) {
                    ve4.d("delete voice file (trimmed)");
                }
                break;
            default:
                if (d21.a) {
                    ve4.d("delete voice file (from resume)");
                }
                break;
        }
        return super.delete();
    }
}
