// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class f7a {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && f7a.class == obj.getClass()) {
                f7a f7aVar = (f7a) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(f7aVar.c)) || Objects.equals(this.c, f7aVar.c);
                if (this.a != f7aVar.a || this.b != f7aVar.b || !z) {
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
