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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lm1 {
    public final wf2 a;
    public final je0[] b;
    public final ImageReceiver[] c;
    public final TextPaint d;
    public final CharSequence e;
    public StaticLayout f;
    public final boolean g;
    public final Drawable h;
    public final Paint i;
    public final Paint j;
    public final eod k;
    public boolean l;
    public boolean m;
    public final p71 n;
    public final TLObject o;
    private Path p;

    public lm1(wf2 wf2Var, TLObject[] tLObjectArr, int i) {
        TLObject tLObject;
        this.d = new TextPaint(1);
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = wf2Var;
        this.o = tLObjectArr[0];
        this.n = new km1(wf2Var, wf2Var, (byte) 0);
        this.c = new ImageReceiver[3];
        this.b = new je0[3];
        for (int i2 = 0; i2 < 3; i2++) {
            this.c[i2] = new ImageReceiver(wf2Var);
            this.c[i2].o0(wf2Var);
            this.c[i2].p0(an.M(54.0f));
            this.b[i2] = new je0((krd) null);
            if (i2 >= tLObjectArr.length || (tLObject = tLObjectArr[i2]) == null) {
                Paint paint = new Paint(1);
                int[] iArr = {ord.s(ord.u0(ord.la, wf2Var.pc), ord.q1(0.5f, ord.u0(ord.s6, wf2Var.pc)))};
                paint.setColor(iArr[0]);
                this.c[i2].f0(new ud(wf2Var, iArr, paint));
            } else {
                this.b[i2].o(tLObject);
                this.c[i2].T(tLObjectArr[i2], this.b[i2], null);
            }
        }
        if (wf2Var.R0) {
            a();
        }
        this.d.setTextSize(an.M(11.0f));
        boolean p = mfe.h(wf2Var.g6).p();
        this.e = qo6.M0(p ? 2131747964 : 2131743303, null);
        this.i.setStyle(Paint.Style.STROKE);
        this.g = true;
        this.h = p ? null : wf2Var.getContext().getResources().getDrawable(R.drawable.mini_switch_lock).mutate();
        if (b(this.o) == null) {
            this.k = null;
        } else {
            this.k = new eod(ayb.i(i, "+"), 9.33f, an.o());
        }
    }

    public static String b(TLObject tLObject) {
        int i;
        if (tLObject instanceof TLRPC.Chat) {
            int i2 = ((TLRPC.Chat) tLObject).participants_count;
            if (i2 > 1) {
                return qo6.S(null, i2);
            }
        } else if ((tLObject instanceof TLRPC.User) && (i = ((TLRPC.User) tLObject).bot_active_users) > 1) {
            return qo6.S(null, i);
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

    public lm1(wf2 wf2Var, TLObject tLObject) {
        CharSequence charSequence;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = wf2Var;
        this.o = tLObject;
        this.n = new km1(wf2Var, wf2Var, (byte) 1);
        ImageReceiver[] imageReceiverArr = {r3};
        this.c = imageReceiverArr;
        ImageReceiver imageReceiver = new ImageReceiver(wf2Var);
        imageReceiver.o0(wf2Var);
        imageReceiverArr[0].p0(an.M(54.0f));
        if (wf2Var.R0) {
            a();
        }
        je0[] je0VarArr = {r3};
        this.b = je0VarArr;
        je0 je0Var = new je0((krd) null);
        je0Var.o(tLObject);
        imageReceiverArr[0].T(tLObject, je0VarArr[0], null);
        textPaint.setTextSize(an.M(11.0f));
        if (tLObject instanceof TLRPC.Chat) {
            charSequence = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.User) {
            charSequence = zfe.r((TLRPC.User) tLObject);
        } else {
            charSequence = "";
        }
        try {
            charSequence = p24.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        this.e = charSequence;
        this.i.setStyle(Paint.Style.STROKE);
        this.g = false;
        this.h = wf2Var.getContext().getResources().getDrawable(R.drawable.mini_reply_user).mutate();
        if (b(tLObject) == null) {
            this.k = null;
        } else {
            this.k = new eod(b(tLObject), 9.33f, an.o());
        }
    }
}
