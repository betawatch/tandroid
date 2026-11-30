// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s26 implements g68 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j8a b;

    public /* synthetic */ s26(j8a j8aVar, byte b) {
        this.a = b;
        this.b = j8aVar;
    }

    @Override // g68
    public final void c(int i) {
        byte b = this.a;
        j8a j8aVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    j8aVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    j8aVar.run();
                    break;
                }
                break;
        }
    }
}
