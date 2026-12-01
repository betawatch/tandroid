// default package

import java.util.function.IntSupplier;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dr implements IntSupplier {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dr(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.function.IntSupplier
    public final int getAsInt() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((fr) obj).u3.f() << 1;
            case 1:
                return ((fr) obj).w3.f() << 1;
            case 2:
                return ConnectionsManager.getInstance(((fr) obj).b).isTestBackend() ? 5 : 20;
            case 3:
                return ConnectionsManager.getInstance(((fr) obj).b).isTestBackend() ? 5 : 20;
            case 4:
                return !ConnectionsManager.getInstance(((fr) obj).b).isTestBackend() ? 100 : 5;
            case 5:
                return ConnectionsManager.getInstance(((fr) obj).b).isTestBackend() ? 10 : 30;
            default:
                return yn2.f(((xv9) obj).U, -1290001879, 1375731712);
        }
    }
}
