// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ah1 extends mi6 {
    public final /* synthetic */ byte P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ah1(byte b, Context context, Object obj) {
        super(context, null);
        this.P = b;
        this.Q = obj;
    }

    @Override // mi6
    public final int a() {
        switch (this.P) {
            case 4:
                return ((UndoView) this.Q).a;
            default:
                return super.a();
        }
    }

    @Override // mi6
    public final int c() {
        switch (this.P) {
            case 3:
                Integer num = ((r3c) this.Q).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // mi6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.P;
        Object obj = this.Q;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((gk2) obj).f();
                break;
            case 3:
                r3c r3cVar = (r3c) obj;
                r3cVar.b();
                super.onDraw(canvas);
                r3cVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [ah1, android.widget.TextView, java.lang.Object, mi6] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // mi6, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        byte b = this.P;
        Object obj = this.Q;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = cm.V2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new bw4(j6c.j7, ((bh1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    wqc[] wqcVarArr = (wqc[]) charSequence.getSpans(0, charSequence.length(), wqc.class);
                    while (i < wqcVarArr.length) {
                        charSequence.setSpan(new a51(this, (byte) 1), charSequence.getSpanStart(wqcVarArr[i]), charSequence.getSpanEnd(wqcVarArr[i]), 33);
                        charSequence.removeSpan(wqcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                mk1 mk1Var = (mk1) obj;
                if (charSequence != 0) {
                    charSequence = cm.V2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new bw4(j6c.j7, mk1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    wqc[] wqcVarArr2 = (wqc[]) charSequence.getSpans(0, charSequence.length(), wqc.class);
                    EditTextBoldCursor editTextBoldCursor = mk1Var.x;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : mk1Var.x.getText().toString();
                    while (i < wqcVarArr2.length) {
                        charSequence.setSpan(new q1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(wqcVarArr2[i]), charSequence.getSpanEnd(wqcVarArr2[i]), 33);
                        charSequence.removeSpan(wqcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(m14.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah1(r3c r3cVar, Context context, ji6 ji6Var, f6c f6cVar) {
        super(context, ji6Var, f6cVar);
        this.P = (byte) 3;
        this.Q = r3cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah1(UndoView undoView, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.P = (byte) 4;
        this.Q = undoView;
    }
}
