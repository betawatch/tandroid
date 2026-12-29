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
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class an6 extends axa {
    public boolean H;
    public int I;
    public int J;
    public final /* synthetic */ kp6 K;
    public final w48[] a;
    public final EditTextBoldCursor[] b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public String h;
    public String n;
    public String r;
    public j6d s;
    public Bundle w;
    public boolean x;
    public final boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public an6(kp6 kp6Var, Context context, int i) {
        super(context);
        this.K = kp6Var;
        this.y = i;
        final byte b = 1;
        setOrientation(1);
        int i2 = i == 1 ? 1 : 2;
        this.b = new EditTextBoldCursor[i2];
        this.a = new w48[i2];
        TextView textView = new TextView(context);
        this.c = textView;
        float f = 18.0f;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(nm.o());
        float f2 = 2.0f;
        textView.setLineSpacing(nm.M(2.0f), 1.0f);
        textView.setGravity(49);
        textView.setText(fj6.M0(2131745045, null));
        addView(textView, euh.t(-2, -2, 1, 8, nm.Q1() ? 16 : 72, 8, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView2, euh.t(-2, -2, 1, 8, 6, 8, 16));
        final byte b2 = 0;
        final int i3 = 0;
        while (i3 < this.b.length) {
            w48 w48Var = new w48(context, null);
            this.a[i3] = w48Var;
            w48Var.setText(fj6.M0(i == 0 ? i3 == 0 ? 2131746741 : 2131746739 : 2131746974, null));
            this.b[i3] = new EditTextBoldCursor(context);
            this.b[i3].setCursorSize(nm.M(20.0f));
            this.b[i3].setCursorWidth(1.5f);
            this.b[i3].setImeOptions(268435461);
            this.b[i3].setTextSize(1, f);
            this.b[i3].setMaxLines(1);
            this.b[i3].setBackground(null);
            int M = nm.M(16.0f);
            this.b[i3].setPadding(M, M, M, M);
            if (i == 0) {
                this.b[i3].setInputType(ex7.M1);
                this.b[i3].setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            this.b[i3].setTypeface(Typeface.DEFAULT);
            this.b[i3].setGravity(fj6.a0 ? 5 : 3);
            EditTextBoldCursor editTextBoldCursor = this.b[i3];
            boolean z = i3 == 0 && i == 0;
            editTextBoldCursor.addTextChangedListener(new yy1(this, z));
            float f3 = f2;
            this.b[i3].setOnFocusChangeListener(new lu0(w48Var, (byte) 7));
            if (z) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                linearLayout.addView(this.b[i3], euh.l(1.0f, 0, -2));
                ImageView imageView = new ImageView(context);
                this.f = imageView;
                imageView.setImageResource(R.drawable.msg_message);
                nm.Y3(imageView, true, 0.1f, true, false);
                imageView.setOnClickListener(new View.OnClickListener(this) { // from class: xm6
                    public final /* synthetic */ an6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        an6 an6Var = this.b;
                        switch (b3) {
                            case 0:
                                ImageView imageView2 = an6Var.f;
                                EditTextBoldCursor[] editTextBoldCursorArr = an6Var.b;
                                an6Var.H = !an6Var.H;
                                for (int i4 = 0; i4 < editTextBoldCursorArr.length; i4++) {
                                    int selectionStart = editTextBoldCursorArr[i4].getSelectionStart();
                                    int selectionEnd = editTextBoldCursorArr[i4].getSelectionEnd();
                                    editTextBoldCursorArr[i4].setInputType((an6Var.H ? ex7.Z1 : 128) | 1);
                                    editTextBoldCursorArr[i4].setSelection(selectionStart, selectionEnd);
                                }
                                imageView2.setTag(Boolean.valueOf(an6Var.H));
                                ane.s(imageView2, an6Var.H ? yle.f6 : yle.B6, null, PorterDuff.Mode.SRC_ATOP);
                                break;
                            default:
                                if (an6Var.y) {
                                    an6Var.n(an6Var.n, null);
                                    break;
                                } else {
                                    an6Var.n(null, null);
                                    break;
                                }
                        }
                    }
                });
                linearLayout.addView(imageView, euh.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                w48Var.addView(linearLayout, euh.c(-2.0f, -1));
            } else {
                w48Var.addView(this.b[i3], euh.c(-2.0f, -1));
            }
            w48Var.e(this.b[i3]);
            addView(w48Var, euh.t(-1, -2, 1, 16, 16, 16, 0));
            this.b[i3].setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: ym6
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView3, int i4, KeyEvent keyEvent) {
                    an6 an6Var = an6.this;
                    if (i3 == 0) {
                        EditTextBoldCursor[] editTextBoldCursorArr = an6Var.b;
                        if (editTextBoldCursorArr.length == 2) {
                            editTextBoldCursorArr[1].requestFocus();
                            return true;
                        }
                    }
                    if (i4 != 5) {
                        return false;
                    }
                    an6Var.h(null);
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
            textView3.setText(fj6.M0(2131746740, "PleaseEnterNewFirstPasswordLogin"));
        } else {
            textView3.setText(fj6.M0(2131746972, "PasswordHintTextLogin"));
        }
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(19);
        textView4.setTextSize(1, 15.0f);
        textView4.setLineSpacing(nm.M(f4), 1.0f);
        textView4.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        textView4.setText(fj6.M0(2131742128, null));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(textView4, euh.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout, euh.r(-1, -1, 80));
        cc7.b(textView4);
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: xm6
            public final /* synthetic */ an6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                an6 an6Var = this.b;
                switch (b3) {
                    case 0:
                        ImageView imageView2 = an6Var.f;
                        EditTextBoldCursor[] editTextBoldCursorArr = an6Var.b;
                        an6Var.H = !an6Var.H;
                        for (int i4 = 0; i4 < editTextBoldCursorArr.length; i4++) {
                            int selectionStart = editTextBoldCursorArr[i4].getSelectionStart();
                            int selectionEnd = editTextBoldCursorArr[i4].getSelectionEnd();
                            editTextBoldCursorArr[i4].setInputType((an6Var.H ? ex7.Z1 : 128) | 1);
                            editTextBoldCursorArr[i4].setSelection(selectionStart, selectionEnd);
                        }
                        imageView2.setTag(Boolean.valueOf(an6Var.H));
                        ane.s(imageView2, an6Var.H ? yle.f6 : yle.B6, null, PorterDuff.Mode.SRC_ATOP);
                        break;
                    default:
                        if (an6Var.y) {
                            an6Var.n(an6Var.n, null);
                            break;
                        } else {
                            an6Var.n(null, null);
                            break;
                        }
                }
            }
        });
    }

    @Override // axa
    public final boolean b() {
        return true;
    }

    @Override // axa
    public final boolean c(boolean z) {
        this.K.O1(true, true);
        this.w = null;
        this.x = false;
        return true;
    }

    @Override // axa
    public final void e() {
        this.x = false;
    }

    @Override // axa
    public String getHeaderName() {
        return fj6.M0(2131747867, "NewPassword");
    }

    @Override // axa
    public final void h(String str) {
        if (this.x) {
            return;
        }
        EditTextBoldCursor[] editTextBoldCursorArr = this.b;
        String obj = editTextBoldCursorArr[0].getText().toString();
        int length = obj.length();
        kp6 kp6Var = this.K;
        if (length == 0) {
            if (kp6Var.getParentActivity() != null) {
                try {
                    editTextBoldCursorArr[0].performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                nm.E3(editTextBoldCursorArr[0]);
                return;
            }
            return;
        }
        if (this.y) {
            this.x = true;
            kp6Var.R1(0, true);
            n(this.n, obj);
        } else {
            if (!obj.equals(editTextBoldCursorArr[1].getText().toString())) {
                if (kp6Var.getParentActivity() == null) {
                    return;
                }
                try {
                    editTextBoldCursorArr[1].performHapticFeedback(3, 2);
                } catch (Exception unused2) {
                }
                nm.E3(editTextBoldCursorArr[1]);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("emailCode", this.h);
            bundle.putString("new_password", obj);
            bundle.putString("password", this.r);
            kp6Var.a2(10, true, bundle, false);
        }
    }

    @Override // axa
    public final void j() {
        nm.i3(new yy5(this, (byte) 20), kp6.G0);
    }

    @Override // axa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_params" + (this.y ? 1 : 0));
        this.w = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // axa
    public final void l(Bundle bundle) {
        if (this.w != null) {
            bundle.putBundle("recoveryview_params" + (this.y ? 1 : 0), this.w);
        }
    }

    @Override // axa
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
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            j6d a = j6d.a(serializedData, serializedData.readInt32(false), false);
            this.s = a;
            TwoStepVerificationActivity.n0(a);
        }
        this.n = this.w.getString("new_password");
        this.K.d2(editTextBoldCursorArr[0]);
        editTextBoldCursorArr[0].requestFocus();
    }

    public final void n(String str, String str2) {
        ord ordVar = new ord();
        ordVar.code = this.h;
        if (!TextUtils.isEmpty(str)) {
            k6d k6dVar = new k6d();
            ordVar.new_settings = k6dVar;
            k6dVar.flags |= 1;
            k6dVar.hint = str2 != null ? str2 : "";
            k6dVar.new_algo = this.s.new_algo;
        }
        Utilities.e.b(new me5((Object) this, str, (Serializable) str2, (Object) ordVar, (byte) 16));
    }

    @Override // axa
    public final void updateColors() {
        this.c.setTextColor(yle.v0(null, yle.A6, false));
        this.d.setTextColor(yle.v0(null, yle.x6, false));
        for (EditTextBoldCursor editTextBoldCursor : this.b) {
            editTextBoldCursor.setTextColor(yle.v0(null, yle.A6, false));
            editTextBoldCursor.setCursorColor(yle.v0(null, yle.f6, false));
        }
        for (w48 w48Var : this.a) {
            w48Var.f();
        }
        this.e.setTextColor(yle.v0(null, yle.k6, false));
        ImageView imageView = this.f;
        if (imageView != null) {
            int v0 = yle.v0(null, this.H ? yle.f6 : yle.B6, false);
            kp6.B1(imageView, v0, this.I, PorterDuff.Mode.SRC_ATOP);
            this.I = v0;
            int themedColor = this.K.getThemedColor(yle.c6);
            kp6.C1(imageView, themedColor, this.J);
            this.J = themedColor;
        }
    }
}
