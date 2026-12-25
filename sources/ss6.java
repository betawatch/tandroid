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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ss6 extends p5b {
    public boolean H;
    public int I;
    public int J;
    public final /* synthetic */ bv6 K;
    public final da8[] a;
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
    public ss6(bv6 bv6Var, Context context, int i) {
        super(context);
        this.K = bv6Var;
        this.y = i;
        final byte b = 1;
        setOrientation(1);
        int i2 = i == 1 ? 1 : 2;
        this.b = new EditTextBoldCursor[i2];
        this.a = new da8[i2];
        TextView textView = new TextView(context);
        this.c = textView;
        float f = 18.0f;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(cn.o());
        float f2 = 2.0f;
        textView.setLineSpacing(cn.M(2.0f), 1.0f);
        textView.setGravity(49);
        textView.setText(uo6.M0(2131745078, null));
        addView(textView, eff.t(-2, -2, 1, 8, cn.Q1() ? 16 : 72, 8, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView2, eff.t(-2, -2, 1, 8, 6, 8, 16));
        final byte b2 = 0;
        final int i3 = 0;
        while (i3 < this.b.length) {
            da8 da8Var = new da8(context, null);
            this.a[i3] = da8Var;
            da8Var.setText(uo6.M0(i == 0 ? i3 == 0 ? 2131746774 : 2131746772 : 2131747007, null));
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
                this.b[i3].setInputType(v28.M1);
                this.b[i3].setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            this.b[i3].setTypeface(Typeface.DEFAULT);
            this.b[i3].setGravity(uo6.a0 ? 5 : 3);
            EditTextBoldCursor editTextBoldCursor = this.b[i3];
            boolean z = i3 == 0 && i == 0;
            editTextBoldCursor.addTextChangedListener(new x02(this, z));
            float f3 = f2;
            this.b[i3].setOnFocusChangeListener(new pv0(da8Var, (byte) 7));
            if (z) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                linearLayout.addView(this.b[i3], eff.l(1.0f, 0, -2));
                ImageView imageView = new ImageView(context);
                this.f = imageView;
                imageView.setImageResource(R.drawable.msg_message);
                cn.X3(imageView, true, 0.1f, true, false);
                imageView.setOnClickListener(new View.OnClickListener(this) { // from class: ps6
                    public final /* synthetic */ ss6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        ss6 ss6Var = this.b;
                        switch (b3) {
                            case 0:
                                ImageView imageView2 = ss6Var.f;
                                EditTextBoldCursor[] editTextBoldCursorArr = ss6Var.b;
                                ss6Var.H = !ss6Var.H;
                                for (int i4 = 0; i4 < editTextBoldCursorArr.length; i4++) {
                                    int selectionStart = editTextBoldCursorArr[i4].getSelectionStart();
                                    int selectionEnd = editTextBoldCursorArr[i4].getSelectionEnd();
                                    editTextBoldCursorArr[i4].setInputType((ss6Var.H ? v28.Z1 : 128) | 1);
                                    editTextBoldCursorArr[i4].setSelection(selectionStart, selectionEnd);
                                }
                                imageView2.setTag(Boolean.valueOf(ss6Var.H));
                                f8c.s(imageView2, ss6Var.H ? d7c.f6 : d7c.B6, null, PorterDuff.Mode.SRC_ATOP);
                                break;
                            default:
                                if (ss6Var.y) {
                                    ss6Var.n(ss6Var.n, null);
                                    break;
                                } else {
                                    ss6Var.n(null, null);
                                    break;
                                }
                        }
                    }
                });
                linearLayout.addView(imageView, eff.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                da8Var.addView(linearLayout, eff.c(-2.0f, -1));
            } else {
                da8Var.addView(this.b[i3], eff.c(-2.0f, -1));
            }
            da8Var.e(this.b[i3]);
            addView(da8Var, eff.t(-1, -2, 1, 16, 16, 16, 0));
            this.b[i3].setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: qs6
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView3, int i4, KeyEvent keyEvent) {
                    ss6 ss6Var = ss6.this;
                    if (i3 == 0) {
                        EditTextBoldCursor[] editTextBoldCursorArr = ss6Var.b;
                        if (editTextBoldCursorArr.length == 2) {
                            editTextBoldCursorArr[1].requestFocus();
                            return true;
                        }
                    }
                    if (i4 != 5) {
                        return false;
                    }
                    ss6Var.h(null);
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
            textView3.setText(uo6.M0(2131746773, "PleaseEnterNewFirstPasswordLogin"));
        } else {
            textView3.setText(uo6.M0(2131747005, "PasswordHintTextLogin"));
        }
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(19);
        textView4.setTextSize(1, 15.0f);
        textView4.setLineSpacing(cn.M(f4), 1.0f);
        textView4.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        textView4.setText(uo6.M0(2131742163, null));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(textView4, eff.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout, eff.r(-1, -1, 80));
        xg8.n(textView4);
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: ps6
            public final /* synthetic */ ss6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ss6 ss6Var = this.b;
                switch (b3) {
                    case 0:
                        ImageView imageView2 = ss6Var.f;
                        EditTextBoldCursor[] editTextBoldCursorArr = ss6Var.b;
                        ss6Var.H = !ss6Var.H;
                        for (int i4 = 0; i4 < editTextBoldCursorArr.length; i4++) {
                            int selectionStart = editTextBoldCursorArr[i4].getSelectionStart();
                            int selectionEnd = editTextBoldCursorArr[i4].getSelectionEnd();
                            editTextBoldCursorArr[i4].setInputType((ss6Var.H ? v28.Z1 : 128) | 1);
                            editTextBoldCursorArr[i4].setSelection(selectionStart, selectionEnd);
                        }
                        imageView2.setTag(Boolean.valueOf(ss6Var.H));
                        f8c.s(imageView2, ss6Var.H ? d7c.f6 : d7c.B6, null, PorterDuff.Mode.SRC_ATOP);
                        break;
                    default:
                        if (ss6Var.y) {
                            ss6Var.n(ss6Var.n, null);
                            break;
                        } else {
                            ss6Var.n(null, null);
                            break;
                        }
                }
            }
        });
    }

    @Override // p5b
    public final boolean b() {
        return true;
    }

    @Override // p5b
    public final boolean c(boolean z) {
        this.K.O1(true, true);
        this.w = null;
        this.x = false;
        return true;
    }

    @Override // p5b
    public final void d() {
        this.x = false;
    }

    @Override // p5b
    public String getHeaderName() {
        return uo6.M0(2131747900, "NewPassword");
    }

    @Override // p5b
    public final void h(String str) {
        if (this.x) {
            return;
        }
        EditTextBoldCursor[] editTextBoldCursorArr = this.b;
        String obj = editTextBoldCursorArr[0].getText().toString();
        int length = obj.length();
        bv6 bv6Var = this.K;
        if (length == 0) {
            if (bv6Var.getParentActivity() != null) {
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
            bv6Var.R1(0, true);
            n(this.n, obj);
        } else {
            if (!obj.equals(editTextBoldCursorArr[1].getText().toString())) {
                if (bv6Var.getParentActivity() == null) {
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
            bv6Var.a2(10, true, bundle, false);
        }
    }

    @Override // p5b
    public final void j() {
        cn.h3(new q46(this, (byte) 18), bv6.G0);
    }

    @Override // p5b
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_params" + (this.y ? 1 : 0));
        this.w = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // p5b
    public final void l(Bundle bundle) {
        if (this.w != null) {
            bundle.putBundle("recoveryview_params" + (this.y ? 1 : 0), this.w);
        }
    }

    @Override // p5b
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
        Utilities.e.b(new ti5((Object) this, str, (Serializable) str2, (Object) tLMethod_auth_recoverPassword, (byte) 15));
    }

    @Override // p5b
    public final void updateColors() {
        this.c.setTextColor(d7c.v0(null, d7c.A6, false));
        this.d.setTextColor(d7c.v0(null, d7c.x6, false));
        for (EditTextBoldCursor editTextBoldCursor : this.b) {
            editTextBoldCursor.setTextColor(d7c.v0(null, d7c.A6, false));
            editTextBoldCursor.setCursorColor(d7c.v0(null, d7c.f6, false));
        }
        for (da8 da8Var : this.a) {
            da8Var.f();
        }
        this.e.setTextColor(d7c.v0(null, d7c.k6, false));
        ImageView imageView = this.f;
        if (imageView != null) {
            int v0 = d7c.v0(null, this.H ? d7c.f6 : d7c.B6, false);
            bv6.B1(imageView, v0, this.I, PorterDuff.Mode.SRC_ATOP);
            this.I = v0;
            int themedColor = this.K.getThemedColor(d7c.c6);
            bv6.C1(imageView, themedColor, this.J);
            this.J = themedColor;
        }
    }
}
