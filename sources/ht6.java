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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ht6 extends i5b implements b06 {
    public final TextView H;
    public String I;
    public String J;
    public boolean K;
    public boolean L;
    public Bundle M;
    public boolean N;
    public final qi9 O;
    public final qi9 P;
    public boolean Q;
    public final c06 R;
    public TLRPC.FileLocation S;
    public TLRPC.FileLocation T;
    public final /* synthetic */ vu6 U;
    public final y98 a;
    public final y98 b;
    public final EditTextBoldCursor c;
    public final EditTextBoldCursor d;
    public final ee0 e;
    public final je0 f;
    public final xa1 h;
    public final al1 n;
    public final bl1 r;
    public AnimatorSet s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht6(vu6 vu6Var, Context context) {
        super(context);
        this.U = vu6Var;
        final byte b = 0;
        this.N = false;
        final byte b2 = 1;
        this.Q = true;
        setOrientation(1);
        c06 c06Var = new c06(0, false, false);
        this.R = c06Var;
        c06Var.L = true;
        c06Var.N = false;
        c06Var.K = false;
        c06Var.O = false;
        c06Var.a = vu6Var;
        c06Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, hyg.r(78, 78, 1));
        je0 je0Var = new je0((bqd) null);
        this.f = je0Var;
        ee0 ee0Var = new ee0((byte) 7, context, this);
        this.e = ee0Var;
        ee0Var.setRoundRadius(an.M(64.0f));
        je0Var.f(13);
        je0Var.j(5L, null, null, null);
        ee0Var.setImageDrawable(je0Var);
        frameLayout.addView(ee0Var, hyg.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        xa1 xa1Var = new xa1(this, context, paint, (byte) 13);
        this.h = xa1Var;
        frameLayout.addView(xa1Var, hyg.c(-1.0f, -1));
        xa1Var.setOnClickListener(new View.OnClickListener(this) { // from class: ct6
            public final /* synthetic */ ht6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ht6 ht6Var = this.b;
                switch (b3) {
                    case 0:
                        al1 al1Var = ht6Var.n;
                        qi9 qi9Var = ht6Var.O;
                        ht6Var.R.n(ht6Var.S != null, new tr6(ht6Var, (byte) 1), new n1(ht6Var, (byte) 26), 0);
                        ht6Var.Q = false;
                        al1Var.setAnimation(qi9Var);
                        qi9Var.I(0);
                        qi9Var.L(43);
                        al1Var.d();
                        break;
                    default:
                        if (ht6Var.U.Z.getTag() == null) {
                            ht6Var.c(false);
                            break;
                        }
                        break;
                }
            }
        });
        qi9 qi9Var = new qi9(R.raw.camera, an.M(70.0f), an.M(70.0f), false, null);
        this.O = qi9Var;
        this.P = new qi9(R.raw.camera_wait, an.M(70.0f), an.M(70.0f), false, null);
        al1 al1Var = new al1((byte) 4, context, this);
        this.n = al1Var;
        al1Var.setScaleType(ImageView.ScaleType.CENTER);
        al1Var.setAnimation(qi9Var);
        al1Var.setEnabled(false);
        al1Var.setClickable(false);
        frameLayout.addView(al1Var, hyg.c(-1.0f, -1));
        al1Var.addOnAttachStateChangeListener(new gt6(this));
        bl1 bl1Var = new bl1((b06) this, context, (byte) 2);
        this.r = bl1Var;
        bl1Var.setSize(an.M(30.0f));
        bl1Var.setProgressColor(-1);
        frameLayout.addView(bl1Var, hyg.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setText(oo6.M0(2131745902, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(an.o());
        textView.setLineSpacing(an.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, hyg.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(oo6.M0(2131745903, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView2, hyg.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, hyg.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        y98 y98Var = new y98(context, null);
        this.a = y98Var;
        y98Var.setText(oo6.M0(2131750612, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(TLObject.FLAG_13);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: dt6
            public final /* synthetic */ ht6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                float f;
                byte b3 = b;
                ht6 ht6Var = this.b;
                switch (b3) {
                    case 0:
                        y98 y98Var2 = ht6Var.a;
                        f = z ? 1.0f : 0.0f;
                        y98Var2.b(f, f, true);
                        break;
                    default:
                        y98 y98Var3 = ht6Var.b;
                        f = z ? 1.0f : 0.0f;
                        y98Var3.b(f, f, true);
                        break;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        y98Var.e(editTextBoldCursor);
        y98Var.addView(editTextBoldCursor, hyg.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: et6
            public final /* synthetic */ ht6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i, KeyEvent keyEvent) {
                byte b3 = b;
                ht6 ht6Var = this.b;
                switch (b3) {
                    case 0:
                        if (i != 5) {
                            return false;
                        }
                        ht6Var.d.requestFocus();
                        return true;
                    default:
                        if (i != 6 && i != 5) {
                            return false;
                        }
                        ht6Var.h(null);
                        return true;
                }
            }
        });
        y98 y98Var2 = new y98(context, null);
        this.b = y98Var2;
        y98Var2.setText(oo6.M0(2131748671, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(an.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(TLObject.FLAG_13);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: dt6
            public final /* synthetic */ ht6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                float f;
                byte b3 = b2;
                ht6 ht6Var = this.b;
                switch (b3) {
                    case 0:
                        y98 y98Var22 = ht6Var.a;
                        f = z ? 1.0f : 0.0f;
                        y98Var22.b(f, f, true);
                        break;
                    default:
                        y98 y98Var3 = ht6Var.b;
                        f = z ? 1.0f : 0.0f;
                        y98Var3.b(f, f, true);
                        break;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        y98Var2.e(editTextBoldCursor2);
        y98Var2.addView(editTextBoldCursor2, hyg.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: et6
            public final /* synthetic */ ht6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i, KeyEvent keyEvent) {
                byte b3 = b2;
                ht6 ht6Var = this.b;
                switch (b3) {
                    case 0:
                        if (i != 5) {
                            return false;
                        }
                        ht6Var.d.requestFocus();
                        return true;
                    default:
                        if (i != 6 && i != 5) {
                            return false;
                        }
                        ht6Var.h(null);
                        return true;
                }
            }
        });
        boolean Q1 = an.Q1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (Q1) {
            LinearLayout linearLayout = new LinearLayout(vu6Var.getParentActivity());
            linearLayout.setOrientation(0);
            y98Var.setText(oo6.M0(2131750611, null));
            y98Var2.setText(oo6.M0(2131748670, null));
            linearLayout.addView(y98Var, hyg.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(y98Var2, hyg.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                an.J3(editTextBoldCursor2);
            }
        } else {
            y98Var.setText(oo6.M0(2131750612, null));
            y98Var2.setText(oo6.M0(2131748671, null));
            frameLayout2.addView(y98Var, hyg.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(y98Var2, hyg.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(oo6.M0(2131752515, "CancelRegistration"));
        textView3.setGravity((oo6.a0 ? 5 : 3) | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(an.M(2.0f), 1.0f);
        textView3.setPadding(0, an.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        addView(textView3, hyg.t(-2, -2, (oo6.a0 ? 5 : 3) | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: ct6
            public final /* synthetic */ ht6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ht6 ht6Var = this.b;
                switch (b3) {
                    case 0:
                        al1 al1Var2 = ht6Var.n;
                        qi9 qi9Var2 = ht6Var.O;
                        ht6Var.R.n(ht6Var.S != null, new tr6(ht6Var, (byte) 1), new n1(ht6Var, (byte) 26), 0);
                        ht6Var.Q = false;
                        al1Var2.setAnimation(qi9Var2);
                        qi9Var2.I(0);
                        qi9Var2.L(43);
                        al1Var2.d();
                        break;
                    default:
                        if (ht6Var.U.Z.getTag() == null) {
                            ht6Var.c(false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, hyg.r(-1, -1, 83));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setMovementMethod(new wm((byte) 0));
        textView4.setTextSize(1, an.Q1() ? 13.0f : 14.0f);
        textView4.setLineSpacing(an.M(2.0f), 1.0f);
        textView4.setGravity(16);
        frameLayout3.addView(textView4, hyg.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        sg8.o(textView4);
        String M0 = oo6.M0(2131743646, "TermsOfServiceLogin");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new t51(this, (byte) 9), indexOf, lastIndexOf - 1, 33);
        }
        textView4.setText(spannableStringBuilder);
    }

    @Override // b06
    public final boolean A() {
        return false;
    }

    @Override // i5b
    public final boolean b() {
        return true;
    }

    @Override // b06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        an.h3(new a56((Object) this, (Object) photoSize2, (Object) photoSize, (byte) 29));
    }

    @Override // i5b
    public final boolean c(boolean z) {
        byte b = 0;
        vu6 vu6Var = this.U;
        if (z) {
            vu6Var.O1(true, true);
            this.N = false;
            this.M = null;
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vu6Var.getParentActivity());
        String M0 = oo6.M0(2131742294, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131754033, "AreYouSureRegistration");
        alertDialog$Builder.g(oo6.M0(2131744294, "Stop"), new at6(this, b));
        alertDialog$Builder.j(oo6.M0(2131751694, "Continue"), null);
        vu6Var.showDialog(dfVar);
        return false;
    }

    @Override // i5b
    public final void d() {
        this.N = false;
    }

    @Override // b06
    public final boolean g() {
        return true;
    }

    @Override // b06
    public zs8 getCloseIntoObject() {
        return null;
    }

    @Override // i5b
    public String getHeaderName() {
        return oo6.M0(2131742156, "YourName");
    }

    @Override // b06
    public String getInitialSearchString() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i5b
    public final void h(String str) {
        qvc qvcVar;
        int i;
        if (this.N) {
            return;
        }
        vu6 vu6Var = this.U;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = vu6Var.y0;
        if (tL_help_termsOfService != null && tL_help_termsOfService.popup) {
            p(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            vu6.U1(this.a, true);
            return;
        }
        this.N = true;
        boolean z = this.K;
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        if (z) {
            evc evcVar = new evc();
            evcVar.first_name = editTextBoldCursor.getText().toString();
            evcVar.last_name = editTextBoldCursor2.getText().toString();
            qvcVar = evcVar;
        } else {
            qvc qvcVar2 = new qvc();
            qvcVar2.auto_code_entry = this.L;
            qvcVar2.phone_code_hash = this.J;
            qvcVar2.phone_number = this.I;
            qvcVar2.first_name = editTextBoldCursor.getText().toString();
            qvcVar2.last_name = editTextBoldCursor2.getText().toString();
            qvcVar = qvcVar2;
        }
        vu6Var.R1(0, true);
        i = ((e) vu6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(qvcVar, new oc((byte) 0), new i35((Object) this, (byte) 16), 10);
    }

    @Override // i5b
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
        an.i3(new tr6(this, (byte) 3), vu6.G0);
    }

    @Override // i5b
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
            lk4.g(e, true);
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

    @Override // i5b
    public final void l(Bundle bundle) {
        String obj = this.c.getText().toString();
        if (obj.length() != 0) {
            bundle.putString("registerview_first", obj);
        }
        String obj2 = this.d.getText().toString();
        if (obj2.length() != 0) {
            bundle.putString("registerview_last", obj2);
        }
        vu6 vu6Var = this.U;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = vu6Var.y0;
        if (tL_help_termsOfService != null) {
            SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
            vu6Var.y0.serializeToStream(serializedData);
            bundle.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
            serializedData.cleanup();
        }
        Bundle bundle2 = this.M;
        if (bundle2 != null) {
            bundle.putBundle("registerview_params", bundle2);
        }
    }

    @Override // i5b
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
        al1 al1Var = this.n;
        if (al1Var == null) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        bl1 bl1Var = this.r;
        if (!z) {
            al1Var.setAlpha(1.0f);
            al1Var.setVisibility(0);
            bl1Var.setAlpha(0.0f);
            bl1Var.setVisibility(4);
            return;
        }
        this.s = new AnimatorSet();
        al1Var.setVisibility(0);
        AnimatorSet animatorSet2 = this.s;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(al1Var, (Property<al1, Float>) property, 1.0f), ObjectAnimator.ofFloat(bl1Var, (Property<bl1, Float>) property, 0.0f));
        this.s.setDuration(180L);
        this.s.addListener(new io4((Object) this, (byte) 24));
        this.s.start();
    }

    public final void p(boolean z) {
        vu6 vu6Var = this.U;
        if (vu6Var.y0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vu6Var.getParentActivity());
        String M0 = oo6.M0(2131743647, "TermsOfService");
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        if (z) {
            alertDialog$Builder.j(oo6.M0(2131754712, "Accept"), new at6(this, (byte) 1));
            alertDialog$Builder.g(oo6.M0(2131751527, "Decline"), new at6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(oo6.M0(2131747396, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(vu6Var.y0.text);
        hh7.b(spannableStringBuilder, vu6Var.y0.entities, false, false, false, false, 0);
        dfVar.X = spannableStringBuilder;
        vu6Var.showDialog(dfVar);
    }

    @Override // i5b
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = fqd.A6;
        this.H.setTextColor(fqd.v0(null, i, false));
        int i2 = fqd.x6;
        this.w.setTextColor(fqd.v0(null, i2, false));
        int v0 = fqd.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(v0);
        int i3 = fqd.f6;
        editTextBoldCursor.setCursorColor(fqd.v0(null, i3, false));
        int v02 = fqd.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(v02);
        editTextBoldCursor2.setCursorColor(fqd.v0(null, i3, false));
        this.x.setTextColor(fqd.v0(null, fqd.k6, false));
        int v03 = fqd.v0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(v03);
        textView.setLinkTextColor(fqd.v0(null, fqd.D6, false));
        this.a.f();
        this.b.f();
    }

    @Override // b06
    public final void a0() {
    }

    @Override // b06
    public final void L(float f) {
    }

    @Override // b06
    public final void U(boolean z, boolean z2) {
    }
}
