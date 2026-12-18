// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class rfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ jz0[] c;

    public /* synthetic */ rfb(jz0[] jz0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = jz0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jz0[] jz0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                jz0VarArr[0].q0(true);
                editTextBoldCursor.requestFocus();
                cm.f3(new k(editTextBoldCursor, (byte) 6));
                break;
            case 1:
                cm.w1(editTextBoldCursor);
                jz0VarArr[0].dismiss();
                break;
            default:
                cm.w1(editTextBoldCursor);
                jz0VarArr[0].dismiss();
                break;
        }
    }

    public /* synthetic */ rfb(EditTextBoldCursor editTextBoldCursor, jz0[] jz0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = jz0VarArr;
    }
}
