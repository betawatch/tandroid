// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class f6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ dz0[] c;

    public /* synthetic */ f6b(dz0[] dz0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = dz0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dz0[] dz0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                dz0VarArr[0].s0(true);
                editTextBoldCursor.requestFocus();
                nm.h3(new k(editTextBoldCursor, (byte) 6));
                break;
            case 1:
                nm.x1(editTextBoldCursor);
                dz0VarArr[0].dismiss();
                break;
            default:
                nm.x1(editTextBoldCursor);
                dz0VarArr[0].dismiss();
                break;
        }
    }

    public /* synthetic */ f6b(EditTextBoldCursor editTextBoldCursor, dz0[] dz0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = dz0VarArr;
    }
}
