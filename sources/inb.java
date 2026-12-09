// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class inb {
    public final int a;
    public final pm1 b;
    public final iwb c;
    public final ia9 d;
    public TL_account.TL_birthday e;
    public dtb f;
    public dtb[] g;
    public dtb[] h;
    public boolean i;
    public dtb j;
    public final RectF k = new RectF();
    public final Paint l = new Paint(1);
    public final e61 m;

    public inb(int i, pm1 pm1Var, iwb iwbVar) {
        this.a = i;
        this.b = pm1Var;
        this.c = iwbVar;
        ia9 ia9Var = new ia9(R.raw.cake, bm.M(66.0f), bm.M(66.0f), true, null);
        this.d = ia9Var;
        ia9Var.D(false);
        this.m = new e61(pm1Var);
    }

    public final void a(Canvas canvas) {
        int M = bm.M(66.0f);
        pm1 pm1Var = this.b;
        int width = (pm1Var.getWidth() - M) / 2;
        int M2 = bm.M(13.0f) + M;
        ia9 ia9Var = this.d;
        ia9Var.setBounds(width, bm.M(13.0f), width + M, M2);
        ia9Var.draw(canvas);
        this.f.c((pm1Var.getWidth() - this.f.j()) / 2.0f, bm.M(19.0f) + M, 1.0f, -1, canvas);
        int h = (int) (this.f.h() + bm.M(19.0f) + M + bm.M(17.0f));
        int i = 0;
        for (int i2 = 0; i2 < this.g.length; i2++) {
            i = (int) (Math.max(this.g[i2].j(), this.h[i2].j()) + bm.M(9.0f) + bm.M(9.0f) + i);
        }
        int width2 = (pm1Var.getWidth() - i) / 2;
        int i3 = 0;
        while (i3 < this.g.length) {
            float max = Math.max(this.g[i3].j(), this.h[i3].j()) + bm.M(9.0f) + bm.M(9.0f);
            float f = width2;
            float f2 = (max / 2.0f) + f;
            int i4 = (int) (f + max);
            dtb dtbVar = this.g[i3];
            dtbVar.c(f2 - (dtbVar.j() / 2.0f), h, 0.75f, -1, canvas);
            dtb dtbVar2 = this.h[i3];
            dtbVar2.c(f2 - (dtbVar2.j() / 2.0f), bm.M(16.0f) + h, 1.0f, -1, canvas);
            i3++;
            width2 = i4;
        }
        if (this.i) {
            int M3 = bm.M(38.0f) + h;
            canvas.save();
            float j = this.j.j() + bm.M(26.0f);
            float M4 = bm.M(30.0f);
            float f3 = M3;
            RectF rectF = this.k;
            rectF.set((pm1Var.getWidth() - j) / 2.0f, f3, (pm1Var.getWidth() + j) / 2.0f, f3 + M4);
            float a = this.m.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f4 = M4 / 2.0f;
            canvas.drawRoundRect(rectF, f4, f4, this.l);
            this.j.c(bm.M(13.0f) + rectF.left, rectF.centerY(), 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final void b() {
        dk.l(this.b.getContext(), kh6.M0(2131751630, null), kh6.M0(2131751629, null), this.e, new xx9(this, (byte) 19), null, true, false, this.c).P0();
    }

    public final void c(pa7 pa7Var) {
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) pa7Var.k.action;
        this.e = tL_messageActionSuggestBirthday.birthday;
        dtb dtbVar = new dtb(TextUtils.concat(pa7Var.v, ":"), 13.0f, null);
        dtbVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        dtbVar.a();
        dtbVar.o(bm.M(174.0f) - bm.M(32.0f));
        this.f = dtbVar;
        int i = (tL_messageActionSuggestBirthday.birthday.flags & 1) != 0 ? 3 : 2;
        dtb[] dtbVarArr = new dtb[i];
        this.g = dtbVarArr;
        this.h = new dtb[i];
        dtbVarArr[0] = new dtb(kh6.M0(2131751632, null), 11.0f, null);
        this.h[0] = new dtb(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, bm.o());
        this.g[1] = new dtb(kh6.M0(2131751631, null), 11.0f, null);
        dtb[] dtbVarArr2 = this.h;
        int i2 = tL_messageActionSuggestBirthday.birthday.month - 1;
        dtbVarArr2[1] = new dtb((i2 < 0 || i2 >= 12) ? String.valueOf(i2) : kh6.M0(new int[]{2131748824, 2131750787, 2131748418, 2131754158, 2131748397, 2131748802, 2131748804, 2131753880, 2131745229, 2131747496, 2131747501, 2131751563}[i2], null), 11.0f, bm.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            this.g[2] = new dtb(kh6.M0(2131751627, null), 11.0f, null);
            this.h[2] = new dtb(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, bm.o());
        }
        this.i = !pa7Var.P3();
        iwb iwbVar = this.c;
        this.l.setColor(nwb.r1(0.12f, iwbVar != null ? iwbVar.b() : nwb.I.o() ? -1 : -16777216));
        this.j = new dtb(kh6.M0(2131743981, null), 14.0f, bm.o());
    }
}
