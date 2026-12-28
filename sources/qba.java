// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class qba {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && qba.class == obj.getClass()) {
                qba qbaVar = (qba) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(qbaVar.c)) || Objects.equals(this.c, qbaVar.c);
                if (this.a != qbaVar.a || this.b != qbaVar.b || !z) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), Boolean.valueOf(this.b), this.c);
    }
}
