// default package

import android.text.Editable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class m04 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile m04 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new cya(cls, charSequence) : super.newEditable(charSequence);
    }
}
