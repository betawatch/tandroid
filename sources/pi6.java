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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class pi6 extends csa {
    public boolean E;
    public int F;
    public int G;
    public final /* synthetic */ xk6 H;
    public final sy7[] a;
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
    public pi6(xk6 xk6Var, Context context, int i) {
        super(context);
        this.H = xk6Var;
        this.y = i;
        final byte b = 1;
        setOrientation(1);
        int i2 = i == 1 ? 1 : 2;
        this.b = new EditTextBoldCursor[i2];
        this.a = new sy7[i2];
        TextView textView = new TextView(context);
        this.c = textView;
        float f = 18.0f;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(gl.o());
        float f2 = 2.0f;
        textView.setLineSpacing(gl.M(2.0f), 1.0f);
        textView.setGravity(49);
        textView.setText(ue6.M0(2131745237, null));
        addView(textView, vxe.t(-2, -2, 1, 8, gl.N1() ? 16 : 72, 8, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView2, vxe.t(-2, -2, 1, 8, 6, 8, 16));
        final byte b2 = 0;
        final int i3 = 0;
        while (i3 < this.b.length) {
            sy7 sy7Var = new sy7(context, null);
            this.a[i3] = sy7Var;
            sy7Var.setText(ue6.M0(i == 0 ? i3 == 0 ? 2131746924 : 2131746922 : 2131747156, null));
            this.b[i3] = new EditTextBoldCursor(context);
            this.b[i3].setCursorSize(gl.M(20.0f));
            this.b[i3].setCursorWidth(1.5f);
            this.b[i3].setImeOptions(268435461);
            this.b[i3].setTextSize(1, f);
            this.b[i3].setMaxLines(1);
            this.b[i3].setBackground(null);
            int M = gl.M(16.0f);
            this.b[i3].setPadding(M, M, M, M);
            if (i == 0) {
                this.b[i3].setInputType(or7.M1);
                this.b[i3].setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            this.b[i3].setTypeface(Typeface.DEFAULT);
            this.b[i3].setGravity(ue6.a0 ? 5 : 3);
            EditTextBoldCursor editTextBoldCursor = this.b[i3];
            boolean z = i3 == 0 && i == 0;
            editTextBoldCursor.addTextChangedListener(new ly1(this, z));
            float f3 = f2;
            this.b[i3].setOnFocusChangeListener(new ft0(sy7Var, (byte) 7));
            if (z) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                linearLayout.addView(this.b[i3], vxe.l(1.0f, 0, -2));
                ImageView imageView = new ImageView(context);
                this.f = imageView;
                imageView.setImageResource(R.drawable.msg_message);
                gl.U3(imageView, true, 0.1f, true, false);
                imageView.setOnClickListener(new View.OnClickListener(this) { // from class: mi6
                    public final /* synthetic */ pi6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        pi6 pi6Var = this.b;
                        switch (b3) {
                            case 0:
                                ImageView imageView2 = pi6Var.f;
                                EditTextBoldCursor[] editTextBoldCursorArr = pi6Var.b;
                                pi6Var.E = !pi6Var.E;
                                for (int i4 = 0; i4 < editTextBoldCursorArr.length; i4++) {
                                    int selectionStart = editTextBoldCursorArr[i4].getSelectionStart();
                                    int selectionEnd = editTextBoldCursorArr[i4].getSelectionEnd();
                                    editTextBoldCursorArr[i4].setInputType((pi6Var.E ? or7.Z1 : 128) | 1);
                                    editTextBoldCursorArr[i4].setSelection(selectionStart, selectionEnd);
                                }
                                imageView2.setTag(Boolean.valueOf(pi6Var.E));
                                cub.s(imageView2, pi6Var.E ? etb.l6 : etb.H6, null, PorterDuff.Mode.SRC_ATOP);
                                break;
                            default:
                                if (pi6Var.y) {
                                    pi6Var.n(pi6Var.n, null);
                                    break;
                                } else {
                                    pi6Var.n(null, null);
                                    break;
                                }
                        }
                    }
                });
                linearLayout.addView(imageView, vxe.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                sy7Var.addView(linearLayout, vxe.c(-2.0f, -1));
            } else {
                sy7Var.addView(this.b[i3], vxe.c(-2.0f, -1));
            }
            sy7Var.e(this.b[i3]);
            addView(sy7Var, vxe.t(-1, -2, 1, 16, 16, 16, 0));
            this.b[i3].setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: ni6
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView3, int i4, KeyEvent keyEvent) {
                    pi6 pi6Var = pi6.this;
                    if (i3 == 0) {
                        EditTextBoldCursor[] editTextBoldCursorArr = pi6Var.b;
                        if (editTextBoldCursorArr.length == 2) {
                            editTextBoldCursorArr[1].requestFocus();
                            return true;
                        }
                    }
                    if (i4 != 5) {
                        return false;
                    }
                    pi6Var.h(null);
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
            textView3.setText(ue6.M0(2131746923, "PleaseEnterNewFirstPasswordLogin"));
        } else {
            textView3.setText(ue6.M0(2131747154, "PasswordHintTextLogin"));
        }
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(19);
        textView4.setTextSize(1, 15.0f);
        textView4.setLineSpacing(gl.M(f4), 1.0f);
        textView4.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        textView4.setText(ue6.M0(2131742362, null));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(textView4, vxe.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout, vxe.r(-1, -1, 80));
        is9.b(textView4);
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: mi6
            public final /* synthetic */ pi6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                pi6 pi6Var = this.b;
                switch (b3) {
                    case 0:
                        ImageView imageView2 = pi6Var.f;
                        EditTextBoldCursor[] editTextBoldCursorArr = pi6Var.b;
                        pi6Var.E = !pi6Var.E;
                        for (int i4 = 0; i4 < editTextBoldCursorArr.length; i4++) {
                            int selectionStart = editTextBoldCursorArr[i4].getSelectionStart();
                            int selectionEnd = editTextBoldCursorArr[i4].getSelectionEnd();
                            editTextBoldCursorArr[i4].setInputType((pi6Var.E ? or7.Z1 : 128) | 1);
                            editTextBoldCursorArr[i4].setSelection(selectionStart, selectionEnd);
                        }
                        imageView2.setTag(Boolean.valueOf(pi6Var.E));
                        cub.s(imageView2, pi6Var.E ? etb.l6 : etb.H6, null, PorterDuff.Mode.SRC_ATOP);
                        break;
                    default:
                        if (pi6Var.y) {
                            pi6Var.n(pi6Var.n, null);
                            break;
                        } else {
                            pi6Var.n(null, null);
                            break;
                        }
                }
            }
        });
    }

    @Override // csa
    public final boolean b() {
        return true;
    }

    @Override // csa
    public final boolean c(boolean z) {
        this.H.y1(true, true);
        this.w = null;
        this.x = false;
        return true;
    }

    @Override // csa
    public final void e() {
        this.x = false;
    }

    @Override // csa
    public String getHeaderName() {
        return ue6.M0(2131748009, "NewPassword");
    }

    @Override // csa
    public final void h(String str) {
        if (this.x) {
            return;
        }
        EditTextBoldCursor[] editTextBoldCursorArr = this.b;
        String obj = editTextBoldCursorArr[0].getText().toString();
        int length = obj.length();
        xk6 xk6Var = this.H;
        if (length == 0) {
            if (xk6Var.getParentActivity() != null) {
                try {
                    editTextBoldCursorArr[0].performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                gl.A3(editTextBoldCursorArr[0]);
                return;
            }
            return;
        }
        if (this.y) {
            this.x = true;
            xk6Var.B1(0, true);
            n(this.n, obj);
        } else {
            if (!obj.equals(editTextBoldCursorArr[1].getText().toString())) {
                if (xk6Var.getParentActivity() == null) {
                    return;
                }
                try {
                    editTextBoldCursorArr[1].performHapticFeedback(3, 2);
                } catch (Exception unused2) {
                }
                gl.A3(editTextBoldCursorArr[1]);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("emailCode", this.h);
            bundle.putString("new_password", obj);
            bundle.putString("password", this.r);
            xk6Var.J1(10, true, bundle, false);
        }
    }

    @Override // csa
    public final void j() {
        gl.e3(new f96(this, (byte) 8), xk6.A0);
    }

    @Override // csa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_params" + (this.y ? 1 : 0));
        this.w = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // csa
    public final void l(Bundle bundle) {
        if (this.w != null) {
            bundle.putBundle("recoveryview_params" + (this.y ? 1 : 0), this.w);
        }
    }

    @Override // csa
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
            TwoStepVerificationActivity.f0(TLdeserialize);
        }
        this.n = this.w.getString("new_password");
        this.H.M1(editTextBoldCursorArr[0]);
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
        Utilities.e.c(new e95(this, str, str2, tL_auth_recoverPassword, (byte) 16));
    }

    @Override // csa
    public final void updateColors() {
        this.c.setTextColor(etb.w0(null, etb.G6, false));
        this.d.setTextColor(etb.w0(null, etb.D6, false));
        for (EditTextBoldCursor editTextBoldCursor : this.b) {
            editTextBoldCursor.setTextColor(etb.w0(null, etb.G6, false));
            editTextBoldCursor.setCursorColor(etb.w0(null, etb.l6, false));
        }
        for (sy7 sy7Var : this.a) {
            sy7Var.f();
        }
        this.e.setTextColor(etb.w0(null, etb.q6, false));
        ImageView imageView = this.f;
        if (imageView != null) {
            int w0 = etb.w0(null, this.E ? etb.l6 : etb.H6, false);
            xk6.m1(imageView, w0, this.F, PorterDuff.Mode.SRC_ATOP);
            this.F = w0;
            int themedColor = this.H.getThemedColor(etb.i6);
            xk6.n1(imageView, themedColor, this.G);
            this.G = themedColor;
        }
    }
}
