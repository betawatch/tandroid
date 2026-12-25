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
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hp5 extends View implements w6c {
    public static final TextPaint P = new TextPaint(1);
    public static final Paint Q = new Paint(1);
    public boolean H;
    public long I;
    public final int[] J;
    public final z6c K;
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
    public final e03 s;
    public final int w;
    public final float x;
    public float y;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0304  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hp5(Context context, Object obj, e03 e03Var, boolean z, z6c z6cVar) {
        super(context);
        String str;
        le0 le0Var;
        String str2;
        tz5 b;
        TLRPC.Chat chat;
        tz5 m;
        TLRPC.Chat chat2;
        int E;
        StaticLayout staticLayout;
        this.f = new RectF();
        this.J = new int[8];
        this.K = z6cVar;
        this.L = z;
        this.d = false;
        this.s = e03Var;
        this.e = getResources().getDrawable(R.drawable.delete);
        float M = cn.M(z ? 13.0f : 14.0f);
        TextPaint textPaint = P;
        textPaint.setTextSize(M);
        le0 le0Var2 = new le0((z6c) null);
        this.r = le0Var2;
        le0Var2.s(cn.M(20.0f));
        boolean z2 = obj instanceof String;
        boolean z3 = true;
        if (z2) {
            String str3 = (String) obj;
            le0Var2.p = 0.8f;
            switch (str3.hashCode()) {
                case -1716307998:
                    str3.equals("archived");
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = uo6.M0(2131750727, null);
                    break;
                case -1359418551:
                    if (str3.equals("miniapps")) {
                        this.d = true;
                        le0Var2.h(d7c.u0(d7c.N7, z6cVar), d7c.u0(d7c.U7, z6cVar));
                        this.M = (byte) 2;
                        str2 = uo6.M0(2131746372, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = uo6.M0(2131750727, null);
                    break;
                case -1237460524:
                    if (str3.equals("groups")) {
                        le0Var2.f(6);
                        this.b = -9223372036854775806L;
                        str2 = uo6.M0(2131750697, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = uo6.M0(2131750727, null);
                    break;
                case -1197490811:
                    if (str3.equals("non_contacts")) {
                        le0Var2.f(5);
                        this.b = -9223372036854775807L;
                        str2 = uo6.M0(2131750641, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = uo6.M0(2131750727, null);
                    break;
                case -567451565:
                    if (str3.equals("contacts")) {
                        le0Var2.f(4);
                        this.b = Long.MIN_VALUE;
                        str2 = uo6.M0(2131750714, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = uo6.M0(2131750727, null);
                    break;
                case -318452137:
                    if (str3.equals("premium")) {
                        this.d = true;
                        le0Var2.g(d7c.u0(d7c.zk, z6cVar));
                        this.M = (byte) 1;
                        str2 = uo6.M0(2131746346, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = uo6.M0(2131750727, null);
                    break;
                case -268161860:
                    if (str3.equals("new_chats")) {
                        le0Var2.f(24);
                        this.b = -9223372036854775799L;
                        str2 = uo6.M0(2131750650, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = uo6.M0(2131750727, null);
                    break;
                case 3029900:
                    if (str3.equals("bots")) {
                        le0Var2.f(8);
                        this.b = -9223372036854775804L;
                        str2 = uo6.M0(2131750724, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = uo6.M0(2131750727, null);
                    break;
                case 3496342:
                    if (str3.equals("read")) {
                        le0Var2.f(10);
                        this.b = -9223372036854775802L;
                        str2 = uo6.M0(2131750640, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = uo6.M0(2131750727, null);
                    break;
                case 104264043:
                    if (str3.equals("muted")) {
                        le0Var2.f(9);
                        this.b = -9223372036854775803L;
                        str2 = uo6.M0(2131750659, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = uo6.M0(2131750727, null);
                    break;
                case 151051367:
                    if (str3.equals("existing_chats")) {
                        le0Var2.f(23);
                        this.b = -9223372036854775800L;
                        str2 = uo6.M0(2131750699, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = uo6.M0(2131750727, null);
                    break;
                case 1432626128:
                    if (str3.equals("channels")) {
                        le0Var2.f(7);
                        this.b = -9223372036854775805L;
                        str2 = uo6.M0(2131750723, null);
                        break;
                    }
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = uo6.M0(2131750727, null);
                    break;
                default:
                    le0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = uo6.M0(2131750727, null);
                    break;
            }
            b = null;
            chat = null;
        } else {
            if (!(obj instanceof TLRPC.User)) {
                if (obj instanceof TLRPC.Chat) {
                    TLRPC.Chat chat3 = (TLRPC.Chat) obj;
                    le0Var2.p(chat3);
                    this.b = -chat3.id;
                    str2 = chat3.title;
                    tz5 m2 = tz5.m(yuc.w0, 1, chat3);
                    chat = chat3;
                    le0Var = le0Var2;
                    str = "premium";
                    b = m2;
                } else {
                    if (obj instanceof TLRPC.TL_help_country) {
                        TLRPC.TL_help_country tL_help_country = (TLRPC.TL_help_country) obj;
                        String E0 = uo6.E0(tL_help_country.iso2);
                        String str4 = tL_help_country.default_name;
                        le0Var2.f(17);
                        le0Var2.s(cn.M(24.0f));
                        str = "premium";
                        le0Var2.j(0L, E0, null, null);
                        le0Var2.g(d7c.q1(0.7f, d7c.u0(d7c.j7, z6cVar)));
                        this.M = (byte) 3;
                        le0Var2.w = false;
                        this.b = tL_help_country.default_name.hashCode();
                        this.a = tL_help_country.iso2;
                        str2 = str4;
                        le0Var = le0Var2;
                        z3 = false;
                    } else {
                        str = "premium";
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            TLRPC.Document document = starGift.getDocument();
                            this.b = starGift.id;
                            str2 = starGift.title;
                            str2 = str2 == null ? "" : str2;
                            le0Var2.g(d7c.q1(0.7f, d7c.u0(d7c.j7, z6cVar)));
                            this.M = (byte) 3;
                            b = tz5.b(document);
                            chat = document;
                            le0Var = le0Var2;
                            z3 = true;
                        } else {
                            le0Var2.j(e03Var.a, e03Var.i, e03Var.j, null);
                            le0Var = le0Var2;
                            this.b = e03Var.a;
                            this.c = e03Var.b;
                            str2 = !TextUtils.isEmpty(e03Var.i) ? e03Var.i : e03Var.j;
                            z3 = true;
                        }
                    }
                    b = null;
                    chat = null;
                }
                ImageReceiver imageReceiver = new ImageReceiver(null);
                this.h = imageReceiver;
                imageReceiver.p0(cn.M(16.0f));
                imageReceiver.o0(this);
                imageReceiver.h0(!z3 ? 0.0f : cn.M(4.0f), 0.0f, cn.M(!z ? 28.0f : 32.0f), cn.M(z ? 28.0f : 32.0f));
                if (cn.S1()) {
                    Point point = cn.q;
                    E = k09.E((z ? 28 : 32) + v28.P1, Math.min(point.x, point.y), 2);
                } else {
                    E = cn.M(398 - (z ? 28 : 32)) / 2;
                }
                staticLayout = new StaticLayout(TextUtils.ellipsize(s24.m(str2.replace('\n', ' '), textPaint.getFontMetricsInt(), false, null, 0), textPaint, E, TextUtils.TruncateAt.END), textPaint, 1000, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.n = staticLayout;
                if (staticLayout.getLineCount() > 0) {
                    this.w = (int) Math.ceil(staticLayout.getLineWidth(0));
                    this.x = -staticLayout.getLineLeft(0);
                }
                if (z2) {
                    String str5 = (String) obj;
                    if (str.equals(str5)) {
                        imageReceiver.f0(ip5.b(getContext(), true));
                    } else if ("miniapps".equals(str5)) {
                        getContext();
                        imageReceiver.f0(ip5.a(true));
                    }
                    c();
                    v28.i(this);
                }
                if (obj instanceof TL_stars.StarGift) {
                    imageReceiver.b0(b, "50_50", le0Var, 0L, null, chat, 1);
                } else {
                    int M2 = cn.M(z ? 20.0f : 24.0f);
                    imageReceiver.p0(0);
                    float f = M2;
                    imageReceiver.h0(cn.M(z ? 6.0f : 8.0f), cn.M(4.0f), f, f);
                    imageReceiver.b0(b, "56_56_firstframe", fw3.f((TLRPC.Document) chat, d7c.U6, 0.3f, null), 0L, null, chat, 1);
                }
                c();
                v28.i(this);
            }
            TLRPC.User user = (TLRPC.User) obj;
            this.b = user.id;
            if (lvc.B(user)) {
                str2 = uo6.M0(2131745828, null);
                le0Var2.p = 0.8f;
                le0Var2.f(12);
            } else if (lvc.D(user)) {
                str2 = uo6.M0(2131745463, null);
                le0Var2.p = 0.8f;
                le0Var2.f(1);
            } else {
                le0Var2.q(user);
                String k = lvc.k(user, true);
                int indexOf = k.indexOf(32);
                k = indexOf >= 0 ? k.substring(0, indexOf) : k;
                m = tz5.m(yuc.w0, 1, user);
                String str6 = k;
                chat2 = user;
                str2 = str6;
                chat = chat2;
                b = m;
            }
            chat2 = null;
            m = null;
            chat = chat2;
            b = m;
        }
        le0Var = le0Var2;
        str = "premium";
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.h = imageReceiver2;
        imageReceiver2.p0(cn.M(16.0f));
        imageReceiver2.o0(this);
        imageReceiver2.h0(!z3 ? 0.0f : cn.M(4.0f), 0.0f, cn.M(!z ? 28.0f : 32.0f), cn.M(z ? 28.0f : 32.0f));
        if (cn.S1()) {
        }
        staticLayout = new StaticLayout(TextUtils.ellipsize(s24.m(str2.replace('\n', ' '), textPaint.getFontMetricsInt(), false, null, 0), textPaint, E, TextUtils.TruncateAt.END), textPaint, 1000, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.n = staticLayout;
        if (staticLayout.getLineCount() > 0) {
        }
        if (z2) {
        }
        if (obj instanceof TL_stars.StarGift) {
        }
        c();
        v28.i(this);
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
        int i = d7c.A6;
        z6c z6cVar = this.K;
        int q1 = d7c.q1(0.05f, d7c.u0(i, z6cVar));
        int u0 = d7c.u0(d7c.Mi, z6cVar);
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

    public e03 getContact() {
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
        int i2 = d7c.Ki;
        z6c z6cVar = this.K;
        P.setColor(mr2.f(this.y, d7c.u0(i2, z6cVar), d7c.u0(d7c.D7, z6cVar)));
        this.n.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(this.n.getText());
        if (this.H) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), uo6.M0(2131751521, null)));
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.L;
        setMeasuredDimension(cn.M((z ? 20 : 32) + 25) + this.w, cn.M(z ? 28.0f : 32.0f));
    }

    @Override // w6c
    public final void updateColors() {
        try {
            le0 le0Var = this.r;
            if (le0Var != null) {
                byte b = this.M;
                z6c z6cVar = this.K;
                if (b == 1) {
                    le0Var.g(d7c.u0(d7c.zk, z6cVar));
                } else if (b == 2) {
                    le0Var.h(d7c.u0(d7c.N7, z6cVar), d7c.u0(d7c.U7, z6cVar));
                } else if (b == 3) {
                    le0Var.g(d7c.q1(0.7f, d7c.u0(d7c.j7, z6cVar)));
                }
            }
            c();
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public hp5(Context context, Object obj) {
        this(context, obj, null, false, null);
    }
}
