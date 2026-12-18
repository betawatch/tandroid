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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class rqb extends FrameLayout implements View.OnClickListener {
    public final hn H;
    private final Path I;
    public Bitmap J;
    public boolean K;
    public pqb a;
    public pqb b;
    public pr5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final el8 h;
    public final y93 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final hn y;

    public rqb(Context context, el8 el8Var, y93 y93Var) {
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
        this.h = el8Var;
        this.n = y93Var;
        this.y = new hn(el8Var, 0L, 120L, new LinearInterpolator());
        this.H = new hn(el8Var, 0L, 360L, i83.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(aqb aqbVar) {
        if (aqbVar == null || aqbVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < aqbVar.T0.size(); i++) {
            if (((zxc) aqbVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                arrayList.add(((zxc) aqbVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, q14 q14Var) {
        d(storyItem, storyItem != null ? storyItem.media_areas : null, q14Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, q14 q14Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        pr5 pr5Var = this.c;
        if (pr5Var != null) {
            pr5Var.f(true);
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
        this.H.e(true, 0.0f);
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
                    yrb yrbVar = new yrb(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, q14Var);
                    if (storyItem != null) {
                        yrbVar.c(storyItem.views, false);
                    }
                    nkf.a(yrbVar);
                    view = yrbVar;
                } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                    TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                    fid fidVar = new fid();
                    fidVar.c = tL_mediaAreaWeather.emoji;
                    fidVar.d = (float) tL_mediaAreaWeather.temperature_c;
                    mp6 mp6Var = new mp6(getContext(), cm.p);
                    mp6Var.setMaxWidth(cm.q.x);
                    mp6Var.setIsVideo(true);
                    mp6Var.d(ztc.w0, fidVar.c);
                    mp6Var.setText(fidVar.a());
                    mp6Var.e(3, tL_mediaAreaWeather.color);
                    view = new qqb(getContext(), mp6Var, mediaArea);
                } else {
                    view = new pqb(getContext(), this.h, mediaArea);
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
            pqb pqbVar = this.b;
            float d = this.y.d((pqbVar == null || !pqbVar.s || pqbVar.x) ? false : true);
            pqb pqbVar2 = this.b;
            boolean z = pqbVar2 != null && pqbVar2.x;
            float d2 = this.H.d(z);
            RectF rectF2 = this.w;
            if (d > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), v18.d4, 31);
                canvas2.drawColor(j6c.p1(d, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof pqb) {
                        hn hnVar = ((pqb) childAt).a;
                        pqb pqbVar3 = this.b;
                        float d3 = hnVar.d(childAt == pqbVar3 && pqbVar3.s);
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
                Bitmap bitmap = this.J;
                if (bitmap == null) {
                    bitmap = ((cl8) this).M.getPlayingBitmap();
                    this.J = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(j6c.p1(d2, 805306368));
                    canvas2.save();
                    this.I.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    pqb pqbVar4 = this.a;
                    float U1 = cm.U1(1.0f, (pqbVar4.y ? pqbVar4.r.a(0.05f) : 1.0f) * 1.05f, d2);
                    canvas2.scale(U1, U1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    float measuredWidth = (mediaAreaCoordinates.flags & 1) != 0 ? (float) ((mediaAreaCoordinates.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
                    this.I.addRoundRect(rectF, measuredWidth, measuredWidth, Path.Direction.CW);
                    canvas2.clipPath(this.I);
                    RectF rectF3 = cm.P;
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
                    canvas2.scale(this.a.getScaleX() * U1, this.a.getScaleY() * U1, this.a.getPivotX(), this.a.getPivotY());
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
        } else if (view instanceof pqb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((pqb) view).a(canvas);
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
            if (childAt instanceof pqb) {
                pqb pqbVar = (pqb) childAt;
                ibb ibbVar = pqbVar.L;
                if (pqbVar.w) {
                    cm.r(ibbVar);
                    cm.g3(ibbVar, 400L);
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
        pqb pqbVar;
        float f;
        float f2;
        int i;
        ArrayList arrayList;
        float f3;
        float f4;
        boolean z2;
        if (view instanceof pqb) {
            int i2 = 3;
            float f5 = 2.0f;
            int i3 = 0;
            if (view instanceof yrb) {
                yrb yrbVar = (yrb) view;
                TL_stories.MediaArea mediaArea = yrbVar.b;
                xl8 xl8Var = ((cl8) this).M;
                boolean z3 = xl8Var.g1;
                wl8 wl8Var = xl8Var.s1;
                if (!z3 && wl8Var.a != null) {
                    vk9 d = vk9.d(mediaArea.reaction);
                    if (!d.equals(vk9.d(wl8Var.a.sent_reaction))) {
                        xl8Var.y0(d);
                    }
                }
                yrbVar.performHapticFeedback(3);
                yrbVar.O.a.v0(false);
                q14 q14Var = xl8Var.O0;
                Random random = q14Var.h;
                FrameLayout frameLayout = q14Var.K;
                ArrayList arrayList2 = q14Var.J;
                if (arrayList2.size() <= 12) {
                    vk9 d2 = vk9.d(mediaArea.reaction);
                    String str = d2.f;
                    if (str == null) {
                        str = ug7.U(rm.e(q14Var.b, d2.g));
                    }
                    float measuredHeight = yrbVar.getMeasuredHeight();
                    float measuredWidth = yrbVar.getMeasuredWidth();
                    View view2 = (View) yrbVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f2 = view2.getWidth() * 0.4f;
                        f = f2;
                    } else {
                        f = measuredHeight;
                        f2 = measuredWidth;
                    }
                    String p = q14.p(str);
                    int hashCode = yrbVar.hashCode();
                    boolean z4 = yrbVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (d2.f != null) {
                        boolean d3 = q14Var.d(p, hashCode, null, null, -1, false, false, f2, f, z4);
                        i = hashCode;
                        f3 = f2;
                        f4 = f;
                        z2 = z4;
                        if (d3) {
                            if (arrayList2.isEmpty()) {
                                return;
                            }
                            p14 p14Var = (p14) y40.g(1, arrayList2);
                            p14Var.getClass();
                            p14Var.e = f4;
                            p14Var.d = f3;
                            p14Var.a = yrbVar.getTranslationX() - (p14Var.d / 2.0f);
                            float translationY = yrbVar.getTranslationY();
                            float f6 = p14Var.d;
                            p14Var.b = translationY - (1.5f * f6);
                            boolean z5 = p14Var.m;
                            float f7 = p14Var.a;
                            if (z5) {
                                p14Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                p14Var.a = ((-f6) * 0.2f) + f7;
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
                    if (d2.g == 0 || yrbVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i4 = 0;
                    while (i3 < arrayList.size()) {
                        q14 q14Var2 = q14Var;
                        float f8 = f5;
                        if (((p14) arrayList.get(i3)).k == d2.g) {
                            i4++;
                        }
                        i3++;
                        q14Var = q14Var2;
                        f5 = f8;
                    }
                    float f9 = f5;
                    q14 q14Var3 = q14Var;
                    if (i4 < 4) {
                        p14 p14Var2 = new p14();
                        p14Var2.j = tm.a(yrbVar.getAnimatedEmojiDrawable(), true, true);
                        if (!p14Var2.i) {
                            p14Var2.f = ((random.nextInt() % 101) / 100.0f) * (f3 / 4.0f);
                            p14Var2.g = ((random.nextInt() % 101) / 100.0f) * (f4 / 4.0f);
                        }
                        p14Var2.p = i;
                        p14Var2.q = null;
                        p14Var2.k = d2.g;
                        p14Var2.m = z2;
                        p14Var2.e = f4;
                        p14Var2.d = f3;
                        p14Var2.a = yrbVar.getTranslationX() - (p14Var2.d / f9);
                        float translationY2 = yrbVar.getTranslationY();
                        float f10 = p14Var2.d;
                        p14Var2.b = translationY2 - (1.5f * f10);
                        p14Var2.a = ((-f10) * 1.8f) + p14Var2.a;
                        if (q14Var3.n) {
                            p14Var2.j.f(frameLayout);
                        }
                        arrayList.add(p14Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                cm.g3(new ibb((Object) this, (byte) 22), 200L);
                TL_stories.MediaArea mediaArea2 = this.b.b;
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaChannelPost) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).channel_id);
                    bundle.putInt("message_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).msg_id);
                    ((cl8) this).L.L(new zw1(bundle));
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaUrl) {
                    l21.u(getContext(), ((TL_stories.TL_mediaAreaUrl) this.b.b).url);
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaStarGift) {
                    String str2 = ((TL_stories.TL_mediaAreaStarGift) mediaArea2).slug;
                    l21.u(getContext(), "https://" + ep7.s1(ztc.w0).S2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                v69 v69Var = new v69(i2, (byte) 1);
                v69Var.w = true;
                v69Var.W0 = this.b.b;
                v69Var.setResourceProvider(this.n);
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
                    v69Var.X0 = true;
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = ((TL_stories.TL_mediaAreaGeoPoint) mediaArea3).geo;
                    tL_message.media = tL_messageMediaGeo;
                }
                v69Var.Y0 = false;
                v69Var.O0(new ug7(ztc.w0, tL_message, false, false));
                ((cl8) this).L.L(v69Var);
                this.b = null;
                invalidate();
                return;
            }
            pqb pqbVar2 = (pqb) view;
            this.a = pqbVar2;
            this.b = pqbVar2;
            invalidate();
            pr5 pr5Var = this.c;
            if (pr5Var != null) {
                pr5Var.f(true);
                this.c = null;
            }
            pr5 pr5Var2 = new pr5(getContext(), 0);
            Paint paint = new Paint(1);
            pr5Var2.f0 = paint;
            paint.setPathEffect(new CornerPathEffect(pr5Var2.w));
            w2a w2aVar = new w2a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new or5(pr5Var2, r7));
            pr5Var2.e0 = w2aVar;
            w2aVar.setCallback(pr5Var2);
            pr5Var2.q(0.0f, this.b.getTranslationX() - cm.M(8.0f));
            pr5Var2.d = 5000L;
            this.c = pr5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TL_stories.MediaArea mediaArea4 = this.b.b;
            if (mediaArea4 instanceof TL_stories.TL_mediaAreaChannelPost) {
                spannableStringBuilder.append((CharSequence) on6.M0(2131743968, null));
            } else if (mediaArea4 instanceof TL_stories.TL_mediaAreaStarGift) {
                spannableStringBuilder.append((CharSequence) on6.M0(2131743970, null));
            } else {
                if (mediaArea4 instanceof TL_stories.TL_mediaAreaUrl) {
                    pr5Var2.r(true);
                    spannableStringBuilder.append((CharSequence) on6.M0(2131744114, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = (TL_stories.TL_mediaAreaUrl) this.b.b;
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append(TextUtils.ellipsize(tL_mediaAreaUrl.url, this.c.getTextPaint(), cm.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(j6c.p1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new bs8((byte) 1), length, spannableStringBuilder.length(), 33);
                    pr5Var2.o(11.0f, 7.0f, 11.0f, 7.0f);
                    z = true;
                    SpannableString spannableString = new SpannableString(">");
                    mq2 mq2Var = new mq2(R.drawable.photos_arrow, 0);
                    float M = cm.M(!z ? 1.0f : 2.0f);
                    float M2 = cm.M(!z ? 0.0f : 1.0f);
                    mq2Var.r = M;
                    mq2Var.s = M2;
                    spannableString.setSpan(mq2Var, 0, spannableString.length(), 33);
                    SpannableString spannableString2 = new SpannableString("<");
                    mq2 mq2Var2 = new mq2(R.drawable.attach_arrow_right, 0);
                    float M3 = cm.M(!z ? -1.0f : -2.0f);
                    float M4 = cm.M(z ? 0.0f : 1.0f);
                    mq2Var2.r = M3;
                    mq2Var2.s = M4;
                    mq2Var2.L = -1.0f;
                    mq2Var2.M = 1.0f;
                    spannableString2.setSpan(mq2Var2, 0, spannableString2.length(), 33);
                    if (cm.M1(spannableStringBuilder)) {
                        spannableString = spannableString2;
                    }
                    cm.J2(spannableStringBuilder, spannableString, ">");
                    pr5Var2.v(spannableStringBuilder);
                    pr5Var2.u0 = new hob(this, pr5Var2, (byte) 8);
                    float f11 = !z ? 100 : 50;
                    r7 = this.b.getTranslationY() - ((float) cm.M(f11)) < ((float) cm.M(100.0f)) ? (byte) 1 : (byte) 0;
                    pr5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
                    pqbVar = this.b;
                    if ((pqbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) || (r7 == 0 ? (pqbVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - cm.M(f11) >= cm.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + pqbVar.getTranslationY() <= getMeasuredHeight() - cm.M(120.0f))) {
                        pqb pqbVar3 = this.b;
                        if (r7 == 0) {
                            pr5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + pqbVar3.getTranslationY());
                        } else {
                            pr5Var2.setTranslationY((pqbVar3.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - cm.M(f11));
                        }
                    } else {
                        pr5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    pr5Var2.setOnClickListener(new wya(this, (byte) 18));
                    pr5Var2.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
                    this.d.addView(pr5Var2, zdf.c(f11, -1));
                    pr5Var2.x();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) on6.M0(2131743969, null));
            }
            z = false;
            SpannableString spannableString3 = new SpannableString(">");
            mq2 mq2Var3 = new mq2(R.drawable.photos_arrow, 0);
            float M5 = cm.M(!z ? 1.0f : 2.0f);
            float M22 = cm.M(!z ? 0.0f : 1.0f);
            mq2Var3.r = M5;
            mq2Var3.s = M22;
            spannableString3.setSpan(mq2Var3, 0, spannableString3.length(), 33);
            SpannableString spannableString22 = new SpannableString("<");
            mq2 mq2Var22 = new mq2(R.drawable.attach_arrow_right, 0);
            float M32 = cm.M(!z ? -1.0f : -2.0f);
            float M42 = cm.M(z ? 0.0f : 1.0f);
            mq2Var22.r = M32;
            mq2Var22.s = M42;
            mq2Var22.L = -1.0f;
            mq2Var22.M = 1.0f;
            spannableString22.setSpan(mq2Var22, 0, spannableString22.length(), 33);
            if (cm.M1(spannableStringBuilder)) {
            }
            cm.J2(spannableStringBuilder, spannableString3, ">");
            pr5Var2.v(spannableStringBuilder);
            pr5Var2.u0 = new hob(this, pr5Var2, (byte) 8);
            float f112 = !z ? 100 : 50;
            if (this.b.getTranslationY() - ((float) cm.M(f112)) < ((float) cm.M(100.0f))) {
            }
            pr5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
            pqbVar = this.b;
            if (pqbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
            }
            pqb pqbVar32 = this.b;
            if (r7 == 0) {
            }
            pr5Var2.setOnClickListener(new wya(this, (byte) 18));
            pr5Var2.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
            this.d.addView(pr5Var2, zdf.c(f112, -1));
            pr5Var2.x();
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
            } else if (childAt instanceof pqb) {
                pqb pqbVar = (pqb) childAt;
                TL_stories.MediaArea mediaArea = pqbVar.b;
                int measuredWidth = pqbVar.getMeasuredWidth();
                int measuredHeight = pqbVar.getMeasuredHeight();
                pqbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                pqbVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                pqbVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                pqbVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof qqb) {
                qqb qqbVar = (qqb) childAt;
                TL_stories.MediaArea mediaArea2 = qqbVar.a;
                int measuredWidth2 = qqbVar.getMeasuredWidth();
                int measuredHeight2 = qqbVar.getMeasuredHeight();
                qqbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                qqbVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                qqbVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                qqbVar.setRotation((float) mediaArea2.coordinates.rotation);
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
            } else if (childAt instanceof pqb) {
                pqb pqbVar = (pqb) getChildAt(i3);
                pqbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((pqbVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((pqbVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof qqb) {
                qqb qqbVar = (qqb) getChildAt(i3);
                qqbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((qqbVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((qqbVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pr5 pr5Var;
        if (getChildCount() == 0 || (pr5Var = this.c) == null || !pr5Var.c0) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            pr5 pr5Var2 = this.c;
            if (pr5Var2 != null) {
                pr5Var2.f(true);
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
