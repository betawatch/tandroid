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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class tsb extends FrameLayout implements View.OnClickListener {
    public final io H;
    private final Path I;
    public Bitmap J;
    public boolean K;
    public rsb a;
    public rsb b;
    public ws5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final qm8 h;
    public final cb3 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final io y;

    public tsb(Context context, qm8 qm8Var, cb3 cb3Var) {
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
        this.h = qm8Var;
        this.n = cb3Var;
        this.y = new io(qm8Var, 0L, 120L, new LinearInterpolator());
        this.H = new io(qm8Var, 0L, 360L, m93.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(bsb bsbVar) {
        if (bsbVar == null || bsbVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < bsbVar.T0.size(); i++) {
            if (((l0d) bsbVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                arrayList.add(((l0d) bsbVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, y24 y24Var) {
        d(storyItem, storyItem != null ? storyItem.media_areas : null, y24Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, y24 y24Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        ws5 ws5Var = this.c;
        if (ws5Var != null) {
            ws5Var.f(true);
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
                    aub aubVar = new aub(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, y24Var);
                    if (storyItem != null) {
                        aubVar.c(storyItem.views, false);
                    }
                    anf.a(aubVar);
                    view = aubVar;
                } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                    TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                    tkd tkdVar = new tkd();
                    tkdVar.c = tL_mediaAreaWeather.emoji;
                    tkdVar.d = (float) tL_mediaAreaWeather.temperature_c;
                    vq6 vq6Var = new vq6(getContext(), cn.p);
                    vq6Var.setMaxWidth(cn.q.x);
                    vq6Var.setIsVideo(true);
                    vq6Var.d(hwc.w0, tkdVar.c);
                    vq6Var.setText(tkdVar.a());
                    vq6Var.e(3, tL_mediaAreaWeather.color);
                    view = new ssb(getContext(), vq6Var, mediaArea);
                } else {
                    view = new rsb(getContext(), this.h, mediaArea);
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
            rsb rsbVar = this.b;
            float e = this.y.e((rsbVar == null || !rsbVar.s || rsbVar.x) ? false : true);
            rsb rsbVar2 = this.b;
            boolean z = rsbVar2 != null && rsbVar2.x;
            float e2 = this.H.e(z);
            RectF rectF2 = this.w;
            if (e > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), j38.d4, 31);
                canvas2.drawColor(l8c.q1(e, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof rsb) {
                        io ioVar = ((rsb) childAt).a;
                        rsb rsbVar3 = this.b;
                        float e3 = ioVar.e(childAt == rsbVar3 && rsbVar3.s);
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
                    bitmap = ((om8) this).M.getPlayingBitmap();
                    this.J = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(l8c.q1(e2, 805306368));
                    canvas2.save();
                    this.I.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    rsb rsbVar4 = this.a;
                    float V1 = cn.V1(1.0f, (rsbVar4.y ? rsbVar4.r.a(0.05f) : 1.0f) * 1.05f, e2);
                    canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    float measuredWidth = (mediaAreaCoordinates.flags & 1) != 0 ? (float) ((mediaAreaCoordinates.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
                    this.I.addRoundRect(rectF, measuredWidth, measuredWidth, Path.Direction.CW);
                    canvas2.clipPath(this.I);
                    RectF rectF3 = cn.P;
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
        } else if (view instanceof rsb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((rsb) view).a(canvas);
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
            if (childAt instanceof rsb) {
                rsb rsbVar = (rsb) childAt;
                adb adbVar = rsbVar.L;
                if (rsbVar.w) {
                    cn.r(adbVar);
                    cn.h3(adbVar, 400L);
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
        rsb rsbVar;
        float f;
        float f2;
        int i;
        ArrayList arrayList;
        float f3;
        float f4;
        boolean z2;
        if (view instanceof rsb) {
            int i2 = 3;
            float f5 = 2.0f;
            int i3 = 0;
            if (view instanceof aub) {
                aub aubVar = (aub) view;
                TL_stories.MediaArea mediaArea = aubVar.b;
                jn8 jn8Var = ((om8) this).M;
                boolean z3 = jn8Var.g1;
                in8 in8Var = jn8Var.s1;
                if (!z3 && in8Var.a != null) {
                    pm9 d = pm9.d(mediaArea.reaction);
                    if (!d.equals(pm9.d(in8Var.a.sent_reaction))) {
                        jn8Var.y0(d);
                    }
                }
                aubVar.performHapticFeedback(3);
                aubVar.O.a.v0(false);
                y24 y24Var = jn8Var.O0;
                Random random = y24Var.h;
                FrameLayout frameLayout = y24Var.K;
                ArrayList arrayList2 = y24Var.J;
                if (arrayList2.size() <= 12) {
                    pm9 d2 = pm9.d(mediaArea.reaction);
                    String str = d2.f;
                    if (str == null) {
                        str = fi7.V(rn.e(y24Var.b, d2.g));
                    }
                    float measuredHeight = aubVar.getMeasuredHeight();
                    float measuredWidth = aubVar.getMeasuredWidth();
                    View view2 = (View) aubVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f2 = view2.getWidth() * 0.4f;
                        f = f2;
                    } else {
                        f = measuredHeight;
                        f2 = measuredWidth;
                    }
                    String p = y24.p(str);
                    int hashCode = aubVar.hashCode();
                    boolean z4 = aubVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (d2.f != null) {
                        boolean d3 = y24Var.d(p, hashCode, null, null, -1, false, false, f2, f, z4);
                        i = hashCode;
                        f3 = f2;
                        f4 = f;
                        z2 = z4;
                        if (d3) {
                            if (arrayList2.isEmpty()) {
                                return;
                            }
                            x24 x24Var = (x24) y50.g(1, arrayList2);
                            x24Var.getClass();
                            x24Var.e = f4;
                            x24Var.d = f3;
                            x24Var.a = aubVar.getTranslationX() - (x24Var.d / 2.0f);
                            float translationY = aubVar.getTranslationY();
                            float f6 = x24Var.d;
                            x24Var.b = translationY - (1.5f * f6);
                            boolean z5 = x24Var.m;
                            float f7 = x24Var.a;
                            if (z5) {
                                x24Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                x24Var.a = ((-f6) * 0.2f) + f7;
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
                    if (d2.g == 0 || aubVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i4 = 0;
                    while (i3 < arrayList.size()) {
                        y24 y24Var2 = y24Var;
                        float f8 = f5;
                        if (((x24) arrayList.get(i3)).k == d2.g) {
                            i4++;
                        }
                        i3++;
                        y24Var = y24Var2;
                        f5 = f8;
                    }
                    float f9 = f5;
                    y24 y24Var3 = y24Var;
                    if (i4 < 4) {
                        x24 x24Var2 = new x24();
                        x24Var2.j = tn.a(aubVar.getAnimatedEmojiDrawable(), true, true);
                        if (!x24Var2.i) {
                            x24Var2.f = ((random.nextInt() % 101) / 100.0f) * (f3 / 4.0f);
                            x24Var2.g = ((random.nextInt() % 101) / 100.0f) * (f4 / 4.0f);
                        }
                        x24Var2.p = i;
                        x24Var2.q = null;
                        x24Var2.k = d2.g;
                        x24Var2.m = z2;
                        x24Var2.e = f4;
                        x24Var2.d = f3;
                        x24Var2.a = aubVar.getTranslationX() - (x24Var2.d / f9);
                        float translationY2 = aubVar.getTranslationY();
                        float f10 = x24Var2.d;
                        x24Var2.b = translationY2 - (1.5f * f10);
                        x24Var2.a = ((-f10) * 1.8f) + x24Var2.a;
                        if (y24Var3.n) {
                            x24Var2.j.f(frameLayout);
                        }
                        arrayList.add(x24Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                cn.h3(new adb((Object) this, (byte) 25), 200L);
                TL_stories.MediaArea mediaArea2 = this.b.b;
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaChannelPost) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).channel_id);
                    bundle.putInt("message_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).msg_id);
                    ((om8) this).L.L(new yx1(bundle));
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaUrl) {
                    m31.u(getContext(), ((TL_stories.TL_mediaAreaUrl) this.b.b).url);
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaStarGift) {
                    String str2 = ((TL_stories.TL_mediaAreaStarGift) mediaArea2).slug;
                    m31.u(getContext(), "https://" + pq7.v1(hwc.w0).S2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                g89 g89Var = new g89(i2, (byte) 1);
                g89Var.w = true;
                g89Var.W0 = this.b.b;
                g89Var.setResourceProvider(this.n);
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
                    g89Var.X0 = true;
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = ((TL_stories.TL_mediaAreaGeoPoint) mediaArea3).geo;
                    tL_message.media = tL_messageMediaGeo;
                }
                g89Var.Y0 = false;
                g89Var.O0(new fi7(hwc.w0, tL_message, false, false));
                ((om8) this).L.L(g89Var);
                this.b = null;
                invalidate();
                return;
            }
            rsb rsbVar2 = (rsb) view;
            this.a = rsbVar2;
            this.b = rsbVar2;
            invalidate();
            ws5 ws5Var = this.c;
            if (ws5Var != null) {
                ws5Var.f(true);
                this.c = null;
            }
            ws5 ws5Var2 = new ws5(getContext(), 0);
            Paint paint = new Paint(1);
            ws5Var2.f0 = paint;
            paint.setPathEffect(new CornerPathEffect(ws5Var2.w));
            l4a l4aVar = new l4a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new vs5(ws5Var2, r7));
            ws5Var2.e0 = l4aVar;
            l4aVar.setCallback(ws5Var2);
            ws5Var2.q(0.0f, this.b.getTranslationX() - cn.M(8.0f));
            ws5Var2.d = 5000L;
            this.c = ws5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TL_stories.MediaArea mediaArea4 = this.b.b;
            if (mediaArea4 instanceof TL_stories.TL_mediaAreaChannelPost) {
                spannableStringBuilder.append((CharSequence) xo6.M0(2131743894, null));
            } else if (mediaArea4 instanceof TL_stories.TL_mediaAreaStarGift) {
                spannableStringBuilder.append((CharSequence) xo6.M0(2131743896, null));
            } else {
                if (mediaArea4 instanceof TL_stories.TL_mediaAreaUrl) {
                    ws5Var2.r(true);
                    spannableStringBuilder.append((CharSequence) xo6.M0(2131744040, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = (TL_stories.TL_mediaAreaUrl) this.b.b;
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append(TextUtils.ellipsize(tL_mediaAreaUrl.url, this.c.getTextPaint(), cn.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(l8c.q1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ot8((byte) 1), length, spannableStringBuilder.length(), 33);
                    ws5Var2.o(11.0f, 7.0f, 11.0f, 7.0f);
                    z = true;
                    SpannableString spannableString = new SpannableString(">");
                    pr2 pr2Var = new pr2(R.drawable.photos_arrow, 0);
                    float M = cn.M(!z ? 1.0f : 2.0f);
                    float M2 = cn.M(!z ? 0.0f : 1.0f);
                    pr2Var.r = M;
                    pr2Var.s = M2;
                    spannableString.setSpan(pr2Var, 0, spannableString.length(), 33);
                    SpannableString spannableString2 = new SpannableString("<");
                    pr2 pr2Var2 = new pr2(R.drawable.attach_arrow_right, 0);
                    float M3 = cn.M(!z ? -1.0f : -2.0f);
                    float M4 = cn.M(z ? 0.0f : 1.0f);
                    pr2Var2.r = M3;
                    pr2Var2.s = M4;
                    pr2Var2.L = -1.0f;
                    pr2Var2.M = 1.0f;
                    spannableString2.setSpan(pr2Var2, 0, spannableString2.length(), 33);
                    if (cn.N1(spannableStringBuilder)) {
                        spannableString = spannableString2;
                    }
                    cn.K2(spannableStringBuilder, spannableString, ">");
                    ws5Var2.v(spannableStringBuilder);
                    ws5Var2.u0 = new rpb(this, ws5Var2, (byte) 18);
                    float f11 = !z ? 100 : 50;
                    r7 = this.b.getTranslationY() - ((float) cn.M(f11)) < ((float) cn.M(100.0f)) ? (byte) 1 : (byte) 0;
                    ws5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
                    rsbVar = this.b;
                    if ((rsbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) || (r7 == 0 ? (rsbVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - cn.M(f11) >= cn.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + rsbVar.getTranslationY() <= getMeasuredHeight() - cn.M(120.0f))) {
                        rsb rsbVar3 = this.b;
                        if (r7 == 0) {
                            ws5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + rsbVar3.getTranslationY());
                        } else {
                            ws5Var2.setTranslationY((rsbVar3.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - cn.M(f11));
                        }
                    } else {
                        ws5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    ws5Var2.setOnClickListener(new rxa(this, (byte) 20));
                    ws5Var2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
                    this.d.addView(ws5Var2, mgf.c(f11, -1));
                    ws5Var2.y();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) xo6.M0(2131743895, null));
            }
            z = false;
            SpannableString spannableString3 = new SpannableString(">");
            pr2 pr2Var3 = new pr2(R.drawable.photos_arrow, 0);
            float M5 = cn.M(!z ? 1.0f : 2.0f);
            float M22 = cn.M(!z ? 0.0f : 1.0f);
            pr2Var3.r = M5;
            pr2Var3.s = M22;
            spannableString3.setSpan(pr2Var3, 0, spannableString3.length(), 33);
            SpannableString spannableString22 = new SpannableString("<");
            pr2 pr2Var22 = new pr2(R.drawable.attach_arrow_right, 0);
            float M32 = cn.M(!z ? -1.0f : -2.0f);
            float M42 = cn.M(z ? 0.0f : 1.0f);
            pr2Var22.r = M32;
            pr2Var22.s = M42;
            pr2Var22.L = -1.0f;
            pr2Var22.M = 1.0f;
            spannableString22.setSpan(pr2Var22, 0, spannableString22.length(), 33);
            if (cn.N1(spannableStringBuilder)) {
            }
            cn.K2(spannableStringBuilder, spannableString3, ">");
            ws5Var2.v(spannableStringBuilder);
            ws5Var2.u0 = new rpb(this, ws5Var2, (byte) 18);
            float f112 = !z ? 100 : 50;
            if (this.b.getTranslationY() - ((float) cn.M(f112)) < ((float) cn.M(100.0f))) {
            }
            ws5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
            rsbVar = this.b;
            if (rsbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
            }
            rsb rsbVar32 = this.b;
            if (r7 == 0) {
            }
            ws5Var2.setOnClickListener(new rxa(this, (byte) 20));
            ws5Var2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
            this.d.addView(ws5Var2, mgf.c(f112, -1));
            ws5Var2.y();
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
            } else if (childAt instanceof rsb) {
                rsb rsbVar = (rsb) childAt;
                TL_stories.MediaArea mediaArea = rsbVar.b;
                int measuredWidth = rsbVar.getMeasuredWidth();
                int measuredHeight = rsbVar.getMeasuredHeight();
                rsbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                rsbVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                rsbVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                rsbVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof ssb) {
                ssb ssbVar = (ssb) childAt;
                TL_stories.MediaArea mediaArea2 = ssbVar.a;
                int measuredWidth2 = ssbVar.getMeasuredWidth();
                int measuredHeight2 = ssbVar.getMeasuredHeight();
                ssbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                ssbVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                ssbVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                ssbVar.setRotation((float) mediaArea2.coordinates.rotation);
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
            } else if (childAt instanceof rsb) {
                rsb rsbVar = (rsb) getChildAt(i3);
                rsbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((rsbVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((rsbVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof ssb) {
                ssb ssbVar = (ssb) getChildAt(i3);
                ssbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((ssbVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((ssbVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ws5 ws5Var;
        if (getChildCount() == 0 || (ws5Var = this.c) == null || !ws5Var.c0) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            ws5 ws5Var2 = this.c;
            if (ws5Var2 != null) {
                ws5Var2.f(true);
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
