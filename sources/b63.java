// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public abstract class b63 extends FrameLayout {
    public boolean E;
    public final nnb a;
    public final gn b;
    public final gn c;
    public final a63 d;
    public final FrameLayout e;
    public final y53 f;
    public final j63 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final k63 x;
    public hkb y;

    public b63(Context context, nnb nnbVar) {
        super(context);
        this.r = 0.0f;
        final byte b = 2;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new k63();
        this.a = nnbVar;
        a63 a63Var = new a63(this, context);
        this.d = a63Var;
        a73 a73Var = a73.h;
        this.b = new gn(a63Var, 0L, 320L, a73Var);
        this.c = new gn(this, 0L, 360L, a73Var);
        final byte b2 = 0;
        y53 y53Var = new y53(this, context, b2);
        this.f = y53Var;
        y53Var.setListener(new mnd((Object) this, (byte) 23));
        addView(y53Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, o6f.e(-1, -1, xw7.D1));
        j63 j63Var = new j63(context);
        this.h = j63Var;
        j63Var.setListener(new z53(this, b2));
        frameLayout.addView(j63Var, o6f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, o6f.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        final byte b3 = 1;
        xu2.r(textView, 1, 14.0f);
        textView.setBackground(p0c.d0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(wi6.M0(2131752564, null));
        textView.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView, o6f.e(-2, -1, xw7.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: x53
            public final /* synthetic */ b63 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                b63 b63Var = this.b;
                switch (b4) {
                    case 0:
                        ((inb) b63Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        b63Var.f.l(true);
                        j63 j63Var2 = b63Var.h;
                        j63Var2.setRotated(false);
                        j63Var2.setMirrored(false);
                        j63Var2.b(0.0f);
                        b63Var.d.invalidate();
                        break;
                    default:
                        hkb hkbVar = b63Var.y;
                        if (hkbVar != null) {
                            hkbVar.m0 = new ov6();
                            b63Var.f.a(b63Var.y.m0);
                            hkb hkbVar2 = b63Var.y;
                            hkbVar2.m0.z = hkbVar2.Q;
                        }
                        ((inb) b63Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setBackground(p0c.d0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(wi6.M0(2131751652, null));
        textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView2, o6f.e(-2, -1, xw7.x1));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: x53
            public final /* synthetic */ b63 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                b63 b63Var = this.b;
                switch (b4) {
                    case 0:
                        ((inb) b63Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        b63Var.f.l(true);
                        j63 j63Var2 = b63Var.h;
                        j63Var2.setRotated(false);
                        j63Var2.setMirrored(false);
                        j63Var2.b(0.0f);
                        b63Var.d.invalidate();
                        break;
                    default:
                        hkb hkbVar = b63Var.y;
                        if (hkbVar != null) {
                            hkbVar.m0 = new ov6();
                            b63Var.f.a(b63Var.y.m0);
                            hkb hkbVar2 = b63Var.y;
                            hkbVar2.m0.z = hkbVar2.Q;
                        }
                        ((inb) b63Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.o());
        textView3.setBackground(p0c.d0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(wi6.M0(2131744166, null));
        textView3.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView3, o6f.e(-2, -1, xw7.B1));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: x53
            public final /* synthetic */ b63 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                b63 b63Var = this.b;
                switch (b4) {
                    case 0:
                        ((inb) b63Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        b63Var.f.l(true);
                        j63 j63Var2 = b63Var.h;
                        j63Var2.setRotated(false);
                        j63Var2.setMirrored(false);
                        j63Var2.b(0.0f);
                        b63Var.d.invalidate();
                        break;
                    default:
                        hkb hkbVar = b63Var.y;
                        if (hkbVar != null) {
                            hkbVar.m0 = new ov6();
                            b63Var.f.a(b63Var.y.m0);
                            hkb hkbVar2 = b63Var.y;
                            hkbVar2.m0.z = hkbVar2.Q;
                        }
                        ((inb) b63Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentHeight() {
        hkb hkbVar = this.y;
        if (hkbVar == null) {
            return 1;
        }
        int i = hkbVar.Q;
        nnb nnbVar = this.a;
        return (i == 90 || i == 270) ? nnbVar.getContentWidth() : nnbVar.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        hkb hkbVar = this.y;
        if (hkbVar == null) {
            return 1;
        }
        int i = hkbVar.Q;
        nnb nnbVar = this.a;
        return (i == 90 || i == 270) ? nnbVar.getContentHeight() : nnbVar.getContentWidth();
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
        this.f.setBottomPadding(bm.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        a63 a63Var = this.d;
        a63Var.setAlpha(f);
        a63Var.invalidate();
        y53 y53Var = this.f;
        CropAreaView cropAreaView = y53Var.a;
        CropAreaView cropAreaView2 = y53Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(hkb hkbVar) {
        if (hkbVar == null) {
            return;
        }
        this.y = hkbVar;
        this.E = false;
        y53 y53Var = this.f;
        y53Var.K = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        nnb nnbVar = this.a;
        nnbVar.getLocationOnScreen(iArr);
        ov6 ov6Var = hkbVar.m0;
        if (ov6Var == null) {
            ov6Var = null;
        }
        y53Var.p(hkbVar.Q, this.x, ov6Var);
        float rotation = y53Var.getRotation();
        j63 j63Var = this.h;
        j63Var.setRotation(rotation);
        gn gnVar = this.b;
        if (ov6Var != null) {
            j63Var.b(ov6Var.d);
            j63Var.setRotated(ov6Var.k != 0);
            j63Var.setMirrored(ov6Var.l);
            gnVar.g(ov6Var.l, false);
        } else {
            j63Var.b(0.0f);
            j63Var.setRotated(false);
            j63Var.setMirrored(false);
            gnVar.getClass();
            gnVar.f(false, 0.0f);
        }
        y53Var.r(false);
        this.c.f(true, r5.i);
        a63 a63Var = this.d;
        a63Var.setVisibility(0);
        a63Var.invalidate();
        nnbVar.setCropEditorDrawing(this);
    }
}
