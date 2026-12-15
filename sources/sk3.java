// default package

import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sk3 extends n79 {
    public final /* synthetic */ byte f0 = 1;
    public final /* synthetic */ Object g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk3(dac dacVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = dacVar;
    }

    @Override // n79
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((nm3) obj).a.getViewOffset();
            default:
                return ((dac) obj).O.n3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk3(String str, String str2, nm3 nm3Var) {
        super(str, str2);
        this.g0 = nm3Var;
    }
}
