// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cg1 extends hc6 {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cg1(byte b, Context context, Object obj) {
        super(context, null);
        this.M = b;
        this.N = obj;
    }

    @Override // hc6
    public final int a() {
        switch (this.M) {
            case 4:
                return ((UndoView) this.N).a;
            default:
                return super.a();
        }
    }

    @Override // hc6
    public final int c() {
        switch (this.M) {
            case 3:
                Integer num = ((rtb) this.N).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // hc6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((ri2) obj).f();
                break;
            case 3:
                rtb rtbVar = (rtb) obj;
                rtbVar.b();
                super.onDraw(canvas);
                rtbVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.widget.TextView, cg1, hc6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // hc6, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        byte b = this.M;
        Object obj = this.N;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = am.V2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new pr4(jwb.p7, ((dg1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    dgc[] dgcVarArr = (dgc[]) charSequence.getSpans(0, charSequence.length(), dgc.class);
                    while (i < dgcVarArr.length) {
                        charSequence.setSpan(new j41(this, (byte) 1), charSequence.getSpanStart(dgcVarArr[i]), charSequence.getSpanEnd(dgcVarArr[i]), 33);
                        charSequence.removeSpan(dgcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                pj1 pj1Var = (pj1) obj;
                if (charSequence != 0) {
                    charSequence = am.V2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new pr4(jwb.p7, pj1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    dgc[] dgcVarArr2 = (dgc[]) charSequence.getSpans(0, charSequence.length(), dgc.class);
                    EditTextBoldCursor editTextBoldCursor = pj1Var.x;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : pj1Var.x.getText().toString();
                    while (i < dgcVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(dgcVarArr2[i]), charSequence.getSpanEnd(dgcVarArr2[i]), 33);
                        charSequence.removeSpan(dgcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(ay3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg1(rtb rtbVar, Context context, ec6 ec6Var, ewb ewbVar) {
        super(context, ec6Var, ewbVar);
        this.M = (byte) 3;
        this.N = rtbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg1(UndoView undoView, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
