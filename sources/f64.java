// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class f64 extends InputFilter.LengthFilter {
    public final /* synthetic */ h64 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f64(h64 h64Var) {
        super(128);
        this.a = h64Var;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            am.C3(this.a.a);
            gy0.E.a();
        }
        return filter;
    }
}
