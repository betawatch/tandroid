// default package

import android.text.Editable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class m04 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile m04 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new a0b(cls, charSequence) : super.newEditable(charSequence);
    }
}
