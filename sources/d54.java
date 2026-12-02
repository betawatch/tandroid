// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
