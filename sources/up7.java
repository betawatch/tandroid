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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class up7 extends ly0 implements AdapterView.OnItemSelectedListener {
    public String A1;
    public final e B1;
    public final int C1;
    public final tp7 D1;
    public final View E1;
    public final tp7 F1;
    public final ImageView G1;
    public final ei2 H1;
    public final TextView I1;
    public final LinearLayout J1;
    public int K1;
    public final dy0 L1;
    public final TextView M1;
    public final RadialProgressView N1;
    public final FrameLayout O1;
    public final TextView P1;
    public String Q1;
    public int R1;
    public int S1;
    public boolean T1;
    public final LinearLayout h1;
    public final hz7 i1;
    public final hz7 j1;
    public final FrameLayout k1;
    public final View l1;
    public final b61 m1;
    public final hz7 n1;
    public final iz7 o1;
    public final oa6 p1;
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
    public up7(e eVar, Context context) {
        super(context, true);
        String str;
        String str2;
        int i;
        e03 e03Var;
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
        new uy2(context2, 1).setVisibility(4);
        ScrollView scrollView = new ScrollView(context2);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.h1 = linearLayout;
        final byte b2 = 0;
        linearLayout.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        this.h1.setOrientation(1);
        scrollView.addView(this.h1, sye.x(-1, -2, 51));
        this.h1.setOnTouchListener(new e12((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context2);
        this.h1.addView(frameLayout, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        hz7 hz7Var = new hz7(context2);
        this.i1 = hz7Var;
        hz7Var.getEditText().setInputType(49152);
        this.i1.getEditText().setImeOptions(5);
        this.i1.setHint(qf6.M0(2131750646, null));
        if (this.z1 != null) {
            this.i1.getEditText().setText(this.z1);
            this.z1 = null;
        }
        frameLayout.addView(this.i1, sye.d(-1, 58.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.i1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: pp7
            public final /* synthetic */ up7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b3 = b;
                up7 up7Var = this.b;
                switch (b3) {
                    case 0:
                        if (i3 == 5) {
                            up7Var.D1.requestFocus();
                            tp7 tp7Var = up7Var.D1;
                            tp7Var.setSelection(tp7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            up7Var.j1.requestFocus();
                            up7Var.j1.getEditText().setSelection(up7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            up7Var.D1.requestFocus();
                            tp7 tp7Var2 = up7Var.D1;
                            tp7Var2.setSelection(tp7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            up7Var.F1.requestFocus();
                            tp7 tp7Var3 = up7Var.F1;
                            tp7Var3.setSelection(tp7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            up7Var.O1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        hz7 hz7Var2 = new hz7(context2);
        this.j1 = hz7Var2;
        hz7Var2.setBackground(null);
        this.j1.getEditText().setInputType(49152);
        this.j1.getEditText().setImeOptions(5);
        this.j1.setHint(qf6.M0(2131748775, null));
        if (this.A1 != null) {
            this.j1.getEditText().setText(this.A1);
            this.A1 = null;
        }
        frameLayout.addView(this.j1, sye.d(-1, 58.0f, 51, 0.0f, 68.0f, 0.0f, 0.0f));
        final byte b3 = 2;
        this.j1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: pp7
            public final /* synthetic */ up7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b32 = b3;
                up7 up7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i3 == 5) {
                            up7Var.D1.requestFocus();
                            tp7 tp7Var = up7Var.D1;
                            tp7Var.setSelection(tp7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            up7Var.j1.requestFocus();
                            up7Var.j1.getEditText().setSelection(up7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            up7Var.D1.requestFocus();
                            tp7 tp7Var2 = up7Var.D1;
                            tp7Var2.setSelection(tp7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            up7Var.F1.requestFocus();
                            tp7 tp7Var3 = up7Var.F1;
                            tp7Var3.setSelection(tp7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            up7Var.O1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        iz7 iz7Var = new iz7(context2, null);
        this.o1 = iz7Var;
        iz7Var.addView(linearLayout2, sye.d(-1, -2.0f, 16, 4.0f, 8.0f, 16.0f, 8.0f));
        this.o1.setText(qf6.M0(2131747004, null));
        this.h1.addView(this.o1, sye.k(0.0f, 12.0f, 0.0f, 6.0f, -1, 58));
        oa6 oa6Var = new oa6(context2, null);
        this.p1 = oa6Var;
        oa6Var.setTextSize(1, 12.0f);
        uub.X(this.p1, wtb.y6, this.H0);
        uub.G(this.p1, wtb.Xc, this.H0);
        this.h1.addView(this.p1, sye.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context2);
        dy0 dy0Var = new dy0(context2, (byte) 5);
        this.L1 = dy0Var;
        dy0Var.setTextSize(1, 16.0f);
        this.L1.setFocusable(false);
        this.L1.setGravity(17);
        final byte b4 = 2;
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: op7
            public final /* synthetic */ up7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                up7 up7Var = this.b;
                switch (b5) {
                    case 0:
                        up7Var.dismiss();
                        mb1.j0(LaunchActivity.H1, 1, new do4(up7Var, (byte) 20));
                        break;
                    case 1:
                        e eVar2 = up7Var.B1;
                        if (!up7Var.w1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (up7Var.i1.getEditText().length() != 0) {
                                if (up7Var.D1.length() != 0) {
                                    if (up7Var.F1.length() != 0) {
                                        if (!up7Var.H1.a.q) {
                                            up7Var.y0();
                                            break;
                                        } else {
                                            h2f.c(R.raw.permission_request_contacts, 2131747021, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new lm7(up7Var, (byte) 3));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        pl.B3(up7Var.F1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    pl.B3(up7Var.D1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                pl.B3(up7Var.i1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        i03 i03Var = new i03(null, true);
                        i03Var.r = new oz3(up7Var, (byte) 22);
                        up7Var.B1.showAsSheet(i03Var);
                        break;
                    default:
                        up7Var.H1.a(!r5.a.q, true);
                        up7Var.E0(true);
                        break;
                }
            }
        });
        int M = pl.M(6.0f);
        int i3 = wtb.i6;
        int w0 = wtb.w0(null, i3, false);
        fg0 i0 = wtb.i0(M, M, M, M, 0, w0, w0);
        qub M2 = uub.M(i3);
        frameLayout2.setBackground(i0);
        uub.j(frameLayout2, i0, null, M2, null);
        frameLayout2.addView(this.L1, sye.e(-1, -2, 16));
        linearLayout2.addView(frameLayout2, sye.o(42, -1));
        TextView textView = new TextView(context2);
        this.P1 = textView;
        textView.setText("+");
        this.P1.setTextSize(1, 16.0f);
        this.P1.setFocusable(false);
        linearLayout2.addView(this.P1, sye.o(-2, -2));
        tp7 tp7Var = new tp7(this, context2, b2);
        this.D1 = tp7Var;
        int i4 = wtb.G6;
        uub.X(tp7Var, i4, null);
        this.D1.setInputType(3);
        this.D1.setCursorSize(pl.M(20.0f));
        this.D1.setCursorWidth(1.5f);
        this.D1.setPadding(pl.M(10.0f), 0, 0, 0);
        this.D1.setTextSize(1, 16.0f);
        this.D1.setMaxLines(1);
        this.D1.setGravity(19);
        this.D1.setImeOptions(268435461);
        this.D1.setBackground(null);
        this.D1.setContentDescription(qf6.M0(2131748483, null));
        linearLayout2.addView(this.D1, sye.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        this.D1.addTextChangedListener(new ql6(this, (byte) 2));
        final byte b5 = 3;
        this.D1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: pp7
            public final /* synthetic */ up7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b32 = b5;
                up7 up7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            up7Var.D1.requestFocus();
                            tp7 tp7Var2 = up7Var.D1;
                            tp7Var2.setSelection(tp7Var2.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            up7Var.j1.requestFocus();
                            up7Var.j1.getEditText().setSelection(up7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            up7Var.D1.requestFocus();
                            tp7 tp7Var22 = up7Var.D1;
                            tp7Var22.setSelection(tp7Var22.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            up7Var.F1.requestFocus();
                            tp7 tp7Var3 = up7Var.F1;
                            tp7Var3.setSelection(tp7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            up7Var.O1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.E1 = new View(context2);
        LinearLayout.LayoutParams k = sye.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, pl.M(0.5f));
        linearLayout2.addView(this.E1, k);
        tp7 tp7Var2 = new tp7(this, context2, b);
        this.F1 = tp7Var2;
        uub.X(tp7Var2, i4, null);
        this.F1.setInputType(3);
        this.F1.setPadding(0, 0, 0, 0);
        this.F1.setCursorSize(pl.M(20.0f));
        this.F1.setCursorWidth(1.5f);
        this.F1.setTextSize(1, 16.0f);
        this.F1.setMaxLines(1);
        this.F1.setGravity(19);
        this.F1.setImeOptions(268435461);
        this.F1.setBackground(null);
        this.F1.setContentDescription(qf6.M0(2131747004, null));
        linearLayout2.addView(this.F1, sye.o(-1, 36));
        this.F1.addTextChangedListener(new ql2(this, (byte) 2));
        this.F1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: pp7
            public final /* synthetic */ up7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b32 = c;
                up7 up7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            up7Var.D1.requestFocus();
                            tp7 tp7Var22 = up7Var.D1;
                            tp7Var22.setSelection(tp7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            up7Var.j1.requestFocus();
                            up7Var.j1.getEditText().setSelection(up7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            up7Var.D1.requestFocus();
                            tp7 tp7Var222 = up7Var.D1;
                            tp7Var222.setSelection(tp7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            up7Var.F1.requestFocus();
                            tp7 tp7Var3 = up7Var.F1;
                            tp7Var3.setSelection(tp7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            up7Var.O1.callOnClick();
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
        this.o1.addView(this.G1, sye.d(24, 24.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        ei2 ei2Var = new ei2(21, this.H0, context2);
        this.H1 = ei2Var;
        ei2Var.b(wtb.h7, wtb.j7, wtb.k7);
        this.H1.setDrawUnchecked(true);
        this.H1.a(false, false);
        this.H1.setDrawBackgroundAsArc(10);
        TextView textView2 = new TextView(context2);
        this.I1 = textView2;
        uub.X(textView2, i4, this.H0);
        this.I1.setTextSize(1, 14.0f);
        this.I1.setText(qf6.M0(2131754438, null));
        LinearLayout linearLayout3 = new LinearLayout(context2);
        this.J1 = linearLayout3;
        linearLayout3.setOrientation(0);
        this.J1.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(12.0f), pl.M(8.0f));
        this.J1.addView(this.H1, sye.t(21, 21, 16, 0, 0, 9, 0));
        this.J1.addView(this.I1, sye.r(-2, -2, 16));
        final byte b6 = 3;
        this.J1.setOnClickListener(new View.OnClickListener(this) { // from class: op7
            public final /* synthetic */ up7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b6;
                up7 up7Var = this.b;
                switch (b52) {
                    case 0:
                        up7Var.dismiss();
                        mb1.j0(LaunchActivity.H1, 1, new do4(up7Var, (byte) 20));
                        break;
                    case 1:
                        e eVar2 = up7Var.B1;
                        if (!up7Var.w1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (up7Var.i1.getEditText().length() != 0) {
                                if (up7Var.D1.length() != 0) {
                                    if (up7Var.F1.length() != 0) {
                                        if (!up7Var.H1.a.q) {
                                            up7Var.y0();
                                            break;
                                        } else {
                                            h2f.c(R.raw.permission_request_contacts, 2131747021, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new lm7(up7Var, (byte) 3));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        pl.B3(up7Var.F1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    pl.B3(up7Var.D1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                pl.B3(up7Var.i1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        i03 i03Var = new i03(null, true);
                        i03Var.r = new oz3(up7Var, (byte) 22);
                        up7Var.B1.showAsSheet(i03Var);
                        break;
                    default:
                        up7Var.H1.a(!r5.a.q, true);
                        up7Var.E0(true);
                        break;
                }
            }
        });
        this.J1.setTranslationY(pl.M(-21.33f));
        this.J1.setPivotX(0.0f);
        d5f.b(this.J1, 0.0125f, 1.2f);
        uub.R(this.J1, wtb.Y(wtb.v0(i3, this.H0), 6, 6), null, uub.M(i3), this.H0);
        this.h1.addView(this.J1, sye.k(0.0f, 5.0f, 0.0f, 0.0f, -2, -2));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.k1 = frameLayout3;
        frameLayout3.setTranslationY(pl.M(-10.665f));
        this.h1.addView(this.k1, sye.k(0.0f, 6.0f, 0.0f, -6.0f, -1, -2));
        View view = new View(context2);
        this.l1 = view;
        uub.h(wtb.d7, this.H0, view);
        this.k1.addView(this.l1, sye.d(-1, 1.0f / pl.p, 48, 0.0f, 6.0f, 0.0f, 0.0f));
        b61 b61Var = new b61(this.H0, context2, false);
        this.m1 = b61Var;
        b61Var.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("QR");
        spannableStringBuilder.setSpan(new no2(R.drawable.header_qr_24, 0), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) qf6.M0(2131754441, null));
        this.m1.i(spannableStringBuilder, false, true);
        this.m1.setOnClickListener(new View.OnClickListener(this) { // from class: op7
            public final /* synthetic */ up7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b2;
                up7 up7Var = this.b;
                switch (b52) {
                    case 0:
                        up7Var.dismiss();
                        mb1.j0(LaunchActivity.H1, 1, new do4(up7Var, (byte) 20));
                        break;
                    case 1:
                        e eVar2 = up7Var.B1;
                        if (!up7Var.w1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (up7Var.i1.getEditText().length() != 0) {
                                if (up7Var.D1.length() != 0) {
                                    if (up7Var.F1.length() != 0) {
                                        if (!up7Var.H1.a.q) {
                                            up7Var.y0();
                                            break;
                                        } else {
                                            h2f.c(R.raw.permission_request_contacts, 2131747021, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new lm7(up7Var, (byte) 3));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        pl.B3(up7Var.F1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    pl.B3(up7Var.D1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                pl.B3(up7Var.i1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        i03 i03Var = new i03(null, true);
                        i03Var.r = new oz3(up7Var, (byte) 22);
                        up7Var.B1.showAsSheet(i03Var);
                        break;
                    default:
                        up7Var.H1.a(!r5.a.q, true);
                        up7Var.E0(true);
                        break;
                }
            }
        });
        this.k1.addView(this.m1, sye.d(-1, 48.0f, 48, 0.0f, 12.0f, 0.0f, 0.0f));
        hz7 hz7Var3 = new hz7(context2);
        this.n1 = hz7Var3;
        hz7Var3.setBackground(null);
        this.n1.getEditText().setInputType(49152);
        this.n1.getEditText().setImeOptions(5);
        this.n1.setHint(qf6.M0(2131746364, null));
        this.k1.addView(this.n1, sye.d(-1, 58.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        this.n1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: pp7
            public final /* synthetic */ up7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView22, int i32, KeyEvent keyEvent) {
                byte b32 = b2;
                up7 up7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            up7Var.D1.requestFocus();
                            tp7 tp7Var22 = up7Var.D1;
                            tp7Var22.setSelection(tp7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            up7Var.j1.requestFocus();
                            up7Var.j1.getEditText().setSelection(up7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            up7Var.D1.requestFocus();
                            tp7 tp7Var222 = up7Var.D1;
                            tp7Var222.setSelection(tp7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            up7Var.F1.requestFocus();
                            tp7 tp7Var3 = up7Var.F1;
                            tp7Var3.setSelection(tp7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            up7Var.O1.callOnClick();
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
                e03 e03Var2 = new e03();
                e03Var2.a = split[2];
                e03Var2.c = split[0];
                e03Var2.d = split[1];
                this.q1.add(0, e03Var2);
                List list = (List) this.r1.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.r1;
                    String str3 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str3, arrayList);
                    list = arrayList;
                }
                list.add(e03Var2);
                if (split.length > 3) {
                    this.s1.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        Collections.sort(this.q1, Comparator$-CC.comparing(new x00((byte) 15)));
        if (TextUtils.isEmpty(this.x1)) {
            try {
                telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
            if (telephonyManager != null) {
                str = telephonyManager.getSimCountryIso().toUpperCase();
                if (str != null && (str2 = (String) hashMap.get(str)) != null) {
                    i = 0;
                    while (true) {
                        if (i < this.q1.size()) {
                            e03Var = null;
                            break;
                        } else {
                            if (Objects.equals(((e03) this.q1.get(i)).a, str2)) {
                                e03Var = (e03) this.q1.get(i);
                                break;
                            }
                            i++;
                        }
                    }
                    if (e03Var != null) {
                        this.D1.setText(e03Var.c);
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
                if (e03Var != null) {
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
        this.M1.setText(qf6.M0(2131751708, null));
        TextView textView4 = this.M1;
        e eVar2 = this.B1;
        int i5 = wtb.Ji;
        textView4.setTextColor(eVar2.getThemedColor(i5));
        this.M1.setTextSize(1, 15.0f);
        this.M1.setTypeface(pl.o());
        d5f.b(this.O1, 0.02f, 1.2f);
        RadialProgressView radialProgressView = new RadialProgressView(context2, null);
        this.N1 = radialProgressView;
        radialProgressView.setSize(pl.M(20.0f));
        this.N1.setProgressColor(this.B1.getThemedColor(i5));
        this.O1.addView(this.M1, sye.c(-1.0f, -1));
        this.O1.addView(this.N1, sye.e(40, 40, 17));
        this.h1.addView(this.O1, sye.t(-1, 48, 0, 0, 8, 0, 4));
        pl.V3(this.M1, true, 1.0f, true, false);
        pl.V3(this.N1, false, 1.0f, true, false);
        this.O1.setBackground(otb.e(this.B1.getThemedColor(wtb.Fi), 24.0f));
        this.O1.setOnClickListener(new View.OnClickListener(this) { // from class: op7
            public final /* synthetic */ up7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b;
                up7 up7Var = this.b;
                switch (b52) {
                    case 0:
                        up7Var.dismiss();
                        mb1.j0(LaunchActivity.H1, 1, new do4(up7Var, (byte) 20));
                        break;
                    case 1:
                        e eVar22 = up7Var.B1;
                        if (!up7Var.w1 && eVar22 != null && eVar22.getParentActivity() != null) {
                            if (up7Var.i1.getEditText().length() != 0) {
                                if (up7Var.D1.length() != 0) {
                                    if (up7Var.F1.length() != 0) {
                                        if (!up7Var.H1.a.q) {
                                            up7Var.y0();
                                            break;
                                        } else {
                                            h2f.c(R.raw.permission_request_contacts, 2131747021, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new lm7(up7Var, (byte) 3));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        pl.B3(up7Var.F1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    pl.B3(up7Var.D1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                pl.B3(up7Var.i1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        i03 i03Var = new i03(null, true);
                        i03Var.r = new oz3(up7Var, (byte) 22);
                        up7Var.B1.showAsSheet(i03Var);
                        break;
                    default:
                        up7Var.H1.a(!r5.a.q, true);
                        up7Var.E0(true);
                        break;
                }
            }
        });
        uub.X(this.P1, wtb.G6, null);
        uub.h(wtb.k6, null, this.E1);
        this.N = scrollView;
        this.O = qf6.M0(2131748019, null);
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
            ve4.g(e, true);
        }
        if (!str.startsWith("+")) {
            if (user == null || TextUtils.isEmpty(user.phone)) {
                return "+".concat(str);
            }
            String str2 = user.phone;
            for (int i = 4; i >= 1; i--) {
                String substring = str2.substring(0, i);
                if (((String) hashMap.get(substring)) != null) {
                    return en4.x("+", substring, str);
                }
            }
        }
        return str;
    }

    public final void A0(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        dy0 dy0Var = this.L1;
        if (isEmpty) {
            ViewPropertyAnimator animate = dy0Var.animate();
            k63 k63Var = k63.f;
            animate.setInterpolator(k63Var).translationY(pl.M(30.0f)).setDuration(150L);
            this.P1.animate().setInterpolator(k63Var).translationX(-pl.M(30.0f)).setDuration(150L);
            this.D1.animate().setInterpolator(k63Var).translationX(-pl.M(30.0f)).setDuration(150L);
            return;
        }
        dy0Var.animate().setInterpolator(pl.H).translationY(0.0f).setDuration(350L).start();
        ViewPropertyAnimator animate2 = this.P1.animate();
        k63 k63Var2 = k63.f;
        animate2.setInterpolator(k63Var2).translationX(0.0f).setDuration(150L);
        this.D1.animate().setInterpolator(k63Var2).translationX(0.0f).setDuration(150L);
        this.L1.setText(charSequence);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r8 != (-1)) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0(String str, e03 e03Var) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = qf6.E0(e03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0);
        }
        int i2 = 0;
        A0(tx3.m(spannableStringBuilder, this.L1.getPaint().getFontMetricsInt(), false, null, 0));
        this.K1 = -1;
        tp7 tp7Var = this.F1;
        String replace = tp7Var.getText() != null ? tp7Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.s1;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.K1 != -1) {
                int selectionStart = tp7Var.getSelectionStart();
                int selectionEnd = tp7Var.getSelectionEnd();
                tp7Var.setHintText((String) null);
                tp7Var.setSelection(selectionStart, selectionEnd);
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
            int selectionStart2 = tp7Var.getSelectionStart();
            int selectionEnd2 = tp7Var.getSelectionEnd();
            tp7Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            tp7Var.setSelection(selectionStart2, selectionEnd2);
            this.K1 = i2;
        }
    }

    public final void C0(String str, boolean z) {
        this.x1 = str;
        this.y1 = z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TLRPC.User f = ygc.h(this.a).f();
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
                        String str3 = ((e03) list.get(0)).c;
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
        ViewPropertyAnimator translationY = this.J1.animate().translationY(z ? -pl.M(21.33f) : 0.0f);
        k63 k63Var = k63.h;
        op8.t(translationY, k63Var, 420L);
        this.k1.animate().translationY(z ? -pl.M(10.665f) : 0.0f).setInterpolator(k63Var).setDuration(420L).start();
    }

    public final void E0(boolean z) {
        boolean z2 = this.H1.a.q;
        final boolean z3 = !z2;
        b61 b61Var = this.m1;
        if (!z) {
            b61Var.animate().cancel();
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
        b61Var.setVisibility(0);
        ViewPropertyAnimator alpha = this.m1.animate().alpha(!z2 ? 1.0f : 0.0f);
        k63 k63Var = k63.h;
        final byte b = 0;
        alpha.setInterpolator(k63Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: qp7
            public final /* synthetic */ up7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z4 = z3;
                up7 up7Var = this.b;
                switch (b2) {
                    case 0:
                        if (!z4) {
                            up7Var.m1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            up7Var.l1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            up7Var.n1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.l1.setVisibility(0);
        final byte b2 = 1;
        this.l1.animate().alpha(!z2 ? 1.0f : 0.0f).setInterpolator(k63Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: qp7
            public final /* synthetic */ up7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z4 = z3;
                up7 up7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            up7Var.m1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            up7Var.l1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            up7Var.n1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.n1.setVisibility(0);
        final byte b3 = 2;
        this.n1.animate().alpha(z2 ? 1.0f : 0.0f).setInterpolator(k63Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: qp7
            public final /* synthetic */ up7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                boolean z4 = z3;
                up7 up7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            up7Var.m1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            up7Var.l1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            up7Var.n1.setVisibility(4);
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
        oa6 oa6Var = this.p1;
        ImageView imageView = this.G1;
        if (isEmpty) {
            op8.t(imageView.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f), k63.h, 420L);
            oa6Var.setText("");
            D0(true);
            return;
        }
        op8.t(imageView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), k63.h, 420L);
        imageView.setImageDrawable(new tj2(pl.M(30.0f), pl.M(3.0f), wtb.v0(wtb.m5, this.H0)));
        oa6Var.setText("");
        D0(true);
        v65 v65Var = new v65(this, str, (byte) 11);
        byte b = 0;
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) jx2.r(this.a).l0.get(fc8.i(str, false));
        if (tL_contact == null) {
            TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
            tL_contacts_resolvePhone.phone = fc8.i(str, false);
            this.R1 = ConnectionsManager.getInstance(this.a).sendRequest(tL_contacts_resolvePhone, new rp7(this, v65Var, b));
        } else {
            TLRPC.User X1 = ah7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                v65Var.a(X1);
            } else {
                pj7.a0(this.a).a.b(new vh7(this, tL_contact, v65Var, (byte) 8));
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

    @Override // ly0
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        int i = wtb.G6;
        arrayList.add(new wub(this.i1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.j1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        int i2 = wtb.k6;
        arrayList.add(new wub(this.D1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        int i3 = wtb.l6;
        arrayList.add(new wub(this.D1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i3));
        arrayList.add(new wub(this.F1, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.H6));
        arrayList.add(new wub(this.F1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.F1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i3));
        return arrayList;
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        pl.f3(new np7(this, (byte) 0), 50L);
    }

    @Override // ly0
    public final void l0() {
        int themedColor;
        super.l0();
        try {
            RadialProgressView radialProgressView = this.N1;
            e eVar = this.B1;
            if (radialProgressView != null && eVar != null) {
                radialProgressView.setProgressColor(eVar.getThemedColor(wtb.Ji));
            }
            FrameLayout frameLayout = this.O1;
            if (frameLayout != null && eVar != null && ((themedColor = eVar.getThemedColor(wtb.Fi)) != this.S1 || this.T1 != wtb.I.o())) {
                this.T1 = wtb.I.o();
                this.S1 = themedColor;
                wtb.F1(frameLayout.getBackground(), themedColor, false);
                wtb.F1(frameLayout.getBackground(), otb.b(themedColor), true);
                frameLayout.invalidate();
            }
            ImageView imageView = this.G1;
            if (imageView == null || !(imageView.getDrawable() instanceof tj2)) {
                return;
            }
            ((tj2) imageView.getDrawable()).b(wtb.v0(wtb.m5, this.H0));
            imageView.invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.v1) {
            this.v1 = false;
            return;
        }
        this.t1 = true;
        this.D1.setText(((e03) this.q1.get(i)).c);
        this.t1 = false;
    }

    @Override // ly0, android.app.Dialog
    public final void show() {
        super.show();
        this.i1.getEditText().requestFocus();
        this.i1.getEditText().setSelection(this.i1.getEditText().length());
        pl.f3(new np7(this, (byte) 1), 50L);
    }

    @Override // ly0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.E7));
        hashSet.add(Integer.valueOf(wtb.D7));
        hashSet.add(Integer.valueOf(wtb.l6));
        hashSet.add(Integer.valueOf(wtb.H6));
    }

    public final void y0() {
        this.w1 = true;
        pl.V3(this.M1, false, 0.5f, true, true);
        pl.V3(this.N1, true, 0.5f, true, true);
        String str = "+" + this.D1.getText().toString() + this.F1.getText().toString();
        String obj = this.i1.getEditText().getText().toString();
        String obj2 = this.j1.getEditText().getText().toString();
        hz7 hz7Var = this.n1;
        String obj3 = hz7Var.getVisibility() == 0 ? hz7Var.getEditText().getText().toString() : "";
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
        ConnectionsManager.getInstance(this.a).bindRequestToGuid(ConnectionsManager.getInstance(this.a).sendRequest(tL_contacts_importContacts, new ga5(this, tL_inputPhoneContact, tL_contacts_importContacts, (byte) 23), 2), this.C1);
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
