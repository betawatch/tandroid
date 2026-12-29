// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d74 extends InputFilter.LengthFilter {
    public final /* synthetic */ f74 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d74(f74 f74Var) {
        super(128);
        this.a = f74Var;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            nm.E3(this.a.a);
            oy0.H.a();
        }
        return filter;
    }
}
