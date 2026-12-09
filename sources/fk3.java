// default package

import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fk3 extends q69 {
    public final /* synthetic */ byte f0 = 1;
    public final /* synthetic */ Object g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk3(f8c f8cVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = f8cVar;
    }

    @Override // q69
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((am3) obj).a.getViewOffset();
            default:
                return ((f8c) obj).O.n3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk3(String str, String str2, am3 am3Var) {
        super(str, str2);
        this.g0 = am3Var;
    }
}
