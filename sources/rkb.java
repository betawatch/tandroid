// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class rkb {
    public final int a;
    public final em1 b;
    public final stb c;
    public final l79 d;
    public TL_account.TL_birthday e;
    public nqb f;
    public nqb[] g;
    public nqb[] h;
    public boolean i;
    public nqb j;
    public final RectF k = new RectF();
    public final Paint l = new Paint(1);
    public final t51 m;

    public rkb(int i, em1 em1Var, stb stbVar) {
        this.a = i;
        this.b = em1Var;
        this.c = stbVar;
        l79 l79Var = new l79(R.raw.cake, ol.M(66.0f), ol.M(66.0f), true, null);
        this.d = l79Var;
        l79Var.C(false);
        this.m = new t51(em1Var);
    }

    public final void a(Canvas canvas) {
        int M = ol.M(66.0f);
        em1 em1Var = this.b;
        int width = (em1Var.getWidth() - M) / 2;
        int M2 = ol.M(13.0f) + M;
        l79 l79Var = this.d;
        l79Var.setBounds(width, ol.M(13.0f), width + M, M2);
        l79Var.draw(canvas);
        this.f.c((em1Var.getWidth() - this.f.j()) / 2.0f, ol.M(19.0f) + M, 1.0f, -1, canvas);
        int h = (int) (this.f.h() + ol.M(19.0f) + M + ol.M(17.0f));
        int i = 0;
        for (int i2 = 0; i2 < this.g.length; i2++) {
            i = (int) (Math.max(this.g[i2].j(), this.h[i2].j()) + ol.M(9.0f) + ol.M(9.0f) + i);
        }
        int width2 = (em1Var.getWidth() - i) / 2;
        int i3 = 0;
        while (i3 < this.g.length) {
            float max = Math.max(this.g[i3].j(), this.h[i3].j()) + ol.M(9.0f) + ol.M(9.0f);
            float f = width2;
            float f2 = (max / 2.0f) + f;
            int i4 = (int) (f + max);
            nqb nqbVar = this.g[i3];
            nqbVar.c(f2 - (nqbVar.j() / 2.0f), h, 0.75f, -1, canvas);
            nqb nqbVar2 = this.h[i3];
            nqbVar2.c(f2 - (nqbVar2.j() / 2.0f), ol.M(16.0f) + h, 1.0f, -1, canvas);
            i3++;
            width2 = i4;
        }
        if (this.i) {
            int M3 = ol.M(38.0f) + h;
            canvas.save();
            float j = this.j.j() + ol.M(26.0f);
            float M4 = ol.M(30.0f);
            float f3 = M3;
            RectF rectF = this.k;
            rectF.set((em1Var.getWidth() - j) / 2.0f, f3, (em1Var.getWidth() + j) / 2.0f, f3 + M4);
            float a = this.m.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f4 = M4 / 2.0f;
            canvas.drawRoundRect(rectF, f4, f4, this.l);
            this.j.c(ol.M(13.0f) + rectF.left, rectF.centerY(), 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final void b() {
        qj.l(this.b.getContext(), pf6.M0(2131751629, null), pf6.M0(2131751628, null), this.e, new bn9(this, (byte) 19), null, true, false, this.c).W0();
    }

    public final void c(t87 t87Var) {
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) t87Var.k.action;
        this.e = tL_messageActionSuggestBirthday.birthday;
        nqb nqbVar = new nqb(TextUtils.concat(t87Var.v, ":"), 13.0f, null);
        nqbVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        nqbVar.a();
        nqbVar.o(ol.M(174.0f) - ol.M(32.0f));
        this.f = nqbVar;
        int i = (tL_messageActionSuggestBirthday.birthday.flags & 1) != 0 ? 3 : 2;
        nqb[] nqbVarArr = new nqb[i];
        this.g = nqbVarArr;
        this.h = new nqb[i];
        nqbVarArr[0] = new nqb(pf6.M0(2131751631, null), 11.0f, null);
        this.h[0] = new nqb(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, ol.o());
        this.g[1] = new nqb(pf6.M0(2131751630, null), 11.0f, null);
        nqb[] nqbVarArr2 = this.h;
        int i2 = tL_messageActionSuggestBirthday.birthday.month - 1;
        nqbVarArr2[1] = new nqb((i2 < 0 || i2 >= 12) ? String.valueOf(i2) : pf6.M0(new int[]{2131748832, 2131750786, 2131748426, 2131754158, 2131748405, 2131748810, 2131748812, 2131753880, 2131745280, 2131747544, 2131747549, 2131751562}[i2], null), 11.0f, ol.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            this.g[2] = new nqb(pf6.M0(2131751626, null), 11.0f, null);
            this.h[2] = new nqb(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, ol.o());
        }
        this.i = !t87Var.O3();
        stb stbVar = this.c;
        this.l.setColor(xtb.p1(0.12f, stbVar != null ? stbVar.b() : xtb.I.o() ? -1 : -16777216));
        this.j = new nqb(pf6.M0(2131744034, null), 14.0f, ol.o());
    }
}
