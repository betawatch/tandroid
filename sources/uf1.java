// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uf1 extends ma6 {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uf1(byte b, Context context, Object obj) {
        super(context, null);
        this.M = b;
        this.N = obj;
    }

    @Override // ma6
    public final int a() {
        switch (this.M) {
            case 4:
                return ((UndoView) this.N).a;
            default:
                return super.a();
        }
    }

    @Override // ma6
    public final int c() {
        switch (this.M) {
            case 3:
                Integer num = ((frb) this.N).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // ma6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((ii2) obj).f();
                break;
            case 3:
                frb frbVar = (frb) obj;
                frbVar.b();
                super.onDraw(canvas);
                frbVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.widget.TextView, java.lang.Object, ma6, uf1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // ma6, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        byte b = this.M;
        Object obj = this.N;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = ol.T2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new zq4(wtb.p7, ((vf1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    ydc[] ydcVarArr = (ydc[]) charSequence.getSpans(0, charSequence.length(), ydc.class);
                    while (i < ydcVarArr.length) {
                        charSequence.setSpan(new y31(this, (byte) 1), charSequence.getSpanStart(ydcVarArr[i]), charSequence.getSpanEnd(ydcVarArr[i]), 33);
                        charSequence.removeSpan(ydcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                hj1 hj1Var = (hj1) obj;
                if (charSequence != 0) {
                    charSequence = ol.T2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new zq4(wtb.p7, hj1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    ydc[] ydcVarArr2 = (ydc[]) charSequence.getSpans(0, charSequence.length(), ydc.class);
                    EditTextBoldCursor editTextBoldCursor = hj1Var.y;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : hj1Var.y.getText().toString();
                    while (i < ydcVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(ydcVarArr2[i]), charSequence.getSpanEnd(ydcVarArr2[i]), 33);
                        charSequence.removeSpan(ydcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(sx3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf1(frb frbVar, Context context, ja6 ja6Var, rtb rtbVar) {
        super(context, ja6Var, rtbVar);
        this.M = (byte) 3;
        this.N = frbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf1(UndoView undoView, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
