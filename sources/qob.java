// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qob extends ViewGroup.MarginLayoutParams {
    public sob a;
    public sob b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qob() {
        super(-2, -2);
        sob sobVar = sob.e;
        this.a = sobVar;
        this.b = sobVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = sobVar;
        this.b = sobVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qob.class != obj.getClass()) {
            return false;
        }
        qob qobVar = (qob) obj;
        return this.b.equals(qobVar.b) && this.a.equals(qobVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
