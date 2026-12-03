// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ ky0[] c;

    public /* synthetic */ s3b(ky0[] ky0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = ky0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ky0[] ky0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                ky0VarArr[0].r0(true);
                editTextBoldCursor.requestFocus();
                ol.d3(new l(editTextBoldCursor, (byte) 6));
                break;
            case 1:
                ol.u1(editTextBoldCursor);
                ky0VarArr[0].dismiss();
                break;
            default:
                ol.u1(editTextBoldCursor);
                ky0VarArr[0].dismiss();
                break;
        }
    }

    public /* synthetic */ s3b(EditTextBoldCursor editTextBoldCursor, ky0[] ky0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = ky0VarArr;
    }
}
