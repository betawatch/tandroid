// default package

import android.text.Editable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qz3 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile qz3 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new ora(cls, charSequence) : super.newEditable(charSequence);
    }
}
