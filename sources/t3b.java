// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class t3b extends e0b {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public t3b(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // e0b
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        d0b d0bVar = new d0b(this.s);
        this.a = d0bVar;
        d0bVar.N = or7.p1;
        int i3 = 0;
        d0bVar.L = false;
        d0bVar.G = false;
        d0bVar.J = true;
        d0bVar.H = true;
        d0bVar.I = false;
        d0bVar.m = true;
        d0bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            d0bVar.k = gl.M(24.0f);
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
        d0b d0bVar2 = this.a;
        d0bVar2.l = new l22(this, (byte) 9);
        d0bVar2.r = (byte) 17;
        d0bVar2.s = (byte) 18;
        d0bVar2.t = (byte) 19;
        if (b == 2) {
            d0bVar2.M = true;
            d0bVar2.r = (byte) 9;
            d0bVar2.s = (byte) 11;
            d0bVar2.t = (byte) 13;
            d0bVar2.o = 1.6f;
            d0bVar2.x = (short) 1400;
            d0bVar2.y = (short) 1600;
            d0bVar2.K = true;
        }
        d0bVar2.P = etb.G6;
        d0bVar2.c();
    }

    @Override // e0b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
