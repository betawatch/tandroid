// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lp5 extends View implements e8c {
    public static final TextPaint P = new TextPaint(1);
    public static final Paint Q = new Paint(1);
    public boolean H;
    public long I;
    public final int[] J;
    public final h8c K;
    public final boolean L;
    public final byte M;
    public boolean N;
    public int O;
    public final String a;
    public final long b;
    public final String c;
    public final boolean d;
    public final Drawable e;
    public final RectF f;
    public final ImageReceiver h;
    public final StaticLayout n;
    public final le0 r;
    public final g03 s;
    public final int w;
    public final float x;
    public float y;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:15:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lp5(Context context, Object obj, g03 g03Var, boolean z, h8c h8cVar) {
        super(context);
        String str;
        int i;
        le0 le0Var;
        String str2;
        xz5 xz5Var;
        TLRPC.Chat chat;
        boolean z2;
        boolean z3;
        xz5 m;
        TLRPC.Chat chat2;
        String str3;
        int E;
        StaticLayout staticLayout;
        this.f = new RectF();
        this.J = new int[8];
        this.K = h8cVar;
        this.L = z;
        this.d = false;
        this.s = g03Var;
        this.e = getResources().getDrawable(R.drawable.delete);
        float M = cn.M(z ? 13.0f : 14.0f);
        TextPaint textPaint = P;
        textPaint.setTextSize(M);
        le0 le0Var2 = new le0((h8c) null);
        this.r = le0Var2;
        le0Var2.s(cn.M(20.0f));
        boolean z4 = obj instanceof String;
        if (z4) {
            String str4 = (String) obj;
            le0Var2.p = 0.8f;
            switch (str4.hashCode()) {
                case -1716307998:
                    str4.equals("archived");
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = xo6.M0(2131750727, null);
                    break;
                case -1359418551:
                    if (str4.equals("miniapps")) {
                        this.d = true;
                        le0Var2.h(l8c.u0(l8c.N7, h8cVar), l8c.u0(l8c.U7, h8cVar));
                        this.M = (byte) 2;
                        str3 = xo6.M0(2131746369, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = xo6.M0(2131750727, null);
                    break;
                case -1237460524:
                    if (str4.equals("groups")) {
                        le0Var2.f(6);
                        this.b = -9223372036854775806L;
                        str3 = xo6.M0(2131750697, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = xo6.M0(2131750727, null);
                    break;
                case -1197490811:
                    if (str4.equals("non_contacts")) {
                        le0Var2.f(5);
                        this.b = -9223372036854775807L;
                        str3 = xo6.M0(2131750641, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = xo6.M0(2131750727, null);
                    break;
                case -567451565:
                    if (str4.equals("contacts")) {
                        le0Var2.f(4);
                        this.b = Long.MIN_VALUE;
                        str3 = xo6.M0(2131750714, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = xo6.M0(2131750727, null);
                    break;
                case -318452137:
                    if (str4.equals("premium")) {
                        this.d = true;
                        le0Var2.g(l8c.u0(l8c.zk, h8cVar));
                        this.M = (byte) 1;
                        str3 = xo6.M0(2131746343, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = xo6.M0(2131750727, null);
                    break;
                case -268161860:
                    if (str4.equals("new_chats")) {
                        le0Var2.f(24);
                        this.b = -9223372036854775799L;
                        str3 = xo6.M0(2131750650, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = xo6.M0(2131750727, null);
                    break;
                case 3029900:
                    if (str4.equals("bots")) {
                        le0Var2.f(8);
                        this.b = -9223372036854775804L;
                        str3 = xo6.M0(2131750724, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = xo6.M0(2131750727, null);
                    break;
                case 3496342:
                    if (str4.equals("read")) {
                        le0Var2.f(10);
                        this.b = -9223372036854775802L;
                        str3 = xo6.M0(2131750640, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = xo6.M0(2131750727, null);
                    break;
                case 104264043:
                    if (str4.equals("muted")) {
                        le0Var2.f(9);
                        this.b = -9223372036854775803L;
                        str3 = xo6.M0(2131750659, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = xo6.M0(2131750727, null);
                    break;
                case 151051367:
                    if (str4.equals("existing_chats")) {
                        le0Var2.f(23);
                        this.b = -9223372036854775800L;
                        str3 = xo6.M0(2131750699, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = xo6.M0(2131750727, null);
                    break;
                case 1432626128:
                    if (str4.equals("channels")) {
                        le0Var2.f(7);
                        this.b = -9223372036854775805L;
                        str3 = xo6.M0(2131750723, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = xo6.M0(2131750727, null);
                    break;
                default:
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = xo6.M0(2131750727, null);
                    break;
            }
            z3 = true;
            xz5Var = null;
            chat = null;
        } else {
            if (!(obj instanceof TLRPC.User)) {
                if (obj instanceof TLRPC.Chat) {
                    TLRPC.Chat chat3 = (TLRPC.Chat) obj;
                    le0Var2.p(chat3);
                    this.b = -chat3.id;
                    String str5 = chat3.title;
                    xz5 m2 = xz5.m(hwc.w0, 1, chat3);
                    chat = chat3;
                    z3 = true;
                    le0Var = le0Var2;
                    str = "premium";
                    xz5Var = m2;
                    str2 = str5;
                    z2 = true;
                    i = 2;
                } else {
                    if (obj instanceof TLRPC.TL_help_country) {
                        TLRPC.TL_help_country tL_help_country = (TLRPC.TL_help_country) obj;
                        String E0 = xo6.E0(tL_help_country.iso2);
                        String str6 = tL_help_country.default_name;
                        le0Var2.f(17);
                        le0Var2.s(cn.M(24.0f));
                        i = 2;
                        str = "premium";
                        le0Var2.j(0L, E0, null, null);
                        le0Var2.g(l8c.q1(0.7f, l8c.u0(l8c.j7, h8cVar)));
                        this.M = (byte) 3;
                        le0Var2.w = false;
                        this.b = tL_help_country.default_name.hashCode();
                        this.a = tL_help_country.iso2;
                        xz5Var = null;
                        chat = null;
                        le0Var = le0Var2;
                        str2 = str6;
                        z2 = false;
                    } else {
                        str = "premium";
                        i = 2;
                        le0Var2.j(g03Var.a, g03Var.i, g03Var.j, null);
                        le0Var = le0Var2;
                        this.b = g03Var.a;
                        this.c = g03Var.b;
                        str2 = !TextUtils.isEmpty(g03Var.i) ? g03Var.i : g03Var.j;
                        xz5Var = null;
                        chat = null;
                        z2 = true;
                    }
                    z3 = true;
                }
                ImageReceiver imageReceiver = new ImageReceiver(null);
                this.h = imageReceiver;
                imageReceiver.p0(cn.M(16.0f));
                imageReceiver.o0(this);
                imageReceiver.h0(!z2 ? 0.0f : cn.M(4.0f), 0.0f, cn.M(!z ? 28.0f : 32.0f), cn.M(z ? 28.0f : 32.0f));
                if (cn.S1()) {
                    Point point = cn.q;
                    E = j19.E((z ? 28 : 32) + j38.P1, Math.min(point.x, point.y), i);
                } else {
                    E = cn.M(398 - (z ? 28 : 32)) / i;
                }
                staticLayout = new StaticLayout(TextUtils.ellipsize(u24.m(str2.replace('\n', ' '), textPaint.getFontMetricsInt(), false, null, 0), textPaint, E, TextUtils.TruncateAt.END), textPaint, 1000, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.n = staticLayout;
                if (staticLayout.getLineCount() > 0) {
                    this.w = (int) Math.ceil(staticLayout.getLineWidth(0));
                    this.x = -staticLayout.getLineLeft(0);
                }
                if (z4) {
                    String str7 = (String) obj;
                    if (str.equals(str7)) {
                        imageReceiver.f0(mp5.b(getContext(), z3));
                    } else {
                        boolean z5 = z3;
                        if ("miniapps".equals(str7)) {
                            getContext();
                            imageReceiver.f0(mp5.a(z5));
                        }
                    }
                    c();
                    j38.i(this);
                }
                imageReceiver.b0(xz5Var, "50_50", le0Var, 0L, null, chat, 1);
                c();
                j38.i(this);
            }
            TLRPC.User user = (TLRPC.User) obj;
            this.b = user.id;
            if (uwc.B(user)) {
                str3 = xo6.M0(2131745825, null);
                le0Var2.p = 0.8f;
                le0Var2.f(12);
            } else if (uwc.D(user)) {
                str3 = xo6.M0(2131745460, null);
                le0Var2.p = 0.8f;
                le0Var2.f(1);
            } else {
                le0Var2.q(user);
                String k = uwc.k(user, true);
                int indexOf = k.indexOf(32);
                k = indexOf >= 0 ? k.substring(0, indexOf) : k;
                m = xz5.m(hwc.w0, 1, user);
                String str8 = k;
                chat2 = user;
                str3 = str8;
                chat = chat2;
                xz5Var = m;
                z3 = true;
            }
            chat2 = null;
            m = null;
            chat = chat2;
            xz5Var = m;
            z3 = true;
        }
        le0Var = le0Var2;
        str = "premium";
        str2 = str3;
        z2 = z3;
        i = 2;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.h = imageReceiver2;
        imageReceiver2.p0(cn.M(16.0f));
        imageReceiver2.o0(this);
        imageReceiver2.h0(!z2 ? 0.0f : cn.M(4.0f), 0.0f, cn.M(!z ? 28.0f : 32.0f), cn.M(z ? 28.0f : 32.0f));
        if (cn.S1()) {
        }
        staticLayout = new StaticLayout(TextUtils.ellipsize(u24.m(str2.replace('\n', ' '), textPaint.getFontMetricsInt(), false, null, 0), textPaint, E, TextUtils.TruncateAt.END), textPaint, 1000, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.n = staticLayout;
        if (staticLayout.getLineCount() > 0) {
        }
        if (z4) {
        }
        imageReceiver2.b0(xz5Var, "50_50", le0Var, 0L, null, chat, 1);
        c();
        j38.i(this);
    }

    public final void a() {
        if (this.H) {
            this.H = false;
            this.I = System.currentTimeMillis();
            invalidate();
        }
    }

    public final void b() {
        if (this.H) {
            return;
        }
        this.H = true;
        this.I = System.currentTimeMillis();
        invalidate();
    }

    public final void c() {
        int b = this.r.b();
        int i = l8c.A6;
        h8c h8cVar = this.K;
        int q1 = l8c.q1(0.05f, l8c.u0(i, h8cVar));
        int u0 = l8c.u0(l8c.Mi, h8cVar);
        int red = Color.red(q1);
        int[] iArr = this.J;
        iArr[0] = red;
        iArr[1] = Color.red(b);
        iArr[2] = Color.green(q1);
        iArr[3] = Color.green(b);
        iArr[4] = Color.blue(q1);
        iArr[5] = Color.blue(b);
        iArr[6] = Color.alpha(q1);
        iArr[7] = Color.alpha(b);
        if (!this.N || u0 != this.O) {
            this.N = true;
            this.O = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        }
        Q.setColor(q1);
    }

    public g03 getContact() {
        return this.s;
    }

    public String getCountryIso2() {
        return this.a;
    }

    public String getKey() {
        return this.c;
    }

    public long getUid() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z = this.H;
        float f = this.y;
        if (!z ? f != 0.0f : f != 1.0f) {
            long currentTimeMillis = System.currentTimeMillis() - this.I;
            if (currentTimeMillis < 0 || currentTimeMillis > 17) {
                currentTimeMillis = 17;
            }
            boolean z2 = this.H;
            float f2 = this.y;
            float f3 = currentTimeMillis / 120.0f;
            if (z2) {
                float f4 = f3 + f2;
                this.y = f4;
                if (f4 >= 1.0f) {
                    this.y = 1.0f;
                }
            } else {
                float f5 = f2 - f3;
                this.y = f5;
                if (f5 < 0.0f) {
                    this.y = 0.0f;
                }
            }
            invalidate();
        }
        canvas.save();
        float measuredWidth = getMeasuredWidth();
        boolean z3 = this.L;
        float M = cn.M(z3 ? 28.0f : 32.0f);
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, measuredWidth, M);
        int[] iArr = this.J;
        int i = iArr[6];
        float f6 = iArr[7] - i;
        float f7 = this.y;
        int argb = Color.argb(i + ((int) (f6 * f7)), iArr[0] + ((int) ((iArr[1] - r6) * f7)), iArr[2] + ((int) ((iArr[3] - r8) * f7)), iArr[4] + ((int) ((iArr[5] - r9) * f7)));
        Paint paint = Q;
        paint.setColor(argb);
        canvas.drawRoundRect(rectF, cn.M(z3 ? 14.0f : 16.0f), cn.M(z3 ? 14.0f : 16.0f), paint);
        if (this.y != 1.0f) {
            this.h.g(canvas);
        }
        if (this.y != 0.0f) {
            paint.setColor(this.r.b());
            paint.setAlpha((int) (this.y * 255.0f * (Color.alpha(r3) / 255.0f)));
            canvas.drawCircle(cn.M(z3 ? 14.0f : 16.0f), cn.M(z3 ? 14.0f : 16.0f), cn.M(z3 ? 14.0f : 16.0f), paint);
            canvas.save();
            canvas.rotate((1.0f - this.y) * 45.0f, cn.M(16.0f), cn.M(16.0f));
            int M2 = cn.M(z3 ? 9.0f : 11.0f);
            int M3 = cn.M(z3 ? 9.0f : 11.0f);
            int M4 = cn.M(z3 ? 19.0f : 21.0f);
            int M5 = cn.M(z3 ? 19.0f : 21.0f);
            Drawable drawable = this.e;
            drawable.setBounds(M2, M3, M4, M5);
            drawable.setAlpha((int) (this.y * 255.0f));
            drawable.draw(canvas);
            canvas.restore();
        }
        canvas.translate(this.x + cn.M((z3 ? 26 : 32) + 9), cn.M(z3 ? 6.0f : 8.0f));
        int i2 = l8c.Ki;
        h8c h8cVar = this.K;
        P.setColor(or2.f(this.y, l8c.u0(i2, h8cVar), l8c.u0(l8c.D7, h8cVar)));
        this.n.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(this.n.getText());
        if (this.H) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), xo6.M0(2131751521, null)));
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.L;
        setMeasuredDimension(cn.M((z ? 20 : 32) + 25) + this.w, cn.M(z ? 28.0f : 32.0f));
    }

    @Override // e8c
    public final void updateColors() {
        try {
            le0 le0Var = this.r;
            if (le0Var != null) {
                byte b = this.M;
                h8c h8cVar = this.K;
                if (b == 1) {
                    le0Var.g(l8c.u0(l8c.zk, h8cVar));
                } else if (b == 2) {
                    le0Var.h(l8c.u0(l8c.N7, h8cVar), l8c.u0(l8c.U7, h8cVar));
                } else if (b == 3) {
                    le0Var.g(l8c.q1(0.7f, l8c.u0(l8c.j7, h8cVar)));
                }
            }
            c();
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }

    public lp5(Context context, Object obj) {
        this(context, obj, null, false, null);
    }
}
