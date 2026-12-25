// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class od7 extends FrameLayout {
    public final le0 a;
    public final yg0 b;
    public final q4b c;
    public final q4b d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public od7(Context context, final nd7 nd7Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new le0((z6c) null);
        yg0 yg0Var = new yg0(getContext());
        this.b = yg0Var;
        q4b q4bVar = new q4b(getContext());
        this.c = q4bVar;
        q4b q4bVar2 = new q4b(getContext());
        this.d = q4bVar2;
        yg0Var.setRoundRadius(cn.M(23.0f));
        addView(yg0Var, eff.d(46, 46.0f, uo6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        q4bVar.setGravity(uo6.a0 ? 5 : 3);
        final byte b = 1;
        q4bVar.setMaxLines(1);
        f8c.W(q4bVar, d7c.A6, null);
        q4bVar.setTextSize(17);
        q4bVar.setTypeface(cn.o());
        boolean z2 = uo6.a0;
        addView(q4bVar, eff.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        q4bVar2.setGravity(uo6.a0 ? 5 : 3);
        q4bVar2.setMaxLines(1);
        f8c.W(q4bVar2, d7c.s6, null);
        q4bVar2.setTextSize(14);
        boolean z3 = uo6.a0;
        addView(q4bVar2, eff.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = cn.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(v6c.f(d7c.xi, 16.0f));
        textView.setGravity((uo6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(uo6.M0(z ? 2131754371 : 2131754366, null));
        f8c.X(textView, d7c.Bi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(cn.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: md7
            public final /* synthetic */ od7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                nd7 nd7Var2 = nd7Var;
                od7 od7Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = od7Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((be7) nd7Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = od7Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((be7) nd7Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = uo6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, eff.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float e = k09.e(textView, textView.getPaint()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = cn.M(16.0f);
        textView2.setBackground(d7c.h0(M2, M2, M2, M2, 0, d7c.v0(null, d7c.c6, false), -16777216));
        textView2.setGravity((uo6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(uo6.M0(2131751292, null));
        f8c.X(textView2, d7c.h6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(cn.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: md7
            public final /* synthetic */ od7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                nd7 nd7Var2 = nd7Var;
                od7 od7Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = od7Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((be7) nd7Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = od7Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((be7) nd7Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, cn.M(32.0f), uo6.a0 ? 5 : 3);
        layoutParams.topMargin = cn.M(62.0f);
        layoutParams.leftMargin = uo6.a0 ? 0 : (int) (cn.M(79.0f) + e);
        layoutParams.rightMargin = uo6.a0 ? (int) (e + cn.M(79.0f)) : 0;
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
            canvas.drawLine(uo6.a0 ? 0.0f : cn.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (uo6.a0 ? cn.M(72.0f) : 0), getMeasuredHeight() - 1, d7c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(107.0f), TLObject.FLAG_30));
    }
}
