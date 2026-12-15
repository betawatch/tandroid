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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class ajb extends FrameLayout implements View.OnClickListener {
    public final gn E;
    private final Path F;
    public Bitmap G;
    public boolean H;
    public yib a;
    public yib b;
    public xm5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final ne8 h;
    public final s83 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final gn y;

    public ajb(Context context, ne8 ne8Var, s83 s83Var) {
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
        this.h = ne8Var;
        this.n = s83Var;
        this.y = new gn(ne8Var, 0L, 120L, new LinearInterpolator());
        this.E = new gn(ne8Var, 0L, 360L, f73.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(iib iibVar) {
        if (iibVar == null || iibVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iibVar.T0.size(); i++) {
            if (((zoc) iibVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                arrayList.add(((zoc) iibVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, vy3 vy3Var) {
        d(storyItem, storyItem != null ? storyItem.media_areas : null, vy3Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, vy3 vy3Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        xm5 xm5Var = this.c;
        if (xm5Var != null) {
            xm5Var.f(true);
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
                    hkb hkbVar = new hkb(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, vy3Var);
                    if (storyItem != null) {
                        hkbVar.c(storyItem.views, false);
                    }
                    v9f.a(hkbVar);
                    view = hkbVar;
                } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                    TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                    y7d y7dVar = new y7d();
                    y7dVar.c = tL_mediaAreaWeather.emoji;
                    y7dVar.d = (float) tL_mediaAreaWeather.temperature_c;
                    hk6 hk6Var = new hk6(getContext(), bm.p);
                    hk6Var.setMaxWidth(bm.q.x);
                    hk6Var.setIsVideo(true);
                    hk6Var.d(ilc.t0, y7dVar.c);
                    hk6Var.setText(y7dVar.a());
                    hk6Var.e(3, tL_mediaAreaWeather.color);
                    view = new zib(getContext(), hk6Var, mediaArea);
                } else {
                    view = new yib(getContext(), this.h, mediaArea);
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
            yib yibVar = this.b;
            float d = this.y.d((yibVar == null || !yibVar.s || yibVar.x) ? false : true);
            yib yibVar2 = this.b;
            boolean z = yibVar2 != null && yibVar2.x;
            float d2 = this.E.d(z);
            RectF rectF2 = this.w;
            if (d > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), uv7.d4, 31);
                canvas2.drawColor(gyb.p1(d, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof yib) {
                        gn gnVar = ((yib) childAt).a;
                        yib yibVar3 = this.b;
                        float d3 = gnVar.d(childAt == yibVar3 && yibVar3.s);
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
                    bitmap = ((le8) this).J.getPlayingBitmap();
                    this.G = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(gyb.p1(d2, 805306368));
                    canvas2.save();
                    this.F.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    yib yibVar4 = this.a;
                    float U1 = bm.U1(1.0f, (yibVar4.y ? yibVar4.r.a(0.05f) : 1.0f) * 1.05f, d2);
                    canvas2.scale(U1, U1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    float measuredWidth = (mediaAreaCoordinates.flags & 1) != 0 ? (float) ((mediaAreaCoordinates.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
                    this.F.addRoundRect(rectF, measuredWidth, measuredWidth, Path.Direction.CW);
                    canvas2.clipPath(this.F);
                    RectF rectF3 = bm.P;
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
        } else if (view instanceof yib) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((yib) view).a(canvas);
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
            if (childAt instanceof yib) {
                yib yibVar = (yib) childAt;
                g8b g8bVar = yibVar.I;
                if (yibVar.w) {
                    bm.r(g8bVar);
                    bm.g3(g8bVar, 400L);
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
    /* JADX WARN: Removed duplicated region for block: B:117:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x040b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        yib yibVar;
        float f;
        float f2;
        int i;
        ArrayList arrayList;
        float f3;
        float f4;
        boolean z2;
        if (view instanceof yib) {
            int i2 = 3;
            float f5 = 2.0f;
            int i3 = 0;
            if (view instanceof hkb) {
                hkb hkbVar = (hkb) view;
                TL_stories.MediaArea mediaArea = hkbVar.b;
                hf8 hf8Var = ((le8) this).J;
                boolean z3 = hf8Var.d1;
                gf8 gf8Var = hf8Var.p1;
                if (!z3 && gf8Var.a != null) {
                    ae9 d = ae9.d(mediaArea.reaction);
                    if (!d.equals(ae9.d(gf8Var.a.sent_reaction))) {
                        hf8Var.y0(d);
                    }
                }
                hkbVar.performHapticFeedback(3);
                hkbVar.L.a.w0(false);
                vy3 vy3Var = hf8Var.L0;
                Random random = vy3Var.h;
                FrameLayout frameLayout = vy3Var.H;
                ArrayList arrayList2 = vy3Var.G;
                if (arrayList2.size() <= 12) {
                    ae9 d2 = ae9.d(mediaArea.reaction);
                    String str = d2.f;
                    if (str == null) {
                        str = db7.U(qm.e(vy3Var.b, d2.g));
                    }
                    float measuredHeight = hkbVar.getMeasuredHeight();
                    float measuredWidth = hkbVar.getMeasuredWidth();
                    View view2 = (View) hkbVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f2 = view2.getWidth() * 0.4f;
                        f = f2;
                    } else {
                        f = measuredHeight;
                        f2 = measuredWidth;
                    }
                    String p = vy3.p(str);
                    int hashCode = hkbVar.hashCode();
                    boolean z4 = hkbVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (d2.f != null) {
                        boolean d3 = vy3Var.d(p, hashCode, null, null, -1, false, false, f2, f, z4);
                        i = hashCode;
                        f3 = f2;
                        f4 = f;
                        z2 = z4;
                        if (d3) {
                            if (arrayList2.isEmpty()) {
                                return;
                            }
                            uy3 uy3Var = (uy3) o40.h(1, arrayList2);
                            uy3Var.getClass();
                            uy3Var.e = f4;
                            uy3Var.d = f3;
                            uy3Var.a = hkbVar.getTranslationX() - (uy3Var.d / 2.0f);
                            float translationY = hkbVar.getTranslationY();
                            float f6 = uy3Var.d;
                            uy3Var.b = translationY - (1.5f * f6);
                            boolean z5 = uy3Var.m;
                            float f7 = uy3Var.a;
                            if (z5) {
                                uy3Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                uy3Var.a = ((-f6) * 0.2f) + f7;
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
                    if (d2.g == 0 || hkbVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i4 = 0;
                    while (i3 < arrayList.size()) {
                        vy3 vy3Var2 = vy3Var;
                        float f8 = f5;
                        if (((uy3) arrayList.get(i3)).k == d2.g) {
                            i4++;
                        }
                        i3++;
                        vy3Var = vy3Var2;
                        f5 = f8;
                    }
                    float f9 = f5;
                    vy3 vy3Var3 = vy3Var;
                    if (i4 < 4) {
                        uy3 uy3Var2 = new uy3();
                        uy3Var2.j = sm.a(hkbVar.getAnimatedEmojiDrawable(), true, true);
                        if (!uy3Var2.i) {
                            uy3Var2.f = ((random.nextInt() % 101) / 100.0f) * (f3 / 4.0f);
                            uy3Var2.g = ((random.nextInt() % 101) / 100.0f) * (f4 / 4.0f);
                        }
                        uy3Var2.p = i;
                        uy3Var2.q = null;
                        uy3Var2.k = d2.g;
                        uy3Var2.m = z2;
                        uy3Var2.e = f4;
                        uy3Var2.d = f3;
                        uy3Var2.a = hkbVar.getTranslationX() - (uy3Var2.d / f9);
                        float translationY2 = hkbVar.getTranslationY();
                        float f10 = uy3Var2.d;
                        uy3Var2.b = translationY2 - (1.5f * f10);
                        uy3Var2.a = ((-f10) * 1.8f) + uy3Var2.a;
                        if (vy3Var3.n) {
                            uy3Var2.j.f(frameLayout);
                        }
                        arrayList.add(uy3Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            byte b = 17;
            if (this.b == view) {
                bm.g3(new g8b(this, b), 200L);
                TL_stories.MediaArea mediaArea2 = this.b.b;
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaChannelPost) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).channel_id);
                    bundle.putInt("message_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).msg_id);
                    ((le8) this).I.L(new gw1(bundle));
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
                    v11.u(getContext(), "https://" + oj7.s1(ilc.t0).P2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                e09 e09Var = new e09(i2, (byte) 1);
                e09Var.w = true;
                e09Var.T0 = this.b.b;
                e09Var.setResourceProvider(this.n);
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
                    e09Var.U0 = true;
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = ((TL_stories.TL_mediaAreaGeoPoint) mediaArea3).geo;
                    tL_message.media = tL_messageMediaGeo;
                }
                e09Var.V0 = false;
                e09Var.H0(new db7(ilc.t0, tL_message, false, false));
                ((le8) this).I.L(e09Var);
                this.b = null;
                invalidate();
                return;
            }
            yib yibVar2 = (yib) view;
            this.a = yibVar2;
            this.b = yibVar2;
            invalidate();
            xm5 xm5Var = this.c;
            if (xm5Var != null) {
                xm5Var.f(true);
                this.c = null;
            }
            xm5 xm5Var2 = new xm5(getContext(), 0);
            Paint paint = new Paint(1);
            xm5Var2.c0 = paint;
            paint.setPathEffect(new CornerPathEffect(xm5Var2.w));
            zv9 zv9Var = new zv9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new wm5(xm5Var2, r7));
            xm5Var2.b0 = zv9Var;
            zv9Var.setCallback(xm5Var2);
            xm5Var2.p(0.0f, this.b.getTranslationX() - bm.M(8.0f));
            xm5Var2.d = 5000L;
            this.c = xm5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TL_stories.MediaArea mediaArea4 = this.b.b;
            if (mediaArea4 instanceof TL_stories.TL_mediaAreaChannelPost) {
                spannableStringBuilder.append((CharSequence) ki6.M0(2131744004, null));
            } else if (mediaArea4 instanceof TL_stories.TL_mediaAreaStarGift) {
                spannableStringBuilder.append((CharSequence) ki6.M0(2131744006, null));
            } else {
                if (mediaArea4 instanceof TL_stories.TL_mediaAreaUrl) {
                    xm5Var2.q(true);
                    spannableStringBuilder.append((CharSequence) ki6.M0(2131744150, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = (TL_stories.TL_mediaAreaUrl) this.b.b;
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append(TextUtils.ellipsize(tL_mediaAreaUrl.url, this.c.getTextPaint(), bm.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(gyb.p1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ml8((byte) 1), length, spannableStringBuilder.length(), 33);
                    xm5Var2.n(11.0f, 7.0f, 11.0f, 7.0f);
                    z = true;
                    SpannableString spannableString = new SpannableString(">");
                    ip2 ip2Var = new ip2(R.drawable.photos_arrow, 0);
                    float M = bm.M(!z ? 1.0f : 2.0f);
                    float M2 = bm.M(!z ? 0.0f : 1.0f);
                    ip2Var.r = M;
                    ip2Var.s = M2;
                    spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
                    SpannableString spannableString2 = new SpannableString("<");
                    ip2 ip2Var2 = new ip2(R.drawable.attach_arrow_right, 0);
                    float M3 = bm.M(!z ? -1.0f : -2.0f);
                    float M4 = bm.M(!z ? 0.0f : 1.0f);
                    ip2Var2.r = M3;
                    ip2Var2.s = M4;
                    ip2Var2.I = -1.0f;
                    ip2Var2.J = 1.0f;
                    spannableString2.setSpan(ip2Var2, 0, spannableString2.length(), 33);
                    if (bm.M1(spannableStringBuilder)) {
                        spannableString = spannableString2;
                    }
                    bm.J2(spannableStringBuilder, spannableString, ">");
                    xm5Var2.u(spannableStringBuilder);
                    xm5Var2.r0 = new veb((Object) this, (Object) xm5Var2, (byte) 23);
                    float f11 = !z ? 100 : 50;
                    r7 = this.b.getTranslationY() - ((float) bm.M(f11)) < ((float) bm.M(100.0f)) ? (byte) 1 : (byte) 0;
                    xm5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
                    yibVar = this.b;
                    if ((yibVar.b instanceof TL_stories.TL_mediaAreaChannelPost) || (r7 == 0 ? (yibVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - bm.M(f11) >= bm.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + yibVar.getTranslationY() <= getMeasuredHeight() - bm.M(120.0f))) {
                        yib yibVar3 = this.b;
                        if (r7 == 0) {
                            xm5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + yibVar3.getTranslationY());
                        } else {
                            xm5Var2.setTranslationY((yibVar3.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - bm.M(f11));
                        }
                    } else {
                        xm5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    xm5Var2.setOnClickListener(new pra(this, b));
                    xm5Var2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                    this.d.addView(xm5Var2, l3f.c(f11, -1));
                    xm5Var2.w();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) ki6.M0(2131744005, null));
            }
            z = false;
            SpannableString spannableString3 = new SpannableString(">");
            ip2 ip2Var3 = new ip2(R.drawable.photos_arrow, 0);
            float M5 = bm.M(!z ? 1.0f : 2.0f);
            float M22 = bm.M(!z ? 0.0f : 1.0f);
            ip2Var3.r = M5;
            ip2Var3.s = M22;
            spannableString3.setSpan(ip2Var3, 0, spannableString3.length(), 33);
            SpannableString spannableString22 = new SpannableString("<");
            ip2 ip2Var22 = new ip2(R.drawable.attach_arrow_right, 0);
            float M32 = bm.M(!z ? -1.0f : -2.0f);
            float M42 = bm.M(!z ? 0.0f : 1.0f);
            ip2Var22.r = M32;
            ip2Var22.s = M42;
            ip2Var22.I = -1.0f;
            ip2Var22.J = 1.0f;
            spannableString22.setSpan(ip2Var22, 0, spannableString22.length(), 33);
            if (bm.M1(spannableStringBuilder)) {
            }
            bm.J2(spannableStringBuilder, spannableString3, ">");
            xm5Var2.u(spannableStringBuilder);
            xm5Var2.r0 = new veb((Object) this, (Object) xm5Var2, (byte) 23);
            float f112 = !z ? 100 : 50;
            if (this.b.getTranslationY() - ((float) bm.M(f112)) < ((float) bm.M(100.0f))) {
            }
            xm5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
            yibVar = this.b;
            if (yibVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
            }
            yib yibVar32 = this.b;
            if (r7 == 0) {
            }
            xm5Var2.setOnClickListener(new pra(this, b));
            xm5Var2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            this.d.addView(xm5Var2, l3f.c(f112, -1));
            xm5Var2.w();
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
            } else if (childAt instanceof yib) {
                yib yibVar = (yib) childAt;
                TL_stories.MediaArea mediaArea = yibVar.b;
                int measuredWidth = yibVar.getMeasuredWidth();
                int measuredHeight = yibVar.getMeasuredHeight();
                yibVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                yibVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                yibVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                yibVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof zib) {
                zib zibVar = (zib) childAt;
                TL_stories.MediaArea mediaArea2 = zibVar.a;
                int measuredWidth2 = zibVar.getMeasuredWidth();
                int measuredHeight2 = zibVar.getMeasuredHeight();
                zibVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                zibVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                zibVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                zibVar.setRotation((float) mediaArea2.coordinates.rotation);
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
            } else if (childAt instanceof yib) {
                yib yibVar = (yib) getChildAt(i3);
                yibVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((yibVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((yibVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof zib) {
                zib zibVar = (zib) getChildAt(i3);
                zibVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((zibVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((zibVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xm5 xm5Var;
        if (getChildCount() == 0 || (xm5Var = this.c) == null || !xm5Var.W) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            xm5 xm5Var2 = this.c;
            if (xm5Var2 != null) {
                xm5Var2.f(true);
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
