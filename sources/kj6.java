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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class kj6 extends vsa {
    public boolean E;
    public int F;
    public int G;
    public final /* synthetic */ sl6 H;
    public final iz7[] a;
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
    public kj6(sl6 sl6Var, Context context, int i) {
        super(context);
        this.H = sl6Var;
        this.y = i;
        final byte b = 1;
        setOrientation(1);
        int i2 = i == 1 ? 1 : 2;
        this.b = new EditTextBoldCursor[i2];
        this.a = new iz7[i2];
        TextView textView = new TextView(context);
        this.c = textView;
        float f = 18.0f;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(ol.o());
        float f2 = 2.0f;
        textView.setLineSpacing(ol.M(2.0f), 1.0f);
        textView.setGravity(49);
        textView.setText(pf6.M0(2131745237, null));
        addView(textView, tye.t(-2, -2, 1, 8, ol.N1() ? 16 : 72, 8, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(textView2, tye.t(-2, -2, 1, 8, 6, 8, 16));
        final byte b2 = 0;
        final int i3 = 0;
        while (i3 < this.b.length) {
            iz7 iz7Var = new iz7(context, null);
            this.a[i3] = iz7Var;
            iz7Var.setText(pf6.M0(i == 0 ? i3 == 0 ? 2131746924 : 2131746922 : 2131747156, null));
            this.b[i3] = new EditTextBoldCursor(context);
            this.b[i3].setCursorSize(ol.M(20.0f));
            this.b[i3].setCursorWidth(1.5f);
            this.b[i3].setImeOptions(268435461);
            this.b[i3].setTextSize(1, f);
            this.b[i3].setMaxLines(1);
            this.b[i3].setBackground(null);
            int M = ol.M(16.0f);
            this.b[i3].setPadding(M, M, M, M);
            if (i == 0) {
                this.b[i3].setInputType(es7.M1);
                this.b[i3].setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            this.b[i3].setTypeface(Typeface.DEFAULT);
            this.b[i3].setGravity(pf6.a0 ? 5 : 3);
            EditTextBoldCursor editTextBoldCursor = this.b[i3];
            boolean z = i3 == 0 && i == 0;
            editTextBoldCursor.addTextChangedListener(new yy1(this, z));
            float f3 = f2;
            this.b[i3].setOnFocusChangeListener(new rt0(iz7Var, (byte) 7));
            if (z) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                linearLayout.addView(this.b[i3], tye.l(1.0f, 0, -2));
                ImageView imageView = new ImageView(context);
                this.f = imageView;
                imageView.setImageResource(R.drawable.msg_message);
                ol.U3(imageView, true, 0.1f, true, false);
                imageView.setOnClickListener(new View.OnClickListener(this) { // from class: hj6
                    public final /* synthetic */ kj6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        kj6 kj6Var = this.b;
                        switch (b3) {
                            case 0:
                                ImageView imageView2 = kj6Var.f;
                                EditTextBoldCursor[] editTextBoldCursorArr = kj6Var.b;
                                kj6Var.E = !kj6Var.E;
                                for (int i4 = 0; i4 < editTextBoldCursorArr.length; i4++) {
                                    int selectionStart = editTextBoldCursorArr[i4].getSelectionStart();
                                    int selectionEnd = editTextBoldCursorArr[i4].getSelectionEnd();
                                    editTextBoldCursorArr[i4].setInputType((kj6Var.E ? es7.Z1 : 128) | 1);
                                    editTextBoldCursorArr[i4].setSelection(selectionStart, selectionEnd);
                                }
                                imageView2.setTag(Boolean.valueOf(kj6Var.E));
                                vub.s(imageView2, kj6Var.E ? xtb.l6 : xtb.H6, null, PorterDuff.Mode.SRC_ATOP);
                                break;
                            default:
                                if (kj6Var.y) {
                                    kj6Var.n(kj6Var.n, null);
                                    break;
                                } else {
                                    kj6Var.n(null, null);
                                    break;
                                }
                        }
                    }
                });
                linearLayout.addView(imageView, tye.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                iz7Var.addView(linearLayout, tye.c(-2.0f, -1));
            } else {
                iz7Var.addView(this.b[i3], tye.c(-2.0f, -1));
            }
            iz7Var.e(this.b[i3]);
            addView(iz7Var, tye.t(-1, -2, 1, 16, 16, 16, 0));
            this.b[i3].setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: ij6
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView3, int i4, KeyEvent keyEvent) {
                    kj6 kj6Var = kj6.this;
                    if (i3 == 0) {
                        EditTextBoldCursor[] editTextBoldCursorArr = kj6Var.b;
                        if (editTextBoldCursorArr.length == 2) {
                            editTextBoldCursorArr[1].requestFocus();
                            return true;
                        }
                    }
                    if (i4 != 5) {
                        return false;
                    }
                    kj6Var.h(null);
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
            textView3.setText(pf6.M0(2131746923, "PleaseEnterNewFirstPasswordLogin"));
        } else {
            textView3.setText(pf6.M0(2131747154, "PasswordHintTextLogin"));
        }
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(19);
        textView4.setTextSize(1, 15.0f);
        textView4.setLineSpacing(ol.M(f4), 1.0f);
        textView4.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        textView4.setText(pf6.M0(2131742361, null));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(textView4, tye.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout, tye.r(-1, -1, 80));
        ys9.b(textView4);
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: hj6
            public final /* synthetic */ kj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                kj6 kj6Var = this.b;
                switch (b3) {
                    case 0:
                        ImageView imageView2 = kj6Var.f;
                        EditTextBoldCursor[] editTextBoldCursorArr = kj6Var.b;
                        kj6Var.E = !kj6Var.E;
                        for (int i4 = 0; i4 < editTextBoldCursorArr.length; i4++) {
                            int selectionStart = editTextBoldCursorArr[i4].getSelectionStart();
                            int selectionEnd = editTextBoldCursorArr[i4].getSelectionEnd();
                            editTextBoldCursorArr[i4].setInputType((kj6Var.E ? es7.Z1 : 128) | 1);
                            editTextBoldCursorArr[i4].setSelection(selectionStart, selectionEnd);
                        }
                        imageView2.setTag(Boolean.valueOf(kj6Var.E));
                        vub.s(imageView2, kj6Var.E ? xtb.l6 : xtb.H6, null, PorterDuff.Mode.SRC_ATOP);
                        break;
                    default:
                        if (kj6Var.y) {
                            kj6Var.n(kj6Var.n, null);
                            break;
                        } else {
                            kj6Var.n(null, null);
                            break;
                        }
                }
            }
        });
    }

    @Override // vsa
    public final boolean b() {
        return true;
    }

    @Override // vsa
    public final boolean c(boolean z) {
        this.H.y1(true, true);
        this.w = null;
        this.x = false;
        return true;
    }

    @Override // vsa
    public final void e() {
        this.x = false;
    }

    @Override // vsa
    public String getHeaderName() {
        return pf6.M0(2131748009, "NewPassword");
    }

    @Override // vsa
    public final void h(String str) {
        if (this.x) {
            return;
        }
        EditTextBoldCursor[] editTextBoldCursorArr = this.b;
        String obj = editTextBoldCursorArr[0].getText().toString();
        int length = obj.length();
        sl6 sl6Var = this.H;
        if (length == 0) {
            if (sl6Var.getParentActivity() != null) {
                try {
                    editTextBoldCursorArr[0].performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                ol.A3(editTextBoldCursorArr[0]);
                return;
            }
            return;
        }
        if (this.y) {
            this.x = true;
            sl6Var.B1(0, true);
            n(this.n, obj);
        } else {
            if (!obj.equals(editTextBoldCursorArr[1].getText().toString())) {
                if (sl6Var.getParentActivity() == null) {
                    return;
                }
                try {
                    editTextBoldCursorArr[1].performHapticFeedback(3, 2);
                } catch (Exception unused2) {
                }
                ol.A3(editTextBoldCursorArr[1]);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("emailCode", this.h);
            bundle.putString("new_password", obj);
            bundle.putString("password", this.r);
            sl6Var.J1(10, true, bundle, false);
        }
    }

    @Override // vsa
    public final void j() {
        ol.e3(new qc6(this, (byte) 7), sl6.A0);
    }

    @Override // vsa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_params" + (this.y ? 1 : 0));
        this.w = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // vsa
    public final void l(Bundle bundle) {
        if (this.w != null) {
            bundle.putBundle("recoveryview_params" + (this.y ? 1 : 0), this.w);
        }
    }

    @Override // vsa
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
        Utilities.e.c(new z95(this, str, str2, tL_auth_recoverPassword, (byte) 16));
    }

    @Override // vsa
    public final void updateColors() {
        this.c.setTextColor(xtb.w0(null, xtb.G6, false));
        this.d.setTextColor(xtb.w0(null, xtb.D6, false));
        for (EditTextBoldCursor editTextBoldCursor : this.b) {
            editTextBoldCursor.setTextColor(xtb.w0(null, xtb.G6, false));
            editTextBoldCursor.setCursorColor(xtb.w0(null, xtb.l6, false));
        }
        for (iz7 iz7Var : this.a) {
            iz7Var.f();
        }
        this.e.setTextColor(xtb.w0(null, xtb.q6, false));
        ImageView imageView = this.f;
        if (imageView != null) {
            int w0 = xtb.w0(null, this.E ? xtb.l6 : xtb.H6, false);
            sl6.m1(imageView, w0, this.F, PorterDuff.Mode.SRC_ATOP);
            this.F = w0;
            int themedColor = this.H.getThemedColor(xtb.i6);
            sl6.n1(imageView, themedColor, this.G);
            this.G = themedColor;
        }
    }
}
