// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class gg1 extends id6 {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gg1(byte b, Context context, Object obj) {
        super(context, null);
        this.M = b;
        this.N = obj;
    }

    @Override // id6
    public final int a() {
        switch (this.M) {
            case 4:
                return ((UndoView) this.N).a;
            default:
                return super.a();
        }
    }

    @Override // id6
    public final int c() {
        switch (this.M) {
            case 3:
                Integer num = ((qvb) this.N).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // id6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((dj2) obj).f();
                break;
            case 3:
                qvb qvbVar = (qvb) obj;
                qvbVar.b();
                super.onDraw(canvas);
                qvbVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.widget.TextView, gg1, id6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // id6, android.widget.TextView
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
                        charSequence.setSpan(new fs4(gyb.j7, ((hg1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    hic[] hicVarArr = (hic[]) charSequence.getSpans(0, charSequence.length(), hic.class);
                    while (i < hicVarArr.length) {
                        charSequence.setSpan(new j41(this, (byte) 1), charSequence.getSpanStart(hicVarArr[i]), charSequence.getSpanEnd(hicVarArr[i]), 33);
                        charSequence.removeSpan(hicVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                sj1 sj1Var = (sj1) obj;
                if (charSequence != 0) {
                    charSequence = bm.V2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new fs4(gyb.j7, sj1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    hic[] hicVarArr2 = (hic[]) charSequence.getSpans(0, charSequence.length(), hic.class);
                    EditTextBoldCursor editTextBoldCursor = sj1Var.x;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : sj1Var.x.getText().toString();
                    while (i < hicVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(hicVarArr2[i]), charSequence.getSpanEnd(hicVarArr2[i]), 33);
                        charSequence.removeSpan(hicVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(ry3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg1(qvb qvbVar, Context context, fd6 fd6Var, cyb cybVar) {
        super(context, fd6Var, cybVar);
        this.M = (byte) 3;
        this.N = qvbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg1(UndoView undoView, Context context, cyb cybVar) {
        super(context, cybVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
