// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class kbb extends FrameLayout implements zu7 {
    public final fsa E;
    public boolean F;
    public int G;
    public int H;
    public ValueAnimator I;
    public float J;
    public boolean K;
    public final bxb a;
    public final lf0 b;
    public final RadialProgressView c;
    public final dya d;
    public final ic6 e;
    public final l61 f;
    public boolean h;
    public final iwb n;
    public int r;
    public final View s;
    public int w;
    public final int x;
    public boolean y;

    public kbb(Context context, View view, int i, iwb iwbVar) {
        super(context);
        this.x = njc.t0;
        this.E = new fsa((Object) this, (byte) 5);
        this.H = nwb.c7;
        this.n = iwbVar;
        this.s = view;
        this.r = i;
        bxb bxbVar = new bxb((byte) 20, context, this);
        this.a = bxbVar;
        bxbVar.setOrientation(1);
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.setOnClickListener(new lra(this, (byte) 11));
        dya dyaVar = new dya(context);
        this.d = dyaVar;
        dyaVar.setTypeface(bm.o());
        int i2 = nwb.G6;
        dyaVar.setTag(Integer.valueOf(i2));
        lxb.X(dyaVar, i2, iwbVar);
        dyaVar.setTextSize(1, 20.0f);
        dyaVar.setGravity(17);
        ic6 ic6Var = new ic6(context, null);
        this.e = ic6Var;
        int i3 = nwb.y6;
        ic6Var.setTag(Integer.valueOf(i3));
        lxb.X(ic6Var, i3, iwbVar);
        lxb.G(ic6Var, nwb.J6, iwbVar);
        ic6Var.setTextSize(1, 14.0f);
        ic6Var.setGravity(17);
        l61 i4 = kwb.i(24, iwbVar, context, true);
        this.f = i4;
        i4.setVisibility(8);
        bxbVar.addView(lf0Var, k1f.r(dv7.B1, dv7.B1, 1));
        bxbVar.addView(dyaVar, k1f.t(-2, -2, 1, 0, 12, 0, 0));
        bxbVar.addView(ic6Var, k1f.t(-2, -2, 1, 0, 8, 0, 0));
        bxbVar.addView(i4, k1f.t(-1, 48, 1, 28, 16, 28, 0));
        addView(bxbVar, k1f.d(-2, -2.0f, 17, 46.0f, 0.0f, 46.0f, 30.0f));
        if (view == null) {
            RadialProgressView radialProgressView = new RadialProgressView(context, iwbVar);
            this.c = radialProgressView;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleY(0.5f);
            radialProgressView.setScaleX(0.5f);
            addView(radialProgressView, k1f.e(-2, -2, 17));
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
            float M = (-(i >> 1)) + (i > 0 ? bm.M(20.0f) : 0);
            RadialProgressView radialProgressView = this.c;
            bxb bxbVar = this.a;
            if (!z) {
                bxbVar.setTranslationY(M);
                if (radialProgressView != null) {
                    radialProgressView.setTranslationY(M);
                    return;
                }
                return;
            }
            ViewPropertyAnimator translationY = bxbVar.animate().translationY(M);
            t63 t63Var = t63.f;
            translationY.setInterpolator(t63Var).setDuration(250L);
            if (radialProgressView != null) {
                radialProgressView.animate().translationY(M).setInterpolator(t63Var).setDuration(250L);
            }
        }
    }

    public final void c() {
        Object obj;
        TLRPC.Document document;
        int i;
        int i2 = this.r;
        lf0 lf0Var = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = this.x;
                TLRPC.Document document2 = null;
                String str = null;
                document2 = null;
                document2 = null;
                if (i2 == 16) {
                    document = dy6.d0(i3).V("👍");
                    obj = null;
                } else {
                    TLRPC.TL_messages_stickerSet q0 = dy6.d0(i3).q0("tg_placeholders_android");
                    if (q0 == null) {
                        q0 = dy6.d0(i3).o0("tg_placeholders_android");
                    }
                    if (q0 != null && (i = this.r) >= 0 && i < q0.documents.size()) {
                        document2 = q0.documents.get(this.r);
                    }
                    obj = q0;
                    document = document2;
                    str = "130_130";
                }
                if (!be6.e(3)) {
                    str = bh4.o(str, "_firstframe");
                }
                if (document == null) {
                    dy6.d0(i3).e1("tg_placeholders_android", false, obj == null);
                    lf0Var.getImageReceiver().f();
                    return;
                }
                tob d = vr3.d(document.thumbs, this.H, 0.2f, false);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                lf0Var.o(ws5.b(document), str, "tgs", d, obj);
                int i4 = this.r;
                if (i4 == 9 || i4 == 0) {
                    lf0Var.getImageReceiver().M(1);
                    return;
                } else {
                    lf0Var.getImageReceiver().M(2);
                    return;
                }
            }
        }
        lf0Var.setImageDrawable(new ia9(R.raw.utyan_empty, bm.M(130.0f), bm.M(130.0f)));
    }

    public final void d(int i, boolean z) {
        boolean z2 = i == 0;
        if (this.K != z2) {
            this.K = z2;
            setEnabled(z2);
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.I = null;
            }
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z2 ? 1.0f : 0.0f);
                this.I = ofFloat;
                ofFloat.setDuration(480L);
                this.I.setInterpolator(t63.h);
                this.I.addUpdateListener(new y8a(this, (byte) 23));
                this.I.start();
            } else {
                this.J = z2 ? 1.0f : 0.0f;
                a();
            }
        }
        int visibility = getVisibility();
        lf0 lf0Var = this.b;
        RadialProgressView radialProgressView = this.c;
        bxb bxbVar = this.a;
        View view = this.s;
        if (visibility != i && i == 0) {
            if (this.h) {
                bxbVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                view.animate().setListener(null).cancel();
                view.setVisibility(0);
                view.setAlpha(1.0f);
            } else {
                bxbVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                if (view != null) {
                    view.animate().setListener(null).cancel();
                    view.animate().setListener(new jbb(this, (byte) 0)).alpha(0.0f).setDuration(150L).start();
                } else {
                    radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                }
                lf0Var.getImageReceiver().w0(false);
            }
        }
        super.setVisibility(i);
        if (getVisibility() == 0) {
            c();
            return;
        }
        this.G = 0;
        bxbVar.setAlpha(0.0f);
        bxbVar.setScaleX(0.8f);
        bxbVar.setScaleY(0.8f);
        if (view != null) {
            view.animate().setListener(null).cancel();
            view.animate().setListener(new jbb(this, (byte) 1)).alpha(0.0f).setDuration(150L).start();
        } else {
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.5f);
            radialProgressView.setScaleY(0.5f);
        }
        lf0Var.getImageReceiver().x0();
        lf0Var.getImageReceiver().f();
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            c();
        }
    }

    public void e(boolean z, boolean z2) {
        if (this.h != z) {
            this.h = z;
            if (getVisibility() == 0) {
                RadialProgressView radialProgressView = this.c;
                View view = this.s;
                bxb bxbVar = this.a;
                if (z2) {
                    if (z) {
                        bxbVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                        this.E.run();
                        return;
                    }
                    bxbVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.animate().setListener(new jbb(this, (byte) 2)).alpha(0.0f).setDuration(150L).start();
                    } else {
                        radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                    }
                    this.b.getImageReceiver().w0(false);
                    return;
                }
                if (!z) {
                    bxbVar.animate().cancel();
                    bxbVar.setAlpha(1.0f);
                    bxbVar.setScaleX(1.0f);
                    bxbVar.setScaleY(1.0f);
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
                bxbVar.animate().cancel();
                bxbVar.setAlpha(0.0f);
                bxbVar.setScaleX(0.8f);
                bxbVar.setScaleY(0.8f);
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
        return this.J;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 0) {
            c();
        }
        dv7.f(this.x).b(this, dv7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.x).n(this, dv7.A0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if ((this.F || this.y) && (i5 = this.G) > 0 && i5 != getMeasuredHeight()) {
            float measuredHeight = (this.G - getMeasuredHeight()) / 2.0f;
            bxb bxbVar = this.a;
            bxbVar.setTranslationY(bxbVar.getTranslationY() + measuredHeight);
            if (!this.y) {
                bxbVar.animate().translationY(0.0f).setInterpolator(t63.f).setDuration(250L);
            }
            RadialProgressView radialProgressView = this.c;
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(radialProgressView.getTranslationY() + measuredHeight);
                if (!this.y) {
                    radialProgressView.animate().translationY(0.0f).setInterpolator(t63.f).setDuration(250L);
                }
            }
        }
        this.G = getMeasuredHeight();
    }

    public void setAnimateLayoutChange(boolean z) {
        this.F = z;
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

    public kbb(Context context) {
        this(context, null, 1, null);
    }
}
