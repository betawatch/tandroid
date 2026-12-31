package org.telegram.ui;

import android.app.Activity;
import android.graphics.Canvas;
import android.os.Looper;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.webkit.CookieManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class h extends FrameLayout implements zse {
    public final g a;
    public final n7g b;
    public gx c;
    public gx d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public pkc w;
    public final iy x;
    public final /* synthetic */ l y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar, Activity activity, iy iyVar) {
        super(activity);
        this.y = lVar;
        this.x = iyVar;
        byte b = 0;
        setWillNotDraw(false);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.b = null;
            this.a = null;
            return;
        }
        n7g n7gVar = new n7g(activity, false, new yv(this));
        this.b = n7gVar;
        addView(n7gVar);
        lVar.R.add(this);
        g gVar = new g(this, activity);
        this.a = gVar;
        gVar.getSettings().setJavaScriptEnabled(true);
        gVar.getSettings().setDomStorageEnabled(true);
        gVar.getSettings().setAllowContentAccess(true);
        gVar.getSettings().setMediaPlaybackRequiresUserGesture(false);
        gVar.addJavascriptInterface(new ArticleViewer$BlockEmbedCell$TelegramWebviewProxy(this), "TelegramWebviewProxy");
        gVar.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(gVar, true);
        gVar.setWebChromeClient(new zv(this, b));
        gVar.setWebViewClient(new aw(this, b));
        addView(gVar);
    }

    public final void a(boolean z) {
        g gVar = this.a;
        if (gVar != null) {
            try {
                gVar.stopLoading();
                gVar.loadUrl("about:blank");
                if (z) {
                    gVar.destroy();
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        this.w = null;
        n7g n7gVar = this.b;
        if (n7gVar != null) {
            n7gVar.b();
        }
    }

    @Override // zse
    public final void f(ArrayList arrayList) {
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            arrayList.add(gxVar2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.k(this);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            gxVar2.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.y.Z) {
            this.w = null;
        }
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.h(this);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            gxVar2.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.w != null) {
            gx gxVar = this.c;
            l lVar = this.y;
            int i = 0;
            if (gxVar != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                l.s(lVar, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.e, this.f + this.h);
                l.s(lVar, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(rf6.M0(2131754863, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        if (this.d != null) {
            sb.append(", ");
            sb.append(this.d.d.getText());
        }
        accessibilityNodeInfo.setText(sb);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        g gVar = this.a;
        if (gVar != null) {
            int i5 = this.n;
            gVar.layout(i5, 0, gVar.getMeasuredWidth() + i5, gVar.getMeasuredHeight());
        }
        n7g n7gVar = this.b;
        if (n7gVar == null || n7gVar.getParent() != this) {
            return;
        }
        int i6 = this.n;
        n7gVar.layout(i6, 0, n7gVar.getMeasuredWidth() + i6, n7gVar.getMeasuredHeight());
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x013a  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        h hVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int M;
        gx gxVar;
        int size = View.MeasureSpec.getSize(i);
        pkc pkcVar = this.w;
        if (pkcVar != null) {
            if (pkcVar.level > 0) {
                int M2 = pm.M(18.0f) + pm.M(r15 * 14);
                this.n = M2;
                this.e = M2;
                i4 = qp8.C(18.0f, M2, size);
                i5 = i4;
            } else {
                this.n = 0;
                this.e = pm.M(18.0f);
                int M3 = size - pm.M(36.0f);
                if (this.w.full_width) {
                    i4 = size;
                } else {
                    i4 = size - pm.M(36.0f);
                    this.n = pm.M(18.0f) + this.n;
                }
                i5 = M3;
            }
            pkc pkcVar2 = this.w;
            int i7 = pkcVar2.w;
            float f = i7 == 0 ? 1.0f : size / i7;
            int i8 = this.r;
            if (i8 != 0) {
                i6 = pm.M(i8);
            } else {
                float f2 = pkcVar2.h;
                if (i7 == 0) {
                    f2 = pm.M(f2);
                }
                i6 = (int) (f2 * f);
            }
            if (i6 == 0) {
                i6 = pm.M(10.0f);
            }
            int i9 = i6;
            g gVar = this.a;
            if (gVar != null) {
                gVar.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i9, TLObject.FLAG_30));
            }
            n7g n7gVar = this.b;
            if (n7gVar != null && n7gVar.getParent() == this) {
                n7gVar.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(10.0f) + i9, TLObject.FLAG_30));
            }
            int M4 = pm.M(8.0f) + i9;
            this.f = M4;
            pkc pkcVar3 = this.w;
            urc urcVar = pkcVar3.caption.text;
            HashSet hashSet = l.g1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            l lVar = this.y;
            hVar = this;
            gx n = l.n(lVar, hVar, null, urcVar, i5, M4, pkcVar3, alignment, 0, this.x);
            hVar.c = n;
            if (n != null) {
                int height = hVar.c.d.getHeight() + pm.M(4.0f);
                hVar.h = height;
                i9 = dd8.v(4.0f, height, i9);
            } else {
                hVar.h = 0;
            }
            pkc pkcVar4 = hVar.w;
            urc urcVar2 = pkcVar4.caption.credit;
            if (hVar.x.K) {
                alignment = o3b.a();
            }
            gx n2 = l.n(lVar, hVar, null, urcVar2, i5, 0, pkcVar4, alignment, 0, hVar.x);
            hVar.d = n2;
            if (n2 != null) {
                i9 += hVar.d.d.getHeight() + pm.M(4.0f);
                gx gxVar2 = hVar.d;
                gxVar2.s = hVar.e;
                gxVar2.w = hVar.h;
            }
            i3 = pm.M(5.0f) + i9;
            pkc pkcVar5 = hVar.w;
            int i10 = pkcVar5.level;
            if (i10 <= 0 || pkcVar5.bottom) {
                if (i10 == 0 && hVar.c != null) {
                    M = pm.M(8.0f);
                }
                gxVar = hVar.c;
                if (gxVar != null) {
                    gxVar.s = hVar.e;
                    gxVar.w = hVar.f;
                }
            } else {
                M = pm.M(8.0f);
            }
            i3 += M;
            gxVar = hVar.c;
            if (gxVar != null) {
            }
        } else {
            hVar = this;
            i3 = 1;
        }
        hVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        gx gxVar = this.c;
        int i = this.e;
        int i2 = this.f;
        l lVar = this.y;
        if (l.i(lVar, this.x, motionEvent, this, gxVar, i, i2)) {
            return true;
        }
        return l.i(lVar, this.x, motionEvent, this, this.d, this.e, this.f + this.h) || super.onTouchEvent(motionEvent);
    }
}
