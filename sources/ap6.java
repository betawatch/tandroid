// default package

import java.io.File;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ap6 extends File {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ap6(File file, String str, byte b) {
        super(file, str);
        this.a = b;
    }

    @Override // java.io.File
    public final boolean delete() {
        switch (this.a) {
            case 0:
                if (g11.a) {
                    yc4.d("delete voice file (trimmed)");
                }
                break;
            default:
                if (g11.a) {
                    yc4.d("delete voice file (from resume)");
                }
                break;
        }
        return super.delete();
    }
}
