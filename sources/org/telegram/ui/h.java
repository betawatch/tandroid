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
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h extends FrameLayout implements xje {
    public final g a;
    public final vzf b;
    public kx c;
    public kx d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public TL_iv.pageBlockEmbed w;
    public final my x;
    public final /* synthetic */ l y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar, Activity activity, my myVar) {
        super(activity);
        this.y = lVar;
        this.x = myVar;
        byte b = 0;
        setWillNotDraw(false);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.b = null;
            this.a = null;
            return;
        }
        vzf vzfVar = new vzf(activity, false, new zv(this));
        this.b = vzfVar;
        addView(vzfVar);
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
        gVar.setWebChromeClient(new aw(this, b));
        gVar.setWebViewClient(new bw(this, b));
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
                ug4.g(e, true);
            }
        }
        this.w = null;
        vzf vzfVar = this.b;
        if (vzfVar != null) {
            vzfVar.b();
        }
    }

    @Override // xje
    public final void h(ArrayList arrayList) {
        kx kxVar = this.c;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            arrayList.add(kxVar2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.k(this);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            kxVar2.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.y.Z) {
            this.w = null;
        }
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.h(this);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            kxVar2.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.w != null) {
            kx kxVar = this.c;
            l lVar = this.y;
            int i = 0;
            if (kxVar != null) {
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
        StringBuilder sb = new StringBuilder(fj6.M0(2131754863, null));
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
        vzf vzfVar = this.b;
        if (vzfVar == null || vzfVar.getParent() != this) {
            return;
        }
        int i6 = this.n;
        vzfVar.layout(i6, 0, vzfVar.getMeasuredWidth() + i6, vzfVar.getMeasuredHeight());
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
        kx kxVar;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockEmbed pageblockembed = this.w;
        if (pageblockembed != null) {
            if (pageblockembed.level > 0) {
                int M2 = nm.M(18.0f) + nm.M(r15 * 14);
                this.n = M2;
                this.e = M2;
                i4 = nu8.C(18.0f, M2, size);
                i5 = i4;
            } else {
                this.n = 0;
                this.e = nm.M(18.0f);
                int M3 = size - nm.M(36.0f);
                if (this.w.full_width) {
                    i4 = size;
                } else {
                    i4 = size - nm.M(36.0f);
                    this.n = nm.M(18.0f) + this.n;
                }
                i5 = M3;
            }
            TL_iv.pageBlockEmbed pageblockembed2 = this.w;
            int i7 = pageblockembed2.w;
            float f = i7 == 0 ? 1.0f : size / i7;
            int i8 = this.r;
            if (i8 != 0) {
                i6 = nm.M(i8);
            } else {
                float f2 = pageblockembed2.h;
                if (i7 == 0) {
                    f2 = nm.M(f2);
                }
                i6 = (int) (f2 * f);
            }
            if (i6 == 0) {
                i6 = nm.M(10.0f);
            }
            int i9 = i6;
            g gVar = this.a;
            if (gVar != null) {
                gVar.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i9, TLObject.FLAG_30));
            }
            vzf vzfVar = this.b;
            if (vzfVar != null && vzfVar.getParent() == this) {
                vzfVar.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(10.0f) + i9, TLObject.FLAG_30));
            }
            int M4 = nm.M(8.0f) + i9;
            this.f = M4;
            TL_iv.pageBlockEmbed pageblockembed3 = this.w;
            TL_iv.RichText richText = pageblockembed3.caption.text;
            HashSet hashSet = l.g1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            l lVar = this.y;
            hVar = this;
            kx n = l.n(lVar, hVar, null, richText, i5, M4, pageblockembed3, alignment, 0, this.x);
            hVar.c = n;
            if (n != null) {
                int height = hVar.c.d.getHeight() + nm.M(4.0f);
                hVar.h = height;
                i9 = y69.v(4.0f, height, i9);
            } else {
                hVar.h = 0;
            }
            TL_iv.pageBlockEmbed pageblockembed4 = hVar.w;
            TL_iv.RichText richText2 = pageblockembed4.caption.credit;
            if (hVar.x.K) {
                alignment = mab.a();
            }
            kx n2 = l.n(lVar, hVar, null, richText2, i5, 0, pageblockembed4, alignment, 0, hVar.x);
            hVar.d = n2;
            if (n2 != null) {
                i9 += hVar.d.d.getHeight() + nm.M(4.0f);
                kx kxVar2 = hVar.d;
                kxVar2.s = hVar.e;
                kxVar2.w = hVar.h;
            }
            i3 = nm.M(5.0f) + i9;
            TL_iv.pageBlockEmbed pageblockembed5 = hVar.w;
            int i10 = pageblockembed5.level;
            if (i10 <= 0 || pageblockembed5.bottom) {
                if (i10 == 0 && hVar.c != null) {
                    M = nm.M(8.0f);
                }
                kxVar = hVar.c;
                if (kxVar != null) {
                    kxVar.s = hVar.e;
                    kxVar.w = hVar.f;
                }
            } else {
                M = nm.M(8.0f);
            }
            i3 += M;
            kxVar = hVar.c;
            if (kxVar != null) {
            }
        } else {
            hVar = this;
            i3 = 1;
        }
        hVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kx kxVar = this.c;
        int i = this.e;
        int i2 = this.f;
        l lVar = this.y;
        if (l.i(lVar, this.x, motionEvent, this, kxVar, i, i2)) {
            return true;
        }
        return l.i(lVar, this.x, motionEvent, this, this.d, this.e, this.f + this.h) || super.onTouchEvent(motionEvent);
    }
}
