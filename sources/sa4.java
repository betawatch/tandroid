// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sa4 extends InputFilter.LengthFilter {
    public final /* synthetic */ ua4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa4(ua4 ua4Var) {
        super(128);
        this.a = ua4Var;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            an.E3(this.a.a);
            oz0.H.a();
        }
        return filter;
    }
}
