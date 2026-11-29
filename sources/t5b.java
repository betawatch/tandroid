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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class t5b extends FrameLayout implements kp7, v99 {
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
    public final wqb N;
    public final s5b a;
    public final on8 b;
    public TLRPC.Document c;
    public caa d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public t5b(wqb wqbVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.F = aec.t0;
        this.I = 1.0f;
        this.N = wqbVar;
        this.G = z;
        s5b s5bVar = new s5b(this, wqbVar);
        this.a = s5bVar;
        s5bVar.S0 = true;
        s5bVar.A1 = true;
        s5bVar.m0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(brb.w0(null, brb.Fi, false));
        on8 on8Var = new on8(1, null, context);
        this.b = on8Var;
        on8Var.setImageReceiver(s5bVar);
        on8Var.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
        on8Var.setImageReceiver(s5bVar);
        addView(on8Var, dve.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(hm.L(2.0f), hm.L(2.0f), hm.L(2.0f), hm.L(2.0f));
        int L = hm.L(12.0f);
        int i = brb.q5;
        ShapeDrawable b0 = brb.b0(L, brb.v0(i, wqbVar));
        wrb M = asb.M(i);
        imageView.setBackground(b0);
        asb.j(imageView, b0, M, null, wqbVar);
        imageView.setAlpha(0.0f);
        addView(imageView, dve.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(r53.f).start();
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
        s5b s5bVar = this.a;
        if (!z) {
            boolean z2 = this.w;
            float f2 = this.x;
            if (!z2) {
            }
            int min = Math.min(hm.L(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
            float measuredWidth = getMeasuredWidth() >> 1;
            float f3 = min;
            float f4 = f3 / 2.0f;
            float measuredHeight = getMeasuredHeight() >> 1;
            s5bVar.i0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            s5bVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                s5bVar.h(canvas, null);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            s5bVar.h(canvas, null);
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
            s5bVar.setAlpha(interpolation * f);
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
        int min2 = Math.min(hm.L(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
        float measuredWidth2 = getMeasuredWidth() >> 1;
        float f32 = min2;
        float f42 = f32 / 2.0f;
        float measuredHeight2 = getMeasuredHeight() >> 1;
        s5bVar.i0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        s5bVar.setAlpha(this.n * f);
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
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(r53.f).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(TLRPC.Document document, caa caaVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.H = s67.W3(document);
        this.M = false;
        s5b s5bVar = this.a;
        s5bVar.p1 = null;
        this.L = 0;
        int L = hm.L(12.0f);
        int i3 = brb.q5;
        asb.B(this.K, brb.b0(L, brb.w0(null, i3, false)), asb.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.H) {
            int w0 = brb.w0(null, brb.d6, false);
            on8 on8Var = this.b;
            on8Var.setColor(w0);
            on8Var.I = true;
            on8Var.J = false;
            on8Var.invalidate();
        }
        TextView textView2 = this.h;
        if (caaVar != null) {
            this.d = caaVar;
            if (caaVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                s5bVar.Z(ep5.g(caaVar.a), "80_80", null, null, sq3.b(brb.i5), 0L, caaVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                s5bVar.Z(null, null, null, null, sq3.b(brb.i5), 0L, caaVar.e ? "tgs" : null, 0, 1);
            }
            if (str != null) {
                TextView textView3 = textView;
                textView3.setText(uw3.m(str, textView.getPaint().getFontMetricsInt(), false, iArr, 0));
                textView3.setVisibility(0);
            } else {
                textView.setVisibility(i2);
            }
        } else if (document != null) {
            this.c = document;
            this.e = obj;
            TLRPC.PhotoSize w = ad4.w(document.thumbs, 90, false, null, false);
            boolean z5 = this.G;
            if (z5) {
                i = brb.c7;
                f = 0.2f;
            } else {
                i = brb.a7;
                f = 1.0f;
            }
            wqb wqbVar = this.N;
            gjb f2 = sq3.f(document, i, f, wqbVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (s67.B4(document)) {
                s5bVar.p1 = brb.n0(wqbVar);
            }
            if (s67.p(document)) {
                if (z5) {
                    z4 = true;
                    this.M = true;
                } else {
                    z4 = true;
                }
                if (f2 != null) {
                    s5bVar.Y(ep5.b(document), str2, ep5.c(w, document), null, null, null, f2, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (w != null) {
                    z3 = z4;
                    s5bVar.b0(ep5.b(document), str2, ep5.c(w, document), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    s5bVar.d0(ep5.b(document), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (f2 != null) {
                    if (w != null) {
                        s5bVar.d0(ep5.c(w, document), str2, f2, "webp", this.e, 1);
                    } else {
                        s5bVar.d0(ep5.b(document), str2, f2, "webp", this.e, 1);
                    }
                } else if (w != null) {
                    s5bVar.d0(ep5.c(w, document), str2, null, "webp", this.e, 1);
                } else {
                    s5bVar.d0(ep5.b(document), str2, null, "webp", this.e, 1);
                }
            }
            if (str != null) {
                textView2.setText(uw3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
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
                            textView2.setText(uw3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        i4++;
                    }
                }
                String str4 = (String) iu6.d0(this.F).d0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(uw3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            s5bVar.setAlpha(this.n * this.I);
            if (this.M) {
                s5bVar.p0(this);
                return;
            } else {
                s5bVar.K0 = z3;
                s5bVar.p0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        s5bVar.setAlpha(this.n * this.I);
        if (this.M) {
        }
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.i5) {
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
        on8 on8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) on8Var.getLayoutParams();
        if (aec.h(this.F).p()) {
            int L = hm.L(16.0f);
            layoutParams.width = L;
            layoutParams.height = L;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = hm.L(8.0f);
            layoutParams.rightMargin = hm.L(8.0f);
            on8Var.setPadding(hm.L(1.0f), hm.L(1.0f), hm.L(1.0f), hm.L(1.0f));
        } else {
            int L2 = hm.L(24.0f);
            layoutParams.width = L2;
            layoutParams.height = L2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = hm.L(8.0f);
            on8Var.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
        }
        on8Var.setLocked(!aec.h(r4).p());
        hm.T3(on8Var, this.J, 0.9f, true, z);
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

    public o67 getSendAnimationData() {
        s5b s5bVar = this.a;
        if (!s5bVar.E()) {
            return null;
        }
        o67 o67Var = new o67();
        getLocationInWindow(new int[2]);
        o67Var.a = s5bVar.r() + r2[0];
        o67Var.b = s5bVar.s() + r2[1];
        o67Var.c = s5bVar.N0;
        return o67Var;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public caa getStickerPath() {
        caa caaVar = this.d;
        if (caaVar == null || !caaVar.c) {
            return null;
        }
        return caaVar;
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
        s5b s5bVar = this.a;
        if (z) {
            s5bVar.K0 = true;
            s5bVar.p0((View) getParent());
        } else {
            s5bVar.p0(this);
        }
        s5bVar.I();
        op7.f(this.F).b(this, op7.i5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        op7.f(this.F).n(this, op7.i5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = nd6.M0(2131753897, null);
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
                        textView.setText(uw3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = ow6.o(documentAttribute.alt, " ", M0, new StringBuilder());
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

    public void setSticker(caa caaVar) {
        String str = caaVar.b;
        d(null, caaVar, null, str, str != null, false);
    }
}
