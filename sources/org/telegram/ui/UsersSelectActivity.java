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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements ss7, View.OnClickListener {
    public int H;
    public rm I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final boolean N;
    public int O;
    public final ArrayList P;
    public boolean Q;
    public boolean R;
    public bm6 S;
    public ArrayList T;
    public sg5 U;
    public int V;
    public int W;
    public je a;
    public kjf b;
    public n7 c;
    public rb9 d;
    public zm4 e;
    public jg5 f;
    public jjf h;
    public hjf n;
    public ds4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.S = new bm6();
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
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.Ki));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.h6));
        hashSet.add(Integer.valueOf(ave.Y6));
        hashSet.add(Integer.valueOf(ave.Z6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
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
            rm rmVar = new rm(parentActivity);
            rmVar.a = true;
            rmVar.b = pm.M(8.0f);
            xo xoVar = new xo(parentActivity, true, true, true);
            rmVar.c = xoVar;
            int i2 = ave.u8;
            bwe.U(xoVar, i2, null);
            xoVar.setTextSize(pm.M(18.0f));
            xoVar.setGravity(3);
            xoVar.setTypeface(pm.o());
            xoVar.setPadding(0, pm.M(6.0f), 0, pm.M(12.0f));
            rmVar.addView(xoVar);
            xo xoVar2 = new xo(parentActivity, true, true, true);
            rmVar.d = xoVar2;
            xoVar2.setTag(Integer.valueOf(ave.v8));
            bwe.U(xoVar2, i2, null);
            xoVar2.setTextSize(pm.M(14.0f));
            xoVar2.setGravity(3);
            xoVar2.setPadding(0, 0, pm.M(10.0f), 0);
            rmVar.addView(xoVar2);
            xoVar.getDrawable().K = true;
            xoVar2.getDrawable().K = true;
            t43 t43Var = t43.f;
            xoVar.b(1.0f, 150L, t43Var);
            xoVar2.b(1.0f, 150L, t43Var);
            rmVar.setClipChildren(false);
            this.I = rmVar;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = rf6.a0;
            aVar.addView(rmVar, g2i.d(-1, -1.0f, 0, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        byte b2 = this.y;
        boolean z2 = this.N;
        if (b2 == 0 || b2 == 2) {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(rf6.M0(2131750728, null));
            } else {
                aVar2.setTitle(rf6.M0(2131750652, null));
            }
        } else if (b2 == 1) {
            k0();
        }
        this.actionBar.setActionBarMenuOnItemClick(new u4f(this, (byte) 8));
        final byte b3 = 1;
        v8 v8Var = new v8(this, context, b3);
        this.fragmentView = v8Var;
        je jeVar = new je(this, context, (byte) 6);
        this.a = jeVar;
        jeVar.setVerticalScrollBarEnabled(false);
        pm.z3(this.a, ave.v0(null, ave.X5, false));
        v8Var.addView(this.a);
        kjf kjfVar = new kjf(this, context);
        this.b = kjfVar;
        this.a.addView(kjfVar, g2i.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: gjf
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
                        pm.J3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.j0();
                        break;
                }
            }
        });
        n7 n7Var = new n7((byte) 9, context, this);
        this.c = n7Var;
        n7Var.setTextSize(1, 16.0f);
        bwe.A(this.c, ave.Gi, null);
        bwe.X(this.c, ave.A6, null);
        bwe.v(this.c, ave.Hi, null);
        this.c.setCursorWidth(1.5f);
        n7 n7Var2 = this.c;
        n7Var2.setInputType(n7Var2.getInputType() | ws7.F2);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        this.c.setGravity((rf6.a0 ? 5 : 3) | 16);
        this.b.addView(this.c);
        this.c.setHintText(rf6.M0(2131745297, null));
        this.c.setCustomSelectionActionModeCallback(new s48((byte) 4));
        this.c.setOnKeyListener(new fg5(this, b3));
        this.c.addTextChangedListener(new yhb(this, (byte) 7));
        zm4 zm4Var = new zm4(context, null);
        this.e = zm4Var;
        zm4Var.setViewType(10);
        zm4 zm4Var2 = this.e;
        zm4Var2.x = false;
        zm4Var2.setItemsCount(3);
        zm4 zm4Var3 = this.e;
        int i3 = ave.A8;
        int i4 = ave.c6;
        zm4Var3.e(i3, i4, i4);
        v8Var.addView(this.e);
        jg5 jg5Var = new jg5(context, this.e, 1, null, (byte) 2);
        this.f = jg5Var;
        jg5Var.e(uv2.r(this.currentAccount).y(), true);
        this.f.d.setText(rf6.M0(2131747759, null));
        v8Var.addView(this.f);
        l86 l86Var = new l86(1, false);
        rb9 rb9Var = new rb9(context, null);
        this.d = rb9Var;
        rb9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        rb9 rb9Var2 = this.d;
        jjf jjfVar = new jjf(this, context);
        this.h = jjfVar;
        rb9Var2.setAdapter(jjfVar);
        this.d.setLayoutManager(l86Var);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setVerticalScrollbarPosition(rf6.a0 ? 1 : 2);
        this.d.i(new di3((byte) 17));
        v8Var.addView(this.d);
        this.d.setOnItemClickListener(new k0(this, context, (byte) 25));
        this.d.setOnScrollListener(new pma(this, (byte) 21));
        this.s = ds4.b();
        ds4 ds4Var = new ds4(this.resourceProvider, context, false);
        this.r = ds4Var;
        ds4Var.setImageResource(R.drawable.floating_check);
        v8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: gjf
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
                        pm.J3(usersSelectActivity.c);
                        break;
                    default:
                        usersSelectActivity.j0();
                        break;
                }
            }
        });
        this.r.setContentDescription(rf6.M0(2131747786, null));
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
                    int i7 = gg7.A5;
                    i = 1;
                    str = "contacts";
                } else if (i6 == 2) {
                    int i8 = gg7.A5;
                    i = 2;
                } else if (i6 == 3) {
                    int i9 = gg7.A5;
                    str = "groups";
                    i = 4;
                } else if (i6 == 4) {
                    int i10 = gg7.A5;
                    str = "channels";
                    i = 8;
                } else {
                    int i11 = gg7.A5;
                    str = "bots";
                    i = 16;
                }
            } else if (i6 == 1) {
                int i12 = gg7.A5;
                str = "muted";
                i = 32;
            } else if (i6 == 2) {
                int i13 = gg7.A5;
                str = "read";
                i = 64;
            } else {
                int i14 = gg7.A5;
                str = "archived";
                i = 128;
            }
            if ((this.O & i) != 0) {
                sg5 sg5Var = new sg5(this.c.getContext(), str);
                this.b.a(sg5Var, false);
                sg5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.P;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i15 = 0; i15 < size; i15++) {
                Long l = (Long) arrayList.get(i15);
                Object b22 = l.longValue() > 0 ? getMessagesController().b2(l) : getMessagesController().O0(Long.valueOf(-l.longValue()));
                if (b22 != null) {
                    sg5 sg5Var2 = new sg5(this.c.getContext(), b22);
                    this.b.a(sg5Var2, false);
                    sg5Var2.setOnClickListener(this);
                }
            }
        }
        k0();
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.N) {
            jg5 jg5Var = this.f;
            if (jg5Var != null) {
                jg5Var.e(false, true);
            }
            jjf jjfVar = this.h;
            if (jjfVar != null) {
                jjfVar.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == ws7.T) {
                removeSelfFromStack();
            }
        } else if (this.d != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.d.getChildCount();
            int i3 = gg7.A5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.d.getChildAt(i4);
                if (childAt instanceof tg5) {
                    ((tg5) childAt).f(intValue);
                }
            }
        }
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
    public final void f0() {
        long j;
        int childCount = this.d.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof tg5) {
                tg5 tg5Var = (tg5) childAt;
                Object object = tg5Var.getObject();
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
                    j = object instanceof s8d ? ((s8d) object).id : object instanceof iqb ? -((iqb) object).id : 0L;
                }
                if (j != 0) {
                    tg5Var.c(this.S.h(j) >= 0, true);
                    tg5Var.setCheckBoxEnabled(true);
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
        arrayList.add(new dwe(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        arrayList.add(new dwe(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f7));
        arrayList.add(new dwe(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.g7));
        arrayList.add(new dwe(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.h7));
        arrayList.add(new dwe(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.W6));
        arrayList.add(new dwe(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b6));
        arrayList.add(new dwe(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Gi));
        arrayList.add(new dwe(this.d, 4, new Class[]{tg5.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.Ji));
        arrayList.add(new dwe(this.d, 4, new Class[]{tg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.c7));
        arrayList.add(new dwe(this.d, 4, new Class[]{tg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.d7));
        arrayList.add(new dwe(this.d, 4, new Class[]{tg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.e7));
        arrayList.add(new dwe(this.b, 0, new Class[]{sg5.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Li));
        arrayList.add(new dwe(this.b, 0, new Class[]{sg5.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Mi));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i0(Context context, View view, int i) {
        long j;
        boolean z;
        bm6 bm6Var = this.S;
        if (view instanceof tg5) {
            tg5 tg5Var = (tg5) view;
            Object object = tg5Var.getObject();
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
                    xg2 xg2Var = tg5Var.d;
                    z = xg2Var == null ? xg2Var.a.q : tg5Var.L;
                    int i3 = this.O;
                    if (z) {
                        this.O = i3 | i2;
                    } else {
                        this.O = i3 & (~i2);
                    }
                } else {
                    if (this.N) {
                        if (i == 1) {
                            int i4 = gg7.A5;
                            i2 = 1;
                            j = Long.MIN_VALUE;
                        } else if (i == 2) {
                            int i5 = gg7.A5;
                            i2 = 2;
                        } else if (i == 3) {
                            int i6 = gg7.A5;
                            j = -9223372036854775806L;
                            i2 = 4;
                        } else if (i == 4) {
                            int i7 = gg7.A5;
                            j = -9223372036854775805L;
                        } else {
                            int i8 = gg7.A5;
                            i2 = 16;
                            j = -9223372036854775804L;
                        }
                    } else if (i == 1) {
                        int i9 = gg7.A5;
                        i2 = 32;
                        j = -9223372036854775803L;
                    } else if (i == 2) {
                        int i10 = gg7.A5;
                        i2 = 64;
                        j = -9223372036854775802L;
                    } else {
                        int i11 = gg7.A5;
                        i2 = 128;
                        j = -9223372036854775801L;
                    }
                    xg2 xg2Var2 = tg5Var.d;
                    if (xg2Var2 == null) {
                    }
                    int i32 = this.O;
                    if (z) {
                    }
                }
            } else if (object instanceof s8d) {
                j = ((s8d) object).id;
            } else {
                if (!(object instanceof iqb)) {
                    return;
                }
                iqb iqbVar = (iqb) object;
                j = -iqbVar.id;
                if (this.y == 1 && !gd2.y(13, iqbVar)) {
                    loa.v(null, 2131747900, j41.b0(this), null);
                    return;
                }
            }
            boolean z3 = bm6Var.h(j) >= 0;
            if (z3) {
                this.b.b((sg5) bm6Var.f(j));
            } else if ((!z2 && !getUserConfig().p() && this.x >= gg7.w1(this.currentAccount).r4.t1.f()) || this.x >= gg7.w1(this.currentAccount).r4.u1.f()) {
                z76 z76Var = new z76(4, this.currentAccount, null, context, this);
                z76Var.q2 = this.x;
                showDialog(z76Var);
                return;
            } else {
                if (object instanceof s8d) {
                    gg7.w1(this.currentAccount).n4((s8d) object, !this.R, false);
                } else if (object instanceof iqb) {
                    gg7.w1(this.currentAccount).f4(!this.R, (iqb) object);
                }
                sg5 sg5Var = new sg5(this.c.getContext(), object);
                this.b.a(sg5Var, true);
                sg5Var.setOnClickListener(this);
            }
            k0();
            if (this.R || this.Q) {
                pm.J3(this.c);
            } else {
                tg5Var.c(!z3, true);
            }
            if (this.c.length() > 0) {
                this.c.setText((CharSequence) null);
            }
        }
    }

    public final void j0() {
        bm6 bm6Var = this.S;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < bm6Var.m(); i++) {
            if (bm6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(bm6Var.j(i)));
            }
        }
        hjf hjfVar = this.n;
        if (hjfVar != null) {
            hjfVar.b(this.O, arrayList);
        }
        finishFragment();
    }

    public final void k0() {
        byte b = this.y;
        if (b == 0) {
            int f = (getUserConfig().p() ? getMessagesController().r4.u1 : getMessagesController().r4.t1).f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(rf6.a0("MembersCountZero", null, 2131748225, rf6.G(f, "Chats", new Object[0])));
                return;
            } else {
                aVar.setSubtitle(String.format(rf6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
                return;
            }
        }
        if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            rm rmVar = this.I;
            if (i2 == 0) {
                rmVar.getTitle().c(rf6.M0(2131745191, null), true, true);
                int i3 = this.W;
                rm rmVar2 = this.I;
                if (i3 > 0) {
                    rmVar2.getSubtitleTextView().c(rf6.M0(2131745190, null), true, true);
                    return;
                } else {
                    rmVar2.getSubtitleTextView().c(rf6.M0(2131745188, null), true, true);
                    return;
                }
            }
            xo title = rmVar.getTitle();
            int i4 = this.x;
            title.setText(rf6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.W;
            rm rmVar3 = this.I;
            if (i5 > 0) {
                rmVar3.getSubtitleTextView().setText(rf6.M0(2131745189, null));
            } else {
                rmVar3.getSubtitleTextView().setText(rf6.M0(2131745187, null));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        sg5 sg5Var = (sg5) view;
        if (!sg5Var.H) {
            sg5 sg5Var2 = this.U;
            if (sg5Var2 != null) {
                sg5Var2.a();
            }
            this.U = sg5Var;
            sg5Var.b();
            return;
        }
        this.U = null;
        this.b.b(sg5Var);
        if (this.y == 2) {
            if (sg5Var.getUid() == -9223372036854775800L) {
                this.O &= -2;
            } else if (sg5Var.getUid() == -9223372036854775799L) {
                this.O &= -3;
            } else if (sg5Var.getUid() == Long.MIN_VALUE) {
                this.O &= -5;
            } else if (sg5Var.getUid() == -9223372036854775807L) {
                this.O &= -9;
            }
        } else if (sg5Var.getUid() == Long.MIN_VALUE) {
            int i = this.O;
            int i2 = gg7.A5;
            this.O = i & (-2);
        } else if (sg5Var.getUid() == -9223372036854775807L) {
            int i3 = this.O;
            int i4 = gg7.A5;
            this.O = i3 & (-3);
        } else if (sg5Var.getUid() == -9223372036854775806L) {
            int i5 = this.O;
            int i6 = gg7.A5;
            this.O = i5 & (-5);
        } else if (sg5Var.getUid() == -9223372036854775805L) {
            int i7 = this.O;
            int i8 = gg7.A5;
            this.O = i7 & (-9);
        } else if (sg5Var.getUid() == -9223372036854775804L) {
            int i9 = this.O;
            int i10 = gg7.A5;
            this.O = i9 & (-17);
        } else if (sg5Var.getUid() == -9223372036854775803L) {
            int i11 = this.O;
            int i12 = gg7.A5;
            this.O = i11 & (-33);
        } else if (sg5Var.getUid() == -9223372036854775802L) {
            int i13 = this.O;
            int i14 = gg7.A5;
            this.O = i13 & (-65);
        } else if (sg5Var.getUid() == -9223372036854775801L) {
            int i15 = this.O;
            int i16 = gg7.A5;
            this.O = i15 & (-129);
        }
        k0();
        f0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.N);
        ws7.f(this.currentAccount).b(this, 2);
        ws7.f(this.currentAccount).b(this, ws7.T);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.N);
        ws7.f(this.currentAccount).n(this, 2);
        ws7.f(this.currentAccount).n(this, ws7.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        pm.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                bwe.l(n7Var, 34, ave.Gi, null);
                bwe.v(this.c, ave.Hi, null);
            }
            rb9 rb9Var = this.d;
            if (rb9Var != null) {
                rb9Var.F1();
            }
            je jeVar = this.a;
            if (jeVar != null) {
                pm.z3(jeVar, ave.v0(null, ave.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof sg5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.H = i;
        kjf kjfVar = this.b;
        if (kjfVar != null) {
            kjfVar.requestLayout();
        }
    }
}
