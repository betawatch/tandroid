// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s16 implements b68 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a4a b;

    public /* synthetic */ s16(a4a a4aVar, byte b) {
        this.a = b;
        this.b = a4aVar;
    }

    @Override // b68
    public final void c(int i) {
        byte b = this.a;
        a4a a4aVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                if (i == 1) {
                    a4aVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    a4aVar.run();
                    break;
                }
                break;
        }
    }
}
