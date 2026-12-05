// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class eqb extends ViewGroup.MarginLayoutParams {
    public gqb a;
    public gqb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eqb() {
        super(-2, -2);
        gqb gqbVar = gqb.e;
        this.a = gqbVar;
        this.b = gqbVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = gqbVar;
        this.b = gqbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || eqb.class != obj.getClass()) {
            return false;
        }
        eqb eqbVar = (eqb) obj;
        return this.b.equals(eqbVar.b) && this.a.equals(eqbVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
