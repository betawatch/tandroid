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
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_auth_recoverPassword;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class us6 extends o6b {
    public boolean H;
    public int I;
    public int J;
    public final /* synthetic */ ev6 K;
    public final ab8[] a;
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
    public us6(ev6 ev6Var, Context context, int i) {
        super(context);
        this.K = ev6Var;
        this.y = i;
        final byte b = 1;
        setOrientation(1);
        int i2 = i == 1 ? 1 : 2;
        this.b = new EditTextBoldCursor[i2];
        this.a = new ab8[i2];
        TextView textView = new TextView(context);
        this.c = textView;
        float f = 18.0f;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(cn.o());
        float f2 = 2.0f;
        textView.setLineSpacing(cn.M(2.0f), 1.0f);
        textView.setGravity(49);
        textView.setText(xo6.M0(2131745075, null));
        addView(textView, mgf.t(-2, -2, 1, 8, cn.Q1() ? 16 : 72, 8, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView2, mgf.t(-2, -2, 1, 8, 6, 8, 16));
        final byte b2 = 0;
        final int i3 = 0;
        while (i3 < this.b.length) {
            ab8 ab8Var = new ab8(context, null);
            this.a[i3] = ab8Var;
            ab8Var.setText(xo6.M0(i == 0 ? i3 == 0 ? 2131746771 : 2131746769 : 2131747004, null));
            this.b[i3] = new EditTextBoldCursor(context);
            this.b[i3].setCursorSize(cn.M(20.0f));
            this.b[i3].setCursorWidth(1.5f);
            this.b[i3].setImeOptions(268435461);
            this.b[i3].setTextSize(1, f);
            this.b[i3].setMaxLines(1);
            this.b[i3].setBackground(null);
            int M = cn.M(16.0f);
            this.b[i3].setPadding(M, M, M, M);
            if (i == 0) {
                this.b[i3].setInputType(j38.M1);
                this.b[i3].setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            this.b[i3].setTypeface(Typeface.DEFAULT);
            this.b[i3].setGravity(xo6.a0 ? 5 : 3);
            EditTextBoldCursor editTextBoldCursor = this.b[i3];
            boolean z = i3 == 0 && i == 0;
            editTextBoldCursor.addTextChangedListener(new z02(this, z));
            float f3 = f2;
            this.b[i3].setOnFocusChangeListener(new qv0(ab8Var, (byte) 7));
            if (z) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                linearLayout.addView(this.b[i3], mgf.l(1.0f, 0, -2));
                ImageView imageView = new ImageView(context);
                this.f = imageView;
                imageView.setImageResource(R.drawable.msg_message);
                cn.X3(imageView, true, 0.1f, true, false);
                imageView.setOnClickListener(new View.OnClickListener(this) { // from class: rs6
                    public final /* synthetic */ us6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        us6 us6Var = this.b;
                        switch (b3) {
                            case 0:
                                ImageView imageView2 = us6Var.f;
                                EditTextBoldCursor[] editTextBoldCursorArr = us6Var.b;
                                us6Var.H = !us6Var.H;
                                for (int i4 = 0; i4 < editTextBoldCursorArr.length; i4++) {
                                    int selectionStart = editTextBoldCursorArr[i4].getSelectionStart();
                                    int selectionEnd = editTextBoldCursorArr[i4].getSelectionEnd();
                                    editTextBoldCursorArr[i4].setInputType((us6Var.H ? j38.Z1 : 128) | 1);
                                    editTextBoldCursorArr[i4].setSelection(selectionStart, selectionEnd);
                                }
                                imageView2.setTag(Boolean.valueOf(us6Var.H));
                                n9c.s(imageView2, us6Var.H ? l8c.f6 : l8c.B6, null, PorterDuff.Mode.SRC_ATOP);
                                break;
                            default:
                                if (us6Var.y) {
                                    us6Var.n(us6Var.n, null);
                                    break;
                                } else {
                                    us6Var.n(null, null);
                                    break;
                                }
                        }
                    }
                });
                linearLayout.addView(imageView, mgf.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                ab8Var.addView(linearLayout, mgf.c(-2.0f, -1));
            } else {
                ab8Var.addView(this.b[i3], mgf.c(-2.0f, -1));
            }
            ab8Var.e(this.b[i3]);
            addView(ab8Var, mgf.t(-1, -2, 1, 16, 16, 16, 0));
            this.b[i3].setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: ss6
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView3, int i4, KeyEvent keyEvent) {
                    us6 us6Var = us6.this;
                    if (i3 == 0) {
                        EditTextBoldCursor[] editTextBoldCursorArr = us6Var.b;
                        if (editTextBoldCursorArr.length == 2) {
                            editTextBoldCursorArr[1].requestFocus();
                            return true;
                        }
                    }
                    if (i4 != 5) {
                        return false;
                    }
                    us6Var.h(null);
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
            textView3.setText(xo6.M0(2131746770, "PleaseEnterNewFirstPasswordLogin"));
        } else {
            textView3.setText(xo6.M0(2131747002, "PasswordHintTextLogin"));
        }
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(19);
        textView4.setTextSize(1, 15.0f);
        textView4.setLineSpacing(cn.M(f4), 1.0f);
        textView4.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        textView4.setText(xo6.M0(2131742160, null));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(textView4, mgf.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout, mgf.r(-1, -1, 80));
        xh8.n(textView4);
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: rs6
            public final /* synthetic */ us6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                us6 us6Var = this.b;
                switch (b3) {
                    case 0:
                        ImageView imageView2 = us6Var.f;
                        EditTextBoldCursor[] editTextBoldCursorArr = us6Var.b;
                        us6Var.H = !us6Var.H;
                        for (int i4 = 0; i4 < editTextBoldCursorArr.length; i4++) {
                            int selectionStart = editTextBoldCursorArr[i4].getSelectionStart();
                            int selectionEnd = editTextBoldCursorArr[i4].getSelectionEnd();
                            editTextBoldCursorArr[i4].setInputType((us6Var.H ? j38.Z1 : 128) | 1);
                            editTextBoldCursorArr[i4].setSelection(selectionStart, selectionEnd);
                        }
                        imageView2.setTag(Boolean.valueOf(us6Var.H));
                        n9c.s(imageView2, us6Var.H ? l8c.f6 : l8c.B6, null, PorterDuff.Mode.SRC_ATOP);
                        break;
                    default:
                        if (us6Var.y) {
                            us6Var.n(us6Var.n, null);
                            break;
                        } else {
                            us6Var.n(null, null);
                            break;
                        }
                }
            }
        });
    }

    @Override // o6b
    public final boolean b() {
        return true;
    }

    @Override // o6b
    public final boolean c(boolean z) {
        this.K.O1(true, true);
        this.w = null;
        this.x = false;
        return true;
    }

    @Override // o6b
    public final void d() {
        this.x = false;
    }

    @Override // o6b
    public String getHeaderName() {
        return xo6.M0(2131747897, "NewPassword");
    }

    @Override // o6b
    public final void h(String str) {
        if (this.x) {
            return;
        }
        EditTextBoldCursor[] editTextBoldCursorArr = this.b;
        String obj = editTextBoldCursorArr[0].getText().toString();
        int length = obj.length();
        ev6 ev6Var = this.K;
        if (length == 0) {
            if (ev6Var.getParentActivity() != null) {
                try {
                    editTextBoldCursorArr[0].performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                cn.D3(editTextBoldCursorArr[0]);
                return;
            }
            return;
        }
        if (this.y) {
            this.x = true;
            ev6Var.R1(0, true);
            n(this.n, obj);
        } else {
            if (!obj.equals(editTextBoldCursorArr[1].getText().toString())) {
                if (ev6Var.getParentActivity() == null) {
                    return;
                }
                try {
                    editTextBoldCursorArr[1].performHapticFeedback(3, 2);
                } catch (Exception unused2) {
                }
                cn.D3(editTextBoldCursorArr[1]);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("emailCode", this.h);
            bundle.putString("new_password", obj);
            bundle.putString("password", this.r);
            ev6Var.a2(10, true, bundle, false);
        }
    }

    @Override // o6b
    public final void j() {
        cn.h3(new u46(this, (byte) 16), ev6.G0);
    }

    @Override // o6b
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_params" + (this.y ? 1 : 0));
        this.w = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // o6b
    public final void l(Bundle bundle) {
        if (this.w != null) {
            bundle.putBundle("recoveryview_params" + (this.y ? 1 : 0), this.w);
        }
    }

    @Override // o6b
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
        this.K.d2(editTextBoldCursorArr[0]);
        editTextBoldCursorArr[0].requestFocus();
    }

    public final void n(String str, String str2) {
        TLMethod_auth_recoverPassword tLMethod_auth_recoverPassword = new TLMethod_auth_recoverPassword();
        tLMethod_auth_recoverPassword.code = this.h;
        if (!TextUtils.isEmpty(str)) {
            TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
            tLMethod_auth_recoverPassword.new_settings = passwordinputsettings;
            passwordinputsettings.flags |= 1;
            passwordinputsettings.hint = str2 != null ? str2 : "";
            passwordinputsettings.new_algo = this.s.new_algo;
        }
        Utilities.e.b(new xi5((Object) this, str, (Serializable) str2, (Object) tLMethod_auth_recoverPassword, (byte) 15));
    }

    @Override // o6b
    public final void updateColors() {
        this.c.setTextColor(l8c.v0(null, l8c.A6, false));
        this.d.setTextColor(l8c.v0(null, l8c.x6, false));
        for (EditTextBoldCursor editTextBoldCursor : this.b) {
            editTextBoldCursor.setTextColor(l8c.v0(null, l8c.A6, false));
            editTextBoldCursor.setCursorColor(l8c.v0(null, l8c.f6, false));
        }
        for (ab8 ab8Var : this.a) {
            ab8Var.f();
        }
        this.e.setTextColor(l8c.v0(null, l8c.k6, false));
        ImageView imageView = this.f;
        if (imageView != null) {
            int v0 = l8c.v0(null, this.H ? l8c.f6 : l8c.B6, false);
            ev6.B1(imageView, v0, this.I, PorterDuff.Mode.SRC_ATOP);
            this.I = v0;
            int themedColor = this.K.getThemedColor(l8c.c6);
            ev6.C1(imageView, themedColor, this.J);
            this.J = themedColor;
        }
    }
}
