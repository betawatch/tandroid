// default package

import android.text.Editable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
