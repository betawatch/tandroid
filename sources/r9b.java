// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ ry0[] c;

    public /* synthetic */ r9b(ry0[] ry0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = ry0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ry0[] ry0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                ry0VarArr[0].s0(true);
                editTextBoldCursor.requestFocus();
                bm.g3(new l(editTextBoldCursor, (byte) 6));
                break;
            case 1:
                bm.x1(editTextBoldCursor);
                ry0VarArr[0].dismiss();
                break;
            default:
                bm.x1(editTextBoldCursor);
                ry0VarArr[0].dismiss();
                break;
        }
    }

    public /* synthetic */ r9b(EditTextBoldCursor editTextBoldCursor, ry0[] ry0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = ry0VarArr;
    }
}
