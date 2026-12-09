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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements zu7, View.OnClickListener {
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
    public wn6 P;
    public ArrayList Q;
    public mi5 R;
    public int S;
    public int T;
    public jd a;
    public skc b;
    public n7 c;
    public hf9 d;
    public bo4 e;
    public bi5 f;
    public rkc h;
    public pkc n;
    public it4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new wn6();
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
            if (childAt instanceof ni5) {
                ni5 ni5Var = (ni5) childAt;
                Object object = ni5Var.getObject();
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
                    ni5Var.c(this.P.h(j) >= 0, true);
                    ni5Var.setCheckBoxEnabled(true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.Qi));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.n6));
        hashSet.add(Integer.valueOf(nwb.e7));
        hashSet.add(Integer.valueOf(nwb.f7));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.d6));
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
        wn6 wn6Var = this.P;
        if (view instanceof ni5) {
            ni5 ni5Var = (ni5) view;
            Object object = ni5Var.getObject();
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
                    mi2 mi2Var = ni5Var.d;
                    z = mi2Var == null ? mi2Var.a.q : ni5Var.I;
                    int i3 = this.L;
                    if (z) {
                        this.L = i3 | i2;
                    } else {
                        this.L = i3 & (~i2);
                    }
                } else {
                    if (this.K) {
                        if (i == 1) {
                            int i4 = xi7.w5;
                            i2 = 1;
                            j = Long.MIN_VALUE;
                        } else if (i == 2) {
                            int i5 = xi7.w5;
                            i2 = 2;
                        } else if (i == 3) {
                            int i6 = xi7.w5;
                            j = -9223372036854775806L;
                            i2 = 4;
                        } else if (i == 4) {
                            int i7 = xi7.w5;
                            j = -9223372036854775805L;
                        } else {
                            int i8 = xi7.w5;
                            i2 = 16;
                            j = -9223372036854775804L;
                        }
                    } else if (i == 1) {
                        int i9 = xi7.w5;
                        i2 = 32;
                        j = -9223372036854775803L;
                    } else if (i == 2) {
                        int i10 = xi7.w5;
                        i2 = 64;
                        j = -9223372036854775802L;
                    } else {
                        int i11 = xi7.w5;
                        i2 = 128;
                        j = -9223372036854775801L;
                    }
                    mi2 mi2Var2 = ni5Var.d;
                    if (mi2Var2 == null) {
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
                if (this.y == 1 && !we2.y(13, chat)) {
                    kwb.x(null, 2131748034, m41.b0(this), null);
                    return;
                }
            }
            boolean z3 = wn6Var.h(j) >= 0;
            if (z3) {
                this.b.b((mi5) wn6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= xi7.s1(this.currentAccount).n4.m1.f()) || this.x >= xi7.s1(this.currentAccount).n4.n1.f()) {
                fa6 fa6Var = new fa6(4, this.currentAccount, null, context, this);
                fa6Var.n2 = this.x;
                showDialog(fa6Var);
                return;
            } else {
                if (object instanceof TLRPC.User) {
                    xi7.s1(this.currentAccount).j4((TLRPC.User) object, !this.O, false);
                } else if (object instanceof TLRPC.Chat) {
                    xi7.s1(this.currentAccount).b4((TLRPC.Chat) object, !this.O);
                }
                mi5 mi5Var = new mi5(this.c.getContext(), object);
                this.b.a(mi5Var, true);
                mi5Var.setOnClickListener(this);
            }
            d0();
            if (this.O || this.N) {
                bm.H3(this.c);
            } else {
                ni5Var.c(!z3, true);
            }
            if (this.c.length() > 0) {
                this.c.setText((CharSequence) null);
            }
        }
    }

    public final void c0() {
        wn6 wn6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < wn6Var.m(); i++) {
            if (wn6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(wn6Var.j(i)));
            }
        }
        pkc pkcVar = this.n;
        if (pkcVar != null) {
            pkcVar.d(this.L, arrayList);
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
        iwb iwbVar = null;
        this.R = null;
        int i2 = 1;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            dm dmVar = new dm(parentActivity);
            dmVar.a = true;
            dmVar.b = bm.M(8.0f);
            io ioVar = new io(parentActivity, true, true, true);
            dmVar.c = ioVar;
            int i3 = nwb.A8;
            lxb.U(ioVar, i3, null);
            ioVar.setTextSize(bm.M(18.0f));
            ioVar.setGravity(3);
            ioVar.setTypeface(bm.o());
            ioVar.setPadding(0, bm.M(6.0f), 0, bm.M(12.0f));
            dmVar.addView(ioVar);
            io ioVar2 = new io(parentActivity, true, true, true);
            dmVar.d = ioVar2;
            ioVar2.setTag(Integer.valueOf(nwb.B8));
            lxb.U(ioVar2, i3, null);
            ioVar2.setTextSize(bm.M(14.0f));
            ioVar2.setGravity(3);
            ioVar2.setPadding(0, 0, bm.M(10.0f), 0);
            dmVar.addView(ioVar2);
            ioVar.getDrawable().K = true;
            ioVar2.getDrawable().K = true;
            t63 t63Var = t63.f;
            ioVar.b(1.0f, 150L, t63Var);
            ioVar2.b(1.0f, 150L, t63Var);
            dmVar.setClipChildren(false);
            this.F = dmVar;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = kh6.a0;
            aVar.addView(dmVar, k1f.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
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
                aVar2.setTitle(kh6.M0(2131750763, null));
            } else {
                aVar2.setTitle(kh6.M0(2131750687, null));
            }
        } else if (b2 == 1) {
            d0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 26));
        u8 u8Var = new u8(this, context, b3);
        this.fragmentView = u8Var;
        jd jdVar = new jd(this, context, (byte) 6);
        this.a = jdVar;
        jdVar.setVerticalScrollBarEnabled(false);
        bm.x3(this.a, nwb.x0(null, nwb.d6, false));
        u8Var.addView(this.a);
        skc skcVar = new skc(this, context);
        this.b = skcVar;
        this.a.addView(skcVar, k1f.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: okc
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
                        usersSelectActivity.c0();
                        break;
                }
            }
        });
        n7 n7Var = new n7((byte) 9, context, this);
        this.c = n7Var;
        n7Var.setTextSize(1, 16.0f);
        lxb.A(this.c, nwb.Mi, null);
        lxb.X(this.c, nwb.G6, null);
        lxb.v(this.c, nwb.Ni, null);
        this.c.setCursorWidth(1.5f);
        n7 n7Var2 = this.c;
        n7Var2.setInputType(n7Var2.getInputType() | dv7.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        this.c.setGravity((kh6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(kh6.M0(2131745432, null));
        this.c.setCustomSelectionActionModeCallback(new m68((byte) 4));
        final byte b4 = 1;
        this.c.setOnKeyListener(new wh5(this, b4));
        this.c.addTextChangedListener(new sl6(this, (byte) 25));
        bo4 bo4Var = new bo4(context, null);
        this.e = bo4Var;
        bo4Var.setViewType(10);
        bo4 bo4Var2 = this.e;
        bo4Var2.x = false;
        bo4Var2.setItemsCount(3);
        bo4 bo4Var3 = this.e;
        int i4 = nwb.G8;
        int i5 = nwb.i6;
        bo4Var3.e(i4, i5, i5);
        u8Var.addView(this.e);
        bi5 bi5Var = new bi5(context, this.e, i2, iwbVar, (byte) 2);
        this.f = bi5Var;
        bi5Var.e(sx2.r(this.currentAccount).y(), true);
        this.f.d.setText(kh6.M0(2131747893, null));
        u8Var.addView(this.f);
        ra6 ra6Var = new ra6(1, false);
        hf9 hf9Var = new hf9(context, null);
        this.d = hf9Var;
        hf9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        hf9 hf9Var2 = this.d;
        rkc rkcVar = new rkc(this, context);
        this.h = rkcVar;
        hf9Var2.setAdapter(rkcVar);
        this.d.setLayoutManager(ra6Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(kh6.a0 ? 1 : 2);
        this.d.i(new ms1((byte) 17));
        u8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new c7b(this, (byte) 11));
        this.s = it4.b();
        it4 it4Var = new it4(this.resourceProvider, context, false);
        this.r = it4Var;
        it4Var.setImageResource(R.drawable.floating_check);
        u8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: okc
            public final /* synthetic */ UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b4;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b42) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        bm.H3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.c0();
                        break;
                }
            }
        });
        this.r.setContentDescription(kh6.M0(2131747920, null));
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
                    int i8 = xi7.w5;
                    i = 1;
                    str = "contacts";
                } else if (i7 == 2) {
                    int i9 = xi7.w5;
                    i = 2;
                } else if (i7 == 3) {
                    int i10 = xi7.w5;
                    str = "groups";
                    i = 4;
                } else if (i7 == 4) {
                    int i11 = xi7.w5;
                    str = "channels";
                    i = 8;
                } else {
                    int i12 = xi7.w5;
                    str = "bots";
                    i = 16;
                }
            } else if (i7 == 1) {
                int i13 = xi7.w5;
                str = "muted";
                i = 32;
            } else if (i7 == 2) {
                int i14 = xi7.w5;
                str = "read";
                i = 64;
            } else {
                int i15 = xi7.w5;
                str = "archived";
                i = 128;
            }
            if ((this.L & i) != 0) {
                mi5 mi5Var = new mi5(this.c.getContext(), str);
                this.b.a(mi5Var, false);
                mi5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.M;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                Long l = (Long) arrayList.get(i16);
                Object X1 = l.longValue() > 0 ? getMessagesController().X1(l) : getMessagesController().M0(Long.valueOf(-l.longValue()));
                if (X1 != null) {
                    mi5 mi5Var2 = new mi5(this.c.getContext(), X1);
                    this.b.a(mi5Var2, false);
                    mi5Var2.setOnClickListener(this);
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
                aVar.setSubtitle(kh6.a0("MembersCountZero", null, 2131748354, kh6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(kh6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            dm dmVar = this.F;
            if (i2 == 0) {
                dmVar.getTitle().c(kh6.M0(2131745332, null), true, true);
                int i3 = this.T;
                dm dmVar2 = this.F;
                if (i3 > 0) {
                    dmVar2.getSubtitleTextView().c(kh6.M0(2131745331, null), true, true);
                    return;
                } else {
                    dmVar2.getSubtitleTextView().c(kh6.M0(2131745329, null), true, true);
                    return;
                }
            }
            io title = dmVar.getTitle();
            int i4 = this.x;
            title.setText(kh6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            dm dmVar3 = this.F;
            if (i5 > 0) {
                dmVar3.getSubtitleTextView().setText(kh6.M0(2131745330, null));
            } else {
                dmVar3.getSubtitleTextView().setText(kh6.M0(2131745328, null));
            }
        }
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.N) {
            bi5 bi5Var = this.f;
            if (bi5Var != null) {
                bi5Var.e(false, true);
            }
            rkc rkcVar = this.h;
            if (rkcVar != null) {
                rkcVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == dv7.T) {
                removeSelfFromStack();
            }
        } else if (this.d != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.d.getChildCount();
            int i3 = xi7.w5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.d.getChildAt(i4);
                if (childAt instanceof ni5) {
                    ((ni5) childAt).f(intValue);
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
        arrayList.add(new nxb(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
        arrayList.add(new nxb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l7));
        arrayList.add(new nxb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.m7));
        arrayList.add(new nxb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.n7));
        arrayList.add(new nxb(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.c7));
        arrayList.add(new nxb(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.h6));
        arrayList.add(new nxb(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Mi));
        arrayList.add(new nxb(this.d, 4, new Class[]{ni5.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.Pi));
        arrayList.add(new nxb(this.d, 4, new Class[]{ni5.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.i7));
        arrayList.add(new nxb(this.d, 4, new Class[]{ni5.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.j7));
        arrayList.add(new nxb(this.d, 4, new Class[]{ni5.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.k7));
        arrayList.add(new nxb(this.b, 0, new Class[]{mi5.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ri));
        arrayList.add(new nxb(this.b, 0, new Class[]{mi5.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Si));
        return arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        mi5 mi5Var = (mi5) view;
        if (!mi5Var.E) {
            mi5 mi5Var2 = this.R;
            if (mi5Var2 != null) {
                mi5Var2.a();
            }
            this.R = mi5Var;
            mi5Var.b();
            return;
        }
        this.R = null;
        this.b.b(mi5Var);
        if (this.y == 2) {
            if (mi5Var.getUid() == -9223372036854775800L) {
                this.L &= -2;
            } else if (mi5Var.getUid() == -9223372036854775799L) {
                this.L &= -3;
            } else if (mi5Var.getUid() == Long.MIN_VALUE) {
                this.L &= -5;
            } else if (mi5Var.getUid() == -9223372036854775807L) {
                this.L &= -9;
            }
        } else if (mi5Var.getUid() == Long.MIN_VALUE) {
            int i = this.L;
            int i2 = xi7.w5;
            this.L = i & (-2);
        } else if (mi5Var.getUid() == -9223372036854775807L) {
            int i3 = this.L;
            int i4 = xi7.w5;
            this.L = i3 & (-3);
        } else if (mi5Var.getUid() == -9223372036854775806L) {
            int i5 = this.L;
            int i6 = xi7.w5;
            this.L = i5 & (-5);
        } else if (mi5Var.getUid() == -9223372036854775805L) {
            int i7 = this.L;
            int i8 = xi7.w5;
            this.L = i7 & (-9);
        } else if (mi5Var.getUid() == -9223372036854775804L) {
            int i9 = this.L;
            int i10 = xi7.w5;
            this.L = i9 & (-17);
        } else if (mi5Var.getUid() == -9223372036854775803L) {
            int i11 = this.L;
            int i12 = xi7.w5;
            this.L = i11 & (-33);
        } else if (mi5Var.getUid() == -9223372036854775802L) {
            int i13 = this.L;
            int i14 = xi7.w5;
            this.L = i13 & (-65);
        } else if (mi5Var.getUid() == -9223372036854775801L) {
            int i15 = this.L;
            int i16 = xi7.w5;
            this.L = i15 & (-129);
        }
        d0();
        a0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        dv7.f(this.currentAccount).b(this, dv7.N);
        dv7.f(this.currentAccount).b(this, 2);
        dv7.f(this.currentAccount).b(this, dv7.T);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.f(this.currentAccount).n(this, dv7.N);
        dv7.f(this.currentAccount).n(this, 2);
        dv7.f(this.currentAccount).n(this, dv7.T);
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
                lxb.l(n7Var, 34, nwb.Mi, null);
                lxb.v(this.c, nwb.Ni, null);
            }
            hf9 hf9Var = this.d;
            if (hf9Var != null) {
                hf9Var.E1();
            }
            jd jdVar = this.a;
            if (jdVar != null) {
                bm.x3(jdVar, nwb.x0(null, nwb.d6, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof mi5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        skc skcVar = this.b;
        if (skcVar != null) {
            skcVar.requestLayout();
        }
    }
}
