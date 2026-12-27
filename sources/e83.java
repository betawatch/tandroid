// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class e83 extends FrameLayout {
    public boolean H;
    public final bvb a;
    public final go b;
    public final go c;
    public final d83 d;
    public final FrameLayout e;
    public final b83 f;
    public final m83 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final n83 x;
    public urb y;

    public e83(Context context, bvb bvbVar) {
        super(context);
        this.r = 0.0f;
        final byte b = 2;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new n83();
        this.a = bvbVar;
        d83 d83Var = new d83(this, context);
        this.d = d83Var;
        d93 d93Var = d93.h;
        this.b = new go(d83Var, 0L, 320L, d93Var);
        this.c = new go(this, 0L, 360L, d93Var);
        final byte b2 = 0;
        b83 b83Var = new b83(this, context, b2);
        this.f = b83Var;
        b83Var.setListener(new g4a((Object) this, (byte) 26));
        addView(b83Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, tzg.e(-1, -1, e38.D1));
        m83 m83Var = new m83(context);
        this.h = m83Var;
        m83Var.setListener(new c83(this, b2));
        frameLayout.addView(m83Var, tzg.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, tzg.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        final byte b3 = 1;
        sw2.t(textView, 1, 14.0f);
        textView.setBackground(ord.d0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(qo6.M0(2131752532, null));
        textView.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        frameLayout2.addView(textView, tzg.e(-2, -1, e38.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: a83
            public final /* synthetic */ e83 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                e83 e83Var = this.b;
                switch (b4) {
                    case 0:
                        ((xub) e83Var).I.l0(-1, false, true);
                        break;
                    case 1:
                        e83Var.f.l(true);
                        m83 m83Var2 = e83Var.h;
                        m83Var2.setRotated(false);
                        m83Var2.setMirrored(false);
                        m83Var2.b(0.0f);
                        e83Var.d.invalidate();
                        break;
                    default:
                        urb urbVar = e83Var.y;
                        if (urbVar != null) {
                            urbVar.m0 = new l17();
                            e83Var.f.a(e83Var.y.m0);
                            urb urbVar2 = e83Var.y;
                            urbVar2.m0.z = urbVar2.Q;
                        }
                        ((xub) e83Var).I.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setBackground(ord.d0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(qo6.M0(2131751619, null));
        textView2.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        frameLayout2.addView(textView2, tzg.e(-2, -1, e38.x1));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: a83
            public final /* synthetic */ e83 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                e83 e83Var = this.b;
                switch (b4) {
                    case 0:
                        ((xub) e83Var).I.l0(-1, false, true);
                        break;
                    case 1:
                        e83Var.f.l(true);
                        m83 m83Var2 = e83Var.h;
                        m83Var2.setRotated(false);
                        m83Var2.setMirrored(false);
                        m83Var2.b(0.0f);
                        e83Var.d.invalidate();
                        break;
                    default:
                        urb urbVar = e83Var.y;
                        if (urbVar != null) {
                            urbVar.m0 = new l17();
                            e83Var.f.a(e83Var.y.m0);
                            urb urbVar2 = e83Var.y;
                            urbVar2.m0.z = urbVar2.Q;
                        }
                        ((xub) e83Var).I.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(an.o());
        textView3.setBackground(ord.d0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(qo6.M0(2131744138, null));
        textView3.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        frameLayout2.addView(textView3, tzg.e(-2, -1, e38.B1));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: a83
            public final /* synthetic */ e83 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                e83 e83Var = this.b;
                switch (b4) {
                    case 0:
                        ((xub) e83Var).I.l0(-1, false, true);
                        break;
                    case 1:
                        e83Var.f.l(true);
                        m83 m83Var2 = e83Var.h;
                        m83Var2.setRotated(false);
                        m83Var2.setMirrored(false);
                        m83Var2.b(0.0f);
                        e83Var.d.invalidate();
                        break;
                    default:
                        urb urbVar = e83Var.y;
                        if (urbVar != null) {
                            urbVar.m0 = new l17();
                            e83Var.f.a(e83Var.y.m0);
                            urb urbVar2 = e83Var.y;
                            urbVar2.m0.z = urbVar2.Q;
                        }
                        ((xub) e83Var).I.l0(-1, false, true);
                        break;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentHeight() {
        urb urbVar = this.y;
        if (urbVar == null) {
            return 1;
        }
        int i = urbVar.Q;
        bvb bvbVar = this.a;
        return (i == 90 || i == 270) ? bvbVar.getContentWidth() : bvbVar.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        urb urbVar = this.y;
        if (urbVar == null) {
            return 1;
        }
        int i = urbVar.Q;
        bvb bvbVar = this.a;
        return (i == 90 || i == 270) ? bvbVar.getContentHeight() : bvbVar.getContentWidth();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public float getAppearProgress() {
        return this.r;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f.setBottomPadding(an.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        d83 d83Var = this.d;
        d83Var.setAlpha(f);
        d83Var.invalidate();
        b83 b83Var = this.f;
        CropAreaView cropAreaView = b83Var.a;
        CropAreaView cropAreaView2 = b83Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(urb urbVar) {
        if (urbVar == null) {
            return;
        }
        this.y = urbVar;
        this.H = false;
        b83 b83Var = this.f;
        b83Var.N = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        bvb bvbVar = this.a;
        bvbVar.getLocationOnScreen(iArr);
        l17 l17Var = urbVar.m0;
        if (l17Var == null) {
            l17Var = null;
        }
        b83Var.p(urbVar.Q, this.x, l17Var);
        float rotation = b83Var.getRotation();
        m83 m83Var = this.h;
        m83Var.setRotation(rotation);
        go goVar = this.b;
        if (l17Var != null) {
            m83Var.b(l17Var.d);
            m83Var.setRotated(l17Var.k != 0);
            m83Var.setMirrored(l17Var.l);
            goVar.g(l17Var.l, false);
        } else {
            m83Var.b(0.0f);
            m83Var.setRotated(false);
            m83Var.setMirrored(false);
            goVar.getClass();
            goVar.f(false, 0.0f);
        }
        b83Var.r(false);
        this.c.f(true, r5.i);
        d83 d83Var = this.d;
        d83Var.setVisibility(0);
        d83Var.invalidate();
        bvbVar.setCropEditorDrawing(this);
    }
}
