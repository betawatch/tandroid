// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ nx0[] c;

    public /* synthetic */ v1b(nx0[] nx0VarArr, EditTextBoldCursor editTextBoldCursor) {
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
                hl.d3(new l(editTextBoldCursor, (byte) 6));
                break;
            case 1:
                hl.u1(editTextBoldCursor);
                nx0VarArr[0].dismiss();
                break;
            default:
                hl.u1(editTextBoldCursor);
                nx0VarArr[0].dismiss();
                break;
        }
    }

    public /* synthetic */ v1b(EditTextBoldCursor editTextBoldCursor, nx0[] nx0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = nx0VarArr;
    }
}
