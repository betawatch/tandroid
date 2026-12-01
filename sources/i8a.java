// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class i8a {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && i8a.class == obj.getClass()) {
                i8a i8aVar = (i8a) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(i8aVar.c)) || Objects.equals(this.c, i8aVar.c);
                if (this.a != i8aVar.a || this.b != i8aVar.b || !z) {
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
