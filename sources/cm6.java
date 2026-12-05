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
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class cm6 extends hua implements AdapterView.OnItemSelectedListener, nt7 {
    public final ii2 E;
    public byte F;
    public d03 G;
    public final ArrayList H;
    public final HashMap I;
    public final HashMap J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public int P;
    public long Q;
    public Toast R;
    public String S;
    public int T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final zl6 a;
    public boolean a0;
    public final zl6 b;
    public CancellationTokenSource b0;
    public final TextView c;
    public qd c0;
    public final hub d;
    public qd d0;
    public final q08 e;
    public boolean e0;
    public final q08 f;
    public boolean f0;
    public lc7 g0;
    public final TextView h;
    public final /* synthetic */ dm6 h0;
    public final ya6 n;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final ii2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm6(dm6 dm6Var, Context context) {
        super(context);
        int i;
        this.h0 = dm6Var;
        final byte b = 0;
        this.F = (byte) 0;
        this.H = new ArrayList();
        this.I = new HashMap();
        this.J = new HashMap();
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = false;
        this.P = 0;
        this.Q = 0L;
        this.T = -1;
        this.e0 = false;
        this.f0 = false;
        final byte b2 = 1;
        setOrientation(1);
        setGravity(17);
        TextView textView = new TextView(context);
        this.c = textView;
        zt2.s(textView, 1, 18.0f);
        final byte b3 = 2;
        textView.setText(ag6.M0(dm6Var.G == 2 ? 2131752511 : 2131742305, null));
        textView.setGravity(17);
        textView.setLineSpacing(pl.M(2.0f), 1.0f);
        addView(textView, j0f.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        textView.setOnClickListener(new cy5(this, context, (byte) 11));
        ya6 ya6Var = new ya6(context, null);
        this.n = ya6Var;
        ya6Var.setText(ag6.M0(dm6Var.G == 2 ? 2131752512 : 2131744505, null));
        ya6Var.setTextSize(1, 14.0f);
        ya6Var.setGravity(17);
        ya6Var.setLineSpacing(pl.M(2.0f), 1.0f);
        addView(ya6Var, j0f.t(-1, -2, 1, 32, 8, 32, 0));
        hub hubVar = new hub(context);
        this.d = hubVar;
        hubVar.setFactory(new mm3(context, b2));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
        loadAnimation.setInterpolator(hv3.e);
        hubVar.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(R.drawable.msg_inputarrow);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView(hubVar, j0f.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, j0f.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        q08 q08Var = new q08(context, null);
        this.e = q08Var;
        q08Var.setText(ag6.M0(2131751711, null));
        q08Var.addView(linearLayout, j0f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        q08Var.setForceUseCenter(true);
        q08Var.setFocusable(true);
        q08Var.setContentDescription(ag6.M0(2131751711, null));
        q08Var.setOnFocusChangeListener(new st0(this, (byte) 13));
        addView(q08Var, j0f.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        q08Var.setOnClickListener(new View.OnClickListener(this) { // from class: ul6
            public final /* synthetic */ cm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c41 c41Var;
                String str;
                int i2;
                int i3;
                byte b4 = b3;
                cm6 cm6Var = this.b;
                switch (b4) {
                    case 0:
                        dm6 dm6Var2 = cm6Var.h0;
                        if (dm6Var2.getParentActivity() != null) {
                            boolean z = !dm6Var2.E;
                            dm6Var2.E = z;
                            ((ii2) view).c(z, true);
                            boolean z2 = dm6Var2.E;
                            k66 k66Var = dm6Var2.a0;
                            if (z2) {
                                c41Var = new c41(k66Var, null);
                                str = "SyncContactsOn";
                                i2 = 2131743884;
                                i3 = R.raw.contacts_sync_on;
                            } else {
                                c41Var = new c41(k66Var, null);
                                str = "SyncContactsOff";
                                i2 = 2131743885;
                                i3 = R.raw.contacts_sync_off;
                            }
                            zt2.u(str, i2, c41Var, i3, 36);
                            break;
                        }
                        break;
                    case 1:
                        dm6 dm6Var3 = cm6Var.h0;
                        if (dm6Var3.getParentActivity() != null) {
                            boolean z3 = !dm6Var3.F;
                            dm6Var3.F = z3;
                            ((ii2) view).c(z3, true);
                            if (dm6Var3.getConnectionsManager().isTestBackend() != dm6Var3.F) {
                                dm6Var3.getConnectionsManager().switchBackend(false);
                            }
                            cm6Var.r();
                            break;
                        }
                        break;
                    default:
                        h03 h03Var = new h03(cm6Var.H, true);
                        h03Var.r = new xl6(cm6Var);
                        cm6Var.h0.presentFragment(h03Var);
                        break;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        q08 q08Var2 = new q08(context, null);
        this.f = q08Var2;
        q08Var2.addView(linearLayout2, j0f.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        q08Var2.setText(ag6.M0(2131746964, null));
        addView(q08Var2, j0f.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, j0f.o(-2, -2));
        zl6 zl6Var = new zl6(this, context, b);
        this.a = zl6Var;
        zl6Var.setInputType(3);
        zl6Var.setCursorSize(pl.M(20.0f));
        zl6Var.setCursorWidth(1.5f);
        zl6Var.setPadding(pl.M(10.0f), 0, 0, 0);
        zl6Var.setTextSize(1, 16.0f);
        zl6Var.setMaxLines(1);
        zl6Var.setGravity(19);
        zl6Var.setImeOptions(268435461);
        zl6Var.setBackground(null);
        zl6Var.setShowSoftInputOnFocus(pl.C1());
        zl6Var.setContentDescription(ag6.M0(2131748483, null));
        linearLayout2.addView(zl6Var, j0f.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        zl6Var.addTextChangedListener(new am6(this, b));
        zl6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: tl6
            public final /* synthetic */ cm6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b4 = b2;
                cm6 cm6Var = this.b;
                switch (b4) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        rl6 rl6Var = cm6Var.h0.c0;
                        if (rl6Var != null) {
                            rl6Var.h.callOnClick();
                        } else {
                            cm6Var.h(null);
                        }
                        return true;
                    default:
                        zl6 zl6Var2 = cm6Var.b;
                        if (i2 != 5) {
                            return false;
                        }
                        zl6Var2.requestFocus();
                        zl6Var2.setSelection(zl6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = j0f.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, pl.M(0.5f));
        linearLayout2.addView(view, k);
        zl6 zl6Var2 = new zl6(this, context, b2);
        this.b = zl6Var2;
        zl6Var2.setInputType(3);
        zl6Var2.setPadding(0, 0, 0, 0);
        zl6Var2.setCursorSize(pl.M(20.0f));
        zl6Var2.setCursorWidth(1.5f);
        zl6Var2.setTextSize(1, 16.0f);
        zl6Var2.setMaxLines(1);
        zl6Var2.setGravity(19);
        zl6Var2.setImeOptions(268435461);
        zl6Var2.setBackground(null);
        zl6Var2.setShowSoftInputOnFocus(pl.C1());
        zl6Var2.setContentDescription(ag6.M0(2131746964, null));
        linearLayout2.addView(zl6Var2, j0f.c(36.0f, -1));
        zl6Var2.addTextChangedListener(new pl2(this, b2));
        zl6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: tl6
            public final /* synthetic */ cm6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b4 = b;
                cm6 cm6Var = this.b;
                switch (b4) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        rl6 rl6Var = cm6Var.h0.c0;
                        if (rl6Var != null) {
                            rl6Var.h.callOnClick();
                        } else {
                            cm6Var.h(null);
                        }
                        return true;
                    default:
                        zl6 zl6Var22 = cm6Var.b;
                        if (i2 != 5) {
                            return false;
                        }
                        zl6Var22.requestFocus();
                        zl6Var22.setSelection(zl6Var22.length());
                        return true;
                }
            }
        });
        if (dm6Var.y && dm6Var.G == 0) {
            ii2 ii2Var = new ii2(context, 2);
            this.y = ii2Var;
            ii2Var.e(ag6.M0(2131743892, "SyncContacts"), "", dm6Var.E, false, false);
            addView(ii2Var, j0f.t(-2, -1, 51, 16, 0, 16 + ((ag6.a0 && pl.O1()) ? 56 : 0), 0));
            ii2Var.setOnClickListener(new View.OnClickListener(this) { // from class: ul6
                public final /* synthetic */ cm6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    c41 c41Var;
                    String str;
                    int i2;
                    int i3;
                    byte b4 = b;
                    cm6 cm6Var = this.b;
                    switch (b4) {
                        case 0:
                            dm6 dm6Var2 = cm6Var.h0;
                            if (dm6Var2.getParentActivity() != null) {
                                boolean z = !dm6Var2.E;
                                dm6Var2.E = z;
                                ((ii2) view2).c(z, true);
                                boolean z2 = dm6Var2.E;
                                k66 k66Var = dm6Var2.a0;
                                if (z2) {
                                    c41Var = new c41(k66Var, null);
                                    str = "SyncContactsOn";
                                    i2 = 2131743884;
                                    i3 = R.raw.contacts_sync_on;
                                } else {
                                    c41Var = new c41(k66Var, null);
                                    str = "SyncContactsOff";
                                    i2 = 2131743885;
                                    i3 = R.raw.contacts_sync_off;
                                }
                                zt2.u(str, i2, c41Var, i3, 36);
                                break;
                            }
                            break;
                        case 1:
                            dm6 dm6Var3 = cm6Var.h0;
                            if (dm6Var3.getParentActivity() != null) {
                                boolean z3 = !dm6Var3.F;
                                dm6Var3.F = z3;
                                ((ii2) view2).c(z3, true);
                                if (dm6Var3.getConnectionsManager().isTestBackend() != dm6Var3.F) {
                                    dm6Var3.getConnectionsManager().switchBackend(false);
                                }
                                cm6Var.r();
                                break;
                            }
                            break;
                        default:
                            h03 h03Var = new h03(cm6Var.H, true);
                            h03Var.r = new xl6(cm6Var);
                            cm6Var.h0.presentFragment(h03Var);
                            break;
                    }
                }
            });
            i = 48;
        } else {
            i = 72;
        }
        boolean z = e21.a;
        if (dm6Var.G == 0) {
            ii2 ii2Var2 = new ii2(context, 2);
            this.E = ii2Var2;
            String M0 = ag6.M0(2131751563, null);
            boolean isTestBackend = dm6Var.getConnectionsManager().isTestBackend();
            dm6Var.F = isTestBackend;
            ii2Var2.e(M0, "", isTestBackend, false, false);
            addView(ii2Var2, j0f.t(-2, -1, 51, 16, 0, 16 + ((ag6.a0 && pl.O1()) ? 56 : 0), 0));
            i -= 24;
            ii2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ul6
                public final /* synthetic */ cm6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    c41 c41Var;
                    String str;
                    int i2;
                    int i3;
                    byte b4 = b2;
                    cm6 cm6Var = this.b;
                    switch (b4) {
                        case 0:
                            dm6 dm6Var2 = cm6Var.h0;
                            if (dm6Var2.getParentActivity() != null) {
                                boolean z2 = !dm6Var2.E;
                                dm6Var2.E = z2;
                                ((ii2) view2).c(z2, true);
                                boolean z22 = dm6Var2.E;
                                k66 k66Var = dm6Var2.a0;
                                if (z22) {
                                    c41Var = new c41(k66Var, null);
                                    str = "SyncContactsOn";
                                    i2 = 2131743884;
                                    i3 = R.raw.contacts_sync_on;
                                } else {
                                    c41Var = new c41(k66Var, null);
                                    str = "SyncContactsOff";
                                    i2 = 2131743885;
                                    i3 = R.raw.contacts_sync_off;
                                }
                                zt2.u(str, i2, c41Var, i3, 36);
                                break;
                            }
                            break;
                        case 1:
                            dm6 dm6Var3 = cm6Var.h0;
                            if (dm6Var3.getParentActivity() != null) {
                                boolean z3 = !dm6Var3.F;
                                dm6Var3.F = z3;
                                ((ii2) view2).c(z3, true);
                                if (dm6Var3.getConnectionsManager().isTestBackend() != dm6Var3.F) {
                                    dm6Var3.getConnectionsManager().switchBackend(false);
                                }
                                cm6Var.r();
                                break;
                            }
                            break;
                        default:
                            h03 h03Var = new h03(cm6Var.H, true);
                            h03Var.r = new xl6(cm6Var);
                            cm6Var.h0.presentFragment(h03Var);
                            break;
                    }
                }
            });
        }
        if (i > 0 && !pl.O1()) {
            View space = new Space(context);
            space.setMinimumHeight(pl.M(i));
            addView(space, j0f.o(-2, -2));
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
                    String i0 = ag6.i0(2131750473, d03Var.d);
                    if (!TextUtils.isEmpty(i0) && !TextUtils.equals(d03Var.d, i0)) {
                        d03Var.b = d03Var.a;
                        d03Var.a = i0;
                    }
                }
                this.H.add(0, d03Var);
                List list = (List) this.I.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.I;
                    String str2 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str2, arrayList);
                    list = arrayList;
                }
                list.add(d03Var);
                if (split.length > 3) {
                    this.J.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            ef4.g(e, true);
        }
        Collections.sort(this.H, Comparator$-CC.comparing(new x00((byte) 10)));
        try {
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
        ConnectionsManager.getInstance(dm6Var.getAccountInstance().a).sendRequest(new TLRPC.TL_help_getNearestDc(), new ry3(this, hashMap, (byte) 22), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.F = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            zl6 zl6Var3 = this.b;
            zl6Var3.setSelection(zl6Var3.length());
        } else {
            this.a.requestFocus();
        }
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCountryButtonText(CharSequence charSequence) {
        Animation loadAnimation = AnimationUtils.loadAnimation(a.b, (this.d.getCurrentView().getText() == null || charSequence != null) ? R.anim.text_out : R.anim.text_out_down);
        loadAnimation.setInterpolator(hv3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        this.d.a(charSequence, ((TextUtils.isEmpty(charSequence) && TextUtils.isEmpty(text)) || Objects.equals(text, charSequence)) ? false : true, false);
        q08 q08Var = this.e;
        float f = charSequence != null ? 1.0f : 0.0f;
        q08Var.b(f, f, true);
    }

    @Override // hua
    public final boolean a() {
        return true;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        if (i == rt7.n4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = rt7.K2;
        if (i == i5) {
            dm6 dm6Var = this.h0;
            i3 = ((e) dm6Var).currentAccount;
            if (i2 == i3 && this.W) {
                this.W = false;
                i4 = ((e) dm6Var).currentAccount;
                rt7.f(i4).n(this, i5);
                if (o()) {
                    s();
                }
            }
        }
    }

    @Override // hua
    public final void e() {
        this.N = false;
    }

    @Override // hua
    public final void f() {
        int i;
        lc7 lc7Var = this.g0;
        if (lc7Var != null) {
            lc7Var.run();
            this.g0 = null;
        }
        this.a0 = true;
        if (this.W) {
            this.W = false;
            i = ((e) this.h0).currentAccount;
            rt7.f(i).n(this, rt7.K2);
        }
        CancellationTokenSource cancellationTokenSource = this.b0;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
            this.b0 = null;
        }
        qd qdVar = this.c0;
        if (qdVar != null) {
            qdVar.dismiss();
            this.c0 = null;
        }
        qd qdVar2 = this.d0;
        if (qdVar2 != null) {
            qdVar2.dismiss();
            this.d0 = null;
        }
    }

    @Override // hua
    public String getHeaderName() {
        return ag6.M0(2131742295, "YourPhone");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hua
    public final void h(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        TLRPC.TL_auth_sendCode tL_auth_sendCode;
        int i2;
        if (this.h0.getParentActivity() == null || this.N || this.h0.r0) {
            return;
        }
        TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        boolean z6 = e21.a;
        ef4.b("sim status = " + telephonyManager.getSimState());
        byte b = 0;
        if (this.a.length() == 0 || this.b.length() == 0) {
            dm6.E1(this.f, false);
            return;
        }
        String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
        byte b2 = 1;
        if (!this.O) {
            Point point = pl.q;
            if (point.x > point.y && !this.h0.s1() && this.h0.T.R() > pl.M(20.0f)) {
                dm6 dm6Var = this.h0;
                dm6Var.U = new sl6(this, b2);
                pl.v1(dm6Var.fragmentView);
                return;
            }
            dm6 dm6Var2 = this.h0;
            Context context = this.h0.fragmentView.getContext();
            dm6 dm6Var3 = this.h0;
            dm6Var2.c0 = new rl6(context, (ViewGroup) dm6Var3.fragmentView, dm6Var3.O, str2, new or3(this));
            rl6 rl6Var = this.h0.c0;
            rl6Var.getClass();
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
            duration.addListener(new ql6(rl6Var, b));
            duration.addUpdateListener(new nl6(rl6Var, (byte) 1));
            duration.setInterpolator(j63.f);
            duration.start();
            return;
        }
        this.O = false;
        rl6 rl6Var2 = this.h0.c0;
        if (rl6Var2 != null) {
            int i3 = rl6.G;
            rl6Var2.a();
        }
        boolean N1 = pl.N1();
        if (N1) {
            z3 = this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            z4 = this.h0.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i4 = Build.VERSION.SDK_INT;
            z5 = i4 < 28 || this.h0.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z7 = i4 < 26 || this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            dm6 dm6Var4 = this.h0;
            z = N1;
            if (dm6Var4.w) {
                dm6Var4.r.clear();
                if (!z3) {
                    this.h0.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z4) {
                    this.h0.r.add("android.permission.CALL_PHONE");
                }
                if (!z5) {
                    this.h0.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z7 && i4 >= 26) {
                    this.h0.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!this.h0.r.isEmpty()) {
                    SharedPreferences e1 = kh7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !this.h0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.h0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            this.h0.getParentActivity().requestPermissions((String[]) this.h0.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            ef4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.h0.getParentActivity());
                    alertDialog$Builder.j(ag6.M0(2131751728, "Continue"), null);
                    int i5 = R.raw.calls_log;
                    if (!z3 && (!z4 || !z5)) {
                        alertDialog$Builder.a.U = ag6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z4 && z5) {
                        alertDialog$Builder.a.U = ag6.M0(2131754260, "AllowReadCall");
                        i5 = R.raw.incoming_calls;
                    } else {
                        alertDialog$Builder.a.U = ag6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i6 = lvb.L5;
                    alertDialog$Builder.l(i5, 46, lvb.w0(null, i6, false), null);
                    alertDialog$Builder.m(i6, null);
                    dm6 dm6Var5 = this.h0;
                    dm6Var5.h = dm6Var5.showDialog(alertDialog$Builder.a);
                    this.O = true;
                    return;
                }
            }
            z2 = true;
        } else {
            z = N1;
            z2 = true;
            z3 = true;
            z4 = true;
            z5 = true;
        }
        if (this.F == z2) {
            this.h0.z1(ag6.M0(2131745742, null), ag6.M0(2131752091, "ChooseCountry"));
            this.h0.y1(false, z2);
            return;
        }
        String str3 = "";
        String i7 = nd8.i("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
        dm6 dm6Var6 = this.h0;
        if (dm6Var6.G == 0 && (dm6Var6.getParentActivity() instanceof LaunchActivity)) {
            for (int i8 = 0; i8 < 4; i8++) {
                nic h = nic.h(i8);
                if (h.o() && PhoneNumberUtils.compare(i7, h.f().phone)) {
                    boolean isTestBackend = ConnectionsManager.getInstance(i8).isTestBackend();
                    dm6 dm6Var7 = this.h0;
                    if (isTestBackend == dm6Var7.F) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dm6Var7.getParentActivity());
                        alertDialog$Builder2.a.S = ag6.M0(R.string.AppName, null);
                        alertDialog$Builder2.a.U = ag6.M0(2131754704, "AccountAlreadyLoggedIn");
                        alertDialog$Builder2.j(ag6.M0(2131754689, "AccountSwitch"), new eh((Object) this, i8, (byte) 13));
                        alertDialog$Builder2.g(ag6.M0(2131747505, "OK"), null);
                        this.h0.showDialog(alertDialog$Builder2.a);
                        this.h0.y1(false, true);
                        return;
                    }
                }
            }
        }
        ArrayList arrayList = null;
        TLRPC.TL_codeSettings tL_codeSettings = new TLRPC.TL_codeSettings();
        tL_codeSettings.allow_flashcall = z && z3 && z4 && z5;
        tL_codeSettings.allow_missed_call = z && z3;
        boolean hasServices = b.b.hasServices();
        tL_codeSettings.allow_firebase = hasServices;
        tL_codeSettings.allow_app_hash = hasServices;
        if (this.h0.m0 || TextUtils.isEmpty(e21.f)) {
            tL_codeSettings.allow_firebase = false;
        }
        ArrayList b3 = o50.b();
        if (b3 != null) {
            for (int i9 = 0; i9 < b3.size(); i9++) {
                if (((TLRPC.TL_auth_authorization) b3.get(i9)).future_auth_token != null) {
                    if (tL_codeSettings.logout_tokens == null) {
                        tL_codeSettings.logout_tokens = new ArrayList<>();
                    }
                    boolean z8 = e21.a;
                    ef4.b("login token to check ".concat(new String(((TLRPC.TL_auth_authorization) b3.get(i9)).future_auth_token, StandardCharsets.UTF_8)));
                    tL_codeSettings.logout_tokens.add(((TLRPC.TL_auth_authorization) b3.get(i9)).future_auth_token);
                    if (tL_codeSettings.logout_tokens.size() >= 20) {
                        break;
                    }
                }
            }
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens", 0);
        int i10 = sharedPreferences.getInt("count", 0);
        if (i10 != 0) {
            arrayList = new ArrayList();
            int i11 = 0;
            while (i11 < i10) {
                SharedPreferences sharedPreferences2 = sharedPreferences;
                SerializedData serializedData = new SerializedData(Utilities.v(sharedPreferences.getString("log_out_token_" + i11, str3)));
                String str4 = str3;
                TLRPC.TL_auth_loggedOut TLdeserialize = TLRPC.TL_auth_loggedOut.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                if (TLdeserialize != null) {
                    arrayList.add(TLdeserialize);
                }
                i11++;
                sharedPreferences = sharedPreferences2;
                str3 = str4;
            }
        }
        if (arrayList != null) {
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                ArrayList<byte[]> arrayList2 = tL_codeSettings.logout_tokens;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    tL_codeSettings.logout_tokens = arrayList2;
                }
                arrayList2.add(((TLRPC.TL_auth_loggedOut) arrayList.get(i12)).future_auth_token);
                if (tL_codeSettings.logout_tokens.size() >= 20) {
                    break;
                }
            }
            SharedPreferences sharedPreferences3 = a.b.getSharedPreferences("saved_tokens", 0);
            ArrayList arrayList3 = new ArrayList();
            sharedPreferences3.edit().clear().apply();
            System.currentTimeMillis();
            for (int i13 = 0; i13 < Math.min(20, arrayList.size()); i13++) {
                arrayList3.add((TLRPC.TL_auth_loggedOut) arrayList.get(i13));
            }
            if (arrayList3.size() > 0) {
                SharedPreferences.Editor edit = sharedPreferences3.edit();
                edit.putInt("count", arrayList3.size());
                for (int i14 = 0; i14 < arrayList3.size(); i14++) {
                    SerializedData serializedData2 = new SerializedData(((TLRPC.TL_auth_loggedOut) arrayList3.get(i14)).getObjectSize());
                    ((TLRPC.TL_auth_loggedOut) arrayList3.get(i14)).serializeToStream(serializedData2);
                    edit.putString("log_out_token_" + i14, Utilities.f(serializedData2.toByteArray()));
                }
                edit.apply();
            }
        }
        if (tL_codeSettings.logout_tokens != null) {
            tL_codeSettings.flags |= 64;
        }
        SharedPreferences sharedPreferences4 = a.b.getSharedPreferences("mainconfig", 0);
        sharedPreferences4.edit().remove("sms_hash_code").apply();
        if (tL_codeSettings.allow_app_hash) {
            SharedPreferences.Editor edit2 = sharedPreferences4.edit();
            a.t();
            edit2.putString("sms_hash", "O2P2z+/jBpJ").apply();
        } else {
            sharedPreferences4.edit().remove("sms_hash").apply();
        }
        if (tL_codeSettings.allow_flashcall) {
            try {
                HashSet r1 = this.h0.r1();
                if (r1.isEmpty()) {
                    tL_codeSettings.unknown_number = true;
                    if (nic.c() > 0) {
                        tL_codeSettings.allow_flashcall = false;
                    } else {
                        tL_codeSettings.current_number = false;
                    }
                } else {
                    tL_codeSettings.unknown_number = false;
                    tL_codeSettings.current_number = Collection.-EL.stream(r1).anyMatch(new s36(i7, (byte) 1));
                }
            } catch (Exception e2) {
                tL_codeSettings.unknown_number = true;
                ef4.g(e2, true);
            }
        }
        dm6 dm6Var8 = this.h0;
        if (dm6Var8.G == 2) {
            TL_account.sendChangePhoneCode sendchangephonecode = new TL_account.sendChangePhoneCode();
            sendchangephonecode.phone_number = i7;
            sendchangephonecode.settings = tL_codeSettings;
            tL_auth_sendCode = sendchangephonecode;
        } else {
            i = ((e) dm6Var8).currentAccount;
            ConnectionsManager.getInstance(i).cleanup(false);
            TLRPC.TL_auth_sendCode tL_auth_sendCode2 = new TLRPC.TL_auth_sendCode();
            tL_auth_sendCode2.api_hash = e21.e;
            tL_auth_sendCode2.api_id = e21.d;
            tL_auth_sendCode2.phone_number = i7;
            tL_auth_sendCode2.settings = tL_codeSettings;
            tL_auth_sendCode = tL_auth_sendCode2;
        }
        TLRPC.TL_auth_sendCode tL_auth_sendCode3 = tL_auth_sendCode;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText()));
        try {
            bundle.putString("ephone", "+" + nd8.i(this.a.getText().toString(), false) + " " + nd8.i(this.b.getText().toString(), false));
        } catch (Exception e3) {
            ef4.g(e3, true);
            bundle.putString("ephone", "+" + i7);
        }
        bundle.putString("phoneFormated", i7);
        d03 d03Var = this.G;
        if (d03Var != null) {
            bundle.putString("country", d03Var.c);
        }
        this.N = true;
        oo3 oo3Var = new oo3((byte) 15, false);
        oo3Var.c = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
        oo3Var.b = this.G;
        oo3Var.d = (List) this.J.get(this.a.getText().toString());
        i2 = ((e) this.h0).currentAccount;
        this.h0.B1(ConnectionsManager.getInstance(i2).sendRequest(tL_auth_sendCode3, new go0((Object) this, (Object) bundle, (Object) i7, (Object) oo3Var, (Object) tL_auth_sendCode3, (byte) 8), 27), true);
    }

    @Override // hua
    public final void j() {
        p();
        byte b = 0;
        ii2 ii2Var = this.y;
        if (ii2Var != null) {
            ii2Var.c(this.h0.E, false);
        }
        pl.f3(new sl6(this, b), dm6.A0);
    }

    @Override // hua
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

    @Override // hua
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
        dm6 dm6Var = this.h0;
        Activity parentActivity = dm6Var.getParentActivity();
        return (this.a0 || this.N || dm6Var.a != 0 || parentActivity == null || parentActivity.isFinishing()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.e().b(this, rt7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.e().n(this, rt7.n4);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.K) {
            this.K = false;
            return;
        }
        this.L = true;
        this.a.setText(((d03) this.H.get(i)).c);
        this.L = false;
    }

    public final void p() {
        boolean z;
        d03 d03Var;
        if (this.U || this.h0.G != 0) {
            return;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            if (pl.N1()) {
                boolean z2 = this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
                int i = Build.VERSION.SDK_INT;
                boolean z3 = i < 26 || this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
                dm6 dm6Var = this.h0;
                if (dm6Var.x && (!z2 || !z3)) {
                    dm6Var.s.clear();
                    if (!z2) {
                        this.h0.s.add("android.permission.READ_PHONE_STATE");
                    }
                    if (!z3 && i >= 26) {
                        this.h0.s.add("android.permission.READ_PHONE_NUMBERS");
                    }
                    if (this.h0.s.isEmpty()) {
                        return;
                    }
                    new e86(this, new ArrayList(this.h0.s), (byte) 25).run();
                    return;
                }
                this.U = true;
                if (!dm6Var.y && z2 && z3) {
                    this.a.setAlpha(0.0f);
                    this.b.setAlpha(0.0f);
                    String i2 = nd8.i(telephonyManager.getLine1Number(), false);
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
                                List list = (List) this.I.get(substring);
                                if (list == null) {
                                    d03Var = null;
                                } else if (list.size() > 1) {
                                    String string = kh7.e1().getString("phone_code_last_matched_" + substring, null);
                                    d03Var = (d03) list.get(list.size() - 1);
                                    if (string != null) {
                                        ArrayList arrayList = this.H;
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
                            zl6 zl6Var = this.b;
                            zl6Var.setSelection(zl6Var.length());
                        }
                    }
                    if (this.b.length() <= 0) {
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                        return;
                    }
                    AnimatorSet duration = new AnimatorSet().setDuration(300L);
                    zl6 zl6Var2 = this.a;
                    Property property = View.ALPHA;
                    duration.playTogether(ObjectAnimator.ofFloat(zl6Var2, (Property<zl6, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.b, (Property<zl6, Float>) property, 1.0f));
                    duration.start();
                    this.O = true;
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void q() {
        int i;
        String str = this.S;
        zl6 zl6Var = this.b;
        String replace = zl6Var.getText() != null ? zl6Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.J;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.T != -1) {
                int selectionStart = zl6Var.getSelectionStart();
                int selectionEnd = zl6Var.getSelectionEnd();
                zl6Var.setHintText((String) null);
                zl6Var.setSelection(selectionStart, selectionEnd);
                this.T = -1;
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
        if (this.T != i) {
            String str3 = (String) ((List) hashMap.get(str)).get(i);
            int selectionStart2 = zl6Var.getSelectionStart();
            int selectionEnd2 = zl6Var.getSelectionEnd();
            zl6Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            zl6Var.setSelection(Math.max(0, Math.min(zl6Var.length(), selectionStart2)), Math.max(0, Math.min(zl6Var.length(), selectionEnd2)));
            this.T = i;
        }
    }

    public final void r() {
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        tL_help_getCountriesList.lang_code = ag6.D0().B != null ? ag6.D0().B.c() : Locale.getDefault().getCountry();
        this.h0.getConnectionsManager().sendRequest(tL_help_getCountriesList, new wl6(this, (byte) 0), 10);
    }

    public final void s() {
        int i;
        int i2;
        int i3;
        dm6 dm6Var = this.h0;
        if (dm6Var.G != 0 || this.V || this.a0) {
            return;
        }
        i = ((e) dm6Var).currentAccount;
        kh7 s1 = kh7.s1(i);
        if (!s1.F3) {
            if (this.W) {
                return;
            }
            this.W = true;
            i2 = ((e) dm6Var).currentAccount;
            rt7.f(i2).a(this, rt7.K2);
            i3 = ((e) dm6Var).currentAccount;
            ConnectionsManager.getInstance(i3).updateDcSettings();
            return;
        }
        this.V = true;
        boolean z = e21.j;
        byte b = 0;
        if (!z || !s1.G3) {
            t(false);
            return;
        }
        wl3 wl3Var = new wl3(this, (byte) 25);
        if (!z) {
            wl3Var.a(Collections.EMPTY_LIST);
            return;
        }
        cm4 cm4Var = gm4.a;
        if (cm4Var == null) {
            Object b2 = ml4.c().b(cm4.class);
            b2.getClass();
            cm4Var = (cm4) b2;
            gm4.a = cm4Var;
        }
        edd.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
        ldd lddVar = new ldd(kn2.b(0, 1));
        zbd zbdVar = ((edd) cm4Var).a;
        ki0 ki0Var = zbd.l;
        Log.i(ki0Var.b, ki0Var.b("Requesting verification support info.", new Object[0]));
        grb b3 = hrb.b();
        b3.c = new ab4[]{wqd.a};
        b3.a = new t0c(lddVar, (byte) 28);
        b3.d = (char) 37303;
        Task e = zbdVar.e(0, b3.a());
        e.getClass();
        Task continueWithTask = e.continueWithTask(new b8d());
        continueWithTask.getClass();
        continueWithTask.addOnSuccessListener(new qc(b), new dm4(wl3Var)).addOnFailureListener(new qc(b), new dm4(wl3Var));
    }

    public final void t(final boolean z) {
        boolean z2;
        final int i;
        lc7 lc7Var;
        dm6 dm6Var = this.h0;
        if (dm6Var.G != 0 || Build.VERSION.SDK_INT < 28 || !(z2 = e21.i) || this.f0) {
            return;
        }
        if (z || !this.e0) {
            this.f0 = true;
            this.e0 = true;
            final Context context = getContext();
            i = ((e) dm6Var).currentAccount;
            byte b = 0;
            final vl6 vl6Var = new vl6(this, b);
            if (z2) {
                context.getClass();
                final g43 g43Var = new g43(context, (byte) 0);
                final boolean[] zArr = new boolean[1];
                final Runnable[] runnableArr = new Runnable[1];
                TL_account.initPasskeyLogin initpasskeylogin = new TL_account.initPasskeyLogin();
                initpasskeylogin.api_id = e21.d;
                initpasskeylogin.api_hash = e21.e;
                runnableArr[0] = new vu2(i, ConnectionsManager.getInstance(i).sendRequestTyped(initpasskeylogin, new qc(b), new yjc() { // from class: v58
                    @Override // yjc
                    public final void a(Object obj, Object obj2) {
                        z58.b(zArr, vl6Var, z, g43Var, context, i, runnableArr, (TL_account.passkeyLoginOptions) obj, (TLRPC.TL_error) obj2);
                    }
                }, 8), (byte) 6);
                lc7Var = new lc7(zArr, runnableArr, (byte) 2);
            } else {
                lc7Var = null;
            }
            this.g0 = lc7Var;
        }
    }

    public final void u(String str, d03 d03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = ag6.E0(d03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new c03((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) d03Var.a);
        setCountryButtonText(ux3.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.S = str;
        this.T = -1;
        q();
    }

    @Override // hua
    public final void updateColors() {
        this.c.setTextColor(lvb.w0(null, lvb.G6, false));
        int w0 = lvb.w0(null, lvb.D6, false);
        ya6 ya6Var = this.n;
        ya6Var.setTextColor(w0);
        ya6Var.setLinkTextColor(lvb.w0(null, lvb.Xc, false));
        int i = 0;
        while (true) {
            hub hubVar = this.d;
            if (i >= hubVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) hubVar.getChildAt(i);
            textView.setTextColor(lvb.w0(null, lvb.G6, false));
            textView.setHintTextColor(lvb.w0(null, lvb.H6, false));
            i++;
        }
        int i2 = lvb.H6;
        int w02 = lvb.w0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        dm6.m1(imageView, w02, i3, mode);
        this.w = w02;
        int themedColor = this.h0.getThemedColor(lvb.i6);
        dm6.n1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = lvb.G6;
        this.h.setTextColor(lvb.w0(null, i4, false));
        int w03 = lvb.w0(null, i4, false);
        zl6 zl6Var = this.a;
        zl6Var.setTextColor(w03);
        int i5 = lvb.l6;
        zl6Var.setCursorColor(lvb.w0(null, i5, false));
        this.r.setBackgroundColor(lvb.w0(null, lvb.k6, false));
        int w04 = lvb.w0(null, i4, false);
        zl6 zl6Var2 = this.b;
        zl6Var2.setTextColor(w04);
        zl6Var2.setHintTextColor(lvb.w0(null, i2, false));
        zl6Var2.setCursorColor(lvb.w0(null, i5, false));
        ii2 ii2Var = this.y;
        if (ii2Var != null) {
            int i6 = lvb.Y6;
            int i7 = lvb.W6;
            int i8 = lvb.X6;
            CheckBoxSquare checkBoxSquare = ii2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            ii2Var.g();
        }
        ii2 ii2Var2 = this.E;
        if (ii2Var2 != null) {
            int i9 = lvb.Y6;
            int i10 = lvb.W6;
            int i11 = lvb.X6;
            CheckBoxSquare checkBoxSquare2 = ii2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            ii2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
