// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class r94 extends InputFilter.LengthFilter {
    public final /* synthetic */ t94 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r94(t94 t94Var) {
        super(128);
        this.a = t94Var;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            cm.C3(this.a.a);
            uy0.H.a();
        }
        return filter;
    }
}
