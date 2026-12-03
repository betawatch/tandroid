// default package

import android.text.Editable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class oz3 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile oz3 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new cua(cls, charSequence) : super.newEditable(charSequence);
    }
}
