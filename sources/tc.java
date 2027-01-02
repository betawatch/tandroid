// default package

import android.graphics.Color;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tc {
    public final float a;
    public final sc b;
    public final sc c;

    public tc(float f) {
        this.a = f;
        this.b = a(10.0f * f, new rc(f, (byte) 0));
        this.c = a(4.0f * f, new rc(f, (byte) 1));
    }

    public static sc a(float f, rc rcVar) {
        float pow;
        float[] fArr = new float[32];
        int[] iArr = new int[32];
        for (int i = 0; i < 32; i++) {
            fArr[i] = (i * f) / 31.0f;
            switch (rcVar.a) {
                case 0:
                    pow = (float) Math.pow(Math.max(0.0d, 1.0d - (r4 / (rcVar.b * 10.0f))), 2.2d);
                    break;
                default:
                    pow = (((float) Math.exp((-r4) / (rcVar.b * 0.9f))) - 0.011743626f) / 0.9882564f;
                    break;
            }
            iArr[i] = Color.argb(Math.round(Utilities.i(pow, 1.0f, 0.0f) * 255.0f), jq7.d4, jq7.d4, jq7.d4);
        }
        return new sc(fArr, iArr);
    }
}
