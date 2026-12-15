// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qsb extends ViewGroup.MarginLayoutParams {
    public ssb a;
    public ssb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qsb() {
        super(-2, -2);
        ssb ssbVar = ssb.e;
        this.a = ssbVar;
        this.b = ssbVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = ssbVar;
        this.b = ssbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qsb.class != obj.getClass()) {
            return false;
        }
        qsb qsbVar = (qsb) obj;
        return this.b.equals(qsbVar.b) && this.a.equals(qsbVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
