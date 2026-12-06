// default package

import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nj extends db6 {
    @Override // db6, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(yx3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
    }
}
