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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ng6 extends ppa {
    public boolean E;
    public int F;
    public int G;
    public final /* synthetic */ vi6 H;
    public final hw7[] a;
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
    public ng6(vi6 vi6Var, Context context, int i) {
        super(context);
        this.H = vi6Var;
        this.y = i;
        final byte b = 1;
        setOrientation(1);
        int i2 = i == 1 ? 1 : 2;
        this.b = new EditTextBoldCursor[i2];
        this.a = new hw7[i2];
        TextView textView = new TextView(context);
        this.c = textView;
        float f = 18.0f;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(gl.o());
        float f2 = 2.0f;
        textView.setLineSpacing(gl.M(2.0f), 1.0f);
        textView.setGravity(49);
        textView.setText(sc6.M0(2131745242, null));
        addView(textView, que.t(-2, -2, 1, 8, gl.N1() ? 16 : 72, 8, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView2, que.t(-2, -2, 1, 8, 6, 8, 16));
        final byte b2 = 0;
        final int i3 = 0;
        while (i3 < this.b.length) {
            hw7 hw7Var = new hw7(context, null);
            this.a[i3] = hw7Var;
            hw7Var.setText(sc6.M0(i == 0 ? i3 == 0 ? 2131746929 : 2131746927 : 2131747161, null));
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
                this.b[i3].setInputType(ep7.M1);
                this.b[i3].setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            this.b[i3].setTypeface(Typeface.DEFAULT);
            this.b[i3].setGravity(sc6.a0 ? 5 : 3);
            EditTextBoldCursor editTextBoldCursor = this.b[i3];
            boolean z = i3 == 0 && i == 0;
            editTextBoldCursor.addTextChangedListener(new zx1(this, z));
            float f3 = f2;
            this.b[i3].setOnFocusChangeListener(new ts0(hw7Var, (byte) 7));
            if (z) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                linearLayout.addView(this.b[i3], que.l(1.0f, 0, -2));
                ImageView imageView = new ImageView(context);
                this.f = imageView;
                imageView.setImageResource(R.drawable.msg_message);
                gl.U3(imageView, true, 0.1f, true, false);
                imageView.setOnClickListener(new View.OnClickListener(this) { // from class: kg6
                    public final /* synthetic */ ng6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        ng6 ng6Var = this.b;
                        switch (b3) {
                            case 0:
                                ImageView imageView2 = ng6Var.f;
                                EditTextBoldCursor[] editTextBoldCursorArr = ng6Var.b;
                                ng6Var.E = !ng6Var.E;
                                for (int i4 = 0; i4 < editTextBoldCursorArr.length; i4++) {
                                    int selectionStart = editTextBoldCursorArr[i4].getSelectionStart();
                                    int selectionEnd = editTextBoldCursorArr[i4].getSelectionEnd();
                                    editTextBoldCursorArr[i4].setInputType((ng6Var.E ? ep7.Z1 : 128) | 1);
                                    editTextBoldCursorArr[i4].setSelection(selectionStart, selectionEnd);
                                }
                                imageView2.setTag(Boolean.valueOf(ng6Var.E));
                                nrb.s(imageView2, ng6Var.E ? pqb.l6 : pqb.H6, null, PorterDuff.Mode.SRC_ATOP);
                                break;
                            default:
                                if (ng6Var.y) {
                                    ng6Var.n(ng6Var.n, null);
                                    break;
                                } else {
                                    ng6Var.n(null, null);
                                    break;
                                }
                        }
                    }
                });
                linearLayout.addView(imageView, que.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                hw7Var.addView(linearLayout, que.c(-2.0f, -1));
            } else {
                hw7Var.addView(this.b[i3], que.c(-2.0f, -1));
            }
            hw7Var.e(this.b[i3]);
            addView(hw7Var, que.t(-1, -2, 1, 16, 16, 16, 0));
            this.b[i3].setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: lg6
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView3, int i4, KeyEvent keyEvent) {
                    ng6 ng6Var = ng6.this;
                    if (i3 == 0) {
                        EditTextBoldCursor[] editTextBoldCursorArr = ng6Var.b;
                        if (editTextBoldCursorArr.length == 2) {
                            editTextBoldCursorArr[1].requestFocus();
                            return true;
                        }
                    }
                    if (i4 != 5) {
                        return false;
                    }
                    ng6Var.h(null);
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
            textView3.setText(sc6.M0(2131746928, "PleaseEnterNewFirstPasswordLogin"));
        } else {
            textView3.setText(sc6.M0(2131747159, "PasswordHintTextLogin"));
        }
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(19);
        textView4.setTextSize(1, 15.0f);
        textView4.setLineSpacing(gl.M(f4), 1.0f);
        textView4.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        textView4.setText(sc6.M0(2131742440, null));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(textView4, que.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout, que.r(-1, -1, 80));
        uq9.c(textView4);
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: kg6
            public final /* synthetic */ ng6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ng6 ng6Var = this.b;
                switch (b3) {
                    case 0:
                        ImageView imageView2 = ng6Var.f;
                        EditTextBoldCursor[] editTextBoldCursorArr = ng6Var.b;
                        ng6Var.E = !ng6Var.E;
                        for (int i4 = 0; i4 < editTextBoldCursorArr.length; i4++) {
                            int selectionStart = editTextBoldCursorArr[i4].getSelectionStart();
                            int selectionEnd = editTextBoldCursorArr[i4].getSelectionEnd();
                            editTextBoldCursorArr[i4].setInputType((ng6Var.E ? ep7.Z1 : 128) | 1);
                            editTextBoldCursorArr[i4].setSelection(selectionStart, selectionEnd);
                        }
                        imageView2.setTag(Boolean.valueOf(ng6Var.E));
                        nrb.s(imageView2, ng6Var.E ? pqb.l6 : pqb.H6, null, PorterDuff.Mode.SRC_ATOP);
                        break;
                    default:
                        if (ng6Var.y) {
                            ng6Var.n(ng6Var.n, null);
                            break;
                        } else {
                            ng6Var.n(null, null);
                            break;
                        }
                }
            }
        });
    }

    @Override // ppa
    public final boolean b() {
        return true;
    }

    @Override // ppa
    public final boolean c(boolean z) {
        this.H.x1(true, true);
        this.w = null;
        this.x = false;
        return true;
    }

    @Override // ppa
    public final void d() {
        this.x = false;
    }

    @Override // ppa
    public String getHeaderName() {
        return sc6.M0(2131748012, "NewPassword");
    }

    @Override // ppa
    public final void h(String str) {
        if (this.x) {
            return;
        }
        EditTextBoldCursor[] editTextBoldCursorArr = this.b;
        String obj = editTextBoldCursorArr[0].getText().toString();
        int length = obj.length();
        vi6 vi6Var = this.H;
        if (length == 0) {
            if (vi6Var.getParentActivity() != null) {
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
            vi6Var.A1(0, true);
            n(this.n, obj);
        } else {
            if (!obj.equals(editTextBoldCursorArr[1].getText().toString())) {
                if (vi6Var.getParentActivity() == null) {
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
            vi6Var.I1(10, true, bundle, false);
        }
    }

    @Override // ppa
    public final void j() {
        gl.e3(new gb6(this, (byte) 3), vi6.A0);
    }

    @Override // ppa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_params" + (this.y ? 1 : 0));
        this.w = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // ppa
    public final void l(Bundle bundle) {
        if (this.w != null) {
            bundle.putBundle("recoveryview_params" + (this.y ? 1 : 0), this.w);
        }
    }

    @Override // ppa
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
            TwoStepVerificationActivity.d0(TLdeserialize);
        }
        this.n = this.w.getString("new_password");
        this.H.L1(editTextBoldCursorArr[0]);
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
        Utilities.e.c(new d75(this, str, str2, tL_auth_recoverPassword, (byte) 16));
    }

    @Override // ppa
    public final void updateColors() {
        this.c.setTextColor(pqb.w0(null, pqb.G6, false));
        this.d.setTextColor(pqb.w0(null, pqb.D6, false));
        for (EditTextBoldCursor editTextBoldCursor : this.b) {
            editTextBoldCursor.setTextColor(pqb.w0(null, pqb.G6, false));
            editTextBoldCursor.setCursorColor(pqb.w0(null, pqb.l6, false));
        }
        for (hw7 hw7Var : this.a) {
            hw7Var.f();
        }
        this.e.setTextColor(pqb.w0(null, pqb.q6, false));
        ImageView imageView = this.f;
        if (imageView != null) {
            int w0 = pqb.w0(null, this.E ? pqb.l6 : pqb.H6, false);
            vi6.l1(imageView, w0, this.F, PorterDuff.Mode.SRC_ATOP);
            this.F = w0;
            int themedColor = this.H.getThemedColor(pqb.i6);
            vi6.m1(imageView, themedColor, this.G);
            this.G = themedColor;
        }
    }
}
