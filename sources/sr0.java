// default package

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class sr0 extends View {
    public int H;
    public final ImageReceiver I;
    public boolean J;
    public boolean K;
    public final int L;
    public boolean M;
    public final rq9 N;
    public int O;
    public Paint P;
    public Paint Q;
    public StaticLayout a;
    public String b;
    public String c;
    public String d;
    public int e;
    public int f;
    public int h;
    public int n;
    public ba6 r;
    public final x96 s;
    public qr0 w;
    public final int x;
    public final wue y;

    public sr0(int i, wue wueVar, Context context) {
        super(context);
        this.s = new x96(this);
        this.L = pm.M(4.0f);
        this.x = i;
        this.y = wueVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.N0 = true;
        imageReceiver.E0 = true;
        imageReceiver.v1 = (short) 300;
        int u0 = ave.u0(ave.c6, wueVar);
        int i2 = oia.U0;
        this.O = i2;
        rq9 W = ave.W(u0, i2, i2);
        this.N = W;
        W.setCallback(this);
    }

    public final void a() {
        if (this.r != null) {
            this.r = null;
        }
        this.s.e(true);
        invalidate();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:18|(1:128)(1:25)|(1:127)(1:28)|29|(1:126)(1:32)|33|(2:35|(3:37|(1:39)|40))(1:(2:99|(15:101|(1:103)(2:109|(16:111|(4:113|(3:115|(2:117|118)(1:120)|119)|121|122)(1:125)|123|124|105|(1:107)|108|42|43|44|(1:46)(1:95)|47|48|(9:50|(1:52)(7:76|(1:78)|79|(4:82|(2:84|85)(1:87)|86|80)|88|89|(1:91))|53|54|55|(1:57)(1:73)|58|(2:59|(1:61)(1:62))|(1:71))(2:92|(1:94))|66|(2:68|69)(1:70)))|104|105|(0)|108|42|43|44|(0)(0)|47|48|(0)(0)|66|(0)(0))))|41|42|43|44|(0)(0)|47|48|(0)(0)|66|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0180, code lost:
    
        r0 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019a  */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4 */
    /* JADX WARN: Type inference failed for: r27v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(boolean z, long j, String str, TLObject tLObject, qlb qlbVar, String str2) {
        float f;
        BitmapDrawable bitmapDrawable;
        float f2;
        boolean z2;
        boolean z3;
        int min;
        boolean z4;
        int i;
        boolean z5 = tLObject != null;
        boolean isEmpty = TextUtils.isEmpty(str);
        if ((str == null || str.length() == 0) && TextUtils.isEmpty(str2) && !z5) {
            setVisibility(8);
            return;
        }
        String str3 = str == null ? "" : str;
        if (str3.equals(this.b) && TextUtils.equals(this.c, str2) && this.J == z5) {
            return;
        }
        boolean z6 = TextUtils.isEmpty(str3) && tLObject == null && !TextUtils.isEmpty(str2) && j != 0;
        boolean z7 = z5 || z6;
        this.J = z7;
        this.K = !isEmpty || z6;
        float f3 = 4.0f;
        ImageReceiver imageReceiver = this.I;
        if (z6) {
            if (!Objects.equals(this.d, "setup")) {
                this.d = "setup";
                imageReceiver.e0(new qj2(new rr0(getContext())));
                int M = pm.M(oia.U0) - pm.M(2.0f);
                int M2 = pm.M(4.0f);
                if (!this.K) {
                    M2 = M;
                }
                imageReceiver.p0(M, M, M2, M2);
            }
        } else if (z7) {
            String o = nf4.o(qlbVar);
            if (!Objects.equals(this.d, o)) {
                this.d = o;
                if (tLObject instanceof TLRPC.TL_photo) {
                    TLRPC.Photo photo = (TLRPC.Photo) tLObject;
                    imageReceiver.b0(tq5.j(le4.y(photo.sizes, 400, false, null, false), photo), "400_400", null, "jpg", qlbVar, 0);
                } else if (tLObject instanceof TLRPC.Document) {
                    TLRPC.Document document = (TLRPC.Document) tLObject;
                    TLRPC.PhotoSize y = le4.y(document.thumbs, 400, false, null, false);
                    if (oia.o() != 0) {
                        ArrayList<TLRPC.PhotoSize> arrayList = document.thumbs;
                        int size = arrayList.size();
                        f = 2.0f;
                        BitmapDrawable bitmapDrawable2 = null;
                        int i2 = 0;
                        while (i2 < size) {
                            TLRPC.PhotoSize photoSize = arrayList.get(i2);
                            i2++;
                            float f4 = f3;
                            TLRPC.PhotoSize photoSize2 = photoSize;
                            if (photoSize2 instanceof TLRPC.TL_photoStrippedSize) {
                                bitmapDrawable2 = new BitmapDrawable(getResources(), sq5.B("b", photoSize2.bytes));
                            }
                            f3 = f4;
                        }
                        bitmapDrawable = bitmapDrawable2;
                    } else {
                        f = 2.0f;
                        bitmapDrawable = null;
                    }
                    f2 = f3;
                    z2 = true;
                    imageReceiver.W(tq5.c(document), "g", tq5.b(z77.N0(document), document), null, tq5.d(y, document), "86_86_b", bitmapDrawable, document.size, "mp4", qlbVar, 0);
                    int M3 = pm.M(oia.U0) - pm.M(f);
                    int M4 = pm.M(f2);
                    if (!this.K) {
                        M4 = M3;
                    }
                    imageReceiver.p0(M3, M3, M4, M4);
                    z3 = z2;
                    String str4 = pm.U.matcher(str3).replaceAll("\u200c");
                    this.b = str4;
                    this.c = str2;
                    setVisibility(0);
                    if (pm.S1()) {
                        min = pm.S0();
                    } else {
                        Point point = pm.q;
                        min = Math.min(point.x, point.y);
                    }
                    int i3 = (int) (min * 0.7f);
                    if (this.K) {
                        String[] split = str3.split("\n");
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        if (z6) {
                            Object[] objArr = new Object[2];
                            objArr[0] = nth.k(this.x, j);
                            objArr[z3] = str2;
                            zo6.v(null, null, 2131748297, objArr, spannableStringBuilder);
                            z4 = false;
                        } else {
                            String M0 = rf6.M0(2131753015, null);
                            if (z) {
                                spannableStringBuilder.append((CharSequence) M0);
                                spannableStringBuilder.append((CharSequence) "\n\n");
                            }
                            for (int i4 = 0; i4 < split.length; i4++) {
                                spannableStringBuilder.append((CharSequence) split[i4].trim());
                                if (i4 != split.length - 1) {
                                    spannableStringBuilder.append((CharSequence) "\n");
                                }
                            }
                            z4 = false;
                            z77.d(spannableStringBuilder, false);
                            if (z) {
                                spannableStringBuilder.setSpan(new xef(pm.o()), 0, M0.length(), 33);
                            }
                        }
                        wx3.l(spannableStringBuilder, ave.i2.getFontMetricsInt(), z4);
                        try {
                            StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, ave.i2, i3 - (this.J ? pm.M(5.0f) : 0), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            this.a = staticLayout;
                            int i5 = 0;
                            this.e = 0;
                            this.f = staticLayout.getHeight() + pm.M(22.0f);
                            int lineCount = this.a.getLineCount();
                            while (true) {
                                i = this.e;
                                if (i5 >= lineCount) {
                                    break;
                                }
                                this.e = (int) Math.ceil(Math.max(i, this.a.getLineWidth(i5) + this.a.getLineLeft(i5)));
                                i5++;
                            }
                            if (i > i3 || this.J) {
                                this.e = i3;
                            }
                        } catch (Exception e) {
                            qe4.g(e, z3);
                        }
                    } else if (this.J) {
                        this.e = i3;
                    }
                    int M5 = pm.M(22.0f) + this.e;
                    this.e = M5;
                    if (this.J) {
                        int i6 = this.f;
                        int i7 = (int) (M5 * 0.5625d);
                        this.H = i7;
                        this.f = dd8.v(f2, i7, i6);
                        return;
                    }
                    return;
                }
                f = 2.0f;
                f2 = 4.0f;
                z2 = true;
                int M32 = pm.M(oia.U0) - pm.M(f);
                int M42 = pm.M(f2);
                if (!this.K) {
                }
                imageReceiver.p0(M32, M32, M42, M42);
                z3 = z2;
                String str42 = pm.U.matcher(str3).replaceAll("\u200c");
                this.b = str42;
                this.c = str2;
                setVisibility(0);
                if (pm.S1()) {
                }
                int i32 = (int) (min * 0.7f);
                if (this.K) {
                }
                int M52 = pm.M(22.0f) + this.e;
                this.e = M52;
                if (this.J) {
                }
            }
        }
        f2 = 4.0f;
        z3 = 1;
        String str422 = pm.U.matcher(str3).replaceAll("\u200c");
        this.b = str422;
        this.c = str2;
        setVisibility(0);
        if (pm.S1()) {
        }
        int i322 = (int) (min * 0.7f);
        if (this.K) {
        }
        int M522 = pm.M(22.0f) + this.e;
        this.e = M522;
        if (this.J) {
        }
    }

    public int getSideMenuWidth() {
        return 0;
    }

    public CharSequence getText() {
        StaticLayout staticLayout = this.a;
        if (staticLayout == null) {
            return null;
        }
        return staticLayout.getText();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.I.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(getSideMenuWidth() / 2.0f, 0.0f);
        int width = (getWidth() - this.e) / 2;
        int M = pm.M(2.0f) + this.H;
        Drawable k = ave.k3.k();
        if (k != null) {
            k.setBounds(width, M, this.e + width, this.f + M);
            k.draw(canvas);
        }
        Point point = pm.q;
        int i = point.x;
        int i2 = point.y;
        if (getParent() instanceof View) {
            View view = (View) getParent();
            i = view.getMeasuredWidth();
            i2 = view.getMeasuredHeight();
        }
        wue wueVar = this.y;
        Drawable drawable = wueVar != null ? wueVar.getDrawable("drawableMsgInMedia") : null;
        if (drawable == null) {
            drawable = ave.R0("drawableMsgInMedia");
        }
        c77 c77Var = (c77) drawable;
        c77Var.o((int) getY(), i, i2);
        c77Var.setBounds(width, 0, this.e + width, this.f);
        if (ave.h1(wueVar)) {
            int i3 = this.f;
            if (this.P == null) {
                this.P = new Paint(1);
                Paint paint = new Paint(1);
                this.Q = paint;
                paint.setStyle(Paint.Style.STROKE);
            }
            this.P.setColor(en2.l(ave.u0(ave.ya, wueVar), ave.u0(ave.oa, wueVar)));
            this.Q.setColor(ave.u0(ave.qa, wueVar));
            this.Q.setStrokeWidth(pm.O(0.6f));
            float M2 = pm.M(oia.U0);
            float strokeWidth = this.Q.getStrokeWidth() / 2.0f;
            RectF rectF = pm.P;
            rectF.set(width + strokeWidth, strokeWidth, (this.e + width) - strokeWidth, i3 - strokeWidth);
            canvas.drawRoundRect(rectF, M2, M2, this.P);
        } else {
            c77Var.draw(canvas);
        }
        rq9 rq9Var = this.N;
        if (rq9Var != null) {
            int i4 = this.O;
            int i5 = oia.U0;
            if (i4 != i5) {
                this.O = i5;
                ave.F1(rq9Var, i5, i5);
            }
            rq9Var.setBounds(pm.M(2.0f) + width, pm.M(2.0f), (this.e + width) - pm.M(2.0f), this.f - pm.M(2.0f));
            rq9Var.draw(canvas);
        }
        int i6 = this.L;
        float f = width + i6;
        float f2 = i6;
        float f3 = this.e - (i6 << 1);
        float f4 = this.H - i6;
        ImageReceiver imageReceiver = this.I;
        imageReceiver.g0(f, f2, f3, f4);
        imageReceiver.g(canvas);
        ave.i2.setColor(ave.u0(ave.Pc, wueVar));
        ave.i2.linkColor = ave.u0(ave.Rc, wueVar);
        canvas.save();
        int M3 = pm.M(this.J ? 14.0f : 11.0f) + width;
        this.h = M3;
        float f5 = M3;
        int M4 = pm.M(11.0f) + M;
        this.n = M4;
        canvas.translate(f5, M4);
        if (this.s.g(canvas)) {
            invalidate();
        }
        StaticLayout staticLayout = this.a;
        if (staticLayout != null) {
            staticLayout.draw(canvas);
        }
        canvas.restore();
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StaticLayout staticLayout = this.a;
        if (staticLayout != null) {
            accessibilityNodeInfo.setText(staticLayout.getText());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), pm.M(8.0f) + this.f);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        rq9 rq9Var;
        qr0 qr0Var;
        boolean z2;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (this.a != null) {
            if (motionEvent.getAction() == 0 || (this.r != null && motionEvent.getAction() == 1)) {
                if (motionEvent.getAction() == 0) {
                    a();
                    try {
                        int i = (int) (y - this.n);
                        int lineForVertical = this.a.getLineForVertical(i);
                        float f = (int) (x - this.h);
                        int offsetForHorizontal = this.a.getOffsetForHorizontal(lineForVertical, f);
                        float lineLeft = this.a.getLineLeft(lineForVertical);
                        if (lineLeft > f || lineLeft + this.a.getLineWidth(lineForVertical) < f) {
                            a();
                        } else {
                            Spannable spannable = (Spannable) this.a.getText();
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (clickableSpanArr.length != 0) {
                                a();
                                this.r = new ba6(clickableSpanArr[0], this.y, f, i, 0);
                                try {
                                    try {
                                        int spanStart = spannable.getSpanStart(clickableSpanArr[0]);
                                        q96 b = this.r.b();
                                        b.d(this.a, spanStart, 0.0f);
                                        this.a.getSelectionPath(spanStart, spannable.getSpanEnd(clickableSpanArr[0]), b);
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                    }
                                    this.s.a(this.r, null);
                                    invalidate();
                                    z = true;
                                } catch (Exception e2) {
                                    e = e2;
                                    z2 = true;
                                    a();
                                    qe4.g(e, true);
                                    z = z2;
                                    rq9Var = this.N;
                                    if (rq9Var != null) {
                                    }
                                    if (z) {
                                    }
                                }
                            } else {
                                a();
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        z2 = false;
                    }
                } else {
                    ba6 ba6Var = this.r;
                    if (ba6Var != null) {
                        try {
                            ClickableSpan clickableSpan = (ClickableSpan) ba6Var.i;
                            if (clickableSpan instanceof eff) {
                                String url = ((eff) clickableSpan).getURL();
                                if ((url.startsWith("@") || url.startsWith("#") || url.startsWith("/") || url.startsWith("$")) && (qr0Var = this.w) != null) {
                                    ((xc1) qr0Var).h(url);
                                }
                            } else if (clickableSpan instanceof URLSpan) {
                                qr0 qr0Var2 = this.w;
                                if (qr0Var2 != null) {
                                    ((xc1) qr0Var2).h(((URLSpan) clickableSpan).getURL());
                                }
                            } else if (clickableSpan != null) {
                                clickableSpan.onClick(this);
                            }
                        } catch (Exception e4) {
                            qe4.g(e4, true);
                        }
                        a();
                        z = true;
                    }
                }
                rq9Var = this.N;
                if (rq9Var != null) {
                    if (!z && y > 0.0f && motionEvent.getAction() == 0 && isClickable()) {
                        rq9Var.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                        rq9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
                        invalidate();
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        rq9Var.setState(new int[0]);
                        invalidate();
                        if (!z && motionEvent.getAction() == 1) {
                            performClick();
                        }
                    }
                    z = true;
                }
                return !z || super.onTouchEvent(motionEvent);
            }
            if (motionEvent.getAction() == 3) {
                a();
            }
        }
        z = false;
        rq9Var = this.N;
        if (rq9Var != null) {
        }
        if (z) {
            return true;
        }
    }

    public void setAnimating(boolean z) {
        this.M = z;
    }

    public void setDelegate(qr0 qr0Var) {
        this.w = qr0Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.N || super.verifyDrawable(drawable);
    }
}
