// default package

import android.text.Editable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
