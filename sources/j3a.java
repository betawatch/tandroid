// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class j3a extends Dialog {
    public static final /* synthetic */ int P = 0;
    public ViewGroup E;
    public Drawable F;
    public rm0 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public boolean M;
    public boolean N;
    public ValueAnimator O;
    public final Context a;
    public final yxb b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final h55 h;
    public final tm0 n;
    public float r;
    public final s86 s;
    public final mwa w;
    public s06 x;
    public FrameLayout y;

    public j3a(Context context, yxb yxbVar) {
        super(context, R.style.TransparentDialog);
        this.K = 1.0f;
        this.L = 1.0f;
        this.N = false;
        this.a = context;
        this.b = yxbVar;
        s86 s86Var = new s86((byte) 18, context, this);
        this.s = s86Var;
        s86Var.setOnClickListener(new pu8(this, (byte) 15));
        mwa mwaVar = new mwa(context, null);
        this.w = mwaVar;
        mwaVar.setClipToPadding(false);
        s86Var.addView(mwaVar, h3f.e(-1, -1, rv7.D1));
        h55 h55Var = new h55();
        this.h = h55Var;
        tm0 tm0Var = new tm0(h55Var, h55Var, h55Var);
        this.n = tm0Var;
        tm0Var.h = new gtc(s86Var);
        tm0Var.i = s86Var;
        iv8 iv8Var = new iv8(this, (byte) 11);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(s86Var, iv8Var);
    }

    public static void d(qmc qmcVar) {
        bm.m2(new hp9(qmcVar, (byte) 3), 15.0f);
    }

    public final void a(Runnable runnable, boolean z) {
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r, z ? 1.0f : 0.0f);
        this.O = ofFloat;
        ofFloat.addUpdateListener(new e29(this, (byte) 19));
        this.O.addListener(new nx((Object) this, z, (Object) runnable, (byte) 11));
        this.O.setInterpolator(f73.h);
        this.O.setDuration(350L);
        this.O.start();
    }

    public final /* synthetic */ void b() {
        super.dismiss();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (this.N) {
            return;
        }
        this.N = true;
        a(new ln1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(s06 s06Var) {
        int i = cyb.y8;
        yxb yxbVar = this.b;
        s06Var.W(cyb.p1(0.06f, cyb.u0(i, yxbVar)));
        s06Var.T(this.n, q4e.k(yxbVar), false);
        this.x = s06Var;
        this.E = s06Var.H;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.E, h3f.c(-2.0f, -2));
        this.w.addView(this.y, h3f.c(-2.0f, -2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0150 A[EDGE_INSN: B:54:0x0150->B:55:0x0150 BREAK  A[LOOP:2: B:47:0x0124->B:51:0x014d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e1  */
    /* JADX WARN: Type inference failed for: r10v18, types: [android.graphics.Canvas] */
    /* JADX WARN: Type inference failed for: r3v15, types: [a03, android.graphics.Path, vc6] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v26, types: [android.text.StaticLayout] */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.text.Layout, android.text.StaticLayout] */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Type inference failed for: r6v5, types: [android.text.Layout] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r9v8, types: [android.graphics.Path, vc6] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(yd2 yd2Var, CharacterStyle characterStyle, SpannableString spannableString, boolean z) {
        float f;
        float f2;
        ArrayList arrayList;
        float f3;
        boolean z2;
        float f4;
        int i;
        int i2;
        ?? r6;
        int i3;
        int i4;
        RectF rectF;
        ?? r62;
        Layout layout;
        float f5;
        Bitmap bitmap;
        SpannableStringBuilder spannableStringBuilder;
        char c;
        cu9 cu9Var;
        qs9 qs9Var;
        ArrayList<xd2> pollButtons;
        int i5;
        int i6;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        StaticLayout descriptionlayout;
        CharacterStyle[] characterStyleArr;
        int i7;
        float f6;
        int i8;
        if (yd2Var == null) {
            return;
        }
        yd2Var.getCurrentMessagesGroup();
        ab7 messageObject = yd2Var.getMessageObject();
        int i9 = 0;
        boolean z3 = yd2Var.getExplanationLayout() != null && messageObject.L0;
        if (z3 && z) {
            f = yd2Var.getExplanationX();
            f2 = yd2Var.getExplanationY();
            arrayList = yd2Var.getExplanationLayout().f;
            f3 = yd2Var.getExplanationLayout().e;
        } else if (yd2Var.getCaptionLayout() != null) {
            f = yd2Var.getCaptionX();
            f2 = yd2Var.getCaptionY();
            arrayList = yd2Var.getCaptionLayout().f;
            f3 = yd2Var.getCaptionLayout().e;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            arrayList = null;
            f3 = 0.0f;
        }
        if (arrayList == null) {
            f = yd2Var.getTextX();
            f2 = yd2Var.getTextY() + yd2Var.cd;
            arrayList = messageObject.B2;
            f3 = messageObject.x2;
        }
        if (arrayList != null) {
            int i10 = 0;
            while (i10 < arrayList.size()) {
                xa7 xa7Var = (xa7) arrayList.get(i10);
                StaticLayout staticLayout3 = xa7Var.e;
                if (staticLayout3 == null || !(staticLayout3.getText() instanceof Spanned)) {
                    z2 = z3;
                } else {
                    z2 = z3;
                    CharacterStyle[] characterStyleArr2 = (CharacterStyle[]) ((Spanned) staticLayout3.getText()).getSpans(i9, staticLayout3.getText().length(), CharacterStyle.class);
                    if (characterStyleArr2 != null) {
                        for (int i11 = i9; i11 < characterStyleArr2.length; i11++) {
                            if (characterStyleArr2[i11] == characterStyle) {
                                i = ((Spanned) staticLayout3.getText()).getSpanStart(characterStyle);
                                i3 = ((Spanned) staticLayout3.getText()).getSpanEnd(characterStyle);
                                if (xa7Var.n()) {
                                    f6 = f;
                                    i8 = (int) Math.ceil(f3);
                                } else {
                                    f6 = f;
                                    i8 = 0;
                                }
                                f4 = f6 + i8;
                                f2 += xa7Var.r(arrayList, yd2Var.Ab) + xa7Var.f;
                                i2 = xa7Var.s;
                                r6 = staticLayout3;
                                if (r6 == 0 && yd2Var.getDescriptionlayout() != null && (descriptionlayout = yd2Var.getDescriptionlayout()) != null && (descriptionlayout.getText() instanceof Spanned) && (characterStyleArr = (CharacterStyle[]) ((Spanned) descriptionlayout.getText()).getSpans(0, descriptionlayout.getText().length(), CharacterStyle.class)) != null) {
                                    i7 = 0;
                                    while (true) {
                                        if (i7 >= characterStyleArr.length) {
                                            break;
                                        }
                                        if (characterStyleArr[i7] == characterStyle) {
                                            i = ((Spanned) descriptionlayout.getText()).getSpanStart(characterStyle);
                                            i3 = ((Spanned) descriptionlayout.getText()).getSpanEnd(characterStyle);
                                            f4 = yd2Var.getDescriptionLayoutX();
                                            f2 = yd2Var.getDescriptionLayoutY();
                                            i2 = descriptionlayout.getWidth();
                                            r6 = descriptionlayout;
                                            break;
                                        }
                                        i7++;
                                    }
                                }
                                if (r6 == 0 && ((messageObject.E4() || messageObject.U3()) && (pollButtons = yd2Var.getPollButtons()) != null)) {
                                    i5 = 0;
                                    r6 = r6;
                                    while (i5 < pollButtons.size()) {
                                        xd2 xd2Var = pollButtons.get(i5);
                                        StaticLayout staticLayout4 = xd2Var.p;
                                        int i12 = i;
                                        if (staticLayout4 != null && (staticLayout4.getText() instanceof Spanned)) {
                                            i6 = i2;
                                            staticLayout = r6;
                                            CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) ((Spanned) staticLayout4.getText()).getSpans(0, staticLayout4.getText().length(), CharacterStyle.class);
                                            if (characterStyleArr3 != null) {
                                                for (CharacterStyle characterStyle2 : characterStyleArr3) {
                                                    if (characterStyle2 == characterStyle) {
                                                        i = ((Spanned) staticLayout4.getText()).getSpanStart(characterStyle);
                                                        int spanEnd = ((Spanned) staticLayout4.getText()).getSpanEnd(characterStyle);
                                                        float f7 = xd2Var.m;
                                                        float f8 = xd2Var.n;
                                                        i3 = spanEnd;
                                                        i2 = staticLayout4.getWidth();
                                                        f2 = f8;
                                                        f4 = f7;
                                                        staticLayout2 = staticLayout4;
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            i6 = i2;
                                            staticLayout = r6;
                                        }
                                        i = i12;
                                        staticLayout2 = staticLayout;
                                        i2 = i6;
                                        i5++;
                                        r6 = staticLayout2;
                                    }
                                }
                                if (r6 == 0 && messageObject != null && (cu9Var = messageObject.y2) != null) {
                                    ArrayList arrayList2 = cu9Var.g;
                                    if (characterStyle != null) {
                                        qs9Var = new qs9();
                                        int i13 = 0;
                                        for (int i14 = 0; i14 < arrayList2.size(); i14++) {
                                            ys9 ys9Var = (ys9) arrayList2.get(i14);
                                            if (ys9Var.T()) {
                                                if (ys9Var.v(characterStyle, i13, qs9Var)) {
                                                    break;
                                                } else {
                                                    i13 = ys9Var.J() + i13;
                                                }
                                            }
                                        }
                                    }
                                    qs9Var = null;
                                    if (qs9Var != null) {
                                        r6 = qs9Var.a;
                                        i = qs9Var.b;
                                        i3 = qs9Var.c;
                                        i2 = qs9Var.d;
                                        f4 = yd2Var.getTextX() + qs9Var.e;
                                        f2 = yd2Var.getTextY() + qs9Var.f;
                                    }
                                }
                                int i15 = i;
                                if (r6 != 0 && z2 && !z) {
                                    f(yd2Var, characterStyle, spannableString, true);
                                    return;
                                }
                                if (r6 != 0) {
                                    return;
                                }
                                if (spannableString != null) {
                                    int lineForOffset = r6.getLineForOffset(i15);
                                    f2 += r6.getLineTop(lineForOffset);
                                    float primaryHorizontal = r6.getPrimaryHorizontal(i15);
                                    float lineWidth = r6.getLineWidth(lineForOffset);
                                    ?? vc6Var = new vc6(true);
                                    vc6Var.d(r6, i15, 0.0f);
                                    r6.getSelectionPath(i15, i3, vc6Var);
                                    RectF rectF2 = new RectF();
                                    vc6Var.computeBounds(rectF2, true);
                                    StaticLayout k5 = ab7.k5(spannableString, r6.getPaint(), r6.getWidth(), 0.0f, false);
                                    i4 = spannableString.length();
                                    float width = k5.getWidth();
                                    float f9 = 0.0f;
                                    for (int i16 = 0; i16 < k5.getLineCount(); i16++) {
                                        width = Math.min(width, k5.getLineLeft(i16));
                                        f9 = Math.max(f9, k5.getLineRight(i16));
                                    }
                                    f4 += Math.max(0.0f, Math.min(primaryHorizontal, lineWidth - Math.max(0.0f, f9 - width)));
                                    rectF = rectF2;
                                    i15 = 0;
                                    r62 = k5;
                                } else {
                                    i4 = i3;
                                    rectF = null;
                                    r62 = r6;
                                }
                                float f10 = f2;
                                float f11 = f4;
                                Paint paint = new Paint(1);
                                paint.setColor(cyb.u0(messageObject.Q3() ? cyb.lb : cyb.la, this.b));
                                paint.setPathEffect(new CornerPathEffect(bm.M(5.0f)));
                                ?? vc6Var2 = new vc6(true);
                                vc6Var2.c = true;
                                vc6Var2.d(r62, i15, 0.0f);
                                r62.getSelectionPath(i15, i4, vc6Var2);
                                vc6Var2.a();
                                RectF rectF3 = new RectF();
                                vc6Var2.computeBounds(rectF3, true);
                                int width2 = (int) (rectF3.width() + bm.M(5.0f));
                                if (!yd2Var.K0() || width2 <= 0) {
                                    layout = r62;
                                    f5 = 0.0f;
                                } else {
                                    f5 = 0.0f;
                                    if (rectF3.height() > 0.0f) {
                                        Bitmap createBitmap = Bitmap.createBitmap(width2, (int) rectF3.height(), Bitmap.Config.ALPHA_8);
                                        ?? canvas = new Canvas(createBitmap);
                                        layout = r62;
                                        Paint paint2 = new Paint(1);
                                        paint2.setColor(-1);
                                        canvas.drawRect(0.0f, 0.0f, width2, rectF3.height(), paint2);
                                        Paint paint3 = new Paint(1);
                                        paint3.setColor(-1);
                                        paint3.setPathEffect(new CornerPathEffect(bm.M(5.0f)));
                                        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                        canvas.translate(-rectF3.left, -rectF3.top);
                                        canvas.drawPath(vc6Var2, paint3);
                                        bitmap = createBitmap;
                                        Paint paint4 = new Paint(3);
                                        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                                        yd2Var.K3();
                                        TextPaint textPaint = new TextPaint(layout.getPaint());
                                        textPaint.set(layout.getPaint());
                                        Bitmap bitmap2 = bitmap;
                                        spannableStringBuilder = new SpannableStringBuilder(bn.cloneSpans(layout.getText(), -1, textPaint.getFontMetricsInt()));
                                        if (i15 <= 0) {
                                            c = 0;
                                            spannableStringBuilder.setSpan(new ForegroundColorSpan(0), 0, i15, 33);
                                        } else {
                                            c = 0;
                                        }
                                        if (i4 < spannableStringBuilder.length()) {
                                            spannableStringBuilder.setSpan(new ForegroundColorSpan(c), i4, spannableStringBuilder.length(), 33);
                                        }
                                        StaticLayout k52 = ab7.k5(spannableStringBuilder, textPaint, i2, messageObject.R1 < 4 ? -1.0f : f5, c);
                                        int[] iArr = new int[2];
                                        yd2Var.getLocationOnScreen(iArr);
                                        this.F = new i3a(vc6Var2, new int[]{iArr[c] + ((int) f11), iArr[1] + ((int) f10)}, yd2Var, iArr, bitmap2, rectF3, paint4, paint, k52);
                                        int M = (int) ((bm.M(5.0f) / 2.0f) + iArr[c] + f11 + rectF3.left);
                                        int i17 = (int) (iArr[1] + f10 + rectF3.top);
                                        this.F.setBounds(M, i17, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i17);
                                        if (spannableString == null) {
                                            float f12 = M;
                                            float width3 = rectF3.width() + f12;
                                            Point point = bm.q;
                                            if (width3 > point.x - bm.M(8.0f)) {
                                                this.I -= (rectF3.width() + f12) - (point.x - bm.M(8.0f));
                                            }
                                            float f13 = i17;
                                            if (rectF3.height() + f13 > ((point.y - bm.m) - bm.n) - bm.M(8.0f)) {
                                                this.J -= (rectF3.height() + f13) - (((point.y - bm.m) - bm.n) - bm.M(8.0f));
                                            }
                                            if (rectF != null) {
                                                this.K = rectF.width() / rectF3.width();
                                                this.L = rectF.height() / rectF3.height();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    layout = r62;
                                }
                                bitmap = null;
                                Paint paint42 = new Paint(3);
                                paint42.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                                yd2Var.K3();
                                TextPaint textPaint2 = new TextPaint(layout.getPaint());
                                textPaint2.set(layout.getPaint());
                                Bitmap bitmap22 = bitmap;
                                spannableStringBuilder = new SpannableStringBuilder(bn.cloneSpans(layout.getText(), -1, textPaint2.getFontMetricsInt()));
                                if (i15 <= 0) {
                                }
                                if (i4 < spannableStringBuilder.length()) {
                                }
                                StaticLayout k522 = ab7.k5(spannableStringBuilder, textPaint2, i2, messageObject.R1 < 4 ? -1.0f : f5, c);
                                int[] iArr2 = new int[2];
                                yd2Var.getLocationOnScreen(iArr2);
                                this.F = new i3a(vc6Var2, new int[]{iArr2[c] + ((int) f11), iArr2[1] + ((int) f10)}, yd2Var, iArr2, bitmap22, rectF3, paint42, paint, k522);
                                int M2 = (int) ((bm.M(5.0f) / 2.0f) + iArr2[c] + f11 + rectF3.left);
                                int i172 = (int) (iArr2[1] + f10 + rectF3.top);
                                this.F.setBounds(M2, i172, ((int) rectF3.width()) + M2, ((int) rectF3.height()) + i172);
                                if (spannableString == null) {
                                }
                            }
                        }
                    }
                }
                i10++;
                f = f;
                z3 = z2;
                i9 = 0;
            }
        }
        z2 = z3;
        f4 = f;
        i = 0;
        i2 = 0;
        r6 = 0;
        i3 = 0;
        if (r6 == 0) {
            i7 = 0;
            while (true) {
                if (i7 >= characterStyleArr.length) {
                }
                i7++;
            }
        }
        if (r6 == 0) {
            i5 = 0;
            r6 = r6;
            while (i5 < pollButtons.size()) {
            }
        }
        if (r6 == 0) {
            ArrayList arrayList22 = cu9Var.g;
            if (characterStyle != null) {
            }
            qs9Var = null;
            if (qs9Var != null) {
            }
        }
        int i152 = i;
        if (r6 != 0) {
        }
        if (r6 != 0) {
        }
    }

    @Override // android.app.Dialog
    public final boolean isShowing() {
        return !this.N;
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        s86 s86Var = this.s;
        setContentView(s86Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = rv7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        bm.m(attributes);
        window.setAttributes(attributes);
        s86Var.setSystemUiVisibility(256);
        bm.m3(s86Var, !cyb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (bm.N1(getContext())) {
            super.show();
            d(new fr8(this, (byte) 16));
            a(null, true);
        }
    }
}
