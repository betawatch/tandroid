// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class sad extends rad {
    public sad(zad zadVar, WindowInsets windowInsets) {
        super(zadVar, windowInsets);
    }

    @Override // wad
    public zad a() {
        return zad.h(null, this.c.consumeDisplayCutout());
    }

    @Override // wad
    public jr3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new jr3(displayCutout);
    }

    @Override // qad, wad
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sad)) {
            return false;
        }
        sad sadVar = (sad) obj;
        return Objects.equals(this.c, sadVar.c) && Objects.equals(this.g, sadVar.g) && qad.B(this.h, sadVar.h);
    }

    @Override // wad
    public int hashCode() {
        return this.c.hashCode();
    }
}
