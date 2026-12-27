// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bld extends ViewGroup.MarginLayoutParams {
    public dld a;
    public dld b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bld() {
        super(-2, -2);
        dld dldVar = dld.e;
        this.a = dldVar;
        this.b = dldVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = dldVar;
        this.b = dldVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bld.class != obj.getClass()) {
            return false;
        }
        bld bldVar = (bld) obj;
        return this.b.equals(bldVar.b) && this.a.equals(bldVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
