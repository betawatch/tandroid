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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class li5 extends View implements bwb {
    public static final TextPaint M = new TextPaint(1);
    public static final Paint N = new Paint(1);
    public boolean E;
    public long F;
    public final int[] G;
    public final ewb H;
    public final boolean I;
    public final byte J;
    public boolean K;
    public int L;
    public final String a;
    public final long b;
    public final String c;
    public final boolean d;
    public final Drawable e;
    public final RectF f;
    public final ImageReceiver h;
    public final StaticLayout n;
    public final zc0 r;
    public final mx2 s;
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
    public li5(Context context, Object obj, mx2 mx2Var, boolean z, ewb ewbVar) {
        super(context);
        String str;
        int i;
        zc0 zc0Var;
        String str2;
        vs5 vs5Var;
        TLRPC.Chat chat;
        boolean z2;
        boolean z3;
        vs5 m;
        TLRPC.Chat chat2;
        String str3;
        int E;
        StaticLayout staticLayout;
        this.f = new RectF();
        this.G = new int[8];
        this.H = ewbVar;
        this.I = z;
        this.d = false;
        this.s = mx2Var;
        this.e = getResources().getDrawable(R.drawable.delete);
        float M2 = am.M(z ? 13.0f : 14.0f);
        TextPaint textPaint = M;
        textPaint.setTextSize(M2);
        zc0 zc0Var2 = new zc0((ewb) null);
        this.r = zc0Var2;
        zc0Var2.s(am.M(20.0f));
        boolean z4 = obj instanceof String;
        if (z4) {
            String str4 = (String) obj;
            zc0Var2.p = 0.8f;
            switch (str4.hashCode()) {
                case -1716307998:
                    str4.equals("archived");
                    zc0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = jh6.M0(2131750763, null);
                    break;
                case -1359418551:
                    if (str4.equals("miniapps")) {
                        this.d = true;
                        zc0Var2.h(jwb.w0(jwb.T7, ewbVar), jwb.w0(jwb.a8, ewbVar));
                        this.J = (byte) 2;
                        str3 = jh6.M0(2131746466, null);
                        break;
                    }
                    zc0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = jh6.M0(2131750763, null);
                    break;
                case -1237460524:
                    if (str4.equals("groups")) {
                        zc0Var2.f(6);
                        this.b = -9223372036854775806L;
                        str3 = jh6.M0(2131750733, null);
                        break;
                    }
                    zc0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = jh6.M0(2131750763, null);
                    break;
                case -1197490811:
                    if (str4.equals("non_contacts")) {
                        zc0Var2.f(5);
                        this.b = -9223372036854775807L;
                        str3 = jh6.M0(2131750677, null);
                        break;
                    }
                    zc0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = jh6.M0(2131750763, null);
                    break;
                case -567451565:
                    if (str4.equals("contacts")) {
                        zc0Var2.f(4);
                        this.b = Long.MIN_VALUE;
                        str3 = jh6.M0(2131750750, null);
                        break;
                    }
                    zc0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = jh6.M0(2131750763, null);
                    break;
                case -318452137:
                    if (str4.equals("premium")) {
                        this.d = true;
                        zc0Var2.g(jwb.w0(jwb.Fk, ewbVar));
                        this.J = (byte) 1;
                        str3 = jh6.M0(2131746440, null);
                        break;
                    }
                    zc0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = jh6.M0(2131750763, null);
                    break;
                case -268161860:
                    if (str4.equals("new_chats")) {
                        zc0Var2.f(24);
                        this.b = -9223372036854775799L;
                        str3 = jh6.M0(2131750686, null);
                        break;
                    }
                    zc0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = jh6.M0(2131750763, null);
                    break;
                case 3029900:
                    if (str4.equals("bots")) {
                        zc0Var2.f(8);
                        this.b = -9223372036854775804L;
                        str3 = jh6.M0(2131750760, null);
                        break;
                    }
                    zc0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = jh6.M0(2131750763, null);
                    break;
                case 3496342:
                    if (str4.equals("read")) {
                        zc0Var2.f(10);
                        this.b = -9223372036854775802L;
                        str3 = jh6.M0(2131750676, null);
                        break;
                    }
                    zc0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = jh6.M0(2131750763, null);
                    break;
                case 104264043:
                    if (str4.equals("muted")) {
                        zc0Var2.f(9);
                        this.b = -9223372036854775803L;
                        str3 = jh6.M0(2131750695, null);
                        break;
                    }
                    zc0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = jh6.M0(2131750763, null);
                    break;
                case 151051367:
                    if (str4.equals("existing_chats")) {
                        zc0Var2.f(23);
                        this.b = -9223372036854775800L;
                        str3 = jh6.M0(2131750735, null);
                        break;
                    }
                    zc0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = jh6.M0(2131750763, null);
                    break;
                case 1432626128:
                    if (str4.equals("channels")) {
                        zc0Var2.f(7);
                        this.b = -9223372036854775805L;
                        str3 = jh6.M0(2131750759, null);
                        break;
                    }
                    zc0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = jh6.M0(2131750763, null);
                    break;
                default:
                    zc0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str3 = jh6.M0(2131750763, null);
                    break;
            }
            z3 = true;
            vs5Var = null;
            chat = null;
        } else {
            if (!(obj instanceof TLRPC.User)) {
                if (obj instanceof TLRPC.Chat) {
                    TLRPC.Chat chat3 = (TLRPC.Chat) obj;
                    zc0Var2.p(chat3);
                    this.b = -chat3.id;
                    String str5 = chat3.title;
                    vs5 m2 = vs5.m(djc.t0, 1, chat3);
                    chat = chat3;
                    z3 = true;
                    zc0Var = zc0Var2;
                    str = "premium";
                    vs5Var = m2;
                    str2 = str5;
                    z2 = true;
                    i = 2;
                } else {
                    if (obj instanceof TLRPC.TL_help_country) {
                        TLRPC.TL_help_country tL_help_country = (TLRPC.TL_help_country) obj;
                        String E0 = jh6.E0(tL_help_country.iso2);
                        String str6 = tL_help_country.default_name;
                        zc0Var2.f(17);
                        zc0Var2.s(am.M(24.0f));
                        i = 2;
                        str = "premium";
                        zc0Var2.j(0L, E0, null, null);
                        zc0Var2.g(jwb.r1(0.7f, jwb.w0(jwb.p7, ewbVar)));
                        this.J = (byte) 3;
                        zc0Var2.w = false;
                        this.b = tL_help_country.default_name.hashCode();
                        this.a = tL_help_country.iso2;
                        vs5Var = null;
                        chat = null;
                        zc0Var = zc0Var2;
                        str2 = str6;
                        z2 = false;
                    } else {
                        str = "premium";
                        i = 2;
                        zc0Var2.j(mx2Var.a, mx2Var.i, mx2Var.j, null);
                        zc0Var = zc0Var2;
                        this.b = mx2Var.a;
                        this.c = mx2Var.b;
                        str2 = !TextUtils.isEmpty(mx2Var.i) ? mx2Var.i : mx2Var.j;
                        vs5Var = null;
                        chat = null;
                        z2 = true;
                    }
                    z3 = true;
                }
                ImageReceiver imageReceiver = new ImageReceiver(null);
                this.h = imageReceiver;
                imageReceiver.q0(am.M(16.0f));
                imageReceiver.p0(this);
                imageReceiver.i0(!z2 ? 0.0f : am.M(4.0f), 0.0f, am.M(!z ? 28.0f : 32.0f), am.M(z ? 28.0f : 32.0f));
                if (am.R1()) {
                    Point point = am.q;
                    E = zr8.E((z ? 28 : 32) + ru7.P1, Math.min(point.x, point.y), i);
                } else {
                    E = am.M(398 - (z ? 28 : 32)) / i;
                }
                staticLayout = new StaticLayout(TextUtils.ellipsize(ay3.m(str2.replace('\n', ' '), textPaint.getFontMetricsInt(), false, null, 0), textPaint, E, TextUtils.TruncateAt.END), textPaint, 1000, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.n = staticLayout;
                if (staticLayout.getLineCount() > 0) {
                    this.w = (int) Math.ceil(staticLayout.getLineWidth(0));
                    this.x = -staticLayout.getLineLeft(0);
                }
                if (z4) {
                    String str7 = (String) obj;
                    if (str.equals(str7)) {
                        imageReceiver.g0(mi5.b(getContext(), z3));
                    } else {
                        boolean z5 = z3;
                        if ("miniapps".equals(str7)) {
                            getContext();
                            imageReceiver.g0(mi5.a(z5));
                        }
                    }
                    c();
                    ru7.i(this);
                }
                imageReceiver.c0(vs5Var, "50_50", zc0Var, 0L, null, chat, 1);
                c();
                ru7.i(this);
            }
            TLRPC.User user = (TLRPC.User) obj;
            this.b = user.id;
            if (rjc.B(user)) {
                str3 = jh6.M0(2131745922, null);
                zc0Var2.p = 0.8f;
                zc0Var2.f(12);
            } else if (rjc.D(user)) {
                str3 = jh6.M0(2131745557, null);
                zc0Var2.p = 0.8f;
                zc0Var2.f(1);
            } else {
                zc0Var2.q(user);
                String k = rjc.k(user, true);
                int indexOf = k.indexOf(32);
                k = indexOf >= 0 ? k.substring(0, indexOf) : k;
                m = vs5.m(djc.t0, 1, user);
                String str8 = k;
                chat2 = user;
                str3 = str8;
                chat = chat2;
                vs5Var = m;
                z3 = true;
            }
            chat2 = null;
            m = null;
            chat = chat2;
            vs5Var = m;
            z3 = true;
        }
        zc0Var = zc0Var2;
        str = "premium";
        str2 = str3;
        z2 = z3;
        i = 2;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.h = imageReceiver2;
        imageReceiver2.q0(am.M(16.0f));
        imageReceiver2.p0(this);
        imageReceiver2.i0(!z2 ? 0.0f : am.M(4.0f), 0.0f, am.M(!z ? 28.0f : 32.0f), am.M(z ? 28.0f : 32.0f));
        if (am.R1()) {
        }
        staticLayout = new StaticLayout(TextUtils.ellipsize(ay3.m(str2.replace('\n', ' '), textPaint.getFontMetricsInt(), false, null, 0), textPaint, E, TextUtils.TruncateAt.END), textPaint, 1000, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.n = staticLayout;
        if (staticLayout.getLineCount() > 0) {
        }
        if (z4) {
        }
        imageReceiver2.c0(vs5Var, "50_50", zc0Var, 0L, null, chat, 1);
        c();
        ru7.i(this);
    }

    public final void a() {
        if (this.E) {
            this.E = false;
            this.F = System.currentTimeMillis();
            invalidate();
        }
    }

    public final void b() {
        if (this.E) {
            return;
        }
        this.E = true;
        this.F = System.currentTimeMillis();
        invalidate();
    }

    public final void c() {
        int b = this.r.b();
        int i = jwb.G6;
        ewb ewbVar = this.H;
        int r1 = jwb.r1(0.05f, jwb.w0(i, ewbVar));
        int w0 = jwb.w0(jwb.Si, ewbVar);
        int red = Color.red(r1);
        int[] iArr = this.G;
        iArr[0] = red;
        iArr[1] = Color.red(b);
        iArr[2] = Color.green(r1);
        iArr[3] = Color.green(b);
        iArr[4] = Color.blue(r1);
        iArr[5] = Color.blue(b);
        iArr[6] = Color.alpha(r1);
        iArr[7] = Color.alpha(b);
        if (!this.K || w0 != this.L) {
            this.K = true;
            this.L = w0;
            this.e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
        }
        N.setColor(r1);
    }

    public mx2 getContact() {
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
        boolean z = this.E;
        float f = this.y;
        if (!z ? f != 0.0f : f != 1.0f) {
            long currentTimeMillis = System.currentTimeMillis() - this.F;
            if (currentTimeMillis < 0 || currentTimeMillis > 17) {
                currentTimeMillis = 17;
            }
            boolean z2 = this.E;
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
        boolean z3 = this.I;
        float M2 = am.M(z3 ? 28.0f : 32.0f);
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, measuredWidth, M2);
        int[] iArr = this.G;
        int i = iArr[6];
        float f6 = iArr[7] - i;
        float f7 = this.y;
        int argb = Color.argb(i + ((int) (f6 * f7)), iArr[0] + ((int) ((iArr[1] - r6) * f7)), iArr[2] + ((int) ((iArr[3] - r8) * f7)), iArr[4] + ((int) ((iArr[5] - r9) * f7)));
        Paint paint = N;
        paint.setColor(argb);
        canvas.drawRoundRect(rectF, am.M(z3 ? 14.0f : 16.0f), am.M(z3 ? 14.0f : 16.0f), paint);
        if (this.y != 1.0f) {
            this.h.h(canvas, null);
        }
        if (this.y != 0.0f) {
            paint.setColor(this.r.b());
            paint.setAlpha((int) (this.y * 255.0f * (Color.alpha(r3) / 255.0f)));
            canvas.drawCircle(am.M(z3 ? 14.0f : 16.0f), am.M(z3 ? 14.0f : 16.0f), am.M(z3 ? 14.0f : 16.0f), paint);
            canvas.save();
            canvas.rotate((1.0f - this.y) * 45.0f, am.M(16.0f), am.M(16.0f));
            int M3 = am.M(z3 ? 9.0f : 11.0f);
            int M4 = am.M(z3 ? 9.0f : 11.0f);
            int M5 = am.M(z3 ? 19.0f : 21.0f);
            int M6 = am.M(z3 ? 19.0f : 21.0f);
            Drawable drawable = this.e;
            drawable.setBounds(M3, M4, M5, M6);
            drawable.setAlpha((int) (this.y * 255.0f));
            drawable.draw(canvas);
            canvas.restore();
        }
        canvas.translate(this.x + am.M((z3 ? 26 : 32) + 9), am.M(z3 ? 6.0f : 8.0f));
        int i2 = jwb.Qi;
        ewb ewbVar = this.H;
        M.setColor(vo2.f(this.y, jwb.w0(i2, ewbVar), jwb.w0(jwb.J7, ewbVar)));
        this.n.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(this.n.getText());
        if (this.E) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), jh6.M0(2131751557, null)));
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.I;
        setMeasuredDimension(am.M((z ? 20 : 32) + 25) + this.w, am.M(z ? 28.0f : 32.0f));
    }

    @Override // bwb
    public final void updateColors() {
        try {
            zc0 zc0Var = this.r;
            if (zc0Var != null) {
                byte b = this.J;
                ewb ewbVar = this.H;
                if (b == 1) {
                    zc0Var.g(jwb.w0(jwb.Fk, ewbVar));
                } else if (b == 2) {
                    zc0Var.h(jwb.w0(jwb.T7, ewbVar), jwb.w0(jwb.a8, ewbVar));
                } else if (b == 3) {
                    zc0Var.g(jwb.r1(0.7f, jwb.w0(jwb.p7, ewbVar)));
                }
            }
            c();
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public li5(Context context, Object obj) {
        this(context, obj, null, false, null);
    }
}
