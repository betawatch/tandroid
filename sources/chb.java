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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public abstract class chb extends FrameLayout implements View.OnClickListener {
    public final fn E;
    private final Path F;
    public Bitmap G;
    public boolean H;
    public ahb a;
    public ahb b;
    public xl5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final fd8 h;
    public final e83 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final fn y;

    public chb(Context context, fd8 fd8Var, e83 e83Var) {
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
        this.h = fd8Var;
        this.n = e83Var;
        this.y = new fn(fd8Var, 0L, 120L, new LinearInterpolator());
        this.E = new fn(fd8Var, 0L, 360L, r63.h);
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
            if (((umc) kgbVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                arrayList.add(((umc) kgbVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, ey3 ey3Var) {
        d(storyItem, storyItem != null ? storyItem.media_areas : null, ey3Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, ey3 ey3Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        xl5 xl5Var = this.c;
        if (xl5Var != null) {
            xl5Var.f(true);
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
                    iib iibVar = new iib(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, ey3Var);
                    if (storyItem != null) {
                        iibVar.c(storyItem.views, false);
                    }
                    n7f.a(iibVar);
                    view = iibVar;
                } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                    TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                    q5d q5dVar = new q5d();
                    q5dVar.c = tL_mediaAreaWeather.emoji;
                    q5dVar.d = (float) tL_mediaAreaWeather.temperature_c;
                    gj6 gj6Var = new gj6(getContext(), am.p);
                    gj6Var.setMaxWidth(am.q.x);
                    gj6Var.setIsVideo(true);
                    gj6Var.d(djc.t0, q5dVar.c);
                    gj6Var.setText(q5dVar.a());
                    gj6Var.e(3, tL_mediaAreaWeather.color);
                    view = new bhb(getContext(), gj6Var, mediaArea);
                } else {
                    view = new ahb(getContext(), this.h, mediaArea);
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
            ahb ahbVar = this.b;
            float d = this.y.d((ahbVar == null || !ahbVar.s || ahbVar.x) ? false : true);
            ahb ahbVar2 = this.b;
            boolean z = ahbVar2 != null && ahbVar2.x;
            float d2 = this.E.d(z);
            RectF rectF2 = this.w;
            if (d > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ru7.d4, 31);
                canvas2.drawColor(jwb.r1(d, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof ahb) {
                        fn fnVar = ((ahb) childAt).a;
                        ahb ahbVar3 = this.b;
                        float d3 = fnVar.d(childAt == ahbVar3 && ahbVar3.s);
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
                    bitmap = ((dd8) this).J.getPlayingBitmap();
                    this.G = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(jwb.r1(d2, 805306368));
                    canvas2.save();
                    this.F.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    ahb ahbVar4 = this.a;
                    float U1 = am.U1(1.0f, (ahbVar4.y ? ahbVar4.r.a(0.05f) : 1.0f) * 1.05f, d2);
                    canvas2.scale(U1, U1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    float measuredWidth = (mediaAreaCoordinates.flags & 1) != 0 ? (float) ((mediaAreaCoordinates.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
                    this.F.addRoundRect(rectF, measuredWidth, measuredWidth, Path.Direction.CW);
                    canvas2.clipPath(this.F);
                    RectF rectF3 = am.P;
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
                    canvas2.scale(this.a.getScaleX() * U1, this.a.getScaleY() * U1, this.a.getPivotX(), this.a.getPivotY());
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
        if (this.H) {
            return;
        }
        this.H = true;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ahb) {
                ahb ahbVar = (ahb) childAt;
                lab labVar = ahbVar.I;
                if (ahbVar.w) {
                    am.r(labVar);
                    am.g3(labVar, 400L);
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
            if (view instanceof iib) {
                iib iibVar = (iib) view;
                TL_stories.MediaArea mediaArea = iibVar.b;
                zd8 zd8Var = ((dd8) this).J;
                boolean z3 = zd8Var.c1;
                yd8 yd8Var = zd8Var.o1;
                if (!z3 && yd8Var.a != null) {
                    sc9 d = sc9.d(mediaArea.reaction);
                    if (!d.equals(sc9.d(yd8Var.a.sent_reaction))) {
                        zd8Var.y0(d);
                    }
                }
                iibVar.performHapticFeedback(3);
                iibVar.L.a.w0(false);
                ey3 ey3Var = zd8Var.K0;
                Random random = ey3Var.h;
                FrameLayout frameLayout = ey3Var.H;
                ArrayList arrayList2 = ey3Var.G;
                if (arrayList2.size() <= 12) {
                    sc9 d2 = sc9.d(mediaArea.reaction);
                    String str = d2.f;
                    if (str == null) {
                        str = ca7.U(pm.e(ey3Var.b, d2.g));
                    }
                    float measuredHeight = iibVar.getMeasuredHeight();
                    float measuredWidth = iibVar.getMeasuredWidth();
                    View view2 = (View) iibVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f2 = view2.getWidth() * 0.4f;
                        f = f2;
                    } else {
                        f = measuredHeight;
                        f2 = measuredWidth;
                    }
                    String p = ey3.p(str);
                    int hashCode = iibVar.hashCode();
                    boolean z4 = iibVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (d2.f != null) {
                        boolean d3 = ey3Var.d(p, hashCode, null, null, -1, false, false, f2, f, z4);
                        i = hashCode;
                        f3 = f2;
                        f4 = f;
                        z2 = z4;
                        if (d3) {
                            if (arrayList2.isEmpty()) {
                                return;
                            }
                            dy3 dy3Var = (dy3) j10.g(1, arrayList2);
                            dy3Var.getClass();
                            dy3Var.e = f4;
                            dy3Var.d = f3;
                            dy3Var.a = iibVar.getTranslationX() - (dy3Var.d / 2.0f);
                            float translationY = iibVar.getTranslationY();
                            float f6 = dy3Var.d;
                            dy3Var.b = translationY - (1.5f * f6);
                            boolean z5 = dy3Var.m;
                            float f7 = dy3Var.a;
                            if (z5) {
                                dy3Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                dy3Var.a = ((-f6) * 0.2f) + f7;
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
                    if (d2.g == 0 || iibVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i4 = 0;
                    while (i3 < arrayList.size()) {
                        ey3 ey3Var2 = ey3Var;
                        float f8 = f5;
                        if (((dy3) arrayList.get(i3)).k == d2.g) {
                            i4++;
                        }
                        i3++;
                        ey3Var = ey3Var2;
                        f5 = f8;
                    }
                    float f9 = f5;
                    ey3 ey3Var3 = ey3Var;
                    if (i4 < 4) {
                        dy3 dy3Var2 = new dy3();
                        dy3Var2.j = rm.a(iibVar.getAnimatedEmojiDrawable(), true, true);
                        if (!dy3Var2.i) {
                            dy3Var2.f = ((random.nextInt() % 101) / 100.0f) * (f3 / 4.0f);
                            dy3Var2.g = ((random.nextInt() % 101) / 100.0f) * (f4 / 4.0f);
                        }
                        dy3Var2.p = i;
                        dy3Var2.q = null;
                        dy3Var2.k = d2.g;
                        dy3Var2.m = z2;
                        dy3Var2.e = f4;
                        dy3Var2.d = f3;
                        dy3Var2.a = iibVar.getTranslationX() - (dy3Var2.d / f9);
                        float translationY2 = iibVar.getTranslationY();
                        float f10 = dy3Var2.d;
                        dy3Var2.b = translationY2 - (1.5f * f10);
                        dy3Var2.a = ((-f10) * 1.8f) + dy3Var2.a;
                        if (ey3Var3.n) {
                            dy3Var2.j.f(frameLayout);
                        }
                        arrayList.add(dy3Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                am.g3(new lab((Object) this, (byte) 13), 200L);
                TL_stories.MediaArea mediaArea2 = this.b.b;
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaChannelPost) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).channel_id);
                    bundle.putInt("message_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).msg_id);
                    ((dd8) this).I.L(new hw1(bundle));
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaUrl) {
                    v11.u(getContext(), ((TL_stories.TL_mediaAreaUrl) this.b.b).url);
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaStarGift) {
                    String str2 = ((TL_stories.TL_mediaAreaStarGift) mediaArea2).slug;
                    v11.u(getContext(), "https://" + li7.s1(djc.t0).P2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                vy8 vy8Var = new vy8(i2, (byte) 1);
                vy8Var.w = true;
                vy8Var.T0 = this.b.b;
                vy8Var.setResourceProvider(this.n);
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
                    vy8Var.U0 = true;
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = ((TL_stories.TL_mediaAreaGeoPoint) mediaArea3).geo;
                    tL_message.media = tL_messageMediaGeo;
                }
                vy8Var.V0 = false;
                vy8Var.H0(new ca7(djc.t0, tL_message, false, false));
                ((dd8) this).I.L(vy8Var);
                this.b = null;
                invalidate();
                return;
            }
            ahb ahbVar2 = (ahb) view;
            this.a = ahbVar2;
            this.b = ahbVar2;
            invalidate();
            xl5 xl5Var = this.c;
            if (xl5Var != null) {
                xl5Var.f(true);
                this.c = null;
            }
            xl5 xl5Var2 = new xl5(getContext(), 0);
            Paint paint = new Paint(1);
            xl5Var2.c0 = paint;
            paint.setPathEffect(new CornerPathEffect(xl5Var2.w));
            pg0 pg0Var = new pg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new wl5(xl5Var2, r7));
            xl5Var2.b0 = pg0Var;
            pg0Var.setCallback(xl5Var2);
            xl5Var2.p(0.0f, this.b.getTranslationX() - am.M(8.0f));
            xl5Var2.d = 5000L;
            this.c = xl5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TL_stories.MediaArea mediaArea4 = this.b.b;
            if (mediaArea4 instanceof TL_stories.TL_mediaAreaChannelPost) {
                spannableStringBuilder.append((CharSequence) jh6.M0(2131744020, null));
            } else if (mediaArea4 instanceof TL_stories.TL_mediaAreaStarGift) {
                spannableStringBuilder.append((CharSequence) jh6.M0(2131744022, null));
            } else {
                if (mediaArea4 instanceof TL_stories.TL_mediaAreaUrl) {
                    xl5Var2.q(true);
                    spannableStringBuilder.append((CharSequence) jh6.M0(2131744166, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = (TL_stories.TL_mediaAreaUrl) this.b.b;
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append(TextUtils.ellipsize(tL_mediaAreaUrl.url, this.c.getTextPaint(), am.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(jwb.r1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new fk8((byte) 1), length, spannableStringBuilder.length(), 33);
                    xl5Var2.n(11.0f, 7.0f, 11.0f, 7.0f);
                    z = true;
                    SpannableString spannableString = new SpannableString(">");
                    wo2 wo2Var = new wo2(R.drawable.photos_arrow, 0);
                    float M = am.M(!z ? 1.0f : 2.0f);
                    float M2 = am.M(!z ? 0.0f : 1.0f);
                    wo2Var.r = M;
                    wo2Var.s = M2;
                    spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
                    SpannableString spannableString2 = new SpannableString("<");
                    wo2 wo2Var2 = new wo2(R.drawable.attach_arrow_right, 0);
                    float M3 = am.M(!z ? -1.0f : -2.0f);
                    float M4 = am.M(z ? 0.0f : 1.0f);
                    wo2Var2.r = M3;
                    wo2Var2.s = M4;
                    wo2Var2.I = -1.0f;
                    wo2Var2.J = 1.0f;
                    spannableString2.setSpan(wo2Var2, 0, spannableString2.length(), 33);
                    if (am.M1(spannableStringBuilder)) {
                        spannableString = spannableString2;
                    }
                    am.J2(spannableStringBuilder, spannableString, ">");
                    xl5Var2.u(spannableStringBuilder);
                    xl5Var2.r0 = new sdb(this, xl5Var2, (byte) 22);
                    float f11 = !z ? 100 : 50;
                    r7 = this.b.getTranslationY() - ((float) am.M(f11)) < ((float) am.M(100.0f)) ? (byte) 1 : (byte) 0;
                    xl5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
                    ahbVar = this.b;
                    if ((ahbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) || (r7 == 0 ? (ahbVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - am.M(f11) >= am.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + ahbVar.getTranslationY() <= getMeasuredHeight() - am.M(120.0f))) {
                        ahb ahbVar3 = this.b;
                        if (r7 == 0) {
                            xl5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + ahbVar3.getTranslationY());
                        } else {
                            xl5Var2.setTranslationY((ahbVar3.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - am.M(f11));
                        }
                    } else {
                        xl5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    xl5Var2.setOnClickListener(new opa(this, (byte) 18));
                    xl5Var2.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
                    this.d.addView(xl5Var2, b1f.c(f11, -1));
                    xl5Var2.w();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) jh6.M0(2131744021, null));
            }
            z = false;
            SpannableString spannableString3 = new SpannableString(">");
            wo2 wo2Var3 = new wo2(R.drawable.photos_arrow, 0);
            float M5 = am.M(!z ? 1.0f : 2.0f);
            float M22 = am.M(!z ? 0.0f : 1.0f);
            wo2Var3.r = M5;
            wo2Var3.s = M22;
            spannableString3.setSpan(wo2Var3, 0, spannableString3.length(), 33);
            SpannableString spannableString22 = new SpannableString("<");
            wo2 wo2Var22 = new wo2(R.drawable.attach_arrow_right, 0);
            float M32 = am.M(!z ? -1.0f : -2.0f);
            float M42 = am.M(z ? 0.0f : 1.0f);
            wo2Var22.r = M32;
            wo2Var22.s = M42;
            wo2Var22.I = -1.0f;
            wo2Var22.J = 1.0f;
            spannableString22.setSpan(wo2Var22, 0, spannableString22.length(), 33);
            if (am.M1(spannableStringBuilder)) {
            }
            am.J2(spannableStringBuilder, spannableString3, ">");
            xl5Var2.u(spannableStringBuilder);
            xl5Var2.r0 = new sdb(this, xl5Var2, (byte) 22);
            float f112 = !z ? 100 : 50;
            if (this.b.getTranslationY() - ((float) am.M(f112)) < ((float) am.M(100.0f))) {
            }
            xl5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
            ahbVar = this.b;
            if (ahbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
            }
            ahb ahbVar32 = this.b;
            if (r7 == 0) {
            }
            xl5Var2.setOnClickListener(new opa(this, (byte) 18));
            xl5Var2.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
            this.d.addView(xl5Var2, b1f.c(f112, -1));
            xl5Var2.w();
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
            } else if (childAt instanceof ahb) {
                ahb ahbVar = (ahb) childAt;
                TL_stories.MediaArea mediaArea = ahbVar.b;
                int measuredWidth = ahbVar.getMeasuredWidth();
                int measuredHeight = ahbVar.getMeasuredHeight();
                ahbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                ahbVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                ahbVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                ahbVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof bhb) {
                bhb bhbVar = (bhb) childAt;
                TL_stories.MediaArea mediaArea2 = bhbVar.a;
                int measuredWidth2 = bhbVar.getMeasuredWidth();
                int measuredHeight2 = bhbVar.getMeasuredHeight();
                bhbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                bhbVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                bhbVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                bhbVar.setRotation((float) mediaArea2.coordinates.rotation);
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
        xl5 xl5Var;
        if (getChildCount() == 0 || (xl5Var = this.c) == null || !xl5Var.W) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            xl5 xl5Var2 = this.c;
            if (xl5Var2 != null) {
                xl5Var2.f(true);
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
