// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class o5b extends FrameLayout implements ap7 {
    public final pxa E;
    public boolean F;
    public int G;
    public int H;
    public ValueAnimator I;
    public float J;
    public boolean K;
    public final drb a;
    public final de0 b;
    public final RadialProgressView c;
    public final fsa d;
    public final s76 e;
    public final d51 f;
    public boolean h;
    public final kqb n;
    public int r;
    public final View s;
    public int w;
    public final int x;
    public boolean y;

    public o5b(Context context, View view, int i, kqb kqbVar) {
        super(context);
        this.x = pdc.t0;
        this.E = new pxa((Object) this, (byte) 3);
        this.H = pqb.c7;
        this.n = kqbVar;
        this.s = view;
        this.r = i;
        drb drbVar = new drb((byte) 20, context, this);
        this.a = drbVar;
        drbVar.setOrientation(1);
        de0 de0Var = new de0(context);
        this.b = de0Var;
        de0Var.setOnClickListener(new ava(this, (byte) 7));
        fsa fsaVar = new fsa(context);
        this.d = fsaVar;
        fsaVar.setTypeface(gl.o());
        int i2 = pqb.G6;
        fsaVar.setTag(Integer.valueOf(i2));
        nrb.X(fsaVar, i2, kqbVar);
        fsaVar.setTextSize(1, 20.0f);
        fsaVar.setGravity(17);
        s76 s76Var = new s76(context, null);
        this.e = s76Var;
        int i3 = pqb.y6;
        s76Var.setTag(Integer.valueOf(i3));
        nrb.X(s76Var, i3, kqbVar);
        nrb.G(s76Var, pqb.J6, kqbVar);
        s76Var.setTextSize(1, 14.0f);
        s76Var.setGravity(17);
        d51 i4 = mqb.i(24, kqbVar, context, true);
        this.f = i4;
        i4.setVisibility(8);
        drbVar.addView(de0Var, que.r(ep7.B1, ep7.B1, 1));
        drbVar.addView(fsaVar, que.t(-2, -2, 1, 0, 12, 0, 0));
        drbVar.addView(s76Var, que.t(-2, -2, 1, 0, 8, 0, 0));
        drbVar.addView(i4, que.t(-1, 48, 1, 28, 16, 28, 0));
        addView(drbVar, que.d(-2, -2.0f, 17, 46.0f, 0.0f, 46.0f, 30.0f));
        if (view == null) {
            RadialProgressView radialProgressView = new RadialProgressView(context, kqbVar);
            this.c = radialProgressView;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleY(0.5f);
            radialProgressView.setScaleX(0.5f);
            addView(radialProgressView, que.e(-2, -2, 17));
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
            float M = (-(i >> 1)) + (i > 0 ? gl.M(20.0f) : 0);
            RadialProgressView radialProgressView = this.c;
            drb drbVar = this.a;
            if (!z) {
                drbVar.setTranslationY(M);
                if (radialProgressView != null) {
                    radialProgressView.setTranslationY(M);
                    return;
                }
                return;
            }
            ViewPropertyAnimator translationY = drbVar.animate().translationY(M);
            t43 t43Var = t43.f;
            translationY.setInterpolator(t43Var).setDuration(250L);
            if (radialProgressView != null) {
                radialProgressView.animate().translationY(M).setInterpolator(t43Var).setDuration(250L);
            }
        }
    }

    public final void c() {
        Object obj;
        TLRPC.Document document;
        int i;
        int i2 = this.r;
        de0 de0Var = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = this.x;
                TLRPC.Document document2 = null;
                String str = null;
                document2 = null;
                document2 = null;
                if (i2 == 16) {
                    document = ot6.d0(i3).V("👍");
                    obj = null;
                } else {
                    TLRPC.TL_messages_stickerSet q0 = ot6.d0(i3).q0("tg_placeholders_android");
                    if (q0 == null) {
                        q0 = ot6.d0(i3).o0("tg_placeholders_android");
                    }
                    if (q0 != null && (i = this.r) >= 0 && i < q0.documents.size()) {
                        document2 = q0.documents.get(this.r);
                    }
                    obj = q0;
                    document = document2;
                    str = "130_130";
                }
                if (!l96.e(3)) {
                    str = me4.o(str, "_firstframe");
                }
                if (document == null) {
                    ot6.d0(i3).e1("tg_placeholders_android", false, obj == null);
                    de0Var.getImageReceiver().f();
                    return;
                }
                wib d = vp3.d(document.thumbs, this.H, 0.2f, false);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                de0Var.o(io5.b(document), str, "tgs", d, obj);
                int i4 = this.r;
                if (i4 == 9 || i4 == 0) {
                    de0Var.getImageReceiver().M(1);
                    return;
                } else {
                    de0Var.getImageReceiver().M(2);
                    return;
                }
            }
        }
        de0Var.setImageDrawable(new j49(R.raw.utyan_empty, gl.M(130.0f), gl.M(130.0f)));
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
                this.I.setInterpolator(t43.h);
                this.I.addUpdateListener(new hoa(this, (byte) 11));
                this.I.start();
            } else {
                this.J = z2 ? 1.0f : 0.0f;
                a();
            }
        }
        int visibility = getVisibility();
        de0 de0Var = this.b;
        RadialProgressView radialProgressView = this.c;
        drb drbVar = this.a;
        View view = this.s;
        if (visibility != i && i == 0) {
            if (this.h) {
                drbVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                view.animate().setListener(null).cancel();
                view.setVisibility(0);
                view.setAlpha(1.0f);
            } else {
                drbVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                if (view != null) {
                    view.animate().setListener(null).cancel();
                    view.animate().setListener(new n5b(this, (byte) 0)).alpha(0.0f).setDuration(150L).start();
                } else {
                    radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                }
                de0Var.getImageReceiver().w0(false);
            }
        }
        super.setVisibility(i);
        if (getVisibility() == 0) {
            c();
            return;
        }
        this.G = 0;
        drbVar.setAlpha(0.0f);
        drbVar.setScaleX(0.8f);
        drbVar.setScaleY(0.8f);
        if (view != null) {
            view.animate().setListener(null).cancel();
            view.animate().setListener(new n5b(this, (byte) 1)).alpha(0.0f).setDuration(150L).start();
        } else {
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.5f);
            radialProgressView.setScaleY(0.5f);
        }
        de0Var.getImageReceiver().x0();
        de0Var.getImageReceiver().f();
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.y0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            c();
        }
    }

    public void e(boolean z, boolean z2) {
        if (this.h != z) {
            this.h = z;
            if (getVisibility() == 0) {
                RadialProgressView radialProgressView = this.c;
                View view = this.s;
                drb drbVar = this.a;
                if (z2) {
                    if (z) {
                        drbVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                        this.E.run();
                        return;
                    }
                    drbVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.animate().setListener(new n5b(this, (byte) 2)).alpha(0.0f).setDuration(150L).start();
                    } else {
                        radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                    }
                    this.b.getImageReceiver().w0(false);
                    return;
                }
                if (!z) {
                    drbVar.animate().cancel();
                    drbVar.setAlpha(1.0f);
                    drbVar.setScaleX(1.0f);
                    drbVar.setScaleY(1.0f);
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
                drbVar.animate().cancel();
                drbVar.setAlpha(0.0f);
                drbVar.setScaleX(0.8f);
                drbVar.setScaleY(0.8f);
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
        ep7.f(this.x).b(this, ep7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.x).n(this, ep7.y0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if ((this.F || this.y) && (i5 = this.G) > 0 && i5 != getMeasuredHeight()) {
            float measuredHeight = (this.G - getMeasuredHeight()) / 2.0f;
            drb drbVar = this.a;
            drbVar.setTranslationY(drbVar.getTranslationY() + measuredHeight);
            if (!this.y) {
                drbVar.animate().translationY(0.0f).setInterpolator(t43.f).setDuration(250L);
            }
            RadialProgressView radialProgressView = this.c;
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(radialProgressView.getTranslationY() + measuredHeight);
                if (!this.y) {
                    radialProgressView.animate().translationY(0.0f).setInterpolator(t43.f).setDuration(250L);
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

    public o5b(Context context) {
        this(context, null, 1, null);
    }
}
