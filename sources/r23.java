// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class r23 extends FrameLayout {
    public boolean H;
    public final u8b a;
    public final un b;
    public final un c;
    public final q23 d;
    public final FrameLayout e;
    public final o23 f;
    public final z23 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final a33 x;
    public s5b y;

    public r23(Context context, u8b u8bVar) {
        super(context);
        this.r = 0.0f;
        final byte b = 2;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new a33();
        this.a = u8bVar;
        q23 q23Var = new q23(this, context);
        this.d = q23Var;
        q33 q33Var = q33.h;
        this.b = new un(q23Var, 0L, 320L, q33Var);
        this.c = new un(this, 0L, 360L, q33Var);
        final byte b2 = 0;
        o23 o23Var = new o23(this, context, b2);
        this.f = o23Var;
        o23Var.setListener(new yhg(this, (byte) 23));
        addView(o23Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, f2i.e(-1, -1, jq7.D1));
        z23 z23Var = new z23(context);
        this.h = z23Var;
        z23Var.setListener(new p23(this, b2));
        frameLayout.addView(z23Var, f2i.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, f2i.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        final byte b3 = 1;
        sr2.s(textView, 1, 14.0f);
        textView.setBackground(eve.d0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(md6.M0(2131752532, null));
        textView.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        frameLayout2.addView(textView, f2i.e(-2, -1, jq7.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: n23
            public final /* synthetic */ r23 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                r23 r23Var = this.b;
                switch (b4) {
                    case 0:
                        ((q8b) r23Var).I.l0(-1, false, true);
                        break;
                    case 1:
                        r23Var.f.l(true);
                        z23 z23Var2 = r23Var.h;
                        z23Var2.setRotated(false);
                        z23Var2.setMirrored(false);
                        z23Var2.b(0.0f);
                        r23Var.d.invalidate();
                        break;
                    default:
                        s5b s5bVar = r23Var.y;
                        if (s5bVar != null) {
                            s5bVar.m0 = new op6();
                            r23Var.f.a(r23Var.y.m0);
                            s5b s5bVar2 = r23Var.y;
                            s5bVar2.m0.z = s5bVar2.Q;
                        }
                        ((q8b) r23Var).I.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setBackground(eve.d0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(md6.M0(2131751619, null));
        textView2.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        frameLayout2.addView(textView2, f2i.e(-2, -1, jq7.x1));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: n23
            public final /* synthetic */ r23 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                r23 r23Var = this.b;
                switch (b4) {
                    case 0:
                        ((q8b) r23Var).I.l0(-1, false, true);
                        break;
                    case 1:
                        r23Var.f.l(true);
                        z23 z23Var2 = r23Var.h;
                        z23Var2.setRotated(false);
                        z23Var2.setMirrored(false);
                        z23Var2.b(0.0f);
                        r23Var.d.invalidate();
                        break;
                    default:
                        s5b s5bVar = r23Var.y;
                        if (s5bVar != null) {
                            s5bVar.m0 = new op6();
                            r23Var.f.a(r23Var.y.m0);
                            s5b s5bVar2 = r23Var.y;
                            s5bVar2.m0.z = s5bVar2.Q;
                        }
                        ((q8b) r23Var).I.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(pm.o());
        textView3.setBackground(eve.d0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(md6.M0(2131744067, null));
        textView3.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        frameLayout2.addView(textView3, f2i.e(-2, -1, jq7.B1));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: n23
            public final /* synthetic */ r23 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                r23 r23Var = this.b;
                switch (b4) {
                    case 0:
                        ((q8b) r23Var).I.l0(-1, false, true);
                        break;
                    case 1:
                        r23Var.f.l(true);
                        z23 z23Var2 = r23Var.h;
                        z23Var2.setRotated(false);
                        z23Var2.setMirrored(false);
                        z23Var2.b(0.0f);
                        r23Var.d.invalidate();
                        break;
                    default:
                        s5b s5bVar = r23Var.y;
                        if (s5bVar != null) {
                            s5bVar.m0 = new op6();
                            r23Var.f.a(r23Var.y.m0);
                            s5b s5bVar2 = r23Var.y;
                            s5bVar2.m0.z = s5bVar2.Q;
                        }
                        ((q8b) r23Var).I.l0(-1, false, true);
                        break;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentHeight() {
        s5b s5bVar = this.y;
        if (s5bVar == null) {
            return 1;
        }
        int i = s5bVar.Q;
        u8b u8bVar = this.a;
        return (i == 90 || i == 270) ? u8bVar.getContentWidth() : u8bVar.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        s5b s5bVar = this.y;
        if (s5bVar == null) {
            return 1;
        }
        int i = s5bVar.Q;
        u8b u8bVar = this.a;
        return (i == 90 || i == 270) ? u8bVar.getContentHeight() : u8bVar.getContentWidth();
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
        this.f.setBottomPadding(pm.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        q23 q23Var = this.d;
        q23Var.setAlpha(f);
        q23Var.invalidate();
        o23 o23Var = this.f;
        CropAreaView cropAreaView = o23Var.a;
        CropAreaView cropAreaView2 = o23Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(s5b s5bVar) {
        if (s5bVar == null) {
            return;
        }
        this.y = s5bVar;
        this.H = false;
        o23 o23Var = this.f;
        o23Var.N = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        u8b u8bVar = this.a;
        u8bVar.getLocationOnScreen(iArr);
        op6 op6Var = s5bVar.m0;
        if (op6Var == null) {
            op6Var = null;
        }
        o23Var.p(s5bVar.Q, this.x, op6Var);
        float rotation = o23Var.getRotation();
        z23 z23Var = this.h;
        z23Var.setRotation(rotation);
        un unVar = this.b;
        if (op6Var != null) {
            z23Var.b(op6Var.d);
            z23Var.setRotated(op6Var.k != 0);
            z23Var.setMirrored(op6Var.l);
            unVar.g(op6Var.l, false);
        } else {
            z23Var.b(0.0f);
            z23Var.setRotated(false);
            z23Var.setMirrored(false);
            unVar.getClass();
            unVar.f(false, 0.0f);
        }
        o23Var.r(false);
        this.c.f(true, r5.i);
        q23 q23Var = this.d;
        q23Var.setVisibility(0);
        q23Var.invalidate();
        u8bVar.setCropEditorDrawing(this);
    }
}
