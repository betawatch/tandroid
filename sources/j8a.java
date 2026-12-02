// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class j8a {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && j8a.class == obj.getClass()) {
                j8a j8aVar = (j8a) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(j8aVar.c)) || Objects.equals(this.c, j8aVar.c);
                if (this.a != j8aVar.a || this.b != j8aVar.b || !z) {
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
