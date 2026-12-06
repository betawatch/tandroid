// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mqb extends ViewGroup.MarginLayoutParams {
    public oqb a;
    public oqb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mqb() {
        super(-2, -2);
        oqb oqbVar = oqb.e;
        this.a = oqbVar;
        this.b = oqbVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = oqbVar;
        this.b = oqbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mqb.class != obj.getClass()) {
            return false;
        }
        mqb mqbVar = (mqb) obj;
        return this.b.equals(mqbVar.b) && this.a.equals(mqbVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
