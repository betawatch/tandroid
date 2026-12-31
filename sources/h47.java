// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class h47 extends FrameLayout {
    public final nd0 a;
    public final wf0 b;
    public final kpa c;
    public final kpa d;
    public csb e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public h47(Context context, final i47 i47Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new nd0((wue) null);
        wf0 wf0Var = new wf0(getContext());
        this.b = wf0Var;
        kpa kpaVar = new kpa(getContext());
        this.c = kpaVar;
        kpa kpaVar2 = new kpa(getContext());
        this.d = kpaVar2;
        wf0Var.setRoundRadius(pm.M(23.0f));
        addView(wf0Var, g2i.d(46, 46.0f, rf6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        kpaVar.setGravity(rf6.a0 ? 5 : 3);
        final byte b = 1;
        kpaVar.setMaxLines(1);
        bwe.W(kpaVar, ave.A6, null);
        kpaVar.setTextSize(17);
        kpaVar.setTypeface(pm.o());
        boolean z2 = rf6.a0;
        addView(kpaVar, g2i.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        kpaVar2.setGravity(rf6.a0 ? 5 : 3);
        kpaVar2.setMaxLines(1);
        bwe.W(kpaVar2, ave.s6, null);
        kpaVar2.setTextSize(14);
        boolean z3 = rf6.a0;
        addView(kpaVar2, g2i.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = pm.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(sue.f(ave.xi, 16.0f));
        textView.setGravity((rf6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(rf6.M0(z ? 2131754371 : 2131754366, null));
        bwe.X(textView, ave.Bi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(pm.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: g47
            public final /* synthetic */ h47 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                i47 i47Var2 = i47Var;
                h47 h47Var = this.b;
                switch (b2) {
                    case 0:
                        csb csbVar = h47Var.e;
                        if (csbVar != null) {
                            i47Var2.d(csbVar, true);
                            break;
                        }
                        break;
                    default:
                        csb csbVar2 = h47Var.e;
                        if (csbVar2 != null) {
                            i47Var2.d(csbVar2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = rf6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, g2i.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float e = qp8.e(textView, textView.getPaint()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = pm.M(16.0f);
        textView2.setBackground(ave.h0(M2, M2, M2, M2, 0, ave.v0(null, ave.c6, false), -16777216));
        textView2.setGravity((rf6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(rf6.M0(2131751292, null));
        bwe.X(textView2, ave.h6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(pm.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: g47
            public final /* synthetic */ h47 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                i47 i47Var2 = i47Var;
                h47 h47Var = this.b;
                switch (b2) {
                    case 0:
                        csb csbVar = h47Var.e;
                        if (csbVar != null) {
                            i47Var2.d(csbVar, true);
                            break;
                        }
                        break;
                    default:
                        csb csbVar2 = h47Var.e;
                        if (csbVar2 != null) {
                            i47Var2.d(csbVar2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, pm.M(32.0f), rf6.a0 ? 5 : 3);
        layoutParams.topMargin = pm.M(62.0f);
        layoutParams.leftMargin = rf6.a0 ? 0 : (int) (pm.M(79.0f) + e);
        layoutParams.rightMargin = rf6.a0 ? (int) (e + pm.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public wf0 getAvatarImageView() {
        return this.b;
    }

    public csb getImporter() {
        return this.e;
    }

    public String getStatus() {
        return this.d.getText().toString();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f) {
            canvas.drawLine(rf6.a0 ? 0.0f : pm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(72.0f) : 0), getMeasuredHeight() - 1, ave.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(107.0f), TLObject.FLAG_30));
    }
}
