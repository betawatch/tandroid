// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class q27 extends FrameLayout {
    public final rc0 a;
    public final df0 b;
    public final yoa c;
    public final yoa d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public q27(Context context, final p27 p27Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new rc0((wqb) null);
        df0 df0Var = new df0(getContext());
        this.b = df0Var;
        yoa yoaVar = new yoa(getContext());
        this.c = yoaVar;
        yoa yoaVar2 = new yoa(getContext());
        this.d = yoaVar2;
        df0Var.setRoundRadius(hm.L(23.0f));
        addView(df0Var, dve.d(46, 46.0f, nd6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        yoaVar.setGravity(nd6.a0 ? 5 : 3);
        final byte b = 1;
        yoaVar.setMaxLines(1);
        asb.W(yoaVar, brb.G6, null);
        yoaVar.setTextSize(17);
        yoaVar.setTypeface(hm.o());
        boolean z2 = nd6.a0;
        addView(yoaVar, dve.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        yoaVar2.setGravity(nd6.a0 ? 5 : 3);
        yoaVar2.setMaxLines(1);
        asb.W(yoaVar2, brb.y6, null);
        yoaVar2.setTextSize(14);
        boolean z3 = nd6.a0;
        addView(yoaVar2, dve.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int L = hm.L(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(sqb.f(brb.Fi, 16.0f));
        textView.setGravity((nd6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(L, 0, L, 0);
        textView.setText(nd6.M0(z ? 2131754371 : 2131754366, null));
        asb.X(textView, brb.Ji, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(hm.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: o27
            public final /* synthetic */ q27 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                p27 p27Var2 = p27Var;
                q27 q27Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = q27Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((c37) p27Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = q27Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((c37) p27Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = nd6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, dve.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (L << 1);
        TextView textView2 = new TextView(getContext());
        int L2 = hm.L(16.0f);
        textView2.setBackground(brb.i0(L2, L2, L2, L2, 0, brb.w0(null, brb.i6, false), -16777216));
        textView2.setGravity((nd6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(L, 0, L, 0);
        textView2.setText(nd6.M0(2131751302, null));
        asb.X(textView2, brb.n6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(hm.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: o27
            public final /* synthetic */ q27 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                p27 p27Var2 = p27Var;
                q27 q27Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = q27Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((c37) p27Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = q27Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((c37) p27Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, hm.L(32.0f), nd6.a0 ? 5 : 3);
        layoutParams.topMargin = hm.L(62.0f);
        layoutParams.leftMargin = nd6.a0 ? 0 : (int) (hm.L(79.0f) + measureText);
        layoutParams.rightMargin = nd6.a0 ? (int) (measureText + hm.L(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public df0 getAvatarImageView() {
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
            canvas.drawLine(nd6.a0 ? 0.0f : hm.L(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(72.0f) : 0), getMeasuredHeight() - 1, brb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(107.0f), TLObject.FLAG_30));
    }
}
