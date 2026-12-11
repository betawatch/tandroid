// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class erb extends ViewGroup.MarginLayoutParams {
    public grb a;
    public grb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public erb() {
        super(-2, -2);
        grb grbVar = grb.e;
        this.a = grbVar;
        this.b = grbVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = grbVar;
        this.b = grbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || erb.class != obj.getClass()) {
            return false;
        }
        erb erbVar = (erb) obj;
        return this.b.equals(erbVar.b) && this.a.equals(erbVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
