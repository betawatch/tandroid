// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dhb extends odb {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public dhb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // odb
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        ndb ndbVar = new ndb(this.s);
        this.a = ndbVar;
        ndbVar.N = q28.p1;
        int i3 = 0;
        ndbVar.L = false;
        ndbVar.G = false;
        ndbVar.J = true;
        ndbVar.H = true;
        ndbVar.I = false;
        ndbVar.m = true;
        ndbVar.h = true;
        byte b = this.w;
        if (b == 1) {
            ndbVar.k = an.M(24.0f);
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
                f = fr2.f(f2, i, i2);
            } else {
                f = fr2.f(i3 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i3].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i3++;
        }
        ndb ndbVar2 = this.a;
        ndbVar2.l = new u42(this, (byte) 10);
        ndbVar2.r = (byte) 17;
        ndbVar2.s = (byte) 18;
        ndbVar2.t = (byte) 19;
        if (b == 2) {
            ndbVar2.M = true;
            ndbVar2.r = (byte) 9;
            ndbVar2.s = (byte) 11;
            ndbVar2.t = (byte) 13;
            ndbVar2.o = 1.6f;
            ndbVar2.x = (short) 1400;
            ndbVar2.y = (short) 1600;
            ndbVar2.K = true;
        }
        ndbVar2.P = fqd.A6;
        ndbVar2.c();
    }

    @Override // odb
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
