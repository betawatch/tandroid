// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kg1 extends kd6 {
    public final /* synthetic */ byte P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kg1(byte b, Context context, Object obj) {
        super(context, null);
        this.P = b;
        this.Q = obj;
    }

    @Override // kd6
    public final int a() {
        switch (this.P) {
            case 4:
                return ((UndoView) this.Q).a;
            default:
                return super.a();
        }
    }

    @Override // kd6
    public final int c() {
        switch (this.P) {
            case 3:
                Integer num = ((jge) this.Q).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // kd6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.P;
        Object obj = this.Q;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((ni2) obj).f();
                break;
            case 3:
                jge jgeVar = (jge) obj;
                jgeVar.b();
                super.onDraw(canvas);
                jgeVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.widget.TextView, java.lang.Object, kd6, kg1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // kd6, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        byte b = this.P;
        Object obj = this.Q;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = nm.X2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new at4(aje.j7, ((lg1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    a3f[] a3fVarArr = (a3f[]) charSequence.getSpans(0, charSequence.length(), a3f.class);
                    while (i < a3fVarArr.length) {
                        charSequence.setSpan(new r41(this, (byte) 1), charSequence.getSpanStart(a3fVarArr[i]), charSequence.getSpanEnd(a3fVarArr[i]), 33);
                        charSequence.removeSpan(a3fVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                uj1 uj1Var = (uj1) obj;
                if (charSequence != 0) {
                    charSequence = nm.X2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new at4(aje.j7, uj1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    a3f[] a3fVarArr2 = (a3f[]) charSequence.getSpans(0, charSequence.length(), a3f.class);
                    EditTextBoldCursor editTextBoldCursor = uj1Var.x;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : uj1Var.x.getText().toString();
                    while (i < a3fVarArr2.length) {
                        charSequence.setSpan(new q1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(a3fVarArr2[i]), charSequence.getSpanEnd(a3fVarArr2[i]), 33);
                        charSequence.removeSpan(a3fVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(nz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg1(jge jgeVar, Context context, hd6 hd6Var, wie wieVar) {
        super(context, hd6Var, wieVar);
        this.P = (byte) 3;
        this.Q = jgeVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg1(UndoView undoView, Context context, wie wieVar) {
        super(context, wieVar);
        this.P = (byte) 4;
        this.Q = undoView;
    }
}
