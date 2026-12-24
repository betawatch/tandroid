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
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class dt0 extends View {
    public int H;
    public final ImageReceiver I;
    public boolean J;
    public boolean K;
    public final int L;
    public boolean M;
    public final l4a N;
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
    public wj6 r;
    public final sj6 s;
    public bt0 w;
    public final int x;
    public final h8c y;

    public dt0(int i, h8c h8cVar, Context context) {
        super(context);
        this.s = new sj6(this);
        this.L = cn.M(4.0f);
        this.x = i;
        this.y = h8cVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.N0 = true;
        imageReceiver.E0 = true;
        imageReceiver.v1 = (short) 300;
        int u0 = l8c.u0(l8c.c6, h8cVar);
        int i2 = yxa.U0;
        this.O = i2;
        l4a W = l8c.W(u0, i2, i2);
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
    public final void b(boolean z, long j, String str, TLObject tLObject, TL_bots.BotInfo botInfo, String str2) {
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
                imageReceiver.f0(new zn2(new ct0(getContext())));
                int M = cn.M(yxa.U0) - cn.M(2.0f);
                int M2 = cn.M(4.0f);
                if (!this.K) {
                    M2 = M;
                }
                imageReceiver.q0(M, M, M2, M2);
            }
        } else if (z7) {
            String o = ql4.o(botInfo);
            if (!Objects.equals(this.d, o)) {
                this.d = o;
                if (tLObject instanceof TLRPC.TL_photo) {
                    TLRPC.Photo photo = (TLRPC.Photo) tLObject;
                    imageReceiver.c0(xz5.i(ok4.y(photo.sizes, 400, false, null, false), photo), "400_400", null, "jpg", botInfo, 0);
                } else if (tLObject instanceof TLRPC.Document) {
                    TLRPC.Document document = (TLRPC.Document) tLObject;
                    TLRPC.PhotoSize y = ok4.y(document.thumbs, 400, false, null, false);
                    if (yxa.o() != 0) {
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
                                bitmapDrawable2 = new BitmapDrawable(getResources(), wz5.B("b", photoSize2.bytes));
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
                    imageReceiver.X(xz5.b(document), "g", xz5.d(fi7.N0(document), document), null, xz5.c(y, document), "86_86_b", bitmapDrawable, document.size, "mp4", botInfo, 0);
                    int M3 = cn.M(yxa.U0) - cn.M(f);
                    int M4 = cn.M(f2);
                    if (!this.K) {
                        M4 = M3;
                    }
                    imageReceiver.q0(M3, M3, M4, M4);
                    z3 = z2;
                    String str4 = cn.U.matcher(str3).replaceAll("\u200c");
                    this.b = str4;
                    this.c = str2;
                    setVisibility(0);
                    if (cn.S1()) {
                        min = cn.S0();
                    } else {
                        Point point = cn.q;
                        min = Math.min(point.x, point.y);
                    }
                    int i3 = (int) (min * 0.7f);
                    if (this.K) {
                        String[] split = str3.split("\n");
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        if (z6) {
                            Object[] objArr = new Object[2];
                            objArr[0] = km3.k(this.x, j);
                            objArr[z3] = str2;
                            yz6.t(null, null, 2131748327, objArr, spannableStringBuilder);
                            z4 = false;
                        } else {
                            String M0 = xo6.M0(2131753015, null);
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
                            fi7.d(spannableStringBuilder, false);
                            if (z) {
                                spannableStringBuilder.setSpan(new etc(cn.o()), 0, M0.length(), 33);
                            }
                        }
                        u24.l(spannableStringBuilder, l8c.i2.getFontMetricsInt(), z4);
                        try {
                            StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, l8c.i2, i3 - (this.J ? cn.M(5.0f) : 0), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            this.a = staticLayout;
                            int i5 = 0;
                            this.e = 0;
                            this.f = staticLayout.getHeight() + cn.M(22.0f);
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
                            tk4.g(e, z3);
                        }
                    } else if (this.J) {
                        this.e = i3;
                    }
                    int M5 = cn.M(22.0f) + this.e;
                    this.e = M5;
                    if (this.J) {
                        int i6 = this.f;
                        int i7 = (int) (M5 * 0.5625d);
                        this.H = i7;
                        this.f = dg9.w(f2, i7, i6);
                        return;
                    }
                    return;
                }
                f = 2.0f;
                f2 = 4.0f;
                z2 = true;
                int M32 = cn.M(yxa.U0) - cn.M(f);
                int M42 = cn.M(f2);
                if (!this.K) {
                }
                imageReceiver.q0(M32, M32, M42, M42);
                z3 = z2;
                String str42 = cn.U.matcher(str3).replaceAll("\u200c");
                this.b = str42;
                this.c = str2;
                setVisibility(0);
                if (cn.S1()) {
                }
                int i32 = (int) (min * 0.7f);
                if (this.K) {
                }
                int M52 = cn.M(22.0f) + this.e;
                this.e = M52;
                if (this.J) {
                }
            }
        }
        f2 = 4.0f;
        z3 = 1;
        String str422 = cn.U.matcher(str3).replaceAll("\u200c");
        this.b = str422;
        this.c = str2;
        setVisibility(0);
        if (cn.S1()) {
        }
        int i322 = (int) (min * 0.7f);
        if (this.K) {
        }
        int M522 = cn.M(22.0f) + this.e;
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
        int M = cn.M(2.0f) + this.H;
        Drawable k = l8c.k3.k();
        if (k != null) {
            k.setBounds(width, M, this.e + width, this.f + M);
            k.draw(canvas);
        }
        Point point = cn.q;
        int i = point.x;
        int i2 = point.y;
        if (getParent() instanceof View) {
            View view = (View) getParent();
            i = view.getMeasuredWidth();
            i2 = view.getMeasuredHeight();
        }
        h8c h8cVar = this.y;
        Drawable drawable = h8cVar != null ? h8cVar.getDrawable("drawableMsgInMedia") : null;
        if (drawable == null) {
            drawable = l8c.R0("drawableMsgInMedia");
        }
        fh7 fh7Var = (fh7) drawable;
        fh7Var.o((int) getY(), i, i2);
        fh7Var.setBounds(width, 0, this.e + width, this.f);
        if (l8c.h1(h8cVar)) {
            int i3 = this.f;
            if (this.P == null) {
                this.P = new Paint(1);
                Paint paint = new Paint(1);
                this.Q = paint;
                paint.setStyle(Paint.Style.STROKE);
            }
            this.P.setColor(or2.l(l8c.u0(l8c.ya, h8cVar), l8c.u0(l8c.oa, h8cVar)));
            this.Q.setColor(l8c.u0(l8c.qa, h8cVar));
            this.Q.setStrokeWidth(cn.O(0.6f));
            float M2 = cn.M(yxa.U0);
            float strokeWidth = this.Q.getStrokeWidth() / 2.0f;
            RectF rectF = cn.P;
            rectF.set(width + strokeWidth, strokeWidth, (this.e + width) - strokeWidth, i3 - strokeWidth);
            canvas.drawRoundRect(rectF, M2, M2, this.P);
        } else {
            fh7Var.draw(canvas);
        }
        l4a l4aVar = this.N;
        if (l4aVar != null) {
            int i4 = this.O;
            int i5 = yxa.U0;
            if (i4 != i5) {
                this.O = i5;
                l8c.F1(l4aVar, i5, i5);
            }
            l4aVar.setBounds(cn.M(2.0f) + width, cn.M(2.0f), (this.e + width) - cn.M(2.0f), this.f - cn.M(2.0f));
            l4aVar.draw(canvas);
        }
        int i6 = this.L;
        float f = width + i6;
        float f2 = i6;
        float f3 = this.e - (i6 << 1);
        float f4 = this.H - i6;
        ImageReceiver imageReceiver = this.I;
        imageReceiver.h0(f, f2, f3, f4);
        imageReceiver.g(canvas);
        l8c.i2.setColor(l8c.u0(l8c.Pc, h8cVar));
        l8c.i2.linkColor = l8c.u0(l8c.Rc, h8cVar);
        canvas.save();
        int M3 = cn.M(this.J ? 14.0f : 11.0f) + width;
        this.h = M3;
        float f5 = M3;
        int M4 = cn.M(11.0f) + M;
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
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), cn.M(8.0f) + this.f);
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
        l4a l4aVar;
        bt0 bt0Var;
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
                                this.r = new wj6(clickableSpanArr[0], this.y, f, i, 0);
                                try {
                                    try {
                                        int spanStart = spannable.getSpanStart(clickableSpanArr[0]);
                                        lj6 b = this.r.b();
                                        b.d(this.a, spanStart, 0.0f);
                                        this.a.getSelectionPath(spanStart, spannable.getSpanEnd(clickableSpanArr[0]), b);
                                    } catch (Exception e) {
                                        tk4.g(e, true);
                                    }
                                    this.s.a(this.r, null);
                                    invalidate();
                                    z = true;
                                } catch (Exception e2) {
                                    e = e2;
                                    z2 = true;
                                    a();
                                    tk4.g(e, true);
                                    z = z2;
                                    l4aVar = this.N;
                                    if (l4aVar != null) {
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
                    wj6 wj6Var = this.r;
                    if (wj6Var != null) {
                        try {
                            ClickableSpan clickableSpan = (ClickableSpan) wj6Var.i;
                            if (clickableSpan instanceof ltc) {
                                String url = ((ltc) clickableSpan).getURL();
                                if ((url.startsWith("@") || url.startsWith("#") || url.startsWith("/") || url.startsWith("$")) && (bt0Var = this.w) != null) {
                                    ((af1) bt0Var).g(url);
                                }
                            } else if (clickableSpan instanceof URLSpan) {
                                bt0 bt0Var2 = this.w;
                                if (bt0Var2 != null) {
                                    ((af1) bt0Var2).g(((URLSpan) clickableSpan).getURL());
                                }
                            } else if (clickableSpan != null) {
                                clickableSpan.onClick(this);
                            }
                        } catch (Exception e4) {
                            tk4.g(e4, true);
                        }
                        a();
                        z = true;
                    }
                }
                l4aVar = this.N;
                if (l4aVar != null) {
                    if (!z && y > 0.0f && motionEvent.getAction() == 0 && isClickable()) {
                        l4aVar.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                        l4aVar.setHotspot(motionEvent.getX(), motionEvent.getY());
                        invalidate();
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        l4aVar.setState(new int[0]);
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
        l4aVar = this.N;
        if (l4aVar != null) {
        }
        if (z) {
            return true;
        }
    }

    public void setAnimating(boolean z) {
        this.M = z;
    }

    public void setDelegate(bt0 bt0Var) {
        this.w = bt0Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.N || super.verifyDrawable(drawable);
    }
}
