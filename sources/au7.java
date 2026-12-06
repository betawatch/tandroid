// default package

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class au7 {
    public final Bundle a;
    public IconCompat b;
    public final tg9[] c;
    public final boolean d;
    public final boolean e;
    public final byte f;
    public final int g;
    public final CharSequence h;
    public final PendingIntent i;

    /* JADX WARN: Multi-variable type inference failed */
    public au7(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, tg9[] tg9VarArr, boolean z, int i, boolean z2) {
        this.e = true;
        this.b = iconCompat;
        if (iconCompat != null && iconCompat.i() == 2) {
            this.g = iconCompat.g();
        }
        this.h = lu7.c(charSequence);
        this.i = pendingIntent;
        this.a = bundle;
        this.c = tg9VarArr;
        this.d = z;
        this.f = i;
        this.e = z2;
    }

    public final IconCompat a() {
        int i;
        IconCompat iconCompat = this.b;
        if (iconCompat != null || (i = this.g) == 0) {
            return iconCompat;
        }
        IconCompat e = IconCompat.e(null, "", i);
        this.b = e;
        return e;
    }
}
