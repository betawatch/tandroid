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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class s6b extends FrameLayout implements hq7, sa9 {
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
    public final trb N;
    public final r6b a;
    public final no8 b;
    public TLRPC.Document c;
    public dba d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public s6b(trb trbVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.F = wec.t0;
        this.I = 1.0f;
        this.N = trbVar;
        this.G = z;
        r6b r6bVar = new r6b(this, trbVar);
        this.a = r6bVar;
        r6bVar.S0 = true;
        r6bVar.A1 = true;
        r6bVar.m0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(xrb.w0(null, xrb.Fi, false));
        no8 no8Var = new no8(1, null, context);
        this.b = no8Var;
        no8Var.setImageReceiver(r6bVar);
        no8Var.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        no8Var.setImageReceiver(r6bVar);
        addView(no8Var, rwe.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(hl.M(2.0f), hl.M(2.0f), hl.M(2.0f), hl.M(2.0f));
        int M = hl.M(12.0f);
        int i = xrb.q5;
        ShapeDrawable b0 = xrb.b0(M, xrb.v0(i, trbVar));
        rsb M2 = vsb.M(i);
        imageView.setBackground(b0);
        vsb.j(imageView, b0, M2, null, trbVar);
        imageView.setAlpha(0.0f);
        addView(imageView, rwe.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(v43.f).start();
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
        r6b r6bVar = this.a;
        if (!z) {
            boolean z2 = this.w;
            float f2 = this.x;
            if (!z2) {
            }
            int min = Math.min(hl.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
            float measuredWidth = getMeasuredWidth() >> 1;
            float f3 = min;
            float f4 = f3 / 2.0f;
            float measuredHeight = getMeasuredHeight() >> 1;
            r6bVar.i0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            r6bVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                r6bVar.h(canvas, null);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            r6bVar.h(canvas, null);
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
            r6bVar.setAlpha(interpolation * f);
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
        int min2 = Math.min(hl.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
        float measuredWidth2 = getMeasuredWidth() >> 1;
        float f32 = min2;
        float f42 = f32 / 2.0f;
        float measuredHeight2 = getMeasuredHeight() >> 1;
        r6bVar.i0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        r6bVar.setAlpha(this.n * f);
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
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(v43.f).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(TLRPC.Document document, dba dbaVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.H = a77.W3(document);
        this.M = false;
        r6b r6bVar = this.a;
        r6bVar.p1 = null;
        this.L = 0;
        int M = hl.M(12.0f);
        int i3 = xrb.q5;
        vsb.B(this.K, xrb.b0(M, xrb.w0(null, i3, false)), vsb.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.H) {
            int w0 = xrb.w0(null, xrb.d6, false);
            no8 no8Var = this.b;
            no8Var.setColor(w0);
            no8Var.I = true;
            no8Var.J = false;
            no8Var.invalidate();
        }
        TextView textView2 = this.h;
        if (dbaVar != null) {
            this.d = dbaVar;
            if (dbaVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                r6bVar.Z(mp5.g(dbaVar.a), "80_80", null, null, yp3.b(xrb.i5), 0L, dbaVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                r6bVar.Z(null, null, null, null, yp3.b(xrb.i5), 0L, dbaVar.e ? "tgs" : null, 0, 1);
            }
            if (str != null) {
                TextView textView3 = textView;
                textView3.setText(bw3.m(str, textView.getPaint().getFontMetricsInt(), false, iArr, 0));
                textView3.setVisibility(0);
            } else {
                textView.setVisibility(i2);
            }
        } else if (document != null) {
            this.c = document;
            this.e = obj;
            TLRPC.PhotoSize x = zc4.x(document.thumbs, 90, false, null, false);
            boolean z5 = this.G;
            if (z5) {
                i = xrb.c7;
                f = 0.2f;
            } else {
                i = xrb.a7;
                f = 1.0f;
            }
            trb trbVar = this.N;
            dkb f2 = yp3.f(document, i, f, trbVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (a77.B4(document)) {
                r6bVar.p1 = xrb.n0(trbVar);
            }
            if (a77.p(document)) {
                if (z5) {
                    z4 = true;
                    this.M = true;
                } else {
                    z4 = true;
                }
                if (f2 != null) {
                    r6bVar.Y(mp5.b(document), str2, mp5.c(x, document), null, null, null, f2, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (x != null) {
                    z3 = z4;
                    r6bVar.b0(mp5.b(document), str2, mp5.c(x, document), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    r6bVar.d0(mp5.b(document), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (f2 != null) {
                    if (x != null) {
                        r6bVar.d0(mp5.c(x, document), str2, f2, "webp", this.e, 1);
                    } else {
                        r6bVar.d0(mp5.b(document), str2, f2, "webp", this.e, 1);
                    }
                } else if (x != null) {
                    r6bVar.d0(mp5.c(x, document), str2, null, "webp", this.e, 1);
                } else {
                    r6bVar.d0(mp5.b(document), str2, null, "webp", this.e, 1);
                }
            }
            if (str != null) {
                textView2.setText(bw3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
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
                            textView2.setText(bw3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        i4++;
                    }
                }
                String str4 = (String) qu6.d0(this.F).d0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(bw3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            r6bVar.setAlpha(this.n * this.I);
            if (this.M) {
                r6bVar.p0(this);
                return;
            } else {
                r6bVar.K0 = z3;
                r6bVar.p0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        r6bVar.setAlpha(this.n * this.I);
        if (this.M) {
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.i5) {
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
        no8 no8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) no8Var.getLayoutParams();
        if (wec.h(this.F).p()) {
            int M = hl.M(16.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = hl.M(8.0f);
            layoutParams.rightMargin = hl.M(8.0f);
            no8Var.setPadding(hl.M(1.0f), hl.M(1.0f), hl.M(1.0f), hl.M(1.0f));
        } else {
            int M2 = hl.M(24.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = hl.M(8.0f);
            no8Var.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        }
        no8Var.setLocked(!wec.h(r4).p());
        hl.U3(no8Var, this.J, 0.9f, true, z);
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

    public w67 getSendAnimationData() {
        r6b r6bVar = this.a;
        if (!r6bVar.E()) {
            return null;
        }
        w67 w67Var = new w67();
        getLocationInWindow(new int[2]);
        w67Var.a = r6bVar.r() + r2[0];
        w67Var.b = r6bVar.s() + r2[1];
        w67Var.c = r6bVar.N0;
        return w67Var;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public dba getStickerPath() {
        dba dbaVar = this.d;
        if (dbaVar == null || !dbaVar.c) {
            return null;
        }
        return dbaVar;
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
        r6b r6bVar = this.a;
        if (z) {
            r6bVar.K0 = true;
            r6bVar.p0((View) getParent());
        } else {
            r6bVar.p0(this);
        }
        r6bVar.I();
        lq7.f(this.F).b(this, lq7.i5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        lq7.f(this.F).n(this, lq7.i5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = xd6.M0(2131753921, null);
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
                        textView.setText(bw3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = uv6.p(documentAttribute.alt, " ", M0, new StringBuilder());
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

    public void setSticker(dba dbaVar) {
        String str = dbaVar.b;
        d(null, dbaVar, null, str, str != null, false);
    }
}
