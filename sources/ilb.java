// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ilb extends FrameLayout implements m28 {
    public final e2b H;
    public boolean I;
    public int J;
    public int K;
    public ValueAnimator L;
    public float M;
    public boolean N;
    public final tqd a;
    public final vg0 b;
    public final RadialProgressView c;
    public final y7b d;
    public final nj6 e;
    public final y71 f;
    public boolean h;
    public final bqd n;
    public int r;
    public final View s;
    public int w;
    public final int x;
    public boolean y;

    public ilb(Context context, View view, int i, bqd bqdVar) {
        super(context);
        this.x = aee.w0;
        this.H = new e2b((Object) this, (byte) 4);
        this.K = fqd.W6;
        this.n = bqdVar;
        this.s = view;
        this.r = i;
        tqd tqdVar = new tqd((byte) 20, context, this);
        this.a = tqdVar;
        tqdVar.setOrientation(1);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setOnClickListener(new nsa(this, (byte) 16));
        y7b y7bVar = new y7b(context);
        this.d = y7bVar;
        y7bVar.setTypeface(an.o());
        int i2 = fqd.A6;
        y7bVar.setTag(Integer.valueOf(i2));
        hrd.X(y7bVar, i2, bqdVar);
        y7bVar.setTextSize(1, 20.0f);
        y7bVar.setGravity(17);
        nj6 nj6Var = new nj6(context, null);
        this.e = nj6Var;
        int i3 = fqd.s6;
        nj6Var.setTag(Integer.valueOf(i3));
        hrd.X(nj6Var, i3, bqdVar);
        hrd.G(nj6Var, fqd.D6, bqdVar);
        nj6Var.setTextSize(1, 14.0f);
        nj6Var.setGravity(17);
        y71 g = uwb.g(24, bqdVar, context, true);
        this.f = g;
        g.setVisibility(8);
        tqdVar.addView(vg0Var, hyg.r(q28.B1, q28.B1, 1));
        tqdVar.addView(y7bVar, hyg.t(-2, -2, 1, 0, 12, 0, 0));
        tqdVar.addView(nj6Var, hyg.t(-2, -2, 1, 0, 8, 0, 0));
        tqdVar.addView(g, hyg.t(-1, 48, 1, 28, 16, 28, 0));
        addView(tqdVar, hyg.d(-2, -2.0f, 17, 46.0f, 0.0f, 46.0f, 30.0f));
        if (view == null) {
            RadialProgressView radialProgressView = new RadialProgressView(context, bqdVar);
            this.c = radialProgressView;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleY(0.5f);
            radialProgressView.setScaleX(0.5f);
            addView(radialProgressView, hyg.e(-2, -2, 17));
        }
    }

    public void a() {
        invalidate();
    }

    public final void b(int i, boolean z) {
        if (this.w != i) {
            if (getVisibility() != 0) {
                z = false;
            }
            this.w = i;
            float M = (-(i >> 1)) + (i > 0 ? an.M(20.0f) : 0);
            RadialProgressView radialProgressView = this.c;
            tqd tqdVar = this.a;
            if (!z) {
                tqdVar.setTranslationY(M);
                if (radialProgressView != null) {
                    radialProgressView.setTranslationY(M);
                    return;
                }
                return;
            }
            ViewPropertyAnimator translationY = tqdVar.animate().translationY(M);
            c93 c93Var = c93.f;
            translationY.setInterpolator(c93Var).setDuration(250L);
            if (radialProgressView != null) {
                radialProgressView.animate().translationY(M).setInterpolator(c93Var).setDuration(250L);
            }
        }
    }

    public final void c() {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        int i;
        int i2 = this.r;
        vg0 vg0Var = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                TLRPC.Document document = null;
                int i3 = this.x;
                if (i2 == 16) {
                    tL_messages_stickerSet = null;
                    document = c57.e0(i3).W("👍");
                } else {
                    TLRPC.TL_messages_stickerSet r0 = c57.e0(i3).r0("tg_placeholders_android");
                    if (r0 == null) {
                        r0 = c57.e0(i3).p0("tg_placeholders_android");
                    }
                    if (r0 != null && (i = this.r) >= 0 && i < r0.documents.size()) {
                        document = r0.documents.get(this.r);
                    }
                    tL_messages_stickerSet = r0;
                }
                String str = !gl6.e(3) ? "130_130_firstframe" : "130_130";
                if (document == null) {
                    c57.e0(i3).f1("tg_placeholders_android", false, tL_messages_stickerSet == null);
                    vg0Var.getImageReceiver().f();
                    return;
                }
                czb d = aw3.d(document.thumbs, this.K, 0.2f, false);
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                vg0Var.o(mz5.b(document), str, "tgs", d, tL_messages_stickerSet);
                int i4 = this.r;
                if (i4 == 9 || i4 == 0) {
                    vg0Var.getImageReceiver().L(1);
                    return;
                } else {
                    vg0Var.getImageReceiver().L(2);
                    return;
                }
            }
        }
        vg0Var.setImageDrawable(new qi9(R.raw.utyan_empty, an.M(130.0f), an.M(130.0f)));
    }

    public final void d(int i, boolean z) {
        boolean z2 = i == 0;
        if (this.N != z2) {
            this.N = z2;
            setEnabled(z2);
            ValueAnimator valueAnimator = this.L;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.L = null;
            }
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, z2 ? 1.0f : 0.0f);
                this.L = ofFloat;
                ofFloat.setDuration(480L);
                this.L.setInterpolator(c93.h);
                this.L.addUpdateListener(new gfa(this, (byte) 25));
                this.L.start();
            } else {
                this.M = z2 ? 1.0f : 0.0f;
                a();
            }
        }
        int visibility = getVisibility();
        vg0 vg0Var = this.b;
        RadialProgressView radialProgressView = this.c;
        tqd tqdVar = this.a;
        View view = this.s;
        if (visibility != i && i == 0) {
            if (this.h) {
                tqdVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                view.animate().setListener(null).cancel();
                view.setVisibility(0);
                view.setAlpha(1.0f);
            } else {
                tqdVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                if (view != null) {
                    view.animate().setListener(null).cancel();
                    view.animate().setListener(new hlb(this, (byte) 0)).alpha(0.0f).setDuration(150L).start();
                } else {
                    radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                }
                vg0Var.getImageReceiver().v0(false);
            }
        }
        super.setVisibility(i);
        if (getVisibility() == 0) {
            c();
            return;
        }
        this.J = 0;
        tqdVar.setAlpha(0.0f);
        tqdVar.setScaleX(0.8f);
        tqdVar.setScaleY(0.8f);
        if (view != null) {
            view.animate().setListener(null).cancel();
            view.animate().setListener(new hlb(this, (byte) 1)).alpha(0.0f).setDuration(150L).start();
        } else {
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.5f);
            radialProgressView.setScaleY(0.5f);
        }
        vg0Var.getImageReceiver().w0();
        vg0Var.getImageReceiver().f();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            c();
        }
    }

    public void e(boolean z, boolean z2) {
        if (this.h != z) {
            this.h = z;
            if (getVisibility() == 0) {
                RadialProgressView radialProgressView = this.c;
                View view = this.s;
                tqd tqdVar = this.a;
                if (z2) {
                    if (z) {
                        tqdVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                        this.H.run();
                        return;
                    }
                    tqdVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.animate().setListener(new hlb(this, (byte) 2)).alpha(0.0f).setDuration(150L).start();
                    } else {
                        radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                    }
                    this.b.getImageReceiver().v0(false);
                    return;
                }
                if (!z) {
                    tqdVar.animate().cancel();
                    tqdVar.setAlpha(1.0f);
                    tqdVar.setScaleX(1.0f);
                    tqdVar.setScaleY(1.0f);
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.setVisibility(8);
                        return;
                    } else {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setScaleX(0.5f);
                        radialProgressView.setScaleY(0.5f);
                        return;
                    }
                }
                tqdVar.animate().cancel();
                tqdVar.setAlpha(0.0f);
                tqdVar.setScaleX(0.8f);
                tqdVar.setScaleY(0.8f);
                if (view != null) {
                    view.animate().setListener(null).cancel();
                    view.setAlpha(1.0f);
                    view.setVisibility(0);
                } else {
                    radialProgressView.setAlpha(1.0f);
                    radialProgressView.setScaleX(1.0f);
                    radialProgressView.setScaleY(1.0f);
                }
            }
        }
    }

    public float getVisibilityFactor() {
        return this.M;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 0) {
            c();
        }
        q28.f(this.x).b(this, q28.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.x).n(this, q28.A0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if ((this.I || this.y) && (i5 = this.J) > 0 && i5 != getMeasuredHeight()) {
            float measuredHeight = (this.J - getMeasuredHeight()) / 2.0f;
            tqd tqdVar = this.a;
            tqdVar.setTranslationY(tqdVar.getTranslationY() + measuredHeight);
            if (!this.y) {
                tqdVar.animate().translationY(0.0f).setInterpolator(c93.f).setDuration(250L);
            }
            RadialProgressView radialProgressView = this.c;
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(radialProgressView.getTranslationY() + measuredHeight);
                if (!this.y) {
                    radialProgressView.animate().translationY(0.0f).setInterpolator(c93.f).setDuration(250L);
                }
            }
        }
        this.J = getMeasuredHeight();
    }

    public void setAnimateLayoutChange(boolean z) {
        this.I = z;
    }

    public void setPreventMoving(boolean z) {
        this.y = z;
        if (z) {
            return;
        }
        this.a.setTranslationY(0.0f);
        RadialProgressView radialProgressView = this.c;
        if (radialProgressView != null) {
            radialProgressView.setTranslationY(0.0f);
        }
    }

    public void setStickerType(int i) {
        if (this.r != i) {
            this.r = i;
            c();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        int i = 0;
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (Character.isWhitespace(charSequence.charAt(i2))) {
                i++;
            }
        }
        if (i > 4 && charSequence.length() > 20) {
            int length = charSequence.length() >> 1;
            int i3 = 0;
            int i4 = -1;
            for (int i5 = 0; i5 < charSequence.length(); i5++) {
                if (Character.isWhitespace(charSequence.charAt(i5))) {
                    int abs = Math.abs(length - i5);
                    if (i4 == -1 || abs < i3) {
                        i4 = i5;
                        i3 = abs;
                    }
                }
            }
            if (i4 > 0) {
                charSequence = ((Object) charSequence.subSequence(0, i4)) + "\n" + ((Object) charSequence.subSequence(i4 + 1, charSequence.length()));
            }
        }
        this.e.setText(charSequence);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        d(i, true);
    }

    public ilb(Context context) {
        this(context, null, 1, null);
    }
}
