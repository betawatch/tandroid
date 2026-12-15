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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mo6 extends vwa implements AdapterView.OnItemSelectedListener, qv7 {
    public static final /* synthetic */ int i0 = 0;
    public final dj2 E;
    public byte F;
    public x03 G;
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
    public final ko6 a;
    public boolean a0;
    public final ko6 b;
    public CancellationTokenSource b0;
    public final TextView c;
    public de c0;
    public final exb d;
    public de d0;
    public final b38 e;
    public boolean e0;
    public final b38 f;
    public boolean f0;
    public pe7 g0;
    public final TextView h;
    public final /* synthetic */ no6 h0;
    public final id6 n;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final dj2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo6(no6 no6Var, Context context) {
        super(context);
        int i;
        this.h0 = no6Var;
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
        zu2.r(textView, 1, 18.0f);
        final byte b3 = 2;
        textView.setText(ki6.M0(no6Var.G == 2 ? 2131752513 : 2131742263, null));
        textView.setGravity(17);
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView, l3f.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        byte b4 = 13;
        textView.setOnClickListener(new hy5(this, context, b4));
        id6 id6Var = new id6(context, null);
        this.n = id6Var;
        id6Var.setText(ki6.M0(no6Var.G == 2 ? 2131752514 : 2131744467, null));
        id6Var.setTextSize(1, 14.0f);
        id6Var.setGravity(17);
        id6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(id6Var, l3f.t(-1, -2, 1, 32, 8, 32, 0));
        exb exbVar = new exb(context);
        this.d = exbVar;
        exbVar.setFactory(new in3(context, b2));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
        loadAnimation.setInterpolator(ew3.e);
        exbVar.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(R.drawable.msg_inputarrow);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView(exbVar, l3f.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, l3f.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        b38 b38Var = new b38(context, null);
        this.e = b38Var;
        b38Var.setText(ki6.M0(2131751713, null));
        b38Var.addView(linearLayout, l3f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        b38Var.setForceUseCenter(true);
        b38Var.setFocusable(true);
        b38Var.setContentDescription(ki6.M0(2131751713, null));
        b38Var.setOnFocusChangeListener(new cu0(this, b4));
        addView(b38Var, l3f.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        b38Var.setOnClickListener(new View.OnClickListener(this) { // from class: fo6
            public final /* synthetic */ mo6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m41 m41Var;
                String str;
                int i2;
                int i3;
                byte b5 = b3;
                mo6 mo6Var = this.b;
                switch (b5) {
                    case 0:
                        no6 no6Var2 = mo6Var.h0;
                        if (no6Var2.getParentActivity() != null) {
                            boolean z = !no6Var2.E;
                            no6Var2.E = z;
                            ((dj2) view).c(z, true);
                            boolean z2 = no6Var2.E;
                            v86 v86Var = no6Var2.a0;
                            if (z2) {
                                m41Var = new m41(v86Var, null);
                                str = "SyncContactsOn";
                                i2 = 2131743846;
                                i3 = R.raw.contacts_sync_on;
                            } else {
                                m41Var = new m41(v86Var, null);
                                str = "SyncContactsOff";
                                i2 = 2131743847;
                                i3 = R.raw.contacts_sync_off;
                            }
                            zu2.u(str, i2, m41Var, i3, 36);
                            break;
                        }
                        break;
                    case 1:
                        no6 no6Var3 = mo6Var.h0;
                        if (no6Var3.getParentActivity() != null) {
                            boolean z3 = !no6Var3.F;
                            no6Var3.F = z3;
                            ((dj2) view).c(z3, true);
                            if (no6Var3.getConnectionsManager().isTestBackend() != no6Var3.F) {
                                no6Var3.getConnectionsManager().switchBackend(false);
                            }
                            mo6Var.r();
                            break;
                        }
                        break;
                    default:
                        b13 b13Var = new b13(mo6Var.H, true);
                        b13Var.r = new io6(mo6Var);
                        mo6Var.h0.presentFragment(b13Var);
                        break;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        b38 b38Var2 = new b38(context, null);
        this.f = b38Var2;
        b38Var2.addView(linearLayout2, l3f.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        b38Var2.setText(ki6.M0(2131746932, null));
        addView(b38Var2, l3f.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, l3f.o(-2, -2));
        ko6 ko6Var = new ko6(this, context, b);
        this.a = ko6Var;
        ko6Var.setInputType(3);
        ko6Var.setCursorSize(bm.M(20.0f));
        ko6Var.setCursorWidth(1.5f);
        ko6Var.setPadding(bm.M(10.0f), 0, 0, 0);
        ko6Var.setTextSize(1, 16.0f);
        ko6Var.setMaxLines(1);
        ko6Var.setGravity(19);
        ko6Var.setImeOptions(268435461);
        ko6Var.setBackground(null);
        ko6Var.setShowSoftInputOnFocus(bm.D1());
        ko6Var.setContentDescription(ki6.M0(2131748458, null));
        linearLayout2.addView(ko6Var, l3f.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        ko6Var.addTextChangedListener(new sm6(this, b3));
        ko6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: eo6
            public final /* synthetic */ mo6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b5 = b2;
                mo6 mo6Var = this.b;
                switch (b5) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        co6 co6Var = mo6Var.h0.c0;
                        if (co6Var != null) {
                            co6Var.h.callOnClick();
                        } else {
                            mo6Var.h(null);
                        }
                        return true;
                    default:
                        ko6 ko6Var2 = mo6Var.b;
                        if (i2 != 5) {
                            return false;
                        }
                        ko6Var2.requestFocus();
                        ko6Var2.setSelection(ko6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = l3f.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, bm.M(0.5f));
        linearLayout2.addView(view, k);
        ko6 ko6Var2 = new ko6(this, context, b2);
        this.b = ko6Var2;
        ko6Var2.setInputType(3);
        ko6Var2.setPadding(0, 0, 0, 0);
        ko6Var2.setCursorSize(bm.M(20.0f));
        ko6Var2.setCursorWidth(1.5f);
        ko6Var2.setTextSize(1, 16.0f);
        ko6Var2.setMaxLines(1);
        ko6Var2.setGravity(19);
        ko6Var2.setImeOptions(268435461);
        ko6Var2.setBackground(null);
        ko6Var2.setShowSoftInputOnFocus(bm.D1());
        ko6Var2.setContentDescription(ki6.M0(2131746932, null));
        linearLayout2.addView(ko6Var2, l3f.c(36.0f, -1));
        ko6Var2.addTextChangedListener(new km2(this, b2));
        ko6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: eo6
            public final /* synthetic */ mo6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b5 = b;
                mo6 mo6Var = this.b;
                switch (b5) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        co6 co6Var = mo6Var.h0.c0;
                        if (co6Var != null) {
                            co6Var.h.callOnClick();
                        } else {
                            mo6Var.h(null);
                        }
                        return true;
                    default:
                        ko6 ko6Var22 = mo6Var.b;
                        if (i2 != 5) {
                            return false;
                        }
                        ko6Var22.requestFocus();
                        ko6Var22.setSelection(ko6Var22.length());
                        return true;
                }
            }
        });
        if (no6Var.y && no6Var.G == 0) {
            dj2 dj2Var = new dj2(context, 2);
            this.y = dj2Var;
            dj2Var.e(ki6.M0(2131743854, "SyncContacts"), "", no6Var.E, false, false);
            addView(dj2Var, l3f.t(-2, -1, 51, 16, 0, 16 + ((ki6.a0 && bm.P1()) ? 56 : 0), 0));
            dj2Var.setOnClickListener(new View.OnClickListener(this) { // from class: fo6
                public final /* synthetic */ mo6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    m41 m41Var;
                    String str;
                    int i2;
                    int i3;
                    byte b5 = b;
                    mo6 mo6Var = this.b;
                    switch (b5) {
                        case 0:
                            no6 no6Var2 = mo6Var.h0;
                            if (no6Var2.getParentActivity() != null) {
                                boolean z = !no6Var2.E;
                                no6Var2.E = z;
                                ((dj2) view2).c(z, true);
                                boolean z2 = no6Var2.E;
                                v86 v86Var = no6Var2.a0;
                                if (z2) {
                                    m41Var = new m41(v86Var, null);
                                    str = "SyncContactsOn";
                                    i2 = 2131743846;
                                    i3 = R.raw.contacts_sync_on;
                                } else {
                                    m41Var = new m41(v86Var, null);
                                    str = "SyncContactsOff";
                                    i2 = 2131743847;
                                    i3 = R.raw.contacts_sync_off;
                                }
                                zu2.u(str, i2, m41Var, i3, 36);
                                break;
                            }
                            break;
                        case 1:
                            no6 no6Var3 = mo6Var.h0;
                            if (no6Var3.getParentActivity() != null) {
                                boolean z3 = !no6Var3.F;
                                no6Var3.F = z3;
                                ((dj2) view2).c(z3, true);
                                if (no6Var3.getConnectionsManager().isTestBackend() != no6Var3.F) {
                                    no6Var3.getConnectionsManager().switchBackend(false);
                                }
                                mo6Var.r();
                                break;
                            }
                            break;
                        default:
                            b13 b13Var = new b13(mo6Var.H, true);
                            b13Var.r = new io6(mo6Var);
                            mo6Var.h0.presentFragment(b13Var);
                            break;
                    }
                }
            });
            i = 48;
        } else {
            i = 72;
        }
        boolean z = o21.a;
        if (no6Var.G == 0) {
            dj2 dj2Var2 = new dj2(context, 2);
            this.E = dj2Var2;
            String M0 = ki6.M0(2131751565, null);
            boolean isTestBackend = no6Var.getConnectionsManager().isTestBackend();
            no6Var.F = isTestBackend;
            dj2Var2.e(M0, "", isTestBackend, false, false);
            addView(dj2Var2, l3f.t(-2, -1, 51, 16, 0, 16 + ((ki6.a0 && bm.P1()) ? 56 : 0), 0));
            i -= 24;
            dj2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: fo6
                public final /* synthetic */ mo6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    m41 m41Var;
                    String str;
                    int i2;
                    int i3;
                    byte b5 = b2;
                    mo6 mo6Var = this.b;
                    switch (b5) {
                        case 0:
                            no6 no6Var2 = mo6Var.h0;
                            if (no6Var2.getParentActivity() != null) {
                                boolean z2 = !no6Var2.E;
                                no6Var2.E = z2;
                                ((dj2) view2).c(z2, true);
                                boolean z22 = no6Var2.E;
                                v86 v86Var = no6Var2.a0;
                                if (z22) {
                                    m41Var = new m41(v86Var, null);
                                    str = "SyncContactsOn";
                                    i2 = 2131743846;
                                    i3 = R.raw.contacts_sync_on;
                                } else {
                                    m41Var = new m41(v86Var, null);
                                    str = "SyncContactsOff";
                                    i2 = 2131743847;
                                    i3 = R.raw.contacts_sync_off;
                                }
                                zu2.u(str, i2, m41Var, i3, 36);
                                break;
                            }
                            break;
                        case 1:
                            no6 no6Var3 = mo6Var.h0;
                            if (no6Var3.getParentActivity() != null) {
                                boolean z3 = !no6Var3.F;
                                no6Var3.F = z3;
                                ((dj2) view2).c(z3, true);
                                if (no6Var3.getConnectionsManager().isTestBackend() != no6Var3.F) {
                                    no6Var3.getConnectionsManager().switchBackend(false);
                                }
                                mo6Var.r();
                                break;
                            }
                            break;
                        default:
                            b13 b13Var = new b13(mo6Var.H, true);
                            b13Var.r = new io6(mo6Var);
                            mo6Var.h0.presentFragment(b13Var);
                            break;
                    }
                }
            });
        }
        if (i > 0 && !bm.P1()) {
            View space = new Space(context);
            space.setMinimumHeight(bm.M(i));
            addView(space, l3f.o(-2, -2));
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
                x03 x03Var = new x03();
                x03Var.a = split[2];
                String str = split[0];
                x03Var.c = str;
                x03Var.d = split[1];
                if (!TextUtils.equals(str, "FT")) {
                    String i02 = ki6.i0(2131750475, x03Var.d);
                    if (!TextUtils.isEmpty(i02) && !TextUtils.equals(x03Var.d, i02)) {
                        x03Var.b = x03Var.a;
                        x03Var.a = i02;
                    }
                }
                this.H.add(0, x03Var);
                List list = (List) this.I.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.I;
                    String str2 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str2, arrayList);
                    list = arrayList;
                }
                list.add(x03Var);
                if (split.length > 3) {
                    this.J.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            cg4.g(e, true);
        }
        Collections.sort(this.H, Comparator$-CC.comparing(new h10((byte) 10)));
        try {
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
        ConnectionsManager.getInstance(no6Var.getAccountInstance().a).sendRequest(new TLRPC.TL_help_getNearestDc(), new oz3(this, hashMap, (byte) 22), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.F = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            ko6 ko6Var3 = this.b;
            ko6Var3.setSelection(ko6Var3.length());
        } else {
            this.a.requestFocus();
        }
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCountryButtonText(CharSequence charSequence) {
        Animation loadAnimation = AnimationUtils.loadAnimation(a.b, (this.d.getCurrentView().getText() == null || charSequence != null) ? R.anim.text_out : R.anim.text_out_down);
        loadAnimation.setInterpolator(ew3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        this.d.a(charSequence, ((TextUtils.isEmpty(charSequence) && TextUtils.isEmpty(text)) || Objects.equals(text, charSequence)) ? false : true, false);
        b38 b38Var = this.e;
        float f = charSequence != null ? 1.0f : 0.0f;
        b38Var.b(f, f, true);
    }

    @Override // vwa
    public final boolean a() {
        return true;
    }

    @Override // vwa
    public final void d() {
        this.N = false;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        if (i == uv7.n4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = uv7.K2;
        if (i == i5) {
            no6 no6Var = this.h0;
            i3 = ((e) no6Var).currentAccount;
            if (i2 == i3 && this.W) {
                this.W = false;
                i4 = ((e) no6Var).currentAccount;
                uv7.f(i4).n(this, i5);
                if (o()) {
                    s();
                }
            }
        }
    }

    @Override // vwa
    public final void f() {
        int i;
        pe7 pe7Var = this.g0;
        if (pe7Var != null) {
            pe7Var.run();
            this.g0 = null;
        }
        this.a0 = true;
        if (this.W) {
            this.W = false;
            i = ((e) this.h0).currentAccount;
            uv7.f(i).n(this, uv7.K2);
        }
        CancellationTokenSource cancellationTokenSource = this.b0;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
            this.b0 = null;
        }
        de deVar = this.c0;
        if (deVar != null) {
            deVar.dismiss();
            this.c0 = null;
        }
        de deVar2 = this.d0;
        if (deVar2 != null) {
            deVar2.dismiss();
            this.d0 = null;
        }
    }

    @Override // vwa
    public String getHeaderName() {
        return ki6.M0(2131742253, "YourPhone");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vwa
    public final void h(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        TLRPC.TL_auth_sendCode tL_auth_sendCode;
        int i2;
        if (this.h0.getParentActivity() == null || this.N || this.h0.t0) {
            return;
        }
        TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        boolean z6 = o21.a;
        cg4.b("sim status = " + telephonyManager.getSimState());
        byte b = 0;
        if (this.a.length() == 0 || this.b.length() == 0) {
            no6.F1(this.f, false);
            return;
        }
        String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
        byte b2 = 1;
        if (!this.O) {
            Point point = bm.q;
            if (point.x > point.y && !this.h0.t1() && this.h0.T.J() > bm.M(20.0f)) {
                no6 no6Var = this.h0;
                no6Var.U = new do6(this, b2);
                bm.w1(no6Var.fragmentView);
                return;
            }
            no6 no6Var2 = this.h0;
            Context context = this.h0.fragmentView.getContext();
            no6 no6Var3 = this.h0;
            no6Var2.c0 = new co6(context, (ViewGroup) no6Var3.fragmentView, no6Var3.O, str2, new pd3(this, (byte) 19));
            co6 co6Var = this.h0.c0;
            co6Var.getClass();
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
            duration.addListener(new bo6(co6Var, b));
            duration.addUpdateListener(new yn6(co6Var, (byte) 1));
            duration.setInterpolator(f73.f);
            duration.start();
            return;
        }
        this.O = false;
        co6 co6Var2 = this.h0.c0;
        if (co6Var2 != null) {
            int i3 = co6.G;
            co6Var2.a();
        }
        boolean O1 = bm.O1();
        if (O1) {
            z3 = this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            z4 = this.h0.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i4 = Build.VERSION.SDK_INT;
            z5 = i4 < 28 || this.h0.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z7 = i4 < 26 || this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            no6 no6Var4 = this.h0;
            z = O1;
            if (no6Var4.w) {
                no6Var4.r.clear();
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
                    SharedPreferences e1 = oj7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !this.h0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.h0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            this.h0.getParentActivity().requestPermissions((String[]) this.h0.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            cg4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.h0.getParentActivity());
                    alertDialog$Builder.j(ki6.M0(2131751730, "Continue"), null);
                    int i5 = R.raw.calls_log;
                    if (!z3 && (!z4 || !z5)) {
                        alertDialog$Builder.a.U = ki6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z4 && z5) {
                        alertDialog$Builder.a.U = ki6.M0(2131754260, "AllowReadCall");
                        i5 = R.raw.incoming_calls;
                    } else {
                        alertDialog$Builder.a.U = ki6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i6 = gyb.F5;
                    alertDialog$Builder.l(i5, 46, gyb.v0(null, i6, false), null);
                    alertDialog$Builder.m(i6, null);
                    no6 no6Var5 = this.h0;
                    no6Var5.h = no6Var5.showDialog(alertDialog$Builder.a);
                    this.O = true;
                    return;
                }
            }
            z2 = true;
        } else {
            z = O1;
            z2 = true;
            z3 = true;
            z4 = true;
            z5 = true;
        }
        if (this.F == z2) {
            this.h0.A1(ki6.M0(2131745710, null), ki6.M0(2131752093, "ChooseCountry"));
            this.h0.z1(false, z2);
            return;
        }
        String str3 = "";
        String i7 = yf8.i("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
        no6 no6Var6 = this.h0;
        if (no6Var6.G == 0 && (no6Var6.getParentActivity() instanceof LaunchActivity)) {
            for (int i8 = 0; i8 < 4; i8++) {
                ilc h = ilc.h(i8);
                if (h.o() && PhoneNumberUtils.compare(i7, h.f().phone)) {
                    boolean isTestBackend = ConnectionsManager.getInstance(i8).isTestBackend();
                    no6 no6Var7 = this.h0;
                    if (isTestBackend == no6Var7.F) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(no6Var7.getParentActivity());
                        alertDialog$Builder2.a.S = ki6.M0(R.string.AppName, null);
                        alertDialog$Builder2.a.U = ki6.M0(2131754704, "AccountAlreadyLoggedIn");
                        alertDialog$Builder2.j(ki6.M0(2131754689, "AccountSwitch"), new qh((Object) this, i8, (byte) 12));
                        alertDialog$Builder2.g(ki6.M0(2131747473, "OK"), null);
                        this.h0.showDialog(alertDialog$Builder2.a);
                        this.h0.z1(false, true);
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
        if (this.h0.o0 || TextUtils.isEmpty(o21.f)) {
            tL_codeSettings.allow_firebase = false;
        }
        ArrayList b3 = z50.b();
        if (b3 != null) {
            for (int i9 = 0; i9 < b3.size(); i9++) {
                if (((TLRPC.TL_auth_authorization) b3.get(i9)).future_auth_token != null) {
                    if (tL_codeSettings.logout_tokens == null) {
                        tL_codeSettings.logout_tokens = new ArrayList<>();
                    }
                    boolean z8 = o21.a;
                    cg4.b("login token to check ".concat(new String(((TLRPC.TL_auth_authorization) b3.get(i9)).future_auth_token, StandardCharsets.UTF_8)));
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
                HashSet s1 = this.h0.s1();
                if (s1.isEmpty()) {
                    tL_codeSettings.unknown_number = true;
                    if (ilc.c() > 0) {
                        tL_codeSettings.allow_flashcall = false;
                    } else {
                        tL_codeSettings.current_number = false;
                    }
                } else {
                    tL_codeSettings.unknown_number = false;
                    tL_codeSettings.current_number = Collection.-EL.stream(s1).anyMatch(new b66(i7, (byte) 1));
                }
            } catch (Exception e2) {
                tL_codeSettings.unknown_number = true;
                cg4.g(e2, true);
            }
        }
        no6 no6Var8 = this.h0;
        if (no6Var8.G == 2) {
            TL_account.sendChangePhoneCode sendchangephonecode = new TL_account.sendChangePhoneCode();
            sendchangephonecode.phone_number = i7;
            sendchangephonecode.settings = tL_codeSettings;
            tL_auth_sendCode = sendchangephonecode;
        } else {
            i = ((e) no6Var8).currentAccount;
            ConnectionsManager.getInstance(i).cleanup(false);
            TLRPC.TL_auth_sendCode tL_auth_sendCode2 = new TLRPC.TL_auth_sendCode();
            tL_auth_sendCode2.api_hash = o21.e;
            tL_auth_sendCode2.api_id = o21.d;
            tL_auth_sendCode2.phone_number = i7;
            tL_auth_sendCode2.settings = tL_codeSettings;
            tL_auth_sendCode = tL_auth_sendCode2;
        }
        TLRPC.TL_auth_sendCode tL_auth_sendCode3 = tL_auth_sendCode;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText()));
        try {
            bundle.putString("ephone", "+" + yf8.i(this.a.getText().toString(), false) + " " + yf8.i(this.b.getText().toString(), false));
        } catch (Exception e3) {
            cg4.g(e3, true);
            bundle.putString("ephone", "+" + i7);
        }
        bundle.putString("phoneFormated", i7);
        x03 x03Var = this.G;
        if (x03Var != null) {
            bundle.putString("country", x03Var.c);
        }
        this.N = true;
        lp3 lp3Var = new lp3((byte) 15, false);
        lp3Var.c = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
        lp3Var.b = this.G;
        lp3Var.d = (List) this.J.get(this.a.getText().toString());
        i2 = ((e) this.h0).currentAccount;
        this.h0.C1(ConnectionsManager.getInstance(i2).sendRequest(tL_auth_sendCode3, new ro0((Object) this, (Object) bundle, (Object) i7, (Object) lp3Var, (Object) tL_auth_sendCode3, (byte) 8), 27), true);
    }

    @Override // vwa
    public final void j() {
        p();
        byte b = 0;
        dj2 dj2Var = this.y;
        if (dj2Var != null) {
            dj2Var.c(this.h0.E, false);
        }
        bm.g3(new do6(this, b), no6.C0);
    }

    @Override // vwa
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

    @Override // vwa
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
        no6 no6Var = this.h0;
        Activity parentActivity = no6Var.getParentActivity();
        return (this.a0 || this.N || no6Var.a != 0 || parentActivity == null || parentActivity.isFinishing()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.e().b(this, uv7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.e().n(this, uv7.n4);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.K) {
            this.K = false;
            return;
        }
        this.L = true;
        this.a.setText(((x03) this.H.get(i)).c);
        this.L = false;
    }

    public final void p() {
        boolean z;
        x03 x03Var;
        if (this.U || this.h0.G != 0) {
            return;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            if (bm.O1()) {
                boolean z2 = this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
                int i = Build.VERSION.SDK_INT;
                boolean z3 = i < 26 || this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
                no6 no6Var = this.h0;
                if (no6Var.x && (!z2 || !z3)) {
                    no6Var.s.clear();
                    if (!z2) {
                        this.h0.s.add("android.permission.READ_PHONE_STATE");
                    }
                    if (!z3 && i >= 26) {
                        this.h0.s.add("android.permission.READ_PHONE_NUMBERS");
                    }
                    if (this.h0.s.isEmpty()) {
                        return;
                    }
                    this.h0.e0 = true;
                    new d86(this, new ArrayList(this.h0.s), (byte) 28).run();
                    return;
                }
                this.U = true;
                if (!no6Var.y && z2 && z3) {
                    this.a.setAlpha(0.0f);
                    this.b.setAlpha(0.0f);
                    String i2 = yf8.i(telephonyManager.getLine1Number(), false);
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
                                    x03Var = null;
                                } else if (list.size() > 1) {
                                    String string = oj7.e1().getString("phone_code_last_matched_" + substring, null);
                                    x03Var = (x03) list.get(list.size() - 1);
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
                                            x03 x03Var2 = (x03) obj;
                                            if (Objects.equals(x03Var2.d, string)) {
                                                x03Var = x03Var2;
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    x03Var = (x03) list.get(0);
                                }
                                if (x03Var != null) {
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
                            ko6 ko6Var = this.b;
                            ko6Var.setSelection(ko6Var.length());
                        }
                    }
                    if (this.b.length() <= 0) {
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                        return;
                    }
                    AnimatorSet duration = new AnimatorSet().setDuration(300L);
                    ko6 ko6Var2 = this.a;
                    Property property = View.ALPHA;
                    duration.playTogether(ObjectAnimator.ofFloat(ko6Var2, (Property<ko6, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.b, (Property<ko6, Float>) property, 1.0f));
                    duration.start();
                    this.O = true;
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void q() {
        int i;
        String str = this.S;
        ko6 ko6Var = this.b;
        String replace = ko6Var.getText() != null ? ko6Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.J;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.T != -1) {
                int selectionStart = ko6Var.getSelectionStart();
                int selectionEnd = ko6Var.getSelectionEnd();
                ko6Var.setHintText((String) null);
                ko6Var.setSelection(selectionStart, selectionEnd);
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
            int selectionStart2 = ko6Var.getSelectionStart();
            int selectionEnd2 = ko6Var.getSelectionEnd();
            ko6Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            ko6Var.setSelection(Math.max(0, Math.min(ko6Var.length(), selectionStart2)), Math.max(0, Math.min(ko6Var.length(), selectionEnd2)));
            this.T = i;
        }
    }

    public final void r() {
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        tL_help_getCountriesList.lang_code = ki6.D0().B != null ? ki6.D0().B.c() : Locale.getDefault().getCountry();
        this.h0.getConnectionsManager().sendRequest(tL_help_getCountriesList, new ho6(this, (byte) 0), 10);
    }

    public final void s() {
        int i;
        int i2;
        int i3;
        no6 no6Var = this.h0;
        if (no6Var.G != 0 || this.V || this.a0 || no6Var.e0) {
            return;
        }
        i = ((e) no6Var).currentAccount;
        oj7 s1 = oj7.s1(i);
        if (!s1.F3) {
            if (this.W) {
                return;
            }
            this.W = true;
            i2 = ((e) no6Var).currentAccount;
            uv7.f(i2).a(this, uv7.K2);
            i3 = ((e) no6Var).currentAccount;
            ConnectionsManager.getInstance(i3).updateDcSettings();
            return;
        }
        this.V = true;
        boolean z = o21.j;
        byte b = 0;
        if (!z || !s1.G3) {
            t(false);
            return;
        }
        bi3 bi3Var = new bi3(this, (byte) 27);
        if (!z) {
            bi3Var.a(Collections.EMPTY_LIST);
            return;
        }
        zm4 zm4Var = dn4.a;
        if (zm4Var == null) {
            Object b2 = jm4.c().b(zm4.class);
            b2.getClass();
            zm4Var = (zm4) b2;
            dn4.a = zm4Var;
        }
        bgd.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
        igd igdVar = new igd(fo2.b(0, 1));
        wed wedVar = ((bgd) zm4Var).a;
        vi0 vi0Var = wed.l;
        Log.i(vi0Var.b, vi0Var.b("Requesting verification support info.", new Object[0]));
        dub b3 = eub.b();
        b3.c = new yb4[]{std.a};
        b3.a = new h3c(igdVar, (byte) 29);
        b3.d = (char) 37303;
        Task e = wedVar.e(0, b3.a());
        e.getClass();
        Task continueWithTask = e.continueWithTask(new bbd());
        continueWithTask.getClass();
        continueWithTask.addOnSuccessListener(new tc(b), new an4(bi3Var)).addOnFailureListener(new tc(b), new an4(bi3Var));
    }

    public final void t(final boolean z) {
        boolean z2;
        final int i;
        pe7 pe7Var;
        no6 no6Var = this.h0;
        if (no6Var.G != 0 || Build.VERSION.SDK_INT < 28 || !(z2 = o21.i) || this.f0) {
            return;
        }
        if (z || !this.e0) {
            this.f0 = true;
            this.e0 = true;
            final Context context = getContext();
            i = ((e) no6Var).currentAccount;
            byte b = 0;
            final go6 go6Var = new go6(this, b);
            if (z2) {
                context.getClass();
                final b53 b53Var = new b53(context, (byte) 0);
                final boolean[] zArr = new boolean[1];
                final Runnable[] runnableArr = new Runnable[1];
                TL_account.initPasskeyLogin initpasskeylogin = new TL_account.initPasskeyLogin();
                initpasskeylogin.api_id = o21.d;
                initpasskeylogin.api_hash = o21.e;
                runnableArr[0] = new qv2(i, ConnectionsManager.getInstance(i).sendRequestTyped(initpasskeylogin, new tc(b), new vmc() { // from class: d88
                    @Override // vmc
                    public final void a(Object obj, Object obj2) {
                        h88.b(zArr, go6Var, z, b53Var, context, i, runnableArr, (TL_account.passkeyLoginOptions) obj, (TLRPC.TL_error) obj2);
                    }
                }, 8), (byte) 6);
                pe7Var = new pe7(zArr, runnableArr, (byte) 2);
            } else {
                pe7Var = null;
            }
            this.g0 = pe7Var;
        }
    }

    public final void u(String str, x03 x03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = ki6.E0(x03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new w03((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) x03Var.a);
        setCountryButtonText(ry3.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.S = str;
        this.T = -1;
        q();
    }

    @Override // vwa
    public final void updateColors() {
        this.c.setTextColor(gyb.v0(null, gyb.A6, false));
        int v0 = gyb.v0(null, gyb.x6, false);
        id6 id6Var = this.n;
        id6Var.setTextColor(v0);
        id6Var.setLinkTextColor(gyb.v0(null, gyb.Rc, false));
        int i = 0;
        while (true) {
            exb exbVar = this.d;
            if (i >= exbVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) exbVar.getChildAt(i);
            textView.setTextColor(gyb.v0(null, gyb.A6, false));
            textView.setHintTextColor(gyb.v0(null, gyb.B6, false));
            i++;
        }
        int i2 = gyb.B6;
        int v02 = gyb.v0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        no6.n1(imageView, v02, i3, mode);
        this.w = v02;
        int themedColor = this.h0.getThemedColor(gyb.c6);
        no6.o1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = gyb.A6;
        this.h.setTextColor(gyb.v0(null, i4, false));
        int v03 = gyb.v0(null, i4, false);
        ko6 ko6Var = this.a;
        ko6Var.setTextColor(v03);
        int i5 = gyb.f6;
        ko6Var.setCursorColor(gyb.v0(null, i5, false));
        this.r.setBackgroundColor(gyb.v0(null, gyb.e6, false));
        int v04 = gyb.v0(null, i4, false);
        ko6 ko6Var2 = this.b;
        ko6Var2.setTextColor(v04);
        ko6Var2.setHintTextColor(gyb.v0(null, i2, false));
        ko6Var2.setCursorColor(gyb.v0(null, i5, false));
        dj2 dj2Var = this.y;
        if (dj2Var != null) {
            int i6 = gyb.S6;
            int i7 = gyb.Q6;
            int i8 = gyb.R6;
            CheckBoxSquare checkBoxSquare = dj2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            dj2Var.g();
        }
        dj2 dj2Var2 = this.E;
        if (dj2Var2 != null) {
            int i9 = gyb.S6;
            int i10 = gyb.Q6;
            int i11 = gyb.R6;
            CheckBoxSquare checkBoxSquare2 = dj2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            dj2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
