// default package

import android.animation.TypeEvaluator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ht implements TypeEvaluator {
    public static final ht a = new ht();

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        int intValue = ((Integer) obj).intValue();
        float f2 = ((intValue >> 24) & uv7.d4) / 255.0f;
        float f3 = ((intValue >> 16) & uv7.d4) / 255.0f;
        float f4 = ((intValue >> 8) & uv7.d4) / 255.0f;
        int intValue2 = ((Integer) obj2).intValue();
        float f5 = ((intValue2 >> 24) & uv7.d4) / 255.0f;
        float f6 = ((intValue2 >> 16) & uv7.d4) / 255.0f;
        float f7 = ((intValue2 >> 8) & uv7.d4) / 255.0f;
        float pow = (float) Math.pow(f3, 2.2d);
        float pow2 = (float) Math.pow(f4, 2.2d);
        float pow3 = (float) Math.pow((intValue & uv7.d4) / 255.0f, 2.2d);
        float pow4 = (float) Math.pow(f6, 2.2d);
        float pow5 = (float) Math.pow(f7, 2.2d);
        float pow6 = (float) Math.pow((intValue2 & uv7.d4) / 255.0f, 2.2d);
        return Integer.valueOf((Math.round(jo4.z(f5, f2, f, f2) * 255.0f) << 24) | (Math.round(((float) Math.pow(jo4.z(pow4, pow, f, pow), 0.45454545454545453d)) * 255.0f) << 16) | (Math.round(((float) Math.pow(jo4.z(pow5, pow2, f, pow2), 0.45454545454545453d)) * 255.0f) << 8) | Math.round(((float) Math.pow(jo4.z(pow6, pow3, f, pow3), 0.45454545454545453d)) * 255.0f));
    }
}
