// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rh1 extends nj6 {
    public final /* synthetic */ byte P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rh1(byte b, Context context, Object obj) {
        super(context, null);
        this.P = b;
        this.Q = obj;
    }

    @Override // nj6
    public final int a() {
        switch (this.P) {
            case 4:
                return ((UndoView) this.Q).a;
            default:
                return super.a();
        }
    }

    @Override // nj6
    public final int c() {
        switch (this.P) {
            case 3:
                Integer num = ((ond) this.Q).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // nj6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.P;
        Object obj = this.Q;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((zk2) obj).f();
                break;
            case 3:
                ond ondVar = (ond) obj;
                ondVar.b();
                super.onDraw(canvas);
                ondVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.widget.TextView, java.lang.Object, nj6, rh1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // nj6, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        byte b = this.P;
        Object obj = this.Q;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = an.X2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new yw4(fqd.j7, ((sh1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    wae[] waeVarArr = (wae[]) charSequence.getSpans(0, charSequence.length(), wae.class);
                    while (i < waeVarArr.length) {
                        charSequence.setSpan(new t51(this, (byte) 1), charSequence.getSpanStart(waeVarArr[i]), charSequence.getSpanEnd(waeVarArr[i]), 33);
                        charSequence.removeSpan(waeVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                el1 el1Var = (el1) obj;
                if (charSequence != 0) {
                    charSequence = an.X2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new yw4(fqd.j7, el1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    wae[] waeVarArr2 = (wae[]) charSequence.getSpans(0, charSequence.length(), wae.class);
                    EditTextBoldCursor editTextBoldCursor = el1Var.x;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : el1Var.x.getText().toString();
                    while (i < waeVarArr2.length) {
                        charSequence.setSpan(new q1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(waeVarArr2[i]), charSequence.getSpanEnd(waeVarArr2[i]), 33);
                        charSequence.removeSpan(waeVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(o24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh1(ond ondVar, Context context, kj6 kj6Var, bqd bqdVar) {
        super(context, kj6Var, bqdVar);
        this.P = (byte) 3;
        this.Q = ondVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh1(UndoView undoView, Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.P = (byte) 4;
        this.Q = undoView;
    }
}
