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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pm1 {
    public final dg2 a;
    public final le0[] b;
    public final ImageReceiver[] c;
    public final TextPaint d;
    public final CharSequence e;
    public StaticLayout f;
    public final boolean g;
    public final Drawable h;
    public final Paint i;
    public final Paint j;
    public final t3c k;
    public boolean l;
    public boolean m;
    public final t71 n;
    public final TLObject o;
    private Path p;

    public pm1(dg2 dg2Var, TLObject[] tLObjectArr, int i) {
        TLObject tLObject;
        this.d = new TextPaint(1);
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = dg2Var;
        this.o = tLObjectArr[0];
        this.n = new om1(dg2Var, dg2Var, (byte) 0);
        this.c = new ImageReceiver[3];
        this.b = new le0[3];
        for (int i2 = 0; i2 < 3; i2++) {
            this.c[i2] = new ImageReceiver(dg2Var);
            this.c[i2].o0(dg2Var);
            this.c[i2].p0(cn.M(54.0f));
            this.b[i2] = new le0((z6c) null);
            if (i2 >= tLObjectArr.length || (tLObject = tLObjectArr[i2]) == null) {
                Paint paint = new Paint(1);
                int[] iArr = {d7c.s(d7c.u0(d7c.la, dg2Var.pc), d7c.q1(0.5f, d7c.u0(d7c.s6, dg2Var.pc)))};
                paint.setColor(iArr[0]);
                this.c[i2].f0(new ud(dg2Var, iArr, paint));
            } else {
                this.b[i2].o(tLObject);
                this.c[i2].T(tLObjectArr[i2], this.b[i2], null);
            }
        }
        if (dg2Var.R0) {
            a();
        }
        this.d.setTextSize(cn.M(11.0f));
        boolean p = yuc.h(dg2Var.g6).p();
        this.e = uo6.M0(p ? 2131747964 : 2131743303, null);
        this.i.setStyle(Paint.Style.STROKE);
        this.g = true;
        this.h = p ? null : dg2Var.getContext().getResources().getDrawable(R.drawable.mini_switch_lock).mutate();
        if (b(this.o) == null) {
            this.k = null;
        } else {
            this.k = new t3c(bxb.i(i, "+"), 9.33f, cn.o());
        }
    }

    public static String b(TLObject tLObject) {
        int i;
        if (tLObject instanceof TLRPC.Chat) {
            int i2 = ((TLRPC.Chat) tLObject).participants_count;
            if (i2 > 1) {
                return uo6.S(null, i2);
            }
        } else if ((tLObject instanceof TLRPC.User) && (i = ((TLRPC.User) tLObject).bot_active_users) > 1) {
            return uo6.S(null, i);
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
            imageReceiverArr[i].H();
            i++;
        }
    }

    public pm1(dg2 dg2Var, TLObject tLObject) {
        CharSequence charSequence;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = dg2Var;
        this.o = tLObject;
        this.n = new om1(dg2Var, dg2Var, (byte) 1);
        ImageReceiver[] imageReceiverArr = {r3};
        this.c = imageReceiverArr;
        ImageReceiver imageReceiver = new ImageReceiver(dg2Var);
        imageReceiver.o0(dg2Var);
        imageReceiverArr[0].p0(cn.M(54.0f));
        if (dg2Var.R0) {
            a();
        }
        le0[] le0VarArr = {r3};
        this.b = le0VarArr;
        le0 le0Var = new le0((z6c) null);
        le0Var.o(tLObject);
        imageReceiverArr[0].T(tLObject, le0VarArr[0], null);
        textPaint.setTextSize(cn.M(11.0f));
        if (tLObject instanceof TLRPC.Chat) {
            charSequence = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.User) {
            charSequence = lvc.r((TLRPC.User) tLObject);
        } else {
            charSequence = "";
        }
        try {
            charSequence = s24.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        this.e = charSequence;
        this.i.setStyle(Paint.Style.STROKE);
        this.g = false;
        this.h = dg2Var.getContext().getResources().getDrawable(R.drawable.mini_reply_user).mutate();
        if (b(tLObject) == null) {
            this.k = null;
        } else {
            this.k = new t3c(b(tLObject), 9.33f, cn.o());
        }
    }
}
