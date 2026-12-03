// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class q47 extends FrameLayout {
    public final oc0 a;
    public final af0 b;
    public final ura c;
    public final ura d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public q47(Context context, final p47 p47Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new oc0((stb) null);
        af0 af0Var = new af0(getContext());
        this.b = af0Var;
        ura uraVar = new ura(getContext());
        this.c = uraVar;
        ura uraVar2 = new ura(getContext());
        this.d = uraVar2;
        af0Var.setRoundRadius(ol.M(23.0f));
        addView(af0Var, tye.d(46, 46.0f, pf6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        uraVar.setGravity(pf6.a0 ? 5 : 3);
        final byte b = 1;
        uraVar.setMaxLines(1);
        vub.W(uraVar, xtb.G6, null);
        uraVar.setTextSize(17);
        uraVar.setTypeface(ol.o());
        boolean z2 = pf6.a0;
        addView(uraVar, tye.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        uraVar2.setGravity(pf6.a0 ? 5 : 3);
        uraVar2.setMaxLines(1);
        vub.W(uraVar2, xtb.y6, null);
        uraVar2.setTextSize(14);
        boolean z3 = pf6.a0;
        addView(uraVar2, tye.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = ol.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(otb.f(xtb.Fi, 16.0f));
        textView.setGravity((pf6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(pf6.M0(z ? 2131754371 : 2131754366, null));
        vub.X(textView, xtb.Ji, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(ol.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: o47
            public final /* synthetic */ q47 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                p47 p47Var2 = p47Var;
                q47 q47Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = q47Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((c57) p47Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = q47Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((c57) p47Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = pf6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, tye.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = ol.M(16.0f);
        textView2.setBackground(xtb.i0(M2, M2, M2, M2, 0, xtb.w0(null, xtb.i6, false), -16777216));
        textView2.setGravity((pf6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(pf6.M0(2131751326, null));
        vub.X(textView2, xtb.n6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(ol.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: o47
            public final /* synthetic */ q47 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                p47 p47Var2 = p47Var;
                q47 q47Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = q47Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((c57) p47Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = q47Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((c57) p47Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, ol.M(32.0f), pf6.a0 ? 5 : 3);
        layoutParams.topMargin = ol.M(62.0f);
        layoutParams.leftMargin = pf6.a0 ? 0 : (int) (ol.M(79.0f) + measureText);
        layoutParams.rightMargin = pf6.a0 ? (int) (measureText + ol.M(79.0f)) : 0;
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
            canvas.drawLine(pf6.a0 ? 0.0f : ol.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (pf6.a0 ? ol.M(72.0f) : 0), getMeasuredHeight() - 1, xtb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(107.0f), TLObject.FLAG_30));
    }
}
