// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class emb {
    public final int a;
    public final em1 b;
    public final hvb c;
    public final u89 d;
    public TL_account.TL_birthday e;
    public asb f;
    public asb[] g;
    public asb[] h;
    public boolean i;
    public asb j;
    public final RectF k = new RectF();
    public final Paint l = new Paint(1);
    public final u51 m;

    public emb(int i, em1 em1Var, hvb hvbVar) {
        this.a = i;
        this.b = em1Var;
        this.c = hvbVar;
        u89 u89Var = new u89(R.raw.cake, pl.M(66.0f), pl.M(66.0f), true, null);
        this.d = u89Var;
        u89Var.D(false);
        this.m = new u51(em1Var);
    }

    public final void a(Canvas canvas) {
        int M = pl.M(66.0f);
        em1 em1Var = this.b;
        int width = (em1Var.getWidth() - M) / 2;
        int M2 = pl.M(13.0f) + M;
        u89 u89Var = this.d;
        u89Var.setBounds(width, pl.M(13.0f), width + M, M2);
        u89Var.draw(canvas);
        this.f.c((em1Var.getWidth() - this.f.j()) / 2.0f, pl.M(19.0f) + M, 1.0f, -1, canvas);
        int h = (int) (this.f.h() + pl.M(19.0f) + M + pl.M(17.0f));
        int i = 0;
        for (int i2 = 0; i2 < this.g.length; i2++) {
            i = (int) (Math.max(this.g[i2].j(), this.h[i2].j()) + pl.M(9.0f) + pl.M(9.0f) + i);
        }
        int width2 = (em1Var.getWidth() - i) / 2;
        int i3 = 0;
        while (i3 < this.g.length) {
            float max = Math.max(this.g[i3].j(), this.h[i3].j()) + pl.M(9.0f) + pl.M(9.0f);
            float f = width2;
            float f2 = (max / 2.0f) + f;
            int i4 = (int) (f + max);
            asb asbVar = this.g[i3];
            asbVar.c(f2 - (asbVar.j() / 2.0f), h, 0.75f, -1, canvas);
            asb asbVar2 = this.h[i3];
            asbVar2.c(f2 - (asbVar2.j() / 2.0f), pl.M(16.0f) + h, 1.0f, -1, canvas);
            i3++;
            width2 = i4;
        }
        if (this.i) {
            int M3 = pl.M(38.0f) + h;
            canvas.save();
            float j = this.j.j() + pl.M(26.0f);
            float M4 = pl.M(30.0f);
            float f3 = M3;
            RectF rectF = this.k;
            rectF.set((em1Var.getWidth() - j) / 2.0f, f3, (em1Var.getWidth() + j) / 2.0f, f3 + M4);
            float a = this.m.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f4 = M4 / 2.0f;
            canvas.drawRoundRect(rectF, f4, f4, this.l);
            this.j.c(pl.M(13.0f) + rectF.left, rectF.centerY(), 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final void b() {
        rj.l(this.b.getContext(), ag6.M0(2131751629, null), ag6.M0(2131751628, null), this.e, new pw9(this, (byte) 18), null, true, false, this.c).W0();
    }

    public final void c(e97 e97Var) {
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) e97Var.k.action;
        this.e = tL_messageActionSuggestBirthday.birthday;
        asb asbVar = new asb(TextUtils.concat(e97Var.v, ":"), 13.0f, null);
        asbVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        asbVar.a();
        asbVar.o(pl.M(174.0f) - pl.M(32.0f));
        this.f = asbVar;
        int i = (tL_messageActionSuggestBirthday.birthday.flags & 1) != 0 ? 3 : 2;
        asb[] asbVarArr = new asb[i];
        this.g = asbVarArr;
        this.h = new asb[i];
        asbVarArr[0] = new asb(ag6.M0(2131751631, null), 11.0f, null);
        this.h[0] = new asb(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, pl.o());
        this.g[1] = new asb(ag6.M0(2131751630, null), 11.0f, null);
        asb[] asbVarArr2 = this.h;
        int i2 = tL_messageActionSuggestBirthday.birthday.month - 1;
        asbVarArr2[1] = new asb((i2 < 0 || i2 >= 12) ? String.valueOf(i2) : ag6.M0(new int[]{2131748832, 2131750786, 2131748426, 2131754158, 2131748405, 2131748810, 2131748812, 2131753880, 2131745237, 2131747504, 2131747509, 2131751562}[i2], null), 11.0f, pl.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            this.g[2] = new asb(ag6.M0(2131751626, null), 11.0f, null);
            this.h[2] = new asb(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, pl.o());
        }
        this.i = !e97Var.P3();
        hvb hvbVar = this.c;
        this.l.setColor(lvb.p1(0.12f, hvbVar != null ? hvbVar.b() : lvb.I.o() ? -1 : -16777216));
        this.j = new asb(ag6.M0(2131743989, null), 14.0f, pl.o());
    }
}
