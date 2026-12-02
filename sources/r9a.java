// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class r9a extends wu3 {
    public final /* synthetic */ ul0 F;
    public final /* synthetic */ int G;
    public final /* synthetic */ w9a H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9a(w9a w9aVar, Context context, wra wraVar, String str, int i, atb atbVar, ul0 ul0Var, int i2) {
        super(context, wraVar, str, true, i, atbVar);
        this.H = w9aVar;
        this.F = ul0Var;
        this.G = i2;
    }

    @Override // wu3
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        w9a w9aVar = this.H;
        z77 z77Var = w9aVar.d2;
        TLRPC.MessageAction messageAction = w9aVar.c2;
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
        CharSequence[] charSequenceArr = {w9aVar.k2.getText()};
        tL_textWithEntities.entities = nv6.d0(this.G).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        z77Var.K5();
        w9aVar.b2.i0(z77Var, true);
        w9aVar.l2.O(true);
        w9aVar.W0(true);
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

    @Override // wu3, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(gl.M(16.0f), 0, gl.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
