// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rmb extends ViewGroup.MarginLayoutParams {
    public tmb a;
    public tmb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rmb() {
        super(-2, -2);
        tmb tmbVar = tmb.e;
        this.a = tmbVar;
        this.b = tmbVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = tmbVar;
        this.b = tmbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rmb.class != obj.getClass()) {
            return false;
        }
        rmb rmbVar = (rmb) obj;
        return this.b.equals(rmbVar.b) && this.a.equals(rmbVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
