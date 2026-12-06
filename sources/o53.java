// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public abstract class o53 extends FrameLayout {
    public boolean E;
    public final zib a;
    public final zm b;
    public final zm c;
    public final n53 d;
    public final FrameLayout e;
    public final l53 f;
    public final w53 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final x53 x;
    public ufb y;

    public o53(Context context, zib zibVar) {
        super(context);
        this.r = 0.0f;
        final byte b = 2;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new x53();
        this.a = zibVar;
        n53 n53Var = new n53(this, context);
        this.d = n53Var;
        n63 n63Var = n63.h;
        this.b = new zm(n53Var, 0L, 320L, n63Var);
        this.c = new zm(this, 0L, 360L, n63Var);
        final byte b2 = 0;
        l53 l53Var = new l53(this, context, b2);
        this.f = l53Var;
        l53Var.setListener(new bu9((Object) this, (byte) 18));
        addView(l53Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, n0f.e(-1, -1, yt7.D1));
        w53 w53Var = new w53(context);
        this.h = w53Var;
        w53Var.setListener(new m53(this, b2));
        frameLayout.addView(w53Var, n0f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, n0f.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        final byte b3 = 1;
        gu2.s(textView, 1, 14.0f);
        textView.setBackground(svb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(fg6.M0(2131752563, null));
        textView.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
        frameLayout2.addView(textView, n0f.e(-2, -1, yt7.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: k53
            public final /* synthetic */ o53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                o53 o53Var = this.b;
                switch (b4) {
                    case 0:
                        ((vib) o53Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        o53Var.f.l(true);
                        w53 w53Var2 = o53Var.h;
                        w53Var2.setRotated(false);
                        w53Var2.setMirrored(false);
                        w53Var2.b(0.0f);
                        o53Var.d.invalidate();
                        break;
                    default:
                        ufb ufbVar = o53Var.y;
                        if (ufbVar != null) {
                            ufbVar.m0 = new us6();
                            o53Var.f.a(o53Var.y.m0);
                            ufb ufbVar2 = o53Var.y;
                            ufbVar2.m0.z = ufbVar2.Q;
                        }
                        ((vib) o53Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ul.o());
        textView2.setBackground(svb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(fg6.M0(2131751654, null));
        textView2.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
        frameLayout2.addView(textView2, n0f.e(-2, -1, yt7.x1));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: k53
            public final /* synthetic */ o53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                o53 o53Var = this.b;
                switch (b4) {
                    case 0:
                        ((vib) o53Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        o53Var.f.l(true);
                        w53 w53Var2 = o53Var.h;
                        w53Var2.setRotated(false);
                        w53Var2.setMirrored(false);
                        w53Var2.b(0.0f);
                        o53Var.d.invalidate();
                        break;
                    default:
                        ufb ufbVar = o53Var.y;
                        if (ufbVar != null) {
                            ufbVar.m0 = new us6();
                            o53Var.f.a(o53Var.y.m0);
                            ufb ufbVar2 = o53Var.y;
                            ufbVar2.m0.z = ufbVar2.Q;
                        }
                        ((vib) o53Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(ul.o());
        textView3.setBackground(svb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(fg6.M0(2131744284, null));
        textView3.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
        frameLayout2.addView(textView3, n0f.e(-2, -1, yt7.B1));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: k53
            public final /* synthetic */ o53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                o53 o53Var = this.b;
                switch (b4) {
                    case 0:
                        ((vib) o53Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        o53Var.f.l(true);
                        w53 w53Var2 = o53Var.h;
                        w53Var2.setRotated(false);
                        w53Var2.setMirrored(false);
                        w53Var2.b(0.0f);
                        o53Var.d.invalidate();
                        break;
                    default:
                        ufb ufbVar = o53Var.y;
                        if (ufbVar != null) {
                            ufbVar.m0 = new us6();
                            o53Var.f.a(o53Var.y.m0);
                            ufb ufbVar2 = o53Var.y;
                            ufbVar2.m0.z = ufbVar2.Q;
                        }
                        ((vib) o53Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentHeight() {
        ufb ufbVar = this.y;
        if (ufbVar == null) {
            return 1;
        }
        int i = ufbVar.Q;
        zib zibVar = this.a;
        return (i == 90 || i == 270) ? zibVar.getContentWidth() : zibVar.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        ufb ufbVar = this.y;
        if (ufbVar == null) {
            return 1;
        }
        int i = ufbVar.Q;
        zib zibVar = this.a;
        return (i == 90 || i == 270) ? zibVar.getContentHeight() : zibVar.getContentWidth();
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
        this.f.setBottomPadding(ul.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        n53 n53Var = this.d;
        n53Var.setAlpha(f);
        n53Var.invalidate();
        l53 l53Var = this.f;
        CropAreaView cropAreaView = l53Var.a;
        CropAreaView cropAreaView2 = l53Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(ufb ufbVar) {
        if (ufbVar == null) {
            return;
        }
        this.y = ufbVar;
        this.E = false;
        l53 l53Var = this.f;
        l53Var.K = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        zib zibVar = this.a;
        zibVar.getLocationOnScreen(iArr);
        us6 us6Var = ufbVar.m0;
        if (us6Var == null) {
            us6Var = null;
        }
        l53Var.p(ufbVar.Q, this.x, us6Var);
        float rotation = l53Var.getRotation();
        w53 w53Var = this.h;
        w53Var.setRotation(rotation);
        zm zmVar = this.b;
        if (us6Var != null) {
            w53Var.b(us6Var.d);
            w53Var.setRotated(us6Var.k != 0);
            w53Var.setMirrored(us6Var.l);
            zmVar.f(us6Var.l, false);
        } else {
            w53Var.b(0.0f);
            w53Var.setRotated(false);
            w53Var.setMirrored(false);
            zmVar.getClass();
            zmVar.e(false, 0.0f);
        }
        l53Var.r(false);
        this.c.e(true, r5.i);
        n53 n53Var = this.d;
        n53Var.setVisibility(0);
        n53Var.invalidate();
        zibVar.setCropEditorDrawing(this);
    }
}
