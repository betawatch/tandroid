// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class phb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ i01[] c;

    public /* synthetic */ phb(i01[] i01VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = i01VarArr;
        this.b = editTextBoldCursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i01[] i01VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                i01VarArr[0].r0(true);
                editTextBoldCursor.requestFocus();
                cn.g3(new k(editTextBoldCursor, (byte) 6));
                break;
            case 1:
                cn.x1(editTextBoldCursor);
                i01VarArr[0].dismiss();
                break;
            default:
                cn.x1(editTextBoldCursor);
                i01VarArr[0].dismiss();
                break;
        }
    }

    public /* synthetic */ phb(EditTextBoldCursor editTextBoldCursor, i01[] i01VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = i01VarArr;
    }
}
