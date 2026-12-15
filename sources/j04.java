// default package

import android.text.Editable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class j04 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile j04 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new wxa(cls, charSequence) : super.newEditable(charSequence);
    }
}
