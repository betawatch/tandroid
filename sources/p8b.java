// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class p8b extends a5b {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public p8b(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // a5b
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        z4b z4bVar = new z4b(this.s);
        this.a = z4bVar;
        z4bVar.N = sv7.p1;
        int i3 = 0;
        z4bVar.L = false;
        z4bVar.G = false;
        z4bVar.J = true;
        z4bVar.H = true;
        z4bVar.I = false;
        z4bVar.m = true;
        z4bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            z4bVar.k = bm.M(24.0f);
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
                f = hp2.f(f2, i, i2);
            } else {
                f = hp2.f(i3 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i3].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i3++;
        }
        z4b z4bVar2 = this.a;
        z4bVar2.l = new d32(this, (byte) 10);
        z4bVar2.r = (byte) 17;
        z4bVar2.s = (byte) 18;
        z4bVar2.t = (byte) 19;
        if (b == 2) {
            z4bVar2.M = true;
            z4bVar2.r = (byte) 9;
            z4bVar2.s = (byte) 11;
            z4bVar2.t = (byte) 13;
            z4bVar2.o = 1.6f;
            z4bVar2.x = (short) 1400;
            z4bVar2.y = (short) 1600;
            z4bVar2.K = true;
        }
        z4bVar2.P = eyb.A6;
        z4bVar2.c();
    }

    @Override // a5b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
