// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o36 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n9a b;

    public /* synthetic */ o36(n9a n9aVar, byte b) {
        this.a = b;
        this.b = n9aVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        n9a n9aVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (n9aVar != null && "paid".equals(str)) {
                    n9aVar.run();
                    break;
                }
                break;
            default:
                if (n9aVar != null && "paid".equals(str)) {
                    n9aVar.run();
                    break;
                }
                break;
        }
    }
}
