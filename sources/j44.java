// default package

import android.text.Editable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class j44 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile j44 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new n7b(cls, charSequence) : super.newEditable(charSequence);
    }
}
