// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class j7a {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && j7a.class == obj.getClass()) {
                j7a j7aVar = (j7a) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(j7aVar.c)) || Objects.equals(this.c, j7aVar.c);
                if (this.a != j7aVar.a || this.b != j7aVar.b || !z) {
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
