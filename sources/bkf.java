// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class bkf {
    public static void a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float[] fArr) {
        float f9 = f3 - f;
        float f10 = f4 - f2;
        float hypot = (float) Math.hypot(f9, f10);
        float abs = Math.abs(f5);
        float f11 = (f9 * f6) + f;
        float f12 = (f10 * f6) + f2;
        if (hypot > 1.0E-4f && abs > 1.0E-4f) {
            float f13 = ((abs * abs) + ((hypot * hypot) / 4.0f)) / (abs * 2.0f);
            float f14 = f5 > 0.0f ? 1.0f : -1.0f;
            float f15 = (f9 / hypot) * f14;
            float f16 = f13 - abs;
            float f17 = ((f + f3) / 2.0f) - ((((-f10) / hypot) * f14) * f16);
            float f18 = ((f2 + f4) / 2.0f) - (f15 * f16);
            float atan2 = (float) Math.atan2(f2 - f18, f - f17);
            float atan22 = ((float) Math.atan2(f4 - f18, f3 - f17)) - atan2;
            if (atan22 > 3.141592653589793d) {
                atan22 -= 6.2831855f;
            }
            if (atan22 < -3.141592653589793d) {
                atan22 += 6.2831855f;
            }
            double d = (atan22 * f6) + atan2;
            f11 = (((float) Math.cos(d)) * f13) + f17;
            f12 = (f13 * ((float) Math.sin(d))) + f18;
        }
        float f19 = 1.1f * f7;
        fArr[0] = ((d(f11, f19, 1.0f - f19) - f11) * f8) + f11;
        fArr[1] = ((d(f12, 1.04f * f7, 1.0f - (1.16f * f7)) - f12) * f8) + f12;
        fArr[2] = f7;
    }

    public static float b(float f, int i) {
        return y40.y((i == 0 || i == 1) ? 1.0f : -1.0f, f, 0.70710677f, 0.5f);
    }

    public static float c(float f, int i) {
        return y40.y((i == 1 || i == 2) ? 1.0f : -1.0f, f, 0.70710677f, 0.5f);
    }

    public static float d(float f, float f2, float f3) {
        if (f3 < f2) {
            return (f2 + f3) / 2.0f;
        }
        if (f3 - f2 < 0.12f) {
            return Math.max(f2, Math.min(f3, f));
        }
        float f4 = f3 - 0.06f;
        if (f > f4) {
            return (((float) Math.tanh((f - f4) / 0.06f)) * 0.06f) + f4;
        }
        float f5 = f2 + 0.06f;
        return f < f5 ? f5 - (((float) Math.tanh((f5 - f) / 0.06f)) * 0.06f) : f;
    }

    public static void e(float f, float f2, float f3, float f4, float[] fArr, float[] fArr2) {
        float f5 = f2 - 0.5f;
        float f6 = f3 - 0.5f;
        float hypot = (float) Math.hypot(f5, f6);
        float f7 = hypot > 1.0E-4f ? f5 / hypot : 0.70710677f;
        float f8 = -(hypot > 1.0E-4f ? f6 / hypot : -0.70710677f);
        float f9 = (((f3 > 0.5f ? 1 : (f3 == 0.5f ? 0 : -1)) < 0 ? 1.0f : -1.0f) * f7) + (((f2 > 0.5f ? 1 : (f2 == 0.5f ? 0 : -1)) >= 0 ? 1.0f : -1.0f) * f8) >= 0.0f ? 1.0f : -1.0f;
        float f10 = f8 * f9;
        float f11 = f7 * f9;
        float f12 = f4 / 0.5f;
        float max = Math.max(0.04f, Math.min(0.18f, hypot * 0.42f));
        double d = f;
        float pow = (float) Math.pow(d, 2.5d);
        float pow2 = (float) Math.pow(1.0f - f, 2.5d);
        float pow3 = (float) Math.pow(Math.sin(d * 3.141592653589793d), 2.0d);
        float f13 = max * ((f6 * f10) - (f5 * f11) >= 0.0f ? 1.0f : -1.0f);
        float f14 = 1.0f - f12;
        a(f2, f3, 0.5f, 0.5f, f13, f, y40.A(f14, pow, f12, 2.0f), pow3, fArr);
        a(0.5f, 0.5f, f2, f3, f13, f, (1.0f - ((1.0f - pow2) * f14)) / 2.0f, pow3, fArr2);
    }

    public static float f(float f) {
        float j = xv2.j(f, 0.36f, 0.27999997f, 1.0f, 0.0f);
        return cyb.B(j, 2.0f, 3.0f, j * j);
    }
}
