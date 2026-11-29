// default package

import java.io.File;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class up6 extends File {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ up6(File file, String str, byte b) {
        super(file, str);
        this.a = b;
    }

    @Override // java.io.File
    public final boolean delete() {
        switch (this.a) {
            case 0:
                if (f21.a) {
                    fd4.d("delete voice file (trimmed)");
                }
                break;
            default:
                if (f21.a) {
                    fd4.d("delete voice file (from resume)");
                }
                break;
        }
        return super.delete();
    }
}
