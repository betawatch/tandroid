// default package

import android.text.Editable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h14 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile h14 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new gya(cls, charSequence) : super.newEditable(charSequence);
    }
}
