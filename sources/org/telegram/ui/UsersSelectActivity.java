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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements ax7, View.OnClickListener {
    public int H;
    public pm I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final boolean N;
    public int O;
    public final ArrayList P;
    public boolean Q;
    public boolean R;
    public sp6 S;
    public ArrayList T;
    public rj5 U;
    public int V;
    public int W;
    public he a;
    public hbf b;
    public l7 c;
    public ch9 d;
    public lp4 e;
    public ij5 f;
    public gbf h;
    public ebf n;
    public ru4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.S = new sp6();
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
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.Ki));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.h6));
        hashSet.add(Integer.valueOf(yle.Y6));
        hashSet.add(Integer.valueOf(yle.Z6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.X5));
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
            pm pmVar = new pm(parentActivity);
            pmVar.a = true;
            pmVar.b = nm.M(8.0f);
            vo voVar = new vo(parentActivity, true, true, true);
            pmVar.c = voVar;
            int i2 = yle.u8;
            ane.U(voVar, i2, null);
            voVar.setTextSize(nm.M(18.0f));
            voVar.setGravity(3);
            voVar.setTypeface(nm.o());
            voVar.setPadding(0, nm.M(6.0f), 0, nm.M(12.0f));
            pmVar.addView(voVar);
            vo voVar2 = new vo(parentActivity, true, true, true);
            pmVar.d = voVar2;
            voVar2.setTag(Integer.valueOf(yle.v8));
            ane.U(voVar2, i2, null);
            voVar2.setTextSize(nm.M(14.0f));
            voVar2.setGravity(3);
            voVar2.setPadding(0, 0, nm.M(10.0f), 0);
            pmVar.addView(voVar2);
            voVar.getDrawable().K = true;
            voVar2.getDrawable().K = true;
            i63 i63Var = i63.f;
            voVar.b(1.0f, 150L, i63Var);
            voVar2.b(1.0f, 150L, i63Var);
            pmVar.setClipChildren(false);
            this.I = pmVar;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = fj6.a0;
            aVar.addView(pmVar, euh.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        byte b2 = this.y;
        boolean z2 = this.N;
        byte b3 = 2;
        if (b2 == 0 || b2 == 2) {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(fj6.M0(2131750728, null));
            } else {
                aVar2.setTitle(fj6.M0(2131750652, null));
            }
        } else if (b2 == 1) {
            l0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new h8f(this, (byte) 4));
        final byte b4 = 1;
        t8 t8Var = new t8(this, context, b4);
        this.fragmentView = t8Var;
        he heVar = new he(this, context, (byte) 6);
        this.a = heVar;
        heVar.setVerticalScrollBarEnabled(false);
        nm.z3(this.a, yle.v0(null, yle.X5, false));
        t8Var.addView(this.a);
        hbf hbfVar = new hbf(this, context);
        this.b = hbfVar;
        this.a.addView(hbfVar, euh.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: dbf
            public final /* synthetic */ UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b5) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        nm.J3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.k0();
                        break;
                }
            }
        });
        l7 l7Var = new l7((byte) 9, context, this);
        this.c = l7Var;
        l7Var.setTextSize(1, 16.0f);
        ane.A(this.c, yle.Gi, null);
        ane.X(this.c, yle.A6, null);
        ane.v(this.c, yle.Hi, null);
        this.c.setCursorWidth(1.5f);
        l7 l7Var2 = this.c;
        l7Var2.setInputType(l7Var2.getInputType() | ex7.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        this.c.setGravity((fj6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(fj6.M0(2131745297, null));
        this.c.setCustomSelectionActionModeCallback(new d98((byte) 4));
        this.c.setOnKeyListener(new ej5(this, b4));
        this.c.addTextChangedListener(new w5f(this, b3));
        lp4 lp4Var = new lp4(context, null);
        this.e = lp4Var;
        lp4Var.setViewType(10);
        lp4 lp4Var2 = this.e;
        lp4Var2.x = false;
        lp4Var2.setItemsCount(3);
        lp4 lp4Var3 = this.e;
        int i3 = yle.A8;
        int i4 = yle.c6;
        lp4Var3.e(i3, i4, i4);
        t8Var.addView(this.e);
        ij5 ij5Var = new ij5(context, this.e, 1, null, (byte) 2);
        this.f = ij5Var;
        ij5Var.e(jx2.r(this.currentAccount).y(), true);
        this.f.d.setText(fj6.M0(2131747759, null));
        t8Var.addView(this.f);
        xb6 xb6Var = new xb6(1, false);
        ch9 ch9Var = new ch9(context, null);
        this.d = ch9Var;
        ch9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        ch9 ch9Var2 = this.d;
        gbf gbfVar = new gbf(this, context);
        this.h = gbfVar;
        ch9Var2.setAdapter(gbfVar);
        this.d.setLayoutManager(xb6Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(fj6.a0 ? 1 : 2);
        this.d.i(new uj3((byte) 17));
        t8Var.addView(this.d);
        this.d.setOnItemClickListener(new k0(this, context, (byte) 25));
        this.d.setOnScrollListener(new aua(this, (byte) 20));
        this.s = ru4.b();
        ru4 ru4Var = new ru4(this.resourceProvider, context, false);
        this.r = ru4Var;
        ru4Var.setImageResource(R.drawable.floating_check);
        t8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: dbf
            public final /* synthetic */ UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b5) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        nm.J3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.k0();
                        break;
                }
            }
        });
        this.r.setContentDescription(fj6.M0(2131747786, null));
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
                    int i7 = mk7.A5;
                    i = 1;
                    str = "contacts";
                } else if (i6 == 2) {
                    int i8 = mk7.A5;
                    i = 2;
                } else if (i6 == 3) {
                    int i9 = mk7.A5;
                    str = "groups";
                    i = 4;
                } else if (i6 == 4) {
                    int i10 = mk7.A5;
                    str = "channels";
                    i = 8;
                } else {
                    int i11 = mk7.A5;
                    str = "bots";
                    i = 16;
                }
            } else if (i6 == 1) {
                int i12 = mk7.A5;
                str = "muted";
                i = 32;
            } else if (i6 == 2) {
                int i13 = mk7.A5;
                str = "read";
                i = 64;
            } else {
                int i14 = mk7.A5;
                str = "archived";
                i = 128;
            }
            if ((this.O & i) != 0) {
                rj5 rj5Var = new rj5(this.c.getContext(), str);
                this.b.a(rj5Var, false);
                rj5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.P;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i15 = 0; i15 < size; i15++) {
                Long l = (Long) arrayList.get(i15);
                Object b22 = l.longValue() > 0 ? getMessagesController().b2(l) : getMessagesController().O0(Long.valueOf(-l.longValue()));
                if (b22 != null) {
                    rj5 rj5Var2 = new rj5(this.c.getContext(), b22);
                    this.b.a(rj5Var2, false);
                    rj5Var2.setOnClickListener(this);
                }
            }
        }
        l0();
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.N) {
            ij5 ij5Var = this.f;
            if (ij5Var != null) {
                ij5Var.e(false, true);
            }
            gbf gbfVar = this.h;
            if (gbfVar != null) {
                gbfVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == ex7.T) {
                removeSelfFromStack();
            }
        } else if (this.d != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.d.getChildCount();
            int i3 = mk7.A5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.d.getChildAt(i4);
                if (childAt instanceof sj5) {
                    ((sj5) childAt).f(intValue);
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
        arrayList.add(new cne(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f7));
        arrayList.add(new cne(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.g7));
        arrayList.add(new cne(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.h7));
        arrayList.add(new cne(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.W6));
        arrayList.add(new cne(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b6));
        arrayList.add(new cne(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Gi));
        arrayList.add(new cne(this.d, 4, new Class[]{sj5.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.Ji));
        arrayList.add(new cne(this.d, 4, new Class[]{sj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.c7));
        arrayList.add(new cne(this.d, 4, new Class[]{sj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.d7));
        arrayList.add(new cne(this.d, 4, new Class[]{sj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.e7));
        arrayList.add(new cne(this.b, 0, new Class[]{rj5.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Li));
        arrayList.add(new cne(this.b, 0, new Class[]{rj5.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Mi));
        return arrayList;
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
    public final void i0() {
        long j;
        int childCount = this.d.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof sj5) {
                sj5 sj5Var = (sj5) childAt;
                Object object = sj5Var.getObject();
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
                    j = object instanceof k2d ? ((k2d) object).id : object instanceof bxb ? -((bxb) object).id : 0L;
                }
                if (j != 0) {
                    sj5Var.c(this.S.h(j) >= 0, true);
                    sj5Var.setCheckBoxEnabled(true);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j0(Context context, View view, int i) {
        long j;
        boolean z;
        sp6 sp6Var = this.S;
        if (view instanceof sj5) {
            sj5 sj5Var = (sj5) view;
            Object object = sj5Var.getObject();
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
                    ki2 ki2Var = sj5Var.d;
                    z = ki2Var == null ? ki2Var.a.q : sj5Var.L;
                    int i3 = this.O;
                    if (z) {
                        this.O = i3 | i2;
                    } else {
                        this.O = i3 & (~i2);
                    }
                } else {
                    if (this.N) {
                        if (i == 1) {
                            int i4 = mk7.A5;
                            i2 = 1;
                            j = Long.MIN_VALUE;
                        } else if (i == 2) {
                            int i5 = mk7.A5;
                            i2 = 2;
                        } else if (i == 3) {
                            int i6 = mk7.A5;
                            j = -9223372036854775806L;
                            i2 = 4;
                        } else if (i == 4) {
                            int i7 = mk7.A5;
                            j = -9223372036854775805L;
                        } else {
                            int i8 = mk7.A5;
                            i2 = 16;
                            j = -9223372036854775804L;
                        }
                    } else if (i == 1) {
                        int i9 = mk7.A5;
                        i2 = 32;
                        j = -9223372036854775803L;
                    } else if (i == 2) {
                        int i10 = mk7.A5;
                        i2 = 64;
                        j = -9223372036854775802L;
                    } else {
                        int i11 = mk7.A5;
                        i2 = 128;
                        j = -9223372036854775801L;
                    }
                    ki2 ki2Var2 = sj5Var.d;
                    if (ki2Var2 == null) {
                    }
                    int i32 = this.O;
                    if (z) {
                    }
                }
            } else if (object instanceof k2d) {
                j = ((k2d) object).id;
            } else {
                if (!(object instanceof bxb)) {
                    return;
                }
                bxb bxbVar = (bxb) object;
                j = -bxbVar.id;
                if (this.y == 1 && !qe2.y(13, bxbVar)) {
                    mob.w(null, 2131747900, v41.b0(this), null);
                    return;
                }
            }
            boolean z3 = sp6Var.h(j) >= 0;
            if (z3) {
                this.b.b((rj5) sp6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= mk7.w1(this.currentAccount).r4.t1.f()) || this.x >= mk7.w1(this.currentAccount).r4.u1.f()) {
                kb6 kb6Var = new kb6(4, this.currentAccount, null, context, this);
                kb6Var.q2 = this.x;
                showDialog(kb6Var);
                return;
            } else {
                if (object instanceof k2d) {
                    mk7.w1(this.currentAccount).n4((k2d) object, !this.R, false);
                } else if (object instanceof bxb) {
                    mk7.w1(this.currentAccount).f4((bxb) object, !this.R);
                }
                rj5 rj5Var = new rj5(this.c.getContext(), object);
                this.b.a(rj5Var, true);
                rj5Var.setOnClickListener(this);
            }
            l0();
            if (this.R || this.Q) {
                nm.J3(this.c);
            } else {
                sj5Var.c(!z3, true);
            }
            if (this.c.length() > 0) {
                this.c.setText((CharSequence) null);
            }
        }
    }

    public final void k0() {
        sp6 sp6Var = this.S;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < sp6Var.m(); i++) {
            if (sp6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(sp6Var.j(i)));
            }
        }
        ebf ebfVar = this.n;
        if (ebfVar != null) {
            ebfVar.a(this.O, arrayList);
        }
        finishFragment();
    }

    public final void l0() {
        byte b = this.y;
        if (b == 0) {
            int f = (getUserConfig().p() ? getMessagesController().r4.u1 : getMessagesController().r4.t1).f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(fj6.a0("MembersCountZero", null, 2131748225, fj6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(fj6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            pm pmVar = this.I;
            if (i2 == 0) {
                pmVar.getTitle().c(fj6.M0(2131745191, null), true, true);
                int i3 = this.W;
                pm pmVar2 = this.I;
                if (i3 > 0) {
                    pmVar2.getSubtitleTextView().c(fj6.M0(2131745190, null), true, true);
                    return;
                } else {
                    pmVar2.getSubtitleTextView().c(fj6.M0(2131745188, null), true, true);
                    return;
                }
            }
            vo title = pmVar.getTitle();
            int i4 = this.x;
            title.setText(fj6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.W;
            pm pmVar3 = this.I;
            if (i5 > 0) {
                pmVar3.getSubtitleTextView().setText(fj6.M0(2131745189, null));
            } else {
                pmVar3.getSubtitleTextView().setText(fj6.M0(2131745187, null));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        rj5 rj5Var = (rj5) view;
        if (!rj5Var.H) {
            rj5 rj5Var2 = this.U;
            if (rj5Var2 != null) {
                rj5Var2.a();
            }
            this.U = rj5Var;
            rj5Var.b();
            return;
        }
        this.U = null;
        this.b.b(rj5Var);
        if (this.y == 2) {
            if (rj5Var.getUid() == -9223372036854775800L) {
                this.O &= -2;
            } else if (rj5Var.getUid() == -9223372036854775799L) {
                this.O &= -3;
            } else if (rj5Var.getUid() == Long.MIN_VALUE) {
                this.O &= -5;
            } else if (rj5Var.getUid() == -9223372036854775807L) {
                this.O &= -9;
            }
        } else if (rj5Var.getUid() == Long.MIN_VALUE) {
            int i = this.O;
            int i2 = mk7.A5;
            this.O = i & (-2);
        } else if (rj5Var.getUid() == -9223372036854775807L) {
            int i3 = this.O;
            int i4 = mk7.A5;
            this.O = i3 & (-3);
        } else if (rj5Var.getUid() == -9223372036854775806L) {
            int i5 = this.O;
            int i6 = mk7.A5;
            this.O = i5 & (-5);
        } else if (rj5Var.getUid() == -9223372036854775805L) {
            int i7 = this.O;
            int i8 = mk7.A5;
            this.O = i7 & (-9);
        } else if (rj5Var.getUid() == -9223372036854775804L) {
            int i9 = this.O;
            int i10 = mk7.A5;
            this.O = i9 & (-17);
        } else if (rj5Var.getUid() == -9223372036854775803L) {
            int i11 = this.O;
            int i12 = mk7.A5;
            this.O = i11 & (-33);
        } else if (rj5Var.getUid() == -9223372036854775802L) {
            int i13 = this.O;
            int i14 = mk7.A5;
            this.O = i13 & (-65);
        } else if (rj5Var.getUid() == -9223372036854775801L) {
            int i15 = this.O;
            int i16 = mk7.A5;
            this.O = i15 & (-129);
        }
        l0();
        i0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ex7.f(this.currentAccount).b(this, ex7.N);
        ex7.f(this.currentAccount).b(this, 2);
        ex7.f(this.currentAccount).b(this, ex7.T);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, ex7.N);
        ex7.f(this.currentAccount).n(this, 2);
        ex7.f(this.currentAccount).n(this, ex7.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        l7 l7Var = this.c;
        if (l7Var != null) {
            l7Var.requestFocus();
        }
        nm.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l7 l7Var = this.c;
            if (l7Var != null) {
                ane.l(l7Var, 34, yle.Gi, null);
                ane.v(this.c, yle.Hi, null);
            }
            ch9 ch9Var = this.d;
            if (ch9Var != null) {
                ch9Var.F1();
            }
            he heVar = this.a;
            if (heVar != null) {
                nm.z3(heVar, yle.v0(null, yle.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof rj5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.H = i;
        hbf hbfVar = this.b;
        if (hbfVar != null) {
            hbfVar.requestLayout();
        }
    }
}
