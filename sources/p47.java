// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class p47 extends FrameLayout {
    public final oc0 a;
    public final af0 b;
    public final tra c;
    public final tra d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public p47(Context context, final o47 o47Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new oc0((rtb) null);
        af0 af0Var = new af0(getContext());
        this.b = af0Var;
        tra traVar = new tra(getContext());
        this.c = traVar;
        tra traVar2 = new tra(getContext());
        this.d = traVar2;
        af0Var.setRoundRadius(ol.M(23.0f));
        addView(af0Var, sye.d(46, 46.0f, of6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        traVar.setGravity(of6.a0 ? 5 : 3);
        final byte b = 1;
        traVar.setMaxLines(1);
        uub.W(traVar, wtb.G6, null);
        traVar.setTextSize(17);
        traVar.setTypeface(ol.o());
        boolean z2 = of6.a0;
        addView(traVar, sye.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        traVar2.setGravity(of6.a0 ? 5 : 3);
        traVar2.setMaxLines(1);
        uub.W(traVar2, wtb.y6, null);
        traVar2.setTextSize(14);
        boolean z3 = of6.a0;
        addView(traVar2, sye.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = ol.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(ntb.f(wtb.Fi, 16.0f));
        textView.setGravity((of6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(of6.M0(z ? 2131754371 : 2131754366, null));
        uub.X(textView, wtb.Ji, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(ol.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: n47
            public final /* synthetic */ p47 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                o47 o47Var2 = o47Var;
                p47 p47Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = p47Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((b57) o47Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = p47Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((b57) o47Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = of6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, sye.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = ol.M(16.0f);
        textView2.setBackground(wtb.i0(M2, M2, M2, M2, 0, wtb.w0(null, wtb.i6, false), -16777216));
        textView2.setGravity((of6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(of6.M0(2131751326, null));
        uub.X(textView2, wtb.n6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(ol.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: n47
            public final /* synthetic */ p47 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                o47 o47Var2 = o47Var;
                p47 p47Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = p47Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((b57) o47Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = p47Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((b57) o47Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, ol.M(32.0f), of6.a0 ? 5 : 3);
        layoutParams.topMargin = ol.M(62.0f);
        layoutParams.leftMargin = of6.a0 ? 0 : (int) (ol.M(79.0f) + measureText);
        layoutParams.rightMargin = of6.a0 ? (int) (measureText + ol.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public af0 getAvatarImageView() {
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
            canvas.drawLine(of6.a0 ? 0.0f : ol.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (of6.a0 ? ol.M(72.0f) : 0), getMeasuredHeight() - 1, wtb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(107.0f), TLObject.FLAG_30));
    }
}
