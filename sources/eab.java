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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class eab extends FrameLayout implements nt7, ud9 {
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
    public final hvb N;
    public final dab a;
    public final rr8 b;
    public TLRPC.Document c;
    public dea d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public eab(hvb hvbVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.F = nic.t0;
        this.I = 1.0f;
        this.N = hvbVar;
        this.G = z;
        dab dabVar = new dab(this, hvbVar);
        this.a = dabVar;
        dabVar.S0 = true;
        dabVar.A1 = true;
        dabVar.m0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(lvb.w0(null, lvb.Fi, false));
        rr8 rr8Var = new rr8(1, null, context);
        this.b = rr8Var;
        rr8Var.setImageReceiver(dabVar);
        rr8Var.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        rr8Var.setImageReceiver(dabVar);
        addView(rr8Var, j0f.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(2.0f));
        int M = pl.M(12.0f);
        int i = lvb.q5;
        ShapeDrawable b0 = lvb.b0(M, lvb.v0(i, hvbVar));
        fwb M2 = jwb.M(i);
        imageView.setBackground(b0);
        jwb.j(imageView, b0, M2, null, hvbVar);
        imageView.setAlpha(0.0f);
        addView(imageView, j0f.e(-2, -2, 5));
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
        dab dabVar = this.a;
        if (!z) {
            boolean z2 = this.w;
            float f2 = this.x;
            if (!z2) {
            }
            int min = Math.min(pl.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
            float measuredWidth = getMeasuredWidth() >> 1;
            float f3 = min;
            float f4 = f3 / 2.0f;
            float measuredHeight = getMeasuredHeight() >> 1;
            dabVar.i0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            dabVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                dabVar.h(canvas, null);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            dabVar.h(canvas, null);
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
            dabVar.setAlpha(interpolation * f);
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
        int min2 = Math.min(pl.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
        float measuredWidth2 = getMeasuredWidth() >> 1;
        float f32 = min2;
        float f42 = f32 / 2.0f;
        float measuredHeight2 = getMeasuredHeight() >> 1;
        dabVar.i0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        dabVar.setAlpha(this.n * f);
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
    public final void d(TLRPC.Document document, dea deaVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.H = e97.X3(document);
        this.M = false;
        dab dabVar = this.a;
        dabVar.p1 = null;
        this.L = 0;
        int M = pl.M(12.0f);
        int i3 = lvb.q5;
        jwb.B(this.K, lvb.b0(M, lvb.w0(null, i3, false)), jwb.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.H) {
            int w0 = lvb.w0(null, lvb.d6, false);
            rr8 rr8Var = this.b;
            rr8Var.setColor(w0);
            rr8Var.I = true;
            rr8Var.J = false;
            rr8Var.invalidate();
        }
        TextView textView2 = this.h;
        if (deaVar != null) {
            this.d = deaVar;
            if (deaVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                dabVar.Z(lr5.g(deaVar.a), "80_80", null, null, nr3.b(lvb.i5), 0L, deaVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                dabVar.Z(null, null, null, null, nr3.b(lvb.i5), 0L, deaVar.e ? "tgs" : null, 0, 1);
            }
            if (str != null) {
                TextView textView3 = textView;
                textView3.setText(ux3.m(str, textView.getPaint().getFontMetricsInt(), false, iArr, 0));
                textView3.setVisibility(0);
            } else {
                textView.setVisibility(i2);
            }
        } else if (document != null) {
            this.c = document;
            this.e = obj;
            TLRPC.PhotoSize x = ze4.x(document.thumbs, 90, false, null, false);
            boolean z5 = this.G;
            if (z5) {
                i = lvb.c7;
                f = 0.2f;
            } else {
                i = lvb.a7;
                f = 1.0f;
            }
            hvb hvbVar = this.N;
            pnb f2 = nr3.f(document, i, f, hvbVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (e97.C4(document)) {
                dabVar.p1 = lvb.n0(hvbVar);
            }
            if (e97.p(document)) {
                if (z5) {
                    z4 = true;
                    this.M = true;
                } else {
                    z4 = true;
                }
                if (f2 != null) {
                    dabVar.Y(lr5.b(document), str2, lr5.c(x, document), null, null, null, f2, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (x != null) {
                    z3 = z4;
                    dabVar.b0(lr5.b(document), str2, lr5.c(x, document), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    dabVar.d0(lr5.b(document), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (f2 != null) {
                    if (x != null) {
                        dabVar.d0(lr5.c(x, document), str2, f2, "webp", this.e, 1);
                    } else {
                        dabVar.d0(lr5.b(document), str2, f2, "webp", this.e, 1);
                    }
                } else if (x != null) {
                    dabVar.d0(lr5.c(x, document), str2, null, "webp", this.e, 1);
                } else {
                    dabVar.d0(lr5.b(document), str2, null, "webp", this.e, 1);
                }
            }
            if (str != null) {
                textView2.setText(ux3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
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
                            textView2.setText(ux3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        i4++;
                    }
                }
                String str4 = (String) sw6.d0(this.F).d0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(ux3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            dabVar.setAlpha(this.n * this.I);
            if (this.M) {
                dabVar.p0(this);
                return;
            } else {
                dabVar.K0 = z3;
                dabVar.p0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        dabVar.setAlpha(this.n * this.I);
        if (this.M) {
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.k5) {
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
        rr8 rr8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) rr8Var.getLayoutParams();
        if (nic.h(this.F).p()) {
            int M = pl.M(16.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = pl.M(8.0f);
            layoutParams.rightMargin = pl.M(8.0f);
            rr8Var.setPadding(pl.M(1.0f), pl.M(1.0f), pl.M(1.0f), pl.M(1.0f));
        } else {
            int M2 = pl.M(24.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = pl.M(8.0f);
            rr8Var.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        }
        rr8Var.setLocked(!nic.h(r4).p());
        pl.V3(rr8Var, this.J, 0.9f, true, z);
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

    public a97 getSendAnimationData() {
        dab dabVar = this.a;
        if (!dabVar.E()) {
            return null;
        }
        a97 a97Var = new a97();
        getLocationInWindow(new int[2]);
        a97Var.a = dabVar.r() + r2[0];
        a97Var.b = dabVar.s() + r2[1];
        a97Var.c = dabVar.N0;
        return a97Var;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public dea getStickerPath() {
        dea deaVar = this.d;
        if (deaVar == null || !deaVar.c) {
            return null;
        }
        return deaVar;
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
        dab dabVar = this.a;
        if (z) {
            dabVar.K0 = true;
            dabVar.p0((View) getParent());
        } else {
            dabVar.p0(this);
        }
        dabVar.I();
        rt7.f(this.F).b(this, rt7.k5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        rt7.f(this.F).n(this, rt7.k5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = ag6.M0(2131753921, null);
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
                        textView.setText(ux3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = wx6.p(documentAttribute.alt, " ", M0, new StringBuilder());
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

    public void setSticker(dea deaVar) {
        String str = deaVar.b;
        d(null, deaVar, null, str, str != null, false);
    }
}
