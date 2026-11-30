// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ nx0[] c;

    public /* synthetic */ o0b(nx0[] nx0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = nx0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nx0[] nx0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                nx0VarArr[0].w0(true);
                editTextBoldCursor.requestFocus();
                gl.d3(new l(editTextBoldCursor, (byte) 6));
                break;
            case 1:
                gl.u1(editTextBoldCursor);
                nx0VarArr[0].dismiss();
                break;
            default:
                gl.u1(editTextBoldCursor);
                nx0VarArr[0].dismiss();
                break;
        }
    }

    public /* synthetic */ o0b(EditTextBoldCursor editTextBoldCursor, nx0[] nx0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = nx0VarArr;
    }
}
