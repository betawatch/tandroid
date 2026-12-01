// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class e54 extends InputFilter.LengthFilter {
    public final /* synthetic */ g54 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e54(g54 g54Var) {
        super(128);
        this.a = g54Var;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            gl.A3(this.a.a);
            jx0.E.a();
        }
        return filter;
    }
}
