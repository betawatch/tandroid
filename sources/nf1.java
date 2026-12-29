// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nf1 {
    public static final ua c = new ua((byte) 18);
    public final k63 a;
    public final int b;

    public nf1(SpannableStringBuilder spannableStringBuilder, Layout.Alignment alignment, float f, int i, float f2, int i2, boolean z, int i3, int i4) {
        this.a = new k63(spannableStringBuilder, alignment, null, null, f, 0, i, f2, i2, TLObject.FLAG_31, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, z, z ? i3 : -16777216, TLObject.FLAG_31, 0.0f, 0);
        this.b = i4;
    }
}
