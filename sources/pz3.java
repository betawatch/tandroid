// default package

import android.text.Editable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class pz3 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile pz3 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new cua(cls, charSequence) : super.newEditable(charSequence);
    }
}
