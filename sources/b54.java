// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b54 extends InputFilter.LengthFilter {
    public final /* synthetic */ d54 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b54(d54 d54Var) {
        super(128);
        this.a = d54Var;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            hm.z3(this.a.a);
            xx0.E.a();
        }
        return filter;
    }
}
