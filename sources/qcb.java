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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class qcb extends FrameLayout implements ax7, dh9 {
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
    public final ule Q;
    public final pcb a;
    public final iv8 b;
    public TLRPC.Document c;
    public hha d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public qcb(ule uleVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.I = t9f.w0;
        this.L = 1.0f;
        this.Q = uleVar;
        this.J = z;
        pcb pcbVar = new pcb(this, uleVar);
        this.a = pcbVar;
        pcbVar.V0 = true;
        pcbVar.C1 = true;
        pcbVar.k0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(yle.v0(null, yle.xi, false));
        iv8 iv8Var = new iv8(1, null, context);
        this.b = iv8Var;
        iv8Var.setImageReceiver(pcbVar);
        iv8Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        iv8Var.setImageReceiver(pcbVar);
        addView(iv8Var, euh.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
        int M = nm.M(12.0f);
        int i = yle.k5;
        ShapeDrawable Z = yle.Z(M, yle.u0(i, uleVar));
        wme M2 = ane.M(i);
        imageView.setBackground(Z);
        ane.j(imageView, Z, M2, null, uleVar);
        imageView.setAlpha(0.0f);
        addView(imageView, euh.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.N;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(i63.f).start();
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
        pcb pcbVar = this.a;
        if (!z) {
            boolean z2 = this.w;
            float f2 = this.x;
            if (!z2) {
            }
            int min = Math.min(nm.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
            float measuredWidth = getMeasuredWidth() >> 1;
            float f3 = min;
            float f4 = f3 / 2.0f;
            float measuredHeight = getMeasuredHeight() >> 1;
            pcbVar.g0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            pcbVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                pcbVar.g(canvas);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            pcbVar.g(canvas);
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
            pcbVar.setAlpha(interpolation * f);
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
        int min2 = Math.min(nm.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
        float measuredWidth2 = getMeasuredWidth() >> 1;
        float f32 = min2;
        float f42 = f32 / 2.0f;
        float measuredHeight2 = getMeasuredHeight() >> 1;
        pcbVar.g0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        pcbVar.setAlpha(this.n * f);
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
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(i63.f).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(TLRPC.Document document, hha hhaVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.K = dc7.k4(document);
        this.P = false;
        pcb pcbVar = this.a;
        pcbVar.r1 = null;
        this.O = 0;
        int M = nm.M(12.0f);
        int i3 = yle.k5;
        ane.B(this.N, yle.Z(M, yle.v0(null, i3, false)), ane.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.K) {
            int v0 = yle.v0(null, yle.X5, false);
            iv8 iv8Var = this.b;
            iv8Var.setColor(v0);
            iv8Var.L = true;
            iv8Var.M = false;
            iv8Var.invalidate();
        }
        TextView textView2 = this.h;
        if (hhaVar != null) {
            this.d = hhaVar;
            if (hhaVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                pcbVar.X(au5.g(hhaVar.a), "80_80", null, null, bt3.b(yle.c5), 0L, hhaVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                pcbVar.X(null, null, null, null, bt3.b(yle.c5), 0L, hhaVar.e ? "tgs" : null, 0, 1);
            }
            if (str != null) {
                TextView textView3 = textView;
                textView3.setText(oz3.m(str, textView.getPaint().getFontMetricsInt(), false, iArr, 0));
                textView3.setVisibility(0);
            } else {
                textView.setVisibility(i2);
            }
        } else if (document != null) {
            this.c = document;
            this.e = obj;
            TLRPC.PhotoSize y = pg4.y(document.thumbs, 90, false, null, false);
            boolean z5 = this.J;
            if (z5) {
                i = yle.W6;
                f = 0.2f;
            } else {
                i = yle.U6;
                f = 1.0f;
            }
            ule uleVar = this.Q;
            tqb f2 = bt3.f(document, i, f, uleVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (dc7.P4(document)) {
                pcbVar.r1 = yle.m0(uleVar);
            }
            if (dc7.p(document)) {
                if (z5) {
                    z4 = true;
                    this.P = true;
                } else {
                    z4 = true;
                }
                if (f2 != null) {
                    pcbVar.W(au5.b(document), str2, au5.c(y, document), null, null, null, f2, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (y != null) {
                    z3 = z4;
                    pcbVar.Z(au5.b(document), str2, au5.c(y, document), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    pcbVar.b0(au5.b(document), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (f2 != null) {
                    if (y != null) {
                        pcbVar.b0(au5.c(y, document), str2, f2, "webp", this.e, 1);
                    } else {
                        pcbVar.b0(au5.b(document), str2, f2, "webp", this.e, 1);
                    }
                } else if (y != null) {
                    pcbVar.b0(au5.c(y, document), str2, null, "webp", this.e, 1);
                } else {
                    pcbVar.b0(au5.b(document), str2, null, "webp", this.e, 1);
                }
            }
            if (str != null) {
                textView2.setText(oz3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else if (z) {
                int i4 = 0;
                while (true) {
                    if (i4 >= document.attributes.size()) {
                        break;
                    }
                    u0c u0cVar = document.attributes.get(i4);
                    if (u0cVar instanceof a1c) {
                        String str3 = u0cVar.alt;
                        if (str3 != null && str3.length() > 0) {
                            textView2.setText(oz3.m(u0cVar.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        i4++;
                    }
                }
                String str4 = (String) zz6.e0(this.I).g0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(oz3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            pcbVar.setAlpha(this.n * this.L);
            if (this.P) {
                pcbVar.n0(this);
                return;
            } else {
                pcbVar.N0 = z3;
                pcbVar.n0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        pcbVar.setAlpha(this.n * this.L);
        if (this.P) {
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.o5) {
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
        iv8 iv8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) iv8Var.getLayoutParams();
        if (t9f.h(this.I).p()) {
            int M = nm.M(16.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = nm.M(8.0f);
            layoutParams.rightMargin = nm.M(8.0f);
            iv8Var.setPadding(nm.M(1.0f), nm.M(1.0f), nm.M(1.0f), nm.M(1.0f));
        } else {
            int M2 = nm.M(24.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = nm.M(8.0f);
            iv8Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        }
        iv8Var.setLocked(!t9f.h(r4).p());
        nm.Y3(iv8Var, this.M, 0.9f, true, z);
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

    public yb7 getSendAnimationData() {
        pcb pcbVar = this.a;
        if (!pcbVar.D()) {
            return null;
        }
        yb7 yb7Var = new yb7();
        getLocationInWindow(new int[2]);
        yb7Var.a = pcbVar.q() + r2[0];
        yb7Var.b = pcbVar.r() + r2[1];
        yb7Var.c = pcbVar.Q0;
        return yb7Var;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public hha getStickerPath() {
        hha hhaVar = this.d;
        if (hhaVar == null || !hhaVar.c) {
            return null;
        }
        return hhaVar;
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
        pcb pcbVar = this.a;
        if (z) {
            pcbVar.N0 = true;
            pcbVar.n0((View) getParent());
        } else {
            pcbVar.n0(this);
        }
        pcbVar.H();
        ex7.f(this.I).b(this, ex7.o5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        ex7.f(this.I).n(this, ex7.o5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = fj6.M0(2131753889, null);
        if (this.c != null) {
            int i = 0;
            while (true) {
                if (i >= this.c.attributes.size()) {
                    break;
                }
                u0c u0cVar = this.c.attributes.get(i);
                if (u0cVar instanceof a1c) {
                    String str = u0cVar.alt;
                    if (str != null && str.length() > 0) {
                        String str2 = u0cVar.alt;
                        TextView textView = this.h;
                        textView.setText(oz3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = zt6.q(u0cVar.alt, " ", M0, new StringBuilder());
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

    public void setSticker(hha hhaVar) {
        String str = hhaVar.b;
        d(null, hhaVar, null, str, str != null, false);
    }
}
