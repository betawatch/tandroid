// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f3c extends ViewGroup.MarginLayoutParams {
    public h3c a;
    public h3c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3c() {
        super(-2, -2);
        h3c h3cVar = h3c.e;
        this.a = h3cVar;
        this.b = h3cVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = h3cVar;
        this.b = h3cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f3c.class != obj.getClass()) {
            return false;
        }
        f3c f3cVar = (f3c) obj;
        return this.b.equals(f3cVar.b) && this.a.equals(f3cVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
