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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements nt7, View.OnClickListener {
    public int E;
    public rl F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public lm6 P;
    public ArrayList Q;
    public ch5 R;
    public int S;
    public int T;
    public gd a;
    public sjc b;
    public m7 c;
    public td9 d;
    public vn4 e;
    public rg5 f;
    public rjc h;
    public pjc n;
    public at4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new lm6();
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
            if (childAt instanceof dh5) {
                dh5 dh5Var = (dh5) childAt;
                Object object = dh5Var.getObject();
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
                    dh5Var.c(this.P.h(j) >= 0, true);
                    dh5Var.setCheckBoxEnabled(true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.Si));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.n6));
        hashSet.add(Integer.valueOf(lvb.e7));
        hashSet.add(Integer.valueOf(lvb.f7));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
        hashSet.add(Integer.valueOf(lvb.d6));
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
        lm6 lm6Var = this.P;
        if (view instanceof dh5) {
            dh5 dh5Var = (dh5) view;
            Object object = dh5Var.getObject();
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
                    di2 di2Var = dh5Var.d;
                    z = di2Var == null ? di2Var.a.q : dh5Var.I;
                    int i3 = this.L;
                    if (z) {
                        this.L = i3 | i2;
                    } else {
                        this.L = i3 & (~i2);
                    }
                } else {
                    if (this.K) {
                        if (i == 1) {
                            int i4 = kh7.u5;
                            i2 = 1;
                            j = Long.MIN_VALUE;
                        } else if (i == 2) {
                            int i5 = kh7.u5;
                            i2 = 2;
                        } else if (i == 3) {
                            int i6 = kh7.u5;
                            j = -9223372036854775806L;
                            i2 = 4;
                        } else if (i == 4) {
                            int i7 = kh7.u5;
                            j = -9223372036854775805L;
                        } else {
                            int i8 = kh7.u5;
                            i2 = 16;
                            j = -9223372036854775804L;
                        }
                    } else if (i == 1) {
                        int i9 = kh7.u5;
                        i2 = 32;
                        j = -9223372036854775803L;
                    } else if (i == 2) {
                        int i10 = kh7.u5;
                        i2 = 64;
                        j = -9223372036854775802L;
                    } else {
                        int i11 = kh7.u5;
                        i2 = 128;
                        j = -9223372036854775801L;
                    }
                    di2 di2Var2 = dh5Var.d;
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
                    wub.y(null, 2131748042, c41.b0(this), null);
                    return;
                }
            }
            boolean z3 = lm6Var.h(j) >= 0;
            if (z3) {
                this.b.b((ch5) lm6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= kh7.s1(this.currentAccount).n4.m1.f()) || this.x >= kh7.s1(this.currentAccount).n4.n1.f()) {
                u86 u86Var = new u86(4, this.currentAccount, null, context, this);
                u86Var.n2 = this.x;
                showDialog(u86Var);
                return;
            } else {
                if (object instanceof TLRPC.User) {
                    kh7.s1(this.currentAccount).j4((TLRPC.User) object, !this.O, false);
                } else if (object instanceof TLRPC.Chat) {
                    kh7.s1(this.currentAccount).b4((TLRPC.Chat) object, !this.O);
                }
                ch5 ch5Var = new ch5(this.c.getContext(), object);
                this.b.a(ch5Var, true);
                ch5Var.setOnClickListener(this);
            }
            d0();
            if (this.O || this.N) {
                pl.G3(this.c);
            } else {
                dh5Var.c(!z3, true);
            }
            if (this.c.length() > 0) {
                this.c.setText((CharSequence) null);
            }
        }
    }

    public final void c0() {
        lm6 lm6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < lm6Var.m(); i++) {
            if (lm6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(lm6Var.j(i)));
            }
        }
        pjc pjcVar = this.n;
        if (pjcVar != null) {
            pjcVar.a(this.L, arrayList);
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
        hvb hvbVar = null;
        this.R = null;
        int i2 = 1;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            rl rlVar = new rl(parentActivity);
            rlVar.a = true;
            rlVar.b = pl.M(8.0f);
            vn vnVar = new vn(parentActivity, true, true, true);
            rlVar.c = vnVar;
            int i3 = lvb.A8;
            jwb.U(vnVar, i3, null);
            vnVar.setTextSize(pl.M(18.0f));
            vnVar.setGravity(3);
            vnVar.setTypeface(pl.o());
            vnVar.setPadding(0, pl.M(6.0f), 0, pl.M(12.0f));
            rlVar.addView(vnVar);
            vn vnVar2 = new vn(parentActivity, true, true, true);
            rlVar.d = vnVar2;
            vnVar2.setTag(Integer.valueOf(lvb.B8));
            jwb.U(vnVar2, i3, null);
            vnVar2.setTextSize(pl.M(14.0f));
            vnVar2.setGravity(3);
            vnVar2.setPadding(0, 0, pl.M(10.0f), 0);
            rlVar.addView(vnVar2);
            vnVar.getDrawable().K = true;
            vnVar2.getDrawable().K = true;
            j63 j63Var = j63.f;
            vnVar.b(1.0f, 150L, j63Var);
            vnVar2.b(1.0f, 150L, j63Var);
            rlVar.setClipChildren(false);
            this.F = rlVar;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = ag6.a0;
            aVar.addView(rlVar, j0f.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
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
                aVar2.setTitle(ag6.M0(2131750762, null));
            } else {
                aVar2.setTitle(ag6.M0(2131750686, null));
            }
        } else if (b2 == 1) {
            d0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 26));
        t8 t8Var = new t8(this, context, b3);
        this.fragmentView = t8Var;
        gd gdVar = new gd(this, context, (byte) 6);
        this.a = gdVar;
        gdVar.setVerticalScrollBarEnabled(false);
        pl.w3(this.a, lvb.w0(null, lvb.d6, false));
        t8Var.addView(this.a);
        sjc sjcVar = new sjc(this, context);
        this.b = sjcVar;
        this.a.addView(sjcVar, j0f.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: ojc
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
                        pl.G3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.c0();
                        break;
                }
            }
        });
        m7 m7Var = new m7((byte) 9, context, this);
        this.c = m7Var;
        m7Var.setTextSize(1, 16.0f);
        jwb.A(this.c, lvb.Oi, null);
        jwb.X(this.c, lvb.G6, null);
        jwb.v(this.c, lvb.Pi, null);
        this.c.setCursorWidth(1.5f);
        m7 m7Var2 = this.c;
        m7Var2.setInputType(m7Var2.getInputType() | rt7.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        byte b4 = 16;
        this.c.setGravity((ag6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(ag6.M0(2131745440, null));
        this.c.setCustomSelectionActionModeCallback(new y48((byte) 4));
        final byte b5 = 1;
        this.c.setOnKeyListener(new mg5(this, b5));
        this.c.addTextChangedListener(new am6(this, (byte) 23));
        vn4 vn4Var = new vn4(context, null);
        this.e = vn4Var;
        vn4Var.setViewType(10);
        vn4 vn4Var2 = this.e;
        vn4Var2.x = false;
        vn4Var2.setItemsCount(3);
        vn4 vn4Var3 = this.e;
        int i4 = lvb.G8;
        int i5 = lvb.i6;
        vn4Var3.e(i4, i5, i5);
        t8Var.addView(this.e);
        byte b6 = 10;
        rg5 rg5Var = new rg5(context, this.e, i2, hvbVar, (byte) 2);
        this.f = rg5Var;
        rg5Var.e(ix2.r(this.currentAccount).y(), true);
        this.f.d.setText(ag6.M0(2131747901, null));
        t8Var.addView(this.f);
        g96 g96Var = new g96(1, false);
        td9 td9Var = new td9(context, null);
        this.d = td9Var;
        td9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        td9 td9Var2 = this.d;
        rjc rjcVar = new rjc(this, context);
        this.h = rjcVar;
        td9Var2.setAdapter(rjcVar);
        this.d.setLayoutManager(g96Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(ag6.a0 ? 1 : 2);
        this.d.i(new bs1(b4));
        t8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new p6b(this, b6));
        this.s = at4.b();
        at4 at4Var = new at4(this.resourceProvider, context, false);
        this.r = at4Var;
        at4Var.setImageResource(R.drawable.floating_check);
        t8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: ojc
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
                        pl.G3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.c0();
                        break;
                }
            }
        });
        this.r.setContentDescription(ag6.M0(2131747928, null));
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
                    int i8 = kh7.u5;
                    i = 1;
                    str = "contacts";
                } else if (i7 == 2) {
                    int i9 = kh7.u5;
                    i = 2;
                } else if (i7 == 3) {
                    int i10 = kh7.u5;
                    str = "groups";
                    i = 4;
                } else if (i7 == 4) {
                    int i11 = kh7.u5;
                    str = "channels";
                    i = 8;
                } else {
                    int i12 = kh7.u5;
                    str = "bots";
                    i = 16;
                }
            } else if (i7 == 1) {
                int i13 = kh7.u5;
                str = "muted";
                i = 32;
            } else if (i7 == 2) {
                int i14 = kh7.u5;
                str = "read";
                i = 64;
            } else {
                int i15 = kh7.u5;
                str = "archived";
                i = 128;
            }
            if ((this.L & i) != 0) {
                ch5 ch5Var = new ch5(this.c.getContext(), str);
                this.b.a(ch5Var, false);
                ch5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.M;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                Long l = (Long) arrayList.get(i16);
                Object X1 = l.longValue() > 0 ? getMessagesController().X1(l) : getMessagesController().M0(Long.valueOf(-l.longValue()));
                if (X1 != null) {
                    ch5 ch5Var2 = new ch5(this.c.getContext(), X1);
                    this.b.a(ch5Var2, false);
                    ch5Var2.setOnClickListener(this);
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
                aVar.setSubtitle(ag6.a0("MembersCountZero", null, 2131748362, ag6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(ag6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            rl rlVar = this.F;
            if (i2 == 0) {
                rlVar.getTitle().c(ag6.M0(2131745340, null), true, true);
                int i3 = this.T;
                rl rlVar2 = this.F;
                if (i3 > 0) {
                    rlVar2.getSubtitleTextView().c(ag6.M0(2131745339, null), true, true);
                    return;
                } else {
                    rlVar2.getSubtitleTextView().c(ag6.M0(2131745337, null), true, true);
                    return;
                }
            }
            vn title = rlVar.getTitle();
            int i4 = this.x;
            title.setText(ag6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            rl rlVar3 = this.F;
            if (i5 > 0) {
                rlVar3.getSubtitleTextView().setText(ag6.M0(2131745338, null));
            } else {
                rlVar3.getSubtitleTextView().setText(ag6.M0(2131745336, null));
            }
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.N) {
            rg5 rg5Var = this.f;
            if (rg5Var != null) {
                rg5Var.e(false, true);
            }
            rjc rjcVar = this.h;
            if (rjcVar != null) {
                rjcVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == rt7.T) {
                removeSelfFromStack();
            }
        } else if (this.d != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.d.getChildCount();
            int i3 = kh7.u5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.d.getChildAt(i4);
                if (childAt instanceof dh5) {
                    ((dh5) childAt).f(intValue);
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
        arrayList.add(new lwb(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.d6));
        arrayList.add(new lwb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.l7));
        arrayList.add(new lwb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.m7));
        arrayList.add(new lwb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.n7));
        arrayList.add(new lwb(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.c7));
        arrayList.add(new lwb(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.h6));
        arrayList.add(new lwb(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Oi));
        arrayList.add(new lwb(this.d, 4, new Class[]{dh5.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.Ri));
        arrayList.add(new lwb(this.d, 4, new Class[]{dh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.i7));
        arrayList.add(new lwb(this.d, 4, new Class[]{dh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.j7));
        arrayList.add(new lwb(this.d, 4, new Class[]{dh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.k7));
        arrayList.add(new lwb(this.b, 0, new Class[]{ch5.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Ti));
        arrayList.add(new lwb(this.b, 0, new Class[]{ch5.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Ui));
        return arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ch5 ch5Var = (ch5) view;
        if (!ch5Var.E) {
            ch5 ch5Var2 = this.R;
            if (ch5Var2 != null) {
                ch5Var2.a();
            }
            this.R = ch5Var;
            ch5Var.b();
            return;
        }
        this.R = null;
        this.b.b(ch5Var);
        if (this.y == 2) {
            if (ch5Var.getUid() == -9223372036854775800L) {
                this.L &= -2;
            } else if (ch5Var.getUid() == -9223372036854775799L) {
                this.L &= -3;
            } else if (ch5Var.getUid() == Long.MIN_VALUE) {
                this.L &= -5;
            } else if (ch5Var.getUid() == -9223372036854775807L) {
                this.L &= -9;
            }
        } else if (ch5Var.getUid() == Long.MIN_VALUE) {
            int i = this.L;
            int i2 = kh7.u5;
            this.L = i & (-2);
        } else if (ch5Var.getUid() == -9223372036854775807L) {
            int i3 = this.L;
            int i4 = kh7.u5;
            this.L = i3 & (-3);
        } else if (ch5Var.getUid() == -9223372036854775806L) {
            int i5 = this.L;
            int i6 = kh7.u5;
            this.L = i5 & (-5);
        } else if (ch5Var.getUid() == -9223372036854775805L) {
            int i7 = this.L;
            int i8 = kh7.u5;
            this.L = i7 & (-9);
        } else if (ch5Var.getUid() == -9223372036854775804L) {
            int i9 = this.L;
            int i10 = kh7.u5;
            this.L = i9 & (-17);
        } else if (ch5Var.getUid() == -9223372036854775803L) {
            int i11 = this.L;
            int i12 = kh7.u5;
            this.L = i11 & (-33);
        } else if (ch5Var.getUid() == -9223372036854775802L) {
            int i13 = this.L;
            int i14 = kh7.u5;
            this.L = i13 & (-65);
        } else if (ch5Var.getUid() == -9223372036854775801L) {
            int i15 = this.L;
            int i16 = kh7.u5;
            this.L = i15 & (-129);
        }
        d0();
        a0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rt7.f(this.currentAccount).b(this, rt7.N);
        rt7.f(this.currentAccount).b(this, 2);
        rt7.f(this.currentAccount).b(this, rt7.T);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rt7.f(this.currentAccount).n(this, rt7.N);
        rt7.f(this.currentAccount).n(this, 2);
        rt7.f(this.currentAccount).n(this, rt7.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        m7 m7Var = this.c;
        if (m7Var != null) {
            m7Var.requestFocus();
        }
        pl.X2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            m7 m7Var = this.c;
            if (m7Var != null) {
                jwb.l(m7Var, 34, lvb.Oi, null);
                jwb.v(this.c, lvb.Pi, null);
            }
            td9 td9Var = this.d;
            if (td9Var != null) {
                td9Var.D1();
            }
            gd gdVar = this.a;
            if (gdVar != null) {
                pl.w3(gdVar, lvb.w0(null, lvb.d6, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof ch5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        sjc sjcVar = this.b;
        if (sjcVar != null) {
            sjcVar.requestLayout();
        }
    }
}
