// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class s8b extends c5b {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public s8b(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // c5b
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        b5b b5bVar = new b5b(this.s);
        this.a = b5bVar;
        b5bVar.N = uv7.p1;
        int i3 = 0;
        b5bVar.L = false;
        b5bVar.G = false;
        b5bVar.J = true;
        b5bVar.H = true;
        b5bVar.I = false;
        b5bVar.m = true;
        b5bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            b5bVar.k = bm.M(24.0f);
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
        b5b b5bVar2 = this.a;
        b5bVar2.l = new d32(this, (byte) 10);
        b5bVar2.r = (byte) 17;
        b5bVar2.s = (byte) 18;
        b5bVar2.t = (byte) 19;
        if (b == 2) {
            b5bVar2.M = true;
            b5bVar2.r = (byte) 9;
            b5bVar2.s = (byte) 11;
            b5bVar2.t = (byte) 13;
            b5bVar2.o = 1.6f;
            b5bVar2.x = (short) 1400;
            b5bVar2.y = (short) 1600;
            b5bVar2.K = true;
        }
        b5bVar2.P = gyb.A6;
        b5bVar2.c();
    }

    @Override // c5b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
