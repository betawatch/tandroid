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
import org.telegram.tlgen.TLMethod_account_sendChangePhoneCode;
import org.telegram.tlgen.TLMethod_auth_initPasskeyLogin;
import org.telegram.tlgen.TLMethod_auth_sendCode;
import org.telegram.tlgen.TLMethod_help_getAppConfig;
import org.telegram.tlgen.TLMethod_help_getCountriesList;
import org.telegram.tlgen.TLMethod_help_getNearestDc;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class av6 extends p5b implements AdapterView.OnItemSelectedListener, r28 {
    public static final /* synthetic */ int n0 = 0;
    public final hl2 H;
    public byte I;
    public c33 J;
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
    public final yu6 a;
    public String a0;
    public final yu6 b;
    public boolean b0;
    public final TextView c;
    public boolean c0;
    public final a6c d;
    public boolean d0;
    public final da8 e;
    public boolean e0;
    public final da8 f;
    public boolean f0;
    public CancellationTokenSource g0;
    public final TextView h;
    public ef h0;
    public ef i0;
    public boolean j0;
    public boolean k0;
    public bl7 l0;
    public final /* synthetic */ bv6 m0;
    public final tj6 n;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final hl2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av6(bv6 bv6Var, Context context) {
        super(context);
        int i;
        this.m0 = bv6Var;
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
        yw2.t(textView, 1, 18.0f);
        final byte b3 = 2;
        textView.setText(uo6.M0(bv6Var.J == 2 ? 2131752481 : 2131742152, null));
        textView.setGravity(17);
        textView.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView, eff.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        byte b4 = 13;
        textView.setOnClickListener(new o46(this, context, b4));
        tj6 tj6Var = new tj6(context, null);
        this.n = tj6Var;
        tj6Var.setText(uo6.M0(bv6Var.J == 2 ? 2131752482 : 2131744360, null));
        tj6Var.setTextSize(1, 14.0f);
        tj6Var.setGravity(17);
        tj6Var.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(tj6Var, eff.t(-1, -2, 1, 32, 8, 32, 0));
        a6c a6cVar = new a6c(context);
        this.d = a6cVar;
        a6cVar.setFactory(new zq3(context, b2));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
        loadAnimation.setInterpolator(xz3.e);
        a6cVar.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(R.drawable.msg_inputarrow);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView(a6cVar, eff.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, eff.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        da8 da8Var = new da8(context, null);
        this.e = da8Var;
        da8Var.setText(uo6.M0(2131751677, null));
        da8Var.addView(linearLayout, eff.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        da8Var.setForceUseCenter(true);
        da8Var.setFocusable(true);
        da8Var.setContentDescription(uo6.M0(2131751677, null));
        da8Var.setOnFocusChangeListener(new pv0(this, b4));
        addView(da8Var, eff.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        da8Var.setOnClickListener(new View.OnClickListener(this) { // from class: su6
            public final /* synthetic */ av6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b61 b61Var;
                String str;
                int i2;
                int i3;
                byte b5 = b3;
                av6 av6Var = this.b;
                switch (b5) {
                    case 0:
                        bv6 bv6Var2 = av6Var.m0;
                        if (bv6Var2.getParentActivity() != null) {
                            boolean z = !bv6Var2.H;
                            bv6Var2.H = z;
                            ((hl2) view).c(z, true);
                            boolean z2 = bv6Var2.H;
                            ff6 ff6Var = bv6Var2.d0;
                            if (z2) {
                                b61Var = new b61(ff6Var, null);
                                str = "SyncContactsOn";
                                i2 = 2131743739;
                                i3 = R.raw.contacts_sync_on;
                            } else {
                                b61Var = new b61(ff6Var, null);
                                str = "SyncContactsOff";
                                i2 = 2131743740;
                                i3 = R.raw.contacts_sync_off;
                            }
                            yw2.v(str, i2, b61Var, i3, 36);
                            break;
                        }
                        break;
                    case 1:
                        bv6 bv6Var3 = av6Var.m0;
                        if (bv6Var3.getParentActivity() != null) {
                            boolean z3 = !bv6Var3.I;
                            bv6Var3.I = z3;
                            ((hl2) view).c(z3, true);
                            if (bv6Var3.getConnectionsManager().isTestBackend() != bv6Var3.I) {
                                bv6Var3.getConnectionsManager().switchBackend(false);
                                cq7 messagesController = bv6Var3.getMessagesController();
                                messagesController.getConnectionsManager().sendRequest(new TLMethod_help_getAppConfig(), new kk7(messagesController, (byte) 24), 10);
                            }
                            av6Var.r();
                            break;
                        }
                        break;
                    default:
                        g33 g33Var = new g33(av6Var.K, true);
                        g33Var.r = new wu6(av6Var);
                        av6Var.m0.presentFragment(g33Var);
                        break;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        da8 da8Var2 = new da8(context, null);
        this.f = da8Var2;
        da8Var2.addView(linearLayout2, eff.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        da8Var2.setText(uo6.M0(2131746855, null));
        addView(da8Var2, eff.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, eff.o(-2, -2));
        yu6 yu6Var = new yu6(this, context, b);
        this.a = yu6Var;
        yu6Var.setInputType(3);
        yu6Var.setCursorSize(cn.M(20.0f));
        yu6Var.setCursorWidth(1.5f);
        yu6Var.setPadding(cn.M(10.0f), 0, 0, 0);
        yu6Var.setTextSize(1, 16.0f);
        yu6Var.setMaxLines(1);
        yu6Var.setGravity(19);
        yu6Var.setImeOptions(268435461);
        yu6Var.setBackground(null);
        yu6Var.setShowSoftInputOnFocus(cn.E1());
        yu6Var.setContentDescription(uo6.M0(2131748379, null));
        linearLayout2.addView(yu6Var, eff.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        yu6Var.addTextChangedListener(new ms6(this, (byte) 3));
        yu6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ru6
            public final /* synthetic */ av6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b5 = b2;
                av6 av6Var = this.b;
                switch (b5) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        pu6 pu6Var = av6Var.m0.f0;
                        if (pu6Var != null) {
                            pu6Var.h.callOnClick();
                        } else {
                            av6Var.h(null);
                        }
                        return true;
                    default:
                        yu6 yu6Var2 = av6Var.b;
                        if (i2 != 5) {
                            return false;
                        }
                        yu6Var2.requestFocus();
                        yu6Var2.setSelection(yu6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = eff.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, cn.M(0.5f));
        linearLayout2.addView(view, k);
        yu6 yu6Var2 = new yu6(this, context, b2);
        this.b = yu6Var2;
        yu6Var2.setInputType(3);
        yu6Var2.setPadding(0, 0, 0, 0);
        yu6Var2.setCursorSize(cn.M(20.0f));
        yu6Var2.setCursorWidth(1.5f);
        yu6Var2.setTextSize(1, 16.0f);
        yu6Var2.setMaxLines(1);
        yu6Var2.setGravity(19);
        yu6Var2.setImeOptions(268435461);
        yu6Var2.setBackground(null);
        yu6Var2.setShowSoftInputOnFocus(cn.E1());
        yu6Var2.setContentDescription(uo6.M0(2131746855, null));
        linearLayout2.addView(yu6Var2, eff.c(36.0f, -1));
        yu6Var2.addTextChangedListener(new oo2(this, b2));
        yu6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ru6
            public final /* synthetic */ av6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b5 = b;
                av6 av6Var = this.b;
                switch (b5) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        pu6 pu6Var = av6Var.m0.f0;
                        if (pu6Var != null) {
                            pu6Var.h.callOnClick();
                        } else {
                            av6Var.h(null);
                        }
                        return true;
                    default:
                        yu6 yu6Var22 = av6Var.b;
                        if (i2 != 5) {
                            return false;
                        }
                        yu6Var22.requestFocus();
                        yu6Var22.setSelection(yu6Var22.length());
                        return true;
                }
            }
        });
        if (bv6Var.y && bv6Var.J == 0) {
            hl2 hl2Var = new hl2(context, 2);
            this.y = hl2Var;
            hl2Var.e(uo6.M0(2131743747, "SyncContacts"), "", bv6Var.H, false, false);
            addView(hl2Var, eff.t(-2, -1, 51, 16, 0, 16 + ((uo6.a0 && cn.Q1()) ? 56 : 0), 0));
            hl2Var.setOnClickListener(new View.OnClickListener(this) { // from class: su6
                public final /* synthetic */ av6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    b61 b61Var;
                    String str;
                    int i2;
                    int i3;
                    byte b5 = b;
                    av6 av6Var = this.b;
                    switch (b5) {
                        case 0:
                            bv6 bv6Var2 = av6Var.m0;
                            if (bv6Var2.getParentActivity() != null) {
                                boolean z = !bv6Var2.H;
                                bv6Var2.H = z;
                                ((hl2) view2).c(z, true);
                                boolean z2 = bv6Var2.H;
                                ff6 ff6Var = bv6Var2.d0;
                                if (z2) {
                                    b61Var = new b61(ff6Var, null);
                                    str = "SyncContactsOn";
                                    i2 = 2131743739;
                                    i3 = R.raw.contacts_sync_on;
                                } else {
                                    b61Var = new b61(ff6Var, null);
                                    str = "SyncContactsOff";
                                    i2 = 2131743740;
                                    i3 = R.raw.contacts_sync_off;
                                }
                                yw2.v(str, i2, b61Var, i3, 36);
                                break;
                            }
                            break;
                        case 1:
                            bv6 bv6Var3 = av6Var.m0;
                            if (bv6Var3.getParentActivity() != null) {
                                boolean z3 = !bv6Var3.I;
                                bv6Var3.I = z3;
                                ((hl2) view2).c(z3, true);
                                if (bv6Var3.getConnectionsManager().isTestBackend() != bv6Var3.I) {
                                    bv6Var3.getConnectionsManager().switchBackend(false);
                                    cq7 messagesController = bv6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new TLMethod_help_getAppConfig(), new kk7(messagesController, (byte) 24), 10);
                                }
                                av6Var.r();
                                break;
                            }
                            break;
                        default:
                            g33 g33Var = new g33(av6Var.K, true);
                            g33Var.r = new wu6(av6Var);
                            av6Var.m0.presentFragment(g33Var);
                            break;
                    }
                }
            });
            i = 48;
        } else {
            i = 72;
        }
        boolean z = e41.a;
        if (bv6Var.J == 0) {
            hl2 hl2Var2 = new hl2(context, 2);
            this.H = hl2Var2;
            String M0 = uo6.M0(2131751529, null);
            boolean isTestBackend = bv6Var.getConnectionsManager().isTestBackend();
            bv6Var.I = isTestBackend;
            hl2Var2.e(M0, "", isTestBackend, false, false);
            addView(hl2Var2, eff.t(-2, -1, 51, 16, 0, 16 + ((uo6.a0 && cn.Q1()) ? 56 : 0), 0));
            i -= 24;
            hl2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: su6
                public final /* synthetic */ av6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    b61 b61Var;
                    String str;
                    int i2;
                    int i3;
                    byte b5 = b2;
                    av6 av6Var = this.b;
                    switch (b5) {
                        case 0:
                            bv6 bv6Var2 = av6Var.m0;
                            if (bv6Var2.getParentActivity() != null) {
                                boolean z2 = !bv6Var2.H;
                                bv6Var2.H = z2;
                                ((hl2) view2).c(z2, true);
                                boolean z22 = bv6Var2.H;
                                ff6 ff6Var = bv6Var2.d0;
                                if (z22) {
                                    b61Var = new b61(ff6Var, null);
                                    str = "SyncContactsOn";
                                    i2 = 2131743739;
                                    i3 = R.raw.contacts_sync_on;
                                } else {
                                    b61Var = new b61(ff6Var, null);
                                    str = "SyncContactsOff";
                                    i2 = 2131743740;
                                    i3 = R.raw.contacts_sync_off;
                                }
                                yw2.v(str, i2, b61Var, i3, 36);
                                break;
                            }
                            break;
                        case 1:
                            bv6 bv6Var3 = av6Var.m0;
                            if (bv6Var3.getParentActivity() != null) {
                                boolean z3 = !bv6Var3.I;
                                bv6Var3.I = z3;
                                ((hl2) view2).c(z3, true);
                                if (bv6Var3.getConnectionsManager().isTestBackend() != bv6Var3.I) {
                                    bv6Var3.getConnectionsManager().switchBackend(false);
                                    cq7 messagesController = bv6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new TLMethod_help_getAppConfig(), new kk7(messagesController, (byte) 24), 10);
                                }
                                av6Var.r();
                                break;
                            }
                            break;
                        default:
                            g33 g33Var = new g33(av6Var.K, true);
                            g33Var.r = new wu6(av6Var);
                            av6Var.m0.presentFragment(g33Var);
                            break;
                    }
                }
            });
        }
        if (i > 0 && !cn.Q1()) {
            View space = new Space(context);
            space.setMinimumHeight(cn.M(i));
            addView(space, eff.o(-2, -2));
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
                c33 c33Var = new c33();
                c33Var.a = split[2];
                String str = split[0];
                c33Var.c = str;
                c33Var.d = split[1];
                if (!TextUtils.equals(str, "FT")) {
                    String i0 = uo6.i0(2131750439, c33Var.d);
                    if (!TextUtils.isEmpty(i0) && !TextUtils.equals(c33Var.d, i0)) {
                        c33Var.b = c33Var.a;
                        c33Var.a = i0;
                    }
                }
                this.K.add(0, c33Var);
                List list = (List) this.L.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.L;
                    String str2 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str2, arrayList);
                    list = arrayList;
                }
                list.add(c33Var);
                if (split.length > 3) {
                    this.M.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        Collections.sort(this.K, Comparator$-CC.comparing(new m20((byte) 10)));
        try {
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
        ConnectionsManager.getInstance(bv6Var.getAccountInstance().a).sendRequest(new TLMethod_help_getNearestDc(), new o34(this, hashMap, (byte) 23), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.I = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            yu6 yu6Var3 = this.b;
            yu6Var3.setSelection(yu6Var3.length());
        } else {
            this.a.requestFocus();
        }
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCountryButtonText(CharSequence charSequence) {
        Animation loadAnimation = AnimationUtils.loadAnimation(a.b, (this.d.getCurrentView().getText() == null || charSequence != null) ? R.anim.text_out : R.anim.text_out_down);
        loadAnimation.setInterpolator(xz3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        this.d.a(charSequence, ((TextUtils.isEmpty(charSequence) && TextUtils.isEmpty(text)) || Objects.equals(text, charSequence)) ? false : true, false);
        da8 da8Var = this.e;
        float f = charSequence != null ? 1.0f : 0.0f;
        da8Var.b(f, f, true);
    }

    @Override // p5b
    public final boolean a() {
        return true;
    }

    @Override // p5b
    public final void d() {
        this.Q = false;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        if (i == v28.r4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = v28.K2;
        if (i == i5) {
            bv6 bv6Var = this.m0;
            i3 = ((e) bv6Var).currentAccount;
            if (i2 == i3 && this.e0) {
                this.e0 = false;
                i4 = ((e) bv6Var).currentAccount;
                v28.f(i4).n(this, i5);
                if (o()) {
                    s();
                }
            }
        }
    }

    @Override // p5b
    public final void e() {
        int i;
        bl7 bl7Var = this.l0;
        if (bl7Var != null) {
            bl7Var.run();
            this.l0 = null;
        }
        this.f0 = true;
        if (this.e0) {
            this.e0 = false;
            i = ((e) this.m0).currentAccount;
            v28.f(i).n(this, v28.K2);
        }
        CancellationTokenSource cancellationTokenSource = this.g0;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
            this.g0 = null;
        }
        ef efVar = this.h0;
        if (efVar != null) {
            efVar.dismiss();
            this.h0 = null;
        }
        ef efVar2 = this.i0;
        if (efVar2 != null) {
            efVar2.dismiss();
            this.i0 = null;
        }
    }

    @Override // p5b
    public String getHeaderName() {
        return uo6.M0(2131742142, "YourPhone");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p5b
    public final void h(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        int i2;
        TL_account.inputSimStatus inputsimstatus;
        TLMethod_auth_sendCode tLMethod_auth_sendCode;
        int i3;
        if (this.m0.getParentActivity() == null || this.Q || this.m0.x0) {
            return;
        }
        TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        boolean z6 = e41.a;
        rk4.b("sim status = " + telephonyManager.getSimState());
        byte b = 0;
        if (this.a.length() == 0 || this.b.length() == 0) {
            bv6.U1(this.f, false);
            return;
        }
        String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
        byte b2 = 1;
        if (!this.R) {
            Point point = cn.q;
            if (point.x > point.y && !this.m0.H1() && this.m0.W.J() > cn.M(20.0f)) {
                bv6 bv6Var = this.m0;
                bv6Var.X = new qu6(this, b2);
                cn.x1(bv6Var.fragmentView);
                return;
            }
            bv6 bv6Var2 = this.m0;
            Context context = this.m0.fragmentView.getContext();
            bv6 bv6Var3 = this.m0;
            bv6Var2.f0 = new pu6(context, (ViewGroup) bv6Var3.fragmentView, bv6Var3.R, str2, new ci3(this));
            pu6 pu6Var = this.m0.f0;
            pu6Var.getClass();
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
            duration.addListener(new ou6(pu6Var, b));
            duration.addUpdateListener(new lu6(pu6Var, (byte) 1));
            duration.setInterpolator(k93.f);
            duration.start();
            return;
        }
        this.R = false;
        pu6 pu6Var2 = this.m0.f0;
        if (pu6Var2 != null) {
            int i4 = pu6.J;
            pu6Var2.a();
        }
        boolean P1 = cn.P1();
        if (P1) {
            z3 = this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            z4 = this.m0.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i5 = Build.VERSION.SDK_INT;
            z5 = i5 < 28 || this.m0.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z7 = i5 < 26 || this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            bv6 bv6Var4 = this.m0;
            z = P1;
            if (bv6Var4.w) {
                bv6Var4.r.clear();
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
                    SharedPreferences g1 = cq7.g1();
                    if (!g1.getBoolean("firstlogin", true) && !this.m0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.m0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            this.m0.getParentActivity().requestPermissions((String[]) this.m0.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            rk4.g(e, true);
                            return;
                        }
                    }
                    g1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.m0.getParentActivity());
                    alertDialog$Builder.j(uo6.M0(2131751694, "Continue"), null);
                    int i6 = R.raw.calls_log;
                    if (!z3 && (!z4 || !z5)) {
                        alertDialog$Builder.a.X = uo6.M0(2131754227, "AllowReadCallAndLog");
                    } else if (z4 && z5) {
                        alertDialog$Builder.a.X = uo6.M0(2131754228, "AllowReadCall");
                        i6 = R.raw.incoming_calls;
                    } else {
                        alertDialog$Builder.a.X = uo6.M0(2131754226, "AllowReadCallLog");
                    }
                    int i7 = d7c.F5;
                    alertDialog$Builder.l(i6, 46, d7c.v0(null, i7, false), null);
                    alertDialog$Builder.m(i7, null);
                    bv6 bv6Var5 = this.m0;
                    bv6Var5.h = bv6Var5.showDialog(alertDialog$Builder.a);
                    this.R = true;
                    return;
                }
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
            this.m0.P1(uo6.M0(2131745632, null), uo6.M0(2131752057, "ChooseCountry"));
            this.m0.O1(false, z2);
            return;
        }
        String str3 = "";
        String i8 = an8.i("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
        bv6 bv6Var6 = this.m0;
        if (bv6Var6.J == 0 && (bv6Var6.getParentActivity() instanceof LaunchActivity)) {
            for (int i9 = 0; i9 < 4; i9++) {
                yuc h = yuc.h(i9);
                if (h.o() && PhoneNumberUtils.compare(i8, h.f().phone)) {
                    boolean isTestBackend = ConnectionsManager.getInstance(i9).isTestBackend();
                    bv6 bv6Var7 = this.m0;
                    if (isTestBackend == bv6Var7.I) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bv6Var7.getParentActivity());
                        alertDialog$Builder2.a.V = uo6.M0(R.string.AppName, null);
                        alertDialog$Builder2.a.X = uo6.M0(2131754704, "AccountAlreadyLoggedIn");
                        alertDialog$Builder2.j(uo6.M0(2131754689, "AccountSwitch"), new ri((Object) this, i9, (byte) 13));
                        alertDialog$Builder2.g(uo6.M0(2131747396, "OK"), null);
                        this.m0.showDialog(alertDialog$Builder2.a);
                        this.m0.O1(false, true);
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
        if (this.m0.r0 || TextUtils.isEmpty(e41.f)) {
            tL_codeSettings.allow_firebase = false;
        }
        ArrayList b3 = k70.b();
        if (b3 != null) {
            for (int i10 = 0; i10 < b3.size(); i10++) {
                if (((TLRPC.TL_auth_authorization) b3.get(i10)).future_auth_token != null) {
                    if (tL_codeSettings.logout_tokens == null) {
                        tL_codeSettings.logout_tokens = new ArrayList<>();
                    }
                    boolean z8 = e41.a;
                    rk4.b("login token to check ".concat(new String(((TLRPC.TL_auth_authorization) b3.get(i10)).future_auth_token, StandardCharsets.UTF_8)));
                    tL_codeSettings.logout_tokens.add(((TLRPC.TL_auth_authorization) b3.get(i10)).future_auth_token);
                    if (tL_codeSettings.logout_tokens.size() >= 20) {
                        break;
                    }
                }
            }
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens", 0);
        int i11 = sharedPreferences.getInt("count", 0);
        if (i11 != 0) {
            arrayList = new ArrayList();
            int i12 = 0;
            while (i12 < i11) {
                SharedPreferences sharedPreferences2 = sharedPreferences;
                SerializedData serializedData = new SerializedData(Utilities.v(sharedPreferences.getString("log_out_token_" + i12, str3)));
                String str4 = str3;
                TLRPC.TL_auth_loggedOut TLdeserialize = TLRPC.TL_auth_loggedOut.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                if (TLdeserialize != null) {
                    arrayList.add(TLdeserialize);
                }
                i12++;
                sharedPreferences = sharedPreferences2;
                str3 = str4;
            }
        }
        if (arrayList != null) {
            for (int i13 = 0; i13 < arrayList.size(); i13++) {
                ArrayList<byte[]> arrayList2 = tL_codeSettings.logout_tokens;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    tL_codeSettings.logout_tokens = arrayList2;
                }
                arrayList2.add(((TLRPC.TL_auth_loggedOut) arrayList.get(i13)).future_auth_token);
                if (tL_codeSettings.logout_tokens.size() >= 20) {
                    break;
                }
            }
            SharedPreferences sharedPreferences3 = a.b.getSharedPreferences("saved_tokens", 0);
            ArrayList arrayList3 = new ArrayList();
            sharedPreferences3.edit().clear().apply();
            System.currentTimeMillis();
            for (int i14 = 0; i14 < Math.min(20, arrayList.size()); i14++) {
                arrayList3.add((TLRPC.TL_auth_loggedOut) arrayList.get(i14));
            }
            if (arrayList3.size() > 0) {
                SharedPreferences.Editor edit = sharedPreferences3.edit();
                edit.putInt("count", arrayList3.size());
                for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                    SerializedData serializedData2 = new SerializedData(((TLRPC.TL_auth_loggedOut) arrayList3.get(i15)).getObjectSize());
                    ((TLRPC.TL_auth_loggedOut) arrayList3.get(i15)).serializeToStream(serializedData2);
                    edit.putString("log_out_token_" + i15, Utilities.f(serializedData2.toByteArray()));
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
                HashSet G1 = this.m0.G1();
                if (G1.isEmpty()) {
                    tL_codeSettings.unknown_number = true;
                    if (yuc.c() > 0) {
                        tL_codeSettings.allow_flashcall = false;
                    } else {
                        tL_codeSettings.current_number = false;
                    }
                } else {
                    tL_codeSettings.unknown_number = false;
                    tL_codeSettings.current_number = Collection.-EL.stream(G1).anyMatch(new lc6(i8, (byte) 1));
                }
            } catch (Exception e2) {
                tL_codeSettings.unknown_number = true;
                rk4.g(e2, true);
            }
        }
        bv6 bv6Var8 = this.m0;
        if (bv6Var8.J == 2) {
            TLMethod_account_sendChangePhoneCode tLMethod_account_sendChangePhoneCode = new TLMethod_account_sendChangePhoneCode();
            tLMethod_account_sendChangePhoneCode.phone_number = i8;
            tLMethod_account_sendChangePhoneCode.settings = tL_codeSettings;
            tLMethod_auth_sendCode = tLMethod_account_sendChangePhoneCode;
        } else {
            i = ((e) bv6Var8).currentAccount;
            ConnectionsManager.getInstance(i).cleanup(false);
            TLMethod_auth_sendCode tLMethod_auth_sendCode2 = new TLMethod_auth_sendCode();
            tLMethod_auth_sendCode2.api_hash = e41.e;
            tLMethod_auth_sendCode2.api_id = e41.d;
            tLMethod_auth_sendCode2.phone_number = i8;
            i2 = ((e) this.m0).currentAccount;
            k3b n = k3b.n(i2);
            if (i8.equals(this.a0) || n.q(i8)) {
                int i16 = -1;
                o3b d = p3b.d(-1, a.b, i8);
                if (d.b || (inputsimstatus = d.a) == null) {
                    Context context2 = a.b;
                    TL_account.inputSimStatus inputsimstatus2 = new TL_account.inputSimStatus();
                    inputsimstatus2.status = new TL_account.simMatchStatusUnsupported();
                    inputsimstatus2.env = p3b.e(context2);
                    inputsimstatus2.active_subscription_count = 0;
                    inputsimstatus2.flags |= 16;
                    inputsimstatus = inputsimstatus2;
                } else {
                    inputsimstatus.fresh = true;
                }
                inputsimstatus.trigger = "login";
                inputsimstatus.seq = Math.max(System.currentTimeMillis(), n.N + 1);
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                n.N = inputsimstatus.seq;
                TL_account.inputSimStatus inputsimstatus3 = d.a;
                if (inputsimstatus3 != null && (inputsimstatus3.flags & 2) != 0) {
                    i16 = inputsimstatus3.matched_subscription_id;
                }
                n.O = i16;
                n.P = i8;
                n.v("login snapshot: ".concat(k3b.f(inputsimstatus)));
                tL_codeSettings.sim_status = inputsimstatus;
            }
            tLMethod_auth_sendCode2.settings = tL_codeSettings;
            tLMethod_auth_sendCode = tLMethod_auth_sendCode2;
        }
        TLMethod_auth_sendCode tLMethod_auth_sendCode3 = tLMethod_auth_sendCode;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText()));
        try {
            bundle.putString("ephone", "+" + an8.i(this.a.getText().toString(), false) + " " + an8.i(this.b.getText().toString(), false));
        } catch (Exception e3) {
            rk4.g(e3, true);
            bundle.putString("ephone", "+" + i8);
        }
        bundle.putString("phoneFormated", i8);
        c33 c33Var = this.J;
        if (c33Var != null) {
            bundle.putString("country", c33Var.c);
        }
        this.Q = true;
        z63 z63Var = new z63((byte) 20, false);
        z63Var.d = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
        z63Var.b = this.J;
        z63Var.c = (List) this.M.get(this.a.getText().toString());
        i3 = ((e) this.m0).currentAccount;
        this.m0.R1(ConnectionsManager.getInstance(i3).sendRequest(tLMethod_auth_sendCode3, new kq0((Object) this, (Object) bundle, (Object) i8, (Object) z63Var, (Object) tL_codeSettings, (Object) tLMethod_auth_sendCode3, (byte) 2), 27), true);
    }

    @Override // p5b
    public final void j() {
        p();
        byte b = 0;
        hl2 hl2Var = this.y;
        if (hl2Var != null) {
            hl2Var.c(this.m0.H, false);
        }
        cn.h3(new qu6(this, b), bv6.G0);
    }

    @Override // p5b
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

    @Override // p5b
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
        bv6 bv6Var = this.m0;
        Activity parentActivity = bv6Var.getParentActivity();
        return (this.f0 || this.Q || bv6Var.a != 0 || parentActivity == null || parentActivity.isFinishing()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.e().b(this, v28.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.e().n(this, v28.r4);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.N) {
            this.N = false;
            return;
        }
        this.O = true;
        this.a.setText(((c33) this.K.get(i)).c);
        this.O = false;
    }

    public final void p() {
        boolean z;
        c33 c33Var;
        if (this.c0 || this.m0.J != 0) {
            return;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            if (cn.P1()) {
                boolean z2 = this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
                int i = Build.VERSION.SDK_INT;
                boolean z3 = i < 26 || this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
                bv6 bv6Var = this.m0;
                if (bv6Var.x && (!z2 || !z3)) {
                    bv6Var.s.clear();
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
                    new ht6((Object) this, (Object) new ArrayList(this.m0.s), (byte) 7).run();
                    return;
                }
                this.c0 = true;
                if (!bv6Var.y && z2 && z3) {
                    this.a.setAlpha(0.0f);
                    this.b.setAlpha(0.0f);
                    String i2 = an8.i(telephonyManager.getLine1Number(), false);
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
                                    c33Var = null;
                                } else if (list.size() > 1) {
                                    String string = cq7.g1().getString("phone_code_last_matched_" + substring, null);
                                    c33Var = (c33) list.get(list.size() - 1);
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
                                            c33 c33Var2 = (c33) obj;
                                            if (Objects.equals(c33Var2.d, string)) {
                                                c33Var = c33Var2;
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    c33Var = (c33) list.get(0);
                                }
                                if (c33Var != null) {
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
                            yu6 yu6Var = this.b;
                            yu6Var.setSelection(yu6Var.length());
                        }
                    }
                    if (this.b.length() <= 0) {
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                        return;
                    }
                    AnimatorSet duration = new AnimatorSet().setDuration(300L);
                    yu6 yu6Var2 = this.a;
                    Property property = View.ALPHA;
                    duration.playTogether(ObjectAnimator.ofFloat(yu6Var2, (Property<yu6, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.b, (Property<yu6, Float>) property, 1.0f));
                    duration.start();
                    this.R = true;
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void q() {
        int i;
        String str = this.V;
        yu6 yu6Var = this.b;
        String replace = yu6Var.getText() != null ? yu6Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.M;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.W != -1) {
                int selectionStart = yu6Var.getSelectionStart();
                int selectionEnd = yu6Var.getSelectionEnd();
                yu6Var.setHintText((String) null);
                yu6Var.setSelection(selectionStart, selectionEnd);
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
            int selectionStart2 = yu6Var.getSelectionStart();
            int selectionEnd2 = yu6Var.getSelectionEnd();
            yu6Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            yu6Var.setSelection(Math.max(0, Math.min(yu6Var.length(), selectionStart2)), Math.max(0, Math.min(yu6Var.length(), selectionEnd2)));
            this.W = i;
        }
    }

    public final void r() {
        TLMethod_help_getCountriesList tLMethod_help_getCountriesList = new TLMethod_help_getCountriesList();
        tLMethod_help_getCountriesList.lang_code = uo6.D0().B != null ? uo6.D0().B.c() : Locale.getDefault().getCountry();
        this.m0.getConnectionsManager().sendRequest(tLMethod_help_getCountriesList, new vu6(this, (byte) 0), 10);
    }

    public final void s() {
        int i;
        int i2;
        int i3;
        bv6 bv6Var = this.m0;
        if (bv6Var.J != 0 || this.d0 || this.f0 || bv6Var.h0) {
            return;
        }
        i = ((e) bv6Var).currentAccount;
        cq7 w1 = cq7.w1(i);
        if (!w1.I3) {
            if (this.e0) {
                return;
            }
            this.e0 = true;
            i2 = ((e) bv6Var).currentAccount;
            v28.f(i2).a(this, v28.K2);
            i3 = ((e) bv6Var).currentAccount;
            ConnectionsManager.getInstance(i3).updateDcSettings();
            return;
        }
        this.d0 = true;
        boolean z = e41.j;
        byte b = 0;
        if (!z || !w1.J3) {
            t(false);
            return;
        }
        jq3 jq3Var = new jq3(this, (byte) 27);
        if (!z) {
            jq3Var.a(Collections.EMPTY_LIST);
            return;
        }
        vr4 vr4Var = zr4.a;
        if (vr4Var == null) {
            Object b2 = fr4.c().b(vr4.class);
            b2.getClass();
            vr4Var = (vr4) b2;
            zr4.a = vr4Var;
        }
        srd.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
        zrd zrdVar = new zrd(iq2.b(0, 1));
        nqd nqdVar = ((srd) vr4Var).a;
        hk0 hk0Var = nqd.l;
        Log.i(hk0Var.b, hk0Var.b("Requesting verification support info.", new Object[0]));
        z2c b3 = a3c.b();
        b3.c = new ng4[]{j5e.a};
        b3.a = new bfd(zrdVar, (byte) 11);
        b3.d = (char) 37303;
        Task e = nqdVar.e(0, b3.a());
        e.getClass();
        Task continueWithTask = e.continueWithTask(new pod());
        continueWithTask.getClass();
        continueWithTask.addOnSuccessListener(new oc(b), new wr4(jq3Var)).addOnFailureListener(new oc(b), new wr4(jq3Var));
    }

    public final void t(final boolean z) {
        boolean z2;
        final int i;
        bl7 bl7Var;
        bv6 bv6Var = this.m0;
        if (bv6Var.J != 0 || Build.VERSION.SDK_INT < 28 || !(z2 = e41.i) || this.k0) {
            return;
        }
        if (z || !this.j0) {
            this.k0 = true;
            this.j0 = true;
            final Context context = getContext();
            i = ((e) bv6Var).currentAccount;
            byte b = 0;
            final uu6 uu6Var = new uu6(this, b);
            if (z2) {
                context.getClass();
                final h73 h73Var = new h73(context, (byte) 0);
                final boolean[] zArr = new boolean[1];
                final Runnable[] runnableArr = new Runnable[1];
                TLMethod_auth_initPasskeyLogin tLMethod_auth_initPasskeyLogin = new TLMethod_auth_initPasskeyLogin();
                tLMethod_auth_initPasskeyLogin.api_id = e41.d;
                tLMethod_auth_initPasskeyLogin.api_hash = e41.e;
                runnableArr[0] = new wx2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_auth_initPasskeyLogin, new oc(b), new vwc() { // from class: gf8
                    @Override // vwc
                    public final void a(Object obj, Object obj2) {
                        kf8.b(zArr, uu6Var, z, h73Var, context, i, runnableArr, (TL_account.passkeyLoginOptions) obj, (TLRPC.TL_error) obj2);
                    }
                }, 8), (byte) 6);
                bl7Var = new bl7(zArr, runnableArr, (byte) 2);
            } else {
                bl7Var = null;
            }
            this.l0 = bl7Var;
        }
    }

    public final void u(String str, c33 c33Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = uo6.E0(c33Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new b33((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) c33Var.a);
        setCountryButtonText(s24.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.V = str;
        this.W = -1;
        q();
    }

    @Override // p5b
    public final void updateColors() {
        this.c.setTextColor(d7c.v0(null, d7c.A6, false));
        int v0 = d7c.v0(null, d7c.x6, false);
        tj6 tj6Var = this.n;
        tj6Var.setTextColor(v0);
        tj6Var.setLinkTextColor(d7c.v0(null, d7c.Rc, false));
        int i = 0;
        while (true) {
            a6c a6cVar = this.d;
            if (i >= a6cVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) a6cVar.getChildAt(i);
            textView.setTextColor(d7c.v0(null, d7c.A6, false));
            textView.setHintTextColor(d7c.v0(null, d7c.B6, false));
            i++;
        }
        int i2 = d7c.B6;
        int v02 = d7c.v0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        bv6.B1(imageView, v02, i3, mode);
        this.w = v02;
        int themedColor = this.m0.getThemedColor(d7c.c6);
        bv6.C1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = d7c.A6;
        this.h.setTextColor(d7c.v0(null, i4, false));
        int v03 = d7c.v0(null, i4, false);
        yu6 yu6Var = this.a;
        yu6Var.setTextColor(v03);
        int i5 = d7c.f6;
        yu6Var.setCursorColor(d7c.v0(null, i5, false));
        this.r.setBackgroundColor(d7c.v0(null, d7c.e6, false));
        int v04 = d7c.v0(null, i4, false);
        yu6 yu6Var2 = this.b;
        yu6Var2.setTextColor(v04);
        yu6Var2.setHintTextColor(d7c.v0(null, i2, false));
        yu6Var2.setCursorColor(d7c.v0(null, i5, false));
        hl2 hl2Var = this.y;
        if (hl2Var != null) {
            int i6 = d7c.S6;
            int i7 = d7c.Q6;
            int i8 = d7c.R6;
            CheckBoxSquare checkBoxSquare = hl2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            hl2Var.g();
        }
        hl2 hl2Var2 = this.H;
        if (hl2Var2 != null) {
            int i9 = d7c.S6;
            int i10 = d7c.Q6;
            int i11 = d7c.R6;
            CheckBoxSquare checkBoxSquare2 = hl2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            hl2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
