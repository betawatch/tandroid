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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class lr0 extends View {
    public int E;
    public final ImageReceiver F;
    public boolean G;
    public boolean H;
    public final int I;
    public boolean J;
    public final tx9 K;
    public int L;
    public Paint M;
    public Paint N;
    public StaticLayout a;
    public String b;
    public String c;
    public String d;
    public int e;
    public int f;
    public int h;
    public int n;
    public vd6 r;
    public final rd6 s;
    public jr0 w;
    public final int x;
    public final k0c y;

    public lr0(int i, k0c k0cVar, Context context) {
        super(context);
        this.s = new rd6(this);
        this.I = bm.M(4.0f);
        this.x = i;
        this.y = k0cVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.K0 = true;
        imageReceiver.B0 = true;
        imageReceiver.s1 = (short) 300;
        int u0 = p0c.u0(p0c.c6, k0cVar);
        int i2 = hqa.V0;
        this.L = i2;
        tx9 W = p0c.W(u0, i2, i2);
        this.K = W;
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
        if (str3.equals(this.b) && TextUtils.equals(this.c, str2) && this.G == z5) {
            return;
        }
        boolean z6 = TextUtils.isEmpty(str3) && tLObject == null && !TextUtils.isEmpty(str2) && j != 0;
        boolean z7 = z5 || z6;
        this.G = z7;
        this.H = !isEmpty || z6;
        float f3 = 4.0f;
        ImageReceiver imageReceiver = this.F;
        if (z6) {
            if (!Objects.equals(this.d, "setup")) {
                this.d = "setup";
                imageReceiver.e0(new tl2(new kr0(getContext())));
                int M = bm.M(hqa.V0) - bm.M(2.0f);
                int M2 = bm.M(4.0f);
                if (!this.H) {
                    M2 = M;
                }
                imageReceiver.p0(M, M, M2, M2);
            }
        } else if (z7) {
            String o = vg4.o(botInfo);
            if (!Objects.equals(this.d, o)) {
                this.d = o;
                if (tLObject instanceof TLRPC.TL_photo) {
                    TLRPC.Photo photo = (TLRPC.Photo) tLObject;
                    imageReceiver.b0(gu5.i(uf4.y(photo.sizes, 400, false, null, false), photo), "400_400", null, "jpg", botInfo, 0);
                } else if (tLObject instanceof TLRPC.Document) {
                    TLRPC.Document document = (TLRPC.Document) tLObject;
                    TLRPC.PhotoSize y = uf4.y(document.thumbs, 400, false, null, false);
                    if (hqa.o() != 0) {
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
                                bitmapDrawable2 = new BitmapDrawable(getResources(), fu5.B("b", photoSize2.bytes));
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
                    imageReceiver.W(gu5.b(document), "g", gu5.d(fc7.N0(document), document), null, gu5.c(y, document), "86_86_b", bitmapDrawable, document.size, "mp4", botInfo, 0);
                    int M3 = bm.M(hqa.V0) - bm.M(f);
                    int M4 = bm.M(f2);
                    if (!this.H) {
                        M4 = M3;
                    }
                    imageReceiver.p0(M3, M3, M4, M4);
                    z3 = z2;
                    String str4 = bm.U.matcher(str3).replaceAll("\u200c");
                    this.b = str4;
                    this.c = str2;
                    setVisibility(0);
                    if (bm.S1()) {
                        min = bm.S0();
                    } else {
                        Point point = bm.q;
                        min = Math.min(point.x, point.y);
                    }
                    int i3 = (int) (min * 0.7f);
                    if (this.H) {
                        String[] split = str3.split("\n");
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        if (z6) {
                            Object[] objArr = new Object[2];
                            objArr[0] = qi3.k(this.x, j);
                            objArr[z3] = str2;
                            j47.s(null, null, 2131748360, objArr, spannableStringBuilder);
                            z4 = false;
                        } else {
                            String M0 = wi6.M0(2131753047, null);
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
                            fc7.d(spannableStringBuilder, false);
                            if (z) {
                                spannableStringBuilder.setSpan(new vkc(bm.o()), 0, M0.length(), 33);
                            }
                        }
                        sy3.l(spannableStringBuilder, p0c.i2.getFontMetricsInt(), z4);
                        try {
                            StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, p0c.i2, i3 - (this.G ? bm.M(5.0f) : 0), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            this.a = staticLayout;
                            int i5 = 0;
                            this.e = 0;
                            this.f = staticLayout.getHeight() + bm.M(22.0f);
                            int lineCount = this.a.getLineCount();
                            while (true) {
                                i = this.e;
                                if (i5 >= lineCount) {
                                    break;
                                }
                                this.e = (int) Math.ceil(Math.max(i, this.a.getLineWidth(i5) + this.a.getLineLeft(i5)));
                                i5++;
                            }
                            if (i > i3 || this.G) {
                                this.e = i3;
                            }
                        } catch (Exception e) {
                            zf4.g(e, z3);
                        }
                    } else if (this.G) {
                        this.e = i3;
                    }
                    int M5 = bm.M(22.0f) + this.e;
                    this.e = M5;
                    if (this.G) {
                        int i6 = this.f;
                        int i7 = (int) (M5 * 0.5625d);
                        this.E = i7;
                        this.f = nu9.w(f2, i7, i6);
                        return;
                    }
                    return;
                }
                f = 2.0f;
                f2 = 4.0f;
                z2 = true;
                int M32 = bm.M(hqa.V0) - bm.M(f);
                int M42 = bm.M(f2);
                if (!this.H) {
                }
                imageReceiver.p0(M32, M32, M42, M42);
                z3 = z2;
                String str42 = bm.U.matcher(str3).replaceAll("\u200c");
                this.b = str42;
                this.c = str2;
                setVisibility(0);
                if (bm.S1()) {
                }
                int i32 = (int) (min * 0.7f);
                if (this.H) {
                }
                int M52 = bm.M(22.0f) + this.e;
                this.e = M52;
                if (this.G) {
                }
            }
        }
        f2 = 4.0f;
        z3 = 1;
        String str422 = bm.U.matcher(str3).replaceAll("\u200c");
        this.b = str422;
        this.c = str2;
        setVisibility(0);
        if (bm.S1()) {
        }
        int i322 = (int) (min * 0.7f);
        if (this.H) {
        }
        int M522 = bm.M(22.0f) + this.e;
        this.e = M522;
        if (this.G) {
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
        this.F.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.F.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(getSideMenuWidth() / 2.0f, 0.0f);
        int width = (getWidth() - this.e) / 2;
        int M = bm.M(2.0f) + this.E;
        Drawable k = p0c.k3.k();
        if (k != null) {
            k.setBounds(width, M, this.e + width, this.f + M);
            k.draw(canvas);
        }
        Point point = bm.q;
        int i = point.x;
        int i2 = point.y;
        if (getParent() instanceof View) {
            View view = (View) getParent();
            i = view.getMeasuredWidth();
            i2 = view.getMeasuredHeight();
        }
        k0c k0cVar = this.y;
        Drawable drawable = k0cVar != null ? k0cVar.getDrawable("drawableMsgInMedia") : null;
        if (drawable == null) {
            drawable = p0c.Q0("drawableMsgInMedia");
        }
        eb7 eb7Var = (eb7) drawable;
        eb7Var.o((int) getY(), i, i2);
        eb7Var.setBounds(width, 0, this.e + width, this.f);
        if (p0c.g1(k0cVar)) {
            int i3 = this.f;
            if (this.M == null) {
                this.M = new Paint(1);
                Paint paint = new Paint(1);
                this.N = paint;
                paint.setStyle(Paint.Style.STROKE);
            }
            this.M.setColor(fp2.l(p0c.u0(p0c.ya, k0cVar), p0c.u0(p0c.oa, k0cVar)));
            this.N.setColor(p0c.u0(p0c.qa, k0cVar));
            this.N.setStrokeWidth(bm.O(0.6f));
            float M2 = bm.M(hqa.V0);
            float strokeWidth = this.N.getStrokeWidth() / 2.0f;
            RectF rectF = bm.P;
            rectF.set(width + strokeWidth, strokeWidth, (this.e + width) - strokeWidth, i3 - strokeWidth);
            canvas.drawRoundRect(rectF, M2, M2, this.M);
        } else {
            eb7Var.draw(canvas);
        }
        tx9 tx9Var = this.K;
        if (tx9Var != null) {
            int i4 = this.L;
            int i5 = hqa.V0;
            if (i4 != i5) {
                this.L = i5;
                p0c.E1(tx9Var, i5, i5);
            }
            tx9Var.setBounds(bm.M(2.0f) + width, bm.M(2.0f), (this.e + width) - bm.M(2.0f), this.f - bm.M(2.0f));
            tx9Var.draw(canvas);
        }
        int i6 = this.I;
        float f = width + i6;
        float f2 = i6;
        float f3 = this.e - (i6 << 1);
        float f4 = this.E - i6;
        ImageReceiver imageReceiver = this.F;
        imageReceiver.g0(f, f2, f3, f4);
        imageReceiver.g(canvas);
        p0c.i2.setColor(p0c.u0(p0c.Pc, k0cVar));
        p0c.i2.linkColor = p0c.u0(p0c.Rc, k0cVar);
        canvas.save();
        int M3 = bm.M(this.G ? 14.0f : 11.0f) + width;
        this.h = M3;
        float f5 = M3;
        int M4 = bm.M(11.0f) + M;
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
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), bm.M(8.0f) + this.f);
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
        tx9 tx9Var;
        jr0 jr0Var;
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
                                this.r = new vd6(clickableSpanArr[0], this.y, f, i, 0);
                                try {
                                    try {
                                        int spanStart = spannable.getSpanStart(clickableSpanArr[0]);
                                        kd6 b = this.r.b();
                                        b.d(this.a, spanStart, 0.0f);
                                        this.a.getSelectionPath(spanStart, spannable.getSpanEnd(clickableSpanArr[0]), b);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    this.s.a(this.r, null);
                                    invalidate();
                                    z = true;
                                } catch (Exception e2) {
                                    e = e2;
                                    z2 = true;
                                    a();
                                    zf4.g(e, true);
                                    z = z2;
                                    tx9Var = this.K;
                                    if (tx9Var != null) {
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
                    vd6 vd6Var = this.r;
                    if (vd6Var != null) {
                        try {
                            ClickableSpan clickableSpan = (ClickableSpan) vd6Var.i;
                            if (clickableSpan instanceof clc) {
                                String url = ((clc) clickableSpan).getURL();
                                if ((url.startsWith("@") || url.startsWith("#") || url.startsWith("/") || url.startsWith("$")) && (jr0Var = this.w) != null) {
                                    ((bf1) jr0Var).g(url);
                                }
                            } else if (clickableSpan instanceof URLSpan) {
                                jr0 jr0Var2 = this.w;
                                if (jr0Var2 != null) {
                                    ((bf1) jr0Var2).g(((URLSpan) clickableSpan).getURL());
                                }
                            } else if (clickableSpan != null) {
                                clickableSpan.onClick(this);
                            }
                        } catch (Exception e4) {
                            zf4.g(e4, true);
                        }
                        a();
                        z = true;
                    }
                }
                tx9Var = this.K;
                if (tx9Var != null) {
                    if (!z && y > 0.0f && motionEvent.getAction() == 0 && isClickable()) {
                        tx9Var.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                        tx9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
                        invalidate();
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        tx9Var.setState(new int[0]);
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
        tx9Var = this.K;
        if (tx9Var != null) {
        }
        if (z) {
            return true;
        }
    }

    public void setAnimating(boolean z) {
        this.J = z;
    }

    public void setDelegate(jr0 jr0Var) {
        this.w = jr0Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.K || super.verifyDrawable(drawable);
    }
}
