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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements kr7, View.OnClickListener {
    public int E;
    public il F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public fl6 P;
    public ArrayList Q;
    public zf5 R;
    public int S;
    public int T;
    public xc a;
    public ihc b;
    public l7 c;
    public ub9 d;
    public rm4 e;
    public of5 f;
    public hhc h;
    public fhc n;
    public xr4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new fl6();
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
            if (childAt instanceof ag5) {
                ag5 ag5Var = (ag5) childAt;
                Object object = ag5Var.getObject();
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
                    ag5Var.c(this.P.h(j) >= 0, true);
                    ag5Var.setCheckBoxEnabled(true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.Si));
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.y6));
        hashSet.add(Integer.valueOf(etb.n6));
        hashSet.add(Integer.valueOf(etb.e7));
        hashSet.add(Integer.valueOf(etb.f7));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
        hashSet.add(Integer.valueOf(etb.d6));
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
        fl6 fl6Var = this.P;
        if (view instanceof ag5) {
            ag5 ag5Var = (ag5) view;
            Object object = ag5Var.getObject();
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
                    qh2 qh2Var = ag5Var.d;
                    z = qh2Var == null ? qh2Var.a.q : ag5Var.I;
                    int i3 = this.L;
                    if (z) {
                        this.L = i3 | i2;
                    } else {
                        this.L = i3 & (~i2);
                    }
                } else {
                    if (this.K) {
                        if (i == 1) {
                            int i4 = fg7.s5;
                            i2 = 1;
                            j = Long.MIN_VALUE;
                        } else if (i == 2) {
                            int i5 = fg7.s5;
                            i2 = 2;
                        } else if (i == 3) {
                            int i6 = fg7.s5;
                            j = -9223372036854775806L;
                            i2 = 4;
                        } else if (i == 4) {
                            int i7 = fg7.s5;
                            j = -9223372036854775805L;
                        } else {
                            int i8 = fg7.s5;
                            i2 = 16;
                            j = -9223372036854775804L;
                        }
                    } else if (i == 1) {
                        int i9 = fg7.s5;
                        i2 = 32;
                        j = -9223372036854775803L;
                    } else if (i == 2) {
                        int i10 = fg7.s5;
                        i2 = 64;
                        j = -9223372036854775802L;
                    } else {
                        int i11 = fg7.s5;
                        i2 = 128;
                        j = -9223372036854775801L;
                    }
                    qh2 qh2Var2 = ag5Var.d;
                    if (qh2Var2 == null) {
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
                if (this.y == 1 && !ae2.y(13, chat)) {
                    psb.y(null, 2131748045, p31.b0(this), null);
                    return;
                }
            }
            boolean z3 = fl6Var.h(j) >= 0;
            if (z3) {
                this.b.b((zf5) fl6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= fg7.s1(this.currentAccount).l4.k1.f()) || this.x >= fg7.s1(this.currentAccount).l4.l1.f()) {
                o76 o76Var = new o76(4, this.currentAccount, null, context, this);
                o76Var.n2 = this.x;
                showDialog(o76Var);
                return;
            } else {
                if (object instanceof TLRPC.User) {
                    fg7.s1(this.currentAccount).i4((TLRPC.User) object, !this.O, false);
                } else if (object instanceof TLRPC.Chat) {
                    fg7.s1(this.currentAccount).a4((TLRPC.Chat) object, !this.O);
                }
                zf5 zf5Var = new zf5(this.c.getContext(), object);
                this.b.a(zf5Var, true);
                zf5Var.setOnClickListener(this);
            }
            d0();
            if (this.O || this.N) {
                gl.F3(this.c);
            } else {
                ag5Var.c(!z3, true);
            }
            if (this.c.length() > 0) {
                this.c.setText((CharSequence) null);
            }
        }
    }

    public final void c0() {
        fl6 fl6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < fl6Var.m(); i++) {
            if (fl6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(fl6Var.j(i)));
            }
        }
        fhc fhcVar = this.n;
        if (fhcVar != null) {
            fhcVar.a(this.L, arrayList);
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
        atb atbVar = null;
        this.R = null;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            il ilVar = new il(parentActivity);
            ilVar.a = true;
            ilVar.b = gl.M(8.0f);
            hn hnVar = new hn(parentActivity, true, true, true);
            ilVar.c = hnVar;
            int i2 = etb.A8;
            cub.U(hnVar, i2, null);
            hnVar.setTextSize(gl.M(18.0f));
            hnVar.setGravity(3);
            hnVar.setTypeface(gl.o());
            hnVar.setPadding(0, gl.M(6.0f), 0, gl.M(12.0f));
            ilVar.addView(hnVar);
            hn hnVar2 = new hn(parentActivity, true, true, true);
            ilVar.d = hnVar2;
            hnVar2.setTag(Integer.valueOf(etb.B8));
            cub.U(hnVar2, i2, null);
            hnVar2.setTextSize(gl.M(14.0f));
            hnVar2.setGravity(3);
            hnVar2.setPadding(0, 0, gl.M(10.0f), 0);
            ilVar.addView(hnVar2);
            hnVar.getDrawable().K = true;
            hnVar2.getDrawable().K = true;
            q53 q53Var = q53.f;
            hnVar.b(1.0f, 150L, q53Var);
            hnVar2.b(1.0f, 150L, q53Var);
            ilVar.setClipChildren(false);
            this.F = ilVar;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = ue6.a0;
            aVar.addView(ilVar, vxe.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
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
                aVar2.setTitle(ue6.M0(2131750762, null));
            } else {
                aVar2.setTitle(ue6.M0(2131750686, null));
            }
        } else if (b2 == 1) {
            d0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 26));
        s8 s8Var = new s8(this, context, b3);
        this.fragmentView = s8Var;
        xc xcVar = new xc(this, context, (byte) 6);
        this.a = xcVar;
        xcVar.setVerticalScrollBarEnabled(false);
        gl.v3(this.a, etb.w0(null, etb.d6, false));
        s8Var.addView(this.a);
        ihc ihcVar = new ihc(this, context);
        this.b = ihcVar;
        this.a.addView(ihcVar, vxe.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: ehc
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
                        gl.F3(usersSelectActivity.c);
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
        cub.A(this.c, etb.Oi, null);
        cub.X(this.c, etb.G6, null);
        cub.v(this.c, etb.Pi, null);
        this.c.setCursorWidth(1.5f);
        l7 l7Var2 = this.c;
        l7Var2.setInputType(l7Var2.getInputType() | or7.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        byte b5 = 16;
        this.c.setGravity((ue6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(ue6.M0(2131745486, null));
        this.c.setCustomSelectionActionModeCallback(new a38((byte) 4));
        final byte b6 = 1;
        this.c.setOnKeyListener(new jf5(this, b6));
        this.c.addTextChangedListener(new uk6(this, (byte) 23));
        rm4 rm4Var = new rm4(context, null);
        this.e = rm4Var;
        rm4Var.setViewType(10);
        rm4 rm4Var2 = this.e;
        rm4Var2.x = false;
        rm4Var2.setItemsCount(3);
        rm4 rm4Var3 = this.e;
        int i3 = etb.G8;
        int i4 = etb.i6;
        rm4Var3.e(i3, i4, i4);
        s8Var.addView(this.e);
        of5 of5Var = new of5(context, this.e, 1, atbVar, (byte) 2);
        this.f = of5Var;
        of5Var.e(pw2.r(this.currentAccount).y(), true);
        this.f.d.setText(ue6.M0(2131747944, null));
        s8Var.addView(this.f);
        a86 a86Var = new a86(1, false);
        ub9 ub9Var = new ub9(context, null);
        this.d = ub9Var;
        ub9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        ub9 ub9Var2 = this.d;
        hhc hhcVar = new hhc(this, context);
        this.h = hhcVar;
        ub9Var2.setAdapter(hhcVar);
        this.d.setLayoutManager(a86Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(ue6.a0 ? 1 : 2);
        this.d.i(new or1(b5));
        s8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new x5b(this, b4));
        this.s = xr4.b();
        xr4 xr4Var = new xr4(this.resourceProvider, context, false);
        this.r = xr4Var;
        xr4Var.setImageResource(R.drawable.floating_check);
        s8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: ehc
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
                        gl.F3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.c0();
                        break;
                }
            }
        });
        this.r.setContentDescription(ue6.M0(2131747971, null));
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
                    int i7 = fg7.s5;
                    i = 1;
                    str = "contacts";
                } else if (i6 == 2) {
                    int i8 = fg7.s5;
                    i = 2;
                } else if (i6 == 3) {
                    int i9 = fg7.s5;
                    str = "groups";
                    i = 4;
                } else if (i6 == 4) {
                    int i10 = fg7.s5;
                    str = "channels";
                    i = 8;
                } else {
                    int i11 = fg7.s5;
                    str = "bots";
                    i = 16;
                }
            } else if (i6 == 1) {
                int i12 = fg7.s5;
                str = "muted";
                i = 32;
            } else if (i6 == 2) {
                int i13 = fg7.s5;
                str = "read";
                i = 64;
            } else {
                int i14 = fg7.s5;
                str = "archived";
                i = 128;
            }
            if ((this.L & i) != 0) {
                zf5 zf5Var = new zf5(this.c.getContext(), str);
                this.b.a(zf5Var, false);
                zf5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.M;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i15 = 0; i15 < size; i15++) {
                Long l = (Long) arrayList.get(i15);
                Object X1 = l.longValue() > 0 ? getMessagesController().X1(l) : getMessagesController().M0(Long.valueOf(-l.longValue()));
                if (X1 != null) {
                    zf5 zf5Var2 = new zf5(this.c.getContext(), X1);
                    this.b.a(zf5Var2, false);
                    zf5Var2.setOnClickListener(this);
                }
            }
        }
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        byte b = this.y;
        if (b == 0) {
            int f = (getUserConfig().p() ? getMessagesController().l4.l1 : getMessagesController().l4.k1).f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(ue6.a0("MembersCountZero", null, 2131748365, ue6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(ue6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            il ilVar = this.F;
            if (i2 == 0) {
                ilVar.getTitle().c(ue6.M0(2131745386, null), true, true);
                int i3 = this.T;
                il ilVar2 = this.F;
                if (i3 > 0) {
                    ilVar2.getSubtitleTextView().c(ue6.M0(2131745385, null), true, true);
                    return;
                } else {
                    ilVar2.getSubtitleTextView().c(ue6.M0(2131745383, null), true, true);
                    return;
                }
            }
            hn title = ilVar.getTitle();
            int i4 = this.x;
            title.setText(ue6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            il ilVar3 = this.F;
            if (i5 > 0) {
                ilVar3.getSubtitleTextView().setText(ue6.M0(2131745384, null));
            } else {
                ilVar3.getSubtitleTextView().setText(ue6.M0(2131745382, null));
            }
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.N) {
            of5 of5Var = this.f;
            if (of5Var != null) {
                of5Var.e(false, true);
            }
            hhc hhcVar = this.h;
            if (hhcVar != null) {
                hhcVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == or7.R) {
                removeSelfFromStack();
            }
        } else if (this.d != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.d.getChildCount();
            int i3 = fg7.s5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.d.getChildAt(i4);
                if (childAt instanceof ag5) {
                    ((ag5) childAt).f(intValue);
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
        arrayList.add(new eub(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
        arrayList.add(new eub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.l7));
        arrayList.add(new eub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.m7));
        arrayList.add(new eub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.n7));
        arrayList.add(new eub(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.c7));
        arrayList.add(new eub(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.h6));
        arrayList.add(new eub(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Oi));
        arrayList.add(new eub(this.d, 4, new Class[]{ag5.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, etb.Ri));
        arrayList.add(new eub(this.d, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.i7));
        arrayList.add(new eub(this.d, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.j7));
        arrayList.add(new eub(this.d, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.k7));
        arrayList.add(new eub(this.b, 0, new Class[]{zf5.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Ti));
        arrayList.add(new eub(this.b, 0, new Class[]{zf5.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Ui));
        return arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        zf5 zf5Var = (zf5) view;
        if (!zf5Var.E) {
            zf5 zf5Var2 = this.R;
            if (zf5Var2 != null) {
                zf5Var2.a();
            }
            this.R = zf5Var;
            zf5Var.b();
            return;
        }
        this.R = null;
        this.b.b(zf5Var);
        if (this.y == 2) {
            if (zf5Var.getUid() == -9223372036854775800L) {
                this.L &= -2;
            } else if (zf5Var.getUid() == -9223372036854775799L) {
                this.L &= -3;
            } else if (zf5Var.getUid() == Long.MIN_VALUE) {
                this.L &= -5;
            } else if (zf5Var.getUid() == -9223372036854775807L) {
                this.L &= -9;
            }
        } else if (zf5Var.getUid() == Long.MIN_VALUE) {
            int i = this.L;
            int i2 = fg7.s5;
            this.L = i & (-2);
        } else if (zf5Var.getUid() == -9223372036854775807L) {
            int i3 = this.L;
            int i4 = fg7.s5;
            this.L = i3 & (-3);
        } else if (zf5Var.getUid() == -9223372036854775806L) {
            int i5 = this.L;
            int i6 = fg7.s5;
            this.L = i5 & (-5);
        } else if (zf5Var.getUid() == -9223372036854775805L) {
            int i7 = this.L;
            int i8 = fg7.s5;
            this.L = i7 & (-9);
        } else if (zf5Var.getUid() == -9223372036854775804L) {
            int i9 = this.L;
            int i10 = fg7.s5;
            this.L = i9 & (-17);
        } else if (zf5Var.getUid() == -9223372036854775803L) {
            int i11 = this.L;
            int i12 = fg7.s5;
            this.L = i11 & (-33);
        } else if (zf5Var.getUid() == -9223372036854775802L) {
            int i13 = this.L;
            int i14 = fg7.s5;
            this.L = i13 & (-65);
        } else if (zf5Var.getUid() == -9223372036854775801L) {
            int i15 = this.L;
            int i16 = fg7.s5;
            this.L = i15 & (-129);
        }
        d0();
        a0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        or7.f(this.currentAccount).b(this, or7.N);
        or7.f(this.currentAccount).b(this, 2);
        or7.f(this.currentAccount).b(this, or7.R);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        or7.f(this.currentAccount).n(this, or7.N);
        or7.f(this.currentAccount).n(this, 2);
        or7.f(this.currentAccount).n(this, or7.R);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        l7 l7Var = this.c;
        if (l7Var != null) {
            l7Var.requestFocus();
        }
        gl.W2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l7 l7Var = this.c;
            if (l7Var != null) {
                cub.l(l7Var, 34, etb.Oi, null);
                cub.v(this.c, etb.Pi, null);
            }
            ub9 ub9Var = this.d;
            if (ub9Var != null) {
                ub9Var.D1();
            }
            xc xcVar = this.a;
            if (xcVar != null) {
                gl.v3(xcVar, etb.w0(null, etb.d6, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof zf5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        ihc ihcVar = this.b;
        if (ihcVar != null) {
            ihcVar.requestLayout();
        }
    }
}
