// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tf1 extends n86 {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tf1(byte b, Context context, Object obj) {
        super(context, null);
        this.M = b;
        this.N = obj;
    }

    @Override // n86
    public final int a() {
        switch (this.M) {
            case 4:
                return ((UndoView) this.N).a;
            default:
                return super.a();
        }
    }

    @Override // n86
    public final int c() {
        switch (this.M) {
            case 3:
                Integer num = ((job) this.N).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // n86, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((ai2) obj).f();
                break;
            case 3:
                job jobVar = (job) obj;
                jobVar.b();
                super.onDraw(canvas);
                jobVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.widget.TextView, java.lang.Object, n86, tf1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // n86, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        byte b = this.M;
        Object obj = this.N;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = hm.S2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new kp4(brb.p7, ((uf1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    bbc[] bbcVarArr = (bbc[]) charSequence.getSpans(0, charSequence.length(), bbc.class);
                    while (i < bbcVarArr.length) {
                        charSequence.setSpan(new a41(this, (byte) 1), charSequence.getSpanStart(bbcVarArr[i]), charSequence.getSpanEnd(bbcVarArr[i]), 33);
                        charSequence.removeSpan(bbcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                gj1 gj1Var = (gj1) obj;
                if (charSequence != 0) {
                    charSequence = hm.S2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new kp4(brb.p7, gj1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    bbc[] bbcVarArr2 = (bbc[]) charSequence.getSpans(0, charSequence.length(), bbc.class);
                    EditTextBoldCursor editTextBoldCursor = gj1Var.y;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : gj1Var.y.getText().toString();
                    while (i < bbcVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(bbcVarArr2[i]), charSequence.getSpanEnd(bbcVarArr2[i]), 33);
                        charSequence.removeSpan(bbcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(uw3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tf1(job jobVar, Context context, k86 k86Var, wqb wqbVar) {
        super(context, k86Var, wqbVar);
        this.M = (byte) 3;
        this.N = jobVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tf1(UndoView undoView, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
