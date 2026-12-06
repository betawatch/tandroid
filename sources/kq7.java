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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kq7 extends qy0 implements AdapterView.OnItemSelectedListener {
    public String A1;
    public final e B1;
    public final int C1;
    public final jq7 D1;
    public final View E1;
    public final jq7 F1;
    public final ImageView G1;
    public final ii2 H1;
    public final TextView I1;
    public final LinearLayout J1;
    public int K1;
    public final iy0 L1;
    public final TextView M1;
    public final RadialProgressView N1;
    public final FrameLayout O1;
    public final TextView P1;
    public String Q1;
    public int R1;
    public int S1;
    public boolean T1;
    public final LinearLayout h1;
    public final w08 i1;
    public final w08 j1;
    public final FrameLayout k1;
    public final View l1;
    public final g61 m1;
    public final w08 n1;
    public final x08 o1;
    public final db6 p1;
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
    /* JADX WARN: Removed duplicated region for block: B:57:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0691 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x06a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kq7(e eVar, Context context) {
        super(context, true);
        String str;
        String str2;
        int i;
        i03 i03Var;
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
        new yy2(context2, 1).setVisibility(4);
        ScrollView scrollView = new ScrollView(context2);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.h1 = linearLayout;
        final byte b2 = 0;
        linearLayout.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        this.h1.setOrientation(1);
        scrollView.addView(this.h1, n0f.x(-1, -2, 51));
        this.h1.setOnTouchListener(new i12((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context2);
        this.h1.addView(frameLayout, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        w08 w08Var = new w08(context2);
        this.i1 = w08Var;
        w08Var.getEditText().setInputType(49152);
        this.i1.getEditText().setImeOptions(5);
        this.i1.setHint(fg6.M0(2131750647, null));
        if (this.z1 != null) {
            this.i1.getEditText().setText(this.z1);
            this.z1 = null;
        }
        frameLayout.addView(this.i1, n0f.d(-1, 58.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.i1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: gq7
            public final /* synthetic */ kq7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b3 = b;
                kq7 kq7Var = this.b;
                switch (b3) {
                    case 0:
                        if (i3 == 5) {
                            kq7Var.D1.requestFocus();
                            jq7 jq7Var = kq7Var.D1;
                            jq7Var.setSelection(jq7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            kq7Var.j1.requestFocus();
                            kq7Var.j1.getEditText().setSelection(kq7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            kq7Var.D1.requestFocus();
                            jq7 jq7Var2 = kq7Var.D1;
                            jq7Var2.setSelection(jq7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            kq7Var.F1.requestFocus();
                            jq7 jq7Var3 = kq7Var.F1;
                            jq7Var3.setSelection(jq7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            kq7Var.O1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        w08 w08Var2 = new w08(context2);
        this.j1 = w08Var2;
        w08Var2.setBackground(null);
        this.j1.getEditText().setInputType(49152);
        this.j1.getEditText().setImeOptions(5);
        this.j1.setHint(fg6.M0(2131748776, null));
        if (this.A1 != null) {
            this.j1.getEditText().setText(this.A1);
            this.A1 = null;
        }
        frameLayout.addView(this.j1, n0f.d(-1, 58.0f, 51, 0.0f, 68.0f, 0.0f, 0.0f));
        final byte b3 = 2;
        this.j1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: gq7
            public final /* synthetic */ kq7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b32 = b3;
                kq7 kq7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i3 == 5) {
                            kq7Var.D1.requestFocus();
                            jq7 jq7Var = kq7Var.D1;
                            jq7Var.setSelection(jq7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            kq7Var.j1.requestFocus();
                            kq7Var.j1.getEditText().setSelection(kq7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            kq7Var.D1.requestFocus();
                            jq7 jq7Var2 = kq7Var.D1;
                            jq7Var2.setSelection(jq7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            kq7Var.F1.requestFocus();
                            jq7 jq7Var3 = kq7Var.F1;
                            jq7Var3.setSelection(jq7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            kq7Var.O1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        x08 x08Var = new x08(context2, null);
        this.o1 = x08Var;
        x08Var.addView(linearLayout2, n0f.d(-1, -2.0f, 16, 4.0f, 8.0f, 16.0f, 8.0f));
        this.o1.setText(fg6.M0(2131746965, null));
        this.h1.addView(this.o1, n0f.k(0.0f, 12.0f, 0.0f, 6.0f, -1, 58));
        db6 db6Var = new db6(context2, null);
        this.p1 = db6Var;
        db6Var.setTextSize(1, 12.0f);
        qwb.X(this.p1, svb.y6, this.H0);
        qwb.G(this.p1, svb.Xc, this.H0);
        this.h1.addView(this.p1, n0f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context2);
        iy0 iy0Var = new iy0(context2, (byte) 5);
        this.L1 = iy0Var;
        iy0Var.setTextSize(1, 16.0f);
        this.L1.setFocusable(false);
        this.L1.setGravity(17);
        final byte b4 = 2;
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: fq7
            public final /* synthetic */ kq7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                kq7 kq7Var = this.b;
                switch (b5) {
                    case 0:
                        kq7Var.dismiss();
                        rb1.j0(LaunchActivity.H1, 1, new kt4(kq7Var, (byte) 18));
                        break;
                    case 1:
                        e eVar2 = kq7Var.B1;
                        if (!kq7Var.w1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (kq7Var.i1.getEditText().length() != 0) {
                                if (kq7Var.D1.length() != 0) {
                                    if (kq7Var.F1.length() != 0) {
                                        if (!kq7Var.H1.a.q) {
                                            kq7Var.y0();
                                            break;
                                        } else {
                                            h4f.c(R.raw.permission_request_contacts, 2131746982, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new cn7(kq7Var, (byte) 3));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        ul.B3(kq7Var.F1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    ul.B3(kq7Var.D1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                ul.B3(kq7Var.i1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        m03 m03Var = new m03(null, true);
                        m03Var.r = new ad3(kq7Var, (byte) 25);
                        kq7Var.B1.showAsSheet(m03Var);
                        break;
                    default:
                        kq7Var.H1.a(!r5.a.q, true);
                        kq7Var.E0(true);
                        break;
                }
            }
        });
        int M = ul.M(6.0f);
        int i3 = svb.i6;
        int x0 = svb.x0(null, i3, false);
        kg0 i0 = svb.i0(M, M, M, M, 0, x0, x0);
        mwb M2 = qwb.M(i3);
        frameLayout2.setBackground(i0);
        qwb.j(frameLayout2, i0, null, M2, null);
        frameLayout2.addView(this.L1, n0f.e(-1, -2, 16));
        linearLayout2.addView(frameLayout2, n0f.o(42, -1));
        TextView textView = new TextView(context2);
        this.P1 = textView;
        textView.setText("+");
        this.P1.setTextSize(1, 16.0f);
        this.P1.setFocusable(false);
        linearLayout2.addView(this.P1, n0f.o(-2, -2));
        jq7 jq7Var = new jq7(this, context2, b2);
        this.D1 = jq7Var;
        int i4 = svb.G6;
        qwb.X(jq7Var, i4, null);
        this.D1.setInputType(3);
        this.D1.setCursorSize(ul.M(20.0f));
        this.D1.setCursorWidth(1.5f);
        this.D1.setPadding(ul.M(10.0f), 0, 0, 0);
        this.D1.setTextSize(1, 16.0f);
        this.D1.setMaxLines(1);
        this.D1.setGravity(19);
        this.D1.setImeOptions(268435461);
        this.D1.setBackground(null);
        this.D1.setContentDescription(fg6.M0(2131748484, null));
        linearLayout2.addView(this.D1, n0f.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        this.D1.addTextChangedListener(new fm6(this, (byte) 2));
        final byte b5 = 3;
        this.D1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: gq7
            public final /* synthetic */ kq7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b32 = b5;
                kq7 kq7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            kq7Var.D1.requestFocus();
                            jq7 jq7Var2 = kq7Var.D1;
                            jq7Var2.setSelection(jq7Var2.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            kq7Var.j1.requestFocus();
                            kq7Var.j1.getEditText().setSelection(kq7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            kq7Var.D1.requestFocus();
                            jq7 jq7Var22 = kq7Var.D1;
                            jq7Var22.setSelection(jq7Var22.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            kq7Var.F1.requestFocus();
                            jq7 jq7Var3 = kq7Var.F1;
                            jq7Var3.setSelection(jq7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            kq7Var.O1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.E1 = new View(context2);
        LinearLayout.LayoutParams k = n0f.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, ul.M(0.5f));
        linearLayout2.addView(this.E1, k);
        jq7 jq7Var2 = new jq7(this, context2, b);
        this.F1 = jq7Var2;
        qwb.X(jq7Var2, i4, null);
        this.F1.setInputType(3);
        this.F1.setPadding(0, 0, 0, 0);
        this.F1.setCursorSize(ul.M(20.0f));
        this.F1.setCursorWidth(1.5f);
        this.F1.setTextSize(1, 16.0f);
        this.F1.setMaxLines(1);
        this.F1.setGravity(19);
        this.F1.setImeOptions(268435461);
        this.F1.setBackground(null);
        this.F1.setContentDescription(fg6.M0(2131746965, null));
        linearLayout2.addView(this.F1, n0f.o(-1, 36));
        this.F1.addTextChangedListener(new ul2(this, (byte) 2));
        this.F1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: gq7
            public final /* synthetic */ kq7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b32 = c;
                kq7 kq7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            kq7Var.D1.requestFocus();
                            jq7 jq7Var22 = kq7Var.D1;
                            jq7Var22.setSelection(jq7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            kq7Var.j1.requestFocus();
                            kq7Var.j1.getEditText().setSelection(kq7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            kq7Var.D1.requestFocus();
                            jq7 jq7Var222 = kq7Var.D1;
                            jq7Var222.setSelection(jq7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            kq7Var.F1.requestFocus();
                            jq7 jq7Var3 = kq7Var.F1;
                            jq7Var3.setSelection(jq7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            kq7Var.O1.callOnClick();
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
        this.o1.addView(this.G1, n0f.d(24, 24.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        ii2 ii2Var = new ii2(21, this.H0, context2);
        this.H1 = ii2Var;
        ii2Var.b(svb.h7, svb.j7, svb.k7);
        this.H1.setDrawUnchecked(true);
        this.H1.a(false, false);
        this.H1.setDrawBackgroundAsArc(10);
        TextView textView2 = new TextView(context2);
        this.I1 = textView2;
        qwb.X(textView2, i4, this.H0);
        this.I1.setTextSize(1, 14.0f);
        this.I1.setText(fg6.M0(2131754438, null));
        LinearLayout linearLayout3 = new LinearLayout(context2);
        this.J1 = linearLayout3;
        linearLayout3.setOrientation(0);
        this.J1.setPadding(ul.M(12.0f), ul.M(8.0f), ul.M(12.0f), ul.M(8.0f));
        this.J1.addView(this.H1, n0f.t(21, 21, 16, 0, 0, 9, 0));
        this.J1.addView(this.I1, n0f.r(-2, -2, 16));
        final byte b6 = 3;
        this.J1.setOnClickListener(new View.OnClickListener(this) { // from class: fq7
            public final /* synthetic */ kq7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b6;
                kq7 kq7Var = this.b;
                switch (b52) {
                    case 0:
                        kq7Var.dismiss();
                        rb1.j0(LaunchActivity.H1, 1, new kt4(kq7Var, (byte) 18));
                        break;
                    case 1:
                        e eVar2 = kq7Var.B1;
                        if (!kq7Var.w1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (kq7Var.i1.getEditText().length() != 0) {
                                if (kq7Var.D1.length() != 0) {
                                    if (kq7Var.F1.length() != 0) {
                                        if (!kq7Var.H1.a.q) {
                                            kq7Var.y0();
                                            break;
                                        } else {
                                            h4f.c(R.raw.permission_request_contacts, 2131746982, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new cn7(kq7Var, (byte) 3));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        ul.B3(kq7Var.F1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    ul.B3(kq7Var.D1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                ul.B3(kq7Var.i1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        m03 m03Var = new m03(null, true);
                        m03Var.r = new ad3(kq7Var, (byte) 25);
                        kq7Var.B1.showAsSheet(m03Var);
                        break;
                    default:
                        kq7Var.H1.a(!r5.a.q, true);
                        kq7Var.E0(true);
                        break;
                }
            }
        });
        this.J1.setTranslationY(ul.M(-21.33f));
        this.J1.setPivotX(0.0f);
        b7f.b(this.J1, 0.0125f, 1.2f);
        qwb.R(this.J1, svb.Y(svb.w0(i3, this.H0), 6, 6), null, qwb.M(i3), this.H0);
        this.h1.addView(this.J1, n0f.k(0.0f, 5.0f, 0.0f, 0.0f, -2, -2));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.k1 = frameLayout3;
        frameLayout3.setTranslationY(ul.M(-10.665f));
        this.h1.addView(this.k1, n0f.k(0.0f, 6.0f, 0.0f, -6.0f, -1, -2));
        View view = new View(context2);
        this.l1 = view;
        qwb.h(svb.d7, this.H0, view);
        this.k1.addView(this.l1, n0f.d(-1, 1.0f / ul.p, 48, 0.0f, 6.0f, 0.0f, 0.0f));
        g61 g61Var = new g61(this.H0, context2, false);
        this.m1 = g61Var;
        g61Var.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("QR");
        spannableStringBuilder.setSpan(new ro2(R.drawable.header_qr_24, 0), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) fg6.M0(2131754441, null));
        this.m1.i(spannableStringBuilder, false, true);
        this.m1.setOnClickListener(new View.OnClickListener(this) { // from class: fq7
            public final /* synthetic */ kq7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b2;
                kq7 kq7Var = this.b;
                switch (b52) {
                    case 0:
                        kq7Var.dismiss();
                        rb1.j0(LaunchActivity.H1, 1, new kt4(kq7Var, (byte) 18));
                        break;
                    case 1:
                        e eVar2 = kq7Var.B1;
                        if (!kq7Var.w1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (kq7Var.i1.getEditText().length() != 0) {
                                if (kq7Var.D1.length() != 0) {
                                    if (kq7Var.F1.length() != 0) {
                                        if (!kq7Var.H1.a.q) {
                                            kq7Var.y0();
                                            break;
                                        } else {
                                            h4f.c(R.raw.permission_request_contacts, 2131746982, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new cn7(kq7Var, (byte) 3));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        ul.B3(kq7Var.F1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    ul.B3(kq7Var.D1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                ul.B3(kq7Var.i1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        m03 m03Var = new m03(null, true);
                        m03Var.r = new ad3(kq7Var, (byte) 25);
                        kq7Var.B1.showAsSheet(m03Var);
                        break;
                    default:
                        kq7Var.H1.a(!r5.a.q, true);
                        kq7Var.E0(true);
                        break;
                }
            }
        });
        this.k1.addView(this.m1, n0f.d(-1, 48.0f, 48, 0.0f, 12.0f, 0.0f, 0.0f));
        w08 w08Var3 = new w08(context2);
        this.n1 = w08Var3;
        w08Var3.setBackground(null);
        this.n1.getEditText().setInputType(49152);
        this.n1.getEditText().setImeOptions(5);
        this.n1.setHint(fg6.M0(2131746325, null));
        this.k1.addView(this.n1, n0f.d(-1, 58.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        this.n1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: gq7
            public final /* synthetic */ kq7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView22, int i32, KeyEvent keyEvent) {
                byte b32 = b2;
                kq7 kq7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            kq7Var.D1.requestFocus();
                            jq7 jq7Var22 = kq7Var.D1;
                            jq7Var22.setSelection(jq7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            kq7Var.j1.requestFocus();
                            kq7Var.j1.getEditText().setSelection(kq7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            kq7Var.D1.requestFocus();
                            jq7 jq7Var222 = kq7Var.D1;
                            jq7Var222.setSelection(jq7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            kq7Var.F1.requestFocus();
                            jq7 jq7Var3 = kq7Var.F1;
                            jq7Var3.setSelection(jq7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            kq7Var.O1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        E0(false);
        HashMap hashMap = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                i03 i03Var2 = new i03();
                i03Var2.a = split[2];
                i03Var2.c = split[0];
                i03Var2.d = split[1];
                this.q1.add(0, i03Var2);
                List list = (List) this.r1.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.r1;
                    String str3 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str3, arrayList);
                    list = arrayList;
                }
                list.add(i03Var2);
                if (split.length > 3) {
                    this.s1.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            if4.g(e, true);
        }
        Collections.sort(this.q1, Comparator$-CC.comparing(new c10((byte) 15)));
        if (TextUtils.isEmpty(this.x1)) {
            try {
                telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            } catch (Exception e2) {
                if4.g(e2, true);
            }
            if (telephonyManager != null) {
                str = telephonyManager.getSimCountryIso().toUpperCase();
                if (str != null && (str2 = (String) hashMap.get(str)) != null) {
                    i = 0;
                    while (true) {
                        if (i < this.q1.size()) {
                            i03Var = null;
                            break;
                        } else {
                            if (Objects.equals(((i03) this.q1.get(i)).a, str2)) {
                                i03Var = (i03) this.q1.get(i);
                                break;
                            }
                            i++;
                        }
                    }
                    if (i03Var != null) {
                        this.D1.setText(i03Var.c);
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
                if (i03Var != null) {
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
        this.M1.setText(fg6.M0(2131751709, null));
        TextView textView4 = this.M1;
        e eVar2 = this.B1;
        int i5 = svb.Hi;
        textView4.setTextColor(eVar2.getThemedColor(i5));
        this.M1.setTextSize(1, 15.0f);
        this.M1.setTypeface(ul.o());
        b7f.b(this.O1, 0.02f, 1.2f);
        RadialProgressView radialProgressView = new RadialProgressView(context2, null);
        this.N1 = radialProgressView;
        radialProgressView.setSize(ul.M(20.0f));
        this.N1.setProgressColor(this.B1.getThemedColor(i5));
        this.O1.addView(this.M1, n0f.c(-1.0f, -1));
        this.O1.addView(this.N1, n0f.e(40, 40, 17));
        this.h1.addView(this.O1, n0f.t(-1, 48, 0, 0, 8, 0, 4));
        ul.V3(this.M1, true, 1.0f, true, false);
        ul.V3(this.N1, false, 1.0f, true, false);
        this.O1.setBackground(jvb.e(this.B1.getThemedColor(svb.Di), 24.0f));
        this.O1.setOnClickListener(new View.OnClickListener(this) { // from class: fq7
            public final /* synthetic */ kq7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b;
                kq7 kq7Var = this.b;
                switch (b52) {
                    case 0:
                        kq7Var.dismiss();
                        rb1.j0(LaunchActivity.H1, 1, new kt4(kq7Var, (byte) 18));
                        break;
                    case 1:
                        e eVar22 = kq7Var.B1;
                        if (!kq7Var.w1 && eVar22 != null && eVar22.getParentActivity() != null) {
                            if (kq7Var.i1.getEditText().length() != 0) {
                                if (kq7Var.D1.length() != 0) {
                                    if (kq7Var.F1.length() != 0) {
                                        if (!kq7Var.H1.a.q) {
                                            kq7Var.y0();
                                            break;
                                        } else {
                                            h4f.c(R.raw.permission_request_contacts, 2131746982, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new cn7(kq7Var, (byte) 3));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        ul.B3(kq7Var.F1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    ul.B3(kq7Var.D1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                ul.B3(kq7Var.i1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        m03 m03Var = new m03(null, true);
                        m03Var.r = new ad3(kq7Var, (byte) 25);
                        kq7Var.B1.showAsSheet(m03Var);
                        break;
                    default:
                        kq7Var.H1.a(!r5.a.q, true);
                        kq7Var.E0(true);
                        break;
                }
            }
        });
        qwb.X(this.P1, svb.G6, null);
        qwb.h(svb.k6, null, this.E1);
        this.N = scrollView;
        this.O = fg6.M0(2131748020, null);
        this.P = true;
    }

    public static String z0(LaunchActivity launchActivity, TLRPC.User user, String str) {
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
            if4.g(e, true);
        }
        if (!str.startsWith("+")) {
            if (user == null || TextUtils.isEmpty(user.phone)) {
                return "+".concat(str);
            }
            String str2 = user.phone;
            for (int i = 4; i >= 1; i--) {
                String substring = str2.substring(0, i);
                if (((String) hashMap.get(substring)) != null) {
                    return xg4.y("+", substring, str);
                }
            }
        }
        return str;
    }

    public final void A0(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        iy0 iy0Var = this.L1;
        if (isEmpty) {
            ViewPropertyAnimator animate = iy0Var.animate();
            n63 n63Var = n63.f;
            animate.setInterpolator(n63Var).translationY(ul.M(30.0f)).setDuration(150L);
            this.P1.animate().setInterpolator(n63Var).translationX(-ul.M(30.0f)).setDuration(150L);
            this.D1.animate().setInterpolator(n63Var).translationX(-ul.M(30.0f)).setDuration(150L);
            return;
        }
        iy0Var.animate().setInterpolator(ul.H).translationY(0.0f).setDuration(350L).start();
        ViewPropertyAnimator animate2 = this.P1.animate();
        n63 n63Var2 = n63.f;
        animate2.setInterpolator(n63Var2).translationX(0.0f).setDuration(150L);
        this.D1.animate().setInterpolator(n63Var2).translationX(0.0f).setDuration(150L);
        this.L1.setText(charSequence);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r8 != (-1)) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0(String str, i03 i03Var) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = fg6.E0(i03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0);
        }
        int i2 = 0;
        A0(yx3.m(spannableStringBuilder, this.L1.getPaint().getFontMetricsInt(), false, null, 0));
        this.K1 = -1;
        jq7 jq7Var = this.F1;
        String replace = jq7Var.getText() != null ? jq7Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.s1;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.K1 != -1) {
                int selectionStart = jq7Var.getSelectionStart();
                int selectionEnd = jq7Var.getSelectionEnd();
                jq7Var.setHintText((String) null);
                jq7Var.setSelection(selectionStart, selectionEnd);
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
            int selectionStart2 = jq7Var.getSelectionStart();
            int selectionEnd2 = jq7Var.getSelectionEnd();
            jq7Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            jq7Var.setSelection(selectionStart2, selectionEnd2);
            this.K1 = i2;
        }
    }

    public final void C0(String str, boolean z) {
        this.x1 = str;
        this.y1 = z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TLRPC.User f = uic.h(this.a).f();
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
                        String str3 = ((i03) list.get(0)).c;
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

    public final void D0(boolean z) {
        ViewPropertyAnimator translationY = this.J1.animate().translationY(z ? -ul.M(21.33f) : 0.0f);
        n63 n63Var = n63.h;
        er8.t(translationY, n63Var, 420L);
        this.k1.animate().translationY(z ? -ul.M(10.665f) : 0.0f).setInterpolator(n63Var).setDuration(420L).start();
    }

    public final void E0(boolean z) {
        boolean z2 = this.H1.a.q;
        final boolean z3 = !z2;
        g61 g61Var = this.m1;
        if (!z) {
            g61Var.animate().cancel();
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
        g61Var.setVisibility(0);
        ViewPropertyAnimator alpha = this.m1.animate().alpha(!z2 ? 1.0f : 0.0f);
        n63 n63Var = n63.h;
        final byte b = 0;
        alpha.setInterpolator(n63Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: hq7
            public final /* synthetic */ kq7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z4 = z3;
                kq7 kq7Var = this.b;
                switch (b2) {
                    case 0:
                        if (!z4) {
                            kq7Var.m1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            kq7Var.l1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            kq7Var.n1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.l1.setVisibility(0);
        final byte b2 = 1;
        this.l1.animate().alpha(!z2 ? 1.0f : 0.0f).setInterpolator(n63Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: hq7
            public final /* synthetic */ kq7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z4 = z3;
                kq7 kq7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            kq7Var.m1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            kq7Var.l1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            kq7Var.n1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.n1.setVisibility(0);
        final byte b3 = 2;
        this.n1.animate().alpha(z2 ? 1.0f : 0.0f).setInterpolator(n63Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: hq7
            public final /* synthetic */ kq7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                boolean z4 = z3;
                kq7 kq7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            kq7Var.m1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            kq7Var.l1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            kq7Var.n1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
    }

    public final void F0(String str) {
        if (this.R1 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.R1, true);
            this.R1 = -1;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        db6 db6Var = this.p1;
        ImageView imageView = this.G1;
        if (isEmpty) {
            er8.t(imageView.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f), n63.h, 420L);
            db6Var.setText("");
            D0(true);
            return;
        }
        er8.t(imageView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), n63.h, 420L);
        imageView.setImageDrawable(new xj2(ul.M(30.0f), ul.M(3.0f), svb.w0(svb.m5, this.H0)));
        db6Var.setText("");
        D0(true);
        j75 j75Var = new j75(this, str, (byte) 11);
        byte b = 0;
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) nx2.r(this.a).l0.get(ud8.i(str, false));
        if (tL_contact == null) {
            TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
            tL_contacts_resolvePhone.phone = ud8.i(str, false);
            this.R1 = ConnectionsManager.getInstance(this.a).sendRequest(tL_contacts_resolvePhone, new iq7(this, j75Var, b));
        } else {
            TLRPC.User X1 = qh7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                j75Var.a(X1);
            } else {
                gk7.a0(this.a).a.b(new ci7((Object) this, (Object) tL_contact, (Object) j75Var, (byte) 9));
            }
        }
    }

    public final void G0() {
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
            F0(replaceAll);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.Q1 = null;
        F0(null);
    }

    @Override // qy0
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        int i = svb.G6;
        arrayList.add(new swb(this.i1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.j1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        int i2 = svb.k6;
        arrayList.add(new swb(this.D1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        int i3 = svb.l6;
        arrayList.add(new swb(this.D1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i3));
        arrayList.add(new swb(this.F1, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.H6));
        arrayList.add(new swb(this.F1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.F1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i3));
        return arrayList;
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        super.dismiss();
        ul.f3(new eq7(this, (byte) 0), 50L);
    }

    @Override // qy0
    public final void l0() {
        int themedColor;
        super.l0();
        try {
            RadialProgressView radialProgressView = this.N1;
            e eVar = this.B1;
            if (radialProgressView != null && eVar != null) {
                radialProgressView.setProgressColor(eVar.getThemedColor(svb.Hi));
            }
            FrameLayout frameLayout = this.O1;
            if (frameLayout != null && eVar != null && ((themedColor = eVar.getThemedColor(svb.Di)) != this.S1 || this.T1 != svb.I.o())) {
                this.T1 = svb.I.o();
                this.S1 = themedColor;
                svb.H1(frameLayout.getBackground(), themedColor, false);
                svb.H1(frameLayout.getBackground(), jvb.b(themedColor), true);
                frameLayout.invalidate();
            }
            ImageView imageView = this.G1;
            if (imageView == null || !(imageView.getDrawable() instanceof xj2)) {
                return;
            }
            ((xj2) imageView.getDrawable()).b(svb.w0(svb.m5, this.H0));
            imageView.invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.v1) {
            this.v1 = false;
            return;
        }
        this.t1 = true;
        this.D1.setText(((i03) this.q1.get(i)).c);
        this.t1 = false;
    }

    @Override // qy0, android.app.Dialog
    public final void show() {
        super.show();
        this.i1.getEditText().requestFocus();
        this.i1.getEditText().setSelection(this.i1.getEditText().length());
        ul.f3(new eq7(this, (byte) 1), 50L);
    }

    @Override // qy0
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.E7));
        hashSet.add(Integer.valueOf(svb.D7));
        hashSet.add(Integer.valueOf(svb.l6));
        hashSet.add(Integer.valueOf(svb.H6));
    }

    public final void y0() {
        this.w1 = true;
        ul.V3(this.M1, false, 0.5f, true, true);
        ul.V3(this.N1, true, 0.5f, true, true);
        String str = "+" + this.D1.getText().toString() + this.F1.getText().toString();
        String obj = this.i1.getEditText().getText().toString();
        String obj2 = this.j1.getEditText().getText().toString();
        w08 w08Var = this.n1;
        String obj3 = w08Var.getVisibility() == 0 ? w08Var.getEditText().getText().toString() : "";
        TLRPC.TL_contacts_importContacts tL_contacts_importContacts = new TLRPC.TL_contacts_importContacts();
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
        tL_contacts_importContacts.contacts.add(tL_inputPhoneContact);
        ConnectionsManager.getInstance(this.a).bindRequestToGuid(ConnectionsManager.getInstance(this.a).sendRequest(tL_contacts_importContacts, new ua5(this, tL_inputPhoneContact, tL_contacts_importContacts, (byte) 23), 2), this.C1);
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
