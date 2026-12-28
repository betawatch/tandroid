// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ffb extends View implements khe {
    private Path H;
    public final boolean I;
    public int J;
    public int K;
    public float L;
    public boolean M;
    public ValueAnimator N;
    public final /* synthetic */ gfb O;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final efb[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ffb(gfb gfbVar, Context context) {
        super(context);
        this.O = gfbVar;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        this.r = new efb[]{new efb(this), null};
        this.s = 0;
        this.H = new Path();
        this.I = true;
        this.M = false;
        textPaint.setColor(-1);
        textPaint.linkColor = -1;
        textPaint.setTextSize(nm.M(15.0f));
        textPaint2.setColor(-1);
        textPaint2.setTypeface(nm.o());
        textPaint2.setTextSize(nm.M(16.0f));
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, nm.M(16.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public static StaticLayout a(int i, TextPaint textPaint, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT < 24) {
            return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setBreakStrategy(0).setHyphenationFrequency(0);
        if (ki6.a0) {
            alignment = t8b.a();
        } else {
            Layout.Alignment[] alignmentArr = t8b.a;
            alignment = alignmentArr.length >= 5 ? alignmentArr[3] : Layout.Alignment.ALIGN_NORMAL;
        }
        return hyphenationFrequency.setAlignment(alignment).build();
    }

    public final void b(CharSequence charSequence, bfb bfbVar, bfb bfbVar2, boolean z, boolean z2) {
        if (charSequence == null) {
            charSequence = "";
        }
        efb[] efbVarArr = this.r;
        CharSequence charSequence2 = efbVarArr[0].n;
        Pattern pattern = sy6.X1;
        if ((charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) ? false : sy6.N(sy6.e0(b6f.w0).Z(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), sy6.e0(b6f.w0).Z(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true))) {
            efb efbVar = efbVarArr[0];
            if (efbVar.o == bfbVar && efbVar.p == bfbVar2) {
                efbVar.q = z;
                invalidate();
                return;
            }
        }
        this.y = false;
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M = false;
        if (!z2) {
            efbVarArr[0].g(charSequence, bfbVar, bfbVar2);
            efbVarArr[0].q = z;
            invalidate();
            this.L = 0.0f;
            return;
        }
        if (efbVarArr[1] == null) {
            efbVarArr[1] = new efb(this);
        }
        efb efbVar2 = efbVarArr[1];
        efb efbVar3 = efbVarArr[0];
        efbVar2.g(efbVar3.n, efbVar3.o, efbVar3.p);
        efb efbVar4 = efbVarArr[1];
        efb efbVar5 = efbVarArr[0];
        efbVar4.q = efbVar5.q;
        efbVar4.r.f(true, efbVar5.r.c);
        efbVarArr[0].g(charSequence, bfbVar, bfbVar2);
        efb efbVar6 = efbVarArr[0];
        efbVar6.q = z;
        efbVar6.r.f(true, 0.0f);
        this.L = 1.0f;
        ValueAnimator valueAnimator2 = this.N;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.M = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L, 0.0f);
        this.N = ofFloat;
        ofFloat.addUpdateListener(new k6a(this, (byte) 29));
        this.N.addListener(new jxa(this, (byte) 9));
        this.N.setDuration(180L);
        this.N.setInterpolator(h63.g);
        this.N.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01ce A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01f9  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r8v14, types: [bfb] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        efb[] efbVarArr;
        efb efbVar;
        ?? r13;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        Layout staticTextLayout;
        efb efbVar2;
        efb efbVar3;
        boolean contains;
        ?? r132;
        bfb bfbVar;
        boolean z5;
        gfb gfbVar = this.O;
        lhe lheVar = gfbVar.c0;
        if (motionEvent.getAction() == 0) {
            gfbVar.j0 = motionEvent.getX();
            gfbVar.k0 = motionEvent.getY();
        }
        gfbVar.l0 = motionEvent.getX();
        gfbVar.m0 = motionEvent.getY();
        if (this.w != null) {
            RectF rectF = nm.P;
            float f = this.n;
            rectF.set(f, this.h, r4.getWidth() + f, this.h + this.w.getHeight());
            if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                z = false;
                efbVarArr = this.r;
                efbVar = efbVarArr[0];
                if (efbVar != null || (bfbVar = efbVar.o) == null) {
                    r13 = 0;
                    z2 = false;
                    i = 0;
                } else {
                    i = nm.M(8.0f) + bfbVar.b();
                    RectF rectF2 = nm.P;
                    int i2 = this.J;
                    int i3 = this.K;
                    bfb bfbVar2 = efbVarArr[0].o;
                    rectF2.set(i2, i3, i2 + bfbVar2.x, bfbVar2.b() + i3);
                    z2 = rectF2.contains(motionEvent.getX(), motionEvent.getY());
                    if (z2) {
                        z = false;
                    }
                    if (motionEvent.getAction() == 0 && z2) {
                        efbVarArr[0].o.e(motionEvent.getX(), motionEvent.getY(), true);
                        r13 = 0;
                    } else if (motionEvent.getAction() == 2) {
                        bfb bfbVar3 = efbVarArr[0].o;
                        if (bfbVar3.i.i && !z2) {
                            r13 = 0;
                            bfbVar3.e(motionEvent.getX(), motionEvent.getY(), false);
                        }
                        r13 = 0;
                    } else {
                        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                            if (motionEvent.getAction() == 1 && z2) {
                                z5 = false;
                                z5 = false;
                                bfb bfbVar4 = efbVarArr[0].o;
                                if (bfbVar4.i.i) {
                                    gfbVar.I(bfbVar4);
                                }
                            } else {
                                z5 = false;
                            }
                            efbVarArr[z5 ? 1 : 0].o.e(motionEvent.getX(), motionEvent.getY(), z5);
                            r13 = z5;
                        }
                        r13 = 0;
                    }
                }
                if (!z2 && (efbVar3 = efbVarArr[r13]) != null && efbVar3.p != null) {
                    RectF rectF3 = nm.P;
                    float f2 = this.J;
                    float Y1 = (nm.Y1(this.x, efbVar3.m, efbVar3.l) + this.K) - efbVarArr[0].p.b();
                    int i4 = this.J;
                    efb efbVar4 = efbVarArr[0];
                    rectF3.set(f2, Y1, i4 + efbVar4.p.x, nm.Y1(this.x, efbVar4.m, efbVar4.l) + this.K);
                    contains = rectF3.contains(motionEvent.getX(), motionEvent.getY());
                    if (contains) {
                        z = false;
                    }
                    if (motionEvent.getAction() != 0 && contains) {
                        efbVarArr[0].p.e(motionEvent.getX(), motionEvent.getY(), true);
                    } else if (motionEvent.getAction() != 2) {
                        bfb bfbVar5 = efbVarArr[0].p;
                        if (bfbVar5.i.i && !contains) {
                            bfbVar5.e(motionEvent.getX(), motionEvent.getY(), false);
                        }
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        if (motionEvent.getAction() == 1 && contains) {
                            r132 = 0;
                            r132 = 0;
                            bfb bfbVar6 = efbVarArr[0].p;
                            if (bfbVar6.i.i) {
                                gfbVar.I(bfbVar6);
                            }
                        } else {
                            r132 = 0;
                        }
                        efbVarArr[r132].p.e(motionEvent.getX(), motionEvent.getY(), r132);
                    }
                    if (contains) {
                        return true;
                    }
                }
                if (z && (gfbVar.y0 || (efbVar2 = efbVarArr[0]) == null || efbVar2.g == null)) {
                    float f3 = this.J;
                    float f4 = this.K + i;
                    Rect rect = lheVar.B;
                    ffb ffbVar = lheVar.p0;
                    staticTextLayout = ffbVar.getStaticTextLayout();
                    if (staticTextLayout != null) {
                        rect.setEmpty();
                        lheVar.X = null;
                    } else {
                        lheVar.X = ffbVar;
                        int i5 = (int) f3;
                        lheVar.c = i5;
                        int i6 = (int) f4;
                        lheVar.d = i6;
                        vk2 vk2Var = lheVar.a0;
                        vk2Var.d = staticTextLayout;
                        vk2Var.c = f3;
                        vk2Var.b = f4;
                        vk2Var.a = 0;
                        rect.set(i5, i6, (int) (f3 + staticTextLayout.getWidth()), (int) (f4 + staticTextLayout.getHeight()));
                    }
                    lheVar.L(motionEvent);
                }
                if (lheVar.w() && z && this.I) {
                    z4 = false;
                    if (((GestureDetector) ((bf3) efbVarArr[0].k.d).b).onTouchEvent(motionEvent)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        lheVar.e(false);
                        return true;
                    }
                    z3 = true;
                } else {
                    z3 = true;
                    z4 = false;
                }
                return (super.dispatchTouchEvent(motionEvent) || z2) ? z3 : z4;
            }
        }
        z = true;
        efbVarArr = this.r;
        efbVar = efbVarArr[0];
        if (efbVar != null) {
        }
        r13 = 0;
        z2 = false;
        i = 0;
        if (!z2) {
            RectF rectF32 = nm.P;
            float f22 = this.J;
            float Y12 = (nm.Y1(this.x, efbVar3.m, efbVar3.l) + this.K) - efbVarArr[0].p.b();
            int i42 = this.J;
            efb efbVar42 = efbVarArr[0];
            rectF32.set(f22, Y12, i42 + efbVar42.p.x, nm.Y1(this.x, efbVar42.m, efbVar42.l) + this.K);
            contains = rectF32.contains(motionEvent.getX(), motionEvent.getY());
            if (contains) {
            }
            if (motionEvent.getAction() != 0) {
            }
            if (motionEvent.getAction() != 2) {
            }
            if (contains) {
            }
        }
        if (z) {
            float f32 = this.J;
            float f42 = this.K + i;
            Rect rect2 = lheVar.B;
            ffb ffbVar2 = lheVar.p0;
            staticTextLayout = ffbVar2.getStaticTextLayout();
            if (staticTextLayout != null) {
            }
            lheVar.L(motionEvent);
        }
        if (lheVar.w()) {
        }
        z3 = true;
        z4 = false;
        if (super.dispatchTouchEvent(motionEvent)) {
            return z3;
        }
    }

    public float getAnimatedHeight() {
        int i = this.K << 1;
        efb[] efbVarArr = this.r;
        int i2 = efbVarArr[0].l;
        return nm.Y1(this.L, i2, efbVarArr[1] != null ? r1.l : 0) + i;
    }

    public Paint getPaint() {
        return this.c;
    }

    @Override // khe
    public Layout getStaticTextLayout() {
        return this.r[0].e;
    }

    @Override // khe
    public CharSequence getText() {
        return this.r[0].n;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        efb efbVar = this.r[0];
        ffb ffbVar = efbVar.v;
        nn.release(ffbVar, efbVar.d);
        nn.release(ffbVar, efbVar.f);
        if (efbVar.h == null) {
            return;
        }
        while (true) {
            cfb[] cfbVarArr = efbVar.h;
            if (i >= cfbVarArr.length) {
                return;
            }
            cfb cfbVar = cfbVarArr[i];
            if (cfbVar != null) {
                nn.release(ffbVar, cfbVar.a);
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.w != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), yv7.d4, 31);
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        efb[] efbVarArr = this.r;
        efbVarArr[0].b(canvas2, 1.0f - this.L);
        efb efbVar = efbVarArr[1];
        if (efbVar != null) {
            efbVar.b(canvas2, this.L);
        }
        if (this.w != null) {
            float scrollY = this.h + this.O.getScrollY();
            int i = (int) ((1.0f - Utilities.i(this.x / 0.5f, 1.0f, 0.0f)) * 255.0f);
            Paint paint = this.f;
            paint.setAlpha(i);
            Paint paint2 = this.e;
            paint2.setAlpha(i);
            this.d.setAlpha(i);
            canvas2.save();
            canvas2.translate(this.n - nm.M(32.0f), scrollY);
            canvas2.drawRect(0.0f, 0.0f, nm.M(32.0f), this.w.getHeight() + this.K, paint);
            canvas2.restore();
            canvas2.drawRect(this.n - nm.M(16.0f), scrollY, getMeasuredWidth(), this.w.getHeight() + scrollY + this.K, paint2);
            canvas2.save();
            canvas2.translate(this.n, scrollY);
            this.w.draw(canvas2);
            canvas2.restore();
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = (i2 + i) << 16;
        this.J = nm.M(16.0f);
        this.K = nm.M(8.0f);
        int i4 = this.s;
        efb[] efbVarArr = this.r;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.J << 1));
            efbVarArr[0].e(max);
            efb efbVar = efbVarArr[1];
            if (efbVar != null) {
                efbVar.e(max);
            }
        }
        int i5 = this.K << 1;
        int i6 = efbVarArr[0].l;
        efb efbVar2 = efbVarArr[1];
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.Y1(this.L, i6, efbVar2 != null ? efbVar2.l : 0) + i5, TLObject.FLAG_30));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0044, code lost:
    
        if (r9.contains(r20.getX(), r20.getY()) == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004e, code lost:
    
        if (r1.a != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        if (r1.b == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005f, code lost:
    
        if (r20.getAction() != 3) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
    
        r3 = r4.r;
        r3[0].c.e(true);
        r3[0].a = null;
        r4.invalidate();
        r1.b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0073, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x01b8, code lost:
    
        if (r4 != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x01be, code lost:
    
        if (super.onTouchEvent(r20) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x01c0, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
    
        if (r20.getAction() == 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0079, code lost:
    
        r5 = r1.o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
    
        if (r5 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
    
        r5 = r1.p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008c, code lost:
    
        if (r5 != null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008e, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
    
        r5 = (int) (r20.getX() - r4.J);
        r9 = (int) ((r20.getY() - r4.K) - (r10 + r9));
        r10 = r1.e.getLineForVertical(r9);
        r5 = r5;
        r11 = r1.e.getOffsetForHorizontal(r10, r5);
        r12 = r1.e.getLineLeft(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c3, code lost:
    
        if (r12 > r5) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ce, code lost:
    
        if ((r1.e.getLineWidth(r10) + r12) < r5) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d0, code lost:
    
        if (r9 < 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d8, code lost:
    
        if (r9 > r1.e.getHeight()) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00da, code lost:
    
        r5 = new android.text.SpannableString(r1.n);
        r9 = (android.text.style.CharacterStyle[]) r5.getSpans(r11, r11, android.text.style.ClickableSpan.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e9, code lost:
    
        if (r9 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ec, code lost:
    
        if (r9.length != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f6, code lost:
    
        if (r9 == null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f9, code lost:
    
        if (r9.length == 0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00fb, code lost:
    
        r10 = r9[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0101, code lost:
    
        if (r20.getAction() != 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0103, code lost:
    
        r3.e(true);
        r1.b = null;
        r13 = new ld6(r9[0], null, r20.getX(), r20.getY(), 0);
        r1.a = r13;
        r13.d(aje.q1(0.2f, -1));
        r3.a(r1.a, null);
        r9 = r5.getSpanStart(r1.a.i);
        r12 = r5.getSpanEnd(r1.a.i);
        r13 = r1.a.b();
        r13.d(r1.e, r9, r4.getPaddingTop());
        r1.e.getSelectionPath(r9, r12, r13);
        r9 = r1.a;
        r6.c0.e(false);
        r4.postDelayed(new oeb(r1, r9, 7), android.view.ViewConfiguration.getLongPressTimeout());
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x016e, code lost:
    
        if (r1.a != null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0170, code lost:
    
        if (r4 != false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0172, code lost:
    
        r5 = (nn[]) r5.getSpans(r11, r11, nn.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x017a, code lost:
    
        if (r5 == null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x017d, code lost:
    
        if (r5.length == 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x017f, code lost:
    
        r9 = r5[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0185, code lost:
    
        if (r20.getAction() != 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0187, code lost:
    
        r1.a = null;
        r1.b = r5[0];
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0198, code lost:
    
        if (r20.getAction() != 1) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x019a, code lost:
    
        r3.e(true);
        r3 = r1.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x019f, code lost:
    
        if (r3 == null) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01a1, code lost:
    
        r3 = r3.i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01a3, code lost:
    
        if (r3 != r10) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01a5, code lost:
    
        r6.G(r3, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01b2, code lost:
    
        r1.a = null;
        r1.b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01a9, code lost:
    
        r3 = r1.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01ab, code lost:
    
        if (r3 == null) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01ad, code lost:
    
        if (r3 != r9) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01af, code lost:
    
        r6.F(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x018f, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0168, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x016a, code lost:
    
        r4 = false;
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00ee, code lost:
    
        r9 = (android.text.style.CharacterStyle[]) r5.getSpans(r11, r11, g3f.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0191, code lost:
    
        r4 = false;
        r9 = null;
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0090, code lost:
    
        r9 = nm.M(8.0f) + r5.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0081, code lost:
    
        r10 = nm.M(8.0f) + r5.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x004a, code lost:
    
        if (r20.getAction() != 0) goto L14;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        efb[] efbVarArr;
        if (!this.O.v0 && (efbVarArr = this.r) != null) {
            efb efbVar = efbVarArr[0];
            if (efbVar.e != null) {
                hd6 hd6Var = efbVar.c;
                ffb ffbVar = efbVar.v;
                StaticLayout staticLayout = ffbVar.w;
                gfb gfbVar = ffbVar.O;
                if (staticLayout != null) {
                    RectF rectF = nm.P;
                    float f = ffbVar.n;
                    rectF.set(f, ffbVar.h, staticLayout.getWidth() + f, ffbVar.h + ffbVar.w.getHeight());
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        boolean z2 = z != isPressed();
        super.setPressed(z);
        if (z2) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.O.invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        efb efbVar;
        bfb bfbVar;
        bfb bfbVar2;
        bfb bfbVar3;
        bfb bfbVar4;
        efb[] efbVarArr = this.r;
        efb efbVar2 = efbVarArr[0];
        if ((efbVar2 == null || (efbVar2.s != drawable && (((bfbVar3 = efbVar2.o) == null || bfbVar3.j != drawable) && ((bfbVar4 = efbVar2.p) == null || bfbVar4.j != drawable)))) && ((efbVar = efbVarArr[1]) == null || (efbVar.s != drawable && (((bfbVar = efbVar.o) == null || bfbVar.j != drawable) && ((bfbVar2 = efbVar.p) == null || bfbVar2.j != drawable))))) {
            return super.verifyDrawable(drawable);
        }
        return true;
    }
}
