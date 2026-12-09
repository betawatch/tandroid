// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h64 extends InputFilter.LengthFilter {
    public final /* synthetic */ j64 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h64(j64 j64Var) {
        super(128);
        this.a = j64Var;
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
