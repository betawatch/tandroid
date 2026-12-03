// default package

import android.text.Editable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
