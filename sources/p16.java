// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p16 implements y48 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c7a b;

    public /* synthetic */ p16(c7a c7aVar, byte b) {
        this.a = b;
        this.b = c7aVar;
    }

    @Override // y48
    public final void c(int i) {
        byte b = this.a;
        c7a c7aVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    c7aVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    c7aVar.run();
                    break;
                }
                break;
        }
    }
}
