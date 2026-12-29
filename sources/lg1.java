// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lg1 extends od6 {
    public final /* synthetic */ byte P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lg1(byte b, Context context, Object obj) {
        super(context, null);
        this.P = b;
        this.Q = obj;
    }

    @Override // od6
    public final int a() {
        switch (this.P) {
            case 4:
                return ((UndoView) this.Q).a;
            default:
                return super.a();
        }
    }

    @Override // od6
    public final int c() {
        switch (this.P) {
            case 3:
                Integer num = ((fje) this.Q).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // od6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.P;
        Object obj = this.Q;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((oi2) obj).f();
                break;
            case 3:
                fje fjeVar = (fje) obj;
                fjeVar.b();
                super.onDraw(canvas);
                fjeVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.widget.TextView, java.lang.Object, lg1, od6] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // od6, android.widget.TextView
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
                        charSequence.setSpan(new bt4(yle.j7, ((mg1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    s6f[] s6fVarArr = (s6f[]) charSequence.getSpans(0, charSequence.length(), s6f.class);
                    while (i < s6fVarArr.length) {
                        charSequence.setSpan(new s41(this, (byte) 1), charSequence.getSpanStart(s6fVarArr[i]), charSequence.getSpanEnd(s6fVarArr[i]), 33);
                        charSequence.removeSpan(s6fVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                vj1 vj1Var = (vj1) obj;
                if (charSequence != 0) {
                    charSequence = nm.X2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new bt4(yle.j7, vj1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    s6f[] s6fVarArr2 = (s6f[]) charSequence.getSpans(0, charSequence.length(), s6f.class);
                    EditTextBoldCursor editTextBoldCursor = vj1Var.x;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : vj1Var.x.getText().toString();
                    while (i < s6fVarArr2.length) {
                        charSequence.setSpan(new q1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(s6fVarArr2[i]), charSequence.getSpanEnd(s6fVarArr2[i]), 33);
                        charSequence.removeSpan(s6fVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(oz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg1(fje fjeVar, Context context, ld6 ld6Var, ule uleVar) {
        super(context, ld6Var, uleVar);
        this.P = (byte) 3;
        this.Q = fjeVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg1(UndoView undoView, Context context, ule uleVar) {
        super(context, uleVar);
        this.P = (byte) 4;
        this.Q = undoView;
    }
}
