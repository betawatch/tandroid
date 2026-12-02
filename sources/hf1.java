// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
                Integer num = ((nqb) this.N).d;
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
                nqb nqbVar = (nqb) obj;
                nqbVar.b();
                super.onDraw(canvas);
                nqbVar.a();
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
                        charSequence.setSpan(new gq4(etb.p7, ((if1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    edc[] edcVarArr = (edc[]) charSequence.getSpans(0, charSequence.length(), edc.class);
                    while (i < edcVarArr.length) {
                        charSequence.setSpan(new m31(this, (byte) 1), charSequence.getSpanStart(edcVarArr[i]), charSequence.getSpanEnd(edcVarArr[i]), 33);
                        charSequence.removeSpan(edcVarArr[i]);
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
                        charSequence.setSpan(new gq4(etb.p7, ui1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    edc[] edcVarArr2 = (edc[]) charSequence.getSpans(0, charSequence.length(), edc.class);
                    EditTextBoldCursor editTextBoldCursor = ui1Var.y;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : ui1Var.y.getText().toString();
                    while (i < edcVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(edcVarArr2[i]), charSequence.getSpanEnd(edcVarArr2[i]), 33);
                        charSequence.removeSpan(edcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(yw3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf1(nqb nqbVar, Context context, q96 q96Var, atb atbVar) {
        super(context, q96Var, atbVar);
        this.M = (byte) 3;
        this.N = nqbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf1(UndoView undoView, Context context, atb atbVar) {
        super(context, atbVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
