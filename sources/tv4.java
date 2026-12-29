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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv4 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ ule c;
    public final /* synthetic */ dz0 d;
    public final /* synthetic */ View e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Serializable h;
    public final /* synthetic */ Context n;
    public final /* synthetic */ Object r;

    public /* synthetic */ tv4(xv4 xv4Var, ImageView imageView, ule uleVar, boolean[] zArr, int i, String str, Activity activity, dbd dbdVar) {
        this.d = xv4Var;
        this.e = imageView;
        this.c = uleVar;
        this.f = zArr;
        this.b = i;
        this.h = str;
        this.n = activity;
        this.r = dbdVar;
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
        dz0 dz0Var = this.d;
        switch (b) {
            case 0:
                xv4 xv4Var = (xv4) dz0Var;
                ImageView imageView = (ImageView) view2;
                String str = (String) obj2;
                Activity activity = (Activity) context;
                dbd dbdVar = (dbd) obj;
                uy0 uy0Var = xv4Var.c;
                ule uleVar = this.c;
                h16 I = h16.I(uy0Var, uleVar, imageView);
                boolean z2 = ((boolean[]) obj3)[0];
                int i = this.b;
                if (!z2) {
                    dbd dbdVar2 = xv4Var.k1;
                    Pattern pattern = yaf.a;
                    if ((dbdVar2 != null && dbdVar2.is_assigned_to_my_wallet) || yaf.f(i, str) != null) {
                        z = true;
                        I.l(R.drawable.menu_transfer, fj6.M0(2131750432, null), new vv4(activity, i, xv4Var, str, uleVar, (byte) 1), z);
                        I.b(R.drawable.msg_openin, fj6.M0(2131750394, null), new wv4(activity, dbdVar, (byte) 1), false);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        xv4Var.x0(imageView, I, true);
                        break;
                    }
                }
                z = false;
                I.l(R.drawable.menu_transfer, fj6.M0(2131750432, null), new vv4(activity, i, xv4Var, str, uleVar, (byte) 1), z);
                I.b(R.drawable.msg_openin, fj6.M0(2131750394, null), new wv4(activity, dbdVar, (byte) 1), false);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                xv4Var.x0(imageView, I, true);
                break;
            default:
                n0b n0bVar = (n0b) dz0Var;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view2;
                w48 w48Var = (w48) obj3;
                int[] iArr = (int[]) obj2;
                x0 x0Var = (x0) obj;
                Editable text = editTextBoldCursor.getText();
                try {
                    double parseDouble = TextUtils.isEmpty(text) ? 0.0d : Double.parseDouble(text.toString());
                    int i2 = this.b;
                    if (parseDouble <= mk7.w1(i2).r4.f3.f() / 1.0E9d) {
                        if (!TextUtils.isEmpty(text) && parseDouble < mk7.w1(i2).r4.e3.f() / 1.0E9d) {
                            editTextBoldCursor.setText(Double.toString(mk7.w1(i2).r4.e3.f() / 1.0E9d));
                            editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                            int i3 = -iArr[0];
                            iArr[0] = i3;
                            nm.F3(i3, w48Var, null);
                            break;
                        } else if (h7b.v(i2, true).f.toDouble() >= parseDouble) {
                            x0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                            n0bVar.dismiss();
                            break;
                        } else {
                            new vfe(context, this.c, uk.j((long) (parseDouble * 1.0E9d), vk.b), new sd((byte) 10));
                            break;
                        }
                    } else {
                        editTextBoldCursor.setText(Double.toString(mk7.w1(i2).r4.f3.f() / 1.0E9d));
                        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                        int i4 = -iArr[0];
                        iArr[0] = i4;
                        nm.F3(i4, w48Var, null);
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tv4(n0b n0bVar, EditTextBoldCursor editTextBoldCursor, int i, w48 w48Var, int[] iArr, Context context, ule uleVar, x0 x0Var) {
        this.d = n0bVar;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = w48Var;
        this.h = iArr;
        this.n = context;
        this.c = uleVar;
        this.r = x0Var;
    }
}
