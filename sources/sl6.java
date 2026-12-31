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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sl6 extends iqa implements AdapterView.OnItemSelectedListener, ss7 {
    public static final /* synthetic */ int o0 = 0;
    public final bh2 H;
    public byte I;
    public oy2 J;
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
    public final ql6 a;
    public String a0;
    public final ql6 b;
    public boolean b0;
    public final TextView c;
    public String c0;
    public final xte d;
    public boolean d0;
    public final m08 e;
    public boolean e0;
    public final m08 f;
    public boolean f0;
    public boolean g0;
    public final TextView h;
    public CancellationTokenSource h0;
    public bf i0;
    public bf j0;
    public boolean k0;
    public boolean l0;
    public fb7 m0;
    public final aa6 n;
    public final /* synthetic */ tl6 n0;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final bh2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl6(tl6 tl6Var, Context context) {
        super(context);
        int i;
        this.n0 = tl6Var;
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
        os2.t(textView, 1, 18.0f);
        final byte b3 = 2;
        textView.setText(rf6.M0(tl6Var.J == 2 ? 2131752481 : 2131742115, null));
        textView.setGravity(17);
        textView.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView, g2i.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        textView.setOnClickListener(new kx5(this, context, (byte) 12));
        aa6 aa6Var = new aa6(context, null);
        this.n = aa6Var;
        aa6Var.setText(rf6.M0(tl6Var.J == 2 ? 2131752482 : 2131744325, null));
        aa6Var.setTextSize(1, 14.0f);
        aa6Var.setGravity(17);
        aa6Var.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(aa6Var, g2i.t(-1, -2, 1, 32, 8, 32, 0));
        xte xteVar = new xte(context);
        this.d = xteVar;
        xteVar.setFactory(new dm3(context, b2));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
        loadAnimation.setInterpolator(dv3.e);
        xteVar.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(R.drawable.msg_inputarrow);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView(xteVar, g2i.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, g2i.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        m08 m08Var = new m08(context, null);
        this.e = m08Var;
        m08Var.setText(rf6.M0(2131751677, null));
        m08Var.addView(linearLayout, g2i.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        m08Var.setForceUseCenter(true);
        m08Var.setFocusable(true);
        m08Var.setContentDescription(rf6.M0(2131751677, null));
        m08Var.setOnFocusChangeListener(new au0(this, (byte) 13));
        addView(m08Var, g2i.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        m08Var.setOnClickListener(new View.OnClickListener(this) { // from class: ll6
            public final /* synthetic */ sl6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j41 j41Var;
                String str;
                int i2;
                int i3;
                byte b4 = b3;
                sl6 sl6Var = this.b;
                switch (b4) {
                    case 0:
                        tl6 tl6Var2 = sl6Var.n0;
                        if (tl6Var2.getParentActivity() != null) {
                            boolean z = !tl6Var2.H;
                            tl6Var2.H = z;
                            ((bh2) view).c(z, true);
                            boolean z2 = tl6Var2.H;
                            ju5 ju5Var = tl6Var2.d0;
                            if (z2) {
                                j41Var = new j41(ju5Var, null);
                                str = "SyncContactsOn";
                                i2 = 2131743703;
                                i3 = R.raw.contacts_sync_on;
                            } else {
                                j41Var = new j41(ju5Var, null);
                                str = "SyncContactsOff";
                                i2 = 2131743704;
                                i3 = R.raw.contacts_sync_off;
                            }
                            os2.v(str, i2, j41Var, i3, 36);
                            break;
                        }
                        break;
                    case 1:
                        tl6 tl6Var3 = sl6Var.n0;
                        if (tl6Var3.getParentActivity() != null) {
                            boolean z3 = !tl6Var3.I;
                            tl6Var3.I = z3;
                            ((bh2) view).c(z3, true);
                            if (tl6Var3.getConnectionsManager().isTestBackend() != tl6Var3.I) {
                                tl6Var3.getConnectionsManager().switchBackend(false);
                                gg7 messagesController = tl6Var3.getMessagesController();
                                messagesController.getConnectionsManager().sendRequest(new r6e(), new ja7(messagesController, (byte) 0), 10);
                            }
                            sl6Var.r();
                            break;
                        }
                        break;
                    default:
                        sy2 sy2Var = new sy2(sl6Var.K, true);
                        sy2Var.r = new ol6(sl6Var);
                        sl6Var.n0.presentFragment(sy2Var);
                        break;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        m08 m08Var2 = new m08(context, null);
        this.f = m08Var2;
        m08Var2.addView(linearLayout2, g2i.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        m08Var2.setText(rf6.M0(2131746822, null));
        addView(m08Var2, g2i.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, g2i.o(-2, -2));
        ql6 ql6Var = new ql6(this, context, b);
        this.a = ql6Var;
        ql6Var.setInputType(3);
        ql6Var.setCursorSize(pm.M(20.0f));
        ql6Var.setCursorWidth(1.5f);
        ql6Var.setPadding(pm.M(10.0f), 0, 0, 0);
        ql6Var.setTextSize(1, 16.0f);
        ql6Var.setMaxLines(1);
        ql6Var.setGravity(19);
        ql6Var.setImeOptions(268435461);
        ql6Var.setBackground(null);
        ql6Var.setShowSoftInputOnFocus(pm.E1());
        ql6Var.setContentDescription(rf6.M0(2131748346, null));
        linearLayout2.addView(ql6Var, g2i.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        ql6Var.addTextChangedListener(new ez4(this, (byte) 11));
        ql6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: kl6
            public final /* synthetic */ sl6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b4 = b2;
                sl6 sl6Var = this.b;
                switch (b4) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        il6 il6Var = sl6Var.n0.f0;
                        if (il6Var != null) {
                            il6Var.h.callOnClick();
                        } else {
                            sl6Var.h(null);
                        }
                        return true;
                    default:
                        ql6 ql6Var2 = sl6Var.b;
                        if (i2 != 5) {
                            return false;
                        }
                        ql6Var2.requestFocus();
                        ql6Var2.setSelection(ql6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = g2i.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, pm.M(0.5f));
        linearLayout2.addView(view, k);
        ql6 ql6Var2 = new ql6(this, context, b2);
        this.b = ql6Var2;
        ql6Var2.setInputType(3);
        ql6Var2.setPadding(0, 0, 0, 0);
        ql6Var2.setCursorSize(pm.M(20.0f));
        ql6Var2.setCursorWidth(1.5f);
        ql6Var2.setTextSize(1, 16.0f);
        ql6Var2.setMaxLines(1);
        ql6Var2.setGravity(19);
        ql6Var2.setImeOptions(268435461);
        ql6Var2.setBackground(null);
        ql6Var2.setShowSoftInputOnFocus(pm.E1());
        ql6Var2.setContentDescription(rf6.M0(2131746822, null));
        linearLayout2.addView(ql6Var2, g2i.c(36.0f, -1));
        ql6Var2.addTextChangedListener(new hk2(this, b2));
        ql6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: kl6
            public final /* synthetic */ sl6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b4 = b;
                sl6 sl6Var = this.b;
                switch (b4) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        il6 il6Var = sl6Var.n0.f0;
                        if (il6Var != null) {
                            il6Var.h.callOnClick();
                        } else {
                            sl6Var.h(null);
                        }
                        return true;
                    default:
                        ql6 ql6Var22 = sl6Var.b;
                        if (i2 != 5) {
                            return false;
                        }
                        ql6Var22.requestFocus();
                        ql6Var22.setSelection(ql6Var22.length());
                        return true;
                }
            }
        });
        if (tl6Var.y && tl6Var.J == 0) {
            bh2 bh2Var = new bh2(context, 2);
            this.y = bh2Var;
            bh2Var.e(rf6.M0(2131743711, "SyncContacts"), "", tl6Var.H, false, false);
            addView(bh2Var, g2i.t(-2, -1, 51, 16, 0, 16 + ((rf6.a0 && pm.Q1()) ? 56 : 0), 0));
            bh2Var.setOnClickListener(new View.OnClickListener(this) { // from class: ll6
                public final /* synthetic */ sl6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    j41 j41Var;
                    String str;
                    int i2;
                    int i3;
                    byte b4 = b;
                    sl6 sl6Var = this.b;
                    switch (b4) {
                        case 0:
                            tl6 tl6Var2 = sl6Var.n0;
                            if (tl6Var2.getParentActivity() != null) {
                                boolean z = !tl6Var2.H;
                                tl6Var2.H = z;
                                ((bh2) view2).c(z, true);
                                boolean z2 = tl6Var2.H;
                                ju5 ju5Var = tl6Var2.d0;
                                if (z2) {
                                    j41Var = new j41(ju5Var, null);
                                    str = "SyncContactsOn";
                                    i2 = 2131743703;
                                    i3 = R.raw.contacts_sync_on;
                                } else {
                                    j41Var = new j41(ju5Var, null);
                                    str = "SyncContactsOff";
                                    i2 = 2131743704;
                                    i3 = R.raw.contacts_sync_off;
                                }
                                os2.v(str, i2, j41Var, i3, 36);
                                break;
                            }
                            break;
                        case 1:
                            tl6 tl6Var3 = sl6Var.n0;
                            if (tl6Var3.getParentActivity() != null) {
                                boolean z3 = !tl6Var3.I;
                                tl6Var3.I = z3;
                                ((bh2) view2).c(z3, true);
                                if (tl6Var3.getConnectionsManager().isTestBackend() != tl6Var3.I) {
                                    tl6Var3.getConnectionsManager().switchBackend(false);
                                    gg7 messagesController = tl6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new r6e(), new ja7(messagesController, (byte) 0), 10);
                                }
                                sl6Var.r();
                                break;
                            }
                            break;
                        default:
                            sy2 sy2Var = new sy2(sl6Var.K, true);
                            sy2Var.r = new ol6(sl6Var);
                            sl6Var.n0.presentFragment(sy2Var);
                            break;
                    }
                }
            });
            i = 48;
        } else {
            i = 72;
        }
        boolean z = n21.a;
        if (tl6Var.J == 0) {
            bh2 bh2Var2 = new bh2(context, 2);
            this.H = bh2Var2;
            String M0 = rf6.M0(2131751529, null);
            boolean isTestBackend = tl6Var.getConnectionsManager().isTestBackend();
            tl6Var.I = isTestBackend;
            bh2Var2.e(M0, "", isTestBackend, false, false);
            addView(bh2Var2, g2i.t(-2, -1, 51, 16, 0, 16 + ((rf6.a0 && pm.Q1()) ? 56 : 0), 0));
            i -= 24;
            bh2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ll6
                public final /* synthetic */ sl6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    j41 j41Var;
                    String str;
                    int i2;
                    int i3;
                    byte b4 = b2;
                    sl6 sl6Var = this.b;
                    switch (b4) {
                        case 0:
                            tl6 tl6Var2 = sl6Var.n0;
                            if (tl6Var2.getParentActivity() != null) {
                                boolean z2 = !tl6Var2.H;
                                tl6Var2.H = z2;
                                ((bh2) view2).c(z2, true);
                                boolean z22 = tl6Var2.H;
                                ju5 ju5Var = tl6Var2.d0;
                                if (z22) {
                                    j41Var = new j41(ju5Var, null);
                                    str = "SyncContactsOn";
                                    i2 = 2131743703;
                                    i3 = R.raw.contacts_sync_on;
                                } else {
                                    j41Var = new j41(ju5Var, null);
                                    str = "SyncContactsOff";
                                    i2 = 2131743704;
                                    i3 = R.raw.contacts_sync_off;
                                }
                                os2.v(str, i2, j41Var, i3, 36);
                                break;
                            }
                            break;
                        case 1:
                            tl6 tl6Var3 = sl6Var.n0;
                            if (tl6Var3.getParentActivity() != null) {
                                boolean z3 = !tl6Var3.I;
                                tl6Var3.I = z3;
                                ((bh2) view2).c(z3, true);
                                if (tl6Var3.getConnectionsManager().isTestBackend() != tl6Var3.I) {
                                    tl6Var3.getConnectionsManager().switchBackend(false);
                                    gg7 messagesController = tl6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new r6e(), new ja7(messagesController, (byte) 0), 10);
                                }
                                sl6Var.r();
                                break;
                            }
                            break;
                        default:
                            sy2 sy2Var = new sy2(sl6Var.K, true);
                            sy2Var.r = new ol6(sl6Var);
                            sl6Var.n0.presentFragment(sy2Var);
                            break;
                    }
                }
            });
        }
        if (i > 0 && !pm.Q1()) {
            View space = new Space(context);
            space.setMinimumHeight(pm.M(i));
            addView(space, g2i.o(-2, -2));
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
                oy2 oy2Var = new oy2();
                oy2Var.a = split[2];
                String str = split[0];
                oy2Var.c = str;
                oy2Var.d = split[1];
                if (!TextUtils.equals(str, "FT")) {
                    String i0 = rf6.i0(2131750439, oy2Var.d);
                    if (!TextUtils.isEmpty(i0) && !TextUtils.equals(oy2Var.d, i0)) {
                        oy2Var.b = oy2Var.a;
                        oy2Var.a = i0;
                    }
                }
                this.K.add(0, oy2Var);
                List list = (List) this.L.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.L;
                    String str2 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str2, arrayList);
                    list = arrayList;
                }
                list.add(oy2Var);
                if (split.length > 3) {
                    this.M.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        Collections.sort(this.K, Comparator$-CC.comparing(new q10((byte) 10)));
        try {
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        ConnectionsManager.getInstance(tl6Var.getAccountInstance().a).sendRequest(new ewd((byte) 25), new sy3(this, hashMap, (byte) 23), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.I = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            ql6 ql6Var3 = this.b;
            ql6Var3.setSelection(ql6Var3.length());
        } else {
            this.a.requestFocus();
        }
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCountryButtonText(CharSequence charSequence) {
        Animation loadAnimation = AnimationUtils.loadAnimation(a.b, (this.d.getCurrentView().getText() == null || charSequence != null) ? R.anim.text_out : R.anim.text_out_down);
        loadAnimation.setInterpolator(dv3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        this.d.a(charSequence, ((TextUtils.isEmpty(charSequence) && TextUtils.isEmpty(text)) || Objects.equals(text, charSequence)) ? false : true, false);
        m08 m08Var = this.e;
        float f = charSequence != null ? 1.0f : 0.0f;
        m08Var.b(f, f, true);
    }

    @Override // iqa
    public final boolean a() {
        return true;
    }

    @Override // iqa
    public final void d() {
        this.Q = false;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        if (i == ws7.r4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = ws7.K2;
        if (i == i5) {
            tl6 tl6Var = this.n0;
            i3 = ((e) tl6Var).currentAccount;
            if (i2 == i3 && this.f0) {
                this.f0 = false;
                i4 = ((e) tl6Var).currentAccount;
                ws7.f(i4).n(this, i5);
                if (o()) {
                    s();
                }
            }
        }
    }

    @Override // iqa
    public final void f() {
        int i;
        fb7 fb7Var = this.m0;
        if (fb7Var != null) {
            fb7Var.run();
            this.m0 = null;
        }
        this.g0 = true;
        if (this.f0) {
            this.f0 = false;
            i = ((e) this.n0).currentAccount;
            ws7.f(i).n(this, ws7.K2);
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

    @Override // iqa
    public String getHeaderName() {
        return rf6.M0(2131742105, "YourPhone");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // iqa
    public final void h(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ArrayList arrayList;
        kgd kgdVar;
        int i;
        int i2;
        l6c l6cVar;
        w0e w0eVar;
        int i3;
        if (this.n0.getParentActivity() == null || this.Q || this.n0.x0) {
            return;
        }
        TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        boolean z6 = n21.a;
        qe4.b("sim status = " + telephonyManager.getSimState());
        byte b = 0;
        if (this.a.length() == 0 || this.b.length() == 0) {
            tl6.U1(this.f, false);
            return;
        }
        String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
        byte b2 = 1;
        if (!this.R) {
            Point point = pm.q;
            if (point.x > point.y && !this.n0.H1() && this.n0.W.J() > pm.M(20.0f)) {
                tl6 tl6Var = this.n0;
                tl6Var.X = new jl6(this, b2);
                pm.x1(tl6Var.fragmentView);
                return;
            }
            tl6 tl6Var2 = this.n0;
            Context context = this.n0.fragmentView.getContext();
            tl6 tl6Var3 = this.n0;
            tl6Var2.f0 = new il6(context, (ViewGroup) tl6Var3.fragmentView, tl6Var3.R, str2, new b93(this));
            il6 il6Var = this.n0.f0;
            il6Var.getClass();
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
            duration.addListener(new hl6(il6Var, b));
            duration.addUpdateListener(new el6(il6Var, (byte) 1));
            duration.setInterpolator(t43.f);
            duration.start();
            return;
        }
        this.R = false;
        il6 il6Var2 = this.n0.f0;
        if (il6Var2 != null) {
            int i4 = il6.J;
            il6Var2.a();
        }
        boolean P1 = pm.P1();
        if (P1) {
            z3 = this.n0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            z4 = this.n0.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i5 = Build.VERSION.SDK_INT;
            z5 = i5 < 28 || this.n0.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z7 = i5 < 26 || this.n0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            if (this.n0.w) {
                z = P1;
                if (!"888".equals(this.a.getText().toString())) {
                    this.n0.r.clear();
                    if (!z3) {
                        this.n0.r.add("android.permission.READ_PHONE_STATE");
                    }
                    if (!z4) {
                        this.n0.r.add("android.permission.CALL_PHONE");
                    }
                    if (!z5) {
                        this.n0.r.add("android.permission.READ_CALL_LOG");
                    }
                    if (!z7 && i5 >= 26) {
                        this.n0.r.add("android.permission.READ_PHONE_NUMBERS");
                    }
                    if (!this.n0.r.isEmpty()) {
                        SharedPreferences g1 = gg7.g1();
                        if (!g1.getBoolean("firstlogin", true) && !this.n0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.n0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                            try {
                                this.n0.getParentActivity().requestPermissions((String[]) this.n0.r.toArray(new String[0]), 6);
                                return;
                            } catch (Exception e) {
                                qe4.g(e, true);
                                return;
                            }
                        }
                        g1.edit().putBoolean("firstlogin", false).commit();
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.n0.getParentActivity());
                        alertDialog$Builder.j(rf6.M0(2131751694, "Continue"), null);
                        int i6 = R.raw.calls_log;
                        if (!z3 && (!z4 || !z5)) {
                            alertDialog$Builder.a.X = rf6.M0(2131754227, "AllowReadCallAndLog");
                        } else if (z4 && z5) {
                            alertDialog$Builder.a.X = rf6.M0(2131754228, "AllowReadCall");
                            i6 = R.raw.incoming_calls;
                        } else {
                            alertDialog$Builder.a.X = rf6.M0(2131754226, "AllowReadCallLog");
                        }
                        int i7 = ave.F5;
                        alertDialog$Builder.l(i6, 46, ave.v0(null, i7, false), null);
                        alertDialog$Builder.m(i7, null);
                        tl6 tl6Var4 = this.n0;
                        tl6Var4.h = tl6Var4.showDialog(alertDialog$Builder.a);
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
            this.n0.P1(rf6.M0(2131745599, null), rf6.M0(2131752057, "ChooseCountry"));
            this.n0.O1(false, z2);
            return;
        }
        String str3 = "";
        String i8 = oc8.i("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
        tl6 tl6Var5 = this.n0;
        if (tl6Var5.J == 0 && (tl6Var5.getParentActivity() instanceof LaunchActivity)) {
            for (int i9 = 0; i9 < 4; i9++) {
                zhf h = zhf.h(i9);
                if (h.o() && PhoneNumberUtils.compare(i8, h.f().phone)) {
                    boolean isTestBackend = ConnectionsManager.getInstance(i9).isTestBackend();
                    tl6 tl6Var6 = this.n0;
                    if (isTestBackend == tl6Var6.I) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tl6Var6.getParentActivity());
                        alertDialog$Builder2.a.V = rf6.M0(R.string.AppName, null);
                        alertDialog$Builder2.a.X = rf6.M0(2131754704, "AccountAlreadyLoggedIn");
                        alertDialog$Builder2.j(rf6.M0(2131754689, "AccountSwitch"), new qi((Object) this, i9, (byte) 13));
                        alertDialog$Builder2.g(rf6.M0(2131747363, "OK"), null);
                        this.n0.showDialog(alertDialog$Builder2.a);
                        this.n0.O1(false, true);
                        return;
                    }
                }
            }
        }
        dub dubVar = new dub();
        dubVar.allow_flashcall = z && z3 && z4 && z5;
        dubVar.allow_missed_call = z && z3;
        boolean hasServices = b.b.hasServices();
        dubVar.allow_firebase = hasServices;
        dubVar.allow_app_hash = hasServices;
        if (this.n0.r0 || TextUtils.isEmpty(n21.f)) {
            dubVar.allow_firebase = false;
        }
        ArrayList b3 = z1h.b();
        if (b3 != null) {
            for (int i10 = 0; i10 < b3.size(); i10++) {
                if (((fgd) b3.get(i10)).future_auth_token != null) {
                    if (dubVar.logout_tokens == null) {
                        dubVar.logout_tokens = new ArrayList<>();
                    }
                    boolean z8 = n21.a;
                    qe4.b("login token to check ".concat(new String(((fgd) b3.get(i10)).future_auth_token, StandardCharsets.UTF_8)));
                    dubVar.logout_tokens.add(((fgd) b3.get(i10)).future_auth_token);
                    if (dubVar.logout_tokens.size() >= 20) {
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
                    int i13 = kgd.a;
                    kgdVar = null;
                } else {
                    kgdVar = new kgd();
                }
                int i14 = i12;
                int i15 = i11;
                kgd kgdVar2 = (kgd) TLObject.TLdeserialize("auth.loggedOut", kgdVar, (InputSerializedData) serializedData, readInt32, true);
                if (kgdVar2 != null) {
                    arrayList.add(kgdVar2);
                }
                i12 = i14 + 1;
                sharedPreferences = sharedPreferences2;
                str3 = str4;
                i11 = i15;
            }
        }
        if (arrayList != null) {
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                ArrayList<byte[]> arrayList2 = dubVar.logout_tokens;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    dubVar.logout_tokens = arrayList2;
                }
                arrayList2.add(((kgd) arrayList.get(i16)).future_auth_token);
                if (dubVar.logout_tokens.size() >= 20) {
                    break;
                }
            }
            SharedPreferences sharedPreferences3 = a.b.getSharedPreferences("saved_tokens", 0);
            ArrayList arrayList3 = new ArrayList();
            sharedPreferences3.edit().clear().apply();
            System.currentTimeMillis();
            for (int i17 = 0; i17 < Math.min(20, arrayList.size()); i17++) {
                arrayList3.add((kgd) arrayList.get(i17));
            }
            if (arrayList3.size() > 0) {
                SharedPreferences.Editor edit = sharedPreferences3.edit();
                edit.putInt("count", arrayList3.size());
                for (int i18 = 0; i18 < arrayList3.size(); i18++) {
                    SerializedData serializedData2 = new SerializedData(((kgd) arrayList3.get(i18)).getObjectSize());
                    ((kgd) arrayList3.get(i18)).serializeToStream(serializedData2);
                    edit.putString("log_out_token_" + i18, Utilities.f(serializedData2.toByteArray()));
                }
                edit.apply();
            }
        }
        if (dubVar.logout_tokens != null) {
            dubVar.flags |= 64;
        }
        SharedPreferences sharedPreferences4 = a.b.getSharedPreferences("mainconfig", 0);
        sharedPreferences4.edit().remove("sms_hash_code").apply();
        if (dubVar.allow_app_hash) {
            SharedPreferences.Editor edit2 = sharedPreferences4.edit();
            a.t();
            edit2.putString("sms_hash", "O2P2z+/jBpJ").apply();
        } else {
            sharedPreferences4.edit().remove("sms_hash").apply();
        }
        if (dubVar.allow_flashcall) {
            try {
                HashSet G1 = this.n0.G1();
                if (G1.isEmpty()) {
                    dubVar.unknown_number = true;
                    if (zhf.c() > 0) {
                        dubVar.allow_flashcall = false;
                    } else {
                        dubVar.current_number = false;
                    }
                } else {
                    dubVar.unknown_number = false;
                    dubVar.current_number = Collection.-EL.stream(G1).anyMatch(new a36(i8, (byte) 1));
                }
            } catch (Exception e2) {
                dubVar.unknown_number = true;
                qe4.g(e2, true);
            }
        }
        tl6 tl6Var7 = this.n0;
        if (tl6Var7.J == 2) {
            dyd dydVar = new dyd();
            dydVar.phone_number = i8;
            dydVar.settings = dubVar;
            w0eVar = dydVar;
        } else {
            i = ((e) tl6Var7).currentAccount;
            ConnectionsManager.getInstance(i).cleanup(false);
            w0e w0eVar2 = new w0e();
            w0eVar2.api_hash = n21.e;
            w0eVar2.api_id = n21.d;
            w0eVar2.phone_number = i8;
            i2 = ((e) this.n0).currentAccount;
            hoa n = hoa.n(i2);
            if (i8.equals(this.a0) || n.q(i8)) {
                int i19 = -1;
                t41 m = v4.m(-1, a.b, i8);
                if (m.b || (l6cVar = (l6c) m.c) == null) {
                    Context context2 = a.b;
                    l6c l6cVar2 = new l6c();
                    l6cVar2.status = bwc.f;
                    l6cVar2.env = v4.n(context2);
                    l6cVar2.active_subscription_count = 0;
                    l6cVar2.flags |= 16;
                    l6cVar = l6cVar2;
                } else {
                    l6cVar.fresh = true;
                }
                l6cVar.trigger = "login";
                l6cVar.seq = Math.max(System.currentTimeMillis(), n.N + 1);
                l6cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                n.N = l6cVar.seq;
                l6c l6cVar3 = (l6c) m.c;
                if (l6cVar3 != null && (l6cVar3.flags & 2) != 0) {
                    i19 = l6cVar3.matched_subscription_id;
                }
                n.O = i19;
                n.P = i8;
                n.v("login snapshot: ".concat(hoa.f(l6cVar)));
                dubVar.sim_status = l6cVar;
            }
            w0eVar2.settings = dubVar;
            w0eVar = w0eVar2;
        }
        w0e w0eVar3 = w0eVar;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText()));
        try {
            bundle.putString("ephone", "+" + oc8.i(this.a.getText().toString(), false) + " " + oc8.i(this.b.getText().toString(), false));
        } catch (Exception e3) {
            qe4.g(e3, true);
            bundle.putString("ephone", "+" + i8);
        }
        bundle.putString("phoneFormated", i8);
        oy2 oy2Var = this.J;
        if (oy2Var != null) {
            bundle.putString("country", oy2Var.c);
        }
        this.Q = true;
        oh2 oh2Var = new oh2((byte) 27, false);
        oh2Var.d = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
        oh2Var.b = this.J;
        oh2Var.c = (List) this.M.get(this.a.getText().toString());
        i3 = ((e) this.n0).currentAccount;
        this.n0.R1(ConnectionsManager.getInstance(i3).sendRequest(w0eVar3, new bp0((Object) this, (Object) bundle, (Object) i8, (Object) oh2Var, (Object) dubVar, (Object) w0eVar3, (byte) 2), 27), true);
    }

    @Override // iqa
    public final void j() {
        p();
        byte b = 0;
        bh2 bh2Var = this.y;
        if (bh2Var != null) {
            bh2Var.c(this.n0.H, false);
        }
        pm.i3(new jl6(this, b), tl6.G0);
    }

    @Override // iqa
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

    @Override // iqa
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
        tl6 tl6Var = this.n0;
        Activity parentActivity = tl6Var.getParentActivity();
        return (this.g0 || this.Q || tl6Var.a != 0 || parentActivity == null || parentActivity.isFinishing()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.e().b(this, ws7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.e().n(this, ws7.r4);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.N) {
            this.N = false;
            return;
        }
        this.O = true;
        this.a.setText(((oy2) this.K.get(i)).c);
        this.O = false;
    }

    public final void p() {
        boolean z;
        oy2 oy2Var;
        if (this.d0 || this.n0.J != 0) {
            return;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            if (pm.P1()) {
                boolean z2 = this.n0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
                int i = Build.VERSION.SDK_INT;
                boolean z3 = i < 26 || this.n0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
                tl6 tl6Var = this.n0;
                if (tl6Var.x && (!z2 || !z3)) {
                    tl6Var.s.clear();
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
                    new mj6((Object) this, (Object) new ArrayList(this.n0.s), (byte) 9).run();
                    return;
                }
                this.d0 = true;
                if (!tl6Var.y && z2 && z3) {
                    this.a.setAlpha(0.0f);
                    this.b.setAlpha(0.0f);
                    String i2 = oc8.i(telephonyManager.getLine1Number(), false);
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
                                    oy2Var = null;
                                } else if (list.size() > 1) {
                                    String string = gg7.g1().getString("phone_code_last_matched_" + substring, null);
                                    oy2Var = (oy2) list.get(list.size() - 1);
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
                                            oy2 oy2Var2 = (oy2) obj;
                                            if (Objects.equals(oy2Var2.d, string)) {
                                                oy2Var = oy2Var2;
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    oy2Var = (oy2) list.get(0);
                                }
                                if (oy2Var != null) {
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
                            ql6 ql6Var = this.b;
                            ql6Var.setSelection(ql6Var.length());
                        }
                    }
                    if (this.b.length() <= 0) {
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                        return;
                    }
                    AnimatorSet duration = new AnimatorSet().setDuration(300L);
                    ql6 ql6Var2 = this.a;
                    Property property = View.ALPHA;
                    duration.playTogether(ObjectAnimator.ofFloat(ql6Var2, (Property<ql6, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.b, (Property<ql6, Float>) property, 1.0f));
                    duration.start();
                    this.R = true;
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void q() {
        int i;
        String str = this.V;
        ql6 ql6Var = this.b;
        String replace = ql6Var.getText() != null ? ql6Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.M;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.W != -1) {
                int selectionStart = ql6Var.getSelectionStart();
                int selectionEnd = ql6Var.getSelectionEnd();
                ql6Var.setHintText((String) null);
                ql6Var.setSelection(selectionStart, selectionEnd);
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
            int selectionStart2 = ql6Var.getSelectionStart();
            int selectionEnd2 = ql6Var.getSelectionEnd();
            ql6Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            ql6Var.setSelection(Math.max(0, Math.min(ql6Var.length(), selectionStart2)), Math.max(0, Math.min(ql6Var.length(), selectionEnd2)));
            this.W = i;
        }
    }

    public final void r() {
        t6e t6eVar = new t6e();
        t6eVar.lang_code = rf6.D0().B != null ? rf6.D0().B.c() : Locale.getDefault().getCountry();
        this.n0.getConnectionsManager().sendRequest(t6eVar, new nl6(this, (byte) 0), 10);
    }

    public final void s() {
        int i;
        int i2;
        int i3;
        tl6 tl6Var = this.n0;
        if (tl6Var.J != 0 || this.e0 || this.g0 || tl6Var.h0) {
            return;
        }
        i = ((e) tl6Var).currentAccount;
        gg7 w1 = gg7.w1(i);
        if (!w1.I3) {
            if (this.f0) {
                return;
            }
            this.f0 = true;
            i2 = ((e) tl6Var).currentAccount;
            ws7.f(i2).a(this, ws7.K2);
            i3 = ((e) tl6Var).currentAccount;
            ConnectionsManager.getInstance(i3).updateDcSettings();
            return;
        }
        this.e0 = true;
        boolean z = n21.j;
        byte b = 0;
        if (!z || !w1.J3) {
            t(false);
            return;
        }
        ol3 ol3Var = new ol3(this, (byte) 27);
        if (!z) {
            ol3Var.a(Collections.EMPTY_LIST);
            return;
        }
        hl4 hl4Var = ll4.a;
        if (hl4Var == null) {
            Object b2 = rk4.c().b(hl4.class);
            b2.getClass();
            hl4Var = (hl4) b2;
            ll4.a = hl4Var;
        }
        beg.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
        ieg iegVar = new ieg(am2.b(0, 1));
        wcg wcgVar = ((beg) hl4Var).a;
        fj0 fj0Var = wcg.l;
        Log.i(fj0Var.b, fj0Var.b("Requesting verification support info.", new Object[0]));
        wqe b3 = xqe.b();
        b3.c = new sa4[]{trg.a};
        b3.a = new gpf(iegVar, (byte) 17);
        b3.d = (char) 37303;
        Task e = wcgVar.e(0, b3.a());
        e.getClass();
        Task continueWithTask = e.continueWithTask(new scg());
        continueWithTask.getClass();
        continueWithTask.addOnSuccessListener(new mc(b), new il4(ol3Var)).addOnFailureListener(new mc(b), new il4(ol3Var));
    }

    public final void t(final boolean z) {
        boolean z2;
        final int i;
        fb7 fb7Var;
        tl6 tl6Var = this.n0;
        if (tl6Var.J != 0 || Build.VERSION.SDK_INT < 28 || !(z2 = n21.i) || this.l0) {
            return;
        }
        if (z || !this.k0) {
            this.l0 = true;
            this.k0 = true;
            final Context context = getContext();
            i = ((e) tl6Var).currentAccount;
            byte b = 0;
            final ml6 ml6Var = new ml6(this, b);
            if (z2) {
                context.getClass();
                final wk0 wk0Var = new wk0(context, (byte) 1);
                final boolean[] zArr = new boolean[1];
                final Runnable[] runnableArr = new Runnable[1];
                p0e p0eVar = new p0e();
                p0eVar.api_id = n21.d;
                p0eVar.api_hash = n21.e;
                runnableArr[0] = new pt2(i, ConnectionsManager.getInstance(i).sendRequestTyped(p0eVar, new mc(b), new rjf() { // from class: n58
                    @Override // rjf
                    public final void a(Object obj, Object obj2) {
                        up.y(zArr, ml6Var, z, wk0Var, context, i, runnableArr, (lgd) obj, (jxb) obj2);
                    }
                }, 8), (byte) 6);
                fb7Var = new fb7(zArr, runnableArr, (byte) 2);
            } else {
                fb7Var = null;
            }
            this.m0 = fb7Var;
        }
    }

    public final void u(String str, oy2 oy2Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = rf6.E0(oy2Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new ny2((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) oy2Var.a);
        setCountryButtonText(wx3.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.V = str;
        this.W = -1;
        q();
    }

    @Override // iqa
    public final void updateColors() {
        this.c.setTextColor(ave.v0(null, ave.A6, false));
        int v0 = ave.v0(null, ave.x6, false);
        aa6 aa6Var = this.n;
        aa6Var.setTextColor(v0);
        aa6Var.setLinkTextColor(ave.v0(null, ave.Rc, false));
        int i = 0;
        while (true) {
            xte xteVar = this.d;
            if (i >= xteVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) xteVar.getChildAt(i);
            textView.setTextColor(ave.v0(null, ave.A6, false));
            textView.setHintTextColor(ave.v0(null, ave.B6, false));
            i++;
        }
        int i2 = ave.B6;
        int v02 = ave.v0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        tl6.B1(imageView, v02, i3, mode);
        this.w = v02;
        int themedColor = this.n0.getThemedColor(ave.c6);
        tl6.C1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = ave.A6;
        this.h.setTextColor(ave.v0(null, i4, false));
        int v03 = ave.v0(null, i4, false);
        ql6 ql6Var = this.a;
        ql6Var.setTextColor(v03);
        int i5 = ave.f6;
        ql6Var.setCursorColor(ave.v0(null, i5, false));
        this.r.setBackgroundColor(ave.v0(null, ave.e6, false));
        int v04 = ave.v0(null, i4, false);
        ql6 ql6Var2 = this.b;
        ql6Var2.setTextColor(v04);
        ql6Var2.setHintTextColor(ave.v0(null, i2, false));
        ql6Var2.setCursorColor(ave.v0(null, i5, false));
        bh2 bh2Var = this.y;
        if (bh2Var != null) {
            int i6 = ave.S6;
            int i7 = ave.Q6;
            int i8 = ave.R6;
            CheckBoxSquare checkBoxSquare = bh2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            bh2Var.g();
        }
        bh2 bh2Var2 = this.H;
        if (bh2Var2 != null) {
            int i9 = ave.S6;
            int i10 = ave.Q6;
            int i11 = ave.R6;
            CheckBoxSquare checkBoxSquare2 = bh2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            bh2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    public final void v() {
        tl6 tl6Var = this.n0;
        Activity parentActivity = tl6Var.getParentActivity();
        if (parentActivity == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        String M0 = rf6.M0(2131744832, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        String str = this.c0;
        if (str == null) {
            str = "";
        }
        bfVar.X = pm.X2(rf6.a0(null, null, 2131744813, str));
        alertDialog$Builder.j(rf6.M0(2131744815, null), new ig(parentActivity, (byte) 2));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        tl6Var.showDialog(bfVar);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
