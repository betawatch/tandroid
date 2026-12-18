// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e1c extends ViewGroup.MarginLayoutParams {
    public g1c a;
    public g1c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1c() {
        super(-2, -2);
        g1c g1cVar = g1c.e;
        this.a = g1cVar;
        this.b = g1cVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = g1cVar;
        this.b = g1cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e1c.class != obj.getClass()) {
            return false;
        }
        e1c e1cVar = (e1c) obj;
        return this.b.equals(e1cVar.b) && this.a.equals(e1cVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
