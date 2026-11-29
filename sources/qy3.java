// default package

import android.text.Editable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qy3 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile qy3 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new fra(cls, charSequence) : super.newEditable(charSequence);
    }
}
