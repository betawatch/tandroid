// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dtb extends ViewGroup.MarginLayoutParams {
    public ftb a;
    public ftb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dtb() {
        super(-2, -2);
        ftb ftbVar = ftb.e;
        this.a = ftbVar;
        this.b = ftbVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = ftbVar;
        this.b = ftbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dtb.class != obj.getClass()) {
            return false;
        }
        dtb dtbVar = (dtb) obj;
        return this.b.equals(dtbVar.b) && this.a.equals(dtbVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
