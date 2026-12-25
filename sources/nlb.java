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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class nlb extends FrameLayout implements r28, vn9 {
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
    public final z6c Q;
    public final mlb a;
    public final f19 b;
    public TLRPC.Document c;
    public xoa d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public nlb(z6c z6cVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.I = yuc.w0;
        this.L = 1.0f;
        this.Q = z6cVar;
        this.J = z;
        mlb mlbVar = new mlb(this, z6cVar);
        this.a = mlbVar;
        mlbVar.V0 = true;
        mlbVar.C1 = true;
        mlbVar.l0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(d7c.v0(null, d7c.xi, false));
        f19 f19Var = new f19(1, null, context);
        this.b = f19Var;
        f19Var.setImageReceiver(mlbVar);
        f19Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        f19Var.setImageReceiver(mlbVar);
        addView(f19Var, eff.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
        int M = cn.M(12.0f);
        int i = d7c.k5;
        ShapeDrawable Z = d7c.Z(M, d7c.u0(i, z6cVar));
        b8c M2 = f8c.M(i);
        imageView.setBackground(Z);
        f8c.j(imageView, Z, M2, null, z6cVar);
        imageView.setAlpha(0.0f);
        addView(imageView, eff.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.N;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(k93.f).start();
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
        mlb mlbVar = this.a;
        if (!z) {
            boolean z2 = this.w;
            float f2 = this.x;
            if (!z2) {
            }
            int min = Math.min(cn.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
            float measuredWidth = getMeasuredWidth() >> 1;
            float f3 = min;
            float f4 = f3 / 2.0f;
            float measuredHeight = getMeasuredHeight() >> 1;
            mlbVar.h0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            mlbVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                mlbVar.g(canvas);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            mlbVar.g(canvas);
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
            mlbVar.setAlpha(interpolation * f);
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
        int min2 = Math.min(cn.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
        float measuredWidth2 = getMeasuredWidth() >> 1;
        float f32 = min2;
        float f42 = f32 / 2.0f;
        float measuredHeight2 = getMeasuredHeight() >> 1;
        mlbVar.h0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        mlbVar.setAlpha(this.n * f);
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
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(k93.f).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(TLRPC.Document document, xoa xoaVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.K = qh7.i4(document);
        this.P = false;
        mlb mlbVar = this.a;
        mlbVar.r1 = null;
        this.O = 0;
        int M = cn.M(12.0f);
        int i3 = d7c.k5;
        f8c.B(this.N, d7c.Z(M, d7c.v0(null, i3, false)), f8c.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.K) {
            int v0 = d7c.v0(null, d7c.X5, false);
            f19 f19Var = this.b;
            f19Var.setColor(v0);
            f19Var.L = true;
            f19Var.M = false;
            f19Var.invalidate();
        }
        TextView textView2 = this.h;
        if (xoaVar != null) {
            this.d = xoaVar;
            if (xoaVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                mlbVar.Y(tz5.g(xoaVar.a), "80_80", null, null, fw3.b(d7c.c5), 0L, xoaVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                mlbVar.Y(null, null, null, null, fw3.b(d7c.c5), 0L, xoaVar.e ? "tgs" : null, 0, 1);
            }
            if (str != null) {
                TextView textView3 = textView;
                textView3.setText(s24.m(str, textView.getPaint().getFontMetricsInt(), false, iArr, 0));
                textView3.setVisibility(0);
            } else {
                textView.setVisibility(i2);
            }
        } else if (document != null) {
            this.c = document;
            this.e = obj;
            TLRPC.PhotoSize y = mk4.y(document.thumbs, 90, false, null, false);
            boolean z5 = this.J;
            if (z5) {
                i = d7c.W6;
                f = 0.2f;
            } else {
                i = d7c.U6;
                f = 1.0f;
            }
            z6c z6cVar = this.Q;
            jzb f2 = fw3.f(document, i, f, z6cVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (qh7.N4(document)) {
                mlbVar.r1 = d7c.m0(z6cVar);
            }
            if (qh7.p(document)) {
                if (z5) {
                    z4 = true;
                    this.P = true;
                } else {
                    z4 = true;
                }
                if (f2 != null) {
                    mlbVar.X(tz5.b(document), str2, tz5.c(y, document), null, null, null, f2, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (y != null) {
                    z3 = z4;
                    mlbVar.a0(tz5.b(document), str2, tz5.c(y, document), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    mlbVar.c0(tz5.b(document), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (f2 != null) {
                    if (y != null) {
                        mlbVar.c0(tz5.c(y, document), str2, f2, "webp", this.e, 1);
                    } else {
                        mlbVar.c0(tz5.b(document), str2, f2, "webp", this.e, 1);
                    }
                } else if (y != null) {
                    mlbVar.c0(tz5.c(y, document), str2, null, "webp", this.e, 1);
                } else {
                    mlbVar.c0(tz5.b(document), str2, null, "webp", this.e, 1);
                }
            }
            if (str != null) {
                textView2.setText(s24.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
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
                            textView2.setText(s24.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        i4++;
                    }
                }
                String str4 = (String) i57.e0(this.I).g0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(s24.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            mlbVar.setAlpha(this.n * this.L);
            if (this.P) {
                mlbVar.o0(this);
                return;
            } else {
                mlbVar.N0 = z3;
                mlbVar.o0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        mlbVar.setAlpha(this.n * this.L);
        if (this.P) {
        }
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.o5) {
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
        f19 f19Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) f19Var.getLayoutParams();
        if (yuc.h(this.I).p()) {
            int M = cn.M(16.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = cn.M(8.0f);
            layoutParams.rightMargin = cn.M(8.0f);
            f19Var.setPadding(cn.M(1.0f), cn.M(1.0f), cn.M(1.0f), cn.M(1.0f));
        } else {
            int M2 = cn.M(24.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = cn.M(8.0f);
            f19Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        }
        f19Var.setLocked(!yuc.h(r4).p());
        cn.X3(f19Var, this.M, 0.9f, true, z);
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

    public mh7 getSendAnimationData() {
        mlb mlbVar = this.a;
        if (!mlbVar.D()) {
            return null;
        }
        mh7 mh7Var = new mh7();
        getLocationInWindow(new int[2]);
        mh7Var.a = mlbVar.q() + r2[0];
        mh7Var.b = mlbVar.r() + r2[1];
        mh7Var.c = mlbVar.Q0;
        return mh7Var;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public xoa getStickerPath() {
        xoa xoaVar = this.d;
        if (xoaVar == null || !xoaVar.c) {
            return null;
        }
        return xoaVar;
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
        mlb mlbVar = this.a;
        if (z) {
            mlbVar.N0 = true;
            mlbVar.o0((View) getParent());
        } else {
            mlbVar.o0(this);
        }
        mlbVar.H();
        v28.f(this.I).b(this, v28.o5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        v28.f(this.I).n(this, v28.o5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = uo6.M0(2131753889, null);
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
                        textView.setText(s24.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = jz6.p(documentAttribute.alt, " ", M0, new StringBuilder());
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

    public void setSticker(xoa xoaVar) {
        String str = xoaVar.b;
        d(null, xoaVar, null, str, str != null, false);
    }
}
