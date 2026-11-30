// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class i44 extends InputFilter.LengthFilter {
    public final /* synthetic */ k44 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i44(k44 k44Var) {
        super(128);
        this.a = k44Var;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            hl.A3(this.a.a);
            yw0.E.a();
        }
        return filter;
    }
}
