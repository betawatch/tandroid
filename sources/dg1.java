// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class dg1 extends ud6 {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dg1(byte b, Context context, Object obj) {
        super(context, null);
        this.M = b;
        this.N = obj;
    }

    @Override // ud6
    public final int a() {
        switch (this.M) {
            case 4:
                return ((UndoView) this.N).a;
            default:
                return super.a();
        }
    }

    @Override // ud6
    public final int c() {
        switch (this.M) {
            case 3:
                Integer num = ((wxb) this.N).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // ud6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((dj2) obj).f();
                break;
            case 3:
                wxb wxbVar = (wxb) obj;
                wxbVar.b();
                super.onDraw(canvas);
                wxbVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.widget.TextView, dg1, java.lang.Object, ud6] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // ud6, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        byte b = this.M;
        Object obj = this.N;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = bm.W2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new fs4(p0c.j7, ((eg1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    vkc[] vkcVarArr = (vkc[]) charSequence.getSpans(0, charSequence.length(), vkc.class);
                    while (i < vkcVarArr.length) {
                        charSequence.setSpan(new g41(this, (byte) 1), charSequence.getSpanStart(vkcVarArr[i]), charSequence.getSpanEnd(vkcVarArr[i]), 33);
                        charSequence.removeSpan(vkcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                pj1 pj1Var = (pj1) obj;
                if (charSequence != 0) {
                    charSequence = bm.W2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new fs4(p0c.j7, pj1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    vkc[] vkcVarArr2 = (vkc[]) charSequence.getSpans(0, charSequence.length(), vkc.class);
                    EditTextBoldCursor editTextBoldCursor = pj1Var.x;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : pj1Var.x.getText().toString();
                    while (i < vkcVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(vkcVarArr2[i]), charSequence.getSpanEnd(vkcVarArr2[i]), 33);
                        charSequence.removeSpan(vkcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(sy3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dg1(wxb wxbVar, Context context, rd6 rd6Var, k0c k0cVar) {
        super(context, rd6Var, k0cVar);
        this.M = (byte) 3;
        this.N = wxbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dg1(UndoView undoView, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
