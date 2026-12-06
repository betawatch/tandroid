// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ag1 extends db6 {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ag1(byte b, Context context, Object obj) {
        super(context, null);
        this.M = b;
        this.N = obj;
    }

    @Override // db6
    public final int a() {
        switch (this.M) {
            case 4:
                return ((UndoView) this.N).a;
            default:
                return super.a();
        }
    }

    @Override // db6
    public final int c() {
        switch (this.M) {
            case 3:
                Integer num = ((atb) this.N).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // db6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((ni2) obj).f();
                break;
            case 3:
                atb atbVar = (atb) obj;
                atbVar.b();
                super.onDraw(canvas);
                atbVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [ag1, android.widget.TextView, db6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // db6, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        byte b = this.M;
        Object obj = this.N;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = ul.U2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new lr4(svb.p7, ((bg1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    vfc[] vfcVarArr = (vfc[]) charSequence.getSpans(0, charSequence.length(), vfc.class);
                    while (i < vfcVarArr.length) {
                        charSequence.setSpan(new e41(this, (byte) 1), charSequence.getSpanStart(vfcVarArr[i]), charSequence.getSpanEnd(vfcVarArr[i]), 33);
                        charSequence.removeSpan(vfcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                nj1 nj1Var = (nj1) obj;
                if (charSequence != 0) {
                    charSequence = ul.U2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new lr4(svb.p7, nj1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    vfc[] vfcVarArr2 = (vfc[]) charSequence.getSpans(0, charSequence.length(), vfc.class);
                    EditTextBoldCursor editTextBoldCursor = nj1Var.y;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : nj1Var.y.getText().toString();
                    while (i < vfcVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(vfcVarArr2[i]), charSequence.getSpanEnd(vfcVarArr2[i]), 33);
                        charSequence.removeSpan(vfcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(yx3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag1(atb atbVar, Context context, ab6 ab6Var, nvb nvbVar) {
        super(context, ab6Var, nvbVar);
        this.M = (byte) 3;
        this.N = atbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag1(UndoView undoView, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
