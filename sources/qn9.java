// default package

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qn9 {
    public final ColorStateList a;
    public final Configuration b;
    public final int c;

    public qn9(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.a = colorStateList;
        this.b = configuration;
        this.c = theme == null ? 0 : theme.hashCode();
    }
}
