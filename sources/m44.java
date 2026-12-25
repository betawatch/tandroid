// default package

import android.text.Editable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class m44 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile m44 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new v6b(cls, charSequence) : super.newEditable(charSequence);
    }
}
