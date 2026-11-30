// default package

import android.text.Editable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tx3 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile tx3 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new wqa(cls, charSequence) : super.newEditable(charSequence);
    }
}
