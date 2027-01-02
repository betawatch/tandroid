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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eh6 extends mla {
    public boolean H;
    public int I;
    public int J;
    public final /* synthetic */ pj6 K;
    public final wx7[] a;
    public final EditTextBoldCursor[] b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public String h;
    public String n;
    public String r;
    public oed s;
    public Bundle w;
    public boolean x;
    public final boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public eh6(pj6 pj6Var, Context context, int i) {
        super(context);
        this.K = pj6Var;
        this.y = i;
        final byte b = 1;
        setOrientation(1);
        int i2 = i == 1 ? 1 : 2;
        this.b = new EditTextBoldCursor[i2];
        this.a = new wx7[i2];
        TextView textView = new TextView(context);
        this.c = textView;
        float f = 18.0f;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(pm.o());
        float f2 = 2.0f;
        textView.setLineSpacing(pm.M(2.0f), 1.0f);
        textView.setGravity(49);
        textView.setText(md6.M0(2131745045, null));
        addView(textView, f2i.t(-2, -2, 1, 8, pm.Q1() ? 16 : 72, 8, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView2, f2i.t(-2, -2, 1, 8, 6, 8, 16));
        final byte b2 = 0;
        final int i3 = 0;
        while (i3 < this.b.length) {
            wx7 wx7Var = new wx7(context, null);
            this.a[i3] = wx7Var;
            wx7Var.setText(md6.M0(i == 0 ? i3 == 0 ? 2131746741 : 2131746739 : 2131746974, null));
            this.b[i3] = new EditTextBoldCursor(context);
            this.b[i3].setCursorSize(pm.M(20.0f));
            this.b[i3].setCursorWidth(1.5f);
            this.b[i3].setImeOptions(268435461);
            this.b[i3].setTextSize(1, f);
            this.b[i3].setMaxLines(1);
            this.b[i3].setBackground(null);
            int M = pm.M(16.0f);
            this.b[i3].setPadding(M, M, M, M);
            if (i == 0) {
                this.b[i3].setInputType(jq7.M1);
                this.b[i3].setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            this.b[i3].setTypeface(Typeface.DEFAULT);
            this.b[i3].setGravity(md6.a0 ? 5 : 3);
            EditTextBoldCursor editTextBoldCursor = this.b[i3];
            boolean z = i3 == 0 && i == 0;
            editTextBoldCursor.addTextChangedListener(new kx1(this, z));
            float f3 = f2;
            this.b[i3].setOnFocusChangeListener(new xt0(wx7Var, (byte) 7));
            if (z) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                linearLayout.addView(this.b[i3], f2i.l(1.0f, 0, -2));
                ImageView imageView = new ImageView(context);
                this.f = imageView;
                imageView.setImageResource(R.drawable.msg_message);
                pm.Y3(imageView, true, 0.1f, true, false);
                imageView.setOnClickListener(new View.OnClickListener(this) { // from class: bh6
                    public final /* synthetic */ eh6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        eh6 eh6Var = this.b;
                        switch (b3) {
                            case 0:
                                ImageView imageView2 = eh6Var.f;
                                EditTextBoldCursor[] editTextBoldCursorArr = eh6Var.b;
                                eh6Var.H = !eh6Var.H;
                                for (int i4 = 0; i4 < editTextBoldCursorArr.length; i4++) {
                                    int selectionStart = editTextBoldCursorArr[i4].getSelectionStart();
                                    int selectionEnd = editTextBoldCursorArr[i4].getSelectionEnd();
                                    editTextBoldCursorArr[i4].setInputType((eh6Var.H ? jq7.Z1 : 128) | 1);
                                    editTextBoldCursorArr[i4].setSelection(selectionStart, selectionEnd);
                                }
                                imageView2.setTag(Boolean.valueOf(eh6Var.H));
                                fwe.s(imageView2, eh6Var.H ? eve.f6 : eve.B6, null, PorterDuff.Mode.SRC_ATOP);
                                break;
                            default:
                                if (eh6Var.y) {
                                    eh6Var.n(eh6Var.n, null);
                                    break;
                                } else {
                                    eh6Var.n(null, null);
                                    break;
                                }
                        }
                    }
                });
                linearLayout.addView(imageView, f2i.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                wx7Var.addView(linearLayout, f2i.c(-2.0f, -1));
            } else {
                wx7Var.addView(this.b[i3], f2i.c(-2.0f, -1));
            }
            wx7Var.e(this.b[i3]);
            addView(wx7Var, f2i.t(-1, -2, 1, 16, 16, 16, 0));
            this.b[i3].setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: ch6
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView3, int i4, KeyEvent keyEvent) {
                    eh6 eh6Var = eh6.this;
                    if (i3 == 0) {
                        EditTextBoldCursor[] editTextBoldCursorArr = eh6Var.b;
                        if (editTextBoldCursorArr.length == 2) {
                            editTextBoldCursorArr[1].requestFocus();
                            return true;
                        }
                    }
                    if (i4 != 5) {
                        return false;
                    }
                    eh6Var.h(null);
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
            textView3.setText(md6.M0(2131746740, "PleaseEnterNewFirstPasswordLogin"));
        } else {
            textView3.setText(md6.M0(2131746972, "PasswordHintTextLogin"));
        }
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(19);
        textView4.setTextSize(1, 15.0f);
        textView4.setLineSpacing(pm.M(f4), 1.0f);
        textView4.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        textView4.setText(md6.M0(2131742064, null));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(textView4, f2i.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout, f2i.r(-1, -1, 80));
        mlf.b(textView4);
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: bh6
            public final /* synthetic */ eh6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                eh6 eh6Var = this.b;
                switch (b3) {
                    case 0:
                        ImageView imageView2 = eh6Var.f;
                        EditTextBoldCursor[] editTextBoldCursorArr = eh6Var.b;
                        eh6Var.H = !eh6Var.H;
                        for (int i4 = 0; i4 < editTextBoldCursorArr.length; i4++) {
                            int selectionStart = editTextBoldCursorArr[i4].getSelectionStart();
                            int selectionEnd = editTextBoldCursorArr[i4].getSelectionEnd();
                            editTextBoldCursorArr[i4].setInputType((eh6Var.H ? jq7.Z1 : 128) | 1);
                            editTextBoldCursorArr[i4].setSelection(selectionStart, selectionEnd);
                        }
                        imageView2.setTag(Boolean.valueOf(eh6Var.H));
                        fwe.s(imageView2, eh6Var.H ? eve.f6 : eve.B6, null, PorterDuff.Mode.SRC_ATOP);
                        break;
                    default:
                        if (eh6Var.y) {
                            eh6Var.n(eh6Var.n, null);
                            break;
                        } else {
                            eh6Var.n(null, null);
                            break;
                        }
                }
            }
        });
    }

    @Override // mla
    public final boolean b() {
        return true;
    }

    @Override // mla
    public final boolean c(boolean z) {
        this.K.O1(true, true);
        this.w = null;
        this.x = false;
        return true;
    }

    @Override // mla
    public final void d() {
        this.x = false;
    }

    @Override // mla
    public String getHeaderName() {
        return md6.M0(2131747867, "NewPassword");
    }

    @Override // mla
    public final void h(String str) {
        if (this.x) {
            return;
        }
        EditTextBoldCursor[] editTextBoldCursorArr = this.b;
        String obj = editTextBoldCursorArr[0].getText().toString();
        int length = obj.length();
        pj6 pj6Var = this.K;
        if (length == 0) {
            if (pj6Var.getParentActivity() != null) {
                try {
                    editTextBoldCursorArr[0].performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                pm.E3(editTextBoldCursorArr[0]);
                return;
            }
            return;
        }
        if (this.y) {
            this.x = true;
            pj6Var.R1(0, true);
            n(this.n, obj);
        } else {
            if (!obj.equals(editTextBoldCursorArr[1].getText().toString())) {
                if (pj6Var.getParentActivity() == null) {
                    return;
                }
                try {
                    editTextBoldCursorArr[1].performHapticFeedback(3, 2);
                } catch (Exception unused2) {
                }
                pm.E3(editTextBoldCursorArr[1]);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("emailCode", this.h);
            bundle.putString("new_password", obj);
            bundle.putString("password", this.r);
            pj6Var.a2(10, true, bundle, false);
        }
    }

    @Override // mla
    public final void j() {
        pm.i3(new rw5(this, (byte) 16), pj6.G0);
    }

    @Override // mla
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_params" + (this.y ? 1 : 0));
        this.w = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // mla
    public final void l(Bundle bundle) {
        if (this.w != null) {
            bundle.putBundle("recoveryview_params" + (this.y ? 1 : 0), this.w);
        }
    }

    @Override // mla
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
            oed a = oed.a(serializedData, serializedData.readInt32(false), false);
            this.s = a;
            TwoStepVerificationActivity.l0(a);
        }
        this.n = this.w.getString("new_password");
        this.K.d2(editTextBoldCursorArr[0]);
        editTextBoldCursorArr[0].requestFocus();
    }

    public final void n(String str, String str2) {
        v0e v0eVar = new v0e();
        v0eVar.code = this.h;
        if (!TextUtils.isEmpty(str)) {
            ped pedVar = new ped();
            v0eVar.new_settings = pedVar;
            pedVar.flags |= 1;
            pedVar.hint = str2 != null ? str2 : "";
            pedVar.new_algo = this.s.new_algo;
        }
        Utilities.e.b(new x95((Object) this, str, (Serializable) str2, (Object) v0eVar, (byte) 16));
    }

    @Override // mla
    public final void updateColors() {
        this.c.setTextColor(eve.v0(null, eve.A6, false));
        this.d.setTextColor(eve.v0(null, eve.x6, false));
        for (EditTextBoldCursor editTextBoldCursor : this.b) {
            editTextBoldCursor.setTextColor(eve.v0(null, eve.A6, false));
            editTextBoldCursor.setCursorColor(eve.v0(null, eve.f6, false));
        }
        for (wx7 wx7Var : this.a) {
            wx7Var.f();
        }
        this.e.setTextColor(eve.v0(null, eve.k6, false));
        ImageView imageView = this.f;
        if (imageView != null) {
            int v0 = eve.v0(null, this.H ? eve.f6 : eve.B6, false);
            pj6.B1(imageView, v0, this.I, PorterDuff.Mode.SRC_ATOP);
            this.I = v0;
            int themedColor = this.K.getThemedColor(eve.c6);
            pj6.C1(imageView, themedColor, this.J);
            this.J = themedColor;
        }
    }
}
