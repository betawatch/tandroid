// default package

import android.text.Editable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
