// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sea extends ex3 {
    public final /* synthetic */ in0 I;
    public final /* synthetic */ int J;
    public final /* synthetic */ xea K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sea(xea xeaVar, Context context, uwa uwaVar, String str, int i, ule uleVar, in0 in0Var, int i2) {
        super(context, uwaVar, str, true, i, uleVar);
        this.K = xeaVar;
        this.I = in0Var;
        this.J = i2;
    }

    @Override // ex3
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        xea xeaVar = this.K;
        dc7 dc7Var = xeaVar.g2;
        aec aecVar = xeaVar.f2;
        if (aecVar instanceof ugc) {
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            ((ugc) aecVar).message = tL_textWithEntities;
        } else if (aecVar instanceof efc) {
            efc efcVar = (efc) aecVar;
            efcVar.flags |= 16;
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            efcVar.message = tL_textWithEntities;
        } else {
            if (!(aecVar instanceof ffc)) {
                return;
            }
            ffc ffcVar = (ffc) aecVar;
            ffcVar.flags |= 16;
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            ffcVar.message = tL_textWithEntities;
        }
        CharSequence[] charSequenceArr = {xeaVar.n2.getText()};
        tL_textWithEntities.entities = zz6.e0(this.J).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        dc7Var.b6();
        xeaVar.e2.e0(dc7Var, true);
        xeaVar.o2.O(true);
        xeaVar.X0(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = nm.M(10.0f);
        int measuredWidth = getMeasuredWidth() - nm.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        in0 in0Var = this.I;
        in0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        in0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // ex3, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(nm.M(16.0f), 0, nm.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
