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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qj6 extends ypa implements AdapterView.OnItemSelectedListener, kp7 {
    public final ai2 E;
    public byte F;
    public mz2 G;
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
    public final oj6 a;
    public boolean a0;
    public final oj6 b;
    public CancellationTokenSource b0;
    public final TextView c;
    public ie c0;
    public final xpb d;
    public ie d0;
    public final qw7 e;
    public boolean e0;
    public final qw7 f;
    public boolean f0;
    public aa7 g0;
    public final TextView h;
    public final /* synthetic */ rj6 h0;
    public final n86 n;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final ai2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj6(rj6 rj6Var, Context context) {
        super(context);
        int i;
        this.h0 = rj6Var;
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
        ht2.t(textView, 1, 18.0f);
        final byte b3 = 2;
        textView.setText(nd6.M0(rj6Var.G == 2 ? 2131752487 : 2131742405, null));
        textView.setGravity(17);
        textView.setLineSpacing(hm.L(2.0f), 1.0f);
        addView(textView, dve.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        byte b4 = 10;
        textView.setOnClickListener(new qx5(this, context, b4));
        n86 n86Var = new n86(context, null);
        this.n = n86Var;
        n86Var.setText(nd6.M0(rj6Var.G == 2 ? 2131752488 : 2131744532, null));
        n86Var.setTextSize(1, 14.0f);
        n86Var.setGravity(17);
        n86Var.setLineSpacing(hm.L(2.0f), 1.0f);
        addView(n86Var, dve.t(-1, -2, 1, 32, 8, 32, 0));
        xpb xpbVar = new xpb(context);
        this.d = xpbVar;
        xpbVar.setFactory(new wl3(context, b2));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
        loadAnimation.setInterpolator(mu3.e);
        xpbVar.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(R.drawable.msg_inputarrow);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView(xpbVar, dve.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, dve.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        qw7 qw7Var = new qw7(context, null);
        this.e = qw7Var;
        qw7Var.setText(nd6.M0(2131751687, null));
        qw7Var.addView(linearLayout, dve.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        qw7Var.setForceUseCenter(true);
        qw7Var.setFocusable(true);
        qw7Var.setContentDescription(nd6.M0(2131751687, null));
        qw7Var.setOnFocusChangeListener(new ut0(this, (byte) 13));
        addView(qw7Var, dve.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        qw7Var.setOnClickListener(new View.OnClickListener(this) { // from class: jj6
            public final /* synthetic */ qj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d41 d41Var;
                String str;
                int i2;
                int i3;
                byte b5 = b3;
                qj6 qj6Var = this.b;
                switch (b5) {
                    case 0:
                        rj6 rj6Var2 = qj6Var.h0;
                        if (rj6Var2.getParentActivity() != null) {
                            boolean z = !rj6Var2.E;
                            rj6Var2.E = z;
                            ((ai2) view).c(z, true);
                            boolean z2 = rj6Var2.E;
                            a46 a46Var = rj6Var2.a0;
                            if (z2) {
                                d41Var = new d41(a46Var, null);
                                str = "SyncContactsOn";
                                i2 = 2131743911;
                                i3 = R.raw.contacts_sync_on;
                            } else {
                                d41Var = new d41(a46Var, null);
                                str = "SyncContactsOff";
                                i2 = 2131743912;
                                i3 = R.raw.contacts_sync_off;
                            }
                            ht2.v(str, i2, d41Var, i3, 36);
                            break;
                        }
                        break;
                    case 1:
                        rj6 rj6Var3 = qj6Var.h0;
                        if (rj6Var3.getParentActivity() != null) {
                            boolean z3 = !rj6Var3.F;
                            rj6Var3.F = z3;
                            ((ai2) view).c(z3, true);
                            if (rj6Var3.getConnectionsManager().isTestBackend() != rj6Var3.F) {
                                rj6Var3.getConnectionsManager().switchBackend(false);
                            }
                            qj6Var.r();
                            break;
                        }
                        break;
                    default:
                        qz2 qz2Var = new qz2(qj6Var.H, true);
                        qz2Var.r = new mj6(qj6Var);
                        qj6Var.h0.presentFragment(qz2Var);
                        break;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        qw7 qw7Var2 = new qw7(context, null);
        this.f = qw7Var2;
        qw7Var2.addView(linearLayout2, dve.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        qw7Var2.setText(nd6.M0(2131746985, null));
        addView(qw7Var2, dve.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, dve.o(-2, -2));
        oj6 oj6Var = new oj6(this, context, b);
        this.a = oj6Var;
        oj6Var.setInputType(3);
        oj6Var.setCursorSize(hm.L(20.0f));
        oj6Var.setCursorWidth(1.5f);
        oj6Var.setPadding(hm.L(10.0f), 0, 0, 0);
        oj6Var.setTextSize(1, 16.0f);
        oj6Var.setMaxLines(1);
        oj6Var.setGravity(19);
        oj6Var.setImeOptions(268435461);
        oj6Var.setBackground(null);
        oj6Var.setShowSoftInputOnFocus(hm.A1());
        oj6Var.setContentDescription(nd6.M0(2131748462, null));
        linearLayout2.addView(oj6Var, dve.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        oj6Var.addTextChangedListener(new ti6(this, b2));
        oj6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ij6
            public final /* synthetic */ qj6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b5 = b2;
                qj6 qj6Var = this.b;
                switch (b5) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        gj6 gj6Var = qj6Var.h0.c0;
                        if (gj6Var != null) {
                            gj6Var.h.callOnClick();
                        } else {
                            qj6Var.h(null);
                        }
                        return true;
                    default:
                        oj6 oj6Var2 = qj6Var.b;
                        if (i2 != 5) {
                            return false;
                        }
                        oj6Var2.requestFocus();
                        oj6Var2.setSelection(oj6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = dve.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, hm.L(0.5f));
        linearLayout2.addView(view, k);
        oj6 oj6Var2 = new oj6(this, context, b2);
        this.b = oj6Var2;
        oj6Var2.setInputType(3);
        oj6Var2.setPadding(0, 0, 0, 0);
        oj6Var2.setCursorSize(hm.L(20.0f));
        oj6Var2.setCursorWidth(1.5f);
        oj6Var2.setTextSize(1, 16.0f);
        oj6Var2.setMaxLines(1);
        oj6Var2.setGravity(19);
        oj6Var2.setImeOptions(268435461);
        oj6Var2.setBackground(null);
        oj6Var2.setShowSoftInputOnFocus(hm.A1());
        oj6Var2.setContentDescription(nd6.M0(2131746985, null));
        linearLayout2.addView(oj6Var2, dve.c(36.0f, -1));
        oj6Var2.addTextChangedListener(new hl2(this, b2));
        oj6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ij6
            public final /* synthetic */ qj6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b5 = b;
                qj6 qj6Var = this.b;
                switch (b5) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        gj6 gj6Var = qj6Var.h0.c0;
                        if (gj6Var != null) {
                            gj6Var.h.callOnClick();
                        } else {
                            qj6Var.h(null);
                        }
                        return true;
                    default:
                        oj6 oj6Var22 = qj6Var.b;
                        if (i2 != 5) {
                            return false;
                        }
                        oj6Var22.requestFocus();
                        oj6Var22.setSelection(oj6Var22.length());
                        return true;
                }
            }
        });
        if (rj6Var.y && rj6Var.G == 0) {
            ai2 ai2Var = new ai2(context, 2);
            this.y = ai2Var;
            ai2Var.e(nd6.M0(2131743919, "SyncContacts"), "", rj6Var.E, false, false);
            addView(ai2Var, dve.t(-2, -1, 51, 16, 0, 16 + ((nd6.a0 && hm.M1()) ? 56 : 0), 0));
            ai2Var.setOnClickListener(new View.OnClickListener(this) { // from class: jj6
                public final /* synthetic */ qj6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    d41 d41Var;
                    String str;
                    int i2;
                    int i3;
                    byte b5 = b;
                    qj6 qj6Var = this.b;
                    switch (b5) {
                        case 0:
                            rj6 rj6Var2 = qj6Var.h0;
                            if (rj6Var2.getParentActivity() != null) {
                                boolean z = !rj6Var2.E;
                                rj6Var2.E = z;
                                ((ai2) view2).c(z, true);
                                boolean z2 = rj6Var2.E;
                                a46 a46Var = rj6Var2.a0;
                                if (z2) {
                                    d41Var = new d41(a46Var, null);
                                    str = "SyncContactsOn";
                                    i2 = 2131743911;
                                    i3 = R.raw.contacts_sync_on;
                                } else {
                                    d41Var = new d41(a46Var, null);
                                    str = "SyncContactsOff";
                                    i2 = 2131743912;
                                    i3 = R.raw.contacts_sync_off;
                                }
                                ht2.v(str, i2, d41Var, i3, 36);
                                break;
                            }
                            break;
                        case 1:
                            rj6 rj6Var3 = qj6Var.h0;
                            if (rj6Var3.getParentActivity() != null) {
                                boolean z3 = !rj6Var3.F;
                                rj6Var3.F = z3;
                                ((ai2) view2).c(z3, true);
                                if (rj6Var3.getConnectionsManager().isTestBackend() != rj6Var3.F) {
                                    rj6Var3.getConnectionsManager().switchBackend(false);
                                }
                                qj6Var.r();
                                break;
                            }
                            break;
                        default:
                            qz2 qz2Var = new qz2(qj6Var.H, true);
                            qz2Var.r = new mj6(qj6Var);
                            qj6Var.h0.presentFragment(qz2Var);
                            break;
                    }
                }
            });
            i = 48;
        } else {
            i = 72;
        }
        boolean z = f21.a;
        if (rj6Var.G == 0) {
            ai2 ai2Var2 = new ai2(context, 2);
            this.E = ai2Var2;
            String M0 = nd6.M0(2131751539, null);
            boolean isTestBackend = rj6Var.getConnectionsManager().isTestBackend();
            rj6Var.F = isTestBackend;
            ai2Var2.e(M0, "", isTestBackend, false, false);
            addView(ai2Var2, dve.t(-2, -1, 51, 16, 0, 16 + ((nd6.a0 && hm.M1()) ? 56 : 0), 0));
            i -= 24;
            ai2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: jj6
                public final /* synthetic */ qj6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    d41 d41Var;
                    String str;
                    int i2;
                    int i3;
                    byte b5 = b2;
                    qj6 qj6Var = this.b;
                    switch (b5) {
                        case 0:
                            rj6 rj6Var2 = qj6Var.h0;
                            if (rj6Var2.getParentActivity() != null) {
                                boolean z2 = !rj6Var2.E;
                                rj6Var2.E = z2;
                                ((ai2) view2).c(z2, true);
                                boolean z22 = rj6Var2.E;
                                a46 a46Var = rj6Var2.a0;
                                if (z22) {
                                    d41Var = new d41(a46Var, null);
                                    str = "SyncContactsOn";
                                    i2 = 2131743911;
                                    i3 = R.raw.contacts_sync_on;
                                } else {
                                    d41Var = new d41(a46Var, null);
                                    str = "SyncContactsOff";
                                    i2 = 2131743912;
                                    i3 = R.raw.contacts_sync_off;
                                }
                                ht2.v(str, i2, d41Var, i3, 36);
                                break;
                            }
                            break;
                        case 1:
                            rj6 rj6Var3 = qj6Var.h0;
                            if (rj6Var3.getParentActivity() != null) {
                                boolean z3 = !rj6Var3.F;
                                rj6Var3.F = z3;
                                ((ai2) view2).c(z3, true);
                                if (rj6Var3.getConnectionsManager().isTestBackend() != rj6Var3.F) {
                                    rj6Var3.getConnectionsManager().switchBackend(false);
                                }
                                qj6Var.r();
                                break;
                            }
                            break;
                        default:
                            qz2 qz2Var = new qz2(qj6Var.H, true);
                            qz2Var.r = new mj6(qj6Var);
                            qj6Var.h0.presentFragment(qz2Var);
                            break;
                    }
                }
            });
        }
        if (i > 0 && !hm.M1()) {
            View space = new Space(context);
            space.setMinimumHeight(hm.L(i));
            addView(space, dve.o(-2, -2));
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
                mz2 mz2Var = new mz2();
                mz2Var.a = split[2];
                String str = split[0];
                mz2Var.c = str;
                mz2Var.d = split[1];
                if (!TextUtils.equals(str, "FT")) {
                    String i0 = nd6.i0(2131750449, mz2Var.d);
                    if (!TextUtils.isEmpty(i0) && !TextUtils.equals(mz2Var.d, i0)) {
                        mz2Var.b = mz2Var.a;
                        mz2Var.a = i0;
                    }
                }
                this.H.add(0, mz2Var);
                List list = (List) this.I.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.I;
                    String str2 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str2, arrayList);
                    list = arrayList;
                }
                list.add(mz2Var);
                if (split.length > 3) {
                    this.J.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        Collections.sort(this.H, Comparator$-CC.comparing(new x00(b4)));
        try {
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
        ConnectionsManager.getInstance(rj6Var.getAccountInstance().a).sendRequest(new TLRPC.TL_help_getNearestDc(), new sx3(this, hashMap, (byte) 22), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.F = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            oj6 oj6Var3 = this.b;
            oj6Var3.setSelection(oj6Var3.length());
        } else {
            this.a.requestFocus();
        }
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCountryButtonText(CharSequence charSequence) {
        Animation loadAnimation = AnimationUtils.loadAnimation(a.b, (this.d.getCurrentView().getText() == null || charSequence != null) ? R.anim.text_out : R.anim.text_out_down);
        loadAnimation.setInterpolator(mu3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        this.d.a(charSequence, ((TextUtils.isEmpty(charSequence) && TextUtils.isEmpty(text)) || Objects.equals(text, charSequence)) ? false : true, false);
        qw7 qw7Var = this.e;
        float f = charSequence != null ? 1.0f : 0.0f;
        qw7Var.b(f, f, true);
    }

    @Override // ypa
    public final boolean a() {
        return true;
    }

    @Override // ypa
    public final void d() {
        this.N = false;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        if (i == op7.l4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = op7.I2;
        if (i == i5) {
            rj6 rj6Var = this.h0;
            i3 = ((e) rj6Var).currentAccount;
            if (i2 == i3 && this.W) {
                this.W = false;
                i4 = ((e) rj6Var).currentAccount;
                op7.f(i4).n(this, i5);
                if (o()) {
                    s();
                }
            }
        }
    }

    @Override // ypa
    public final void e() {
        int i;
        aa7 aa7Var = this.g0;
        if (aa7Var != null) {
            aa7Var.run();
            this.g0 = null;
        }
        this.a0 = true;
        if (this.W) {
            this.W = false;
            i = ((e) this.h0).currentAccount;
            op7.f(i).n(this, op7.I2);
        }
        CancellationTokenSource cancellationTokenSource = this.b0;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
            this.b0 = null;
        }
        ie ieVar = this.c0;
        if (ieVar != null) {
            ieVar.dismiss();
            this.c0 = null;
        }
        ie ieVar2 = this.d0;
        if (ieVar2 != null) {
            ieVar2.dismiss();
            this.d0 = null;
        }
    }

    @Override // ypa
    public String getHeaderName() {
        return nd6.M0(2131742395, "YourPhone");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ypa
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
        boolean z6 = f21.a;
        fd4.b("sim status = " + telephonyManager.getSimState());
        byte b = 0;
        if (this.a.length() == 0 || this.b.length() == 0) {
            rj6.E1(this.f, false);
            return;
        }
        String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
        byte b2 = 1;
        if (!this.O) {
            Point point = hm.q;
            if (point.x > point.y && !this.h0.s1() && this.h0.T.Q() > hm.L(20.0f)) {
                rj6 rj6Var = this.h0;
                rj6Var.U = new hj6(this, b2);
                hm.t1(rj6Var.fragmentView);
                return;
            }
            rj6 rj6Var2 = this.h0;
            Context context = this.h0.fragmentView.getContext();
            rj6 rj6Var3 = this.h0;
            rj6Var2.c0 = new gj6(context, (ViewGroup) rj6Var3.fragmentView, rj6Var3.O, str2, new ci4((Object) this, (byte) 12));
            gj6 gj6Var = this.h0.c0;
            gj6Var.getClass();
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
            duration.addListener(new fj6(gj6Var, b));
            duration.addUpdateListener(new cj6(gj6Var, (byte) 1));
            duration.setInterpolator(r53.f);
            duration.start();
            return;
        }
        this.O = false;
        gj6 gj6Var2 = this.h0.c0;
        if (gj6Var2 != null) {
            int i3 = gj6.G;
            gj6Var2.a();
        }
        boolean L1 = hm.L1();
        if (L1) {
            z3 = this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            z4 = this.h0.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i4 = Build.VERSION.SDK_INT;
            z5 = i4 < 28 || this.h0.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z7 = i4 < 26 || this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            rj6 rj6Var4 = this.h0;
            z = L1;
            if (rj6Var4.w) {
                rj6Var4.r.clear();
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
                    SharedPreferences f1 = ye7.f1();
                    if (!f1.getBoolean("firstlogin", true) && !this.h0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.h0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            this.h0.getParentActivity().requestPermissions((String[]) this.h0.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            fd4.g(e, true);
                            return;
                        }
                    }
                    f1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.h0.getParentActivity());
                    alertDialog$Builder.j(nd6.M0(2131751704, "Continue"), null);
                    int i5 = R.raw.calls_log;
                    if (!z3 && (!z4 || !z5)) {
                        alertDialog$Builder.a.U = nd6.M0(2131754235, "AllowReadCallAndLog");
                    } else if (z4 && z5) {
                        alertDialog$Builder.a.U = nd6.M0(2131754236, "AllowReadCall");
                        i5 = R.raw.incoming_calls;
                    } else {
                        alertDialog$Builder.a.U = nd6.M0(2131754234, "AllowReadCallLog");
                    }
                    int i6 = brb.L5;
                    alertDialog$Builder.l(i5, 46, brb.w0(null, i6, false), null);
                    alertDialog$Builder.m(i6, null);
                    rj6 rj6Var5 = this.h0;
                    rj6Var5.h = rj6Var5.showDialog(alertDialog$Builder.a);
                    this.O = true;
                    return;
                }
            }
            z2 = true;
        } else {
            z = L1;
            z2 = true;
            z3 = true;
            z4 = true;
            z5 = true;
        }
        if (this.F == z2) {
            this.h0.z1(nd6.M0(2131745766, null), nd6.M0(2131752067, "ChooseCountry"));
            this.h0.y1(false, z2);
            return;
        }
        String str3 = "";
        String h = o98.h("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
        rj6 rj6Var6 = this.h0;
        if (rj6Var6.G == 0 && (rj6Var6.getParentActivity() instanceof LaunchActivity)) {
            for (int i7 = 0; i7 < 4; i7++) {
                aec h2 = aec.h(i7);
                if (h2.o() && PhoneNumberUtils.compare(h, h2.f().phone)) {
                    boolean isTestBackend = ConnectionsManager.getInstance(i7).isTestBackend();
                    rj6 rj6Var7 = this.h0;
                    if (isTestBackend == rj6Var7.F) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rj6Var7.getParentActivity());
                        alertDialog$Builder2.a.S = nd6.M0(R.string.AppName, null);
                        alertDialog$Builder2.a.U = nd6.M0(2131754704, "AccountAlreadyLoggedIn");
                        alertDialog$Builder2.j(nd6.M0(2131754689, "AccountSwitch"), new wh((Object) this, i7, (byte) 13));
                        alertDialog$Builder2.g(nd6.M0(2131747526, "OK"), null);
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
        if (this.h0.m0 || TextUtils.isEmpty(f21.f)) {
            tL_codeSettings.allow_firebase = false;
        }
        ArrayList b3 = q50.b();
        if (b3 != null) {
            for (int i8 = 0; i8 < b3.size(); i8++) {
                if (((TLRPC.TL_auth_authorization) b3.get(i8)).future_auth_token != null) {
                    if (tL_codeSettings.logout_tokens == null) {
                        tL_codeSettings.logout_tokens = new ArrayList<>();
                    }
                    boolean z8 = f21.a;
                    fd4.b("login token to check ".concat(new String(((TLRPC.TL_auth_authorization) b3.get(i8)).future_auth_token, StandardCharsets.UTF_8)));
                    tL_codeSettings.logout_tokens.add(((TLRPC.TL_auth_authorization) b3.get(i8)).future_auth_token);
                    if (tL_codeSettings.logout_tokens.size() >= 20) {
                        break;
                    }
                }
            }
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens", 0);
        int i9 = sharedPreferences.getInt("count", 0);
        if (i9 != 0) {
            arrayList = new ArrayList();
            int i10 = 0;
            while (i10 < i9) {
                SharedPreferences sharedPreferences2 = sharedPreferences;
                SerializedData serializedData = new SerializedData(Utilities.v(sharedPreferences.getString("log_out_token_" + i10, str3)));
                String str4 = str3;
                TLRPC.TL_auth_loggedOut TLdeserialize = TLRPC.TL_auth_loggedOut.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                if (TLdeserialize != null) {
                    arrayList.add(TLdeserialize);
                }
                i10++;
                sharedPreferences = sharedPreferences2;
                str3 = str4;
            }
        }
        if (arrayList != null) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ArrayList<byte[]> arrayList2 = tL_codeSettings.logout_tokens;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    tL_codeSettings.logout_tokens = arrayList2;
                }
                arrayList2.add(((TLRPC.TL_auth_loggedOut) arrayList.get(i11)).future_auth_token);
                if (tL_codeSettings.logout_tokens.size() >= 20) {
                    break;
                }
            }
            SharedPreferences sharedPreferences3 = a.b.getSharedPreferences("saved_tokens", 0);
            ArrayList arrayList3 = new ArrayList();
            sharedPreferences3.edit().clear().apply();
            System.currentTimeMillis();
            for (int i12 = 0; i12 < Math.min(20, arrayList.size()); i12++) {
                arrayList3.add((TLRPC.TL_auth_loggedOut) arrayList.get(i12));
            }
            if (arrayList3.size() > 0) {
                SharedPreferences.Editor edit = sharedPreferences3.edit();
                edit.putInt("count", arrayList3.size());
                for (int i13 = 0; i13 < arrayList3.size(); i13++) {
                    SerializedData serializedData2 = new SerializedData(((TLRPC.TL_auth_loggedOut) arrayList3.get(i13)).getObjectSize());
                    ((TLRPC.TL_auth_loggedOut) arrayList3.get(i13)).serializeToStream(serializedData2);
                    edit.putString("log_out_token_" + i13, Utilities.f(serializedData2.toByteArray()));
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
                    if (aec.c() > 0) {
                        tL_codeSettings.allow_flashcall = false;
                    } else {
                        tL_codeSettings.current_number = false;
                    }
                } else {
                    tL_codeSettings.unknown_number = false;
                    tL_codeSettings.current_number = Collection.-EL.stream(r1).anyMatch(new i16(h, (byte) 1));
                }
            } catch (Exception e2) {
                tL_codeSettings.unknown_number = true;
                fd4.g(e2, true);
            }
        }
        rj6 rj6Var8 = this.h0;
        if (rj6Var8.G == 2) {
            TL_account.sendChangePhoneCode sendchangephonecode = new TL_account.sendChangePhoneCode();
            sendchangephonecode.phone_number = h;
            sendchangephonecode.settings = tL_codeSettings;
            tL_auth_sendCode = sendchangephonecode;
        } else {
            i = ((e) rj6Var8).currentAccount;
            ConnectionsManager.getInstance(i).cleanup(false);
            TLRPC.TL_auth_sendCode tL_auth_sendCode2 = new TLRPC.TL_auth_sendCode();
            tL_auth_sendCode2.api_hash = f21.e;
            tL_auth_sendCode2.api_id = f21.d;
            tL_auth_sendCode2.phone_number = h;
            tL_auth_sendCode2.settings = tL_codeSettings;
            tL_auth_sendCode = tL_auth_sendCode2;
        }
        TLRPC.TL_auth_sendCode tL_auth_sendCode3 = tL_auth_sendCode;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText()));
        try {
            bundle.putString("ephone", "+" + o98.h(this.a.getText().toString(), false) + " " + o98.h(this.b.getText().toString(), false));
        } catch (Exception e3) {
            fd4.g(e3, true);
            bundle.putString("ephone", "+" + h);
        }
        bundle.putString("phoneFormated", h);
        mz2 mz2Var = this.G;
        if (mz2Var != null) {
            bundle.putString("country", mz2Var.c);
        }
        this.N = true;
        wn3 wn3Var = new wn3((byte) 15, false);
        wn3Var.c = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
        wn3Var.b = this.G;
        wn3Var.d = (List) this.J.get(this.a.getText().toString());
        i2 = ((e) this.h0).currentAccount;
        this.h0.B1(ConnectionsManager.getInstance(i2).sendRequest(tL_auth_sendCode3, new io0((Object) this, (Object) bundle, (Object) h, (Object) wn3Var, (Object) tL_auth_sendCode3, (byte) 8), 27), true);
    }

    @Override // ypa
    public final void j() {
        p();
        byte b = 0;
        ai2 ai2Var = this.y;
        if (ai2Var != null) {
            ai2Var.c(this.h0.E, false);
        }
        hm.d3(new hj6(this, b), rj6.A0);
    }

    @Override // ypa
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

    @Override // ypa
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
        rj6 rj6Var = this.h0;
        Activity parentActivity = rj6Var.getParentActivity();
        return (this.a0 || this.N || rj6Var.a != 0 || parentActivity == null || parentActivity.isFinishing()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.e().b(this, op7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.e().n(this, op7.l4);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.K) {
            this.K = false;
            return;
        }
        this.L = true;
        this.a.setText(((mz2) this.H.get(i)).c);
        this.L = false;
    }

    public final void p() {
        boolean z;
        mz2 mz2Var;
        if (this.U || this.h0.G != 0) {
            return;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            if (hm.L1()) {
                boolean z2 = this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
                int i = Build.VERSION.SDK_INT;
                boolean z3 = i < 26 || this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
                rj6 rj6Var = this.h0;
                if (rj6Var.x && (!z2 || !z3)) {
                    rj6Var.s.clear();
                    if (!z2) {
                        this.h0.s.add("android.permission.READ_PHONE_STATE");
                    }
                    if (!z3 && i >= 26) {
                        this.h0.s.add("android.permission.READ_PHONE_NUMBERS");
                    }
                    if (this.h0.s.isEmpty()) {
                        return;
                    }
                    new x56(this, new ArrayList(this.h0.s), (byte) 24).run();
                    return;
                }
                this.U = true;
                if (!rj6Var.y && z2 && z3) {
                    this.a.setAlpha(0.0f);
                    this.b.setAlpha(0.0f);
                    String h = o98.h(telephonyManager.getLine1Number(), false);
                    if (!TextUtils.isEmpty(h)) {
                        int i2 = 4;
                        String str = null;
                        if (h.length() > 4) {
                            while (true) {
                                if (i2 < 1) {
                                    z = false;
                                    break;
                                }
                                String substring = h.substring(0, i2);
                                List list = (List) this.I.get(substring);
                                if (list == null) {
                                    mz2Var = null;
                                } else if (list.size() > 1) {
                                    String string = ye7.f1().getString("phone_code_last_matched_" + substring, null);
                                    mz2Var = (mz2) list.get(list.size() - 1);
                                    if (string != null) {
                                        ArrayList arrayList = this.H;
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (true) {
                                            if (i3 >= size) {
                                                break;
                                            }
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            mz2 mz2Var2 = (mz2) obj;
                                            if (Objects.equals(mz2Var2.d, string)) {
                                                mz2Var = mz2Var2;
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    mz2Var = (mz2) list.get(0);
                                }
                                if (mz2Var != null) {
                                    str = h.substring(i2);
                                    this.a.setText(substring);
                                    z = true;
                                    break;
                                }
                                i2--;
                            }
                            if (!z) {
                                str = h.substring(1);
                                this.a.setText(h.substring(0, 1));
                            }
                        }
                        if (str != null) {
                            this.b.requestFocus();
                            this.b.setText(str);
                            oj6 oj6Var = this.b;
                            oj6Var.setSelection(oj6Var.length());
                        }
                    }
                    if (this.b.length() <= 0) {
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                        return;
                    }
                    AnimatorSet duration = new AnimatorSet().setDuration(300L);
                    oj6 oj6Var2 = this.a;
                    Property property = View.ALPHA;
                    duration.playTogether(ObjectAnimator.ofFloat(oj6Var2, (Property<oj6, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.b, (Property<oj6, Float>) property, 1.0f));
                    duration.start();
                    this.O = true;
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void q() {
        int i;
        String str = this.S;
        oj6 oj6Var = this.b;
        String replace = oj6Var.getText() != null ? oj6Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.J;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.T != -1) {
                int selectionStart = oj6Var.getSelectionStart();
                int selectionEnd = oj6Var.getSelectionEnd();
                oj6Var.setHintText((String) null);
                oj6Var.setSelection(selectionStart, selectionEnd);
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
            int selectionStart2 = oj6Var.getSelectionStart();
            int selectionEnd2 = oj6Var.getSelectionEnd();
            oj6Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            oj6Var.setSelection(Math.max(0, Math.min(oj6Var.length(), selectionStart2)), Math.max(0, Math.min(oj6Var.length(), selectionEnd2)));
            this.T = i;
        }
    }

    public final void r() {
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        tL_help_getCountriesList.lang_code = nd6.D0().B != null ? nd6.D0().B.c() : Locale.getDefault().getCountry();
        this.h0.getConnectionsManager().sendRequest(tL_help_getCountriesList, new lj6(this, (byte) 0), 10);
    }

    public final void s() {
        int i;
        int i2;
        int i3;
        rj6 rj6Var = this.h0;
        if (rj6Var.G != 0 || this.V || this.a0) {
            return;
        }
        i = ((e) rj6Var).currentAccount;
        ye7 t1 = ye7.t1(i);
        if (!t1.D3) {
            if (this.W) {
                return;
            }
            this.W = true;
            i2 = ((e) rj6Var).currentAccount;
            op7.f(i2).a(this, op7.I2);
            i3 = ((e) rj6Var).currentAccount;
            ConnectionsManager.getInstance(i3).updateDcSettings();
            return;
        }
        this.V = true;
        boolean z = f21.j;
        byte b = 0;
        if (!z || !t1.E3) {
            t(false);
            return;
        }
        gl3 gl3Var = new gl3(this, (byte) 25);
        if (!z) {
            gl3Var.a(Collections.EMPTY_LIST);
            return;
        }
        ek4 ek4Var = ik4.a;
        if (ek4Var == null) {
            Object b2 = oj4.c().b(ek4.class);
            b2.getClass();
            ek4Var = (ek4) b2;
            ik4.a = ek4Var;
        }
        h8d.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
        o8d o8dVar = new o8d(an2.b(0, 1));
        c7d c7dVar = ((h8d) ek4Var).a;
        mi0 mi0Var = c7d.l;
        Log.i(mi0Var.b, mi0Var.b("Requesting verification support info.", new Object[0]));
        xmb b3 = ymb.b();
        b3.c = new da4[]{vld.a};
        b3.a = new o6d(o8dVar);
        b3.d = (char) 37303;
        Task e = c7dVar.e(0, b3.a());
        e.getClass();
        Task continueWithTask = e.continueWithTask(new w3d());
        continueWithTask.getClass();
        continueWithTask.addOnSuccessListener(new lc(b), new fk4(gl3Var)).addOnFailureListener(new lc(b), new fk4(gl3Var));
    }

    public final void t(final boolean z) {
        boolean z2;
        final int i;
        aa7 aa7Var;
        rj6 rj6Var = this.h0;
        if (rj6Var.G != 0 || Build.VERSION.SDK_INT < 28 || !(z2 = f21.i) || this.f0) {
            return;
        }
        if (z || !this.e0) {
            this.f0 = true;
            this.e0 = true;
            final Context context = getContext();
            i = ((e) rj6Var).currentAccount;
            byte b = 0;
            final kj6 kj6Var = new kj6(this, b);
            if (z2) {
                context.getClass();
                final vk0 vk0Var = new vk0(context, (byte) 1);
                final boolean[] zArr = new boolean[1];
                final Runnable[] runnableArr = new Runnable[1];
                TL_account.initPasskeyLogin initpasskeylogin = new TL_account.initPasskeyLogin();
                initpasskeylogin.api_id = f21.d;
                initpasskeylogin.api_hash = f21.e;
                runnableArr[0] = new fu2(i, ConnectionsManager.getInstance(i).sendRequestTyped(initpasskeylogin, new lc(b), new kfc() { // from class: u18
                    @Override // kfc
                    public final void a(Object obj, Object obj2) {
                        y18.b(zArr, kj6Var, z, vk0Var, context, i, runnableArr, (TL_account.passkeyLoginOptions) obj, (TLRPC.TL_error) obj2);
                    }
                }, 8), (byte) 6);
                aa7Var = new aa7(zArr, runnableArr, (byte) 2);
            } else {
                aa7Var = null;
            }
            this.g0 = aa7Var;
        }
    }

    public final void u(String str, mz2 mz2Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = nd6.E0(mz2Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new lz2((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) mz2Var.a);
        setCountryButtonText(uw3.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.S = str;
        this.T = -1;
        q();
    }

    @Override // ypa
    public final void updateColors() {
        this.c.setTextColor(brb.w0(null, brb.G6, false));
        int w0 = brb.w0(null, brb.D6, false);
        n86 n86Var = this.n;
        n86Var.setTextColor(w0);
        n86Var.setLinkTextColor(brb.w0(null, brb.Xc, false));
        int i = 0;
        while (true) {
            xpb xpbVar = this.d;
            if (i >= xpbVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) xpbVar.getChildAt(i);
            textView.setTextColor(brb.w0(null, brb.G6, false));
            textView.setHintTextColor(brb.w0(null, brb.H6, false));
            i++;
        }
        int i2 = brb.H6;
        int w02 = brb.w0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        rj6.m1(imageView, w02, i3, mode);
        this.w = w02;
        int themedColor = this.h0.getThemedColor(brb.i6);
        rj6.n1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = brb.G6;
        this.h.setTextColor(brb.w0(null, i4, false));
        int w03 = brb.w0(null, i4, false);
        oj6 oj6Var = this.a;
        oj6Var.setTextColor(w03);
        int i5 = brb.l6;
        oj6Var.setCursorColor(brb.w0(null, i5, false));
        this.r.setBackgroundColor(brb.w0(null, brb.k6, false));
        int w04 = brb.w0(null, i4, false);
        oj6 oj6Var2 = this.b;
        oj6Var2.setTextColor(w04);
        oj6Var2.setHintTextColor(brb.w0(null, i2, false));
        oj6Var2.setCursorColor(brb.w0(null, i5, false));
        ai2 ai2Var = this.y;
        if (ai2Var != null) {
            int i6 = brb.Y6;
            int i7 = brb.W6;
            int i8 = brb.X6;
            CheckBoxSquare checkBoxSquare = ai2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            ai2Var.g();
        }
        ai2 ai2Var2 = this.E;
        if (ai2Var2 != null) {
            int i9 = brb.Y6;
            int i10 = brb.W6;
            int i11 = brb.X6;
            CheckBoxSquare checkBoxSquare2 = ai2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            ai2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
