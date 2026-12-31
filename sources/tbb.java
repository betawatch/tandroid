// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Random;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class tbb extends FrameLayout implements View.OnClickListener {
    public final un H;
    private final Path I;
    public Bitmap J;
    public boolean K;
    public rbb a;
    public rbb b;
    public wj5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final eb8 h;
    public final j63 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final un y;

    public tbb(Context context, eb8 eb8Var, j63 j63Var) {
        super(context);
        this.a = null;
        this.b = null;
        this.c = null;
        this.e = new Matrix();
        this.f = new float[2];
        this.s = new Rect();
        this.w = new RectF();
        Paint paint = new Paint(1);
        this.x = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        this.I = new Path();
        this.K = false;
        this.h = eb8Var;
        this.n = j63Var;
        this.y = new un(eb8Var, 0L, 120L, new LinearInterpolator());
        this.H = new un(eb8Var, 0L, 360L, t43.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(bbb bbbVar) {
        if (bbbVar == null || bbbVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < bbbVar.T0.size(); i++) {
            if (((zlf) bbbVar.T0.get(i)).N instanceof bac) {
                arrayList.add(((zlf) bbbVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(e0d e0dVar, by3 by3Var) {
        d(e0dVar, e0dVar != null ? e0dVar.media_areas : null, by3Var);
    }

    public final void d(e0d e0dVar, ArrayList arrayList, by3 by3Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        wj5 wj5Var = this.c;
        if (wj5Var != null) {
            wj5Var.f(true);
            this.c = null;
        }
        int i = 0;
        while (true) {
            int childCount = getChildCount();
            frameLayout = this.d;
            if (i >= childCount) {
                break;
            }
            View childAt = getChildAt(i);
            if (childAt != frameLayout) {
                removeView(childAt);
                i--;
            }
            i++;
        }
        this.b = null;
        this.H.f(true, 0.0f);
        invalidate();
        b(false);
        this.r = arrayList;
        if (arrayList == null) {
            return;
        }
        this.K = false;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            r9c r9cVar = (r9c) arrayList.get(i2);
            if (r9cVar != null && r9cVar.coordinates != null) {
                if (r9cVar instanceof bac) {
                    wcb wcbVar = new wcb(getContext(), this, (bac) r9cVar, by3Var);
                    if (e0dVar != null) {
                        wcbVar.c(e0dVar.views, false);
                    }
                    u8i.a(wcbVar);
                    view = wcbVar;
                } else if (r9cVar instanceof eac) {
                    eac eacVar = (eac) r9cVar;
                    a6g a6gVar = new a6g();
                    a6gVar.c = eacVar.emoji;
                    a6gVar.d = (float) eacVar.temperature_c;
                    lh6 lh6Var = new lh6(getContext(), pm.p);
                    lh6Var.setMaxWidth(pm.q.x);
                    lh6Var.setIsVideo(true);
                    lh6Var.d(zhf.w0, a6gVar.c);
                    lh6Var.setText(a6gVar.a());
                    lh6Var.e(3, eacVar.color);
                    view = new sbb(getContext(), lh6Var, r9cVar);
                } else {
                    view = new rbb(getContext(), this.h, r9cVar);
                }
                view.setOnClickListener(this);
                addView(view);
                double d = r9cVar.coordinates.w;
            }
        }
        frameLayout.bringToFront();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Canvas canvas2;
        RectF rectF;
        float f;
        if (view == this.d) {
            rbb rbbVar = this.b;
            float e = this.y.e((rbbVar == null || !rbbVar.s || rbbVar.x) ? false : true);
            rbb rbbVar2 = this.b;
            boolean z = rbbVar2 != null && rbbVar2.x;
            float e2 = this.H.e(z);
            RectF rectF2 = this.w;
            if (e > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ws7.d4, 31);
                canvas2.drawColor(ave.q1(e, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof rbb) {
                        un unVar = ((rbb) childAt).a;
                        rbb rbbVar3 = this.b;
                        float e3 = unVar.e(childAt == rbbVar3 && rbbVar3.s);
                        if (e3 > 0.0f) {
                            canvas2.save();
                            rectF.set(childAt.getX(), childAt.getY(), childAt.getX() + childAt.getMeasuredWidth(), childAt.getY() + childAt.getMeasuredHeight());
                            canvas2.rotate(childAt.getRotation(), rectF.centerX(), rectF.centerY());
                            int i2 = (int) (e3 * 255.0f);
                            Paint paint = this.x;
                            paint.setAlpha(i2);
                            canvas2.drawRoundRect(rectF, rectF.height() * 0.2f, rectF.height() * 0.2f, paint);
                            canvas2.restore();
                        }
                    }
                }
                f = 0.2f;
                canvas2.restore();
            } else {
                canvas2 = canvas;
                rectF = rectF2;
                f = 0.2f;
            }
            if ((z || e2 > 0.0f) && this.a != null) {
                Bitmap bitmap = this.J;
                if (bitmap == null) {
                    bitmap = ((cb8) this).M.getPlayingBitmap();
                    this.J = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(ave.q1(e2, 805306368));
                    canvas2.save();
                    this.I.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    rbb rbbVar4 = this.a;
                    float V1 = pm.V1(1.0f, (rbbVar4.y ? rbbVar4.r.a(0.05f) : 1.0f) * 1.05f, e2);
                    canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    s9c s9cVar = this.a.b.coordinates;
                    float measuredWidth = (s9cVar.flags & 1) != 0 ? (float) ((s9cVar.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
                    this.I.addRoundRect(rectF, measuredWidth, measuredWidth, Path.Direction.CW);
                    canvas2.clipPath(this.I);
                    RectF rectF3 = pm.P;
                    rectF3.set(0.0f, 0.0f, getWidth(), getHeight());
                    int width = this.J.getWidth();
                    int height = this.J.getHeight();
                    Rect rect = this.s;
                    rect.set(0, 0, width, height);
                    canvas2.rotate(-this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    canvas2.drawBitmap(this.J, rect, rectF3, (Paint) null);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.translate(this.a.getX(), this.a.getY());
                    canvas2.rotate(this.a.getRotation(), this.a.getPivotX(), this.a.getPivotY());
                    canvas2.scale(this.a.getScaleX() * V1, this.a.getScaleY() * V1, this.a.getPivotX(), this.a.getPivotY());
                    this.a.b(canvas2);
                    canvas2.restore();
                }
            } else {
                Bitmap bitmap2 = this.J;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                    this.J = null;
                }
            }
            invalidate();
        } else if (view instanceof rbb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((rbb) view).a(canvas);
            canvas.restore();
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        if (this.K) {
            return;
        }
        this.K = true;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof rbb) {
                rbb rbbVar = (rbb) childAt;
                jva jvaVar = rbbVar.L;
                if (rbbVar.w) {
                    pm.r(jvaVar);
                    pm.i3(jvaVar, 400L);
                }
            }
        }
    }

    public Bitmap getPlayingBitmap() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x040c  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        rbb rbbVar;
        float f;
        float f2;
        int i;
        ArrayList arrayList;
        float f3;
        float f4;
        boolean z2;
        if (view instanceof rbb) {
            int i2 = 3;
            float f5 = 2.0f;
            int i3 = 0;
            if (view instanceof wcb) {
                wcb wcbVar = (wcb) view;
                r9c r9cVar = wcbVar.b;
                xb8 xb8Var = ((cb8) this).M;
                boolean z3 = xb8Var.g1;
                wb8 wb8Var = xb8Var.s1;
                if (!z3 && wb8Var.a != null) {
                    p99 e = p99.e(r9cVar.reaction);
                    if (!e.equals(p99.e(wb8Var.a.sent_reaction))) {
                        xb8Var.y0(e);
                    }
                }
                wcbVar.performHapticFeedback(3);
                wcbVar.O.a.u0(false);
                by3 by3Var = xb8Var.O0;
                Random random = by3Var.h;
                FrameLayout frameLayout = by3Var.K;
                ArrayList arrayList2 = by3Var.J;
                if (arrayList2.size() <= 12) {
                    p99 e2 = p99.e(r9cVar.reaction);
                    String str = e2.f;
                    if (str == null) {
                        str = z77.V(en.e(by3Var.b, e2.g));
                    }
                    float measuredHeight = wcbVar.getMeasuredHeight();
                    float measuredWidth = wcbVar.getMeasuredWidth();
                    View view2 = (View) wcbVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f2 = view2.getWidth() * 0.4f;
                        f = f2;
                    } else {
                        f = measuredHeight;
                        f2 = measuredWidth;
                    }
                    String p = by3.p(str);
                    int hashCode = wcbVar.hashCode();
                    boolean z4 = wcbVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (e2.f != null) {
                        boolean d = by3Var.d(p, hashCode, null, null, -1, false, false, f2, f, z4);
                        i = hashCode;
                        f3 = f2;
                        f4 = f;
                        z2 = z4;
                        if (d) {
                            if (arrayList2.isEmpty()) {
                                return;
                            }
                            ay3 ay3Var = (ay3) c50.g(1, arrayList2);
                            ay3Var.getClass();
                            ay3Var.e = f4;
                            ay3Var.d = f3;
                            ay3Var.a = wcbVar.getTranslationX() - (ay3Var.d / 2.0f);
                            float translationY = wcbVar.getTranslationY();
                            float f6 = ay3Var.d;
                            ay3Var.b = translationY - (1.5f * f6);
                            boolean z5 = ay3Var.m;
                            float f7 = ay3Var.a;
                            if (z5) {
                                ay3Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                ay3Var.a = ((-f6) * 0.2f) + f7;
                                return;
                            }
                        }
                        arrayList = arrayList2;
                    } else {
                        i = hashCode;
                        arrayList = arrayList2;
                        f3 = f2;
                        f4 = f;
                        z2 = z4;
                    }
                    if (e2.g == 0 || wcbVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i4 = 0;
                    while (i3 < arrayList.size()) {
                        by3 by3Var2 = by3Var;
                        float f8 = f5;
                        if (((ay3) arrayList.get(i3)).k == e2.g) {
                            i4++;
                        }
                        i3++;
                        by3Var = by3Var2;
                        f5 = f8;
                    }
                    float f9 = f5;
                    by3 by3Var3 = by3Var;
                    if (i4 < 4) {
                        ay3 ay3Var2 = new ay3();
                        ay3Var2.j = gn.a(wcbVar.getAnimatedEmojiDrawable(), true, true);
                        if (!ay3Var2.i) {
                            ay3Var2.f = ((random.nextInt() % 101) / 100.0f) * (f3 / 4.0f);
                            ay3Var2.g = ((random.nextInt() % 101) / 100.0f) * (f4 / 4.0f);
                        }
                        ay3Var2.p = i;
                        ay3Var2.q = null;
                        ay3Var2.k = e2.g;
                        ay3Var2.m = z2;
                        ay3Var2.e = f4;
                        ay3Var2.d = f3;
                        ay3Var2.a = wcbVar.getTranslationX() - (ay3Var2.d / f9);
                        float translationY2 = wcbVar.getTranslationY();
                        float f10 = ay3Var2.d;
                        ay3Var2.b = translationY2 - (1.5f * f10);
                        ay3Var2.a = ((-f10) * 1.8f) + ay3Var2.a;
                        if (by3Var3.n) {
                            ay3Var2.j.f(frameLayout);
                        }
                        arrayList.add(ay3Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                pm.i3(new jva(this, (byte) 27), 200L);
                r9c r9cVar2 = this.b.b;
                if (r9cVar2 instanceof x9c) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((x9c) this.b.b).channel_id);
                    bundle.putInt("message_id", ((x9c) this.b.b).msg_id);
                    ((cb8) this).L.L(new wu1(bundle));
                    this.b = null;
                    invalidate();
                    return;
                }
                if (r9cVar2 instanceof cac) {
                    j4h.u(getContext(), ((cac) this.b.b).url);
                    this.b = null;
                    invalidate();
                    return;
                }
                if (r9cVar2 instanceof aac) {
                    String str2 = ((aac) r9cVar2).slug;
                    j4h.u(getContext(), "https://" + gg7.w1(zhf.w0).S2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                bw8 bw8Var = new bw8(i2, (byte) 2);
                bw8Var.w = true;
                bw8Var.W0 = this.b.b;
                bw8Var.setResourceProvider(this.n);
                thc thcVar = new thc();
                r9c r9cVar3 = this.b.b;
                if (r9cVar3 instanceof dac) {
                    dac dacVar = (dac) r9cVar3;
                    mgc mgcVar = new mgc();
                    mgcVar.venue_id = dacVar.venue_id;
                    mgcVar.venue_type = dacVar.venue_type;
                    mgcVar.title = dacVar.title;
                    mgcVar.address = dacVar.address;
                    mgcVar.provider = dacVar.provider;
                    mgcVar.geo = dacVar.geo;
                    thcVar.media = mgcVar;
                } else if (!(r9cVar3 instanceof y9c)) {
                    this.b = null;
                    invalidate();
                    return;
                } else {
                    bw8Var.X0 = true;
                    xfc xfcVar = new xfc();
                    xfcVar.geo = ((y9c) r9cVar3).geo;
                    thcVar.media = xfcVar;
                }
                bw8Var.Y0 = false;
                bw8Var.O0(new z77(zhf.w0, thcVar, false, false));
                ((cb8) this).L.L(bw8Var);
                this.b = null;
                invalidate();
                return;
            }
            rbb rbbVar2 = (rbb) view;
            this.a = rbbVar2;
            this.b = rbbVar2;
            invalidate();
            wj5 wj5Var = this.c;
            if (wj5Var != null) {
                wj5Var.f(true);
                this.c = null;
            }
            wj5 wj5Var2 = new wj5(getContext(), 0);
            Paint paint = new Paint(1);
            wj5Var2.f0 = paint;
            paint.setPathEffect(new CornerPathEffect(wj5Var2.w));
            rq9 rq9Var = new rq9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new vj5(wj5Var2, r7));
            wj5Var2.e0 = rq9Var;
            rq9Var.setCallback(wj5Var2);
            wj5Var2.q(0.0f, this.b.getTranslationX() - pm.M(8.0f));
            wj5Var2.d = 5000L;
            this.c = wj5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            r9c r9cVar4 = this.b.b;
            if (r9cVar4 instanceof x9c) {
                spannableStringBuilder.append((CharSequence) rf6.M0(2131743861, null));
            } else if (r9cVar4 instanceof aac) {
                spannableStringBuilder.append((CharSequence) rf6.M0(2131743863, null));
            } else {
                if (r9cVar4 instanceof cac) {
                    wj5Var2.r(true);
                    spannableStringBuilder.append((CharSequence) rf6.M0(2131744007, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    cac cacVar = (cac) this.b.b;
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append(TextUtils.ellipsize(cacVar.url, this.c.getTextPaint(), pm.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(ave.q1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new xh8((byte) 1), length, spannableStringBuilder.length(), 33);
                    wj5Var2.o(11.0f, 7.0f, 11.0f, 7.0f);
                    z = true;
                    SpannableString spannableString = new SpannableString(">");
                    fn2 fn2Var = new fn2(R.drawable.photos_arrow, 0);
                    float M = pm.M(!z ? 1.0f : 2.0f);
                    float M2 = pm.M(!z ? 0.0f : 1.0f);
                    fn2Var.r = M;
                    fn2Var.s = M2;
                    spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
                    SpannableString spannableString2 = new SpannableString("<");
                    fn2 fn2Var2 = new fn2(R.drawable.attach_arrow_right, 0);
                    float M3 = pm.M(!z ? -1.0f : -2.0f);
                    float M4 = pm.M(z ? 0.0f : 1.0f);
                    fn2Var2.r = M3;
                    fn2Var2.s = M4;
                    fn2Var2.L = -1.0f;
                    fn2Var2.M = 1.0f;
                    spannableString2.setSpan(fn2Var2, 0, spannableString2.length(), 33);
                    if (pm.N1(spannableStringBuilder)) {
                        spannableString = spannableString2;
                    }
                    pm.L2(spannableStringBuilder, spannableString, ">");
                    wj5Var2.v(spannableStringBuilder);
                    wj5Var2.u0 = new q8b(this, wj5Var2, (byte) 18);
                    float f11 = !z ? 100 : 50;
                    r7 = this.b.getTranslationY() - ((float) pm.M(f11)) < ((float) pm.M(100.0f)) ? (byte) 1 : (byte) 0;
                    wj5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
                    rbbVar = this.b;
                    if ((rbbVar.b instanceof x9c) || (r7 == 0 ? (rbbVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - pm.M(f11) >= pm.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + rbbVar.getTranslationY() <= getMeasuredHeight() - pm.M(120.0f))) {
                        rbb rbbVar3 = this.b;
                        if (r7 == 0) {
                            wj5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + rbbVar3.getTranslationY());
                        } else {
                            wj5Var2.setTranslationY((rbbVar3.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - pm.M(f11));
                        }
                    } else {
                        wj5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    wj5Var2.setOnClickListener(new nea(this, (byte) 21));
                    wj5Var2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
                    this.d.addView(wj5Var2, g2i.c(f11, -1));
                    wj5Var2.y();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) rf6.M0(2131743862, null));
            }
            z = false;
            SpannableString spannableString3 = new SpannableString(">");
            fn2 fn2Var3 = new fn2(R.drawable.photos_arrow, 0);
            float M5 = pm.M(!z ? 1.0f : 2.0f);
            float M22 = pm.M(!z ? 0.0f : 1.0f);
            fn2Var3.r = M5;
            fn2Var3.s = M22;
            spannableString3.setSpan(fn2Var3, 0, spannableString3.length(), 33);
            SpannableString spannableString22 = new SpannableString("<");
            fn2 fn2Var22 = new fn2(R.drawable.attach_arrow_right, 0);
            float M32 = pm.M(!z ? -1.0f : -2.0f);
            float M42 = pm.M(z ? 0.0f : 1.0f);
            fn2Var22.r = M32;
            fn2Var22.s = M42;
            fn2Var22.L = -1.0f;
            fn2Var22.M = 1.0f;
            spannableString22.setSpan(fn2Var22, 0, spannableString22.length(), 33);
            if (pm.N1(spannableStringBuilder)) {
            }
            pm.L2(spannableStringBuilder, spannableString3, ">");
            wj5Var2.v(spannableStringBuilder);
            wj5Var2.u0 = new q8b(this, wj5Var2, (byte) 18);
            float f112 = !z ? 100 : 50;
            if (this.b.getTranslationY() - ((float) pm.M(f112)) < ((float) pm.M(100.0f))) {
            }
            wj5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
            rbbVar = this.b;
            if (rbbVar.b instanceof x9c) {
            }
            rbb rbbVar32 = this.b;
            if (r7 == 0) {
            }
            wj5Var2.setOnClickListener(new nea(this, (byte) 21));
            wj5Var2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
            this.d.addView(wj5Var2, g2i.c(f112, -1));
            wj5Var2.y();
            b(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.J;
        if (bitmap != null) {
            bitmap.recycle();
            this.J = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt == this.d) {
                childAt.layout(0, 0, i3 - i, i4 - i2);
            } else if (childAt instanceof rbb) {
                rbb rbbVar = (rbb) childAt;
                r9c r9cVar = rbbVar.b;
                int measuredWidth = rbbVar.getMeasuredWidth();
                int measuredHeight = rbbVar.getMeasuredHeight();
                rbbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                rbbVar.setTranslationX((float) ((r9cVar.coordinates.x / 100.0d) * getMeasuredWidth()));
                rbbVar.setTranslationY((float) ((r9cVar.coordinates.y / 100.0d) * getMeasuredHeight()));
                rbbVar.setRotation((float) r9cVar.coordinates.rotation);
            } else if (childAt instanceof sbb) {
                sbb sbbVar = (sbb) childAt;
                r9c r9cVar2 = sbbVar.a;
                int measuredWidth2 = sbbVar.getMeasuredWidth();
                int measuredHeight2 = sbbVar.getMeasuredHeight();
                sbbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                sbbVar.setTranslationX((float) ((r9cVar2.coordinates.x / 100.0d) * getMeasuredWidth()));
                sbbVar.setTranslationY((float) ((r9cVar2.coordinates.y / 100.0d) * getMeasuredHeight()));
                sbbVar.setRotation((float) r9cVar2.coordinates.rotation);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            FrameLayout frameLayout = this.d;
            if (childAt == frameLayout) {
                frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof rbb) {
                rbb rbbVar = (rbb) getChildAt(i3);
                rbbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((rbbVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((rbbVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof sbb) {
                sbb sbbVar = (sbb) getChildAt(i3);
                sbbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((sbbVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((sbbVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        wj5 wj5Var;
        if (getChildCount() == 0 || (wj5Var = this.c) == null || !wj5Var.c0) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            wj5 wj5Var2 = this.c;
            if (wj5Var2 != null) {
                wj5Var2.f(true);
                this.c = null;
            }
            this.b = null;
            invalidate();
            b(false);
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
