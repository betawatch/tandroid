// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bqe extends ViewGroup.MarginLayoutParams {
    public dqe a;
    public dqe b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bqe() {
        super(-2, -2);
        dqe dqeVar = dqe.e;
        this.a = dqeVar;
        this.b = dqeVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = dqeVar;
        this.b = dqeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bqe.class != obj.getClass()) {
            return false;
        }
        bqe bqeVar = (bqe) obj;
        return this.b.equals(bqeVar.b) && this.a.equals(bqeVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
