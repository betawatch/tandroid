// default package

import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tk extends nj6 {
    @Override // nj6, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(o24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
    }
}
