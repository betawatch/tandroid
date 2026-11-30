// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r26 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j8a b;

    public /* synthetic */ r26(j8a j8aVar, byte b) {
        this.a = b;
        this.b = j8aVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        j8a j8aVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (j8aVar != null && "paid".equals(str)) {
                    j8aVar.run();
                    break;
                }
                break;
            default:
                if (j8aVar != null && "paid".equals(str)) {
                    j8aVar.run();
                    break;
                }
                break;
        }
    }
}
