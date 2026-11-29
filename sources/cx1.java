// default package

import android.text.InputFilter;
import android.text.Spanned;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx1 implements InputFilter {
    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        int i5 = ChatActivityEnterView.f8;
        for (int i6 = i; i6 < i2; i6++) {
            char charAt = charSequence.charAt(i6);
            if (charAt == '\n' || charAt == '\r') {
                StringBuilder sb = new StringBuilder(i2 - i);
                while (i < i2) {
                    char charAt2 = charSequence.charAt(i);
                    if (charAt2 != '\n' && charAt2 != '\r') {
                        sb.append(charAt2);
                    }
                    i++;
                }
                return sb;
            }
        }
        return null;
    }
}
