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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pd2 extends e implements m28 {
    public LinearLayout H;
    public LinearLayout I;
    public LinearLayout J;
    public hi6 K;
    public ymd L;
    public ond M;
    public iua N;
    public od2 O;
    public boolean P;
    public final ArrayList Q;
    public final ArrayList R;
    public ph1 S;
    public final ArrayList T;
    public LinearLayout U;
    public mr5 V;
    public cnd W;
    public ond X;
    public md2 Y;
    public boolean Z;
    public id2 a;
    public boolean a0;
    public n7 b;
    public TLRPC.Chat b0;
    public EditTextBoldCursor c;
    public TLRPC.ChatFull c0;
    public ond d;
    public long d0;
    public mr5 e;
    public boolean e0;
    public mr5 f;
    public boolean f0;
    public boolean g0;
    public kd2 h;
    public boolean h0;
    public iua i0;
    public final ArrayList j0;
    public tn6 k0;
    public int l0;
    public String m0;
    public t1 n;
    public u02 n0;
    public boolean o0;
    public TLRPC.TL_chatInviteExported p0;
    public boolean q0;
    public r3b r;
    public final boolean r0;
    public LinearLayout s;
    public final HashMap s0;
    public q56 t0;
    public boolean u0;
    public final dd2 v0;
    public wi9 w;
    public Boolean w0;
    public wi9 x;
    public boolean x0;
    public LinearLayout y;

    public pd2(long j, boolean z) {
        super(null);
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.T = new ArrayList();
        this.g0 = true;
        this.j0 = new ArrayList();
        this.s0 = new HashMap();
        this.v0 = new dd2(this, (byte) 5);
        this.x0 = false;
        this.d0 = j;
        this.r0 = z;
    }

    public static boolean m0(TLRPC.Chat chat) {
        ArrayList<uec> arrayList;
        if (chat != null && (arrayList = chat.usernames) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                uec uecVar = arrayList.get(i);
                i++;
                uec uecVar2 = uecVar;
                if (uecVar2 != null && !uecVar2.editable) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.g6));
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.s6));
        hashSet.add(Integer.valueOf(fqd.D6));
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.b7));
        hashSet.add(Integer.valueOf(fqd.a7));
        hashSet.add(Integer.valueOf(fqd.V6));
        hashSet.add(Integer.valueOf(fqd.q6));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new hd2(this, context));
        if (!this.u0) {
            this.r = this.simpleActionBar.D(1, oo6.M0(2131745508, null), null, null);
        }
        this.n = new t1(context, (byte) 9);
        this.a = new id2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, hyg.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z = this.u0;
        boolean z2 = this.r0;
        if (z) {
            this.simpleActionBar.setTitle(oo6.M0(2131752372, null));
        } else if (z2) {
            this.simpleActionBar.setTitle(oo6.M0(2131743379, null));
        } else {
            boolean z3 = this.e0;
            o3b o3bVar = this.simpleActionBar;
            if (z3) {
                o3bVar.setTitle(oo6.M0(2131752222, null));
            } else {
                o3bVar.setTitle(oo6.M0(2131749042, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, hyg.o(-1, -2));
        mr5 mr5Var = new mr5(context, 23);
        this.f = mr5Var;
        mr5Var.setHeight(46);
        boolean z4 = this.e0;
        mr5 mr5Var2 = this.f;
        if (z4) {
            mr5Var2.setText(oo6.M0(2131752200, null));
        } else {
            mr5Var2.setText(oo6.M0(2131749033, null));
        }
        this.s.addView(this.f);
        wi9 wi9Var = new wi9(context, false);
        this.x = wi9Var;
        if (this.e0) {
            wi9Var.b(oo6.M0(2131752258, null), oo6.M0(2131752257, null), false, this.Z);
        } else {
            wi9Var.b(oo6.M0(2131748280, null), oo6.M0(2131748279, null), false, this.Z);
        }
        this.s.addView(this.x, hyg.o(-1, -2));
        this.x.setOnClickListener(new gd2(this, b));
        wi9 wi9Var2 = new wi9(context, false);
        this.w = wi9Var2;
        if (this.e0) {
            wi9Var2.b(oo6.M0(2131752247, null), oo6.M0(2131752244, null), false, !this.Z);
        } else {
            wi9Var2.b(oo6.M0(2131748277, null), oo6.M0(2131748276, null), false, !this.Z);
        }
        this.s.addView(this.w, hyg.o(-1, -2));
        this.w.setOnClickListener(new gd2(this, (byte) 2));
        iua iuaVar = new iua(context, (dd9) null);
        this.N = iuaVar;
        this.n.addView(iuaVar, hyg.o(-1, -2));
        if (z2) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.N.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.H = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.H, hyg.o(-1, -2));
        mr5 mr5Var3 = new mr5(context, 23);
        this.e = mr5Var3;
        this.H.addView(mr5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.I = linearLayout3;
        linearLayout3.setOrientation(0);
        this.H.addView(this.I, hyg.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().S2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i = fqd.B6;
        hrd.D(editTextBoldCursor2, i, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i2 = fqd.A6;
        hrd.X(editTextBoldCursor3, i2, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.I.addView(this.c, hyg.o(-2, 36));
        n7 n7Var = new n7(b, context, this);
        this.b = n7Var;
        n7Var.setTextSize(1, 18.0f);
        hrd.D(this.b, i, null);
        hrd.X(this.b, i2, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(oo6.M0(2131752190, null));
        hrd.v(this.b, i2, null);
        this.b.setCursorSize(an.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.I.addView(this.b, hyg.o(-1, 36));
        this.b.addTextChangedListener(new d7(this, (byte) 11));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.J = linearLayout4;
        linearLayout4.setOrientation(1);
        this.H.addView(this.J, hyg.o(-1, -2));
        hi6 hi6Var = new hi6(context, this, null, true, xg2.T(this.b0));
        this.K = hi6Var;
        hi6Var.setDelegate(new jd2(this, context));
        this.K.e(0, null, false);
        this.J.addView(this.K);
        kd2 kd2Var = new kd2(this, context, this.resourceProvider);
        this.h = kd2Var;
        kd2Var.setBottomPadding(6);
        this.n.addView(this.h, hyg.o(-2, -2));
        ond ondVar = new ond(12, this.resourceProvider, context);
        this.d = ondVar;
        ondVar.setImportantForAccessibility(1);
        this.n.addView(this.d, hyg.o(-1, -2));
        tn6 tn6Var = new tn6(context);
        this.k0 = tn6Var;
        this.n.addView(tn6Var, hyg.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, hyg.o(-1, -2));
        iua iuaVar2 = new iua(context, (dd9) null);
        this.i0 = iuaVar2;
        this.n.addView(iuaVar2, hyg.o(-1, -2));
        t1 t1Var = this.n;
        od2 od2Var = new od2(this, context);
        this.O = od2Var;
        t1Var.addView(od2Var, hyg.o(-1, -2));
        this.O.setVisibility((this.Z || this.R.isEmpty()) ? 8 : 0);
        ymd ymdVar = new ymd(context);
        this.L = ymdVar;
        ymdVar.o(R.drawable.msg_link2, oo6.M0(2131748334, null), false);
        this.L.setOnClickListener(new gd2(this, (byte) 3));
        this.n.addView(this.L, hyg.o(-1, -2));
        ond ondVar2 = new ond(12, this.resourceProvider, context);
        this.M = ondVar2;
        this.n.addView(ondVar2, hyg.o(-1, -2));
        md2 md2Var = new md2(this, context, this.b0, context);
        this.Y = md2Var;
        TLRPC.ChatFull chatFull = this.c0;
        md2Var.c((chatFull == null || chatFull.linked_chat_id == 0 || this.e0) ? false : true);
        md2 md2Var2 = this.Y;
        TLRPC.ChatFull chatFull2 = this.c0;
        ond ondVar3 = md2Var2.e;
        boolean V = xg2.V(md2Var2.n);
        boolean t0 = xg2.t0(md2Var2.n);
        if (chatFull2 == null || chatFull2.guard_bot_id == 0) {
            ondVar3.setText(oo6.M0(V ? 2131752227 : t0 ? 2131749045 : 2131749048, null));
        } else {
            ondVar3.setText(an.R2(oo6.a0(null, null, V ? 2131752226 : t0 ? 2131749044 : 2131749047, "@" + cm3.q(wp7.w1(aee.w0).b2(Long.valueOf(chatFull2.guard_bot_id)))), fqd.Rl, null, new xe5(chatFull2, this, (byte) 27), false));
        }
        this.n.addView(this.Y);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.U = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.U);
        mr5 mr5Var4 = new mr5(context, 23);
        this.V = mr5Var4;
        mr5Var4.setHeight(46);
        this.V.setText(oo6.M0(2131745425, null));
        this.U.addView(this.V, hyg.o(-1, -2));
        cnd cndVar = new cnd(context);
        this.W = cndVar;
        cndVar.f(oo6.M0(2131745623, null), this.f0, false);
        this.W.setOnClickListener(new gd2(this, (byte) 4));
        this.U.addView(this.W, hyg.o(-1, -2));
        this.X = new ond(12, this.resourceProvider, context);
        if (!this.e0 || xg2.n0(this.b0)) {
            this.X.setText(oo6.M0(2131745621, null));
        } else {
            this.X.setText(oo6.M0(2131745622, null));
        }
        this.U.addView(this.X, hyg.o(-1, -2));
        String K = xg2.K(this.b0, true);
        if (!this.Z && K != null) {
            this.q0 = true;
            this.b.setText(K);
            this.b.setSelection(K.length());
            this.q0 = false;
        }
        q0();
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.d0) {
                this.c0 = chatFull;
                this.p0 = chatFull.exported_invite;
                q0();
                return;
            }
            return;
        }
        if (i == q28.A1) {
            if ((-this.d0) == ((Long) objArr[0]).longValue()) {
                ww5 ww5Var = this.parentLayout;
                if (ww5Var == null || ww5Var.getLastFragment() != this) {
                    removeSelfFromStack();
                } else {
                    finishFragment();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mfa getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = fqd.c6;
        arrayList.add(new jrd((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd((View) null, 4, new Class[]{wod.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, fqd.j7));
        arrayList.add(new jrd((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = fqd.X5;
        arrayList.add(new jrd(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(this.H, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(this.W, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.W, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.G6));
        arrayList.add(new jrd(this.W, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.H6));
        arrayList.add(new jrd(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(this.k0, 0, new Class[]{tn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ird) null, fqd.b6));
        arrayList.add(new jrd(this.w, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.x, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.L, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        boolean z;
        r3b r3bVar = this.r;
        if (r3bVar == null) {
            return;
        }
        if (!this.Z && this.b.length() <= 0) {
            z = false;
            ArrayList arrayList = this.R;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    uec uecVar = (uec) arrayList.get(i);
                    if (uecVar == null || !uecVar.active || TextUtils.isEmpty(uecVar.username)) {
                    }
                }
            }
            r3bVar.a(z, true);
        }
        z = true;
        r3bVar.a(z, true);
    }

    public final void k0(String str) {
        if (str == null || str.length() <= 0) {
            this.h.setVisibility(8);
        } else {
            this.h.setVisibility(0);
        }
        u02 u02Var = this.n0;
        if (u02Var != null) {
            an.r(u02Var);
            this.n0 = null;
            this.m0 = null;
            if (this.l0 != 0) {
                getConnectionsManager().cancelRequest(this.l0, true);
            }
        }
        this.o0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.h.setText(oo6.M0(2131748548, null));
                this.h.setTextColorByKey(fqd.j7);
                return;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    boolean z = this.e0;
                    kd2 kd2Var = this.h;
                    if (z) {
                        kd2Var.setText(oo6.M0(2131748544, null));
                    } else {
                        kd2Var.setText(oo6.M0(2131748543, null));
                    }
                    this.h.setTextColorByKey(fqd.j7);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.h.setText(oo6.M0(2131748548, null));
                    this.h.setTextColorByKey(fqd.j7);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            boolean z2 = this.e0;
            kd2 kd2Var2 = this.h;
            if (z2) {
                kd2Var2.setText(oo6.M0(2131748546, null));
            } else {
                kd2Var2.setText(oo6.M0(2131748545, null));
            }
            this.h.setTextColorByKey(fqd.j7);
            return;
        }
        int length = str.length();
        kd2 kd2Var3 = this.h;
        if (length > 32) {
            kd2Var3.setText(oo6.M0(2131748547, null));
            this.h.setTextColorByKey(fqd.j7);
            return;
        }
        kd2Var3.setText(oo6.M0(2131748561, null));
        this.h.setTextColorByKey(fqd.z6);
        this.m0 = str;
        u02 u02Var2 = new u02(this, str, (byte) 27);
        this.n0 = u02Var2;
        an.i3(u02Var2, 300L);
    }

    public final void l0(boolean z) {
        u3d u3dVar = new u3d();
        u3dVar.legacy_revoke_permanent = true;
        u3dVar.peer = getMessagesController().n1(-this.d0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(u3dVar, new ob1((byte) 3, this, z)), this.classGuid);
    }

    public final void n0() {
        boolean z;
        ArrayList<uec> arrayList;
        an.i3(this.v0, 200L);
        if (getParentActivity() != null) {
            final byte b = 1;
            String K = xg2.K(this.b0, true);
            final byte b2 = 0;
            if (!this.Z) {
                n7 n7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(n7Var.getText().toString()) : n7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.o0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        an.E3(this.h);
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
                if (!xg2.T(this.b0)) {
                    getMessagesController().R(getParentActivity(), this.d0, this, new gs7(this) { // from class: ed2
                        public final /* synthetic */ pd2 b;

                        {
                            this.b = this;
                        }

                        @Override // gs7
                        public final void run(long j) {
                            byte b4 = b;
                            pd2 pd2Var = this.b;
                            switch (b4) {
                                case 0:
                                    if (j != 0) {
                                        pd2Var.d0 = j;
                                        pd2Var.b0 = pd2Var.getMessagesController().O0(Long.valueOf(j));
                                        pd2Var.n0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (j != 0) {
                                        pd2Var.d0 = j;
                                        pd2Var.b0 = pd2Var.getMessagesController().O0(Long.valueOf(j));
                                        pd2Var.n0();
                                        break;
                                    }
                                    break;
                                default:
                                    if (j != 0) {
                                        pd2Var.d0 = j;
                                        pd2Var.b0 = pd2Var.getMessagesController().O0(Long.valueOf(j));
                                        wp7 messagesController = pd2Var.getMessagesController();
                                        long j2 = -pd2Var.d0;
                                        TLRPC.Chat chat = pd2Var.b0;
                                        boolean z2 = pd2Var.f0;
                                        chat.noforwards = z2;
                                        messagesController.y5(j2, 0, z2, null);
                                        pd2Var.n0();
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, null);
                    return;
                }
                wp7 messagesController = getMessagesController();
                long j = this.d0;
                dd2 dd2Var = new dd2(this, b);
                dd2 dd2Var2 = new dd2(this, b3);
                messagesController.getClass();
                tyc tycVar = new tyc();
                tycVar.channel = messagesController.j1(j);
                tycVar.username = obj;
                messagesController.getConnectionsManager().sendRequest(tycVar, new qm7(messagesController, j, obj, dd2Var, this, tycVar, dd2Var2), 64);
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
                    uec uecVar = this.b0.usernames.get(i);
                    if (uecVar != null && uecVar.active && !uecVar.editable) {
                        z2 = true;
                    }
                }
                if (z2) {
                    twc twcVar = new twc();
                    twcVar.channel = wp7.k1(this.b0);
                    getConnectionsManager().sendRequest(twcVar, new cd2(this, b3));
                } else {
                    this.x0 = false;
                }
                z = !z2;
            }
            if (z) {
                TLRPC.Chat chat = this.b0;
                if (chat.noforwards != this.f0) {
                    if (!xg2.T(chat)) {
                        p0(true);
                        getMessagesController().R(getParentActivity(), this.d0, this, new gs7(this) { // from class: ed2
                            public final /* synthetic */ pd2 b;

                            {
                                this.b = this;
                            }

                            @Override // gs7
                            public final void run(long j2) {
                                byte b4 = b3;
                                pd2 pd2Var = this.b;
                                switch (b4) {
                                    case 0:
                                        if (j2 != 0) {
                                            pd2Var.d0 = j2;
                                            pd2Var.b0 = pd2Var.getMessagesController().O0(Long.valueOf(j2));
                                            pd2Var.n0();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (j2 != 0) {
                                            pd2Var.d0 = j2;
                                            pd2Var.b0 = pd2Var.getMessagesController().O0(Long.valueOf(j2));
                                            pd2Var.n0();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (j2 != 0) {
                                            pd2Var.d0 = j2;
                                            pd2Var.b0 = pd2Var.getMessagesController().O0(Long.valueOf(j2));
                                            wp7 messagesController2 = pd2Var.getMessagesController();
                                            long j22 = -pd2Var.d0;
                                            TLRPC.Chat chat2 = pd2Var.b0;
                                            boolean z22 = pd2Var.f0;
                                            chat2.noforwards = z22;
                                            messagesController2.y5(j22, 0, z22, null);
                                            pd2Var.n0();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, null);
                        return;
                    }
                    wp7 messagesController2 = getMessagesController();
                    long j2 = -this.d0;
                    TLRPC.Chat chat2 = this.b0;
                    boolean z3 = this.f0;
                    chat2.noforwards = z3;
                    messagesController2.y5(j2, 0, z3, null);
                }
                if (this.Y != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.e0 && !xg2.T(this.b0)) {
                        md2 md2Var = this.Y;
                        if (md2Var.f || md2Var.h) {
                            getMessagesController().R(getParentActivity(), this.d0, this, new gs7(this) { // from class: ed2
                                public final /* synthetic */ pd2 b;

                                {
                                    this.b = this;
                                }

                                @Override // gs7
                                public final void run(long j22) {
                                    byte b4 = b2;
                                    pd2 pd2Var = this.b;
                                    switch (b4) {
                                        case 0:
                                            if (j22 != 0) {
                                                pd2Var.d0 = j22;
                                                pd2Var.b0 = pd2Var.getMessagesController().O0(Long.valueOf(j22));
                                                pd2Var.n0();
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (j22 != 0) {
                                                pd2Var.d0 = j22;
                                                pd2Var.b0 = pd2Var.getMessagesController().O0(Long.valueOf(j22));
                                                pd2Var.n0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (j22 != 0) {
                                                pd2Var.d0 = j22;
                                                pd2Var.b0 = pd2Var.getMessagesController().O0(Long.valueOf(j22));
                                                wp7 messagesController22 = pd2Var.getMessagesController();
                                                long j222 = -pd2Var.d0;
                                                TLRPC.Chat chat22 = pd2Var.b0;
                                                boolean z22 = pd2Var.f0;
                                                chat22.noforwards = z22;
                                                messagesController22.y5(j222, 0, z22, null);
                                                pd2Var.n0();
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
                        wp7 messagesController3 = getMessagesController();
                        long j3 = this.d0;
                        TLRPC.Chat chat3 = this.b0;
                        boolean z4 = this.Y.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        jyc jycVar = new jyc();
                        jycVar.channel = messagesController3.j1(j3);
                        jycVar.enabled = z4;
                        Object obj2 = null;
                        messagesController3.getConnectionsManager().sendRequest(jycVar, new oi5(messagesController3, obj2, obj2, (byte) 22), 64);
                    }
                    if (this.b0.join_request != this.Y.h || this.a0) {
                        wp7 messagesController4 = getMessagesController();
                        long j4 = this.d0;
                        TLRPC.Chat chat4 = this.b0;
                        boolean z5 = this.Y.h;
                        chat4.join_request = z5;
                        messagesController4.x5(j4, 0L, z5, this.a0, false, null, null);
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
        ih6 ih6Var = new ih6(2, this.currentAccount, null, getParentActivity(), this);
        ih6Var.p2 = this.e0;
        ih6Var.B2 = new dd2(this, (byte) 0);
        showDialog(ih6Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        n7 n7Var;
        super.onBecomeFullyVisible();
        if (!this.r0 || (n7Var = this.b) == null) {
            return;
        }
        n7Var.requestFocus();
        an.J3(this.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0049, code lost:
    
        if (r0 == null) goto L10;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.d0));
        this.b0 = O0;
        if (O0 == null) {
            TLRPC.Chat R = getMessagesStorage().R(this.d0);
            this.b0 = R;
            if (R != null) {
                getMessagesController().h4(this.b0, true);
                if (this.c0 == null) {
                    TLRPC.ChatFull I0 = getMessagesStorage().I0(this.d0, xg2.T(this.b0), new CountDownLatch(1), false, false, 0);
                    this.c0 = I0;
                }
            }
            return false;
        }
        boolean z = this.r0;
        this.Z = (z || xg2.t0(this.b0)) ? false : true;
        this.e0 = xg2.T(this.b0) && !this.b0.megagroup;
        TLRPC.Chat chat = this.b0;
        this.f0 = chat.noforwards;
        if ((z && !xg2.t0(chat)) || (this.Z && this.b0.creator)) {
            qwc qwcVar = new qwc();
            qwcVar.username = "1";
            qwcVar.channel = new TLRPC.TL_inputChannelEmpty();
            getConnectionsManager().sendRequest(qwcVar, new cd2(this, (byte) 3));
        }
        if (this.Z && this.c0 != null) {
            getMessagesController().j3(this.classGuid, this.d0, true);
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
                    if (((uec) arrayList.get(size)).editable) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        getNotificationCenter().b(this, q28.V);
        getNotificationCenter().b(this, q28.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, q28.V);
        getNotificationCenter().n(this, q28.A1);
        an.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        an.a3(getParentActivity(), this.classGuid);
        TLRPC.ChatFull chatFull = this.c0;
        if (chatFull != null) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
            this.p0 = tL_chatInviteExported;
            this.K.setLink(tL_chatInviteExported == null ? null : tL_chatInviteExported.link);
            this.K.c(this.p0, this.d0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            tn6 tn6Var = this.k0;
            if (tn6Var != null && tn6Var.getChildCount() > 0 && (this.k0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(fqd.v0(null, fqd.b6, false));
            }
        } catch (Exception e) {
            lk4.g(e, true);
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
                        nbVar.d.p(nbVar.f);
                        nbVar.a.invalidate();
                    }
                }
            }
            q56 q56Var = this.t0;
            if (q56Var != null) {
                q56Var.updateColors();
            }
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }

    public final void p0(boolean z) {
        if (!z) {
            an.r(this.v0);
        }
        r3b r3bVar = this.r;
        if (r3bVar != null) {
            r3bVar.b(z);
        }
    }

    public final void q0() {
        if (this.N == null) {
            return;
        }
        if (this.Z || this.g0 || !getUserConfig().p()) {
            ond ondVar = this.d;
            int i = fqd.v6;
            ondVar.setTag(Integer.valueOf(i));
            hrd.X(this.d.getTextView(), i, null);
            iua iuaVar = this.N;
            if (this.r0) {
                iuaVar.setVisibility(8);
            } else {
                iuaVar.setVisibility(0);
            }
            this.i0.setVisibility(8);
            this.y.setVisibility(8);
            this.H.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z = this.e0;
            ond ondVar2 = this.d;
            boolean z2 = this.Z;
            if (z) {
                ondVar2.setText(oo6.M0(z2 ? 2131752256 : 2131752191, null));
                this.e.setText(this.Z ? oo6.M0(2131752334, null) : oo6.M0(2131752316, null));
            } else {
                ondVar2.setText(oo6.M0(z2 ? 2131748278 : 2131748275, null));
                this.e.setText(this.Z ? oo6.M0(2131752334, null) : oo6.M0(2131752316, null));
            }
            this.I.setVisibility(this.Z ? 8 : 0);
            this.J.setVisibility(this.Z ? 0 : 8);
            this.U.setVisibility(0);
            this.L.setVisibility(0);
            this.M.setVisibility(0);
            this.H.setPadding(0, 0, 0, this.Z ? 0 : an.M(7.0f));
            hi6 hi6Var = this.K;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.p0;
            hi6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            this.K.c(this.p0, this.d0);
            kd2 kd2Var = this.h;
            kd2Var.setVisibility((this.Z || kd2Var.a.length() == 0) ? 8 : 0);
            TLRPC.ChatFull P0 = getMessagesController().P0(this.d0);
            this.M.setText(oo6.M0((P0 != null && P0.paid_media_allowed && xg2.V(getMessagesController().O0(Long.valueOf(this.d0)))) ? 2131748332 : 2131748333, null));
        } else {
            this.d.setText(oo6.M0(2131752476, null));
            ond ondVar3 = this.d;
            int i2 = fqd.j7;
            ondVar3.setTag(Integer.valueOf(i2));
            hrd.X(this.d.getTextView(), i2, null);
            this.H.setVisibility(8);
            this.h.setVisibility(8);
            this.N.setVisibility(8);
            this.i0.setVisibility(0);
            boolean z3 = this.h0;
            tn6 tn6Var = this.k0;
            if (z3) {
                tn6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                tn6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        }
        this.w.a(!this.Z);
        this.x.a(this.Z);
        this.b.clearFocus();
        md2 md2Var = this.Y;
        if (md2Var != null) {
            md2Var.setVisibility((!this.e0 || this.Z) ? 0 : 8);
            md2 md2Var2 = this.Y;
            TLRPC.ChatFull chatFull = this.c0;
            md2Var2.c((chatFull == null || chatFull.linked_chat_id == 0 || this.e0) ? false : true);
        }
        od2 od2Var = this.O;
        if (od2Var != null) {
            od2Var.setVisibility((this.Z || this.R.isEmpty()) ? 8 : 0);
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
