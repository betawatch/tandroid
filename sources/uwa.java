// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class uwa extends ita {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public uwa(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // ita
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        hta htaVar = new hta(this.s);
        this.a = htaVar;
        htaVar.N = jq7.p1;
        int i3 = 0;
        htaVar.L = false;
        htaVar.G = false;
        htaVar.J = true;
        htaVar.H = true;
        htaVar.I = false;
        htaVar.m = true;
        htaVar.h = true;
        byte b = this.w;
        if (b == 1) {
            htaVar.k = pm.M(24.0f);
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
                f = im2.f(f2, i, i2);
            } else {
                f = im2.f(i3 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i3].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i3++;
        }
        hta htaVar2 = this.a;
        htaVar2.l = new h12(this, (byte) 10);
        htaVar2.r = (byte) 17;
        htaVar2.s = (byte) 18;
        htaVar2.t = (byte) 19;
        if (b == 2) {
            htaVar2.M = true;
            htaVar2.r = (byte) 9;
            htaVar2.s = (byte) 11;
            htaVar2.t = (byte) 13;
            htaVar2.o = 1.6f;
            htaVar2.x = (short) 1400;
            htaVar2.y = (short) 1600;
            htaVar2.K = true;
        }
        htaVar2.P = eve.A6;
        htaVar2.c();
    }

    @Override // ita
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
