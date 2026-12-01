// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
