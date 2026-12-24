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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class reb extends FrameLayout implements tw7, ci9 {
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
    public final k0c N;
    public final qeb a;
    public final qv8 b;
    public TLRPC.Document c;
    public iia d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public reb(k0c k0cVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.F = znc.t0;
        this.I = 1.0f;
        this.N = k0cVar;
        this.G = z;
        qeb qebVar = new qeb(this, k0cVar);
        this.a = qebVar;
        qebVar.S0 = true;
        qebVar.z1 = true;
        qebVar.k0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(p0c.v0(null, p0c.xi, false));
        qv8 qv8Var = new qv8(1, null, context);
        this.b = qv8Var;
        qv8Var.setImageReceiver(qebVar);
        qv8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        qv8Var.setImageReceiver(qebVar);
        addView(qv8Var, n6f.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        int M = bm.M(12.0f);
        int i = p0c.k5;
        ShapeDrawable Z = p0c.Z(M, p0c.u0(i, k0cVar));
        n1c M2 = r1c.M(i);
        imageView.setBackground(Z);
        r1c.j(imageView, Z, M2, null, k0cVar);
        imageView.setAlpha(0.0f);
        addView(imageView, n6f.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(a73.f).start();
        } else {
            imageView.setAlpha(0.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, ViewGroup viewGroup) {
        boolean z = this.r;
        float f = this.I;
        qeb qebVar = this.a;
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
            qebVar.g0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            qebVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                qebVar.g(canvas);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            qebVar.g(canvas);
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
            qebVar.setAlpha(interpolation * f);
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
        qebVar.g0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        qebVar.setAlpha(this.n * f);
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
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(a73.f).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(TLRPC.Document document, iia iiaVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.H = fc7.g4(document);
        this.M = false;
        qeb qebVar = this.a;
        qebVar.o1 = null;
        this.L = 0;
        int M = bm.M(12.0f);
        int i3 = p0c.k5;
        r1c.B(this.K, p0c.Z(M, p0c.v0(null, i3, false)), r1c.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.H) {
            int v0 = p0c.v0(null, p0c.X5, false);
            qv8 qv8Var = this.b;
            qv8Var.setColor(v0);
            qv8Var.I = true;
            qv8Var.J = false;
            qv8Var.invalidate();
        }
        TextView textView2 = this.h;
        if (iiaVar != null) {
            this.d = iiaVar;
            if (iiaVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                qebVar.X(gu5.g(iiaVar.a), "80_80", null, null, os3.b(p0c.c5), 0L, iiaVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                qebVar.X(null, null, null, null, os3.b(p0c.c5), 0L, iiaVar.e ? "tgs" : null, 0, 1);
            }
            if (str != null) {
                TextView textView3 = textView;
                textView3.setText(sy3.m(str, textView.getPaint().getFontMetricsInt(), false, iArr, 0));
                textView3.setVisibility(0);
            } else {
                textView.setVisibility(i2);
            }
        } else if (document != null) {
            this.c = document;
            this.e = obj;
            TLRPC.PhotoSize y = uf4.y(document.thumbs, 90, false, null, false);
            boolean z5 = this.G;
            if (z5) {
                i = p0c.W6;
                f = 0.2f;
            } else {
                i = p0c.U6;
                f = 1.0f;
            }
            k0c k0cVar = this.N;
            tsb f2 = os3.f(document, i, f, k0cVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (fc7.L4(document)) {
                qebVar.o1 = p0c.m0(k0cVar);
            }
            if (fc7.p(document)) {
                if (z5) {
                    z4 = true;
                    this.M = true;
                } else {
                    z4 = true;
                }
                if (f2 != null) {
                    qebVar.W(gu5.b(document), str2, gu5.c(y, document), null, null, null, f2, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (y != null) {
                    z3 = z4;
                    qebVar.Z(gu5.b(document), str2, gu5.c(y, document), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    qebVar.b0(gu5.b(document), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (f2 != null) {
                    if (y != null) {
                        qebVar.b0(gu5.c(y, document), str2, f2, "webp", this.e, 1);
                    } else {
                        qebVar.b0(gu5.b(document), str2, f2, "webp", this.e, 1);
                    }
                } else if (y != null) {
                    qebVar.b0(gu5.c(y, document), str2, null, "webp", this.e, 1);
                } else {
                    qebVar.b0(gu5.b(document), str2, null, "webp", this.e, 1);
                }
            }
            if (str != null) {
                textView2.setText(sy3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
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
                            textView2.setText(sy3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        i4++;
                    }
                }
                String str4 = (String) uz6.e0(this.F).d0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(sy3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            qebVar.setAlpha(this.n * this.I);
            if (this.M) {
                qebVar.n0(this);
                return;
            } else {
                qebVar.K0 = z3;
                qebVar.n0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        qebVar.setAlpha(this.n * this.I);
        if (this.M) {
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.n5) {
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
        qv8 qv8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qv8Var.getLayoutParams();
        if (znc.h(this.F).p()) {
            int M = bm.M(16.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = bm.M(8.0f);
            layoutParams.rightMargin = bm.M(8.0f);
            qv8Var.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        } else {
            int M2 = bm.M(24.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = bm.M(8.0f);
            qv8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        }
        qv8Var.setLocked(!znc.h(r4).p());
        bm.X3(qv8Var, this.J, 0.9f, true, z);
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

    public bc7 getSendAnimationData() {
        qeb qebVar = this.a;
        if (!qebVar.D()) {
            return null;
        }
        bc7 bc7Var = new bc7();
        getLocationInWindow(new int[2]);
        bc7Var.a = qebVar.q() + r2[0];
        bc7Var.b = qebVar.r() + r2[1];
        bc7Var.c = qebVar.N0;
        return bc7Var;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public iia getStickerPath() {
        iia iiaVar = this.d;
        if (iiaVar == null || !iiaVar.c) {
            return null;
        }
        return iiaVar;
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
        qeb qebVar = this.a;
        if (z) {
            qebVar.K0 = true;
            qebVar.n0((View) getParent());
        } else {
            qebVar.n0(this);
        }
        qebVar.H();
        xw7.f(this.F).b(this, xw7.n5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        xw7.f(this.F).n(this, xw7.n5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = wi6.M0(2131753921, null);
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
                        textView.setText(sy3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = j47.o(documentAttribute.alt, " ", M0, new StringBuilder());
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

    public void setSticker(iia iiaVar) {
        String str = iiaVar.b;
        d(null, iiaVar, null, str, str != null, false);
    }
}
