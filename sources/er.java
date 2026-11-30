// default package

import java.util.function.IntSupplier;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class er implements IntSupplier {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ er(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.function.IntSupplier
    public final int getAsInt() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((gr) obj).t3.f() << 1;
            case 1:
                return ((gr) obj).v3.f() << 1;
            case 2:
                return ConnectionsManager.getInstance(((gr) obj).b).isTestBackend() ? 5 : 20;
            case 3:
                return ConnectionsManager.getInstance(((gr) obj).b).isTestBackend() ? 5 : 20;
            case 4:
                return !ConnectionsManager.getInstance(((gr) obj).b).isTestBackend() ? 100 : 5;
            case 5:
                return ConnectionsManager.getInstance(((gr) obj).b).isTestBackend() ? 10 : 30;
            default:
                return en2.f(((ot9) obj).U, -1290001879, 1375731712);
        }
    }
}
