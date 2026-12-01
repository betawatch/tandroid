// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class s3b extends d0b {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public s3b(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // d0b
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        c0b c0bVar = new c0b(this.s);
        this.a = c0bVar;
        c0bVar.N = nr7.p1;
        int i3 = 0;
        c0bVar.L = false;
        c0bVar.G = false;
        c0bVar.J = true;
        c0bVar.H = true;
        c0bVar.I = false;
        c0bVar.m = true;
        c0bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            c0bVar.k = gl.M(24.0f);
        }
        this.r = new Paint[b == 2 ? 40 : 20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i3 >= paintArr.length) {
                break;
            }
            paintArr[i3] = new Paint(1);
            if (b == 2) {
                if (i3 >= 20) {
                    f2 = (i3 - 20) / 19.0f;
                    i = -1005568;
                    i2 = -2062336;
                } else if (i3 % 5 == 0) {
                    f = -2340;
                } else {
                    f2 = i3 / 19.0f;
                    i = -10645;
                    i2 = -20165;
                }
                f = yn2.f(f2, i, i2);
            } else {
                f = yn2.f(i3 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i3].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i3++;
        }
        c0b c0bVar2 = this.a;
        c0bVar2.l = new l22(this, (byte) 9);
        c0bVar2.r = (byte) 17;
        c0bVar2.s = (byte) 18;
        c0bVar2.t = (byte) 19;
        if (b == 2) {
            c0bVar2.M = true;
            c0bVar2.r = (byte) 9;
            c0bVar2.s = (byte) 11;
            c0bVar2.t = (byte) 13;
            c0bVar2.o = 1.6f;
            c0bVar2.x = (short) 1400;
            c0bVar2.y = (short) 1600;
            c0bVar2.K = true;
        }
        c0bVar2.P = ctb.G6;
        c0bVar2.c();
    }

    @Override // d0b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
