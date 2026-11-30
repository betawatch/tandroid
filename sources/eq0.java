// default package

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class eq0 extends View {
    public int E;
    public final ImageReceiver F;
    public boolean G;
    public boolean H;
    public final int I;
    public boolean J;
    public final hf0 K;
    public int L;
    public StaticLayout a;
    public String b;
    public String c;
    public String d;
    public int e;
    public int f;
    public int h;
    public int n;
    public w86 r;
    public final s86 s;
    public cq0 w;
    public final int x;
    public final trb y;

    public eq0(int i, trb trbVar, Context context) {
        super(context);
        this.s = new s86(this);
        this.I = hl.M(4.0f);
        this.x = i;
        this.y = trbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.K0 = true;
        imageReceiver.B0 = true;
        imageReceiver.t1 = (short) 300;
        int v0 = xrb.v0(xrb.i6, trbVar);
        int i2 = qia.U0;
        this.L = i2;
        hf0 Y = xrb.Y(v0, i2, i2);
        this.K = Y;
        Y.setCallback(this);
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
                imageReceiver.g0(new sj2(new dq0(getContext())));
                int M = hl.M(qia.U0) - hl.M(2.0f);
                int M2 = hl.M(4.0f);
                if (!this.H) {
                    M2 = M;
                }
                imageReceiver.r0(M, M, M2, M2);
            }
        } else if (z7) {
            String o = zd4.o(botInfo);
            if (!Objects.equals(this.d, o)) {
                this.d = o;
                if (tLObject instanceof TLRPC.TL_photo) {
                    TLRPC.Photo photo = (TLRPC.Photo) tLObject;
                    imageReceiver.d0(mp5.i(zc4.x(photo.sizes, 400, false, null, false), photo), "400_400", null, "jpg", botInfo, 0);
                } else if (tLObject instanceof TLRPC.Document) {
                    TLRPC.Document document = (TLRPC.Document) tLObject;
                    TLRPC.PhotoSize x = zc4.x(document.thumbs, 400, false, null, false);
                    if (qia.o() != 0) {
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
                                bitmapDrawable2 = new BitmapDrawable(getResources(), lp5.B("b", photoSize2.bytes));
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
                    imageReceiver.Y(mp5.b(document), "g", mp5.d(a77.J0(document), document), null, mp5.c(x, document), "86_86_b", bitmapDrawable, document.size, "mp4", botInfo, 0);
                    int M3 = hl.M(qia.U0) - hl.M(f);
                    int M4 = hl.M(f2);
                    if (!this.H) {
                        M4 = M3;
                    }
                    imageReceiver.r0(M3, M3, M4, M4);
                    z3 = z2;
                    String str4 = hl.U.matcher(str3).replaceAll("\u200c");
                    this.b = str4;
                    this.c = str2;
                    setVisibility(0);
                    if (hl.P1()) {
                        min = hl.Q0();
                    } else {
                        Point point = hl.q;
                        min = Math.min(point.x, point.y);
                    }
                    int i3 = (int) (min * 0.7f);
                    if (this.H) {
                        String[] split = str3.split("\n");
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        if (z6) {
                            Object[] objArr = new Object[2];
                            objArr[0] = ig3.k(this.x, j);
                            objArr[z3] = str2;
                            uv6.t(null, null, 2131748437, objArr, spannableStringBuilder);
                            z4 = false;
                        } else {
                            String M0 = xd6.M0(2131753045, null);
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
                            a77.d(spannableStringBuilder, false);
                            if (z) {
                                spannableStringBuilder.setSpan(new xbc(hl.o()), 0, M0.length(), 33);
                            }
                        }
                        bw3.l(spannableStringBuilder, xrb.o2.getFontMetricsInt(), z4);
                        try {
                            StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, xrb.o2, i3 - (this.G ? hl.M(5.0f) : 0), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            this.a = staticLayout;
                            int i5 = 0;
                            this.e = 0;
                            this.f = staticLayout.getHeight() + hl.M(22.0f);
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
                            ed4.g(e, z3);
                        }
                    } else if (this.G) {
                        this.e = i3;
                    }
                    int M5 = hl.M(22.0f) + this.e;
                    this.e = M5;
                    if (this.G) {
                        int i6 = this.f;
                        int i7 = (int) (M5 * 0.5625d);
                        this.E = i7;
                        this.f = jl9.v(f2, i7, i6);
                        return;
                    }
                    return;
                }
                f = 2.0f;
                f2 = 4.0f;
                z2 = true;
                int M32 = hl.M(qia.U0) - hl.M(f);
                int M42 = hl.M(f2);
                if (!this.H) {
                }
                imageReceiver.r0(M32, M32, M42, M42);
                z3 = z2;
                String str42 = hl.U.matcher(str3).replaceAll("\u200c");
                this.b = str42;
                this.c = str2;
                setVisibility(0);
                if (hl.P1()) {
                }
                int i32 = (int) (min * 0.7f);
                if (this.H) {
                }
                int M52 = hl.M(22.0f) + this.e;
                this.e = M52;
                if (this.G) {
                }
            }
        }
        f2 = 4.0f;
        z3 = 1;
        String str422 = hl.U.matcher(str3).replaceAll("\u200c");
        this.b = str422;
        this.c = str2;
        setVisibility(0);
        if (hl.P1()) {
        }
        int i322 = (int) (min * 0.7f);
        if (this.H) {
        }
        int M522 = hl.M(22.0f) + this.e;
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
        this.F.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.F.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(getSideMenuWidth() / 2.0f, 0.0f);
        int width = (getWidth() - this.e) / 2;
        int M = hl.M(2.0f) + this.E;
        Drawable k = xrb.q3.k();
        if (k != null) {
            k.setBounds(width, M, this.e + width, this.f + M);
            k.draw(canvas);
        }
        Point point = hl.q;
        int i = point.x;
        int i2 = point.y;
        if (getParent() instanceof View) {
            View view = (View) getParent();
            i = view.getMeasuredWidth();
            i2 = view.getMeasuredHeight();
        }
        trb trbVar = this.y;
        Drawable drawable = trbVar != null ? trbVar.getDrawable("drawableMsgInMedia") : null;
        if (drawable == null) {
            drawable = xrb.P0("drawableMsgInMedia");
        }
        a67 a67Var = (a67) drawable;
        a67Var.o((int) getY(), i, i2);
        a67Var.setBounds(width, 0, this.e + width, this.f);
        a67Var.draw(canvas);
        hf0 hf0Var = this.K;
        if (hf0Var != null) {
            int i3 = this.L;
            int i4 = qia.U0;
            if (i3 != i4) {
                this.L = i4;
                xrb.E1(hf0Var, i4, i4);
            }
            hf0Var.setBounds(hl.M(2.0f) + width, hl.M(2.0f), (this.e + width) - hl.M(2.0f), this.f - hl.M(2.0f));
            hf0Var.draw(canvas);
        }
        int i5 = this.I;
        float f = width + i5;
        float f2 = i5;
        float f3 = this.e - (i5 << 1);
        float f4 = this.E - i5;
        ImageReceiver imageReceiver = this.F;
        imageReceiver.i0(f, f2, f3, f4);
        imageReceiver.h(canvas, null);
        xrb.o2.setColor(xrb.v0(xrb.Vc, trbVar));
        xrb.o2.linkColor = xrb.v0(xrb.Xc, trbVar);
        canvas.save();
        int M2 = hl.M(this.G ? 14.0f : 11.0f) + width;
        this.h = M2;
        float f5 = M2;
        int M3 = hl.M(11.0f) + M;
        this.n = M3;
        canvas.translate(f5, M3);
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
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), hl.M(8.0f) + this.f);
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
        hf0 hf0Var;
        cq0 cq0Var;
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
                                this.r = new w86(clickableSpanArr[0], this.y, f, i, 0);
                                try {
                                    try {
                                        int spanStart = spannable.getSpanStart(clickableSpanArr[0]);
                                        l86 b = this.r.b();
                                        b.d(this.a, spanStart, 0.0f);
                                        this.a.getSelectionPath(spanStart, spannable.getSpanEnd(clickableSpanArr[0]), b);
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                    }
                                    this.s.a(this.r, null);
                                    invalidate();
                                    z = true;
                                } catch (Exception e2) {
                                    e = e2;
                                    z2 = true;
                                    a();
                                    ed4.g(e, true);
                                    z = z2;
                                    hf0Var = this.K;
                                    if (hf0Var != null) {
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
                    w86 w86Var = this.r;
                    if (w86Var != null) {
                        try {
                            ClickableSpan clickableSpan = (ClickableSpan) w86Var.i;
                            if (clickableSpan instanceof ecc) {
                                String url = ((ecc) clickableSpan).getURL();
                                if ((url.startsWith("@") || url.startsWith("#") || url.startsWith("/") || url.startsWith("$")) && (cq0Var = this.w) != null) {
                                    ((ce1) cq0Var).b(url);
                                }
                            } else if (clickableSpan instanceof URLSpan) {
                                cq0 cq0Var2 = this.w;
                                if (cq0Var2 != null) {
                                    ((ce1) cq0Var2).b(((URLSpan) clickableSpan).getURL());
                                }
                            } else if (clickableSpan != null) {
                                clickableSpan.onClick(this);
                            }
                        } catch (Exception e4) {
                            ed4.g(e4, true);
                        }
                        a();
                        z = true;
                    }
                }
                hf0Var = this.K;
                if (hf0Var != null) {
                    if (!z && y > 0.0f && motionEvent.getAction() == 0 && isClickable()) {
                        hf0Var.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                        hf0Var.setHotspot(motionEvent.getX(), motionEvent.getY());
                        invalidate();
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        hf0Var.setState(new int[0]);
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
        hf0Var = this.K;
        if (hf0Var != null) {
        }
        if (z) {
            return true;
        }
    }

    public void setAnimating(boolean z) {
        this.J = z;
    }

    public void setDelegate(cq0 cq0Var) {
        this.w = cq0Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.K || super.verifyDrawable(drawable);
    }
}
