// default package

import android.view.View;
import j$.util.function.Predicate$-CC;
import java.util.Map;
import java.util.function.Predicate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh implements Predicate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;

    public /* synthetic */ gh(byte b, long j) {
        this.a = b;
        this.b = j;
    }

    public final /* synthetic */ Predicate and(Predicate predicate) {
        byte b = this.a;
        return Predicate$-CC.$default$and(this, predicate);
    }

    public final /* synthetic */ Predicate negate() {
        byte b = this.a;
        return Predicate$-CC.$default$negate(this);
    }

    public final /* synthetic */ Predicate or(Predicate predicate) {
        byte b = this.a;
        return Predicate$-CC.$default$or(this, predicate);
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        byte b = this.a;
        long j = this.b;
        switch (b) {
            case 0:
                TLObject tLObject = (TLObject) obj;
                if (!(tLObject instanceof TLRPC.User)) {
                    if (tLObject instanceof TLRPC.Chat) {
                        break;
                    }
                } else if (((TLRPC.User) tLObject).id != j) {
                }
                break;
            case 1:
                if (((TLRPC.User) obj).id != j) {
                    break;
                }
                break;
            case 2:
                if (((TLRPC.User) obj).id != j) {
                    break;
                }
                break;
            default:
                Map.Entry entry = (Map.Entry) obj;
                if (((View) entry.getKey()).isAttachedToWindow() && ((View) entry.getKey()).isShown() && ((View) entry.getKey()).getWindowVisibility() == 0 && j - ((Long) entry.getValue()).longValue() <= 300) {
                    break;
                }
                break;
        }
        return false;
    }
}
