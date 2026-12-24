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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class uk1 {
    public final yd2 a;
    public final ad0[] b;
    public final ImageReceiver[] c;
    public final TextPaint d;
    public final CharSequence e;
    public StaticLayout f;
    public final boolean g;
    public final Drawable h;
    public final Paint i;
    public final Paint j;
    public final dxb k;
    public boolean l;
    public boolean m;
    public final b61 n;
    public final TLObject o;
    private Path p;

    public uk1(yd2 yd2Var, TLObject[] tLObjectArr, int i) {
        TLObject tLObject;
        this.d = new TextPaint(1);
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = yd2Var;
        this.o = tLObjectArr[0];
        this.n = new tk1(yd2Var, yd2Var, (byte) 0);
        this.c = new ImageReceiver[3];
        this.b = new ad0[3];
        for (int i2 = 0; i2 < 3; i2++) {
            this.c[i2] = new ImageReceiver(yd2Var);
            this.c[i2].n0(yd2Var);
            this.c[i2].o0(bm.M(54.0f));
            this.b[i2] = new ad0((k0c) null);
            if (i2 >= tLObjectArr.length || (tLObject = tLObjectArr[i2]) == null) {
                Paint paint = new Paint(1);
                int[] iArr = {p0c.s(p0c.u0(p0c.la, yd2Var.ic), p0c.p1(0.5f, p0c.u0(p0c.s6, yd2Var.ic)))};
                paint.setColor(iArr[0]);
                this.c[i2].e0(new sc(yd2Var, iArr, paint));
            } else {
                this.b[i2].o(tLObject);
                this.c[i2].S(tLObjectArr[i2], this.b[i2], null);
            }
        }
        if (yd2Var.O0) {
            a();
        }
        this.d.setTextSize(bm.M(11.0f));
        boolean p = znc.h(yd2Var.d6).p();
        this.e = wi6.M0(p ? 2131747992 : 2131743331, null);
        this.i.setStyle(Paint.Style.STROKE);
        this.g = true;
        this.h = p ? null : yd2Var.getContext().getResources().getDrawable(R.drawable.mini_switch_lock).mutate();
        if (b(this.o) == null) {
            this.k = null;
        } else {
            this.k = new dxb(nu9.k(i, "+"), 9.33f, bm.o());
        }
    }

    public static String b(TLObject tLObject) {
        int i;
        if (tLObject instanceof TLRPC.Chat) {
            int i2 = ((TLRPC.Chat) tLObject).participants_count;
            if (i2 > 1) {
                return wi6.S(null, i2);
            }
        } else if ((tLObject instanceof TLRPC.User) && (i = ((TLRPC.User) tLObject).bot_active_users) > 1) {
            return wi6.S(null, i);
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

    public uk1(yd2 yd2Var, TLObject tLObject) {
        CharSequence charSequence;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = yd2Var;
        this.o = tLObject;
        this.n = new tk1(yd2Var, yd2Var, (byte) 1);
        ImageReceiver[] imageReceiverArr = {r3};
        this.c = imageReceiverArr;
        ImageReceiver imageReceiver = new ImageReceiver(yd2Var);
        imageReceiver.n0(yd2Var);
        imageReceiverArr[0].o0(bm.M(54.0f));
        if (yd2Var.O0) {
            a();
        }
        ad0[] ad0VarArr = {r3};
        this.b = ad0VarArr;
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.o(tLObject);
        imageReceiverArr[0].S(tLObject, ad0VarArr[0], null);
        textPaint.setTextSize(bm.M(11.0f));
        if (tLObject instanceof TLRPC.Chat) {
            charSequence = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.User) {
            charSequence = moc.r((TLRPC.User) tLObject);
        } else {
            charSequence = "";
        }
        try {
            charSequence = sy3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        this.e = charSequence;
        this.i.setStyle(Paint.Style.STROKE);
        this.g = false;
        this.h = yd2Var.getContext().getResources().getDrawable(R.drawable.mini_reply_user).mutate();
        if (b(tLObject) == null) {
            this.k = null;
        } else {
            this.k = new dxb(b(tLObject), 9.33f, bm.o());
        }
    }
}
