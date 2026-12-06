// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh4 implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;

    public /* synthetic */ mh4(EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                ul.e3(new l(editTextBoldCursor, (byte) 1));
                break;
            case 1:
                editTextBoldCursor.requestFocus();
                ul.G3(editTextBoldCursor);
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                break;
            case 2:
                editTextBoldCursor.requestFocus();
                ul.G3(editTextBoldCursor);
                break;
            default:
                ul.e3(new l(editTextBoldCursor, (byte) 7));
                break;
        }
    }
}
