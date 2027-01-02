package org.telegram.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements fq7, View.OnClickListener {
    public int H;
    public rm I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final boolean N;
    public int O;
    public final ArrayList P;
    public boolean Q;
    public boolean R;
    public xj6 S;
    public ArrayList T;
    public we5 U;
    public int V;
    public int W;
    public je a;
    public jjf b;
    public n7 c;
    public a89 d;
    public fl4 e;
    public ne5 f;
    public ijf h;
    public gjf n;
    public jq4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.S = new xj6();
        this.T = new ArrayList();
        this.N = z;
        this.O = i;
        this.P = arrayList;
        this.y = (byte) 0;
        this.K = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.Ki));
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.s6));
        hashSet.add(Integer.valueOf(eve.h6));
        hashSet.add(Integer.valueOf(eve.Y6));
        hashSet.add(Integer.valueOf(eve.Z6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
        hashSet.add(Integer.valueOf(eve.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i;
        final byte b = 0;
        this.R = false;
        this.Q = false;
        this.T.clear();
        this.S.b();
        this.U = null;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            rm rmVar = new rm(parentActivity);
            rmVar.a = true;
            rmVar.b = pm.M(8.0f);
            xo xoVar = new xo(parentActivity, true, true, true);
            rmVar.c = xoVar;
            int i2 = eve.u8;
            fwe.U(xoVar, i2, null);
            xoVar.setTextSize(pm.M(18.0f));
            xoVar.setGravity(3);
            xoVar.setTypeface(pm.o());
            xoVar.setPadding(0, pm.M(6.0f), 0, pm.M(12.0f));
            rmVar.addView(xoVar);
            xo xoVar2 = new xo(parentActivity, true, true, true);
            rmVar.d = xoVar2;
            xoVar2.setTag(Integer.valueOf(eve.v8));
            fwe.U(xoVar2, i2, null);
            xoVar2.setTextSize(pm.M(14.0f));
            xoVar2.setGravity(3);
            xoVar2.setPadding(0, 0, pm.M(10.0f), 0);
            rmVar.addView(xoVar2);
            xoVar.getDrawable().K = true;
            xoVar2.getDrawable().K = true;
            q33 q33Var = q33.f;
            xoVar.b(1.0f, 150L, q33Var);
            xoVar2.b(1.0f, 150L, q33Var);
            rmVar.setClipChildren(false);
            this.I = rmVar;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = md6.a0;
            aVar.addView(rmVar, f2i.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        byte b2 = this.y;
        boolean z2 = this.N;
        if (b2 == 0 || b2 == 2) {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(md6.M0(2131750728, null));
            } else {
                aVar2.setTitle(md6.M0(2131750652, null));
            }
        } else if (b2 == 1) {
            j0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new d0f(this, (byte) 10));
        final byte b3 = 1;
        v8 v8Var = new v8(this, context, b3);
        this.fragmentView = v8Var;
        je jeVar = new je(this, context, (byte) 6);
        this.a = jeVar;
        jeVar.setVerticalScrollBarEnabled(false);
        pm.z3(this.a, eve.v0(null, eve.X5, false));
        v8Var.addView(this.a);
        jjf jjfVar = new jjf(this, context);
        this.b = jjfVar;
        this.a.addView(jjfVar, f2i.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: fjf
            public final /* synthetic */ UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b4) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        pm.J3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.i0();
                        break;
                }
            }
        });
        n7 n7Var = new n7((byte) 9, context, this);
        this.c = n7Var;
        n7Var.setTextSize(1, 16.0f);
        fwe.A(this.c, eve.Gi, null);
        fwe.X(this.c, eve.A6, null);
        fwe.v(this.c, eve.Hi, null);
        this.c.setCursorWidth(1.5f);
        n7 n7Var2 = this.c;
        n7Var2.setInputType(n7Var2.getInputType() | jq7.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        this.c.setGravity((md6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(md6.M0(2131745297, null));
        this.c.setCustomSelectionActionModeCallback(new c28((byte) 4));
        this.c.setOnKeyListener(new je5(this, b3));
        this.c.addTextChangedListener(new qcb(this, (byte) 7));
        fl4 fl4Var = new fl4(context, null);
        this.e = fl4Var;
        fl4Var.setViewType(10);
        fl4 fl4Var2 = this.e;
        fl4Var2.x = false;
        fl4Var2.setItemsCount(3);
        fl4 fl4Var3 = this.e;
        int i3 = eve.A8;
        int i4 = eve.c6;
        fl4Var3.e(i3, i4, i4);
        v8Var.addView(this.e);
        ne5 ne5Var = new ne5(context, this.e, 1, null, (byte) 2);
        this.f = ne5Var;
        ne5Var.e(wu2.r(this.currentAccount).y(), true);
        this.f.d.setText(md6.M0(2131747759, null));
        v8Var.addView(this.f);
        h66 h66Var = new h66(1, false);
        a89 a89Var = new a89(context, null);
        this.d = a89Var;
        a89Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        a89 a89Var2 = this.d;
        ijf ijfVar = new ijf(this, context);
        this.h = ijfVar;
        a89Var2.setAdapter(ijfVar);
        this.d.setLayoutManager(h66Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(md6.a0 ? 1 : 2);
        this.d.i(new ah3((byte) 17));
        v8Var.addView(this.d);
        this.d.setOnItemClickListener(new k0(this, context, (byte) 25));
        this.d.setOnScrollListener(new uha(this, (byte) 21));
        this.s = jq4.b();
        jq4 jq4Var = new jq4(this.resourceProvider, context, false);
        this.r = jq4Var;
        jq4Var.setImageResource(R.drawable.floating_check);
        v8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: fjf
            public final /* synthetic */ UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b4) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        pm.J3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.i0();
                        break;
                }
            }
        });
        this.r.setContentDescription(md6.M0(2131747786, null));
        int i5 = z2 ? 5 : 3;
        for (int i6 = 1; i6 <= i5; i6++) {
            String str = "non_contacts";
            if (this.y == 2) {
                if (i6 == 1) {
                    str = "existing_chats";
                    i = 1;
                } else if (i6 != 2 || this.M) {
                    if (i6 == (!this.M ? 1 : 0) + 2) {
                        str = "contacts";
                        i = 4;
                    }
                    i = 8;
                } else {
                    str = "new_chats";
                    i = 2;
                }
            } else if (z2) {
                if (i6 == 1) {
                    int i7 = rd7.A5;
                    i = 1;
                    str = "contacts";
                } else if (i6 == 2) {
                    int i8 = rd7.A5;
                    i = 2;
                } else if (i6 == 3) {
                    int i9 = rd7.A5;
                    str = "groups";
                    i = 4;
                } else if (i6 == 4) {
                    int i10 = rd7.A5;
                    str = "channels";
                    i = 8;
                } else {
                    int i11 = rd7.A5;
                    str = "bots";
                    i = 16;
                }
            } else if (i6 == 1) {
                int i12 = rd7.A5;
                str = "muted";
                i = 32;
            } else if (i6 == 2) {
                int i13 = rd7.A5;
                str = "read";
                i = 64;
            } else {
                int i14 = rd7.A5;
                str = "archived";
                i = 128;
            }
            if ((this.O & i) != 0) {
                we5 we5Var = new we5(this.c.getContext(), str);
                this.b.a(we5Var, false);
                we5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.P;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i15 = 0; i15 < size; i15++) {
                Long l = (Long) arrayList.get(i15);
                Object b22 = l.longValue() > 0 ? getMessagesController().b2(l) : getMessagesController().O0(Long.valueOf(-l.longValue()));
                if (b22 != null) {
                    we5 we5Var2 = new we5(this.c.getContext(), b22);
                    this.b.a(we5Var2, false);
                    we5Var2.setOnClickListener(this);
                }
            }
        }
        j0();
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.N) {
            ne5 ne5Var = this.f;
            if (ne5Var != null) {
                ne5Var.e(false, true);
            }
            ijf ijfVar = this.h;
            if (ijfVar != null) {
                ijfVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == jq7.T) {
                removeSelfFromStack();
            }
        } else if (this.d != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.d.getChildCount();
            int i3 = rd7.A5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.d.getChildAt(i4);
                if (childAt instanceof xe5) {
                    ((xe5) childAt).f(intValue);
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
    
        if (r4.equals("existing_chats") != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
    
        if (r4.equals("new_chats") != false) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g0() {
        long j;
        int childCount = this.d.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof xe5) {
                xe5 xe5Var = (xe5) childAt;
                Object object = xe5Var.getObject();
                if (object instanceof String) {
                    String str = (String) object;
                    j = -9223372036854775800L;
                    switch (str.hashCode()) {
                        case -1716307998:
                            str.equals("archived");
                            j = -9223372036854775801L;
                            break;
                        case -1237460524:
                            if (str.equals("groups")) {
                                j = -9223372036854775806L;
                                break;
                            }
                            j = -9223372036854775801L;
                            break;
                        case -1197490811:
                            if (str.equals("non_contacts")) {
                                j = -9223372036854775807L;
                                break;
                            }
                            j = -9223372036854775801L;
                            break;
                        case -567451565:
                            if (str.equals("contacts")) {
                                j = Long.MIN_VALUE;
                                break;
                            }
                            j = -9223372036854775801L;
                            break;
                        case -268161860:
                            break;
                        case 3029900:
                            if (str.equals("bots")) {
                                j = -9223372036854775804L;
                                break;
                            }
                            j = -9223372036854775801L;
                            break;
                        case 3496342:
                            if (str.equals("read")) {
                                j = -9223372036854775802L;
                                break;
                            }
                            j = -9223372036854775801L;
                            break;
                        case 104264043:
                            if (str.equals("muted")) {
                                j = -9223372036854775803L;
                                break;
                            }
                            j = -9223372036854775801L;
                            break;
                        case 151051367:
                            break;
                        case 1432626128:
                            if (str.equals("channels")) {
                                j = -9223372036854775805L;
                                break;
                            }
                            j = -9223372036854775801L;
                            break;
                        default:
                            j = -9223372036854775801L;
                            break;
                    }
                } else {
                    j = object instanceof w8d ? ((w8d) object).id : object instanceof jlb ? -((jlb) object).id : 0L;
                }
                if (j != 0) {
                    xe5Var.c(this.S.h(j) >= 0, true);
                    xe5Var.setCheckBoxEnabled(true);
                }
            }
        }
    }

    public int getContainerHeight() {
        return this.H;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
        arrayList.add(new hwe(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.f7));
        arrayList.add(new hwe(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.g7));
        arrayList.add(new hwe(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.h7));
        arrayList.add(new hwe(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.W6));
        arrayList.add(new hwe(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.b6));
        arrayList.add(new hwe(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Gi));
        arrayList.add(new hwe(this.d, 4, new Class[]{xe5.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.Ji));
        arrayList.add(new hwe(this.d, 4, new Class[]{xe5.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.c7));
        arrayList.add(new hwe(this.d, 4, new Class[]{xe5.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.d7));
        arrayList.add(new hwe(this.d, 4, new Class[]{xe5.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.e7));
        arrayList.add(new hwe(this.b, 0, new Class[]{we5.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Li));
        arrayList.add(new hwe(this.b, 0, new Class[]{we5.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Mi));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0(Context context, View view, int i) {
        long j;
        boolean z;
        xj6 xj6Var = this.S;
        if (view instanceof xe5) {
            xe5 xe5Var = (xe5) view;
            Object object = xe5Var.getObject();
            boolean z2 = object instanceof String;
            if (z2) {
                j = -9223372036854775807L;
                int i2 = 8;
                if (this.y == 2) {
                    if (i == 1) {
                        j = -9223372036854775800L;
                        i2 = 1;
                    } else if (i == 2 && !this.M) {
                        j = -9223372036854775799L;
                        i2 = 2;
                    } else if (i == (!this.M ? 1 : 0) + 2) {
                        j = Long.MIN_VALUE;
                        i2 = 4;
                    }
                    cg2 cg2Var = xe5Var.d;
                    z = cg2Var == null ? cg2Var.a.q : xe5Var.L;
                    int i3 = this.O;
                    if (z) {
                        this.O = i3 | i2;
                    } else {
                        this.O = i3 & (~i2);
                    }
                } else {
                    if (this.N) {
                        if (i == 1) {
                            int i4 = rd7.A5;
                            i2 = 1;
                            j = Long.MIN_VALUE;
                        } else if (i == 2) {
                            int i5 = rd7.A5;
                            i2 = 2;
                        } else if (i == 3) {
                            int i6 = rd7.A5;
                            j = -9223372036854775806L;
                            i2 = 4;
                        } else if (i == 4) {
                            int i7 = rd7.A5;
                            j = -9223372036854775805L;
                        } else {
                            int i8 = rd7.A5;
                            i2 = 16;
                            j = -9223372036854775804L;
                        }
                    } else if (i == 1) {
                        int i9 = rd7.A5;
                        i2 = 32;
                        j = -9223372036854775803L;
                    } else if (i == 2) {
                        int i10 = rd7.A5;
                        i2 = 64;
                        j = -9223372036854775802L;
                    } else {
                        int i11 = rd7.A5;
                        i2 = 128;
                        j = -9223372036854775801L;
                    }
                    cg2 cg2Var2 = xe5Var.d;
                    if (cg2Var2 == null) {
                    }
                    int i32 = this.O;
                    if (z) {
                    }
                }
            } else if (object instanceof w8d) {
                j = ((w8d) object).id;
            } else {
                if (!(object instanceof jlb)) {
                    return;
                }
                jlb jlbVar = (jlb) object;
                j = -jlbVar.id;
                if (this.y == 1 && !lc2.y(13, jlbVar)) {
                    dja.u(null, 2131747900, d41.b0(this), null);
                    return;
                }
            }
            boolean z3 = xj6Var.h(j) >= 0;
            if (z3) {
                this.b.b((we5) xj6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= rd7.w1(this.currentAccount).r4.t1.f()) || this.x >= rd7.w1(this.currentAccount).r4.u1.f()) {
                u56 u56Var = new u56(4, this.currentAccount, null, context, this);
                u56Var.q2 = this.x;
                showDialog(u56Var);
                return;
            } else {
                if (object instanceof w8d) {
                    rd7.w1(this.currentAccount).n4((w8d) object, !this.R, false);
                } else if (object instanceof jlb) {
                    rd7.w1(this.currentAccount).f4(!this.R, (jlb) object);
                }
                we5 we5Var = new we5(this.c.getContext(), object);
                this.b.a(we5Var, true);
                we5Var.setOnClickListener(this);
            }
            j0();
            if (this.R || this.Q) {
                pm.J3(this.c);
            } else {
                xe5Var.c(!z3, true);
            }
            if (this.c.length() > 0) {
                this.c.setText((CharSequence) null);
            }
        }
    }

    public final void i0() {
        xj6 xj6Var = this.S;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < xj6Var.m(); i++) {
            if (xj6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(xj6Var.j(i)));
            }
        }
        gjf gjfVar = this.n;
        if (gjfVar != null) {
            gjfVar.a(this.O, arrayList);
        }
        finishFragment();
    }

    public final void j0() {
        byte b = this.y;
        if (b == 0) {
            int f = (getUserConfig().p() ? getMessagesController().r4.u1 : getMessagesController().r4.t1).f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(md6.a0("MembersCountZero", null, 2131748225, md6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(md6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            rm rmVar = this.I;
            if (i2 == 0) {
                rmVar.getTitle().c(md6.M0(2131745191, null), true, true);
                int i3 = this.W;
                rm rmVar2 = this.I;
                if (i3 > 0) {
                    rmVar2.getSubtitleTextView().c(md6.M0(2131745190, null), true, true);
                    return;
                } else {
                    rmVar2.getSubtitleTextView().c(md6.M0(2131745188, null), true, true);
                    return;
                }
            }
            xo title = rmVar.getTitle();
            int i4 = this.x;
            title.setText(md6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.W;
            rm rmVar3 = this.I;
            if (i5 > 0) {
                rmVar3.getSubtitleTextView().setText(md6.M0(2131745189, null));
            } else {
                rmVar3.getSubtitleTextView().setText(md6.M0(2131745187, null));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        we5 we5Var = (we5) view;
        if (!we5Var.H) {
            we5 we5Var2 = this.U;
            if (we5Var2 != null) {
                we5Var2.a();
            }
            this.U = we5Var;
            we5Var.b();
            return;
        }
        this.U = null;
        this.b.b(we5Var);
        if (this.y == 2) {
            if (we5Var.getUid() == -9223372036854775800L) {
                this.O &= -2;
            } else if (we5Var.getUid() == -9223372036854775799L) {
                this.O &= -3;
            } else if (we5Var.getUid() == Long.MIN_VALUE) {
                this.O &= -5;
            } else if (we5Var.getUid() == -9223372036854775807L) {
                this.O &= -9;
            }
        } else if (we5Var.getUid() == Long.MIN_VALUE) {
            int i = this.O;
            int i2 = rd7.A5;
            this.O = i & (-2);
        } else if (we5Var.getUid() == -9223372036854775807L) {
            int i3 = this.O;
            int i4 = rd7.A5;
            this.O = i3 & (-3);
        } else if (we5Var.getUid() == -9223372036854775806L) {
            int i5 = this.O;
            int i6 = rd7.A5;
            this.O = i5 & (-5);
        } else if (we5Var.getUid() == -9223372036854775805L) {
            int i7 = this.O;
            int i8 = rd7.A5;
            this.O = i7 & (-9);
        } else if (we5Var.getUid() == -9223372036854775804L) {
            int i9 = this.O;
            int i10 = rd7.A5;
            this.O = i9 & (-17);
        } else if (we5Var.getUid() == -9223372036854775803L) {
            int i11 = this.O;
            int i12 = rd7.A5;
            this.O = i11 & (-33);
        } else if (we5Var.getUid() == -9223372036854775802L) {
            int i13 = this.O;
            int i14 = rd7.A5;
            this.O = i13 & (-65);
        } else if (we5Var.getUid() == -9223372036854775801L) {
            int i15 = this.O;
            int i16 = rd7.A5;
            this.O = i15 & (-129);
        }
        j0();
        g0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        jq7.f(this.currentAccount).b(this, jq7.N);
        jq7.f(this.currentAccount).b(this, 2);
        jq7.f(this.currentAccount).b(this, jq7.T);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jq7.f(this.currentAccount).n(this, jq7.N);
        jq7.f(this.currentAccount).n(this, 2);
        jq7.f(this.currentAccount).n(this, jq7.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        pm.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                fwe.l(n7Var, 34, eve.Gi, null);
                fwe.v(this.c, eve.Hi, null);
            }
            a89 a89Var = this.d;
            if (a89Var != null) {
                a89Var.F1();
            }
            je jeVar = this.a;
            if (jeVar != null) {
                pm.z3(jeVar, eve.v0(null, eve.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof we5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.H = i;
        jjf jjfVar = this.b;
        if (jjfVar != null) {
            jjfVar.requestLayout();
        }
    }
}
