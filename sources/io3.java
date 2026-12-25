// default package

import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class io3 extends ye9 {
    public final /* synthetic */ byte f0 = 1;
    public final /* synthetic */ Object g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io3(gjc gjcVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = gjcVar;
    }

    @Override // ye9
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((dq3) obj).a.getViewOffset();
            default:
                return ((gjc) obj).R.p3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io3(String str, String str2, dq3 dq3Var) {
        super(str, str2);
        this.g0 = dq3Var;
    }
}
