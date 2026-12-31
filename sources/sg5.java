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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sg5 extends View implements tue {
    public static final TextPaint P = new TextPaint(1);
    public static final Paint Q = new Paint(1);
    public boolean H;
    public long I;
    public final int[] J;
    public final wue K;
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
    public final nd0 r;
    public final rv2 s;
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
    public sg5(Context context, Object obj, rv2 rv2Var, boolean z, wue wueVar) {
        super(context);
        String str;
        nd0 nd0Var;
        String str2;
        tq5 c;
        iqb iqbVar;
        tq5 m;
        iqb iqbVar2;
        int E;
        StaticLayout staticLayout;
        this.f = new RectF();
        this.J = new int[8];
        this.K = wueVar;
        this.L = z;
        this.d = false;
        this.s = rv2Var;
        this.e = getResources().getDrawable(R.drawable.delete);
        float M = pm.M(z ? 13.0f : 14.0f);
        TextPaint textPaint = P;
        textPaint.setTextSize(M);
        nd0 nd0Var2 = new nd0((wue) null);
        this.r = nd0Var2;
        nd0Var2.s(pm.M(20.0f));
        boolean z2 = obj instanceof String;
        boolean z3 = true;
        if (z2) {
            String str3 = (String) obj;
            nd0Var2.p = 0.8f;
            switch (str3.hashCode()) {
                case -1716307998:
                    str3.equals("archived");
                    nd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = rf6.M0(2131750727, null);
                    break;
                case -1359418551:
                    if (str3.equals("miniapps")) {
                        this.d = true;
                        nd0Var2.h(ave.u0(ave.N7, wueVar), ave.u0(ave.U7, wueVar));
                        this.M = (byte) 2;
                        str2 = rf6.M0(2131746339, null);
                        break;
                    }
                    nd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = rf6.M0(2131750727, null);
                    break;
                case -1237460524:
                    if (str3.equals("groups")) {
                        nd0Var2.f(6);
                        this.b = -9223372036854775806L;
                        str2 = rf6.M0(2131750697, null);
                        break;
                    }
                    nd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = rf6.M0(2131750727, null);
                    break;
                case -1197490811:
                    if (str3.equals("non_contacts")) {
                        nd0Var2.f(5);
                        this.b = -9223372036854775807L;
                        str2 = rf6.M0(2131750641, null);
                        break;
                    }
                    nd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = rf6.M0(2131750727, null);
                    break;
                case -567451565:
                    if (str3.equals("contacts")) {
                        nd0Var2.f(4);
                        this.b = Long.MIN_VALUE;
                        str2 = rf6.M0(2131750714, null);
                        break;
                    }
                    nd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = rf6.M0(2131750727, null);
                    break;
                case -318452137:
                    if (str3.equals("premium")) {
                        this.d = true;
                        nd0Var2.g(ave.u0(ave.zk, wueVar));
                        this.M = (byte) 1;
                        str2 = rf6.M0(2131746313, null);
                        break;
                    }
                    nd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = rf6.M0(2131750727, null);
                    break;
                case -268161860:
                    if (str3.equals("new_chats")) {
                        nd0Var2.f(24);
                        this.b = -9223372036854775799L;
                        str2 = rf6.M0(2131750650, null);
                        break;
                    }
                    nd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = rf6.M0(2131750727, null);
                    break;
                case 3029900:
                    if (str3.equals("bots")) {
                        nd0Var2.f(8);
                        this.b = -9223372036854775804L;
                        str2 = rf6.M0(2131750724, null);
                        break;
                    }
                    nd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = rf6.M0(2131750727, null);
                    break;
                case 3496342:
                    if (str3.equals("read")) {
                        nd0Var2.f(10);
                        this.b = -9223372036854775802L;
                        str2 = rf6.M0(2131750640, null);
                        break;
                    }
                    nd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = rf6.M0(2131750727, null);
                    break;
                case 104264043:
                    if (str3.equals("muted")) {
                        nd0Var2.f(9);
                        this.b = -9223372036854775803L;
                        str2 = rf6.M0(2131750659, null);
                        break;
                    }
                    nd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = rf6.M0(2131750727, null);
                    break;
                case 151051367:
                    if (str3.equals("existing_chats")) {
                        nd0Var2.f(23);
                        this.b = -9223372036854775800L;
                        str2 = rf6.M0(2131750699, null);
                        break;
                    }
                    nd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = rf6.M0(2131750727, null);
                    break;
                case 1432626128:
                    if (str3.equals("channels")) {
                        nd0Var2.f(7);
                        this.b = -9223372036854775805L;
                        str2 = rf6.M0(2131750723, null);
                        break;
                    }
                    nd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = rf6.M0(2131750727, null);
                    break;
                default:
                    nd0Var2.f(11);
                    this.b = -9223372036854775801L;
                    str2 = rf6.M0(2131750727, null);
                    break;
            }
            c = null;
            iqbVar = null;
        } else {
            if (!(obj instanceof s8d)) {
                if (obj instanceof iqb) {
                    iqb iqbVar3 = (iqb) obj;
                    nd0Var2.o(iqbVar3);
                    this.b = -iqbVar3.id;
                    str2 = iqbVar3.title;
                    tq5 m2 = tq5.m(zhf.w0, 1, iqbVar3);
                    iqbVar = iqbVar3;
                    nd0Var = nd0Var2;
                    str = "premium";
                    c = m2;
                } else {
                    if (obj instanceof qjd) {
                        qjd qjdVar = (qjd) obj;
                        String E0 = rf6.E0(qjdVar.iso2);
                        String str4 = qjdVar.default_name;
                        nd0Var2.f(17);
                        nd0Var2.s(pm.M(24.0f));
                        str = "premium";
                        nd0Var2.j(0L, E0, null, null);
                        nd0Var2.g(ave.q1(0.7f, ave.u0(ave.j7, wueVar)));
                        this.M = (byte) 3;
                        nd0Var2.w = false;
                        this.b = qjdVar.default_name.hashCode();
                        this.a = qjdVar.iso2;
                        str2 = str4;
                        nd0Var = nd0Var2;
                        z3 = false;
                    } else {
                        str = "premium";
                        if (obj instanceof fwc) {
                            fwc fwcVar = (fwc) obj;
                            TLRPC.Document b = roe.b(fwcVar);
                            this.b = fwcVar.id;
                            str2 = fwcVar.title;
                            str2 = str2 == null ? "" : str2;
                            nd0Var2.g(ave.q1(0.7f, ave.u0(ave.j7, wueVar)));
                            this.M = (byte) 3;
                            c = tq5.c(b);
                            iqbVar = b;
                            nd0Var = nd0Var2;
                            z3 = true;
                        } else {
                            nd0Var2.j(rv2Var.a, rv2Var.i, rv2Var.j, null);
                            nd0Var = nd0Var2;
                            this.b = rv2Var.a;
                            this.c = rv2Var.b;
                            str2 = !TextUtils.isEmpty(rv2Var.i) ? rv2Var.i : rv2Var.j;
                            z3 = true;
                        }
                    }
                    c = null;
                    iqbVar = null;
                }
                ImageReceiver imageReceiver = new ImageReceiver(null);
                this.h = imageReceiver;
                imageReceiver.o0(pm.M(16.0f));
                imageReceiver.n0(this);
                imageReceiver.g0(!z3 ? 0.0f : pm.M(4.0f), 0.0f, pm.M(!z ? 28.0f : 32.0f), pm.M(z ? 28.0f : 32.0f));
                if (pm.S1()) {
                    Point point = pm.q;
                    E = qp8.E((z ? 28 : 32) + ws7.P1, Math.min(point.x, point.y), 2);
                } else {
                    E = pm.M(398 - (z ? 28 : 32)) / 2;
                }
                staticLayout = new StaticLayout(TextUtils.ellipsize(wx3.m(str2.replace('\n', ' '), textPaint.getFontMetricsInt(), false, null, 0), textPaint, E, TextUtils.TruncateAt.END), textPaint, 1000, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.n = staticLayout;
                if (staticLayout.getLineCount() > 0) {
                    this.w = (int) Math.ceil(staticLayout.getLineWidth(0));
                    this.x = -staticLayout.getLineLeft(0);
                }
                if (z2) {
                    String str5 = (String) obj;
                    if (str.equals(str5)) {
                        imageReceiver.e0(tg5.b(getContext(), true));
                    } else if ("miniapps".equals(str5)) {
                        getContext();
                        imageReceiver.e0(tg5.a(true));
                    }
                    c();
                    ws7.i(this);
                }
                if (obj instanceof fwc) {
                    imageReceiver.a0(c, "50_50", nd0Var, 0L, null, iqbVar, 1);
                } else {
                    int M2 = pm.M(z ? 20.0f : 24.0f);
                    imageReceiver.o0(0);
                    float f = M2;
                    imageReceiver.g0(pm.M(z ? 6.0f : 8.0f), pm.M(4.0f), f, f);
                    imageReceiver.a0(c, "56_56_firstframe", lr3.f((TLRPC.Document) iqbVar, ave.U6, 0.3f, null), 0L, null, iqbVar, 1);
                }
                c();
                ws7.i(this);
            }
            s8d s8dVar = (s8d) obj;
            this.b = s8dVar.id;
            if (iif.B(s8dVar)) {
                str2 = rf6.M0(2131745795, null);
                nd0Var2.p = 0.8f;
                nd0Var2.f(12);
            } else if (iif.D(s8dVar)) {
                str2 = rf6.M0(2131745430, null);
                nd0Var2.p = 0.8f;
                nd0Var2.f(1);
            } else {
                nd0Var2.p(s8dVar);
                String k = iif.k(s8dVar, true);
                int indexOf = k.indexOf(32);
                k = indexOf >= 0 ? k.substring(0, indexOf) : k;
                m = tq5.m(zhf.w0, 1, s8dVar);
                String str6 = k;
                iqbVar2 = s8dVar;
                str2 = str6;
                iqbVar = iqbVar2;
                c = m;
            }
            iqbVar2 = null;
            m = null;
            iqbVar = iqbVar2;
            c = m;
        }
        nd0Var = nd0Var2;
        str = "premium";
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.h = imageReceiver2;
        imageReceiver2.o0(pm.M(16.0f));
        imageReceiver2.n0(this);
        imageReceiver2.g0(!z3 ? 0.0f : pm.M(4.0f), 0.0f, pm.M(!z ? 28.0f : 32.0f), pm.M(z ? 28.0f : 32.0f));
        if (pm.S1()) {
        }
        staticLayout = new StaticLayout(TextUtils.ellipsize(wx3.m(str2.replace('\n', ' '), textPaint.getFontMetricsInt(), false, null, 0), textPaint, E, TextUtils.TruncateAt.END), textPaint, 1000, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.n = staticLayout;
        if (staticLayout.getLineCount() > 0) {
        }
        if (z2) {
        }
        if (obj instanceof fwc) {
        }
        c();
        ws7.i(this);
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
        int i = ave.A6;
        wue wueVar = this.K;
        int q1 = ave.q1(0.05f, ave.u0(i, wueVar));
        int u0 = ave.u0(ave.Mi, wueVar);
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

    public rv2 getContact() {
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
        float M = pm.M(z3 ? 28.0f : 32.0f);
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, measuredWidth, M);
        int[] iArr = this.J;
        int i = iArr[6];
        float f6 = iArr[7] - i;
        float f7 = this.y;
        int argb = Color.argb(i + ((int) (f6 * f7)), iArr[0] + ((int) ((iArr[1] - r6) * f7)), iArr[2] + ((int) ((iArr[3] - r8) * f7)), iArr[4] + ((int) ((iArr[5] - r9) * f7)));
        Paint paint = Q;
        paint.setColor(argb);
        canvas.drawRoundRect(rectF, pm.M(z3 ? 14.0f : 16.0f), pm.M(z3 ? 14.0f : 16.0f), paint);
        if (this.y != 1.0f) {
            this.h.g(canvas);
        }
        if (this.y != 0.0f) {
            paint.setColor(this.r.b());
            paint.setAlpha((int) (this.y * 255.0f * (Color.alpha(r3) / 255.0f)));
            canvas.drawCircle(pm.M(z3 ? 14.0f : 16.0f), pm.M(z3 ? 14.0f : 16.0f), pm.M(z3 ? 14.0f : 16.0f), paint);
            canvas.save();
            canvas.rotate((1.0f - this.y) * 45.0f, pm.M(16.0f), pm.M(16.0f));
            int M2 = pm.M(z3 ? 9.0f : 11.0f);
            int M3 = pm.M(z3 ? 9.0f : 11.0f);
            int M4 = pm.M(z3 ? 19.0f : 21.0f);
            int M5 = pm.M(z3 ? 19.0f : 21.0f);
            Drawable drawable = this.e;
            drawable.setBounds(M2, M3, M4, M5);
            drawable.setAlpha((int) (this.y * 255.0f));
            drawable.draw(canvas);
            canvas.restore();
        }
        canvas.translate(this.x + pm.M((z3 ? 26 : 32) + 9), pm.M(z3 ? 6.0f : 8.0f));
        int i2 = ave.Ki;
        wue wueVar = this.K;
        P.setColor(en2.f(this.y, ave.u0(i2, wueVar), ave.u0(ave.D7, wueVar)));
        this.n.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(this.n.getText());
        if (this.H) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), rf6.M0(2131751521, null)));
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.L;
        setMeasuredDimension(pm.M((z ? 20 : 32) + 25) + this.w, pm.M(z ? 28.0f : 32.0f));
    }

    @Override // tue
    public final void updateColors() {
        try {
            nd0 nd0Var = this.r;
            if (nd0Var != null) {
                byte b = this.M;
                wue wueVar = this.K;
                if (b == 1) {
                    nd0Var.g(ave.u0(ave.zk, wueVar));
                } else if (b == 2) {
                    nd0Var.h(ave.u0(ave.N7, wueVar), ave.u0(ave.U7, wueVar));
                } else if (b == 3) {
                    nd0Var.g(ave.q1(0.7f, ave.u0(ave.j7, wueVar)));
                }
            }
            c();
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    public sg5(Context context, Object obj) {
        this(context, obj, null, false, null);
    }
}
