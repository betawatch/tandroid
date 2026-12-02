// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ ky0[] c;

    public /* synthetic */ t3b(ky0[] ky0VarArr, EditTextBoldCursor editTextBoldCursor) {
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

    public /* synthetic */ t3b(EditTextBoldCursor editTextBoldCursor, ky0[] ky0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = ky0VarArr;
    }
}
