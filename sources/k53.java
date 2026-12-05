// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public abstract class k53 extends FrameLayout {
    public boolean E;
    public final qib a;
    public final um b;
    public final um c;
    public final j53 d;
    public final FrameLayout e;
    public final h53 f;
    public final s53 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final t53 x;
    public lfb y;

    public k53(Context context, qib qibVar) {
        super(context);
        this.r = 0.0f;
        final byte b = 2;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new t53();
        this.a = qibVar;
        j53 j53Var = new j53(this, context);
        this.d = j53Var;
        j63 j63Var = j63.h;
        this.b = new um(j53Var, 0L, 320L, j63Var);
        this.c = new um(this, 0L, 360L, j63Var);
        final byte b2 = 0;
        h53 h53Var = new h53(this, context, b2);
        this.f = h53Var;
        h53Var.setListener(new p35(this));
        addView(h53Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, j0f.e(-1, -1, rt7.D1));
        s53 s53Var = new s53(context);
        this.h = s53Var;
        s53Var.setListener(new i53(this, b2));
        frameLayout.addView(s53Var, j0f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, j0f.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        final byte b3 = 1;
        zt2.s(textView, 1, 14.0f);
        textView.setBackground(lvb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(ag6.M0(2131752562, null));
        textView.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        frameLayout2.addView(textView, j0f.e(-2, -1, rt7.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: g53
            public final /* synthetic */ k53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                k53 k53Var = this.b;
                switch (b4) {
                    case 0:
                        ((mib) k53Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        k53Var.f.l(true);
                        s53 s53Var2 = k53Var.h;
                        s53Var2.setRotated(false);
                        s53Var2.setMirrored(false);
                        s53Var2.b(0.0f);
                        k53Var.d.invalidate();
                        break;
                    default:
                        lfb lfbVar = k53Var.y;
                        if (lfbVar != null) {
                            lfbVar.m0 = new os6();
                            k53Var.f.a(k53Var.y.m0);
                            lfb lfbVar2 = k53Var.y;
                            lfbVar2.m0.z = lfbVar2.Q;
                        }
                        ((mib) k53Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.o());
        textView2.setBackground(lvb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(ag6.M0(2131751653, null));
        textView2.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        frameLayout2.addView(textView2, j0f.e(-2, -1, rt7.x1));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: g53
            public final /* synthetic */ k53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                k53 k53Var = this.b;
                switch (b4) {
                    case 0:
                        ((mib) k53Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        k53Var.f.l(true);
                        s53 s53Var2 = k53Var.h;
                        s53Var2.setRotated(false);
                        s53Var2.setMirrored(false);
                        s53Var2.b(0.0f);
                        k53Var.d.invalidate();
                        break;
                    default:
                        lfb lfbVar = k53Var.y;
                        if (lfbVar != null) {
                            lfbVar.m0 = new os6();
                            k53Var.f.a(k53Var.y.m0);
                            lfb lfbVar2 = k53Var.y;
                            lfbVar2.m0.z = lfbVar2.Q;
                        }
                        ((mib) k53Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(pl.o());
        textView3.setBackground(lvb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(ag6.M0(2131744283, null));
        textView3.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        frameLayout2.addView(textView3, j0f.e(-2, -1, rt7.B1));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: g53
            public final /* synthetic */ k53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                k53 k53Var = this.b;
                switch (b4) {
                    case 0:
                        ((mib) k53Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        k53Var.f.l(true);
                        s53 s53Var2 = k53Var.h;
                        s53Var2.setRotated(false);
                        s53Var2.setMirrored(false);
                        s53Var2.b(0.0f);
                        k53Var.d.invalidate();
                        break;
                    default:
                        lfb lfbVar = k53Var.y;
                        if (lfbVar != null) {
                            lfbVar.m0 = new os6();
                            k53Var.f.a(k53Var.y.m0);
                            lfb lfbVar2 = k53Var.y;
                            lfbVar2.m0.z = lfbVar2.Q;
                        }
                        ((mib) k53Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentHeight() {
        lfb lfbVar = this.y;
        if (lfbVar == null) {
            return 1;
        }
        int i = lfbVar.Q;
        qib qibVar = this.a;
        return (i == 90 || i == 270) ? qibVar.getContentWidth() : qibVar.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        lfb lfbVar = this.y;
        if (lfbVar == null) {
            return 1;
        }
        int i = lfbVar.Q;
        qib qibVar = this.a;
        return (i == 90 || i == 270) ? qibVar.getContentHeight() : qibVar.getContentWidth();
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
        this.f.setBottomPadding(pl.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        j53 j53Var = this.d;
        j53Var.setAlpha(f);
        j53Var.invalidate();
        h53 h53Var = this.f;
        CropAreaView cropAreaView = h53Var.a;
        CropAreaView cropAreaView2 = h53Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(lfb lfbVar) {
        if (lfbVar == null) {
            return;
        }
        this.y = lfbVar;
        this.E = false;
        h53 h53Var = this.f;
        h53Var.K = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        qib qibVar = this.a;
        qibVar.getLocationOnScreen(iArr);
        os6 os6Var = lfbVar.m0;
        if (os6Var == null) {
            os6Var = null;
        }
        h53Var.p(lfbVar.Q, this.x, os6Var);
        float rotation = h53Var.getRotation();
        s53 s53Var = this.h;
        s53Var.setRotation(rotation);
        um umVar = this.b;
        if (os6Var != null) {
            s53Var.b(os6Var.d);
            s53Var.setRotated(os6Var.k != 0);
            s53Var.setMirrored(os6Var.l);
            umVar.f(os6Var.l, false);
        } else {
            s53Var.b(0.0f);
            s53Var.setRotated(false);
            s53Var.setMirrored(false);
            umVar.getClass();
            umVar.e(false, 0.0f);
        }
        h53Var.r(false);
        this.c.e(true, r5.i);
        j53 j53Var = this.d;
        j53Var.setVisibility(0);
        j53Var.invalidate();
        qibVar.setCropEditorDrawing(this);
    }
}
