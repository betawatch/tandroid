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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class eo7 extends nx0 implements AdapterView.OnItemSelectedListener {
    public boolean A1;
    public String B1;
    public boolean C1;
    public String D1;
    public String E1;
    public final e F1;
    public final int G1;
    public final do7 H1;
    public final View I1;
    public final do7 J1;
    public final ImageView K1;
    public final yg2 L1;
    public final TextView M1;
    public final LinearLayout N1;
    public int O1;
    public final fx0 P1;
    public final TextView Q1;
    public final RadialProgressView R1;
    public final FrameLayout S1;
    public final TextView T1;
    public String U1;
    public int V1;
    public int W1;
    public boolean X1;
    public final LinearLayout l1;
    public final mx7 m1;
    public final mx7 n1;
    public final FrameLayout o1;
    public final View p1;
    public final d51 q1;
    public final mx7 r1;
    public final nx7 s1;
    public final v86 t1;
    public final ArrayList u1;
    public final HashMap v1;
    public final HashMap w1;
    public boolean x1;
    public boolean y1;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0691 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x06a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public eo7(e eVar, Context context) {
        super(context, true);
        String str;
        String str2;
        int i;
        ry2 ry2Var;
        TelephonyManager telephonyManager;
        final byte b = 1;
        this.u1 = new ArrayList();
        this.v1 = new HashMap();
        this.w1 = new HashMap();
        this.V1 = -1;
        J();
        this.E = true;
        this.Q0 = true;
        this.G1 = ConnectionsManager.generateClassGuid();
        this.F1 = eVar;
        Context context2 = getContext();
        int i2 = 4;
        final char c = 4;
        new hx2(context2, 1).setVisibility(4);
        ScrollView scrollView = new ScrollView(context2);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.l1 = linearLayout;
        final byte b2 = 0;
        linearLayout.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        this.l1.setOrientation(1);
        scrollView.addView(this.l1, rwe.x(-1, -2, 51));
        this.l1.setOnTouchListener(new e02((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context2);
        this.l1.addView(frameLayout, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        mx7 mx7Var = new mx7(context2);
        this.m1 = mx7Var;
        mx7Var.getEditText().setInputType(49152);
        this.m1.getEditText().setImeOptions(5);
        this.m1.setHint(xd6.M0(2131750646, null));
        if (this.D1 != null) {
            this.m1.getEditText().setText(this.D1);
            this.D1 = null;
        }
        frameLayout.addView(this.m1, rwe.d(-1, 58.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: zn7
            public final /* synthetic */ eo7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b3 = b;
                eo7 eo7Var = this.b;
                switch (b3) {
                    case 0:
                        if (i3 == 5) {
                            eo7Var.H1.requestFocus();
                            do7 do7Var = eo7Var.H1;
                            do7Var.setSelection(do7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            eo7Var.n1.requestFocus();
                            eo7Var.n1.getEditText().setSelection(eo7Var.n1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            eo7Var.H1.requestFocus();
                            do7 do7Var2 = eo7Var.H1;
                            do7Var2.setSelection(do7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            eo7Var.J1.requestFocus();
                            do7 do7Var3 = eo7Var.J1;
                            do7Var3.setSelection(do7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            eo7Var.S1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        mx7 mx7Var2 = new mx7(context2);
        this.n1 = mx7Var2;
        mx7Var2.setBackground(null);
        this.n1.getEditText().setInputType(49152);
        this.n1.getEditText().setImeOptions(5);
        this.n1.setHint(xd6.M0(2131748778, null));
        if (this.E1 != null) {
            this.n1.getEditText().setText(this.E1);
            this.E1 = null;
        }
        frameLayout.addView(this.n1, rwe.d(-1, 58.0f, 51, 0.0f, 68.0f, 0.0f, 0.0f));
        final byte b3 = 2;
        this.n1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: zn7
            public final /* synthetic */ eo7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b32 = b3;
                eo7 eo7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i3 == 5) {
                            eo7Var.H1.requestFocus();
                            do7 do7Var = eo7Var.H1;
                            do7Var.setSelection(do7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            eo7Var.n1.requestFocus();
                            eo7Var.n1.getEditText().setSelection(eo7Var.n1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            eo7Var.H1.requestFocus();
                            do7 do7Var2 = eo7Var.H1;
                            do7Var2.setSelection(do7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            eo7Var.J1.requestFocus();
                            do7 do7Var3 = eo7Var.J1;
                            do7Var3.setSelection(do7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            eo7Var.S1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        nx7 nx7Var = new nx7(context2, null);
        this.s1 = nx7Var;
        nx7Var.addView(linearLayout2, rwe.d(-1, -2.0f, 16, 4.0f, 8.0f, 16.0f, 8.0f));
        this.s1.setText(xd6.M0(2131747009, null));
        this.l1.addView(this.s1, rwe.k(0.0f, 12.0f, 0.0f, 6.0f, -1, 58));
        v86 v86Var = new v86(context2, null);
        this.t1 = v86Var;
        v86Var.setTextSize(1, 12.0f);
        vsb.X(this.t1, xrb.y6, this.J0);
        vsb.G(this.t1, xrb.Xc, this.J0);
        this.l1.addView(this.t1, rwe.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context2);
        fx0 fx0Var = new fx0(context2, (byte) 4);
        this.P1 = fx0Var;
        fx0Var.setTextSize(1, 16.0f);
        this.P1.setFocusable(false);
        this.P1.setGravity(17);
        final byte b4 = 2;
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: yn7
            public final /* synthetic */ eo7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                eo7 eo7Var = this.b;
                switch (b5) {
                    case 0:
                        eo7Var.dismiss();
                        na1.i0(LaunchActivity.H1, 1, new bj4(eo7Var, (byte) 20));
                        break;
                    case 1:
                        e eVar2 = eo7Var.F1;
                        if (!eo7Var.A1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (eo7Var.m1.getEditText().length() != 0) {
                                if (eo7Var.H1.length() != 0) {
                                    if (eo7Var.J1.length() != 0) {
                                        if (!eo7Var.L1.a.q) {
                                            eo7Var.E0();
                                            break;
                                        } else {
                                            e0f.c(R.raw.permission_request_contacts, 2131747026, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new uk7(eo7Var, (byte) 3));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        hl.A3(eo7Var.J1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    hl.A3(eo7Var.H1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                hl.A3(eo7Var.m1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        vy2 vy2Var = new vy2(null, true);
                        vy2Var.r = new zh4(eo7Var, (byte) 19);
                        eo7Var.F1.showAsSheet(vy2Var);
                        break;
                    default:
                        eo7Var.L1.a(!r5.a.q, true);
                        eo7Var.K0(true);
                        break;
                }
            }
        });
        int M = hl.M(6.0f);
        int i3 = xrb.i6;
        int w0 = xrb.w0(null, i3, false);
        hf0 i0 = xrb.i0(M, M, M, M, 0, w0, w0);
        rsb M2 = vsb.M(i3);
        frameLayout2.setBackground(i0);
        vsb.j(frameLayout2, i0, null, M2, null);
        frameLayout2.addView(this.P1, rwe.e(-1, -2, 16));
        linearLayout2.addView(frameLayout2, rwe.o(42, -1));
        TextView textView = new TextView(context2);
        this.T1 = textView;
        textView.setText("+");
        this.T1.setTextSize(1, 16.0f);
        this.T1.setFocusable(false);
        linearLayout2.addView(this.T1, rwe.o(-2, -2));
        do7 do7Var = new do7(this, context2, b2);
        this.H1 = do7Var;
        int i4 = xrb.G6;
        vsb.X(do7Var, i4, null);
        this.H1.setInputType(3);
        this.H1.setCursorSize(hl.M(20.0f));
        this.H1.setCursorWidth(1.5f);
        this.H1.setPadding(hl.M(10.0f), 0, 0, 0);
        this.H1.setTextSize(1, 16.0f);
        this.H1.setMaxLines(1);
        this.H1.setGravity(19);
        this.H1.setImeOptions(268435461);
        this.H1.setBackground(null);
        this.H1.setContentDescription(xd6.M0(2131748486, null));
        linearLayout2.addView(this.H1, rwe.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        this.H1.addTextChangedListener(new xj6(this, (byte) 2));
        final byte b5 = 3;
        this.H1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: zn7
            public final /* synthetic */ eo7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b32 = b5;
                eo7 eo7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            eo7Var.H1.requestFocus();
                            do7 do7Var2 = eo7Var.H1;
                            do7Var2.setSelection(do7Var2.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            eo7Var.n1.requestFocus();
                            eo7Var.n1.getEditText().setSelection(eo7Var.n1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            eo7Var.H1.requestFocus();
                            do7 do7Var22 = eo7Var.H1;
                            do7Var22.setSelection(do7Var22.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            eo7Var.J1.requestFocus();
                            do7 do7Var3 = eo7Var.J1;
                            do7Var3.setSelection(do7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            eo7Var.S1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.I1 = new View(context2);
        LinearLayout.LayoutParams k = rwe.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, hl.M(0.5f));
        linearLayout2.addView(this.I1, k);
        do7 do7Var2 = new do7(this, context2, b);
        this.J1 = do7Var2;
        vsb.X(do7Var2, i4, null);
        this.J1.setInputType(3);
        this.J1.setPadding(0, 0, 0, 0);
        this.J1.setCursorSize(hl.M(20.0f));
        this.J1.setCursorWidth(1.5f);
        this.J1.setTextSize(1, 16.0f);
        this.J1.setMaxLines(1);
        this.J1.setGravity(19);
        this.J1.setImeOptions(268435461);
        this.J1.setBackground(null);
        this.J1.setContentDescription(xd6.M0(2131747009, null));
        linearLayout2.addView(this.J1, rwe.o(-1, 36));
        this.J1.addTextChangedListener(new jk2(this, (byte) 2));
        this.J1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: zn7
            public final /* synthetic */ eo7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b32 = c;
                eo7 eo7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            eo7Var.H1.requestFocus();
                            do7 do7Var22 = eo7Var.H1;
                            do7Var22.setSelection(do7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            eo7Var.n1.requestFocus();
                            eo7Var.n1.getEditText().setSelection(eo7Var.n1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            eo7Var.H1.requestFocus();
                            do7 do7Var222 = eo7Var.H1;
                            do7Var222.setSelection(do7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            eo7Var.J1.requestFocus();
                            do7 do7Var3 = eo7Var.J1;
                            do7Var3.setSelection(do7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            eo7Var.S1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        ImageView imageView = new ImageView(context2);
        this.K1 = imageView;
        imageView.setScaleX(0.5f);
        this.K1.setScaleY(0.5f);
        this.K1.setAlpha(0.0f);
        this.s1.addView(this.K1, rwe.d(24, 24.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        yg2 yg2Var = new yg2(21, this.J0, context2);
        this.L1 = yg2Var;
        yg2Var.b(xrb.h7, xrb.j7, xrb.k7);
        this.L1.setDrawUnchecked(true);
        this.L1.a(false, false);
        this.L1.setDrawBackgroundAsArc(10);
        TextView textView2 = new TextView(context2);
        this.M1 = textView2;
        vsb.X(textView2, i4, this.J0);
        this.M1.setTextSize(1, 14.0f);
        this.M1.setText(xd6.M0(2131754438, null));
        LinearLayout linearLayout3 = new LinearLayout(context2);
        this.N1 = linearLayout3;
        linearLayout3.setOrientation(0);
        this.N1.setPadding(hl.M(12.0f), hl.M(8.0f), hl.M(12.0f), hl.M(8.0f));
        this.N1.addView(this.L1, rwe.t(21, 21, 16, 0, 0, 9, 0));
        this.N1.addView(this.M1, rwe.r(-2, -2, 16));
        final byte b6 = 3;
        this.N1.setOnClickListener(new View.OnClickListener(this) { // from class: yn7
            public final /* synthetic */ eo7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b6;
                eo7 eo7Var = this.b;
                switch (b52) {
                    case 0:
                        eo7Var.dismiss();
                        na1.i0(LaunchActivity.H1, 1, new bj4(eo7Var, (byte) 20));
                        break;
                    case 1:
                        e eVar2 = eo7Var.F1;
                        if (!eo7Var.A1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (eo7Var.m1.getEditText().length() != 0) {
                                if (eo7Var.H1.length() != 0) {
                                    if (eo7Var.J1.length() != 0) {
                                        if (!eo7Var.L1.a.q) {
                                            eo7Var.E0();
                                            break;
                                        } else {
                                            e0f.c(R.raw.permission_request_contacts, 2131747026, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new uk7(eo7Var, (byte) 3));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        hl.A3(eo7Var.J1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    hl.A3(eo7Var.H1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                hl.A3(eo7Var.m1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        vy2 vy2Var = new vy2(null, true);
                        vy2Var.r = new zh4(eo7Var, (byte) 19);
                        eo7Var.F1.showAsSheet(vy2Var);
                        break;
                    default:
                        eo7Var.L1.a(!r5.a.q, true);
                        eo7Var.K0(true);
                        break;
                }
            }
        });
        this.N1.setTranslationY(hl.M(-21.33f));
        this.N1.setPivotX(0.0f);
        c3f.b(this.N1, 0.0125f, 1.2f);
        vsb.R(this.N1, xrb.Y(xrb.v0(i3, this.J0), 6, 6), null, vsb.M(i3), this.J0);
        this.l1.addView(this.N1, rwe.k(0.0f, 5.0f, 0.0f, 0.0f, -2, -2));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.o1 = frameLayout3;
        frameLayout3.setTranslationY(hl.M(-10.665f));
        this.l1.addView(this.o1, rwe.k(0.0f, 6.0f, 0.0f, -6.0f, -1, -2));
        View view = new View(context2);
        this.p1 = view;
        vsb.h(xrb.d7, this.J0, view);
        this.o1.addView(this.p1, rwe.d(-1, 1.0f / hl.p, 48, 0.0f, 6.0f, 0.0f, 0.0f));
        d51 d51Var = new d51(this.J0, context2, false);
        this.q1 = d51Var;
        d51Var.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("QR");
        spannableStringBuilder.setSpan(new gn2(R.drawable.header_qr_24, 0), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) xd6.M0(2131754441, null));
        this.q1.i(spannableStringBuilder, false, true);
        this.q1.setOnClickListener(new View.OnClickListener(this) { // from class: yn7
            public final /* synthetic */ eo7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b2;
                eo7 eo7Var = this.b;
                switch (b52) {
                    case 0:
                        eo7Var.dismiss();
                        na1.i0(LaunchActivity.H1, 1, new bj4(eo7Var, (byte) 20));
                        break;
                    case 1:
                        e eVar2 = eo7Var.F1;
                        if (!eo7Var.A1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (eo7Var.m1.getEditText().length() != 0) {
                                if (eo7Var.H1.length() != 0) {
                                    if (eo7Var.J1.length() != 0) {
                                        if (!eo7Var.L1.a.q) {
                                            eo7Var.E0();
                                            break;
                                        } else {
                                            e0f.c(R.raw.permission_request_contacts, 2131747026, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new uk7(eo7Var, (byte) 3));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        hl.A3(eo7Var.J1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    hl.A3(eo7Var.H1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                hl.A3(eo7Var.m1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        vy2 vy2Var = new vy2(null, true);
                        vy2Var.r = new zh4(eo7Var, (byte) 19);
                        eo7Var.F1.showAsSheet(vy2Var);
                        break;
                    default:
                        eo7Var.L1.a(!r5.a.q, true);
                        eo7Var.K0(true);
                        break;
                }
            }
        });
        this.o1.addView(this.q1, rwe.d(-1, 48.0f, 48, 0.0f, 12.0f, 0.0f, 0.0f));
        mx7 mx7Var3 = new mx7(context2);
        this.r1 = mx7Var3;
        mx7Var3.setBackground(null);
        this.r1.getEditText().setInputType(49152);
        this.r1.getEditText().setImeOptions(5);
        this.r1.setHint(xd6.M0(2131746369, null));
        this.o1.addView(this.r1, rwe.d(-1, 58.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        this.r1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: zn7
            public final /* synthetic */ eo7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView22, int i32, KeyEvent keyEvent) {
                byte b32 = b2;
                eo7 eo7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            eo7Var.H1.requestFocus();
                            do7 do7Var22 = eo7Var.H1;
                            do7Var22.setSelection(do7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            eo7Var.n1.requestFocus();
                            eo7Var.n1.getEditText().setSelection(eo7Var.n1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            eo7Var.H1.requestFocus();
                            do7 do7Var222 = eo7Var.H1;
                            do7Var222.setSelection(do7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            eo7Var.J1.requestFocus();
                            do7 do7Var3 = eo7Var.J1;
                            do7Var3.setSelection(do7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            eo7Var.S1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        K0(false);
        HashMap hashMap = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                ry2 ry2Var2 = new ry2();
                ry2Var2.a = split[2];
                ry2Var2.c = split[0];
                ry2Var2.d = split[1];
                this.u1.add(0, ry2Var2);
                List list = (List) this.v1.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.v1;
                    String str3 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str3, arrayList);
                    list = arrayList;
                }
                list.add(ry2Var2);
                if (split.length > 3) {
                    this.w1.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            ed4.g(e, true);
        }
        Collections.sort(this.u1, Comparator$-CC.comparing(new xz((byte) 15)));
        if (TextUtils.isEmpty(this.B1)) {
            try {
                telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            } catch (Exception e2) {
                ed4.g(e2, true);
            }
            if (telephonyManager != null) {
                str = telephonyManager.getSimCountryIso().toUpperCase();
                if (str != null && (str2 = (String) hashMap.get(str)) != null) {
                    i = 0;
                    while (true) {
                        if (i < this.u1.size()) {
                            ry2Var = null;
                            break;
                        } else {
                            if (Objects.equals(((ry2) this.u1.get(i)).a, str2)) {
                                ry2Var = (ry2) this.u1.get(i);
                                break;
                            }
                            i++;
                        }
                    }
                    if (ry2Var != null) {
                        this.H1.setText(ry2Var.c);
                    }
                }
                if (this.H1.length() == 0) {
                    this.J1.setHintText((String) null);
                }
            }
            str = null;
            if (str != null) {
                i = 0;
                while (true) {
                    if (i < this.u1.size()) {
                    }
                    i++;
                }
                if (ry2Var != null) {
                }
            }
            if (this.H1.length() == 0) {
            }
        } else {
            TLRPC.User f = this.F1.getUserConfig().f();
            if (this.B1.startsWith("+")) {
                this.H1.setText(this.B1.substring(1));
            } else if (this.C1 || f == null || TextUtils.isEmpty(f.phone)) {
                this.H1.setText(this.B1);
            } else {
                String str4 = f.phone;
                while (true) {
                    if (i2 < 1) {
                        break;
                    }
                    String substring = str4.substring(0, i2);
                    if (((List) this.v1.get(substring)) != null) {
                        this.H1.setText(substring);
                        break;
                    }
                    i2--;
                }
                this.J1.setText(this.B1);
            }
            this.B1 = null;
        }
        this.S1 = new FrameLayout(getContext());
        TextView textView3 = new TextView(context2);
        this.Q1 = textView3;
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        this.Q1.setGravity(17);
        this.Q1.setLines(1);
        this.Q1.setSingleLine(true);
        this.Q1.setText(xd6.M0(2131751708, null));
        TextView textView4 = this.Q1;
        e eVar2 = this.F1;
        int i5 = xrb.Ji;
        textView4.setTextColor(eVar2.getThemedColor(i5));
        this.Q1.setTextSize(1, 15.0f);
        this.Q1.setTypeface(hl.o());
        c3f.b(this.S1, 0.02f, 1.2f);
        RadialProgressView radialProgressView = new RadialProgressView(context2, null);
        this.R1 = radialProgressView;
        radialProgressView.setSize(hl.M(20.0f));
        this.R1.setProgressColor(this.F1.getThemedColor(i5));
        this.S1.addView(this.Q1, rwe.c(-1.0f, -1));
        this.S1.addView(this.R1, rwe.e(40, 40, 17));
        this.l1.addView(this.S1, rwe.t(-1, 48, 0, 0, 8, 0, 4));
        hl.U3(this.Q1, true, 1.0f, true, false);
        hl.U3(this.R1, false, 1.0f, true, false);
        this.S1.setBackground(prb.e(this.F1.getThemedColor(xrb.Fi), 24.0f));
        this.S1.setOnClickListener(new View.OnClickListener(this) { // from class: yn7
            public final /* synthetic */ eo7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b;
                eo7 eo7Var = this.b;
                switch (b52) {
                    case 0:
                        eo7Var.dismiss();
                        na1.i0(LaunchActivity.H1, 1, new bj4(eo7Var, (byte) 20));
                        break;
                    case 1:
                        e eVar22 = eo7Var.F1;
                        if (!eo7Var.A1 && eVar22 != null && eVar22.getParentActivity() != null) {
                            if (eo7Var.m1.getEditText().length() != 0) {
                                if (eo7Var.H1.length() != 0) {
                                    if (eo7Var.J1.length() != 0) {
                                        if (!eo7Var.L1.a.q) {
                                            eo7Var.E0();
                                            break;
                                        } else {
                                            e0f.c(R.raw.permission_request_contacts, 2131747026, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new uk7(eo7Var, (byte) 3));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        hl.A3(eo7Var.J1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    hl.A3(eo7Var.H1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                hl.A3(eo7Var.m1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        vy2 vy2Var = new vy2(null, true);
                        vy2Var.r = new zh4(eo7Var, (byte) 19);
                        eo7Var.F1.showAsSheet(vy2Var);
                        break;
                    default:
                        eo7Var.L1.a(!r5.a.q, true);
                        eo7Var.K0(true);
                        break;
                }
            }
        });
        vsb.X(this.T1, xrb.G6, null);
        vsb.h(xrb.k6, null, this.I1);
        this.O = scrollView;
        this.P = xd6.M0(2131748022, null);
        this.Q = true;
    }

    public static String F0(LaunchActivity launchActivity, TLRPC.User user, String str) {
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
            ed4.g(e, true);
        }
        if (!str.startsWith("+")) {
            if (user == null || TextUtils.isEmpty(user.phone)) {
                return "+".concat(str);
            }
            String str2 = user.phone;
            for (int i = 4; i >= 1; i--) {
                String substring = str2.substring(0, i);
                if (((String) hashMap.get(substring)) != null) {
                    return uv6.o("+", substring, str);
                }
            }
        }
        return str;
    }

    public final void E0() {
        this.A1 = true;
        hl.U3(this.Q1, false, 0.5f, true, true);
        hl.U3(this.R1, true, 0.5f, true, true);
        String str = "+" + this.H1.getText().toString() + this.J1.getText().toString();
        String obj = this.m1.getEditText().getText().toString();
        String obj2 = this.n1.getEditText().getText().toString();
        mx7 mx7Var = this.r1;
        String obj3 = mx7Var.getVisibility() == 0 ? mx7Var.getEditText().getText().toString() : "";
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
        ConnectionsManager.getInstance(this.a).bindRequestToGuid(ConnectionsManager.getInstance(this.a).sendRequest(tL_contacts_importContacts, new n85(this, tL_inputPhoneContact, tL_contacts_importContacts, (byte) 23), 2), this.G1);
        if (this.L1.a.q) {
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

    public final void G0(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        fx0 fx0Var = this.P1;
        if (isEmpty) {
            ViewPropertyAnimator animate = fx0Var.animate();
            v43 v43Var = v43.f;
            animate.setInterpolator(v43Var).translationY(hl.M(30.0f)).setDuration(150L);
            this.T1.animate().setInterpolator(v43Var).translationX(-hl.M(30.0f)).setDuration(150L);
            this.H1.animate().setInterpolator(v43Var).translationX(-hl.M(30.0f)).setDuration(150L);
            return;
        }
        fx0Var.animate().setInterpolator(hl.H).translationY(0.0f).setDuration(350L).start();
        ViewPropertyAnimator animate2 = this.T1.animate();
        v43 v43Var2 = v43.f;
        animate2.setInterpolator(v43Var2).translationX(0.0f).setDuration(150L);
        this.H1.animate().setInterpolator(v43Var2).translationX(0.0f).setDuration(150L);
        this.P1.setText(charSequence);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r8 != (-1)) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0(String str, ry2 ry2Var) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = xd6.E0(ry2Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0);
        }
        int i2 = 0;
        G0(bw3.m(spannableStringBuilder, this.P1.getPaint().getFontMetricsInt(), false, null, 0));
        this.O1 = -1;
        do7 do7Var = this.J1;
        String replace = do7Var.getText() != null ? do7Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.w1;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.O1 != -1) {
                int selectionStart = do7Var.getSelectionStart();
                int selectionEnd = do7Var.getSelectionEnd();
                do7Var.setHintText((String) null);
                do7Var.setSelection(selectionStart, selectionEnd);
                this.O1 = -1;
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
        if (this.O1 != i2) {
            String str3 = (String) ((List) hashMap.get(str)).get(i2);
            int selectionStart2 = do7Var.getSelectionStart();
            int selectionEnd2 = do7Var.getSelectionEnd();
            do7Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            do7Var.setSelection(selectionStart2, selectionEnd2);
            this.O1 = i2;
        }
    }

    public final void I0(String str, boolean z) {
        this.B1 = str;
        this.C1 = z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TLRPC.User f = wec.h(this.a).f();
        if (this.B1.startsWith("+")) {
            this.H1.setText(this.B1.substring(1));
        } else if (this.C1 || f == null || TextUtils.isEmpty(f.phone)) {
            this.H1.setText(this.B1);
        } else {
            String str2 = f.phone;
            int i = 4;
            while (true) {
                if (i >= 1) {
                    List list = (List) this.v1.get(str2.substring(0, i));
                    if (list == null || list.size() <= 0) {
                        i--;
                    } else {
                        String str3 = ((ry2) list.get(0)).c;
                        this.H1.setText(str3);
                        if (str3.endsWith("0") && this.B1.startsWith("0")) {
                            this.B1 = this.B1.substring(1);
                        }
                    }
                } else {
                    Context context = a.b;
                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                    this.H1.setText(upperCase);
                    if (upperCase.endsWith("0") && this.B1.startsWith("0")) {
                        this.B1 = this.B1.substring(1);
                    }
                }
            }
            this.J1.setText(this.B1);
        }
        this.B1 = null;
    }

    public final void J0(boolean z) {
        ViewPropertyAnimator translationY = this.N1.animate().translationY(z ? -hl.M(21.33f) : 0.0f);
        v43 v43Var = v43.h;
        tn8.t(translationY, v43Var, 420L);
        this.o1.animate().translationY(z ? -hl.M(10.665f) : 0.0f).setInterpolator(v43Var).setDuration(420L).start();
    }

    public final void K0(boolean z) {
        boolean z2 = this.L1.a.q;
        final boolean z3 = !z2;
        d51 d51Var = this.q1;
        if (!z) {
            d51Var.animate().cancel();
            this.q1.setVisibility(!z2 ? 0 : 4);
            this.q1.setAlpha(!z2 ? 1.0f : 0.0f);
            this.p1.animate().cancel();
            this.p1.setVisibility(!z2 ? 0 : 8);
            this.p1.setAlpha(!z2 ? 1.0f : 0.0f);
            this.r1.animate().cancel();
            this.r1.setVisibility(z2 ? 0 : 4);
            this.r1.setAlpha(z2 ? 1.0f : 0.0f);
            return;
        }
        d51Var.setVisibility(0);
        ViewPropertyAnimator alpha = this.q1.animate().alpha(!z2 ? 1.0f : 0.0f);
        v43 v43Var = v43.h;
        final byte b = 0;
        alpha.setInterpolator(v43Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: ao7
            public final /* synthetic */ eo7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z4 = z3;
                eo7 eo7Var = this.b;
                switch (b2) {
                    case 0:
                        if (!z4) {
                            eo7Var.q1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            eo7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            eo7Var.r1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.p1.setVisibility(0);
        final byte b2 = 1;
        this.p1.animate().alpha(!z2 ? 1.0f : 0.0f).setInterpolator(v43Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: ao7
            public final /* synthetic */ eo7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z4 = z3;
                eo7 eo7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            eo7Var.q1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            eo7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            eo7Var.r1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.r1.setVisibility(0);
        final byte b3 = 2;
        this.r1.animate().alpha(z2 ? 1.0f : 0.0f).setInterpolator(v43Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: ao7
            public final /* synthetic */ eo7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                boolean z4 = z3;
                eo7 eo7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            eo7Var.q1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            eo7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            eo7Var.r1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
    }

    public final void L0(String str) {
        if (this.V1 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.V1, true);
            this.V1 = -1;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        v86 v86Var = this.t1;
        ImageView imageView = this.K1;
        if (isEmpty) {
            tn8.t(imageView.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f), v43.h, 420L);
            v86Var.setText("");
            J0(true);
            return;
        }
        tn8.t(imageView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), v43.h, 420L);
        imageView.setImageDrawable(new mi2(hl.M(30.0f), hl.M(3.0f), xrb.v0(xrb.m5, this.J0)));
        v86Var.setText("");
        J0(true);
        c55 c55Var = new c55(this, str, (byte) 11);
        byte b = 0;
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) wv2.r(this.a).l0.get(ka8.h(str, false));
        if (tL_contact == null) {
            TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
            tL_contacts_resolvePhone.phone = ka8.h(str, false);
            this.V1 = ConnectionsManager.getInstance(this.a).sendRequest(tL_contacts_resolvePhone, new bo7(this, c55Var, b));
        } else {
            TLRPC.User X1 = ef7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                c55Var.a(X1);
            } else {
                uh7.a0(this.a).a.c(new qf7((Object) this, (Object) tL_contact, (Object) c55Var, (byte) 8));
            }
        }
    }

    public final void M0() {
        String replaceAll = (this.H1.getText().toString() + this.J1.getText().toString()).replaceAll("[^\\d]+", "");
        boolean z = false;
        for (int min = Math.min(3, replaceAll.length()); min >= 0; min--) {
            String substring = replaceAll.substring(0, min);
            List list = (List) this.v1.get(substring);
            if (list != null && !list.isEmpty()) {
                List list2 = (List) this.w1.get(substring);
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
        String str = this.U1;
        if (z) {
            if (TextUtils.equals(str, replaceAll)) {
                return;
            }
            this.U1 = replaceAll;
            L0(replaceAll);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.U1 = null;
        L0(null);
    }

    @Override // nx0
    public final ArrayList S() {
        ArrayList arrayList = new ArrayList();
        int i = xrb.G6;
        arrayList.add(new xsb(this.m1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.n1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        int i2 = xrb.k6;
        arrayList.add(new xsb(this.H1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        int i3 = xrb.l6;
        arrayList.add(new xsb(this.H1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i3));
        arrayList.add(new xsb(this.J1, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.H6));
        arrayList.add(new xsb(this.J1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.J1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i3));
        return arrayList;
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        hl.e3(new xn7(this, (byte) 0), 50L);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.z1) {
            this.z1 = false;
            return;
        }
        this.x1 = true;
        this.H1.setText(((ry2) this.u1.get(i)).c);
        this.x1 = false;
    }

    @Override // nx0
    public final void q0() {
        int themedColor;
        super.q0();
        try {
            RadialProgressView radialProgressView = this.R1;
            e eVar = this.F1;
            if (radialProgressView != null && eVar != null) {
                radialProgressView.setProgressColor(eVar.getThemedColor(xrb.Ji));
            }
            FrameLayout frameLayout = this.S1;
            if (frameLayout != null && eVar != null && ((themedColor = eVar.getThemedColor(xrb.Fi)) != this.W1 || this.X1 != xrb.I.o())) {
                this.X1 = xrb.I.o();
                this.W1 = themedColor;
                xrb.F1(frameLayout.getBackground(), themedColor, false);
                xrb.F1(frameLayout.getBackground(), prb.b(themedColor), true);
                frameLayout.invalidate();
            }
            ImageView imageView = this.K1;
            if (imageView == null || !(imageView.getDrawable() instanceof mi2)) {
                return;
            }
            ((mi2) imageView.getDrawable()).b(xrb.v0(xrb.m5, this.J0));
            imageView.invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        super.show();
        this.m1.getEditText().requestFocus();
        this.m1.getEditText().setSelection(this.m1.getEditText().length());
        hl.e3(new xn7(this, (byte) 1), 50L);
    }

    @Override // nx0
    public final void z(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.E7));
        hashSet.add(Integer.valueOf(xrb.D7));
        hashSet.add(Integer.valueOf(xrb.l6));
        hashSet.add(Integer.valueOf(xrb.H6));
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
