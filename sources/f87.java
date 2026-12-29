// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class f87 extends FrameLayout {
    public final sd0 a;
    public final cg0 b;
    public final bwa c;
    public final bwa d;
    public myb e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public f87(Context context, final e87 e87Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new sd0((ule) null);
        cg0 cg0Var = new cg0(getContext());
        this.b = cg0Var;
        bwa bwaVar = new bwa(getContext());
        this.c = bwaVar;
        bwa bwaVar2 = new bwa(getContext());
        this.d = bwaVar2;
        cg0Var.setRoundRadius(nm.M(23.0f));
        addView(cg0Var, euh.d(46, 46.0f, fj6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        bwaVar.setGravity(fj6.a0 ? 5 : 3);
        final byte b = 1;
        bwaVar.setMaxLines(1);
        ane.W(bwaVar, yle.A6, null);
        bwaVar.setTextSize(17);
        bwaVar.setTypeface(nm.o());
        boolean z2 = fj6.a0;
        addView(bwaVar, euh.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        bwaVar2.setGravity(fj6.a0 ? 5 : 3);
        bwaVar2.setMaxLines(1);
        ane.W(bwaVar2, yle.s6, null);
        bwaVar2.setTextSize(14);
        boolean z3 = fj6.a0;
        addView(bwaVar2, euh.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = nm.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(qle.f(yle.xi, 16.0f));
        textView.setGravity((fj6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(fj6.M0(z ? 2131754371 : 2131754366, null));
        ane.X(textView, yle.Bi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(nm.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: d87
            public final /* synthetic */ f87 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                e87 e87Var2 = e87Var;
                f87 f87Var = this.b;
                switch (b2) {
                    case 0:
                        myb mybVar = f87Var.e;
                        if (mybVar != null) {
                            ((q87) e87Var2).d(mybVar, true);
                            break;
                        }
                        break;
                    default:
                        myb mybVar2 = f87Var.e;
                        if (mybVar2 != null) {
                            ((q87) e87Var2).d(mybVar2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = fj6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, euh.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float e = nu8.e(textView, textView.getPaint()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = nm.M(16.0f);
        textView2.setBackground(yle.h0(M2, M2, M2, M2, 0, yle.v0(null, yle.c6, false), -16777216));
        textView2.setGravity((fj6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(fj6.M0(2131751292, null));
        ane.X(textView2, yle.h6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(nm.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: d87
            public final /* synthetic */ f87 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                e87 e87Var2 = e87Var;
                f87 f87Var = this.b;
                switch (b2) {
                    case 0:
                        myb mybVar = f87Var.e;
                        if (mybVar != null) {
                            ((q87) e87Var2).d(mybVar, true);
                            break;
                        }
                        break;
                    default:
                        myb mybVar2 = f87Var.e;
                        if (mybVar2 != null) {
                            ((q87) e87Var2).d(mybVar2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, nm.M(32.0f), fj6.a0 ? 5 : 3);
        layoutParams.topMargin = nm.M(62.0f);
        layoutParams.leftMargin = fj6.a0 ? 0 : (int) (nm.M(79.0f) + e);
        layoutParams.rightMargin = fj6.a0 ? (int) (e + nm.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public cg0 getAvatarImageView() {
        return this.b;
    }

    public myb getImporter() {
        return this.e;
    }

    public String getStatus() {
        return this.d.getText().toString();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f) {
            canvas.drawLine(fj6.a0 ? 0.0f : nm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(72.0f) : 0), getMeasuredHeight() - 1, yle.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(107.0f), TLObject.FLAG_30));
    }
}
