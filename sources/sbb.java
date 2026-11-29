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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public abstract class sbb extends FrameLayout implements View.OnClickListener {
    public final mn E;
    private final Path F;
    public Bitmap G;
    public boolean H;
    public qbb a;
    public qbb b;
    public ei5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final c88 h;
    public final f73 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final mn y;

    public sbb(Context context, c88 c88Var, f73 f73Var) {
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
        this.F = new Path();
        this.H = false;
        this.h = c88Var;
        this.n = f73Var;
        this.y = new mn(c88Var, 0L, 120L, new LinearInterpolator());
        this.E = new mn(c88Var, 0L, 360L, r53.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(zab zabVar) {
        if (zabVar == null || zabVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < zabVar.T0.size(); i++) {
            if (((ohc) zabVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                arrayList.add(((ohc) zabVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, yw3 yw3Var) {
        d(storyItem, storyItem != null ? storyItem.media_areas : null, yw3Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, yw3 yw3Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        ei5 ei5Var = this.c;
        if (ei5Var != null) {
            ei5Var.f(true);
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
        this.E.e(true, 0.0f);
        invalidate();
        b(false);
        this.r = arrayList;
        if (arrayList == null) {
            return;
        }
        this.H = false;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.MediaArea mediaArea = (TL_stories.MediaArea) arrayList.get(i2);
            if (mediaArea != null && mediaArea.coordinates != null) {
                if (mediaArea instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                    adb adbVar = new adb(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, yw3Var);
                    if (storyItem != null) {
                        adbVar.c(storyItem.views, false);
                    }
                    s1f.a(adbVar);
                    view = adbVar;
                } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                    TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                    a0d a0dVar = new a0d();
                    a0dVar.c = tL_mediaAreaWeather.emoji;
                    a0dVar.d = (float) tL_mediaAreaWeather.temperature_c;
                    kf6 kf6Var = new kf6(getContext(), hm.p);
                    kf6Var.setMaxWidth(hm.q.x);
                    kf6Var.setIsVideo(true);
                    kf6Var.d(aec.t0, a0dVar.c);
                    kf6Var.setText(a0dVar.a());
                    kf6Var.e(3, tL_mediaAreaWeather.color);
                    view = new rbb(getContext(), kf6Var, mediaArea);
                } else {
                    view = new qbb(getContext(), this.h, mediaArea);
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
            qbb qbbVar = this.b;
            float d = this.y.d((qbbVar == null || !qbbVar.s || qbbVar.x) ? false : true);
            qbb qbbVar2 = this.b;
            boolean z = qbbVar2 != null && qbbVar2.x;
            float d2 = this.E.d(z);
            RectF rectF2 = this.w;
            if (d > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), op7.d4, 31);
                canvas2.drawColor(brb.p1(d, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof qbb) {
                        mn mnVar = ((qbb) childAt).a;
                        qbb qbbVar3 = this.b;
                        float d3 = mnVar.d(childAt == qbbVar3 && qbbVar3.s);
                        if (d3 > 0.0f) {
                            canvas2.save();
                            rectF.set(childAt.getX(), childAt.getY(), childAt.getX() + childAt.getMeasuredWidth(), childAt.getY() + childAt.getMeasuredHeight());
                            canvas2.rotate(childAt.getRotation(), rectF.centerX(), rectF.centerY());
                            int i2 = (int) (d3 * 255.0f);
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
            if ((z || d2 > 0.0f) && this.a != null) {
                Bitmap bitmap = this.G;
                if (bitmap == null) {
                    bitmap = ((a88) this).J.getPlayingBitmap();
                    this.G = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(brb.p1(d2, 805306368));
                    canvas2.save();
                    this.F.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    qbb qbbVar4 = this.a;
                    float R1 = hm.R1(1.0f, (qbbVar4.y ? qbbVar4.r.a(0.05f) : 1.0f) * 1.05f, d2);
                    canvas2.scale(R1, R1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    float measuredWidth = (mediaAreaCoordinates.flags & 1) != 0 ? (float) ((mediaAreaCoordinates.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
                    this.F.addRoundRect(rectF, measuredWidth, measuredWidth, Path.Direction.CW);
                    canvas2.clipPath(this.F);
                    RectF rectF3 = hm.P;
                    rectF3.set(0.0f, 0.0f, getWidth(), getHeight());
                    int width = this.G.getWidth();
                    int height = this.G.getHeight();
                    Rect rect = this.s;
                    rect.set(0, 0, width, height);
                    canvas2.rotate(-this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    canvas2.drawBitmap(this.G, rect, rectF3, (Paint) null);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.translate(this.a.getX(), this.a.getY());
                    canvas2.rotate(this.a.getRotation(), this.a.getPivotX(), this.a.getPivotY());
                    canvas2.scale(this.a.getScaleX() * R1, this.a.getScaleY() * R1, this.a.getPivotX(), this.a.getPivotY());
                    this.a.b(canvas2);
                    canvas2.restore();
                }
            } else {
                Bitmap bitmap2 = this.G;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                    this.G = null;
                }
            }
            invalidate();
        } else if (view instanceof qbb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((qbb) view).a(canvas);
            canvas.restore();
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        if (this.H) {
            return;
        }
        this.H = true;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof qbb) {
                qbb qbbVar = (qbb) childAt;
                bab babVar = qbbVar.I;
                if (qbbVar.w) {
                    hm.r(babVar);
                    hm.d3(babVar, 400L);
                }
            }
        }
    }

    public Bitmap getPlayingBitmap() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x040a  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        qbb qbbVar;
        float f;
        float f2;
        int i;
        ArrayList arrayList;
        float f3;
        float f4;
        boolean z2;
        if (view instanceof qbb) {
            int i2 = 3;
            float f5 = 2.0f;
            int i3 = 0;
            if (view instanceof adb) {
                adb adbVar = (adb) view;
                TL_stories.MediaArea mediaArea = adbVar.b;
                x88 x88Var = ((a88) this).J;
                boolean z3 = x88Var.s1;
                w88 w88Var = x88Var.E1;
                if (!z3 && w88Var.a != null) {
                    l79 d = l79.d(mediaArea.reaction);
                    if (!d.equals(l79.d(w88Var.a.sent_reaction))) {
                        x88Var.E0(d);
                    }
                }
                adbVar.performHapticFeedback(3);
                adbVar.L.a.w0(false);
                yw3 yw3Var = x88Var.a1;
                Random random = yw3Var.h;
                FrameLayout frameLayout = yw3Var.H;
                ArrayList arrayList2 = yw3Var.G;
                if (arrayList2.size() <= 12) {
                    l79 d2 = l79.d(mediaArea.reaction);
                    String str = d2.f;
                    if (str == null) {
                        str = s67.U(wm.e(yw3Var.b, d2.g));
                    }
                    float measuredHeight = adbVar.getMeasuredHeight();
                    float measuredWidth = adbVar.getMeasuredWidth();
                    View view2 = (View) adbVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f2 = view2.getWidth() * 0.4f;
                        f = f2;
                    } else {
                        f = measuredHeight;
                        f2 = measuredWidth;
                    }
                    String p = yw3.p(str);
                    int hashCode = adbVar.hashCode();
                    boolean z4 = adbVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (d2.f != null) {
                        boolean d3 = yw3Var.d(p, hashCode, null, null, -1, false, false, f2, f, z4);
                        i = hashCode;
                        f3 = f2;
                        f4 = f;
                        z2 = z4;
                        if (d3) {
                            if (arrayList2.isEmpty()) {
                                return;
                            }
                            xw3 xw3Var = (xw3) b10.g(1, arrayList2);
                            xw3Var.getClass();
                            xw3Var.e = f4;
                            xw3Var.d = f3;
                            xw3Var.a = adbVar.getTranslationX() - (xw3Var.d / 2.0f);
                            float translationY = adbVar.getTranslationY();
                            float f6 = xw3Var.d;
                            xw3Var.b = translationY - (1.5f * f6);
                            boolean z5 = xw3Var.m;
                            float f7 = xw3Var.a;
                            if (z5) {
                                xw3Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                xw3Var.a = ((-f6) * 0.2f) + f7;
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
                    if (d2.g == 0 || adbVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i4 = 0;
                    while (i3 < arrayList.size()) {
                        yw3 yw3Var2 = yw3Var;
                        float f8 = f5;
                        if (((xw3) arrayList.get(i3)).k == d2.g) {
                            i4++;
                        }
                        i3++;
                        yw3Var = yw3Var2;
                        f5 = f8;
                    }
                    float f9 = f5;
                    yw3 yw3Var3 = yw3Var;
                    if (i4 < 4) {
                        xw3 xw3Var2 = new xw3();
                        xw3Var2.j = ym.a(adbVar.getAnimatedEmojiDrawable(), true, true);
                        if (!xw3Var2.i) {
                            xw3Var2.f = ((random.nextInt() % 101) / 100.0f) * (f3 / 4.0f);
                            xw3Var2.g = ((random.nextInt() % 101) / 100.0f) * (f4 / 4.0f);
                        }
                        xw3Var2.p = i;
                        xw3Var2.q = null;
                        xw3Var2.k = d2.g;
                        xw3Var2.m = z2;
                        xw3Var2.e = f4;
                        xw3Var2.d = f3;
                        xw3Var2.a = adbVar.getTranslationX() - (xw3Var2.d / f9);
                        float translationY2 = adbVar.getTranslationY();
                        float f10 = xw3Var2.d;
                        xw3Var2.b = translationY2 - (1.5f * f10);
                        xw3Var2.a = ((-f10) * 1.8f) + xw3Var2.a;
                        if (yw3Var3.n) {
                            xw3Var2.j.f(frameLayout);
                        }
                        arrayList.add(xw3Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                hm.d3(new bab(this, (byte) 2), 200L);
                TL_stories.MediaArea mediaArea2 = this.b.b;
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaChannelPost) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).channel_id);
                    bundle.putInt("message_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).msg_id);
                    ((a88) this).I.L(new zv1(bundle));
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaUrl) {
                    m11.u(getContext(), ((TL_stories.TL_mediaAreaUrl) this.b.b).url);
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaStarGift) {
                    String str2 = ((TL_stories.TL_mediaAreaStarGift) mediaArea2).slug;
                    m11.u(getContext(), "https://" + ye7.t1(aec.t0).N2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                nt8 nt8Var = new nt8(i2, (byte) 1);
                nt8Var.w = true;
                nt8Var.T0 = this.b.b;
                nt8Var.setResourceProvider(this.n);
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
                    nt8Var.U0 = true;
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = ((TL_stories.TL_mediaAreaGeoPoint) mediaArea3).geo;
                    tL_message.media = tL_messageMediaGeo;
                }
                nt8Var.V0 = false;
                nt8Var.G0(new s67(aec.t0, tL_message, false, false));
                ((a88) this).I.L(nt8Var);
                this.b = null;
                invalidate();
                return;
            }
            qbb qbbVar2 = (qbb) view;
            this.a = qbbVar2;
            this.b = qbbVar2;
            invalidate();
            ei5 ei5Var = this.c;
            if (ei5Var != null) {
                ei5Var.f(true);
                this.c = null;
            }
            ei5 ei5Var2 = new ei5(getContext(), 0);
            Paint paint = new Paint(1);
            ei5Var2.c0 = paint;
            paint.setPathEffect(new CornerPathEffect(ei5Var2.w));
            hg0 hg0Var = new hg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new di5(ei5Var2, r7));
            ei5Var2.b0 = hg0Var;
            hg0Var.setCallback(ei5Var2);
            ei5Var2.p(0.0f, this.b.getTranslationX() - hm.L(8.0f));
            ei5Var2.d = 5000L;
            this.c = ei5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TL_stories.MediaArea mediaArea4 = this.b.b;
            if (mediaArea4 instanceof TL_stories.TL_mediaAreaChannelPost) {
                spannableStringBuilder.append((CharSequence) nd6.M0(2131744069, null));
            } else if (mediaArea4 instanceof TL_stories.TL_mediaAreaStarGift) {
                spannableStringBuilder.append((CharSequence) nd6.M0(2131744071, null));
            } else {
                if (mediaArea4 instanceof TL_stories.TL_mediaAreaUrl) {
                    ei5Var2.q(true);
                    spannableStringBuilder.append((CharSequence) nd6.M0(2131744215, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = (TL_stories.TL_mediaAreaUrl) this.b.b;
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append(TextUtils.ellipsize(tL_mediaAreaUrl.url, this.c.getTextPaint(), hm.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(brb.p1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new af8((byte) 1), length, spannableStringBuilder.length(), 33);
                    ei5Var2.n(11.0f, 7.0f, 11.0f, 7.0f);
                    z = true;
                    SpannableString spannableString = new SpannableString(">");
                    do2 do2Var = new do2(R.drawable.photos_arrow, 0);
                    float L = hm.L(!z ? 1.0f : 2.0f);
                    float L2 = hm.L(!z ? 0.0f : 1.0f);
                    do2Var.r = L;
                    do2Var.s = L2;
                    spannableString.setSpan(do2Var, 0, spannableString.length(), 33);
                    SpannableString spannableString2 = new SpannableString("<");
                    do2 do2Var2 = new do2(R.drawable.attach_arrow_right, 0);
                    float L3 = hm.L(!z ? -1.0f : -2.0f);
                    float L4 = hm.L(z ? 0.0f : 1.0f);
                    do2Var2.r = L3;
                    do2Var2.s = L4;
                    do2Var2.I = -1.0f;
                    do2Var2.J = 1.0f;
                    spannableString2.setSpan(do2Var2, 0, spannableString2.length(), 33);
                    if (hm.J1(spannableStringBuilder)) {
                        spannableString = spannableString2;
                    }
                    hm.G2(spannableStringBuilder, spannableString, ">");
                    ei5Var2.u(spannableStringBuilder);
                    ei5Var2.r0 = new e5b(this, ei5Var2, (byte) 27);
                    float f11 = !z ? 100 : 50;
                    r7 = this.b.getTranslationY() - ((float) hm.L(f11)) < ((float) hm.L(100.0f)) ? (byte) 1 : (byte) 0;
                    ei5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
                    qbbVar = this.b;
                    if ((qbbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) || (r7 == 0 ? (qbbVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - hm.L(f11) >= hm.L(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + qbbVar.getTranslationY() <= getMeasuredHeight() - hm.L(120.0f))) {
                        qbb qbbVar3 = this.b;
                        if (r7 == 0) {
                            ei5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + qbbVar3.getTranslationY());
                        } else {
                            ei5Var2.setTranslationY((qbbVar3.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - hm.L(f11));
                        }
                    } else {
                        ei5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    ei5Var2.setOnClickListener(new ama(this, (byte) 15));
                    ei5Var2.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
                    this.d.addView(ei5Var2, dve.c(f11, -1));
                    ei5Var2.w();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) nd6.M0(2131744070, null));
            }
            z = false;
            SpannableString spannableString3 = new SpannableString(">");
            do2 do2Var3 = new do2(R.drawable.photos_arrow, 0);
            float L5 = hm.L(!z ? 1.0f : 2.0f);
            float L22 = hm.L(!z ? 0.0f : 1.0f);
            do2Var3.r = L5;
            do2Var3.s = L22;
            spannableString3.setSpan(do2Var3, 0, spannableString3.length(), 33);
            SpannableString spannableString22 = new SpannableString("<");
            do2 do2Var22 = new do2(R.drawable.attach_arrow_right, 0);
            float L32 = hm.L(!z ? -1.0f : -2.0f);
            float L42 = hm.L(z ? 0.0f : 1.0f);
            do2Var22.r = L32;
            do2Var22.s = L42;
            do2Var22.I = -1.0f;
            do2Var22.J = 1.0f;
            spannableString22.setSpan(do2Var22, 0, spannableString22.length(), 33);
            if (hm.J1(spannableStringBuilder)) {
            }
            hm.G2(spannableStringBuilder, spannableString3, ">");
            ei5Var2.u(spannableStringBuilder);
            ei5Var2.r0 = new e5b(this, ei5Var2, (byte) 27);
            float f112 = !z ? 100 : 50;
            if (this.b.getTranslationY() - ((float) hm.L(f112)) < ((float) hm.L(100.0f))) {
            }
            ei5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
            qbbVar = this.b;
            if (qbbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
            }
            qbb qbbVar32 = this.b;
            if (r7 == 0) {
            }
            ei5Var2.setOnClickListener(new ama(this, (byte) 15));
            ei5Var2.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
            this.d.addView(ei5Var2, dve.c(f112, -1));
            ei5Var2.w();
            b(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.G;
        if (bitmap != null) {
            bitmap.recycle();
            this.G = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt == this.d) {
                childAt.layout(0, 0, i3 - i, i4 - i2);
            } else if (childAt instanceof qbb) {
                qbb qbbVar = (qbb) childAt;
                TL_stories.MediaArea mediaArea = qbbVar.b;
                int measuredWidth = qbbVar.getMeasuredWidth();
                int measuredHeight = qbbVar.getMeasuredHeight();
                qbbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                qbbVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                qbbVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                qbbVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof rbb) {
                rbb rbbVar = (rbb) childAt;
                TL_stories.MediaArea mediaArea2 = rbbVar.a;
                int measuredWidth2 = rbbVar.getMeasuredWidth();
                int measuredHeight2 = rbbVar.getMeasuredHeight();
                rbbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                rbbVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                rbbVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                rbbVar.setRotation((float) mediaArea2.coordinates.rotation);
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
            } else if (childAt instanceof qbb) {
                qbb qbbVar = (qbb) getChildAt(i3);
                qbbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((qbbVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((qbbVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof rbb) {
                rbb rbbVar = (rbb) getChildAt(i3);
                rbbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((rbbVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((rbbVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ei5 ei5Var;
        if (getChildCount() == 0 || (ei5Var = this.c) == null || !ei5Var.W) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            ei5 ei5Var2 = this.c;
            if (ei5Var2 != null) {
                ei5Var2.f(true);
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
