// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qc7 extends FrameLayout {
    public final ld0 a;
    public final xf0 b;
    public final t3b c;
    public final t3b d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public qc7(Context context, final pc7 pc7Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new ld0((f6c) null);
        xf0 xf0Var = new xf0(getContext());
        this.b = xf0Var;
        t3b t3bVar = new t3b(getContext());
        this.c = t3bVar;
        t3b t3bVar2 = new t3b(getContext());
        this.d = t3bVar2;
        xf0Var.setRoundRadius(cm.M(23.0f));
        addView(xf0Var, zdf.d(46, 46.0f, on6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        t3bVar.setGravity(on6.a0 ? 5 : 3);
        final byte b = 1;
        t3bVar.setMaxLines(1);
        m7c.W(t3bVar, j6c.A6, null);
        t3bVar.setTextSize(17);
        t3bVar.setTypeface(cm.o());
        boolean z2 = on6.a0;
        addView(t3bVar, zdf.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        t3bVar2.setGravity(on6.a0 ? 5 : 3);
        t3bVar2.setMaxLines(1);
        m7c.W(t3bVar2, j6c.s6, null);
        t3bVar2.setTextSize(14);
        boolean z3 = on6.a0;
        addView(t3bVar2, zdf.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = cm.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(b6c.f(j6c.xi, 16.0f));
        textView.setGravity((on6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(on6.M0(z ? 2131754371 : 2131754366, null));
        m7c.X(textView, j6c.Bi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(cm.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: oc7
            public final /* synthetic */ qc7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                pc7 pc7Var2 = pc7Var;
                qc7 qc7Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = qc7Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((cd7) pc7Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = qc7Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((cd7) pc7Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = on6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, zdf.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = cm.M(16.0f);
        textView2.setBackground(j6c.g0(M2, M2, M2, M2, 0, j6c.v0(null, j6c.c6, false), -16777216));
        textView2.setGravity((on6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(on6.M0(2131751328, null));
        m7c.X(textView2, j6c.h6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(cm.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: oc7
            public final /* synthetic */ qc7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                pc7 pc7Var2 = pc7Var;
                qc7 qc7Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = qc7Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((cd7) pc7Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = qc7Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((cd7) pc7Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, cm.M(32.0f), on6.a0 ? 5 : 3);
        layoutParams.topMargin = cm.M(62.0f);
        layoutParams.leftMargin = on6.a0 ? 0 : (int) (cm.M(79.0f) + measureText);
        layoutParams.rightMargin = on6.a0 ? (int) (measureText + cm.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public xf0 getAvatarImageView() {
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
            canvas.drawLine(on6.a0 ? 0.0f : cm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (on6.a0 ? cm.M(72.0f) : 0), getMeasuredHeight() - 1, j6c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(107.0f), TLObject.FLAG_30));
    }
}
