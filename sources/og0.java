// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class og0 extends xxa {
    public final /* synthetic */ byte O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ og0(Context context, byte b) {
        super(context);
        this.O0 = b;
    }

    @Override // xxa
    public final boolean k(CharSequence charSequence) {
        switch (this.O0) {
            case 0:
                return l(sy3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 4:
                return l(sy3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 5:
                return l(sy3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            default:
                return super.k(charSequence);
        }
    }

    @Override // xxa
    public final boolean l(CharSequence charSequence, boolean z) {
        switch (this.O0) {
            case 1:
                return super.l(sy3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), z);
            case 2:
                return super.l(sy3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), z);
            default:
                return super.l(charSequence, z);
        }
    }

    @Override // xxa, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.O0) {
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
