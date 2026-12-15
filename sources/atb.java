// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class atb extends ViewGroup.MarginLayoutParams {
    public ctb a;
    public ctb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public atb() {
        super(-2, -2);
        ctb ctbVar = ctb.e;
        this.a = ctbVar;
        this.b = ctbVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = ctbVar;
        this.b = ctbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || atb.class != obj.getClass()) {
            return false;
        }
        atb atbVar = (atb) obj;
        return this.b.equals(atbVar.b) && this.a.equals(atbVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
