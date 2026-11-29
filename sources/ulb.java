// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ulb extends ViewGroup.MarginLayoutParams {
    public wlb a;
    public wlb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ulb() {
        super(-2, -2);
        wlb wlbVar = wlb.e;
        this.a = wlbVar;
        this.b = wlbVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = wlbVar;
        this.b = wlbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ulb.class != obj.getClass()) {
            return false;
        }
        ulb ulbVar = (ulb) obj;
        return this.b.equals(ulbVar.b) && this.a.equals(ulbVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
