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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class pkb extends FrameLayout implements r18, cn9 {
    public static final AccelerateInterpolator R = new AccelerateInterpolator(0.5f);
    public boolean H;
    public final int I;
    public final boolean J;
    public boolean K;
    public final float L;
    public boolean M;
    public final ImageView N;
    public int O;
    public boolean P;
    public final f6c Q;
    public final okb a;
    public final r09 b;
    public TLRPC.Document c;
    public goa d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public pkb(f6c f6cVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.I = ztc.w0;
        this.L = 1.0f;
        this.Q = f6cVar;
        this.J = z;
        okb okbVar = new okb(this, f6cVar);
        this.a = okbVar;
        okbVar.V0 = true;
        okbVar.C1 = true;
        okbVar.l0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(j6c.v0(null, j6c.xi, false));
        r09 r09Var = new r09(1, null, context);
        this.b = r09Var;
        r09Var.setImageReceiver(okbVar);
        r09Var.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        r09Var.setImageReceiver(okbVar);
        addView(r09Var, zdf.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(cm.M(2.0f), cm.M(2.0f), cm.M(2.0f), cm.M(2.0f));
        int M = cm.M(12.0f);
        int i = j6c.k5;
        ShapeDrawable Y = j6c.Y(M, j6c.u0(i, f6cVar));
        i7c M2 = m7c.M(i);
        imageView.setBackground(Y);
        m7c.j(imageView, Y, M2, null, f6cVar);
        imageView.setAlpha(0.0f);
        addView(imageView, zdf.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.N;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(i83.f).start();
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
        float f = this.L;
        okb okbVar = this.a;
        if (!z) {
            boolean z2 = this.w;
            float f2 = this.x;
            if (!z2) {
            }
            int min = Math.min(cm.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
            float measuredWidth = getMeasuredWidth() >> 1;
            float f3 = min;
            float f4 = f3 / 2.0f;
            float measuredHeight = getMeasuredHeight() >> 1;
            okbVar.h0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            okbVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                okbVar.g(canvas);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            okbVar.g(canvas);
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
            float interpolation = (R.getInterpolation(j2 / 150.0f) * 0.5f) + 0.5f;
            this.n = interpolation;
            if (interpolation >= 1.0f) {
                this.r = false;
                this.n = 1.0f;
                interpolation = 1.0f;
            }
            okbVar.setAlpha(interpolation * f);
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
        int min2 = Math.min(cm.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
        float measuredWidth2 = getMeasuredWidth() >> 1;
        float f32 = min2;
        float f42 = f32 / 2.0f;
        float measuredHeight2 = getMeasuredHeight() >> 1;
        okbVar.h0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        okbVar.setAlpha(this.n * f);
        if (this.x != 1.0f) {
        }
    }

    public final void c(boolean z) {
        ImageView imageView = this.N;
        if (!z) {
            imageView.setAlpha(1.0f);
            imageView.setScaleX(1.0f);
            imageView.setScaleY(1.0f);
        } else {
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.4f);
            imageView.setScaleY(0.4f);
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(i83.f).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(TLRPC.Document document, goa goaVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.K = ug7.b4(document);
        this.P = false;
        okb okbVar = this.a;
        okbVar.r1 = null;
        this.O = 0;
        int M = cm.M(12.0f);
        int i3 = j6c.k5;
        m7c.B(this.N, j6c.Y(M, j6c.v0(null, i3, false)), m7c.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.K) {
            int v0 = j6c.v0(null, j6c.X5, false);
            r09 r09Var = this.b;
            r09Var.setColor(v0);
            r09Var.L = true;
            r09Var.M = false;
            r09Var.invalidate();
        }
        TextView textView2 = this.h;
        if (goaVar != null) {
            this.d = goaVar;
            if (goaVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                okbVar.Y(qy5.g(goaVar.a), "80_80", null, null, av3.b(j6c.c5), 0L, goaVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                okbVar.Y(null, null, null, null, av3.b(j6c.c5), 0L, goaVar.e ? "tgs" : null, 0, 1);
            }
            if (str != null) {
                TextView textView3 = textView;
                textView3.setText(m14.m(str, textView.getPaint().getFontMetricsInt(), false, iArr, 0));
                textView3.setVisibility(0);
            } else {
                textView.setVisibility(i2);
            }
        } else if (document != null) {
            this.c = document;
            this.e = obj;
            TLRPC.PhotoSize x = kj4.x(document.thumbs, 90, false, null, false);
            boolean z5 = this.J;
            if (z5) {
                i = j6c.W6;
                f = 0.2f;
            } else {
                i = j6c.U6;
                f = 1.0f;
            }
            f6c f6cVar = this.Q;
            oyb f2 = av3.f(document, i, f, f6cVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (ug7.G4(document)) {
                okbVar.r1 = j6c.l0(f6cVar);
            }
            if (ug7.p(document)) {
                if (z5) {
                    z4 = true;
                    this.P = true;
                } else {
                    z4 = true;
                }
                if (f2 != null) {
                    okbVar.X(qy5.b(document), str2, qy5.c(x, document), null, null, null, f2, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (x != null) {
                    z3 = z4;
                    okbVar.a0(qy5.b(document), str2, qy5.c(x, document), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    okbVar.c0(qy5.b(document), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (f2 != null) {
                    if (x != null) {
                        okbVar.c0(qy5.c(x, document), str2, f2, "webp", this.e, 1);
                    } else {
                        okbVar.c0(qy5.b(document), str2, f2, "webp", this.e, 1);
                    }
                } else if (x != null) {
                    okbVar.c0(qy5.c(x, document), str2, null, "webp", this.e, 1);
                } else {
                    okbVar.c0(qy5.b(document), str2, null, "webp", this.e, 1);
                }
            }
            if (str != null) {
                textView2.setText(m14.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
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
                            textView2.setText(m14.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        i4++;
                    }
                }
                String str4 = (String) l47.d0(this.I).g0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(m14.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            okbVar.setAlpha(this.n * this.L);
            if (this.P) {
                okbVar.o0(this);
                return;
            } else {
                okbVar.N0 = z3;
                okbVar.o0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        okbVar.setAlpha(this.n * this.L);
        if (this.P) {
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.k5) {
            e(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!this.P) {
            b(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    public final void e(boolean z) {
        if (this.K) {
            this.M = true;
        } else {
            this.M = false;
        }
        r09 r09Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r09Var.getLayoutParams();
        if (ztc.h(this.I).p()) {
            int M = cm.M(16.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = cm.M(8.0f);
            layoutParams.rightMargin = cm.M(8.0f);
            r09Var.setPadding(cm.M(1.0f), cm.M(1.0f), cm.M(1.0f), cm.M(1.0f));
        } else {
            int M2 = cm.M(24.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = cm.M(8.0f);
            r09Var.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        }
        r09Var.setLocked(!ztc.h(r4).p());
        cm.W3(r09Var, this.M, 0.9f, true, z);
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

    public qg7 getSendAnimationData() {
        okb okbVar = this.a;
        if (!okbVar.D()) {
            return null;
        }
        qg7 qg7Var = new qg7();
        getLocationInWindow(new int[2]);
        qg7Var.a = okbVar.q() + r2[0];
        qg7Var.b = okbVar.r() + r2[1];
        qg7Var.c = okbVar.Q0;
        return qg7Var;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public goa getStickerPath() {
        goa goaVar = this.d;
        if (goaVar == null || !goaVar.c) {
            return null;
        }
        return goaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.P && getParent() != null) {
            ((View) getParent()).invalidate();
        }
        this.h.invalidate();
        super.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = this.P;
        okb okbVar = this.a;
        if (z) {
            okbVar.N0 = true;
            okbVar.o0((View) getParent());
        } else {
            okbVar.o0(this);
        }
        okbVar.H();
        v18.f(this.I).b(this, v18.k5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        v18.f(this.I).n(this, v18.k5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = on6.M0(2131753921, null);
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
                        textView.setText(m14.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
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
        this.H = z;
    }

    public void setScaled(boolean z) {
        this.w = z;
        this.s = System.currentTimeMillis();
        invalidate();
    }

    public void setSticker(goa goaVar) {
        String str = goaVar.b;
        d(null, goaVar, null, str, str != null, false);
    }
}
