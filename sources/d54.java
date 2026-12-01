// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class d54 extends InputFilter.LengthFilter {
    public final /* synthetic */ f54 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d54(f54 f54Var) {
        super(128);
        this.a = f54Var;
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
