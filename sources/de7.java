// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class de7 extends FrameLayout {
    public final le0 a;
    public final yg0 b;
    public final p5b c;
    public final p5b d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public de7(Context context, final ce7 ce7Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new le0((h8c) null);
        yg0 yg0Var = new yg0(getContext());
        this.b = yg0Var;
        p5b p5bVar = new p5b(getContext());
        this.c = p5bVar;
        p5b p5bVar2 = new p5b(getContext());
        this.d = p5bVar2;
        yg0Var.setRoundRadius(cn.M(23.0f));
        addView(yg0Var, mgf.d(46, 46.0f, xo6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        p5bVar.setGravity(xo6.a0 ? 5 : 3);
        final byte b = 1;
        p5bVar.setMaxLines(1);
        n9c.W(p5bVar, l8c.A6, null);
        p5bVar.setTextSize(17);
        p5bVar.setTypeface(cn.o());
        boolean z2 = xo6.a0;
        addView(p5bVar, mgf.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        p5bVar2.setGravity(xo6.a0 ? 5 : 3);
        p5bVar2.setMaxLines(1);
        n9c.W(p5bVar2, l8c.s6, null);
        p5bVar2.setTextSize(14);
        boolean z3 = xo6.a0;
        addView(p5bVar2, mgf.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = cn.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(d8c.f(l8c.xi, 16.0f));
        textView.setGravity((xo6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(xo6.M0(z ? 2131754371 : 2131754366, null));
        n9c.X(textView, l8c.Bi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(cn.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: be7
            public final /* synthetic */ de7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                ce7 ce7Var2 = ce7Var;
                de7 de7Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = de7Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((qe7) ce7Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = de7Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((qe7) ce7Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = xo6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, mgf.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float e = j19.e(textView, textView.getPaint()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = cn.M(16.0f);
        textView2.setBackground(l8c.h0(M2, M2, M2, M2, 0, l8c.v0(null, l8c.c6, false), -16777216));
        textView2.setGravity((xo6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(xo6.M0(2131751292, null));
        n9c.X(textView2, l8c.h6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(cn.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: be7
            public final /* synthetic */ de7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ce7 ce7Var2 = ce7Var;
                de7 de7Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = de7Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((qe7) ce7Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = de7Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((qe7) ce7Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, cn.M(32.0f), xo6.a0 ? 5 : 3);
        layoutParams.topMargin = cn.M(62.0f);
        layoutParams.leftMargin = xo6.a0 ? 0 : (int) (cn.M(79.0f) + e);
        layoutParams.rightMargin = xo6.a0 ? (int) (e + cn.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public yg0 getAvatarImageView() {
        return this.b;
    }

    public TLRPC.TL_chatInviteImporter getImporter() {
        return this.e;
    }

    public String getStatus() {
        return this.d.getText().toString();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f) {
            canvas.drawLine(xo6.a0 ? 0.0f : cn.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? cn.M(72.0f) : 0), getMeasuredHeight() - 1, l8c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(107.0f), TLObject.FLAG_30));
    }
}
