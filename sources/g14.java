// default package

import android.text.Editable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class g14 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile g14 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new lwa(cls, charSequence) : super.newEditable(charSequence);
    }
}
