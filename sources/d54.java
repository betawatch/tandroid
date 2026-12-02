// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class d54 extends InputFilter.LengthFilter {
    public final /* synthetic */ f54 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d54(f54 f54Var) {
        super(128);
        this.a = f54Var;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            gl.A3(this.a.a);
            jx0.E.a();
        }
        return filter;
    }
}
