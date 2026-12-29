// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.telephony.PhoneNumberUtils;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import j$.util.Collection;
import j$.util.Comparator$-CC;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jp6 extends axa implements AdapterView.OnItemSelectedListener, ax7 {
    public static final /* synthetic */ int n0 = 0;
    public final oi2 H;
    public byte I;
    public d03 J;
    public final ArrayList K;
    public final HashMap L;
    public final HashMap M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public int S;
    public long T;
    public Toast U;
    public String V;
    public int W;
    public final hp6 a;
    public String a0;
    public final hp6 b;
    public boolean b0;
    public final TextView c;
    public boolean c0;
    public final vke d;
    public boolean d0;
    public final w48 e;
    public boolean e0;
    public final w48 f;
    public boolean f0;
    public CancellationTokenSource g0;
    public final TextView h;
    public ze h0;
    public ze i0;
    public boolean j0;
    public boolean k0;
    public kf7 l0;
    public final /* synthetic */ kp6 m0;
    public final od6 n;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final oi2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp6(kp6 kp6Var, Context context) {
        super(context);
        int i;
        this.m0 = kp6Var;
        final byte b = 0;
        this.I = (byte) 0;
        this.K = new ArrayList();
        this.L = new HashMap();
        this.M = new HashMap();
        this.N = false;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.R = false;
        this.S = 0;
        this.T = 0L;
        this.W = -1;
        this.j0 = false;
        this.k0 = false;
        final byte b2 = 1;
        setOrientation(1);
        setGravity(17);
        TextView textView = new TextView(context);
        this.c = textView;
        eu2.t(textView, 1, 18.0f);
        final byte b3 = 2;
        textView.setText(fj6.M0(kp6Var.J == 2 ? 2131752481 : 2131742117, null));
        textView.setGravity(17);
        textView.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView, euh.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        byte b4 = 13;
        textView.setOnClickListener(new wy5(this, context, b4));
        od6 od6Var = new od6(context, null);
        this.n = od6Var;
        od6Var.setText(fj6.M0(kp6Var.J == 2 ? 2131752482 : 2131744327, null));
        od6Var.setTextSize(1, 14.0f);
        od6Var.setGravity(17);
        od6Var.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(od6Var, euh.t(-1, -2, 1, 32, 8, 32, 0));
        vke vkeVar = new vke(context);
        this.d = vkeVar;
        vkeVar.setFactory(new vn3(context, b2));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
        loadAnimation.setInterpolator(tw3.e);
        vkeVar.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(R.drawable.msg_inputarrow);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView(vkeVar, euh.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, euh.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        w48 w48Var = new w48(context, null);
        this.e = w48Var;
        w48Var.setText(fj6.M0(2131751677, null));
        w48Var.addView(linearLayout, euh.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        w48Var.setForceUseCenter(true);
        w48Var.setFocusable(true);
        w48Var.setContentDescription(fj6.M0(2131751677, null));
        w48Var.setOnFocusChangeListener(new lu0(this, b4));
        addView(w48Var, euh.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        w48Var.setOnClickListener(new View.OnClickListener(this) { // from class: cp6
            public final /* synthetic */ jp6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                v41 v41Var;
                String str;
                int i2;
                int i3;
                byte b5 = b3;
                jp6 jp6Var = this.b;
                switch (b5) {
                    case 0:
                        kp6 kp6Var2 = jp6Var.m0;
                        if (kp6Var2.getParentActivity() != null) {
                            boolean z = !kp6Var2.H;
                            kp6Var2.H = z;
                            ((oi2) view).c(z, true);
                            boolean z2 = kp6Var2.H;
                            tx5 tx5Var = kp6Var2.d0;
                            if (z2) {
                                v41Var = new v41(tx5Var, null);
                                str = "SyncContactsOn";
                                i2 = 2131743705;
                                i3 = R.raw.contacts_sync_on;
                            } else {
                                v41Var = new v41(tx5Var, null);
                                str = "SyncContactsOff";
                                i2 = 2131743706;
                                i3 = R.raw.contacts_sync_off;
                            }
                            eu2.v(str, i2, v41Var, i3, 36);
                            break;
                        }
                        break;
                    case 1:
                        kp6 kp6Var3 = jp6Var.m0;
                        if (kp6Var3.getParentActivity() != null) {
                            boolean z3 = !kp6Var3.I;
                            kp6Var3.I = z3;
                            ((oi2) view).c(z3, true);
                            if (kp6Var3.getConnectionsManager().isTestBackend() != kp6Var3.I) {
                                kp6Var3.getConnectionsManager().switchBackend(false);
                                mk7 messagesController = kp6Var3.getMessagesController();
                                messagesController.getConnectionsManager().sendRequest(new pxd(), new re7(messagesController, (byte) 25), 10);
                            }
                            jp6Var.s();
                            break;
                        }
                        break;
                    default:
                        h03 h03Var = new h03(jp6Var.K, true);
                        h03Var.r = new fp6(jp6Var);
                        jp6Var.m0.presentFragment(h03Var);
                        break;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        w48 w48Var2 = new w48(context, null);
        this.f = w48Var2;
        w48Var2.addView(linearLayout2, euh.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        w48Var2.setText(fj6.M0(2131746822, null));
        addView(w48Var2, euh.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, euh.o(-2, -2));
        hp6 hp6Var = new hp6(this, context, b);
        this.a = hp6Var;
        hp6Var.setInputType(3);
        hp6Var.setCursorSize(nm.M(20.0f));
        hp6Var.setCursorWidth(1.5f);
        hp6Var.setPadding(nm.M(10.0f), 0, 0, 0);
        hp6Var.setTextSize(1, 16.0f);
        hp6Var.setMaxLines(1);
        hp6Var.setGravity(19);
        hp6Var.setImeOptions(268435461);
        hp6Var.setBackground(null);
        hp6Var.setShowSoftInputOnFocus(nm.E1());
        hp6Var.setContentDescription(fj6.M0(2131748346, null));
        linearLayout2.addView(hp6Var, euh.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        hp6Var.addTextChangedListener(new i25(this, (byte) 8));
        hp6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: bp6
            public final /* synthetic */ jp6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b5 = b2;
                jp6 jp6Var = this.b;
                switch (b5) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        zo6 zo6Var = jp6Var.m0.f0;
                        if (zo6Var != null) {
                            zo6Var.h.callOnClick();
                        } else {
                            jp6Var.h(null);
                        }
                        return true;
                    default:
                        hp6 hp6Var2 = jp6Var.b;
                        if (i2 != 5) {
                            return false;
                        }
                        hp6Var2.requestFocus();
                        hp6Var2.setSelection(hp6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = euh.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, nm.M(0.5f));
        linearLayout2.addView(view, k);
        hp6 hp6Var2 = new hp6(this, context, b2);
        this.b = hp6Var2;
        hp6Var2.setInputType(3);
        hp6Var2.setPadding(0, 0, 0, 0);
        hp6Var2.setCursorSize(nm.M(20.0f));
        hp6Var2.setCursorWidth(1.5f);
        hp6Var2.setTextSize(1, 16.0f);
        hp6Var2.setMaxLines(1);
        hp6Var2.setGravity(19);
        hp6Var2.setImeOptions(268435461);
        hp6Var2.setBackground(null);
        hp6Var2.setShowSoftInputOnFocus(nm.E1());
        hp6Var2.setContentDescription(fj6.M0(2131746822, null));
        linearLayout2.addView(hp6Var2, euh.c(36.0f, -1));
        hp6Var2.addTextChangedListener(new ul2(this, b2));
        hp6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: bp6
            public final /* synthetic */ jp6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b5 = b;
                jp6 jp6Var = this.b;
                switch (b5) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        zo6 zo6Var = jp6Var.m0.f0;
                        if (zo6Var != null) {
                            zo6Var.h.callOnClick();
                        } else {
                            jp6Var.h(null);
                        }
                        return true;
                    default:
                        hp6 hp6Var22 = jp6Var.b;
                        if (i2 != 5) {
                            return false;
                        }
                        hp6Var22.requestFocus();
                        hp6Var22.setSelection(hp6Var22.length());
                        return true;
                }
            }
        });
        if (kp6Var.y && kp6Var.J == 0) {
            oi2 oi2Var = new oi2(context, 2);
            this.y = oi2Var;
            oi2Var.e(fj6.M0(2131743713, "SyncContacts"), "", kp6Var.H, false, false);
            addView(oi2Var, euh.t(-2, -1, 51, 16, 0, 16 + ((fj6.a0 && nm.Q1()) ? 56 : 0), 0));
            oi2Var.setOnClickListener(new View.OnClickListener(this) { // from class: cp6
                public final /* synthetic */ jp6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    v41 v41Var;
                    String str;
                    int i2;
                    int i3;
                    byte b5 = b;
                    jp6 jp6Var = this.b;
                    switch (b5) {
                        case 0:
                            kp6 kp6Var2 = jp6Var.m0;
                            if (kp6Var2.getParentActivity() != null) {
                                boolean z = !kp6Var2.H;
                                kp6Var2.H = z;
                                ((oi2) view2).c(z, true);
                                boolean z2 = kp6Var2.H;
                                tx5 tx5Var = kp6Var2.d0;
                                if (z2) {
                                    v41Var = new v41(tx5Var, null);
                                    str = "SyncContactsOn";
                                    i2 = 2131743705;
                                    i3 = R.raw.contacts_sync_on;
                                } else {
                                    v41Var = new v41(tx5Var, null);
                                    str = "SyncContactsOff";
                                    i2 = 2131743706;
                                    i3 = R.raw.contacts_sync_off;
                                }
                                eu2.v(str, i2, v41Var, i3, 36);
                                break;
                            }
                            break;
                        case 1:
                            kp6 kp6Var3 = jp6Var.m0;
                            if (kp6Var3.getParentActivity() != null) {
                                boolean z3 = !kp6Var3.I;
                                kp6Var3.I = z3;
                                ((oi2) view2).c(z3, true);
                                if (kp6Var3.getConnectionsManager().isTestBackend() != kp6Var3.I) {
                                    kp6Var3.getConnectionsManager().switchBackend(false);
                                    mk7 messagesController = kp6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new pxd(), new re7(messagesController, (byte) 25), 10);
                                }
                                jp6Var.s();
                                break;
                            }
                            break;
                        default:
                            h03 h03Var = new h03(jp6Var.K, true);
                            h03Var.r = new fp6(jp6Var);
                            jp6Var.m0.presentFragment(h03Var);
                            break;
                    }
                }
            });
            i = 48;
        } else {
            i = 72;
        }
        boolean z = z21.a;
        if (kp6Var.J == 0) {
            oi2 oi2Var2 = new oi2(context, 2);
            this.H = oi2Var2;
            String M0 = fj6.M0(2131751529, null);
            boolean isTestBackend = kp6Var.getConnectionsManager().isTestBackend();
            kp6Var.I = isTestBackend;
            oi2Var2.e(M0, "", isTestBackend, false, false);
            addView(oi2Var2, euh.t(-2, -1, 51, 16, 0, 16 + ((fj6.a0 && nm.Q1()) ? 56 : 0), 0));
            i -= 24;
            oi2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: cp6
                public final /* synthetic */ jp6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    v41 v41Var;
                    String str;
                    int i2;
                    int i3;
                    byte b5 = b2;
                    jp6 jp6Var = this.b;
                    switch (b5) {
                        case 0:
                            kp6 kp6Var2 = jp6Var.m0;
                            if (kp6Var2.getParentActivity() != null) {
                                boolean z2 = !kp6Var2.H;
                                kp6Var2.H = z2;
                                ((oi2) view2).c(z2, true);
                                boolean z22 = kp6Var2.H;
                                tx5 tx5Var = kp6Var2.d0;
                                if (z22) {
                                    v41Var = new v41(tx5Var, null);
                                    str = "SyncContactsOn";
                                    i2 = 2131743705;
                                    i3 = R.raw.contacts_sync_on;
                                } else {
                                    v41Var = new v41(tx5Var, null);
                                    str = "SyncContactsOff";
                                    i2 = 2131743706;
                                    i3 = R.raw.contacts_sync_off;
                                }
                                eu2.v(str, i2, v41Var, i3, 36);
                                break;
                            }
                            break;
                        case 1:
                            kp6 kp6Var3 = jp6Var.m0;
                            if (kp6Var3.getParentActivity() != null) {
                                boolean z3 = !kp6Var3.I;
                                kp6Var3.I = z3;
                                ((oi2) view2).c(z3, true);
                                if (kp6Var3.getConnectionsManager().isTestBackend() != kp6Var3.I) {
                                    kp6Var3.getConnectionsManager().switchBackend(false);
                                    mk7 messagesController = kp6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new pxd(), new re7(messagesController, (byte) 25), 10);
                                }
                                jp6Var.s();
                                break;
                            }
                            break;
                        default:
                            h03 h03Var = new h03(jp6Var.K, true);
                            h03Var.r = new fp6(jp6Var);
                            jp6Var.m0.presentFragment(h03Var);
                            break;
                    }
                }
            });
        }
        if (i > 0 && !nm.Q1()) {
            View space = new Space(context);
            space.setMinimumHeight(nm.M(i));
            addView(space, euh.o(-2, -2));
        }
        HashMap hashMap = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                d03 d03Var = new d03();
                d03Var.a = split[2];
                String str = split[0];
                d03Var.c = str;
                d03Var.d = split[1];
                if (!TextUtils.equals(str, "FT")) {
                    String i0 = fj6.i0(2131750439, d03Var.d);
                    if (!TextUtils.isEmpty(i0) && !TextUtils.equals(d03Var.d, i0)) {
                        d03Var.b = d03Var.a;
                        d03Var.a = i0;
                    }
                }
                this.K.add(0, d03Var);
                List list = (List) this.L.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.L;
                    String str2 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str2, arrayList);
                    list = arrayList;
                }
                list.add(d03Var);
                if (split.length > 3) {
                    this.M.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        Collections.sort(this.K, Comparator$-CC.comparing(new v10((byte) 10)));
        try {
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        ConnectionsManager.getInstance(kp6Var.getAccountInstance().a).sendRequest(new cnd((byte) 25), new j04(this, hashMap, (byte) 23), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.I = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            hp6 hp6Var3 = this.b;
            hp6Var3.setSelection(hp6Var3.length());
        } else {
            this.a.requestFocus();
        }
        s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCountryButtonText(CharSequence charSequence) {
        Animation loadAnimation = AnimationUtils.loadAnimation(a.b, (this.d.getCurrentView().getText() == null || charSequence != null) ? R.anim.text_out : R.anim.text_out_down);
        loadAnimation.setInterpolator(tw3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        this.d.a(charSequence, ((TextUtils.isEmpty(charSequence) && TextUtils.isEmpty(text)) || Objects.equals(text, charSequence)) ? false : true, false);
        w48 w48Var = this.e;
        float f = charSequence != null ? 1.0f : 0.0f;
        w48Var.b(f, f, true);
    }

    @Override // axa
    public final boolean a() {
        return true;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        if (i == ex7.r4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = ex7.K2;
        if (i == i5) {
            kp6 kp6Var = this.m0;
            i3 = ((e) kp6Var).currentAccount;
            if (i2 == i3 && this.e0) {
                this.e0 = false;
                i4 = ((e) kp6Var).currentAccount;
                ex7.f(i4).n(this, i5);
                if (o()) {
                    t();
                }
            }
        }
    }

    @Override // axa
    public final void e() {
        this.Q = false;
    }

    @Override // axa
    public final void f() {
        int i;
        kf7 kf7Var = this.l0;
        if (kf7Var != null) {
            kf7Var.run();
            this.l0 = null;
        }
        this.f0 = true;
        if (this.e0) {
            this.e0 = false;
            i = ((e) this.m0).currentAccount;
            ex7.f(i).n(this, ex7.K2);
        }
        CancellationTokenSource cancellationTokenSource = this.g0;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
            this.g0 = null;
        }
        ze zeVar = this.h0;
        if (zeVar != null) {
            zeVar.dismiss();
            this.h0 = null;
        }
        ze zeVar2 = this.i0;
        if (zeVar2 != null) {
            zeVar2.dismiss();
            this.i0 = null;
        }
    }

    @Override // axa
    public String getHeaderName() {
        return fj6.M0(2131742107, "YourPhone");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // axa
    public final void h(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ArrayList arrayList;
        i8d i8dVar;
        int i;
        int i2;
        jac jacVar;
        urd urdVar;
        int i3;
        if (this.m0.getParentActivity() == null || this.Q || this.m0.x0) {
            return;
        }
        TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        boolean z6 = z21.a;
        ug4.b("sim status = " + telephonyManager.getSimState());
        byte b = 0;
        if (this.a.length() == 0 || this.b.length() == 0) {
            kp6.U1(this.f, false);
            return;
        }
        String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
        byte b2 = 1;
        if (!this.R) {
            Point point = nm.q;
            if (point.x > point.y && !this.m0.H1() && this.m0.W.J() > nm.M(20.0f)) {
                kp6 kp6Var = this.m0;
                kp6Var.X = new ap6(this, b2);
                nm.x1(kp6Var.fragmentView);
                return;
            }
            kp6 kp6Var2 = this.m0;
            Context context = this.m0.fragmentView.getContext();
            kp6 kp6Var3 = this.m0;
            kp6Var2.f0 = new zo6(context, (ViewGroup) kp6Var3.fragmentView, kp6Var3.R, str2, new be3((Object) this, (byte) 19));
            zo6 zo6Var = this.m0.f0;
            zo6Var.getClass();
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
            duration.addListener(new yo6(zo6Var, b));
            duration.addUpdateListener(new vo6(zo6Var, (byte) 1));
            duration.setInterpolator(i63.f);
            duration.start();
            return;
        }
        this.R = false;
        zo6 zo6Var2 = this.m0.f0;
        if (zo6Var2 != null) {
            int i4 = zo6.J;
            zo6Var2.a();
        }
        boolean P1 = nm.P1();
        if (P1) {
            z3 = this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            z4 = this.m0.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i5 = Build.VERSION.SDK_INT;
            z5 = i5 < 28 || this.m0.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z7 = i5 < 26 || this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            if (this.m0.w) {
                z = P1;
                if (!"888".equals(this.a.getText().toString())) {
                    this.m0.r.clear();
                    if (!z3) {
                        this.m0.r.add("android.permission.READ_PHONE_STATE");
                    }
                    if (!z4) {
                        this.m0.r.add("android.permission.CALL_PHONE");
                    }
                    if (!z5) {
                        this.m0.r.add("android.permission.READ_CALL_LOG");
                    }
                    if (!z7 && i5 >= 26) {
                        this.m0.r.add("android.permission.READ_PHONE_NUMBERS");
                    }
                    if (!this.m0.r.isEmpty()) {
                        SharedPreferences g1 = mk7.g1();
                        if (!g1.getBoolean("firstlogin", true) && !this.m0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.m0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                            try {
                                this.m0.getParentActivity().requestPermissions((String[]) this.m0.r.toArray(new String[0]), 6);
                                return;
                            } catch (Exception e) {
                                ug4.g(e, true);
                                return;
                            }
                        }
                        g1.edit().putBoolean("firstlogin", false).commit();
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.m0.getParentActivity());
                        alertDialog$Builder.j(fj6.M0(2131751694, "Continue"), null);
                        int i6 = R.raw.calls_log;
                        if (!z3 && (!z4 || !z5)) {
                            alertDialog$Builder.a.X = fj6.M0(2131754227, "AllowReadCallAndLog");
                        } else if (z4 && z5) {
                            alertDialog$Builder.a.X = fj6.M0(2131754228, "AllowReadCall");
                            i6 = R.raw.incoming_calls;
                        } else {
                            alertDialog$Builder.a.X = fj6.M0(2131754226, "AllowReadCallLog");
                        }
                        int i7 = yle.F5;
                        alertDialog$Builder.l(i6, 46, yle.v0(null, i7, false), null);
                        alertDialog$Builder.m(i7, null);
                        kp6 kp6Var4 = this.m0;
                        kp6Var4.h = kp6Var4.showDialog(alertDialog$Builder.a);
                        this.R = true;
                        return;
                    }
                }
            } else {
                z = P1;
            }
            z2 = true;
        } else {
            z = P1;
            z2 = true;
            z3 = true;
            z4 = true;
            z5 = true;
        }
        if (this.I == z2) {
            this.m0.P1(fj6.M0(2131745599, null), fj6.M0(2131752057, "ChooseCountry"));
            this.m0.O1(false, z2);
            return;
        }
        String str3 = "";
        String i8 = kh8.i("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
        kp6 kp6Var5 = this.m0;
        if (kp6Var5.J == 0 && (kp6Var5.getParentActivity() instanceof LaunchActivity)) {
            for (int i9 = 0; i9 < 4; i9++) {
                t9f h = t9f.h(i9);
                if (h.o() && PhoneNumberUtils.compare(i8, h.f().phone)) {
                    boolean isTestBackend = ConnectionsManager.getInstance(i9).isTestBackend();
                    kp6 kp6Var6 = this.m0;
                    if (isTestBackend == kp6Var6.I) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(kp6Var6.getParentActivity());
                        alertDialog$Builder2.a.V = fj6.M0(R.string.AppName, null);
                        alertDialog$Builder2.a.X = fj6.M0(2131754704, "AccountAlreadyLoggedIn");
                        alertDialog$Builder2.j(fj6.M0(2131754689, "AccountSwitch"), new oi((Object) this, i9, (byte) 13));
                        alertDialog$Builder2.g(fj6.M0(2131747363, "OK"), null);
                        this.m0.showDialog(alertDialog$Builder2.a);
                        this.m0.O1(false, true);
                        return;
                    }
                }
            }
        }
        tzb tzbVar = new tzb();
        tzbVar.allow_flashcall = z && z3 && z4 && z5;
        tzbVar.allow_missed_call = z && z3;
        boolean hasServices = b.b.hasServices();
        tzbVar.allow_firebase = hasServices;
        tzbVar.allow_app_hash = hasServices;
        if (this.m0.r0 || TextUtils.isEmpty(z21.f)) {
            tzbVar.allow_firebase = false;
        }
        ArrayList b3 = eug.b();
        if (b3 != null) {
            for (int i10 = 0; i10 < b3.size(); i10++) {
                if (((d8d) b3.get(i10)).future_auth_token != null) {
                    if (tzbVar.logout_tokens == null) {
                        tzbVar.logout_tokens = new ArrayList<>();
                    }
                    boolean z8 = z21.a;
                    ug4.b("login token to check ".concat(new String(((d8d) b3.get(i10)).future_auth_token, StandardCharsets.UTF_8)));
                    tzbVar.logout_tokens.add(((d8d) b3.get(i10)).future_auth_token);
                    if (tzbVar.logout_tokens.size() >= 20) {
                        break;
                    }
                }
            }
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens", 0);
        int i11 = sharedPreferences.getInt("count", 0);
        if (i11 == 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            int i12 = 0;
            while (i12 < i11) {
                SharedPreferences sharedPreferences2 = sharedPreferences;
                SerializedData serializedData = new SerializedData(Utilities.w(sharedPreferences.getString("log_out_token_" + i12, str3)));
                String str4 = str3;
                int readInt32 = serializedData.readInt32(true);
                if (-1012759713 != readInt32) {
                    int i13 = i8d.a;
                    i8dVar = null;
                } else {
                    i8dVar = new i8d();
                }
                int i14 = i12;
                int i15 = i11;
                i8d i8dVar2 = (i8d) TLObject.TLdeserialize("auth.loggedOut", i8dVar, (InputSerializedData) serializedData, readInt32, true);
                if (i8dVar2 != null) {
                    arrayList.add(i8dVar2);
                }
                i12 = i14 + 1;
                sharedPreferences = sharedPreferences2;
                str3 = str4;
                i11 = i15;
            }
        }
        if (arrayList != null) {
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                ArrayList<byte[]> arrayList2 = tzbVar.logout_tokens;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    tzbVar.logout_tokens = arrayList2;
                }
                arrayList2.add(((i8d) arrayList.get(i16)).future_auth_token);
                if (tzbVar.logout_tokens.size() >= 20) {
                    break;
                }
            }
            SharedPreferences sharedPreferences3 = a.b.getSharedPreferences("saved_tokens", 0);
            ArrayList arrayList3 = new ArrayList();
            sharedPreferences3.edit().clear().apply();
            System.currentTimeMillis();
            for (int i17 = 0; i17 < Math.min(20, arrayList.size()); i17++) {
                arrayList3.add((i8d) arrayList.get(i17));
            }
            if (arrayList3.size() > 0) {
                SharedPreferences.Editor edit = sharedPreferences3.edit();
                edit.putInt("count", arrayList3.size());
                for (int i18 = 0; i18 < arrayList3.size(); i18++) {
                    SerializedData serializedData2 = new SerializedData(((i8d) arrayList3.get(i18)).getObjectSize());
                    ((i8d) arrayList3.get(i18)).serializeToStream(serializedData2);
                    edit.putString("log_out_token_" + i18, Utilities.f(serializedData2.toByteArray()));
                }
                edit.apply();
            }
        }
        if (tzbVar.logout_tokens != null) {
            tzbVar.flags |= 64;
        }
        SharedPreferences sharedPreferences4 = a.b.getSharedPreferences("mainconfig", 0);
        sharedPreferences4.edit().remove("sms_hash_code").apply();
        if (tzbVar.allow_app_hash) {
            SharedPreferences.Editor edit2 = sharedPreferences4.edit();
            a.t();
            edit2.putString("sms_hash", "O2P2z+/jBpJ").apply();
        } else {
            sharedPreferences4.edit().remove("sms_hash").apply();
        }
        if (tzbVar.allow_flashcall) {
            try {
                HashSet G1 = this.m0.G1();
                if (G1.isEmpty()) {
                    tzbVar.unknown_number = true;
                    if (t9f.c() > 0) {
                        tzbVar.allow_flashcall = false;
                    } else {
                        tzbVar.current_number = false;
                    }
                } else {
                    tzbVar.unknown_number = false;
                    tzbVar.current_number = Collection.-EL.stream(G1).anyMatch(new l66(i8, (byte) 1));
                }
            } catch (Exception e2) {
                tzbVar.unknown_number = true;
                ug4.g(e2, true);
            }
        }
        kp6 kp6Var7 = this.m0;
        if (kp6Var7.J == 2) {
            bpd bpdVar = new bpd();
            bpdVar.phone_number = i8;
            bpdVar.settings = tzbVar;
            urdVar = bpdVar;
        } else {
            i = ((e) kp6Var7).currentAccount;
            ConnectionsManager.getInstance(i).cleanup(false);
            urd urdVar2 = new urd();
            urdVar2.api_hash = z21.e;
            urdVar2.api_id = z21.d;
            urdVar2.phone_number = i8;
            i2 = ((e) this.m0).currentAccount;
            yua n = yua.n(i2);
            if (i8.equals(this.a0) || n.q(i8)) {
                int i19 = -1;
                f51 m = t4.m(-1, a.b, i8);
                if (m.b || (jacVar = (jac) m.c) == null) {
                    Context context2 = a.b;
                    jac jacVar2 = new jac();
                    jacVar2.status = src.f;
                    jacVar2.env = t4.n(context2);
                    jacVar2.active_subscription_count = 0;
                    jacVar2.flags |= 16;
                    jacVar = jacVar2;
                } else {
                    jacVar.fresh = true;
                }
                jacVar.trigger = "login";
                jacVar.seq = Math.max(System.currentTimeMillis(), n.N + 1);
                jacVar.check_date = (int) (System.currentTimeMillis() / 1000);
                n.N = jacVar.seq;
                jac jacVar3 = (jac) m.c;
                if (jacVar3 != null && (jacVar3.flags & 2) != 0) {
                    i19 = jacVar3.matched_subscription_id;
                }
                n.O = i19;
                n.P = i8;
                n.v("login snapshot: ".concat(yua.f(jacVar)));
                tzbVar.sim_status = jacVar;
            }
            urdVar2.settings = tzbVar;
            urdVar = urdVar2;
        }
        urd urdVar3 = urdVar;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText()));
        try {
            bundle.putString("ephone", "+" + kh8.i(this.a.getText().toString(), false) + " " + kh8.i(this.b.getText().toString(), false));
        } catch (Exception e3) {
            ug4.g(e3, true);
            bundle.putString("ephone", "+" + i8);
        }
        bundle.putString("phoneFormated", i8);
        d03 d03Var = this.J;
        if (d03Var != null) {
            bundle.putString("country", d03Var.c);
        }
        this.Q = true;
        cl2 cl2Var = new cl2((byte) 24, false);
        cl2Var.c = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
        cl2Var.b = this.J;
        cl2Var.d = (List) this.M.get(this.a.getText().toString());
        i3 = ((e) this.m0).currentAccount;
        this.m0.R1(ConnectionsManager.getInstance(i3).sendRequest(urdVar3, new ip0((Object) this, (Object) bundle, (Object) i8, (Object) cl2Var, (Object) tzbVar, (Object) urdVar3, (byte) 2), 27), true);
    }

    @Override // axa
    public final void j() {
        q();
        byte b = 0;
        oi2 oi2Var = this.y;
        if (oi2Var != null) {
            oi2Var.c(this.m0.H, false);
        }
        nm.i3(new ap6(this, b), kp6.G0);
    }

    @Override // axa
    public final void k(Bundle bundle) {
        String string = bundle.getString("phoneview_code");
        if (string != null) {
            this.a.setText(string);
        }
        String string2 = bundle.getString("phoneview_phone");
        if (string2 != null) {
            this.b.setText(string2);
        }
    }

    @Override // axa
    public final void l(Bundle bundle) {
        String obj = this.a.getText().toString();
        if (obj.length() != 0) {
            bundle.putString("phoneview_code", obj);
        }
        String obj2 = this.b.getText().toString();
        if (obj2.length() != 0) {
            bundle.putString("phoneview_phone", obj2);
        }
    }

    public final boolean o() {
        kp6 kp6Var = this.m0;
        Activity parentActivity = kp6Var.getParentActivity();
        return (this.f0 || this.Q || kp6Var.a != 0 || parentActivity == null || parentActivity.isFinishing()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.e().b(this, ex7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.e().n(this, ex7.r4);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.N) {
            this.N = false;
            return;
        }
        this.O = true;
        this.a.setText(((d03) this.K.get(i)).c);
        this.O = false;
    }

    public final void q() {
        boolean z;
        d03 d03Var;
        if (this.c0 || this.m0.J != 0) {
            return;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            if (nm.P1()) {
                boolean z2 = this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
                int i = Build.VERSION.SDK_INT;
                boolean z3 = i < 26 || this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
                kp6 kp6Var = this.m0;
                if (kp6Var.x && (!z2 || !z3)) {
                    kp6Var.s.clear();
                    if (!z2) {
                        this.m0.s.add("android.permission.READ_PHONE_STATE");
                    }
                    if (!z3 && i >= 26) {
                        this.m0.s.add("android.permission.READ_PHONE_NUMBERS");
                    }
                    if (this.m0.s.isEmpty()) {
                        return;
                    }
                    this.m0.h0 = true;
                    new dn6((Object) this, (Object) new ArrayList(this.m0.s), (byte) 9).run();
                    return;
                }
                this.c0 = true;
                if (!kp6Var.y && z2 && z3) {
                    this.a.setAlpha(0.0f);
                    this.b.setAlpha(0.0f);
                    String i2 = kh8.i(telephonyManager.getLine1Number(), false);
                    if (!TextUtils.isEmpty(i2)) {
                        int i3 = 4;
                        String str = null;
                        if (i2.length() > 4) {
                            while (true) {
                                if (i3 < 1) {
                                    z = false;
                                    break;
                                }
                                String substring = i2.substring(0, i3);
                                List list = (List) this.L.get(substring);
                                if (list == null) {
                                    d03Var = null;
                                } else if (list.size() > 1) {
                                    String string = mk7.g1().getString("phone_code_last_matched_" + substring, null);
                                    d03Var = (d03) list.get(list.size() - 1);
                                    if (string != null) {
                                        ArrayList arrayList = this.K;
                                        int size = arrayList.size();
                                        int i4 = 0;
                                        while (true) {
                                            if (i4 >= size) {
                                                break;
                                            }
                                            Object obj = arrayList.get(i4);
                                            i4++;
                                            d03 d03Var2 = (d03) obj;
                                            if (Objects.equals(d03Var2.d, string)) {
                                                d03Var = d03Var2;
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    d03Var = (d03) list.get(0);
                                }
                                if (d03Var != null) {
                                    str = i2.substring(i3);
                                    this.a.setText(substring);
                                    z = true;
                                    break;
                                }
                                i3--;
                            }
                            if (!z) {
                                str = i2.substring(1);
                                this.a.setText(i2.substring(0, 1));
                            }
                        }
                        if (str != null) {
                            this.b.requestFocus();
                            this.b.setText(str);
                            hp6 hp6Var = this.b;
                            hp6Var.setSelection(hp6Var.length());
                        }
                    }
                    if (this.b.length() <= 0) {
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                        return;
                    }
                    AnimatorSet duration = new AnimatorSet().setDuration(300L);
                    hp6 hp6Var2 = this.a;
                    Property property = View.ALPHA;
                    duration.playTogether(ObjectAnimator.ofFloat(hp6Var2, (Property<hp6, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.b, (Property<hp6, Float>) property, 1.0f));
                    duration.start();
                    this.R = true;
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void r() {
        int i;
        String str = this.V;
        hp6 hp6Var = this.b;
        String replace = hp6Var.getText() != null ? hp6Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.M;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.W != -1) {
                int selectionStart = hp6Var.getSelectionStart();
                int selectionEnd = hp6Var.getSelectionEnd();
                hp6Var.setHintText((String) null);
                hp6Var.setSelection(selectionStart, selectionEnd);
                this.W = -1;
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
            for (int i2 = 0; i2 < list.size(); i2++) {
                String str2 = (String) list.get(i2);
                if (str2.startsWith("X") || str2.startsWith("0")) {
                    i = i2;
                    break;
                }
            }
            if (i == -1) {
                i = 0;
            }
        }
        if (this.W != i) {
            String str3 = (String) ((List) hashMap.get(str)).get(i);
            int selectionStart2 = hp6Var.getSelectionStart();
            int selectionEnd2 = hp6Var.getSelectionEnd();
            hp6Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            hp6Var.setSelection(Math.max(0, Math.min(hp6Var.length(), selectionStart2)), Math.max(0, Math.min(hp6Var.length(), selectionEnd2)));
            this.W = i;
        }
    }

    public final void s() {
        rxd rxdVar = new rxd();
        rxdVar.lang_code = fj6.D0().B != null ? fj6.D0().B.c() : Locale.getDefault().getCountry();
        this.m0.getConnectionsManager().sendRequest(rxdVar, new ep6(this, (byte) 0), 10);
    }

    public final void t() {
        int i;
        int i2;
        int i3;
        kp6 kp6Var = this.m0;
        if (kp6Var.J != 0 || this.d0 || this.f0 || kp6Var.h0) {
            return;
        }
        i = ((e) kp6Var).currentAccount;
        mk7 w1 = mk7.w1(i);
        if (!w1.I3) {
            if (this.e0) {
                return;
            }
            this.e0 = true;
            i2 = ((e) kp6Var).currentAccount;
            ex7.f(i2).a(this, ex7.K2);
            i3 = ((e) kp6Var).currentAccount;
            ConnectionsManager.getInstance(i3).updateDcSettings();
            return;
        }
        this.d0 = true;
        boolean z = z21.j;
        byte b = 0;
        if (!z || !w1.J3) {
            u(false);
            return;
        }
        fn3 fn3Var = new fn3(this, (byte) 27);
        if (!z) {
            fn3Var.a(Collections.EMPTY_LIST);
            return;
        }
        un4 un4Var = yn4.a;
        if (un4Var == null) {
            Object b2 = en4.c().b(un4.class);
            b2.getClass();
            un4Var = (un4) b2;
            yn4.a = un4Var;
        }
        l6g.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
        s6g s6gVar = new s6g(on2.b(0, 1));
        g5g g5gVar = ((l6g) un4Var).a;
        lj0 lj0Var = g5g.l;
        Log.i(lj0Var.b, lj0Var.b("Requesting verification support info.", new Object[0]));
        the b3 = uhe.b();
        b3.c = new tc4[]{akg.a};
        b3.a = new nhf(s6gVar, (byte) 16);
        b3.d = (char) 37303;
        Task e = g5gVar.e(0, b3.a());
        e.getClass();
        Task continueWithTask = e.continueWithTask(new i3g());
        continueWithTask.getClass();
        continueWithTask.addOnSuccessListener(new lc(b), new vn4(fn3Var)).addOnFailureListener(new lc(b), new vn4(fn3Var));
    }

    public final void u(final boolean z) {
        boolean z2;
        final int i;
        kf7 kf7Var;
        kp6 kp6Var = this.m0;
        if (kp6Var.J != 0 || Build.VERSION.SDK_INT < 28 || !(z2 = z21.i) || this.k0) {
            return;
        }
        if (z || !this.j0) {
            this.k0 = true;
            this.j0 = true;
            final Context context = getContext();
            i = ((e) kp6Var).currentAccount;
            byte b = 0;
            final dp6 dp6Var = new dp6(this, b);
            if (z2) {
                context.getClass();
                final e43 e43Var = new e43(context);
                final boolean[] zArr = new boolean[1];
                final Runnable[] runnableArr = new Runnable[1];
                nrd nrdVar = new nrd();
                nrdVar.api_id = z21.d;
                nrdVar.api_hash = z21.e;
                runnableArr[0] = new ev2(i, ConnectionsManager.getInstance(i).sendRequestTyped(nrdVar, new lc(b), new nbf() { // from class: y98
                    @Override // nbf
                    public final void a(Object obj, Object obj2) {
                        ca8.b(zArr, dp6Var, z, e43Var, context, i, runnableArr, (j8d) obj, (TLRPC.TL_error) obj2);
                    }
                }, 8), (byte) 6);
                kf7Var = new kf7(zArr, runnableArr, (byte) 2);
            } else {
                kf7Var = null;
            }
            this.l0 = kf7Var;
        }
    }

    @Override // axa
    public final void updateColors() {
        this.c.setTextColor(yle.v0(null, yle.A6, false));
        int v0 = yle.v0(null, yle.x6, false);
        od6 od6Var = this.n;
        od6Var.setTextColor(v0);
        od6Var.setLinkTextColor(yle.v0(null, yle.Rc, false));
        int i = 0;
        while (true) {
            vke vkeVar = this.d;
            if (i >= vkeVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) vkeVar.getChildAt(i);
            textView.setTextColor(yle.v0(null, yle.A6, false));
            textView.setHintTextColor(yle.v0(null, yle.B6, false));
            i++;
        }
        int i2 = yle.B6;
        int v02 = yle.v0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        kp6.B1(imageView, v02, i3, mode);
        this.w = v02;
        int themedColor = this.m0.getThemedColor(yle.c6);
        kp6.C1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = yle.A6;
        this.h.setTextColor(yle.v0(null, i4, false));
        int v03 = yle.v0(null, i4, false);
        hp6 hp6Var = this.a;
        hp6Var.setTextColor(v03);
        int i5 = yle.f6;
        hp6Var.setCursorColor(yle.v0(null, i5, false));
        this.r.setBackgroundColor(yle.v0(null, yle.e6, false));
        int v04 = yle.v0(null, i4, false);
        hp6 hp6Var2 = this.b;
        hp6Var2.setTextColor(v04);
        hp6Var2.setHintTextColor(yle.v0(null, i2, false));
        hp6Var2.setCursorColor(yle.v0(null, i5, false));
        oi2 oi2Var = this.y;
        if (oi2Var != null) {
            int i6 = yle.S6;
            int i7 = yle.Q6;
            int i8 = yle.R6;
            CheckBoxSquare checkBoxSquare = oi2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            oi2Var.g();
        }
        oi2 oi2Var2 = this.H;
        if (oi2Var2 != null) {
            int i9 = yle.S6;
            int i10 = yle.Q6;
            int i11 = yle.R6;
            CheckBoxSquare checkBoxSquare2 = oi2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            oi2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    public final void v(String str, d03 d03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = fj6.E0(d03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new c03((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) d03Var.a);
        setCountryButtonText(oz3.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.V = str;
        this.W = -1;
        r();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
