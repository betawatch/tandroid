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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jy7 extends jz0 implements AdapterView.OnItemSelectedListener {
    public String A1;
    public boolean B1;
    public String C1;
    public String D1;
    public final e E1;
    public final int F1;
    public final iy7 G1;
    public final View H1;
    public final iy7 I1;
    public final ImageView J1;
    public final ck2 K1;
    public final TextView L1;
    public final LinearLayout M1;
    public int N1;
    public final bz0 O1;
    public final TextView P1;
    public final RadialProgressView Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public String T1;
    public int U1;
    public int V1;
    public boolean W1;
    public final LinearLayout k1;
    public final k98 l1;
    public final k98 m1;
    public final FrameLayout n1;
    public final View o1;
    public final f71 p1;
    public final k98 q1;
    public final l98 r1;
    public final mi6 s1;
    public final ArrayList t1;
    public final HashMap u1;
    public final HashMap v1;
    public boolean w1;
    public boolean x1;
    public boolean y1;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:57:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0696 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x06a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jy7(e eVar, Context context) {
        super(context, true);
        String str;
        String str2;
        int i;
        c23 c23Var;
        TelephonyManager telephonyManager;
        final byte b = 1;
        this.t1 = new ArrayList();
        this.u1 = new HashMap();
        this.v1 = new HashMap();
        this.U1 = -1;
        D();
        this.y = true;
        this.R0 = true;
        this.F1 = ConnectionsManager.generateClassGuid();
        this.E1 = eVar;
        Context context2 = getContext();
        int i2 = 4;
        final char c = 4;
        char c2 = 4;
        new s03(context2, 1).setVisibility(4);
        ScrollView scrollView = new ScrollView(context2);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.k1 = linearLayout;
        final byte b2 = 0;
        linearLayout.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        this.k1.setOrientation(1);
        scrollView.addView(this.k1, zdf.x(-1, -2, 51));
        this.k1.setOnTouchListener(new a72((byte) 10));
        FrameLayout frameLayout = new FrameLayout(context2);
        this.k1.addView(frameLayout, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        k98 k98Var = new k98(context2);
        this.l1 = k98Var;
        k98Var.getEditText().setInputType(49152);
        this.l1.getEditText().setImeOptions(5);
        this.l1.setHint(on6.M0(2131750648, null));
        if (this.C1 != null) {
            this.l1.getEditText().setText(this.C1);
            this.C1 = null;
        }
        frameLayout.addView(this.l1, zdf.d(-1, 58.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.l1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: gy7
            public final /* synthetic */ jy7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b3 = b;
                jy7 jy7Var = this.b;
                switch (b3) {
                    case 0:
                        if (i3 == 5) {
                            jy7Var.G1.requestFocus();
                            iy7 iy7Var = jy7Var.G1;
                            iy7Var.setSelection(iy7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            jy7Var.m1.requestFocus();
                            jy7Var.m1.getEditText().setSelection(jy7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            jy7Var.G1.requestFocus();
                            iy7 iy7Var2 = jy7Var.G1;
                            iy7Var2.setSelection(iy7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            jy7Var.I1.requestFocus();
                            iy7 iy7Var3 = jy7Var.I1;
                            iy7Var3.setSelection(iy7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            jy7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        k98 k98Var2 = new k98(context2);
        this.m1 = k98Var2;
        k98Var2.setBackground(null);
        this.m1.getEditText().setInputType(49152);
        this.m1.getEditText().setImeOptions(5);
        this.m1.setHint(on6.M0(2131748714, null));
        if (this.D1 != null) {
            this.m1.getEditText().setText(this.D1);
            this.D1 = null;
        }
        frameLayout.addView(this.m1, zdf.d(-1, 58.0f, 51, 0.0f, 68.0f, 0.0f, 0.0f));
        final byte b3 = 2;
        this.m1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: gy7
            public final /* synthetic */ jy7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b32 = b3;
                jy7 jy7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i3 == 5) {
                            jy7Var.G1.requestFocus();
                            iy7 iy7Var = jy7Var.G1;
                            iy7Var.setSelection(iy7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            jy7Var.m1.requestFocus();
                            jy7Var.m1.getEditText().setSelection(jy7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            jy7Var.G1.requestFocus();
                            iy7 iy7Var2 = jy7Var.G1;
                            iy7Var2.setSelection(iy7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            jy7Var.I1.requestFocus();
                            iy7 iy7Var3 = jy7Var.I1;
                            iy7Var3.setSelection(iy7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            jy7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        l98 l98Var = new l98(context2, null);
        this.r1 = l98Var;
        l98Var.addView(linearLayout2, zdf.d(-1, -2.0f, 16, 4.0f, 8.0f, 16.0f, 8.0f));
        this.r1.setText(on6.M0(2131746896, null));
        this.k1.addView(this.r1, zdf.k(0.0f, 12.0f, 0.0f, 6.0f, -1, 58));
        mi6 mi6Var = new mi6(context2, null);
        this.s1 = mi6Var;
        mi6Var.setTextSize(1, 12.0f);
        m7c.X(this.s1, j6c.s6, this.K0);
        m7c.G(this.s1, j6c.Rc, this.K0);
        this.k1.addView(this.s1, zdf.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context2);
        bz0 bz0Var = new bz0(context2, (byte) 5);
        this.O1 = bz0Var;
        bz0Var.setTextSize(1, 16.0f);
        this.O1.setFocusable(false);
        this.O1.setGravity(17);
        final byte b4 = 2;
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: fy7
            public final /* synthetic */ jy7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                jy7 jy7Var = this.b;
                switch (b5) {
                    case 0:
                        jy7Var.dismiss();
                        qc1.q0(LaunchActivity.L1, 1, new kn4(jy7Var));
                        break;
                    case 1:
                        e eVar2 = jy7Var.E1;
                        if (!jy7Var.z1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (jy7Var.l1.getEditText().length() != 0) {
                                if (jy7Var.G1.length() != 0) {
                                    if (jy7Var.I1.length() != 0) {
                                        if (!jy7Var.K1.a.q) {
                                            jy7Var.x0();
                                            break;
                                        } else {
                                            uhf.c(R.raw.permission_request_contacts, 2131746913, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new hi7(jy7Var, (byte) 4));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        cm.C3(jy7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    cm.C3(jy7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                cm.C3(jy7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        g23 g23Var = new g23(null, true);
                        g23Var.r = new hn4(jy7Var, (byte) 21);
                        jy7Var.E1.showAsSheet(g23Var);
                        break;
                    default:
                        jy7Var.K1.a(!r5.a.q, true);
                        jy7Var.E0(true);
                        break;
                }
            }
        });
        int M = cm.M(6.0f);
        int i3 = j6c.c6;
        int v0 = j6c.v0(null, i3, false);
        w2a g0 = j6c.g0(M, M, M, M, 0, v0, v0);
        i7c M2 = m7c.M(i3);
        frameLayout2.setBackground(g0);
        m7c.j(frameLayout2, g0, null, M2, null);
        frameLayout2.addView(this.O1, zdf.e(-1, -2, 16));
        linearLayout2.addView(frameLayout2, zdf.o(42, -1));
        TextView textView = new TextView(context2);
        this.S1 = textView;
        textView.setText("+");
        this.S1.setTextSize(1, 16.0f);
        this.S1.setFocusable(false);
        linearLayout2.addView(this.S1, zdf.o(-2, -2));
        iy7 iy7Var = new iy7(this, context2, b2);
        this.G1 = iy7Var;
        int i4 = j6c.A6;
        m7c.X(iy7Var, i4, null);
        this.G1.setInputType(3);
        this.G1.setCursorSize(cm.M(20.0f));
        this.G1.setCursorWidth(1.5f);
        this.G1.setPadding(cm.M(10.0f), 0, 0, 0);
        this.G1.setTextSize(1, 16.0f);
        this.G1.setMaxLines(1);
        this.G1.setGravity(19);
        this.G1.setImeOptions(268435461);
        this.G1.setBackground(null);
        this.G1.setContentDescription(on6.M0(2131748422, null));
        linearLayout2.addView(this.G1, zdf.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        this.G1.addTextChangedListener(new xr6(this, c2));
        final byte b5 = 3;
        this.G1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: gy7
            public final /* synthetic */ jy7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b32 = b5;
                jy7 jy7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            jy7Var.G1.requestFocus();
                            iy7 iy7Var2 = jy7Var.G1;
                            iy7Var2.setSelection(iy7Var2.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            jy7Var.m1.requestFocus();
                            jy7Var.m1.getEditText().setSelection(jy7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            jy7Var.G1.requestFocus();
                            iy7 iy7Var22 = jy7Var.G1;
                            iy7Var22.setSelection(iy7Var22.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            jy7Var.I1.requestFocus();
                            iy7 iy7Var3 = jy7Var.I1;
                            iy7Var3.setSelection(iy7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            jy7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.H1 = new View(context2);
        LinearLayout.LayoutParams k = zdf.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, cm.M(0.5f));
        linearLayout2.addView(this.H1, k);
        iy7 iy7Var2 = new iy7(this, context2, b);
        this.I1 = iy7Var2;
        m7c.X(iy7Var2, i4, null);
        this.I1.setInputType(3);
        this.I1.setPadding(0, 0, 0, 0);
        this.I1.setCursorSize(cm.M(20.0f));
        this.I1.setCursorWidth(1.5f);
        this.I1.setTextSize(1, 16.0f);
        this.I1.setMaxLines(1);
        this.I1.setGravity(19);
        this.I1.setImeOptions(268435461);
        this.I1.setBackground(null);
        this.I1.setContentDescription(on6.M0(2131746896, null));
        linearLayout2.addView(this.I1, zdf.o(-1, 36));
        this.I1.addTextChangedListener(new nn2(this, (byte) 2));
        this.I1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: gy7
            public final /* synthetic */ jy7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b32 = c;
                jy7 jy7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            jy7Var.G1.requestFocus();
                            iy7 iy7Var22 = jy7Var.G1;
                            iy7Var22.setSelection(iy7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            jy7Var.m1.requestFocus();
                            jy7Var.m1.getEditText().setSelection(jy7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            jy7Var.G1.requestFocus();
                            iy7 iy7Var222 = jy7Var.G1;
                            iy7Var222.setSelection(iy7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            jy7Var.I1.requestFocus();
                            iy7 iy7Var3 = jy7Var.I1;
                            iy7Var3.setSelection(iy7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            jy7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        ImageView imageView = new ImageView(context2);
        this.J1 = imageView;
        imageView.setScaleX(0.5f);
        this.J1.setScaleY(0.5f);
        this.J1.setAlpha(0.0f);
        this.r1.addView(this.J1, zdf.d(24, 24.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        ck2 ck2Var = new ck2(21, this.K0, context2);
        this.K1 = ck2Var;
        ck2Var.b(j6c.b7, j6c.d7, j6c.e7);
        this.K1.setDrawUnchecked(true);
        this.K1.a(false, false);
        this.K1.setDrawBackgroundAsArc(10);
        TextView textView2 = new TextView(context2);
        this.L1 = textView2;
        m7c.X(textView2, i4, this.K0);
        this.L1.setTextSize(1, 14.0f);
        this.L1.setText(on6.M0(2131754438, null));
        LinearLayout linearLayout3 = new LinearLayout(context2);
        this.M1 = linearLayout3;
        linearLayout3.setOrientation(0);
        this.M1.setPadding(cm.M(12.0f), cm.M(8.0f), cm.M(12.0f), cm.M(8.0f));
        this.M1.addView(this.K1, zdf.t(21, 21, 16, 0, 0, 9, 0));
        this.M1.addView(this.L1, zdf.r(-2, -2, 16));
        final byte b6 = 3;
        this.M1.setOnClickListener(new View.OnClickListener(this) { // from class: fy7
            public final /* synthetic */ jy7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b6;
                jy7 jy7Var = this.b;
                switch (b52) {
                    case 0:
                        jy7Var.dismiss();
                        qc1.q0(LaunchActivity.L1, 1, new kn4(jy7Var));
                        break;
                    case 1:
                        e eVar2 = jy7Var.E1;
                        if (!jy7Var.z1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (jy7Var.l1.getEditText().length() != 0) {
                                if (jy7Var.G1.length() != 0) {
                                    if (jy7Var.I1.length() != 0) {
                                        if (!jy7Var.K1.a.q) {
                                            jy7Var.x0();
                                            break;
                                        } else {
                                            uhf.c(R.raw.permission_request_contacts, 2131746913, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new hi7(jy7Var, (byte) 4));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        cm.C3(jy7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    cm.C3(jy7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                cm.C3(jy7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        g23 g23Var = new g23(null, true);
                        g23Var.r = new hn4(jy7Var, (byte) 21);
                        jy7Var.E1.showAsSheet(g23Var);
                        break;
                    default:
                        jy7Var.K1.a(!r5.a.q, true);
                        jy7Var.E0(true);
                        break;
                }
            }
        });
        this.M1.setTranslationY(cm.M(-21.33f));
        this.M1.setPivotX(0.0f);
        nkf.b(this.M1, 0.0125f, 1.2f);
        m7c.R(this.M1, j6c.V(j6c.u0(i3, this.K0), 6, 6), null, m7c.M(i3), this.K0);
        this.k1.addView(this.M1, zdf.k(0.0f, 5.0f, 0.0f, 0.0f, -2, -2));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n1 = frameLayout3;
        frameLayout3.setTranslationY(cm.M(-10.665f));
        this.k1.addView(this.n1, zdf.k(0.0f, 6.0f, 0.0f, -6.0f, -1, -2));
        View view = new View(context2);
        this.o1 = view;
        m7c.h(j6c.X6, this.K0, view);
        this.n1.addView(this.o1, zdf.d(-1, 1.0f / cm.p, 48, 0.0f, 6.0f, 0.0f, 0.0f));
        f71 f71Var = new f71(this.K0, context2, false);
        this.p1 = f71Var;
        f71Var.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("QR");
        spannableStringBuilder.setSpan(new mq2(R.drawable.header_qr_24, 0), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) on6.M0(2131754441, null));
        this.p1.i(spannableStringBuilder, false, true);
        this.p1.setOnClickListener(new View.OnClickListener(this) { // from class: fy7
            public final /* synthetic */ jy7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b2;
                jy7 jy7Var = this.b;
                switch (b52) {
                    case 0:
                        jy7Var.dismiss();
                        qc1.q0(LaunchActivity.L1, 1, new kn4(jy7Var));
                        break;
                    case 1:
                        e eVar2 = jy7Var.E1;
                        if (!jy7Var.z1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (jy7Var.l1.getEditText().length() != 0) {
                                if (jy7Var.G1.length() != 0) {
                                    if (jy7Var.I1.length() != 0) {
                                        if (!jy7Var.K1.a.q) {
                                            jy7Var.x0();
                                            break;
                                        } else {
                                            uhf.c(R.raw.permission_request_contacts, 2131746913, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new hi7(jy7Var, (byte) 4));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        cm.C3(jy7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    cm.C3(jy7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                cm.C3(jy7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        g23 g23Var = new g23(null, true);
                        g23Var.r = new hn4(jy7Var, (byte) 21);
                        jy7Var.E1.showAsSheet(g23Var);
                        break;
                    default:
                        jy7Var.K1.a(!r5.a.q, true);
                        jy7Var.E0(true);
                        break;
                }
            }
        });
        this.n1.addView(this.p1, zdf.d(-1, 48.0f, 48, 0.0f, 12.0f, 0.0f, 0.0f));
        k98 k98Var3 = new k98(context2);
        this.q1 = k98Var3;
        k98Var3.setBackground(null);
        this.q1.getEditText().setInputType(49152);
        this.q1.getEditText().setImeOptions(5);
        this.q1.setHint(on6.M0(2131746256, null));
        this.n1.addView(this.q1, zdf.d(-1, 58.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        this.q1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: gy7
            public final /* synthetic */ jy7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView22, int i32, KeyEvent keyEvent) {
                byte b32 = b2;
                jy7 jy7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            jy7Var.G1.requestFocus();
                            iy7 iy7Var22 = jy7Var.G1;
                            iy7Var22.setSelection(iy7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            jy7Var.m1.requestFocus();
                            jy7Var.m1.getEditText().setSelection(jy7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            jy7Var.G1.requestFocus();
                            iy7 iy7Var222 = jy7Var.G1;
                            iy7Var222.setSelection(iy7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            jy7Var.I1.requestFocus();
                            iy7 iy7Var3 = jy7Var.I1;
                            iy7Var3.setSelection(iy7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            jy7Var.R1.callOnClick();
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
                c23 c23Var2 = new c23();
                c23Var2.a = split[2];
                c23Var2.c = split[0];
                c23Var2.d = split[1];
                this.t1.add(0, c23Var2);
                List list = (List) this.u1.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.u1;
                    String str3 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str3, arrayList);
                    list = arrayList;
                }
                list.add(c23Var2);
                if (split.length > 3) {
                    this.v1.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        Collections.sort(this.t1, Comparator$-CC.comparing(new m10((byte) 15)));
        if (TextUtils.isEmpty(this.A1)) {
            try {
                telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
            if (telephonyManager != null) {
                str = telephonyManager.getSimCountryIso().toUpperCase();
                if (str != null && (str2 = (String) hashMap.get(str)) != null) {
                    i = 0;
                    while (true) {
                        if (i < this.t1.size()) {
                            c23Var = null;
                            break;
                        } else {
                            if (Objects.equals(((c23) this.t1.get(i)).a, str2)) {
                                c23Var = (c23) this.t1.get(i);
                                break;
                            }
                            i++;
                        }
                    }
                    if (c23Var != null) {
                        this.G1.setText(c23Var.c);
                    }
                }
                if (this.G1.length() == 0) {
                    this.I1.setHintText((String) null);
                }
            }
            str = null;
            if (str != null) {
                i = 0;
                while (true) {
                    if (i < this.t1.size()) {
                    }
                    i++;
                }
                if (c23Var != null) {
                }
            }
            if (this.G1.length() == 0) {
            }
        } else {
            TLRPC.User f = this.E1.getUserConfig().f();
            if (this.A1.startsWith("+")) {
                this.G1.setText(this.A1.substring(1));
            } else if (this.B1 || f == null || TextUtils.isEmpty(f.phone)) {
                this.G1.setText(this.A1);
            } else {
                String str4 = f.phone;
                while (true) {
                    if (i2 < 1) {
                        break;
                    }
                    String substring = str4.substring(0, i2);
                    if (((List) this.u1.get(substring)) != null) {
                        this.G1.setText(substring);
                        break;
                    }
                    i2--;
                }
                this.I1.setText(this.A1);
            }
            this.A1 = null;
        }
        this.R1 = new FrameLayout(getContext());
        TextView textView3 = new TextView(context2);
        this.P1 = textView3;
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        this.P1.setGravity(17);
        this.P1.setLines(1);
        this.P1.setSingleLine(true);
        this.P1.setText(on6.M0(2131751710, null));
        TextView textView4 = this.P1;
        e eVar2 = this.E1;
        int i5 = j6c.Bi;
        textView4.setTextColor(eVar2.getThemedColor(i5));
        this.P1.setTextSize(1, 15.0f);
        this.P1.setTypeface(cm.o());
        nkf.b(this.R1, 0.02f, 1.2f);
        RadialProgressView radialProgressView = new RadialProgressView(context2, null);
        this.Q1 = radialProgressView;
        radialProgressView.setSize(cm.M(20.0f));
        this.Q1.setProgressColor(this.E1.getThemedColor(i5));
        this.R1.addView(this.P1, zdf.c(-1.0f, -1));
        this.R1.addView(this.Q1, zdf.e(40, 40, 17));
        this.k1.addView(this.R1, zdf.t(-1, 48, 0, 0, 8, 0, 4));
        cm.W3(this.P1, true, 1.0f, true, false);
        cm.W3(this.Q1, false, 1.0f, true, false);
        this.R1.setBackground(b6c.e(this.E1.getThemedColor(j6c.xi), 24.0f));
        this.R1.setOnClickListener(new View.OnClickListener(this) { // from class: fy7
            public final /* synthetic */ jy7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b;
                jy7 jy7Var = this.b;
                switch (b52) {
                    case 0:
                        jy7Var.dismiss();
                        qc1.q0(LaunchActivity.L1, 1, new kn4(jy7Var));
                        break;
                    case 1:
                        e eVar22 = jy7Var.E1;
                        if (!jy7Var.z1 && eVar22 != null && eVar22.getParentActivity() != null) {
                            if (jy7Var.l1.getEditText().length() != 0) {
                                if (jy7Var.G1.length() != 0) {
                                    if (jy7Var.I1.length() != 0) {
                                        if (!jy7Var.K1.a.q) {
                                            jy7Var.x0();
                                            break;
                                        } else {
                                            uhf.c(R.raw.permission_request_contacts, 2131746913, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new hi7(jy7Var, (byte) 4));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        cm.C3(jy7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    cm.C3(jy7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                cm.C3(jy7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        g23 g23Var = new g23(null, true);
                        g23Var.r = new hn4(jy7Var, (byte) 21);
                        jy7Var.E1.showAsSheet(g23Var);
                        break;
                    default:
                        jy7Var.K1.a(!r5.a.q, true);
                        jy7Var.E0(true);
                        break;
                }
            }
        });
        m7c.X(this.S1, j6c.A6, null);
        m7c.h(j6c.e6, null, this.H1);
        this.Q = scrollView;
        this.R = on6.M0(2131747951, null);
        this.S = true;
    }

    public static String y0(LaunchActivity launchActivity, TLRPC.User user, String str) {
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
            pj4.g(e, true);
        }
        if (!str.startsWith("+")) {
            if (user == null || TextUtils.isEmpty(user.phone)) {
                return "+".concat(str);
            }
            String str2 = user.phone;
            for (int i = 4; i >= 1; i--) {
                String substring = str2.substring(0, i);
                if (((String) hashMap.get(substring)) != null) {
                    return ny6.m("+", substring, str);
                }
            }
        }
        return str;
    }

    public final void A0(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        bz0 bz0Var = this.O1;
        if (isEmpty) {
            ViewPropertyAnimator animate = bz0Var.animate();
            i83 i83Var = i83.f;
            animate.setInterpolator(i83Var).translationY(cm.M(30.0f)).setDuration(150L);
            this.S1.animate().setInterpolator(i83Var).translationX(-cm.M(30.0f)).setDuration(150L);
            this.G1.animate().setInterpolator(i83Var).translationX(-cm.M(30.0f)).setDuration(150L);
            return;
        }
        bz0Var.animate().setInterpolator(cm.H).translationY(0.0f).setDuration(350L).start();
        ViewPropertyAnimator animate2 = this.S1.animate();
        i83 i83Var2 = i83.f;
        animate2.setInterpolator(i83Var2).translationX(0.0f).setDuration(150L);
        this.G1.animate().setInterpolator(i83Var2).translationX(0.0f).setDuration(150L);
        this.O1.setText(charSequence);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r8 != (-1)) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0(String str, c23 c23Var) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = on6.E0(c23Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0);
        }
        int i2 = 0;
        A0(m14.m(spannableStringBuilder, this.O1.getPaint().getFontMetricsInt(), false, null, 0));
        this.N1 = -1;
        iy7 iy7Var = this.I1;
        String replace = iy7Var.getText() != null ? iy7Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.v1;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.N1 != -1) {
                int selectionStart = iy7Var.getSelectionStart();
                int selectionEnd = iy7Var.getSelectionEnd();
                iy7Var.setHintText((String) null);
                iy7Var.setSelection(selectionStart, selectionEnd);
                this.N1 = -1;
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
        if (this.N1 != i2) {
            String str3 = (String) ((List) hashMap.get(str)).get(i2);
            int selectionStart2 = iy7Var.getSelectionStart();
            int selectionEnd2 = iy7Var.getSelectionEnd();
            iy7Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            iy7Var.setSelection(selectionStart2, selectionEnd2);
            this.N1 = i2;
        }
    }

    public final void C0(String str, boolean z) {
        this.A1 = str;
        this.B1 = z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TLRPC.User f = ztc.h(this.a).f();
        if (this.A1.startsWith("+")) {
            this.G1.setText(this.A1.substring(1));
        } else if (this.B1 || f == null || TextUtils.isEmpty(f.phone)) {
            this.G1.setText(this.A1);
        } else {
            String str2 = f.phone;
            int i = 4;
            while (true) {
                if (i >= 1) {
                    List list = (List) this.u1.get(str2.substring(0, i));
                    if (list == null || list.size() <= 0) {
                        i--;
                    } else {
                        String str3 = ((c23) list.get(0)).c;
                        this.G1.setText(str3);
                        if (str3.endsWith("0") && this.A1.startsWith("0")) {
                            this.A1 = this.A1.substring(1);
                        }
                    }
                } else {
                    Context context = a.b;
                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                    this.G1.setText(upperCase);
                    if (upperCase.endsWith("0") && this.A1.startsWith("0")) {
                        this.A1 = this.A1.substring(1);
                    }
                }
            }
            this.I1.setText(this.A1);
        }
        this.A1 = null;
    }

    public final void D0(boolean z) {
        ViewPropertyAnimator translationY = this.M1.animate().translationY(z ? -cm.M(21.33f) : 0.0f);
        i83 i83Var = i83.h;
        wz8.u(translationY, i83Var, 420L);
        this.n1.animate().translationY(z ? -cm.M(10.665f) : 0.0f).setInterpolator(i83Var).setDuration(420L).start();
    }

    public final void E0(boolean z) {
        boolean z2 = this.K1.a.q;
        final boolean z3 = !z2;
        f71 f71Var = this.p1;
        if (!z) {
            f71Var.animate().cancel();
            this.p1.setVisibility(!z2 ? 0 : 4);
            this.p1.setAlpha(!z2 ? 1.0f : 0.0f);
            this.o1.animate().cancel();
            this.o1.setVisibility(!z2 ? 0 : 8);
            this.o1.setAlpha(!z2 ? 1.0f : 0.0f);
            this.q1.animate().cancel();
            this.q1.setVisibility(z2 ? 0 : 4);
            this.q1.setAlpha(z2 ? 1.0f : 0.0f);
            return;
        }
        f71Var.setVisibility(0);
        ViewPropertyAnimator alpha = this.p1.animate().alpha(!z2 ? 1.0f : 0.0f);
        i83 i83Var = i83.h;
        final byte b = 0;
        alpha.setInterpolator(i83Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: hy7
            public final /* synthetic */ jy7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z4 = z3;
                jy7 jy7Var = this.b;
                switch (b2) {
                    case 0:
                        if (!z4) {
                            jy7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            jy7Var.o1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            jy7Var.q1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.o1.setVisibility(0);
        final byte b2 = 1;
        this.o1.animate().alpha(!z2 ? 1.0f : 0.0f).setInterpolator(i83Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: hy7
            public final /* synthetic */ jy7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z4 = z3;
                jy7 jy7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            jy7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            jy7Var.o1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            jy7Var.q1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.q1.setVisibility(0);
        final byte b3 = 2;
        this.q1.animate().alpha(z2 ? 1.0f : 0.0f).setInterpolator(i83Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: hy7
            public final /* synthetic */ jy7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                boolean z4 = z3;
                jy7 jy7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            jy7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            jy7Var.o1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            jy7Var.q1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
    }

    public final void F0(String str) {
        byte b = 1;
        if (this.U1 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.U1, true);
            this.U1 = -1;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        mi6 mi6Var = this.s1;
        ImageView imageView = this.J1;
        if (isEmpty) {
            wz8.u(imageView.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f), i83.h, 420L);
            mi6Var.setText("");
            D0(true);
            return;
        }
        wz8.u(imageView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), i83.h, 420L);
        imageView.setImageDrawable(new ql2(cm.M(30.0f), cm.M(3.0f), j6c.u0(j6c.g5, this.K0)));
        mi6Var.setText("");
        D0(true);
        cd5 cd5Var = new cd5(this, str, (byte) 13);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) gz2.r(this.a).o0.get(om8.i(str, false));
        if (tL_contact == null) {
            TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
            tL_contacts_resolvePhone.phone = om8.i(str, false);
            this.U1 = ConnectionsManager.getInstance(this.a).sendRequest(tL_contacts_resolvePhone, new ym7(this, cd5Var, b));
        } else {
            TLRPC.User X1 = ep7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                cd5Var.a(X1);
            } else {
                sr7.a0(this.a).a.b(new ln7((Object) this, (Object) tL_contact, (Object) cd5Var, (byte) 11));
            }
        }
    }

    public final void G0() {
        String replaceAll = (this.G1.getText().toString() + this.I1.getText().toString()).replaceAll("[^\\d]+", "");
        boolean z = false;
        for (int min = Math.min(3, replaceAll.length()); min >= 0; min--) {
            String substring = replaceAll.substring(0, min);
            List list = (List) this.u1.get(substring);
            if (list != null && !list.isEmpty()) {
                List list2 = (List) this.v1.get(substring);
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
        String str = this.T1;
        if (z) {
            if (TextUtils.equals(str, replaceAll)) {
                return;
            }
            this.T1 = replaceAll;
            F0(replaceAll);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.T1 = null;
        F0(null);
    }

    @Override // jz0
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        int i = j6c.A6;
        arrayList.add(new o7c(this.l1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.m1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        int i2 = j6c.e6;
        arrayList.add(new o7c(this.G1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        int i3 = j6c.f6;
        arrayList.add(new o7c(this.G1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(this.I1, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.B6));
        arrayList.add(new o7c(this.I1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.I1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i3));
        return arrayList;
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        super.dismiss();
        cm.g3(new ey7(this, (byte) 0), 50L);
    }

    @Override // jz0
    public final void k0() {
        int themedColor;
        super.k0();
        try {
            RadialProgressView radialProgressView = this.Q1;
            e eVar = this.E1;
            if (radialProgressView != null && eVar != null) {
                radialProgressView.setProgressColor(eVar.getThemedColor(j6c.Bi));
            }
            FrameLayout frameLayout = this.R1;
            if (frameLayout != null && eVar != null && ((themedColor = eVar.getThemedColor(j6c.xi)) != this.V1 || this.W1 != j6c.I.o())) {
                this.W1 = j6c.I.o();
                this.V1 = themedColor;
                j6c.F1(frameLayout.getBackground(), themedColor, false);
                j6c.F1(frameLayout.getBackground(), b6c.b(themedColor), true);
                frameLayout.invalidate();
            }
            ImageView imageView = this.J1;
            if (imageView == null || !(imageView.getDrawable() instanceof ql2)) {
                return;
            }
            ((ql2) imageView.getDrawable()).b(j6c.u0(j6c.g5, this.K0));
            imageView.invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.y1) {
            this.y1 = false;
            return;
        }
        this.w1 = true;
        this.G1.setText(((c23) this.t1.get(i)).c);
        this.w1 = false;
    }

    @Override // jz0, android.app.Dialog
    public final void show() {
        super.show();
        this.l1.getEditText().requestFocus();
        this.l1.getEditText().setSelection(this.l1.getEditText().length());
        cm.g3(new ey7(this, (byte) 1), 50L);
    }

    @Override // jz0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.y7));
        hashSet.add(Integer.valueOf(j6c.x7));
        hashSet.add(Integer.valueOf(j6c.f6));
        hashSet.add(Integer.valueOf(j6c.B6));
    }

    public final void x0() {
        this.z1 = true;
        cm.W3(this.P1, false, 0.5f, true, true);
        cm.W3(this.Q1, true, 0.5f, true, true);
        String str = "+" + this.G1.getText().toString() + this.I1.getText().toString();
        String obj = this.l1.getEditText().getText().toString();
        String obj2 = this.m1.getEditText().getText().toString();
        k98 k98Var = this.q1;
        String obj3 = k98Var.getVisibility() == 0 ? k98Var.getEditText().getText().toString() : "";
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
        ConnectionsManager.getInstance(this.a).bindRequestToGuid(ConnectionsManager.getInstance(this.a).sendRequest(tL_contacts_importContacts, new sh5(this, tL_inputPhoneContact, tL_contacts_importContacts, (byte) 26), 2), this.F1);
        if (this.K1.a.q) {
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
