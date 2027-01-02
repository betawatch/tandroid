// default package

import android.text.Editable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dy3 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile dy3 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new sma(cls, charSequence) : super.newEditable(charSequence);
    }
}
