// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class uf1 extends ya6 {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uf1(byte b, Context context, Object obj) {
        super(context, null);
        this.M = b;
        this.N = obj;
    }

    @Override // ya6
    public final int a() {
        switch (this.M) {
            case 4:
                return ((UndoView) this.N).a;
            default:
                return super.a();
        }
    }

    @Override // ya6
    public final int c() {
        switch (this.M) {
            case 3:
                Integer num = ((tsb) this.N).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // ya6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((ii2) obj).f();
                break;
            case 3:
                tsb tsbVar = (tsb) obj;
                tsbVar.b();
                super.onDraw(canvas);
                tsbVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.widget.TextView, java.lang.Object, uf1, ya6] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // ya6, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        byte b = this.M;
        Object obj = this.N;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = pl.U2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new jr4(lvb.p7, ((vf1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    ofc[] ofcVarArr = (ofc[]) charSequence.getSpans(0, charSequence.length(), ofc.class);
                    while (i < ofcVarArr.length) {
                        charSequence.setSpan(new z31(this, (byte) 1), charSequence.getSpanStart(ofcVarArr[i]), charSequence.getSpanEnd(ofcVarArr[i]), 33);
                        charSequence.removeSpan(ofcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                hj1 hj1Var = (hj1) obj;
                if (charSequence != 0) {
                    charSequence = pl.U2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new jr4(lvb.p7, hj1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    ofc[] ofcVarArr2 = (ofc[]) charSequence.getSpans(0, charSequence.length(), ofc.class);
                    EditTextBoldCursor editTextBoldCursor = hj1Var.y;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : hj1Var.y.getText().toString();
                    while (i < ofcVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(ofcVarArr2[i]), charSequence.getSpanEnd(ofcVarArr2[i]), 33);
                        charSequence.removeSpan(ofcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(ux3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf1(tsb tsbVar, Context context, va6 va6Var, hvb hvbVar) {
        super(context, va6Var, hvbVar);
        this.M = (byte) 3;
        this.N = tsbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf1(UndoView undoView, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
