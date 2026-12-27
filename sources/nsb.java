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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class nsb extends FrameLayout implements View.OnClickListener {
    public final go H;
    private final Path I;
    public Bitmap J;
    public boolean K;
    public lsb a;
    public lsb b;
    public ns5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final mm8 h;
    public final ua3 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final go y;

    public nsb(Context context, mm8 mm8Var, ua3 ua3Var) {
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
        this.h = mm8Var;
        this.n = ua3Var;
        this.y = new go(mm8Var, 0L, 120L, new LinearInterpolator());
        this.H = new go(mm8Var, 0L, 360L, d93.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(urb urbVar) {
        if (urbVar == null || urbVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < urbVar.T0.size(); i++) {
            if (((qje) urbVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                arrayList.add(((qje) urbVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, t24 t24Var) {
        d(storyItem, storyItem != null ? storyItem.media_areas : null, t24Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, t24 t24Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        ns5 ns5Var = this.c;
        if (ns5Var != null) {
            ns5Var.f(true);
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
            TL_stories.MediaArea mediaArea = (TL_stories.MediaArea) arrayList.get(i2);
            if (mediaArea != null && mediaArea.coordinates != null) {
                if (mediaArea instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                    ttb ttbVar = new ttb(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, t24Var);
                    if (storyItem != null) {
                        ttbVar.c(storyItem.views, false);
                    }
                    m6h.a(ttbVar);
                    view = ttbVar;
                } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                    TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                    a4f a4fVar = new a4f();
                    a4fVar.c = tL_mediaAreaWeather.emoji;
                    a4fVar.d = (float) tL_mediaAreaWeather.temperature_c;
                    oq6 oq6Var = new oq6(getContext(), an.p);
                    oq6Var.setMaxWidth(an.q.x);
                    oq6Var.setIsVideo(true);
                    oq6Var.d(mfe.w0, a4fVar.c);
                    oq6Var.setText(a4fVar.a());
                    oq6Var.e(3, tL_mediaAreaWeather.color);
                    view = new msb(getContext(), oq6Var, mediaArea);
                } else {
                    view = new lsb(getContext(), this.h, mediaArea);
                }
                view.setOnClickListener(this);
                addView(view);
                double d = mediaArea.coordinates.w;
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
            lsb lsbVar = this.b;
            float e = this.y.e((lsbVar == null || !lsbVar.s || lsbVar.x) ? false : true);
            lsb lsbVar2 = this.b;
            boolean z = lsbVar2 != null && lsbVar2.x;
            float e2 = this.H.e(z);
            RectF rectF2 = this.w;
            if (e > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), e38.d4, 31);
                canvas2.drawColor(ord.q1(e, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof lsb) {
                        go goVar = ((lsb) childAt).a;
                        lsb lsbVar3 = this.b;
                        float e3 = goVar.e(childAt == lsbVar3 && lsbVar3.s);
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
                    bitmap = ((km8) this).M.getPlayingBitmap();
                    this.J = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(ord.q1(e2, 805306368));
                    canvas2.save();
                    this.I.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    lsb lsbVar4 = this.a;
                    float V1 = an.V1(1.0f, (lsbVar4.y ? lsbVar4.r.a(0.05f) : 1.0f) * 1.05f, e2);
                    canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    float measuredWidth = (mediaAreaCoordinates.flags & 1) != 0 ? (float) ((mediaAreaCoordinates.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
                    this.I.addRoundRect(rectF, measuredWidth, measuredWidth, Path.Direction.CW);
                    canvas2.clipPath(this.I);
                    RectF rectF3 = an.P;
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
        } else if (view instanceof lsb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((lsb) view).a(canvas);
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
            if (childAt instanceof lsb) {
                lsb lsbVar = (lsb) childAt;
                tcb tcbVar = lsbVar.L;
                if (lsbVar.w) {
                    an.r(tcbVar);
                    an.i3(tcbVar, 400L);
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
        lsb lsbVar;
        float f;
        float f2;
        int i;
        ArrayList arrayList;
        float f3;
        float f4;
        boolean z2;
        if (view instanceof lsb) {
            int i2 = 3;
            float f5 = 2.0f;
            int i3 = 0;
            if (view instanceof ttb) {
                ttb ttbVar = (ttb) view;
                TL_stories.MediaArea mediaArea = ttbVar.b;
                fn8 fn8Var = ((km8) this).M;
                boolean z3 = fn8Var.g1;
                en8 en8Var = fn8Var.s1;
                if (!z3 && en8Var.a != null) {
                    jm9 d = jm9.d(mediaArea.reaction);
                    if (!d.equals(jm9.d(en8Var.a.sent_reaction))) {
                        fn8Var.y0(d);
                    }
                }
                ttbVar.performHapticFeedback(3);
                ttbVar.O.a.v0(false);
                t24 t24Var = fn8Var.O0;
                Random random = t24Var.h;
                FrameLayout frameLayout = t24Var.K;
                ArrayList arrayList2 = t24Var.J;
                if (arrayList2.size() <= 12) {
                    jm9 d2 = jm9.d(mediaArea.reaction);
                    String str = d2.f;
                    if (str == null) {
                        str = vh7.V(pn.e(t24Var.b, d2.g));
                    }
                    float measuredHeight = ttbVar.getMeasuredHeight();
                    float measuredWidth = ttbVar.getMeasuredWidth();
                    View view2 = (View) ttbVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f2 = view2.getWidth() * 0.4f;
                        f = f2;
                    } else {
                        f = measuredHeight;
                        f2 = measuredWidth;
                    }
                    String p = t24.p(str);
                    int hashCode = ttbVar.hashCode();
                    boolean z4 = ttbVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (d2.f != null) {
                        boolean d3 = t24Var.d(p, hashCode, null, null, -1, false, false, f2, f, z4);
                        i = hashCode;
                        f3 = f2;
                        f4 = f;
                        z2 = z4;
                        if (d3) {
                            if (arrayList2.isEmpty()) {
                                return;
                            }
                            s24 s24Var = (s24) w50.g(1, arrayList2);
                            s24Var.getClass();
                            s24Var.e = f4;
                            s24Var.d = f3;
                            s24Var.a = ttbVar.getTranslationX() - (s24Var.d / 2.0f);
                            float translationY = ttbVar.getTranslationY();
                            float f6 = s24Var.d;
                            s24Var.b = translationY - (1.5f * f6);
                            boolean z5 = s24Var.m;
                            float f7 = s24Var.a;
                            if (z5) {
                                s24Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                s24Var.a = ((-f6) * 0.2f) + f7;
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
                    if (d2.g == 0 || ttbVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i4 = 0;
                    while (i3 < arrayList.size()) {
                        t24 t24Var2 = t24Var;
                        float f8 = f5;
                        if (((s24) arrayList.get(i3)).k == d2.g) {
                            i4++;
                        }
                        i3++;
                        t24Var = t24Var2;
                        f5 = f8;
                    }
                    float f9 = f5;
                    t24 t24Var3 = t24Var;
                    if (i4 < 4) {
                        s24 s24Var2 = new s24();
                        s24Var2.j = rn.a(ttbVar.getAnimatedEmojiDrawable(), true, true);
                        if (!s24Var2.i) {
                            s24Var2.f = ((random.nextInt() % 101) / 100.0f) * (f3 / 4.0f);
                            s24Var2.g = ((random.nextInt() % 101) / 100.0f) * (f4 / 4.0f);
                        }
                        s24Var2.p = i;
                        s24Var2.q = null;
                        s24Var2.k = d2.g;
                        s24Var2.m = z2;
                        s24Var2.e = f4;
                        s24Var2.d = f3;
                        s24Var2.a = ttbVar.getTranslationX() - (s24Var2.d / f9);
                        float translationY2 = ttbVar.getTranslationY();
                        float f10 = s24Var2.d;
                        s24Var2.b = translationY2 - (1.5f * f10);
                        s24Var2.a = ((-f10) * 1.8f) + s24Var2.a;
                        if (t24Var3.n) {
                            s24Var2.j.f(frameLayout);
                        }
                        arrayList.add(s24Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                an.i3(new tcb((Object) this, (byte) 25), 200L);
                TL_stories.MediaArea mediaArea2 = this.b.b;
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaChannelPost) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).channel_id);
                    bundle.putInt("message_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).msg_id);
                    ((km8) this).L.L(new rx1(bundle));
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaUrl) {
                    g31.u(getContext(), ((TL_stories.TL_mediaAreaUrl) this.b.b).url);
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaStarGift) {
                    String str2 = ((TL_stories.TL_mediaAreaStarGift) mediaArea2).slug;
                    g31.u(getContext(), "https://" + kq7.w1(mfe.w0).S2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                e89 e89Var = new e89(i2, (byte) 1);
                e89Var.w = true;
                e89Var.W0 = this.b.b;
                e89Var.setResourceProvider(this.n);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                TL_stories.MediaArea mediaArea3 = this.b.b;
                if (mediaArea3 instanceof TL_stories.TL_mediaAreaVenue) {
                    TL_stories.TL_mediaAreaVenue tL_mediaAreaVenue = (TL_stories.TL_mediaAreaVenue) mediaArea3;
                    TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                    tL_messageMediaVenue.venue_id = tL_mediaAreaVenue.venue_id;
                    tL_messageMediaVenue.venue_type = tL_mediaAreaVenue.venue_type;
                    tL_messageMediaVenue.title = tL_mediaAreaVenue.title;
                    tL_messageMediaVenue.address = tL_mediaAreaVenue.address;
                    tL_messageMediaVenue.provider = tL_mediaAreaVenue.provider;
                    tL_messageMediaVenue.geo = tL_mediaAreaVenue.geo;
                    tL_message.media = tL_messageMediaVenue;
                } else if (!(mediaArea3 instanceof TL_stories.TL_mediaAreaGeoPoint)) {
                    this.b = null;
                    invalidate();
                    return;
                } else {
                    e89Var.X0 = true;
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = ((TL_stories.TL_mediaAreaGeoPoint) mediaArea3).geo;
                    tL_message.media = tL_messageMediaGeo;
                }
                e89Var.Y0 = false;
                e89Var.O0(new vh7(mfe.w0, tL_message, false, false));
                ((km8) this).L.L(e89Var);
                this.b = null;
                invalidate();
                return;
            }
            lsb lsbVar2 = (lsb) view;
            this.a = lsbVar2;
            this.b = lsbVar2;
            invalidate();
            ns5 ns5Var = this.c;
            if (ns5Var != null) {
                ns5Var.f(true);
                this.c = null;
            }
            ns5 ns5Var2 = new ns5(getContext(), 0);
            Paint paint = new Paint(1);
            ns5Var2.f0 = paint;
            paint.setPathEffect(new CornerPathEffect(ns5Var2.w));
            e4a e4aVar = new e4a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new ms5(ns5Var2, r7));
            ns5Var2.e0 = e4aVar;
            e4aVar.setCallback(ns5Var2);
            ns5Var2.q(0.0f, this.b.getTranslationX() - an.M(8.0f));
            ns5Var2.d = 5000L;
            this.c = ns5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TL_stories.MediaArea mediaArea4 = this.b.b;
            if (mediaArea4 instanceof TL_stories.TL_mediaAreaChannelPost) {
                spannableStringBuilder.append((CharSequence) qo6.M0(2131743897, null));
            } else if (mediaArea4 instanceof TL_stories.TL_mediaAreaStarGift) {
                spannableStringBuilder.append((CharSequence) qo6.M0(2131743899, null));
            } else {
                if (mediaArea4 instanceof TL_stories.TL_mediaAreaUrl) {
                    ns5Var2.r(true);
                    spannableStringBuilder.append((CharSequence) qo6.M0(2131744043, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = (TL_stories.TL_mediaAreaUrl) this.b.b;
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append(TextUtils.ellipsize(tL_mediaAreaUrl.url, this.c.getTextPaint(), an.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(ord.q1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new kt8((byte) 1), length, spannableStringBuilder.length(), 33);
                    ns5Var2.o(11.0f, 7.0f, 11.0f, 7.0f);
                    z = true;
                    SpannableString spannableString = new SpannableString(">");
                    hr2 hr2Var = new hr2(R.drawable.photos_arrow, 0);
                    float M = an.M(!z ? 1.0f : 2.0f);
                    float M2 = an.M(!z ? 0.0f : 1.0f);
                    hr2Var.r = M;
                    hr2Var.s = M2;
                    spannableString.setSpan(hr2Var, 0, spannableString.length(), 33);
                    SpannableString spannableString2 = new SpannableString("<");
                    hr2 hr2Var2 = new hr2(R.drawable.attach_arrow_right, 0);
                    float M3 = an.M(!z ? -1.0f : -2.0f);
                    float M4 = an.M(z ? 0.0f : 1.0f);
                    hr2Var2.r = M3;
                    hr2Var2.s = M4;
                    hr2Var2.L = -1.0f;
                    hr2Var2.M = 1.0f;
                    spannableString2.setSpan(hr2Var2, 0, spannableString2.length(), 33);
                    if (an.N1(spannableStringBuilder)) {
                        spannableString = spannableString2;
                    }
                    an.L2(spannableStringBuilder, spannableString, ">");
                    ns5Var2.v(spannableStringBuilder);
                    ns5Var2.u0 = new lpb(this, ns5Var2, (byte) 16);
                    float f11 = !z ? 100 : 50;
                    r7 = this.b.getTranslationY() - ((float) an.M(f11)) < ((float) an.M(100.0f)) ? (byte) 1 : (byte) 0;
                    ns5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
                    lsbVar = this.b;
                    if ((lsbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) || (r7 == 0 ? (lsbVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - an.M(f11) >= an.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + lsbVar.getTranslationY() <= getMeasuredHeight() - an.M(120.0f))) {
                        lsb lsbVar3 = this.b;
                        if (r7 == 0) {
                            ns5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + lsbVar3.getTranslationY());
                        } else {
                            ns5Var2.setTranslationY((lsbVar3.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - an.M(f11));
                        }
                    } else {
                        ns5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    ns5Var2.setOnClickListener(new nta(this, (byte) 21));
                    ns5Var2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
                    this.d.addView(ns5Var2, tzg.c(f11, -1));
                    ns5Var2.y();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) qo6.M0(2131743898, null));
            }
            z = false;
            SpannableString spannableString3 = new SpannableString(">");
            hr2 hr2Var3 = new hr2(R.drawable.photos_arrow, 0);
            float M5 = an.M(!z ? 1.0f : 2.0f);
            float M22 = an.M(!z ? 0.0f : 1.0f);
            hr2Var3.r = M5;
            hr2Var3.s = M22;
            spannableString3.setSpan(hr2Var3, 0, spannableString3.length(), 33);
            SpannableString spannableString22 = new SpannableString("<");
            hr2 hr2Var22 = new hr2(R.drawable.attach_arrow_right, 0);
            float M32 = an.M(!z ? -1.0f : -2.0f);
            float M42 = an.M(z ? 0.0f : 1.0f);
            hr2Var22.r = M32;
            hr2Var22.s = M42;
            hr2Var22.L = -1.0f;
            hr2Var22.M = 1.0f;
            spannableString22.setSpan(hr2Var22, 0, spannableString22.length(), 33);
            if (an.N1(spannableStringBuilder)) {
            }
            an.L2(spannableStringBuilder, spannableString3, ">");
            ns5Var2.v(spannableStringBuilder);
            ns5Var2.u0 = new lpb(this, ns5Var2, (byte) 16);
            float f112 = !z ? 100 : 50;
            if (this.b.getTranslationY() - ((float) an.M(f112)) < ((float) an.M(100.0f))) {
            }
            ns5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
            lsbVar = this.b;
            if (lsbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
            }
            lsb lsbVar32 = this.b;
            if (r7 == 0) {
            }
            ns5Var2.setOnClickListener(new nta(this, (byte) 21));
            ns5Var2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
            this.d.addView(ns5Var2, tzg.c(f112, -1));
            ns5Var2.y();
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
            } else if (childAt instanceof lsb) {
                lsb lsbVar = (lsb) childAt;
                TL_stories.MediaArea mediaArea = lsbVar.b;
                int measuredWidth = lsbVar.getMeasuredWidth();
                int measuredHeight = lsbVar.getMeasuredHeight();
                lsbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                lsbVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                lsbVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                lsbVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof msb) {
                msb msbVar = (msb) childAt;
                TL_stories.MediaArea mediaArea2 = msbVar.a;
                int measuredWidth2 = msbVar.getMeasuredWidth();
                int measuredHeight2 = msbVar.getMeasuredHeight();
                msbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                msbVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                msbVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                msbVar.setRotation((float) mediaArea2.coordinates.rotation);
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
            } else if (childAt instanceof lsb) {
                lsb lsbVar = (lsb) getChildAt(i3);
                lsbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((lsbVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((lsbVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof msb) {
                msb msbVar = (msb) getChildAt(i3);
                msbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((msbVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((msbVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ns5 ns5Var;
        if (getChildCount() == 0 || (ns5Var = this.c) == null || !ns5Var.c0) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            ns5 ns5Var2 = this.c;
            if (ns5Var2 != null) {
                ns5Var2.f(true);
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
