// default package

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bk1 {
    public final nb2 a;
    public final md0[] b;
    public final ImageReceiver[] c;
    public final TextPaint d;
    public final CharSequence e;
    public StaticLayout f;
    public final boolean g;
    public final Drawable h;
    public final Paint i;
    public final Paint j;
    public final tre k;
    public boolean l;
    public boolean m;
    public final u51 n;
    public final TLObject o;
    private Path p;

    public bk1(nb2 nb2Var, TLObject[] tLObjectArr, int i) {
        TLObject tLObject;
        this.d = new TextPaint(1);
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = nb2Var;
        this.o = tLObjectArr[0];
        this.n = new ak1(nb2Var, nb2Var, (byte) 0);
        this.c = new ImageReceiver[3];
        this.b = new md0[3];
        for (int i2 = 0; i2 < 3; i2++) {
            this.c[i2] = new ImageReceiver(nb2Var);
            this.c[i2].n0(nb2Var);
            this.c[i2].o0(pm.M(54.0f));
            this.b[i2] = new md0((ave) null);
            if (i2 >= tLObjectArr.length || (tLObject = tLObjectArr[i2]) == null) {
                Paint paint = new Paint(1);
                int[] iArr = {eve.s(eve.u0(eve.la, nb2Var.Dc), eve.q1(0.5f, eve.u0(eve.s6, nb2Var.Dc)))};
                paint.setColor(iArr[0]);
                this.c[i2].e0(new sd(nb2Var, iArr, paint));
            } else {
                this.b[i2].q(tLObject);
                this.c[i2].S(tLObjectArr[i2], this.b[i2], null);
            }
        }
        if (nb2Var.R0) {
            a();
        }
        this.d.setTextSize(pm.M(11.0f));
        boolean p = yhf.h(nb2Var.g6).p();
        this.e = md6.M0(p ? 2131747931 : 2131743205, null);
        this.i.setStyle(Paint.Style.STROKE);
        this.g = true;
        this.h = p ? null : nb2Var.getContext().getResources().getDrawable(R.drawable.mini_switch_lock).mutate();
        if (b(this.o) == null) {
            this.k = null;
        } else {
            this.k = new tre(dja.j(i, "+"), 9.33f, pm.o());
        }
    }

    public static String b(TLObject tLObject) {
        int i;
        if (tLObject instanceof jlb) {
            int i2 = ((jlb) tLObject).participants_count;
            if (i2 > 1) {
                return md6.S(null, i2);
            }
        } else if ((tLObject instanceof w8d) && (i = ((w8d) tLObject).bot_active_users) > 1) {
            return md6.S(null, i);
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

    public bk1(nb2 nb2Var, TLObject tLObject) {
        CharSequence charSequence;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = nb2Var;
        this.o = tLObject;
        this.n = new ak1(nb2Var, nb2Var, (byte) 1);
        ImageReceiver[] imageReceiverArr = {r3};
        this.c = imageReceiverArr;
        ImageReceiver imageReceiver = new ImageReceiver(nb2Var);
        imageReceiver.n0(nb2Var);
        imageReceiverArr[0].o0(pm.M(54.0f));
        if (nb2Var.R0) {
            a();
        }
        md0[] md0VarArr = {r3};
        this.b = md0VarArr;
        md0 md0Var = new md0((ave) null);
        md0Var.q(tLObject);
        imageReceiverArr[0].S(tLObject, md0VarArr[0], null);
        textPaint.setTextSize(pm.M(11.0f));
        if (tLObject instanceof jlb) {
            charSequence = ((jlb) tLObject).title;
        } else if (tLObject instanceof w8d) {
            charSequence = hif.r((w8d) tLObject);
        } else {
            charSequence = "";
        }
        try {
            charSequence = lw3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        this.e = charSequence;
        this.i.setStyle(Paint.Style.STROKE);
        this.g = false;
        this.h = nb2Var.getContext().getResources().getDrawable(R.drawable.mini_reply_user).mutate();
        if (b(tLObject) == null) {
            this.k = null;
        } else {
            this.k = new tre(b(tLObject), 9.33f, pm.o());
        }
    }
}
