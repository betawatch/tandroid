// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cpe extends ita {
    public Paint[] r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public cpe(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // ita
    public final void a() {
        hta htaVar = new hta(this.s);
        this.a = htaVar;
        htaVar.N = jq7.q1;
        int i = 0;
        htaVar.L = false;
        htaVar.G = false;
        htaVar.J = true;
        htaVar.H = true;
        htaVar.I = false;
        htaVar.m = true;
        htaVar.h = true;
        if (this.w) {
            htaVar.k = pm.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i >= paintArr.length) {
                hta htaVar2 = this.a;
                htaVar2.l = new h12(this, (byte) 11);
                htaVar2.r = (byte) 17;
                htaVar2.s = (byte) 18;
                htaVar2.t = (byte) 19;
                htaVar2.P = eve.A6;
                htaVar2.c();
                return;
            }
            paintArr[i] = new Paint(1);
            this.r[i].setColorFilter(new PorterDuffColorFilter(im2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
            i++;
        }
    }

    @Override // ita
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
