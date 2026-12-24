// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class jvb extends ViewGroup.MarginLayoutParams {
    public lvb a;
    public lvb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jvb() {
        super(-2, -2);
        lvb lvbVar = lvb.e;
        this.a = lvbVar;
        this.b = lvbVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = lvbVar;
        this.b = lvbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jvb.class != obj.getClass()) {
            return false;
        }
        jvb jvbVar = (jvb) obj;
        return this.b.equals(jvbVar.b) && this.a.equals(jvbVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
