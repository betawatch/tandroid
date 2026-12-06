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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements ut7, View.OnClickListener {
    public int E;
    public wl F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public qm6 P;
    public ArrayList Q;
    public ih5 R;
    public int S;
    public int T;
    public kd a;
    public zjc b;
    public n7 c;
    public ce9 d;
    public wn4 e;
    public xg5 f;
    public yjc h;
    public wjc n;
    public ct4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new qm6();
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
            if (childAt instanceof jh5) {
                jh5 jh5Var = (jh5) childAt;
                Object object = jh5Var.getObject();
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
                    jh5Var.c(this.P.h(j) >= 0, true);
                    jh5Var.setCheckBoxEnabled(true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.Qi));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.n6));
        hashSet.add(Integer.valueOf(svb.e7));
        hashSet.add(Integer.valueOf(svb.f7));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.d6));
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
        qm6 qm6Var = this.P;
        if (view instanceof jh5) {
            jh5 jh5Var = (jh5) view;
            Object object = jh5Var.getObject();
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
                    ii2 ii2Var = jh5Var.d;
                    z = ii2Var == null ? ii2Var.a.q : jh5Var.I;
                    int i3 = this.L;
                    if (z) {
                        this.L = i3 | i2;
                    } else {
                        this.L = i3 & (~i2);
                    }
                } else {
                    if (this.K) {
                        if (i == 1) {
                            int i4 = qh7.w5;
                            i2 = 1;
                            j = Long.MIN_VALUE;
                        } else if (i == 2) {
                            int i5 = qh7.w5;
                            i2 = 2;
                        } else if (i == 3) {
                            int i6 = qh7.w5;
                            j = -9223372036854775806L;
                            i2 = 4;
                        } else if (i == 4) {
                            int i7 = qh7.w5;
                            j = -9223372036854775805L;
                        } else {
                            int i8 = qh7.w5;
                            i2 = 16;
                            j = -9223372036854775804L;
                        }
                    } else if (i == 1) {
                        int i9 = qh7.w5;
                        i2 = 32;
                        j = -9223372036854775803L;
                    } else if (i == 2) {
                        int i10 = qh7.w5;
                        i2 = 64;
                        j = -9223372036854775802L;
                    } else {
                        int i11 = qh7.w5;
                        i2 = 128;
                        j = -9223372036854775801L;
                    }
                    ii2 ii2Var2 = jh5Var.d;
                    if (ii2Var2 == null) {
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
                if (this.y == 1 && !se2.y(13, chat)) {
                    pvb.x(null, 2131748043, h41.b0(this), null);
                    return;
                }
            }
            boolean z3 = qm6Var.h(j) >= 0;
            if (z3) {
                this.b.b((ih5) qm6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= qh7.s1(this.currentAccount).n4.m1.f()) || this.x >= qh7.s1(this.currentAccount).n4.n1.f()) {
                z86 z86Var = new z86(4, this.currentAccount, null, context, this);
                z86Var.n2 = this.x;
                showDialog(z86Var);
                return;
            } else {
                if (object instanceof TLRPC.User) {
                    qh7.s1(this.currentAccount).j4((TLRPC.User) object, !this.O, false);
                } else if (object instanceof TLRPC.Chat) {
                    qh7.s1(this.currentAccount).b4((TLRPC.Chat) object, !this.O);
                }
                ih5 ih5Var = new ih5(this.c.getContext(), object);
                this.b.a(ih5Var, true);
                ih5Var.setOnClickListener(this);
            }
            d0();
            if (this.O || this.N) {
                ul.G3(this.c);
            } else {
                jh5Var.c(!z3, true);
            }
            if (this.c.length() > 0) {
                this.c.setText((CharSequence) null);
            }
        }
    }

    public final void c0() {
        qm6 qm6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < qm6Var.m(); i++) {
            if (qm6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(qm6Var.j(i)));
            }
        }
        wjc wjcVar = this.n;
        if (wjcVar != null) {
            wjcVar.d(this.L, arrayList);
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
        nvb nvbVar = null;
        this.R = null;
        int i2 = 1;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            wl wlVar = new wl(parentActivity);
            wlVar.a = true;
            wlVar.b = ul.M(8.0f);
            ao aoVar = new ao(parentActivity, true, true, true);
            wlVar.c = aoVar;
            int i3 = svb.A8;
            qwb.U(aoVar, i3, null);
            aoVar.setTextSize(ul.M(18.0f));
            aoVar.setGravity(3);
            aoVar.setTypeface(ul.o());
            aoVar.setPadding(0, ul.M(6.0f), 0, ul.M(12.0f));
            wlVar.addView(aoVar);
            ao aoVar2 = new ao(parentActivity, true, true, true);
            wlVar.d = aoVar2;
            aoVar2.setTag(Integer.valueOf(svb.B8));
            qwb.U(aoVar2, i3, null);
            aoVar2.setTextSize(ul.M(14.0f));
            aoVar2.setGravity(3);
            aoVar2.setPadding(0, 0, ul.M(10.0f), 0);
            wlVar.addView(aoVar2);
            aoVar.getDrawable().K = true;
            aoVar2.getDrawable().K = true;
            n63 n63Var = n63.f;
            aoVar.b(1.0f, 150L, n63Var);
            aoVar2.b(1.0f, 150L, n63Var);
            wlVar.setClipChildren(false);
            this.F = wlVar;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = fg6.a0;
            aVar.addView(wlVar, n0f.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        byte b2 = this.y;
        boolean z2 = this.K;
        byte b3 = 2;
        if (b2 == 0 || b2 == 2) {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(fg6.M0(2131750763, null));
            } else {
                aVar2.setTitle(fg6.M0(2131750687, null));
            }
        } else if (b2 == 1) {
            d0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 26));
        u8 u8Var = new u8(this, context, b3);
        this.fragmentView = u8Var;
        kd kdVar = new kd(this, context, (byte) 6);
        this.a = kdVar;
        kdVar.setVerticalScrollBarEnabled(false);
        ul.w3(this.a, svb.x0(null, svb.d6, false));
        u8Var.addView(this.a);
        zjc zjcVar = new zjc(this, context);
        this.b = zjcVar;
        this.a.addView(zjcVar, n0f.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: vjc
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
                        ul.G3(usersSelectActivity.c);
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
        qwb.A(this.c, svb.Mi, null);
        qwb.X(this.c, svb.G6, null);
        qwb.v(this.c, svb.Ni, null);
        this.c.setCursorWidth(1.5f);
        n7 n7Var2 = this.c;
        n7Var2.setInputType(n7Var2.getInputType() | yt7.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        byte b4 = 16;
        this.c.setGravity((fg6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(fg6.M0(2131745441, null));
        this.c.setCustomSelectionActionModeCallback(new f58((byte) 4));
        final byte b5 = 1;
        this.c.setOnKeyListener(new sg5(this, b5));
        this.c.addTextChangedListener(new fm6(this, (byte) 23));
        wn4 wn4Var = new wn4(context, null);
        this.e = wn4Var;
        wn4Var.setViewType(10);
        wn4 wn4Var2 = this.e;
        wn4Var2.x = false;
        wn4Var2.setItemsCount(3);
        wn4 wn4Var3 = this.e;
        int i4 = svb.G8;
        int i5 = svb.i6;
        wn4Var3.e(i4, i5, i5);
        u8Var.addView(this.e);
        byte b6 = 10;
        xg5 xg5Var = new xg5(context, this.e, i2, nvbVar, (byte) 2);
        this.f = xg5Var;
        xg5Var.e(nx2.r(this.currentAccount).y(), true);
        this.f.d.setText(fg6.M0(2131747902, null));
        u8Var.addView(this.f);
        l96 l96Var = new l96(1, false);
        ce9 ce9Var = new ce9(context, null);
        this.d = ce9Var;
        ce9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        ce9 ce9Var2 = this.d;
        yjc yjcVar = new yjc(this, context);
        this.h = yjcVar;
        ce9Var2.setAdapter(yjcVar);
        this.d.setLayoutManager(l96Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(fg6.a0 ? 1 : 2);
        this.d.i(new hs1(b4));
        u8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new y6b(this, b6));
        this.s = ct4.b();
        ct4 ct4Var = new ct4(this.resourceProvider, context, false);
        this.r = ct4Var;
        ct4Var.setImageResource(R.drawable.floating_check);
        u8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: vjc
            public final /* synthetic */ UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b5;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b42) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        ul.G3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.c0();
                        break;
                }
            }
        });
        this.r.setContentDescription(fg6.M0(2131747929, null));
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
                    int i8 = qh7.w5;
                    i = 1;
                    str = "contacts";
                } else if (i7 == 2) {
                    int i9 = qh7.w5;
                    i = 2;
                } else if (i7 == 3) {
                    int i10 = qh7.w5;
                    str = "groups";
                    i = 4;
                } else if (i7 == 4) {
                    int i11 = qh7.w5;
                    str = "channels";
                    i = 8;
                } else {
                    int i12 = qh7.w5;
                    str = "bots";
                    i = 16;
                }
            } else if (i7 == 1) {
                int i13 = qh7.w5;
                str = "muted";
                i = 32;
            } else if (i7 == 2) {
                int i14 = qh7.w5;
                str = "read";
                i = 64;
            } else {
                int i15 = qh7.w5;
                str = "archived";
                i = 128;
            }
            if ((this.L & i) != 0) {
                ih5 ih5Var = new ih5(this.c.getContext(), str);
                this.b.a(ih5Var, false);
                ih5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.M;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                Long l = (Long) arrayList.get(i16);
                Object X1 = l.longValue() > 0 ? getMessagesController().X1(l) : getMessagesController().M0(Long.valueOf(-l.longValue()));
                if (X1 != null) {
                    ih5 ih5Var2 = new ih5(this.c.getContext(), X1);
                    this.b.a(ih5Var2, false);
                    ih5Var2.setOnClickListener(this);
                }
            }
        }
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        byte b = this.y;
        if (b == 0) {
            int f = (getUserConfig().p() ? getMessagesController().n4.n1 : getMessagesController().n4.m1).f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(fg6.a0("MembersCountZero", null, 2131748363, fg6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(fg6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            wl wlVar = this.F;
            if (i2 == 0) {
                wlVar.getTitle().c(fg6.M0(2131745341, null), true, true);
                int i3 = this.T;
                wl wlVar2 = this.F;
                if (i3 > 0) {
                    wlVar2.getSubtitleTextView().c(fg6.M0(2131745340, null), true, true);
                    return;
                } else {
                    wlVar2.getSubtitleTextView().c(fg6.M0(2131745338, null), true, true);
                    return;
                }
            }
            ao title = wlVar.getTitle();
            int i4 = this.x;
            title.setText(fg6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            wl wlVar3 = this.F;
            if (i5 > 0) {
                wlVar3.getSubtitleTextView().setText(fg6.M0(2131745339, null));
            } else {
                wlVar3.getSubtitleTextView().setText(fg6.M0(2131745337, null));
            }
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.N) {
            xg5 xg5Var = this.f;
            if (xg5Var != null) {
                xg5Var.e(false, true);
            }
            yjc yjcVar = this.h;
            if (yjcVar != null) {
                yjcVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == yt7.T) {
                removeSelfFromStack();
            }
        } else if (this.d != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.d.getChildCount();
            int i3 = qh7.w5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.d.getChildAt(i4);
                if (childAt instanceof jh5) {
                    ((jh5) childAt).f(intValue);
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
        arrayList.add(new swb(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        arrayList.add(new swb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l7));
        arrayList.add(new swb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.m7));
        arrayList.add(new swb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.n7));
        arrayList.add(new swb(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.c7));
        arrayList.add(new swb(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h6));
        arrayList.add(new swb(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Mi));
        arrayList.add(new swb(this.d, 4, new Class[]{jh5.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.Pi));
        arrayList.add(new swb(this.d, 4, new Class[]{jh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.i7));
        arrayList.add(new swb(this.d, 4, new Class[]{jh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.j7));
        arrayList.add(new swb(this.d, 4, new Class[]{jh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.k7));
        arrayList.add(new swb(this.b, 0, new Class[]{ih5.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ri));
        arrayList.add(new swb(this.b, 0, new Class[]{ih5.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Si));
        return arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ih5 ih5Var = (ih5) view;
        if (!ih5Var.E) {
            ih5 ih5Var2 = this.R;
            if (ih5Var2 != null) {
                ih5Var2.a();
            }
            this.R = ih5Var;
            ih5Var.b();
            return;
        }
        this.R = null;
        this.b.b(ih5Var);
        if (this.y == 2) {
            if (ih5Var.getUid() == -9223372036854775800L) {
                this.L &= -2;
            } else if (ih5Var.getUid() == -9223372036854775799L) {
                this.L &= -3;
            } else if (ih5Var.getUid() == Long.MIN_VALUE) {
                this.L &= -5;
            } else if (ih5Var.getUid() == -9223372036854775807L) {
                this.L &= -9;
            }
        } else if (ih5Var.getUid() == Long.MIN_VALUE) {
            int i = this.L;
            int i2 = qh7.w5;
            this.L = i & (-2);
        } else if (ih5Var.getUid() == -9223372036854775807L) {
            int i3 = this.L;
            int i4 = qh7.w5;
            this.L = i3 & (-3);
        } else if (ih5Var.getUid() == -9223372036854775806L) {
            int i5 = this.L;
            int i6 = qh7.w5;
            this.L = i5 & (-5);
        } else if (ih5Var.getUid() == -9223372036854775805L) {
            int i7 = this.L;
            int i8 = qh7.w5;
            this.L = i7 & (-9);
        } else if (ih5Var.getUid() == -9223372036854775804L) {
            int i9 = this.L;
            int i10 = qh7.w5;
            this.L = i9 & (-17);
        } else if (ih5Var.getUid() == -9223372036854775803L) {
            int i11 = this.L;
            int i12 = qh7.w5;
            this.L = i11 & (-33);
        } else if (ih5Var.getUid() == -9223372036854775802L) {
            int i13 = this.L;
            int i14 = qh7.w5;
            this.L = i13 & (-65);
        } else if (ih5Var.getUid() == -9223372036854775801L) {
            int i15 = this.L;
            int i16 = qh7.w5;
            this.L = i15 & (-129);
        }
        d0();
        a0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        yt7.f(this.currentAccount).b(this, yt7.N);
        yt7.f(this.currentAccount).b(this, 2);
        yt7.f(this.currentAccount).b(this, yt7.T);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.f(this.currentAccount).n(this, yt7.N);
        yt7.f(this.currentAccount).n(this, 2);
        yt7.f(this.currentAccount).n(this, yt7.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        ul.X2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                qwb.l(n7Var, 34, svb.Mi, null);
                qwb.v(this.c, svb.Ni, null);
            }
            ce9 ce9Var = this.d;
            if (ce9Var != null) {
                ce9Var.E1();
            }
            kd kdVar = this.a;
            if (kdVar != null) {
                ul.w3(kdVar, svb.x0(null, svb.d6, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof ih5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        zjc zjcVar = this.b;
        if (zjcVar != null) {
            zjcVar.requestLayout();
        }
    }
}
