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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ap5 extends View implements ypd {
    public static final TextPaint P = new TextPaint(1);
    public static final Paint Q = new Paint(1);
    public boolean H;
    public long I;
    public final int[] J;
    public final bqd K;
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
    public final je0 r;
    public final xz2 s;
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
    public ap5(Context context, Object obj, xz2 xz2Var, boolean z, bqd bqdVar) {
        super(context);
        String str;
        je0 je0Var;
        String str2;
        mz5 b;
        TLRPC.Chat chat;
        mz5 m;
        TLRPC.Chat chat2;
        int E;
        StaticLayout staticLayout;
        this.f = new RectF();
        this.J = new int[8];
        this.K = bqdVar;
        this.L = z;
        this.d = false;
        this.s = xz2Var;
        this.e = getResources().getDrawable(R.drawable.delete);
        float M = an.M(z ? 13.0f : 14.0f);
        TextPaint textPaint = P;
        textPaint.setTextSize(M);
        je0 je0Var2 = new je0((bqd) null);
        this.r = je0Var2;
        je0Var2.s(an.M(20.0f));
        boolean z2 = obj instanceof String;
        boolean z3 = true;
        if (z2) {
            String str3 = (String) obj;
            je0Var2.p = 0.8f;
            switch (str3.hashCode()) {
                case -1716307998:
                    str3.equals("archived");
                    je0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = oo6.M0(2131750727, null);
                    break;
                case -1359418551:
                    if (str3.equals("miniapps")) {
                        this.d = true;
                        je0Var2.h(fqd.u0(fqd.N7, bqdVar), fqd.u0(fqd.U7, bqdVar));
                        this.M = (byte) 2;
                        str2 = oo6.M0(2131746372, null);
                        break;
                    }
                    je0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = oo6.M0(2131750727, null);
                    break;
                case -1237460524:
                    if (str3.equals("groups")) {
                        je0Var2.f(6);
                        this.b = -9223372036854775806L;
                        str2 = oo6.M0(2131750697, null);
                        break;
                    }
                    je0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = oo6.M0(2131750727, null);
                    break;
                case -1197490811:
                    if (str3.equals("non_contacts")) {
                        je0Var2.f(5);
                        this.b = -9223372036854775807L;
                        str2 = oo6.M0(2131750641, null);
                        break;
                    }
                    je0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = oo6.M0(2131750727, null);
                    break;
                case -567451565:
                    if (str3.equals("contacts")) {
                        je0Var2.f(4);
                        this.b = Long.MIN_VALUE;
                        str2 = oo6.M0(2131750714, null);
                        break;
                    }
                    je0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = oo6.M0(2131750727, null);
                    break;
                case -318452137:
                    if (str3.equals("premium")) {
                        this.d = true;
                        je0Var2.g(fqd.u0(fqd.zk, bqdVar));
                        this.M = (byte) 1;
                        str2 = oo6.M0(2131746346, null);
                        break;
                    }
                    je0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = oo6.M0(2131750727, null);
                    break;
                case -268161860:
                    if (str3.equals("new_chats")) {
                        je0Var2.f(24);
                        this.b = -9223372036854775799L;
                        str2 = oo6.M0(2131750650, null);
                        break;
                    }
                    je0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = oo6.M0(2131750727, null);
                    break;
                case 3029900:
                    if (str3.equals("bots")) {
                        je0Var2.f(8);
                        this.b = -9223372036854775804L;
                        str2 = oo6.M0(2131750724, null);
                        break;
                    }
                    je0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = oo6.M0(2131750727, null);
                    break;
                case 3496342:
                    if (str3.equals("read")) {
                        je0Var2.f(10);
                        this.b = -9223372036854775802L;
                        str2 = oo6.M0(2131750640, null);
                        break;
                    }
                    je0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = oo6.M0(2131750727, null);
                    break;
                case 104264043:
                    if (str3.equals("muted")) {
                        je0Var2.f(9);
                        this.b = -9223372036854775803L;
                        str2 = oo6.M0(2131750659, null);
                        break;
                    }
                    je0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = oo6.M0(2131750727, null);
                    break;
                case 151051367:
                    if (str3.equals("existing_chats")) {
                        je0Var2.f(23);
                        this.b = -9223372036854775800L;
                        str2 = oo6.M0(2131750699, null);
                        break;
                    }
                    je0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = oo6.M0(2131750727, null);
                    break;
                case 1432626128:
                    if (str3.equals("channels")) {
                        je0Var2.f(7);
                        this.b = -9223372036854775805L;
                        str2 = oo6.M0(2131750723, null);
                        break;
                    }
                    je0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = oo6.M0(2131750727, null);
                    break;
                default:
                    je0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = oo6.M0(2131750727, null);
                    break;
            }
            b = null;
            chat = null;
        } else {
            if (!(obj instanceof TLRPC.User)) {
                if (obj instanceof TLRPC.Chat) {
                    TLRPC.Chat chat3 = (TLRPC.Chat) obj;
                    je0Var2.p(chat3);
                    this.b = -chat3.id;
                    str2 = chat3.title;
                    mz5 m2 = mz5.m(aee.w0, 1, chat3);
                    chat = chat3;
                    je0Var = je0Var2;
                    str = "premium";
                    b = m2;
                } else {
                    if (obj instanceof TLRPC.TL_help_country) {
                        TLRPC.TL_help_country tL_help_country = (TLRPC.TL_help_country) obj;
                        String E0 = oo6.E0(tL_help_country.iso2);
                        String str4 = tL_help_country.default_name;
                        je0Var2.f(17);
                        je0Var2.s(an.M(24.0f));
                        str = "premium";
                        je0Var2.j(0L, E0, null, null);
                        je0Var2.g(fqd.q1(0.7f, fqd.u0(fqd.j7, bqdVar)));
                        this.M = (byte) 3;
                        je0Var2.w = false;
                        this.b = tL_help_country.default_name.hashCode();
                        this.a = tL_help_country.iso2;
                        str2 = str4;
                        je0Var = je0Var2;
                        z3 = false;
                    } else {
                        str = "premium";
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            TLRPC.Document document = starGift.getDocument();
                            this.b = starGift.id;
                            str2 = starGift.title;
                            str2 = str2 == null ? "" : str2;
                            je0Var2.g(fqd.q1(0.7f, fqd.u0(fqd.j7, bqdVar)));
                            this.M = (byte) 3;
                            b = mz5.b(document);
                            chat = document;
                            je0Var = je0Var2;
                            z3 = true;
                        } else {
                            je0Var2.j(xz2Var.a, xz2Var.i, xz2Var.j, null);
                            je0Var = je0Var2;
                            this.b = xz2Var.a;
                            this.c = xz2Var.b;
                            str2 = !TextUtils.isEmpty(xz2Var.i) ? xz2Var.i : xz2Var.j;
                            z3 = true;
                        }
                    }
                    b = null;
                    chat = null;
                }
                ImageReceiver imageReceiver = new ImageReceiver(null);
                this.h = imageReceiver;
                imageReceiver.p0(an.M(16.0f));
                imageReceiver.o0(this);
                imageReceiver.h0(!z3 ? 0.0f : an.M(4.0f), 0.0f, an.M(!z ? 28.0f : 32.0f), an.M(z ? 28.0f : 32.0f));
                if (an.S1()) {
                    Point point = an.q;
                    E = g09.E((z ? 28 : 32) + q28.P1, Math.min(point.x, point.y), 2);
                } else {
                    E = an.M(398 - (z ? 28 : 32)) / 2;
                }
                staticLayout = new StaticLayout(TextUtils.ellipsize(o24.m(str2.replace('\n', ' '), textPaint.getFontMetricsInt(), false, null, 0), textPaint, E, TextUtils.TruncateAt.END), textPaint, 1000, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.n = staticLayout;
                if (staticLayout.getLineCount() > 0) {
                    this.w = (int) Math.ceil(staticLayout.getLineWidth(0));
                    this.x = -staticLayout.getLineLeft(0);
                }
                if (z2) {
                    String str5 = (String) obj;
                    if (str.equals(str5)) {
                        imageReceiver.f0(bp5.b(getContext(), true));
                    } else if ("miniapps".equals(str5)) {
                        getContext();
                        imageReceiver.f0(bp5.a(true));
                    }
                    c();
                    q28.i(this);
                }
                if (obj instanceof TL_stars.StarGift) {
                    imageReceiver.b0(b, "50_50", je0Var, 0L, null, chat, 1);
                } else {
                    int M2 = an.M(z ? 20.0f : 24.0f);
                    imageReceiver.p0(0);
                    float f = M2;
                    imageReceiver.h0(an.M(z ? 6.0f : 8.0f), an.M(4.0f), f, f);
                    imageReceiver.b0(b, "56_56_firstframe", aw3.f((TLRPC.Document) chat, fqd.U6, 0.3f, null), 0L, null, chat, 1);
                }
                c();
                q28.i(this);
            }
            TLRPC.User user = (TLRPC.User) obj;
            this.b = user.id;
            if (nee.B(user)) {
                str2 = oo6.M0(2131745828, null);
                je0Var2.p = 0.8f;
                je0Var2.f(12);
            } else if (nee.D(user)) {
                str2 = oo6.M0(2131745463, null);
                je0Var2.p = 0.8f;
                je0Var2.f(1);
            } else {
                je0Var2.q(user);
                String k = nee.k(user, true);
                int indexOf = k.indexOf(32);
                k = indexOf >= 0 ? k.substring(0, indexOf) : k;
                m = mz5.m(aee.w0, 1, user);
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
        je0Var = je0Var2;
        str = "premium";
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.h = imageReceiver2;
        imageReceiver2.p0(an.M(16.0f));
        imageReceiver2.o0(this);
        imageReceiver2.h0(!z3 ? 0.0f : an.M(4.0f), 0.0f, an.M(!z ? 28.0f : 32.0f), an.M(z ? 28.0f : 32.0f));
        if (an.S1()) {
        }
        staticLayout = new StaticLayout(TextUtils.ellipsize(o24.m(str2.replace('\n', ' '), textPaint.getFontMetricsInt(), false, null, 0), textPaint, E, TextUtils.TruncateAt.END), textPaint, 1000, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.n = staticLayout;
        if (staticLayout.getLineCount() > 0) {
        }
        if (z2) {
        }
        if (obj instanceof TL_stars.StarGift) {
        }
        c();
        q28.i(this);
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
        int i = fqd.A6;
        bqd bqdVar = this.K;
        int q1 = fqd.q1(0.05f, fqd.u0(i, bqdVar));
        int u0 = fqd.u0(fqd.Mi, bqdVar);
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

    public xz2 getContact() {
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
        float M = an.M(z3 ? 28.0f : 32.0f);
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, measuredWidth, M);
        int[] iArr = this.J;
        int i = iArr[6];
        float f6 = iArr[7] - i;
        float f7 = this.y;
        int argb = Color.argb(i + ((int) (f6 * f7)), iArr[0] + ((int) ((iArr[1] - r6) * f7)), iArr[2] + ((int) ((iArr[3] - r8) * f7)), iArr[4] + ((int) ((iArr[5] - r9) * f7)));
        Paint paint = Q;
        paint.setColor(argb);
        canvas.drawRoundRect(rectF, an.M(z3 ? 14.0f : 16.0f), an.M(z3 ? 14.0f : 16.0f), paint);
        if (this.y != 1.0f) {
            this.h.g(canvas);
        }
        if (this.y != 0.0f) {
            paint.setColor(this.r.b());
            paint.setAlpha((int) (this.y * 255.0f * (Color.alpha(r3) / 255.0f)));
            canvas.drawCircle(an.M(z3 ? 14.0f : 16.0f), an.M(z3 ? 14.0f : 16.0f), an.M(z3 ? 14.0f : 16.0f), paint);
            canvas.save();
            canvas.rotate((1.0f - this.y) * 45.0f, an.M(16.0f), an.M(16.0f));
            int M2 = an.M(z3 ? 9.0f : 11.0f);
            int M3 = an.M(z3 ? 9.0f : 11.0f);
            int M4 = an.M(z3 ? 19.0f : 21.0f);
            int M5 = an.M(z3 ? 19.0f : 21.0f);
            Drawable drawable = this.e;
            drawable.setBounds(M2, M3, M4, M5);
            drawable.setAlpha((int) (this.y * 255.0f));
            drawable.draw(canvas);
            canvas.restore();
        }
        canvas.translate(this.x + an.M((z3 ? 26 : 32) + 9), an.M(z3 ? 6.0f : 8.0f));
        int i2 = fqd.Ki;
        bqd bqdVar = this.K;
        P.setColor(fr2.f(this.y, fqd.u0(i2, bqdVar), fqd.u0(fqd.D7, bqdVar)));
        this.n.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(this.n.getText());
        if (this.H) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), oo6.M0(2131751521, null)));
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.L;
        setMeasuredDimension(an.M((z ? 20 : 32) + 25) + this.w, an.M(z ? 28.0f : 32.0f));
    }

    @Override // ypd
    public final void updateColors() {
        try {
            je0 je0Var = this.r;
            if (je0Var != null) {
                byte b = this.M;
                bqd bqdVar = this.K;
                if (b == 1) {
                    je0Var.g(fqd.u0(fqd.zk, bqdVar));
                } else if (b == 2) {
                    je0Var.h(fqd.u0(fqd.N7, bqdVar), fqd.u0(fqd.U7, bqdVar));
                } else if (b == 3) {
                    je0Var.g(fqd.q1(0.7f, fqd.u0(fqd.j7, bqdVar)));
                }
            }
            c();
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    public ap5(Context context, Object obj) {
        this(context, obj, null, false, null);
    }
}
