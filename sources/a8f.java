// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class a8f extends z7f {
    public a8f(h8f h8fVar, WindowInsets windowInsets) {
        super(h8fVar, windowInsets);
    }

    @Override // e8f
    public h8f a() {
        return h8f.h(null, this.c.consumeDisplayCutout());
    }

    @Override // e8f
    public rv3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new rv3(displayCutout);
    }

    @Override // y7f, e8f
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a8f)) {
            return false;
        }
        a8f a8fVar = (a8f) obj;
        return Objects.equals(this.c, a8fVar.c) && Objects.equals(this.g, a8fVar.g) && y7f.B(this.h, a8fVar.h);
    }

    @Override // e8f
    public int hashCode() {
        return this.c.hashCode();
    }
}
