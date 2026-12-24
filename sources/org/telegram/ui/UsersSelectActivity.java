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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements tw7, View.OnClickListener {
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
    public kp6 P;
    public ArrayList Q;
    public wj5 R;
    public int S;
    public int T;
    public jd a;
    public opc b;
    public n7 c;
    public bi9 d;
    public po4 e;
    public mj5 f;
    public npc h;
    public lpc n;
    public wt4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new kp6();
        this.Q = new ArrayList();
        this.K = z;
        this.L = i;
        this.M = arrayList;
        this.y = (byte) 0;
        this.H = true;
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
    public final void a0() {
        long j;
        int childCount = this.d.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof xj5) {
                xj5 xj5Var = (xj5) childAt;
                Object object = xj5Var.getObject();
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
                    xj5Var.c(this.P.h(j) >= 0, true);
                    xj5Var.setCheckBoxEnabled(true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.Ki));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.h6));
        hashSet.add(Integer.valueOf(p0c.Y6));
        hashSet.add(Integer.valueOf(p0c.Z6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(Context context, View view, int i) {
        long j;
        boolean z;
        kp6 kp6Var = this.P;
        if (view instanceof xj5) {
            xj5 xj5Var = (xj5) view;
            Object object = xj5Var.getObject();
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
                    yi2 yi2Var = xj5Var.d;
                    z = yi2Var == null ? yi2Var.a.q : xj5Var.I;
                    int i3 = this.L;
                    if (z) {
                        this.L = i3 | i2;
                    } else {
                        this.L = i3 & (~i2);
                    }
                } else {
                    if (this.K) {
                        if (i == 1) {
                            int i4 = pk7.w5;
                            i2 = 1;
                            j = Long.MIN_VALUE;
                        } else if (i == 2) {
                            int i5 = pk7.w5;
                            i2 = 2;
                        } else if (i == 3) {
                            int i6 = pk7.w5;
                            j = -9223372036854775806L;
                            i2 = 4;
                        } else if (i == 4) {
                            int i7 = pk7.w5;
                            j = -9223372036854775805L;
                        } else {
                            int i8 = pk7.w5;
                            i2 = 16;
                            j = -9223372036854775804L;
                        }
                    } else if (i == 1) {
                        int i9 = pk7.w5;
                        i2 = 32;
                        j = -9223372036854775803L;
                    } else if (i == 2) {
                        int i10 = pk7.w5;
                        i2 = 64;
                        j = -9223372036854775802L;
                    } else {
                        int i11 = pk7.w5;
                        i2 = 128;
                        j = -9223372036854775801L;
                    }
                    yi2 yi2Var2 = xj5Var.d;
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
                    m0c.x(null, 2131747961, j41.b0(this), null);
                    return;
                }
            }
            boolean z3 = kp6Var.h(j) >= 0;
            if (z3) {
                this.b.b((wj5) kp6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= pk7.u1(this.currentAccount).n4.q1.f()) || this.x >= pk7.u1(this.currentAccount).n4.r1.f()) {
                qb6 qb6Var = new qb6(4, this.currentAccount, null, context, this);
                qb6Var.n2 = this.x;
                showDialog(qb6Var);
                return;
            } else {
                if (object instanceof TLRPC.User) {
                    pk7.u1(this.currentAccount).l4((TLRPC.User) object, !this.O, false);
                } else if (object instanceof TLRPC.Chat) {
                    pk7.u1(this.currentAccount).d4((TLRPC.Chat) object, !this.O);
                }
                wj5 wj5Var = new wj5(this.c.getContext(), object);
                this.b.a(wj5Var, true);
                wj5Var.setOnClickListener(this);
            }
            d0();
            if (this.O || this.N) {
                bm.I3(this.c);
            } else {
                xj5Var.c(!z3, true);
            }
            if (this.c.length() > 0) {
                this.c.setText((CharSequence) null);
            }
        }
    }

    public final void c0() {
        kp6 kp6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < kp6Var.m(); i++) {
            if (kp6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(kp6Var.j(i)));
            }
        }
        lpc lpcVar = this.n;
        if (lpcVar != null) {
            lpcVar.d(this.L, arrayList);
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i;
        final byte b = 0;
        this.O = false;
        this.N = false;
        this.Q.clear();
        this.P.b();
        k0c k0cVar = null;
        this.R = null;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            dm dmVar = new dm(parentActivity);
            dmVar.a = true;
            dmVar.b = bm.M(8.0f);
            jo joVar = new jo(parentActivity, true, true, true);
            dmVar.c = joVar;
            int i2 = p0c.u8;
            r1c.U(joVar, i2, null);
            joVar.setTextSize(bm.M(18.0f));
            joVar.setGravity(3);
            joVar.setTypeface(bm.o());
            joVar.setPadding(0, bm.M(6.0f), 0, bm.M(12.0f));
            dmVar.addView(joVar);
            jo joVar2 = new jo(parentActivity, true, true, true);
            dmVar.d = joVar2;
            joVar2.setTag(Integer.valueOf(p0c.v8));
            r1c.U(joVar2, i2, null);
            joVar2.setTextSize(bm.M(14.0f));
            joVar2.setGravity(3);
            joVar2.setPadding(0, 0, bm.M(10.0f), 0);
            dmVar.addView(joVar2);
            joVar.getDrawable().K = true;
            joVar2.getDrawable().K = true;
            a73 a73Var = a73.f;
            joVar.b(1.0f, 150L, a73Var);
            joVar2.b(1.0f, 150L, a73Var);
            dmVar.setClipChildren(false);
            this.F = dmVar;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = wi6.a0;
            aVar.addView(dmVar, o6f.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        byte b2 = this.y;
        boolean z2 = this.K;
        if (b2 == 0 || b2 == 2) {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(wi6.M0(2131750761, null));
            } else {
                aVar2.setTitle(wi6.M0(2131750685, null));
            }
        } else if (b2 == 1) {
            d0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 29));
        final byte b3 = 1;
        v8 v8Var = new v8(this, context, b3);
        this.fragmentView = v8Var;
        jd jdVar = new jd(this, context, (byte) 6);
        this.a = jdVar;
        jdVar.setVerticalScrollBarEnabled(false);
        bm.y3(this.a, p0c.v0(null, p0c.X5, false));
        v8Var.addView(this.a);
        opc opcVar = new opc(this, context);
        this.b = opcVar;
        this.a.addView(opcVar, o6f.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: kpc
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
                        bm.I3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.c0();
                        break;
                }
            }
        });
        n7 n7Var = new n7((byte) 9, context, this);
        this.c = n7Var;
        n7Var.setTextSize(1, 16.0f);
        r1c.A(this.c, p0c.Gi, null);
        r1c.X(this.c, p0c.A6, null);
        r1c.v(this.c, p0c.Hi, null);
        this.c.setCursorWidth(1.5f);
        n7 n7Var2 = this.c;
        n7Var2.setInputType(n7Var2.getInputType() | xw7.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        byte b4 = 16;
        this.c.setGravity((wi6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(wi6.M0(2131745358, null));
        this.c.setCustomSelectionActionModeCallback(new z88((byte) 4));
        this.c.setOnKeyListener(new hj5(this, b3));
        byte b5 = 25;
        this.c.addTextChangedListener(new fn6(this, b5));
        po4 po4Var = new po4(context, null);
        this.e = po4Var;
        po4Var.setViewType(10);
        po4 po4Var2 = this.e;
        po4Var2.x = false;
        po4Var2.setItemsCount(3);
        po4 po4Var3 = this.e;
        int i3 = p0c.A8;
        int i4 = p0c.c6;
        po4Var3.e(i3, i4, i4);
        v8Var.addView(this.e);
        mj5 mj5Var = new mj5(context, this.e, 1, k0cVar, (byte) 2);
        this.f = mj5Var;
        mj5Var.e(yx2.r(this.currentAccount).y(), true);
        this.f.d.setText(wi6.M0(2131747820, null));
        v8Var.addView(this.f);
        cc6 cc6Var = new cc6(1, false);
        bi9 bi9Var = new bi9(context, null);
        this.d = bi9Var;
        bi9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        bi9 bi9Var2 = this.d;
        npc npcVar = new npc(this, context);
        this.h = npcVar;
        bi9Var2.setAdapter(npcVar);
        this.d.setLayoutManager(cc6Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(wi6.a0 ? 1 : 2);
        this.d.i(new ej3(b4));
        v8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, b5));
        this.d.setOnScrollListener(new kab(this, (byte) 13));
        this.s = wt4.b();
        wt4 wt4Var = new wt4(this.resourceProvider, context, false);
        this.r = wt4Var;
        wt4Var.setImageResource(R.drawable.floating_check);
        v8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: kpc
            public final /* synthetic */ UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b3;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b42) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        bm.I3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.c0();
                        break;
                }
            }
        });
        this.r.setContentDescription(wi6.M0(2131747847, null));
        int i5 = z2 ? 5 : 3;
        for (int i6 = 1; i6 <= i5; i6++) {
            String str = "non_contacts";
            if (this.y == 2) {
                if (i6 == 1) {
                    str = "existing_chats";
                    i = 1;
                } else if (i6 != 2 || this.J) {
                    if (i6 == (!this.J ? 1 : 0) + 2) {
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
                    int i7 = pk7.w5;
                    i = 1;
                    str = "contacts";
                } else if (i6 == 2) {
                    int i8 = pk7.w5;
                    i = 2;
                } else if (i6 == 3) {
                    int i9 = pk7.w5;
                    str = "groups";
                    i = 4;
                } else if (i6 == 4) {
                    int i10 = pk7.w5;
                    str = "channels";
                    i = 8;
                } else {
                    int i11 = pk7.w5;
                    str = "bots";
                    i = 16;
                }
            } else if (i6 == 1) {
                int i12 = pk7.w5;
                str = "muted";
                i = 32;
            } else if (i6 == 2) {
                int i13 = pk7.w5;
                str = "read";
                i = 64;
            } else {
                int i14 = pk7.w5;
                str = "archived";
                i = 128;
            }
            if ((this.L & i) != 0) {
                wj5 wj5Var = new wj5(this.c.getContext(), str);
                this.b.a(wj5Var, false);
                wj5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.M;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i15 = 0; i15 < size; i15++) {
                Long l = (Long) arrayList.get(i15);
                Object Z1 = l.longValue() > 0 ? getMessagesController().Z1(l) : getMessagesController().M0(Long.valueOf(-l.longValue()));
                if (Z1 != null) {
                    wj5 wj5Var2 = new wj5(this.c.getContext(), Z1);
                    this.b.a(wj5Var2, false);
                    wj5Var2.setOnClickListener(this);
                }
            }
        }
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        byte b = this.y;
        if (b == 0) {
            int f = (getUserConfig().p() ? getMessagesController().n4.r1 : getMessagesController().n4.q1).f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(wi6.a0("MembersCountZero", null, 2131748288, wi6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(wi6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            dm dmVar = this.F;
            if (i2 == 0) {
                dmVar.getTitle().c(wi6.M0(2131745252, null), true, true);
                int i3 = this.T;
                dm dmVar2 = this.F;
                if (i3 > 0) {
                    dmVar2.getSubtitleTextView().c(wi6.M0(2131745251, null), true, true);
                    return;
                } else {
                    dmVar2.getSubtitleTextView().c(wi6.M0(2131745249, null), true, true);
                    return;
                }
            }
            jo title = dmVar.getTitle();
            int i4 = this.x;
            title.setText(wi6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            dm dmVar3 = this.F;
            if (i5 > 0) {
                dmVar3.getSubtitleTextView().setText(wi6.M0(2131745250, null));
            } else {
                dmVar3.getSubtitleTextView().setText(wi6.M0(2131745248, null));
            }
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.N) {
            mj5 mj5Var = this.f;
            if (mj5Var != null) {
                mj5Var.e(false, true);
            }
            npc npcVar = this.h;
            if (npcVar != null) {
                npcVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == xw7.T) {
                removeSelfFromStack();
            }
        } else if (this.d != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.d.getChildCount();
            int i3 = pk7.w5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.d.getChildAt(i4);
                if (childAt instanceof xj5) {
                    ((xj5) childAt).f(intValue);
                }
            }
        }
    }

    public int getContainerHeight() {
        return this.E;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        arrayList.add(new t1c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.f7));
        arrayList.add(new t1c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.g7));
        arrayList.add(new t1c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.h7));
        arrayList.add(new t1c(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.W6));
        arrayList.add(new t1c(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.b6));
        arrayList.add(new t1c(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Gi));
        arrayList.add(new t1c(this.d, 4, new Class[]{xj5.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.Ji));
        arrayList.add(new t1c(this.d, 4, new Class[]{xj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.c7));
        arrayList.add(new t1c(this.d, 4, new Class[]{xj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.d7));
        arrayList.add(new t1c(this.d, 4, new Class[]{xj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.e7));
        arrayList.add(new t1c(this.b, 0, new Class[]{wj5.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Li));
        arrayList.add(new t1c(this.b, 0, new Class[]{wj5.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Mi));
        return arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        wj5 wj5Var = (wj5) view;
        if (!wj5Var.E) {
            wj5 wj5Var2 = this.R;
            if (wj5Var2 != null) {
                wj5Var2.a();
            }
            this.R = wj5Var;
            wj5Var.b();
            return;
        }
        this.R = null;
        this.b.b(wj5Var);
        if (this.y == 2) {
            if (wj5Var.getUid() == -9223372036854775800L) {
                this.L &= -2;
            } else if (wj5Var.getUid() == -9223372036854775799L) {
                this.L &= -3;
            } else if (wj5Var.getUid() == Long.MIN_VALUE) {
                this.L &= -5;
            } else if (wj5Var.getUid() == -9223372036854775807L) {
                this.L &= -9;
            }
        } else if (wj5Var.getUid() == Long.MIN_VALUE) {
            int i = this.L;
            int i2 = pk7.w5;
            this.L = i & (-2);
        } else if (wj5Var.getUid() == -9223372036854775807L) {
            int i3 = this.L;
            int i4 = pk7.w5;
            this.L = i3 & (-3);
        } else if (wj5Var.getUid() == -9223372036854775806L) {
            int i5 = this.L;
            int i6 = pk7.w5;
            this.L = i5 & (-5);
        } else if (wj5Var.getUid() == -9223372036854775805L) {
            int i7 = this.L;
            int i8 = pk7.w5;
            this.L = i7 & (-9);
        } else if (wj5Var.getUid() == -9223372036854775804L) {
            int i9 = this.L;
            int i10 = pk7.w5;
            this.L = i9 & (-17);
        } else if (wj5Var.getUid() == -9223372036854775803L) {
            int i11 = this.L;
            int i12 = pk7.w5;
            this.L = i11 & (-33);
        } else if (wj5Var.getUid() == -9223372036854775802L) {
            int i13 = this.L;
            int i14 = pk7.w5;
            this.L = i13 & (-65);
        } else if (wj5Var.getUid() == -9223372036854775801L) {
            int i15 = this.L;
            int i16 = pk7.w5;
            this.L = i15 & (-129);
        }
        d0();
        a0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        xw7.f(this.currentAccount).b(this, xw7.N);
        xw7.f(this.currentAccount).b(this, 2);
        xw7.f(this.currentAccount).b(this, xw7.T);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xw7.f(this.currentAccount).n(this, xw7.N);
        xw7.f(this.currentAccount).n(this, 2);
        xw7.f(this.currentAccount).n(this, xw7.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        bm.Z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                r1c.l(n7Var, 34, p0c.Gi, null);
                r1c.v(this.c, p0c.Hi, null);
            }
            bi9 bi9Var = this.d;
            if (bi9Var != null) {
                bi9Var.F1();
            }
            jd jdVar = this.a;
            if (jdVar != null) {
                bm.y3(jdVar, p0c.v0(null, p0c.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof wj5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        opc opcVar = this.b;
        if (opcVar != null) {
            opcVar.requestLayout();
        }
    }
}
