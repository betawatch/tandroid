// default package

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import java.io.Serializable;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class lr4 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ ave c;
    public final /* synthetic */ ny0 d;
    public final /* synthetic */ View e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Serializable h;
    public final /* synthetic */ Context n;
    public final /* synthetic */ Object r;

    public /* synthetic */ lr4(pr4 pr4Var, ImageView imageView, ave aveVar, boolean[] zArr, int i, String str, Activity activity, kjd kjdVar) {
        this.d = pr4Var;
        this.e = imageView;
        this.c = aveVar;
        this.f = zArr;
        this.b = i;
        this.h = str;
        this.n = activity;
        this.r = kjdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        Object obj = this.r;
        Context context = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        View view2 = this.e;
        ny0 ny0Var = this.d;
        switch (b) {
            case 0:
                pr4 pr4Var = (pr4) ny0Var;
                ImageView imageView = (ImageView) view2;
                String str = (String) obj2;
                Activity activity = (Activity) context;
                kjd kjdVar = (kjd) obj;
                ey0 ey0Var = pr4Var.c;
                ave aveVar = this.c;
                uv5 I = uv5.I(ey0Var, aveVar, imageView);
                boolean z2 = ((boolean[]) obj3)[0];
                int i = this.b;
                if (!z2) {
                    kjd kjdVar2 = pr4Var.k1;
                    Pattern pattern = ajf.a;
                    if ((kjdVar2 != null && kjdVar2.is_assigned_to_my_wallet) || ajf.f(i, str) != null) {
                        z = true;
                        I.l(R.drawable.menu_transfer, md6.M0(2131750432, null), new nr4(activity, i, pr4Var, str, aveVar, (byte) 1), z);
                        I.b(R.drawable.msg_openin, md6.M0(2131750394, null), new or4(activity, kjdVar, (byte) 1), false);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        pr4Var.x0(imageView, I, true);
                        break;
                    }
                }
                z = false;
                I.l(R.drawable.menu_transfer, md6.M0(2131750432, null), new nr4(activity, i, pr4Var, str, aveVar, (byte) 1), z);
                I.b(R.drawable.msg_openin, md6.M0(2131750394, null), new or4(activity, kjdVar, (byte) 1), false);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                pr4Var.x0(imageView, I, true);
                break;
            default:
                zoa zoaVar = (zoa) ny0Var;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view2;
                wx7 wx7Var = (wx7) obj3;
                int[] iArr = (int[]) obj2;
                x0 x0Var = (x0) obj;
                Editable text = editTextBoldCursor.getText();
                try {
                    double parseDouble = TextUtils.isEmpty(text) ? 0.0d : Double.parseDouble(text.toString());
                    int i2 = this.b;
                    if (parseDouble <= rd7.w1(i2).r4.f3.f() / 1.0E9d) {
                        if (!TextUtils.isEmpty(text) && parseDouble < rd7.w1(i2).r4.e3.f() / 1.0E9d) {
                            editTextBoldCursor.setText(Double.toString(rd7.w1(i2).r4.e3.f() / 1.0E9d));
                            editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                            int i3 = -iArr[0];
                            iArr[0] = i3;
                            pm.F3(i3, wx7Var, null);
                            break;
                        } else if (xci.d(nva.v(i2, true).f) >= parseDouble) {
                            x0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                            zoaVar.dismiss();
                            break;
                        } else {
                            new dpe(context, this.c, wk.j((long) (parseDouble * 1.0E9d), xk.b), new ud((byte) 10));
                            break;
                        }
                    } else {
                        editTextBoldCursor.setText(Double.toString(rd7.w1(i2).r4.f3.f() / 1.0E9d));
                        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                        int i4 = -iArr[0];
                        iArr[0] = i4;
                        pm.F3(i4, wx7Var, null);
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lr4(zoa zoaVar, EditTextBoldCursor editTextBoldCursor, int i, wx7 wx7Var, int[] iArr, Context context, ave aveVar, x0 x0Var) {
        this.d = zoaVar;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = wx7Var;
        this.h = iArr;
        this.n = context;
        this.c = aveVar;
        this.r = x0Var;
    }
}
