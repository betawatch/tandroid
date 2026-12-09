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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class ibb extends FrameLayout implements zu7, if9 {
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
    public final iwb N;
    public final hbb a;
    public final dt8 b;
    public TLRPC.Document c;
    public jfa d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public ibb(iwb iwbVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.F = njc.t0;
        this.I = 1.0f;
        this.N = iwbVar;
        this.G = z;
        hbb hbbVar = new hbb(this, iwbVar);
        this.a = hbbVar;
        hbbVar.S0 = true;
        hbbVar.A1 = true;
        hbbVar.m0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(nwb.x0(null, nwb.Di, false));
        dt8 dt8Var = new dt8(1, null, context);
        this.b = dt8Var;
        dt8Var.setImageReceiver(hbbVar);
        dt8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        dt8Var.setImageReceiver(hbbVar);
        addView(dt8Var, k1f.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        int M = bm.M(12.0f);
        int i = nwb.q5;
        ShapeDrawable b0 = nwb.b0(M, nwb.w0(i, iwbVar));
        hxb M2 = lxb.M(i);
        imageView.setBackground(b0);
        lxb.j(imageView, b0, M2, null, iwbVar);
        imageView.setAlpha(0.0f);
        addView(imageView, k1f.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(t63.f).start();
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
        hbb hbbVar = this.a;
        if (!z) {
            boolean z2 = this.w;
            float f2 = this.x;
            if (!z2) {
            }
            int min = Math.min(bm.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
            float measuredWidth = getMeasuredWidth() >> 1;
            float f3 = min;
            float f4 = f3 / 2.0f;
            float measuredHeight = getMeasuredHeight() >> 1;
            hbbVar.i0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            hbbVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                hbbVar.h(canvas, null);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            hbbVar.h(canvas, null);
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
            hbbVar.setAlpha(interpolation * f);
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
        int min2 = Math.min(bm.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
        float measuredWidth2 = getMeasuredWidth() >> 1;
        float f32 = min2;
        float f42 = f32 / 2.0f;
        float measuredHeight2 = getMeasuredHeight() >> 1;
        hbbVar.i0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        hbbVar.setAlpha(this.n * f);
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
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(t63.f).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(TLRPC.Document document, jfa jfaVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.H = pa7.X3(document);
        this.M = false;
        hbb hbbVar = this.a;
        hbbVar.p1 = null;
        this.L = 0;
        int M = bm.M(12.0f);
        int i3 = nwb.q5;
        lxb.B(this.K, nwb.b0(M, nwb.x0(null, i3, false)), lxb.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.H) {
            int x0 = nwb.x0(null, nwb.d6, false);
            dt8 dt8Var = this.b;
            dt8Var.setColor(x0);
            dt8Var.I = true;
            dt8Var.J = false;
            dt8Var.invalidate();
        }
        TextView textView2 = this.h;
        if (jfaVar != null) {
            this.d = jfaVar;
            if (jfaVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                hbbVar.Z(ws5.g(jfaVar.a), "80_80", null, null, vr3.b(nwb.i5), 0L, jfaVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                hbbVar.Z(null, null, null, null, vr3.b(nwb.i5), 0L, jfaVar.e ? "tgs" : null, 0, 1);
            }
            if (str != null) {
                TextView textView3 = textView;
                textView3.setText(dy3.m(str, textView.getPaint().getFontMetricsInt(), false, iArr, 0));
                textView3.setVisibility(0);
            } else {
                textView.setVisibility(i2);
            }
        } else if (document != null) {
            this.c = document;
            this.e = obj;
            TLRPC.PhotoSize x = hf4.x(document.thumbs, 90, false, null, false);
            boolean z5 = this.G;
            if (z5) {
                i = nwb.c7;
                f = 0.2f;
            } else {
                i = nwb.a7;
                f = 1.0f;
            }
            iwb iwbVar = this.N;
            tob f2 = vr3.f(document, i, f, iwbVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (pa7.C4(document)) {
                hbbVar.p1 = nwb.n0(iwbVar);
            }
            if (pa7.p(document)) {
                if (z5) {
                    z4 = true;
                    this.M = true;
                } else {
                    z4 = true;
                }
                if (f2 != null) {
                    hbbVar.Y(ws5.b(document), str2, ws5.c(x, document), null, null, null, f2, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (x != null) {
                    z3 = z4;
                    hbbVar.b0(ws5.b(document), str2, ws5.c(x, document), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    hbbVar.d0(ws5.b(document), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (f2 != null) {
                    if (x != null) {
                        hbbVar.d0(ws5.c(x, document), str2, f2, "webp", this.e, 1);
                    } else {
                        hbbVar.d0(ws5.b(document), str2, f2, "webp", this.e, 1);
                    }
                } else if (x != null) {
                    hbbVar.d0(ws5.c(x, document), str2, null, "webp", this.e, 1);
                } else {
                    hbbVar.d0(ws5.b(document), str2, null, "webp", this.e, 1);
                }
            }
            if (str != null) {
                textView2.setText(dy3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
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
                            textView2.setText(dy3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        i4++;
                    }
                }
                String str4 = (String) dy6.d0(this.F).d0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(dy3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            hbbVar.setAlpha(this.n * this.I);
            if (this.M) {
                hbbVar.p0(this);
                return;
            } else {
                hbbVar.K0 = z3;
                hbbVar.p0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        hbbVar.setAlpha(this.n * this.I);
        if (this.M) {
        }
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.k5) {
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
        dt8 dt8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dt8Var.getLayoutParams();
        if (njc.h(this.F).p()) {
            int M = bm.M(16.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = bm.M(8.0f);
            layoutParams.rightMargin = bm.M(8.0f);
            dt8Var.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        } else {
            int M2 = bm.M(24.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = bm.M(8.0f);
            dt8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        }
        dt8Var.setLocked(!njc.h(r4).p());
        bm.W3(dt8Var, this.J, 0.9f, true, z);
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

    public la7 getSendAnimationData() {
        hbb hbbVar = this.a;
        if (!hbbVar.E()) {
            return null;
        }
        la7 la7Var = new la7();
        getLocationInWindow(new int[2]);
        la7Var.a = hbbVar.r() + r2[0];
        la7Var.b = hbbVar.s() + r2[1];
        la7Var.c = hbbVar.N0;
        return la7Var;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public jfa getStickerPath() {
        jfa jfaVar = this.d;
        if (jfaVar == null || !jfaVar.c) {
            return null;
        }
        return jfaVar;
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
        hbb hbbVar = this.a;
        if (z) {
            hbbVar.K0 = true;
            hbbVar.p0((View) getParent());
        } else {
            hbbVar.p0(this);
        }
        hbbVar.I();
        dv7.f(this.F).b(this, dv7.k5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        dv7.f(this.F).n(this, dv7.k5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = kh6.M0(2131753921, null);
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
                        textView.setText(dy3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = j07.o(documentAttribute.alt, " ", M0, new StringBuilder());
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

    public void setSticker(jfa jfaVar) {
        String str = jfaVar.b;
        d(null, jfaVar, null, str, str != null, false);
    }
}
