// default package

import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class co3 extends ue9 {
    public final /* synthetic */ byte f0 = 1;
    public final /* synthetic */ Object g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co3(h2e h2eVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = h2eVar;
    }

    @Override // ue9
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((xp3) obj).a.getViewOffset();
            default:
                return ((h2e) obj).R.p3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co3(String str, String str2, xp3 xp3Var) {
        super(str, str2);
        this.g0 = xp3Var;
    }
}
