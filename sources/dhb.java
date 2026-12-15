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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class dhb extends View implements nwb {
    private Path E;
    public final boolean F;
    public int G;
    public int H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public final /* synthetic */ ehb L;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final chb[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dhb(ehb ehbVar, Context context) {
        super(context);
        this.L = ehbVar;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        this.r = new chb[]{new chb(this), null};
        this.s = 0;
        this.E = new Path();
        this.F = true;
        this.J = false;
        textPaint.setColor(-1);
        textPaint.linkColor = -1;
        textPaint.setTextSize(bm.M(15.0f));
        textPaint2.setColor(-1);
        textPaint2.setTypeface(bm.o());
        textPaint2.setTextSize(bm.M(16.0f));
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, bm.M(16.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public static StaticLayout a(int i, TextPaint textPaint, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT < 24) {
            return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setBreakStrategy(0).setHyphenationFrequency(0);
        if (hi6.a0) {
            alignment = kab.a();
        } else {
            Layout.Alignment[] alignmentArr = kab.a;
            alignment = alignmentArr.length >= 5 ? alignmentArr[3] : Layout.Alignment.ALIGN_NORMAL;
        }
        return hyphenationFrequency.setAlignment(alignment).build();
    }

    public final void b(CharSequence charSequence, zgb zgbVar, zgb zgbVar2, boolean z, boolean z2) {
        if (charSequence == null) {
            charSequence = "";
        }
        chb[] chbVarArr = this.r;
        CharSequence charSequence2 = chbVarArr[0].n;
        Pattern pattern = py6.U1;
        if ((charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) ? false : py6.M(py6.d0(dlc.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), py6.d0(dlc.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true))) {
            chb chbVar = chbVarArr[0];
            if (chbVar.o == zgbVar && chbVar.p == zgbVar2) {
                chbVar.q = z;
                invalidate();
                return;
            }
        }
        this.y = false;
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.J = false;
        if (!z2) {
            chbVarArr[0].g(charSequence, zgbVar, zgbVar2);
            chbVarArr[0].q = z;
            invalidate();
            this.I = 0.0f;
            return;
        }
        if (chbVarArr[1] == null) {
            chbVarArr[1] = new chb(this);
        }
        chb chbVar2 = chbVarArr[1];
        chb chbVar3 = chbVarArr[0];
        chbVar2.g(chbVar3.n, chbVar3.o, chbVar3.p);
        chb chbVar4 = chbVarArr[1];
        chb chbVar5 = chbVarArr[0];
        chbVar4.q = chbVar5.q;
        chbVar4.r.e(true, chbVar5.r.c);
        chbVarArr[0].g(charSequence, zgbVar, zgbVar2);
        chb chbVar6 = chbVarArr[0];
        chbVar6.q = z;
        chbVar6.r.e(true, 0.0f);
        this.I = 1.0f;
        ValueAnimator valueAnimator2 = this.K;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.J = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, 0.0f);
        this.K = ofFloat;
        ofFloat.addUpdateListener(new daa(this, (byte) 26));
        this.K.addListener(new hcb(this, (byte) 5));
        this.K.setDuration(180L);
        this.K.setInterpolator(f73.g);
        this.K.start();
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
    /* JADX WARN: Type inference failed for: r8v14, types: [zgb] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        chb[] chbVarArr;
        chb chbVar;
        ?? r13;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        Layout staticTextLayout;
        chb chbVar2;
        chb chbVar3;
        boolean contains;
        ?? r132;
        zgb zgbVar;
        boolean z5;
        ehb ehbVar = this.L;
        owb owbVar = ehbVar.W;
        if (motionEvent.getAction() == 0) {
            ehbVar.g0 = motionEvent.getX();
            ehbVar.h0 = motionEvent.getY();
        }
        ehbVar.i0 = motionEvent.getX();
        ehbVar.j0 = motionEvent.getY();
        if (this.w != null) {
            RectF rectF = bm.P;
            float f = this.n;
            rectF.set(f, this.h, r4.getWidth() + f, this.h + this.w.getHeight());
            if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                z = false;
                chbVarArr = this.r;
                chbVar = chbVarArr[0];
                if (chbVar != null || (zgbVar = chbVar.o) == null) {
                    r13 = 0;
                    z2 = false;
                    i = 0;
                } else {
                    i = bm.M(8.0f) + zgbVar.b();
                    RectF rectF2 = bm.P;
                    int i2 = this.G;
                    int i3 = this.H;
                    zgb zgbVar2 = chbVarArr[0].o;
                    rectF2.set(i2, i3, i2 + zgbVar2.x, zgbVar2.b() + i3);
                    z2 = rectF2.contains(motionEvent.getX(), motionEvent.getY());
                    if (z2) {
                        z = false;
                    }
                    if (motionEvent.getAction() == 0 && z2) {
                        chbVarArr[0].o.e(motionEvent.getX(), motionEvent.getY(), true);
                        r13 = 0;
                    } else if (motionEvent.getAction() == 2) {
                        zgb zgbVar3 = chbVarArr[0].o;
                        if (zgbVar3.i.i && !z2) {
                            r13 = 0;
                            zgbVar3.e(motionEvent.getX(), motionEvent.getY(), false);
                        }
                        r13 = 0;
                    } else {
                        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                            if (motionEvent.getAction() == 1 && z2) {
                                z5 = false;
                                z5 = false;
                                zgb zgbVar4 = chbVarArr[0].o;
                                if (zgbVar4.i.i) {
                                    ehbVar.I(zgbVar4);
                                }
                            } else {
                                z5 = false;
                            }
                            chbVarArr[z5 ? 1 : 0].o.e(motionEvent.getX(), motionEvent.getY(), z5);
                            r13 = z5;
                        }
                        r13 = 0;
                    }
                }
                if (!z2 && (chbVar3 = chbVarArr[r13]) != null && chbVar3.p != null) {
                    RectF rectF3 = bm.P;
                    float f2 = this.G;
                    float X1 = (bm.X1(this.x, chbVar3.m, chbVar3.l) + this.H) - chbVarArr[0].p.b();
                    int i4 = this.G;
                    chb chbVar4 = chbVarArr[0];
                    rectF3.set(f2, X1, i4 + chbVar4.p.x, bm.X1(this.x, chbVar4.m, chbVar4.l) + this.H);
                    contains = rectF3.contains(motionEvent.getX(), motionEvent.getY());
                    if (contains) {
                        z = false;
                    }
                    if (motionEvent.getAction() != 0 && contains) {
                        chbVarArr[0].p.e(motionEvent.getX(), motionEvent.getY(), true);
                    } else if (motionEvent.getAction() != 2) {
                        zgb zgbVar5 = chbVarArr[0].p;
                        if (zgbVar5.i.i && !contains) {
                            zgbVar5.e(motionEvent.getX(), motionEvent.getY(), false);
                        }
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        if (motionEvent.getAction() == 1 && contains) {
                            r132 = 0;
                            r132 = 0;
                            zgb zgbVar6 = chbVarArr[0].p;
                            if (zgbVar6.i.i) {
                                ehbVar.I(zgbVar6);
                            }
                        } else {
                            r132 = 0;
                        }
                        chbVarArr[r132].p.e(motionEvent.getX(), motionEvent.getY(), r132);
                    }
                    if (contains) {
                        return true;
                    }
                }
                if (z && (ehbVar.v0 || (chbVar2 = chbVarArr[0]) == null || chbVar2.g == null)) {
                    float f3 = this.G;
                    float f4 = this.H + i;
                    Rect rect = owbVar.B;
                    dhb dhbVar = owbVar.p0;
                    staticTextLayout = dhbVar.getStaticTextLayout();
                    if (staticTextLayout != null) {
                        rect.setEmpty();
                        owbVar.X = null;
                    } else {
                        owbVar.X = dhbVar;
                        int i5 = (int) f3;
                        owbVar.c = i5;
                        int i6 = (int) f4;
                        owbVar.d = i6;
                        nl2 nl2Var = owbVar.a0;
                        nl2Var.d = staticTextLayout;
                        nl2Var.c = f3;
                        nl2Var.b = f4;
                        nl2Var.a = 0;
                        rect.set(i5, i6, (int) (f3 + staticTextLayout.getWidth()), (int) (f4 + staticTextLayout.getHeight()));
                    }
                    owbVar.L(motionEvent);
                }
                if (owbVar.w() && z && this.F) {
                    z4 = false;
                    if (((GestureDetector) ((wl4) chbVarArr[0].k.d).b).onTouchEvent(motionEvent)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        owbVar.e(false);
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
        chbVarArr = this.r;
        chbVar = chbVarArr[0];
        if (chbVar != null) {
        }
        r13 = 0;
        z2 = false;
        i = 0;
        if (!z2) {
            RectF rectF32 = bm.P;
            float f22 = this.G;
            float X12 = (bm.X1(this.x, chbVar3.m, chbVar3.l) + this.H) - chbVarArr[0].p.b();
            int i42 = this.G;
            chb chbVar42 = chbVarArr[0];
            rectF32.set(f22, X12, i42 + chbVar42.p.x, bm.X1(this.x, chbVar42.m, chbVar42.l) + this.H);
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
            float f32 = this.G;
            float f42 = this.H + i;
            Rect rect2 = owbVar.B;
            dhb dhbVar2 = owbVar.p0;
            staticTextLayout = dhbVar2.getStaticTextLayout();
            if (staticTextLayout != null) {
            }
            owbVar.L(motionEvent);
        }
        if (owbVar.w()) {
        }
        z3 = true;
        z4 = false;
        if (super.dispatchTouchEvent(motionEvent)) {
            return z3;
        }
    }

    public float getAnimatedHeight() {
        int i = this.H << 1;
        chb[] chbVarArr = this.r;
        int i2 = chbVarArr[0].l;
        return bm.X1(this.I, i2, chbVarArr[1] != null ? r1.l : 0) + i;
    }

    public Paint getPaint() {
        return this.c;
    }

    @Override // nwb
    public Layout getStaticTextLayout() {
        return this.r[0].e;
    }

    @Override // nwb
    public CharSequence getText() {
        return this.r[0].n;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        chb chbVar = this.r[0];
        dhb dhbVar = chbVar.v;
        bn.release(dhbVar, chbVar.d);
        bn.release(dhbVar, chbVar.f);
        if (chbVar.h == null) {
            return;
        }
        while (true) {
            ahb[] ahbVarArr = chbVar.h;
            if (i >= ahbVarArr.length) {
                return;
            }
            ahb ahbVar = ahbVarArr[i];
            if (ahbVar != null) {
                bn.release(dhbVar, ahbVar.a);
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.w != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), rv7.d4, 31);
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        chb[] chbVarArr = this.r;
        chbVarArr[0].b(canvas2, 1.0f - this.I);
        chb chbVar = chbVarArr[1];
        if (chbVar != null) {
            chbVar.b(canvas2, this.I);
        }
        if (this.w != null) {
            float scrollY = this.h + this.L.getScrollY();
            int i = (int) ((1.0f - Utilities.i(this.x / 0.5f, 1.0f, 0.0f)) * 255.0f);
            Paint paint = this.f;
            paint.setAlpha(i);
            Paint paint2 = this.e;
            paint2.setAlpha(i);
            this.d.setAlpha(i);
            canvas2.save();
            canvas2.translate(this.n - bm.M(32.0f), scrollY);
            canvas2.drawRect(0.0f, 0.0f, bm.M(32.0f), this.w.getHeight() + this.H, paint);
            canvas2.restore();
            canvas2.drawRect(this.n - bm.M(16.0f), scrollY, getMeasuredWidth(), this.w.getHeight() + scrollY + this.H, paint2);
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
        this.G = bm.M(16.0f);
        this.H = bm.M(8.0f);
        int i4 = this.s;
        chb[] chbVarArr = this.r;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.G << 1));
            chbVarArr[0].e(max);
            chb chbVar = chbVarArr[1];
            if (chbVar != null) {
                chbVar.e(max);
            }
        }
        int i5 = this.H << 1;
        int i6 = chbVarArr[0].l;
        chb chbVar2 = chbVarArr[1];
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.X1(this.I, i6, chbVar2 != null ? chbVar2.l : 0) + i5, TLObject.FLAG_30));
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
    /* JADX WARN: Code restructure failed: missing block: B:19:0x01b9, code lost:
    
        if (r4 != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x01bf, code lost:
    
        if (super.onTouchEvent(r20) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x01c1, code lost:
    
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
    
        r5 = (int) (r20.getX() - r4.G);
        r9 = (int) ((r20.getY() - r4.H) - (r10 + r9));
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
        r13 = new gd6(r9[0], null, r20.getX(), r20.getY(), 0);
        r1.a = r13;
        r13.d(cyb.p1(0.2f, -1));
        r3.a(r1.a, null);
        r9 = r5.getSpanStart(r1.a.i);
        r12 = r5.getSpanEnd(r1.a.i);
        r13 = r1.a.b();
        r13.d(r1.e, r9, r4.getPaddingTop());
        r1.e.getSelectionPath(r9, r12, r13);
        r9 = r1.a;
        r6.W.e(false);
        r4.postDelayed(new seb((java.lang.Object) r1, (java.lang.Object) r9, (byte) 18), android.view.ViewConfiguration.getLongPressTimeout());
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x016f, code lost:
    
        if (r1.a != null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0171, code lost:
    
        if (r4 != false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0173, code lost:
    
        r5 = (bn[]) r5.getSpans(r11, r11, bn.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x017b, code lost:
    
        if (r5 == null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x017e, code lost:
    
        if (r5.length == 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0180, code lost:
    
        r9 = r5[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0186, code lost:
    
        if (r20.getAction() != 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0188, code lost:
    
        r1.a = null;
        r1.b = r5[0];
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0199, code lost:
    
        if (r20.getAction() != 1) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x019b, code lost:
    
        r3.e(true);
        r3 = r1.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01a0, code lost:
    
        if (r3 == null) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01a2, code lost:
    
        r3 = r3.i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01a4, code lost:
    
        if (r3 != r10) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01a6, code lost:
    
        r6.G(r3, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01b3, code lost:
    
        r1.a = null;
        r1.b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01aa, code lost:
    
        r3 = r1.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01ac, code lost:
    
        if (r3 == null) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01ae, code lost:
    
        if (r3 != r9) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01b0, code lost:
    
        r6.F(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0190, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0169, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x016b, code lost:
    
        r4 = false;
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00ee, code lost:
    
        r9 = (android.text.style.CharacterStyle[]) r5.getSpans(r11, r11, jic.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0192, code lost:
    
        r4 = false;
        r9 = null;
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0090, code lost:
    
        r9 = bm.M(8.0f) + r5.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0081, code lost:
    
        r10 = bm.M(8.0f) + r5.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x004a, code lost:
    
        if (r20.getAction() != 0) goto L14;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        chb[] chbVarArr;
        if (!this.L.s0 && (chbVarArr = this.r) != null) {
            chb chbVar = chbVarArr[0];
            if (chbVar.e != null) {
                cd6 cd6Var = chbVar.c;
                dhb dhbVar = chbVar.v;
                StaticLayout staticLayout = dhbVar.w;
                ehb ehbVar = dhbVar.L;
                if (staticLayout != null) {
                    RectF rectF = bm.P;
                    float f = dhbVar.n;
                    rectF.set(f, dhbVar.h, staticLayout.getWidth() + f, dhbVar.h + dhbVar.w.getHeight());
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
            this.L.invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        chb chbVar;
        zgb zgbVar;
        zgb zgbVar2;
        zgb zgbVar3;
        zgb zgbVar4;
        chb[] chbVarArr = this.r;
        chb chbVar2 = chbVarArr[0];
        if ((chbVar2 == null || (chbVar2.s != drawable && (((zgbVar3 = chbVar2.o) == null || zgbVar3.j != drawable) && ((zgbVar4 = chbVar2.p) == null || zgbVar4.j != drawable)))) && ((chbVar = chbVarArr[1]) == null || (chbVar.s != drawable && (((zgbVar = chbVar.o) == null || zgbVar.j != drawable) && ((zgbVar2 = chbVar.p) == null || zgbVar2.j != drawable))))) {
            return super.verifyDrawable(drawable);
        }
        return true;
    }
}
