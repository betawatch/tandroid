// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class igb implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ xfe c;
    public final /* synthetic */ y71 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ d01[] f;

    public /* synthetic */ igb(boolean[] zArr, xfe xfeVar, y71 y71Var, EditTextBoldCursor editTextBoldCursor, d01[] d01VarArr) {
        this.b = zArr;
        this.c = xfeVar;
        this.d = y71Var;
        this.e = editTextBoldCursor;
        this.f = d01VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        d01[] d01VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        y71 y71Var = this.d;
        xfe xfeVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    y71Var.setLoading(true);
                    xfeVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new kgb(editTextBoldCursor, d01VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    y71Var.setLoading(true);
                    xfeVar.a(0L, new hxa(zArr, editTextBoldCursor, d01VarArr, (byte) 21));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ igb(boolean[] zArr, xfe xfeVar, EditTextBoldCursor editTextBoldCursor, y71 y71Var, d01[] d01VarArr) {
        this.b = zArr;
        this.c = xfeVar;
        this.e = editTextBoldCursor;
        this.d = y71Var;
        this.f = d01VarArr;
    }
}
