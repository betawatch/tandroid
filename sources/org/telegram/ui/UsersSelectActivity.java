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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements jr7, View.OnClickListener {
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
    public gl6 P;
    public ArrayList Q;
    public ag5 R;
    public int S;
    public int T;
    public xc a;
    public fhc b;
    public l7 c;
    public tb9 d;
    public sm4 e;
    public pf5 f;
    public ehc h;
    public chc n;
    public yr4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new gl6();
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
    public final void Z() {
        long j;
        int childCount = this.d.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof bg5) {
                bg5 bg5Var = (bg5) childAt;
                Object object = bg5Var.getObject();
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
                    bg5Var.c(this.P.h(j) >= 0, true);
                    bg5Var.setCheckBoxEnabled(true);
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
    public final void a0(Context context, View view, int i) {
        long j;
        boolean z;
        gl6 gl6Var = this.P;
        if (view instanceof bg5) {
            bg5 bg5Var = (bg5) view;
            Object object = bg5Var.getObject();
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
                    qh2 qh2Var = bg5Var.d;
                    z = qh2Var == null ? qh2Var.a.q : bg5Var.I;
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
                    qh2 qh2Var2 = bg5Var.d;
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
                    nsb.y(null, 2131748045, p31.b0(this), null);
                    return;
                }
            }
            boolean z3 = gl6Var.h(j) >= 0;
            if (z3) {
                this.b.b((ag5) gl6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= fg7.s1(this.currentAccount).l4.k1.f()) || this.x >= fg7.s1(this.currentAccount).l4.l1.f()) {
                p76 p76Var = new p76(4, this.currentAccount, null, context, this);
                p76Var.n2 = this.x;
                showDialog(p76Var);
                return;
            } else {
                if (object instanceof TLRPC.User) {
                    fg7.s1(this.currentAccount).i4((TLRPC.User) object, !this.O, false);
                } else if (object instanceof TLRPC.Chat) {
                    fg7.s1(this.currentAccount).a4((TLRPC.Chat) object, !this.O);
                }
                ag5 ag5Var = new ag5(this.c.getContext(), object);
                this.b.a(ag5Var, true);
                ag5Var.setOnClickListener(this);
            }
            c0();
            if (this.O || this.N) {
                gl.F3(this.c);
            } else {
                bg5Var.c(!z3, true);
            }
            if (this.c.length() > 0) {
                this.c.setText((CharSequence) null);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.T7));
        hashSet.add(Integer.valueOf(ctb.Si));
        hashSet.add(Integer.valueOf(ctb.U7));
        hashSet.add(Integer.valueOf(ctb.S7));
        hashSet.add(Integer.valueOf(ctb.R7));
        hashSet.add(Integer.valueOf(ctb.Q7));
        hashSet.add(Integer.valueOf(ctb.P7));
        hashSet.add(Integer.valueOf(ctb.O7));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.y6));
        hashSet.add(Integer.valueOf(ctb.n6));
        hashSet.add(Integer.valueOf(ctb.e7));
        hashSet.add(Integer.valueOf(ctb.f7));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
        hashSet.add(Integer.valueOf(ctb.d6));
    }

    public final void b0() {
        gl6 gl6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < gl6Var.m(); i++) {
            if (gl6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(gl6Var.j(i)));
            }
        }
        chc chcVar = this.n;
        if (chcVar != null) {
            chcVar.a(this.L, arrayList);
        }
        finishFragment();
    }

    public final void c0() {
        byte b = this.y;
        if (b == 0) {
            int f = (getUserConfig().p() ? getMessagesController().l4.l1 : getMessagesController().l4.k1).f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(ve6.a0("MembersCountZero", null, 2131748365, ve6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(ve6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            il ilVar = this.F;
            if (i2 == 0) {
                ilVar.getTitle().c(ve6.M0(2131745388, null), true, true);
                int i3 = this.T;
                il ilVar2 = this.F;
                if (i3 > 0) {
                    ilVar2.getSubtitleTextView().c(ve6.M0(2131745387, null), true, true);
                    return;
                } else {
                    ilVar2.getSubtitleTextView().c(ve6.M0(2131745385, null), true, true);
                    return;
                }
            }
            hn title = ilVar.getTitle();
            int i4 = this.x;
            title.setText(ve6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            il ilVar3 = this.F;
            if (i5 > 0) {
                ilVar3.getSubtitleTextView().setText(ve6.M0(2131745386, null));
            } else {
                ilVar3.getSubtitleTextView().setText(ve6.M0(2131745384, null));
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
        ysb ysbVar = null;
        this.R = null;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            il ilVar = new il(parentActivity);
            ilVar.a = true;
            ilVar.b = gl.M(8.0f);
            hn hnVar = new hn(parentActivity, true, true, true);
            ilVar.c = hnVar;
            int i2 = ctb.A8;
            aub.U(hnVar, i2, null);
            hnVar.setTextSize(gl.M(18.0f));
            hnVar.setGravity(3);
            hnVar.setTypeface(gl.o());
            hnVar.setPadding(0, gl.M(6.0f), 0, gl.M(12.0f));
            ilVar.addView(hnVar);
            hn hnVar2 = new hn(parentActivity, true, true, true);
            ilVar.d = hnVar2;
            hnVar2.setTag(Integer.valueOf(ctb.B8));
            aub.U(hnVar2, i2, null);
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
            boolean z = ve6.a0;
            aVar.addView(ilVar, uxe.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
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
                aVar2.setTitle(ve6.M0(2131750762, null));
            } else {
                aVar2.setTitle(ve6.M0(2131750686, null));
            }
        } else if (b2 == 1) {
            c0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 26));
        s8 s8Var = new s8(this, context, b3);
        this.fragmentView = s8Var;
        xc xcVar = new xc(this, context, (byte) 6);
        this.a = xcVar;
        xcVar.setVerticalScrollBarEnabled(false);
        gl.v3(this.a, ctb.w0(null, ctb.d6, false));
        s8Var.addView(this.a);
        fhc fhcVar = new fhc(this, context);
        this.b = fhcVar;
        this.a.addView(fhcVar, uxe.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: bhc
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
                        usersSelectActivity.b0();
                        break;
                }
            }
        });
        byte b4 = 9;
        l7 l7Var = new l7((byte) 9, context, this);
        this.c = l7Var;
        l7Var.setTextSize(1, 16.0f);
        aub.A(this.c, ctb.Oi, null);
        aub.X(this.c, ctb.G6, null);
        aub.v(this.c, ctb.Pi, null);
        this.c.setCursorWidth(1.5f);
        l7 l7Var2 = this.c;
        l7Var2.setInputType(l7Var2.getInputType() | nr7.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        byte b5 = 16;
        this.c.setGravity((ve6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(ve6.M0(2131745488, null));
        this.c.setCustomSelectionActionModeCallback(new z28((byte) 4));
        final byte b6 = 1;
        this.c.setOnKeyListener(new kf5(this, b6));
        this.c.addTextChangedListener(new vk6(this, (byte) 23));
        sm4 sm4Var = new sm4(context, null);
        this.e = sm4Var;
        sm4Var.setViewType(10);
        sm4 sm4Var2 = this.e;
        sm4Var2.x = false;
        sm4Var2.setItemsCount(3);
        sm4 sm4Var3 = this.e;
        int i3 = ctb.G8;
        int i4 = ctb.i6;
        sm4Var3.e(i3, i4, i4);
        s8Var.addView(this.e);
        pf5 pf5Var = new pf5(context, this.e, 1, ysbVar, (byte) 2);
        this.f = pf5Var;
        pf5Var.e(pw2.r(this.currentAccount).y(), true);
        this.f.d.setText(ve6.M0(2131747946, null));
        s8Var.addView(this.f);
        b86 b86Var = new b86(1, false);
        tb9 tb9Var = new tb9(context, null);
        this.d = tb9Var;
        tb9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        tb9 tb9Var2 = this.d;
        ehc ehcVar = new ehc(this, context);
        this.h = ehcVar;
        tb9Var2.setAdapter(ehcVar);
        this.d.setLayoutManager(b86Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(ve6.a0 ? 1 : 2);
        this.d.i(new or1(b5));
        s8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new w5b(this, b4));
        this.s = yr4.b();
        yr4 yr4Var = new yr4(this.resourceProvider, context, false);
        this.r = yr4Var;
        yr4Var.setImageResource(R.drawable.floating_check);
        s8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: bhc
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
                        usersSelectActivity.b0();
                        break;
                }
            }
        });
        this.r.setContentDescription(ve6.M0(2131747973, null));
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
                ag5 ag5Var = new ag5(this.c.getContext(), str);
                this.b.a(ag5Var, false);
                ag5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.M;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i15 = 0; i15 < size; i15++) {
                Long l = (Long) arrayList.get(i15);
                Object X1 = l.longValue() > 0 ? getMessagesController().X1(l) : getMessagesController().M0(Long.valueOf(-l.longValue()));
                if (X1 != null) {
                    ag5 ag5Var2 = new ag5(this.c.getContext(), X1);
                    this.b.a(ag5Var2, false);
                    ag5Var2.setOnClickListener(this);
                }
            }
        }
        c0();
        return this.fragmentView;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.N) {
            pf5 pf5Var = this.f;
            if (pf5Var != null) {
                pf5Var.e(false, true);
            }
            ehc ehcVar = this.h;
            if (ehcVar != null) {
                ehcVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == nr7.R) {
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
                if (childAt instanceof bg5) {
                    ((bg5) childAt).f(intValue);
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
        arrayList.add(new cub(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
        arrayList.add(new cub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.l7));
        arrayList.add(new cub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.m7));
        arrayList.add(new cub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.n7));
        arrayList.add(new cub(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.c7));
        arrayList.add(new cub(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.h6));
        arrayList.add(new cub(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Oi));
        arrayList.add(new cub(this.d, 4, new Class[]{bg5.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, ctb.Ri));
        arrayList.add(new cub(this.d, 4, new Class[]{bg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.i7));
        arrayList.add(new cub(this.d, 4, new Class[]{bg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.j7));
        arrayList.add(new cub(this.d, 4, new Class[]{bg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.k7));
        arrayList.add(new cub(this.b, 0, new Class[]{ag5.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.Ti));
        arrayList.add(new cub(this.b, 0, new Class[]{ag5.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.Ui));
        return arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ag5 ag5Var = (ag5) view;
        if (!ag5Var.E) {
            ag5 ag5Var2 = this.R;
            if (ag5Var2 != null) {
                ag5Var2.a();
            }
            this.R = ag5Var;
            ag5Var.b();
            return;
        }
        this.R = null;
        this.b.b(ag5Var);
        if (this.y == 2) {
            if (ag5Var.getUid() == -9223372036854775800L) {
                this.L &= -2;
            } else if (ag5Var.getUid() == -9223372036854775799L) {
                this.L &= -3;
            } else if (ag5Var.getUid() == Long.MIN_VALUE) {
                this.L &= -5;
            } else if (ag5Var.getUid() == -9223372036854775807L) {
                this.L &= -9;
            }
        } else if (ag5Var.getUid() == Long.MIN_VALUE) {
            int i = this.L;
            int i2 = fg7.s5;
            this.L = i & (-2);
        } else if (ag5Var.getUid() == -9223372036854775807L) {
            int i3 = this.L;
            int i4 = fg7.s5;
            this.L = i3 & (-3);
        } else if (ag5Var.getUid() == -9223372036854775806L) {
            int i5 = this.L;
            int i6 = fg7.s5;
            this.L = i5 & (-5);
        } else if (ag5Var.getUid() == -9223372036854775805L) {
            int i7 = this.L;
            int i8 = fg7.s5;
            this.L = i7 & (-9);
        } else if (ag5Var.getUid() == -9223372036854775804L) {
            int i9 = this.L;
            int i10 = fg7.s5;
            this.L = i9 & (-17);
        } else if (ag5Var.getUid() == -9223372036854775803L) {
            int i11 = this.L;
            int i12 = fg7.s5;
            this.L = i11 & (-33);
        } else if (ag5Var.getUid() == -9223372036854775802L) {
            int i13 = this.L;
            int i14 = fg7.s5;
            this.L = i13 & (-65);
        } else if (ag5Var.getUid() == -9223372036854775801L) {
            int i15 = this.L;
            int i16 = fg7.s5;
            this.L = i15 & (-129);
        }
        c0();
        Z();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        nr7.f(this.currentAccount).b(this, nr7.N);
        nr7.f(this.currentAccount).b(this, 2);
        nr7.f(this.currentAccount).b(this, nr7.R);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nr7.f(this.currentAccount).n(this, nr7.N);
        nr7.f(this.currentAccount).n(this, 2);
        nr7.f(this.currentAccount).n(this, nr7.R);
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
                aub.l(l7Var, 34, ctb.Oi, null);
                aub.v(this.c, ctb.Pi, null);
            }
            tb9 tb9Var = this.d;
            if (tb9Var != null) {
                tb9Var.D1();
            }
            xc xcVar = this.a;
            if (xcVar != null) {
                gl.v3(xcVar, ctb.w0(null, ctb.d6, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof ag5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        fhc fhcVar = this.b;
        if (fhcVar != null) {
            fhcVar.requestLayout();
        }
    }
}
