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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ls7 extends dz0 implements AdapterView.OnItemSelectedListener {
    public String A1;
    public boolean B1;
    public String C1;
    public String D1;
    public final e E1;
    public final int F1;
    public final ks7 G1;
    public final View H1;
    public final ks7 I1;
    public final ImageView J1;
    public final ji2 K1;
    public final TextView L1;
    public final LinearLayout M1;
    public int N1;
    public final vy0 O1;
    public final TextView P1;
    public final RadialProgressView Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public String T1;
    public int U1;
    public int V1;
    public boolean W1;
    public final LinearLayout k1;
    public final e38 l1;
    public final e38 m1;
    public final FrameLayout n1;
    public final View o1;
    public final v61 p1;
    public final e38 q1;
    public final f38 r1;
    public final kd6 s1;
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
    public ls7(e eVar, Context context) {
        super(context, true);
        String str;
        String str2;
        int i;
        b03 b03Var;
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
        new ry2(context2, 1).setVisibility(4);
        ScrollView scrollView = new ScrollView(context2);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.k1 = linearLayout;
        final byte b2 = 0;
        linearLayout.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        this.k1.setOrientation(1);
        scrollView.addView(this.k1, nqh.x(-1, -2, 51));
        byte b3 = 10;
        this.k1.setOnTouchListener(new q52((byte) 10));
        FrameLayout frameLayout = new FrameLayout(context2);
        this.k1.addView(frameLayout, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        e38 e38Var = new e38(context2);
        this.l1 = e38Var;
        e38Var.getEditText().setInputType(49152);
        this.l1.getEditText().setImeOptions(5);
        this.l1.setHint(ki6.M0(2131750612, null));
        if (this.C1 != null) {
            this.l1.getEditText().setText(this.C1);
            this.C1 = null;
        }
        frameLayout.addView(this.l1, nqh.d(-1, 58.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.l1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: is7
            public final /* synthetic */ ls7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b4 = b;
                ls7 ls7Var = this.b;
                switch (b4) {
                    case 0:
                        if (i3 == 5) {
                            ls7Var.G1.requestFocus();
                            ks7 ks7Var = ls7Var.G1;
                            ks7Var.setSelection(ks7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            ls7Var.m1.requestFocus();
                            ls7Var.m1.getEditText().setSelection(ls7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            ls7Var.G1.requestFocus();
                            ks7 ks7Var2 = ls7Var.G1;
                            ks7Var2.setSelection(ks7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            ls7Var.I1.requestFocus();
                            ks7 ks7Var3 = ls7Var.I1;
                            ks7Var3.setSelection(ks7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            ls7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        e38 e38Var2 = new e38(context2);
        this.m1 = e38Var2;
        e38Var2.setBackground(null);
        this.m1.getEditText().setInputType(49152);
        this.m1.getEditText().setImeOptions(5);
        this.m1.setHint(ki6.M0(2131748671, null));
        if (this.D1 != null) {
            this.m1.getEditText().setText(this.D1);
            this.D1 = null;
        }
        frameLayout.addView(this.m1, nqh.d(-1, 58.0f, 51, 0.0f, 68.0f, 0.0f, 0.0f));
        final byte b4 = 2;
        this.m1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: is7
            public final /* synthetic */ ls7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b42 = b4;
                ls7 ls7Var = this.b;
                switch (b42) {
                    case 0:
                        if (i3 == 5) {
                            ls7Var.G1.requestFocus();
                            ks7 ks7Var = ls7Var.G1;
                            ks7Var.setSelection(ks7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            ls7Var.m1.requestFocus();
                            ls7Var.m1.getEditText().setSelection(ls7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            ls7Var.G1.requestFocus();
                            ks7 ks7Var2 = ls7Var.G1;
                            ks7Var2.setSelection(ks7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            ls7Var.I1.requestFocus();
                            ks7 ks7Var3 = ls7Var.I1;
                            ks7Var3.setSelection(ks7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            ls7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        f38 f38Var = new f38(context2, null);
        this.r1 = f38Var;
        f38Var.addView(linearLayout2, nqh.d(-1, -2.0f, 16, 4.0f, 8.0f, 16.0f, 8.0f));
        this.r1.setText(ki6.M0(2131746855, null));
        this.k1.addView(this.r1, nqh.k(0.0f, 12.0f, 0.0f, 6.0f, -1, 58));
        kd6 kd6Var = new kd6(context2, null);
        this.s1 = kd6Var;
        kd6Var.setTextSize(1, 12.0f);
        cke.X(this.s1, aje.s6, this.K0);
        cke.G(this.s1, aje.Rc, this.K0);
        this.k1.addView(this.s1, nqh.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context2);
        vy0 vy0Var = new vy0(context2, (byte) 5);
        this.O1 = vy0Var;
        vy0Var.setTextSize(1, 16.0f);
        this.O1.setFocusable(false);
        this.O1.setGravity(17);
        final byte b5 = 2;
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: hs7
            public final /* synthetic */ ls7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b6 = b5;
                ls7 ls7Var = this.b;
                switch (b6) {
                    case 0:
                        ls7Var.dismiss();
                        bc1.r0(LaunchActivity.N1, 1, new bf3(ls7Var, (byte) 26));
                        break;
                    case 1:
                        e eVar2 = ls7Var.E1;
                        if (!ls7Var.z1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (ls7Var.l1.getEditText().length() != 0) {
                                if (ls7Var.G1.length() != 0) {
                                    if (ls7Var.I1.length() != 0) {
                                        if (!ls7Var.K1.a.q) {
                                            ls7Var.z0();
                                            break;
                                        } else {
                                            nuh.c(R.raw.permission_request_contacts, 2131746872, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new gb7(ls7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        nm.E3(ls7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    nm.E3(ls7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                nm.E3(ls7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        f03 f03Var = new f03(null, true);
                        f03Var.r = new mk4(ls7Var);
                        ls7Var.E1.showAsSheet(f03Var);
                        break;
                    default:
                        ls7Var.K1.a(!r5.a.q, true);
                        ls7Var.F0(true);
                        break;
                }
            }
        });
        int M = nm.M(6.0f);
        int i3 = aje.c6;
        int v0 = aje.v0(null, i3, false);
        wu9 h0 = aje.h0(M, M, M, M, 0, v0, v0);
        yje M2 = cke.M(i3);
        frameLayout2.setBackground(h0);
        cke.j(frameLayout2, h0, null, M2, null);
        frameLayout2.addView(this.O1, nqh.e(-1, -2, 16));
        linearLayout2.addView(frameLayout2, nqh.o(42, -1));
        TextView textView = new TextView(context2);
        this.S1 = textView;
        textView.setText("+");
        this.S1.setTextSize(1, 16.0f);
        this.S1.setFocusable(false);
        linearLayout2.addView(this.S1, nqh.o(-2, -2));
        ks7 ks7Var = new ks7(this, context2, b2);
        this.G1 = ks7Var;
        int i4 = aje.A6;
        cke.X(ks7Var, i4, null);
        this.G1.setInputType(3);
        this.G1.setCursorSize(nm.M(20.0f));
        this.G1.setCursorWidth(1.5f);
        this.G1.setPadding(nm.M(10.0f), 0, 0, 0);
        this.G1.setTextSize(1, 16.0f);
        this.G1.setMaxLines(1);
        this.G1.setGravity(19);
        this.G1.setImeOptions(268435461);
        this.G1.setBackground(null);
        this.G1.setContentDescription(ki6.M0(2131748379, null));
        linearLayout2.addView(this.G1, nqh.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        this.G1.addTextChangedListener(new h25(this, b3));
        final byte b6 = 3;
        this.G1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: is7
            public final /* synthetic */ ls7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b42 = b6;
                ls7 ls7Var = this.b;
                switch (b42) {
                    case 0:
                        if (i32 == 5) {
                            ls7Var.G1.requestFocus();
                            ks7 ks7Var2 = ls7Var.G1;
                            ks7Var2.setSelection(ks7Var2.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            ls7Var.m1.requestFocus();
                            ls7Var.m1.getEditText().setSelection(ls7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            ls7Var.G1.requestFocus();
                            ks7 ks7Var22 = ls7Var.G1;
                            ks7Var22.setSelection(ks7Var22.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            ls7Var.I1.requestFocus();
                            ks7 ks7Var3 = ls7Var.I1;
                            ks7Var3.setSelection(ks7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            ls7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.H1 = new View(context2);
        LinearLayout.LayoutParams k = nqh.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, nm.M(0.5f));
        linearLayout2.addView(this.H1, k);
        ks7 ks7Var2 = new ks7(this, context2, b);
        this.I1 = ks7Var2;
        cke.X(ks7Var2, i4, null);
        this.I1.setInputType(3);
        this.I1.setPadding(0, 0, 0, 0);
        this.I1.setCursorSize(nm.M(20.0f));
        this.I1.setCursorWidth(1.5f);
        this.I1.setTextSize(1, 16.0f);
        this.I1.setMaxLines(1);
        this.I1.setGravity(19);
        this.I1.setImeOptions(268435461);
        this.I1.setBackground(null);
        this.I1.setContentDescription(ki6.M0(2131746855, null));
        linearLayout2.addView(this.I1, nqh.o(-1, 36));
        this.I1.addTextChangedListener(new tl2(this, (byte) 2));
        this.I1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: is7
            public final /* synthetic */ ls7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b42 = c;
                ls7 ls7Var = this.b;
                switch (b42) {
                    case 0:
                        if (i32 == 5) {
                            ls7Var.G1.requestFocus();
                            ks7 ks7Var22 = ls7Var.G1;
                            ks7Var22.setSelection(ks7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            ls7Var.m1.requestFocus();
                            ls7Var.m1.getEditText().setSelection(ls7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            ls7Var.G1.requestFocus();
                            ks7 ks7Var222 = ls7Var.G1;
                            ks7Var222.setSelection(ks7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            ls7Var.I1.requestFocus();
                            ks7 ks7Var3 = ls7Var.I1;
                            ks7Var3.setSelection(ks7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            ls7Var.R1.callOnClick();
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
        this.r1.addView(this.J1, nqh.d(24, 24.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        ji2 ji2Var = new ji2(21, this.K0, context2);
        this.K1 = ji2Var;
        ji2Var.b(aje.b7, aje.d7, aje.e7);
        this.K1.setDrawUnchecked(true);
        this.K1.a(false, false);
        this.K1.setDrawBackgroundAsArc(10);
        TextView textView2 = new TextView(context2);
        this.L1 = textView2;
        cke.X(textView2, i4, this.K0);
        this.L1.setTextSize(1, 14.0f);
        this.L1.setText(ki6.M0(2131754438, null));
        LinearLayout linearLayout3 = new LinearLayout(context2);
        this.M1 = linearLayout3;
        linearLayout3.setOrientation(0);
        this.M1.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
        this.M1.addView(this.K1, nqh.t(21, 21, 16, 0, 0, 9, 0));
        this.M1.addView(this.L1, nqh.r(-2, -2, 16));
        final byte b7 = 3;
        this.M1.setOnClickListener(new View.OnClickListener(this) { // from class: hs7
            public final /* synthetic */ ls7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b62 = b7;
                ls7 ls7Var = this.b;
                switch (b62) {
                    case 0:
                        ls7Var.dismiss();
                        bc1.r0(LaunchActivity.N1, 1, new bf3(ls7Var, (byte) 26));
                        break;
                    case 1:
                        e eVar2 = ls7Var.E1;
                        if (!ls7Var.z1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (ls7Var.l1.getEditText().length() != 0) {
                                if (ls7Var.G1.length() != 0) {
                                    if (ls7Var.I1.length() != 0) {
                                        if (!ls7Var.K1.a.q) {
                                            ls7Var.z0();
                                            break;
                                        } else {
                                            nuh.c(R.raw.permission_request_contacts, 2131746872, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new gb7(ls7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        nm.E3(ls7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    nm.E3(ls7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                nm.E3(ls7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        f03 f03Var = new f03(null, true);
                        f03Var.r = new mk4(ls7Var);
                        ls7Var.E1.showAsSheet(f03Var);
                        break;
                    default:
                        ls7Var.K1.a(!r5.a.q, true);
                        ls7Var.F0(true);
                        break;
                }
            }
        });
        this.M1.setTranslationY(nm.M(-21.33f));
        this.M1.setPivotX(0.0f);
        cxh.b(this.M1, 0.0125f, 1.2f);
        cke.R(this.M1, aje.W(aje.u0(i3, this.K0), 6, 6), null, cke.M(i3), this.K0);
        this.k1.addView(this.M1, nqh.k(0.0f, 5.0f, 0.0f, 0.0f, -2, -2));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n1 = frameLayout3;
        frameLayout3.setTranslationY(nm.M(-10.665f));
        this.k1.addView(this.n1, nqh.k(0.0f, 6.0f, 0.0f, -6.0f, -1, -2));
        View view = new View(context2);
        this.o1 = view;
        cke.h(aje.X6, this.K0, view);
        this.n1.addView(this.o1, nqh.d(-1, 1.0f / nm.p, 48, 0.0f, 6.0f, 0.0f, 0.0f));
        v61 v61Var = new v61(this.K0, context2, false);
        this.p1 = v61Var;
        v61Var.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("QR");
        spannableStringBuilder.setSpan(new so2(R.drawable.header_qr_24, 0), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) ki6.M0(2131754441, null));
        this.p1.i(spannableStringBuilder, false, true);
        this.p1.setOnClickListener(new View.OnClickListener(this) { // from class: hs7
            public final /* synthetic */ ls7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b62 = b2;
                ls7 ls7Var = this.b;
                switch (b62) {
                    case 0:
                        ls7Var.dismiss();
                        bc1.r0(LaunchActivity.N1, 1, new bf3(ls7Var, (byte) 26));
                        break;
                    case 1:
                        e eVar2 = ls7Var.E1;
                        if (!ls7Var.z1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (ls7Var.l1.getEditText().length() != 0) {
                                if (ls7Var.G1.length() != 0) {
                                    if (ls7Var.I1.length() != 0) {
                                        if (!ls7Var.K1.a.q) {
                                            ls7Var.z0();
                                            break;
                                        } else {
                                            nuh.c(R.raw.permission_request_contacts, 2131746872, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new gb7(ls7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        nm.E3(ls7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    nm.E3(ls7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                nm.E3(ls7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        f03 f03Var = new f03(null, true);
                        f03Var.r = new mk4(ls7Var);
                        ls7Var.E1.showAsSheet(f03Var);
                        break;
                    default:
                        ls7Var.K1.a(!r5.a.q, true);
                        ls7Var.F0(true);
                        break;
                }
            }
        });
        this.n1.addView(this.p1, nqh.d(-1, 48.0f, 48, 0.0f, 12.0f, 0.0f, 0.0f));
        e38 e38Var3 = new e38(context2);
        this.q1 = e38Var3;
        e38Var3.setBackground(null);
        this.q1.getEditText().setInputType(49152);
        this.q1.getEditText().setImeOptions(5);
        this.q1.setHint(ki6.M0(2131746214, null));
        this.n1.addView(this.q1, nqh.d(-1, 58.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        this.q1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: is7
            public final /* synthetic */ ls7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView22, int i32, KeyEvent keyEvent) {
                byte b42 = b2;
                ls7 ls7Var = this.b;
                switch (b42) {
                    case 0:
                        if (i32 == 5) {
                            ls7Var.G1.requestFocus();
                            ks7 ks7Var22 = ls7Var.G1;
                            ks7Var22.setSelection(ks7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            ls7Var.m1.requestFocus();
                            ls7Var.m1.getEditText().setSelection(ls7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            ls7Var.G1.requestFocus();
                            ks7 ks7Var222 = ls7Var.G1;
                            ks7Var222.setSelection(ks7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            ls7Var.I1.requestFocus();
                            ks7 ks7Var3 = ls7Var.I1;
                            ks7Var3.setSelection(ks7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            ls7Var.R1.callOnClick();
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
                b03 b03Var2 = new b03();
                b03Var2.a = split[2];
                b03Var2.c = split[0];
                b03Var2.d = split[1];
                this.t1.add(0, b03Var2);
                List list = (List) this.u1.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.u1;
                    String str3 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str3, arrayList);
                    list = arrayList;
                }
                list.add(b03Var2);
                if (split.length > 3) {
                    this.v1.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        Collections.sort(this.t1, Comparator$-CC.comparing(new v10((byte) 15)));
        if (TextUtils.isEmpty(this.A1)) {
            try {
                telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
            if (telephonyManager != null) {
                str = telephonyManager.getSimCountryIso().toUpperCase();
                if (str != null && (str2 = (String) hashMap.get(str)) != null) {
                    i = 0;
                    while (true) {
                        if (i < this.t1.size()) {
                            b03Var = null;
                            break;
                        } else {
                            if (Objects.equals(((b03) this.t1.get(i)).a, str2)) {
                                b03Var = (b03) this.t1.get(i);
                                break;
                            }
                            i++;
                        }
                    }
                    if (b03Var != null) {
                        this.G1.setText(b03Var.c);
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
                if (b03Var != null) {
                }
            }
            if (this.G1.length() == 0) {
            }
        } else {
            qzc f = this.E1.getUserConfig().f();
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
        this.P1.setText(ki6.M0(2131751674, null));
        TextView textView4 = this.P1;
        e eVar2 = this.E1;
        int i5 = aje.Bi;
        textView4.setTextColor(eVar2.getThemedColor(i5));
        this.P1.setTextSize(1, 15.0f);
        this.P1.setTypeface(nm.o());
        cxh.b(this.R1, 0.02f, 1.2f);
        RadialProgressView radialProgressView = new RadialProgressView(context2, null);
        this.Q1 = radialProgressView;
        radialProgressView.setSize(nm.M(20.0f));
        this.Q1.setProgressColor(this.E1.getThemedColor(i5));
        this.R1.addView(this.P1, nqh.c(-1.0f, -1));
        this.R1.addView(this.Q1, nqh.e(40, 40, 17));
        this.k1.addView(this.R1, nqh.t(-1, 48, 0, 0, 8, 0, 4));
        nm.Y3(this.P1, true, 1.0f, true, false);
        nm.Y3(this.Q1, false, 1.0f, true, false);
        this.R1.setBackground(sie.e(this.E1.getThemedColor(aje.xi), 24.0f));
        this.R1.setOnClickListener(new View.OnClickListener(this) { // from class: hs7
            public final /* synthetic */ ls7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b62 = b;
                ls7 ls7Var = this.b;
                switch (b62) {
                    case 0:
                        ls7Var.dismiss();
                        bc1.r0(LaunchActivity.N1, 1, new bf3(ls7Var, (byte) 26));
                        break;
                    case 1:
                        e eVar22 = ls7Var.E1;
                        if (!ls7Var.z1 && eVar22 != null && eVar22.getParentActivity() != null) {
                            if (ls7Var.l1.getEditText().length() != 0) {
                                if (ls7Var.G1.length() != 0) {
                                    if (ls7Var.I1.length() != 0) {
                                        if (!ls7Var.K1.a.q) {
                                            ls7Var.z0();
                                            break;
                                        } else {
                                            nuh.c(R.raw.permission_request_contacts, 2131746872, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new gb7(ls7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        nm.E3(ls7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    nm.E3(ls7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                nm.E3(ls7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        f03 f03Var = new f03(null, true);
                        f03Var.r = new mk4(ls7Var);
                        ls7Var.E1.showAsSheet(f03Var);
                        break;
                    default:
                        ls7Var.K1.a(!r5.a.q, true);
                        ls7Var.F0(true);
                        break;
                }
            }
        });
        cke.X(this.S1, aje.A6, null);
        cke.h(aje.e6, null, this.H1);
        this.Q = scrollView;
        this.R = ki6.M0(2131747910, null);
        this.S = true;
    }

    public static String A0(LaunchActivity launchActivity, qzc qzcVar, String str) {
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
            tg4.g(e, true);
        }
        if (!str.startsWith("+")) {
            if (qzcVar == null || TextUtils.isEmpty(qzcVar.phone)) {
                return "+".concat(str);
            }
            String str2 = qzcVar.phone;
            for (int i = 4; i >= 1; i--) {
                String substring = str2.substring(0, i);
                if (((String) hashMap.get(substring)) != null) {
                    return ss6.o("+", substring, str);
                }
            }
        }
        return str;
    }

    public final void B0(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        vy0 vy0Var = this.O1;
        if (isEmpty) {
            ViewPropertyAnimator animate = vy0Var.animate();
            h63 h63Var = h63.f;
            animate.setInterpolator(h63Var).translationY(nm.M(30.0f)).setDuration(150L);
            this.S1.animate().setInterpolator(h63Var).translationX(-nm.M(30.0f)).setDuration(150L);
            this.G1.animate().setInterpolator(h63Var).translationX(-nm.M(30.0f)).setDuration(150L);
            return;
        }
        vy0Var.animate().setInterpolator(nm.H).translationY(0.0f).setDuration(350L).start();
        ViewPropertyAnimator animate2 = this.S1.animate();
        h63 h63Var2 = h63.f;
        animate2.setInterpolator(h63Var2).translationX(0.0f).setDuration(150L);
        this.G1.animate().setInterpolator(h63Var2).translationX(0.0f).setDuration(150L);
        this.O1.setText(charSequence);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r8 != (-1)) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(String str, b03 b03Var) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = ki6.E0(b03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0);
        }
        int i2 = 0;
        B0(nz3.m(spannableStringBuilder, this.O1.getPaint().getFontMetricsInt(), false, null, 0));
        this.N1 = -1;
        ks7 ks7Var = this.I1;
        String replace = ks7Var.getText() != null ? ks7Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.v1;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.N1 != -1) {
                int selectionStart = ks7Var.getSelectionStart();
                int selectionEnd = ks7Var.getSelectionEnd();
                ks7Var.setHintText((String) null);
                ks7Var.setSelection(selectionStart, selectionEnd);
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
            int selectionStart2 = ks7Var.getSelectionStart();
            int selectionEnd2 = ks7Var.getSelectionEnd();
            ks7Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            ks7Var.setSelection(selectionStart2, selectionEnd2);
            this.N1 = i2;
        }
    }

    public final void D0(String str, boolean z) {
        this.A1 = str;
        this.B1 = z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        qzc f = b6f.h(this.a).f();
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
                        String str3 = ((b03) list.get(0)).c;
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
        ViewPropertyAnimator translationY = this.M1.animate().translationY(z ? -nm.M(21.33f) : 0.0f);
        h63 h63Var = h63.h;
        vs8.u(translationY, h63Var, 420L);
        this.n1.animate().translationY(z ? -nm.M(10.665f) : 0.0f).setInterpolator(h63Var).setDuration(420L).start();
    }

    public final void F0(boolean z) {
        boolean z2 = this.K1.a.q;
        final boolean z3 = !z2;
        v61 v61Var = this.p1;
        if (!z) {
            v61Var.animate().cancel();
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
        v61Var.setVisibility(0);
        ViewPropertyAnimator alpha = this.p1.animate().alpha(!z2 ? 1.0f : 0.0f);
        h63 h63Var = h63.h;
        final byte b = 0;
        alpha.setInterpolator(h63Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: js7
            public final /* synthetic */ ls7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z4 = z3;
                ls7 ls7Var = this.b;
                switch (b2) {
                    case 0:
                        if (!z4) {
                            ls7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            ls7Var.o1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            ls7Var.q1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.o1.setVisibility(0);
        final byte b2 = 1;
        this.o1.animate().alpha(!z2 ? 1.0f : 0.0f).setInterpolator(h63Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: js7
            public final /* synthetic */ ls7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z4 = z3;
                ls7 ls7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            ls7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            ls7Var.o1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            ls7Var.q1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.q1.setVisibility(0);
        final byte b3 = 2;
        this.q1.animate().alpha(z2 ? 1.0f : 0.0f).setInterpolator(h63Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: js7
            public final /* synthetic */ ls7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                boolean z4 = z3;
                ls7 ls7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            ls7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            ls7Var.o1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            ls7Var.q1.setVisibility(4);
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
        kd6 kd6Var = this.s1;
        ImageView imageView = this.J1;
        if (isEmpty) {
            vs8.u(imageView.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f), h63.h, 420L);
            kd6Var.setText("");
            E0(true);
            return;
        }
        vs8.u(imageView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), h63.h, 420L);
        imageView.setImageDrawable(new xj2(nm.M(30.0f), nm.M(3.0f), aje.u0(aje.g5, this.K0)));
        kd6Var.setText("");
        E0(true);
        byte b2 = 14;
        aa5 aa5Var = new aa5(this, str, b2);
        rxb rxbVar = (rxb) hx2.r(this.a).o0.get(sf8.i(str, false));
        if (rxbVar == null) {
            ptd ptdVar = new ptd();
            ptdVar.phone = sf8.i(str, false);
            this.U1 = ConnectionsManager.getInstance(this.a).sendRequest(ptdVar, new eh7(this, aa5Var, b));
        } else {
            qzc b22 = gj7.w1(this.a).b2(Long.valueOf(rxbVar.user_id));
            if (b22 != null) {
                aa5Var.a(b22);
            } else {
                xl7.b0(this.a).a.b(new jg7(this, rxbVar, aa5Var, b2));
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

    @Override // dz0
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        int i = aje.A6;
        arrayList.add(new eke(this.l1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.m1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        int i2 = aje.e6;
        arrayList.add(new eke(this.G1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        int i3 = aje.f6;
        arrayList.add(new eke(this.G1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(this.I1, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.B6));
        arrayList.add(new eke(this.I1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.I1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i3));
        return arrayList;
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        nm.i3(new gs7(this, (byte) 0), 50L);
    }

    @Override // dz0
    public final void m0() {
        int themedColor;
        super.m0();
        try {
            RadialProgressView radialProgressView = this.Q1;
            e eVar = this.E1;
            if (radialProgressView != null && eVar != null) {
                radialProgressView.setProgressColor(eVar.getThemedColor(aje.Bi));
            }
            FrameLayout frameLayout = this.R1;
            if (frameLayout != null && eVar != null && ((themedColor = eVar.getThemedColor(aje.xi)) != this.V1 || this.W1 != aje.I.o())) {
                this.W1 = aje.I.o();
                this.V1 = themedColor;
                aje.G1(frameLayout.getBackground(), themedColor, false);
                aje.G1(frameLayout.getBackground(), sie.b(themedColor), true);
                frameLayout.invalidate();
            }
            ImageView imageView = this.J1;
            if (imageView == null || !(imageView.getDrawable() instanceof xj2)) {
                return;
            }
            ((xj2) imageView.getDrawable()).b(aje.u0(aje.g5, this.K0));
            imageView.invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.y1) {
            this.y1 = false;
            return;
        }
        this.w1 = true;
        this.G1.setText(((b03) this.t1.get(i)).c);
        this.w1 = false;
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        super.show();
        this.l1.getEditText().requestFocus();
        this.l1.getEditText().setSelection(this.l1.getEditText().length());
        nm.i3(new gs7(this, (byte) 1), 50L);
    }

    @Override // dz0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.y7));
        hashSet.add(Integer.valueOf(aje.x7));
        hashSet.add(Integer.valueOf(aje.f6));
        hashSet.add(Integer.valueOf(aje.B6));
    }

    public final void z0() {
        this.z1 = true;
        nm.Y3(this.P1, false, 0.5f, true, true);
        nm.Y3(this.Q1, true, 0.5f, true, true);
        String str = "+" + this.G1.getText().toString() + this.I1.getText().toString();
        String obj = this.l1.getEditText().getText().toString();
        String obj2 = this.m1.getEditText().getText().toString();
        e38 e38Var = this.q1;
        String obj3 = e38Var.getVisibility() == 0 ? e38Var.getEditText().getText().toString() : "";
        ltd ltdVar = new ltd();
        c3c c3cVar = new c3c();
        c3cVar.first_name = obj;
        c3cVar.last_name = obj2;
        c3cVar.phone = str;
        if (!TextUtils.isEmpty(obj3)) {
            c3cVar.flags |= 1;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            c3cVar.note = tL_textWithEntities;
            tL_textWithEntities.text = obj3;
        }
        ltdVar.contacts.add(c3cVar);
        ConnectionsManager.getInstance(this.a).bindRequestToGuid(ConnectionsManager.getInstance(this.a).sendRequest(ltdVar, new me5(this, c3cVar, ltdVar, (byte) 23), 2), this.F1);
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
