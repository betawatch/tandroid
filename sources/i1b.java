// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class i1b extends sxa {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i1b(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // sxa
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        rxa rxaVar = new rxa(this.s);
        this.a = rxaVar;
        rxaVar.N = ep7.p1;
        int i3 = 0;
        rxaVar.L = false;
        rxaVar.G = false;
        rxaVar.J = true;
        rxaVar.H = true;
        rxaVar.I = false;
        rxaVar.m = true;
        rxaVar.h = true;
        byte b = this.w;
        if (b == 1) {
            rxaVar.k = gl.M(24.0f);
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
                f = en2.f(f2, i, i2);
            } else {
                f = en2.f(i3 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i3].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i3++;
        }
        rxa rxaVar2 = this.a;
        rxaVar2.l = new u12(this, (byte) 9);
        rxaVar2.r = (byte) 17;
        rxaVar2.s = (byte) 18;
        rxaVar2.t = (byte) 19;
        if (b == 2) {
            rxaVar2.M = true;
            rxaVar2.r = (byte) 9;
            rxaVar2.s = (byte) 11;
            rxaVar2.t = (byte) 13;
            rxaVar2.o = 1.6f;
            rxaVar2.x = (short) 1400;
            rxaVar2.y = (short) 1600;
            rxaVar2.K = true;
        }
        rxaVar2.P = pqb.G6;
        rxaVar2.c();
    }

    @Override // sxa
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
