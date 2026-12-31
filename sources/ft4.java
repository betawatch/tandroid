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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ft4 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ wue c;
    public final /* synthetic */ sy0 d;
    public final /* synthetic */ View e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Serializable h;
    public final /* synthetic */ Context n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ft4(jt4 jt4Var, ImageView imageView, wue wueVar, boolean[] zArr, int i, String str, Activity activity, gjd gjdVar) {
        this.d = jt4Var;
        this.e = imageView;
        this.c = wueVar;
        this.f = zArr;
        this.b = i;
        this.h = str;
        this.n = activity;
        this.r = gjdVar;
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
        sy0 sy0Var = this.d;
        switch (b) {
            case 0:
                jt4 jt4Var = (jt4) sy0Var;
                ImageView imageView = (ImageView) view2;
                String str = (String) obj2;
                Activity activity = (Activity) context;
                gjd gjdVar = (gjd) obj;
                jy0 jy0Var = jt4Var.c;
                wue wueVar = this.c;
                wx5 I = wx5.I(jy0Var, wueVar, imageView);
                boolean z2 = ((boolean[]) obj3)[0];
                int i = this.b;
                if (!z2) {
                    gjd gjdVar2 = jt4Var.k1;
                    Pattern pattern = bjf.a;
                    if ((gjdVar2 != null && gjdVar2.is_assigned_to_my_wallet) || bjf.f(i, str) != null) {
                        z = true;
                        I.l(R.drawable.menu_transfer, rf6.M0(2131750432, null), new ht4(activity, i, jt4Var, str, wueVar, (byte) 1), z);
                        I.b(R.drawable.msg_openin, rf6.M0(2131750394, null), new it4(activity, gjdVar, (byte) 1), false);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        jt4Var.w0(imageView, I, true);
                        break;
                    }
                }
                z = false;
                I.l(R.drawable.menu_transfer, rf6.M0(2131750432, null), new ht4(activity, i, jt4Var, str, wueVar, (byte) 1), z);
                I.b(R.drawable.msg_openin, rf6.M0(2131750394, null), new it4(activity, gjdVar, (byte) 1), false);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                jt4Var.w0(imageView, I, true);
                break;
            default:
                vta vtaVar = (vta) sy0Var;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view2;
                m08 m08Var = (m08) obj3;
                int[] iArr = (int[]) obj2;
                x0 x0Var = (x0) obj;
                Editable text = editTextBoldCursor.getText();
                try {
                    double parseDouble = TextUtils.isEmpty(text) ? 0.0d : Double.parseDouble(text.toString());
                    int i2 = this.b;
                    if (parseDouble <= gg7.w1(i2).r4.f3.f() / 1.0E9d) {
                        if (!TextUtils.isEmpty(text) && parseDouble < gg7.w1(i2).r4.e3.f() / 1.0E9d) {
                            editTextBoldCursor.setText(Double.toString(gg7.w1(i2).r4.e3.f() / 1.0E9d));
                            editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                            int i3 = -iArr[0];
                            iArr[0] = i3;
                            pm.F3(i3, m08Var, null);
                            break;
                        } else if (zbi.d(l0b.v(i2, true).f) >= parseDouble) {
                            x0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                            vtaVar.dismiss();
                            break;
                        } else {
                            new yoe(context, this.c, wk.j((long) (parseDouble * 1.0E9d), xk.b), new ud((byte) 10));
                            break;
                        }
                    } else {
                        editTextBoldCursor.setText(Double.toString(gg7.w1(i2).r4.f3.f() / 1.0E9d));
                        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                        int i4 = -iArr[0];
                        iArr[0] = i4;
                        pm.F3(i4, m08Var, null);
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ft4(vta vtaVar, EditTextBoldCursor editTextBoldCursor, int i, m08 m08Var, int[] iArr, Context context, wue wueVar, x0 x0Var) {
        this.d = vtaVar;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = m08Var;
        this.h = iArr;
        this.n = context;
        this.c = wueVar;
        this.r = x0Var;
    }
}
