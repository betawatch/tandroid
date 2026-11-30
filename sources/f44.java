// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f44 extends InputFilter.LengthFilter {
    public final /* synthetic */ h44 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f44(h44 h44Var) {
        super(128);
        this.a = h44Var;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            gl.A3(this.a.a);
            yw0.E.a();
        }
        return filter;
    }
}
