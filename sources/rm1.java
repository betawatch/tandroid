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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rm1 {
    public final eg2 a;
    public final le0[] b;
    public final ImageReceiver[] c;
    public final TextPaint d;
    public final CharSequence e;
    public StaticLayout f;
    public final boolean g;
    public final Drawable h;
    public final Paint i;
    public final Paint j;
    public final z4c k;
    public boolean l;
    public boolean m;
    public final v71 n;
    public final TLObject o;
    private Path p;

    public rm1(eg2 eg2Var, TLObject[] tLObjectArr, int i) {
        TLObject tLObject;
        this.d = new TextPaint(1);
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = eg2Var;
        this.o = tLObjectArr[0];
        this.n = new qm1(eg2Var, eg2Var, (byte) 0);
        this.c = new ImageReceiver[3];
        this.b = new le0[3];
        for (int i2 = 0; i2 < 3; i2++) {
            this.c[i2] = new ImageReceiver(eg2Var);
            this.c[i2].o0(eg2Var);
            this.c[i2].p0(cn.M(54.0f));
            this.b[i2] = new le0((h8c) null);
            if (i2 >= tLObjectArr.length || (tLObject = tLObjectArr[i2]) == null) {
                Paint paint = new Paint(1);
                int[] iArr = {l8c.s(l8c.u0(l8c.la, eg2Var.pc), l8c.q1(0.5f, l8c.u0(l8c.s6, eg2Var.pc)))};
                paint.setColor(iArr[0]);
                this.c[i2].f0(new ud(eg2Var, iArr, paint));
            } else {
                this.b[i2].o(tLObject);
                this.c[i2].T(tLObjectArr[i2], this.b[i2], null);
            }
        }
        if (eg2Var.R0) {
            a();
        }
        this.d.setTextSize(cn.M(11.0f));
        boolean p = hwc.h(eg2Var.g6).p();
        this.e = xo6.M0(p ? 2131747961 : 2131743300, null);
        this.i.setStyle(Paint.Style.STROKE);
        this.g = true;
        this.h = p ? null : eg2Var.getContext().getResources().getDrawable(R.drawable.mini_switch_lock).mutate();
        if (b(this.o) == null) {
            this.k = null;
        } else {
            this.k = new z4c(dg9.m(i, "+"), 9.33f, cn.o());
        }
    }

    public static String b(TLObject tLObject) {
        int i;
        if (tLObject instanceof TLRPC.Chat) {
            int i2 = ((TLRPC.Chat) tLObject).participants_count;
            if (i2 > 1) {
                return xo6.S(null, i2);
            }
        } else if ((tLObject instanceof TLRPC.User) && (i = ((TLRPC.User) tLObject).bot_active_users) > 1) {
            return xo6.S(null, i);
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

    public rm1(eg2 eg2Var, TLObject tLObject) {
        CharSequence charSequence;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = eg2Var;
        this.o = tLObject;
        this.n = new qm1(eg2Var, eg2Var, (byte) 1);
        ImageReceiver[] imageReceiverArr = {r3};
        this.c = imageReceiverArr;
        ImageReceiver imageReceiver = new ImageReceiver(eg2Var);
        imageReceiver.o0(eg2Var);
        imageReceiverArr[0].p0(cn.M(54.0f));
        if (eg2Var.R0) {
            a();
        }
        le0[] le0VarArr = {r3};
        this.b = le0VarArr;
        le0 le0Var = new le0((h8c) null);
        le0Var.o(tLObject);
        imageReceiverArr[0].T(tLObject, le0VarArr[0], null);
        textPaint.setTextSize(cn.M(11.0f));
        if (tLObject instanceof TLRPC.Chat) {
            charSequence = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.User) {
            charSequence = uwc.r((TLRPC.User) tLObject);
        } else {
            charSequence = "";
        }
        try {
            charSequence = u24.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        this.e = charSequence;
        this.i.setStyle(Paint.Style.STROKE);
        this.g = false;
        this.h = eg2Var.getContext().getResources().getDrawable(R.drawable.mini_reply_user).mutate();
        if (b(tLObject) == null) {
            this.k = null;
        } else {
            this.k = new z4c(b(tLObject), 9.33f, cn.o());
        }
    }
}
