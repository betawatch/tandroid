// default package

import java.io.File;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
