// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class gaa extends qv3 {
    public final /* synthetic */ gm0 F;
    public final /* synthetic */ int G;
    public final /* synthetic */ laa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gaa(laa laaVar, Context context, psa psaVar, String str, int i, stb stbVar, gm0 gm0Var, int i2) {
        super(context, psaVar, str, true, i, stbVar);
        this.H = laaVar;
        this.F = gm0Var;
        this.G = i2;
    }

    @Override // qv3
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        laa laaVar = this.H;
        t87 t87Var = laaVar.d2;
        TLRPC.MessageAction messageAction = laaVar.c2;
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
        CharSequence[] charSequenceArr = {laaVar.k2.getText()};
        tL_textWithEntities.entities = hw6.d0(this.G).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        t87Var.L5();
        laaVar.b2.j0(t87Var, true);
        laaVar.l2.O(true);
        laaVar.W0(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = ol.M(10.0f);
        int measuredWidth = getMeasuredWidth() - ol.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        gm0 gm0Var = this.F;
        gm0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        gm0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // qv3, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(ol.M(16.0f), 0, ol.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
