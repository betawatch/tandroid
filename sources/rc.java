// default package

import android.graphics.Color;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class rc {
    public final float a;
    public final si2 b;
    public final si2 c;

    public rc(float f) {
        this.a = f;
        this.b = a(10.0f * f, new qc(f, (byte) 0));
        this.c = a(4.0f * f, new qc(f, (byte) 1));
    }

    public static si2 a(float f, qc qcVar) {
        float pow;
        float[] fArr = new float[32];
        int[] iArr = new int[32];
        for (int i = 0; i < 32; i++) {
            fArr[i] = (i * f) / 31.0f;
            switch (qcVar.a) {
                case 0:
                    pow = (float) Math.pow(Math.max(0.0d, 1.0d - (r4 / (qcVar.b * 10.0f))), 2.2d);
                    break;
                default:
                    pow = (((float) Math.exp((-r4) / (qcVar.b * 0.9f))) - 0.011743626f) / 0.9882564f;
                    break;
            }
            iArr[i] = Color.argb(Math.round(Utilities.i(pow, 1.0f, 0.0f) * 255.0f), op7.d4, op7.d4, op7.d4);
        }
        return new si2(fArr, iArr, (byte) 4);
    }
}
