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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class chb extends FrameLayout implements View.OnClickListener {
    public final sn H;
    private final Path I;
    public Bitmap J;
    public boolean K;
    public ahb a;
    public ahb b;
    public ym5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final ie8 h;
    public final x73 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final sn y;

    public chb(Context context, ie8 ie8Var, x73 x73Var) {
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
        this.h = ie8Var;
        this.n = x73Var;
        this.y = new sn(ie8Var, 0L, 120L, new LinearInterpolator());
        this.H = new sn(ie8Var, 0L, 360L, h63.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(kgb kgbVar) {
        if (kgbVar == null || kgbVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < kgbVar.T0.size(); i++) {
            if (((baf) kgbVar.T0.get(i)).N instanceof ebc) {
                arrayList.add(((baf) kgbVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, rz3 rz3Var) {
        d(storyItem, storyItem != null ? storyItem.media_areas : null, rz3Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, rz3 rz3Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        ym5 ym5Var = this.c;
        if (ym5Var != null) {
            ym5Var.f(true);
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
            uac uacVar = (uac) arrayList.get(i2);
            if (uacVar != null && uacVar.coordinates != null) {
                if (uacVar instanceof ebc) {
                    fib fibVar = new fib(getContext(), this, (ebc) uacVar, rz3Var);
                    if (storyItem != null) {
                        fibVar.c(storyItem.views, false);
                    }
                    cxh.a(fibVar);
                    view = fibVar;
                } else if (uacVar instanceof hbc) {
                    hbc hbcVar = (hbc) uacVar;
                    kuf kufVar = new kuf();
                    kufVar.c = hbcVar.emoji;
                    kufVar.d = (float) hbcVar.temperature_c;
                    hk6 hk6Var = new hk6(getContext(), nm.p);
                    hk6Var.setMaxWidth(nm.q.x);
                    hk6Var.setIsVideo(true);
                    hk6Var.d(b6f.w0, kufVar.c);
                    hk6Var.setText(kufVar.a());
                    hk6Var.e(3, hbcVar.color);
                    view = new bhb(getContext(), hk6Var, uacVar);
                } else {
                    view = new ahb(getContext(), this.h, uacVar);
                }
                view.setOnClickListener(this);
                addView(view);
                double d = uacVar.coordinates.w;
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
            ahb ahbVar = this.b;
            float e = this.y.e((ahbVar == null || !ahbVar.s || ahbVar.x) ? false : true);
            ahb ahbVar2 = this.b;
            boolean z = ahbVar2 != null && ahbVar2.x;
            float e2 = this.H.e(z);
            RectF rectF2 = this.w;
            if (e > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), yv7.d4, 31);
                canvas2.drawColor(aje.q1(e, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof ahb) {
                        sn snVar = ((ahb) childAt).a;
                        ahb ahbVar3 = this.b;
                        float e3 = snVar.e(childAt == ahbVar3 && ahbVar3.s);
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
                    bitmap = ((ge8) this).M.getPlayingBitmap();
                    this.J = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(aje.q1(e2, 805306368));
                    canvas2.save();
                    this.I.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    ahb ahbVar4 = this.a;
                    float V1 = nm.V1(1.0f, (ahbVar4.y ? ahbVar4.r.a(0.05f) : 1.0f) * 1.05f, e2);
                    canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    vac vacVar = this.a.b.coordinates;
                    float measuredWidth = (vacVar.flags & 1) != 0 ? (float) ((vacVar.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
                    this.I.addRoundRect(rectF, measuredWidth, measuredWidth, Path.Direction.CW);
                    canvas2.clipPath(this.I);
                    RectF rectF3 = nm.P;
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
        } else if (view instanceof ahb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((ahb) view).a(canvas);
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
            if (childAt instanceof ahb) {
                ahb ahbVar = (ahb) childAt;
                zya zyaVar = ahbVar.L;
                if (ahbVar.w) {
                    nm.r(zyaVar);
                    nm.i3(zyaVar, 400L);
                }
            }
        }
    }

    public Bitmap getPlayingBitmap() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x040b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        ahb ahbVar;
        float f;
        float f2;
        int i;
        ArrayList arrayList;
        float f3;
        float f4;
        boolean z2;
        if (view instanceof ahb) {
            int i2 = 3;
            float f5 = 2.0f;
            int i3 = 0;
            if (view instanceof fib) {
                fib fibVar = (fib) view;
                uac uacVar = fibVar.b;
                bf8 bf8Var = ((ge8) this).M;
                boolean z3 = bf8Var.g1;
                af8 af8Var = bf8Var.s1;
                if (!z3 && af8Var.a != null) {
                    id9 e = id9.e(uacVar.reaction);
                    if (!e.equals(id9.e(af8Var.a.sent_reaction))) {
                        bf8Var.y0(e);
                    }
                }
                fibVar.performHapticFeedback(3);
                fibVar.O.a.u0(false);
                rz3 rz3Var = bf8Var.O0;
                Random random = rz3Var.h;
                FrameLayout frameLayout = rz3Var.K;
                ArrayList arrayList2 = rz3Var.J;
                if (arrayList2.size() <= 12) {
                    id9 e2 = id9.e(uacVar.reaction);
                    String str = e2.f;
                    if (str == null) {
                        str = xa7.V(cn.e(rz3Var.b, e2.g));
                    }
                    float measuredHeight = fibVar.getMeasuredHeight();
                    float measuredWidth = fibVar.getMeasuredWidth();
                    View view2 = (View) fibVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f2 = view2.getWidth() * 0.4f;
                        f = f2;
                    } else {
                        f = measuredHeight;
                        f2 = measuredWidth;
                    }
                    String p = rz3.p(str);
                    int hashCode = fibVar.hashCode();
                    boolean z4 = fibVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (e2.f != null) {
                        boolean d = rz3Var.d(p, hashCode, null, null, -1, false, false, f2, f, z4);
                        i = hashCode;
                        f3 = f2;
                        f4 = f;
                        z2 = z4;
                        if (d) {
                            if (arrayList2.isEmpty()) {
                                return;
                            }
                            qz3 qz3Var = (qz3) h50.g(1, arrayList2);
                            qz3Var.getClass();
                            qz3Var.e = f4;
                            qz3Var.d = f3;
                            qz3Var.a = fibVar.getTranslationX() - (qz3Var.d / 2.0f);
                            float translationY = fibVar.getTranslationY();
                            float f6 = qz3Var.d;
                            qz3Var.b = translationY - (1.5f * f6);
                            boolean z5 = qz3Var.m;
                            float f7 = qz3Var.a;
                            if (z5) {
                                qz3Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                qz3Var.a = ((-f6) * 0.2f) + f7;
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
                    if (e2.g == 0 || fibVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i4 = 0;
                    while (i3 < arrayList.size()) {
                        rz3 rz3Var2 = rz3Var;
                        float f8 = f5;
                        if (((qz3) arrayList.get(i3)).k == e2.g) {
                            i4++;
                        }
                        i3++;
                        rz3Var = rz3Var2;
                        f5 = f8;
                    }
                    float f9 = f5;
                    rz3 rz3Var3 = rz3Var;
                    if (i4 < 4) {
                        qz3 qz3Var2 = new qz3();
                        qz3Var2.j = en.a(fibVar.getAnimatedEmojiDrawable(), true, true);
                        if (!qz3Var2.i) {
                            qz3Var2.f = ((random.nextInt() % 101) / 100.0f) * (f3 / 4.0f);
                            qz3Var2.g = ((random.nextInt() % 101) / 100.0f) * (f4 / 4.0f);
                        }
                        qz3Var2.p = i;
                        qz3Var2.q = null;
                        qz3Var2.k = e2.g;
                        qz3Var2.m = z2;
                        qz3Var2.e = f4;
                        qz3Var2.d = f3;
                        qz3Var2.a = fibVar.getTranslationX() - (qz3Var2.d / f9);
                        float translationY2 = fibVar.getTranslationY();
                        float f10 = qz3Var2.d;
                        qz3Var2.b = translationY2 - (1.5f * f10);
                        qz3Var2.a = ((-f10) * 1.8f) + qz3Var2.a;
                        if (rz3Var3.n) {
                            qz3Var2.j.f(frameLayout);
                        }
                        arrayList.add(qz3Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                nm.i3(new zya((Object) this, (byte) 28), 200L);
                uac uacVar2 = this.b.b;
                if (uacVar2 instanceof abc) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((abc) this.b.b).channel_id);
                    bundle.putInt("message_id", ((abc) this.b.b).msg_id);
                    ((ge8) this).L.L(new yv1(bundle));
                    this.b = null;
                    invalidate();
                    return;
                }
                if (uacVar2 instanceof fbc) {
                    e21.u(getContext(), ((fbc) this.b.b).url);
                    this.b = null;
                    invalidate();
                    return;
                }
                if (uacVar2 instanceof dbc) {
                    String str2 = ((dbc) uacVar2).slug;
                    e21.u(getContext(), "https://" + gj7.w1(b6f.w0).S2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                mz8 mz8Var = new mz8(i2, (byte) 1);
                mz8Var.w = true;
                mz8Var.W0 = this.b.b;
                mz8Var.setResourceProvider(this.n);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                uac uacVar3 = this.b.b;
                if (uacVar3 instanceof gbc) {
                    gbc gbcVar = (gbc) uacVar3;
                    TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                    tL_messageMediaVenue.venue_id = gbcVar.venue_id;
                    tL_messageMediaVenue.venue_type = gbcVar.venue_type;
                    tL_messageMediaVenue.title = gbcVar.title;
                    tL_messageMediaVenue.address = gbcVar.address;
                    tL_messageMediaVenue.provider = gbcVar.provider;
                    tL_messageMediaVenue.geo = gbcVar.geo;
                    tL_message.media = tL_messageMediaVenue;
                } else if (!(uacVar3 instanceof bbc)) {
                    this.b = null;
                    invalidate();
                    return;
                } else {
                    mz8Var.X0 = true;
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = ((bbc) uacVar3).geo;
                    tL_message.media = tL_messageMediaGeo;
                }
                mz8Var.Y0 = false;
                mz8Var.O0(new xa7(b6f.w0, tL_message, false, false));
                ((ge8) this).L.L(mz8Var);
                this.b = null;
                invalidate();
                return;
            }
            ahb ahbVar2 = (ahb) view;
            this.a = ahbVar2;
            this.b = ahbVar2;
            invalidate();
            ym5 ym5Var = this.c;
            if (ym5Var != null) {
                ym5Var.f(true);
                this.c = null;
            }
            ym5 ym5Var2 = new ym5(getContext(), 0);
            Paint paint = new Paint(1);
            ym5Var2.f0 = paint;
            paint.setPathEffect(new CornerPathEffect(ym5Var2.w));
            wu9 wu9Var = new wu9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new xm5(ym5Var2, r7));
            ym5Var2.e0 = wu9Var;
            wu9Var.setCallback(ym5Var2);
            ym5Var2.q(0.0f, this.b.getTranslationX() - nm.M(8.0f));
            ym5Var2.d = 5000L;
            this.c = ym5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            uac uacVar4 = this.b.b;
            if (uacVar4 instanceof abc) {
                spannableStringBuilder.append((CharSequence) ki6.M0(2131743897, null));
            } else if (uacVar4 instanceof dbc) {
                spannableStringBuilder.append((CharSequence) ki6.M0(2131743899, null));
            } else {
                if (uacVar4 instanceof fbc) {
                    ym5Var2.r(true);
                    spannableStringBuilder.append((CharSequence) ki6.M0(2131744043, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    fbc fbcVar = (fbc) this.b.b;
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append(TextUtils.ellipsize(fbcVar.url, this.c.getTextPaint(), nm.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(aje.q1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new al8((byte) 1), length, spannableStringBuilder.length(), 33);
                    ym5Var2.o(11.0f, 7.0f, 11.0f, 7.0f);
                    z = true;
                    SpannableString spannableString = new SpannableString(">");
                    so2 so2Var = new so2(R.drawable.photos_arrow, 0);
                    float M = nm.M(!z ? 1.0f : 2.0f);
                    float M2 = nm.M(!z ? 0.0f : 1.0f);
                    so2Var.r = M;
                    so2Var.s = M2;
                    spannableString.setSpan(so2Var, 0, spannableString.length(), 33);
                    SpannableString spannableString2 = new SpannableString("<");
                    so2 so2Var2 = new so2(R.drawable.attach_arrow_right, 0);
                    float M3 = nm.M(!z ? -1.0f : -2.0f);
                    float M4 = nm.M(z ? 0.0f : 1.0f);
                    so2Var2.r = M3;
                    so2Var2.s = M4;
                    so2Var2.L = -1.0f;
                    so2Var2.M = 1.0f;
                    spannableString2.setSpan(so2Var2, 0, spannableString2.length(), 33);
                    if (nm.N1(spannableStringBuilder)) {
                        spannableString = spannableString2;
                    }
                    nm.L2(spannableStringBuilder, spannableString, ">");
                    ym5Var2.v(spannableStringBuilder);
                    ym5Var2.u0 = new oeb(this, ym5Var2, (byte) 13);
                    float f11 = !z ? 100 : 50;
                    r7 = this.b.getTranslationY() - ((float) nm.M(f11)) < ((float) nm.M(100.0f)) ? (byte) 1 : (byte) 0;
                    ym5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
                    ahbVar = this.b;
                    if ((ahbVar.b instanceof abc) || (r7 == 0 ? (ahbVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - nm.M(f11) >= nm.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + ahbVar.getTranslationY() <= getMeasuredHeight() - nm.M(120.0f))) {
                        ahb ahbVar3 = this.b;
                        if (r7 == 0) {
                            ym5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + ahbVar3.getTranslationY());
                        } else {
                            ym5Var2.setTranslationY((ahbVar3.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - nm.M(f11));
                        }
                    } else {
                        ym5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    ym5Var2.setOnClickListener(new dja(this, (byte) 21));
                    ym5Var2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                    this.d.addView(ym5Var2, nqh.c(f11, -1));
                    ym5Var2.y();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) ki6.M0(2131743898, null));
            }
            z = false;
            SpannableString spannableString3 = new SpannableString(">");
            so2 so2Var3 = new so2(R.drawable.photos_arrow, 0);
            float M5 = nm.M(!z ? 1.0f : 2.0f);
            float M22 = nm.M(!z ? 0.0f : 1.0f);
            so2Var3.r = M5;
            so2Var3.s = M22;
            spannableString3.setSpan(so2Var3, 0, spannableString3.length(), 33);
            SpannableString spannableString22 = new SpannableString("<");
            so2 so2Var22 = new so2(R.drawable.attach_arrow_right, 0);
            float M32 = nm.M(!z ? -1.0f : -2.0f);
            float M42 = nm.M(z ? 0.0f : 1.0f);
            so2Var22.r = M32;
            so2Var22.s = M42;
            so2Var22.L = -1.0f;
            so2Var22.M = 1.0f;
            spannableString22.setSpan(so2Var22, 0, spannableString22.length(), 33);
            if (nm.N1(spannableStringBuilder)) {
            }
            nm.L2(spannableStringBuilder, spannableString3, ">");
            ym5Var2.v(spannableStringBuilder);
            ym5Var2.u0 = new oeb(this, ym5Var2, (byte) 13);
            float f112 = !z ? 100 : 50;
            if (this.b.getTranslationY() - ((float) nm.M(f112)) < ((float) nm.M(100.0f))) {
            }
            ym5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
            ahbVar = this.b;
            if (ahbVar.b instanceof abc) {
            }
            ahb ahbVar32 = this.b;
            if (r7 == 0) {
            }
            ym5Var2.setOnClickListener(new dja(this, (byte) 21));
            ym5Var2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
            this.d.addView(ym5Var2, nqh.c(f112, -1));
            ym5Var2.y();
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
            } else if (childAt instanceof ahb) {
                ahb ahbVar = (ahb) childAt;
                uac uacVar = ahbVar.b;
                int measuredWidth = ahbVar.getMeasuredWidth();
                int measuredHeight = ahbVar.getMeasuredHeight();
                ahbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                ahbVar.setTranslationX((float) ((uacVar.coordinates.x / 100.0d) * getMeasuredWidth()));
                ahbVar.setTranslationY((float) ((uacVar.coordinates.y / 100.0d) * getMeasuredHeight()));
                ahbVar.setRotation((float) uacVar.coordinates.rotation);
            } else if (childAt instanceof bhb) {
                bhb bhbVar = (bhb) childAt;
                uac uacVar2 = bhbVar.a;
                int measuredWidth2 = bhbVar.getMeasuredWidth();
                int measuredHeight2 = bhbVar.getMeasuredHeight();
                bhbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                bhbVar.setTranslationX((float) ((uacVar2.coordinates.x / 100.0d) * getMeasuredWidth()));
                bhbVar.setTranslationY((float) ((uacVar2.coordinates.y / 100.0d) * getMeasuredHeight()));
                bhbVar.setRotation((float) uacVar2.coordinates.rotation);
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
            } else if (childAt instanceof ahb) {
                ahb ahbVar = (ahb) getChildAt(i3);
                ahbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((ahbVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((ahbVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof bhb) {
                bhb bhbVar = (bhb) getChildAt(i3);
                bhbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((bhbVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((bhbVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ym5 ym5Var;
        if (getChildCount() == 0 || (ym5Var = this.c) == null || !ym5Var.c0) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            ym5 ym5Var2 = this.c;
            if (ym5Var2 != null) {
                ym5Var2.f(true);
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
