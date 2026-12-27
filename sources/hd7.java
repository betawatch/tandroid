// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hd7 extends FrameLayout {
    public final je0 a;
    public final vg0 b;
    public final j4b c;
    public final j4b d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public hd7(Context context, final gd7 gd7Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new je0((bqd) null);
        vg0 vg0Var = new vg0(getContext());
        this.b = vg0Var;
        j4b j4bVar = new j4b(getContext());
        this.c = j4bVar;
        j4b j4bVar2 = new j4b(getContext());
        this.d = j4bVar2;
        vg0Var.setRoundRadius(an.M(23.0f));
        addView(vg0Var, hyg.d(46, 46.0f, oo6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        j4bVar.setGravity(oo6.a0 ? 5 : 3);
        final byte b = 1;
        j4bVar.setMaxLines(1);
        hrd.W(j4bVar, fqd.A6, null);
        j4bVar.setTextSize(17);
        j4bVar.setTypeface(an.o());
        boolean z2 = oo6.a0;
        addView(j4bVar, hyg.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        j4bVar2.setGravity(oo6.a0 ? 5 : 3);
        j4bVar2.setMaxLines(1);
        hrd.W(j4bVar2, fqd.s6, null);
        j4bVar2.setTextSize(14);
        boolean z3 = oo6.a0;
        addView(j4bVar2, hyg.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = an.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(xpd.f(fqd.xi, 16.0f));
        textView.setGravity((oo6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(oo6.M0(z ? 2131754371 : 2131754366, null));
        hrd.X(textView, fqd.Bi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(an.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: fd7
            public final /* synthetic */ hd7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                gd7 gd7Var2 = gd7Var;
                hd7 hd7Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = hd7Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((ud7) gd7Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = hd7Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((ud7) gd7Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = oo6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, hyg.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float e = g09.e(textView, textView.getPaint()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = an.M(16.0f);
        textView2.setBackground(fqd.h0(M2, M2, M2, M2, 0, fqd.v0(null, fqd.c6, false), -16777216));
        textView2.setGravity((oo6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(oo6.M0(2131751292, null));
        hrd.X(textView2, fqd.h6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(an.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: fd7
            public final /* synthetic */ hd7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                gd7 gd7Var2 = gd7Var;
                hd7 hd7Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = hd7Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((ud7) gd7Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = hd7Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((ud7) gd7Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, an.M(32.0f), oo6.a0 ? 5 : 3);
        layoutParams.topMargin = an.M(62.0f);
        layoutParams.leftMargin = oo6.a0 ? 0 : (int) (an.M(79.0f) + e);
        layoutParams.rightMargin = oo6.a0 ? (int) (e + an.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public vg0 getAvatarImageView() {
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
            canvas.drawLine(oo6.a0 ? 0.0f : an.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(72.0f) : 0), getMeasuredHeight() - 1, fqd.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(107.0f), TLObject.FLAG_30));
    }
}
