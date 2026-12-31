// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f54 extends InputFilter.LengthFilter {
    public final /* synthetic */ h54 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f54(h54 h54Var) {
        super(128);
        this.a = h54Var;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            pm.E3(this.a.a);
            dy0.H.a();
        }
        return filter;
    }
}
