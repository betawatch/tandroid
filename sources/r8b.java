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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public class r8b extends FrameLayout implements as7, oc9 {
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
    public final stb N;
    public final q8b a;
    public final iq8 b;
    public TLRPC.Document c;
    public wca d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public r8b(stb stbVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.F = ygc.t0;
        this.I = 1.0f;
        this.N = stbVar;
        this.G = z;
        q8b q8bVar = new q8b(this, stbVar);
        this.a = q8bVar;
        q8bVar.S0 = true;
        q8bVar.A1 = true;
        q8bVar.m0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(xtb.w0(null, xtb.Fi, false));
        iq8 iq8Var = new iq8(1, null, context);
        this.b = iq8Var;
        iq8Var.setImageReceiver(q8bVar);
        iq8Var.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        iq8Var.setImageReceiver(q8bVar);
        addView(iq8Var, tye.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(ol.M(2.0f), ol.M(2.0f), ol.M(2.0f), ol.M(2.0f));
        int M = ol.M(12.0f);
        int i = xtb.q5;
        ShapeDrawable b0 = xtb.b0(M, xtb.v0(i, stbVar));
        rub M2 = vub.M(i);
        imageView.setBackground(b0);
        vub.j(imageView, b0, M2, null, stbVar);
        imageView.setAlpha(0.0f);
        addView(imageView, tye.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(j63.f).start();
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
        q8b q8bVar = this.a;
        if (!z) {
            boolean z2 = this.w;
            float f2 = this.x;
            if (!z2) {
            }
            int min = Math.min(ol.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
            float measuredWidth = getMeasuredWidth() >> 1;
            float f3 = min;
            float f4 = f3 / 2.0f;
            float measuredHeight = getMeasuredHeight() >> 1;
            q8bVar.i0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            q8bVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                q8bVar.h(canvas, null);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            q8bVar.h(canvas, null);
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
            q8bVar.setAlpha(interpolation * f);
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
        int min2 = Math.min(ol.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
        float measuredWidth2 = getMeasuredWidth() >> 1;
        float f32 = min2;
        float f42 = f32 / 2.0f;
        float measuredHeight2 = getMeasuredHeight() >> 1;
        q8bVar.i0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        q8bVar.setAlpha(this.n * f);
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
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(j63.f).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(TLRPC.Document document, wca wcaVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.H = t87.W3(document);
        this.M = false;
        q8b q8bVar = this.a;
        q8bVar.p1 = null;
        this.L = 0;
        int M = ol.M(12.0f);
        int i3 = xtb.q5;
        vub.B(this.K, xtb.b0(M, xtb.w0(null, i3, false)), vub.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.H) {
            int w0 = xtb.w0(null, xtb.d6, false);
            iq8 iq8Var = this.b;
            iq8Var.setColor(w0);
            iq8Var.I = true;
            iq8Var.J = false;
            iq8Var.invalidate();
        }
        TextView textView2 = this.h;
        if (wcaVar != null) {
            this.d = wcaVar;
            if (wcaVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                q8bVar.Z(dr5.g(wcaVar.a), "80_80", null, null, mr3.b(xtb.i5), 0L, wcaVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                q8bVar.Z(null, null, null, null, mr3.b(xtb.i5), 0L, wcaVar.e ? "tgs" : null, 0, 1);
            }
            if (str != null) {
                TextView textView3 = textView;
                textView3.setText(sx3.m(str, textView.getPaint().getFontMetricsInt(), false, iArr, 0));
                textView3.setVisibility(0);
            } else {
                textView.setVisibility(i2);
            }
        } else if (document != null) {
            this.c = document;
            this.e = obj;
            TLRPC.PhotoSize x = qe4.x(document.thumbs, 90, false, null, false);
            boolean z5 = this.G;
            if (z5) {
                i = xtb.c7;
                f = 0.2f;
            } else {
                i = xtb.a7;
                f = 1.0f;
            }
            stb stbVar = this.N;
            cmb f2 = mr3.f(document, i, f, stbVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (t87.B4(document)) {
                q8bVar.p1 = xtb.n0(stbVar);
            }
            if (t87.p(document)) {
                if (z5) {
                    z4 = true;
                    this.M = true;
                } else {
                    z4 = true;
                }
                if (f2 != null) {
                    q8bVar.Y(dr5.b(document), str2, dr5.c(x, document), null, null, null, f2, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (x != null) {
                    z3 = z4;
                    q8bVar.b0(dr5.b(document), str2, dr5.c(x, document), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    q8bVar.d0(dr5.b(document), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (f2 != null) {
                    if (x != null) {
                        q8bVar.d0(dr5.c(x, document), str2, f2, "webp", this.e, 1);
                    } else {
                        q8bVar.d0(dr5.b(document), str2, f2, "webp", this.e, 1);
                    }
                } else if (x != null) {
                    q8bVar.d0(dr5.c(x, document), str2, null, "webp", this.e, 1);
                } else {
                    q8bVar.d0(dr5.b(document), str2, null, "webp", this.e, 1);
                }
            }
            if (str != null) {
                textView2.setText(sx3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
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
                            textView2.setText(sx3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        i4++;
                    }
                }
                String str4 = (String) hw6.d0(this.F).d0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(sx3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            q8bVar.setAlpha(this.n * this.I);
            if (this.M) {
                q8bVar.p0(this);
                return;
            } else {
                q8bVar.K0 = z3;
                q8bVar.p0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        q8bVar.setAlpha(this.n * this.I);
        if (this.M) {
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.i5) {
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
        iq8 iq8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) iq8Var.getLayoutParams();
        if (ygc.h(this.F).p()) {
            int M = ol.M(16.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = ol.M(8.0f);
            layoutParams.rightMargin = ol.M(8.0f);
            iq8Var.setPadding(ol.M(1.0f), ol.M(1.0f), ol.M(1.0f), ol.M(1.0f));
        } else {
            int M2 = ol.M(24.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = ol.M(8.0f);
            iq8Var.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        }
        iq8Var.setLocked(!ygc.h(r4).p());
        ol.U3(iq8Var, this.J, 0.9f, true, z);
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

    public p87 getSendAnimationData() {
        q8b q8bVar = this.a;
        if (!q8bVar.E()) {
            return null;
        }
        p87 p87Var = new p87();
        getLocationInWindow(new int[2]);
        p87Var.a = q8bVar.r() + r2[0];
        p87Var.b = q8bVar.s() + r2[1];
        p87Var.c = q8bVar.N0;
        return p87Var;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public wca getStickerPath() {
        wca wcaVar = this.d;
        if (wcaVar == null || !wcaVar.c) {
            return null;
        }
        return wcaVar;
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
        q8b q8bVar = this.a;
        if (z) {
            q8bVar.K0 = true;
            q8bVar.p0((View) getParent());
        } else {
            q8bVar.p0(this);
        }
        q8bVar.I();
        es7.f(this.F).b(this, es7.i5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        es7.f(this.F).n(this, es7.i5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = pf6.M0(2131753921, null);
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
                        textView.setText(sx3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = ny6.o(documentAttribute.alt, " ", M0, new StringBuilder());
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

    public void setSticker(wca wcaVar) {
        String str = wcaVar.b;
        d(null, wcaVar, null, str, str != null, false);
    }
}
