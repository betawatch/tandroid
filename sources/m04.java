// default package

import android.text.Editable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class m04 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile m04 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new a0b(cls, charSequence) : super.newEditable(charSequence);
    }
}
