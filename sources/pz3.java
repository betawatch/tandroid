// default package

import android.text.Editable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pz3 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile pz3 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new pva(cls, charSequence) : super.newEditable(charSequence);
    }
}
