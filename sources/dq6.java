// default package

import java.io.File;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dq6 extends File {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dq6(File file, String str, byte b) {
        super(file, str);
        this.a = b;
    }

    @Override // java.io.File
    public final boolean delete() {
        switch (this.a) {
            case 0:
                if (g11.a) {
                    ed4.d("delete voice file (trimmed)");
                }
                break;
            default:
                if (g11.a) {
                    ed4.d("delete voice file (from resume)");
                }
                break;
        }
        return super.delete();
    }
}
