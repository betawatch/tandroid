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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class mk1 {
    public final ld2 a;
    public final oc0[] b;
    public final ImageReceiver[] c;
    public final TextPaint d;
    public final CharSequence e;
    public StaticLayout f;
    public final boolean g;
    public final Drawable h;
    public final Paint i;
    public final Paint j;
    public final nqb k;
    public boolean l;
    public boolean m;
    public final t51 n;
    public final TLObject o;
    private Path p;

    public mk1(ld2 ld2Var, TLObject[] tLObjectArr, int i) {
        TLObject tLObject;
        this.d = new TextPaint(1);
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = ld2Var;
        this.o = tLObjectArr[0];
        this.n = new lk1(ld2Var, ld2Var, (byte) 0);
        this.c = new ImageReceiver[3];
        this.b = new oc0[3];
        for (int i2 = 0; i2 < 3; i2++) {
            this.c[i2] = new ImageReceiver(ld2Var);
            this.c[i2].p0(ld2Var);
            this.c[i2].q0(ol.M(54.0f));
            this.b[i2] = new oc0((stb) null);
            if (i2 >= tLObjectArr.length || (tLObject = tLObjectArr[i2]) == null) {
                Paint paint = new Paint(1);
                int[] iArr = {xtb.v(xtb.v0(xtb.ra, ld2Var.gc), xtb.p1(0.5f, xtb.v0(xtb.y6, ld2Var.gc)))};
                paint.setColor(iArr[0]);
                this.c[i2].g0(new oc(ld2Var, iArr, paint));
            } else {
                this.b[i2].o(tLObject);
                this.c[i2].U(tLObjectArr[i2], this.b[i2], null);
            }
        }
        if (ld2Var.O0) {
            a();
        }
        this.d.setTextSize(ol.M(11.0f));
        boolean p = ygc.h(ld2Var.d6).p();
        this.e = pf6.M0(p ? 2131748073 : 2131743495, null);
        this.i.setStyle(Paint.Style.STROKE);
        this.g = true;
        this.h = p ? null : ld2Var.getContext().getResources().getDrawable(R.drawable.mini_switch_lock).mutate();
        if (b(this.o) == null) {
            this.k = null;
        } else {
            this.k = new nqb(dn9.k(i, "+"), 9.33f, ol.o());
        }
    }

    public static String b(TLObject tLObject) {
        int i;
        if (tLObject instanceof TLRPC.Chat) {
            int i2 = ((TLRPC.Chat) tLObject).participants_count;
            if (i2 > 1) {
                return pf6.S(null, i2);
            }
        } else if ((tLObject instanceof TLRPC.User) && (i = ((TLRPC.User) tLObject).bot_active_users) > 1) {
            return pf6.S(null, i);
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

    public mk1(ld2 ld2Var, TLObject tLObject) {
        CharSequence charSequence;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = ld2Var;
        this.o = tLObject;
        this.n = new lk1(ld2Var, ld2Var, (byte) 1);
        ImageReceiver[] imageReceiverArr = {r3};
        this.c = imageReceiverArr;
        ImageReceiver imageReceiver = new ImageReceiver(ld2Var);
        imageReceiver.p0(ld2Var);
        imageReceiverArr[0].q0(ol.M(54.0f));
        if (ld2Var.O0) {
            a();
        }
        oc0[] oc0VarArr = {r3};
        this.b = oc0VarArr;
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.o(tLObject);
        imageReceiverArr[0].U(tLObject, oc0VarArr[0], null);
        textPaint.setTextSize(ol.M(11.0f));
        if (tLObject instanceof TLRPC.Chat) {
            charSequence = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.User) {
            charSequence = mhc.r((TLRPC.User) tLObject);
        } else {
            charSequence = "";
        }
        try {
            charSequence = sx3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        this.e = charSequence;
        this.i.setStyle(Paint.Style.STROKE);
        this.g = false;
        this.h = ld2Var.getContext().getResources().getDrawable(R.drawable.mini_reply_user).mutate();
        if (b(tLObject) == null) {
            this.k = null;
        } else {
            this.k = new nqb(b(tLObject), 9.33f, ol.o());
        }
    }
}
