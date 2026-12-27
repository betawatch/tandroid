// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jt6 extends h6b implements d06 {
    public final TextView H;
    public String I;
    public String J;
    public boolean K;
    public boolean L;
    public Bundle M;
    public boolean N;
    public final qj9 O;
    public final qj9 P;
    public boolean Q;
    public final e06 R;
    public TLRPC.FileLocation S;
    public TLRPC.FileLocation T;
    public final /* synthetic */ xu6 U;
    public final wa8 a;
    public final wa8 b;
    public final EditTextBoldCursor c;
    public final EditTextBoldCursor d;
    public final ee0 e;
    public final je0 f;
    public final ya1 h;
    public final bl1 n;
    public final cl1 r;
    public AnimatorSet s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jt6(xu6 xu6Var, Context context) {
        super(context);
        this.U = xu6Var;
        final byte b = 0;
        this.N = false;
        final byte b2 = 1;
        this.Q = true;
        setOrientation(1);
        e06 e06Var = new e06(0, false, false);
        this.R = e06Var;
        e06Var.L = true;
        e06Var.N = false;
        e06Var.K = false;
        e06Var.O = false;
        e06Var.a = xu6Var;
        e06Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, tzg.r(78, 78, 1));
        je0 je0Var = new je0((krd) null);
        this.f = je0Var;
        ee0 ee0Var = new ee0((byte) 7, context, this);
        this.e = ee0Var;
        ee0Var.setRoundRadius(an.M(64.0f));
        je0Var.f(13);
        je0Var.j(5L, null, null, null);
        ee0Var.setImageDrawable(je0Var);
        frameLayout.addView(ee0Var, tzg.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        ya1 ya1Var = new ya1(this, context, paint, (byte) 13);
        this.h = ya1Var;
        frameLayout.addView(ya1Var, tzg.c(-1.0f, -1));
        ya1Var.setOnClickListener(new View.OnClickListener(this) { // from class: et6
            public final /* synthetic */ jt6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                jt6 jt6Var = this.b;
                switch (b3) {
                    case 0:
                        bl1 bl1Var = jt6Var.n;
                        qj9 qj9Var = jt6Var.O;
                        jt6Var.R.n(jt6Var.S != null, new vr6(jt6Var, (byte) 1), new n1(jt6Var, (byte) 26), 0);
                        jt6Var.Q = false;
                        bl1Var.setAnimation(qj9Var);
                        qj9Var.I(0);
                        qj9Var.L(43);
                        bl1Var.d();
                        break;
                    default:
                        if (jt6Var.U.Z.getTag() == null) {
                            jt6Var.c(false);
                            break;
                        }
                        break;
                }
            }
        });
        qj9 qj9Var = new qj9(R.raw.camera, an.M(70.0f), an.M(70.0f), false, null);
        this.O = qj9Var;
        this.P = new qj9(R.raw.camera_wait, an.M(70.0f), an.M(70.0f), false, null);
        bl1 bl1Var = new bl1((byte) 4, context, this);
        this.n = bl1Var;
        bl1Var.setScaleType(ImageView.ScaleType.CENTER);
        bl1Var.setAnimation(qj9Var);
        bl1Var.setEnabled(false);
        bl1Var.setClickable(false);
        frameLayout.addView(bl1Var, tzg.c(-1.0f, -1));
        bl1Var.addOnAttachStateChangeListener(new it6(this));
        cl1 cl1Var = new cl1((d06) this, context, (byte) 2);
        this.r = cl1Var;
        cl1Var.setSize(an.M(30.0f));
        cl1Var.setProgressColor(-1);
        frameLayout.addView(cl1Var, tzg.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setText(qo6.M0(2131745902, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(an.o());
        textView.setLineSpacing(an.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, tzg.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(qo6.M0(2131745903, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView2, tzg.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, tzg.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        wa8 wa8Var = new wa8(context, null);
        this.a = wa8Var;
        wa8Var.setText(qo6.M0(2131750612, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(TLObject.FLAG_13);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: ft6
            public final /* synthetic */ jt6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                float f;
                byte b3 = b;
                jt6 jt6Var = this.b;
                switch (b3) {
                    case 0:
                        wa8 wa8Var2 = jt6Var.a;
                        f = z ? 1.0f : 0.0f;
                        wa8Var2.b(f, f, true);
                        break;
                    default:
                        wa8 wa8Var3 = jt6Var.b;
                        f = z ? 1.0f : 0.0f;
                        wa8Var3.b(f, f, true);
                        break;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        wa8Var.e(editTextBoldCursor);
        wa8Var.addView(editTextBoldCursor, tzg.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: gt6
            public final /* synthetic */ jt6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i, KeyEvent keyEvent) {
                byte b3 = b;
                jt6 jt6Var = this.b;
                switch (b3) {
                    case 0:
                        if (i != 5) {
                            return false;
                        }
                        jt6Var.d.requestFocus();
                        return true;
                    default:
                        if (i != 6 && i != 5) {
                            return false;
                        }
                        jt6Var.h(null);
                        return true;
                }
            }
        });
        wa8 wa8Var2 = new wa8(context, null);
        this.b = wa8Var2;
        wa8Var2.setText(qo6.M0(2131748671, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(an.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(TLObject.FLAG_13);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: ft6
            public final /* synthetic */ jt6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                float f;
                byte b3 = b2;
                jt6 jt6Var = this.b;
                switch (b3) {
                    case 0:
                        wa8 wa8Var22 = jt6Var.a;
                        f = z ? 1.0f : 0.0f;
                        wa8Var22.b(f, f, true);
                        break;
                    default:
                        wa8 wa8Var3 = jt6Var.b;
                        f = z ? 1.0f : 0.0f;
                        wa8Var3.b(f, f, true);
                        break;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        wa8Var2.e(editTextBoldCursor2);
        wa8Var2.addView(editTextBoldCursor2, tzg.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: gt6
            public final /* synthetic */ jt6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i, KeyEvent keyEvent) {
                byte b3 = b2;
                jt6 jt6Var = this.b;
                switch (b3) {
                    case 0:
                        if (i != 5) {
                            return false;
                        }
                        jt6Var.d.requestFocus();
                        return true;
                    default:
                        if (i != 6 && i != 5) {
                            return false;
                        }
                        jt6Var.h(null);
                        return true;
                }
            }
        });
        boolean Q1 = an.Q1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (Q1) {
            LinearLayout linearLayout = new LinearLayout(xu6Var.getParentActivity());
            linearLayout.setOrientation(0);
            wa8Var.setText(qo6.M0(2131750611, null));
            wa8Var2.setText(qo6.M0(2131748670, null));
            linearLayout.addView(wa8Var, tzg.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(wa8Var2, tzg.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                an.J3(editTextBoldCursor2);
            }
        } else {
            wa8Var.setText(qo6.M0(2131750612, null));
            wa8Var2.setText(qo6.M0(2131748671, null));
            frameLayout2.addView(wa8Var, tzg.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(wa8Var2, tzg.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(qo6.M0(2131752515, "CancelRegistration"));
        textView3.setGravity((qo6.a0 ? 5 : 3) | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(an.M(2.0f), 1.0f);
        textView3.setPadding(0, an.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        addView(textView3, tzg.t(-2, -2, (qo6.a0 ? 5 : 3) | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: et6
            public final /* synthetic */ jt6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                jt6 jt6Var = this.b;
                switch (b3) {
                    case 0:
                        bl1 bl1Var2 = jt6Var.n;
                        qj9 qj9Var2 = jt6Var.O;
                        jt6Var.R.n(jt6Var.S != null, new vr6(jt6Var, (byte) 1), new n1(jt6Var, (byte) 26), 0);
                        jt6Var.Q = false;
                        bl1Var2.setAnimation(qj9Var2);
                        qj9Var2.I(0);
                        qj9Var2.L(43);
                        bl1Var2.d();
                        break;
                    default:
                        if (jt6Var.U.Z.getTag() == null) {
                            jt6Var.c(false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, tzg.r(-1, -1, 83));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setMovementMethod(new wm((byte) 0));
        textView4.setTextSize(1, an.Q1() ? 13.0f : 14.0f);
        textView4.setLineSpacing(an.M(2.0f), 1.0f);
        textView4.setGravity(16);
        frameLayout3.addView(textView4, tzg.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        sh8.o(textView4);
        String M0 = qo6.M0(2131743646, "TermsOfServiceLogin");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new u51(this, (byte) 9), indexOf, lastIndexOf - 1, 33);
        }
        textView4.setText(spannableStringBuilder);
    }

    @Override // d06
    public final boolean A() {
        return false;
    }

    @Override // h6b
    public final boolean b() {
        return true;
    }

    @Override // d06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        an.h3(new c56((Object) this, (Object) photoSize2, (Object) photoSize, (byte) 29));
    }

    @Override // h6b
    public final boolean c(boolean z) {
        byte b = 0;
        xu6 xu6Var = this.U;
        if (z) {
            xu6Var.O1(true, true);
            this.N = false;
            this.M = null;
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xu6Var.getParentActivity());
        String M0 = qo6.M0(2131742294, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131754033, "AreYouSureRegistration");
        alertDialog$Builder.g(qo6.M0(2131744294, "Stop"), new ct6(this, b));
        alertDialog$Builder.j(qo6.M0(2131751694, "Continue"), null);
        xu6Var.showDialog(dfVar);
        return false;
    }

    @Override // h6b
    public final void d() {
        this.N = false;
    }

    @Override // d06
    public final boolean g() {
        return true;
    }

    @Override // d06
    public zt8 getCloseIntoObject() {
        return null;
    }

    @Override // h6b
    public String getHeaderName() {
        return qo6.M0(2131742156, "YourName");
    }

    @Override // d06
    public String getInitialSearchString() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h6b
    public final void h(String str) {
        ywc ywcVar;
        int i;
        if (this.N) {
            return;
        }
        xu6 xu6Var = this.U;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = xu6Var.y0;
        if (tL_help_termsOfService != null && tL_help_termsOfService.popup) {
            p(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            xu6.U1(this.a, true);
            return;
        }
        this.N = true;
        boolean z = this.K;
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        if (z) {
            mwc mwcVar = new mwc();
            mwcVar.first_name = editTextBoldCursor.getText().toString();
            mwcVar.last_name = editTextBoldCursor2.getText().toString();
            ywcVar = mwcVar;
        } else {
            ywc ywcVar2 = new ywc();
            ywcVar2.auto_code_entry = this.L;
            ywcVar2.phone_code_hash = this.J;
            ywcVar2.phone_number = this.I;
            ywcVar2.first_name = editTextBoldCursor.getText().toString();
            ywcVar2.last_name = editTextBoldCursor2.getText().toString();
            ywcVar = ywcVar2;
        }
        xu6Var.R1(0, true);
        i = ((e) xu6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(ywcVar, new oc((byte) 0), new j35((Object) this, (byte) 16), 10);
    }

    @Override // h6b
    public final void j() {
        TextView textView = this.y;
        if (textView != null) {
            if (this.U.f) {
                textView.setAlpha(1.0f);
            } else {
                textView.setAlpha(0.0f);
                textView.animate().alpha(1.0f).setDuration(200L).setStartDelay(300L).setInterpolator(an.F).start();
            }
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.requestFocus();
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            an.J3(editTextBoldCursor);
        }
        an.i3(new vr6(this, (byte) 3), xu6.G0);
    }

    @Override // h6b
    public final void k(Bundle bundle) {
        byte[] decode;
        Bundle bundle2 = bundle.getBundle("registerview_params");
        this.M = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        try {
            String string = bundle.getString("terms");
            if (string != null && (decode = Base64.decode(string, 0)) != null) {
                SerializedData serializedData = new SerializedData(decode);
                this.U.y0 = TLRPC.TL_help_termsOfService.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                serializedData.cleanup();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        String string2 = bundle.getString("registerview_first");
        if (string2 != null) {
            this.c.setText(string2);
        }
        String string3 = bundle.getString("registerview_last");
        if (string3 != null) {
            this.d.setText(string3);
        }
    }

    @Override // h6b
    public final void l(Bundle bundle) {
        String obj = this.c.getText().toString();
        if (obj.length() != 0) {
            bundle.putString("registerview_first", obj);
        }
        String obj2 = this.d.getText().toString();
        if (obj2.length() != 0) {
            bundle.putString("registerview_last", obj2);
        }
        xu6 xu6Var = this.U;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = xu6Var.y0;
        if (tL_help_termsOfService != null) {
            SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
            xu6Var.y0.serializeToStream(serializedData);
            bundle.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
            serializedData.cleanup();
        }
        Bundle bundle2 = this.M;
        if (bundle2 != null) {
            bundle.putBundle("registerview_params", bundle2);
        }
    }

    @Override // h6b
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        this.c.setText("");
        this.d.setText("");
        this.I = bundle.getString("phoneFormated");
        this.J = bundle.getString("phoneHash");
        this.K = bundle.getBoolean("fromFirebasePhoneNumberVerification");
        this.L = bundle.getBoolean("autoCodeEntry");
        this.M = bundle;
    }

    public final void n() {
        this.y.animate().alpha(0.0f).setDuration(150L).setStartDelay(0L).setInterpolator(an.G).start();
    }

    public final void o(boolean z) {
        bl1 bl1Var = this.n;
        if (bl1Var == null) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        cl1 cl1Var = this.r;
        if (!z) {
            bl1Var.setAlpha(1.0f);
            bl1Var.setVisibility(0);
            cl1Var.setAlpha(0.0f);
            cl1Var.setVisibility(4);
            return;
        }
        this.s = new AnimatorSet();
        bl1Var.setVisibility(0);
        AnimatorSet animatorSet2 = this.s;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(bl1Var, (Property<bl1, Float>) property, 1.0f), ObjectAnimator.ofFloat(cl1Var, (Property<cl1, Float>) property, 0.0f));
        this.s.setDuration(180L);
        this.s.addListener(new jo4((Object) this, (byte) 24));
        this.s.start();
    }

    public final void p(boolean z) {
        xu6 xu6Var = this.U;
        if (xu6Var.y0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xu6Var.getParentActivity());
        String M0 = qo6.M0(2131743647, "TermsOfService");
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        if (z) {
            alertDialog$Builder.j(qo6.M0(2131754712, "Accept"), new ct6(this, (byte) 1));
            alertDialog$Builder.g(qo6.M0(2131751527, "Decline"), new ct6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(qo6.M0(2131747396, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xu6Var.y0.text);
        vh7.b(spannableStringBuilder, xu6Var.y0.entities, false, false, false, false, 0);
        dfVar.X = spannableStringBuilder;
        xu6Var.showDialog(dfVar);
    }

    @Override // h6b
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = ord.A6;
        this.H.setTextColor(ord.v0(null, i, false));
        int i2 = ord.x6;
        this.w.setTextColor(ord.v0(null, i2, false));
        int v0 = ord.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(v0);
        int i3 = ord.f6;
        editTextBoldCursor.setCursorColor(ord.v0(null, i3, false));
        int v02 = ord.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(v02);
        editTextBoldCursor2.setCursorColor(ord.v0(null, i3, false));
        this.x.setTextColor(ord.v0(null, ord.k6, false));
        int v03 = ord.v0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(v03);
        textView.setLinkTextColor(ord.v0(null, ord.D6, false));
        this.a.f();
        this.b.f();
    }

    @Override // d06
    public final void a0() {
    }

    @Override // d06
    public final void L(float f) {
    }

    @Override // d06
    public final void U(boolean z, boolean z2) {
    }
}
