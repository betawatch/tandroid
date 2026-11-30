// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jlb extends ViewGroup.MarginLayoutParams {
    public llb a;
    public llb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jlb() {
        super(-2, -2);
        llb llbVar = llb.e;
        this.a = llbVar;
        this.b = llbVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = llbVar;
        this.b = llbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jlb.class != obj.getClass()) {
            return false;
        }
        jlb jlbVar = (jlb) obj;
        return this.b.equals(jlbVar.b) && this.a.equals(jlbVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
