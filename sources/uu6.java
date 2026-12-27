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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uu6 extends i5b implements AdapterView.OnItemSelectedListener, m28 {
    public static final /* synthetic */ int n0 = 0;
    public final zk2 H;
    public byte I;
    public v23 J;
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
    public final su6 a;
    public String a0;
    public final su6 b;
    public boolean b0;
    public final TextView c;
    public boolean c0;
    public final cpd d;
    public boolean d0;
    public final y98 e;
    public boolean e0;
    public final y98 f;
    public boolean f0;
    public CancellationTokenSource g0;
    public final TextView h;
    public df h0;
    public df i0;
    public boolean j0;
    public boolean k0;
    public sk7 l0;
    public final /* synthetic */ vu6 m0;
    public final nj6 n;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final zk2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu6(vu6 vu6Var, Context context) {
        super(context);
        int i;
        this.m0 = vu6Var;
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
        rw2.t(textView, 1, 18.0f);
        final byte b3 = 2;
        textView.setText(oo6.M0(vu6Var.J == 2 ? 2131752481 : 2131742152, null));
        textView.setGravity(17);
        textView.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView, hyg.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        byte b4 = 13;
        textView.setOnClickListener(new h46(this, context, b4));
        nj6 nj6Var = new nj6(context, null);
        this.n = nj6Var;
        nj6Var.setText(oo6.M0(vu6Var.J == 2 ? 2131752482 : 2131744360, null));
        nj6Var.setTextSize(1, 14.0f);
        nj6Var.setGravity(17);
        nj6Var.setLineSpacing(an.M(2.0f), 1.0f);
        addView(nj6Var, hyg.t(-1, -2, 1, 32, 8, 32, 0));
        cpd cpdVar = new cpd(context);
        this.d = cpdVar;
        cpdVar.setFactory(new tq3(context, b2));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
        loadAnimation.setInterpolator(sz3.e);
        cpdVar.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(R.drawable.msg_inputarrow);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView(cpdVar, hyg.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, hyg.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        y98 y98Var = new y98(context, null);
        this.e = y98Var;
        y98Var.setText(oo6.M0(2131751677, null));
        y98Var.addView(linearLayout, hyg.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        y98Var.setForceUseCenter(true);
        y98Var.setFocusable(true);
        y98Var.setContentDescription(oo6.M0(2131751677, null));
        y98Var.setOnFocusChangeListener(new lv0(this, b4));
        addView(y98Var, hyg.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        y98Var.setOnClickListener(new View.OnClickListener(this) { // from class: nu6
            public final /* synthetic */ uu6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w51 w51Var;
                String str;
                int i2;
                int i3;
                byte b5 = b3;
                uu6 uu6Var = this.b;
                switch (b5) {
                    case 0:
                        vu6 vu6Var2 = uu6Var.m0;
                        if (vu6Var2.getParentActivity() != null) {
                            boolean z = !vu6Var2.H;
                            vu6Var2.H = z;
                            ((zk2) view).c(z, true);
                            boolean z2 = vu6Var2.H;
                            ye6 ye6Var = vu6Var2.d0;
                            if (z2) {
                                w51Var = new w51(ye6Var, null);
                                str = "SyncContactsOn";
                                i2 = 2131743739;
                                i3 = R.raw.contacts_sync_on;
                            } else {
                                w51Var = new w51(ye6Var, null);
                                str = "SyncContactsOff";
                                i2 = 2131743740;
                                i3 = R.raw.contacts_sync_off;
                            }
                            rw2.v(str, i2, w51Var, i3, 36);
                            break;
                        }
                        break;
                    case 1:
                        vu6 vu6Var3 = uu6Var.m0;
                        if (vu6Var3.getParentActivity() != null) {
                            boolean z3 = !vu6Var3.I;
                            vu6Var3.I = z3;
                            ((zk2) view).c(z3, true);
                            if (vu6Var3.getConnectionsManager().isTestBackend() != vu6Var3.I) {
                                vu6Var3.getConnectionsManager().switchBackend(false);
                                wp7 messagesController = vu6Var3.getMessagesController();
                                messagesController.getConnectionsManager().sendRequest(new j1d(), new ak7(messagesController, (byte) 24), 10);
                            }
                            uu6Var.r();
                            break;
                        }
                        break;
                    default:
                        z23 z23Var = new z23(uu6Var.K, true);
                        z23Var.r = new qu6(uu6Var);
                        uu6Var.m0.presentFragment(z23Var);
                        break;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        y98 y98Var2 = new y98(context, null);
        this.f = y98Var2;
        y98Var2.addView(linearLayout2, hyg.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        y98Var2.setText(oo6.M0(2131746855, null));
        addView(y98Var2, hyg.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, hyg.o(-2, -2));
        su6 su6Var = new su6(this, context, b);
        this.a = su6Var;
        su6Var.setInputType(3);
        su6Var.setCursorSize(an.M(20.0f));
        su6Var.setCursorWidth(1.5f);
        su6Var.setPadding(an.M(10.0f), 0, 0, 0);
        su6Var.setTextSize(1, 16.0f);
        su6Var.setMaxLines(1);
        su6Var.setGravity(19);
        su6Var.setImeOptions(268435461);
        su6Var.setBackground(null);
        su6Var.setShowSoftInputOnFocus(an.E1());
        su6Var.setContentDescription(oo6.M0(2131748379, null));
        linearLayout2.addView(su6Var, hyg.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        su6Var.addTextChangedListener(new gs6(this, (byte) 3));
        su6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: mu6
            public final /* synthetic */ uu6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b5 = b2;
                uu6 uu6Var = this.b;
                switch (b5) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        ku6 ku6Var = uu6Var.m0.f0;
                        if (ku6Var != null) {
                            ku6Var.h.callOnClick();
                        } else {
                            uu6Var.h(null);
                        }
                        return true;
                    default:
                        su6 su6Var2 = uu6Var.b;
                        if (i2 != 5) {
                            return false;
                        }
                        su6Var2.requestFocus();
                        su6Var2.setSelection(su6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = hyg.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, an.M(0.5f));
        linearLayout2.addView(view, k);
        su6 su6Var2 = new su6(this, context, b2);
        this.b = su6Var2;
        su6Var2.setInputType(3);
        su6Var2.setPadding(0, 0, 0, 0);
        su6Var2.setCursorSize(an.M(20.0f));
        su6Var2.setCursorWidth(1.5f);
        su6Var2.setTextSize(1, 16.0f);
        su6Var2.setMaxLines(1);
        su6Var2.setGravity(19);
        su6Var2.setImeOptions(268435461);
        su6Var2.setBackground(null);
        su6Var2.setShowSoftInputOnFocus(an.E1());
        su6Var2.setContentDescription(oo6.M0(2131746855, null));
        linearLayout2.addView(su6Var2, hyg.c(36.0f, -1));
        su6Var2.addTextChangedListener(new ho2(this, b2));
        su6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: mu6
            public final /* synthetic */ uu6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b5 = b;
                uu6 uu6Var = this.b;
                switch (b5) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        ku6 ku6Var = uu6Var.m0.f0;
                        if (ku6Var != null) {
                            ku6Var.h.callOnClick();
                        } else {
                            uu6Var.h(null);
                        }
                        return true;
                    default:
                        su6 su6Var22 = uu6Var.b;
                        if (i2 != 5) {
                            return false;
                        }
                        su6Var22.requestFocus();
                        su6Var22.setSelection(su6Var22.length());
                        return true;
                }
            }
        });
        if (vu6Var.y && vu6Var.J == 0) {
            zk2 zk2Var = new zk2(context, 2);
            this.y = zk2Var;
            zk2Var.e(oo6.M0(2131743747, "SyncContacts"), "", vu6Var.H, false, false);
            addView(zk2Var, hyg.t(-2, -1, 51, 16, 0, 16 + ((oo6.a0 && an.Q1()) ? 56 : 0), 0));
            zk2Var.setOnClickListener(new View.OnClickListener(this) { // from class: nu6
                public final /* synthetic */ uu6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    w51 w51Var;
                    String str;
                    int i2;
                    int i3;
                    byte b5 = b;
                    uu6 uu6Var = this.b;
                    switch (b5) {
                        case 0:
                            vu6 vu6Var2 = uu6Var.m0;
                            if (vu6Var2.getParentActivity() != null) {
                                boolean z = !vu6Var2.H;
                                vu6Var2.H = z;
                                ((zk2) view2).c(z, true);
                                boolean z2 = vu6Var2.H;
                                ye6 ye6Var = vu6Var2.d0;
                                if (z2) {
                                    w51Var = new w51(ye6Var, null);
                                    str = "SyncContactsOn";
                                    i2 = 2131743739;
                                    i3 = R.raw.contacts_sync_on;
                                } else {
                                    w51Var = new w51(ye6Var, null);
                                    str = "SyncContactsOff";
                                    i2 = 2131743740;
                                    i3 = R.raw.contacts_sync_off;
                                }
                                rw2.v(str, i2, w51Var, i3, 36);
                                break;
                            }
                            break;
                        case 1:
                            vu6 vu6Var3 = uu6Var.m0;
                            if (vu6Var3.getParentActivity() != null) {
                                boolean z3 = !vu6Var3.I;
                                vu6Var3.I = z3;
                                ((zk2) view2).c(z3, true);
                                if (vu6Var3.getConnectionsManager().isTestBackend() != vu6Var3.I) {
                                    vu6Var3.getConnectionsManager().switchBackend(false);
                                    wp7 messagesController = vu6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new j1d(), new ak7(messagesController, (byte) 24), 10);
                                }
                                uu6Var.r();
                                break;
                            }
                            break;
                        default:
                            z23 z23Var = new z23(uu6Var.K, true);
                            z23Var.r = new qu6(uu6Var);
                            uu6Var.m0.presentFragment(z23Var);
                            break;
                    }
                }
            });
            i = 48;
        } else {
            i = 72;
        }
        boolean z = z31.a;
        if (vu6Var.J == 0) {
            zk2 zk2Var2 = new zk2(context, 2);
            this.H = zk2Var2;
            String M0 = oo6.M0(2131751529, null);
            boolean isTestBackend = vu6Var.getConnectionsManager().isTestBackend();
            vu6Var.I = isTestBackend;
            zk2Var2.e(M0, "", isTestBackend, false, false);
            addView(zk2Var2, hyg.t(-2, -1, 51, 16, 0, 16 + ((oo6.a0 && an.Q1()) ? 56 : 0), 0));
            i -= 24;
            zk2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: nu6
                public final /* synthetic */ uu6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    w51 w51Var;
                    String str;
                    int i2;
                    int i3;
                    byte b5 = b2;
                    uu6 uu6Var = this.b;
                    switch (b5) {
                        case 0:
                            vu6 vu6Var2 = uu6Var.m0;
                            if (vu6Var2.getParentActivity() != null) {
                                boolean z2 = !vu6Var2.H;
                                vu6Var2.H = z2;
                                ((zk2) view2).c(z2, true);
                                boolean z22 = vu6Var2.H;
                                ye6 ye6Var = vu6Var2.d0;
                                if (z22) {
                                    w51Var = new w51(ye6Var, null);
                                    str = "SyncContactsOn";
                                    i2 = 2131743739;
                                    i3 = R.raw.contacts_sync_on;
                                } else {
                                    w51Var = new w51(ye6Var, null);
                                    str = "SyncContactsOff";
                                    i2 = 2131743740;
                                    i3 = R.raw.contacts_sync_off;
                                }
                                rw2.v(str, i2, w51Var, i3, 36);
                                break;
                            }
                            break;
                        case 1:
                            vu6 vu6Var3 = uu6Var.m0;
                            if (vu6Var3.getParentActivity() != null) {
                                boolean z3 = !vu6Var3.I;
                                vu6Var3.I = z3;
                                ((zk2) view2).c(z3, true);
                                if (vu6Var3.getConnectionsManager().isTestBackend() != vu6Var3.I) {
                                    vu6Var3.getConnectionsManager().switchBackend(false);
                                    wp7 messagesController = vu6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new j1d(), new ak7(messagesController, (byte) 24), 10);
                                }
                                uu6Var.r();
                                break;
                            }
                            break;
                        default:
                            z23 z23Var = new z23(uu6Var.K, true);
                            z23Var.r = new qu6(uu6Var);
                            uu6Var.m0.presentFragment(z23Var);
                            break;
                    }
                }
            });
        }
        if (i > 0 && !an.Q1()) {
            View space = new Space(context);
            space.setMinimumHeight(an.M(i));
            addView(space, hyg.o(-2, -2));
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
                v23 v23Var = new v23();
                v23Var.a = split[2];
                String str = split[0];
                v23Var.c = str;
                v23Var.d = split[1];
                if (!TextUtils.equals(str, "FT")) {
                    String i0 = oo6.i0(2131750439, v23Var.d);
                    if (!TextUtils.isEmpty(i0) && !TextUtils.equals(v23Var.d, i0)) {
                        v23Var.b = v23Var.a;
                        v23Var.a = i0;
                    }
                }
                this.K.add(0, v23Var);
                List list = (List) this.L.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.L;
                    String str2 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str2, arrayList);
                    list = arrayList;
                }
                list.add(v23Var);
                if (split.length > 3) {
                    this.M.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            lk4.g(e, true);
        }
        Collections.sort(this.K, Comparator$-CC.comparing(new k20((byte) 10)));
        try {
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
        ConnectionsManager.getInstance(vu6Var.getAccountInstance().a).sendRequest(new sqc((byte) 18), new k34(this, hashMap, (byte) 23), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.I = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            su6 su6Var3 = this.b;
            su6Var3.setSelection(su6Var3.length());
        } else {
            this.a.requestFocus();
        }
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCountryButtonText(CharSequence charSequence) {
        Animation loadAnimation = AnimationUtils.loadAnimation(a.b, (this.d.getCurrentView().getText() == null || charSequence != null) ? R.anim.text_out : R.anim.text_out_down);
        loadAnimation.setInterpolator(sz3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        this.d.a(charSequence, ((TextUtils.isEmpty(charSequence) && TextUtils.isEmpty(text)) || Objects.equals(text, charSequence)) ? false : true, false);
        y98 y98Var = this.e;
        float f = charSequence != null ? 1.0f : 0.0f;
        y98Var.b(f, f, true);
    }

    @Override // i5b
    public final boolean a() {
        return true;
    }

    @Override // i5b
    public final void d() {
        this.Q = false;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        if (i == q28.r4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = q28.K2;
        if (i == i5) {
            vu6 vu6Var = this.m0;
            i3 = ((e) vu6Var).currentAccount;
            if (i2 == i3 && this.e0) {
                this.e0 = false;
                i4 = ((e) vu6Var).currentAccount;
                q28.f(i4).n(this, i5);
                if (o()) {
                    s();
                }
            }
        }
    }

    @Override // i5b
    public final void e() {
        int i;
        sk7 sk7Var = this.l0;
        if (sk7Var != null) {
            sk7Var.run();
            this.l0 = null;
        }
        this.f0 = true;
        if (this.e0) {
            this.e0 = false;
            i = ((e) this.m0).currentAccount;
            q28.f(i).n(this, q28.K2);
        }
        CancellationTokenSource cancellationTokenSource = this.g0;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
            this.g0 = null;
        }
        df dfVar = this.h0;
        if (dfVar != null) {
            dfVar.dismiss();
            this.h0 = null;
        }
        df dfVar2 = this.i0;
        if (dfVar2 != null) {
            dfVar2.dismiss();
            this.i0 = null;
        }
    }

    @Override // i5b
    public String getHeaderName() {
        return oo6.M0(2131742142, "YourPhone");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i5b
    public final void h(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        int i2;
        TL_account.inputSimStatus inputsimstatus;
        ovc ovcVar;
        int i3;
        if (this.m0.getParentActivity() == null || this.Q || this.m0.x0) {
            return;
        }
        TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        boolean z6 = z31.a;
        lk4.b("sim status = " + telephonyManager.getSimState());
        byte b = 0;
        if (this.a.length() == 0 || this.b.length() == 0) {
            vu6.U1(this.f, false);
            return;
        }
        String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
        byte b2 = 1;
        if (!this.R) {
            Point point = an.q;
            if (point.x > point.y && !this.m0.H1() && this.m0.W.J() > an.M(20.0f)) {
                vu6 vu6Var = this.m0;
                vu6Var.X = new lu6(this, b2);
                an.x1(vu6Var.fragmentView);
                return;
            }
            vu6 vu6Var2 = this.m0;
            Context context = this.m0.fragmentView.getContext();
            vu6 vu6Var3 = this.m0;
            vu6Var2.f0 = new ku6(context, (ViewGroup) vu6Var3.fragmentView, vu6Var3.R, str2, new al3((Object) this, (byte) 17));
            ku6 ku6Var = this.m0.f0;
            ku6Var.getClass();
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
            duration.addListener(new ju6(ku6Var, b));
            duration.addUpdateListener(new gu6(ku6Var, (byte) 1));
            duration.setInterpolator(c93.f);
            duration.start();
            return;
        }
        this.R = false;
        ku6 ku6Var2 = this.m0.f0;
        if (ku6Var2 != null) {
            int i4 = ku6.J;
            ku6Var2.a();
        }
        boolean P1 = an.P1();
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
                        SharedPreferences g1 = wp7.g1();
                        if (!g1.getBoolean("firstlogin", true) && !this.m0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.m0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                            try {
                                this.m0.getParentActivity().requestPermissions((String[]) this.m0.r.toArray(new String[0]), 6);
                                return;
                            } catch (Exception e) {
                                lk4.g(e, true);
                                return;
                            }
                        }
                        g1.edit().putBoolean("firstlogin", false).commit();
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.m0.getParentActivity());
                        alertDialog$Builder.j(oo6.M0(2131751694, "Continue"), null);
                        int i6 = R.raw.calls_log;
                        if (!z3 && (!z4 || !z5)) {
                            alertDialog$Builder.a.X = oo6.M0(2131754227, "AllowReadCallAndLog");
                        } else if (z4 && z5) {
                            alertDialog$Builder.a.X = oo6.M0(2131754228, "AllowReadCall");
                            i6 = R.raw.incoming_calls;
                        } else {
                            alertDialog$Builder.a.X = oo6.M0(2131754226, "AllowReadCallLog");
                        }
                        int i7 = fqd.F5;
                        alertDialog$Builder.l(i6, 46, fqd.v0(null, i7, false), null);
                        alertDialog$Builder.m(i7, null);
                        vu6 vu6Var4 = this.m0;
                        vu6Var4.h = vu6Var4.showDialog(alertDialog$Builder.a);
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
            this.m0.P1(oo6.M0(2131745632, null), oo6.M0(2131752057, "ChooseCountry"));
            this.m0.O1(false, z2);
            return;
        }
        String str3 = "";
        String i8 = wm8.i("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
        vu6 vu6Var5 = this.m0;
        if (vu6Var5.J == 0 && (vu6Var5.getParentActivity() instanceof LaunchActivity)) {
            for (int i9 = 0; i9 < 4; i9++) {
                aee h = aee.h(i9);
                if (h.o() && PhoneNumberUtils.compare(i8, h.f().phone)) {
                    boolean isTestBackend = ConnectionsManager.getInstance(i9).isTestBackend();
                    vu6 vu6Var6 = this.m0;
                    if (isTestBackend == vu6Var6.I) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vu6Var6.getParentActivity());
                        alertDialog$Builder2.a.V = oo6.M0(R.string.AppName, null);
                        alertDialog$Builder2.a.X = oo6.M0(2131754704, "AccountAlreadyLoggedIn");
                        alertDialog$Builder2.j(oo6.M0(2131754689, "AccountSwitch"), new qi((Object) this, i9, (byte) 13));
                        alertDialog$Builder2.g(oo6.M0(2131747396, "OK"), null);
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
        if (this.m0.r0 || TextUtils.isEmpty(z31.f)) {
            tL_codeSettings.allow_firebase = false;
        }
        ArrayList b3 = i70.b();
        if (b3 != null) {
            for (int i10 = 0; i10 < b3.size(); i10++) {
                if (((TLRPC.TL_auth_authorization) b3.get(i10)).future_auth_token != null) {
                    if (tL_codeSettings.logout_tokens == null) {
                        tL_codeSettings.logout_tokens = new ArrayList<>();
                    }
                    boolean z8 = z31.a;
                    lk4.b("login token to check ".concat(new String(((TLRPC.TL_auth_authorization) b3.get(i10)).future_auth_token, StandardCharsets.UTF_8)));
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
                    if (aee.c() > 0) {
                        tL_codeSettings.allow_flashcall = false;
                    } else {
                        tL_codeSettings.current_number = false;
                    }
                } else {
                    tL_codeSettings.unknown_number = false;
                    tL_codeSettings.current_number = Collection.-EL.stream(G1).anyMatch(new ec6(i8, (byte) 1));
                }
            } catch (Exception e2) {
                tL_codeSettings.unknown_number = true;
                lk4.g(e2, true);
            }
        }
        vu6 vu6Var7 = this.m0;
        if (vu6Var7.J == 2) {
            tsc tscVar = new tsc();
            tscVar.phone_number = i8;
            tscVar.settings = tL_codeSettings;
            ovcVar = tscVar;
        } else {
            i = ((e) vu6Var7).currentAccount;
            ConnectionsManager.getInstance(i).cleanup(false);
            ovc ovcVar2 = new ovc();
            ovcVar2.api_hash = z31.e;
            ovcVar2.api_id = z31.d;
            ovcVar2.phone_number = i8;
            i2 = ((e) this.m0).currentAccount;
            d3b n = d3b.n(i2);
            if (i8.equals(this.a0) || n.q(i8)) {
                int i16 = -1;
                h3b d = i3b.d(-1, a.b, i8);
                if (d.b || (inputsimstatus = d.a) == null) {
                    Context context2 = a.b;
                    TL_account.inputSimStatus inputsimstatus2 = new TL_account.inputSimStatus();
                    inputsimstatus2.status = o7c.f;
                    inputsimstatus2.env = i3b.e(context2);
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
                n.v("login snapshot: ".concat(d3b.f(inputsimstatus)));
                tL_codeSettings.sim_status = inputsimstatus;
            }
            ovcVar2.settings = tL_codeSettings;
            ovcVar = ovcVar2;
        }
        ovc ovcVar3 = ovcVar;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText()));
        try {
            bundle.putString("ephone", "+" + wm8.i(this.a.getText().toString(), false) + " " + wm8.i(this.b.getText().toString(), false));
        } catch (Exception e3) {
            lk4.g(e3, true);
            bundle.putString("ephone", "+" + i8);
        }
        bundle.putString("phoneFormated", i8);
        v23 v23Var = this.J;
        if (v23Var != null) {
            bundle.putString("country", v23Var.c);
        }
        this.Q = true;
        s63 s63Var = new s63((byte) 20, false);
        s63Var.d = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
        s63Var.b = this.J;
        s63Var.c = (List) this.M.get(this.a.getText().toString());
        i3 = ((e) this.m0).currentAccount;
        this.m0.R1(ConnectionsManager.getInstance(i3).sendRequest(ovcVar3, new hq0((Object) this, (Object) bundle, (Object) i8, (Object) s63Var, (Object) tL_codeSettings, (Object) ovcVar3, (byte) 2), 27), true);
    }

    @Override // i5b
    public final void j() {
        p();
        byte b = 0;
        zk2 zk2Var = this.y;
        if (zk2Var != null) {
            zk2Var.c(this.m0.H, false);
        }
        an.i3(new lu6(this, b), vu6.G0);
    }

    @Override // i5b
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

    @Override // i5b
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
        vu6 vu6Var = this.m0;
        Activity parentActivity = vu6Var.getParentActivity();
        return (this.f0 || this.Q || vu6Var.a != 0 || parentActivity == null || parentActivity.isFinishing()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.e().b(this, q28.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.e().n(this, q28.r4);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.N) {
            this.N = false;
            return;
        }
        this.O = true;
        this.a.setText(((v23) this.K.get(i)).c);
        this.O = false;
    }

    public final void p() {
        boolean z;
        v23 v23Var;
        if (this.c0 || this.m0.J != 0) {
            return;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            if (an.P1()) {
                boolean z2 = this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
                int i = Build.VERSION.SDK_INT;
                boolean z3 = i < 26 || this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
                vu6 vu6Var = this.m0;
                if (vu6Var.x && (!z2 || !z3)) {
                    vu6Var.s.clear();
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
                    new bt6((Object) this, (Object) new ArrayList(this.m0.s), (byte) 7).run();
                    return;
                }
                this.c0 = true;
                if (!vu6Var.y && z2 && z3) {
                    this.a.setAlpha(0.0f);
                    this.b.setAlpha(0.0f);
                    String i2 = wm8.i(telephonyManager.getLine1Number(), false);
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
                                    v23Var = null;
                                } else if (list.size() > 1) {
                                    String string = wp7.g1().getString("phone_code_last_matched_" + substring, null);
                                    v23Var = (v23) list.get(list.size() - 1);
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
                                            v23 v23Var2 = (v23) obj;
                                            if (Objects.equals(v23Var2.d, string)) {
                                                v23Var = v23Var2;
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    v23Var = (v23) list.get(0);
                                }
                                if (v23Var != null) {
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
                            su6 su6Var = this.b;
                            su6Var.setSelection(su6Var.length());
                        }
                    }
                    if (this.b.length() <= 0) {
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                        return;
                    }
                    AnimatorSet duration = new AnimatorSet().setDuration(300L);
                    su6 su6Var2 = this.a;
                    Property property = View.ALPHA;
                    duration.playTogether(ObjectAnimator.ofFloat(su6Var2, (Property<su6, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.b, (Property<su6, Float>) property, 1.0f));
                    duration.start();
                    this.R = true;
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void q() {
        int i;
        String str = this.V;
        su6 su6Var = this.b;
        String replace = su6Var.getText() != null ? su6Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.M;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.W != -1) {
                int selectionStart = su6Var.getSelectionStart();
                int selectionEnd = su6Var.getSelectionEnd();
                su6Var.setHintText((String) null);
                su6Var.setSelection(selectionStart, selectionEnd);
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
            int selectionStart2 = su6Var.getSelectionStart();
            int selectionEnd2 = su6Var.getSelectionEnd();
            su6Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            su6Var.setSelection(Math.max(0, Math.min(su6Var.length(), selectionStart2)), Math.max(0, Math.min(su6Var.length(), selectionEnd2)));
            this.W = i;
        }
    }

    public final void r() {
        l1d l1dVar = new l1d();
        l1dVar.lang_code = oo6.D0().B != null ? oo6.D0().B.c() : Locale.getDefault().getCountry();
        this.m0.getConnectionsManager().sendRequest(l1dVar, new pu6(this, (byte) 0), 10);
    }

    public final void s() {
        int i;
        int i2;
        int i3;
        vu6 vu6Var = this.m0;
        if (vu6Var.J != 0 || this.d0 || this.f0 || vu6Var.h0) {
            return;
        }
        i = ((e) vu6Var).currentAccount;
        wp7 w1 = wp7.w1(i);
        if (!w1.I3) {
            if (this.e0) {
                return;
            }
            this.e0 = true;
            i2 = ((e) vu6Var).currentAccount;
            q28.f(i2).a(this, q28.K2);
            i3 = ((e) vu6Var).currentAccount;
            ConnectionsManager.getInstance(i3).updateDcSettings();
            return;
        }
        this.d0 = true;
        boolean z = z31.j;
        byte b = 0;
        if (!z || !w1.J3) {
            t(false);
            return;
        }
        dq3 dq3Var = new dq3(this, (byte) 27);
        if (!z) {
            dq3Var.a(Collections.EMPTY_LIST);
            return;
        }
        nr4 nr4Var = rr4.a;
        if (nr4Var == null) {
            Object b2 = xq4.c().b(nr4.class);
            b2.getClass();
            nr4Var = (nr4) b2;
            rr4.a = nr4Var;
        }
        saf.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
        zaf zafVar = new zaf(bq2.b(0, 1));
        n9f n9fVar = ((saf) nr4Var).a;
        ek0 ek0Var = n9f.l;
        Log.i(ek0Var.b, ek0Var.b("Requesting verification support info.", new Object[0]));
        bmd b3 = cmd.b();
        b3.c = new hg4[]{nof.a};
        b3.a = new eye(zafVar, (byte) 11);
        b3.d = (char) 37303;
        Task e = n9fVar.e(0, b3.a());
        e.getClass();
        Task continueWithTask = e.continueWithTask(new j9f());
        continueWithTask.getClass();
        continueWithTask.addOnSuccessListener(new oc(b), new or4(dq3Var)).addOnFailureListener(new oc(b), new or4(dq3Var));
    }

    public final void t(final boolean z) {
        boolean z2;
        final int i;
        sk7 sk7Var;
        vu6 vu6Var = this.m0;
        if (vu6Var.J != 0 || Build.VERSION.SDK_INT < 28 || !(z2 = z31.i) || this.k0) {
            return;
        }
        if (z || !this.j0) {
            this.k0 = true;
            this.j0 = true;
            final Context context = getContext();
            i = ((e) vu6Var).currentAccount;
            byte b = 0;
            final ou6 ou6Var = new ou6(this, b);
            if (z2) {
                context.getClass();
                final om0 om0Var = new om0(context, (byte) 1);
                final boolean[] zArr = new boolean[1];
                final Runnable[] runnableArr = new Runnable[1];
                gvc gvcVar = new gvc();
                gvcVar.api_id = z31.d;
                gvcVar.api_hash = z31.e;
                runnableArr[0] = new ux2(i, ConnectionsManager.getInstance(i).sendRequestTyped(gvcVar, new oc(b), new xfe() { // from class: bf8
                    @Override // xfe
                    public final void a(Object obj, Object obj2) {
                        ff8.b(zArr, ou6Var, z, om0Var, context, i, runnableArr, (bhc) obj, (TLRPC.TL_error) obj2);
                    }
                }, 8), (byte) 6);
                sk7Var = new sk7(zArr, runnableArr, (byte) 2);
            } else {
                sk7Var = null;
            }
            this.l0 = sk7Var;
        }
    }

    public final void u(String str, v23 v23Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = oo6.E0(v23Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new u23((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) v23Var.a);
        setCountryButtonText(o24.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.V = str;
        this.W = -1;
        q();
    }

    @Override // i5b
    public final void updateColors() {
        this.c.setTextColor(fqd.v0(null, fqd.A6, false));
        int v0 = fqd.v0(null, fqd.x6, false);
        nj6 nj6Var = this.n;
        nj6Var.setTextColor(v0);
        nj6Var.setLinkTextColor(fqd.v0(null, fqd.Rc, false));
        int i = 0;
        while (true) {
            cpd cpdVar = this.d;
            if (i >= cpdVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) cpdVar.getChildAt(i);
            textView.setTextColor(fqd.v0(null, fqd.A6, false));
            textView.setHintTextColor(fqd.v0(null, fqd.B6, false));
            i++;
        }
        int i2 = fqd.B6;
        int v02 = fqd.v0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        vu6.B1(imageView, v02, i3, mode);
        this.w = v02;
        int themedColor = this.m0.getThemedColor(fqd.c6);
        vu6.C1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = fqd.A6;
        this.h.setTextColor(fqd.v0(null, i4, false));
        int v03 = fqd.v0(null, i4, false);
        su6 su6Var = this.a;
        su6Var.setTextColor(v03);
        int i5 = fqd.f6;
        su6Var.setCursorColor(fqd.v0(null, i5, false));
        this.r.setBackgroundColor(fqd.v0(null, fqd.e6, false));
        int v04 = fqd.v0(null, i4, false);
        su6 su6Var2 = this.b;
        su6Var2.setTextColor(v04);
        su6Var2.setHintTextColor(fqd.v0(null, i2, false));
        su6Var2.setCursorColor(fqd.v0(null, i5, false));
        zk2 zk2Var = this.y;
        if (zk2Var != null) {
            int i6 = fqd.S6;
            int i7 = fqd.Q6;
            int i8 = fqd.R6;
            CheckBoxSquare checkBoxSquare = zk2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            zk2Var.g();
        }
        zk2 zk2Var2 = this.H;
        if (zk2Var2 != null) {
            int i9 = fqd.S6;
            int i10 = fqd.Q6;
            int i11 = fqd.R6;
            CheckBoxSquare checkBoxSquare2 = zk2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            zk2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
