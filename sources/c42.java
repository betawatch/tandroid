// default package

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import java.math.BigDecimal;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c42 implements InputFilter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c42(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                mi9 mi9Var = (mi9) obj;
                if (mi9Var.n2 && !mi9Var.j2) {
                    li9 li9Var = mi9Var.f2;
                    if (li9Var != null && charSequence != null && i2 > i && i3 == i4) {
                        li9Var.M(charSequence.subSequence(i, i2));
                    }
                    break;
                }
                break;
            case 2:
                l7b l7bVar = (l7b) obj;
                if (charSequence.length() > 0 && Character.isWhitespace(charSequence.charAt(0))) {
                    if (TextUtils.isEmpty(l7bVar.getText()) || i3 == 0) {
                    }
                }
                break;
            default:
                zwc zwcVar = (zwc) obj;
                String str = spanned.subSequence(0, i3).toString() + ((Object) charSequence.subSequence(i, i2)) + ((Object) spanned.subSequence(i4, spanned.length()));
                int i5 = 9;
                BigDecimal valueOf = BigDecimal.valueOf(Long.MAX_VALUE, 9);
                if (zwcVar.l0) {
                    BigDecimal h0 = zwcVar.h0();
                    valueOf = valueOf.multiply(h0);
                    i5 = zwc.g0(h0);
                }
                int max = Math.max(str.indexOf(46), str.indexOf(44));
                if (max < 0 || (str.length() - max) - 1 <= i5) {
                    if (zwc.s0(str).compareTo(valueOf) > 0) {
                        break;
                    } else if (i != i2) {
                        boolean z = false;
                        for (int i6 = 0; i6 < str.length(); i6++) {
                            char charAt = str.charAt(i6);
                            if (charAt == '.' || charAt == ',') {
                                if (z) {
                                    break;
                                } else {
                                    z = true;
                                }
                            }
                        }
                        if (i3 != 0 || (!str.startsWith(".") && !str.startsWith(","))) {
                            if (str.startsWith("00")) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                } else {
                    break;
                }
                break;
        }
        return spanned.subSequence(i3, i4);
    }
}
