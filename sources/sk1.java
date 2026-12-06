// default package

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sk1 {
    public final qd2 a;
    public final uc0[] b;
    public final ImageReceiver[] c;
    public final TextPaint d;
    public final CharSequence e;
    public StaticLayout f;
    public final boolean g;
    public final Drawable h;
    public final Paint i;
    public final Paint j;
    public final hsb k;
    public boolean l;
    public boolean m;
    public final z51 n;
    public final TLObject o;
    private Path p;

    public sk1(qd2 qd2Var, TLObject[] tLObjectArr, int i) {
        TLObject tLObject;
        this.d = new TextPaint(1);
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = qd2Var;
        this.o = tLObjectArr[0];
        this.n = new rk1(qd2Var, qd2Var, (byte) 0);
        this.c = new ImageReceiver[3];
        this.b = new uc0[3];
        for (int i2 = 0; i2 < 3; i2++) {
            this.c[i2] = new ImageReceiver(qd2Var);
            this.c[i2].p0(qd2Var);
            this.c[i2].q0(ul.M(54.0f));
            this.b[i2] = new uc0((nvb) null);
            if (i2 >= tLObjectArr.length || (tLObject = tLObjectArr[i2]) == null) {
                Paint paint = new Paint(1);
                int[] iArr = {svb.v(svb.w0(svb.ra, qd2Var.fc), svb.r1(0.5f, svb.w0(svb.y6, qd2Var.fc)))};
                paint.setColor(iArr[0]);
                this.c[i2].g0(new rc(qd2Var, iArr, paint));
            } else {
                this.b[i2].o(tLObject);
                this.c[i2].U(tLObjectArr[i2], this.b[i2], null);
            }
        }
        if (qd2Var.N0) {
            a();
        }
        this.d.setTextSize(ul.M(11.0f));
        boolean p = uic.h(qd2Var.c6).p();
        this.e = fg6.M0(p ? 2131748074 : 2131743451, null);
        this.i.setStyle(Paint.Style.STROKE);
        this.g = true;
        this.h = p ? null : qd2Var.getContext().getResources().getDrawable(R.drawable.mini_switch_lock).mutate();
        if (b(this.o) == null) {
            this.k = null;
        } else {
            this.k = new hsb(to9.k(i, "+"), 9.33f, ul.o());
        }
    }

    public static String b(TLObject tLObject) {
        int i;
        if (tLObject instanceof TLRPC.Chat) {
            int i2 = ((TLRPC.Chat) tLObject).participants_count;
            if (i2 > 1) {
                return fg6.S(null, i2);
            }
        } else if ((tLObject instanceof TLRPC.User) && (i = ((TLRPC.User) tLObject).bot_active_users) > 1) {
            return fg6.S(null, i);
        }
        return null;
    }

    public final void a() {
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.c;
            if (i >= imageReceiverArr.length) {
                return;
            }
            imageReceiverArr[i].I();
            i++;
        }
    }

    public sk1(qd2 qd2Var, TLObject tLObject) {
        CharSequence charSequence;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = qd2Var;
        this.o = tLObject;
        this.n = new rk1(qd2Var, qd2Var, (byte) 1);
        ImageReceiver[] imageReceiverArr = {r3};
        this.c = imageReceiverArr;
        ImageReceiver imageReceiver = new ImageReceiver(qd2Var);
        imageReceiver.p0(qd2Var);
        imageReceiverArr[0].q0(ul.M(54.0f));
        if (qd2Var.N0) {
            a();
        }
        uc0[] uc0VarArr = {r3};
        this.b = uc0VarArr;
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.o(tLObject);
        imageReceiverArr[0].U(tLObject, uc0VarArr[0], null);
        textPaint.setTextSize(ul.M(11.0f));
        if (tLObject instanceof TLRPC.Chat) {
            charSequence = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.User) {
            charSequence = ijc.r((TLRPC.User) tLObject);
        } else {
            charSequence = "";
        }
        try {
            charSequence = yx3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        this.e = charSequence;
        this.i.setStyle(Paint.Style.STROKE);
        this.g = false;
        this.h = qd2Var.getContext().getResources().getDrawable(R.drawable.mini_reply_user).mutate();
        if (b(tLObject) == null) {
            this.k = null;
        } else {
            this.k = new hsb(b(tLObject), 9.33f, ul.o());
        }
    }
}
