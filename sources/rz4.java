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
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz4 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ bqd c;
    public final /* synthetic */ d01 d;
    public final /* synthetic */ View e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Serializable h;
    public final /* synthetic */ Context n;
    public final /* synthetic */ Object r;

    public /* synthetic */ rz4(vz4 vz4Var, ImageView imageView, bqd bqdVar, boolean[] zArr, int i, String str, Activity activity, TL_fragment.TL_collectibleInfo tL_collectibleInfo) {
        this.d = vz4Var;
        this.e = imageView;
        this.c = bqdVar;
        this.f = zArr;
        this.b = i;
        this.h = str;
        this.n = activity;
        this.r = tL_collectibleInfo;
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
        d01 d01Var = this.d;
        switch (b) {
            case 0:
                vz4 vz4Var = (vz4) d01Var;
                ImageView imageView = (ImageView) view2;
                String str = (String) obj2;
                Activity activity = (Activity) context;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) obj;
                uz0 uz0Var = vz4Var.c;
                bqd bqdVar = this.c;
                w66 I = w66.I(uz0Var, bqdVar, imageView);
                boolean z2 = ((boolean[]) obj3)[0];
                int i = this.b;
                if (!z2) {
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo2 = vz4Var.k1;
                    Pattern pattern = gfe.a;
                    if ((tL_collectibleInfo2 != null && tL_collectibleInfo2.is_assigned_to_my_wallet) || gfe.f(i, str) != null) {
                        z = true;
                        I.l(R.drawable.menu_transfer, oo6.M0(2131750432, null), new tz4(activity, i, vz4Var, str, bqdVar, (byte) 1), z);
                        I.b(R.drawable.msg_openin, oo6.M0(2131750394, null), new uz4(activity, tL_collectibleInfo, (byte) 1), false);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        vz4Var.x0(imageView, I, true);
                        break;
                    }
                }
                z = false;
                I.l(R.drawable.menu_transfer, oo6.M0(2131750432, null), new tz4(activity, i, vz4Var, str, bqdVar, (byte) 1), z);
                I.b(R.drawable.msg_openin, oo6.M0(2131750394, null), new uz4(activity, tL_collectibleInfo, (byte) 1), false);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                vz4Var.x0(imageView, I, true);
                break;
            default:
                v8b v8bVar = (v8b) d01Var;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view2;
                y98 y98Var = (y98) obj3;
                int[] iArr = (int[]) obj2;
                x0 x0Var = (x0) obj;
                Editable text = editTextBoldCursor.getText();
                try {
                    double parseDouble = TextUtils.isEmpty(text) ? 0.0d : Double.parseDouble(text.toString());
                    int i2 = this.b;
                    if (parseDouble <= wp7.w1(i2).r4.d3.f() / 1.0E9d) {
                        if (!TextUtils.isEmpty(text) && parseDouble < wp7.w1(i2).r4.c3.f() / 1.0E9d) {
                            editTextBoldCursor.setText(Double.toString(wp7.w1(i2).r4.c3.f() / 1.0E9d));
                            editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                            int i3 = -iArr[0];
                            iArr[0] = i3;
                            an.F3(i3, y98Var, null);
                            break;
                        } else if (tfb.v(i2, true).f.toDouble() >= parseDouble) {
                            x0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                            v8bVar.dismiss();
                            break;
                        } else {
                            new yjd(context, this.c, hl.j((long) (parseDouble * 1.0E9d), il.b), new wd((byte) 10));
                            break;
                        }
                    } else {
                        editTextBoldCursor.setText(Double.toString(wp7.w1(i2).r4.d3.f() / 1.0E9d));
                        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                        int i4 = -iArr[0];
                        iArr[0] = i4;
                        an.F3(i4, y98Var, null);
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ rz4(v8b v8bVar, EditTextBoldCursor editTextBoldCursor, int i, y98 y98Var, int[] iArr, Context context, bqd bqdVar, x0 x0Var) {
        this.d = v8bVar;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = y98Var;
        this.h = iArr;
        this.n = context;
        this.c = bqdVar;
        this.r = x0Var;
    }
}
