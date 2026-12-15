// default package

import android.text.Editable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class l04 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile l04 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new zxa(cls, charSequence) : super.newEditable(charSequence);
    }
}
