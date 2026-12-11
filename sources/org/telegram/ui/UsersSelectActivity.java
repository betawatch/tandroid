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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements nu7, View.OnClickListener {
    public int E;
    public cm F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public vn6 P;
    public ArrayList Q;
    public li5 R;
    public int S;
    public int T;
    public id a;
    public jkc b;
    public n7 c;
    public ye9 d;
    public ao4 e;
    public bi5 f;
    public ikc h;
    public gkc n;
    public gt4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new vn6();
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
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.Qi));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.n6));
        hashSet.add(Integer.valueOf(jwb.e7));
        hashSet.add(Integer.valueOf(jwb.f7));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.d6));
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
            if (childAt instanceof mi5) {
                mi5 mi5Var = (mi5) childAt;
                Object object = mi5Var.getObject();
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
                    mi5Var.c(this.P.h(j) >= 0, true);
                    mi5Var.setCheckBoxEnabled(true);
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
        vn6 vn6Var = this.P;
        if (view instanceof mi5) {
            mi5 mi5Var = (mi5) view;
            Object object = mi5Var.getObject();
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
                    mi2 mi2Var = mi5Var.d;
                    z = mi2Var == null ? mi2Var.a.q : mi5Var.I;
                    int i3 = this.L;
                    if (z) {
                        this.L = i3 | i2;
                    } else {
                        this.L = i3 & (~i2);
                    }
                } else {
                    if (this.K) {
                        if (i == 1) {
                            int i4 = li7.w5;
                            i2 = 1;
                            j = Long.MIN_VALUE;
                        } else if (i == 2) {
                            int i5 = li7.w5;
                            i2 = 2;
                        } else if (i == 3) {
                            int i6 = li7.w5;
                            j = -9223372036854775806L;
                            i2 = 4;
                        } else if (i == 4) {
                            int i7 = li7.w5;
                            j = -9223372036854775805L;
                        } else {
                            int i8 = li7.w5;
                            i2 = 16;
                            j = -9223372036854775804L;
                        }
                    } else if (i == 1) {
                        int i9 = li7.w5;
                        i2 = 32;
                        j = -9223372036854775803L;
                    } else if (i == 2) {
                        int i10 = li7.w5;
                        i2 = 64;
                        j = -9223372036854775802L;
                    } else {
                        int i11 = li7.w5;
                        i2 = 128;
                        j = -9223372036854775801L;
                    }
                    mi2 mi2Var2 = mi5Var.d;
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
                if (this.y == 1 && !ve2.y(13, chat)) {
                    gwb.x(null, 2131748026, m41.b0(this), null);
                    return;
                }
            }
            boolean z3 = vn6Var.h(j) >= 0;
            if (z3) {
                this.b.b((li5) vn6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= li7.s1(this.currentAccount).n4.l1.f()) || this.x >= li7.s1(this.currentAccount).n4.m1.f()) {
                da6 da6Var = new da6(4, this.currentAccount, null, context, this);
                da6Var.n2 = this.x;
                showDialog(da6Var);
                return;
            } else {
                if (object instanceof TLRPC.User) {
                    li7.s1(this.currentAccount).j4((TLRPC.User) object, !this.O, false);
                } else if (object instanceof TLRPC.Chat) {
                    li7.s1(this.currentAccount).b4((TLRPC.Chat) object, !this.O);
                }
                li5 li5Var = new li5(this.c.getContext(), object);
                this.b.a(li5Var, true);
                li5Var.setOnClickListener(this);
            }
            e0();
            if (this.O || this.N) {
                am.H3(this.c);
            } else {
                mi5Var.c(!z3, true);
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
        ewb ewbVar = null;
        this.R = null;
        int i2 = 1;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            cm cmVar = new cm(parentActivity);
            cmVar.a = true;
            cmVar.b = am.M(8.0f);
            io ioVar = new io(parentActivity, true, true, true);
            cmVar.c = ioVar;
            int i3 = jwb.A8;
            hxb.U(ioVar, i3, null);
            ioVar.setTextSize(am.M(18.0f));
            ioVar.setGravity(3);
            ioVar.setTypeface(am.o());
            ioVar.setPadding(0, am.M(6.0f), 0, am.M(12.0f));
            cmVar.addView(ioVar);
            io ioVar2 = new io(parentActivity, true, true, true);
            cmVar.d = ioVar2;
            ioVar2.setTag(Integer.valueOf(jwb.B8));
            hxb.U(ioVar2, i3, null);
            ioVar2.setTextSize(am.M(14.0f));
            ioVar2.setGravity(3);
            ioVar2.setPadding(0, 0, am.M(10.0f), 0);
            cmVar.addView(ioVar2);
            ioVar.getDrawable().K = true;
            ioVar2.getDrawable().K = true;
            r63 r63Var = r63.f;
            ioVar.b(1.0f, 150L, r63Var);
            ioVar2.b(1.0f, 150L, r63Var);
            cmVar.setClipChildren(false);
            this.F = cmVar;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = jh6.a0;
            aVar.addView(cmVar, b1f.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        byte b2 = this.y;
        boolean z2 = this.K;
        if (b2 == 0 || b2 == 2) {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(jh6.M0(2131750764, null));
            } else {
                aVar2.setTitle(jh6.M0(2131750688, null));
            }
        } else if (b2 == 1) {
            e0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new mv8(this, (byte) 26));
        final byte b3 = 1;
        u8 u8Var = new u8(this, context, b3);
        this.fragmentView = u8Var;
        id idVar = new id(this, context, (byte) 6);
        this.a = idVar;
        idVar.setVerticalScrollBarEnabled(false);
        am.x3(this.a, jwb.x0(null, jwb.d6, false));
        u8Var.addView(this.a);
        jkc jkcVar = new jkc(this, context);
        this.b = jkcVar;
        this.a.addView(jkcVar, b1f.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: fkc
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
                        am.H3(usersSelectActivity.c);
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
        hxb.A(this.c, jwb.Mi, null);
        hxb.X(this.c, jwb.G6, null);
        hxb.v(this.c, jwb.Ni, null);
        this.c.setCursorWidth(1.5f);
        n7 n7Var2 = this.c;
        n7Var2.setInputType(n7Var2.getInputType() | ru7.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        this.c.setGravity((jh6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(jh6.M0(2131745424, null));
        this.c.setCustomSelectionActionModeCallback(new b68((byte) 4));
        this.c.setOnKeyListener(new wh5(this, b3));
        this.c.addTextChangedListener(new rl6(this, (byte) 25));
        ao4 ao4Var = new ao4(context, null);
        this.e = ao4Var;
        ao4Var.setViewType(10);
        ao4 ao4Var2 = this.e;
        ao4Var2.x = false;
        ao4Var2.setItemsCount(3);
        ao4 ao4Var3 = this.e;
        int i4 = jwb.G8;
        int i5 = jwb.i6;
        ao4Var3.e(i4, i5, i5);
        u8Var.addView(this.e);
        bi5 bi5Var = new bi5(context, this.e, i2, ewbVar, (byte) 2);
        this.f = bi5Var;
        bi5Var.e(px2.r(this.currentAccount).y(), true);
        this.f.d.setText(jh6.M0(2131747885, null));
        u8Var.addView(this.f);
        pa6 pa6Var = new pa6(1, false);
        ye9 ye9Var = new ye9(context, null);
        this.d = ye9Var;
        ye9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        ye9 ye9Var2 = this.d;
        ikc ikcVar = new ikc(this, context);
        this.h = ikcVar;
        ye9Var2.setAdapter(ikcVar);
        this.d.setLayoutManager(pa6Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(jh6.a0 ? 1 : 2);
        this.d.i(new ks1((byte) 17));
        u8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new y6b(this, (byte) 11));
        this.s = gt4.b();
        gt4 gt4Var = new gt4(this.resourceProvider, context, false);
        this.r = gt4Var;
        gt4Var.setImageResource(R.drawable.floating_check);
        u8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: fkc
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
                        am.H3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.d0();
                        break;
                }
            }
        });
        this.r.setContentDescription(jh6.M0(2131747912, null));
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
                    int i8 = li7.w5;
                    i = 1;
                    str = "contacts";
                } else if (i7 == 2) {
                    int i9 = li7.w5;
                    i = 2;
                } else if (i7 == 3) {
                    int i10 = li7.w5;
                    str = "groups";
                    i = 4;
                } else if (i7 == 4) {
                    int i11 = li7.w5;
                    str = "channels";
                    i = 8;
                } else {
                    int i12 = li7.w5;
                    str = "bots";
                    i = 16;
                }
            } else if (i7 == 1) {
                int i13 = li7.w5;
                str = "muted";
                i = 32;
            } else if (i7 == 2) {
                int i14 = li7.w5;
                str = "read";
                i = 64;
            } else {
                int i15 = li7.w5;
                str = "archived";
                i = 128;
            }
            if ((this.L & i) != 0) {
                li5 li5Var = new li5(this.c.getContext(), str);
                this.b.a(li5Var, false);
                li5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.M;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                Long l = (Long) arrayList.get(i16);
                Object X1 = l.longValue() > 0 ? getMessagesController().X1(l) : getMessagesController().M0(Long.valueOf(-l.longValue()));
                if (X1 != null) {
                    li5 li5Var2 = new li5(this.c.getContext(), X1);
                    this.b.a(li5Var2, false);
                    li5Var2.setOnClickListener(this);
                }
            }
        }
        e0();
        return this.fragmentView;
    }

    public final void d0() {
        vn6 vn6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < vn6Var.m(); i++) {
            if (vn6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(vn6Var.j(i)));
            }
        }
        gkc gkcVar = this.n;
        if (gkcVar != null) {
            gkcVar.d(this.L, arrayList);
        }
        finishFragment();
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.N) {
            bi5 bi5Var = this.f;
            if (bi5Var != null) {
                bi5Var.e(false, true);
            }
            ikc ikcVar = this.h;
            if (ikcVar != null) {
                ikcVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == ru7.T) {
                removeSelfFromStack();
            }
        } else if (this.d != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.d.getChildCount();
            int i3 = li7.w5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.d.getChildAt(i4);
                if (childAt instanceof mi5) {
                    ((mi5) childAt).f(intValue);
                }
            }
        }
    }

    public final void e0() {
        byte b = this.y;
        if (b == 0) {
            int f = (getUserConfig().p() ? getMessagesController().n4.m1 : getMessagesController().n4.l1).f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(jh6.a0("MembersCountZero", null, 2131748346, jh6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(jh6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            cm cmVar = this.F;
            if (i2 == 0) {
                cmVar.getTitle().c(jh6.M0(2131745318, null), true, true);
                int i3 = this.T;
                cm cmVar2 = this.F;
                if (i3 > 0) {
                    cmVar2.getSubtitleTextView().c(jh6.M0(2131745317, null), true, true);
                    return;
                } else {
                    cmVar2.getSubtitleTextView().c(jh6.M0(2131745315, null), true, true);
                    return;
                }
            }
            io title = cmVar.getTitle();
            int i4 = this.x;
            title.setText(jh6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            cm cmVar3 = this.F;
            if (i5 > 0) {
                cmVar3.getSubtitleTextView().setText(jh6.M0(2131745316, null));
            } else {
                cmVar3.getSubtitleTextView().setText(jh6.M0(2131745314, null));
            }
        }
    }

    public int getContainerHeight() {
        return this.E;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        arrayList.add(new jxb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.l7));
        arrayList.add(new jxb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.m7));
        arrayList.add(new jxb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.n7));
        arrayList.add(new jxb(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.c7));
        arrayList.add(new jxb(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.h6));
        arrayList.add(new jxb(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Mi));
        arrayList.add(new jxb(this.d, 4, new Class[]{mi5.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.Pi));
        arrayList.add(new jxb(this.d, 4, new Class[]{mi5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.i7));
        arrayList.add(new jxb(this.d, 4, new Class[]{mi5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.j7));
        arrayList.add(new jxb(this.d, 4, new Class[]{mi5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.k7));
        arrayList.add(new jxb(this.b, 0, new Class[]{li5.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ri));
        arrayList.add(new jxb(this.b, 0, new Class[]{li5.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Si));
        return arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        li5 li5Var = (li5) view;
        if (!li5Var.E) {
            li5 li5Var2 = this.R;
            if (li5Var2 != null) {
                li5Var2.a();
            }
            this.R = li5Var;
            li5Var.b();
            return;
        }
        this.R = null;
        this.b.b(li5Var);
        if (this.y == 2) {
            if (li5Var.getUid() == -9223372036854775800L) {
                this.L &= -2;
            } else if (li5Var.getUid() == -9223372036854775799L) {
                this.L &= -3;
            } else if (li5Var.getUid() == Long.MIN_VALUE) {
                this.L &= -5;
            } else if (li5Var.getUid() == -9223372036854775807L) {
                this.L &= -9;
            }
        } else if (li5Var.getUid() == Long.MIN_VALUE) {
            int i = this.L;
            int i2 = li7.w5;
            this.L = i & (-2);
        } else if (li5Var.getUid() == -9223372036854775807L) {
            int i3 = this.L;
            int i4 = li7.w5;
            this.L = i3 & (-3);
        } else if (li5Var.getUid() == -9223372036854775806L) {
            int i5 = this.L;
            int i6 = li7.w5;
            this.L = i5 & (-5);
        } else if (li5Var.getUid() == -9223372036854775805L) {
            int i7 = this.L;
            int i8 = li7.w5;
            this.L = i7 & (-9);
        } else if (li5Var.getUid() == -9223372036854775804L) {
            int i9 = this.L;
            int i10 = li7.w5;
            this.L = i9 & (-17);
        } else if (li5Var.getUid() == -9223372036854775803L) {
            int i11 = this.L;
            int i12 = li7.w5;
            this.L = i11 & (-33);
        } else if (li5Var.getUid() == -9223372036854775802L) {
            int i13 = this.L;
            int i14 = li7.w5;
            this.L = i13 & (-65);
        } else if (li5Var.getUid() == -9223372036854775801L) {
            int i15 = this.L;
            int i16 = li7.w5;
            this.L = i15 & (-129);
        }
        e0();
        b0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ru7.f(this.currentAccount).b(this, ru7.N);
        ru7.f(this.currentAccount).b(this, 2);
        ru7.f(this.currentAccount).b(this, ru7.T);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ru7.f(this.currentAccount).n(this, ru7.N);
        ru7.f(this.currentAccount).n(this, 2);
        ru7.f(this.currentAccount).n(this, ru7.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        am.Y2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                hxb.l(n7Var, 34, jwb.Mi, null);
                hxb.v(this.c, jwb.Ni, null);
            }
            ye9 ye9Var = this.d;
            if (ye9Var != null) {
                ye9Var.E1();
            }
            id idVar = this.a;
            if (idVar != null) {
                am.x3(idVar, jwb.x0(null, jwb.d6, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof li5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        jkc jkcVar = this.b;
        if (jkcVar != null) {
            jkcVar.requestLayout();
        }
    }
}
