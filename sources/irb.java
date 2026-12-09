// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class irb extends ViewGroup.MarginLayoutParams {
    public krb a;
    public krb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public irb() {
        super(-2, -2);
        krb krbVar = krb.e;
        this.a = krbVar;
        this.b = krbVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = krbVar;
        this.b = krbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || irb.class != obj.getClass()) {
            return false;
        }
        irb irbVar = (irb) obj;
        return this.b.equals(irbVar.b) && this.a.equals(irbVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
