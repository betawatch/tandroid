// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qda extends mw3 {
    public final /* synthetic */ rm0 F;
    public final /* synthetic */ int G;
    public final /* synthetic */ vda H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qda(vda vdaVar, Context context, jwa jwaVar, String str, int i, rxb rxbVar, rm0 rm0Var, int i2) {
        super(context, jwaVar, str, true, i, rxbVar);
        this.H = vdaVar;
        this.F = rm0Var;
        this.G = i2;
    }

    @Override // mw3
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        vda vdaVar = this.H;
        xa7 xa7Var = vdaVar.d2;
        TLRPC.MessageAction messageAction = vdaVar.c2;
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
        CharSequence[] charSequenceArr = {vdaVar.k2.getText()};
        tL_textWithEntities.entities = my6.d0(this.G).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        xa7Var.P5();
        vdaVar.b2.e0(xa7Var, true);
        vdaVar.l2.O(true);
        vdaVar.W0(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = bm.M(10.0f);
        int measuredWidth = getMeasuredWidth() - bm.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        rm0 rm0Var = this.F;
        rm0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        rm0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // mw3, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(bm.M(16.0f), 0, bm.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
