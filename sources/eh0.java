// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class eh0 extends bwa {
    public final /* synthetic */ byte R0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eh0(Context context, byte b) {
        super(context);
        this.R0 = b;
    }

    @Override // bwa
    public final boolean k(CharSequence charSequence) {
        switch (this.R0) {
            case 0:
                return l(oz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 1:
            case 2:
            case 3:
            default:
                return super.k(charSequence);
            case 4:
                return l(oz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 5:
                return l(oz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 6:
                return l(oz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
        }
    }

    @Override // bwa
    public final boolean l(CharSequence charSequence, boolean z) {
        switch (this.R0) {
            case 1:
                return super.l(oz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 2:
                return super.l(oz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), z);
            default:
                return super.l(charSequence, z);
        }
    }

    @Override // bwa, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.R0) {
            case 3:
                super.onMeasure(i, i2);
                setPivotY(getMeasuredHeight() / 2.0f);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }
}
