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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hz7 extends h01 implements AdapterView.OnItemSelectedListener {
    public String A1;
    public boolean B1;
    public String C1;
    public String D1;
    public final e E1;
    public final int F1;
    public final gz7 G1;
    public final View H1;
    public final gz7 I1;
    public final ImageView J1;
    public final dl2 K1;
    public final TextView L1;
    public final LinearLayout M1;
    public int N1;
    public final zz0 O1;
    public final TextView P1;
    public final RadialProgressView Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public String T1;
    public int U1;
    public int V1;
    public boolean W1;
    public final LinearLayout k1;
    public final ca8 l1;
    public final ca8 m1;
    public final FrameLayout n1;
    public final View o1;
    public final d81 p1;
    public final ca8 q1;
    public final da8 r1;
    public final tj6 s1;
    public final ArrayList t1;
    public final HashMap u1;
    public final HashMap v1;
    public boolean w1;
    public boolean x1;
    public boolean y1;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x069e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x06b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hz7(e eVar, Context context) {
        super(context, true);
        String str;
        String str2;
        int i;
        c33 c33Var;
        TelephonyManager telephonyManager;
        final byte b = 1;
        this.t1 = new ArrayList();
        this.u1 = new HashMap();
        this.v1 = new HashMap();
        this.U1 = -1;
        E();
        this.y = true;
        this.R0 = true;
        this.F1 = ConnectionsManager.generateClassGuid();
        this.E1 = eVar;
        Context context2 = getContext();
        int i2 = 4;
        final char c = 4;
        new s13(context2, 1).setVisibility(4);
        ScrollView scrollView = new ScrollView(context2);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.k1 = linearLayout;
        final byte b2 = 0;
        linearLayout.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        this.k1.setOrientation(1);
        scrollView.addView(this.k1, eff.x(-1, -2, 51));
        this.k1.setOnTouchListener(new v72((byte) 10));
        FrameLayout frameLayout = new FrameLayout(context2);
        this.k1.addView(frameLayout, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        ca8 ca8Var = new ca8(context2);
        this.l1 = ca8Var;
        ca8Var.getEditText().setInputType(49152);
        byte b3 = 5;
        this.l1.getEditText().setImeOptions(5);
        this.l1.setHint(uo6.M0(2131750612, null));
        if (this.C1 != null) {
            this.l1.getEditText().setText(this.C1);
            this.C1 = null;
        }
        frameLayout.addView(this.l1, eff.d(-1, 58.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.l1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: dz7
            public final /* synthetic */ hz7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b4 = b;
                hz7 hz7Var = this.b;
                switch (b4) {
                    case 0:
                        if (i3 == 5) {
                            hz7Var.G1.requestFocus();
                            gz7 gz7Var = hz7Var.G1;
                            gz7Var.setSelection(gz7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            hz7Var.m1.requestFocus();
                            hz7Var.m1.getEditText().setSelection(hz7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            hz7Var.G1.requestFocus();
                            gz7 gz7Var2 = hz7Var.G1;
                            gz7Var2.setSelection(gz7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            hz7Var.I1.requestFocus();
                            gz7 gz7Var3 = hz7Var.I1;
                            gz7Var3.setSelection(gz7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            hz7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        ca8 ca8Var2 = new ca8(context2);
        this.m1 = ca8Var2;
        ca8Var2.setBackground(null);
        this.m1.getEditText().setInputType(49152);
        this.m1.getEditText().setImeOptions(5);
        this.m1.setHint(uo6.M0(2131748671, null));
        if (this.D1 != null) {
            this.m1.getEditText().setText(this.D1);
            this.D1 = null;
        }
        frameLayout.addView(this.m1, eff.d(-1, 58.0f, 51, 0.0f, 68.0f, 0.0f, 0.0f));
        final byte b4 = 2;
        this.m1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: dz7
            public final /* synthetic */ hz7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b42 = b4;
                hz7 hz7Var = this.b;
                switch (b42) {
                    case 0:
                        if (i3 == 5) {
                            hz7Var.G1.requestFocus();
                            gz7 gz7Var = hz7Var.G1;
                            gz7Var.setSelection(gz7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            hz7Var.m1.requestFocus();
                            hz7Var.m1.getEditText().setSelection(hz7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            hz7Var.G1.requestFocus();
                            gz7 gz7Var2 = hz7Var.G1;
                            gz7Var2.setSelection(gz7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            hz7Var.I1.requestFocus();
                            gz7 gz7Var3 = hz7Var.I1;
                            gz7Var3.setSelection(gz7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            hz7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        da8 da8Var = new da8(context2, null);
        this.r1 = da8Var;
        da8Var.addView(linearLayout2, eff.d(-1, -2.0f, 16, 4.0f, 8.0f, 16.0f, 8.0f));
        this.r1.setText(uo6.M0(2131746855, null));
        this.k1.addView(this.r1, eff.k(0.0f, 12.0f, 0.0f, 6.0f, -1, 58));
        tj6 tj6Var = new tj6(context2, null);
        this.s1 = tj6Var;
        tj6Var.setTextSize(1, 12.0f);
        f8c.X(this.s1, d7c.s6, this.K0);
        f8c.G(this.s1, d7c.Rc, this.K0);
        this.k1.addView(this.s1, eff.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context2);
        zz0 zz0Var = new zz0(context2, (byte) 5);
        this.O1 = zz0Var;
        zz0Var.setTextSize(1, 16.0f);
        this.O1.setFocusable(false);
        this.O1.setGravity(17);
        final byte b5 = 2;
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: cz7
            public final /* synthetic */ hz7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b6 = b5;
                hz7 hz7Var = this.b;
                switch (b6) {
                    case 0:
                        hz7Var.dismiss();
                        nd1.q0(LaunchActivity.N1, 1, new mo4(hz7Var, (byte) 21));
                        break;
                    case 1:
                        e eVar2 = hz7Var.E1;
                        if (!hz7Var.z1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (hz7Var.l1.getEditText().length() != 0) {
                                if (hz7Var.G1.length() != 0) {
                                    if (hz7Var.I1.length() != 0) {
                                        if (!hz7Var.K1.a.q) {
                                            hz7Var.z0();
                                            break;
                                        } else {
                                            zif.c(R.raw.permission_request_contacts, 2131746872, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new bi7(hz7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        cn.D3(hz7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    cn.D3(hz7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                cn.D3(hz7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        g33 g33Var = new g33(null, true);
                        g33Var.r = new jo4(hz7Var, (byte) 22);
                        hz7Var.E1.showAsSheet(g33Var);
                        break;
                    default:
                        hz7Var.K1.a(!r5.a.q, true);
                        hz7Var.F0(true);
                        break;
                }
            }
        });
        int M = cn.M(6.0f);
        int i3 = d7c.c6;
        int v0 = d7c.v0(null, i3, false);
        k3a h0 = d7c.h0(M, M, M, M, 0, v0, v0);
        b8c M2 = f8c.M(i3);
        frameLayout2.setBackground(h0);
        f8c.j(frameLayout2, h0, null, M2, null);
        frameLayout2.addView(this.O1, eff.e(-1, -2, 16));
        linearLayout2.addView(frameLayout2, eff.o(42, -1));
        TextView textView = new TextView(context2);
        this.S1 = textView;
        textView.setText("+");
        this.S1.setTextSize(1, 16.0f);
        this.S1.setFocusable(false);
        linearLayout2.addView(this.S1, eff.o(-2, -2));
        gz7 gz7Var = new gz7(this, context2, b2);
        this.G1 = gz7Var;
        int i4 = d7c.A6;
        f8c.X(gz7Var, i4, null);
        this.G1.setInputType(3);
        this.G1.setCursorSize(cn.M(20.0f));
        this.G1.setCursorWidth(1.5f);
        this.G1.setPadding(cn.M(10.0f), 0, 0, 0);
        this.G1.setTextSize(1, 16.0f);
        this.G1.setMaxLines(1);
        this.G1.setGravity(19);
        this.G1.setImeOptions(268435461);
        this.G1.setBackground(null);
        this.G1.setContentDescription(uo6.M0(2131748379, null));
        linearLayout2.addView(this.G1, eff.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        this.G1.addTextChangedListener(new ms6(this, b3));
        final byte b6 = 3;
        this.G1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: dz7
            public final /* synthetic */ hz7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b42 = b6;
                hz7 hz7Var = this.b;
                switch (b42) {
                    case 0:
                        if (i32 == 5) {
                            hz7Var.G1.requestFocus();
                            gz7 gz7Var2 = hz7Var.G1;
                            gz7Var2.setSelection(gz7Var2.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            hz7Var.m1.requestFocus();
                            hz7Var.m1.getEditText().setSelection(hz7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            hz7Var.G1.requestFocus();
                            gz7 gz7Var22 = hz7Var.G1;
                            gz7Var22.setSelection(gz7Var22.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            hz7Var.I1.requestFocus();
                            gz7 gz7Var3 = hz7Var.I1;
                            gz7Var3.setSelection(gz7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            hz7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.H1 = new View(context2);
        LinearLayout.LayoutParams k = eff.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, cn.M(0.5f));
        linearLayout2.addView(this.H1, k);
        gz7 gz7Var2 = new gz7(this, context2, b);
        this.I1 = gz7Var2;
        f8c.X(gz7Var2, i4, null);
        this.I1.setInputType(3);
        this.I1.setPadding(0, 0, 0, 0);
        this.I1.setCursorSize(cn.M(20.0f));
        this.I1.setCursorWidth(1.5f);
        this.I1.setTextSize(1, 16.0f);
        this.I1.setMaxLines(1);
        this.I1.setGravity(19);
        this.I1.setImeOptions(268435461);
        this.I1.setBackground(null);
        this.I1.setContentDescription(uo6.M0(2131746855, null));
        linearLayout2.addView(this.I1, eff.o(-1, 36));
        this.I1.addTextChangedListener(new oo2(this, (byte) 2));
        this.I1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: dz7
            public final /* synthetic */ hz7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b42 = c;
                hz7 hz7Var = this.b;
                switch (b42) {
                    case 0:
                        if (i32 == 5) {
                            hz7Var.G1.requestFocus();
                            gz7 gz7Var22 = hz7Var.G1;
                            gz7Var22.setSelection(gz7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            hz7Var.m1.requestFocus();
                            hz7Var.m1.getEditText().setSelection(hz7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            hz7Var.G1.requestFocus();
                            gz7 gz7Var222 = hz7Var.G1;
                            gz7Var222.setSelection(gz7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            hz7Var.I1.requestFocus();
                            gz7 gz7Var3 = hz7Var.I1;
                            gz7Var3.setSelection(gz7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            hz7Var.R1.callOnClick();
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
        this.r1.addView(this.J1, eff.d(24, 24.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        dl2 dl2Var = new dl2(21, this.K0, context2);
        this.K1 = dl2Var;
        dl2Var.b(d7c.b7, d7c.d7, d7c.e7);
        this.K1.setDrawUnchecked(true);
        this.K1.a(false, false);
        this.K1.setDrawBackgroundAsArc(10);
        TextView textView2 = new TextView(context2);
        this.L1 = textView2;
        f8c.X(textView2, i4, this.K0);
        this.L1.setTextSize(1, 14.0f);
        this.L1.setText(uo6.M0(2131754438, null));
        LinearLayout linearLayout3 = new LinearLayout(context2);
        this.M1 = linearLayout3;
        linearLayout3.setOrientation(0);
        this.M1.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(8.0f));
        this.M1.addView(this.K1, eff.t(21, 21, 16, 0, 0, 9, 0));
        this.M1.addView(this.L1, eff.r(-2, -2, 16));
        final byte b7 = 3;
        this.M1.setOnClickListener(new View.OnClickListener(this) { // from class: cz7
            public final /* synthetic */ hz7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b62 = b7;
                hz7 hz7Var = this.b;
                switch (b62) {
                    case 0:
                        hz7Var.dismiss();
                        nd1.q0(LaunchActivity.N1, 1, new mo4(hz7Var, (byte) 21));
                        break;
                    case 1:
                        e eVar2 = hz7Var.E1;
                        if (!hz7Var.z1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (hz7Var.l1.getEditText().length() != 0) {
                                if (hz7Var.G1.length() != 0) {
                                    if (hz7Var.I1.length() != 0) {
                                        if (!hz7Var.K1.a.q) {
                                            hz7Var.z0();
                                            break;
                                        } else {
                                            zif.c(R.raw.permission_request_contacts, 2131746872, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new bi7(hz7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        cn.D3(hz7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    cn.D3(hz7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                cn.D3(hz7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        g33 g33Var = new g33(null, true);
                        g33Var.r = new jo4(hz7Var, (byte) 22);
                        hz7Var.E1.showAsSheet(g33Var);
                        break;
                    default:
                        hz7Var.K1.a(!r5.a.q, true);
                        hz7Var.F0(true);
                        break;
                }
            }
        });
        this.M1.setTranslationY(cn.M(-21.33f));
        this.M1.setPivotX(0.0f);
        slf.b(this.M1, 0.0125f, 1.2f);
        f8c.R(this.M1, d7c.W(d7c.u0(i3, this.K0), 6, 6), null, f8c.M(i3), this.K0);
        this.k1.addView(this.M1, eff.k(0.0f, 5.0f, 0.0f, 0.0f, -2, -2));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n1 = frameLayout3;
        frameLayout3.setTranslationY(cn.M(-10.665f));
        this.k1.addView(this.n1, eff.k(0.0f, 6.0f, 0.0f, -6.0f, -1, -2));
        View view = new View(context2);
        this.o1 = view;
        f8c.h(d7c.X6, this.K0, view);
        this.n1.addView(this.o1, eff.d(-1, 1.0f / cn.p, 48, 0.0f, 6.0f, 0.0f, 0.0f));
        d81 d81Var = new d81(this.K0, context2, false);
        this.p1 = d81Var;
        d81Var.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("QR");
        spannableStringBuilder.setSpan(new nr2(R.drawable.header_qr_24, 0), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) uo6.M0(2131754441, null));
        this.p1.i(spannableStringBuilder, false, true);
        this.p1.setOnClickListener(new View.OnClickListener(this) { // from class: cz7
            public final /* synthetic */ hz7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b62 = b2;
                hz7 hz7Var = this.b;
                switch (b62) {
                    case 0:
                        hz7Var.dismiss();
                        nd1.q0(LaunchActivity.N1, 1, new mo4(hz7Var, (byte) 21));
                        break;
                    case 1:
                        e eVar2 = hz7Var.E1;
                        if (!hz7Var.z1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (hz7Var.l1.getEditText().length() != 0) {
                                if (hz7Var.G1.length() != 0) {
                                    if (hz7Var.I1.length() != 0) {
                                        if (!hz7Var.K1.a.q) {
                                            hz7Var.z0();
                                            break;
                                        } else {
                                            zif.c(R.raw.permission_request_contacts, 2131746872, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new bi7(hz7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        cn.D3(hz7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    cn.D3(hz7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                cn.D3(hz7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        g33 g33Var = new g33(null, true);
                        g33Var.r = new jo4(hz7Var, (byte) 22);
                        hz7Var.E1.showAsSheet(g33Var);
                        break;
                    default:
                        hz7Var.K1.a(!r5.a.q, true);
                        hz7Var.F0(true);
                        break;
                }
            }
        });
        this.n1.addView(this.p1, eff.d(-1, 48.0f, 48, 0.0f, 12.0f, 0.0f, 0.0f));
        ca8 ca8Var3 = new ca8(context2);
        this.q1 = ca8Var3;
        ca8Var3.setBackground(null);
        this.q1.getEditText().setInputType(49152);
        this.q1.getEditText().setImeOptions(5);
        this.q1.setHint(uo6.M0(2131746214, null));
        this.n1.addView(this.q1, eff.d(-1, 58.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        this.q1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: dz7
            public final /* synthetic */ hz7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView22, int i32, KeyEvent keyEvent) {
                byte b42 = b2;
                hz7 hz7Var = this.b;
                switch (b42) {
                    case 0:
                        if (i32 == 5) {
                            hz7Var.G1.requestFocus();
                            gz7 gz7Var22 = hz7Var.G1;
                            gz7Var22.setSelection(gz7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            hz7Var.m1.requestFocus();
                            hz7Var.m1.getEditText().setSelection(hz7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            hz7Var.G1.requestFocus();
                            gz7 gz7Var222 = hz7Var.G1;
                            gz7Var222.setSelection(gz7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            hz7Var.I1.requestFocus();
                            gz7 gz7Var3 = hz7Var.I1;
                            gz7Var3.setSelection(gz7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            hz7Var.R1.callOnClick();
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
                c33 c33Var2 = new c33();
                c33Var2.a = split[2];
                c33Var2.c = split[0];
                c33Var2.d = split[1];
                this.t1.add(0, c33Var2);
                List list = (List) this.u1.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.u1;
                    String str3 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str3, arrayList);
                    list = arrayList;
                }
                list.add(c33Var2);
                if (split.length > 3) {
                    this.v1.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        Collections.sort(this.t1, Comparator$-CC.comparing(new m20((byte) 15)));
        if (TextUtils.isEmpty(this.A1)) {
            try {
                telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
            if (telephonyManager != null) {
                str = telephonyManager.getSimCountryIso().toUpperCase();
                if (str != null && (str2 = (String) hashMap.get(str)) != null) {
                    i = 0;
                    while (true) {
                        if (i < this.t1.size()) {
                            c33Var = null;
                            break;
                        } else {
                            if (Objects.equals(((c33) this.t1.get(i)).a, str2)) {
                                c33Var = (c33) this.t1.get(i);
                                break;
                            }
                            i++;
                        }
                    }
                    if (c33Var != null) {
                        this.G1.setText(c33Var.c);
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
                if (c33Var != null) {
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
        this.P1.setText(uo6.M0(2131751674, null));
        TextView textView4 = this.P1;
        e eVar2 = this.E1;
        int i5 = d7c.Bi;
        textView4.setTextColor(eVar2.getThemedColor(i5));
        this.P1.setTextSize(1, 15.0f);
        this.P1.setTypeface(cn.o());
        slf.b(this.R1, 0.02f, 1.2f);
        RadialProgressView radialProgressView = new RadialProgressView(context2, null);
        this.Q1 = radialProgressView;
        radialProgressView.setSize(cn.M(20.0f));
        this.Q1.setProgressColor(this.E1.getThemedColor(i5));
        this.R1.addView(this.P1, eff.c(-1.0f, -1));
        this.R1.addView(this.Q1, eff.e(40, 40, 17));
        this.k1.addView(this.R1, eff.t(-1, 48, 0, 0, 8, 0, 4));
        cn.X3(this.P1, true, 1.0f, true, false);
        cn.X3(this.Q1, false, 1.0f, true, false);
        this.R1.setBackground(v6c.e(this.E1.getThemedColor(d7c.xi), 24.0f));
        this.R1.setOnClickListener(new View.OnClickListener(this) { // from class: cz7
            public final /* synthetic */ hz7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b62 = b;
                hz7 hz7Var = this.b;
                switch (b62) {
                    case 0:
                        hz7Var.dismiss();
                        nd1.q0(LaunchActivity.N1, 1, new mo4(hz7Var, (byte) 21));
                        break;
                    case 1:
                        e eVar22 = hz7Var.E1;
                        if (!hz7Var.z1 && eVar22 != null && eVar22.getParentActivity() != null) {
                            if (hz7Var.l1.getEditText().length() != 0) {
                                if (hz7Var.G1.length() != 0) {
                                    if (hz7Var.I1.length() != 0) {
                                        if (!hz7Var.K1.a.q) {
                                            hz7Var.z0();
                                            break;
                                        } else {
                                            zif.c(R.raw.permission_request_contacts, 2131746872, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new bi7(hz7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        cn.D3(hz7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    cn.D3(hz7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                cn.D3(hz7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        g33 g33Var = new g33(null, true);
                        g33Var.r = new jo4(hz7Var, (byte) 22);
                        hz7Var.E1.showAsSheet(g33Var);
                        break;
                    default:
                        hz7Var.K1.a(!r5.a.q, true);
                        hz7Var.F0(true);
                        break;
                }
            }
        });
        f8c.X(this.S1, d7c.A6, null);
        f8c.h(d7c.e6, null, this.H1);
        this.Q = scrollView;
        this.R = uo6.M0(2131747910, null);
        this.S = true;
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
            rk4.g(e, true);
        }
        if (!str.startsWith("+")) {
            if (user == null || TextUtils.isEmpty(user.phone)) {
                return "+".concat(str);
            }
            String str2 = user.phone;
            for (int i = 4; i >= 1; i--) {
                String substring = str2.substring(0, i);
                if (((String) hashMap.get(substring)) != null) {
                    return jz6.n("+", substring, str);
                }
            }
        }
        return str;
    }

    public final void B0(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        zz0 zz0Var = this.O1;
        if (isEmpty) {
            ViewPropertyAnimator animate = zz0Var.animate();
            k93 k93Var = k93.f;
            animate.setInterpolator(k93Var).translationY(cn.M(30.0f)).setDuration(150L);
            this.S1.animate().setInterpolator(k93Var).translationX(-cn.M(30.0f)).setDuration(150L);
            this.G1.animate().setInterpolator(k93Var).translationX(-cn.M(30.0f)).setDuration(150L);
            return;
        }
        zz0Var.animate().setInterpolator(cn.H).translationY(0.0f).setDuration(350L).start();
        ViewPropertyAnimator animate2 = this.S1.animate();
        k93 k93Var2 = k93.f;
        animate2.setInterpolator(k93Var2).translationX(0.0f).setDuration(150L);
        this.G1.animate().setInterpolator(k93Var2).translationX(0.0f).setDuration(150L);
        this.O1.setText(charSequence);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r8 != (-1)) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(String str, c33 c33Var) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = uo6.E0(c33Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0);
        }
        int i2 = 0;
        B0(s24.m(spannableStringBuilder, this.O1.getPaint().getFontMetricsInt(), false, null, 0));
        this.N1 = -1;
        gz7 gz7Var = this.I1;
        String replace = gz7Var.getText() != null ? gz7Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.v1;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.N1 != -1) {
                int selectionStart = gz7Var.getSelectionStart();
                int selectionEnd = gz7Var.getSelectionEnd();
                gz7Var.setHintText((String) null);
                gz7Var.setSelection(selectionStart, selectionEnd);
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
            int selectionStart2 = gz7Var.getSelectionStart();
            int selectionEnd2 = gz7Var.getSelectionEnd();
            gz7Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            gz7Var.setSelection(selectionStart2, selectionEnd2);
            this.N1 = i2;
        }
    }

    public final void D0(String str, boolean z) {
        this.A1 = str;
        this.B1 = z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TLRPC.User f = yuc.h(this.a).f();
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
                        String str3 = ((c33) list.get(0)).c;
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

    public final void E0(boolean z) {
        ViewPropertyAnimator translationY = this.M1.animate().translationY(z ? -cn.M(21.33f) : 0.0f);
        k93 k93Var = k93.h;
        k09.u(translationY, k93Var, 420L);
        this.n1.animate().translationY(z ? -cn.M(10.665f) : 0.0f).setInterpolator(k93Var).setDuration(420L).start();
    }

    public final void F0(boolean z) {
        boolean z2 = this.K1.a.q;
        final boolean z3 = !z2;
        d81 d81Var = this.p1;
        if (!z) {
            d81Var.animate().cancel();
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
        d81Var.setVisibility(0);
        ViewPropertyAnimator alpha = this.p1.animate().alpha(!z2 ? 1.0f : 0.0f);
        k93 k93Var = k93.h;
        final byte b = 0;
        alpha.setInterpolator(k93Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: ez7
            public final /* synthetic */ hz7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z4 = z3;
                hz7 hz7Var = this.b;
                switch (b2) {
                    case 0:
                        if (!z4) {
                            hz7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            hz7Var.o1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            hz7Var.q1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.o1.setVisibility(0);
        final byte b2 = 1;
        this.o1.animate().alpha(!z2 ? 1.0f : 0.0f).setInterpolator(k93Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: ez7
            public final /* synthetic */ hz7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z4 = z3;
                hz7 hz7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            hz7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            hz7Var.o1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            hz7Var.q1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.q1.setVisibility(0);
        final byte b3 = 2;
        this.q1.animate().alpha(z2 ? 1.0f : 0.0f).setInterpolator(k93Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: ez7
            public final /* synthetic */ hz7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                boolean z4 = z3;
                hz7 hz7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            hz7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            hz7Var.o1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            hz7Var.q1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
    }

    public final void G0(String str) {
        byte b = 1;
        if (this.U1 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.U1, true);
            this.U1 = -1;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        tj6 tj6Var = this.s1;
        ImageView imageView = this.J1;
        if (isEmpty) {
            k09.u(imageView.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f), k93.h, 420L);
            tj6Var.setText("");
            E0(true);
            return;
        }
        k09.u(imageView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), k93.h, 420L);
        imageView.setImageDrawable(new rm2(cn.M(30.0f), cn.M(3.0f), d7c.u0(d7c.g5, this.K0)));
        tj6Var.setText("");
        E0(true);
        byte b2 = 14;
        fe5 fe5Var = new fe5(this, str, b2);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) h03.r(this.a).o0.get(an8.i(str, false));
        if (tL_contact == null) {
            TLMethod_contacts_resolvePhone tLMethod_contacts_resolvePhone = new TLMethod_contacts_resolvePhone();
            tLMethod_contacts_resolvePhone.phone = an8.i(str, false);
            this.U1 = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_contacts_resolvePhone, new ao7(this, fe5Var, b));
        } else {
            TLRPC.User b22 = cq7.w1(this.a).b2(Long.valueOf(tL_contact.user_id));
            if (b22 != null) {
                fe5Var.a(b22);
            } else {
                qs7.a0(this.a).a.b(new gn7(this, tL_contact, fe5Var, b2));
            }
        }
    }

    public final void H0() {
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
            G0(replaceAll);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.T1 = null;
        G0(null);
    }

    @Override // h01
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        int i = d7c.A6;
        arrayList.add(new h8c(this.l1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.m1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        int i2 = d7c.e6;
        arrayList.add(new h8c(this.G1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        int i3 = d7c.f6;
        arrayList.add(new h8c(this.G1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i3));
        arrayList.add(new h8c(this.I1, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.B6));
        arrayList.add(new h8c(this.I1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.I1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i3));
        return arrayList;
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        cn.h3(new bz7(this, (byte) 0), 50L);
    }

    @Override // h01
    public final void l0() {
        int themedColor;
        super.l0();
        try {
            RadialProgressView radialProgressView = this.Q1;
            e eVar = this.E1;
            if (radialProgressView != null && eVar != null) {
                radialProgressView.setProgressColor(eVar.getThemedColor(d7c.Bi));
            }
            FrameLayout frameLayout = this.R1;
            if (frameLayout != null && eVar != null && ((themedColor = eVar.getThemedColor(d7c.xi)) != this.V1 || this.W1 != d7c.I.o())) {
                this.W1 = d7c.I.o();
                this.V1 = themedColor;
                d7c.G1(frameLayout.getBackground(), themedColor, false);
                d7c.G1(frameLayout.getBackground(), v6c.b(themedColor), true);
                frameLayout.invalidate();
            }
            ImageView imageView = this.J1;
            if (imageView == null || !(imageView.getDrawable() instanceof rm2)) {
                return;
            }
            ((rm2) imageView.getDrawable()).b(d7c.u0(d7c.g5, this.K0));
            imageView.invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.y1) {
            this.y1 = false;
            return;
        }
        this.w1 = true;
        this.G1.setText(((c33) this.t1.get(i)).c);
        this.w1 = false;
    }

    @Override // h01, android.app.Dialog
    public final void show() {
        super.show();
        this.l1.getEditText().requestFocus();
        this.l1.getEditText().setSelection(this.l1.getEditText().length());
        cn.h3(new bz7(this, (byte) 1), 50L);
    }

    @Override // h01
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.y7));
        hashSet.add(Integer.valueOf(d7c.x7));
        hashSet.add(Integer.valueOf(d7c.f6));
        hashSet.add(Integer.valueOf(d7c.B6));
    }

    public final void z0() {
        this.z1 = true;
        cn.X3(this.P1, false, 0.5f, true, true);
        cn.X3(this.Q1, true, 0.5f, true, true);
        String str = "+" + this.G1.getText().toString() + this.I1.getText().toString();
        String obj = this.l1.getEditText().getText().toString();
        String obj2 = this.m1.getEditText().getText().toString();
        ca8 ca8Var = this.q1;
        String obj3 = ca8Var.getVisibility() == 0 ? ca8Var.getEditText().getText().toString() : "";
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
        ConnectionsManager.getInstance(this.a).bindRequestToGuid(ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_contacts_importContacts, new vi5(this, tL_inputPhoneContact, tLMethod_contacts_importContacts, (byte) 23), 2), this.F1);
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
