// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m92 extends e implements fq7 {
    public LinearLayout H;
    public LinearLayout I;
    public LinearLayout J;
    public s66 K;
    public wre L;
    public mse M;
    public uba N;
    public l92 O;
    public boolean P;
    public final ArrayList Q;
    public final ArrayList R;
    public of1 S;
    public final ArrayList T;
    public LinearLayout U;
    public bh5 V;
    public ase W;
    public mse X;
    public k92 Y;
    public boolean Z;
    public h92 a;
    public boolean a0;
    public n7 b;
    public jlb b0;
    public EditTextBoldCursor c;
    public nlb c0;
    public mse d;
    public long d0;
    public bh5 e;
    public boolean e0;
    public bh5 f;
    public boolean f0;
    public boolean g0;
    public i92 h;
    public boolean h0;
    public uba i0;
    public final ArrayList j0;
    public dc6 k0;
    public int l0;
    public String m0;
    public t1 n;
    public nx1 n0;
    public boolean o0;
    public cvb p0;
    public boolean q0;
    public vja r;
    public final boolean r0;
    public LinearLayout s;
    public final HashMap s0;
    public ou5 t0;
    public boolean u0;
    public final d92 v0;
    public s39 w;
    public Boolean w0;
    public s39 x;
    public boolean x0;
    public LinearLayout y;

    public m92(long j, boolean z) {
        super(null);
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.T = new ArrayList();
        this.g0 = true;
        this.j0 = new ArrayList();
        this.s0 = new HashMap();
        this.v0 = new d92(this, (byte) 5);
        this.x0 = false;
        this.d0 = j;
        this.r0 = z;
    }

    public static boolean k0(jlb jlbVar) {
        ArrayList<wad> arrayList;
        if (jlbVar != null && (arrayList = jlbVar.usernames) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                wad wadVar = arrayList.get(i);
                i++;
                wad wadVar2 = wadVar;
                if (wadVar2 != null && !wadVar2.editable) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.g6));
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.s6));
        hashSet.add(Integer.valueOf(eve.D6));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.b7));
        hashSet.add(Integer.valueOf(eve.a7));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.q6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new wq1(this, context, b));
        if (!this.u0) {
            this.r = this.simpleActionBar.D(1, md6.M0(2131745475, null), null, null);
        }
        this.n = new t1(context, (byte) 13);
        this.a = new h92(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, f2i.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z = this.u0;
        boolean z2 = this.r0;
        if (z) {
            this.simpleActionBar.setTitle(md6.M0(2131752372, null));
        } else if (z2) {
            this.simpleActionBar.setTitle(md6.M0(2131743281, null));
        } else {
            boolean z3 = this.e0;
            sja sjaVar = this.simpleActionBar;
            if (z3) {
                sjaVar.setTitle(md6.M0(2131752222, null));
            } else {
                sjaVar.setTitle(md6.M0(2131749042, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, f2i.o(-1, -2));
        bh5 bh5Var = new bh5(context, 23);
        this.f = bh5Var;
        bh5Var.setHeight(46);
        boolean z4 = this.e0;
        bh5 bh5Var2 = this.f;
        if (z4) {
            bh5Var2.setText(md6.M0(2131752200, null));
        } else {
            bh5Var2.setText(md6.M0(2131749033, null));
        }
        this.s.addView(this.f);
        s39 s39Var = new s39(context, false);
        this.x = s39Var;
        if (this.e0) {
            s39Var.b(md6.M0(2131752258, null), md6.M0(2131752257, null), false, this.Z);
        } else {
            s39Var.b(md6.M0(2131748247, null), md6.M0(2131748246, null), false, this.Z);
        }
        this.s.addView(this.x, f2i.o(-1, -2));
        this.x.setOnClickListener(new g92(this, b));
        s39 s39Var2 = new s39(context, false);
        this.w = s39Var2;
        if (this.e0) {
            s39Var2.b(md6.M0(2131752247, null), md6.M0(2131752244, null), false, !this.Z);
        } else {
            s39Var2.b(md6.M0(2131748244, null), md6.M0(2131748243, null), false, !this.Z);
        }
        this.s.addView(this.w, f2i.o(-1, -2));
        this.w.setOnClickListener(new g92(this, (byte) 2));
        uba ubaVar = new uba(context, (s98) null);
        this.N = ubaVar;
        this.n.addView(ubaVar, f2i.o(-1, -2));
        if (z2) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.N.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.H = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.H, f2i.o(-1, -2));
        bh5 bh5Var3 = new bh5(context, 23);
        this.e = bh5Var3;
        this.H.addView(bh5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.I = linearLayout3;
        linearLayout3.setOrientation(0);
        this.H.addView(this.I, f2i.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().S2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i = eve.B6;
        fwe.D(editTextBoldCursor2, i, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i2 = eve.A6;
        fwe.X(editTextBoldCursor3, i2, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.I.addView(this.c, f2i.o(-2, 36));
        n7 n7Var = new n7(b, context, this);
        this.b = n7Var;
        n7Var.setTextSize(1, 18.0f);
        fwe.D(this.b, i, null);
        fwe.X(this.b, i2, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(md6.M0(2131752190, null));
        fwe.v(this.b, i2, null);
        this.b.setCursorSize(pm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.I.addView(this.b, f2i.o(-1, 36));
        this.b.addTextChangedListener(new u(this, (byte) 15));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.J = linearLayout4;
        linearLayout4.setOrientation(1);
        this.H.addView(this.J, f2i.o(-1, -2));
        s66 s66Var = new s66(context, this, null, true, lc2.T(this.b0));
        this.K = s66Var;
        s66Var.setDelegate(new yg2(this, context, (byte) 18));
        this.K.e(0, null, false);
        this.J.addView(this.K);
        i92 i92Var = new i92(this, context, this.resourceProvider);
        this.h = i92Var;
        i92Var.setBottomPadding(6);
        this.n.addView(this.h, f2i.o(-2, -2));
        mse mseVar = new mse(12, this.resourceProvider, context);
        this.d = mseVar;
        mseVar.setImportantForAccessibility(1);
        this.n.addView(this.d, f2i.o(-1, -2));
        dc6 dc6Var = new dc6(context);
        this.k0 = dc6Var;
        this.n.addView(dc6Var, f2i.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, f2i.o(-1, -2));
        uba ubaVar2 = new uba(context, (s98) null);
        this.i0 = ubaVar2;
        this.n.addView(ubaVar2, f2i.o(-1, -2));
        t1 t1Var = this.n;
        l92 l92Var = new l92(this, context);
        this.O = l92Var;
        t1Var.addView(l92Var, f2i.o(-1, -2));
        this.O.setVisibility((this.Z || this.R.isEmpty()) ? 8 : 0);
        wre wreVar = new wre(context);
        this.L = wreVar;
        wreVar.o(R.drawable.msg_link2, md6.M0(2131748301, null), false);
        this.L.setOnClickListener(new g92(this, (byte) 3));
        this.n.addView(this.L, f2i.o(-1, -2));
        mse mseVar2 = new mse(12, this.resourceProvider, context);
        this.M = mseVar2;
        this.n.addView(mseVar2, f2i.o(-1, -2));
        k92 k92Var = new k92(this, context, this.b0, context, (byte) 0);
        this.Y = k92Var;
        nlb nlbVar = this.c0;
        k92Var.c((nlbVar == null || nlbVar.linked_chat_id == 0 || this.e0) ? false : true);
        k92 k92Var2 = this.Y;
        nlb nlbVar2 = this.c0;
        mse mseVar3 = k92Var2.e;
        boolean V = lc2.V(k92Var2.n);
        boolean t0 = lc2.t0(k92Var2.n);
        if (nlbVar2 == null || nlbVar2.guard_bot_id == 0) {
            mseVar3.setText(md6.M0(V ? 2131752227 : t0 ? 2131749045 : 2131749048, null));
        } else {
            mseVar3.setText(pm.R2(md6.a0(null, null, V ? 2131752226 : t0 ? 2131749044 : 2131749047, "@" + pth.q(rd7.w1(yhf.w0).b2(Long.valueOf(nlbVar2.guard_bot_id)))), eve.Rl, null, new f65(nlbVar2, this, (byte) 27), false));
        }
        this.n.addView(this.Y);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.U = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.U);
        bh5 bh5Var4 = new bh5(context, 23);
        this.V = bh5Var4;
        bh5Var4.setHeight(46);
        this.V.setText(md6.M0(2131745392, null));
        this.U.addView(this.V, f2i.o(-1, -2));
        ase aseVar = new ase(context);
        this.W = aseVar;
        aseVar.f(md6.M0(2131745590, null), this.f0, false);
        this.W.setOnClickListener(new g92(this, (byte) 4));
        this.U.addView(this.W, f2i.o(-1, -2));
        this.X = new mse(12, this.resourceProvider, context);
        if (!this.e0 || lc2.n0(this.b0)) {
            this.X.setText(md6.M0(2131745588, null));
        } else {
            this.X.setText(md6.M0(2131745589, null));
        }
        this.U.addView(this.X, f2i.o(-1, -2));
        String K = lc2.K(true, this.b0);
        if (!this.Z && K != null) {
            this.q0 = true;
            this.b.setText(K);
            this.b.setSelection(K.length());
            this.q0 = false;
        }
        p0();
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.V) {
            nlb nlbVar = (nlb) objArr[0];
            if (nlbVar.id == this.d0) {
                this.c0 = nlbVar;
                this.p0 = nlbVar.exported_invite;
                p0();
                return;
            }
            return;
        }
        if (i == jq7.A1) {
            if ((-this.d0) == ((Long) objArr[0]).longValue()) {
                hm5 hm5Var = this.parentLayout;
                if (hm5Var == null || hm5Var.getLastFragment() != this) {
                    removeSelfFromStack();
                } else {
                    finishFragment();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final by9 getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = eve.c6;
        arrayList.add(new hwe((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe((View) null, 4, new Class[]{tte.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.j7));
        arrayList.add(new hwe((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = eve.X5;
        arrayList.add(new hwe(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(this.H, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(this.W, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.W, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.G6));
        arrayList.add(new hwe(this.W, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.H6));
        arrayList.add(new hwe(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(this.k0, 0, new Class[]{dc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (gwe) null, eve.b6));
        arrayList.add(new hwe(this.w, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.x, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.L, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        return arrayList;
    }

    public final void h0() {
        boolean z;
        vja vjaVar = this.r;
        if (vjaVar == null) {
            return;
        }
        if (!this.Z && this.b.length() <= 0) {
            z = false;
            ArrayList arrayList = this.R;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    wad wadVar = (wad) arrayList.get(i);
                    if (wadVar == null || !wadVar.active || TextUtils.isEmpty(wadVar.username)) {
                    }
                }
            }
            vjaVar.a(z, true);
        }
        z = true;
        vjaVar.a(z, true);
    }

    public final void i0(String str) {
        if (str == null || str.length() <= 0) {
            this.h.setVisibility(8);
        } else {
            this.h.setVisibility(0);
        }
        nx1 nx1Var = this.n0;
        if (nx1Var != null) {
            pm.r(nx1Var);
            this.n0 = null;
            this.m0 = null;
            if (this.l0 != 0) {
                getConnectionsManager().cancelRequest(this.l0, true);
            }
        }
        this.o0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.h.setText(md6.M0(2131748545, null));
                this.h.setTextColorByKey(eve.j7);
                return;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    boolean z = this.e0;
                    i92 i92Var = this.h;
                    if (z) {
                        i92Var.setText(md6.M0(2131748541, null));
                    } else {
                        i92Var.setText(md6.M0(2131748540, null));
                    }
                    this.h.setTextColorByKey(eve.j7);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.h.setText(md6.M0(2131748545, null));
                    this.h.setTextColorByKey(eve.j7);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            boolean z2 = this.e0;
            i92 i92Var2 = this.h;
            if (z2) {
                i92Var2.setText(md6.M0(2131748543, null));
            } else {
                i92Var2.setText(md6.M0(2131748542, null));
            }
            this.h.setTextColorByKey(eve.j7);
            return;
        }
        int length = str.length();
        i92 i92Var3 = this.h;
        if (length > 32) {
            i92Var3.setText(md6.M0(2131748544, null));
            this.h.setTextColorByKey(eve.j7);
            return;
        }
        i92Var3.setText(md6.M0(2131748558, null));
        this.h.setTextColorByKey(eve.z6);
        this.m0 = str;
        nx1 nx1Var2 = new nx1(this, str, (byte) 27);
        this.n0 = nx1Var2;
        pm.i3(nx1Var2, 300L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        f9e f9eVar = new f9e();
        f9eVar.legacy_revoke_permanent = true;
        f9eVar.peer = getMessagesController().n1(-this.d0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(f9eVar, new r91(this, z, (byte) 3)), this.classGuid);
    }

    public final void l0() {
        boolean z;
        ArrayList<wad> arrayList;
        pm.i3(this.v0, 200L);
        if (getParentActivity() != null) {
            final byte b = 1;
            String K = lc2.K(true, this.b0);
            final byte b2 = 0;
            if (!this.Z) {
                n7 n7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(n7Var.getText().toString()) : n7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.o0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        pm.E3(this.h);
                        n0(false);
                        return;
                    }
                }
            }
            if (K == null) {
                K = "";
            }
            String obj = this.Z ? "" : this.b.getText().toString();
            final byte b3 = 2;
            if (!K.equals(obj)) {
                if (!lc2.T(this.b0)) {
                    getMessagesController().R(getParentActivity(), this.d0, this, new bg7(this) { // from class: e92
                        public final /* synthetic */ m92 b;

                        {
                            this.b = this;
                        }

                        @Override // bg7
                        public final void run(long j) {
                            byte b4 = b;
                            m92 m92Var = this.b;
                            switch (b4) {
                                case 0:
                                    if (j != 0) {
                                        m92Var.d0 = j;
                                        m92Var.b0 = m92Var.getMessagesController().O0(Long.valueOf(j));
                                        m92Var.l0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (j != 0) {
                                        m92Var.d0 = j;
                                        m92Var.b0 = m92Var.getMessagesController().O0(Long.valueOf(j));
                                        m92Var.l0();
                                        break;
                                    }
                                    break;
                                default:
                                    if (j != 0) {
                                        m92Var.d0 = j;
                                        m92Var.b0 = m92Var.getMessagesController().O0(Long.valueOf(j));
                                        rd7 messagesController = m92Var.getMessagesController();
                                        long j2 = -m92Var.d0;
                                        jlb jlbVar = m92Var.b0;
                                        boolean z2 = m92Var.f0;
                                        jlbVar.noforwards = z2;
                                        messagesController.w5(j2, 0, z2, null);
                                        m92Var.l0();
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, null);
                    return;
                }
                rd7 messagesController = getMessagesController();
                long j = this.d0;
                d92 d92Var = new d92(this, b);
                d92 d92Var2 = new d92(this, b3);
                messagesController.getClass();
                g4e g4eVar = new g4e();
                g4eVar.channel = messagesController.j1(j);
                g4eVar.username = obj;
                messagesController.getConnectionsManager().sendRequest(g4eVar, new a87(messagesController, j, obj, d92Var, this, g4eVar, d92Var2), 64);
                return;
            }
            if (!this.Z || (arrayList = this.b0.usernames) == null || arrayList.isEmpty()) {
                z = true;
            } else if (this.x0) {
                z = false;
            } else {
                this.x0 = true;
                boolean z2 = false;
                for (int i = 0; i < this.b0.usernames.size(); i++) {
                    wad wadVar = this.b0.usernames.get(i);
                    if (wadVar != null && wadVar.active && !wadVar.editable) {
                        z2 = true;
                    }
                }
                if (z2) {
                    g2e g2eVar = new g2e();
                    g2eVar.channel = rd7.k1(this.b0);
                    getConnectionsManager().sendRequest(g2eVar, new c92(this, b3));
                } else {
                    this.x0 = false;
                }
                z = !z2;
            }
            if (z) {
                jlb jlbVar = this.b0;
                if (jlbVar.noforwards != this.f0) {
                    if (!lc2.T(jlbVar)) {
                        n0(true);
                        getMessagesController().R(getParentActivity(), this.d0, this, new bg7(this) { // from class: e92
                            public final /* synthetic */ m92 b;

                            {
                                this.b = this;
                            }

                            @Override // bg7
                            public final void run(long j2) {
                                byte b4 = b3;
                                m92 m92Var = this.b;
                                switch (b4) {
                                    case 0:
                                        if (j2 != 0) {
                                            m92Var.d0 = j2;
                                            m92Var.b0 = m92Var.getMessagesController().O0(Long.valueOf(j2));
                                            m92Var.l0();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (j2 != 0) {
                                            m92Var.d0 = j2;
                                            m92Var.b0 = m92Var.getMessagesController().O0(Long.valueOf(j2));
                                            m92Var.l0();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (j2 != 0) {
                                            m92Var.d0 = j2;
                                            m92Var.b0 = m92Var.getMessagesController().O0(Long.valueOf(j2));
                                            rd7 messagesController2 = m92Var.getMessagesController();
                                            long j22 = -m92Var.d0;
                                            jlb jlbVar2 = m92Var.b0;
                                            boolean z22 = m92Var.f0;
                                            jlbVar2.noforwards = z22;
                                            messagesController2.w5(j22, 0, z22, null);
                                            m92Var.l0();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, null);
                        return;
                    }
                    rd7 messagesController2 = getMessagesController();
                    long j2 = -this.d0;
                    jlb jlbVar2 = this.b0;
                    boolean z3 = this.f0;
                    jlbVar2.noforwards = z3;
                    messagesController2.w5(j2, 0, z3, null);
                }
                if (this.Y != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.e0 && !lc2.T(this.b0)) {
                        k92 k92Var = this.Y;
                        if (k92Var.f || k92Var.h) {
                            getMessagesController().R(getParentActivity(), this.d0, this, new bg7(this) { // from class: e92
                                public final /* synthetic */ m92 b;

                                {
                                    this.b = this;
                                }

                                @Override // bg7
                                public final void run(long j22) {
                                    byte b4 = b2;
                                    m92 m92Var = this.b;
                                    switch (b4) {
                                        case 0:
                                            if (j22 != 0) {
                                                m92Var.d0 = j22;
                                                m92Var.b0 = m92Var.getMessagesController().O0(Long.valueOf(j22));
                                                m92Var.l0();
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (j22 != 0) {
                                                m92Var.d0 = j22;
                                                m92Var.b0 = m92Var.getMessagesController().O0(Long.valueOf(j22));
                                                m92Var.l0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (j22 != 0) {
                                                m92Var.d0 = j22;
                                                m92Var.b0 = m92Var.getMessagesController().O0(Long.valueOf(j22));
                                                rd7 messagesController22 = m92Var.getMessagesController();
                                                long j222 = -m92Var.d0;
                                                jlb jlbVar22 = m92Var.b0;
                                                boolean z22 = m92Var.f0;
                                                jlbVar22.noforwards = z22;
                                                messagesController22.w5(j222, 0, z22, null);
                                                m92Var.l0();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, null);
                            return;
                        }
                    }
                    if (this.b0.join_to_send != this.Y.f) {
                        rd7 messagesController3 = getMessagesController();
                        long j3 = this.d0;
                        jlb jlbVar3 = this.b0;
                        boolean z4 = this.Y.f;
                        jlbVar3.join_to_send = z4;
                        messagesController3.getClass();
                        w3e w3eVar = new w3e();
                        w3eVar.channel = messagesController3.j1(j3);
                        w3eVar.enabled = z4;
                        Object obj2 = null;
                        messagesController3.getConnectionsManager().sendRequest(w3eVar, new y95(messagesController3, obj2, obj2, (byte) 25), 64);
                    }
                    if (this.b0.join_request != this.Y.h || this.a0) {
                        rd7 messagesController4 = getMessagesController();
                        long j4 = this.d0;
                        jlb jlbVar4 = this.b0;
                        boolean z5 = this.Y.h;
                        jlbVar4.join_request = z5;
                        messagesController4.v5(j4, 0L, z5, this.a0, false, null, null);
                    }
                }
                finishFragment();
            }
        }
    }

    public final void m0() {
        if (getParentActivity() == null) {
            return;
        }
        u56 u56Var = new u56(2, this.currentAccount, null, getParentActivity(), this);
        u56Var.p2 = this.e0;
        u56Var.B2 = new d92(this, (byte) 0);
        showDialog(u56Var);
    }

    public final void n0(boolean z) {
        if (!z) {
            pm.r(this.v0);
        }
        vja vjaVar = this.r;
        if (vjaVar != null) {
            vjaVar.b(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        n7 n7Var;
        super.onBecomeFullyVisible();
        if (!this.r0 || (n7Var = this.b) == null) {
            return;
        }
        n7Var.requestFocus();
        pm.J3(this.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0049, code lost:
    
        if (r0 == null) goto L10;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        jlb O0 = getMessagesController().O0(Long.valueOf(this.d0));
        this.b0 = O0;
        if (O0 == null) {
            jlb S = getMessagesStorage().S(this.d0);
            this.b0 = S;
            if (S != null) {
                getMessagesController().f4(true, this.b0);
                if (this.c0 == null) {
                    nlb J0 = getMessagesStorage().J0(this.d0, lc2.T(this.b0), new CountDownLatch(1), false, false, 0);
                    this.c0 = J0;
                }
            }
            return false;
        }
        boolean z = this.r0;
        this.Z = (z || lc2.t0(this.b0)) ? false : true;
        this.e0 = lc2.T(this.b0) && !this.b0.megagroup;
        jlb jlbVar = this.b0;
        this.f0 = jlbVar.noforwards;
        if ((z && !lc2.t0(jlbVar)) || (this.Z && this.b0.creator)) {
            d2e d2eVar = new d2e();
            d2eVar.username = "1";
            d2eVar.channel = new jyb();
            getConnectionsManager().sendRequest(d2eVar, new c92(this, (byte) 3));
        }
        if (this.Z && this.c0 != null) {
            getMessagesController().h3(this.classGuid, this.d0, true);
        }
        if (this.b0 != null) {
            this.Q.clear();
            ArrayList arrayList = this.R;
            arrayList.clear();
            for (int i = 0; i < this.b0.usernames.size(); i++) {
                if (this.b0.usernames.get(i).active) {
                    arrayList.add(this.b0.usernames.get(i));
                }
            }
            for (int i2 = 0; i2 < this.b0.usernames.size(); i2++) {
                if (!this.b0.usernames.get(i2).active) {
                    arrayList.add(this.b0.usernames.get(i2));
                }
            }
            if (this.u0) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (((wad) arrayList.get(size)).editable) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        getNotificationCenter().b(this, jq7.V);
        getNotificationCenter().b(this, jq7.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, jq7.V);
        getNotificationCenter().n(this, jq7.A1);
        pm.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        pm.a3(getParentActivity(), this.classGuid);
        nlb nlbVar = this.c0;
        if (nlbVar != null) {
            cvb cvbVar = nlbVar.exported_invite;
            this.p0 = cvbVar;
            this.K.setLink(cvbVar == null ? null : cvbVar.link);
            this.K.c(this.p0, this.d0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            dc6 dc6Var = this.k0;
            if (dc6Var != null && dc6Var.getChildCount() > 0 && (this.k0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(eve.v0(null, eve.b6, false));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
            LinearLayout linearLayout = this.y;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.y.getChildAt(i);
                    if (childAt instanceof nb) {
                        nb nbVar = (nb) childAt;
                        nbVar.d.o(nbVar.f);
                        nbVar.a.invalidate();
                    }
                }
            }
            ou5 ou5Var = this.t0;
            if (ou5Var != null) {
                ou5Var.updateColors();
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    public final void p0() {
        if (this.N == null) {
            return;
        }
        if (this.Z || this.g0 || !getUserConfig().p()) {
            mse mseVar = this.d;
            int i = eve.v6;
            mseVar.setTag(Integer.valueOf(i));
            fwe.X(this.d.getTextView(), i, null);
            uba ubaVar = this.N;
            if (this.r0) {
                ubaVar.setVisibility(8);
            } else {
                ubaVar.setVisibility(0);
            }
            this.i0.setVisibility(8);
            this.y.setVisibility(8);
            this.H.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z = this.e0;
            mse mseVar2 = this.d;
            boolean z2 = this.Z;
            if (z) {
                mseVar2.setText(md6.M0(z2 ? 2131752256 : 2131752191, null));
                this.e.setText(this.Z ? md6.M0(2131752334, null) : md6.M0(2131752316, null));
            } else {
                mseVar2.setText(md6.M0(z2 ? 2131748245 : 2131748242, null));
                this.e.setText(this.Z ? md6.M0(2131752334, null) : md6.M0(2131752316, null));
            }
            this.I.setVisibility(this.Z ? 8 : 0);
            this.J.setVisibility(this.Z ? 0 : 8);
            this.U.setVisibility(0);
            this.L.setVisibility(0);
            this.M.setVisibility(0);
            this.H.setPadding(0, 0, 0, this.Z ? 0 : pm.M(7.0f));
            s66 s66Var = this.K;
            cvb cvbVar = this.p0;
            s66Var.setLink(cvbVar != null ? cvbVar.link : null);
            this.K.c(this.p0, this.d0);
            i92 i92Var = this.h;
            i92Var.setVisibility((this.Z || i92Var.a.length() == 0) ? 8 : 0);
            nlb P0 = getMessagesController().P0(this.d0);
            this.M.setText(md6.M0((P0 != null && P0.paid_media_allowed && lc2.V(getMessagesController().O0(Long.valueOf(this.d0)))) ? 2131748299 : 2131748300, null));
        } else {
            this.d.setText(md6.M0(2131752476, null));
            mse mseVar3 = this.d;
            int i2 = eve.j7;
            mseVar3.setTag(Integer.valueOf(i2));
            fwe.X(this.d.getTextView(), i2, null);
            this.H.setVisibility(8);
            this.h.setVisibility(8);
            this.N.setVisibility(8);
            this.i0.setVisibility(0);
            boolean z3 = this.h0;
            dc6 dc6Var = this.k0;
            if (z3) {
                dc6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                dc6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        }
        this.w.a(!this.Z);
        this.x.a(this.Z);
        this.b.clearFocus();
        k92 k92Var = this.Y;
        if (k92Var != null) {
            k92Var.setVisibility((!this.e0 || this.Z) ? 0 : 8);
            k92 k92Var2 = this.Y;
            nlb nlbVar = this.c0;
            k92Var2.c((nlbVar == null || nlbVar.linked_chat_id == 0 || this.e0) ? false : true);
        }
        l92 l92Var = this.O;
        if (l92Var != null) {
            l92Var.setVisibility((this.Z || this.R.isEmpty()) ? 8 : 0);
        }
        if (this.u0) {
            for (int i3 = 0; i3 < this.n.getChildCount(); i3++) {
                View childAt = this.n.getChildAt(i3);
                childAt.setVisibility(childAt == this.O ? 0 : 8);
            }
        }
        h0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
