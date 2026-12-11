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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class ebb extends FrameLayout implements nu7, ze9 {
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
    public final ewb N;
    public final dbb a;
    public final ts8 b;
    public TLRPC.Document c;
    public bfa d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public ebb(ewb ewbVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.F = djc.t0;
        this.I = 1.0f;
        this.N = ewbVar;
        this.G = z;
        dbb dbbVar = new dbb(this, ewbVar);
        this.a = dbbVar;
        dbbVar.S0 = true;
        dbbVar.A1 = true;
        dbbVar.m0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(jwb.x0(null, jwb.Di, false));
        ts8 ts8Var = new ts8(1, null, context);
        this.b = ts8Var;
        ts8Var.setImageReceiver(dbbVar);
        ts8Var.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
        ts8Var.setImageReceiver(dbbVar);
        addView(ts8Var, b1f.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(am.M(2.0f), am.M(2.0f), am.M(2.0f), am.M(2.0f));
        int M = am.M(12.0f);
        int i = jwb.q5;
        ShapeDrawable b0 = jwb.b0(M, jwb.w0(i, ewbVar));
        dxb M2 = hxb.M(i);
        imageView.setBackground(b0);
        hxb.j(imageView, b0, M2, null, ewbVar);
        imageView.setAlpha(0.0f);
        addView(imageView, b1f.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(r63.f).start();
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
        dbb dbbVar = this.a;
        if (!z) {
            boolean z2 = this.w;
            float f2 = this.x;
            if (!z2) {
            }
            int min = Math.min(am.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
            float measuredWidth = getMeasuredWidth() >> 1;
            float f3 = min;
            float f4 = f3 / 2.0f;
            float measuredHeight = getMeasuredHeight() >> 1;
            dbbVar.i0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            dbbVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                dbbVar.h(canvas, null);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            dbbVar.h(canvas, null);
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
            dbbVar.setAlpha(interpolation * f);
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
        int min2 = Math.min(am.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
        float measuredWidth2 = getMeasuredWidth() >> 1;
        float f32 = min2;
        float f42 = f32 / 2.0f;
        float measuredHeight2 = getMeasuredHeight() >> 1;
        dbbVar.i0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        dbbVar.setAlpha(this.n * f);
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
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(r63.f).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(TLRPC.Document document, bfa bfaVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.H = ca7.X3(document);
        this.M = false;
        dbb dbbVar = this.a;
        dbbVar.p1 = null;
        this.L = 0;
        int M = am.M(12.0f);
        int i3 = jwb.q5;
        hxb.B(this.K, jwb.b0(M, jwb.x0(null, i3, false)), hxb.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.H) {
            int x0 = jwb.x0(null, jwb.d6, false);
            ts8 ts8Var = this.b;
            ts8Var.setColor(x0);
            ts8Var.I = true;
            ts8Var.J = false;
            ts8Var.invalidate();
        }
        TextView textView2 = this.h;
        if (bfaVar != null) {
            this.d = bfaVar;
            if (bfaVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                dbbVar.Z(vs5.g(bfaVar.a), "80_80", null, null, ur3.b(jwb.i5), 0L, bfaVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                dbbVar.Z(null, null, null, null, ur3.b(jwb.i5), 0L, bfaVar.e ? "tgs" : null, 0, 1);
            }
            if (str != null) {
                TextView textView3 = textView;
                textView3.setText(ay3.m(str, textView.getPaint().getFontMetricsInt(), false, iArr, 0));
                textView3.setVisibility(0);
            } else {
                textView.setVisibility(i2);
            }
        } else if (document != null) {
            this.c = document;
            this.e = obj;
            TLRPC.PhotoSize x = gf4.x(document.thumbs, 90, false, null, false);
            boolean z5 = this.G;
            if (z5) {
                i = jwb.c7;
                f = 0.2f;
            } else {
                i = jwb.a7;
                f = 1.0f;
            }
            ewb ewbVar = this.N;
            pob f2 = ur3.f(document, i, f, ewbVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (ca7.C4(document)) {
                dbbVar.p1 = jwb.n0(ewbVar);
            }
            if (ca7.p(document)) {
                if (z5) {
                    z4 = true;
                    this.M = true;
                } else {
                    z4 = true;
                }
                if (f2 != null) {
                    dbbVar.Y(vs5.b(document), str2, vs5.c(x, document), null, null, null, f2, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (x != null) {
                    z3 = z4;
                    dbbVar.b0(vs5.b(document), str2, vs5.c(x, document), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    dbbVar.d0(vs5.b(document), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (f2 != null) {
                    if (x != null) {
                        dbbVar.d0(vs5.c(x, document), str2, f2, "webp", this.e, 1);
                    } else {
                        dbbVar.d0(vs5.b(document), str2, f2, "webp", this.e, 1);
                    }
                } else if (x != null) {
                    dbbVar.d0(vs5.c(x, document), str2, null, "webp", this.e, 1);
                } else {
                    dbbVar.d0(vs5.b(document), str2, null, "webp", this.e, 1);
                }
            }
            if (str != null) {
                textView2.setText(ay3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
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
                            textView2.setText(ay3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        i4++;
                    }
                }
                String str4 = (String) rx6.d0(this.F).d0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(ay3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            dbbVar.setAlpha(this.n * this.I);
            if (this.M) {
                dbbVar.p0(this);
                return;
            } else {
                dbbVar.K0 = z3;
                dbbVar.p0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        dbbVar.setAlpha(this.n * this.I);
        if (this.M) {
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.k5) {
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
        ts8 ts8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ts8Var.getLayoutParams();
        if (djc.h(this.F).p()) {
            int M = am.M(16.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = am.M(8.0f);
            layoutParams.rightMargin = am.M(8.0f);
            ts8Var.setPadding(am.M(1.0f), am.M(1.0f), am.M(1.0f), am.M(1.0f));
        } else {
            int M2 = am.M(24.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = am.M(8.0f);
            ts8Var.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
        }
        ts8Var.setLocked(!djc.h(r4).p());
        am.W3(ts8Var, this.J, 0.9f, true, z);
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

    public y97 getSendAnimationData() {
        dbb dbbVar = this.a;
        if (!dbbVar.E()) {
            return null;
        }
        y97 y97Var = new y97();
        getLocationInWindow(new int[2]);
        y97Var.a = dbbVar.r() + r2[0];
        y97Var.b = dbbVar.s() + r2[1];
        y97Var.c = dbbVar.N0;
        return y97Var;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public bfa getStickerPath() {
        bfa bfaVar = this.d;
        if (bfaVar == null || !bfaVar.c) {
            return null;
        }
        return bfaVar;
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
        dbb dbbVar = this.a;
        if (z) {
            dbbVar.K0 = true;
            dbbVar.p0((View) getParent());
        } else {
            dbbVar.p0(this);
        }
        dbbVar.I();
        ru7.f(this.F).b(this, ru7.k5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        ru7.f(this.F).n(this, ru7.k5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = jh6.M0(2131753921, null);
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
                        textView.setText(ay3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = xz6.o(documentAttribute.alt, " ", M0, new StringBuilder());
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

    public void setSticker(bfa bfaVar) {
        String str = bfaVar.b;
        d(null, bfaVar, null, str, str != null, false);
    }
}
