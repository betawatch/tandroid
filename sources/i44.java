// default package

import android.text.Editable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i44 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile i44 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new o6b(cls, charSequence) : super.newEditable(charSequence);
    }
}
