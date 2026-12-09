// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class d7b extends o3b {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public d7b(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // o3b
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        n3b n3bVar = new n3b(this.s);
        this.a = n3bVar;
        n3bVar.N = dv7.p1;
        int i3 = 0;
        n3bVar.L = false;
        n3bVar.G = false;
        n3bVar.J = true;
        n3bVar.H = true;
        n3bVar.I = false;
        n3bVar.m = true;
        n3bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            n3bVar.k = bm.M(24.0f);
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
                f = vo2.f(f2, i, i2);
            } else {
                f = vo2.f(i3 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i3].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i3++;
        }
        n3b n3bVar2 = this.a;
        n3bVar2.l = new h32(this, (byte) 9);
        n3bVar2.r = (byte) 17;
        n3bVar2.s = (byte) 18;
        n3bVar2.t = (byte) 19;
        if (b == 2) {
            n3bVar2.M = true;
            n3bVar2.r = (byte) 9;
            n3bVar2.s = (byte) 11;
            n3bVar2.t = (byte) 13;
            n3bVar2.o = 1.6f;
            n3bVar2.x = (short) 1400;
            n3bVar2.y = (short) 1600;
            n3bVar2.K = true;
        }
        n3bVar2.P = nwb.G6;
        n3bVar2.c();
    }

    @Override // o3b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
