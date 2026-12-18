// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kr6 extends r4b {
    public boolean H;
    public int I;
    public int J;
    public final /* synthetic */ ut6 K;
    public final l98[] a;
    public final EditTextBoldCursor[] b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public String h;
    public String n;
    public String r;
    public TL_account.Password s;
    public Bundle w;
    public boolean x;
    public final boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public kr6(ut6 ut6Var, Context context, int i) {
        super(context);
        this.K = ut6Var;
        this.y = i;
        final byte b = 1;
        setOrientation(1);
        int i2 = i == 1 ? 1 : 2;
        this.b = new EditTextBoldCursor[i2];
        this.a = new l98[i2];
        TextView textView = new TextView(context);
        this.c = textView;
        float f = 18.0f;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(cm.o());
        float f2 = 2.0f;
        textView.setLineSpacing(cm.M(2.0f), 1.0f);
        textView.setGravity(49);
        textView.setText(on6.M0(2131745120, null));
        addView(textView, zdf.t(-2, -2, 1, 8, cm.P1() ? 16 : 72, 8, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(cm.M(2.0f), 1.0f);
        addView(textView2, zdf.t(-2, -2, 1, 8, 6, 8, 16));
        final byte b2 = 0;
        final int i3 = 0;
        while (i3 < this.b.length) {
            l98 l98Var = new l98(context, null);
            this.a[i3] = l98Var;
            l98Var.setText(on6.M0(i == 0 ? i3 == 0 ? 2131746816 : 2131746814 : 2131747048, null));
            this.b[i3] = new EditTextBoldCursor(context);
            this.b[i3].setCursorSize(cm.M(20.0f));
            this.b[i3].setCursorWidth(1.5f);
            this.b[i3].setImeOptions(268435461);
            this.b[i3].setTextSize(1, f);
            this.b[i3].setMaxLines(1);
            this.b[i3].setBackground(null);
            int M = cm.M(16.0f);
            this.b[i3].setPadding(M, M, M, M);
            if (i == 0) {
                this.b[i3].setInputType(v18.M1);
                this.b[i3].setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            this.b[i3].setTypeface(Typeface.DEFAULT);
            this.b[i3].setGravity(on6.a0 ? 5 : 3);
            EditTextBoldCursor editTextBoldCursor = this.b[i3];
            boolean z = i3 == 0 && i == 0;
            editTextBoldCursor.addTextChangedListener(new b02(this, z));
            float f3 = f2;
            this.b[i3].setOnFocusChangeListener(new qu0(l98Var, (byte) 7));
            if (z) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                linearLayout.addView(this.b[i3], zdf.l(1.0f, 0, -2));
                ImageView imageView = new ImageView(context);
                this.f = imageView;
                imageView.setImageResource(R.drawable.msg_message);
                cm.W3(imageView, true, 0.1f, true, false);
                imageView.setOnClickListener(new View.OnClickListener(this) { // from class: hr6
                    public final /* synthetic */ kr6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        kr6 kr6Var = this.b;
                        switch (b3) {
                            case 0:
                                ImageView imageView2 = kr6Var.f;
                                EditTextBoldCursor[] editTextBoldCursorArr = kr6Var.b;
                                kr6Var.H = !kr6Var.H;
                                for (int i4 = 0; i4 < editTextBoldCursorArr.length; i4++) {
                                    int selectionStart = editTextBoldCursorArr[i4].getSelectionStart();
                                    int selectionEnd = editTextBoldCursorArr[i4].getSelectionEnd();
                                    editTextBoldCursorArr[i4].setInputType((kr6Var.H ? v18.Z1 : 128) | 1);
                                    editTextBoldCursorArr[i4].setSelection(selectionStart, selectionEnd);
                                }
                                imageView2.setTag(Boolean.valueOf(kr6Var.H));
                                m7c.s(imageView2, kr6Var.H ? j6c.f6 : j6c.B6, null, PorterDuff.Mode.SRC_ATOP);
                                break;
                            default:
                                if (kr6Var.y) {
                                    kr6Var.n(kr6Var.n, null);
                                    break;
                                } else {
                                    kr6Var.n(null, null);
                                    break;
                                }
                        }
                    }
                });
                linearLayout.addView(imageView, zdf.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                l98Var.addView(linearLayout, zdf.c(-2.0f, -1));
            } else {
                l98Var.addView(this.b[i3], zdf.c(-2.0f, -1));
            }
            l98Var.e(this.b[i3]);
            addView(l98Var, zdf.t(-1, -2, 1, 16, 16, 16, 0));
            this.b[i3].setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: ir6
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView3, int i4, KeyEvent keyEvent) {
                    kr6 kr6Var = kr6.this;
                    if (i3 == 0) {
                        EditTextBoldCursor[] editTextBoldCursorArr = kr6Var.b;
                        if (editTextBoldCursorArr.length == 2) {
                            editTextBoldCursorArr[1].requestFocus();
                            return true;
                        }
                    }
                    if (i4 != 5) {
                        return false;
                    }
                    kr6Var.h(null);
                    return true;
                }
            });
            i3++;
            f2 = f3;
            f = 18.0f;
        }
        float f4 = f2;
        TextView textView3 = this.d;
        if (i == 0) {
            textView3.setText(on6.M0(2131746815, "PleaseEnterNewFirstPasswordLogin"));
        } else {
            textView3.setText(on6.M0(2131747046, "PasswordHintTextLogin"));
        }
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(19);
        textView4.setTextSize(1, 15.0f);
        textView4.setLineSpacing(cm.M(f4), 1.0f);
        textView4.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        textView4.setText(on6.M0(2131742236, null));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(textView4, zdf.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout, zdf.r(-1, -1, 80));
        e29.w(textView4);
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: hr6
            public final /* synthetic */ kr6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                kr6 kr6Var = this.b;
                switch (b3) {
                    case 0:
                        ImageView imageView2 = kr6Var.f;
                        EditTextBoldCursor[] editTextBoldCursorArr = kr6Var.b;
                        kr6Var.H = !kr6Var.H;
                        for (int i4 = 0; i4 < editTextBoldCursorArr.length; i4++) {
                            int selectionStart = editTextBoldCursorArr[i4].getSelectionStart();
                            int selectionEnd = editTextBoldCursorArr[i4].getSelectionEnd();
                            editTextBoldCursorArr[i4].setInputType((kr6Var.H ? v18.Z1 : 128) | 1);
                            editTextBoldCursorArr[i4].setSelection(selectionStart, selectionEnd);
                        }
                        imageView2.setTag(Boolean.valueOf(kr6Var.H));
                        m7c.s(imageView2, kr6Var.H ? j6c.f6 : j6c.B6, null, PorterDuff.Mode.SRC_ATOP);
                        break;
                    default:
                        if (kr6Var.y) {
                            kr6Var.n(kr6Var.n, null);
                            break;
                        } else {
                            kr6Var.n(null, null);
                            break;
                        }
                }
            }
        });
    }

    @Override // r4b
    public final boolean b() {
        return true;
    }

    @Override // r4b
    public final boolean c(boolean z) {
        this.K.G1(true, true);
        this.w = null;
        this.x = false;
        return true;
    }

    @Override // r4b
    public final void d() {
        this.x = false;
    }

    @Override // r4b
    public String getHeaderName() {
        return on6.M0(2131747941, "NewPassword");
    }

    @Override // r4b
    public final void h(String str) {
        if (this.x) {
            return;
        }
        EditTextBoldCursor[] editTextBoldCursorArr = this.b;
        String obj = editTextBoldCursorArr[0].getText().toString();
        int length = obj.length();
        ut6 ut6Var = this.K;
        if (length == 0) {
            if (ut6Var.getParentActivity() != null) {
                try {
                    editTextBoldCursorArr[0].performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                cm.C3(editTextBoldCursorArr[0]);
                return;
            }
            return;
        }
        if (this.y) {
            this.x = true;
            ut6Var.J1(0, true);
            n(this.n, obj);
        } else {
            if (!obj.equals(editTextBoldCursorArr[1].getText().toString())) {
                if (ut6Var.getParentActivity() == null) {
                    return;
                }
                try {
                    editTextBoldCursorArr[1].performHapticFeedback(3, 2);
                } catch (Exception unused2) {
                }
                cm.C3(editTextBoldCursorArr[1]);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("emailCode", this.h);
            bundle.putString("new_password", obj);
            bundle.putString("password", this.r);
            ut6Var.S1(10, true, bundle, false);
        }
    }

    @Override // r4b
    public final void j() {
        cm.g3(new nd6(this, (byte) 10), ut6.F0);
    }

    @Override // r4b
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_params" + (this.y ? 1 : 0));
        this.w = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // r4b
    public final void l(Bundle bundle) {
        if (this.w != null) {
            bundle.putBundle("recoveryview_params" + (this.y ? 1 : 0), this.w);
        }
    }

    @Override // r4b
    public final void m(Bundle bundle, boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (bundle == null) {
            return;
        }
        int i = 0;
        while (true) {
            editTextBoldCursorArr = this.b;
            if (i >= editTextBoldCursorArr.length) {
                break;
            }
            editTextBoldCursorArr[i].setText("");
            i++;
        }
        this.w = bundle;
        this.h = bundle.getString("emailCode");
        String string = this.w.getString("password");
        this.r = string;
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            TL_account.Password TLdeserialize = TL_account.Password.TLdeserialize(serializedData, serializedData.readInt32(false), false);
            this.s = TLdeserialize;
            TwoStepVerificationActivity.m0(TLdeserialize);
        }
        this.n = this.w.getString("new_password");
        this.K.V1(editTextBoldCursorArr[0]);
        editTextBoldCursorArr[0].requestFocus();
    }

    public final void n(String str, String str2) {
        TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
        tL_auth_recoverPassword.code = this.h;
        if (!TextUtils.isEmpty(str)) {
            tL_auth_recoverPassword.flags |= 1;
            TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
            tL_auth_recoverPassword.new_settings = passwordinputsettings;
            passwordinputsettings.flags |= 1;
            passwordinputsettings.hint = str2 != null ? str2 : "";
            passwordinputsettings.new_algo = this.s.new_algo;
        }
        Utilities.e.b(new yf5(this, str, str2, tL_auth_recoverPassword, (byte) 17));
    }

    @Override // r4b
    public final void updateColors() {
        this.c.setTextColor(j6c.v0(null, j6c.A6, false));
        this.d.setTextColor(j6c.v0(null, j6c.x6, false));
        for (EditTextBoldCursor editTextBoldCursor : this.b) {
            editTextBoldCursor.setTextColor(j6c.v0(null, j6c.A6, false));
            editTextBoldCursor.setCursorColor(j6c.v0(null, j6c.f6, false));
        }
        for (l98 l98Var : this.a) {
            l98Var.f();
        }
        this.e.setTextColor(j6c.v0(null, j6c.k6, false));
        ImageView imageView = this.f;
        if (imageView != null) {
            int v0 = j6c.v0(null, this.H ? j6c.f6 : j6c.B6, false);
            ut6.u1(imageView, v0, this.I, PorterDuff.Mode.SRC_ATOP);
            this.I = v0;
            int themedColor = this.K.getThemedColor(j6c.c6);
            ut6.v1(imageView, themedColor, this.J);
            this.J = themedColor;
        }
    }
}
