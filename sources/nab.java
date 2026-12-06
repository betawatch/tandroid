// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class nab extends FrameLayout implements ut7, de9 {
    public static final AccelerateInterpolator O = new AccelerateInterpolator(0.5f);
    public boolean E;
    public final int F;
    public final boolean G;
    public boolean H;
    public final float I;
    public boolean J;
    public final ImageView K;
    public int L;
    public boolean M;
    public final nvb N;
    public final mab a;
    public final yr8 b;
    public TLRPC.Document c;
    public oea d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public nab(nvb nvbVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.F = uic.t0;
        this.I = 1.0f;
        this.N = nvbVar;
        this.G = z;
        mab mabVar = new mab(this, nvbVar);
        this.a = mabVar;
        mabVar.S0 = true;
        mabVar.A1 = true;
        mabVar.m0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(svb.x0(null, svb.Di, false));
        yr8 yr8Var = new yr8(1, null, context);
        this.b = yr8Var;
        yr8Var.setImageReceiver(mabVar);
        yr8Var.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
        yr8Var.setImageReceiver(mabVar);
        addView(yr8Var, n0f.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(ul.M(2.0f), ul.M(2.0f), ul.M(2.0f), ul.M(2.0f));
        int M = ul.M(12.0f);
        int i = svb.q5;
        ShapeDrawable b0 = svb.b0(M, svb.w0(i, nvbVar));
        mwb M2 = qwb.M(i);
        imageView.setBackground(b0);
        qwb.j(imageView, b0, M2, null, nvbVar);
        imageView.setAlpha(0.0f);
        addView(imageView, n0f.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(n63.f).start();
        } else {
            imageView.setAlpha(0.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, ViewGroup viewGroup) {
        boolean z = this.r;
        float f = this.I;
        mab mabVar = this.a;
        if (!z) {
            boolean z2 = this.w;
            float f2 = this.x;
            if (!z2) {
            }
            int min = Math.min(ul.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
            float measuredWidth = getMeasuredWidth() >> 1;
            float f3 = min;
            float f4 = f3 / 2.0f;
            float measuredHeight = getMeasuredHeight() >> 1;
            mabVar.i0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            mabVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                mabVar.h(canvas, null);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            mabVar.h(canvas, null);
            canvas.restore();
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.s;
        this.s = currentTimeMillis;
        if (this.r) {
            long j2 = this.y + j;
            this.y = j2;
            if (j2 > 1050) {
                this.y = 1050L;
                j2 = 1050;
            }
            float interpolation = (O.getInterpolation(j2 / 150.0f) * 0.5f) + 0.5f;
            this.n = interpolation;
            if (interpolation >= 1.0f) {
                this.r = false;
                this.n = 1.0f;
                interpolation = 1.0f;
            }
            mabVar.setAlpha(interpolation * f);
        } else {
            if (this.w) {
                float f6 = this.x;
                if (f6 != 0.8f) {
                    float f7 = f6 - (j / 400.0f);
                    this.x = f7;
                    if (f7 < 0.8f) {
                        this.x = 0.8f;
                    }
                }
            }
            float f8 = (j / 400.0f) + this.x;
            this.x = f8;
            if (f8 > 1.0f) {
                this.x = 1.0f;
            }
        }
        viewGroup.invalidate();
        int min2 = Math.min(ul.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
        float measuredWidth2 = getMeasuredWidth() >> 1;
        float f32 = min2;
        float f42 = f32 / 2.0f;
        float measuredHeight2 = getMeasuredHeight() >> 1;
        mabVar.i0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        mabVar.setAlpha(this.n * f);
        if (this.x != 1.0f) {
        }
    }

    public final void c(boolean z) {
        ImageView imageView = this.K;
        if (!z) {
            imageView.setAlpha(1.0f);
            imageView.setScaleX(1.0f);
            imageView.setScaleY(1.0f);
        } else {
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.4f);
            imageView.setScaleY(0.4f);
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(n63.f).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(TLRPC.Document document, oea oeaVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.H = k97.X3(document);
        this.M = false;
        mab mabVar = this.a;
        mabVar.p1 = null;
        this.L = 0;
        int M = ul.M(12.0f);
        int i3 = svb.q5;
        qwb.B(this.K, svb.b0(M, svb.x0(null, i3, false)), qwb.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.H) {
            int x0 = svb.x0(null, svb.d6, false);
            yr8 yr8Var = this.b;
            yr8Var.setColor(x0);
            yr8Var.I = true;
            yr8Var.J = false;
            yr8Var.invalidate();
        }
        TextView textView2 = this.h;
        if (oeaVar != null) {
            this.d = oeaVar;
            if (oeaVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                mabVar.Z(sr5.g(oeaVar.a), "80_80", null, null, sr3.b(svb.i5), 0L, oeaVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                mabVar.Z(null, null, null, null, sr3.b(svb.i5), 0L, oeaVar.e ? "tgs" : null, 0, 1);
            }
            if (str != null) {
                TextView textView3 = textView;
                textView3.setText(yx3.m(str, textView.getPaint().getFontMetricsInt(), false, iArr, 0));
                textView3.setVisibility(0);
            } else {
                textView.setVisibility(i2);
            }
        } else if (document != null) {
            this.c = document;
            this.e = obj;
            TLRPC.PhotoSize x = df4.x(document.thumbs, 90, false, null, false);
            boolean z5 = this.G;
            if (z5) {
                i = svb.c7;
                f = 0.2f;
            } else {
                i = svb.a7;
                f = 1.0f;
            }
            nvb nvbVar = this.N;
            xnb f2 = sr3.f(document, i, f, nvbVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (k97.C4(document)) {
                mabVar.p1 = svb.n0(nvbVar);
            }
            if (k97.p(document)) {
                if (z5) {
                    z4 = true;
                    this.M = true;
                } else {
                    z4 = true;
                }
                if (f2 != null) {
                    mabVar.Y(sr5.b(document), str2, sr5.c(x, document), null, null, null, f2, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (x != null) {
                    z3 = z4;
                    mabVar.b0(sr5.b(document), str2, sr5.c(x, document), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    mabVar.d0(sr5.b(document), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (f2 != null) {
                    if (x != null) {
                        mabVar.d0(sr5.c(x, document), str2, f2, "webp", this.e, 1);
                    } else {
                        mabVar.d0(sr5.b(document), str2, f2, "webp", this.e, 1);
                    }
                } else if (x != null) {
                    mabVar.d0(sr5.c(x, document), str2, null, "webp", this.e, 1);
                } else {
                    mabVar.d0(sr5.b(document), str2, null, "webp", this.e, 1);
                }
            }
            if (str != null) {
                textView2.setText(yx3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else if (z) {
                int i4 = 0;
                while (true) {
                    if (i4 >= document.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i4);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                        String str3 = documentAttribute.alt;
                        if (str3 != null && str3.length() > 0) {
                            textView2.setText(yx3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        i4++;
                    }
                }
                String str4 = (String) yw6.d0(this.F).d0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(yx3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            mabVar.setAlpha(this.n * this.I);
            if (this.M) {
                mabVar.p0(this);
                return;
            } else {
                mabVar.K0 = z3;
                mabVar.p0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        mabVar.setAlpha(this.n * this.I);
        if (this.M) {
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.k5) {
            e(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!this.M) {
            b(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    public final void e(boolean z) {
        if (this.H) {
            this.J = true;
        } else {
            this.J = false;
        }
        yr8 yr8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yr8Var.getLayoutParams();
        if (uic.h(this.F).p()) {
            int M = ul.M(16.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = ul.M(8.0f);
            layoutParams.rightMargin = ul.M(8.0f);
            yr8Var.setPadding(ul.M(1.0f), ul.M(1.0f), ul.M(1.0f), ul.M(1.0f));
        } else {
            int M2 = ul.M(24.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = ul.M(8.0f);
            yr8Var.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
        }
        yr8Var.setLocked(!uic.h(r4).p());
        ul.V3(yr8Var, this.J, 0.9f, true, z);
        invalidate();
    }

    public String getEmoji() {
        return this.f;
    }

    public ImageReceiver getImageView() {
        return this.a;
    }

    public Object getParentObject() {
        return this.e;
    }

    public g97 getSendAnimationData() {
        mab mabVar = this.a;
        if (!mabVar.E()) {
            return null;
        }
        g97 g97Var = new g97();
        getLocationInWindow(new int[2]);
        g97Var.a = mabVar.r() + r2[0];
        g97Var.b = mabVar.s() + r2[1];
        g97Var.c = mabVar.N0;
        return g97Var;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public oea getStickerPath() {
        oea oeaVar = this.d;
        if (oeaVar == null || !oeaVar.c) {
            return null;
        }
        return oeaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.M && getParent() != null) {
            ((View) getParent()).invalidate();
        }
        this.h.invalidate();
        super.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = this.M;
        mab mabVar = this.a;
        if (z) {
            mabVar.K0 = true;
            mabVar.p0((View) getParent());
        } else {
            mabVar.p0(this);
        }
        mabVar.I();
        yt7.f(this.F).b(this, yt7.k5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        yt7.f(this.F).n(this, yt7.k5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = fg6.M0(2131753921, null);
        if (this.c != null) {
            int i = 0;
            while (true) {
                if (i >= this.c.attributes.size()) {
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.c.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                    String str = documentAttribute.alt;
                    if (str != null && str.length() > 0) {
                        String str2 = documentAttribute.alt;
                        TextView textView = this.h;
                        textView.setText(yx3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = ez6.o(documentAttribute.alt, " ", M0, new StringBuilder());
                    }
                } else {
                    i++;
                }
            }
        }
        accessibilityNodeInfo.setContentDescription(M0);
        accessibilityNodeInfo.setEnabled(true);
    }

    public void setRecent(boolean z) {
        this.E = z;
    }

    public void setScaled(boolean z) {
        this.w = z;
        this.s = System.currentTimeMillis();
        invalidate();
    }

    public void setSticker(oea oeaVar) {
        String str = oeaVar.b;
        d(null, oeaVar, null, str, str != null, false);
    }
}
