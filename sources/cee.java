// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cee extends ViewGroup.MarginLayoutParams {
    public eee a;
    public eee b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cee() {
        super(-2, -2);
        eee eeeVar = eee.e;
        this.a = eeeVar;
        this.b = eeeVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = eeeVar;
        this.b = eeeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cee.class != obj.getClass()) {
            return false;
        }
        cee ceeVar = (cee) obj;
        return this.b.equals(ceeVar.b) && this.a.equals(ceeVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
