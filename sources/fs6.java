// default package

import java.io.File;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fs6 extends File {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fs6(File file, String str, byte b) {
        super(file, str);
        this.a = b;
    }

    @Override // java.io.File
    public final boolean delete() {
        switch (this.a) {
            case 0:
                if (e21.a) {
                    ef4.d("delete voice file (trimmed)");
                }
                break;
            default:
                if (e21.a) {
                    ef4.d("delete voice file (from resume)");
                }
                break;
        }
        return super.delete();
    }
}
