// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class h6b extends t2b {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public h6b(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // t2b
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        s2b s2bVar = new s2b(this.s);
        this.a = s2bVar;
        s2bVar.N = yt7.p1;
        int i3 = 0;
        s2bVar.L = false;
        s2bVar.G = false;
        s2bVar.J = true;
        s2bVar.H = true;
        s2bVar.I = false;
        s2bVar.m = true;
        s2bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            s2bVar.k = ul.M(24.0f);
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
                f = qo2.f(f2, i, i2);
            } else {
                f = qo2.f(i3 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i3].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i3++;
        }
        s2b s2bVar2 = this.a;
        s2bVar2.l = new d32(this, (byte) 9);
        s2bVar2.r = (byte) 17;
        s2bVar2.s = (byte) 18;
        s2bVar2.t = (byte) 19;
        if (b == 2) {
            s2bVar2.M = true;
            s2bVar2.r = (byte) 9;
            s2bVar2.s = (byte) 11;
            s2bVar2.t = (byte) 13;
            s2bVar2.o = 1.6f;
            s2bVar2.x = (short) 1400;
            s2bVar2.y = (short) 1600;
            s2bVar2.K = true;
        }
        s2bVar2.P = svb.G6;
        s2bVar2.c();
    }

    @Override // t2b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
