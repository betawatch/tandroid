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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public abstract class dgb extends FrameLayout implements View.OnClickListener {
    public final um E;
    private final Path F;
    public Bitmap G;
    public boolean H;
    public bgb a;
    public bgb b;
    public ok5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final dc8 h;
    public final w73 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final um y;

    public dgb(Context context, dc8 dc8Var, w73 w73Var) {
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
        this.h = dc8Var;
        this.n = w73Var;
        this.y = new um(dc8Var, 0L, 120L, new LinearInterpolator());
        this.E = new um(dc8Var, 0L, 360L, j63.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(lfb lfbVar) {
        if (lfbVar == null || lfbVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < lfbVar.T0.size(); i++) {
            if (((cmc) lfbVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                arrayList.add(((cmc) lfbVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, yx3 yx3Var) {
        d(storyItem, storyItem != null ? storyItem.media_areas : null, yx3Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, yx3 yx3Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        ok5 ok5Var = this.c;
        if (ok5Var != null) {
            ok5Var.f(true);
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
                    jhb jhbVar = new jhb(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, yx3Var);
                    if (storyItem != null) {
                        jhbVar.c(storyItem.views, false);
                    }
                    x6f.a(jhbVar);
                    view = jhbVar;
                } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                    TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                    y4d y4dVar = new y4d();
                    y4dVar.c = tL_mediaAreaWeather.emoji;
                    y4dVar.d = (float) tL_mediaAreaWeather.temperature_c;
                    xh6 xh6Var = new xh6(getContext(), pl.p);
                    xh6Var.setMaxWidth(pl.q.x);
                    xh6Var.setIsVideo(true);
                    xh6Var.d(nic.t0, y4dVar.c);
                    xh6Var.setText(y4dVar.a());
                    xh6Var.e(3, tL_mediaAreaWeather.color);
                    view = new cgb(getContext(), xh6Var, mediaArea);
                } else {
                    view = new bgb(getContext(), this.h, mediaArea);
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
            bgb bgbVar = this.b;
            float d = this.y.d((bgbVar == null || !bgbVar.s || bgbVar.x) ? false : true);
            bgb bgbVar2 = this.b;
            boolean z = bgbVar2 != null && bgbVar2.x;
            float d2 = this.E.d(z);
            RectF rectF2 = this.w;
            if (d > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), rt7.d4, 31);
                canvas2.drawColor(lvb.p1(d, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof bgb) {
                        um umVar = ((bgb) childAt).a;
                        bgb bgbVar3 = this.b;
                        float d3 = umVar.d(childAt == bgbVar3 && bgbVar3.s);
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
                    bitmap = ((ac8) this).J.getPlayingBitmap();
                    this.G = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(lvb.p1(d2, 805306368));
                    canvas2.save();
                    this.F.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    bgb bgbVar4 = this.a;
                    float T1 = pl.T1(1.0f, (bgbVar4.y ? bgbVar4.r.a(0.05f) : 1.0f) * 1.05f, d2);
                    canvas2.scale(T1, T1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    float measuredWidth = (mediaAreaCoordinates.flags & 1) != 0 ? (float) ((mediaAreaCoordinates.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
                    this.F.addRoundRect(rectF, measuredWidth, measuredWidth, Path.Direction.CW);
                    canvas2.clipPath(this.F);
                    RectF rectF3 = pl.P;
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
                    canvas2.scale(this.a.getScaleX() * T1, this.a.getScaleY() * T1, this.a.getPivotX(), this.a.getPivotY());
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
        } else if (view instanceof bgb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((bgb) view).a(canvas);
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
            if (childAt instanceof bgb) {
                bgb bgbVar = (bgb) childAt;
                icb icbVar = bgbVar.I;
                if (bgbVar.w) {
                    pl.r(icbVar);
                    pl.f3(icbVar, 400L);
                }
            }
        }
    }

    public Bitmap getPlayingBitmap() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0407  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        float f;
        Object[] objArr;
        bgb bgbVar;
        float f2;
        float f3;
        ArrayList arrayList;
        int i;
        float f4;
        float f5;
        boolean z;
        if (view instanceof bgb) {
            byte b = 12;
            int i2 = 3;
            byte b2 = 1;
            int i3 = 0;
            if (view instanceof jhb) {
                jhb jhbVar = (jhb) view;
                TL_stories.MediaArea mediaArea = jhbVar.b;
                wc8 wc8Var = ((ac8) this).J;
                boolean z2 = wc8Var.w1;
                vc8 vc8Var = wc8Var.I1;
                if (!z2 && vc8Var.a != null) {
                    nb9 d = nb9.d(mediaArea.reaction);
                    if (!d.equals(nb9.d(vc8Var.a.sent_reaction))) {
                        wc8Var.G0(d);
                    }
                }
                jhbVar.performHapticFeedback(3);
                jhbVar.L.a.w0(false);
                yx3 yx3Var = wc8Var.e1;
                Random random = yx3Var.h;
                FrameLayout frameLayout = yx3Var.H;
                ArrayList arrayList2 = yx3Var.G;
                if (arrayList2.size() <= 12) {
                    nb9 d2 = nb9.d(mediaArea.reaction);
                    String str = d2.f;
                    if (str == null) {
                        str = e97.U(em.e(yx3Var.b, d2.g));
                    }
                    float measuredHeight = jhbVar.getMeasuredHeight();
                    float measuredWidth = jhbVar.getMeasuredWidth();
                    View view2 = (View) jhbVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f3 = view2.getWidth() * 0.4f;
                        f2 = f3;
                    } else {
                        f2 = measuredHeight;
                        f3 = measuredWidth;
                    }
                    String p = yx3.p(str);
                    int hashCode = jhbVar.hashCode();
                    boolean z3 = jhbVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (d2.f != null) {
                        arrayList = arrayList2;
                        boolean d3 = yx3Var.d(p, hashCode, null, null, -1, false, false, f3, f2, z3);
                        i = hashCode;
                        f4 = f3;
                        f5 = f2;
                        z = z3;
                        if (d3) {
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            xx3 xx3Var = (xx3) a10.g(1, arrayList);
                            xx3Var.getClass();
                            xx3Var.e = f5;
                            xx3Var.d = f4;
                            xx3Var.a = jhbVar.getTranslationX() - (xx3Var.d / 2.0f);
                            float translationY = jhbVar.getTranslationY();
                            float f6 = xx3Var.d;
                            xx3Var.b = translationY - (1.5f * f6);
                            boolean z4 = xx3Var.m;
                            float f7 = xx3Var.a;
                            if (z4) {
                                xx3Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                xx3Var.a = ((-f6) * 0.2f) + f7;
                                return;
                            }
                        }
                    } else {
                        arrayList = arrayList2;
                        i = hashCode;
                        f4 = f3;
                        f5 = f2;
                        z = z3;
                    }
                    float f8 = 100.0f;
                    if (d2.g == 0 || jhbVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i4 = 0;
                    while (i3 < arrayList.size()) {
                        float f9 = f8;
                        float f10 = f4;
                        yx3 yx3Var2 = yx3Var;
                        if (((xx3) arrayList.get(i3)).k == d2.g) {
                            i4++;
                        }
                        i3++;
                        yx3Var = yx3Var2;
                        f8 = f9;
                        f4 = f10;
                    }
                    yx3 yx3Var3 = yx3Var;
                    float f11 = f8;
                    float f12 = f4;
                    if (i4 < 4) {
                        xx3 xx3Var2 = new xx3();
                        xx3Var2.j = gm.a(jhbVar.getAnimatedEmojiDrawable(), true, true);
                        if (!xx3Var2.i) {
                            xx3Var2.f = ((random.nextInt() % 101) / f11) * (f12 / 4.0f);
                            xx3Var2.g = ((random.nextInt() % 101) / f11) * (f5 / 4.0f);
                        }
                        xx3Var2.p = i;
                        xx3Var2.q = null;
                        xx3Var2.k = d2.g;
                        xx3Var2.m = z;
                        xx3Var2.e = f5;
                        xx3Var2.d = f12;
                        xx3Var2.a = jhbVar.getTranslationX() - (xx3Var2.d / 2.0f);
                        float translationY2 = jhbVar.getTranslationY();
                        float f13 = xx3Var2.d;
                        xx3Var2.b = translationY2 - (1.5f * f13);
                        xx3Var2.a = ((-f13) * 1.8f) + xx3Var2.a;
                        if (yx3Var3.n) {
                            xx3Var2.j.f(frameLayout);
                        }
                        arrayList.add(xx3Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                pl.f3(new icb(this, (byte) 9), 200L);
                TL_stories.MediaArea mediaArea2 = this.b.b;
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaChannelPost) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).channel_id);
                    bundle.putInt("message_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).msg_id);
                    ((ac8) this).I.L(new bw1(bundle));
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaUrl) {
                    l11.u(getContext(), ((TL_stories.TL_mediaAreaUrl) this.b.b).url);
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaStarGift) {
                    String str2 = ((TL_stories.TL_mediaAreaStarGift) mediaArea2).slug;
                    l11.u(getContext(), "https://" + kh7.s1(nic.t0).P2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                ox8 ox8Var = new ox8(i2, b2);
                ox8Var.w = true;
                ox8Var.T0 = this.b.b;
                ox8Var.setResourceProvider(this.n);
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
                    ox8Var.U0 = true;
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = ((TL_stories.TL_mediaAreaGeoPoint) mediaArea3).geo;
                    tL_message.media = tL_messageMediaGeo;
                }
                ox8Var.V0 = false;
                ox8Var.G0(new e97(nic.t0, tL_message, false, false));
                ((ac8) this).I.L(ox8Var);
                this.b = null;
                invalidate();
                return;
            }
            bgb bgbVar2 = (bgb) view;
            this.a = bgbVar2;
            this.b = bgbVar2;
            invalidate();
            ok5 ok5Var = this.c;
            if (ok5Var != null) {
                ok5Var.f(true);
                this.c = null;
            }
            ok5 ok5Var2 = new ok5(getContext(), 0);
            Paint paint = new Paint(1);
            ok5Var2.c0 = paint;
            paint.setPathEffect(new CornerPathEffect(ok5Var2.w));
            fg0 fg0Var = new fg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new nk5(ok5Var2, r8));
            ok5Var2.b0 = fg0Var;
            fg0Var.setCallback(ok5Var2);
            ok5Var2.p(0.0f, this.b.getTranslationX() - pl.M(8.0f));
            ok5Var2.d = 5000L;
            this.c = ok5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TL_stories.MediaArea mediaArea4 = this.b.b;
            if (mediaArea4 instanceof TL_stories.TL_mediaAreaChannelPost) {
                spannableStringBuilder.append((CharSequence) ag6.M0(2131744042, null));
            } else {
                if (!(mediaArea4 instanceof TL_stories.TL_mediaAreaStarGift)) {
                    if (!(mediaArea4 instanceof TL_stories.TL_mediaAreaUrl)) {
                        f = 8.0f;
                        spannableStringBuilder.append((CharSequence) ag6.M0(2131744043, null));
                        objArr = false;
                        SpannableString spannableString = new SpannableString(">");
                        no2 no2Var = new no2(R.drawable.photos_arrow, 0);
                        float M = pl.M(objArr != false ? 1.0f : 2.0f);
                        float M2 = pl.M(objArr != false ? 0.0f : 1.0f);
                        no2Var.r = M;
                        no2Var.s = M2;
                        spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
                        SpannableString spannableString2 = new SpannableString("<");
                        no2 no2Var2 = new no2(R.drawable.attach_arrow_right, 0);
                        float M3 = pl.M(objArr != false ? -1.0f : -2.0f);
                        float M4 = pl.M(objArr != false ? 0.0f : 1.0f);
                        no2Var2.r = M3;
                        no2Var2.s = M4;
                        no2Var2.I = -1.0f;
                        no2Var2.J = 1.0f;
                        spannableString2.setSpan(no2Var2, 0, spannableString2.length(), 33);
                        if (pl.L1(spannableStringBuilder)) {
                        }
                        pl.I2(spannableStringBuilder, spannableString, ">");
                        ok5Var2.u(spannableStringBuilder);
                        ok5Var2.r0 = new xdb(this, ok5Var2, b);
                        float f14 = objArr != false ? 100 : 50;
                        if (this.b.getTranslationY() - ((float) pl.M(f14)) < ((float) pl.M(100.0f))) {
                        }
                        ok5Var2.a = r8 != 0 ? (byte) 1 : (byte) 3;
                        bgbVar = this.b;
                        if (bgbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
                        }
                        bgb bgbVar3 = this.b;
                        if (r8 != 0) {
                        }
                        ok5Var2.setOnClickListener(new dya(this, (byte) 13));
                        ok5Var2.setPadding(pl.M(f), pl.M(f), pl.M(f), pl.M(f));
                        this.d.addView(ok5Var2, j0f.c(f14, -1));
                        ok5Var2.w();
                        b(true);
                    }
                    ok5Var2.q(true);
                    spannableStringBuilder.append((CharSequence) ag6.M0(2131744188, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = (TL_stories.TL_mediaAreaUrl) this.b.b;
                    int length = spannableStringBuilder.length();
                    f = 8.0f;
                    spannableStringBuilder.append(TextUtils.ellipsize(tL_mediaAreaUrl.url, this.c.getTextPaint(), pl.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(lvb.p1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new aj8(b2), length, spannableStringBuilder.length(), 33);
                    ok5Var2.n(11.0f, 7.0f, 11.0f, 7.0f);
                    objArr = true;
                    SpannableString spannableString3 = new SpannableString(">");
                    no2 no2Var3 = new no2(R.drawable.photos_arrow, 0);
                    float M5 = pl.M(objArr != false ? 1.0f : 2.0f);
                    float M22 = pl.M(objArr != false ? 0.0f : 1.0f);
                    no2Var3.r = M5;
                    no2Var3.s = M22;
                    spannableString3.setSpan(no2Var3, 0, spannableString3.length(), 33);
                    SpannableString spannableString22 = new SpannableString("<");
                    no2 no2Var22 = new no2(R.drawable.attach_arrow_right, 0);
                    float M32 = pl.M(objArr != false ? -1.0f : -2.0f);
                    float M42 = pl.M(objArr != false ? 0.0f : 1.0f);
                    no2Var22.r = M32;
                    no2Var22.s = M42;
                    no2Var22.I = -1.0f;
                    no2Var22.J = 1.0f;
                    spannableString22.setSpan(no2Var22, 0, spannableString22.length(), 33);
                    if (pl.L1(spannableStringBuilder)) {
                        spannableString3 = spannableString22;
                    }
                    pl.I2(spannableStringBuilder, spannableString3, ">");
                    ok5Var2.u(spannableStringBuilder);
                    ok5Var2.r0 = new xdb(this, ok5Var2, b);
                    float f142 = objArr != false ? 100 : 50;
                    r8 = this.b.getTranslationY() - ((float) pl.M(f142)) < ((float) pl.M(100.0f)) ? (byte) 1 : (byte) 0;
                    ok5Var2.a = r8 != 0 ? (byte) 1 : (byte) 3;
                    bgbVar = this.b;
                    if ((bgbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) || (r8 == 0 ? (bgbVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - pl.M(f142) >= pl.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + bgbVar.getTranslationY() <= getMeasuredHeight() - pl.M(120.0f))) {
                        bgb bgbVar32 = this.b;
                        if (r8 != 0) {
                            ok5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + bgbVar32.getTranslationY());
                        } else {
                            ok5Var2.setTranslationY((bgbVar32.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - pl.M(f142));
                        }
                    } else {
                        ok5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    ok5Var2.setOnClickListener(new dya(this, (byte) 13));
                    ok5Var2.setPadding(pl.M(f), pl.M(f), pl.M(f), pl.M(f));
                    this.d.addView(ok5Var2, j0f.c(f142, -1));
                    ok5Var2.w();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) ag6.M0(2131744044, null));
            }
            f = 8.0f;
            objArr = false;
            SpannableString spannableString32 = new SpannableString(">");
            no2 no2Var32 = new no2(R.drawable.photos_arrow, 0);
            float M52 = pl.M(objArr != false ? 1.0f : 2.0f);
            float M222 = pl.M(objArr != false ? 0.0f : 1.0f);
            no2Var32.r = M52;
            no2Var32.s = M222;
            spannableString32.setSpan(no2Var32, 0, spannableString32.length(), 33);
            SpannableString spannableString222 = new SpannableString("<");
            no2 no2Var222 = new no2(R.drawable.attach_arrow_right, 0);
            float M322 = pl.M(objArr != false ? -1.0f : -2.0f);
            float M422 = pl.M(objArr != false ? 0.0f : 1.0f);
            no2Var222.r = M322;
            no2Var222.s = M422;
            no2Var222.I = -1.0f;
            no2Var222.J = 1.0f;
            spannableString222.setSpan(no2Var222, 0, spannableString222.length(), 33);
            if (pl.L1(spannableStringBuilder)) {
            }
            pl.I2(spannableStringBuilder, spannableString32, ">");
            ok5Var2.u(spannableStringBuilder);
            ok5Var2.r0 = new xdb(this, ok5Var2, b);
            float f1422 = objArr != false ? 100 : 50;
            if (this.b.getTranslationY() - ((float) pl.M(f1422)) < ((float) pl.M(100.0f))) {
            }
            ok5Var2.a = r8 != 0 ? (byte) 1 : (byte) 3;
            bgbVar = this.b;
            if (bgbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
            }
            bgb bgbVar322 = this.b;
            if (r8 != 0) {
            }
            ok5Var2.setOnClickListener(new dya(this, (byte) 13));
            ok5Var2.setPadding(pl.M(f), pl.M(f), pl.M(f), pl.M(f));
            this.d.addView(ok5Var2, j0f.c(f1422, -1));
            ok5Var2.w();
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
            } else if (childAt instanceof bgb) {
                bgb bgbVar = (bgb) childAt;
                TL_stories.MediaArea mediaArea = bgbVar.b;
                int measuredWidth = bgbVar.getMeasuredWidth();
                int measuredHeight = bgbVar.getMeasuredHeight();
                bgbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                bgbVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                bgbVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                bgbVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof cgb) {
                cgb cgbVar = (cgb) childAt;
                TL_stories.MediaArea mediaArea2 = cgbVar.a;
                int measuredWidth2 = cgbVar.getMeasuredWidth();
                int measuredHeight2 = cgbVar.getMeasuredHeight();
                cgbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                cgbVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                cgbVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                cgbVar.setRotation((float) mediaArea2.coordinates.rotation);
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
            } else if (childAt instanceof bgb) {
                bgb bgbVar = (bgb) getChildAt(i3);
                bgbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((bgbVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((bgbVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof cgb) {
                cgb cgbVar = (cgb) getChildAt(i3);
                cgbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((cgbVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((cgbVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ok5 ok5Var;
        if (getChildCount() == 0 || (ok5Var = this.c) == null || !ok5Var.W) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            ok5 ok5Var2 = this.c;
            if (ok5Var2 != null) {
                ok5Var2.f(true);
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
