// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class o8b extends z4b {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public o8b(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // z4b
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        y4b y4bVar = new y4b(this.s);
        this.a = y4bVar;
        y4bVar.N = rv7.p1;
        int i3 = 0;
        y4bVar.L = false;
        y4bVar.G = false;
        y4bVar.J = true;
        y4bVar.H = true;
        y4bVar.I = false;
        y4bVar.m = true;
        y4bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            y4bVar.k = bm.M(24.0f);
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
        y4b y4bVar2 = this.a;
        y4bVar2.l = new d32(this, (byte) 10);
        y4bVar2.r = (byte) 17;
        y4bVar2.s = (byte) 18;
        y4bVar2.t = (byte) 19;
        if (b == 2) {
            y4bVar2.M = true;
            y4bVar2.r = (byte) 9;
            y4bVar2.s = (byte) 11;
            y4bVar2.t = (byte) 13;
            y4bVar2.o = 1.6f;
            y4bVar2.x = (short) 1400;
            y4bVar2.y = (short) 1600;
            y4bVar2.K = true;
        }
        y4bVar2.P = cyb.A6;
        y4bVar2.c();
    }

    @Override // z4b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
