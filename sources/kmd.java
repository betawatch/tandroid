// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kmd extends ViewGroup.MarginLayoutParams {
    public mmd a;
    public mmd b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kmd() {
        super(-2, -2);
        mmd mmdVar = mmd.e;
        this.a = mmdVar;
        this.b = mmdVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = mmdVar;
        this.b = mmdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kmd.class != obj.getClass()) {
            return false;
        }
        kmd kmdVar = (kmd) obj;
        return this.b.equals(kmdVar.b) && this.a.equals(kmdVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
