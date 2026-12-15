// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class u67 extends FrameLayout {
    public final ad0 a;
    public final mf0 b;
    public final sva c;
    public final sva d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public u67(Context context, final t67 t67Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new ad0((rxb) null);
        mf0 mf0Var = new mf0(getContext());
        this.b = mf0Var;
        sva svaVar = new sva(getContext());
        this.c = svaVar;
        sva svaVar2 = new sva(getContext());
        this.d = svaVar2;
        mf0Var.setRoundRadius(bm.M(23.0f));
        addView(mf0Var, x2f.d(46, 46.0f, fi6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        svaVar.setGravity(fi6.a0 ? 5 : 3);
        final byte b = 1;
        svaVar.setMaxLines(1);
        xyb.W(svaVar, vxb.A6, null);
        svaVar.setTextSize(17);
        svaVar.setTypeface(bm.o());
        boolean z2 = fi6.a0;
        addView(svaVar, x2f.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        svaVar2.setGravity(fi6.a0 ? 5 : 3);
        svaVar2.setMaxLines(1);
        xyb.W(svaVar2, vxb.s6, null);
        svaVar2.setTextSize(14);
        boolean z3 = fi6.a0;
        addView(svaVar2, x2f.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = bm.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(nxb.f(vxb.xi, 16.0f));
        textView.setGravity((fi6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(fi6.M0(z ? 2131754371 : 2131754366, null));
        xyb.X(textView, vxb.Bi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: s67
            public final /* synthetic */ u67 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                t67 t67Var2 = t67Var;
                u67 u67Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = u67Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((g77) t67Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = u67Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((g77) t67Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = fi6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, x2f.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = bm.M(16.0f);
        textView2.setBackground(vxb.g0(M2, M2, M2, M2, 0, vxb.v0(null, vxb.c6, false), -16777216));
        textView2.setGravity((fi6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(fi6.M0(2131751328, null));
        xyb.X(textView2, vxb.h6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(bm.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: s67
            public final /* synthetic */ u67 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                t67 t67Var2 = t67Var;
                u67 u67Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = u67Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((g77) t67Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = u67Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((g77) t67Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, bm.M(32.0f), fi6.a0 ? 5 : 3);
        layoutParams.topMargin = bm.M(62.0f);
        layoutParams.leftMargin = fi6.a0 ? 0 : (int) (bm.M(79.0f) + measureText);
        layoutParams.rightMargin = fi6.a0 ? (int) (measureText + bm.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public mf0 getAvatarImageView() {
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
            canvas.drawLine(fi6.a0 ? 0.0f : bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fi6.a0 ? bm.M(72.0f) : 0), getMeasuredHeight() - 1, vxb.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(107.0f), TLObject.FLAG_30));
    }
}
