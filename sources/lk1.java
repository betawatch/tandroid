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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lk1 {
    public final bd2 a;
    public final rc0[] b;
    public final ImageReceiver[] c;
    public final TextPaint d;
    public final CharSequence e;
    public StaticLayout f;
    public final boolean g;
    public final Drawable h;
    public final Paint i;
    public final Paint j;
    public final qnb k;
    public boolean l;
    public boolean m;
    public final v51 n;
    public final TLObject o;
    private Path p;

    public lk1(bd2 bd2Var, TLObject[] tLObjectArr, int i) {
        TLObject tLObject;
        this.d = new TextPaint(1);
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = bd2Var;
        this.o = tLObjectArr[0];
        this.n = new kk1(bd2Var, bd2Var, (byte) 0);
        this.c = new ImageReceiver[3];
        this.b = new rc0[3];
        for (int i2 = 0; i2 < 3; i2++) {
            this.c[i2] = new ImageReceiver(bd2Var);
            this.c[i2].p0(bd2Var);
            this.c[i2].q0(hm.L(54.0f));
            this.b[i2] = new rc0((wqb) null);
            if (i2 >= tLObjectArr.length || (tLObject = tLObjectArr[i2]) == null) {
                Paint paint = new Paint(1);
                int[] iArr = {brb.v(brb.v0(brb.ra, bd2Var.dc), brb.p1(0.5f, brb.v0(brb.y6, bd2Var.dc)))};
                paint.setColor(iArr[0]);
                this.c[i2].g0(new id(bd2Var, iArr, paint));
            } else {
                this.b[i2].o(tLObject);
                this.c[i2].U(tLObjectArr[i2], this.b[i2], null);
            }
        }
        if (bd2Var.O0) {
            a();
        }
        this.d.setTextSize(hm.L(11.0f));
        boolean p = aec.h(bd2Var.a6).p();
        this.e = nd6.M0(p ? 2131748052 : 2131743477, null);
        this.i.setStyle(Paint.Style.STROKE);
        this.g = true;
        this.h = p ? null : bd2Var.getContext().getResources().getDrawable(R.drawable.mini_switch_lock).mutate();
        if (b(this.o) == null) {
            this.k = null;
        } else {
            this.k = new qnb(mk9.k(i, "+"), 9.33f, hm.o());
        }
    }

    public static String b(TLObject tLObject) {
        int i;
        if (tLObject instanceof TLRPC.Chat) {
            int i2 = ((TLRPC.Chat) tLObject).participants_count;
            if (i2 > 1) {
                return nd6.S(null, i2);
            }
        } else if ((tLObject instanceof TLRPC.User) && (i = ((TLRPC.User) tLObject).bot_active_users) > 1) {
            return nd6.S(null, i);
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

    public lk1(bd2 bd2Var, TLObject tLObject) {
        CharSequence charSequence;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = bd2Var;
        this.o = tLObject;
        this.n = new kk1(bd2Var, bd2Var, (byte) 1);
        ImageReceiver[] imageReceiverArr = {r3};
        this.c = imageReceiverArr;
        ImageReceiver imageReceiver = new ImageReceiver(bd2Var);
        imageReceiver.p0(bd2Var);
        imageReceiverArr[0].q0(hm.L(54.0f));
        if (bd2Var.O0) {
            a();
        }
        rc0[] rc0VarArr = {r3};
        this.b = rc0VarArr;
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.o(tLObject);
        imageReceiverArr[0].U(tLObject, rc0VarArr[0], null);
        textPaint.setTextSize(hm.L(11.0f));
        if (tLObject instanceof TLRPC.Chat) {
            charSequence = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.User) {
            charSequence = nec.r((TLRPC.User) tLObject);
        } else {
            charSequence = "";
        }
        try {
            charSequence = uw3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        this.e = charSequence;
        this.i.setStyle(Paint.Style.STROKE);
        this.g = false;
        this.h = bd2Var.getContext().getResources().getDrawable(R.drawable.mini_reply_user).mutate();
        if (b(tLObject) == null) {
            this.k = null;
        } else {
            this.k = new qnb(b(tLObject), 9.33f, hm.o());
        }
    }
}
