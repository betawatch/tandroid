// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class u3g extends t3g {
    public u3g(b4g b4gVar, WindowInsets windowInsets) {
        super(b4gVar, windowInsets);
    }

    @Override // y3g
    public b4g a() {
        return b4g.h(null, this.c.consumeDisplayCutout());
    }

    @Override // y3g
    public ss3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new ss3(displayCutout);
    }

    @Override // s3g, y3g
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u3g)) {
            return false;
        }
        u3g u3gVar = (u3g) obj;
        return Objects.equals(this.c, u3gVar.c) && Objects.equals(this.g, u3gVar.g) && s3g.B(this.h, u3gVar.h);
    }

    @Override // y3g
    public int hashCode() {
        return this.c.hashCode();
    }
}
