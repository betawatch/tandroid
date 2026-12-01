// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class q9a extends xu3 {
    public final /* synthetic */ ul0 F;
    public final /* synthetic */ int G;
    public final /* synthetic */ v9a H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9a(v9a v9aVar, Context context, vra vraVar, String str, int i, ysb ysbVar, ul0 ul0Var, int i2) {
        super(context, vraVar, str, true, i, ysbVar);
        this.H = v9aVar;
        this.F = ul0Var;
        this.G = i2;
    }

    @Override // xu3
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        v9a v9aVar = this.H;
        a87 a87Var = v9aVar.d2;
        TLRPC.MessageAction messageAction = v9aVar.c2;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            ((TLRPC.TL_messageActionStarGift) messageAction).message = tL_textWithEntities;
        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = (TLRPC.TL_messageActionGiftCode) messageAction;
            tL_messageActionGiftCode.flags |= 16;
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            tL_messageActionGiftCode.message = tL_textWithEntities;
        } else {
            if (!(messageAction instanceof TLRPC.TL_messageActionGiftPremium)) {
                return;
            }
            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium = (TLRPC.TL_messageActionGiftPremium) messageAction;
            tL_messageActionGiftPremium.flags |= 16;
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            tL_messageActionGiftPremium.message = tL_textWithEntities;
        }
        CharSequence[] charSequenceArr = {v9aVar.k2.getText()};
        tL_textWithEntities.entities = ov6.d0(this.G).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        a87Var.K5();
        v9aVar.b2.i0(a87Var, true);
        v9aVar.l2.O(true);
        v9aVar.W0(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = gl.M(10.0f);
        int measuredWidth = getMeasuredWidth() - gl.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        ul0 ul0Var = this.F;
        ul0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        ul0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // xu3, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(gl.M(16.0f), 0, gl.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
