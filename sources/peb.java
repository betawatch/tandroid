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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public abstract class peb extends FrameLayout implements View.OnClickListener {
    public final tm E;
    private final Path F;
    public Bitmap G;
    public boolean H;
    public neb a;
    public neb b;
    public fk5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final ta8 h;
    public final w73 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final tm y;

    public peb(Context context, ta8 ta8Var, w73 w73Var) {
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
        this.h = ta8Var;
        this.n = w73Var;
        this.y = new tm(ta8Var, 0L, 120L, new LinearInterpolator());
        this.E = new tm(ta8Var, 0L, 360L, j63.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(wdb wdbVar) {
        if (wdbVar == null || wdbVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < wdbVar.T0.size(); i++) {
            if (((nkc) wdbVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                arrayList.add(((nkc) wdbVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, wx3 wx3Var) {
        d(storyItem, storyItem != null ? storyItem.media_areas : null, wx3Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, wx3 wx3Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        fk5 fk5Var = this.c;
        if (fk5Var != null) {
            fk5Var.f(true);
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
                    wfb wfbVar = new wfb(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, wx3Var);
                    if (storyItem != null) {
                        wfbVar.c(storyItem.views, false);
                    }
                    e5f.a(wfbVar);
                    view = wfbVar;
                } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                    TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                    j3d j3dVar = new j3d();
                    j3dVar.c = tL_mediaAreaWeather.emoji;
                    j3dVar.d = (float) tL_mediaAreaWeather.temperature_c;
                    mh6 mh6Var = new mh6(getContext(), ol.p);
                    mh6Var.setMaxWidth(ol.q.x);
                    mh6Var.setIsVideo(true);
                    mh6Var.d(ygc.t0, j3dVar.c);
                    mh6Var.setText(j3dVar.a());
                    mh6Var.e(3, tL_mediaAreaWeather.color);
                    view = new oeb(getContext(), mh6Var, mediaArea);
                } else {
                    view = new neb(getContext(), this.h, mediaArea);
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
            neb nebVar = this.b;
            float d = this.y.d((nebVar == null || !nebVar.s || nebVar.x) ? false : true);
            neb nebVar2 = this.b;
            boolean z = nebVar2 != null && nebVar2.x;
            float d2 = this.E.d(z);
            RectF rectF2 = this.w;
            if (d > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), es7.d4, 31);
                canvas2.drawColor(xtb.p1(d, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof neb) {
                        tm tmVar = ((neb) childAt).a;
                        neb nebVar3 = this.b;
                        float d3 = tmVar.d(childAt == nebVar3 && nebVar3.s);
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
                    bitmap = ((ra8) this).J.getPlayingBitmap();
                    this.G = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(xtb.p1(d2, 805306368));
                    canvas2.save();
                    this.F.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    neb nebVar4 = this.a;
                    float S1 = ol.S1(1.0f, (nebVar4.y ? nebVar4.r.a(0.05f) : 1.0f) * 1.05f, d2);
                    canvas2.scale(S1, S1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    float measuredWidth = (mediaAreaCoordinates.flags & 1) != 0 ? (float) ((mediaAreaCoordinates.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
                    this.F.addRoundRect(rectF, measuredWidth, measuredWidth, Path.Direction.CW);
                    canvas2.clipPath(this.F);
                    RectF rectF3 = ol.P;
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
                    canvas2.scale(this.a.getScaleX() * S1, this.a.getScaleY() * S1, this.a.getPivotX(), this.a.getPivotY());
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
        } else if (view instanceof neb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((neb) view).a(canvas);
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
            if (childAt instanceof neb) {
                neb nebVar = (neb) childAt;
                ocb ocbVar = nebVar.I;
                if (nebVar.w) {
                    ol.r(ocbVar);
                    ol.e3(ocbVar, 400L);
                }
            }
        }
    }

    public Bitmap getPlayingBitmap() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0405  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        float f;
        Object[] objArr;
        neb nebVar;
        float f2;
        float f3;
        ArrayList arrayList;
        int i;
        float f4;
        float f5;
        boolean z;
        if (view instanceof neb) {
            byte b = 12;
            byte b2 = 3;
            byte b3 = 1;
            int i2 = 0;
            if (view instanceof wfb) {
                wfb wfbVar = (wfb) view;
                TL_stories.MediaArea mediaArea = wfbVar.b;
                ob8 ob8Var = ((ra8) this).J;
                boolean z2 = ob8Var.w1;
                nb8 nb8Var = ob8Var.I1;
                if (!z2 && nb8Var.a != null) {
                    fa9 d = fa9.d(mediaArea.reaction);
                    if (!d.equals(fa9.d(nb8Var.a.sent_reaction))) {
                        ob8Var.G0(d);
                    }
                }
                wfbVar.performHapticFeedback(3);
                wfbVar.L.a.w0(false);
                wx3 wx3Var = ob8Var.e1;
                Random random = wx3Var.h;
                FrameLayout frameLayout = wx3Var.H;
                ArrayList arrayList2 = wx3Var.G;
                if (arrayList2.size() <= 12) {
                    fa9 d2 = fa9.d(mediaArea.reaction);
                    String str = d2.f;
                    if (str == null) {
                        str = t87.U(dm.e(wx3Var.b, d2.g));
                    }
                    float measuredHeight = wfbVar.getMeasuredHeight();
                    float measuredWidth = wfbVar.getMeasuredWidth();
                    View view2 = (View) wfbVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f3 = view2.getWidth() * 0.4f;
                        f2 = f3;
                    } else {
                        f2 = measuredHeight;
                        f3 = measuredWidth;
                    }
                    String p = wx3.p(str);
                    int hashCode = wfbVar.hashCode();
                    boolean z3 = wfbVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (d2.f != null) {
                        arrayList = arrayList2;
                        boolean d3 = wx3Var.d(p, hashCode, null, null, -1, false, false, f3, f2, z3);
                        i = hashCode;
                        f4 = f3;
                        f5 = f2;
                        z = z3;
                        if (d3) {
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            vx3 vx3Var = (vx3) z00.g(1, arrayList);
                            vx3Var.getClass();
                            vx3Var.e = f5;
                            vx3Var.d = f4;
                            vx3Var.a = wfbVar.getTranslationX() - (vx3Var.d / 2.0f);
                            float translationY = wfbVar.getTranslationY();
                            float f6 = vx3Var.d;
                            vx3Var.b = translationY - (1.5f * f6);
                            boolean z4 = vx3Var.m;
                            float f7 = vx3Var.a;
                            if (z4) {
                                vx3Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                vx3Var.a = ((-f6) * 0.2f) + f7;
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
                    if (d2.g == 0 || wfbVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i3 = 0;
                    while (i2 < arrayList.size()) {
                        float f9 = f8;
                        float f10 = f4;
                        wx3 wx3Var2 = wx3Var;
                        if (((vx3) arrayList.get(i2)).k == d2.g) {
                            i3++;
                        }
                        i2++;
                        wx3Var = wx3Var2;
                        f8 = f9;
                        f4 = f10;
                    }
                    wx3 wx3Var3 = wx3Var;
                    float f11 = f8;
                    float f12 = f4;
                    if (i3 < 4) {
                        vx3 vx3Var2 = new vx3();
                        vx3Var2.j = fm.a(wfbVar.getAnimatedEmojiDrawable(), true, true);
                        if (!vx3Var2.i) {
                            vx3Var2.f = ((random.nextInt() % 101) / f11) * (f12 / 4.0f);
                            vx3Var2.g = ((random.nextInt() % 101) / f11) * (f5 / 4.0f);
                        }
                        vx3Var2.p = i;
                        vx3Var2.q = null;
                        vx3Var2.k = d2.g;
                        vx3Var2.m = z;
                        vx3Var2.e = f5;
                        vx3Var2.d = f12;
                        vx3Var2.a = wfbVar.getTranslationX() - (vx3Var2.d / 2.0f);
                        float translationY2 = wfbVar.getTranslationY();
                        float f13 = vx3Var2.d;
                        vx3Var2.b = translationY2 - (1.5f * f13);
                        vx3Var2.a = ((-f13) * 1.8f) + vx3Var2.a;
                        if (wx3Var3.n) {
                            vx3Var2.j.f(frameLayout);
                        }
                        arrayList.add(vx3Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                ol.e3(new ocb(this, b2), 200L);
                TL_stories.MediaArea mediaArea2 = this.b.b;
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaChannelPost) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).channel_id);
                    bundle.putInt("message_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).msg_id);
                    ((ra8) this).I.L(new bw1(bundle));
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaUrl) {
                    k11.u(getContext(), ((TL_stories.TL_mediaAreaUrl) this.b.b).url);
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaStarGift) {
                    String str2 = ((TL_stories.TL_mediaAreaStarGift) mediaArea2).slug;
                    k11.u(getContext(), "https://" + zg7.s1(ygc.t0).N2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                iw8 iw8Var = new iw8(b2, b3);
                iw8Var.w = true;
                iw8Var.T0 = this.b.b;
                iw8Var.setResourceProvider(this.n);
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
                    iw8Var.U0 = true;
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = ((TL_stories.TL_mediaAreaGeoPoint) mediaArea3).geo;
                    tL_message.media = tL_messageMediaGeo;
                }
                iw8Var.V0 = false;
                iw8Var.G0(new t87(ygc.t0, tL_message, false, false));
                ((ra8) this).I.L(iw8Var);
                this.b = null;
                invalidate();
                return;
            }
            neb nebVar2 = (neb) view;
            this.a = nebVar2;
            this.b = nebVar2;
            invalidate();
            fk5 fk5Var = this.c;
            if (fk5Var != null) {
                fk5Var.f(true);
                this.c = null;
            }
            fk5 fk5Var2 = new fk5(getContext(), 0);
            Paint paint = new Paint(1);
            fk5Var2.c0 = paint;
            paint.setPathEffect(new CornerPathEffect(fk5Var2.w));
            eg0 eg0Var = new eg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new ek5(fk5Var2, r8));
            fk5Var2.b0 = eg0Var;
            eg0Var.setCallback(fk5Var2);
            fk5Var2.p(0.0f, this.b.getTranslationX() - ol.M(8.0f));
            fk5Var2.d = 5000L;
            this.c = fk5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TL_stories.MediaArea mediaArea4 = this.b.b;
            if (mediaArea4 instanceof TL_stories.TL_mediaAreaChannelPost) {
                spannableStringBuilder.append((CharSequence) pf6.M0(2131744087, null));
            } else {
                if (!(mediaArea4 instanceof TL_stories.TL_mediaAreaStarGift)) {
                    if (!(mediaArea4 instanceof TL_stories.TL_mediaAreaUrl)) {
                        f = 8.0f;
                        spannableStringBuilder.append((CharSequence) pf6.M0(2131744088, null));
                        objArr = false;
                        SpannableString spannableString = new SpannableString(">");
                        mo2 mo2Var = new mo2(R.drawable.photos_arrow, 0);
                        float M = ol.M(objArr != false ? 1.0f : 2.0f);
                        float M2 = ol.M(objArr != false ? 0.0f : 1.0f);
                        mo2Var.r = M;
                        mo2Var.s = M2;
                        spannableString.setSpan(mo2Var, 0, spannableString.length(), 33);
                        SpannableString spannableString2 = new SpannableString("<");
                        mo2 mo2Var2 = new mo2(R.drawable.attach_arrow_right, 0);
                        float M3 = ol.M(objArr != false ? -1.0f : -2.0f);
                        float M4 = ol.M(objArr != false ? 0.0f : 1.0f);
                        mo2Var2.r = M3;
                        mo2Var2.s = M4;
                        mo2Var2.I = -1.0f;
                        mo2Var2.J = 1.0f;
                        spannableString2.setSpan(mo2Var2, 0, spannableString2.length(), 33);
                        if (ol.K1(spannableStringBuilder)) {
                        }
                        ol.H2(spannableStringBuilder, spannableString, ">");
                        fk5Var2.u(spannableStringBuilder);
                        fk5Var2.r0 = new ieb(this, fk5Var2, b3);
                        float f14 = objArr != false ? 100 : 50;
                        if (this.b.getTranslationY() - ((float) ol.M(f14)) < ((float) ol.M(100.0f))) {
                        }
                        fk5Var2.a = r8 != 0 ? (byte) 1 : (byte) 3;
                        nebVar = this.b;
                        if (nebVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
                        }
                        neb nebVar3 = this.b;
                        if (r8 != 0) {
                        }
                        fk5Var2.setOnClickListener(new gya(this, b));
                        fk5Var2.setPadding(ol.M(f), ol.M(f), ol.M(f), ol.M(f));
                        this.d.addView(fk5Var2, tye.c(f14, -1));
                        fk5Var2.w();
                        b(true);
                    }
                    fk5Var2.q(true);
                    spannableStringBuilder.append((CharSequence) pf6.M0(2131744233, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = (TL_stories.TL_mediaAreaUrl) this.b.b;
                    int length = spannableStringBuilder.length();
                    f = 8.0f;
                    spannableStringBuilder.append(TextUtils.ellipsize(tL_mediaAreaUrl.url, this.c.getTextPaint(), ol.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(xtb.p1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new th8(b3), length, spannableStringBuilder.length(), 33);
                    fk5Var2.n(11.0f, 7.0f, 11.0f, 7.0f);
                    objArr = true;
                    SpannableString spannableString3 = new SpannableString(">");
                    mo2 mo2Var3 = new mo2(R.drawable.photos_arrow, 0);
                    float M5 = ol.M(objArr != false ? 1.0f : 2.0f);
                    float M22 = ol.M(objArr != false ? 0.0f : 1.0f);
                    mo2Var3.r = M5;
                    mo2Var3.s = M22;
                    spannableString3.setSpan(mo2Var3, 0, spannableString3.length(), 33);
                    SpannableString spannableString22 = new SpannableString("<");
                    mo2 mo2Var22 = new mo2(R.drawable.attach_arrow_right, 0);
                    float M32 = ol.M(objArr != false ? -1.0f : -2.0f);
                    float M42 = ol.M(objArr != false ? 0.0f : 1.0f);
                    mo2Var22.r = M32;
                    mo2Var22.s = M42;
                    mo2Var22.I = -1.0f;
                    mo2Var22.J = 1.0f;
                    spannableString22.setSpan(mo2Var22, 0, spannableString22.length(), 33);
                    if (ol.K1(spannableStringBuilder)) {
                        spannableString3 = spannableString22;
                    }
                    ol.H2(spannableStringBuilder, spannableString3, ">");
                    fk5Var2.u(spannableStringBuilder);
                    fk5Var2.r0 = new ieb(this, fk5Var2, b3);
                    float f142 = objArr != false ? 100 : 50;
                    r8 = this.b.getTranslationY() - ((float) ol.M(f142)) < ((float) ol.M(100.0f)) ? (byte) 1 : (byte) 0;
                    fk5Var2.a = r8 != 0 ? (byte) 1 : (byte) 3;
                    nebVar = this.b;
                    if ((nebVar.b instanceof TL_stories.TL_mediaAreaChannelPost) || (r8 == 0 ? (nebVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - ol.M(f142) >= ol.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + nebVar.getTranslationY() <= getMeasuredHeight() - ol.M(120.0f))) {
                        neb nebVar32 = this.b;
                        if (r8 != 0) {
                            fk5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + nebVar32.getTranslationY());
                        } else {
                            fk5Var2.setTranslationY((nebVar32.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - ol.M(f142));
                        }
                    } else {
                        fk5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    fk5Var2.setOnClickListener(new gya(this, b));
                    fk5Var2.setPadding(ol.M(f), ol.M(f), ol.M(f), ol.M(f));
                    this.d.addView(fk5Var2, tye.c(f142, -1));
                    fk5Var2.w();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) pf6.M0(2131744089, null));
            }
            f = 8.0f;
            objArr = false;
            SpannableString spannableString32 = new SpannableString(">");
            mo2 mo2Var32 = new mo2(R.drawable.photos_arrow, 0);
            float M52 = ol.M(objArr != false ? 1.0f : 2.0f);
            float M222 = ol.M(objArr != false ? 0.0f : 1.0f);
            mo2Var32.r = M52;
            mo2Var32.s = M222;
            spannableString32.setSpan(mo2Var32, 0, spannableString32.length(), 33);
            SpannableString spannableString222 = new SpannableString("<");
            mo2 mo2Var222 = new mo2(R.drawable.attach_arrow_right, 0);
            float M322 = ol.M(objArr != false ? -1.0f : -2.0f);
            float M422 = ol.M(objArr != false ? 0.0f : 1.0f);
            mo2Var222.r = M322;
            mo2Var222.s = M422;
            mo2Var222.I = -1.0f;
            mo2Var222.J = 1.0f;
            spannableString222.setSpan(mo2Var222, 0, spannableString222.length(), 33);
            if (ol.K1(spannableStringBuilder)) {
            }
            ol.H2(spannableStringBuilder, spannableString32, ">");
            fk5Var2.u(spannableStringBuilder);
            fk5Var2.r0 = new ieb(this, fk5Var2, b3);
            float f1422 = objArr != false ? 100 : 50;
            if (this.b.getTranslationY() - ((float) ol.M(f1422)) < ((float) ol.M(100.0f))) {
            }
            fk5Var2.a = r8 != 0 ? (byte) 1 : (byte) 3;
            nebVar = this.b;
            if (nebVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
            }
            neb nebVar322 = this.b;
            if (r8 != 0) {
            }
            fk5Var2.setOnClickListener(new gya(this, b));
            fk5Var2.setPadding(ol.M(f), ol.M(f), ol.M(f), ol.M(f));
            this.d.addView(fk5Var2, tye.c(f1422, -1));
            fk5Var2.w();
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
            } else if (childAt instanceof neb) {
                neb nebVar = (neb) childAt;
                TL_stories.MediaArea mediaArea = nebVar.b;
                int measuredWidth = nebVar.getMeasuredWidth();
                int measuredHeight = nebVar.getMeasuredHeight();
                nebVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                nebVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                nebVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                nebVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof oeb) {
                oeb oebVar = (oeb) childAt;
                TL_stories.MediaArea mediaArea2 = oebVar.a;
                int measuredWidth2 = oebVar.getMeasuredWidth();
                int measuredHeight2 = oebVar.getMeasuredHeight();
                oebVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                oebVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                oebVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                oebVar.setRotation((float) mediaArea2.coordinates.rotation);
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
            } else if (childAt instanceof neb) {
                neb nebVar = (neb) getChildAt(i3);
                nebVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((nebVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((nebVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof oeb) {
                oeb oebVar = (oeb) getChildAt(i3);
                oebVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((oebVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((oebVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fk5 fk5Var;
        if (getChildCount() == 0 || (fk5Var = this.c) == null || !fk5Var.W) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            fk5 fk5Var2 = this.c;
            if (fk5Var2 != null) {
                fk5Var2.f(true);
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
