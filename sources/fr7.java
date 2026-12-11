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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fr7 extends vy0 implements AdapterView.OnItemSelectedListener {
    public String A1;
    public final e B1;
    public final int C1;
    public final er7 D1;
    public final View E1;
    public final er7 F1;
    public final ImageView G1;
    public final mi2 H1;
    public final TextView I1;
    public final LinearLayout J1;
    public int K1;
    public final ny0 L1;
    public final TextView M1;
    public final RadialProgressView N1;
    public final FrameLayout O1;
    public final TextView P1;
    public String Q1;
    public int R1;
    public int S1;
    public boolean T1;
    public final LinearLayout h1;
    public final q18 i1;
    public final q18 j1;
    public final FrameLayout k1;
    public final View l1;
    public final l61 m1;
    public final q18 n1;
    public final r18 o1;
    public final hc6 p1;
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
    public fr7(e eVar, Context context) {
        super(context, true);
        String str;
        String str2;
        int i;
        k03 k03Var;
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
        new az2(context2, 1).setVisibility(4);
        ScrollView scrollView = new ScrollView(context2);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.h1 = linearLayout;
        final byte b2 = 0;
        linearLayout.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        this.h1.setOrientation(1);
        scrollView.addView(this.h1, b1f.x(-1, -2, 51));
        this.h1.setOnTouchListener(new y52((byte) 10));
        FrameLayout frameLayout = new FrameLayout(context2);
        this.h1.addView(frameLayout, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        q18 q18Var = new q18(context2);
        this.i1 = q18Var;
        q18Var.getEditText().setInputType(49152);
        this.i1.getEditText().setImeOptions(5);
        this.i1.setHint(jh6.M0(2131750648, null));
        if (this.z1 != null) {
            this.i1.getEditText().setText(this.z1);
            this.z1 = null;
        }
        frameLayout.addView(this.i1, b1f.d(-1, 58.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.i1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: br7
            public final /* synthetic */ fr7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b3 = b;
                fr7 fr7Var = this.b;
                switch (b3) {
                    case 0:
                        if (i3 == 5) {
                            fr7Var.D1.requestFocus();
                            er7 er7Var = fr7Var.D1;
                            er7Var.setSelection(er7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            fr7Var.j1.requestFocus();
                            fr7Var.j1.getEditText().setSelection(fr7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            fr7Var.D1.requestFocus();
                            er7 er7Var2 = fr7Var.D1;
                            er7Var2.setSelection(er7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            fr7Var.F1.requestFocus();
                            er7 er7Var3 = fr7Var.F1;
                            er7Var3.setSelection(er7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            fr7Var.O1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        q18 q18Var2 = new q18(context2);
        this.j1 = q18Var2;
        q18Var2.setBackground(null);
        this.j1.getEditText().setInputType(49152);
        this.j1.getEditText().setImeOptions(5);
        this.j1.setHint(jh6.M0(2131748759, null));
        if (this.A1 != null) {
            this.j1.getEditText().setText(this.A1);
            this.A1 = null;
        }
        frameLayout.addView(this.j1, b1f.d(-1, 58.0f, 51, 0.0f, 68.0f, 0.0f, 0.0f));
        final byte b3 = 2;
        this.j1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: br7
            public final /* synthetic */ fr7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b32 = b3;
                fr7 fr7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i3 == 5) {
                            fr7Var.D1.requestFocus();
                            er7 er7Var = fr7Var.D1;
                            er7Var.setSelection(er7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            fr7Var.j1.requestFocus();
                            fr7Var.j1.getEditText().setSelection(fr7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            fr7Var.D1.requestFocus();
                            er7 er7Var2 = fr7Var.D1;
                            er7Var2.setSelection(er7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            fr7Var.F1.requestFocus();
                            er7 er7Var3 = fr7Var.F1;
                            er7Var3.setSelection(er7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            fr7Var.O1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        r18 r18Var = new r18(context2, null);
        this.o1 = r18Var;
        r18Var.addView(linearLayout2, b1f.d(-1, -2.0f, 16, 4.0f, 8.0f, 16.0f, 8.0f));
        this.o1.setText(jh6.M0(2131746948, null));
        this.h1.addView(this.o1, b1f.k(0.0f, 12.0f, 0.0f, 6.0f, -1, 58));
        hc6 hc6Var = new hc6(context2, null);
        this.p1 = hc6Var;
        hc6Var.setTextSize(1, 12.0f);
        hxb.X(this.p1, jwb.y6, this.H0);
        hxb.G(this.p1, jwb.Xc, this.H0);
        this.h1.addView(this.p1, b1f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context2);
        ny0 ny0Var = new ny0(context2, (byte) 5);
        this.L1 = ny0Var;
        ny0Var.setTextSize(1, 16.0f);
        this.L1.setFocusable(false);
        this.L1.setGravity(17);
        final byte b4 = 2;
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: ar7
            public final /* synthetic */ fr7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                fr7 fr7Var = this.b;
                switch (b5) {
                    case 0:
                        fr7Var.dismiss();
                        wb1.k0(LaunchActivity.I1, 1, new dd3(fr7Var, (byte) 26));
                        break;
                    case 1:
                        e eVar2 = fr7Var.B1;
                        if (!fr7Var.w1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (fr7Var.i1.getEditText().length() != 0) {
                                if (fr7Var.D1.length() != 0) {
                                    if (fr7Var.F1.length() != 0) {
                                        if (!fr7Var.H1.a.q) {
                                            fr7Var.y0();
                                            break;
                                        } else {
                                            t4f.c(R.raw.permission_request_contacts, 2131746965, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new vn7(fr7Var, (byte) 3));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        am.C3(fr7Var.F1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    am.C3(fr7Var.D1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                am.C3(fr7Var.i1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        o03 o03Var = new o03(null, true);
                        o03Var.r = new w64(fr7Var, (byte) 22);
                        fr7Var.B1.showAsSheet(o03Var);
                        break;
                    default:
                        fr7Var.H1.a(!r5.a.q, true);
                        fr7Var.E0(true);
                        break;
                }
            }
        });
        int M = am.M(6.0f);
        int i3 = jwb.i6;
        int x0 = jwb.x0(null, i3, false);
        pg0 i0 = jwb.i0(M, M, M, M, 0, x0, x0);
        dxb M2 = hxb.M(i3);
        frameLayout2.setBackground(i0);
        hxb.j(frameLayout2, i0, null, M2, null);
        frameLayout2.addView(this.L1, b1f.e(-1, -2, 16));
        linearLayout2.addView(frameLayout2, b1f.o(42, -1));
        TextView textView = new TextView(context2);
        this.P1 = textView;
        textView.setText("+");
        this.P1.setTextSize(1, 16.0f);
        this.P1.setFocusable(false);
        linearLayout2.addView(this.P1, b1f.o(-2, -2));
        er7 er7Var = new er7(this, context2, b2);
        this.D1 = er7Var;
        int i4 = jwb.G6;
        hxb.X(er7Var, i4, null);
        this.D1.setInputType(3);
        this.D1.setCursorSize(am.M(20.0f));
        this.D1.setCursorWidth(1.5f);
        this.D1.setPadding(am.M(10.0f), 0, 0, 0);
        this.D1.setTextSize(1, 16.0f);
        this.D1.setMaxLines(1);
        this.D1.setGravity(19);
        this.D1.setImeOptions(268435461);
        this.D1.setBackground(null);
        this.D1.setContentDescription(jh6.M0(2131748467, null));
        linearLayout2.addView(this.D1, b1f.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        this.D1.addTextChangedListener(new rl6(this, c2));
        final byte b5 = 3;
        this.D1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: br7
            public final /* synthetic */ fr7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b32 = b5;
                fr7 fr7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            fr7Var.D1.requestFocus();
                            er7 er7Var2 = fr7Var.D1;
                            er7Var2.setSelection(er7Var2.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            fr7Var.j1.requestFocus();
                            fr7Var.j1.getEditText().setSelection(fr7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            fr7Var.D1.requestFocus();
                            er7 er7Var22 = fr7Var.D1;
                            er7Var22.setSelection(er7Var22.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            fr7Var.F1.requestFocus();
                            er7 er7Var3 = fr7Var.F1;
                            er7Var3.setSelection(er7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            fr7Var.O1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.E1 = new View(context2);
        LinearLayout.LayoutParams k = b1f.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, am.M(0.5f));
        linearLayout2.addView(this.E1, k);
        er7 er7Var2 = new er7(this, context2, b);
        this.F1 = er7Var2;
        hxb.X(er7Var2, i4, null);
        this.F1.setInputType(3);
        this.F1.setPadding(0, 0, 0, 0);
        this.F1.setCursorSize(am.M(20.0f));
        this.F1.setCursorWidth(1.5f);
        this.F1.setTextSize(1, 16.0f);
        this.F1.setMaxLines(1);
        this.F1.setGravity(19);
        this.F1.setImeOptions(268435461);
        this.F1.setBackground(null);
        this.F1.setContentDescription(jh6.M0(2131746948, null));
        linearLayout2.addView(this.F1, b1f.o(-1, 36));
        this.F1.addTextChangedListener(new yl2(this, (byte) 2));
        this.F1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: br7
            public final /* synthetic */ fr7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b32 = c;
                fr7 fr7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            fr7Var.D1.requestFocus();
                            er7 er7Var22 = fr7Var.D1;
                            er7Var22.setSelection(er7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            fr7Var.j1.requestFocus();
                            fr7Var.j1.getEditText().setSelection(fr7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            fr7Var.D1.requestFocus();
                            er7 er7Var222 = fr7Var.D1;
                            er7Var222.setSelection(er7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            fr7Var.F1.requestFocus();
                            er7 er7Var3 = fr7Var.F1;
                            er7Var3.setSelection(er7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            fr7Var.O1.callOnClick();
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
        this.o1.addView(this.G1, b1f.d(24, 24.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        mi2 mi2Var = new mi2(21, this.H0, context2);
        this.H1 = mi2Var;
        mi2Var.b(jwb.h7, jwb.j7, jwb.k7);
        this.H1.setDrawUnchecked(true);
        this.H1.a(false, false);
        this.H1.setDrawBackgroundAsArc(10);
        TextView textView2 = new TextView(context2);
        this.I1 = textView2;
        hxb.X(textView2, i4, this.H0);
        this.I1.setTextSize(1, 14.0f);
        this.I1.setText(jh6.M0(2131754438, null));
        LinearLayout linearLayout3 = new LinearLayout(context2);
        this.J1 = linearLayout3;
        linearLayout3.setOrientation(0);
        this.J1.setPadding(am.M(12.0f), am.M(8.0f), am.M(12.0f), am.M(8.0f));
        this.J1.addView(this.H1, b1f.t(21, 21, 16, 0, 0, 9, 0));
        this.J1.addView(this.I1, b1f.r(-2, -2, 16));
        final byte b6 = 3;
        this.J1.setOnClickListener(new View.OnClickListener(this) { // from class: ar7
            public final /* synthetic */ fr7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b6;
                fr7 fr7Var = this.b;
                switch (b52) {
                    case 0:
                        fr7Var.dismiss();
                        wb1.k0(LaunchActivity.I1, 1, new dd3(fr7Var, (byte) 26));
                        break;
                    case 1:
                        e eVar2 = fr7Var.B1;
                        if (!fr7Var.w1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (fr7Var.i1.getEditText().length() != 0) {
                                if (fr7Var.D1.length() != 0) {
                                    if (fr7Var.F1.length() != 0) {
                                        if (!fr7Var.H1.a.q) {
                                            fr7Var.y0();
                                            break;
                                        } else {
                                            t4f.c(R.raw.permission_request_contacts, 2131746965, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new vn7(fr7Var, (byte) 3));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        am.C3(fr7Var.F1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    am.C3(fr7Var.D1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                am.C3(fr7Var.i1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        o03 o03Var = new o03(null, true);
                        o03Var.r = new w64(fr7Var, (byte) 22);
                        fr7Var.B1.showAsSheet(o03Var);
                        break;
                    default:
                        fr7Var.H1.a(!r5.a.q, true);
                        fr7Var.E0(true);
                        break;
                }
            }
        });
        this.J1.setTranslationY(am.M(-21.33f));
        this.J1.setPivotX(0.0f);
        n7f.b(this.J1, 0.0125f, 1.2f);
        hxb.R(this.J1, jwb.Y(jwb.w0(i3, this.H0), 6, 6), null, hxb.M(i3), this.H0);
        this.h1.addView(this.J1, b1f.k(0.0f, 5.0f, 0.0f, 0.0f, -2, -2));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.k1 = frameLayout3;
        frameLayout3.setTranslationY(am.M(-10.665f));
        this.h1.addView(this.k1, b1f.k(0.0f, 6.0f, 0.0f, -6.0f, -1, -2));
        View view = new View(context2);
        this.l1 = view;
        hxb.h(jwb.d7, this.H0, view);
        this.k1.addView(this.l1, b1f.d(-1, 1.0f / am.p, 48, 0.0f, 6.0f, 0.0f, 0.0f));
        l61 l61Var = new l61(this.H0, context2, false);
        this.m1 = l61Var;
        l61Var.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("QR");
        spannableStringBuilder.setSpan(new wo2(R.drawable.header_qr_24, 0), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) jh6.M0(2131754441, null));
        this.m1.i(spannableStringBuilder, false, true);
        this.m1.setOnClickListener(new View.OnClickListener(this) { // from class: ar7
            public final /* synthetic */ fr7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b2;
                fr7 fr7Var = this.b;
                switch (b52) {
                    case 0:
                        fr7Var.dismiss();
                        wb1.k0(LaunchActivity.I1, 1, new dd3(fr7Var, (byte) 26));
                        break;
                    case 1:
                        e eVar2 = fr7Var.B1;
                        if (!fr7Var.w1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (fr7Var.i1.getEditText().length() != 0) {
                                if (fr7Var.D1.length() != 0) {
                                    if (fr7Var.F1.length() != 0) {
                                        if (!fr7Var.H1.a.q) {
                                            fr7Var.y0();
                                            break;
                                        } else {
                                            t4f.c(R.raw.permission_request_contacts, 2131746965, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new vn7(fr7Var, (byte) 3));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        am.C3(fr7Var.F1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    am.C3(fr7Var.D1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                am.C3(fr7Var.i1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        o03 o03Var = new o03(null, true);
                        o03Var.r = new w64(fr7Var, (byte) 22);
                        fr7Var.B1.showAsSheet(o03Var);
                        break;
                    default:
                        fr7Var.H1.a(!r5.a.q, true);
                        fr7Var.E0(true);
                        break;
                }
            }
        });
        this.k1.addView(this.m1, b1f.d(-1, 48.0f, 48, 0.0f, 12.0f, 0.0f, 0.0f));
        q18 q18Var3 = new q18(context2);
        this.n1 = q18Var3;
        q18Var3.setBackground(null);
        this.n1.getEditText().setInputType(49152);
        this.n1.getEditText().setImeOptions(5);
        this.n1.setHint(jh6.M0(2131746308, null));
        this.k1.addView(this.n1, b1f.d(-1, 58.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        this.n1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: br7
            public final /* synthetic */ fr7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView22, int i32, KeyEvent keyEvent) {
                byte b32 = b2;
                fr7 fr7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            fr7Var.D1.requestFocus();
                            er7 er7Var22 = fr7Var.D1;
                            er7Var22.setSelection(er7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            fr7Var.j1.requestFocus();
                            fr7Var.j1.getEditText().setSelection(fr7Var.j1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            fr7Var.D1.requestFocus();
                            er7 er7Var222 = fr7Var.D1;
                            er7Var222.setSelection(er7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            fr7Var.F1.requestFocus();
                            er7 er7Var3 = fr7Var.F1;
                            er7Var3.setSelection(er7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            fr7Var.O1.callOnClick();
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
                k03 k03Var2 = new k03();
                k03Var2.a = split[2];
                k03Var2.c = split[0];
                k03Var2.d = split[1];
                this.q1.add(0, k03Var2);
                List list = (List) this.r1.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.r1;
                    String str3 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str3, arrayList);
                    list = arrayList;
                }
                list.add(k03Var2);
                if (split.length > 3) {
                    this.s1.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        Collections.sort(this.q1, Comparator$-CC.comparing(new g10((byte) 15)));
        if (TextUtils.isEmpty(this.x1)) {
            try {
                telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            } catch (Exception e2) {
                lf4.g(e2, true);
            }
            if (telephonyManager != null) {
                str = telephonyManager.getSimCountryIso().toUpperCase();
                if (str != null && (str2 = (String) hashMap.get(str)) != null) {
                    i = 0;
                    while (true) {
                        if (i < this.q1.size()) {
                            k03Var = null;
                            break;
                        } else {
                            if (Objects.equals(((k03) this.q1.get(i)).a, str2)) {
                                k03Var = (k03) this.q1.get(i);
                                break;
                            }
                            i++;
                        }
                    }
                    if (k03Var != null) {
                        this.D1.setText(k03Var.c);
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
                if (k03Var != null) {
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
        this.M1.setText(jh6.M0(2131751710, null));
        TextView textView4 = this.M1;
        e eVar2 = this.B1;
        int i5 = jwb.Hi;
        textView4.setTextColor(eVar2.getThemedColor(i5));
        this.M1.setTextSize(1, 15.0f);
        this.M1.setTypeface(am.o());
        n7f.b(this.O1, 0.02f, 1.2f);
        RadialProgressView radialProgressView = new RadialProgressView(context2, null);
        this.N1 = radialProgressView;
        radialProgressView.setSize(am.M(20.0f));
        this.N1.setProgressColor(this.B1.getThemedColor(i5));
        this.O1.addView(this.M1, b1f.c(-1.0f, -1));
        this.O1.addView(this.N1, b1f.e(40, 40, 17));
        this.h1.addView(this.O1, b1f.t(-1, 48, 0, 0, 8, 0, 4));
        am.W3(this.M1, true, 1.0f, true, false);
        am.W3(this.N1, false, 1.0f, true, false);
        this.O1.setBackground(awb.e(this.B1.getThemedColor(jwb.Di), 24.0f));
        this.O1.setOnClickListener(new View.OnClickListener(this) { // from class: ar7
            public final /* synthetic */ fr7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b;
                fr7 fr7Var = this.b;
                switch (b52) {
                    case 0:
                        fr7Var.dismiss();
                        wb1.k0(LaunchActivity.I1, 1, new dd3(fr7Var, (byte) 26));
                        break;
                    case 1:
                        e eVar22 = fr7Var.B1;
                        if (!fr7Var.w1 && eVar22 != null && eVar22.getParentActivity() != null) {
                            if (fr7Var.i1.getEditText().length() != 0) {
                                if (fr7Var.D1.length() != 0) {
                                    if (fr7Var.F1.length() != 0) {
                                        if (!fr7Var.H1.a.q) {
                                            fr7Var.y0();
                                            break;
                                        } else {
                                            t4f.c(R.raw.permission_request_contacts, 2131746965, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new vn7(fr7Var, (byte) 3));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        am.C3(fr7Var.F1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    am.C3(fr7Var.D1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                am.C3(fr7Var.i1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        o03 o03Var = new o03(null, true);
                        o03Var.r = new w64(fr7Var, (byte) 22);
                        fr7Var.B1.showAsSheet(o03Var);
                        break;
                    default:
                        fr7Var.H1.a(!r5.a.q, true);
                        fr7Var.E0(true);
                        break;
                }
            }
        });
        hxb.X(this.P1, jwb.G6, null);
        hxb.h(jwb.k6, null, this.E1);
        this.N = scrollView;
        this.O = jh6.M0(2131748003, null);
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
            lf4.g(e, true);
        }
        if (!str.startsWith("+")) {
            if (user == null || TextUtils.isEmpty(user.phone)) {
                return "+".concat(str);
            }
            String str2 = user.phone;
            for (int i = 4; i >= 1; i--) {
                String substring = str2.substring(0, i);
                if (((String) hashMap.get(substring)) != null) {
                    return ah4.y("+", substring, str);
                }
            }
        }
        return str;
    }

    public final void A0(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        ny0 ny0Var = this.L1;
        if (isEmpty) {
            ViewPropertyAnimator animate = ny0Var.animate();
            r63 r63Var = r63.f;
            animate.setInterpolator(r63Var).translationY(am.M(30.0f)).setDuration(150L);
            this.P1.animate().setInterpolator(r63Var).translationX(-am.M(30.0f)).setDuration(150L);
            this.D1.animate().setInterpolator(r63Var).translationX(-am.M(30.0f)).setDuration(150L);
            return;
        }
        ny0Var.animate().setInterpolator(am.H).translationY(0.0f).setDuration(350L).start();
        ViewPropertyAnimator animate2 = this.P1.animate();
        r63 r63Var2 = r63.f;
        animate2.setInterpolator(r63Var2).translationX(0.0f).setDuration(150L);
        this.D1.animate().setInterpolator(r63Var2).translationX(0.0f).setDuration(150L);
        this.L1.setText(charSequence);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r8 != (-1)) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0(String str, k03 k03Var) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = jh6.E0(k03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0);
        }
        int i2 = 0;
        A0(ay3.m(spannableStringBuilder, this.L1.getPaint().getFontMetricsInt(), false, null, 0));
        this.K1 = -1;
        er7 er7Var = this.F1;
        String replace = er7Var.getText() != null ? er7Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.s1;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.K1 != -1) {
                int selectionStart = er7Var.getSelectionStart();
                int selectionEnd = er7Var.getSelectionEnd();
                er7Var.setHintText((String) null);
                er7Var.setSelection(selectionStart, selectionEnd);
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
            int selectionStart2 = er7Var.getSelectionStart();
            int selectionEnd2 = er7Var.getSelectionEnd();
            er7Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            er7Var.setSelection(selectionStart2, selectionEnd2);
            this.K1 = i2;
        }
    }

    public final void C0(String str, boolean z) {
        this.x1 = str;
        this.y1 = z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TLRPC.User f = djc.h(this.a).f();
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
                        String str3 = ((k03) list.get(0)).c;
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
        ViewPropertyAnimator translationY = this.J1.animate().translationY(z ? -am.M(21.33f) : 0.0f);
        r63 r63Var = r63.h;
        zr8.t(translationY, r63Var, 420L);
        this.k1.animate().translationY(z ? -am.M(10.665f) : 0.0f).setInterpolator(r63Var).setDuration(420L).start();
    }

    public final void E0(boolean z) {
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
        r63 r63Var = r63.h;
        final byte b = 0;
        alpha.setInterpolator(r63Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: cr7
            public final /* synthetic */ fr7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z4 = z3;
                fr7 fr7Var = this.b;
                switch (b2) {
                    case 0:
                        if (!z4) {
                            fr7Var.m1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            fr7Var.l1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            fr7Var.n1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.l1.setVisibility(0);
        final byte b2 = 1;
        this.l1.animate().alpha(!z2 ? 1.0f : 0.0f).setInterpolator(r63Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: cr7
            public final /* synthetic */ fr7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z4 = z3;
                fr7 fr7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            fr7Var.m1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            fr7Var.l1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            fr7Var.n1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.n1.setVisibility(0);
        final byte b3 = 2;
        this.n1.animate().alpha(z2 ? 1.0f : 0.0f).setInterpolator(r63Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: cr7
            public final /* synthetic */ fr7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                boolean z4 = z3;
                fr7 fr7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            fr7Var.m1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            fr7Var.l1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            fr7Var.n1.setVisibility(4);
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
        hc6 hc6Var = this.p1;
        ImageView imageView = this.G1;
        if (isEmpty) {
            zr8.t(imageView.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f), r63.h, 420L);
            hc6Var.setText("");
            D0(true);
            return;
        }
        zr8.t(imageView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), r63.h, 420L);
        imageView.setImageDrawable(new bk2(am.M(30.0f), am.M(3.0f), jwb.w0(jwb.m5, this.H0)));
        hc6Var.setText("");
        D0(true);
        t75 t75Var = new t75(this, str, (byte) 13);
        byte b = 0;
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) px2.r(this.a).l0.get(qe8.i(str, false));
        if (tL_contact == null) {
            TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
            tL_contacts_resolvePhone.phone = qe8.i(str, false);
            this.R1 = ConnectionsManager.getInstance(this.a).sendRequest(tL_contacts_resolvePhone, new dr7(this, t75Var, b));
        } else {
            TLRPC.User X1 = li7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                t75Var.a(X1);
            } else {
                zk7.a0(this.a).a.b(new fi7(this, tL_contact, t75Var, (byte) 10));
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

    @Override // vy0
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        int i = jwb.G6;
        arrayList.add(new jxb(this.i1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.j1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        int i2 = jwb.k6;
        arrayList.add(new jxb(this.D1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        int i3 = jwb.l6;
        arrayList.add(new jxb(this.D1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i3));
        arrayList.add(new jxb(this.F1, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.H6));
        arrayList.add(new jxb(this.F1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.F1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i3));
        return arrayList;
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        am.g3(new zq7(this, (byte) 0), 50L);
    }

    @Override // vy0
    public final void l0() {
        int themedColor;
        super.l0();
        try {
            RadialProgressView radialProgressView = this.N1;
            e eVar = this.B1;
            if (radialProgressView != null && eVar != null) {
                radialProgressView.setProgressColor(eVar.getThemedColor(jwb.Hi));
            }
            FrameLayout frameLayout = this.O1;
            if (frameLayout != null && eVar != null && ((themedColor = eVar.getThemedColor(jwb.Di)) != this.S1 || this.T1 != jwb.I.o())) {
                this.T1 = jwb.I.o();
                this.S1 = themedColor;
                jwb.H1(frameLayout.getBackground(), themedColor, false);
                jwb.H1(frameLayout.getBackground(), awb.b(themedColor), true);
                frameLayout.invalidate();
            }
            ImageView imageView = this.G1;
            if (imageView == null || !(imageView.getDrawable() instanceof bk2)) {
                return;
            }
            ((bk2) imageView.getDrawable()).b(jwb.w0(jwb.m5, this.H0));
            imageView.invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.v1) {
            this.v1 = false;
            return;
        }
        this.t1 = true;
        this.D1.setText(((k03) this.q1.get(i)).c);
        this.t1 = false;
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        super.show();
        this.i1.getEditText().requestFocus();
        this.i1.getEditText().setSelection(this.i1.getEditText().length());
        am.g3(new zq7(this, (byte) 1), 50L);
    }

    @Override // vy0
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.E7));
        hashSet.add(Integer.valueOf(jwb.D7));
        hashSet.add(Integer.valueOf(jwb.l6));
        hashSet.add(Integer.valueOf(jwb.H6));
    }

    public final void y0() {
        this.w1 = true;
        am.W3(this.M1, false, 0.5f, true, true);
        am.W3(this.N1, true, 0.5f, true, true);
        String str = "+" + this.D1.getText().toString() + this.F1.getText().toString();
        String obj = this.i1.getEditText().getText().toString();
        String obj2 = this.j1.getEditText().getText().toString();
        q18 q18Var = this.n1;
        String obj3 = q18Var.getVisibility() == 0 ? q18Var.getEditText().getText().toString() : "";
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
        ConnectionsManager.getInstance(this.a).bindRequestToGuid(ConnectionsManager.getInstance(this.a).sendRequest(tL_contacts_importContacts, new zb5(this, tL_inputPhoneContact, tL_contacts_importContacts, (byte) 23), 2), this.C1);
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
