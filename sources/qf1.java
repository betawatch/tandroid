// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qf1 extends x76 {
    public final /* synthetic */ byte P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qf1(byte b, Context context, Object obj) {
        super(context, null);
        this.P = b;
        this.Q = obj;
    }

    @Override // x76
    public final int a() {
        switch (this.P) {
            case 4:
                return ((UndoView) this.Q).a;
            default:
                return super.a();
        }
    }

    @Override // x76
    public final int c() {
        switch (this.P) {
            case 3:
                Integer num = ((mse) this.Q).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // x76, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.P;
        Object obj = this.Q;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((gg2) obj).f();
                break;
            case 3:
                mse mseVar = (mse) obj;
                mseVar.b();
                super.onDraw(canvas);
                mseVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.widget.TextView, java.lang.Object, qf1, x76] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // x76, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        byte b = this.P;
        Object obj = this.Q;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = pm.X2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new to4(eve.j7, ((rf1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    wef[] wefVarArr = (wef[]) charSequence.getSpans(0, charSequence.length(), wef.class);
                    while (i < wefVarArr.length) {
                        charSequence.setSpan(new a41(this, (byte) 1), charSequence.getSpanStart(wefVarArr[i]), charSequence.getSpanEnd(wefVarArr[i]), 33);
                        charSequence.removeSpan(wefVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                xi1 xi1Var = (xi1) obj;
                if (charSequence != 0) {
                    charSequence = pm.X2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new to4(eve.j7, xi1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    wef[] wefVarArr2 = (wef[]) charSequence.getSpans(0, charSequence.length(), wef.class);
                    EditTextBoldCursor editTextBoldCursor = xi1Var.x;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : xi1Var.x.getText().toString();
                    while (i < wefVarArr2.length) {
                        charSequence.setSpan(new q1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(wefVarArr2[i]), charSequence.getSpanEnd(wefVarArr2[i]), 33);
                        charSequence.removeSpan(wefVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(lw3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qf1(mse mseVar, Context context, u76 u76Var, ave aveVar) {
        super(context, u76Var, aveVar);
        this.P = (byte) 3;
        this.Q = mseVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qf1(UndoView undoView, Context context, ave aveVar) {
        super(context, aveVar);
        this.P = (byte) 4;
        this.Q = undoView;
    }
}
