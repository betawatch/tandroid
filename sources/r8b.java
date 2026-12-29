// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class r8b extends c5b {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public r8b(Context context, int i, int i2) {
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
        b5bVar.N = ex7.p1;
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
            b5bVar.k = nm.M(24.0f);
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
                f = so2.f(f2, i, i2);
            } else {
                f = so2.f(i3 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i3].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i3++;
        }
        b5b b5bVar2 = this.a;
        b5bVar2.l = new y22(this, (byte) 10);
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
        b5bVar2.P = yle.A6;
        b5bVar2.c();
    }

    @Override // c5b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
