// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gqe extends ViewGroup.MarginLayoutParams {
    public iqe a;
    public iqe b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gqe() {
        super(-2, -2);
        iqe iqeVar = iqe.e;
        this.a = iqeVar;
        this.b = iqeVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = iqeVar;
        this.b = iqeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gqe.class != obj.getClass()) {
            return false;
        }
        gqe gqeVar = (gqe) obj;
        return this.b.equals(gqeVar.b) && this.a.equals(gqeVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
