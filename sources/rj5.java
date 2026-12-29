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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rj5 extends View implements rle {
    public static final TextPaint P = new TextPaint(1);
    public static final Paint Q = new Paint(1);
    public boolean H;
    public long I;
    public final int[] J;
    public final ule K;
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
    public final sd0 r;
    public final gx2 s;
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
    public rj5(Context context, Object obj, gx2 gx2Var, boolean z, ule uleVar) {
        super(context);
        String str;
        sd0 sd0Var;
        String str2;
        au5 b;
        bxb bxbVar;
        au5 m;
        bxb bxbVar2;
        int E;
        StaticLayout staticLayout;
        this.f = new RectF();
        this.J = new int[8];
        this.K = uleVar;
        this.L = z;
        this.d = false;
        this.s = gx2Var;
        this.e = getResources().getDrawable(R.drawable.delete);
        float M = nm.M(z ? 13.0f : 14.0f);
        TextPaint textPaint = P;
        textPaint.setTextSize(M);
        sd0 sd0Var2 = new sd0((ule) null);
        this.r = sd0Var2;
        sd0Var2.s(nm.M(20.0f));
        boolean z2 = obj instanceof String;
        boolean z3 = true;
        if (z2) {
            String str3 = (String) obj;
            sd0Var2.p = 0.8f;
            switch (str3.hashCode()) {
                case -1716307998:
                    str3.equals("archived");
                    sd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = fj6.M0(2131750727, null);
                    break;
                case -1359418551:
                    if (str3.equals("miniapps")) {
                        this.d = true;
                        sd0Var2.h(yle.u0(yle.N7, uleVar), yle.u0(yle.U7, uleVar));
                        this.M = (byte) 2;
                        str2 = fj6.M0(2131746339, null);
                        break;
                    }
                    sd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = fj6.M0(2131750727, null);
                    break;
                case -1237460524:
                    if (str3.equals("groups")) {
                        sd0Var2.f(6);
                        this.b = -9223372036854775806L;
                        str2 = fj6.M0(2131750697, null);
                        break;
                    }
                    sd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = fj6.M0(2131750727, null);
                    break;
                case -1197490811:
                    if (str3.equals("non_contacts")) {
                        sd0Var2.f(5);
                        this.b = -9223372036854775807L;
                        str2 = fj6.M0(2131750641, null);
                        break;
                    }
                    sd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = fj6.M0(2131750727, null);
                    break;
                case -567451565:
                    if (str3.equals("contacts")) {
                        sd0Var2.f(4);
                        this.b = Long.MIN_VALUE;
                        str2 = fj6.M0(2131750714, null);
                        break;
                    }
                    sd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = fj6.M0(2131750727, null);
                    break;
                case -318452137:
                    if (str3.equals("premium")) {
                        this.d = true;
                        sd0Var2.g(yle.u0(yle.zk, uleVar));
                        this.M = (byte) 1;
                        str2 = fj6.M0(2131746313, null);
                        break;
                    }
                    sd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = fj6.M0(2131750727, null);
                    break;
                case -268161860:
                    if (str3.equals("new_chats")) {
                        sd0Var2.f(24);
                        this.b = -9223372036854775799L;
                        str2 = fj6.M0(2131750650, null);
                        break;
                    }
                    sd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = fj6.M0(2131750727, null);
                    break;
                case 3029900:
                    if (str3.equals("bots")) {
                        sd0Var2.f(8);
                        this.b = -9223372036854775804L;
                        str2 = fj6.M0(2131750724, null);
                        break;
                    }
                    sd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = fj6.M0(2131750727, null);
                    break;
                case 3496342:
                    if (str3.equals("read")) {
                        sd0Var2.f(10);
                        this.b = -9223372036854775802L;
                        str2 = fj6.M0(2131750640, null);
                        break;
                    }
                    sd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = fj6.M0(2131750727, null);
                    break;
                case 104264043:
                    if (str3.equals("muted")) {
                        sd0Var2.f(9);
                        this.b = -9223372036854775803L;
                        str2 = fj6.M0(2131750659, null);
                        break;
                    }
                    sd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = fj6.M0(2131750727, null);
                    break;
                case 151051367:
                    if (str3.equals("existing_chats")) {
                        sd0Var2.f(23);
                        this.b = -9223372036854775800L;
                        str2 = fj6.M0(2131750699, null);
                        break;
                    }
                    sd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = fj6.M0(2131750727, null);
                    break;
                case 1432626128:
                    if (str3.equals("channels")) {
                        sd0Var2.f(7);
                        this.b = -9223372036854775805L;
                        str2 = fj6.M0(2131750723, null);
                        break;
                    }
                    sd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = fj6.M0(2131750727, null);
                    break;
                default:
                    sd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = fj6.M0(2131750727, null);
                    break;
            }
            b = null;
            bxbVar = null;
        } else {
            if (!(obj instanceof k2d)) {
                if (obj instanceof bxb) {
                    bxb bxbVar3 = (bxb) obj;
                    sd0Var2.o(bxbVar3);
                    this.b = -bxbVar3.id;
                    str2 = bxbVar3.title;
                    au5 m2 = au5.m(t9f.w0, 1, bxbVar3);
                    bxbVar = bxbVar3;
                    sd0Var = sd0Var2;
                    str = "premium";
                    b = m2;
                } else {
                    if (obj instanceof nbd) {
                        nbd nbdVar = (nbd) obj;
                        String E0 = fj6.E0(nbdVar.iso2);
                        String str4 = nbdVar.default_name;
                        sd0Var2.f(17);
                        sd0Var2.s(nm.M(24.0f));
                        str = "premium";
                        sd0Var2.j(0L, E0, null, null);
                        sd0Var2.g(yle.q1(0.7f, yle.u0(yle.j7, uleVar)));
                        this.M = (byte) 3;
                        sd0Var2.w = false;
                        this.b = nbdVar.default_name.hashCode();
                        this.a = nbdVar.iso2;
                        str2 = str4;
                        sd0Var = sd0Var2;
                        z3 = false;
                    } else {
                        str = "premium";
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            TLRPC.Document document = starGift.getDocument();
                            this.b = starGift.id;
                            str2 = starGift.title;
                            str2 = str2 == null ? "" : str2;
                            sd0Var2.g(yle.q1(0.7f, yle.u0(yle.j7, uleVar)));
                            this.M = (byte) 3;
                            b = au5.b(document);
                            bxbVar = document;
                            sd0Var = sd0Var2;
                            z3 = true;
                        } else {
                            sd0Var2.j(gx2Var.a, gx2Var.i, gx2Var.j, null);
                            sd0Var = sd0Var2;
                            this.b = gx2Var.a;
                            this.c = gx2Var.b;
                            str2 = !TextUtils.isEmpty(gx2Var.i) ? gx2Var.i : gx2Var.j;
                            z3 = true;
                        }
                    }
                    b = null;
                    bxbVar = null;
                }
                ImageReceiver imageReceiver = new ImageReceiver(null);
                this.h = imageReceiver;
                imageReceiver.o0(nm.M(16.0f));
                imageReceiver.n0(this);
                imageReceiver.g0(!z3 ? 0.0f : nm.M(4.0f), 0.0f, nm.M(!z ? 28.0f : 32.0f), nm.M(z ? 28.0f : 32.0f));
                if (nm.S1()) {
                    Point point = nm.q;
                    E = nu8.E((z ? 28 : 32) + ex7.P1, Math.min(point.x, point.y), 2);
                } else {
                    E = nm.M(398 - (z ? 28 : 32)) / 2;
                }
                staticLayout = new StaticLayout(TextUtils.ellipsize(oz3.m(str2.replace('\n', ' '), textPaint.getFontMetricsInt(), false, null, 0), textPaint, E, TextUtils.TruncateAt.END), textPaint, 1000, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.n = staticLayout;
                if (staticLayout.getLineCount() > 0) {
                    this.w = (int) Math.ceil(staticLayout.getLineWidth(0));
                    this.x = -staticLayout.getLineLeft(0);
                }
                if (z2) {
                    String str5 = (String) obj;
                    if (str.equals(str5)) {
                        imageReceiver.e0(sj5.b(getContext(), true));
                    } else if ("miniapps".equals(str5)) {
                        getContext();
                        imageReceiver.e0(sj5.a(true));
                    }
                    c();
                    ex7.i(this);
                }
                if (obj instanceof TL_stars.StarGift) {
                    imageReceiver.a0(b, "50_50", sd0Var, 0L, null, bxbVar, 1);
                } else {
                    int M2 = nm.M(z ? 20.0f : 24.0f);
                    imageReceiver.o0(0);
                    float f = M2;
                    imageReceiver.g0(nm.M(z ? 6.0f : 8.0f), nm.M(4.0f), f, f);
                    imageReceiver.a0(b, "56_56_firstframe", bt3.f((TLRPC.Document) bxbVar, yle.U6, 0.3f, null), 0L, null, bxbVar, 1);
                }
                c();
                ex7.i(this);
            }
            k2d k2dVar = (k2d) obj;
            this.b = k2dVar.id;
            if (faf.B(k2dVar)) {
                str2 = fj6.M0(2131745795, null);
                sd0Var2.p = 0.8f;
                sd0Var2.f(12);
            } else if (faf.D(k2dVar)) {
                str2 = fj6.M0(2131745430, null);
                sd0Var2.p = 0.8f;
                sd0Var2.f(1);
            } else {
                sd0Var2.p(k2dVar);
                String k = faf.k(k2dVar, true);
                int indexOf = k.indexOf(32);
                k = indexOf >= 0 ? k.substring(0, indexOf) : k;
                m = au5.m(t9f.w0, 1, k2dVar);
                String str6 = k;
                bxbVar2 = k2dVar;
                str2 = str6;
                bxbVar = bxbVar2;
                b = m;
            }
            bxbVar2 = null;
            m = null;
            bxbVar = bxbVar2;
            b = m;
        }
        sd0Var = sd0Var2;
        str = "premium";
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.h = imageReceiver2;
        imageReceiver2.o0(nm.M(16.0f));
        imageReceiver2.n0(this);
        imageReceiver2.g0(!z3 ? 0.0f : nm.M(4.0f), 0.0f, nm.M(!z ? 28.0f : 32.0f), nm.M(z ? 28.0f : 32.0f));
        if (nm.S1()) {
        }
        staticLayout = new StaticLayout(TextUtils.ellipsize(oz3.m(str2.replace('\n', ' '), textPaint.getFontMetricsInt(), false, null, 0), textPaint, E, TextUtils.TruncateAt.END), textPaint, 1000, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.n = staticLayout;
        if (staticLayout.getLineCount() > 0) {
        }
        if (z2) {
        }
        if (obj instanceof TL_stars.StarGift) {
        }
        c();
        ex7.i(this);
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
        int i = yle.A6;
        ule uleVar = this.K;
        int q1 = yle.q1(0.05f, yle.u0(i, uleVar));
        int u0 = yle.u0(yle.Mi, uleVar);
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

    public gx2 getContact() {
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
        float M = nm.M(z3 ? 28.0f : 32.0f);
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, measuredWidth, M);
        int[] iArr = this.J;
        int i = iArr[6];
        float f6 = iArr[7] - i;
        float f7 = this.y;
        int argb = Color.argb(i + ((int) (f6 * f7)), iArr[0] + ((int) ((iArr[1] - r6) * f7)), iArr[2] + ((int) ((iArr[3] - r8) * f7)), iArr[4] + ((int) ((iArr[5] - r9) * f7)));
        Paint paint = Q;
        paint.setColor(argb);
        canvas.drawRoundRect(rectF, nm.M(z3 ? 14.0f : 16.0f), nm.M(z3 ? 14.0f : 16.0f), paint);
        if (this.y != 1.0f) {
            this.h.g(canvas);
        }
        if (this.y != 0.0f) {
            paint.setColor(this.r.b());
            paint.setAlpha((int) (this.y * 255.0f * (Color.alpha(r3) / 255.0f)));
            canvas.drawCircle(nm.M(z3 ? 14.0f : 16.0f), nm.M(z3 ? 14.0f : 16.0f), nm.M(z3 ? 14.0f : 16.0f), paint);
            canvas.save();
            canvas.rotate((1.0f - this.y) * 45.0f, nm.M(16.0f), nm.M(16.0f));
            int M2 = nm.M(z3 ? 9.0f : 11.0f);
            int M3 = nm.M(z3 ? 9.0f : 11.0f);
            int M4 = nm.M(z3 ? 19.0f : 21.0f);
            int M5 = nm.M(z3 ? 19.0f : 21.0f);
            Drawable drawable = this.e;
            drawable.setBounds(M2, M3, M4, M5);
            drawable.setAlpha((int) (this.y * 255.0f));
            drawable.draw(canvas);
            canvas.restore();
        }
        canvas.translate(this.x + nm.M((z3 ? 26 : 32) + 9), nm.M(z3 ? 6.0f : 8.0f));
        int i2 = yle.Ki;
        ule uleVar = this.K;
        P.setColor(so2.f(this.y, yle.u0(i2, uleVar), yle.u0(yle.D7, uleVar)));
        this.n.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(this.n.getText());
        if (this.H) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), fj6.M0(2131751521, null)));
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.L;
        setMeasuredDimension(nm.M((z ? 20 : 32) + 25) + this.w, nm.M(z ? 28.0f : 32.0f));
    }

    @Override // rle
    public final void updateColors() {
        try {
            sd0 sd0Var = this.r;
            if (sd0Var != null) {
                byte b = this.M;
                ule uleVar = this.K;
                if (b == 1) {
                    sd0Var.g(yle.u0(yle.zk, uleVar));
                } else if (b == 2) {
                    sd0Var.h(yle.u0(yle.N7, uleVar), yle.u0(yle.U7, uleVar));
                } else if (b == 3) {
                    sd0Var.g(yle.q1(0.7f, yle.u0(yle.j7, uleVar)));
                }
            }
            c();
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    public rj5(Context context, Object obj) {
        this(context, obj, null, false, null);
    }
}
