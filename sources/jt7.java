// default package

import android.content.ContentProviderOperation;
import android.content.Context;
import android.content.OperationApplicationException;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import android.os.Vibrator;
import android.provider.ContactsContract;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import j$.util.Comparator$-CC;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_importContacts;
import org.telegram.tlgen.TLMethod_contacts_resolvePhone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class jt7 extends ry0 implements AdapterView.OnItemSelectedListener {
    public String A1;
    public final e B1;
    public final int C1;
    public final it7 D1;
    public final View E1;
    public final it7 F1;
    public final ImageView G1;
    public final yi2 H1;
    public final TextView I1;
    public final LinearLayout J1;
    public int K1;
    public final jy0 L1;
    public final TextView M1;
    public final RadialProgressView N1;
    public final FrameLayout O1;
    public final TextView P1;
    public String Q1;
    public int R1;
    public int S1;
    public boolean T1;
    public final LinearLayout h1;
    public final m48 i1;
    public final m48 j1;
    public final FrameLayout k1;
    public final View l1;
    public final l61 m1;
    public final m48 n1;
    public final n48 o1;
    public final ud6 p1;
    public final ArrayList q1;
    public final HashMap r1;
    public final HashMap s1;
    public boolean t1;
    public boolean u1;
    public boolean v1;
    public boolean w1;
    public String x1;
    public boolean y1;
    public String z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:57:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0696 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x06a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jt7(e eVar, Context context) {
        super(context, true);
        String str;
        String str2;
        int i;
        u03 u03Var;
        TelephonyManager telephonyManager;
        final byte b = 1;
        this.q1 = new ArrayList();
        this.r1 = new HashMap();
        this.s1 = new HashMap();
        this.R1 = -1;
        F();
        this.y = true;
        this.O0 = true;
        this.C1 = ConnectionsManager.generateClassGuid();
        this.B1 = eVar;
        Context context2 = getContext();
        int i2 = 4;
        final char c = 4;
        char c2 = 4;
        new kz2(context2, 1).setVisibility(4);
        ScrollView scrollView = new ScrollView(context2);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.h1 = linearLayout;
        final byte b2 = 0;
        linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        this.h1.setOrientation(1);
        scrollView.addView(this.h1, o6f.x(-1, -2, 51));
        this.h1.setOnTouchListener(new s52((byte) 10));
        FrameLayout frameLayout = new FrameLayout(context2);
        this.h1.addView(frameLayout, o6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        m48 m48Var = new m48(context2);
        this.i1 = m48Var;
        m48Var.getEditText().setInputType(49152);
        this.i1.getEditText().setImeOptions(5);
        this.i1.setHint(wi6.M0(2131750645, null));
        if (this.z1 != null) {
            this.i1.getEditText().setText(this.z1);
            this.z1 = null;
        }
        frameLayout.addView(this.i1, o6f.d(-1, 58.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.i1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ft7
            public final /* synthetic */ jt7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b3 = b;
                jt7 jt7Var = this.b;
                switch (b3) {
                    case 0:
                        if (i3 == 5) {
                            jt7Var.D1.requestFocus();
                            it7 it7Var = jt7Var.D1;
                            it7Var.setSelection(it7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            jt7Var.j1.requestFocus();
                            jt7Var.j1.getEditText().setSelection(jt7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            jt7Var.D1.requestFocus();
                            it7 it7Var2 = jt7Var.D1;
                            it7Var2.setSelection(it7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            jt7Var.F1.requestFocus();
                            it7 it7Var3 = jt7Var.F1;
                            it7Var3.setSelection(it7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            jt7Var.O1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        m48 m48Var2 = new m48(context2);
        this.j1 = m48Var2;
        m48Var2.setBackground(null);
        this.j1.getEditText().setInputType(49152);
        this.j1.getEditText().setImeOptions(5);
        this.j1.setHint(wi6.M0(2131748701, null));
        if (this.A1 != null) {
            this.j1.getEditText().setText(this.A1);
            this.A1 = null;
        }
        frameLayout.addView(this.j1, o6f.d(-1, 58.0f, 51, 0.0f, 68.0f, 0.0f, 0.0f));
        final byte b3 = 2;
        this.j1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ft7
            public final /* synthetic */ jt7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b32 = b3;
                jt7 jt7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i3 == 5) {
                            jt7Var.D1.requestFocus();
                            it7 it7Var = jt7Var.D1;
                            it7Var.setSelection(it7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            jt7Var.j1.requestFocus();
                            jt7Var.j1.getEditText().setSelection(jt7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            jt7Var.D1.requestFocus();
                            it7 it7Var2 = jt7Var.D1;
                            it7Var2.setSelection(it7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            jt7Var.F1.requestFocus();
                            it7 it7Var3 = jt7Var.F1;
                            it7Var3.setSelection(it7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            jt7Var.O1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        n48 n48Var = new n48(context2, null);
        this.o1 = n48Var;
        n48Var.addView(linearLayout2, o6f.d(-1, -2.0f, 16, 4.0f, 8.0f, 16.0f, 8.0f));
        this.o1.setText(wi6.M0(2131746883, null));
        this.h1.addView(this.o1, o6f.k(0.0f, 12.0f, 0.0f, 6.0f, -1, 58));
        ud6 ud6Var = new ud6(context2, null);
        this.p1 = ud6Var;
        ud6Var.setTextSize(1, 12.0f);
        r1c.X(this.p1, p0c.s6, this.H0);
        r1c.G(this.p1, p0c.Rc, this.H0);
        this.h1.addView(this.p1, o6f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context2);
        jy0 jy0Var = new jy0(context2, (byte) 5);
        this.L1 = jy0Var;
        jy0Var.setTextSize(1, 16.0f);
        this.L1.setFocusable(false);
        this.L1.setGravity(17);
        final byte b4 = 2;
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: et7
            public final /* synthetic */ jt7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                jt7 jt7Var = this.b;
                switch (b5) {
                    case 0:
                        jt7Var.dismiss();
                        wb1.j0(LaunchActivity.L1, 1, new pr4(jt7Var, (byte) 20));
                        break;
                    case 1:
                        e eVar2 = jt7Var.B1;
                        if (!jt7Var.w1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (jt7Var.i1.getEditText().length() != 0) {
                                if (jt7Var.D1.length() != 0) {
                                    if (jt7Var.F1.length() != 0) {
                                        if (!jt7Var.H1.a.q) {
                                            jt7Var.z0();
                                            break;
                                        } else {
                                            iaf.c(R.raw.permission_request_contacts, 2131746900, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new qc7(jt7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        bm.D3(jt7Var.F1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    bm.D3(jt7Var.D1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                bm.D3(jt7Var.i1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        y03 y03Var = new y03(null, true);
                        y03Var.r = new en4(jt7Var, (byte) 17);
                        jt7Var.B1.showAsSheet(y03Var);
                        break;
                    default:
                        jt7Var.H1.a(!r5.a.q, true);
                        jt7Var.F0(true);
                        break;
                }
            }
        });
        int M = bm.M(6.0f);
        int i3 = p0c.c6;
        int v0 = p0c.v0(null, i3, false);
        tx9 h0 = p0c.h0(M, M, M, M, 0, v0, v0);
        n1c M2 = r1c.M(i3);
        frameLayout2.setBackground(h0);
        r1c.j(frameLayout2, h0, null, M2, null);
        frameLayout2.addView(this.L1, o6f.e(-1, -2, 16));
        linearLayout2.addView(frameLayout2, o6f.o(42, -1));
        TextView textView = new TextView(context2);
        this.P1 = textView;
        textView.setText("+");
        this.P1.setTextSize(1, 16.0f);
        this.P1.setFocusable(false);
        linearLayout2.addView(this.P1, o6f.o(-2, -2));
        it7 it7Var = new it7(this, context2, b2);
        this.D1 = it7Var;
        int i4 = p0c.A6;
        r1c.X(it7Var, i4, null);
        this.D1.setInputType(3);
        this.D1.setCursorSize(bm.M(20.0f));
        this.D1.setCursorWidth(1.5f);
        this.D1.setPadding(bm.M(10.0f), 0, 0, 0);
        this.D1.setTextSize(1, 16.0f);
        this.D1.setMaxLines(1);
        this.D1.setGravity(19);
        this.D1.setImeOptions(268435461);
        this.D1.setBackground(null);
        this.D1.setContentDescription(wi6.M0(2131748409, null));
        linearLayout2.addView(this.D1, o6f.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        this.D1.addTextChangedListener(new fn6(this, c2));
        final byte b5 = 3;
        this.D1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ft7
            public final /* synthetic */ jt7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b32 = b5;
                jt7 jt7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            jt7Var.D1.requestFocus();
                            it7 it7Var2 = jt7Var.D1;
                            it7Var2.setSelection(it7Var2.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            jt7Var.j1.requestFocus();
                            jt7Var.j1.getEditText().setSelection(jt7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            jt7Var.D1.requestFocus();
                            it7 it7Var22 = jt7Var.D1;
                            it7Var22.setSelection(it7Var22.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            jt7Var.F1.requestFocus();
                            it7 it7Var3 = jt7Var.F1;
                            it7Var3.setSelection(it7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            jt7Var.O1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.E1 = new View(context2);
        LinearLayout.LayoutParams k = o6f.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, bm.M(0.5f));
        linearLayout2.addView(this.E1, k);
        it7 it7Var2 = new it7(this, context2, b);
        this.F1 = it7Var2;
        r1c.X(it7Var2, i4, null);
        this.F1.setInputType(3);
        this.F1.setPadding(0, 0, 0, 0);
        this.F1.setCursorSize(bm.M(20.0f));
        this.F1.setCursorWidth(1.5f);
        this.F1.setTextSize(1, 16.0f);
        this.F1.setMaxLines(1);
        this.F1.setGravity(19);
        this.F1.setImeOptions(268435461);
        this.F1.setBackground(null);
        this.F1.setContentDescription(wi6.M0(2131746883, null));
        linearLayout2.addView(this.F1, o6f.o(-1, 36));
        this.F1.addTextChangedListener(new km2(this, (byte) 2));
        this.F1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ft7
            public final /* synthetic */ jt7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b32 = c;
                jt7 jt7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            jt7Var.D1.requestFocus();
                            it7 it7Var22 = jt7Var.D1;
                            it7Var22.setSelection(it7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            jt7Var.j1.requestFocus();
                            jt7Var.j1.getEditText().setSelection(jt7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            jt7Var.D1.requestFocus();
                            it7 it7Var222 = jt7Var.D1;
                            it7Var222.setSelection(it7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            jt7Var.F1.requestFocus();
                            it7 it7Var3 = jt7Var.F1;
                            it7Var3.setSelection(it7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            jt7Var.O1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        ImageView imageView = new ImageView(context2);
        this.G1 = imageView;
        imageView.setScaleX(0.5f);
        this.G1.setScaleY(0.5f);
        this.G1.setAlpha(0.0f);
        this.o1.addView(this.G1, o6f.d(24, 24.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        yi2 yi2Var = new yi2(21, this.H0, context2);
        this.H1 = yi2Var;
        yi2Var.b(p0c.b7, p0c.d7, p0c.e7);
        this.H1.setDrawUnchecked(true);
        this.H1.a(false, false);
        this.H1.setDrawBackgroundAsArc(10);
        TextView textView2 = new TextView(context2);
        this.I1 = textView2;
        r1c.X(textView2, i4, this.H0);
        this.I1.setTextSize(1, 14.0f);
        this.I1.setText(wi6.M0(2131754438, null));
        LinearLayout linearLayout3 = new LinearLayout(context2);
        this.J1 = linearLayout3;
        linearLayout3.setOrientation(0);
        this.J1.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        this.J1.addView(this.H1, o6f.t(21, 21, 16, 0, 0, 9, 0));
        this.J1.addView(this.I1, o6f.r(-2, -2, 16));
        final byte b6 = 3;
        this.J1.setOnClickListener(new View.OnClickListener(this) { // from class: et7
            public final /* synthetic */ jt7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b6;
                jt7 jt7Var = this.b;
                switch (b52) {
                    case 0:
                        jt7Var.dismiss();
                        wb1.j0(LaunchActivity.L1, 1, new pr4(jt7Var, (byte) 20));
                        break;
                    case 1:
                        e eVar2 = jt7Var.B1;
                        if (!jt7Var.w1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (jt7Var.i1.getEditText().length() != 0) {
                                if (jt7Var.D1.length() != 0) {
                                    if (jt7Var.F1.length() != 0) {
                                        if (!jt7Var.H1.a.q) {
                                            jt7Var.z0();
                                            break;
                                        } else {
                                            iaf.c(R.raw.permission_request_contacts, 2131746900, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new qc7(jt7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        bm.D3(jt7Var.F1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    bm.D3(jt7Var.D1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                bm.D3(jt7Var.i1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        y03 y03Var = new y03(null, true);
                        y03Var.r = new en4(jt7Var, (byte) 17);
                        jt7Var.B1.showAsSheet(y03Var);
                        break;
                    default:
                        jt7Var.H1.a(!r5.a.q, true);
                        jt7Var.F0(true);
                        break;
                }
            }
        });
        this.J1.setTranslationY(bm.M(-21.33f));
        this.J1.setPivotX(0.0f);
        cdf.b(this.J1, 0.0125f, 1.2f);
        r1c.R(this.J1, p0c.W(p0c.u0(i3, this.H0), 6, 6), null, r1c.M(i3), this.H0);
        this.h1.addView(this.J1, o6f.k(0.0f, 5.0f, 0.0f, 0.0f, -2, -2));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.k1 = frameLayout3;
        frameLayout3.setTranslationY(bm.M(-10.665f));
        this.h1.addView(this.k1, o6f.k(0.0f, 6.0f, 0.0f, -6.0f, -1, -2));
        View view = new View(context2);
        this.l1 = view;
        r1c.h(p0c.X6, this.H0, view);
        this.k1.addView(this.l1, o6f.d(-1, 1.0f / bm.p, 48, 0.0f, 6.0f, 0.0f, 0.0f));
        l61 l61Var = new l61(this.H0, context2, false);
        this.m1 = l61Var;
        l61Var.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("QR");
        spannableStringBuilder.setSpan(new gp2(R.drawable.header_qr_24, 0), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) wi6.M0(2131754441, null));
        this.m1.i(spannableStringBuilder, false, true);
        this.m1.setOnClickListener(new View.OnClickListener(this) { // from class: et7
            public final /* synthetic */ jt7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b2;
                jt7 jt7Var = this.b;
                switch (b52) {
                    case 0:
                        jt7Var.dismiss();
                        wb1.j0(LaunchActivity.L1, 1, new pr4(jt7Var, (byte) 20));
                        break;
                    case 1:
                        e eVar2 = jt7Var.B1;
                        if (!jt7Var.w1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (jt7Var.i1.getEditText().length() != 0) {
                                if (jt7Var.D1.length() != 0) {
                                    if (jt7Var.F1.length() != 0) {
                                        if (!jt7Var.H1.a.q) {
                                            jt7Var.z0();
                                            break;
                                        } else {
                                            iaf.c(R.raw.permission_request_contacts, 2131746900, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new qc7(jt7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        bm.D3(jt7Var.F1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    bm.D3(jt7Var.D1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                bm.D3(jt7Var.i1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        y03 y03Var = new y03(null, true);
                        y03Var.r = new en4(jt7Var, (byte) 17);
                        jt7Var.B1.showAsSheet(y03Var);
                        break;
                    default:
                        jt7Var.H1.a(!r5.a.q, true);
                        jt7Var.F0(true);
                        break;
                }
            }
        });
        this.k1.addView(this.m1, o6f.d(-1, 48.0f, 48, 0.0f, 12.0f, 0.0f, 0.0f));
        m48 m48Var3 = new m48(context2);
        this.n1 = m48Var3;
        m48Var3.setBackground(null);
        this.n1.getEditText().setInputType(49152);
        this.n1.getEditText().setImeOptions(5);
        this.n1.setHint(wi6.M0(2131746242, null));
        this.k1.addView(this.n1, o6f.d(-1, 58.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        this.n1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ft7
            public final /* synthetic */ jt7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView22, int i32, KeyEvent keyEvent) {
                byte b32 = b2;
                jt7 jt7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            jt7Var.D1.requestFocus();
                            it7 it7Var22 = jt7Var.D1;
                            it7Var22.setSelection(it7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            jt7Var.j1.requestFocus();
                            jt7Var.j1.getEditText().setSelection(jt7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            jt7Var.D1.requestFocus();
                            it7 it7Var222 = jt7Var.D1;
                            it7Var222.setSelection(it7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            jt7Var.F1.requestFocus();
                            it7 it7Var3 = jt7Var.F1;
                            it7Var3.setSelection(it7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            jt7Var.O1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        F0(false);
        HashMap hashMap = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                u03 u03Var2 = new u03();
                u03Var2.a = split[2];
                u03Var2.c = split[0];
                u03Var2.d = split[1];
                this.q1.add(0, u03Var2);
                List list = (List) this.r1.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.r1;
                    String str3 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str3, arrayList);
                    list = arrayList;
                }
                list.add(u03Var2);
                if (split.length > 3) {
                    this.s1.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        Collections.sort(this.q1, Comparator$-CC.comparing(new h10((byte) 15)));
        if (TextUtils.isEmpty(this.x1)) {
            try {
                telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
            if (telephonyManager != null) {
                str = telephonyManager.getSimCountryIso().toUpperCase();
                if (str != null && (str2 = (String) hashMap.get(str)) != null) {
                    i = 0;
                    while (true) {
                        if (i < this.q1.size()) {
                            u03Var = null;
                            break;
                        } else {
                            if (Objects.equals(((u03) this.q1.get(i)).a, str2)) {
                                u03Var = (u03) this.q1.get(i);
                                break;
                            }
                            i++;
                        }
                    }
                    if (u03Var != null) {
                        this.D1.setText(u03Var.c);
                    }
                }
                if (this.D1.length() == 0) {
                    this.F1.setHintText((String) null);
                }
            }
            str = null;
            if (str != null) {
                i = 0;
                while (true) {
                    if (i < this.q1.size()) {
                    }
                    i++;
                }
                if (u03Var != null) {
                }
            }
            if (this.D1.length() == 0) {
            }
        } else {
            TLRPC.User f = this.B1.getUserConfig().f();
            if (this.x1.startsWith("+")) {
                this.D1.setText(this.x1.substring(1));
            } else if (this.y1 || f == null || TextUtils.isEmpty(f.phone)) {
                this.D1.setText(this.x1);
            } else {
                String str4 = f.phone;
                while (true) {
                    if (i2 < 1) {
                        break;
                    }
                    String substring = str4.substring(0, i2);
                    if (((List) this.r1.get(substring)) != null) {
                        this.D1.setText(substring);
                        break;
                    }
                    i2--;
                }
                this.F1.setText(this.x1);
            }
            this.x1 = null;
        }
        this.O1 = new FrameLayout(getContext());
        TextView textView3 = new TextView(context2);
        this.M1 = textView3;
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        this.M1.setGravity(17);
        this.M1.setLines(1);
        this.M1.setSingleLine(true);
        this.M1.setText(wi6.M0(2131751707, null));
        TextView textView4 = this.M1;
        e eVar2 = this.B1;
        int i5 = p0c.Bi;
        textView4.setTextColor(eVar2.getThemedColor(i5));
        this.M1.setTextSize(1, 15.0f);
        this.M1.setTypeface(bm.o());
        cdf.b(this.O1, 0.02f, 1.2f);
        RadialProgressView radialProgressView = new RadialProgressView(context2, null);
        this.N1 = radialProgressView;
        radialProgressView.setSize(bm.M(20.0f));
        this.N1.setProgressColor(this.B1.getThemedColor(i5));
        this.O1.addView(this.M1, o6f.c(-1.0f, -1));
        this.O1.addView(this.N1, o6f.e(40, 40, 17));
        this.h1.addView(this.O1, o6f.t(-1, 48, 0, 0, 8, 0, 4));
        bm.X3(this.M1, true, 1.0f, true, false);
        bm.X3(this.N1, false, 1.0f, true, false);
        this.O1.setBackground(g0c.e(this.B1.getThemedColor(p0c.xi), 24.0f));
        this.O1.setOnClickListener(new View.OnClickListener(this) { // from class: et7
            public final /* synthetic */ jt7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b;
                jt7 jt7Var = this.b;
                switch (b52) {
                    case 0:
                        jt7Var.dismiss();
                        wb1.j0(LaunchActivity.L1, 1, new pr4(jt7Var, (byte) 20));
                        break;
                    case 1:
                        e eVar22 = jt7Var.B1;
                        if (!jt7Var.w1 && eVar22 != null && eVar22.getParentActivity() != null) {
                            if (jt7Var.i1.getEditText().length() != 0) {
                                if (jt7Var.D1.length() != 0) {
                                    if (jt7Var.F1.length() != 0) {
                                        if (!jt7Var.H1.a.q) {
                                            jt7Var.z0();
                                            break;
                                        } else {
                                            iaf.c(R.raw.permission_request_contacts, 2131746900, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new qc7(jt7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        bm.D3(jt7Var.F1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    bm.D3(jt7Var.D1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                bm.D3(jt7Var.i1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        y03 y03Var = new y03(null, true);
                        y03Var.r = new en4(jt7Var, (byte) 17);
                        jt7Var.B1.showAsSheet(y03Var);
                        break;
                    default:
                        jt7Var.H1.a(!r5.a.q, true);
                        jt7Var.F0(true);
                        break;
                }
            }
        });
        r1c.X(this.P1, p0c.A6, null);
        r1c.h(p0c.e6, null, this.E1);
        this.N = scrollView;
        this.O = wi6.M0(2131747938, null);
        this.P = true;
    }

    public static String A0(LaunchActivity launchActivity, TLRPC.User user, String str) {
        HashMap hashMap = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(launchActivity.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                hashMap.put(split[0], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (!str.startsWith("+")) {
            if (user == null || TextUtils.isEmpty(user.phone)) {
                return "+".concat(str);
            }
            String str2 = user.phone;
            for (int i = 4; i >= 1; i--) {
                String substring = str2.substring(0, i);
                if (((String) hashMap.get(substring)) != null) {
                    return ho4.x("+", substring, str);
                }
            }
        }
        return str;
    }

    public final void B0(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        jy0 jy0Var = this.L1;
        if (isEmpty) {
            ViewPropertyAnimator animate = jy0Var.animate();
            a73 a73Var = a73.f;
            animate.setInterpolator(a73Var).translationY(bm.M(30.0f)).setDuration(150L);
            this.P1.animate().setInterpolator(a73Var).translationX(-bm.M(30.0f)).setDuration(150L);
            this.D1.animate().setInterpolator(a73Var).translationX(-bm.M(30.0f)).setDuration(150L);
            return;
        }
        jy0Var.animate().setInterpolator(bm.H).translationY(0.0f).setDuration(350L).start();
        ViewPropertyAnimator animate2 = this.P1.animate();
        a73 a73Var2 = a73.f;
        animate2.setInterpolator(a73Var2).translationX(0.0f).setDuration(150L);
        this.D1.animate().setInterpolator(a73Var2).translationX(0.0f).setDuration(150L);
        this.L1.setText(charSequence);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r8 != (-1)) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(String str, u03 u03Var) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = wi6.E0(u03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0);
        }
        int i2 = 0;
        B0(sy3.m(spannableStringBuilder, this.L1.getPaint().getFontMetricsInt(), false, null, 0));
        this.K1 = -1;
        it7 it7Var = this.F1;
        String replace = it7Var.getText() != null ? it7Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.s1;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.K1 != -1) {
                int selectionStart = it7Var.getSelectionStart();
                int selectionEnd = it7Var.getSelectionEnd();
                it7Var.setHintText((String) null);
                it7Var.setSelection(selectionStart, selectionEnd);
                this.K1 = -1;
                return;
            }
            return;
        }
        List list = (List) hashMap.get(str);
        if (!replace.isEmpty()) {
            i = 0;
            while (i < list.size()) {
                if (replace.startsWith(((String) list.get(i)).replace(" ", "").replace("X", "").replace("0", ""))) {
                    break;
                } else {
                    i++;
                }
            }
        }
        i = -1;
        if (i == -1) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                String str2 = (String) list.get(i3);
                if (str2.startsWith("X") || str2.startsWith("0")) {
                    i = i3;
                    break;
                }
            }
        }
        i2 = i;
        if (this.K1 != i2) {
            String str3 = (String) ((List) hashMap.get(str)).get(i2);
            int selectionStart2 = it7Var.getSelectionStart();
            int selectionEnd2 = it7Var.getSelectionEnd();
            it7Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            it7Var.setSelection(selectionStart2, selectionEnd2);
            this.K1 = i2;
        }
    }

    public final void D0(String str, boolean z) {
        this.x1 = str;
        this.y1 = z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TLRPC.User f = znc.h(this.a).f();
        if (this.x1.startsWith("+")) {
            this.D1.setText(this.x1.substring(1));
        } else if (this.y1 || f == null || TextUtils.isEmpty(f.phone)) {
            this.D1.setText(this.x1);
        } else {
            String str2 = f.phone;
            int i = 4;
            while (true) {
                if (i >= 1) {
                    List list = (List) this.r1.get(str2.substring(0, i));
                    if (list == null || list.size() <= 0) {
                        i--;
                    } else {
                        String str3 = ((u03) list.get(0)).c;
                        this.D1.setText(str3);
                        if (str3.endsWith("0") && this.x1.startsWith("0")) {
                            this.x1 = this.x1.substring(1);
                        }
                    }
                } else {
                    Context context = a.b;
                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                    this.D1.setText(upperCase);
                    if (upperCase.endsWith("0") && this.x1.startsWith("0")) {
                        this.x1 = this.x1.substring(1);
                    }
                }
            }
            this.F1.setText(this.x1);
        }
        this.x1 = null;
    }

    public final void E0(boolean z) {
        ViewPropertyAnimator translationY = this.J1.animate().translationY(z ? -bm.M(21.33f) : 0.0f);
        a73 a73Var = a73.h;
        vu8.u(translationY, a73Var, 420L);
        this.k1.animate().translationY(z ? -bm.M(10.665f) : 0.0f).setInterpolator(a73Var).setDuration(420L).start();
    }

    public final void F0(boolean z) {
        boolean z2 = this.H1.a.q;
        final boolean z3 = !z2;
        l61 l61Var = this.m1;
        if (!z) {
            l61Var.animate().cancel();
            this.m1.setVisibility(!z2 ? 0 : 4);
            this.m1.setAlpha(!z2 ? 1.0f : 0.0f);
            this.l1.animate().cancel();
            this.l1.setVisibility(!z2 ? 0 : 8);
            this.l1.setAlpha(!z2 ? 1.0f : 0.0f);
            this.n1.animate().cancel();
            this.n1.setVisibility(z2 ? 0 : 4);
            this.n1.setAlpha(z2 ? 1.0f : 0.0f);
            return;
        }
        l61Var.setVisibility(0);
        ViewPropertyAnimator alpha = this.m1.animate().alpha(!z2 ? 1.0f : 0.0f);
        a73 a73Var = a73.h;
        final byte b = 0;
        alpha.setInterpolator(a73Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: gt7
            public final /* synthetic */ jt7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z4 = z3;
                jt7 jt7Var = this.b;
                switch (b2) {
                    case 0:
                        if (!z4) {
                            jt7Var.m1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            jt7Var.l1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            jt7Var.n1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.l1.setVisibility(0);
        final byte b2 = 1;
        this.l1.animate().alpha(!z2 ? 1.0f : 0.0f).setInterpolator(a73Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: gt7
            public final /* synthetic */ jt7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z4 = z3;
                jt7 jt7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            jt7Var.m1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            jt7Var.l1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            jt7Var.n1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.n1.setVisibility(0);
        final byte b3 = 2;
        this.n1.animate().alpha(z2 ? 1.0f : 0.0f).setInterpolator(a73Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: gt7
            public final /* synthetic */ jt7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                boolean z4 = z3;
                jt7 jt7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            jt7Var.m1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            jt7Var.l1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            jt7Var.n1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
    }

    public final void G0(String str) {
        if (this.R1 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.R1, true);
            this.R1 = -1;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        ud6 ud6Var = this.p1;
        ImageView imageView = this.G1;
        if (isEmpty) {
            vu8.u(imageView.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f), a73.h, 420L);
            ud6Var.setText("");
            E0(true);
            return;
        }
        vu8.u(imageView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), a73.h, 420L);
        imageView.setImageDrawable(new nk2(bm.M(30.0f), bm.M(3.0f), p0c.u0(p0c.g5, this.H0)));
        ud6Var.setText("");
        E0(true);
        w85 w85Var = new w85((Object) this, (Object) str, (byte) 14);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) yx2.r(this.a).l0.get(mh8.i(str, false));
        if (tL_contact == null) {
            TLMethod_contacts_resolvePhone tLMethod_contacts_resolvePhone = new TLMethod_contacts_resolvePhone();
            tLMethod_contacts_resolvePhone.phone = mh8.i(str, false);
            this.R1 = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_contacts_resolvePhone, new ze7(this, w85Var, (byte) 2));
        } else {
            TLRPC.User Z1 = pk7.u1(this.a).Z1(Long.valueOf(tL_contact.user_id));
            if (Z1 != null) {
                w85Var.a(Z1);
            } else {
                en7.a0(this.a).a.b(new ki7((Object) this, (Object) tL_contact, (Object) w85Var, (byte) 13));
            }
        }
    }

    public final void H0() {
        String replaceAll = (this.D1.getText().toString() + this.F1.getText().toString()).replaceAll("[^\\d]+", "");
        boolean z = false;
        for (int min = Math.min(3, replaceAll.length()); min >= 0; min--) {
            String substring = replaceAll.substring(0, min);
            List list = (List) this.r1.get(substring);
            if (list != null && !list.isEmpty()) {
                List list2 = (List) this.s1.get(substring);
                if (list2 != null && !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (replaceAll.length() - min >= ((String) it.next()).replace(" ", "").length()) {
                            z = true;
                            break;
                        }
                    }
                }
            }
            if (z) {
                break;
            }
        }
        String str = this.Q1;
        if (z) {
            if (TextUtils.equals(str, replaceAll)) {
                return;
            }
            this.Q1 = replaceAll;
            G0(replaceAll);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.Q1 = null;
        G0(null);
    }

    @Override // ry0
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        int i = p0c.A6;
        arrayList.add(new t1c(this.i1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.j1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        int i2 = p0c.e6;
        arrayList.add(new t1c(this.D1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        int i3 = p0c.f6;
        arrayList.add(new t1c(this.D1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c(this.F1, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.B6));
        arrayList.add(new t1c(this.F1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.F1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i3));
        return arrayList;
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        bm.h3(new dt7(this, (byte) 0), 50L);
    }

    @Override // ry0
    public final void l0() {
        int themedColor;
        super.l0();
        try {
            RadialProgressView radialProgressView = this.N1;
            e eVar = this.B1;
            if (radialProgressView != null && eVar != null) {
                radialProgressView.setProgressColor(eVar.getThemedColor(p0c.Bi));
            }
            FrameLayout frameLayout = this.O1;
            if (frameLayout != null && eVar != null && ((themedColor = eVar.getThemedColor(p0c.xi)) != this.S1 || this.T1 != p0c.I.o())) {
                this.T1 = p0c.I.o();
                this.S1 = themedColor;
                p0c.F1(frameLayout.getBackground(), themedColor, false);
                p0c.F1(frameLayout.getBackground(), g0c.b(themedColor), true);
                frameLayout.invalidate();
            }
            ImageView imageView = this.G1;
            if (imageView == null || !(imageView.getDrawable() instanceof nk2)) {
                return;
            }
            ((nk2) imageView.getDrawable()).b(p0c.u0(p0c.g5, this.H0));
            imageView.invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.v1) {
            this.v1 = false;
            return;
        }
        this.t1 = true;
        this.D1.setText(((u03) this.q1.get(i)).c);
        this.t1 = false;
    }

    @Override // ry0, android.app.Dialog
    public final void show() {
        super.show();
        this.i1.getEditText().requestFocus();
        this.i1.getEditText().setSelection(this.i1.getEditText().length());
        bm.h3(new dt7(this, (byte) 1), 50L);
    }

    @Override // ry0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.y7));
        hashSet.add(Integer.valueOf(p0c.x7));
        hashSet.add(Integer.valueOf(p0c.f6));
        hashSet.add(Integer.valueOf(p0c.B6));
    }

    public final void z0() {
        this.w1 = true;
        bm.X3(this.M1, false, 0.5f, true, true);
        bm.X3(this.N1, true, 0.5f, true, true);
        String str = "+" + this.D1.getText().toString() + this.F1.getText().toString();
        String obj = this.i1.getEditText().getText().toString();
        String obj2 = this.j1.getEditText().getText().toString();
        m48 m48Var = this.n1;
        String obj3 = m48Var.getVisibility() == 0 ? m48Var.getEditText().getText().toString() : "";
        TLMethod_contacts_importContacts tLMethod_contacts_importContacts = new TLMethod_contacts_importContacts();
        TLRPC.TL_inputPhoneContact tL_inputPhoneContact = new TLRPC.TL_inputPhoneContact();
        tL_inputPhoneContact.first_name = obj;
        tL_inputPhoneContact.last_name = obj2;
        tL_inputPhoneContact.phone = str;
        if (!TextUtils.isEmpty(obj3)) {
            tL_inputPhoneContact.flags |= 1;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            tL_inputPhoneContact.note = tL_textWithEntities;
            tL_textWithEntities.text = obj3;
        }
        tLMethod_contacts_importContacts.contacts.add(tL_inputPhoneContact);
        ConnectionsManager.getInstance(this.a).bindRequestToGuid(ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_contacts_importContacts, new jd5(this, tL_inputPhoneContact, tLMethod_contacts_importContacts, (byte) 26), 2), this.C1);
        if (this.H1.a.q) {
            Context context = getContext();
            ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
            ContentProviderOperation.Builder newInsert = ContentProviderOperation.newInsert(ContactsContract.RawContacts.CONTENT_URI);
            newInsert.withValue("account_type", null);
            newInsert.withValue("account_name", null);
            arrayList.add(newInsert.build());
            Uri uri = ContactsContract.Data.CONTENT_URI;
            ContentProviderOperation.Builder withValue = ContentProviderOperation.newInsert(uri).withValueBackReference("raw_contact_id", 0).withValue("mimetype", "vnd.android.cursor.item/name");
            if (!TextUtils.isEmpty(obj)) {
                withValue = withValue.withValue("data2", obj);
            }
            if (!TextUtils.isEmpty(obj2)) {
                withValue = withValue.withValue("data2", obj2);
            }
            arrayList.add(withValue.build());
            if (!str.isEmpty()) {
                arrayList.add(ContentProviderOperation.newInsert(uri).withValueBackReference("raw_contact_id", 0).withValue("mimetype", "vnd.android.cursor.item/phone_v2").withValue("data1", str).withValue("data2", 2).build());
            }
            try {
                context.getContentResolver().applyBatch("com.android.contacts", arrayList);
            } catch (OperationApplicationException | RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
