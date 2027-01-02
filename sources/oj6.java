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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class oj6 extends mla implements AdapterView.OnItemSelectedListener, fq7 {
    public static final /* synthetic */ int o0 = 0;
    public final gg2 H;
    public byte I;
    public ox2 J;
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
    public final mj6 a;
    public String a0;
    public final mj6 b;
    public boolean b0;
    public final TextView c;
    public String c0;
    public final bue d;
    public boolean d0;
    public final wx7 e;
    public boolean e0;
    public final wx7 f;
    public boolean f0;
    public boolean g0;
    public final TextView h;
    public CancellationTokenSource h0;
    public bf i0;
    public bf j0;
    public boolean k0;
    public boolean l0;
    public r87 m0;
    public final x76 n;
    public final /* synthetic */ pj6 n0;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final gg2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj6(pj6 pj6Var, Context context) {
        super(context);
        int i;
        this.n0 = pj6Var;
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
        this.k0 = false;
        this.l0 = false;
        final byte b2 = 1;
        setOrientation(1);
        setGravity(17);
        TextView textView = new TextView(context);
        this.c = textView;
        sr2.s(textView, 1, 18.0f);
        final byte b3 = 2;
        textView.setText(md6.M0(pj6Var.J == 2 ? 2131752481 : 2131742053, null));
        textView.setGravity(17);
        textView.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView, f2i.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        textView.setOnClickListener(new iv5(this, context, (byte) 12));
        x76 x76Var = new x76(context, null);
        this.n = x76Var;
        x76Var.setText(md6.M0(pj6Var.J == 2 ? 2131752482 : 2131744315, null));
        x76Var.setTextSize(1, 14.0f);
        x76Var.setGravity(17);
        x76Var.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(x76Var, f2i.t(-1, -2, 1, 32, 8, 32, 0));
        bue bueVar = new bue(context);
        this.d = bueVar;
        bueVar.setFactory(new xk3(context, b2));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
        loadAnimation.setInterpolator(tt3.e);
        bueVar.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(R.drawable.msg_inputarrow);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView(bueVar, f2i.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, f2i.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        wx7 wx7Var = new wx7(context, null);
        this.e = wx7Var;
        wx7Var.setText(md6.M0(2131751677, null));
        wx7Var.addView(linearLayout, f2i.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        wx7Var.setForceUseCenter(true);
        wx7Var.setFocusable(true);
        wx7Var.setContentDescription(md6.M0(2131751677, null));
        wx7Var.setOnFocusChangeListener(new xt0(this, (byte) 13));
        addView(wx7Var, f2i.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        wx7Var.setOnClickListener(new View.OnClickListener(this) { // from class: hj6
            public final /* synthetic */ oj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d41 d41Var;
                String str;
                int i2;
                int i3;
                byte b4 = b3;
                oj6 oj6Var = this.b;
                switch (b4) {
                    case 0:
                        pj6 pj6Var2 = oj6Var.n0;
                        if (pj6Var2.getParentActivity() != null) {
                            boolean z = !pj6Var2.H;
                            pj6Var2.H = z;
                            ((gg2) view).c(z, true);
                            boolean z2 = pj6Var2.H;
                            ks5 ks5Var = pj6Var2.d0;
                            if (z2) {
                                d41Var = new d41(ks5Var, null);
                                str = "SyncContactsOn";
                                i2 = 2131743641;
                                i3 = R.raw.contacts_sync_on;
                            } else {
                                d41Var = new d41(ks5Var, null);
                                str = "SyncContactsOff";
                                i2 = 2131743642;
                                i3 = R.raw.contacts_sync_off;
                            }
                            sr2.u(str, i2, d41Var, i3, 36);
                            break;
                        }
                        break;
                    case 1:
                        pj6 pj6Var3 = oj6Var.n0;
                        if (pj6Var3.getParentActivity() != null) {
                            boolean z3 = !pj6Var3.I;
                            pj6Var3.I = z3;
                            ((gg2) view).c(z3, true);
                            if (pj6Var3.getConnectionsManager().isTestBackend() != pj6Var3.I) {
                                pj6Var3.getConnectionsManager().switchBackend(false);
                                rd7 messagesController = pj6Var3.getMessagesController();
                                messagesController.getConnectionsManager().sendRequest(new w6e(), new w77(messagesController, (byte) 0), 10);
                            }
                            oj6Var.r();
                            break;
                        }
                        break;
                    default:
                        sx2 sx2Var = new sx2(oj6Var.K, true);
                        sx2Var.r = new kj6(oj6Var);
                        oj6Var.n0.presentFragment(sx2Var);
                        break;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        wx7 wx7Var2 = new wx7(context, null);
        this.f = wx7Var2;
        wx7Var2.addView(linearLayout2, f2i.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        wx7Var2.setText(md6.M0(2131746822, null));
        addView(wx7Var2, f2i.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, f2i.o(-2, -2));
        mj6 mj6Var = new mj6(this, context, b);
        this.a = mj6Var;
        mj6Var.setInputType(3);
        mj6Var.setCursorSize(pm.M(20.0f));
        mj6Var.setCursorWidth(1.5f);
        mj6Var.setPadding(pm.M(10.0f), 0, 0, 0);
        mj6Var.setTextSize(1, 16.0f);
        mj6Var.setMaxLines(1);
        mj6Var.setGravity(19);
        mj6Var.setImeOptions(268435461);
        mj6Var.setBackground(null);
        mj6Var.setShowSoftInputOnFocus(pm.E1());
        mj6Var.setContentDescription(md6.M0(2131748346, null));
        linearLayout2.addView(mj6Var, f2i.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        mj6Var.addTextChangedListener(new jx4(this, (byte) 11));
        mj6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: gj6
            public final /* synthetic */ oj6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b4 = b2;
                oj6 oj6Var = this.b;
                switch (b4) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        ej6 ej6Var = oj6Var.n0.f0;
                        if (ej6Var != null) {
                            ej6Var.h.callOnClick();
                        } else {
                            oj6Var.h(null);
                        }
                        return true;
                    default:
                        mj6 mj6Var2 = oj6Var.b;
                        if (i2 != 5) {
                            return false;
                        }
                        mj6Var2.requestFocus();
                        mj6Var2.setSelection(mj6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = f2i.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, pm.M(0.5f));
        linearLayout2.addView(view, k);
        mj6 mj6Var2 = new mj6(this, context, b2);
        this.b = mj6Var2;
        mj6Var2.setInputType(3);
        mj6Var2.setPadding(0, 0, 0, 0);
        mj6Var2.setCursorSize(pm.M(20.0f));
        mj6Var2.setCursorWidth(1.5f);
        mj6Var2.setTextSize(1, 16.0f);
        mj6Var2.setMaxLines(1);
        mj6Var2.setGravity(19);
        mj6Var2.setImeOptions(268435461);
        mj6Var2.setBackground(null);
        mj6Var2.setShowSoftInputOnFocus(pm.E1());
        mj6Var2.setContentDescription(md6.M0(2131746822, null));
        linearLayout2.addView(mj6Var2, f2i.c(36.0f, -1));
        mj6Var2.addTextChangedListener(new lj2(this, b2));
        mj6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: gj6
            public final /* synthetic */ oj6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b4 = b;
                oj6 oj6Var = this.b;
                switch (b4) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        ej6 ej6Var = oj6Var.n0.f0;
                        if (ej6Var != null) {
                            ej6Var.h.callOnClick();
                        } else {
                            oj6Var.h(null);
                        }
                        return true;
                    default:
                        mj6 mj6Var22 = oj6Var.b;
                        if (i2 != 5) {
                            return false;
                        }
                        mj6Var22.requestFocus();
                        mj6Var22.setSelection(mj6Var22.length());
                        return true;
                }
            }
        });
        if (pj6Var.y && pj6Var.J == 0) {
            gg2 gg2Var = new gg2(context, 2);
            this.y = gg2Var;
            gg2Var.e(md6.M0(2131743649, "SyncContacts"), "", pj6Var.H, false, false);
            addView(gg2Var, f2i.t(-2, -1, 51, 16, 0, 16 + ((md6.a0 && pm.Q1()) ? 56 : 0), 0));
            gg2Var.setOnClickListener(new View.OnClickListener(this) { // from class: hj6
                public final /* synthetic */ oj6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    d41 d41Var;
                    String str;
                    int i2;
                    int i3;
                    byte b4 = b;
                    oj6 oj6Var = this.b;
                    switch (b4) {
                        case 0:
                            pj6 pj6Var2 = oj6Var.n0;
                            if (pj6Var2.getParentActivity() != null) {
                                boolean z = !pj6Var2.H;
                                pj6Var2.H = z;
                                ((gg2) view2).c(z, true);
                                boolean z2 = pj6Var2.H;
                                ks5 ks5Var = pj6Var2.d0;
                                if (z2) {
                                    d41Var = new d41(ks5Var, null);
                                    str = "SyncContactsOn";
                                    i2 = 2131743641;
                                    i3 = R.raw.contacts_sync_on;
                                } else {
                                    d41Var = new d41(ks5Var, null);
                                    str = "SyncContactsOff";
                                    i2 = 2131743642;
                                    i3 = R.raw.contacts_sync_off;
                                }
                                sr2.u(str, i2, d41Var, i3, 36);
                                break;
                            }
                            break;
                        case 1:
                            pj6 pj6Var3 = oj6Var.n0;
                            if (pj6Var3.getParentActivity() != null) {
                                boolean z3 = !pj6Var3.I;
                                pj6Var3.I = z3;
                                ((gg2) view2).c(z3, true);
                                if (pj6Var3.getConnectionsManager().isTestBackend() != pj6Var3.I) {
                                    pj6Var3.getConnectionsManager().switchBackend(false);
                                    rd7 messagesController = pj6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new w6e(), new w77(messagesController, (byte) 0), 10);
                                }
                                oj6Var.r();
                                break;
                            }
                            break;
                        default:
                            sx2 sx2Var = new sx2(oj6Var.K, true);
                            sx2Var.r = new kj6(oj6Var);
                            oj6Var.n0.presentFragment(sx2Var);
                            break;
                    }
                }
            });
            i = 48;
        } else {
            i = 72;
        }
        boolean z = i21.a;
        if (pj6Var.J == 0) {
            gg2 gg2Var2 = new gg2(context, 2);
            this.H = gg2Var2;
            String M0 = md6.M0(2131751529, null);
            boolean isTestBackend = pj6Var.getConnectionsManager().isTestBackend();
            pj6Var.I = isTestBackend;
            gg2Var2.e(M0, "", isTestBackend, false, false);
            addView(gg2Var2, f2i.t(-2, -1, 51, 16, 0, 16 + ((md6.a0 && pm.Q1()) ? 56 : 0), 0));
            i -= 24;
            gg2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: hj6
                public final /* synthetic */ oj6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    d41 d41Var;
                    String str;
                    int i2;
                    int i3;
                    byte b4 = b2;
                    oj6 oj6Var = this.b;
                    switch (b4) {
                        case 0:
                            pj6 pj6Var2 = oj6Var.n0;
                            if (pj6Var2.getParentActivity() != null) {
                                boolean z2 = !pj6Var2.H;
                                pj6Var2.H = z2;
                                ((gg2) view2).c(z2, true);
                                boolean z22 = pj6Var2.H;
                                ks5 ks5Var = pj6Var2.d0;
                                if (z22) {
                                    d41Var = new d41(ks5Var, null);
                                    str = "SyncContactsOn";
                                    i2 = 2131743641;
                                    i3 = R.raw.contacts_sync_on;
                                } else {
                                    d41Var = new d41(ks5Var, null);
                                    str = "SyncContactsOff";
                                    i2 = 2131743642;
                                    i3 = R.raw.contacts_sync_off;
                                }
                                sr2.u(str, i2, d41Var, i3, 36);
                                break;
                            }
                            break;
                        case 1:
                            pj6 pj6Var3 = oj6Var.n0;
                            if (pj6Var3.getParentActivity() != null) {
                                boolean z3 = !pj6Var3.I;
                                pj6Var3.I = z3;
                                ((gg2) view2).c(z3, true);
                                if (pj6Var3.getConnectionsManager().isTestBackend() != pj6Var3.I) {
                                    pj6Var3.getConnectionsManager().switchBackend(false);
                                    rd7 messagesController = pj6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new w6e(), new w77(messagesController, (byte) 0), 10);
                                }
                                oj6Var.r();
                                break;
                            }
                            break;
                        default:
                            sx2 sx2Var = new sx2(oj6Var.K, true);
                            sx2Var.r = new kj6(oj6Var);
                            oj6Var.n0.presentFragment(sx2Var);
                            break;
                    }
                }
            });
        }
        if (i > 0 && !pm.Q1()) {
            View space = new Space(context);
            space.setMinimumHeight(pm.M(i));
            addView(space, f2i.o(-2, -2));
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
                ox2 ox2Var = new ox2();
                ox2Var.a = split[2];
                String str = split[0];
                ox2Var.c = str;
                ox2Var.d = split[1];
                if (!TextUtils.equals(str, "FT")) {
                    String i0 = md6.i0(2131750439, ox2Var.d);
                    if (!TextUtils.isEmpty(i0) && !TextUtils.equals(ox2Var.d, i0)) {
                        ox2Var.b = ox2Var.a;
                        ox2Var.a = i0;
                    }
                }
                this.K.add(0, ox2Var);
                List list = (List) this.L.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.L;
                    String str2 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str2, arrayList);
                    list = arrayList;
                }
                list.add(ox2Var);
                if (split.length > 3) {
                    this.M.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        Collections.sort(this.K, Comparator$-CC.comparing(new p10((byte) 10)));
        try {
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
        ConnectionsManager.getInstance(pj6Var.getAccountInstance().a).sendRequest(new jwd((byte) 25), new fx3(this, hashMap, (byte) 23), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.I = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            mj6 mj6Var3 = this.b;
            mj6Var3.setSelection(mj6Var3.length());
        } else {
            this.a.requestFocus();
        }
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCountryButtonText(CharSequence charSequence) {
        Animation loadAnimation = AnimationUtils.loadAnimation(a.b, (this.d.getCurrentView().getText() == null || charSequence != null) ? R.anim.text_out : R.anim.text_out_down);
        loadAnimation.setInterpolator(tt3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        this.d.a(charSequence, ((TextUtils.isEmpty(charSequence) && TextUtils.isEmpty(text)) || Objects.equals(text, charSequence)) ? false : true, false);
        wx7 wx7Var = this.e;
        float f = charSequence != null ? 1.0f : 0.0f;
        wx7Var.b(f, f, true);
    }

    @Override // mla
    public final boolean a() {
        return true;
    }

    @Override // mla
    public final void d() {
        this.Q = false;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        if (i == jq7.r4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = jq7.K2;
        if (i == i5) {
            pj6 pj6Var = this.n0;
            i3 = ((e) pj6Var).currentAccount;
            if (i2 == i3 && this.f0) {
                this.f0 = false;
                i4 = ((e) pj6Var).currentAccount;
                jq7.f(i4).n(this, i5);
                if (o()) {
                    s();
                }
            }
        }
    }

    @Override // mla
    public final void e() {
        int i;
        r87 r87Var = this.m0;
        if (r87Var != null) {
            r87Var.run();
            this.m0 = null;
        }
        this.g0 = true;
        if (this.f0) {
            this.f0 = false;
            i = ((e) this.n0).currentAccount;
            jq7.f(i).n(this, jq7.K2);
        }
        CancellationTokenSource cancellationTokenSource = this.h0;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
            this.h0 = null;
        }
        bf bfVar = this.i0;
        if (bfVar != null) {
            bfVar.dismiss();
            this.i0 = null;
        }
        bf bfVar2 = this.j0;
        if (bfVar2 != null) {
            bfVar2.dismiss();
            this.j0 = null;
        }
    }

    @Override // mla
    public String getHeaderName() {
        return md6.M0(2131742043, "YourPhone");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mla
    public final void h(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ArrayList arrayList;
        ngd ngdVar;
        int i;
        int i2;
        v4c v4cVar;
        b1e b1eVar;
        int i3;
        if (this.n0.getParentActivity() == null || this.Q || this.n0.x0) {
            return;
        }
        TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        boolean z6 = i21.a;
        xc4.b("sim status = " + telephonyManager.getSimState());
        byte b = 0;
        if (this.a.length() == 0 || this.b.length() == 0) {
            pj6.U1(this.f, false);
            return;
        }
        String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
        byte b2 = 20;
        byte b3 = 1;
        if (!this.R) {
            Point point = pm.q;
            if (point.x > point.y && !this.n0.H1() && this.n0.W.J() > pm.M(20.0f)) {
                pj6 pj6Var = this.n0;
                pj6Var.X = new fj6(this, b3);
                pm.x1(pj6Var.fragmentView);
                return;
            }
            pj6 pj6Var2 = this.n0;
            Context context = this.n0.fragmentView.getContext();
            pj6 pj6Var3 = this.n0;
            pj6Var2.f0 = new ej6(context, (ViewGroup) pj6Var3.fragmentView, pj6Var3.R, str2, new se3(this, b2));
            ej6 ej6Var = this.n0.f0;
            ej6Var.getClass();
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
            duration.addListener(new dj6(ej6Var, b));
            duration.addUpdateListener(new aj6(ej6Var, (byte) 1));
            duration.setInterpolator(q33.f);
            duration.start();
            return;
        }
        this.R = false;
        ej6 ej6Var2 = this.n0.f0;
        if (ej6Var2 != null) {
            int i4 = ej6.J;
            ej6Var2.a();
        }
        boolean P1 = pm.P1();
        if (P1) {
            z4 = this.n0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            z5 = this.n0.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i5 = Build.VERSION.SDK_INT;
            z3 = i5 < 28 || this.n0.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z7 = i5 < 26 || this.n0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            if (this.n0.w) {
                z = P1;
                if (!"888".equals(this.a.getText().toString())) {
                    this.n0.r.clear();
                    if (!z4) {
                        this.n0.r.add("android.permission.READ_PHONE_STATE");
                    }
                    if (!z5) {
                        this.n0.r.add("android.permission.CALL_PHONE");
                    }
                    if (!z3) {
                        this.n0.r.add("android.permission.READ_CALL_LOG");
                    }
                    if (!z7 && i5 >= 26) {
                        this.n0.r.add("android.permission.READ_PHONE_NUMBERS");
                    }
                    if (!this.n0.r.isEmpty()) {
                        SharedPreferences g1 = rd7.g1();
                        if (!g1.getBoolean("firstlogin", true) && !this.n0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.n0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                            try {
                                this.n0.getParentActivity().requestPermissions((String[]) this.n0.r.toArray(new String[0]), 6);
                                return;
                            } catch (Exception e) {
                                xc4.g(e, true);
                                return;
                            }
                        }
                        g1.edit().putBoolean("firstlogin", false).commit();
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.n0.getParentActivity());
                        alertDialog$Builder.j(md6.M0(2131751694, "Continue"), null);
                        int i6 = R.raw.calls_log;
                        if (!z4 && (!z5 || !z3)) {
                            alertDialog$Builder.a.X = md6.M0(2131754227, "AllowReadCallAndLog");
                        } else if (z5 && z3) {
                            alertDialog$Builder.a.X = md6.M0(2131754228, "AllowReadCall");
                            i6 = R.raw.incoming_calls;
                        } else {
                            alertDialog$Builder.a.X = md6.M0(2131754226, "AllowReadCallLog");
                        }
                        int i7 = eve.F5;
                        alertDialog$Builder.l(i6, 46, eve.v0(null, i7, false), null);
                        alertDialog$Builder.m(i7, null);
                        pj6 pj6Var4 = this.n0;
                        pj6Var4.h = pj6Var4.showDialog(alertDialog$Builder.a);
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
            this.n0.P1(md6.M0(2131745599, null), md6.M0(2131752057, "ChooseCountry"));
            this.n0.O1(false, z2);
            return;
        }
        String str3 = "";
        String i8 = x98.i("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
        pj6 pj6Var5 = this.n0;
        if (pj6Var5.J == 0 && (pj6Var5.getParentActivity() instanceof LaunchActivity)) {
            for (int i9 = 0; i9 < 4; i9++) {
                yhf h = yhf.h(i9);
                if (h.o() && PhoneNumberUtils.compare(i8, h.f().phone)) {
                    boolean isTestBackend = ConnectionsManager.getInstance(i9).isTestBackend();
                    pj6 pj6Var6 = this.n0;
                    if (isTestBackend == pj6Var6.I) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(pj6Var6.getParentActivity());
                        alertDialog$Builder2.a.V = md6.M0(R.string.AppName, null);
                        alertDialog$Builder2.a.X = md6.M0(2131754704, "AccountAlreadyLoggedIn");
                        alertDialog$Builder2.j(md6.M0(2131754689, "AccountSwitch"), new ri((Object) this, i9, (byte) 13));
                        alertDialog$Builder2.g(md6.M0(2131747363, "OK"), null);
                        this.n0.showDialog(alertDialog$Builder2.a);
                        this.n0.O1(false, true);
                        return;
                    }
                }
            }
        }
        jpb jpbVar = new jpb();
        jpbVar.allow_flashcall = z && z4 && z5 && z3;
        jpbVar.allow_missed_call = z && z4;
        boolean hasServices = b.b.hasServices();
        jpbVar.allow_firebase = hasServices;
        jpbVar.allow_app_hash = hasServices;
        if (this.n0.r0 || TextUtils.isEmpty(i21.f)) {
            jpbVar.allow_firebase = false;
        }
        ArrayList b4 = s1h.b();
        if (b4 != null) {
            for (int i10 = 0; i10 < b4.size(); i10++) {
                if (((igd) b4.get(i10)).future_auth_token != null) {
                    if (jpbVar.logout_tokens == null) {
                        jpbVar.logout_tokens = new ArrayList<>();
                    }
                    boolean z8 = i21.a;
                    xc4.b("login token to check ".concat(new String(((igd) b4.get(i10)).future_auth_token, StandardCharsets.UTF_8)));
                    jpbVar.logout_tokens.add(((igd) b4.get(i10)).future_auth_token);
                    if (jpbVar.logout_tokens.size() >= 20) {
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
                    int i13 = ngd.a;
                    ngdVar = null;
                } else {
                    ngdVar = new ngd();
                }
                int i14 = i11;
                int i15 = i12;
                ngd ngdVar2 = (ngd) TLObject.TLdeserialize("auth.loggedOut", ngdVar, (InputSerializedData) serializedData, readInt32, true);
                if (ngdVar2 != null) {
                    arrayList.add(ngdVar2);
                }
                i12 = i15 + 1;
                sharedPreferences = sharedPreferences2;
                str3 = str4;
                i11 = i14;
            }
        }
        if (arrayList != null) {
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                ArrayList<byte[]> arrayList2 = jpbVar.logout_tokens;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    jpbVar.logout_tokens = arrayList2;
                }
                arrayList2.add(((ngd) arrayList.get(i16)).future_auth_token);
                if (jpbVar.logout_tokens.size() >= 20) {
                    break;
                }
            }
            SharedPreferences sharedPreferences3 = a.b.getSharedPreferences("saved_tokens", 0);
            ArrayList arrayList3 = new ArrayList();
            sharedPreferences3.edit().clear().apply();
            System.currentTimeMillis();
            for (int i17 = 0; i17 < Math.min(20, arrayList.size()); i17++) {
                arrayList3.add((ngd) arrayList.get(i17));
            }
            if (arrayList3.size() > 0) {
                SharedPreferences.Editor edit = sharedPreferences3.edit();
                edit.putInt("count", arrayList3.size());
                for (int i18 = 0; i18 < arrayList3.size(); i18++) {
                    SerializedData serializedData2 = new SerializedData(((ngd) arrayList3.get(i18)).getObjectSize());
                    ((ngd) arrayList3.get(i18)).serializeToStream(serializedData2);
                    edit.putString("log_out_token_" + i18, Utilities.f(serializedData2.toByteArray()));
                }
                edit.apply();
            }
        }
        if (jpbVar.logout_tokens != null) {
            jpbVar.flags |= 64;
        }
        SharedPreferences sharedPreferences4 = a.b.getSharedPreferences("mainconfig", 0);
        sharedPreferences4.edit().remove("sms_hash_code").apply();
        if (jpbVar.allow_app_hash) {
            SharedPreferences.Editor edit2 = sharedPreferences4.edit();
            a.t();
            edit2.putString("sms_hash", "O2P2z+/jBpJ").apply();
        } else {
            sharedPreferences4.edit().remove("sms_hash").apply();
        }
        if (jpbVar.allow_flashcall) {
            try {
                HashSet G1 = this.n0.G1();
                if (G1.isEmpty()) {
                    jpbVar.unknown_number = true;
                    if (yhf.c() > 0) {
                        jpbVar.allow_flashcall = false;
                    } else {
                        jpbVar.current_number = false;
                    }
                } else {
                    jpbVar.unknown_number = false;
                    jpbVar.current_number = Collection.-EL.stream(G1).anyMatch(new x06(i8, (byte) 1));
                }
            } catch (Exception e2) {
                jpbVar.unknown_number = true;
                xc4.g(e2, true);
            }
        }
        pj6 pj6Var7 = this.n0;
        if (pj6Var7.J == 2) {
            iyd iydVar = new iyd();
            iydVar.phone_number = i8;
            iydVar.settings = jpbVar;
            b1eVar = iydVar;
        } else {
            i = ((e) pj6Var7).currentAccount;
            ConnectionsManager.getInstance(i).cleanup(false);
            b1e b1eVar2 = new b1e();
            b1eVar2.api_hash = i21.e;
            b1eVar2.api_id = i21.d;
            b1eVar2.phone_number = i8;
            i2 = ((e) this.n0).currentAccount;
            lja n = lja.n(i2);
            if (i8.equals(this.a0) || n.q(i8)) {
                int i19 = -1;
                n41 m = v4.m(-1, a.b, i8);
                if (m.b || (v4cVar = (v4c) m.c) == null) {
                    Context context2 = a.b;
                    v4c v4cVar2 = new v4c();
                    v4cVar2.status = yvc.f;
                    v4cVar2.env = v4.n(context2);
                    v4cVar2.active_subscription_count = 0;
                    v4cVar2.flags |= 16;
                    v4cVar = v4cVar2;
                } else {
                    v4cVar.fresh = true;
                }
                v4cVar.trigger = "login";
                v4cVar.seq = Math.max(System.currentTimeMillis(), n.N + 1);
                v4cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                n.N = v4cVar.seq;
                v4c v4cVar3 = (v4c) m.c;
                if (v4cVar3 != null && (v4cVar3.flags & 2) != 0) {
                    i19 = v4cVar3.matched_subscription_id;
                }
                n.O = i19;
                n.P = i8;
                n.v("login snapshot: ".concat(lja.f(v4cVar)));
                jpbVar.sim_status = v4cVar;
            }
            b1eVar2.settings = jpbVar;
            b1eVar = b1eVar2;
        }
        b1e b1eVar3 = b1eVar;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText()));
        try {
            bundle.putString("ephone", "+" + x98.i(this.a.getText().toString(), false) + " " + x98.i(this.b.getText().toString(), false));
        } catch (Exception e3) {
            xc4.g(e3, true);
            bundle.putString("ephone", "+" + i8);
        }
        bundle.putString("phoneFormated", i8);
        ox2 ox2Var = this.J;
        if (ox2Var != null) {
            bundle.putString("country", ox2Var.c);
        }
        this.Q = true;
        qg2 qg2Var = new qg2((byte) 28, false);
        qg2Var.d = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
        qg2Var.b = this.J;
        qg2Var.c = (List) this.M.get(this.a.getText().toString());
        i3 = ((e) this.n0).currentAccount;
        this.n0.R1(ConnectionsManager.getInstance(i3).sendRequest(b1eVar3, new yo0((Object) this, (Object) bundle, (Object) i8, (Object) qg2Var, (Object) jpbVar, (Object) b1eVar3, (byte) 2), 27), true);
    }

    @Override // mla
    public final void j() {
        p();
        byte b = 0;
        gg2 gg2Var = this.y;
        if (gg2Var != null) {
            gg2Var.c(this.n0.H, false);
        }
        pm.i3(new fj6(this, b), pj6.G0);
    }

    @Override // mla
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

    @Override // mla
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
        pj6 pj6Var = this.n0;
        Activity parentActivity = pj6Var.getParentActivity();
        return (this.g0 || this.Q || pj6Var.a != 0 || parentActivity == null || parentActivity.isFinishing()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.e().b(this, jq7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.e().n(this, jq7.r4);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.N) {
            this.N = false;
            return;
        }
        this.O = true;
        this.a.setText(((ox2) this.K.get(i)).c);
        this.O = false;
    }

    public final void p() {
        boolean z;
        ox2 ox2Var;
        if (this.d0 || this.n0.J != 0) {
            return;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            if (pm.P1()) {
                boolean z2 = this.n0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
                int i = Build.VERSION.SDK_INT;
                boolean z3 = i < 26 || this.n0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
                pj6 pj6Var = this.n0;
                if (pj6Var.x && (!z2 || !z3)) {
                    pj6Var.s.clear();
                    if (!z2) {
                        this.n0.s.add("android.permission.READ_PHONE_STATE");
                    }
                    if (!z3 && i >= 26) {
                        this.n0.s.add("android.permission.READ_PHONE_NUMBERS");
                    }
                    if (this.n0.s.isEmpty()) {
                        return;
                    }
                    this.n0.h0 = true;
                    new hh6((Object) this, (Object) new ArrayList(this.n0.s), (byte) 9).run();
                    return;
                }
                this.d0 = true;
                if (!pj6Var.y && z2 && z3) {
                    this.a.setAlpha(0.0f);
                    this.b.setAlpha(0.0f);
                    String i2 = x98.i(telephonyManager.getLine1Number(), false);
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
                                    ox2Var = null;
                                } else if (list.size() > 1) {
                                    String string = rd7.g1().getString("phone_code_last_matched_" + substring, null);
                                    ox2Var = (ox2) list.get(list.size() - 1);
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
                                            ox2 ox2Var2 = (ox2) obj;
                                            if (Objects.equals(ox2Var2.d, string)) {
                                                ox2Var = ox2Var2;
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    ox2Var = (ox2) list.get(0);
                                }
                                if (ox2Var != null) {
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
                            mj6 mj6Var = this.b;
                            mj6Var.setSelection(mj6Var.length());
                        }
                    }
                    if (this.b.length() <= 0) {
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                        return;
                    }
                    AnimatorSet duration = new AnimatorSet().setDuration(300L);
                    mj6 mj6Var2 = this.a;
                    Property property = View.ALPHA;
                    duration.playTogether(ObjectAnimator.ofFloat(mj6Var2, (Property<mj6, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.b, (Property<mj6, Float>) property, 1.0f));
                    duration.start();
                    this.R = true;
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void q() {
        int i;
        String str = this.V;
        mj6 mj6Var = this.b;
        String replace = mj6Var.getText() != null ? mj6Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.M;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.W != -1) {
                int selectionStart = mj6Var.getSelectionStart();
                int selectionEnd = mj6Var.getSelectionEnd();
                mj6Var.setHintText((String) null);
                mj6Var.setSelection(selectionStart, selectionEnd);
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
            int selectionStart2 = mj6Var.getSelectionStart();
            int selectionEnd2 = mj6Var.getSelectionEnd();
            mj6Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            mj6Var.setSelection(Math.max(0, Math.min(mj6Var.length(), selectionStart2)), Math.max(0, Math.min(mj6Var.length(), selectionEnd2)));
            this.W = i;
        }
    }

    public final void r() {
        y6e y6eVar = new y6e();
        y6eVar.lang_code = md6.D0().B != null ? md6.D0().B.c() : Locale.getDefault().getCountry();
        this.n0.getConnectionsManager().sendRequest(y6eVar, new jj6(this, (byte) 0), 10);
    }

    public final void s() {
        int i;
        int i2;
        int i3;
        pj6 pj6Var = this.n0;
        if (pj6Var.J != 0 || this.e0 || this.g0 || pj6Var.h0) {
            return;
        }
        i = ((e) pj6Var).currentAccount;
        rd7 w1 = rd7.w1(i);
        if (!w1.I3) {
            if (this.f0) {
                return;
            }
            this.f0 = true;
            i2 = ((e) pj6Var).currentAccount;
            jq7.f(i2).a(this, jq7.K2);
            i3 = ((e) pj6Var).currentAccount;
            ConnectionsManager.getInstance(i3).updateDcSettings();
            return;
        }
        this.e0 = true;
        boolean z = i21.j;
        byte b = 0;
        if (!z || !w1.J3) {
            t(false);
            return;
        }
        ik3 ik3Var = new ik3(this, (byte) 27);
        if (!z) {
            ik3Var.a(Collections.EMPTY_LIST);
            return;
        }
        nj4 nj4Var = rj4.a;
        if (nj4Var == null) {
            Object b2 = xi4.c().b(nj4.class);
            b2.getClass();
            nj4Var = (nj4) b2;
            rj4.a = nj4Var;
        }
        xdg.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
        eeg eegVar = new eeg(el2.b(0, 1));
        scg scgVar = ((xdg) nj4Var).a;
        ej0 ej0Var = scg.l;
        Log.i(ej0Var.b, ej0Var.b("Requesting verification support info.", new Object[0]));
        bre b3 = cre.b();
        b3.c = new a94[]{mrg.a};
        b3.a = new epf(eegVar, (byte) 17);
        b3.d = (char) 37303;
        Task e = scgVar.e(0, b3.a());
        e.getClass();
        Task continueWithTask = e.continueWithTask(new tag());
        continueWithTask.getClass();
        continueWithTask.addOnSuccessListener(new mc(b), new oj4(ik3Var)).addOnFailureListener(new mc(b), new oj4(ik3Var));
    }

    public final void t(final boolean z) {
        boolean z2;
        final int i;
        r87 r87Var;
        pj6 pj6Var = this.n0;
        if (pj6Var.J != 0 || Build.VERSION.SDK_INT < 28 || !(z2 = i21.i) || this.l0) {
            return;
        }
        if (z || !this.k0) {
            this.l0 = true;
            this.k0 = true;
            final Context context = getContext();
            i = ((e) pj6Var).currentAccount;
            byte b = 0;
            final ij6 ij6Var = new ij6(this, b);
            if (z2) {
                context.getClass();
                final m13 m13Var = new m13(context);
                final boolean[] zArr = new boolean[1];
                final Runnable[] runnableArr = new Runnable[1];
                u0e u0eVar = new u0e();
                u0eVar.api_id = i21.d;
                u0eVar.api_hash = i21.e;
                runnableArr[0] = new ss2(i, ConnectionsManager.getInstance(i).sendRequestTyped(u0eVar, new mc(b), new qjf() { // from class: x28
                    @Override // qjf
                    public final void a(Object obj, Object obj2) {
                        up.y(zArr, ij6Var, z, m13Var, context, i, runnableArr, (ogd) obj, (bvb) obj2);
                    }
                }, 8), (byte) 6);
                r87Var = new r87(zArr, runnableArr, (byte) 2);
            } else {
                r87Var = null;
            }
            this.m0 = r87Var;
        }
    }

    public final void u(String str, ox2 ox2Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = md6.E0(ox2Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new nx2((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) ox2Var.a);
        setCountryButtonText(lw3.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.V = str;
        this.W = -1;
        q();
    }

    @Override // mla
    public final void updateColors() {
        this.c.setTextColor(eve.v0(null, eve.A6, false));
        int v0 = eve.v0(null, eve.x6, false);
        x76 x76Var = this.n;
        x76Var.setTextColor(v0);
        x76Var.setLinkTextColor(eve.v0(null, eve.Rc, false));
        int i = 0;
        while (true) {
            bue bueVar = this.d;
            if (i >= bueVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) bueVar.getChildAt(i);
            textView.setTextColor(eve.v0(null, eve.A6, false));
            textView.setHintTextColor(eve.v0(null, eve.B6, false));
            i++;
        }
        int i2 = eve.B6;
        int v02 = eve.v0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        pj6.B1(imageView, v02, i3, mode);
        this.w = v02;
        int themedColor = this.n0.getThemedColor(eve.c6);
        pj6.C1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = eve.A6;
        this.h.setTextColor(eve.v0(null, i4, false));
        int v03 = eve.v0(null, i4, false);
        mj6 mj6Var = this.a;
        mj6Var.setTextColor(v03);
        int i5 = eve.f6;
        mj6Var.setCursorColor(eve.v0(null, i5, false));
        this.r.setBackgroundColor(eve.v0(null, eve.e6, false));
        int v04 = eve.v0(null, i4, false);
        mj6 mj6Var2 = this.b;
        mj6Var2.setTextColor(v04);
        mj6Var2.setHintTextColor(eve.v0(null, i2, false));
        mj6Var2.setCursorColor(eve.v0(null, i5, false));
        gg2 gg2Var = this.y;
        if (gg2Var != null) {
            int i6 = eve.S6;
            int i7 = eve.Q6;
            int i8 = eve.R6;
            CheckBoxSquare checkBoxSquare = gg2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            gg2Var.g();
        }
        gg2 gg2Var2 = this.H;
        if (gg2Var2 != null) {
            int i9 = eve.S6;
            int i10 = eve.Q6;
            int i11 = eve.R6;
            CheckBoxSquare checkBoxSquare2 = gg2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            gg2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    public final void v() {
        pj6 pj6Var = this.n0;
        Activity parentActivity = pj6Var.getParentActivity();
        if (parentActivity == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        String M0 = md6.M0(2131744832, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        String str = this.c0;
        if (str == null) {
            str = "";
        }
        bfVar.X = pm.X2(md6.a0(null, null, 2131744813, str));
        alertDialog$Builder.j(md6.M0(2131744815, null), new kg(parentActivity, (byte) 2));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        pj6Var.showDialog(bfVar);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
