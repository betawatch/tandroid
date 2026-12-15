// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class a77 extends FrameLayout {
    public final ad0 a;
    public final mf0 b;
    public final yva c;
    public final yva d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public a77(Context context, final z67 z67Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new ad0((cyb) null);
        mf0 mf0Var = new mf0(getContext());
        this.b = mf0Var;
        yva yvaVar = new yva(getContext());
        this.c = yvaVar;
        yva yvaVar2 = new yva(getContext());
        this.d = yvaVar2;
        mf0Var.setRoundRadius(bm.M(23.0f));
        addView(mf0Var, l3f.d(46, 46.0f, ki6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        yvaVar.setGravity(ki6.a0 ? 5 : 3);
        final byte b = 1;
        yvaVar.setMaxLines(1);
        izb.W(yvaVar, gyb.A6, null);
        yvaVar.setTextSize(17);
        yvaVar.setTypeface(bm.o());
        boolean z2 = ki6.a0;
        addView(yvaVar, l3f.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        yvaVar2.setGravity(ki6.a0 ? 5 : 3);
        yvaVar2.setMaxLines(1);
        izb.W(yvaVar2, gyb.s6, null);
        yvaVar2.setTextSize(14);
        boolean z3 = ki6.a0;
        addView(yvaVar2, l3f.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = bm.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(yxb.f(gyb.xi, 16.0f));
        textView.setGravity((ki6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(ki6.M0(z ? 2131754371 : 2131754366, null));
        izb.X(textView, gyb.Bi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: y67
            public final /* synthetic */ a77 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                z67 z67Var2 = z67Var;
                a77 a77Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = a77Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((m77) z67Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = a77Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((m77) z67Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = ki6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, l3f.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = bm.M(16.0f);
        textView2.setBackground(gyb.g0(M2, M2, M2, M2, 0, gyb.v0(null, gyb.c6, false), -16777216));
        textView2.setGravity((ki6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(ki6.M0(2131751328, null));
        izb.X(textView2, gyb.h6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(bm.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: y67
            public final /* synthetic */ a77 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                z67 z67Var2 = z67Var;
                a77 a77Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = a77Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((m77) z67Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = a77Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((m77) z67Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, bm.M(32.0f), ki6.a0 ? 5 : 3);
        layoutParams.topMargin = bm.M(62.0f);
        layoutParams.leftMargin = ki6.a0 ? 0 : (int) (bm.M(79.0f) + measureText);
        layoutParams.rightMargin = ki6.a0 ? (int) (measureText + bm.M(79.0f)) : 0;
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
            canvas.drawLine(ki6.a0 ? 0.0f : bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? bm.M(72.0f) : 0), getMeasuredHeight() - 1, gyb.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(107.0f), TLObject.FLAG_30));
    }
}
