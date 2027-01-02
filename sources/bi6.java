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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bi6 extends mla implements ip5 {
    public final TextView H;
    public String I;
    public String J;
    public boolean K;
    public boolean L;
    public Bundle M;
    public boolean N;
    public final n39 O;
    public final n39 P;
    public boolean Q;
    public final jp5 R;
    public TLRPC.FileLocation S;
    public TLRPC.FileLocation T;
    public final /* synthetic */ pj6 U;
    public final wx7 a;
    public final wx7 b;
    public final EditTextBoldCursor c;
    public final EditTextBoldCursor d;
    public final id0 e;
    public final md0 f;
    public final c91 h;
    public final ti1 n;
    public final ui1 r;
    public AnimatorSet s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi6(pj6 pj6Var, Context context) {
        super(context);
        this.U = pj6Var;
        final byte b = 0;
        this.N = false;
        final byte b2 = 1;
        this.Q = true;
        setOrientation(1);
        jp5 jp5Var = new jp5(0, false, false);
        this.R = jp5Var;
        jp5Var.L = true;
        jp5Var.N = false;
        jp5Var.K = false;
        jp5Var.O = false;
        jp5Var.a = pj6Var;
        jp5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, f2i.r(78, 78, 1));
        md0 md0Var = new md0((ave) null);
        this.f = md0Var;
        id0 id0Var = new id0((byte) 7, context, this);
        this.e = id0Var;
        id0Var.setRoundRadius(pm.M(64.0f));
        md0Var.f(13);
        md0Var.j(5L, null, null, null);
        id0Var.setImageDrawable(md0Var);
        frameLayout.addView(id0Var, f2i.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        c91 c91Var = new c91((Object) this, context, (Object) paint, (byte) 14);
        this.h = c91Var;
        frameLayout.addView(c91Var, f2i.c(-1.0f, -1));
        c91Var.setOnClickListener(new View.OnClickListener(this) { // from class: vh6
            public final /* synthetic */ bi6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                bi6 bi6Var = this.b;
                switch (b3) {
                    case 0:
                        ti1 ti1Var = bi6Var.n;
                        n39 n39Var = bi6Var.O;
                        bi6Var.R.n(bi6Var.S != null, new ng6(bi6Var, (byte) 1), new n1(bi6Var, (byte) 26), 0);
                        bi6Var.Q = false;
                        ti1Var.setAnimation(n39Var);
                        n39Var.I(0);
                        n39Var.L(43);
                        ti1Var.d();
                        break;
                    default:
                        if (bi6Var.U.Z.getTag() == null) {
                            bi6Var.c(false);
                            break;
                        }
                        break;
                }
            }
        });
        n39 n39Var = new n39(R.raw.camera, pm.M(70.0f), pm.M(70.0f), false, null);
        this.O = n39Var;
        this.P = new n39(R.raw.camera_wait, pm.M(70.0f), pm.M(70.0f), false, null);
        ti1 ti1Var = new ti1((byte) 5, context, this);
        this.n = ti1Var;
        ti1Var.setScaleType(ImageView.ScaleType.CENTER);
        ti1Var.setAnimation(n39Var);
        ti1Var.setEnabled(false);
        ti1Var.setClickable(false);
        frameLayout.addView(ti1Var, f2i.c(-1.0f, -1));
        ti1Var.addOnAttachStateChangeListener(new ai6(this));
        ui1 ui1Var = new ui1((ip5) this, context, (byte) 2);
        this.r = ui1Var;
        ui1Var.setSize(pm.M(30.0f));
        ui1Var.setProgressColor(-1);
        frameLayout.addView(ui1Var, f2i.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setText(md6.M0(2131745869, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(pm.o());
        textView.setLineSpacing(pm.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, f2i.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(md6.M0(2131745870, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView2, f2i.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, f2i.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        wx7 wx7Var = new wx7(context, null);
        this.a = wx7Var;
        wx7Var.setText(md6.M0(2131750612, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(TLObject.FLAG_13);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: wh6
            public final /* synthetic */ bi6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                float f;
                byte b3 = b;
                bi6 bi6Var = this.b;
                switch (b3) {
                    case 0:
                        wx7 wx7Var2 = bi6Var.a;
                        f = z ? 1.0f : 0.0f;
                        wx7Var2.b(f, f, true);
                        break;
                    default:
                        wx7 wx7Var3 = bi6Var.b;
                        f = z ? 1.0f : 0.0f;
                        wx7Var3.b(f, f, true);
                        break;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        wx7Var.e(editTextBoldCursor);
        wx7Var.addView(editTextBoldCursor, f2i.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: xh6
            public final /* synthetic */ bi6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i, KeyEvent keyEvent) {
                byte b3 = b;
                bi6 bi6Var = this.b;
                switch (b3) {
                    case 0:
                        if (i != 5) {
                            return false;
                        }
                        bi6Var.d.requestFocus();
                        return true;
                    default:
                        if (i != 6 && i != 5) {
                            return false;
                        }
                        bi6Var.h(null);
                        return true;
                }
            }
        });
        wx7 wx7Var2 = new wx7(context, null);
        this.b = wx7Var2;
        wx7Var2.setText(md6.M0(2131748668, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(pm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(TLObject.FLAG_13);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: wh6
            public final /* synthetic */ bi6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                float f;
                byte b3 = b2;
                bi6 bi6Var = this.b;
                switch (b3) {
                    case 0:
                        wx7 wx7Var22 = bi6Var.a;
                        f = z ? 1.0f : 0.0f;
                        wx7Var22.b(f, f, true);
                        break;
                    default:
                        wx7 wx7Var3 = bi6Var.b;
                        f = z ? 1.0f : 0.0f;
                        wx7Var3.b(f, f, true);
                        break;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        wx7Var2.e(editTextBoldCursor2);
        wx7Var2.addView(editTextBoldCursor2, f2i.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: xh6
            public final /* synthetic */ bi6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i, KeyEvent keyEvent) {
                byte b3 = b2;
                bi6 bi6Var = this.b;
                switch (b3) {
                    case 0:
                        if (i != 5) {
                            return false;
                        }
                        bi6Var.d.requestFocus();
                        return true;
                    default:
                        if (i != 6 && i != 5) {
                            return false;
                        }
                        bi6Var.h(null);
                        return true;
                }
            }
        });
        boolean Q1 = pm.Q1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (Q1) {
            LinearLayout linearLayout = new LinearLayout(pj6Var.getParentActivity());
            linearLayout.setOrientation(0);
            wx7Var.setText(md6.M0(2131750611, null));
            wx7Var2.setText(md6.M0(2131748667, null));
            linearLayout.addView(wx7Var, f2i.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(wx7Var2, f2i.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                pm.J3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                pm.J3(editTextBoldCursor2);
            }
        } else {
            wx7Var.setText(md6.M0(2131750612, null));
            wx7Var2.setText(md6.M0(2131748668, null));
            frameLayout2.addView(wx7Var, f2i.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(wx7Var2, f2i.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(md6.M0(2131752515, "CancelRegistration"));
        textView3.setGravity((md6.a0 ? 5 : 3) | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(pm.M(2.0f), 1.0f);
        textView3.setPadding(0, pm.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        addView(textView3, f2i.t(-2, -2, (md6.a0 ? 5 : 3) | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: vh6
            public final /* synthetic */ bi6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                bi6 bi6Var = this.b;
                switch (b3) {
                    case 0:
                        ti1 ti1Var2 = bi6Var.n;
                        n39 n39Var2 = bi6Var.O;
                        bi6Var.R.n(bi6Var.S != null, new ng6(bi6Var, (byte) 1), new n1(bi6Var, (byte) 26), 0);
                        bi6Var.Q = false;
                        ti1Var2.setAnimation(n39Var2);
                        n39Var2.I(0);
                        n39Var2.L(43);
                        ti1Var2.d();
                        break;
                    default:
                        if (bi6Var.U.Z.getTag() == null) {
                            bi6Var.c(false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, f2i.r(-1, -1, 83));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setMovementMethod(new lm((byte) 0));
        textView4.setTextSize(1, pm.Q1() ? 13.0f : 14.0f);
        textView4.setLineSpacing(pm.M(2.0f), 1.0f);
        textView4.setGravity(16);
        frameLayout3.addView(textView4, f2i.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        mlf.b(textView4);
        String M0 = md6.M0(2131743548, "TermsOfServiceLogin");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new a41(this, (byte) 9), indexOf, lastIndexOf - 1, 33);
        }
        textView4.setText(spannableStringBuilder);
    }

    @Override // ip5
    public final boolean A() {
        return false;
    }

    @Override // ip5
    public final void N(qzb qzbVar, qzb qzbVar2, double d, String str, qnc qncVar, qnc qncVar2, boolean z, hbd hbdVar) {
        pm.h3(new yh6(this, qncVar2, qncVar, (byte) 0));
    }

    @Override // mla
    public final boolean b() {
        return true;
    }

    @Override // mla
    public final boolean c(boolean z) {
        byte b = 0;
        pj6 pj6Var = this.U;
        if (z) {
            pj6Var.O1(true, true);
            this.N = false;
            this.M = null;
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pj6Var.getParentActivity());
        String M0 = md6.M0(2131742195, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131754033, "AreYouSureRegistration");
        alertDialog$Builder.g(md6.M0(2131744224, "Stop"), new uh6(this, b));
        alertDialog$Builder.j(md6.M0(2131751694, "Continue"), null);
        pj6Var.showDialog(bfVar);
        return false;
    }

    @Override // mla
    public final void d() {
        this.N = false;
    }

    @Override // ip5
    public final boolean g() {
        return true;
    }

    @Override // ip5
    public rf8 getCloseIntoObject() {
        return null;
    }

    @Override // mla
    public String getHeaderName() {
        return md6.M0(2131742057, "YourName");
    }

    @Override // ip5
    public String getInitialSearchString() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mla
    public final void h(String str) {
        d1e d1eVar;
        int i;
        if (this.N) {
            return;
        }
        pj6 pj6Var = this.U;
        skd skdVar = pj6Var.y0;
        if (skdVar != null && skdVar.popup) {
            p(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            pj6.U1(this.a, true);
            return;
        }
        this.N = true;
        boolean z = this.K;
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        if (z) {
            s0e s0eVar = new s0e();
            s0eVar.first_name = editTextBoldCursor.getText().toString();
            s0eVar.last_name = editTextBoldCursor2.getText().toString();
            d1eVar = s0eVar;
        } else {
            d1e d1eVar2 = new d1e();
            d1eVar2.auto_code_entry = this.L;
            d1eVar2.phone_code_hash = this.J;
            d1eVar2.phone_number = this.I;
            d1eVar2.first_name = editTextBoldCursor.getText().toString();
            d1eVar2.last_name = editTextBoldCursor2.getText().toString();
            d1eVar = d1eVar2;
        }
        pj6Var.R1(0, true);
        i = ((e) pj6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(d1eVar, new mc((byte) 0), new zu4((Object) this, (byte) 16), 10);
    }

    @Override // mla
    public final void j() {
        TextView textView = this.y;
        if (textView != null) {
            if (this.U.f) {
                textView.setAlpha(1.0f);
            } else {
                textView.setAlpha(0.0f);
                textView.animate().alpha(1.0f).setDuration(200L).setStartDelay(300L).setInterpolator(pm.F).start();
            }
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.requestFocus();
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            pm.J3(editTextBoldCursor);
        }
        pm.i3(new ng6(this, (byte) 3), pj6.G0);
    }

    @Override // mla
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
                this.U.y0 = skd.a(serializedData, serializedData.readInt32(false), false);
                serializedData.cleanup();
            }
        } catch (Exception e) {
            xc4.g(e, true);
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

    @Override // mla
    public final void l(Bundle bundle) {
        String obj = this.c.getText().toString();
        if (obj.length() != 0) {
            bundle.putString("registerview_first", obj);
        }
        String obj2 = this.d.getText().toString();
        if (obj2.length() != 0) {
            bundle.putString("registerview_last", obj2);
        }
        pj6 pj6Var = this.U;
        skd skdVar = pj6Var.y0;
        if (skdVar != null) {
            SerializedData serializedData = new SerializedData(skdVar.getObjectSize());
            pj6Var.y0.serializeToStream(serializedData);
            bundle.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
            serializedData.cleanup();
        }
        Bundle bundle2 = this.M;
        if (bundle2 != null) {
            bundle.putBundle("registerview_params", bundle2);
        }
    }

    @Override // mla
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
        this.y.animate().alpha(0.0f).setDuration(150L).setStartDelay(0L).setInterpolator(pm.G).start();
    }

    public final void o(boolean z) {
        ti1 ti1Var = this.n;
        if (ti1Var == null) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        ui1 ui1Var = this.r;
        if (!z) {
            ti1Var.setAlpha(1.0f);
            ti1Var.setVisibility(0);
            ui1Var.setAlpha(0.0f);
            ui1Var.setVisibility(4);
            return;
        }
        this.s = new AnimatorSet();
        ti1Var.setVisibility(0);
        AnimatorSet animatorSet2 = this.s;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(ti1Var, (Property<ti1, Float>) property, 1.0f), ObjectAnimator.ofFloat(ui1Var, (Property<ui1, Float>) property, 0.0f));
        this.s.setDuration(180L);
        this.s.addListener(new xe4((Object) this, (byte) 25));
        this.s.start();
    }

    public final void p(boolean z) {
        pj6 pj6Var = this.U;
        if (pj6Var.y0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pj6Var.getParentActivity());
        String M0 = md6.M0(2131743549, "TermsOfService");
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        if (z) {
            alertDialog$Builder.j(md6.M0(2131754712, "Accept"), new uh6(this, (byte) 1));
            alertDialog$Builder.g(md6.M0(2131751527, "Decline"), new uh6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(md6.M0(2131747363, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pj6Var.y0.text);
        n57.b(spannableStringBuilder, pj6Var.y0.entities, false, false, false, false, 0);
        bfVar.X = spannableStringBuilder;
        pj6Var.showDialog(bfVar);
    }

    @Override // mla
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = eve.A6;
        this.H.setTextColor(eve.v0(null, i, false));
        int i2 = eve.x6;
        this.w.setTextColor(eve.v0(null, i2, false));
        int v0 = eve.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(v0);
        int i3 = eve.f6;
        editTextBoldCursor.setCursorColor(eve.v0(null, i3, false));
        int v02 = eve.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(v02);
        editTextBoldCursor2.setCursorColor(eve.v0(null, i3, false));
        this.x.setTextColor(eve.v0(null, eve.k6, false));
        int v03 = eve.v0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(v03);
        textView.setLinkTextColor(eve.v0(null, eve.D6, false));
        this.a.f();
        this.b.f();
    }

    @Override // ip5
    public final void b0() {
    }

    @Override // ip5
    public final void M(float f) {
    }

    @Override // ip5
    public final void V(boolean z, boolean z2) {
    }
}
