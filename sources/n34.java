// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n34 extends InputFilter.LengthFilter {
    public final /* synthetic */ p34 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n34(p34 p34Var) {
        super(128);
        this.a = p34Var;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            pm.E3(this.a.a);
            yx0.H.a();
        }
        return filter;
    }
}
