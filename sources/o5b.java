// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class o5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ qy0[] c;

    public /* synthetic */ o5b(qy0[] qy0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = qy0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qy0[] qy0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                qy0VarArr[0].r0(true);
                editTextBoldCursor.requestFocus();
                ul.e3(new l(editTextBoldCursor, (byte) 6));
                break;
            case 1:
                ul.v1(editTextBoldCursor);
                qy0VarArr[0].dismiss();
                break;
            default:
                ul.v1(editTextBoldCursor);
                qy0VarArr[0].dismiss();
                break;
        }
    }

    public /* synthetic */ o5b(EditTextBoldCursor editTextBoldCursor, qy0[] qy0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = qy0VarArr;
    }
}
