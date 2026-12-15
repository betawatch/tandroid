// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class mca {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && mca.class == obj.getClass()) {
                mca mcaVar = (mca) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(mcaVar.c)) || Objects.equals(this.c, mcaVar.c);
                if (this.a != mcaVar.a || this.b != mcaVar.b || !z) {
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
