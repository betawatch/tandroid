// default package

import android.animation.TypeEvaluator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class us implements TypeEvaluator {
    public static final us a = new us();

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        int intValue = ((Integer) obj).intValue();
        float f2 = ((intValue >> 24) & es7.d4) / 255.0f;
        float f3 = ((intValue >> 16) & es7.d4) / 255.0f;
        float f4 = ((intValue >> 8) & es7.d4) / 255.0f;
        int intValue2 = ((Integer) obj2).intValue();
        float f5 = ((intValue2 >> 24) & es7.d4) / 255.0f;
        float f6 = ((intValue2 >> 16) & es7.d4) / 255.0f;
        float f7 = ((intValue2 >> 8) & es7.d4) / 255.0f;
        float pow = (float) Math.pow(f3, 2.2d);
        float pow2 = (float) Math.pow(f4, 2.2d);
        float pow3 = (float) Math.pow((intValue & es7.d4) / 255.0f, 2.2d);
        float pow4 = (float) Math.pow(f6, 2.2d);
        float pow5 = (float) Math.pow(f7, 2.2d);
        float pow6 = (float) Math.pow((intValue2 & es7.d4) / 255.0f, 2.2d);
        return Integer.valueOf((Math.round(jg4.A(f5, f2, f, f2) * 255.0f) << 24) | (Math.round(((float) Math.pow(jg4.A(pow4, pow, f, pow), 0.45454545454545453d)) * 255.0f) << 16) | (Math.round(((float) Math.pow(jg4.A(pow5, pow2, f, pow2), 0.45454545454545453d)) * 255.0f) << 8) | Math.round(((float) Math.pow(jg4.A(pow6, pow3, f, pow3), 0.45454545454545453d)) * 255.0f));
    }
}
