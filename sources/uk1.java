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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uk1 {
    public final td2 a;
    public final zc0[] b;
    public final ImageReceiver[] c;
    public final TextPaint d;
    public final CharSequence e;
    public StaticLayout f;
    public final boolean g;
    public final Drawable h;
    public final Paint i;
    public final Paint j;
    public final ysb k;
    public boolean l;
    public boolean m;
    public final e61 n;
    public final TLObject o;
    private Path p;

    public uk1(td2 td2Var, TLObject[] tLObjectArr, int i) {
        TLObject tLObject;
        this.d = new TextPaint(1);
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = td2Var;
        this.o = tLObjectArr[0];
        this.n = new tk1(td2Var, td2Var, (byte) 0);
        this.c = new ImageReceiver[3];
        this.b = new zc0[3];
        for (int i2 = 0; i2 < 3; i2++) {
            this.c[i2] = new ImageReceiver(td2Var);
            this.c[i2].p0(td2Var);
            this.c[i2].q0(am.M(54.0f));
            this.b[i2] = new zc0((ewb) null);
            if (i2 >= tLObjectArr.length || (tLObject = tLObjectArr[i2]) == null) {
                Paint paint = new Paint(1);
                int[] iArr = {jwb.v(jwb.w0(jwb.ra, td2Var.fc), jwb.r1(0.5f, jwb.w0(jwb.y6, td2Var.fc)))};
                paint.setColor(iArr[0]);
                this.c[i2].g0(new rc(td2Var, iArr, paint));
            } else {
                this.b[i2].o(tLObject);
                this.c[i2].U(tLObjectArr[i2], this.b[i2], null);
            }
        }
        if (td2Var.N0) {
            a();
        }
        this.d.setTextSize(am.M(11.0f));
        boolean p = djc.h(td2Var.c6).p();
        this.e = jh6.M0(p ? 2131748057 : 2131743428, null);
        this.i.setStyle(Paint.Style.STROKE);
        this.g = true;
        this.h = p ? null : td2Var.getContext().getResources().getDrawable(R.drawable.mini_switch_lock).mutate();
        if (b(this.o) == null) {
            this.k = null;
        } else {
            this.k = new ysb(gp9.k(i, "+"), 9.33f, am.o());
        }
    }

    public static String b(TLObject tLObject) {
        int i;
        if (tLObject instanceof TLRPC.Chat) {
            int i2 = ((TLRPC.Chat) tLObject).participants_count;
            if (i2 > 1) {
                return jh6.S(null, i2);
            }
        } else if ((tLObject instanceof TLRPC.User) && (i = ((TLRPC.User) tLObject).bot_active_users) > 1) {
            return jh6.S(null, i);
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

    public uk1(td2 td2Var, TLObject tLObject) {
        CharSequence charSequence;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = td2Var;
        this.o = tLObject;
        this.n = new tk1(td2Var, td2Var, (byte) 1);
        ImageReceiver[] imageReceiverArr = {r3};
        this.c = imageReceiverArr;
        ImageReceiver imageReceiver = new ImageReceiver(td2Var);
        imageReceiver.p0(td2Var);
        imageReceiverArr[0].q0(am.M(54.0f));
        if (td2Var.N0) {
            a();
        }
        zc0[] zc0VarArr = {r3};
        this.b = zc0VarArr;
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.o(tLObject);
        imageReceiverArr[0].U(tLObject, zc0VarArr[0], null);
        textPaint.setTextSize(am.M(11.0f));
        if (tLObject instanceof TLRPC.Chat) {
            charSequence = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.User) {
            charSequence = rjc.r((TLRPC.User) tLObject);
        } else {
            charSequence = "";
        }
        try {
            charSequence = ay3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        this.e = charSequence;
        this.i.setStyle(Paint.Style.STROKE);
        this.g = false;
        this.h = td2Var.getContext().getResources().getDrawable(R.drawable.mini_reply_user).mutate();
        if (b(tLObject) == null) {
            this.k = null;
        } else {
            this.k = new ysb(b(tLObject), 9.33f, am.o());
        }
    }
}
