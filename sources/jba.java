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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jba extends Dialog {
    public static final /* synthetic */ int S = 0;
    public ViewGroup H;
    public Drawable I;
    public eo0 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public boolean P;
    public boolean Q;
    public ValueAnimator R;
    public final Context a;
    public final bqd b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final za5 h;
    public final go0 n;
    public float r;
    public final ye6 s;
    public final c5b w;
    public w66 x;
    public FrameLayout y;

    public jba(Context context, bqd bqdVar) {
        super(context, R.style.TransparentDialog);
        this.N = 1.0f;
        this.O = 1.0f;
        this.Q = false;
        this.a = context;
        this.b = bqdVar;
        byte b = 18;
        ye6 ye6Var = new ye6(b, context, this);
        this.s = ye6Var;
        ye6Var.setOnClickListener(new py8(this, b));
        c5b c5bVar = new c5b(context, null);
        this.w = c5bVar;
        c5bVar.setClipToPadding(false);
        ye6Var.addView(c5bVar, hyg.e(-1, -1, q28.D1));
        za5 za5Var = new za5();
        this.h = za5Var;
        go0 go0Var = new go0(za5Var, za5Var, za5Var);
        this.n = go0Var;
        go0Var.h = new tne(ye6Var);
        go0Var.i = ye6Var;
        d79 d79Var = new d79(this, (byte) 11);
        WeakHashMap weakHashMap = dme.a;
        vle.i(ye6Var, d79Var);
    }

    public static void d(xfe xfeVar) {
        an.n2(new sw9(xfeVar, (byte) 3), 15.0f);
    }

    public final void a(Runnable runnable, boolean z) {
        ValueAnimator valueAnimator = this.R;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r, z ? 1.0f : 0.0f);
        this.R = ofFloat;
        ofFloat.addUpdateListener(new e69(this, (byte) 22));
        this.R.addListener(new oy((Object) this, z, (Object) runnable, (byte) 11));
        this.R.setInterpolator(c93.h);
        this.R.setDuration(350L);
        this.R.start();
    }

    public final /* synthetic */ void b() {
        super.dismiss();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (this.Q) {
            return;
        }
        this.Q = true;
        a(new yo1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(w66 w66Var) {
        int i = fqd.y8;
        bqd bqdVar = this.b;
        w66Var.W(fqd.q1(0.06f, fqd.u0(i, bqdVar)));
        w66Var.T(this.n, d0g.k(bqdVar), false);
        this.x = w66Var;
        this.H = w66Var.H;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.H, hyg.c(-2.0f, -2));
        this.w.addView(this.y, hyg.c(-2.0f, -2));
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
    /* JADX WARN: Type inference failed for: r3v15, types: [android.graphics.Path, dj6, y13] */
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
    /* JADX WARN: Type inference failed for: r9v8, types: [android.graphics.Path, dj6] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(vf2 vf2Var, CharacterStyle characterStyle, SpannableString spannableString, boolean z) {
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
        n1a n1aVar;
        b0a b0aVar;
        ArrayList<tf2> pollButtons;
        int i5;
        int i6;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        StaticLayout descriptionlayout;
        CharacterStyle[] characterStyleArr;
        int i7;
        float f6;
        int i8;
        if (vf2Var == null) {
            return;
        }
        vf2Var.getCurrentMessagesGroup();
        hh7 messageObject = vf2Var.getMessageObject();
        int i9 = 0;
        boolean z3 = vf2Var.getExplanationLayout() != null && messageObject.L0;
        if (z3 && z) {
            f = vf2Var.getExplanationX();
            f2 = vf2Var.getExplanationY();
            arrayList = vf2Var.getExplanationLayout().f;
            f3 = vf2Var.getExplanationLayout().e;
        } else if (vf2Var.getCaptionLayout() != null) {
            f = vf2Var.getCaptionX();
            f2 = vf2Var.getCaptionY();
            arrayList = vf2Var.getCaptionLayout().f;
            f3 = vf2Var.getCaptionLayout().e;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            arrayList = null;
            f3 = 0.0f;
        }
        if (arrayList == null) {
            f = vf2Var.getTextX();
            f2 = vf2Var.getTextY() + vf2Var.sd;
            arrayList = messageObject.C2;
            f3 = messageObject.y2;
        }
        if (arrayList != null) {
            int i10 = 0;
            while (i10 < arrayList.size()) {
                eh7 eh7Var = (eh7) arrayList.get(i10);
                StaticLayout staticLayout3 = eh7Var.e;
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
                                if (eh7Var.n()) {
                                    f6 = f;
                                    i8 = (int) Math.ceil(f3);
                                } else {
                                    f6 = f;
                                    i8 = 0;
                                }
                                f4 = f6 + i8;
                                f2 += eh7Var.r(arrayList, vf2Var.Hb) + eh7Var.f;
                                i2 = eh7Var.s;
                                r6 = staticLayout3;
                                if (r6 == 0 && vf2Var.getDescriptionlayout() != null && (descriptionlayout = vf2Var.getDescriptionlayout()) != null && (descriptionlayout.getText() instanceof Spanned) && (characterStyleArr = (CharacterStyle[]) ((Spanned) descriptionlayout.getText()).getSpans(0, descriptionlayout.getText().length(), CharacterStyle.class)) != null) {
                                    i7 = 0;
                                    while (true) {
                                        if (i7 >= characterStyleArr.length) {
                                            break;
                                        }
                                        if (characterStyleArr[i7] == characterStyle) {
                                            i = ((Spanned) descriptionlayout.getText()).getSpanStart(characterStyle);
                                            i3 = ((Spanned) descriptionlayout.getText()).getSpanEnd(characterStyle);
                                            f4 = vf2Var.getDescriptionLayoutX();
                                            f2 = vf2Var.getDescriptionLayoutY();
                                            i2 = descriptionlayout.getWidth();
                                            r6 = descriptionlayout;
                                            break;
                                        }
                                        i7++;
                                    }
                                }
                                if (r6 == 0 && ((messageObject.O4() || messageObject.e4()) && (pollButtons = vf2Var.getPollButtons()) != null)) {
                                    i5 = 0;
                                    r6 = r6;
                                    while (i5 < pollButtons.size()) {
                                        tf2 tf2Var = pollButtons.get(i5);
                                        StaticLayout staticLayout4 = tf2Var.p;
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
                                                        float f7 = tf2Var.m;
                                                        float f8 = tf2Var.n;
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
                                if (r6 == 0 && messageObject != null && (n1aVar = messageObject.z2) != null) {
                                    ArrayList arrayList2 = n1aVar.g;
                                    if (characterStyle != null) {
                                        b0aVar = new b0a();
                                        int i13 = 0;
                                        for (int i14 = 0; i14 < arrayList2.size(); i14++) {
                                            j0a j0aVar = (j0a) arrayList2.get(i14);
                                            if (j0aVar.T()) {
                                                if (j0aVar.v(characterStyle, i13, b0aVar)) {
                                                    break;
                                                } else {
                                                    i13 = j0aVar.J() + i13;
                                                }
                                            }
                                        }
                                    }
                                    b0aVar = null;
                                    if (b0aVar != null) {
                                        r6 = b0aVar.a;
                                        i = b0aVar.b;
                                        i3 = b0aVar.c;
                                        i2 = b0aVar.d;
                                        f4 = vf2Var.getTextX() + b0aVar.e;
                                        f2 = vf2Var.getTextY() + b0aVar.f;
                                    }
                                }
                                int i15 = i;
                                if (r6 != 0 && z2 && !z) {
                                    f(vf2Var, characterStyle, spannableString, true);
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
                                    ?? dj6Var = new dj6(true);
                                    dj6Var.d(r6, i15, 0.0f);
                                    r6.getSelectionPath(i15, i3, dj6Var);
                                    RectF rectF2 = new RectF();
                                    dj6Var.computeBounds(rectF2, true);
                                    StaticLayout u5 = hh7.u5(spannableString, r6.getPaint(), r6.getWidth(), 0.0f, false);
                                    i4 = spannableString.length();
                                    float width = u5.getWidth();
                                    float f9 = 0.0f;
                                    for (int i16 = 0; i16 < u5.getLineCount(); i16++) {
                                        width = Math.min(width, u5.getLineLeft(i16));
                                        f9 = Math.max(f9, u5.getLineRight(i16));
                                    }
                                    f4 += Math.max(0.0f, Math.min(primaryHorizontal, lineWidth - Math.max(0.0f, f9 - width)));
                                    rectF = rectF2;
                                    i15 = 0;
                                    r62 = u5;
                                } else {
                                    i4 = i3;
                                    rectF = null;
                                    r62 = r6;
                                }
                                float f10 = f2;
                                float f11 = f4;
                                Paint paint = new Paint(1);
                                paint.setColor(fqd.u0(messageObject.a4() ? fqd.lb : fqd.la, this.b));
                                paint.setPathEffect(new CornerPathEffect(an.M(5.0f)));
                                ?? dj6Var2 = new dj6(true);
                                dj6Var2.c = true;
                                dj6Var2.d(r62, i15, 0.0f);
                                r62.getSelectionPath(i15, i4, dj6Var2);
                                dj6Var2.a();
                                RectF rectF3 = new RectF();
                                dj6Var2.computeBounds(rectF3, true);
                                int width2 = (int) (rectF3.width() + an.M(5.0f));
                                if (!vf2Var.M0() || width2 <= 0) {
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
                                        paint3.setPathEffect(new CornerPathEffect(an.M(5.0f)));
                                        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                        canvas.translate(-rectF3.left, -rectF3.top);
                                        canvas.drawPath(dj6Var2, paint3);
                                        bitmap = createBitmap;
                                        Paint paint4 = new Paint(3);
                                        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                                        vf2Var.W3();
                                        TextPaint textPaint = new TextPaint(layout.getPaint());
                                        textPaint.set(layout.getPaint());
                                        Bitmap bitmap2 = bitmap;
                                        spannableStringBuilder = new SpannableStringBuilder(ao.cloneSpans(layout.getText(), -1, textPaint.getFontMetricsInt()));
                                        if (i15 <= 0) {
                                            c = 0;
                                            spannableStringBuilder.setSpan(new ForegroundColorSpan(0), 0, i15, 33);
                                        } else {
                                            c = 0;
                                        }
                                        if (i4 < spannableStringBuilder.length()) {
                                            spannableStringBuilder.setSpan(new ForegroundColorSpan(c), i4, spannableStringBuilder.length(), 33);
                                        }
                                        StaticLayout u52 = hh7.u5(spannableStringBuilder, textPaint, i2, messageObject.R1 < 4 ? -1.0f : f5, c);
                                        int[] iArr = new int[2];
                                        vf2Var.getLocationOnScreen(iArr);
                                        this.I = new iba(dj6Var2, new int[]{iArr[c] + ((int) f11), iArr[1] + ((int) f10)}, vf2Var, iArr, bitmap2, rectF3, paint4, paint, u52);
                                        int M = (int) ((an.M(5.0f) / 2.0f) + iArr[c] + f11 + rectF3.left);
                                        int i17 = (int) (iArr[1] + f10 + rectF3.top);
                                        this.I.setBounds(M, i17, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i17);
                                        if (spannableString == null) {
                                            float f12 = M;
                                            float width3 = rectF3.width() + f12;
                                            Point point = an.q;
                                            if (width3 > point.x - an.M(8.0f)) {
                                                this.L -= (rectF3.width() + f12) - (point.x - an.M(8.0f));
                                            }
                                            float f13 = i17;
                                            if (rectF3.height() + f13 > ((point.y - an.m) - an.n) - an.M(8.0f)) {
                                                this.M -= (rectF3.height() + f13) - (((point.y - an.m) - an.n) - an.M(8.0f));
                                            }
                                            if (rectF != null) {
                                                this.N = rectF.width() / rectF3.width();
                                                this.O = rectF.height() / rectF3.height();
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
                                vf2Var.W3();
                                TextPaint textPaint2 = new TextPaint(layout.getPaint());
                                textPaint2.set(layout.getPaint());
                                Bitmap bitmap22 = bitmap;
                                spannableStringBuilder = new SpannableStringBuilder(ao.cloneSpans(layout.getText(), -1, textPaint2.getFontMetricsInt()));
                                if (i15 <= 0) {
                                }
                                if (i4 < spannableStringBuilder.length()) {
                                }
                                StaticLayout u522 = hh7.u5(spannableStringBuilder, textPaint2, i2, messageObject.R1 < 4 ? -1.0f : f5, c);
                                int[] iArr2 = new int[2];
                                vf2Var.getLocationOnScreen(iArr2);
                                this.I = new iba(dj6Var2, new int[]{iArr2[c] + ((int) f11), iArr2[1] + ((int) f10)}, vf2Var, iArr2, bitmap22, rectF3, paint42, paint, u522);
                                int M2 = (int) ((an.M(5.0f) / 2.0f) + iArr2[c] + f11 + rectF3.left);
                                int i172 = (int) (iArr2[1] + f10 + rectF3.top);
                                this.I.setBounds(M2, i172, ((int) rectF3.width()) + M2, ((int) rectF3.height()) + i172);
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
            ArrayList arrayList22 = n1aVar.g;
            if (characterStyle != null) {
            }
            b0aVar = null;
            if (b0aVar != null) {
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
        return !this.Q;
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ye6 ye6Var = this.s;
        setContentView(ye6Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = q28.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        an.m(attributes);
        window.setAttributes(attributes);
        ye6Var.setSystemUiVisibility(256);
        an.o3(ye6Var, !fqd.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (an.O1(getContext())) {
            super.show();
            d(new hy8(this, (byte) 16));
            a(null, true);
        }
    }
}
