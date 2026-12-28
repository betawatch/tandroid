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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sv4 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ wie c;
    public final /* synthetic */ dz0 d;
    public final /* synthetic */ View e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Serializable h;
    public final /* synthetic */ Context n;
    public final /* synthetic */ Object r;

    public /* synthetic */ sv4(wv4 wv4Var, ImageView imageView, wie wieVar, boolean[] zArr, int i, String str, Activity activity, j8d j8dVar) {
        this.d = wv4Var;
        this.e = imageView;
        this.c = wieVar;
        this.f = zArr;
        this.b = i;
        this.h = str;
        this.n = activity;
        this.r = j8dVar;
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
                wv4 wv4Var = (wv4) dz0Var;
                ImageView imageView = (ImageView) view2;
                String str = (String) obj2;
                Activity activity = (Activity) context;
                j8d j8dVar = (j8d) obj;
                uy0 uy0Var = wv4Var.c;
                wie wieVar = this.c;
                g16 I = g16.I(uy0Var, wieVar, imageView);
                boolean z2 = ((boolean[]) obj3)[0];
                int i = this.b;
                if (!z2) {
                    j8d j8dVar2 = wv4Var.k1;
                    Pattern pattern = f7f.a;
                    if ((j8dVar2 != null && j8dVar2.is_assigned_to_my_wallet) || f7f.f(i, str) != null) {
                        z = true;
                        I.l(R.drawable.menu_transfer, ki6.M0(2131750432, null), new uv4(activity, i, wv4Var, str, wieVar, (byte) 1), z);
                        I.b(R.drawable.msg_openin, ki6.M0(2131750394, null), new vv4(activity, j8dVar, (byte) 1), false);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        wv4Var.x0(imageView, I, true);
                        break;
                    }
                }
                z = false;
                I.l(R.drawable.menu_transfer, ki6.M0(2131750432, null), new uv4(activity, i, wv4Var, str, wieVar, (byte) 1), z);
                I.b(R.drawable.msg_openin, ki6.M0(2131750394, null), new vv4(activity, j8dVar, (byte) 1), false);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                wv4Var.x0(imageView, I, true);
                break;
            default:
                sya syaVar = (sya) dz0Var;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view2;
                f38 f38Var = (f38) obj3;
                int[] iArr = (int[]) obj2;
                x0 x0Var = (x0) obj;
                Editable text = editTextBoldCursor.getText();
                try {
                    double parseDouble = TextUtils.isEmpty(text) ? 0.0d : Double.parseDouble(text.toString());
                    int i2 = this.b;
                    if (parseDouble <= gj7.w1(i2).r4.d3.f() / 1.0E9d) {
                        if (!TextUtils.isEmpty(text) && parseDouble < gj7.w1(i2).r4.c3.f() / 1.0E9d) {
                            editTextBoldCursor.setText(Double.toString(gj7.w1(i2).r4.c3.f() / 1.0E9d));
                            editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                            int i3 = -iArr[0];
                            iArr[0] = i3;
                            nm.F3(i3, f38Var, null);
                            break;
                        } else if (o5b.v(i2, true).f.toDouble() >= parseDouble) {
                            x0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                            syaVar.dismiss();
                            break;
                        } else {
                            new zce(context, this.c, uk.j((long) (parseDouble * 1.0E9d), vk.b), new sd((byte) 10));
                            break;
                        }
                    } else {
                        editTextBoldCursor.setText(Double.toString(gj7.w1(i2).r4.d3.f() / 1.0E9d));
                        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                        int i4 = -iArr[0];
                        iArr[0] = i4;
                        nm.F3(i4, f38Var, null);
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sv4(sya syaVar, EditTextBoldCursor editTextBoldCursor, int i, f38 f38Var, int[] iArr, Context context, wie wieVar, x0 x0Var) {
        this.d = syaVar;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = f38Var;
        this.h = iArr;
        this.n = context;
        this.c = wieVar;
        this.r = x0Var;
    }
}
