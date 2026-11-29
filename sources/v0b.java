// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ my0[] c;

    public /* synthetic */ v0b(my0[] my0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = my0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        my0[] my0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                my0VarArr[0].w0(true);
                editTextBoldCursor.requestFocus();
                hm.c3(new l(editTextBoldCursor, (byte) 6));
                break;
            case 1:
                hm.t1(editTextBoldCursor);
                my0VarArr[0].dismiss();
                break;
            default:
                hm.t1(editTextBoldCursor);
                my0VarArr[0].dismiss();
                break;
        }
    }

    public /* synthetic */ v0b(EditTextBoldCursor editTextBoldCursor, my0[] my0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = my0VarArr;
    }
}
