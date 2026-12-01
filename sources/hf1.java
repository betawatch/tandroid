// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hf1 extends t96 {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hf1(byte b, Context context, Object obj) {
        super(context, null);
        this.M = b;
        this.N = obj;
    }

    @Override // t96
    public final int a() {
        switch (this.M) {
            case 4:
                return ((UndoView) this.N).a;
            default:
                return super.a();
        }
    }

    @Override // t96
    public final int c() {
        switch (this.M) {
            case 3:
                Integer num = ((lqb) this.N).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // t96, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((vh2) obj).f();
                break;
            case 3:
                lqb lqbVar = (lqb) obj;
                lqbVar.b();
                super.onDraw(canvas);
                lqbVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.widget.TextView, hf1, java.lang.Object, t96] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // t96, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        byte b = this.M;
        Object obj = this.N;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = gl.T2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new hq4(ctb.p7, ((if1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    cdc[] cdcVarArr = (cdc[]) charSequence.getSpans(0, charSequence.length(), cdc.class);
                    while (i < cdcVarArr.length) {
                        charSequence.setSpan(new m31(this, (byte) 1), charSequence.getSpanStart(cdcVarArr[i]), charSequence.getSpanEnd(cdcVarArr[i]), 33);
                        charSequence.removeSpan(cdcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                ui1 ui1Var = (ui1) obj;
                if (charSequence != 0) {
                    charSequence = gl.T2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new hq4(ctb.p7, ui1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    cdc[] cdcVarArr2 = (cdc[]) charSequence.getSpans(0, charSequence.length(), cdc.class);
                    EditTextBoldCursor editTextBoldCursor = ui1Var.y;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : ui1Var.y.getText().toString();
                    while (i < cdcVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(cdcVarArr2[i]), charSequence.getSpanEnd(cdcVarArr2[i]), 33);
                        charSequence.removeSpan(cdcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(zw3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf1(lqb lqbVar, Context context, q96 q96Var, ysb ysbVar) {
        super(context, q96Var, ysbVar);
        this.M = (byte) 3;
        this.N = lqbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf1(UndoView undoView, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
