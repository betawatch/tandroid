// default package

import android.text.Editable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ty3 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile ty3 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new jta(cls, charSequence) : super.newEditable(charSequence);
    }
}
