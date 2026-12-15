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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements qv7, View.OnClickListener {
    public int E;
    public dm F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public wo6 P;
    public ArrayList Q;
    public lj5 R;
    public int S;
    public int T;
    public jd a;
    public omc b;
    public n7 c;
    public gg9 d;
    public ro4 e;
    public bj5 f;
    public nmc h;
    public lmc n;
    public wt4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new wo6();
        this.Q = new ArrayList();
        this.K = z;
        this.L = i;
        this.M = arrayList;
        this.y = (byte) 0;
        this.H = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.Ki));
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.s6));
        hashSet.add(Integer.valueOf(gyb.h6));
        hashSet.add(Integer.valueOf(gyb.Y6));
        hashSet.add(Integer.valueOf(gyb.Z6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
        hashSet.add(Integer.valueOf(gyb.X5));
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
    public final void b0() {
        long j;
        int childCount = this.d.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof mj5) {
                mj5 mj5Var = (mj5) childAt;
                Object object = mj5Var.getObject();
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
                    j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
                }
                if (j != 0) {
                    mj5Var.c(this.P.h(j) >= 0, true);
                    mj5Var.setCheckBoxEnabled(true);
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
    public final void c0(Context context, View view, int i) {
        long j;
        boolean z;
        wo6 wo6Var = this.P;
        if (view instanceof mj5) {
            mj5 mj5Var = (mj5) view;
            Object object = mj5Var.getObject();
            boolean z2 = object instanceof String;
            if (z2) {
                j = -9223372036854775807L;
                int i2 = 8;
                if (this.y == 2) {
                    if (i == 1) {
                        j = -9223372036854775800L;
                        i2 = 1;
                    } else if (i == 2 && !this.J) {
                        j = -9223372036854775799L;
                        i2 = 2;
                    } else if (i == (!this.J ? 1 : 0) + 2) {
                        j = Long.MIN_VALUE;
                        i2 = 4;
                    }
                    yi2 yi2Var = mj5Var.d;
                    z = yi2Var == null ? yi2Var.a.q : mj5Var.I;
                    int i3 = this.L;
                    if (z) {
                        this.L = i3 | i2;
                    } else {
                        this.L = i3 & (~i2);
                    }
                } else {
                    if (this.K) {
                        if (i == 1) {
                            int i4 = oj7.w5;
                            i2 = 1;
                            j = Long.MIN_VALUE;
                        } else if (i == 2) {
                            int i5 = oj7.w5;
                            i2 = 2;
                        } else if (i == 3) {
                            int i6 = oj7.w5;
                            j = -9223372036854775806L;
                            i2 = 4;
                        } else if (i == 4) {
                            int i7 = oj7.w5;
                            j = -9223372036854775805L;
                        } else {
                            int i8 = oj7.w5;
                            i2 = 16;
                            j = -9223372036854775804L;
                        }
                    } else if (i == 1) {
                        int i9 = oj7.w5;
                        i2 = 32;
                        j = -9223372036854775803L;
                    } else if (i == 2) {
                        int i10 = oj7.w5;
                        i2 = 64;
                        j = -9223372036854775802L;
                    } else {
                        int i11 = oj7.w5;
                        i2 = 128;
                        j = -9223372036854775801L;
                    }
                    yi2 yi2Var2 = mj5Var.d;
                    if (yi2Var2 == null) {
                    }
                    int i32 = this.L;
                    if (z) {
                    }
                }
            } else if (object instanceof TLRPC.User) {
                j = ((TLRPC.User) object).id;
            } else {
                if (!(object instanceof TLRPC.Chat)) {
                    return;
                }
                TLRPC.Chat chat = (TLRPC.Chat) object;
                j = -chat.id;
                if (this.y == 1 && !bf2.y(13, chat)) {
                    n4c.x(null, 2131748010, m41.b0(this), null);
                    return;
                }
            }
            boolean z3 = wo6Var.h(j) >= 0;
            if (z3) {
                this.b.b((lj5) wo6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= oj7.s1(this.currentAccount).n4.k1.f()) || this.x >= oj7.s1(this.currentAccount).n4.l1.f()) {
                eb6 eb6Var = new eb6(4, this.currentAccount, null, context, this);
                eb6Var.n2 = this.x;
                showDialog(eb6Var);
                return;
            } else {
                if (object instanceof TLRPC.User) {
                    oj7.s1(this.currentAccount).j4((TLRPC.User) object, !this.O, false);
                } else if (object instanceof TLRPC.Chat) {
                    oj7.s1(this.currentAccount).b4((TLRPC.Chat) object, !this.O);
                }
                lj5 lj5Var = new lj5(this.c.getContext(), object);
                this.b.a(lj5Var, true);
                lj5Var.setOnClickListener(this);
            }
            e0();
            if (this.O || this.N) {
                bm.H3(this.c);
            } else {
                mj5Var.c(!z3, true);
            }
            if (this.c.length() > 0) {
                this.c.setText((CharSequence) null);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i;
        final byte b = 0;
        this.O = false;
        this.N = false;
        this.Q.clear();
        this.P.b();
        cyb cybVar = null;
        this.R = null;
        int i2 = 1;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            dm dmVar = new dm(parentActivity);
            dmVar.a = true;
            dmVar.b = bm.M(8.0f);
            jo joVar = new jo(parentActivity, true, true, true);
            dmVar.c = joVar;
            int i3 = gyb.u8;
            izb.U(joVar, i3, null);
            joVar.setTextSize(bm.M(18.0f));
            joVar.setGravity(3);
            joVar.setTypeface(bm.o());
            joVar.setPadding(0, bm.M(6.0f), 0, bm.M(12.0f));
            dmVar.addView(joVar);
            jo joVar2 = new jo(parentActivity, true, true, true);
            dmVar.d = joVar2;
            joVar2.setTag(Integer.valueOf(gyb.v8));
            izb.U(joVar2, i3, null);
            joVar2.setTextSize(bm.M(14.0f));
            joVar2.setGravity(3);
            joVar2.setPadding(0, 0, bm.M(10.0f), 0);
            dmVar.addView(joVar2);
            joVar.getDrawable().K = true;
            joVar2.getDrawable().K = true;
            f73 f73Var = f73.f;
            joVar.b(1.0f, 150L, f73Var);
            joVar2.b(1.0f, 150L, f73Var);
            dmVar.setClipChildren(false);
            this.F = dmVar;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = ki6.a0;
            aVar.addView(dmVar, l3f.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        byte b2 = this.y;
        boolean z2 = this.K;
        if (b2 == 0 || b2 == 2) {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(ki6.M0(2131750764, null));
            } else {
                aVar2.setTitle(ki6.M0(2131750688, null));
            }
        } else if (b2 == 1) {
            e0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new rw8(this, (byte) 26));
        final byte b3 = 1;
        v8 v8Var = new v8(this, context, b3);
        this.fragmentView = v8Var;
        jd jdVar = new jd(this, context, (byte) 6);
        this.a = jdVar;
        jdVar.setVerticalScrollBarEnabled(false);
        bm.x3(this.a, gyb.v0(null, gyb.X5, false));
        v8Var.addView(this.a);
        omc omcVar = new omc(this, context);
        this.b = omcVar;
        this.a.addView(omcVar, l3f.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: kmc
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
                        bm.H3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.d0();
                        break;
                }
            }
        });
        n7 n7Var = new n7((byte) 9, context, this);
        this.c = n7Var;
        n7Var.setTextSize(1, 16.0f);
        izb.A(this.c, gyb.Gi, null);
        izb.X(this.c, gyb.A6, null);
        izb.v(this.c, gyb.Hi, null);
        this.c.setCursorWidth(1.5f);
        n7 n7Var2 = this.c;
        n7Var2.setInputType(n7Var2.getInputType() | uv7.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        this.c.setGravity((ki6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(ki6.M0(2131745408, null));
        this.c.setCustomSelectionActionModeCallback(new i78((byte) 4));
        this.c.setOnKeyListener(new wi5(this, b3));
        this.c.addTextChangedListener(new sm6(this, (byte) 25));
        ro4 ro4Var = new ro4(context, null);
        this.e = ro4Var;
        ro4Var.setViewType(10);
        ro4 ro4Var2 = this.e;
        ro4Var2.x = false;
        ro4Var2.setItemsCount(3);
        ro4 ro4Var3 = this.e;
        int i4 = gyb.A8;
        int i5 = gyb.c6;
        ro4Var3.e(i4, i5, i5);
        v8Var.addView(this.e);
        bj5 bj5Var = new bj5(context, this.e, i2, cybVar, (byte) 2);
        this.f = bj5Var;
        bj5Var.e(by2.r(this.currentAccount).y(), true);
        this.f.d.setText(ki6.M0(2131747869, null));
        v8Var.addView(this.f);
        qb6 qb6Var = new qb6(1, false);
        gg9 gg9Var = new gg9(context, null);
        this.d = gg9Var;
        gg9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        gg9 gg9Var2 = this.d;
        nmc nmcVar = new nmc(this, context);
        this.h = nmcVar;
        gg9Var2.setAdapter(nmcVar);
        this.d.setLayoutManager(qb6Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(ki6.a0 ? 1 : 2);
        this.d.i(new js1((byte) 17));
        v8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new r8b(this, (byte) 11));
        this.s = wt4.b();
        wt4 wt4Var = new wt4(this.resourceProvider, context, false);
        this.r = wt4Var;
        wt4Var.setImageResource(R.drawable.floating_check);
        v8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: kmc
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
                        bm.H3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.d0();
                        break;
                }
            }
        });
        this.r.setContentDescription(ki6.M0(2131747896, null));
        int i6 = z2 ? 5 : 3;
        for (int i7 = 1; i7 <= i6; i7++) {
            String str = "non_contacts";
            if (this.y == 2) {
                if (i7 == 1) {
                    str = "existing_chats";
                    i = 1;
                } else if (i7 != 2 || this.J) {
                    if (i7 == (!this.J ? 1 : 0) + 2) {
                        str = "contacts";
                        i = 4;
                    }
                    i = 8;
                } else {
                    str = "new_chats";
                    i = 2;
                }
            } else if (z2) {
                if (i7 == 1) {
                    int i8 = oj7.w5;
                    i = 1;
                    str = "contacts";
                } else if (i7 == 2) {
                    int i9 = oj7.w5;
                    i = 2;
                } else if (i7 == 3) {
                    int i10 = oj7.w5;
                    str = "groups";
                    i = 4;
                } else if (i7 == 4) {
                    int i11 = oj7.w5;
                    str = "channels";
                    i = 8;
                } else {
                    int i12 = oj7.w5;
                    str = "bots";
                    i = 16;
                }
            } else if (i7 == 1) {
                int i13 = oj7.w5;
                str = "muted";
                i = 32;
            } else if (i7 == 2) {
                int i14 = oj7.w5;
                str = "read";
                i = 64;
            } else {
                int i15 = oj7.w5;
                str = "archived";
                i = 128;
            }
            if ((this.L & i) != 0) {
                lj5 lj5Var = new lj5(this.c.getContext(), str);
                this.b.a(lj5Var, false);
                lj5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.M;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                Long l = (Long) arrayList.get(i16);
                Object X1 = l.longValue() > 0 ? getMessagesController().X1(l) : getMessagesController().M0(Long.valueOf(-l.longValue()));
                if (X1 != null) {
                    lj5 lj5Var2 = new lj5(this.c.getContext(), X1);
                    this.b.a(lj5Var2, false);
                    lj5Var2.setOnClickListener(this);
                }
            }
        }
        e0();
        return this.fragmentView;
    }

    public final void d0() {
        wo6 wo6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < wo6Var.m(); i++) {
            if (wo6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(wo6Var.j(i)));
            }
        }
        lmc lmcVar = this.n;
        if (lmcVar != null) {
            lmcVar.a(this.L, arrayList);
        }
        finishFragment();
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.N) {
            bj5 bj5Var = this.f;
            if (bj5Var != null) {
                bj5Var.e(false, true);
            }
            nmc nmcVar = this.h;
            if (nmcVar != null) {
                nmcVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == uv7.T) {
                removeSelfFromStack();
            }
        } else if (this.d != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.d.getChildCount();
            int i3 = oj7.w5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.d.getChildAt(i4);
                if (childAt instanceof mj5) {
                    ((mj5) childAt).f(intValue);
                }
            }
        }
    }

    public final void e0() {
        byte b = this.y;
        if (b == 0) {
            int f = (getUserConfig().p() ? getMessagesController().n4.l1 : getMessagesController().n4.k1).f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(ki6.a0("MembersCountZero", null, 2131748337, ki6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(ki6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            dm dmVar = this.F;
            if (i2 == 0) {
                dmVar.getTitle().c(ki6.M0(2131745302, null), true, true);
                int i3 = this.T;
                dm dmVar2 = this.F;
                if (i3 > 0) {
                    dmVar2.getSubtitleTextView().c(ki6.M0(2131745301, null), true, true);
                    return;
                } else {
                    dmVar2.getSubtitleTextView().c(ki6.M0(2131745299, null), true, true);
                    return;
                }
            }
            jo title = dmVar.getTitle();
            int i4 = this.x;
            title.setText(ki6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            dm dmVar3 = this.F;
            if (i5 > 0) {
                dmVar3.getSubtitleTextView().setText(ki6.M0(2131745300, null));
            } else {
                dmVar3.getSubtitleTextView().setText(ki6.M0(2131745298, null));
            }
        }
    }

    public int getContainerHeight() {
        return this.E;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.X5));
        arrayList.add(new kzb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.f7));
        arrayList.add(new kzb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.g7));
        arrayList.add(new kzb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.h7));
        arrayList.add(new kzb(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.W6));
        arrayList.add(new kzb(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.b6));
        arrayList.add(new kzb(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Gi));
        arrayList.add(new kzb(this.d, 4, new Class[]{mj5.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, gyb.Ji));
        arrayList.add(new kzb(this.d, 4, new Class[]{mj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.c7));
        arrayList.add(new kzb(this.d, 4, new Class[]{mj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.d7));
        arrayList.add(new kzb(this.d, 4, new Class[]{mj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.e7));
        arrayList.add(new kzb(this.b, 0, new Class[]{lj5.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Li));
        arrayList.add(new kzb(this.b, 0, new Class[]{lj5.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Mi));
        return arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        lj5 lj5Var = (lj5) view;
        if (!lj5Var.E) {
            lj5 lj5Var2 = this.R;
            if (lj5Var2 != null) {
                lj5Var2.a();
            }
            this.R = lj5Var;
            lj5Var.b();
            return;
        }
        this.R = null;
        this.b.b(lj5Var);
        if (this.y == 2) {
            if (lj5Var.getUid() == -9223372036854775800L) {
                this.L &= -2;
            } else if (lj5Var.getUid() == -9223372036854775799L) {
                this.L &= -3;
            } else if (lj5Var.getUid() == Long.MIN_VALUE) {
                this.L &= -5;
            } else if (lj5Var.getUid() == -9223372036854775807L) {
                this.L &= -9;
            }
        } else if (lj5Var.getUid() == Long.MIN_VALUE) {
            int i = this.L;
            int i2 = oj7.w5;
            this.L = i & (-2);
        } else if (lj5Var.getUid() == -9223372036854775807L) {
            int i3 = this.L;
            int i4 = oj7.w5;
            this.L = i3 & (-3);
        } else if (lj5Var.getUid() == -9223372036854775806L) {
            int i5 = this.L;
            int i6 = oj7.w5;
            this.L = i5 & (-5);
        } else if (lj5Var.getUid() == -9223372036854775805L) {
            int i7 = this.L;
            int i8 = oj7.w5;
            this.L = i7 & (-9);
        } else if (lj5Var.getUid() == -9223372036854775804L) {
            int i9 = this.L;
            int i10 = oj7.w5;
            this.L = i9 & (-17);
        } else if (lj5Var.getUid() == -9223372036854775803L) {
            int i11 = this.L;
            int i12 = oj7.w5;
            this.L = i11 & (-33);
        } else if (lj5Var.getUid() == -9223372036854775802L) {
            int i13 = this.L;
            int i14 = oj7.w5;
            this.L = i13 & (-65);
        } else if (lj5Var.getUid() == -9223372036854775801L) {
            int i15 = this.L;
            int i16 = oj7.w5;
            this.L = i15 & (-129);
        }
        e0();
        b0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        uv7.f(this.currentAccount).b(this, uv7.N);
        uv7.f(this.currentAccount).b(this, 2);
        uv7.f(this.currentAccount).b(this, uv7.T);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        uv7.f(this.currentAccount).n(this, uv7.N);
        uv7.f(this.currentAccount).n(this, 2);
        uv7.f(this.currentAccount).n(this, uv7.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        bm.Y2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                izb.l(n7Var, 34, gyb.Gi, null);
                izb.v(this.c, gyb.Hi, null);
            }
            gg9 gg9Var = this.d;
            if (gg9Var != null) {
                gg9Var.E1();
            }
            jd jdVar = this.a;
            if (jdVar != null) {
                bm.x3(jdVar, gyb.v0(null, gyb.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof lj5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        omc omcVar = this.b;
        if (omcVar != null) {
            omcVar.requestLayout();
        }
    }
}
