// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class u64 extends InputFilter.LengthFilter {
    public final /* synthetic */ w64 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u64(w64 w64Var) {
        super(128);
        this.a = w64Var;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            bm.C3(this.a.a);
            gy0.E.a();
        }
        return filter;
    }
}
