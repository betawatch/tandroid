// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o16 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c7a b;

    public /* synthetic */ o16(c7a c7aVar, byte b) {
        this.a = b;
        this.b = c7aVar;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        c7a c7aVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (c7aVar != null && "paid".equals(str)) {
                    c7aVar.run();
                    break;
                }
                break;
            default:
                if (c7aVar != null && "paid".equals(str)) {
                    c7aVar.run();
                    break;
                }
                break;
        }
    }
}
