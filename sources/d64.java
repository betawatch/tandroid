// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d64 extends InputFilter.LengthFilter {
    public final /* synthetic */ f64 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d64(f64 f64Var) {
        super(128);
        this.a = f64Var;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            ul.B3(this.a.a);
            by0.E.a();
        }
        return filter;
    }
}
