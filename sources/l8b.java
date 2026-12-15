// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class l8b extends w4b {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public l8b(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // w4b
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        v4b v4bVar = new v4b(this.s);
        this.a = v4bVar;
        v4bVar.N = ov7.p1;
        int i3 = 0;
        v4bVar.L = false;
        v4bVar.G = false;
        v4bVar.J = true;
        v4bVar.H = true;
        v4bVar.I = false;
        v4bVar.m = true;
        v4bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            v4bVar.k = bm.M(24.0f);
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
        v4b v4bVar2 = this.a;
        v4bVar2.l = new d32(this, (byte) 10);
        v4bVar2.r = (byte) 17;
        v4bVar2.s = (byte) 18;
        v4bVar2.t = (byte) 19;
        if (b == 2) {
            v4bVar2.M = true;
            v4bVar2.r = (byte) 9;
            v4bVar2.s = (byte) 11;
            v4bVar2.t = (byte) 13;
            v4bVar2.o = 1.6f;
            v4bVar2.x = (short) 1400;
            v4bVar2.y = (short) 1600;
            v4bVar2.K = true;
        }
        v4bVar2.P = vxb.A6;
        v4bVar2.c();
    }

    @Override // w4b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
