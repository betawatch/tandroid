// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cf1 {
    public static final va c = new va((byte) 18);
    public final p63 a;
    public final int b;

    public cf1(SpannableStringBuilder spannableStringBuilder, Layout.Alignment alignment, float f, int i, float f2, int i2, boolean z, int i3, int i4) {
        this.a = new p63(spannableStringBuilder, alignment, null, null, f, 0, i, f2, i2, TLObject.FLAG_31, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, z, z ? i3 : -16777216, TLObject.FLAG_31, 0.0f, 0);
        this.b = i4;
    }
}
