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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class j extends FrameLayout implements ltb {
    public final i a;
    public final o6d b;
    public ow c;
    public ow d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public TL_iv.pageBlockEmbed w;
    public final qx x;
    public final /* synthetic */ o y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(o oVar, Activity activity, qx qxVar) {
        super(activity);
        this.y = oVar;
        this.x = qxVar;
        byte b = 0;
        setWillNotDraw(false);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.b = null;
            this.a = null;
            return;
        }
        o6d o6dVar = new o6d(activity, false, new dv(this));
        this.b = o6dVar;
        addView(o6dVar);
        oVar.O.add(this);
        i iVar = new i(this, activity);
        this.a = iVar;
        iVar.getSettings().setJavaScriptEnabled(true);
        iVar.getSettings().setDomStorageEnabled(true);
        iVar.getSettings().setAllowContentAccess(true);
        iVar.getSettings().setMediaPlaybackRequiresUserGesture(false);
        iVar.addJavascriptInterface(new ArticleViewer$BlockEmbedCell$TelegramWebviewProxy(this), "TelegramWebviewProxy");
        iVar.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(iVar, true);
        iVar.setWebChromeClient(new ev(this, b));
        iVar.setWebViewClient(new fv(this, b));
        addView(iVar);
    }

    public final void a(boolean z) {
        i iVar = this.a;
        if (iVar != null) {
            try {
                iVar.stopLoading();
                iVar.loadUrl("about:blank");
                if (z) {
                    iVar.destroy();
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
        this.w = null;
        o6d o6dVar = this.b;
        if (o6dVar != null) {
            o6dVar.b();
        }
    }

    @Override // ltb
    public final void k(ArrayList arrayList) {
        ow owVar = this.c;
        if (owVar != null) {
            arrayList.add(owVar);
        }
        ow owVar2 = this.d;
        if (owVar2 != null) {
            arrayList.add(owVar2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.k(this);
        }
        ow owVar2 = this.d;
        if (owVar2 != null) {
            owVar2.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.y.W) {
            this.w = null;
        }
        ow owVar = this.c;
        if (owVar != null) {
            owVar.h(this);
        }
        ow owVar2 = this.d;
        if (owVar2 != null) {
            owVar2.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.w != null) {
            ow owVar = this.c;
            o oVar = this.y;
            int i = 0;
            if (owVar != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(oVar, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.e, this.f + this.h);
                o.s(oVar, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(ag6.M0(2131754863, null));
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
        i iVar = this.a;
        if (iVar != null) {
            int i5 = this.n;
            iVar.layout(i5, 0, iVar.getMeasuredWidth() + i5, iVar.getMeasuredHeight());
        }
        o6d o6dVar = this.b;
        if (o6dVar == null || o6dVar.getParent() != this) {
            return;
        }
        int i6 = this.n;
        o6dVar.layout(i6, 0, o6dVar.getMeasuredWidth() + i6, o6dVar.getMeasuredHeight());
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x013a  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        j jVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int M;
        ow owVar;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockEmbed pageblockembed = this.w;
        if (pageblockembed != null) {
            if (pageblockembed.level > 0) {
                int M2 = pl.M(18.0f) + pl.M(r15 * 14);
                this.n = M2;
                this.e = M2;
                i4 = xq8.B(18.0f, M2, size);
                i5 = i4;
            } else {
                this.n = 0;
                this.e = pl.M(18.0f);
                int M3 = size - pl.M(36.0f);
                if (this.w.full_width) {
                    i4 = size;
                } else {
                    i4 = size - pl.M(36.0f);
                    this.n = pl.M(18.0f) + this.n;
                }
                i5 = M3;
            }
            TL_iv.pageBlockEmbed pageblockembed2 = this.w;
            int i7 = pageblockembed2.w;
            float f = i7 == 0 ? 1.0f : size / i7;
            int i8 = this.r;
            if (i8 != 0) {
                i6 = pl.M(i8);
            } else {
                float f2 = pageblockembed2.h;
                if (i7 == 0) {
                    f2 = pl.M(f2);
                }
                i6 = (int) (f2 * f);
            }
            if (i6 == 0) {
                i6 = pl.M(10.0f);
            }
            int i9 = i6;
            i iVar = this.a;
            if (iVar != null) {
                iVar.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i9, TLObject.FLAG_30));
            }
            o6d o6dVar = this.b;
            if (o6dVar != null && o6dVar.getParent() == this) {
                o6dVar.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(10.0f) + i9, TLObject.FLAG_30));
            }
            int M4 = pl.M(8.0f) + i9;
            this.f = M4;
            TL_iv.pageBlockEmbed pageblockembed3 = this.w;
            TL_iv.RichText richText = pageblockembed3.caption.text;
            HashSet hashSet = o.d1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            o oVar = this.y;
            jVar = this;
            ow n = o.n(oVar, jVar, null, richText, i5, M4, pageblockembed3, alignment, 0, this.x);
            jVar.c = n;
            if (n != null) {
                int height = jVar.c.d.getHeight() + pl.M(4.0f);
                jVar.h = height;
                i9 = io9.v(4.0f, height, i9);
            } else {
                jVar.h = 0;
            }
            TL_iv.pageBlockEmbed pageblockembed4 = jVar.w;
            TL_iv.RichText richText2 = pageblockembed4.caption.credit;
            if (jVar.x.H) {
                alignment = u7b.a();
            }
            ow n2 = o.n(oVar, jVar, null, richText2, i5, 0, pageblockembed4, alignment, 0, jVar.x);
            jVar.d = n2;
            if (n2 != null) {
                i9 += jVar.d.d.getHeight() + pl.M(4.0f);
                ow owVar2 = jVar.d;
                owVar2.s = jVar.e;
                owVar2.w = jVar.h;
            }
            i3 = pl.M(5.0f) + i9;
            TL_iv.pageBlockEmbed pageblockembed5 = jVar.w;
            int i10 = pageblockembed5.level;
            if (i10 <= 0 || pageblockembed5.bottom) {
                if (i10 == 0 && jVar.c != null) {
                    M = pl.M(8.0f);
                }
                owVar = jVar.c;
                if (owVar != null) {
                    owVar.s = jVar.e;
                    owVar.w = jVar.f;
                }
            } else {
                M = pl.M(8.0f);
            }
            i3 += M;
            owVar = jVar.c;
            if (owVar != null) {
            }
        } else {
            jVar = this;
            i3 = 1;
        }
        jVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ow owVar = this.c;
        int i = this.e;
        int i2 = this.f;
        o oVar = this.y;
        if (o.i(oVar, this.x, motionEvent, this, owVar, i, i2)) {
            return true;
        }
        return o.i(oVar, this.x, motionEvent, this, this.d, this.e, this.f + this.h) || super.onTouchEvent(motionEvent);
    }
}
