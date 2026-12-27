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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class orb extends FrameLayout implements View.OnClickListener {
    public final go H;
    private final Path I;
    public Bitmap J;
    public boolean K;
    public mrb a;
    public mrb b;
    public ls5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final ml8 h;
    public final ta3 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final go y;

    public orb(Context context, ml8 ml8Var, ta3 ta3Var) {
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
        this.h = ml8Var;
        this.n = ta3Var;
        this.y = new go(ml8Var, 0L, 120L, new LinearInterpolator());
        this.H = new go(ml8Var, 0L, 360L, c93.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(vqb vqbVar) {
        if (vqbVar == null || vqbVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < vqbVar.T0.size(); i++) {
            if (((bie) vqbVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                arrayList.add(((bie) vqbVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, s24 s24Var) {
        d(storyItem, storyItem != null ? storyItem.media_areas : null, s24Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, s24 s24Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        ls5 ls5Var = this.c;
        if (ls5Var != null) {
            ls5Var.f(true);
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
                    usb usbVar = new usb(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, s24Var);
                    if (storyItem != null) {
                        usbVar.c(storyItem.views, false);
                    }
                    y4h.a(usbVar);
                    view = usbVar;
                } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                    TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                    l2f l2fVar = new l2f();
                    l2fVar.c = tL_mediaAreaWeather.emoji;
                    l2fVar.d = (float) tL_mediaAreaWeather.temperature_c;
                    mq6 mq6Var = new mq6(getContext(), an.p);
                    mq6Var.setMaxWidth(an.q.x);
                    mq6Var.setIsVideo(true);
                    mq6Var.d(aee.w0, l2fVar.c);
                    mq6Var.setText(l2fVar.a());
                    mq6Var.e(3, tL_mediaAreaWeather.color);
                    view = new nrb(getContext(), mq6Var, mediaArea);
                } else {
                    view = new mrb(getContext(), this.h, mediaArea);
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
            mrb mrbVar = this.b;
            float e = this.y.e((mrbVar == null || !mrbVar.s || mrbVar.x) ? false : true);
            mrb mrbVar2 = this.b;
            boolean z = mrbVar2 != null && mrbVar2.x;
            float e2 = this.H.e(z);
            RectF rectF2 = this.w;
            if (e > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), q28.d4, 31);
                canvas2.drawColor(fqd.q1(e, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof mrb) {
                        go goVar = ((mrb) childAt).a;
                        mrb mrbVar3 = this.b;
                        float e3 = goVar.e(childAt == mrbVar3 && mrbVar3.s);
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
                    bitmap = ((kl8) this).M.getPlayingBitmap();
                    this.J = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(fqd.q1(e2, 805306368));
                    canvas2.save();
                    this.I.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    mrb mrbVar4 = this.a;
                    float V1 = an.V1(1.0f, (mrbVar4.y ? mrbVar4.r.a(0.05f) : 1.0f) * 1.05f, e2);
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
        } else if (view instanceof mrb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((mrb) view).a(canvas);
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
            if (childAt instanceof mrb) {
                mrb mrbVar = (mrb) childAt;
                ubb ubbVar = mrbVar.L;
                if (mrbVar.w) {
                    an.r(ubbVar);
                    an.i3(ubbVar, 400L);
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
        mrb mrbVar;
        float f;
        float f2;
        int i;
        ArrayList arrayList;
        float f3;
        float f4;
        boolean z2;
        if (view instanceof mrb) {
            int i2 = 3;
            float f5 = 2.0f;
            int i3 = 0;
            if (view instanceof usb) {
                usb usbVar = (usb) view;
                TL_stories.MediaArea mediaArea = usbVar.b;
                fm8 fm8Var = ((kl8) this).M;
                boolean z3 = fm8Var.g1;
                em8 em8Var = fm8Var.s1;
                if (!z3 && em8Var.a != null) {
                    kl9 d = kl9.d(mediaArea.reaction);
                    if (!d.equals(kl9.d(em8Var.a.sent_reaction))) {
                        fm8Var.y0(d);
                    }
                }
                usbVar.performHapticFeedback(3);
                usbVar.O.a.v0(false);
                s24 s24Var = fm8Var.O0;
                Random random = s24Var.h;
                FrameLayout frameLayout = s24Var.K;
                ArrayList arrayList2 = s24Var.J;
                if (arrayList2.size() <= 12) {
                    kl9 d2 = kl9.d(mediaArea.reaction);
                    String str = d2.f;
                    if (str == null) {
                        str = hh7.V(pn.e(s24Var.b, d2.g));
                    }
                    float measuredHeight = usbVar.getMeasuredHeight();
                    float measuredWidth = usbVar.getMeasuredWidth();
                    View view2 = (View) usbVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f2 = view2.getWidth() * 0.4f;
                        f = f2;
                    } else {
                        f = measuredHeight;
                        f2 = measuredWidth;
                    }
                    String p = s24.p(str);
                    int hashCode = usbVar.hashCode();
                    boolean z4 = usbVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (d2.f != null) {
                        boolean d3 = s24Var.d(p, hashCode, null, null, -1, false, false, f2, f, z4);
                        i = hashCode;
                        f3 = f2;
                        f4 = f;
                        z2 = z4;
                        if (d3) {
                            if (arrayList2.isEmpty()) {
                                return;
                            }
                            r24 r24Var = (r24) w50.g(1, arrayList2);
                            r24Var.getClass();
                            r24Var.e = f4;
                            r24Var.d = f3;
                            r24Var.a = usbVar.getTranslationX() - (r24Var.d / 2.0f);
                            float translationY = usbVar.getTranslationY();
                            float f6 = r24Var.d;
                            r24Var.b = translationY - (1.5f * f6);
                            boolean z5 = r24Var.m;
                            float f7 = r24Var.a;
                            if (z5) {
                                r24Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                r24Var.a = ((-f6) * 0.2f) + f7;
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
                    if (d2.g == 0 || usbVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i4 = 0;
                    while (i3 < arrayList.size()) {
                        s24 s24Var2 = s24Var;
                        float f8 = f5;
                        if (((r24) arrayList.get(i3)).k == d2.g) {
                            i4++;
                        }
                        i3++;
                        s24Var = s24Var2;
                        f5 = f8;
                    }
                    float f9 = f5;
                    s24 s24Var3 = s24Var;
                    if (i4 < 4) {
                        r24 r24Var2 = new r24();
                        r24Var2.j = rn.a(usbVar.getAnimatedEmojiDrawable(), true, true);
                        if (!r24Var2.i) {
                            r24Var2.f = ((random.nextInt() % 101) / 100.0f) * (f3 / 4.0f);
                            r24Var2.g = ((random.nextInt() % 101) / 100.0f) * (f4 / 4.0f);
                        }
                        r24Var2.p = i;
                        r24Var2.q = null;
                        r24Var2.k = d2.g;
                        r24Var2.m = z2;
                        r24Var2.e = f4;
                        r24Var2.d = f3;
                        r24Var2.a = usbVar.getTranslationX() - (r24Var2.d / f9);
                        float translationY2 = usbVar.getTranslationY();
                        float f10 = r24Var2.d;
                        r24Var2.b = translationY2 - (1.5f * f10);
                        r24Var2.a = ((-f10) * 1.8f) + r24Var2.a;
                        if (s24Var3.n) {
                            r24Var2.j.f(frameLayout);
                        }
                        arrayList.add(r24Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                an.i3(new ubb((Object) this, (byte) 25), 200L);
                TL_stories.MediaArea mediaArea2 = this.b.b;
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaChannelPost) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).channel_id);
                    bundle.putInt("message_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).msg_id);
                    ((kl8) this).L.L(new qx1(bundle));
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaUrl) {
                    f31.u(getContext(), ((TL_stories.TL_mediaAreaUrl) this.b.b).url);
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaStarGift) {
                    String str2 = ((TL_stories.TL_mediaAreaStarGift) mediaArea2).slug;
                    f31.u(getContext(), "https://" + wp7.w1(aee.w0).S2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                f79 f79Var = new f79(i2, (byte) 1);
                f79Var.w = true;
                f79Var.W0 = this.b.b;
                f79Var.setResourceProvider(this.n);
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
                    f79Var.X0 = true;
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = ((TL_stories.TL_mediaAreaGeoPoint) mediaArea3).geo;
                    tL_message.media = tL_messageMediaGeo;
                }
                f79Var.Y0 = false;
                f79Var.O0(new hh7(aee.w0, tL_message, false, false));
                ((kl8) this).L.L(f79Var);
                this.b = null;
                invalidate();
                return;
            }
            mrb mrbVar2 = (mrb) view;
            this.a = mrbVar2;
            this.b = mrbVar2;
            invalidate();
            ls5 ls5Var = this.c;
            if (ls5Var != null) {
                ls5Var.f(true);
                this.c = null;
            }
            ls5 ls5Var2 = new ls5(getContext(), 0);
            Paint paint = new Paint(1);
            ls5Var2.f0 = paint;
            paint.setPathEffect(new CornerPathEffect(ls5Var2.w));
            f3a f3aVar = new f3a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new ks5(ls5Var2, r7));
            ls5Var2.e0 = f3aVar;
            f3aVar.setCallback(ls5Var2);
            ls5Var2.q(0.0f, this.b.getTranslationX() - an.M(8.0f));
            ls5Var2.d = 5000L;
            this.c = ls5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TL_stories.MediaArea mediaArea4 = this.b.b;
            if (mediaArea4 instanceof TL_stories.TL_mediaAreaChannelPost) {
                spannableStringBuilder.append((CharSequence) oo6.M0(2131743897, null));
            } else if (mediaArea4 instanceof TL_stories.TL_mediaAreaStarGift) {
                spannableStringBuilder.append((CharSequence) oo6.M0(2131743899, null));
            } else {
                if (mediaArea4 instanceof TL_stories.TL_mediaAreaUrl) {
                    ls5Var2.r(true);
                    spannableStringBuilder.append((CharSequence) oo6.M0(2131744043, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = (TL_stories.TL_mediaAreaUrl) this.b.b;
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append(TextUtils.ellipsize(tL_mediaAreaUrl.url, this.c.getTextPaint(), an.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(fqd.q1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ks8((byte) 1), length, spannableStringBuilder.length(), 33);
                    ls5Var2.o(11.0f, 7.0f, 11.0f, 7.0f);
                    z = true;
                    SpannableString spannableString = new SpannableString(">");
                    gr2 gr2Var = new gr2(R.drawable.photos_arrow, 0);
                    float M = an.M(!z ? 1.0f : 2.0f);
                    float M2 = an.M(!z ? 0.0f : 1.0f);
                    gr2Var.r = M;
                    gr2Var.s = M2;
                    spannableString.setSpan(gr2Var, 0, spannableString.length(), 33);
                    SpannableString spannableString2 = new SpannableString("<");
                    gr2 gr2Var2 = new gr2(R.drawable.attach_arrow_right, 0);
                    float M3 = an.M(!z ? -1.0f : -2.0f);
                    float M4 = an.M(z ? 0.0f : 1.0f);
                    gr2Var2.r = M3;
                    gr2Var2.s = M4;
                    gr2Var2.L = -1.0f;
                    gr2Var2.M = 1.0f;
                    spannableString2.setSpan(gr2Var2, 0, spannableString2.length(), 33);
                    if (an.N1(spannableStringBuilder)) {
                        spannableString = spannableString2;
                    }
                    an.L2(spannableStringBuilder, spannableString, ">");
                    ls5Var2.v(spannableStringBuilder);
                    ls5Var2.u0 = new yob(this, ls5Var2, (byte) 13);
                    float f11 = !z ? 100 : 50;
                    r7 = this.b.getTranslationY() - ((float) an.M(f11)) < ((float) an.M(100.0f)) ? (byte) 1 : (byte) 0;
                    ls5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
                    mrbVar = this.b;
                    if ((mrbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) || (r7 == 0 ? (mrbVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - an.M(f11) >= an.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + mrbVar.getTranslationY() <= getMeasuredHeight() - an.M(120.0f))) {
                        mrb mrbVar3 = this.b;
                        if (r7 == 0) {
                            ls5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + mrbVar3.getTranslationY());
                        } else {
                            ls5Var2.setTranslationY((mrbVar3.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - an.M(f11));
                        }
                    } else {
                        ls5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    ls5Var2.setOnClickListener(new nsa(this, (byte) 21));
                    ls5Var2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
                    this.d.addView(ls5Var2, hyg.c(f11, -1));
                    ls5Var2.y();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) oo6.M0(2131743898, null));
            }
            z = false;
            SpannableString spannableString3 = new SpannableString(">");
            gr2 gr2Var3 = new gr2(R.drawable.photos_arrow, 0);
            float M5 = an.M(!z ? 1.0f : 2.0f);
            float M22 = an.M(!z ? 0.0f : 1.0f);
            gr2Var3.r = M5;
            gr2Var3.s = M22;
            spannableString3.setSpan(gr2Var3, 0, spannableString3.length(), 33);
            SpannableString spannableString22 = new SpannableString("<");
            gr2 gr2Var22 = new gr2(R.drawable.attach_arrow_right, 0);
            float M32 = an.M(!z ? -1.0f : -2.0f);
            float M42 = an.M(z ? 0.0f : 1.0f);
            gr2Var22.r = M32;
            gr2Var22.s = M42;
            gr2Var22.L = -1.0f;
            gr2Var22.M = 1.0f;
            spannableString22.setSpan(gr2Var22, 0, spannableString22.length(), 33);
            if (an.N1(spannableStringBuilder)) {
            }
            an.L2(spannableStringBuilder, spannableString3, ">");
            ls5Var2.v(spannableStringBuilder);
            ls5Var2.u0 = new yob(this, ls5Var2, (byte) 13);
            float f112 = !z ? 100 : 50;
            if (this.b.getTranslationY() - ((float) an.M(f112)) < ((float) an.M(100.0f))) {
            }
            ls5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
            mrbVar = this.b;
            if (mrbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
            }
            mrb mrbVar32 = this.b;
            if (r7 == 0) {
            }
            ls5Var2.setOnClickListener(new nsa(this, (byte) 21));
            ls5Var2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
            this.d.addView(ls5Var2, hyg.c(f112, -1));
            ls5Var2.y();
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
            } else if (childAt instanceof mrb) {
                mrb mrbVar = (mrb) childAt;
                TL_stories.MediaArea mediaArea = mrbVar.b;
                int measuredWidth = mrbVar.getMeasuredWidth();
                int measuredHeight = mrbVar.getMeasuredHeight();
                mrbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                mrbVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                mrbVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                mrbVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof nrb) {
                nrb nrbVar = (nrb) childAt;
                TL_stories.MediaArea mediaArea2 = nrbVar.a;
                int measuredWidth2 = nrbVar.getMeasuredWidth();
                int measuredHeight2 = nrbVar.getMeasuredHeight();
                nrbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                nrbVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                nrbVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                nrbVar.setRotation((float) mediaArea2.coordinates.rotation);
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
            } else if (childAt instanceof mrb) {
                mrb mrbVar = (mrb) getChildAt(i3);
                mrbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((mrbVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((mrbVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof nrb) {
                nrb nrbVar = (nrb) getChildAt(i3);
                nrbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((nrbVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((nrbVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ls5 ls5Var;
        if (getChildCount() == 0 || (ls5Var = this.c) == null || !ls5Var.c0) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            ls5 ls5Var2 = this.c;
            if (ls5Var2 != null) {
                ls5Var2.f(true);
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
