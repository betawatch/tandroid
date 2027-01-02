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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class k6b extends FrameLayout implements View.OnClickListener {
    public final un H;
    private final Path I;
    public Bitmap J;
    public boolean K;
    public i6b a;
    public i6b b;
    public yh5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final m88 h;
    public final e53 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final un y;

    public k6b(Context context, m88 m88Var, e53 e53Var) {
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
        this.h = m88Var;
        this.n = e53Var;
        this.y = new un(m88Var, 0L, 120L, new LinearInterpolator());
        this.H = new un(m88Var, 0L, 360L, q33.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(s5b s5bVar) {
        if (s5bVar == null || s5bVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < s5bVar.T0.size(); i++) {
            if (((zlf) s5bVar.T0.get(i)).N instanceof w8c) {
                arrayList.add(((zlf) s5bVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(i0d i0dVar, pw3 pw3Var) {
        d(i0dVar, i0dVar != null ? i0dVar.media_areas : null, pw3Var);
    }

    public final void d(i0d i0dVar, ArrayList arrayList, pw3 pw3Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        yh5 yh5Var = this.c;
        if (yh5Var != null) {
            yh5Var.f(true);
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
            m8c m8cVar = (m8c) arrayList.get(i2);
            if (m8cVar != null && m8cVar.coordinates != null) {
                if (m8cVar instanceof w8c) {
                    m7b m7bVar = new m7b(getContext(), this, (w8c) m8cVar, pw3Var);
                    if (i0dVar != null) {
                        m7bVar.c(i0dVar.views, false);
                    }
                    bai.a(m7bVar);
                    view = m7bVar;
                } else if (m8cVar instanceof z8c) {
                    z8c z8cVar = (z8c) m8cVar;
                    w5g w5gVar = new w5g();
                    w5gVar.c = z8cVar.emoji;
                    w5gVar.d = (float) z8cVar.temperature_c;
                    gf6 gf6Var = new gf6(getContext(), pm.p);
                    gf6Var.setMaxWidth(pm.q.x);
                    gf6Var.setIsVideo(true);
                    gf6Var.d(yhf.w0, w5gVar.c);
                    gf6Var.setText(w5gVar.a());
                    gf6Var.e(3, z8cVar.color);
                    view = new j6b(getContext(), gf6Var, m8cVar);
                } else {
                    view = new i6b(getContext(), this.h, m8cVar);
                }
                view.setOnClickListener(this);
                addView(view);
                double d = m8cVar.coordinates.w;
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
            i6b i6bVar = this.b;
            float e = this.y.e((i6bVar == null || !i6bVar.s || i6bVar.x) ? false : true);
            i6b i6bVar2 = this.b;
            boolean z = i6bVar2 != null && i6bVar2.x;
            float e2 = this.H.e(z);
            RectF rectF2 = this.w;
            if (e > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), jq7.d4, 31);
                canvas2.drawColor(eve.q1(e, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof i6b) {
                        un unVar = ((i6b) childAt).a;
                        i6b i6bVar3 = this.b;
                        float e3 = unVar.e(childAt == i6bVar3 && i6bVar3.s);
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
                    bitmap = ((l88) this).M.getPlayingBitmap();
                    this.J = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(eve.q1(e2, 805306368));
                    canvas2.save();
                    this.I.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    i6b i6bVar4 = this.a;
                    float V1 = pm.V1(1.0f, (i6bVar4.y ? i6bVar4.r.a(0.05f) : 1.0f) * 1.05f, e2);
                    canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    n8c n8cVar = this.a.b.coordinates;
                    float measuredWidth = (n8cVar.flags & 1) != 0 ? (float) ((n8cVar.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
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
        } else if (view instanceof i6b) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((i6b) view).a(canvas);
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
            if (childAt instanceof i6b) {
                i6b i6bVar = (i6b) childAt;
                kqa kqaVar = i6bVar.L;
                if (i6bVar.w) {
                    pm.r(kqaVar);
                    pm.i3(kqaVar, 400L);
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
        i6b i6bVar;
        float f;
        float f2;
        int i;
        ArrayList arrayList;
        float f3;
        float f4;
        boolean z2;
        if (view instanceof i6b) {
            int i2 = 3;
            float f5 = 2.0f;
            int i3 = 0;
            if (view instanceof m7b) {
                m7b m7bVar = (m7b) view;
                m8c m8cVar = m7bVar.b;
                f98 f98Var = ((l88) this).M;
                boolean z3 = f98Var.g1;
                e98 e98Var = f98Var.s1;
                if (!z3 && e98Var.a != null) {
                    a69 e = a69.e(m8cVar.reaction);
                    if (!e.equals(a69.e(e98Var.a.sent_reaction))) {
                        f98Var.y0(e);
                    }
                }
                m7bVar.performHapticFeedback(3);
                m7bVar.O.a.u0(false);
                pw3 pw3Var = f98Var.O0;
                Random random = pw3Var.h;
                FrameLayout frameLayout = pw3Var.K;
                ArrayList arrayList2 = pw3Var.J;
                if (arrayList2.size() <= 12) {
                    a69 e2 = a69.e(m8cVar.reaction);
                    String str = e2.f;
                    if (str == null) {
                        str = n57.V(en.e(pw3Var.b, e2.g));
                    }
                    float measuredHeight = m7bVar.getMeasuredHeight();
                    float measuredWidth = m7bVar.getMeasuredWidth();
                    View view2 = (View) m7bVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f2 = view2.getWidth() * 0.4f;
                        f = f2;
                    } else {
                        f = measuredHeight;
                        f2 = measuredWidth;
                    }
                    String p = pw3.p(str);
                    int hashCode = m7bVar.hashCode();
                    boolean z4 = m7bVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (e2.f != null) {
                        boolean d = pw3Var.d(p, hashCode, null, null, -1, false, false, f2, f, z4);
                        i = hashCode;
                        f3 = f2;
                        f4 = f;
                        z2 = z4;
                        if (d) {
                            if (arrayList2.isEmpty()) {
                                return;
                            }
                            ow3 ow3Var = (ow3) b50.g(1, arrayList2);
                            ow3Var.getClass();
                            ow3Var.e = f4;
                            ow3Var.d = f3;
                            ow3Var.a = m7bVar.getTranslationX() - (ow3Var.d / 2.0f);
                            float translationY = m7bVar.getTranslationY();
                            float f6 = ow3Var.d;
                            ow3Var.b = translationY - (1.5f * f6);
                            boolean z5 = ow3Var.m;
                            float f7 = ow3Var.a;
                            if (z5) {
                                ow3Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                ow3Var.a = ((-f6) * 0.2f) + f7;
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
                    if (e2.g == 0 || m7bVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i4 = 0;
                    while (i3 < arrayList.size()) {
                        pw3 pw3Var2 = pw3Var;
                        float f8 = f5;
                        if (((ow3) arrayList.get(i3)).k == e2.g) {
                            i4++;
                        }
                        i3++;
                        pw3Var = pw3Var2;
                        f5 = f8;
                    }
                    float f9 = f5;
                    pw3 pw3Var3 = pw3Var;
                    if (i4 < 4) {
                        ow3 ow3Var2 = new ow3();
                        ow3Var2.j = gn.a(m7bVar.getAnimatedEmojiDrawable(), true, true);
                        if (!ow3Var2.i) {
                            ow3Var2.f = ((random.nextInt() % 101) / 100.0f) * (f3 / 4.0f);
                            ow3Var2.g = ((random.nextInt() % 101) / 100.0f) * (f4 / 4.0f);
                        }
                        ow3Var2.p = i;
                        ow3Var2.q = null;
                        ow3Var2.k = e2.g;
                        ow3Var2.m = z2;
                        ow3Var2.e = f4;
                        ow3Var2.d = f3;
                        ow3Var2.a = m7bVar.getTranslationX() - (ow3Var2.d / f9);
                        float translationY2 = m7bVar.getTranslationY();
                        float f10 = ow3Var2.d;
                        ow3Var2.b = translationY2 - (1.5f * f10);
                        ow3Var2.a = ((-f10) * 1.8f) + ow3Var2.a;
                        if (pw3Var3.n) {
                            ow3Var2.j.f(frameLayout);
                        }
                        arrayList.add(ow3Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                pm.i3(new kqa(this, (byte) 26), 200L);
                m8c m8cVar2 = this.b.b;
                if (m8cVar2 instanceof s8c) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((s8c) this.b.b).channel_id);
                    bundle.putInt("message_id", ((s8c) this.b.b).msg_id);
                    ((l88) this).L.L(new ku1(bundle));
                    this.b = null;
                    invalidate();
                    return;
                }
                if (m8cVar2 instanceof x8c) {
                    i4h.u(getContext(), ((x8c) this.b.b).url);
                    this.b = null;
                    invalidate();
                    return;
                }
                if (m8cVar2 instanceof v8c) {
                    String str2 = ((v8c) m8cVar2).slug;
                    i4h.u(getContext(), "https://" + rd7.w1(yhf.w0).S2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                vs8 vs8Var = new vs8(i2, (byte) 2);
                vs8Var.w = true;
                vs8Var.W0 = this.b.b;
                vs8Var.setResourceProvider(this.n);
                lgc lgcVar = new lgc();
                m8c m8cVar3 = this.b.b;
                if (m8cVar3 instanceof y8c) {
                    y8c y8cVar = (y8c) m8cVar3;
                    gfc gfcVar = new gfc();
                    gfcVar.venue_id = y8cVar.venue_id;
                    gfcVar.venue_type = y8cVar.venue_type;
                    gfcVar.title = y8cVar.title;
                    gfcVar.address = y8cVar.address;
                    gfcVar.provider = y8cVar.provider;
                    gfcVar.geo = y8cVar.geo;
                    lgcVar.media = gfcVar;
                } else if (!(m8cVar3 instanceof t8c)) {
                    this.b = null;
                    invalidate();
                    return;
                } else {
                    vs8Var.X0 = true;
                    pec pecVar = new pec();
                    pecVar.geo = ((t8c) m8cVar3).geo;
                    lgcVar.media = pecVar;
                }
                vs8Var.Y0 = false;
                vs8Var.O0(new n57(yhf.w0, lgcVar, false, false));
                ((l88) this).L.L(vs8Var);
                this.b = null;
                invalidate();
                return;
            }
            i6b i6bVar2 = (i6b) view;
            this.a = i6bVar2;
            this.b = i6bVar2;
            invalidate();
            yh5 yh5Var = this.c;
            if (yh5Var != null) {
                yh5Var.f(true);
                this.c = null;
            }
            yh5 yh5Var2 = new yh5(getContext(), 0);
            Paint paint = new Paint(1);
            yh5Var2.f0 = paint;
            paint.setPathEffect(new CornerPathEffect(yh5Var2.w));
            km9 km9Var = new km9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new xh5(yh5Var2, r7));
            yh5Var2.e0 = km9Var;
            km9Var.setCallback(yh5Var2);
            yh5Var2.q(0.0f, this.b.getTranslationX() - pm.M(8.0f));
            yh5Var2.d = 5000L;
            this.c = yh5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            m8c m8cVar4 = this.b.b;
            if (m8cVar4 instanceof s8c) {
                spannableStringBuilder.append((CharSequence) md6.M0(2131743799, null));
            } else if (m8cVar4 instanceof v8c) {
                spannableStringBuilder.append((CharSequence) md6.M0(2131743801, null));
            } else {
                if (m8cVar4 instanceof x8c) {
                    yh5Var2.r(true);
                    spannableStringBuilder.append((CharSequence) md6.M0(2131743972, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    x8c x8cVar = (x8c) this.b.b;
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append(TextUtils.ellipsize(x8cVar.url, this.c.getTextPaint(), pm.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(eve.q1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new df8((byte) 1), length, spannableStringBuilder.length(), 33);
                    yh5Var2.o(11.0f, 7.0f, 11.0f, 7.0f);
                    z = true;
                    SpannableString spannableString = new SpannableString(">");
                    jm2 jm2Var = new jm2(R.drawable.photos_arrow, 0);
                    float M = pm.M(!z ? 1.0f : 2.0f);
                    float M2 = pm.M(!z ? 0.0f : 1.0f);
                    jm2Var.r = M;
                    jm2Var.s = M2;
                    spannableString.setSpan(jm2Var, 0, spannableString.length(), 33);
                    SpannableString spannableString2 = new SpannableString("<");
                    jm2 jm2Var2 = new jm2(R.drawable.attach_arrow_right, 0);
                    float M3 = pm.M(!z ? -1.0f : -2.0f);
                    float M4 = pm.M(z ? 0.0f : 1.0f);
                    jm2Var2.r = M3;
                    jm2Var2.s = M4;
                    jm2Var2.L = -1.0f;
                    jm2Var2.M = 1.0f;
                    spannableString2.setSpan(jm2Var2, 0, spannableString2.length(), 33);
                    if (pm.N1(spannableStringBuilder)) {
                        spannableString = spannableString2;
                    }
                    pm.L2(spannableStringBuilder, spannableString, ">");
                    yh5Var2.v(spannableStringBuilder);
                    yh5Var2.u0 = new l3b(this, yh5Var2, (byte) 18);
                    float f11 = !z ? 100 : 50;
                    r7 = this.b.getTranslationY() - ((float) pm.M(f11)) < ((float) pm.M(100.0f)) ? (byte) 1 : (byte) 0;
                    yh5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
                    i6bVar = this.b;
                    if ((i6bVar.b instanceof s8c) || (r7 == 0 ? (i6bVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - pm.M(f11) >= pm.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + i6bVar.getTranslationY() <= getMeasuredHeight() - pm.M(120.0f))) {
                        i6b i6bVar3 = this.b;
                        if (r7 == 0) {
                            yh5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + i6bVar3.getTranslationY());
                        } else {
                            yh5Var2.setTranslationY((i6bVar3.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - pm.M(f11));
                        }
                    } else {
                        yh5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    yh5Var2.setOnClickListener(new baa(this, (byte) 21));
                    yh5Var2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
                    this.d.addView(yh5Var2, f2i.c(f11, -1));
                    yh5Var2.y();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) md6.M0(2131743800, null));
            }
            z = false;
            SpannableString spannableString3 = new SpannableString(">");
            jm2 jm2Var3 = new jm2(R.drawable.photos_arrow, 0);
            float M5 = pm.M(!z ? 1.0f : 2.0f);
            float M22 = pm.M(!z ? 0.0f : 1.0f);
            jm2Var3.r = M5;
            jm2Var3.s = M22;
            spannableString3.setSpan(jm2Var3, 0, spannableString3.length(), 33);
            SpannableString spannableString22 = new SpannableString("<");
            jm2 jm2Var22 = new jm2(R.drawable.attach_arrow_right, 0);
            float M32 = pm.M(!z ? -1.0f : -2.0f);
            float M42 = pm.M(z ? 0.0f : 1.0f);
            jm2Var22.r = M32;
            jm2Var22.s = M42;
            jm2Var22.L = -1.0f;
            jm2Var22.M = 1.0f;
            spannableString22.setSpan(jm2Var22, 0, spannableString22.length(), 33);
            if (pm.N1(spannableStringBuilder)) {
            }
            pm.L2(spannableStringBuilder, spannableString3, ">");
            yh5Var2.v(spannableStringBuilder);
            yh5Var2.u0 = new l3b(this, yh5Var2, (byte) 18);
            float f112 = !z ? 100 : 50;
            if (this.b.getTranslationY() - ((float) pm.M(f112)) < ((float) pm.M(100.0f))) {
            }
            yh5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
            i6bVar = this.b;
            if (i6bVar.b instanceof s8c) {
            }
            i6b i6bVar32 = this.b;
            if (r7 == 0) {
            }
            yh5Var2.setOnClickListener(new baa(this, (byte) 21));
            yh5Var2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
            this.d.addView(yh5Var2, f2i.c(f112, -1));
            yh5Var2.y();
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
            } else if (childAt instanceof i6b) {
                i6b i6bVar = (i6b) childAt;
                m8c m8cVar = i6bVar.b;
                int measuredWidth = i6bVar.getMeasuredWidth();
                int measuredHeight = i6bVar.getMeasuredHeight();
                i6bVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                i6bVar.setTranslationX((float) ((m8cVar.coordinates.x / 100.0d) * getMeasuredWidth()));
                i6bVar.setTranslationY((float) ((m8cVar.coordinates.y / 100.0d) * getMeasuredHeight()));
                i6bVar.setRotation((float) m8cVar.coordinates.rotation);
            } else if (childAt instanceof j6b) {
                j6b j6bVar = (j6b) childAt;
                m8c m8cVar2 = j6bVar.a;
                int measuredWidth2 = j6bVar.getMeasuredWidth();
                int measuredHeight2 = j6bVar.getMeasuredHeight();
                j6bVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                j6bVar.setTranslationX((float) ((m8cVar2.coordinates.x / 100.0d) * getMeasuredWidth()));
                j6bVar.setTranslationY((float) ((m8cVar2.coordinates.y / 100.0d) * getMeasuredHeight()));
                j6bVar.setRotation((float) m8cVar2.coordinates.rotation);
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
            } else if (childAt instanceof i6b) {
                i6b i6bVar = (i6b) getChildAt(i3);
                i6bVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((i6bVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((i6bVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof j6b) {
                j6b j6bVar = (j6b) getChildAt(i3);
                j6bVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((j6bVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((j6bVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yh5 yh5Var;
        if (getChildCount() == 0 || (yh5Var = this.c) == null || !yh5Var.c0) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            yh5 yh5Var2 = this.c;
            if (yh5Var2 != null) {
                yh5Var2.f(true);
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
