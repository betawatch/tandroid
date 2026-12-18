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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class eo5 extends View implements c6c {
    public static final TextPaint P = new TextPaint(1);
    public static final Paint Q = new Paint(1);
    public boolean H;
    public long I;
    public final int[] J;
    public final f6c K;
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
    public final ld0 r;
    public final dz2 s;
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
    public eo5(Context context, Object obj, dz2 dz2Var, boolean z, f6c f6cVar) {
        super(context);
        String str;
        int i;
        ld0 ld0Var;
        String str2;
        qy5 qy5Var;
        TLRPC.Chat chat;
        boolean z2;
        boolean z3;
        qy5 m;
        TLRPC.Chat chat2;
        String str3;
        int E;
        StaticLayout staticLayout;
        this.f = new RectF();
        this.J = new int[8];
        this.K = f6cVar;
        this.L = z;
        this.d = false;
        this.s = dz2Var;
        this.e = getResources().getDrawable(R.drawable.delete);
        float M = cm.M(z ? 13.0f : 14.0f);
        TextPaint textPaint = P;
        textPaint.setTextSize(M);
        ld0 ld0Var2 = new ld0((f6c) null);
        this.r = ld0Var2;
        ld0Var2.s(cm.M(20.0f));
        boolean z4 = obj instanceof String;
        if (z4) {
            String str4 = (String) obj;
            ld0Var2.p = 0.8f;
            switch (str4.hashCode()) {
                case -1716307998:
                    str4.equals("archived");
                    ld0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = on6.M0(2131750763, null);
                    break;
                case -1359418551:
                    if (str4.equals("miniapps")) {
                        this.d = true;
                        ld0Var2.h(j6c.u0(j6c.N7, f6cVar), j6c.u0(j6c.U7, f6cVar));
                        this.M = (byte) 2;
                        str3 = on6.M0(2131746414, null);
                        break;
                    }
                    ld0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = on6.M0(2131750763, null);
                    break;
                case -1237460524:
                    if (str4.equals("groups")) {
                        ld0Var2.f(6);
                        this.b = -9223372036854775806L;
                        str3 = on6.M0(2131750733, null);
                        break;
                    }
                    ld0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = on6.M0(2131750763, null);
                    break;
                case -1197490811:
                    if (str4.equals("non_contacts")) {
                        ld0Var2.f(5);
                        this.b = -9223372036854775807L;
                        str3 = on6.M0(2131750677, null);
                        break;
                    }
                    ld0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = on6.M0(2131750763, null);
                    break;
                case -567451565:
                    if (str4.equals("contacts")) {
                        ld0Var2.f(4);
                        this.b = Long.MIN_VALUE;
                        str3 = on6.M0(2131750750, null);
                        break;
                    }
                    ld0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = on6.M0(2131750763, null);
                    break;
                case -318452137:
                    if (str4.equals("premium")) {
                        this.d = true;
                        ld0Var2.g(j6c.u0(j6c.zk, f6cVar));
                        this.M = (byte) 1;
                        str3 = on6.M0(2131746388, null);
                        break;
                    }
                    ld0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = on6.M0(2131750763, null);
                    break;
                case -268161860:
                    if (str4.equals("new_chats")) {
                        ld0Var2.f(24);
                        this.b = -9223372036854775799L;
                        str3 = on6.M0(2131750686, null);
                        break;
                    }
                    ld0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = on6.M0(2131750763, null);
                    break;
                case 3029900:
                    if (str4.equals("bots")) {
                        ld0Var2.f(8);
                        this.b = -9223372036854775804L;
                        str3 = on6.M0(2131750760, null);
                        break;
                    }
                    ld0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = on6.M0(2131750763, null);
                    break;
                case 3496342:
                    if (str4.equals("read")) {
                        ld0Var2.f(10);
                        this.b = -9223372036854775802L;
                        str3 = on6.M0(2131750676, null);
                        break;
                    }
                    ld0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = on6.M0(2131750763, null);
                    break;
                case 104264043:
                    if (str4.equals("muted")) {
                        ld0Var2.f(9);
                        this.b = -9223372036854775803L;
                        str3 = on6.M0(2131750695, null);
                        break;
                    }
                    ld0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = on6.M0(2131750763, null);
                    break;
                case 151051367:
                    if (str4.equals("existing_chats")) {
                        ld0Var2.f(23);
                        this.b = -9223372036854775800L;
                        str3 = on6.M0(2131750735, null);
                        break;
                    }
                    ld0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = on6.M0(2131750763, null);
                    break;
                case 1432626128:
                    if (str4.equals("channels")) {
                        ld0Var2.f(7);
                        this.b = -9223372036854775805L;
                        str3 = on6.M0(2131750759, null);
                        break;
                    }
                    ld0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = on6.M0(2131750763, null);
                    break;
                default:
                    ld0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = on6.M0(2131750763, null);
                    break;
            }
            z3 = true;
            qy5Var = null;
            chat = null;
        } else {
            if (!(obj instanceof TLRPC.User)) {
                if (obj instanceof TLRPC.Chat) {
                    TLRPC.Chat chat3 = (TLRPC.Chat) obj;
                    ld0Var2.p(chat3);
                    this.b = -chat3.id;
                    String str5 = chat3.title;
                    qy5 m2 = qy5.m(ztc.w0, 1, chat3);
                    chat = chat3;
                    z3 = true;
                    ld0Var = ld0Var2;
                    str = "premium";
                    qy5Var = m2;
                    str2 = str5;
                    z2 = true;
                    i = 2;
                } else {
                    if (obj instanceof TLRPC.TL_help_country) {
                        TLRPC.TL_help_country tL_help_country = (TLRPC.TL_help_country) obj;
                        String E0 = on6.E0(tL_help_country.iso2);
                        String str6 = tL_help_country.default_name;
                        ld0Var2.f(17);
                        ld0Var2.s(cm.M(24.0f));
                        i = 2;
                        str = "premium";
                        ld0Var2.j(0L, E0, null, null);
                        ld0Var2.g(j6c.p1(0.7f, j6c.u0(j6c.j7, f6cVar)));
                        this.M = (byte) 3;
                        ld0Var2.w = false;
                        this.b = tL_help_country.default_name.hashCode();
                        this.a = tL_help_country.iso2;
                        qy5Var = null;
                        chat = null;
                        ld0Var = ld0Var2;
                        str2 = str6;
                        z2 = false;
                    } else {
                        str = "premium";
                        i = 2;
                        ld0Var2.j(dz2Var.a, dz2Var.i, dz2Var.j, null);
                        ld0Var = ld0Var2;
                        this.b = dz2Var.a;
                        this.c = dz2Var.b;
                        str2 = !TextUtils.isEmpty(dz2Var.i) ? dz2Var.i : dz2Var.j;
                        qy5Var = null;
                        chat = null;
                        z2 = true;
                    }
                    z3 = true;
                }
                ImageReceiver imageReceiver = new ImageReceiver(null);
                this.h = imageReceiver;
                imageReceiver.p0(cm.M(16.0f));
                imageReceiver.o0(this);
                imageReceiver.h0(!z2 ? 0.0f : cm.M(4.0f), 0.0f, cm.M(!z ? 28.0f : 32.0f), cm.M(z ? 28.0f : 32.0f));
                if (cm.R1()) {
                    Point point = cm.q;
                    E = wz8.E((z ? 28 : 32) + v18.P1, Math.min(point.x, point.y), i);
                } else {
                    E = cm.M(398 - (z ? 28 : 32)) / i;
                }
                staticLayout = new StaticLayout(TextUtils.ellipsize(m14.m(str2.replace('\n', ' '), textPaint.getFontMetricsInt(), false, null, 0), textPaint, E, TextUtils.TruncateAt.END), textPaint, 1000, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.n = staticLayout;
                if (staticLayout.getLineCount() > 0) {
                    this.w = (int) Math.ceil(staticLayout.getLineWidth(0));
                    this.x = -staticLayout.getLineLeft(0);
                }
                if (z4) {
                    String str7 = (String) obj;
                    if (str.equals(str7)) {
                        imageReceiver.f0(fo5.b(getContext(), z3));
                    } else {
                        boolean z5 = z3;
                        if ("miniapps".equals(str7)) {
                            getContext();
                            imageReceiver.f0(fo5.a(z5));
                        }
                    }
                    c();
                    v18.i(this);
                }
                imageReceiver.b0(qy5Var, "50_50", ld0Var, 0L, null, chat, 1);
                c();
                v18.i(this);
            }
            TLRPC.User user = (TLRPC.User) obj;
            this.b = user.id;
            if (muc.B(user)) {
                str3 = on6.M0(2131745870, null);
                ld0Var2.p = 0.8f;
                ld0Var2.f(12);
            } else if (muc.D(user)) {
                str3 = on6.M0(2131745505, null);
                ld0Var2.p = 0.8f;
                ld0Var2.f(1);
            } else {
                ld0Var2.q(user);
                String k = muc.k(user, true);
                int indexOf = k.indexOf(32);
                k = indexOf >= 0 ? k.substring(0, indexOf) : k;
                m = qy5.m(ztc.w0, 1, user);
                String str8 = k;
                chat2 = user;
                str3 = str8;
                chat = chat2;
                qy5Var = m;
                z3 = true;
            }
            chat2 = null;
            m = null;
            chat = chat2;
            qy5Var = m;
            z3 = true;
        }
        ld0Var = ld0Var2;
        str = "premium";
        str2 = str3;
        z2 = z3;
        i = 2;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.h = imageReceiver2;
        imageReceiver2.p0(cm.M(16.0f));
        imageReceiver2.o0(this);
        imageReceiver2.h0(!z2 ? 0.0f : cm.M(4.0f), 0.0f, cm.M(!z ? 28.0f : 32.0f), cm.M(z ? 28.0f : 32.0f));
        if (cm.R1()) {
        }
        staticLayout = new StaticLayout(TextUtils.ellipsize(m14.m(str2.replace('\n', ' '), textPaint.getFontMetricsInt(), false, null, 0), textPaint, E, TextUtils.TruncateAt.END), textPaint, 1000, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.n = staticLayout;
        if (staticLayout.getLineCount() > 0) {
        }
        if (z4) {
        }
        imageReceiver2.b0(qy5Var, "50_50", ld0Var, 0L, null, chat, 1);
        c();
        v18.i(this);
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
        int i = j6c.A6;
        f6c f6cVar = this.K;
        int p1 = j6c.p1(0.05f, j6c.u0(i, f6cVar));
        int u0 = j6c.u0(j6c.Mi, f6cVar);
        int red = Color.red(p1);
        int[] iArr = this.J;
        iArr[0] = red;
        iArr[1] = Color.red(b);
        iArr[2] = Color.green(p1);
        iArr[3] = Color.green(b);
        iArr[4] = Color.blue(p1);
        iArr[5] = Color.blue(b);
        iArr[6] = Color.alpha(p1);
        iArr[7] = Color.alpha(b);
        if (!this.N || u0 != this.O) {
            this.N = true;
            this.O = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        }
        Q.setColor(p1);
    }

    public dz2 getContact() {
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
        float M = cm.M(z3 ? 28.0f : 32.0f);
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, measuredWidth, M);
        int[] iArr = this.J;
        int i = iArr[6];
        float f6 = iArr[7] - i;
        float f7 = this.y;
        int argb = Color.argb(i + ((int) (f6 * f7)), iArr[0] + ((int) ((iArr[1] - r6) * f7)), iArr[2] + ((int) ((iArr[3] - r8) * f7)), iArr[4] + ((int) ((iArr[5] - r9) * f7)));
        Paint paint = Q;
        paint.setColor(argb);
        canvas.drawRoundRect(rectF, cm.M(z3 ? 14.0f : 16.0f), cm.M(z3 ? 14.0f : 16.0f), paint);
        if (this.y != 1.0f) {
            this.h.g(canvas);
        }
        if (this.y != 0.0f) {
            paint.setColor(this.r.b());
            paint.setAlpha((int) (this.y * 255.0f * (Color.alpha(r3) / 255.0f)));
            canvas.drawCircle(cm.M(z3 ? 14.0f : 16.0f), cm.M(z3 ? 14.0f : 16.0f), cm.M(z3 ? 14.0f : 16.0f), paint);
            canvas.save();
            canvas.rotate((1.0f - this.y) * 45.0f, cm.M(16.0f), cm.M(16.0f));
            int M2 = cm.M(z3 ? 9.0f : 11.0f);
            int M3 = cm.M(z3 ? 9.0f : 11.0f);
            int M4 = cm.M(z3 ? 19.0f : 21.0f);
            int M5 = cm.M(z3 ? 19.0f : 21.0f);
            Drawable drawable = this.e;
            drawable.setBounds(M2, M3, M4, M5);
            drawable.setAlpha((int) (this.y * 255.0f));
            drawable.draw(canvas);
            canvas.restore();
        }
        canvas.translate(this.x + cm.M((z3 ? 26 : 32) + 9), cm.M(z3 ? 6.0f : 8.0f));
        int i2 = j6c.Ki;
        f6c f6cVar = this.K;
        P.setColor(lq2.f(this.y, j6c.u0(i2, f6cVar), j6c.u0(j6c.D7, f6cVar)));
        this.n.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(this.n.getText());
        if (this.H) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), on6.M0(2131751557, null)));
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.L;
        setMeasuredDimension(cm.M((z ? 20 : 32) + 25) + this.w, cm.M(z ? 28.0f : 32.0f));
    }

    @Override // c6c
    public final void updateColors() {
        try {
            ld0 ld0Var = this.r;
            if (ld0Var != null) {
                byte b = this.M;
                f6c f6cVar = this.K;
                if (b == 1) {
                    ld0Var.g(j6c.u0(j6c.zk, f6cVar));
                } else if (b == 2) {
                    ld0Var.h(j6c.u0(j6c.N7, f6cVar), j6c.u0(j6c.U7, f6cVar));
                } else if (b == 3) {
                    ld0Var.g(j6c.p1(0.7f, j6c.u0(j6c.j7, f6cVar)));
                }
            }
            c();
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public eo5(Context context, Object obj) {
        this(context, obj, null, false, null);
    }
}
