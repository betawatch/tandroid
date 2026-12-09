// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l67 extends FrameLayout {
    public final zc0 a;
    public final lf0 b;
    public final qua c;
    public final qua d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public l67(Context context, final k67 k67Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new zc0((iwb) null);
        lf0 lf0Var = new lf0(getContext());
        this.b = lf0Var;
        qua quaVar = new qua(getContext());
        this.c = quaVar;
        qua quaVar2 = new qua(getContext());
        this.d = quaVar2;
        lf0Var.setRoundRadius(bm.M(23.0f));
        addView(lf0Var, k1f.d(46, 46.0f, kh6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        quaVar.setGravity(kh6.a0 ? 5 : 3);
        final byte b = 1;
        quaVar.setMaxLines(1);
        lxb.W(quaVar, nwb.G6, null);
        quaVar.setTextSize(17);
        quaVar.setTypeface(bm.o());
        boolean z2 = kh6.a0;
        addView(quaVar, k1f.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        quaVar2.setGravity(kh6.a0 ? 5 : 3);
        quaVar2.setMaxLines(1);
        lxb.W(quaVar2, nwb.y6, null);
        quaVar2.setTextSize(14);
        boolean z3 = kh6.a0;
        addView(quaVar2, k1f.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = bm.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(ewb.f(nwb.Di, 16.0f));
        textView.setGravity((kh6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(kh6.M0(z ? 2131754371 : 2131754366, null));
        lxb.X(textView, nwb.Hi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: j67
            public final /* synthetic */ l67 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                k67 k67Var2 = k67Var;
                l67 l67Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = l67Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((x67) k67Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = l67Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((x67) k67Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = kh6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, k1f.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = bm.M(16.0f);
        textView2.setBackground(nwb.i0(M2, M2, M2, M2, 0, nwb.x0(null, nwb.i6, false), -16777216));
        textView2.setGravity((kh6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(kh6.M0(2131751327, null));
        lxb.X(textView2, nwb.n6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(bm.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: j67
            public final /* synthetic */ l67 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                k67 k67Var2 = k67Var;
                l67 l67Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = l67Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((x67) k67Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = l67Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((x67) k67Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, bm.M(32.0f), kh6.a0 ? 5 : 3);
        layoutParams.topMargin = bm.M(62.0f);
        layoutParams.leftMargin = kh6.a0 ? 0 : (int) (bm.M(79.0f) + measureText);
        layoutParams.rightMargin = kh6.a0 ? (int) (measureText + bm.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public lf0 getAvatarImageView() {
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
            canvas.drawLine(kh6.a0 ? 0.0f : bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (kh6.a0 ? bm.M(72.0f) : 0), getMeasuredHeight() - 1, nwb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(107.0f), TLObject.FLAG_30));
    }
}
