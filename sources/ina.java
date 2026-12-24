// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ina extends k04 {
    public final /* synthetic */ io0 I;
    public final /* synthetic */ int J;
    public final /* synthetic */ nna K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ina(nna nnaVar, Context context, i6b i6bVar, String str, int i, h8c h8cVar, io0 io0Var, int i2) {
        super(context, i6bVar, str, true, i, h8cVar);
        this.K = nnaVar;
        this.I = io0Var;
        this.J = i2;
    }

    @Override // k04
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        nna nnaVar = this.K;
        fi7 fi7Var = nnaVar.g2;
        TLRPC.MessageAction messageAction = nnaVar.f2;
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
        CharSequence[] charSequenceArr = {nnaVar.n2.getText()};
        tL_textWithEntities.entities = x57.e0(this.J).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        fi7Var.Z5();
        nnaVar.e2.c0(fi7Var, true);
        nnaVar.o2.O(true);
        nnaVar.X0(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = cn.M(10.0f);
        int measuredWidth = getMeasuredWidth() - cn.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        io0 io0Var = this.I;
        io0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        io0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // k04, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(cn.M(16.0f), 0, cn.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
