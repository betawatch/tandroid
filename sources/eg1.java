// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class eg1 extends ic6 {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eg1(byte b, Context context, Object obj) {
        super(context, null);
        this.M = b;
        this.N = obj;
    }

    @Override // ic6
    public final int a() {
        switch (this.M) {
            case 4:
                return ((UndoView) this.N).a;
            default:
                return super.a();
        }
    }

    @Override // ic6
    public final int c() {
        switch (this.M) {
            case 3:
                Integer num = ((wtb) this.N).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // ic6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((ri2) obj).f();
                break;
            case 3:
                wtb wtbVar = (wtb) obj;
                wtbVar.b();
                super.onDraw(canvas);
                wtbVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.widget.TextView, eg1, ic6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // ic6, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        byte b = this.M;
        Object obj = this.N;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = bm.V2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new rr4(nwb.p7, ((fg1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    pgc[] pgcVarArr = (pgc[]) charSequence.getSpans(0, charSequence.length(), pgc.class);
                    while (i < pgcVarArr.length) {
                        charSequence.setSpan(new j41(this, (byte) 1), charSequence.getSpanStart(pgcVarArr[i]), charSequence.getSpanEnd(pgcVarArr[i]), 33);
                        charSequence.removeSpan(pgcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                rj1 rj1Var = (rj1) obj;
                if (charSequence != 0) {
                    charSequence = bm.V2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new rr4(nwb.p7, rj1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    pgc[] pgcVarArr2 = (pgc[]) charSequence.getSpans(0, charSequence.length(), pgc.class);
                    EditTextBoldCursor editTextBoldCursor = rj1Var.y;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : rj1Var.y.getText().toString();
                    while (i < pgcVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(pgcVarArr2[i]), charSequence.getSpanEnd(pgcVarArr2[i]), 33);
                        charSequence.removeSpan(pgcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(dy3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg1(wtb wtbVar, Context context, fc6 fc6Var, iwb iwbVar) {
        super(context, fc6Var, iwbVar);
        this.M = (byte) 3;
        this.N = wtbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg1(UndoView undoView, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
