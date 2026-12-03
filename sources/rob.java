// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class rob extends ViewGroup.MarginLayoutParams {
    public tob a;
    public tob b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rob() {
        super(-2, -2);
        tob tobVar = tob.e;
        this.a = tobVar;
        this.b = tobVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = tobVar;
        this.b = tobVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rob.class != obj.getClass()) {
            return false;
        }
        rob robVar = (rob) obj;
        return this.b.equals(robVar.b) && this.a.equals(robVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
