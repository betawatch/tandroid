// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ra4 extends InputFilter.LengthFilter {
    public final /* synthetic */ ta4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra4(ta4 ta4Var) {
        super(128);
        this.a = ta4Var;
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
