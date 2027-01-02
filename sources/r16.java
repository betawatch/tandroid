// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class r16 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a4a b;

    public /* synthetic */ r16(a4a a4aVar, byte b) {
        this.a = b;
        this.b = a4aVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        a4a a4aVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                if (a4aVar != null && "paid".equals(str)) {
                    a4aVar.run();
                    break;
                }
                break;
            default:
                if (a4aVar != null && "paid".equals(str)) {
                    a4aVar.run();
                    break;
                }
                break;
        }
    }
}
