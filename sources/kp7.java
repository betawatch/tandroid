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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kp7 extends sy0 implements AdapterView.OnItemSelectedListener {
    public String A1;
    public boolean B1;
    public String C1;
    public String D1;
    public final e E1;
    public final int F1;
    public final jp7 G1;
    public final View H1;
    public final jp7 I1;
    public final ImageView J1;
    public final xg2 K1;
    public final TextView L1;
    public final LinearLayout M1;
    public int N1;
    public final ky0 O1;
    public final TextView P1;
    public final RadialProgressView Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public String T1;
    public int U1;
    public int V1;
    public boolean W1;
    public final LinearLayout k1;
    public final l08 l1;
    public final l08 m1;
    public final FrameLayout n1;
    public final View o1;
    public final k61 p1;
    public final l08 q1;
    public final m08 r1;
    public final aa6 s1;
    public final ArrayList t1;
    public final HashMap u1;
    public final HashMap v1;
    public boolean w1;
    public boolean x1;
    public boolean y1;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:57:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x069b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0698 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x06aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kp7(e eVar, Context context) {
        super(context, true);
        String str;
        String str2;
        int i;
        oy2 oy2Var;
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
        new ex2(context2, 1).setVisibility(4);
        ScrollView scrollView = new ScrollView(context2);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.k1 = linearLayout;
        final byte b2 = 0;
        linearLayout.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        this.k1.setOrientation(1);
        scrollView.addView(this.k1, g2i.x(-1, -2, 51));
        this.k1.setOnTouchListener(new n42((byte) 10));
        FrameLayout frameLayout = new FrameLayout(context2);
        this.k1.addView(frameLayout, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        l08 l08Var = new l08(context2);
        this.l1 = l08Var;
        l08Var.getEditText().setInputType(49152);
        this.l1.getEditText().setImeOptions(5);
        this.l1.setHint(rf6.M0(2131750612, null));
        if (this.C1 != null) {
            this.l1.getEditText().setText(this.C1);
            this.C1 = null;
        }
        frameLayout.addView(this.l1, g2i.d(-1, 58.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.l1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: hp7
            public final /* synthetic */ kp7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b3 = b;
                kp7 kp7Var = this.b;
                switch (b3) {
                    case 0:
                        if (i3 == 5) {
                            kp7Var.G1.requestFocus();
                            jp7 jp7Var = kp7Var.G1;
                            jp7Var.setSelection(jp7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            kp7Var.m1.requestFocus();
                            kp7Var.m1.getEditText().setSelection(kp7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            kp7Var.G1.requestFocus();
                            jp7 jp7Var2 = kp7Var.G1;
                            jp7Var2.setSelection(jp7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            kp7Var.I1.requestFocus();
                            jp7 jp7Var3 = kp7Var.I1;
                            jp7Var3.setSelection(jp7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            kp7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        l08 l08Var2 = new l08(context2);
        this.m1 = l08Var2;
        l08Var2.setBackground(null);
        this.m1.getEditText().setInputType(49152);
        this.m1.getEditText().setImeOptions(5);
        this.m1.setHint(rf6.M0(2131748668, null));
        if (this.D1 != null) {
            this.m1.getEditText().setText(this.D1);
            this.D1 = null;
        }
        frameLayout.addView(this.m1, g2i.d(-1, 58.0f, 51, 0.0f, 68.0f, 0.0f, 0.0f));
        final byte b3 = 2;
        this.m1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: hp7
            public final /* synthetic */ kp7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b32 = b3;
                kp7 kp7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i3 == 5) {
                            kp7Var.G1.requestFocus();
                            jp7 jp7Var = kp7Var.G1;
                            jp7Var.setSelection(jp7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            kp7Var.m1.requestFocus();
                            kp7Var.m1.getEditText().setSelection(kp7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            kp7Var.G1.requestFocus();
                            jp7 jp7Var2 = kp7Var.G1;
                            jp7Var2.setSelection(jp7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            kp7Var.I1.requestFocus();
                            jp7 jp7Var3 = kp7Var.I1;
                            jp7Var3.setSelection(jp7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            kp7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        m08 m08Var = new m08(context2, null);
        this.r1 = m08Var;
        m08Var.addView(linearLayout2, g2i.d(-1, -2.0f, 16, 4.0f, 8.0f, 16.0f, 8.0f));
        this.r1.setText(rf6.M0(2131746822, null));
        this.k1.addView(this.r1, g2i.k(0.0f, 12.0f, 0.0f, 6.0f, -1, 58));
        aa6 aa6Var = new aa6(context2, null);
        this.s1 = aa6Var;
        aa6Var.setTextSize(1, 12.0f);
        bwe.X(this.s1, ave.s6, this.K0);
        bwe.G(this.s1, ave.Rc, this.K0);
        this.k1.addView(this.s1, g2i.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context2);
        ky0 ky0Var = new ky0(context2, (byte) 5);
        this.O1 = ky0Var;
        ky0Var.setTextSize(1, 16.0f);
        this.O1.setFocusable(false);
        this.O1.setGravity(17);
        final byte b4 = 2;
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: gp7
            public final /* synthetic */ kp7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                kp7 kp7Var = this.b;
                switch (b5) {
                    case 0:
                        kp7Var.dismiss();
                        nb1.q0(LaunchActivity.N1, 1, new bn3(kp7Var, (byte) 26));
                        break;
                    case 1:
                        e eVar2 = kp7Var.E1;
                        if (!kp7Var.z1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (kp7Var.l1.getEditText().length() != 0) {
                                if (kp7Var.G1.length() != 0) {
                                    if (kp7Var.I1.length() != 0) {
                                        if (!kp7Var.K1.a.q) {
                                            kp7Var.y0();
                                            break;
                                        } else {
                                            l6i.c(R.raw.permission_request_contacts, 2131746839, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new i87(kp7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        pm.E3(kp7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    pm.E3(kp7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                pm.E3(kp7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        sy2 sy2Var = new sy2(null, true);
                        sy2Var.r = new ej4(kp7Var, (byte) 20);
                        kp7Var.E1.showAsSheet(sy2Var);
                        break;
                    default:
                        kp7Var.K1.a(!r5.a.q, true);
                        kp7Var.E0(true);
                        break;
                }
            }
        });
        int M = pm.M(6.0f);
        int i3 = ave.c6;
        int v0 = ave.v0(null, i3, false);
        rq9 h0 = ave.h0(M, M, M, M, 0, v0, v0);
        xve M2 = bwe.M(i3);
        frameLayout2.setBackground(h0);
        bwe.j(frameLayout2, h0, null, M2, null);
        frameLayout2.addView(this.O1, g2i.e(-1, -2, 16));
        linearLayout2.addView(frameLayout2, g2i.o(42, -1));
        TextView textView = new TextView(context2);
        this.S1 = textView;
        textView.setText("+");
        this.S1.setTextSize(1, 16.0f);
        this.S1.setFocusable(false);
        linearLayout2.addView(this.S1, g2i.o(-2, -2));
        jp7 jp7Var = new jp7(this, context2, b2);
        this.G1 = jp7Var;
        int i4 = ave.A6;
        bwe.X(jp7Var, i4, null);
        this.G1.setInputType(3);
        this.G1.setCursorSize(pm.M(20.0f));
        this.G1.setCursorWidth(1.5f);
        this.G1.setPadding(pm.M(10.0f), 0, 0, 0);
        this.G1.setTextSize(1, 16.0f);
        this.G1.setMaxLines(1);
        this.G1.setGravity(19);
        this.G1.setImeOptions(268435461);
        this.G1.setBackground(null);
        this.G1.setContentDescription(rf6.M0(2131748346, null));
        linearLayout2.addView(this.G1, g2i.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        this.G1.addTextChangedListener(new ez4(this, (byte) 13));
        final byte b5 = 3;
        this.G1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: hp7
            public final /* synthetic */ kp7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b32 = b5;
                kp7 kp7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            kp7Var.G1.requestFocus();
                            jp7 jp7Var2 = kp7Var.G1;
                            jp7Var2.setSelection(jp7Var2.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            kp7Var.m1.requestFocus();
                            kp7Var.m1.getEditText().setSelection(kp7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            kp7Var.G1.requestFocus();
                            jp7 jp7Var22 = kp7Var.G1;
                            jp7Var22.setSelection(jp7Var22.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            kp7Var.I1.requestFocus();
                            jp7 jp7Var3 = kp7Var.I1;
                            jp7Var3.setSelection(jp7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            kp7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.H1 = new View(context2);
        LinearLayout.LayoutParams k = g2i.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, pm.M(0.5f));
        linearLayout2.addView(this.H1, k);
        jp7 jp7Var2 = new jp7(this, context2, b);
        this.I1 = jp7Var2;
        bwe.X(jp7Var2, i4, null);
        this.I1.setInputType(3);
        this.I1.setPadding(0, 0, 0, 0);
        this.I1.setCursorSize(pm.M(20.0f));
        this.I1.setCursorWidth(1.5f);
        this.I1.setTextSize(1, 16.0f);
        this.I1.setMaxLines(1);
        this.I1.setGravity(19);
        this.I1.setImeOptions(268435461);
        this.I1.setBackground(null);
        this.I1.setContentDescription(rf6.M0(2131746822, null));
        linearLayout2.addView(this.I1, g2i.o(-1, 36));
        this.I1.addTextChangedListener(new hk2(this, (byte) 2));
        this.I1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: hp7
            public final /* synthetic */ kp7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b32 = c;
                kp7 kp7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            kp7Var.G1.requestFocus();
                            jp7 jp7Var22 = kp7Var.G1;
                            jp7Var22.setSelection(jp7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            kp7Var.m1.requestFocus();
                            kp7Var.m1.getEditText().setSelection(kp7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            kp7Var.G1.requestFocus();
                            jp7 jp7Var222 = kp7Var.G1;
                            jp7Var222.setSelection(jp7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            kp7Var.I1.requestFocus();
                            jp7 jp7Var3 = kp7Var.I1;
                            jp7Var3.setSelection(jp7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            kp7Var.R1.callOnClick();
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
        this.r1.addView(this.J1, g2i.d(24, 24.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        xg2 xg2Var = new xg2(21, this.K0, context2);
        this.K1 = xg2Var;
        xg2Var.b(ave.b7, ave.d7, ave.e7);
        this.K1.setDrawUnchecked(true);
        this.K1.a(false, false);
        this.K1.setDrawBackgroundAsArc(10);
        TextView textView2 = new TextView(context2);
        this.L1 = textView2;
        bwe.X(textView2, i4, this.K0);
        this.L1.setTextSize(1, 14.0f);
        this.L1.setText(rf6.M0(2131754438, null));
        LinearLayout linearLayout3 = new LinearLayout(context2);
        this.M1 = linearLayout3;
        linearLayout3.setOrientation(0);
        this.M1.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
        this.M1.addView(this.K1, g2i.t(21, 21, 16, 0, 0, 9, 0));
        this.M1.addView(this.L1, g2i.r(-2, -2, 16));
        final byte b6 = 3;
        this.M1.setOnClickListener(new View.OnClickListener(this) { // from class: gp7
            public final /* synthetic */ kp7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b6;
                kp7 kp7Var = this.b;
                switch (b52) {
                    case 0:
                        kp7Var.dismiss();
                        nb1.q0(LaunchActivity.N1, 1, new bn3(kp7Var, (byte) 26));
                        break;
                    case 1:
                        e eVar2 = kp7Var.E1;
                        if (!kp7Var.z1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (kp7Var.l1.getEditText().length() != 0) {
                                if (kp7Var.G1.length() != 0) {
                                    if (kp7Var.I1.length() != 0) {
                                        if (!kp7Var.K1.a.q) {
                                            kp7Var.y0();
                                            break;
                                        } else {
                                            l6i.c(R.raw.permission_request_contacts, 2131746839, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new i87(kp7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        pm.E3(kp7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    pm.E3(kp7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                pm.E3(kp7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        sy2 sy2Var = new sy2(null, true);
                        sy2Var.r = new ej4(kp7Var, (byte) 20);
                        kp7Var.E1.showAsSheet(sy2Var);
                        break;
                    default:
                        kp7Var.K1.a(!r5.a.q, true);
                        kp7Var.E0(true);
                        break;
                }
            }
        });
        this.M1.setTranslationY(pm.M(-21.33f));
        this.M1.setPivotX(0.0f);
        u8i.b(this.M1, 0.0125f, 1.2f);
        bwe.R(this.M1, ave.W(ave.u0(i3, this.K0), 6, 6), null, bwe.M(i3), this.K0);
        this.k1.addView(this.M1, g2i.k(0.0f, 5.0f, 0.0f, 0.0f, -2, -2));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n1 = frameLayout3;
        frameLayout3.setTranslationY(pm.M(-10.665f));
        this.k1.addView(this.n1, g2i.k(0.0f, 6.0f, 0.0f, -6.0f, -1, -2));
        View view = new View(context2);
        this.o1 = view;
        bwe.h(ave.X6, this.K0, view);
        this.n1.addView(this.o1, g2i.d(-1, 1.0f / pm.p, 48, 0.0f, 6.0f, 0.0f, 0.0f));
        k61 k61Var = new k61(this.K0, context2, false);
        this.p1 = k61Var;
        k61Var.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("QR");
        spannableStringBuilder.setSpan(new fn2(R.drawable.header_qr_24, 0), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) rf6.M0(2131754441, null));
        this.p1.i(spannableStringBuilder, false, true);
        this.p1.setOnClickListener(new View.OnClickListener(this) { // from class: gp7
            public final /* synthetic */ kp7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b2;
                kp7 kp7Var = this.b;
                switch (b52) {
                    case 0:
                        kp7Var.dismiss();
                        nb1.q0(LaunchActivity.N1, 1, new bn3(kp7Var, (byte) 26));
                        break;
                    case 1:
                        e eVar2 = kp7Var.E1;
                        if (!kp7Var.z1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (kp7Var.l1.getEditText().length() != 0) {
                                if (kp7Var.G1.length() != 0) {
                                    if (kp7Var.I1.length() != 0) {
                                        if (!kp7Var.K1.a.q) {
                                            kp7Var.y0();
                                            break;
                                        } else {
                                            l6i.c(R.raw.permission_request_contacts, 2131746839, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new i87(kp7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        pm.E3(kp7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    pm.E3(kp7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                pm.E3(kp7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        sy2 sy2Var = new sy2(null, true);
                        sy2Var.r = new ej4(kp7Var, (byte) 20);
                        kp7Var.E1.showAsSheet(sy2Var);
                        break;
                    default:
                        kp7Var.K1.a(!r5.a.q, true);
                        kp7Var.E0(true);
                        break;
                }
            }
        });
        this.n1.addView(this.p1, g2i.d(-1, 48.0f, 48, 0.0f, 12.0f, 0.0f, 0.0f));
        l08 l08Var3 = new l08(context2);
        this.q1 = l08Var3;
        l08Var3.setBackground(null);
        this.q1.getEditText().setInputType(49152);
        this.q1.getEditText().setImeOptions(5);
        this.q1.setHint(rf6.M0(2131746181, null));
        this.n1.addView(this.q1, g2i.d(-1, 58.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        this.q1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: hp7
            public final /* synthetic */ kp7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView22, int i32, KeyEvent keyEvent) {
                byte b32 = b2;
                kp7 kp7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            kp7Var.G1.requestFocus();
                            jp7 jp7Var22 = kp7Var.G1;
                            jp7Var22.setSelection(jp7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            kp7Var.m1.requestFocus();
                            kp7Var.m1.getEditText().setSelection(kp7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            kp7Var.G1.requestFocus();
                            jp7 jp7Var222 = kp7Var.G1;
                            jp7Var222.setSelection(jp7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            kp7Var.I1.requestFocus();
                            jp7 jp7Var3 = kp7Var.I1;
                            jp7Var3.setSelection(jp7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            kp7Var.R1.callOnClick();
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
                oy2 oy2Var2 = new oy2();
                oy2Var2.a = split[2];
                oy2Var2.c = split[0];
                oy2Var2.d = split[1];
                this.t1.add(0, oy2Var2);
                List list = (List) this.u1.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.u1;
                    String str3 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str3, arrayList);
                    list = arrayList;
                }
                list.add(oy2Var2);
                if (split.length > 3) {
                    this.v1.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        Collections.sort(this.t1, Comparator$-CC.comparing(new q10((byte) 15)));
        if (TextUtils.isEmpty(this.A1)) {
            try {
                telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
            if (telephonyManager != null) {
                str = telephonyManager.getSimCountryIso().toUpperCase();
                if (str != null && (str2 = (String) hashMap.get(str)) != null) {
                    i = 0;
                    while (true) {
                        if (i < this.t1.size()) {
                            oy2Var = null;
                            break;
                        } else {
                            if (Objects.equals(((oy2) this.t1.get(i)).a, str2)) {
                                oy2Var = (oy2) this.t1.get(i);
                                break;
                            }
                            i++;
                        }
                    }
                    if (oy2Var != null) {
                        this.G1.setText(oy2Var.c);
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
                if (oy2Var != null) {
                }
            }
            if (this.G1.length() == 0) {
            }
        } else {
            s8d f = this.E1.getUserConfig().f();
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
        this.P1.setText(rf6.M0(2131751674, null));
        TextView textView4 = this.P1;
        e eVar2 = this.E1;
        int i5 = ave.Bi;
        textView4.setTextColor(eVar2.getThemedColor(i5));
        this.P1.setTextSize(1, 15.0f);
        this.P1.setTypeface(pm.o());
        u8i.b(this.R1, 0.02f, 1.2f);
        RadialProgressView radialProgressView = new RadialProgressView(context2, null);
        this.Q1 = radialProgressView;
        radialProgressView.setSize(pm.M(20.0f));
        this.Q1.setProgressColor(this.E1.getThemedColor(i5));
        this.R1.addView(this.P1, g2i.c(-1.0f, -1));
        this.R1.addView(this.Q1, g2i.e(40, 40, 17));
        this.k1.addView(this.R1, g2i.t(-1, 48, 0, 0, 8, 0, 4));
        pm.Y3(this.P1, true, 1.0f, true, false);
        pm.Y3(this.Q1, false, 1.0f, true, false);
        this.R1.setBackground(sue.e(this.E1.getThemedColor(ave.xi), 24.0f));
        this.R1.setOnClickListener(new View.OnClickListener(this) { // from class: gp7
            public final /* synthetic */ kp7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b;
                kp7 kp7Var = this.b;
                switch (b52) {
                    case 0:
                        kp7Var.dismiss();
                        nb1.q0(LaunchActivity.N1, 1, new bn3(kp7Var, (byte) 26));
                        break;
                    case 1:
                        e eVar22 = kp7Var.E1;
                        if (!kp7Var.z1 && eVar22 != null && eVar22.getParentActivity() != null) {
                            if (kp7Var.l1.getEditText().length() != 0) {
                                if (kp7Var.G1.length() != 0) {
                                    if (kp7Var.I1.length() != 0) {
                                        if (!kp7Var.K1.a.q) {
                                            kp7Var.y0();
                                            break;
                                        } else {
                                            l6i.c(R.raw.permission_request_contacts, 2131746839, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new i87(kp7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        pm.E3(kp7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    pm.E3(kp7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                pm.E3(kp7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        sy2 sy2Var = new sy2(null, true);
                        sy2Var.r = new ej4(kp7Var, (byte) 20);
                        kp7Var.E1.showAsSheet(sy2Var);
                        break;
                    default:
                        kp7Var.K1.a(!r5.a.q, true);
                        kp7Var.E0(true);
                        break;
                }
            }
        });
        bwe.X(this.S1, ave.A6, null);
        bwe.h(ave.e6, null, this.H1);
        this.Q = scrollView;
        this.R = rf6.M0(2131747877, null);
        this.S = true;
    }

    public static String z0(LaunchActivity launchActivity, s8d s8dVar, String str) {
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
            qe4.g(e, true);
        }
        if (!str.startsWith("+")) {
            if (s8dVar == null || TextUtils.isEmpty(s8dVar.phone)) {
                return "+".concat(str);
            }
            String str2 = s8dVar.phone;
            for (int i = 4; i >= 1; i--) {
                String substring = str2.substring(0, i);
                if (((String) hashMap.get(substring)) != null) {
                    return zo6.o("+", substring, str);
                }
            }
        }
        return str;
    }

    public final void A0(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        ky0 ky0Var = this.O1;
        if (isEmpty) {
            ViewPropertyAnimator animate = ky0Var.animate();
            t43 t43Var = t43.f;
            animate.setInterpolator(t43Var).translationY(pm.M(30.0f)).setDuration(150L);
            this.S1.animate().setInterpolator(t43Var).translationX(-pm.M(30.0f)).setDuration(150L);
            this.G1.animate().setInterpolator(t43Var).translationX(-pm.M(30.0f)).setDuration(150L);
            return;
        }
        ky0Var.animate().setInterpolator(pm.H).translationY(0.0f).setDuration(350L).start();
        ViewPropertyAnimator animate2 = this.S1.animate();
        t43 t43Var2 = t43.f;
        animate2.setInterpolator(t43Var2).translationX(0.0f).setDuration(150L);
        this.G1.animate().setInterpolator(t43Var2).translationX(0.0f).setDuration(150L);
        this.O1.setText(charSequence);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r8 != (-1)) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0(String str, oy2 oy2Var) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = rf6.E0(oy2Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0);
        }
        int i2 = 0;
        A0(wx3.m(spannableStringBuilder, this.O1.getPaint().getFontMetricsInt(), false, null, 0));
        this.N1 = -1;
        jp7 jp7Var = this.I1;
        String replace = jp7Var.getText() != null ? jp7Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.v1;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.N1 != -1) {
                int selectionStart = jp7Var.getSelectionStart();
                int selectionEnd = jp7Var.getSelectionEnd();
                jp7Var.setHintText((String) null);
                jp7Var.setSelection(selectionStart, selectionEnd);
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
            int selectionStart2 = jp7Var.getSelectionStart();
            int selectionEnd2 = jp7Var.getSelectionEnd();
            jp7Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            jp7Var.setSelection(selectionStart2, selectionEnd2);
            this.N1 = i2;
        }
    }

    public final void C0(String str, boolean z) {
        this.A1 = str;
        this.B1 = z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        s8d f = zhf.h(this.a).f();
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
                        String str3 = ((oy2) list.get(0)).c;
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
        ViewPropertyAnimator translationY = this.M1.animate().translationY(z ? -pm.M(21.33f) : 0.0f);
        t43 t43Var = t43.h;
        qp8.u(translationY, t43Var, 420L);
        this.n1.animate().translationY(z ? -pm.M(10.665f) : 0.0f).setInterpolator(t43Var).setDuration(420L).start();
    }

    public final void E0(boolean z) {
        boolean z2 = this.K1.a.q;
        final boolean z3 = !z2;
        k61 k61Var = this.p1;
        if (!z) {
            k61Var.animate().cancel();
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
        k61Var.setVisibility(0);
        ViewPropertyAnimator alpha = this.p1.animate().alpha(!z2 ? 1.0f : 0.0f);
        t43 t43Var = t43.h;
        final byte b = 0;
        alpha.setInterpolator(t43Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: ip7
            public final /* synthetic */ kp7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z4 = z3;
                kp7 kp7Var = this.b;
                switch (b2) {
                    case 0:
                        if (!z4) {
                            kp7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            kp7Var.o1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            kp7Var.q1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.o1.setVisibility(0);
        final byte b2 = 1;
        this.o1.animate().alpha(!z2 ? 1.0f : 0.0f).setInterpolator(t43Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: ip7
            public final /* synthetic */ kp7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z4 = z3;
                kp7 kp7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            kp7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            kp7Var.o1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            kp7Var.q1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.q1.setVisibility(0);
        final byte b3 = 2;
        this.q1.animate().alpha(z2 ? 1.0f : 0.0f).setInterpolator(t43Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: ip7
            public final /* synthetic */ kp7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                boolean z4 = z3;
                kp7 kp7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            kp7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            kp7Var.o1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            kp7Var.q1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
    }

    public final void F0(String str) {
        if (this.U1 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.U1, true);
            this.U1 = -1;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        aa6 aa6Var = this.s1;
        ImageView imageView = this.J1;
        if (isEmpty) {
            qp8.u(imageView.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f), t43.h, 420L);
            aa6Var.setText("");
            D0(true);
            return;
        }
        qp8.u(imageView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), t43.h, 420L);
        imageView.setImageDrawable(new mi2(pm.M(30.0f), pm.M(3.0f), ave.u0(ave.g5, this.K0)));
        aa6Var.setText("");
        D0(true);
        i75 i75Var = new i75((Object) this, (Object) str, (byte) 13);
        jub jubVar = (jub) uv2.r(this.a).o0.get(oc8.i(str, false));
        if (jubVar == null) {
            m5e m5eVar = new m5e();
            m5eVar.phone = oc8.i(str, false);
            this.U1 = ConnectionsManager.getInstance(this.a).sendRequest(m5eVar, new pa7(this, i75Var, (byte) 2));
        } else {
            s8d b2 = gg7.w1(this.a).b2(Long.valueOf(jubVar.user_id));
            if (b2 != null) {
                i75Var.a(b2);
            } else {
                wi7.c0(this.a).a.b(new xc7(this, jubVar, i75Var, (byte) 15));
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
            F0(replaceAll);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.T1 = null;
        F0(null);
    }

    @Override // sy0
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        int i = ave.A6;
        arrayList.add(new dwe(this.l1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.m1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        int i2 = ave.e6;
        arrayList.add(new dwe(this.G1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        int i3 = ave.f6;
        arrayList.add(new dwe(this.G1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.I1, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.B6));
        arrayList.add(new dwe(this.I1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.I1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        return arrayList;
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        super.dismiss();
        pm.i3(new fp7(this, (byte) 0), 50L);
    }

    @Override // sy0
    public final void l0() {
        int themedColor;
        super.l0();
        try {
            RadialProgressView radialProgressView = this.Q1;
            e eVar = this.E1;
            if (radialProgressView != null && eVar != null) {
                radialProgressView.setProgressColor(eVar.getThemedColor(ave.Bi));
            }
            FrameLayout frameLayout = this.R1;
            if (frameLayout != null && eVar != null && ((themedColor = eVar.getThemedColor(ave.xi)) != this.V1 || this.W1 != ave.I.o())) {
                this.W1 = ave.I.o();
                this.V1 = themedColor;
                ave.G1(frameLayout.getBackground(), themedColor, false);
                ave.G1(frameLayout.getBackground(), sue.b(themedColor), true);
                frameLayout.invalidate();
            }
            ImageView imageView = this.J1;
            if (imageView == null || !(imageView.getDrawable() instanceof mi2)) {
                return;
            }
            ((mi2) imageView.getDrawable()).b(ave.u0(ave.g5, this.K0));
            imageView.invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.y1) {
            this.y1 = false;
            return;
        }
        this.w1 = true;
        this.G1.setText(((oy2) this.t1.get(i)).c);
        this.w1 = false;
    }

    @Override // sy0, android.app.Dialog
    public final void show() {
        super.show();
        this.l1.getEditText().requestFocus();
        this.l1.getEditText().setSelection(this.l1.getEditText().length());
        pm.i3(new fp7(this, (byte) 1), 50L);
    }

    @Override // sy0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.y7));
        hashSet.add(Integer.valueOf(ave.x7));
        hashSet.add(Integer.valueOf(ave.f6));
        hashSet.add(Integer.valueOf(ave.B6));
    }

    public final void y0() {
        this.z1 = true;
        pm.Y3(this.P1, false, 0.5f, true, true);
        pm.Y3(this.Q1, true, 0.5f, true, true);
        String str = "+" + this.G1.getText().toString() + this.I1.getText().toString();
        String obj = this.l1.getEditText().getText().toString();
        String obj2 = this.m1.getEditText().getText().toString();
        l08 l08Var = this.q1;
        String obj3 = l08Var.getVisibility() == 0 ? l08Var.getEditText().getText().toString() : "";
        i5e i5eVar = new i5e();
        x0c x0cVar = new x0c();
        x0cVar.first_name = obj;
        x0cVar.last_name = obj2;
        x0cVar.phone = str;
        if (!TextUtils.isEmpty(obj3)) {
            x0cVar.flags |= 1;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            x0cVar.note = tL_textWithEntities;
            tL_textWithEntities.text = obj3;
        }
        i5eVar.contacts.add(x0cVar);
        ConnectionsManager.getInstance(this.a).bindRequestToGuid(ConnectionsManager.getInstance(this.a).sendRequest(i5eVar, new ub5(this, x0cVar, i5eVar, (byte) 26), 2), this.F1);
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
