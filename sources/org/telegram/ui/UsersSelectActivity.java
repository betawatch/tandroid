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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements zr7, View.OnClickListener {
    public int E;
    public ql F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public zl6 P;
    public ArrayList Q;
    public tg5 R;
    public int S;
    public int T;
    public fd a;
    public cic b;
    public l7 c;
    public lc9 d;
    public kn4 e;
    public ig5 f;
    public bic h;
    public zhc n;
    public qs4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new zl6();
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
            if (childAt instanceof ug5) {
                ug5 ug5Var = (ug5) childAt;
                Object object = ug5Var.getObject();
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
                    ug5Var.c(this.P.h(j) >= 0, true);
                    ug5Var.setCheckBoxEnabled(true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.Si));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.n6));
        hashSet.add(Integer.valueOf(wtb.e7));
        hashSet.add(Integer.valueOf(wtb.f7));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.d6));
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
        zl6 zl6Var = this.P;
        if (view instanceof ug5) {
            ug5 ug5Var = (ug5) view;
            Object object = ug5Var.getObject();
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
                    di2 di2Var = ug5Var.d;
                    z = di2Var == null ? di2Var.a.q : ug5Var.I;
                    int i3 = this.L;
                    if (z) {
                        this.L = i3 | i2;
                    } else {
                        this.L = i3 & (~i2);
                    }
                } else {
                    if (this.K) {
                        if (i == 1) {
                            int i4 = yg7.s5;
                            i2 = 1;
                            j = Long.MIN_VALUE;
                        } else if (i == 2) {
                            int i5 = yg7.s5;
                            i2 = 2;
                        } else if (i == 3) {
                            int i6 = yg7.s5;
                            j = -9223372036854775806L;
                            i2 = 4;
                        } else if (i == 4) {
                            int i7 = yg7.s5;
                            j = -9223372036854775805L;
                        } else {
                            int i8 = yg7.s5;
                            i2 = 16;
                            j = -9223372036854775804L;
                        }
                    } else if (i == 1) {
                        int i9 = yg7.s5;
                        i2 = 32;
                        j = -9223372036854775803L;
                    } else if (i == 2) {
                        int i10 = yg7.s5;
                        i2 = 64;
                        j = -9223372036854775802L;
                    } else {
                        int i11 = yg7.s5;
                        i2 = 128;
                        j = -9223372036854775801L;
                    }
                    di2 di2Var2 = ug5Var.d;
                    if (di2Var2 == null) {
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
                if (this.y == 1 && !ne2.y(13, chat)) {
                    ttb.x(null, 2131748042, b41.b0(this), null);
                    return;
                }
            }
            boolean z3 = zl6Var.h(j) >= 0;
            if (z3) {
                this.b.b((tg5) zl6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= yg7.s1(this.currentAccount).l4.l1.f()) || this.x >= yg7.s1(this.currentAccount).l4.m1.f()) {
                i86 i86Var = new i86(4, this.currentAccount, null, context, this);
                i86Var.n2 = this.x;
                showDialog(i86Var);
                return;
            } else {
                if (object instanceof TLRPC.User) {
                    yg7.s1(this.currentAccount).h4((TLRPC.User) object, !this.O, false);
                } else if (object instanceof TLRPC.Chat) {
                    yg7.s1(this.currentAccount).Z3((TLRPC.Chat) object, !this.O);
                }
                tg5 tg5Var = new tg5(this.c.getContext(), object);
                this.b.a(tg5Var, true);
                tg5Var.setOnClickListener(this);
            }
            d0();
            if (this.O || this.N) {
                ol.F3(this.c);
            } else {
                ug5Var.c(!z3, true);
            }
            if (this.c.length() > 0) {
                this.c.setText((CharSequence) null);
            }
        }
    }

    public final void c0() {
        zl6 zl6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < zl6Var.m(); i++) {
            if (zl6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(zl6Var.j(i)));
            }
        }
        zhc zhcVar = this.n;
        if (zhcVar != null) {
            zhcVar.a(this.L, arrayList);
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
        rtb rtbVar = null;
        this.R = null;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            ql qlVar = new ql(parentActivity);
            qlVar.a = true;
            qlVar.b = ol.M(8.0f);
            un unVar = new un(parentActivity, true, true, true);
            qlVar.c = unVar;
            int i2 = wtb.A8;
            uub.U(unVar, i2, null);
            unVar.setTextSize(ol.M(18.0f));
            unVar.setGravity(3);
            unVar.setTypeface(ol.o());
            unVar.setPadding(0, ol.M(6.0f), 0, ol.M(12.0f));
            qlVar.addView(unVar);
            un unVar2 = new un(parentActivity, true, true, true);
            qlVar.d = unVar2;
            unVar2.setTag(Integer.valueOf(wtb.B8));
            uub.U(unVar2, i2, null);
            unVar2.setTextSize(ol.M(14.0f));
            unVar2.setGravity(3);
            unVar2.setPadding(0, 0, ol.M(10.0f), 0);
            qlVar.addView(unVar2);
            unVar.getDrawable().K = true;
            unVar2.getDrawable().K = true;
            j63 j63Var = j63.f;
            unVar.b(1.0f, 150L, j63Var);
            unVar2.b(1.0f, 150L, j63Var);
            qlVar.setClipChildren(false);
            this.F = qlVar;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = of6.a0;
            aVar.addView(qlVar, sye.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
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
                aVar2.setTitle(of6.M0(2131750762, null));
            } else {
                aVar2.setTitle(of6.M0(2131750686, null));
            }
        } else if (b2 == 1) {
            d0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new at8(this, (byte) 26));
        s8 s8Var = new s8(this, context, b3);
        this.fragmentView = s8Var;
        fd fdVar = new fd(this, context, (byte) 6);
        this.a = fdVar;
        fdVar.setVerticalScrollBarEnabled(false);
        ol.v3(this.a, wtb.w0(null, wtb.d6, false));
        s8Var.addView(this.a);
        cic cicVar = new cic(this, context);
        this.b = cicVar;
        this.a.addView(cicVar, sye.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: yhc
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
                        ol.F3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.c0();
                        break;
                }
            }
        });
        byte b4 = 9;
        l7 l7Var = new l7((byte) 9, context, this);
        this.c = l7Var;
        l7Var.setTextSize(1, 16.0f);
        uub.A(this.c, wtb.Oi, null);
        uub.X(this.c, wtb.G6, null);
        uub.v(this.c, wtb.Pi, null);
        this.c.setCursorWidth(1.5f);
        l7 l7Var2 = this.c;
        l7Var2.setInputType(l7Var2.getInputType() | ds7.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        byte b5 = 16;
        this.c.setGravity((of6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(of6.M0(2131745483, null));
        this.c.setCustomSelectionActionModeCallback(new p38((byte) 4));
        final byte b6 = 1;
        this.c.setOnKeyListener(new dg5(this, b6));
        this.c.addTextChangedListener(new ol6(this, (byte) 23));
        kn4 kn4Var = new kn4(context, null);
        this.e = kn4Var;
        kn4Var.setViewType(10);
        kn4 kn4Var2 = this.e;
        kn4Var2.x = false;
        kn4Var2.setItemsCount(3);
        kn4 kn4Var3 = this.e;
        int i3 = wtb.G8;
        int i4 = wtb.i6;
        kn4Var3.e(i3, i4, i4);
        s8Var.addView(this.e);
        ig5 ig5Var = new ig5(context, this.e, 1, rtbVar, (byte) 2);
        this.f = ig5Var;
        ig5Var.e(ix2.r(this.currentAccount).y(), true);
        this.f.d.setText(of6.M0(2131747941, null));
        s8Var.addView(this.f);
        u86 u86Var = new u86(1, false);
        lc9 lc9Var = new lc9(context, null);
        this.d = lc9Var;
        lc9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        lc9 lc9Var2 = this.d;
        bic bicVar = new bic(this, context);
        this.h = bicVar;
        lc9Var2.setAdapter(bicVar);
        this.d.setLayoutManager(u86Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(of6.a0 ? 1 : 2);
        this.d.i(new bs1(b5));
        s8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new p6b(this, b4));
        this.s = qs4.b();
        qs4 qs4Var = new qs4(this.resourceProvider, context, false);
        this.r = qs4Var;
        qs4Var.setImageResource(R.drawable.floating_check);
        s8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: yhc
            public final /* synthetic */ UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b42) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        ol.F3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.c0();
                        break;
                }
            }
        });
        this.r.setContentDescription(of6.M0(2131747968, null));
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
                    int i7 = yg7.s5;
                    i = 1;
                    str = "contacts";
                } else if (i6 == 2) {
                    int i8 = yg7.s5;
                    i = 2;
                } else if (i6 == 3) {
                    int i9 = yg7.s5;
                    str = "groups";
                    i = 4;
                } else if (i6 == 4) {
                    int i10 = yg7.s5;
                    str = "channels";
                    i = 8;
                } else {
                    int i11 = yg7.s5;
                    str = "bots";
                    i = 16;
                }
            } else if (i6 == 1) {
                int i12 = yg7.s5;
                str = "muted";
                i = 32;
            } else if (i6 == 2) {
                int i13 = yg7.s5;
                str = "read";
                i = 64;
            } else {
                int i14 = yg7.s5;
                str = "archived";
                i = 128;
            }
            if ((this.L & i) != 0) {
                tg5 tg5Var = new tg5(this.c.getContext(), str);
                this.b.a(tg5Var, false);
                tg5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.M;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i15 = 0; i15 < size; i15++) {
                Long l = (Long) arrayList.get(i15);
                Object X1 = l.longValue() > 0 ? getMessagesController().X1(l) : getMessagesController().M0(Long.valueOf(-l.longValue()));
                if (X1 != null) {
                    tg5 tg5Var2 = new tg5(this.c.getContext(), X1);
                    this.b.a(tg5Var2, false);
                    tg5Var2.setOnClickListener(this);
                }
            }
        }
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        byte b = this.y;
        if (b == 0) {
            int f = (getUserConfig().p() ? getMessagesController().l4.m1 : getMessagesController().l4.l1).f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(of6.a0("MembersCountZero", null, 2131748362, of6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(of6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            ql qlVar = this.F;
            if (i2 == 0) {
                qlVar.getTitle().c(of6.M0(2131745383, null), true, true);
                int i3 = this.T;
                ql qlVar2 = this.F;
                if (i3 > 0) {
                    qlVar2.getSubtitleTextView().c(of6.M0(2131745382, null), true, true);
                    return;
                } else {
                    qlVar2.getSubtitleTextView().c(of6.M0(2131745380, null), true, true);
                    return;
                }
            }
            un title = qlVar.getTitle();
            int i4 = this.x;
            title.setText(of6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            ql qlVar3 = this.F;
            if (i5 > 0) {
                qlVar3.getSubtitleTextView().setText(of6.M0(2131745381, null));
            } else {
                qlVar3.getSubtitleTextView().setText(of6.M0(2131745379, null));
            }
        }
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.N) {
            ig5 ig5Var = this.f;
            if (ig5Var != null) {
                ig5Var.e(false, true);
            }
            bic bicVar = this.h;
            if (bicVar != null) {
                bicVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == ds7.R) {
                removeSelfFromStack();
            }
        } else if (this.d != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.d.getChildCount();
            int i3 = yg7.s5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.d.getChildAt(i4);
                if (childAt instanceof ug5) {
                    ((ug5) childAt).f(intValue);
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
        arrayList.add(new wub(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        arrayList.add(new wub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l7));
        arrayList.add(new wub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.m7));
        arrayList.add(new wub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.n7));
        arrayList.add(new wub(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.c7));
        arrayList.add(new wub(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h6));
        arrayList.add(new wub(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Oi));
        arrayList.add(new wub(this.d, 4, new Class[]{ug5.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.Ri));
        arrayList.add(new wub(this.d, 4, new Class[]{ug5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.i7));
        arrayList.add(new wub(this.d, 4, new Class[]{ug5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.j7));
        arrayList.add(new wub(this.d, 4, new Class[]{ug5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.k7));
        arrayList.add(new wub(this.b, 0, new Class[]{tg5.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ti));
        arrayList.add(new wub(this.b, 0, new Class[]{tg5.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ui));
        return arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        tg5 tg5Var = (tg5) view;
        if (!tg5Var.E) {
            tg5 tg5Var2 = this.R;
            if (tg5Var2 != null) {
                tg5Var2.a();
            }
            this.R = tg5Var;
            tg5Var.b();
            return;
        }
        this.R = null;
        this.b.b(tg5Var);
        if (this.y == 2) {
            if (tg5Var.getUid() == -9223372036854775800L) {
                this.L &= -2;
            } else if (tg5Var.getUid() == -9223372036854775799L) {
                this.L &= -3;
            } else if (tg5Var.getUid() == Long.MIN_VALUE) {
                this.L &= -5;
            } else if (tg5Var.getUid() == -9223372036854775807L) {
                this.L &= -9;
            }
        } else if (tg5Var.getUid() == Long.MIN_VALUE) {
            int i = this.L;
            int i2 = yg7.s5;
            this.L = i & (-2);
        } else if (tg5Var.getUid() == -9223372036854775807L) {
            int i3 = this.L;
            int i4 = yg7.s5;
            this.L = i3 & (-3);
        } else if (tg5Var.getUid() == -9223372036854775806L) {
            int i5 = this.L;
            int i6 = yg7.s5;
            this.L = i5 & (-5);
        } else if (tg5Var.getUid() == -9223372036854775805L) {
            int i7 = this.L;
            int i8 = yg7.s5;
            this.L = i7 & (-9);
        } else if (tg5Var.getUid() == -9223372036854775804L) {
            int i9 = this.L;
            int i10 = yg7.s5;
            this.L = i9 & (-17);
        } else if (tg5Var.getUid() == -9223372036854775803L) {
            int i11 = this.L;
            int i12 = yg7.s5;
            this.L = i11 & (-33);
        } else if (tg5Var.getUid() == -9223372036854775802L) {
            int i13 = this.L;
            int i14 = yg7.s5;
            this.L = i13 & (-65);
        } else if (tg5Var.getUid() == -9223372036854775801L) {
            int i15 = this.L;
            int i16 = yg7.s5;
            this.L = i15 & (-129);
        }
        d0();
        a0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ds7.f(this.currentAccount).b(this, ds7.N);
        ds7.f(this.currentAccount).b(this, 2);
        ds7.f(this.currentAccount).b(this, ds7.R);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ds7.f(this.currentAccount).n(this, ds7.N);
        ds7.f(this.currentAccount).n(this, 2);
        ds7.f(this.currentAccount).n(this, ds7.R);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        l7 l7Var = this.c;
        if (l7Var != null) {
            l7Var.requestFocus();
        }
        ol.W2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l7 l7Var = this.c;
            if (l7Var != null) {
                uub.l(l7Var, 34, wtb.Oi, null);
                uub.v(this.c, wtb.Pi, null);
            }
            lc9 lc9Var = this.d;
            if (lc9Var != null) {
                lc9Var.E1();
            }
            fd fdVar = this.a;
            if (fdVar != null) {
                ol.v3(fdVar, wtb.w0(null, wtb.d6, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof tg5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        cic cicVar = this.b;
        if (cicVar != null) {
            cicVar.requestLayout();
        }
    }
}
