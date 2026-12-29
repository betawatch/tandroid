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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ob2 extends e implements ax7 {
    public LinearLayout H;
    public LinearLayout I;
    public LinearLayout J;
    public jc6 K;
    public pie L;
    public fje M;
    public tma N;
    public nb2 O;
    public boolean P;
    public final ArrayList Q;
    public final ArrayList R;
    public jg1 S;
    public final ArrayList T;
    public LinearLayout U;
    public bm5 V;
    public tie W;
    public fje X;
    public lb2 Y;
    public boolean Z;
    public ib2 a;
    public boolean a0;
    public l7 b;
    public bxb b0;
    public EditTextBoldCursor c;
    public dxb c0;
    public fje d;
    public long d0;
    public bm5 e;
    public boolean e0;
    public bm5 f;
    public boolean f0;
    public boolean g0;
    public jb2 h;
    public boolean h0;
    public tma i0;
    public final ArrayList j0;
    public th6 k0;
    public int l0;
    public String m0;
    public t1 n;
    public bz1 n0;
    public boolean o0;
    public o2c p0;
    public boolean q0;
    public jva r;
    public final boolean r0;
    public LinearLayout s;
    public final HashMap s0;
    public c06 t0;
    public boolean u0;
    public final db2 v0;
    public oc9 w;
    public Boolean w0;
    public oc9 x;
    public boolean x0;
    public LinearLayout y;

    public ob2(long j, boolean z) {
        super(null);
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.T = new ArrayList();
        this.g0 = true;
        this.j0 = new ArrayList();
        this.s0 = new HashMap();
        this.v0 = new db2(this, (byte) 5);
        this.x0 = false;
        this.d0 = j;
        this.r0 = z;
    }

    public static boolean m0(bxb bxbVar) {
        ArrayList<a4d> arrayList;
        if (bxbVar != null && (arrayList = bxbVar.usernames) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                a4d a4dVar = arrayList.get(i);
                i++;
                a4d a4dVar2 = a4dVar;
                if (a4dVar2 != null && !a4dVar2.editable) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.D6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.b7));
        hashSet.add(Integer.valueOf(yle.a7));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.q6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        Object[] objArr = 0;
        this.simpleActionBar.setActionBarMenuOnItemClick(new hb2(this, context, (byte) 0));
        if (!this.u0) {
            this.r = this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
        }
        this.n = new t1(context, (byte) 12);
        this.a = new ib2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, euh.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z = this.u0;
        boolean z2 = this.r0;
        if (z) {
            this.simpleActionBar.setTitle(fj6.M0(2131752372, null));
        } else if (z2) {
            this.simpleActionBar.setTitle(fj6.M0(2131743345, null));
        } else {
            boolean z3 = this.e0;
            gva gvaVar = this.simpleActionBar;
            if (z3) {
                gvaVar.setTitle(fj6.M0(2131752222, null));
            } else {
                gvaVar.setTitle(fj6.M0(2131749042, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, euh.o(-1, -2));
        bm5 bm5Var = new bm5(context, 23);
        this.f = bm5Var;
        bm5Var.setHeight(46);
        boolean z4 = this.e0;
        bm5 bm5Var2 = this.f;
        if (z4) {
            bm5Var2.setText(fj6.M0(2131752200, null));
        } else {
            bm5Var2.setText(fj6.M0(2131749033, null));
        }
        this.s.addView(this.f);
        oc9 oc9Var = new oc9(context, false);
        this.x = oc9Var;
        if (this.e0) {
            oc9Var.b(fj6.M0(2131752258, null), fj6.M0(2131752257, null), false, this.Z);
        } else {
            oc9Var.b(fj6.M0(2131748247, null), fj6.M0(2131748246, null), false, this.Z);
        }
        this.s.addView(this.x, euh.o(-1, -2));
        this.x.setOnClickListener(new gb2(this, b));
        oc9 oc9Var2 = new oc9(context, false);
        this.w = oc9Var2;
        if (this.e0) {
            oc9Var2.b(fj6.M0(2131752247, null), fj6.M0(2131752244, null), false, !this.Z);
        } else {
            oc9Var2.b(fj6.M0(2131748244, null), fj6.M0(2131748243, null), false, !this.Z);
        }
        this.s.addView(this.w, euh.o(-1, -2));
        this.w.setOnClickListener(new gb2(this, (byte) 2));
        tma tmaVar = new tma(context, (y69) null);
        this.N = tmaVar;
        this.n.addView(tmaVar, euh.o(-1, -2));
        if (z2) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.N.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.H = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.H, euh.o(-1, -2));
        bm5 bm5Var3 = new bm5(context, 23);
        this.e = bm5Var3;
        this.H.addView(bm5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.I = linearLayout3;
        linearLayout3.setOrientation(0);
        this.H.addView(this.I, euh.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().S2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i = yle.B6;
        ane.D(editTextBoldCursor2, i, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i2 = yle.A6;
        ane.X(editTextBoldCursor3, i2, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.I.addView(this.c, euh.o(-2, 36));
        l7 l7Var = new l7(b, context, this);
        this.b = l7Var;
        l7Var.setTextSize(1, 18.0f);
        ane.D(this.b, i, null);
        ane.X(this.b, i2, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(fj6.M0(2131752190, null));
        ane.v(this.b, i2, null);
        this.b.setCursorSize(nm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.I.addView(this.b, euh.o(-1, 36));
        this.b.addTextChangedListener(new u(this, (byte) 14));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.J = linearLayout4;
        linearLayout4.setOrientation(1);
        this.H.addView(this.J, euh.o(-1, -2));
        jc6 jc6Var = new jc6(context, this, null, true, qe2.T(this.b0));
        this.K = jc6Var;
        jc6Var.setDelegate(new c57(this, context, objArr == true ? 1 : 0, (byte) 16));
        this.K.e(0, null, false);
        this.J.addView(this.K);
        jb2 jb2Var = new jb2(this, context, this.resourceProvider);
        this.h = jb2Var;
        jb2Var.setBottomPadding(6);
        this.n.addView(this.h, euh.o(-2, -2));
        fje fjeVar = new fje(12, this.resourceProvider, context);
        this.d = fjeVar;
        fjeVar.setImportantForAccessibility(1);
        this.n.addView(this.d, euh.o(-1, -2));
        th6 th6Var = new th6(context);
        this.k0 = th6Var;
        this.n.addView(th6Var, euh.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, euh.o(-1, -2));
        tma tmaVar2 = new tma(context, (y69) null);
        this.i0 = tmaVar2;
        this.n.addView(tmaVar2, euh.o(-1, -2));
        t1 t1Var = this.n;
        nb2 nb2Var = new nb2(this, context);
        this.O = nb2Var;
        t1Var.addView(nb2Var, euh.o(-1, -2));
        this.O.setVisibility((this.Z || this.R.isEmpty()) ? 8 : 0);
        pie pieVar = new pie(context);
        this.L = pieVar;
        pieVar.o(R.drawable.msg_link2, fj6.M0(2131748301, null), false);
        this.L.setOnClickListener(new gb2(this, (byte) 3));
        this.n.addView(this.L, euh.o(-1, -2));
        fje fjeVar2 = new fje(12, this.resourceProvider, context);
        this.M = fjeVar2;
        this.n.addView(fjeVar2, euh.o(-1, -2));
        lb2 lb2Var = new lb2(this, context, this.b0, context, (byte) 0);
        this.Y = lb2Var;
        dxb dxbVar = this.c0;
        lb2Var.c((dxbVar == null || dxbVar.linked_chat_id == 0 || this.e0) ? false : true);
        lb2 lb2Var2 = this.Y;
        dxb dxbVar2 = this.c0;
        fje fjeVar3 = lb2Var2.e;
        boolean V = qe2.V(lb2Var2.n);
        boolean t0 = qe2.t0(lb2Var2.n);
        if (dxbVar2 == null || dxbVar2.guard_bot_id == 0) {
            fjeVar3.setText(fj6.M0(V ? 2131752227 : t0 ? 2131749045 : 2131749048, null));
        } else {
            fjeVar3.setText(nm.R2(fj6.a0(null, null, V ? 2131752226 : t0 ? 2131749044 : 2131749047, "@" + gj3.q(mk7.w1(t9f.w0).b2(Long.valueOf(dxbVar2.guard_bot_id)))), yle.Rl, null, new va5(dxbVar2, this, (byte) 27), false));
        }
        this.n.addView(this.Y);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.U = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.U);
        bm5 bm5Var4 = new bm5(context, 23);
        this.V = bm5Var4;
        bm5Var4.setHeight(46);
        this.V.setText(fj6.M0(2131745392, null));
        this.U.addView(this.V, euh.o(-1, -2));
        tie tieVar = new tie(context);
        this.W = tieVar;
        tieVar.f(fj6.M0(2131745590, null), this.f0, false);
        this.W.setOnClickListener(new gb2(this, (byte) 4));
        this.U.addView(this.W, euh.o(-1, -2));
        this.X = new fje(12, this.resourceProvider, context);
        if (!this.e0 || qe2.n0(this.b0)) {
            this.X.setText(fj6.M0(2131745588, null));
        } else {
            this.X.setText(fj6.M0(2131745589, null));
        }
        this.U.addView(this.X, euh.o(-1, -2));
        String K = qe2.K(this.b0, true);
        if (!this.Z && K != null) {
            this.q0 = true;
            this.b.setText(K);
            this.b.setSelection(K.length());
            this.q0 = false;
        }
        q0();
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.V) {
            dxb dxbVar = (dxb) objArr[0];
            if (dxbVar.id == this.d0) {
                this.c0 = dxbVar;
                this.p0 = dxbVar.exported_invite;
                q0();
                return;
            }
            return;
        }
        if (i == ex7.A1) {
            if ((-this.d0) == ((Long) objArr[0]).longValue()) {
                lr5 lr5Var = this.parentLayout;
                if (lr5Var == null || lr5Var.getLastFragment() != this) {
                    removeSelfFromStack();
                } else {
                    finishFragment();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final m8a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = yle.c6;
        arrayList.add(new cne((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne((View) null, 4, new Class[]{nke.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.j7));
        arrayList.add(new cne((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = yle.X5;
        arrayList.add(new cne(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.H, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.W, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.W, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.G6));
        arrayList.add(new cne(this.W, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.H6));
        arrayList.add(new cne(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.k0, 0, new Class[]{th6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bne) null, yle.b6));
        arrayList.add(new cne(this.w, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.x, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.L, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        boolean z;
        jva jvaVar = this.r;
        if (jvaVar == null) {
            return;
        }
        if (!this.Z && this.b.length() <= 0) {
            z = false;
            ArrayList arrayList = this.R;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    a4d a4dVar = (a4d) arrayList.get(i);
                    if (a4dVar == null || !a4dVar.active || TextUtils.isEmpty(a4dVar.username)) {
                    }
                }
            }
            jvaVar.a(z, true);
        }
        z = true;
        jvaVar.a(z, true);
    }

    public final void k0(String str) {
        if (str == null || str.length() <= 0) {
            this.h.setVisibility(8);
        } else {
            this.h.setVisibility(0);
        }
        bz1 bz1Var = this.n0;
        if (bz1Var != null) {
            nm.r(bz1Var);
            this.n0 = null;
            this.m0 = null;
            if (this.l0 != 0) {
                getConnectionsManager().cancelRequest(this.l0, true);
            }
        }
        this.o0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.h.setText(fj6.M0(2131748545, null));
                this.h.setTextColorByKey(yle.j7);
                return;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    boolean z = this.e0;
                    jb2 jb2Var = this.h;
                    if (z) {
                        jb2Var.setText(fj6.M0(2131748541, null));
                    } else {
                        jb2Var.setText(fj6.M0(2131748540, null));
                    }
                    this.h.setTextColorByKey(yle.j7);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.h.setText(fj6.M0(2131748545, null));
                    this.h.setTextColorByKey(yle.j7);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            boolean z2 = this.e0;
            jb2 jb2Var2 = this.h;
            if (z2) {
                jb2Var2.setText(fj6.M0(2131748543, null));
            } else {
                jb2Var2.setText(fj6.M0(2131748542, null));
            }
            this.h.setTextColorByKey(yle.j7);
            return;
        }
        int length = str.length();
        jb2 jb2Var3 = this.h;
        if (length > 32) {
            jb2Var3.setText(fj6.M0(2131748544, null));
            this.h.setTextColorByKey(yle.j7);
            return;
        }
        jb2Var3.setText(fj6.M0(2131748558, null));
        this.h.setTextColorByKey(yle.z6);
        this.m0 = str;
        bz1 bz1Var2 = new bz1(this, str, (byte) 27);
        this.n0 = bz1Var2;
        nm.i3(bz1Var2, 300L);
    }

    public final void l0(boolean z) {
        zzd zzdVar = new zzd();
        zzdVar.legacy_revoke_permanent = true;
        zzdVar.peer = getMessagesController().n1(-this.d0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(zzdVar, new la1(this, z, (byte) 3)), this.classGuid);
    }

    public final void n0() {
        boolean z;
        ArrayList<a4d> arrayList;
        nm.i3(this.v0, 200L);
        if (getParentActivity() != null) {
            final byte b = 1;
            String K = qe2.K(this.b0, true);
            final byte b2 = 0;
            if (!this.Z) {
                l7 l7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(l7Var.getText().toString()) : l7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.o0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        nm.E3(this.h);
                        p0(false);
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
                if (!qe2.T(this.b0)) {
                    getMessagesController().R(getParentActivity(), this.d0, this, new wm7(this) { // from class: eb2
                        public final /* synthetic */ ob2 b;

                        {
                            this.b = this;
                        }

                        @Override // wm7
                        public final void run(long j) {
                            byte b4 = b;
                            ob2 ob2Var = this.b;
                            switch (b4) {
                                case 0:
                                    if (j != 0) {
                                        ob2Var.d0 = j;
                                        ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(j));
                                        ob2Var.n0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (j != 0) {
                                        ob2Var.d0 = j;
                                        ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(j));
                                        ob2Var.n0();
                                        break;
                                    }
                                    break;
                                default:
                                    if (j != 0) {
                                        ob2Var.d0 = j;
                                        ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(j));
                                        mk7 messagesController = ob2Var.getMessagesController();
                                        long j2 = -ob2Var.d0;
                                        bxb bxbVar = ob2Var.b0;
                                        boolean z2 = ob2Var.f0;
                                        bxbVar.noforwards = z2;
                                        messagesController.w5(j2, 0, z2, null);
                                        ob2Var.n0();
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, null);
                    return;
                }
                mk7 messagesController = getMessagesController();
                long j = this.d0;
                db2 db2Var = new db2(this, b);
                db2 db2Var2 = new db2(this, b3);
                messagesController.getClass();
                zud zudVar = new zud();
                zudVar.channel = messagesController.j1(j);
                zudVar.username = obj;
                messagesController.getConnectionsManager().sendRequest(zudVar, new mf7(messagesController, j, obj, db2Var, this, zudVar, db2Var2), 64);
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
                    a4d a4dVar = this.b0.usernames.get(i);
                    if (a4dVar != null && a4dVar.active && !a4dVar.editable) {
                        z2 = true;
                    }
                }
                if (z2) {
                    zsd zsdVar = new zsd();
                    zsdVar.channel = mk7.k1(this.b0);
                    getConnectionsManager().sendRequest(zsdVar, new cb2(this, b3));
                } else {
                    this.x0 = false;
                }
                z = !z2;
            }
            if (z) {
                bxb bxbVar = this.b0;
                if (bxbVar.noforwards != this.f0) {
                    if (!qe2.T(bxbVar)) {
                        p0(true);
                        getMessagesController().R(getParentActivity(), this.d0, this, new wm7(this) { // from class: eb2
                            public final /* synthetic */ ob2 b;

                            {
                                this.b = this;
                            }

                            @Override // wm7
                            public final void run(long j2) {
                                byte b4 = b3;
                                ob2 ob2Var = this.b;
                                switch (b4) {
                                    case 0:
                                        if (j2 != 0) {
                                            ob2Var.d0 = j2;
                                            ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(j2));
                                            ob2Var.n0();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (j2 != 0) {
                                            ob2Var.d0 = j2;
                                            ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(j2));
                                            ob2Var.n0();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (j2 != 0) {
                                            ob2Var.d0 = j2;
                                            ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(j2));
                                            mk7 messagesController2 = ob2Var.getMessagesController();
                                            long j22 = -ob2Var.d0;
                                            bxb bxbVar2 = ob2Var.b0;
                                            boolean z22 = ob2Var.f0;
                                            bxbVar2.noforwards = z22;
                                            messagesController2.w5(j22, 0, z22, null);
                                            ob2Var.n0();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, null);
                        return;
                    }
                    mk7 messagesController2 = getMessagesController();
                    long j2 = -this.d0;
                    bxb bxbVar2 = this.b0;
                    boolean z3 = this.f0;
                    bxbVar2.noforwards = z3;
                    messagesController2.w5(j2, 0, z3, null);
                }
                if (this.Y != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.e0 && !qe2.T(this.b0)) {
                        lb2 lb2Var = this.Y;
                        if (lb2Var.f || lb2Var.h) {
                            getMessagesController().R(getParentActivity(), this.d0, this, new wm7(this) { // from class: eb2
                                public final /* synthetic */ ob2 b;

                                {
                                    this.b = this;
                                }

                                @Override // wm7
                                public final void run(long j22) {
                                    byte b4 = b2;
                                    ob2 ob2Var = this.b;
                                    switch (b4) {
                                        case 0:
                                            if (j22 != 0) {
                                                ob2Var.d0 = j22;
                                                ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(j22));
                                                ob2Var.n0();
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (j22 != 0) {
                                                ob2Var.d0 = j22;
                                                ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(j22));
                                                ob2Var.n0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (j22 != 0) {
                                                ob2Var.d0 = j22;
                                                ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(j22));
                                                mk7 messagesController22 = ob2Var.getMessagesController();
                                                long j222 = -ob2Var.d0;
                                                bxb bxbVar22 = ob2Var.b0;
                                                boolean z22 = ob2Var.f0;
                                                bxbVar22.noforwards = z22;
                                                messagesController22.w5(j222, 0, z22, null);
                                                ob2Var.n0();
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
                        mk7 messagesController3 = getMessagesController();
                        long j3 = this.d0;
                        bxb bxbVar3 = this.b0;
                        boolean z4 = this.Y.f;
                        bxbVar3.join_to_send = z4;
                        messagesController3.getClass();
                        pud pudVar = new pud();
                        pudVar.channel = messagesController3.j1(j3);
                        pudVar.enabled = z4;
                        Object obj2 = null;
                        messagesController3.getConnectionsManager().sendRequest(pudVar, new oe5(messagesController3, obj2, obj2, (byte) 25), 64);
                    }
                    if (this.b0.join_request != this.Y.h || this.a0) {
                        mk7 messagesController4 = getMessagesController();
                        long j4 = this.d0;
                        bxb bxbVar4 = this.b0;
                        boolean z5 = this.Y.h;
                        bxbVar4.join_request = z5;
                        messagesController4.v5(j4, 0L, z5, this.a0, false, null, null);
                    }
                }
                finishFragment();
            }
        }
    }

    public final void o0() {
        if (getParentActivity() == null) {
            return;
        }
        kb6 kb6Var = new kb6(2, this.currentAccount, null, getParentActivity(), this);
        kb6Var.p2 = this.e0;
        kb6Var.B2 = new db2(this, (byte) 0);
        showDialog(kb6Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        l7 l7Var;
        super.onBecomeFullyVisible();
        if (!this.r0 || (l7Var = this.b) == null) {
            return;
        }
        l7Var.requestFocus();
        nm.J3(this.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0049, code lost:
    
        if (r0 == null) goto L10;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        bxb O0 = getMessagesController().O0(Long.valueOf(this.d0));
        this.b0 = O0;
        if (O0 == null) {
            bxb S = getMessagesStorage().S(this.d0);
            this.b0 = S;
            if (S != null) {
                getMessagesController().f4(this.b0, true);
                if (this.c0 == null) {
                    dxb J0 = getMessagesStorage().J0(this.d0, qe2.T(this.b0), new CountDownLatch(1), false, false, 0);
                    this.c0 = J0;
                }
            }
            return false;
        }
        boolean z = this.r0;
        this.Z = (z || qe2.t0(this.b0)) ? false : true;
        this.e0 = qe2.T(this.b0) && !this.b0.megagroup;
        bxb bxbVar = this.b0;
        this.f0 = bxbVar.noforwards;
        if ((z && !qe2.t0(bxbVar)) || (this.Z && this.b0.creator)) {
            wsd wsdVar = new wsd();
            wsdVar.username = "1";
            wsdVar.channel = new a5c();
            getConnectionsManager().sendRequest(wsdVar, new cb2(this, (byte) 3));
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
                    if (((a4d) arrayList.get(size)).editable) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        getNotificationCenter().b(this, ex7.V);
        getNotificationCenter().b(this, ex7.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.V);
        getNotificationCenter().n(this, ex7.A1);
        nm.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        nm.a3(getParentActivity(), this.classGuid);
        dxb dxbVar = this.c0;
        if (dxbVar != null) {
            o2c o2cVar = dxbVar.exported_invite;
            this.p0 = o2cVar;
            this.K.setLink(o2cVar == null ? null : o2cVar.link);
            this.K.c(this.p0, this.d0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            th6 th6Var = this.k0;
            if (th6Var != null && th6Var.getChildCount() > 0 && (this.k0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(yle.v0(null, yle.b6, false));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
            LinearLayout linearLayout = this.y;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.y.getChildAt(i);
                    if (childAt instanceof lb) {
                        lb lbVar = (lb) childAt;
                        lbVar.d.o(lbVar.f);
                        lbVar.a.invalidate();
                    }
                }
            }
            c06 c06Var = this.t0;
            if (c06Var != null) {
                c06Var.updateColors();
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    public final void p0(boolean z) {
        if (!z) {
            nm.r(this.v0);
        }
        jva jvaVar = this.r;
        if (jvaVar != null) {
            jvaVar.b(z);
        }
    }

    public final void q0() {
        if (this.N == null) {
            return;
        }
        if (this.Z || this.g0 || !getUserConfig().p()) {
            fje fjeVar = this.d;
            int i = yle.v6;
            fjeVar.setTag(Integer.valueOf(i));
            ane.X(this.d.getTextView(), i, null);
            tma tmaVar = this.N;
            if (this.r0) {
                tmaVar.setVisibility(8);
            } else {
                tmaVar.setVisibility(0);
            }
            this.i0.setVisibility(8);
            this.y.setVisibility(8);
            this.H.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z = this.e0;
            fje fjeVar2 = this.d;
            boolean z2 = this.Z;
            if (z) {
                fjeVar2.setText(fj6.M0(z2 ? 2131752256 : 2131752191, null));
                this.e.setText(this.Z ? fj6.M0(2131752334, null) : fj6.M0(2131752316, null));
            } else {
                fjeVar2.setText(fj6.M0(z2 ? 2131748245 : 2131748242, null));
                this.e.setText(this.Z ? fj6.M0(2131752334, null) : fj6.M0(2131752316, null));
            }
            this.I.setVisibility(this.Z ? 8 : 0);
            this.J.setVisibility(this.Z ? 0 : 8);
            this.U.setVisibility(0);
            this.L.setVisibility(0);
            this.M.setVisibility(0);
            this.H.setPadding(0, 0, 0, this.Z ? 0 : nm.M(7.0f));
            jc6 jc6Var = this.K;
            o2c o2cVar = this.p0;
            jc6Var.setLink(o2cVar != null ? o2cVar.link : null);
            this.K.c(this.p0, this.d0);
            jb2 jb2Var = this.h;
            jb2Var.setVisibility((this.Z || jb2Var.a.length() == 0) ? 8 : 0);
            dxb P0 = getMessagesController().P0(this.d0);
            this.M.setText(fj6.M0((P0 != null && P0.paid_media_allowed && qe2.V(getMessagesController().O0(Long.valueOf(this.d0)))) ? 2131748299 : 2131748300, null));
        } else {
            this.d.setText(fj6.M0(2131752476, null));
            fje fjeVar3 = this.d;
            int i2 = yle.j7;
            fjeVar3.setTag(Integer.valueOf(i2));
            ane.X(this.d.getTextView(), i2, null);
            this.H.setVisibility(8);
            this.h.setVisibility(8);
            this.N.setVisibility(8);
            this.i0.setVisibility(0);
            boolean z3 = this.h0;
            th6 th6Var = this.k0;
            if (z3) {
                th6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                th6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        }
        this.w.a(!this.Z);
        this.x.a(this.Z);
        this.b.clearFocus();
        lb2 lb2Var = this.Y;
        if (lb2Var != null) {
            lb2Var.setVisibility((!this.e0 || this.Z) ? 0 : 8);
            lb2 lb2Var2 = this.Y;
            dxb dxbVar = this.c0;
            lb2Var2.c((dxbVar == null || dxbVar.linked_chat_id == 0 || this.e0) ? false : true);
        }
        nb2 nb2Var = this.O;
        if (nb2Var != null) {
            nb2Var.setVisibility((this.Z || this.R.isEmpty()) ? 8 : 0);
        }
        if (this.u0) {
            for (int i3 = 0; i3 < this.n.getChildCount(); i3++) {
                View childAt = this.n.getChildAt(i3);
                childAt.setVisibility(childAt == this.O ? 0 : 8);
            }
        }
        j0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
