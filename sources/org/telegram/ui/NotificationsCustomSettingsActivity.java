package org.telegram.ui;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements nu7 {
    public final int[] E;
    public final int[] F;
    public final int[] G;
    public boolean H;
    public final ArrayList I;
    public final ArrayList J;
    public ye9 a;
    public int addExceptionRow;
    public g81 b;
    public l54 c;
    public zw7 d;
    public int deleteExceptionsRow;
    public AnimatorSet e;
    public boolean f;
    public boolean h;
    public int importantRow;
    public int lightColorRow;
    public int messagesRow;
    public Boolean n;
    public int newRow;
    public int popupRow;
    public int previewRow;
    public int priorityRow;
    public boolean r;
    public final int s;
    public int showRow;
    public int showSenderRow;
    public int soundRow;
    public int storiesRow;
    public int vibrateRow;
    public ArrayList w;
    public ArrayList x;
    public final HashMap y;

    public NotificationsCustomSettingsActivity(int i, ArrayList arrayList, ArrayList arrayList2, boolean z) {
        super(null);
        this.h = true;
        this.y = new HashMap();
        this.E = new int[]{2131743187, 2131745016, 2131743186, 2131748450, 2131747479};
        this.F = new int[]{2131747839, 2131747476, 2131747477, 2131754251};
        this.G = new int[]{2131747541, 2131747537, 2131747537, 2131747539, 2131747540, 2131747539};
        this.newRow = -1;
        this.showRow = -1;
        this.importantRow = -1;
        this.messagesRow = -1;
        this.storiesRow = -1;
        this.previewRow = -1;
        this.showSenderRow = -1;
        this.soundRow = -1;
        this.addExceptionRow = -1;
        this.deleteExceptionsRow = -1;
        this.lightColorRow = -1;
        this.vibrateRow = -1;
        this.popupRow = -1;
        this.priorityRow = -1;
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.s = i;
        this.w = arrayList2;
        this.x = arrayList;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                cx7 cx7Var = (cx7) this.x.get(i2);
                this.y.put(Long.valueOf(cx7Var.d), cx7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                cx7 cx7Var2 = (cx7) this.w.get(i3);
                this.y.put(Long.valueOf(cx7Var2.d), cx7Var2);
            }
        }
        if (z) {
            p0();
        }
    }

    public static boolean e0(int i, long j) {
        SharedPreferences sharedPreferences = li7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("stories_");
        sb.append(j);
        return sharedPreferences.contains(sb.toString()) ? xz6.v("stories_", j, sharedPreferences, true) : sharedPreferences.contains("EnableAllStories") ? sharedPreferences.getBoolean("EnableAllStories", true) : k0(i, j);
    }

    public static boolean k0(int i, long j) {
        ArrayList arrayList = new ArrayList(rx6.d0(i).j1);
        Collections.sort(arrayList, Comparator$-CC.comparingDouble(new tw7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (fi3.n(((TLRPC.TL_topPeer) arrayList.get(i3)).peer) == j) {
                i2 = i3;
            }
        }
        return i2 >= 0 && i2 >= arrayList.size() + (-5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.f7));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.m6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        qta qtaVar = this.simpleActionBar;
        if (this.s == -1) {
            qtaVar.setTitle(jh6.M0(2131747570, "NotificationsExceptions"));
        } else {
            qtaVar.setTitle(jh6.M0(2131747582, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new px5(this, (byte) 12));
        ArrayList arrayList = this.x;
        byte b2 = 18;
        if (arrayList != null && !arrayList.isEmpty()) {
            xta a = this.simpleActionBar.D().a(0, R.drawable.outline_header_search);
            a.N();
            a.E0 = new y20(this, b2);
            a.setSearchFieldHint(jh6.M0(2131745492, "Search"));
        }
        this.d = new zw7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l54 l54Var = new l54(context, null);
        this.c = l54Var;
        l54Var.setTextSize(18);
        this.c.setText(jh6.M0(2131747873, "NoExceptions"));
        this.c.c();
        ye9 ye9Var = new ye9(context, null);
        this.a = ye9Var;
        ye9Var.y1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new pa6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, b1f.c(-1.0f, -1));
        frameLayout.addView(this.c, b1f.c(-1.0f, -1));
        ye9 ye9Var2 = this.a;
        g81 g81Var = new g81(this, context, b);
        this.b = g81Var;
        ye9Var2.setAdapter(g81Var);
        this.a.setOnItemClickListener(new ms6(this, context));
        vw7 vw7Var = new vw7(this);
        vw7Var.c = (short) 150;
        vw7Var.e = (short) 350;
        vw7Var.f = (short) 0;
        vw7Var.g = (short) 0;
        vw7Var.d = (short) 0;
        vw7Var.C = false;
        vw7Var.i = new OvershootInterpolator(1.1f);
        vw7Var.o = r63.h;
        vw7Var.m = false;
        this.a.setItemAnimator(vw7Var);
        this.a.setOnScrollListener(new ao7(this, (byte) 2));
        return this.fragmentView;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ru7.h0) {
            if (i == ru7.U0) {
                p0();
            }
        } else {
            g81 g81Var = this.b;
            if (g81Var != null) {
                g81Var.f();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f0() {
        boolean v;
        xw7 xw7Var;
        int i;
        int i2;
        ArrayList arrayList;
        boolean isEmpty = this.x.isEmpty();
        int i3 = this.s;
        if (isEmpty || i3 == 3) {
            int childCount = this.a.getChildCount();
            ArrayList arrayList2 = new ArrayList();
            if (i3 == 3) {
                Boolean bool = this.n;
                v = bool == null || bool.booleanValue() || !((arrayList = this.x) == null || arrayList.isEmpty());
            } else {
                v = getNotificationsController().v(i3);
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.a.getChildAt(i4);
                ie9 ie9Var = (ie9) this.a.U(childAt);
                this.a.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0) {
                    ArrayList arrayList3 = this.J;
                    if (S < arrayList3.size()) {
                        xw7Var = (xw7) arrayList3.get(S);
                        boolean z = (xw7Var == null && ((i2 = xw7Var.c) == 102 || i2 == 101 || i2 == 100)) ? true : v;
                        i = ie9Var.f;
                        View view = ie9Var.a;
                        if (i != 0) {
                            ((yk5) view).a(arrayList2, z);
                        } else if (i == 1) {
                            ((ftb) view).e(arrayList2, z);
                        } else if (i == 3) {
                            ((htb) view).a(arrayList2, z);
                        } else if (i == 5) {
                            ((avb) view).a(arrayList2, z);
                        }
                    }
                }
                xw7Var = null;
                if (xw7Var == null) {
                }
                i = ie9Var.f;
                View view2 = ie9Var.a;
                if (i != 0) {
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            AnimatorSet animatorSet = this.e;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.e = animatorSet2;
            animatorSet2.playTogether(arrayList2);
            this.e.addListener(new ax4((Object) this, (byte) 27));
            this.e.setDuration(150L);
            this.e.start();
        }
    }

    public final void g0(cx7 cx7Var, View view) {
        String p = pw7.p(cx7Var.d, 0L, false);
        getNotificationsSettings().edit().remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(cx7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(cx7Var);
        }
        if (k0(this.currentAccount, cx7Var.d)) {
            cx7Var.f = true;
            cx7Var.c = 0;
            this.w.add(cx7Var);
        }
        if (view instanceof ajc) {
            ajc ajcVar = (ajc) view;
            ajcVar.f(cx7Var, null, ajcVar.T);
        }
        getNotificationsController().c0(cx7Var.d, 0L, false);
        r0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ac2 ac2Var = new ac2(this, (byte) 5);
        arrayList.add(new jxb(this.a, 16, new Class[]{yk5.class, ftb.class, htb.class, avb.class, ajc.class, cw7.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        int i = jwb.M6;
        arrayList.add(new jxb(this.a, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i));
        int i2 = jwb.N6;
        arrayList.add(new jxb(this.a, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.a, 0, new Class[]{ajc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ac2Var, jwb.n6));
        arrayList.add(new jxb(this.a, 0, new Class[]{cw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.a, 0, new Class[]{cw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.a, 262144, new Class[]{btb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.u6));
        arrayList.add(new jxb(this.a, 262144, new Class[]{btb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.p7));
        arrayList.add(new jxb(this.a, 262144, new Class[]{btb.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, jwb.v6));
        return arrayList;
    }

    public final int h0() {
        int i = -16776961;
        int i2 = this.s;
        if (i2 == 0) {
            i = getNotificationsSettings().getInt("GroupLed", -16776961);
        } else if (i2 == 1) {
            i = getNotificationsSettings().getInt("MessagesLed", -16776961);
        } else if (i2 == 2) {
            i = getNotificationsSettings().getInt("ChannelLed", -16776961);
        } else if (i2 == 3) {
            i = getNotificationsSettings().getInt("StoriesLed", -16776961);
        } else if (i2 == 4 || i2 == 5) {
            i = getNotificationsSettings().getInt("ReactionsLed", -16776961);
        }
        for (int i3 = 0; i3 < 9; i3++) {
            if (htb.f[i3] == i) {
                return htb.e[i3];
            }
        }
        return i;
    }

    public final String i0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? 0 : getNotificationsSettings().getInt("popupChannel", 0) : getNotificationsSettings().getInt("popupAll", 0) : getNotificationsSettings().getInt("popupGroup", 0);
        int[] iArr = this.F;
        return jh6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final String j0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? getNotificationsSettings().getInt("priority_react", 1) : 1 : getNotificationsSettings().getInt("priority_stories", 1) : getNotificationsSettings().getInt("priority_channel", 1) : getNotificationsSettings().getInt("priority_messages", 1) : getNotificationsSettings().getInt("priority_group", 1);
        int[] iArr = this.G;
        return jh6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:311:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x07e3  */
    /* JADX WARN: Removed duplicated region for block: B:319:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:333:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0(Context context, View view, int i, float f, float f2) {
        xw7 xw7Var;
        int i2;
        df9 adapter;
        zw7 zw7Var;
        cx7 cx7Var;
        ArrayList arrayList;
        boolean z;
        cx7 cx7Var2;
        boolean z2;
        boolean z3;
        ArrayList arrayList2;
        boolean z4;
        Drawable drawable;
        final ArrayList arrayList3;
        int i3;
        boolean z5;
        boolean z6;
        boolean z7;
        cx7 cx7Var3;
        boolean z8;
        cx7 cx7Var4;
        if (getParentActivity() == null) {
            return;
        }
        if (this.a.getAdapter() == this.b && i >= 0) {
            ArrayList arrayList4 = this.J;
            if (i < arrayList4.size()) {
                xw7Var = (xw7) arrayList4.get(i);
                boolean z9 = true;
                if (xw7Var == null && xw7Var.a == 8) {
                    this.H = !this.H;
                    r0(true);
                    return;
                }
                byte b = 3;
                i2 = this.s;
                if (i2 != 3 && xw7Var != null && (cx7Var4 = xw7Var.g) != null) {
                    uz5 K = uz5.K(this, view);
                    K.i = (byte) 3;
                    K.m(R.drawable.msg_mute, new qw7(this, cx7Var4, view, i, (byte) 5), jh6.M0(2131747522, null), cx7Var4.c <= 0 || cx7Var4.f, false);
                    K.m(R.drawable.msg_unmute, new qw7(this, cx7Var4, view, i, (byte) 0), jh6.M0(2131747519, null), cx7Var4.c > 0 || cx7Var4.f, false);
                    K.m(R.drawable.msg_delete, new qw7(this, cx7Var4, view, i, (byte) 1), jh6.M0(2131751501, "DeleteException"), !cx7Var4.f, true);
                    K.Z(this.a.a1(view, false));
                    K.c0();
                    return;
                }
                HashMap hashMap = this.y;
                if (i2 == 3) {
                    df9 adapter2 = this.a.getAdapter();
                    zw7 zw7Var2 = this.d;
                    if (adapter2 == zw7Var2) {
                        Object E = zw7Var2.E(i);
                        if (E instanceof cx7) {
                            cx7Var3 = (cx7) E;
                        } else {
                            boolean z10 = E instanceof TLRPC.User;
                            long j = z10 ? ((TLRPC.User) E).id : -((TLRPC.Chat) E).id;
                            if (!hashMap.containsKey(Long.valueOf(j))) {
                                cx7 cx7Var5 = new cx7();
                                cx7Var5.e = true;
                                cx7Var5.d = j;
                                if (z10) {
                                    cx7Var5.d = ((TLRPC.User) E).id;
                                } else {
                                    cx7Var5.d = -((TLRPC.Chat) E).id;
                                }
                                cx7Var3 = cx7Var5;
                                z8 = true;
                                if (cx7Var3 == null) {
                                    uz5 K2 = uz5.K(this, view);
                                    K2.i = (byte) 3;
                                    cx7 cx7Var6 = cx7Var3;
                                    K2.m(R.drawable.msg_mute, new qw7(this, cx7Var6, view, z8, (byte) 2), jh6.M0(2131747522, null), cx7Var3.c <= 0 || cx7Var3.f, false);
                                    K2.m(R.drawable.msg_unmute, new qw7(this, cx7Var6, view, z8, (byte) 3), jh6.M0(2131747519, null), cx7Var6.c > 0 || cx7Var6.f, false);
                                    K2.m(R.drawable.msg_delete, new qw7(this, cx7Var6, view, i, (byte) 4), jh6.M0(2131751501, "DeleteException"), (z8 || cx7Var6.f) ? false : true, true);
                                    K2.Z(this.a.a1(view, false));
                                    K2.c0();
                                    return;
                                }
                                return;
                            }
                            cx7Var3 = (cx7) hashMap.get(Long.valueOf(j));
                        }
                        z8 = false;
                        if (cx7Var3 == null) {
                        }
                    }
                }
                if (this.a.getAdapter() != this.d) {
                    if (xw7Var == null) {
                        return;
                    }
                    if (xw7Var.g == null) {
                        int i4 = xw7Var.c;
                        if (i4 == 6) {
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("onlySelect", true);
                            bundle.putBoolean("checkCanWrite", false);
                            if (i2 == 0) {
                                bundle.putInt("dialogsType", 6);
                            } else if (i2 == 2) {
                                bundle.putInt("dialogsType", 5);
                            } else {
                                bundle.putInt("dialogsType", 4);
                            }
                            am3 am3Var = new am3(bundle);
                            am3Var.E2 = new rw7(this);
                            presentFragment(am3Var);
                            return;
                        }
                        if (i4 == 7) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                            String M0 = jh6.M0(2131747571, "NotificationsDeleteAllExceptionTitle");
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M0;
                            ceVar.U = jh6.M0(2131747572, "NotificationsDeleteAllExceptionAlert");
                            alertDialog$Builder.j(jh6.M0(2131751557, "Delete"), new rw7(this));
                            alertDialog$Builder.g(jh6.M0(2131752564, "Cancel"), null);
                            showDialog(ceVar);
                            TextView textView = (TextView) ceVar.d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, null);
                                return;
                            }
                            return;
                        }
                        if (i4 == 100 || i4 == 101) {
                            boolean z11 = false;
                            boolean v = getNotificationsController().v(i2);
                            this.a.L(i);
                            final int i5 = this.s;
                            if (i5 == 3) {
                                SharedPreferences.Editor edit = getNotificationsSettings().edit();
                                Boolean bool = this.n;
                                boolean z12 = bool != null && bool.booleanValue();
                                if (this.r && z12) {
                                    edit.remove("EnableAllStories");
                                    this.n = null;
                                } else {
                                    boolean z13 = !z12;
                                    edit.putBoolean("EnableAllStories", z13);
                                    this.n = Boolean.valueOf(z13);
                                }
                                edit.apply();
                                getNotificationsController().b0(i2);
                                r0(true);
                                boolean z14 = this.h;
                                if (z14 != (this.n == null) && this.a != null && this.b != null) {
                                    this.h = !z14;
                                    r0(true);
                                }
                                f0();
                                return;
                            }
                            if (!v) {
                                getNotificationsController().U(i2, 0);
                                r0(true);
                                return;
                            }
                            ArrayList arrayList5 = this.x;
                            ArrayList arrayList6 = this.w;
                            final int i6 = this.currentAccount;
                            final ig1 ig1Var = new ig1(this, b);
                            Pattern pattern = ck.a;
                            if (getParentActivity() != null) {
                                boolean x = pw7.n(i6).x(0L, null, false, false);
                                String[] strArr = {jh6.M0(2131747515, null), jh6.a0("MuteFor", null, 2131748039, jh6.G(1, "Hours", new Object[0])), jh6.a0("MuteFor", null, 2131748039, jh6.G(2, "Days", new Object[0])), null, jh6.M0(2131747516, null)};
                                int[] iArr = {R.drawable.notifications_on, R.drawable.notifications_mute1h, R.drawable.notifications_mute2d, R.drawable.notifications_settings, R.drawable.notifications_off};
                                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                                linearLayout.setOrientation(1);
                                final AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                int i7 = 0;
                                while (i7 < 5) {
                                    if (strArr[i7] == null) {
                                        boolean z15 = x;
                                        arrayList3 = arrayList5;
                                        z5 = z15;
                                        z4 = z11;
                                        i3 = i5;
                                    } else {
                                        TextView textView2 = new TextView(getParentActivity());
                                        Drawable drawable2 = getParentActivity().getResources().getDrawable(iArr[i7]);
                                        if (i7 == 4) {
                                            z4 = z11;
                                            drawable = null;
                                            hxb.X(textView2, jwb.q7, null);
                                            arrayList2 = arrayList5;
                                            hxb.x(textView2, drawable2, jwb.p7, null, PorterDuff.Mode.MULTIPLY);
                                        } else {
                                            arrayList2 = arrayList5;
                                            z4 = z11;
                                            drawable = null;
                                            hxb.X(textView2, jwb.j5, null);
                                            hxb.x(textView2, drawable2, jwb.J5, null, PorterDuff.Mode.MULTIPLY);
                                        }
                                        zr8.w(textView2, 1, 16.0f, 1, 1);
                                        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable2, drawable, drawable, drawable);
                                        textView2.setTag(Integer.valueOf(i7));
                                        textView2.setBackgroundDrawable(jwb.M0(z4));
                                        int M = am.M(24.0f);
                                        int M2 = am.M(24.0f);
                                        int i8 = z4 ? 1 : 0;
                                        textView2.setPadding(M, i8, M2, i8);
                                        textView2.setSingleLine(true);
                                        textView2.setGravity(19);
                                        textView2.setCompoundDrawablePadding(am.M(26.0f));
                                        textView2.setText(strArr[i7]);
                                        linearLayout.addView(textView2, b1f.r(-1, 48, 51));
                                        final ArrayList arrayList7 = arrayList6;
                                        final boolean z16 = x;
                                        arrayList3 = arrayList2;
                                        View.OnClickListener onClickListener = new View.OnClickListener(i6, z16, i5, this, arrayList3, arrayList7, ig1Var, alertDialog$Builder2) { // from class: dg
                                            public final /* synthetic */ int a;
                                            public final /* synthetic */ int b;
                                            public final /* synthetic */ NotificationsCustomSettingsActivity c;
                                            public final /* synthetic */ ArrayList d;
                                            public final /* synthetic */ ArrayList e;
                                            public final /* synthetic */ ig1 f;
                                            public final /* synthetic */ AlertDialog$Builder h;

                                            {
                                                this.b = i5;
                                                this.c = this;
                                                this.d = arrayList3;
                                                this.e = arrayList7;
                                                this.f = ig1Var;
                                                this.h = alertDialog$Builder2;
                                            }

                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view2) {
                                                int i9;
                                                int intValue = ((Integer) view2.getTag()).intValue();
                                                int i10 = this.a;
                                                int i11 = this.b;
                                                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.c;
                                                int i12 = 3;
                                                if (intValue == 0) {
                                                    pw7.n(i10).U(i11, 0);
                                                } else if (intValue == 3) {
                                                    notificationsCustomSettingsActivity.presentFragment(new NotificationsCustomSettingsActivity(i11, this.d, this.e, false));
                                                } else {
                                                    int currentTime = ConnectionsManager.getInstance(i10).getCurrentTime();
                                                    if (intValue == 1) {
                                                        currentTime += 3600;
                                                    } else if (intValue == 2) {
                                                        currentTime += 172800;
                                                    } else if (intValue == 4) {
                                                        i9 = Integer.MAX_VALUE;
                                                        pw7.n(i10).H(0L, i9, 0L);
                                                        pw7.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                    }
                                                    i9 = currentTime;
                                                    pw7.n(i10).H(0L, i9, 0L);
                                                    pw7.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                }
                                                this.f.a(intValue);
                                                this.h.a.J0.run();
                                                if (intValue == 0) {
                                                    i12 = 4;
                                                } else if (intValue == 1) {
                                                    i12 = 0;
                                                } else if (intValue == 2) {
                                                    i12 = 2;
                                                } else if (intValue != 4) {
                                                    i12 = -1;
                                                }
                                                if (i12 < 0 || !m41.a(notificationsCustomSettingsActivity)) {
                                                    return;
                                                }
                                                m41.z(notificationsCustomSettingsActivity, i12, 0, null).j();
                                            }
                                        };
                                        i3 = i5;
                                        z5 = z16;
                                        arrayList6 = arrayList7;
                                        textView2.setOnClickListener(onClickListener);
                                    }
                                    i7++;
                                    ArrayList arrayList8 = arrayList3;
                                    x = z5;
                                    arrayList5 = arrayList8;
                                    i5 = i3;
                                    z11 = z4;
                                }
                                String M02 = jh6.M0(2131747582, null);
                                ce ceVar2 = alertDialog$Builder2.a;
                                ceVar2.S = M02;
                                alertDialog$Builder2.n(linearLayout);
                                showDialog(ceVar2);
                                return;
                            }
                            return;
                        }
                        if (i4 == 3) {
                            if (view.isEnabled()) {
                                try {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, i2);
                                    presentFragment(new hx7(bundle2, getResourceProvider()));
                                    return;
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        }
                        if (xw7Var.a == 3) {
                            if (view.isEnabled()) {
                                showDialog(ck.t(getParentActivity(), 0L, 0L, this.s, new sw7(this, view, i, (byte) 0), null));
                                return;
                            }
                            return;
                        }
                        float f3 = 4.0f;
                        if (i4 == 2) {
                            if (view.isEnabled()) {
                                Activity parentActivity = getParentActivity();
                                sw7 sw7Var = new sw7(this, view, i, (byte) 1);
                                Pattern pattern2 = ck.a;
                                SharedPreferences sharedPreferences = li7.s1(djc.t0).Z3;
                                int[] iArr2 = new int[1];
                                if (i2 == 1) {
                                    iArr2[0] = sharedPreferences.getInt("popupAll", 0);
                                } else if (i2 == 0) {
                                    iArr2[0] = sharedPreferences.getInt("popupGroup", 0);
                                } else {
                                    iArr2[0] = sharedPreferences.getInt("popupChannel", 0);
                                }
                                String[] strArr2 = {jh6.M0(2131747839, null), jh6.M0(2131747476, null), jh6.M0(2131747477, null), jh6.M0(2131754251, null)};
                                LinearLayout l = ku2.l(parentActivity, 1);
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(parentActivity);
                                int i9 = 0;
                                for (int i10 = 4; i9 < i10; i10 = 4) {
                                    ha9 ha9Var = new ha9(parentActivity, null);
                                    ha9Var.setTag(Integer.valueOf(i9));
                                    float f4 = f3;
                                    ha9Var.setPadding(am.M(f3), 0, am.M(f4), 0);
                                    ck.a(ha9Var, jwb.g7, jwb.E5, null);
                                    ha9Var.b(strArr2[i9], iArr2[0] == i9);
                                    l.addView(ha9Var);
                                    ha9Var.setOnClickListener(new cg((Object) iArr2, i2, (Object) alertDialog$Builder3, (Object) sw7Var, (byte) 0));
                                    i9++;
                                    f3 = f4;
                                }
                                String M03 = jh6.M0(2131746756, null);
                                ce ceVar3 = alertDialog$Builder3.a;
                                ceVar3.S = M03;
                                alertDialog$Builder3.n(l);
                                alertDialog$Builder3.j(jh6.M0(2131752564, null), null);
                                showDialog(ceVar3);
                                return;
                            }
                            return;
                        }
                        if (i4 == 1) {
                            if (view.isEnabled()) {
                                String str = i2 == 1 ? "vibrate_messages" : i2 == 0 ? "vibrate_group" : i2 == 3 ? "vibrate_stories" : (i2 == 4 || i2 == 5) ? "vibrate_react" : "vibrate_channel";
                                showDialog(ck.V(getParentActivity(), 0L, 0L, str, new p96((Object) this, (Object) view, (Object) str, i, (byte) 16), null));
                                return;
                            }
                            return;
                        }
                        if (i4 == 4) {
                            if (view.isEnabled()) {
                                showDialog(ck.F(getParentActivity(), 0L, 0L, this.s, new sw7(this, view, i, (byte) 2), null));
                                return;
                            }
                            return;
                        }
                        if (i4 == 102) {
                            if (view.isEnabled()) {
                                SharedPreferences notificationsSettings = getNotificationsSettings();
                                if (notificationsSettings.getBoolean("EnableAllStories", false)) {
                                    return;
                                }
                                SharedPreferences.Editor edit2 = notificationsSettings.edit();
                                if (this.n != null) {
                                    edit2.remove("EnableAllStories");
                                    this.n = null;
                                    this.r = true;
                                    xw7Var.i = true;
                                    z7 = true;
                                } else {
                                    edit2.putBoolean("EnableAllStories", false);
                                    this.n = Boolean.FALSE;
                                    this.r = false;
                                    xw7Var.i = false;
                                    z7 = false;
                                }
                                if (view instanceof ftb) {
                                    ((ftb) view).setChecked(z7);
                                }
                                edit2.commit();
                                boolean z17 = this.r;
                                boolean z18 = this.h;
                                if (z17 != z18 && this.a != null && this.b != null) {
                                    this.h = !z18;
                                    r0(true);
                                }
                                getNotificationsController().b0(i2);
                                f0();
                                return;
                            }
                            return;
                        }
                        if (i4 == 0) {
                            if (view.isEnabled()) {
                                SharedPreferences notificationsSettings2 = getNotificationsSettings();
                                SharedPreferences.Editor edit3 = notificationsSettings2.edit();
                                if (i2 == 1) {
                                    z6 = notificationsSettings2.getBoolean("EnablePreviewAll", true);
                                    edit3.putBoolean("EnablePreviewAll", !z6);
                                } else if (i2 == 0) {
                                    z6 = notificationsSettings2.getBoolean("EnablePreviewGroup", true);
                                    edit3.putBoolean("EnablePreviewGroup", !z6);
                                } else if (i2 == 3) {
                                    z6 = !notificationsSettings2.getBoolean("EnableHideStoriesSenders", false);
                                    edit3.putBoolean("EnableHideStoriesSenders", z6);
                                } else if (i2 == 4 || i2 == 5) {
                                    z6 = notificationsSettings2.getBoolean("EnableReactionsPreview", true);
                                    edit3.putBoolean("EnableReactionsPreview", !z6);
                                } else {
                                    z6 = notificationsSettings2.getBoolean("EnablePreviewChannel", true);
                                    edit3.putBoolean("EnablePreviewChannel", !z6);
                                }
                                edit3.commit();
                                getNotificationsController().b0(i2);
                                if (view instanceof ftb) {
                                    ((ftb) view).setChecked(!z6);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i4 == 103 || i4 == 104) {
                            Object[] objArr = !jh6.a0 ? f <= ((float) (view.getMeasuredWidth() - am.M(76.0f))) : f >= ((float) am.M(76.0f));
                            SharedPreferences notificationsSettings3 = getNotificationsSettings();
                            int i11 = xw7Var.c;
                            if (objArr == true) {
                                String str2 = i11 == 103 ? "EnableReactionsMessages" : "EnableReactionsStories";
                                SharedPreferences.Editor edit4 = notificationsSettings3.edit();
                                edit4.putBoolean(str2, !notificationsSettings3.getBoolean(str2, true));
                                edit4.apply();
                                r0(true);
                                getNotificationsController().b0(i2);
                                return;
                            }
                            String str3 = i11 == 103 ? "EnableReactionsMessagesContacts" : "EnableReactionsStoriesContacts";
                            LinearLayout j2 = gp9.j(context, 1);
                            boolean[] zArr = {notificationsSettings3.getBoolean(str3, false)};
                            ha9[] ha9VarArr = new ha9[2];
                            int i12 = 0;
                            while (i12 < 2) {
                                ha9 ha9Var2 = new ha9(context, getResourceProvider());
                                ha9VarArr[i12] = ha9Var2;
                                ha9Var2.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
                                ha9VarArr[i12].a(jwb.x0(null, jwb.g7, false), jwb.x0(null, jwb.E5, false));
                                ha9VarArr[i12].b(jh6.M0(i12 == 0 ? 2131747507 : 2131747508, null), i12 == 0 ? !zArr[0] ? z9 : false : zArr[0]);
                                ha9 ha9Var3 = ha9VarArr[i12];
                                int i13 = jwb.i6;
                                hxb.R(ha9Var3, jwb.f0(jwb.x0(null, i13, false), 2, -1), null, hxb.M(i13), null);
                                j2.addView(ha9VarArr[i12]);
                                ha9VarArr[i12].setOnClickListener(new te((Object) zArr, i12, (Object) ha9VarArr, (byte) 10));
                                i12++;
                                z9 = z9;
                            }
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                            String M04 = jh6.M0(2131747509, null);
                            ce ceVar4 = alertDialog$Builder4.a;
                            ceVar4.S = M04;
                            alertDialog$Builder4.n(j2);
                            alertDialog$Builder4.g(jh6.M0(2131752564, null), null);
                            alertDialog$Builder4.j(jh6.M0(2131745602, null), new lu((Object) this, (Object) notificationsSettings3, (Object) zArr, str3, (byte) 16));
                            showDialog(ceVar4);
                            return;
                        }
                        return;
                    }
                }
                adapter = this.a.getAdapter();
                zw7Var = this.d;
                if (adapter != zw7Var) {
                    Object E2 = zw7Var.E(i);
                    if (E2 instanceof cx7) {
                        arrayList = this.d.d;
                        cx7Var = (cx7) E2;
                        z3 = false;
                    } else {
                        boolean z19 = E2 instanceof TLRPC.User;
                        long j3 = z19 ? ((TLRPC.User) E2).id : -((TLRPC.Chat) E2).id;
                        if (hashMap.containsKey(Long.valueOf(j3))) {
                            cx7Var = (cx7) hashMap.get(Long.valueOf(j3));
                            z2 = false;
                        } else {
                            cx7 cx7Var7 = new cx7();
                            cx7Var7.d = j3;
                            if (z19) {
                                cx7Var7.d = ((TLRPC.User) E2).id;
                            } else {
                                cx7Var7.d = -((TLRPC.Chat) E2).id;
                            }
                            cx7Var = cx7Var7;
                            z2 = true;
                        }
                        arrayList = this.x;
                        z3 = z2;
                    }
                    z = z3;
                } else {
                    cx7Var = xw7Var.g;
                    if (cx7Var.f) {
                        return;
                    }
                    arrayList = this.x;
                    z = false;
                }
                cx7Var2 = cx7Var;
                ArrayList arrayList9 = arrayList;
                if (cx7Var2 != null) {
                    return;
                }
                long j4 = cx7Var2.d;
                me2 me2Var = new me2(context, this.currentAccount, null, true, new uw7(this, j4, pw7.n(this.currentAccount).x(j4, null, false, false), cx7Var2, z, i, arrayList9), getResourceProvider());
                me2Var.e(j4, 0L, null);
                me2Var.d(this, view, f, f2, false);
                return;
            }
        }
        xw7Var = null;
        boolean z92 = true;
        if (xw7Var == null) {
        }
        byte b2 = 3;
        i2 = this.s;
        if (i2 != 3) {
        }
        HashMap hashMap2 = this.y;
        if (i2 == 3) {
        }
        if (this.a.getAdapter() != this.d) {
        }
        adapter = this.a.getAdapter();
        zw7Var = this.d;
        if (adapter != zw7Var) {
        }
        cx7Var2 = cx7Var;
        ArrayList arrayList92 = arrayList;
        if (cx7Var2 != null) {
        }
    }

    public final void m0(cx7 cx7Var, View view) {
        this.simpleActionBar.x(true);
        q0(cx7Var, view, true);
    }

    public final void n0(cx7 cx7Var, View view) {
        this.simpleActionBar.x(true);
        q0(cx7Var, view, false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:89|(2:103|104)(2:91|(1:93)(2:102|99))|94|95|96|97|98|99) */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x029c, code lost:
    
        if (r11.deleted != false) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:158:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0385 A[LOOP:5: B:190:0x0383->B:191:0x0385, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x039e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0(ArrayList arrayList) {
        boolean z;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i;
        boolean z2;
        int size;
        int i2;
        int size2;
        int i3;
        int size3;
        int i4;
        int size4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        Long A;
        long longValue;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        LongSparseArray longSparseArray = new LongSparseArray();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        ArrayList arrayList18 = new ArrayList();
        ArrayList arrayList19 = new ArrayList();
        ArrayList arrayList20 = new ArrayList();
        ArrayList arrayList21 = new ArrayList();
        long j = getUserConfig().n;
        SharedPreferences notificationsSettings = getNotificationsSettings();
        Map<String, ?> all = notificationsSettings.getAll();
        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
        while (true) {
            Iterator<Map.Entry<String, ?>> it2 = it;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            ArrayList arrayList22 = arrayList20;
            if (key.startsWith("notify2_")) {
                arrayList9 = arrayList19;
                String replace = key.replace("notify2_", "");
                Long A2 = Utilities.A(replace);
                ArrayList arrayList23 = arrayList13;
                arrayList8 = arrayList14;
                long longValue2 = A2.longValue();
                if (longValue2 == 0 || longValue2 == j) {
                    arrayList10 = arrayList21;
                    arrayList7 = arrayList23;
                } else {
                    arrayList7 = arrayList23;
                    cx7 cx7Var = new cx7();
                    cx7Var.d = longValue2;
                    arrayList10 = arrayList21;
                    ArrayList arrayList24 = arrayList12;
                    cx7Var.b = xz6.v("custom_", longValue2, notificationsSettings, false);
                    int intValue = ((Integer) next.getValue()).intValue();
                    cx7Var.c = intValue;
                    if (intValue != 0) {
                        Integer num = (Integer) all.get("notifyuntil_" + replace);
                        if (num != null) {
                            cx7Var.a = num.intValue();
                        }
                    }
                    if (fi3.B(longValue2)) {
                        int i5 = (int) (4294967295L & longValue2);
                        TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf(i5));
                        if (a1 == null) {
                            arrayList18.add(Integer.valueOf(i5));
                            longSparseArray.put(longValue2, cx7Var);
                        } else {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(a1.user_id));
                            if (X1 == null) {
                                arrayList16.add(Long.valueOf(a1.user_id));
                                longSparseArray.put(a1.user_id, cx7Var);
                            } else if (X1.deleted) {
                                it = it2;
                                arrayList20 = arrayList22;
                                arrayList19 = arrayList9;
                                arrayList14 = arrayList8;
                                arrayList13 = arrayList7;
                                arrayList21 = arrayList10;
                                arrayList12 = arrayList24;
                            }
                        }
                        arrayList11.add(cx7Var);
                        arrayList12 = arrayList24;
                    } else if (fi3.D(longValue2)) {
                        TLRPC.User X12 = getMessagesController().X1(A2);
                        if (X12 == null) {
                            arrayList16.add(A2);
                            longSparseArray.put(longValue2, cx7Var);
                        } else if (X12.deleted) {
                            it = it2;
                            arrayList20 = arrayList22;
                            arrayList19 = arrayList9;
                            arrayList14 = arrayList8;
                            arrayList13 = arrayList7;
                            arrayList21 = arrayList10;
                            arrayList12 = arrayList24;
                        }
                        arrayList11.add(cx7Var);
                        arrayList12 = arrayList24;
                    } else {
                        long j2 = -longValue2;
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
                        if (M0 == null) {
                            arrayList17.add(Long.valueOf(j2));
                            longSparseArray.put(longValue2, cx7Var);
                        } else if (!M0.left && !M0.kicked && M0.migrated_to == null) {
                            if (!ve2.T(M0) || M0.megagroup) {
                                arrayList12 = arrayList24;
                                arrayList12.add(cx7Var);
                            } else {
                                arrayList15.add(cx7Var);
                                arrayList12 = arrayList24;
                            }
                        }
                        it = it2;
                        arrayList20 = arrayList22;
                        arrayList19 = arrayList9;
                        arrayList14 = arrayList8;
                        arrayList13 = arrayList7;
                        arrayList21 = arrayList10;
                        arrayList12 = arrayList24;
                    }
                }
            } else {
                arrayList7 = arrayList13;
                arrayList8 = arrayList14;
                arrayList9 = arrayList19;
                arrayList10 = arrayList21;
            }
            it = it2;
            arrayList20 = arrayList22;
            arrayList19 = arrayList9;
            arrayList14 = arrayList8;
            arrayList13 = arrayList7;
            arrayList21 = arrayList10;
        }
        ArrayList arrayList25 = arrayList13;
        ArrayList arrayList26 = arrayList14;
        ArrayList arrayList27 = arrayList19;
        ArrayList arrayList28 = arrayList20;
        ArrayList arrayList29 = arrayList21;
        HashSet hashSet = new HashSet();
        Iterator<Map.Entry<String, ?>> it3 = all.entrySet().iterator();
        while (true) {
            z = true;
            if (!it3.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next2 = it3.next();
            String key2 = next2.getKey();
            if (key2.startsWith("stories_")) {
                try {
                    A = Utilities.A(key2.substring(8));
                    longValue = A.longValue();
                } catch (Exception unused) {
                }
                if (longValue != 0 && longValue != j) {
                    cx7 cx7Var2 = new cx7();
                    cx7Var2.d = longValue;
                    cx7Var2.e = true;
                    cx7Var2.c = ((Boolean) next2.getValue()).booleanValue() ? 0 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (fi3.D(longValue)) {
                        TLRPC.User X13 = getMessagesController().X1(A);
                        if (X13 == null) {
                            arrayList16.add(A);
                            longSparseArray.put(longValue, cx7Var2);
                        } else if (!X13.deleted) {
                        }
                        arrayList6 = arrayList25;
                        arrayList6.add(cx7Var2);
                        hashSet.add(A);
                        arrayList25 = arrayList6;
                    }
                }
            }
            arrayList6 = arrayList25;
            arrayList25 = arrayList6;
        }
        ArrayList arrayList30 = arrayList25;
        if (arrayList != null) {
            Collections.sort(arrayList, Comparator$-CC.comparingDouble(new tw7((byte) 0)));
            int max = Math.max(0, arrayList.size() - 6);
            while (max < arrayList.size()) {
                long n = fi3.n(((TLRPC.TL_topPeer) arrayList.get(max)).peer);
                if (!hashSet.contains(Long.valueOf(n))) {
                    cx7 cx7Var3 = new cx7();
                    cx7Var3.d = n;
                    cx7Var3.e = z;
                    cx7Var3.c = 0;
                    cx7Var3.f = z;
                    if (fi3.D(n)) {
                        TLRPC.User X14 = getMessagesController().X1(Long.valueOf(n));
                        if (X14 == null) {
                            arrayList16.add(Long.valueOf(n));
                            longSparseArray.put(n, cx7Var3);
                        }
                        arrayList5 = arrayList26;
                        arrayList5.add(0, cx7Var3);
                        hashSet.add(Long.valueOf(n));
                        max++;
                        arrayList26 = arrayList5;
                        z = true;
                    }
                }
                arrayList5 = arrayList26;
                max++;
                arrayList26 = arrayList5;
                z = true;
            }
        }
        ArrayList arrayList31 = arrayList26;
        if (longSparseArray.size() != 0) {
            try {
                if (arrayList18.isEmpty()) {
                    arrayList4 = arrayList29;
                } else {
                    try {
                        arrayList4 = arrayList29;
                        try {
                            getMessagesStorage().V(TextUtils.join(",", arrayList18), arrayList4, arrayList16);
                        } catch (Exception e) {
                            e = e;
                            arrayList2 = arrayList28;
                            arrayList3 = arrayList27;
                            z2 = true;
                            i = 0;
                            lf4.g(e, z2);
                            size = arrayList2.size();
                            while (i2 < size) {
                            }
                            size2 = arrayList3.size();
                            while (i3 < size2) {
                            }
                            size3 = arrayList4.size();
                            while (i4 < size3) {
                            }
                            size4 = longSparseArray.size();
                            while (i < size4) {
                            }
                            am.f3(new i95(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                        }
                    } catch (Exception e2) {
                        e = e2;
                        arrayList4 = arrayList29;
                    }
                }
            } catch (Exception e3) {
                e = e3;
                arrayList2 = arrayList28;
                arrayList3 = arrayList27;
                arrayList4 = arrayList29;
            }
            try {
                if (arrayList16.isEmpty()) {
                    arrayList3 = arrayList27;
                    i = 0;
                } else {
                    try {
                        arrayList3 = arrayList27;
                        i = 0;
                    } catch (Exception e4) {
                        e = e4;
                        arrayList3 = arrayList27;
                        i = 0;
                        arrayList2 = arrayList28;
                        z2 = true;
                        lf4.g(e, z2);
                        size = arrayList2.size();
                        while (i2 < size) {
                        }
                        size2 = arrayList3.size();
                        while (i3 < size2) {
                        }
                        size3 = arrayList4.size();
                        while (i4 < size3) {
                        }
                        size4 = longSparseArray.size();
                        while (i < size4) {
                        }
                        am.f3(new i95(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                    try {
                        getMessagesStorage().m0(arrayList16, arrayList3, false);
                    } catch (Exception e5) {
                        e = e5;
                        arrayList2 = arrayList28;
                        z2 = true;
                        lf4.g(e, z2);
                        size = arrayList2.size();
                        while (i2 < size) {
                        }
                        size2 = arrayList3.size();
                        while (i3 < size2) {
                        }
                        size3 = arrayList4.size();
                        while (i4 < size3) {
                        }
                        size4 = longSparseArray.size();
                        while (i < size4) {
                        }
                        am.f3(new i95(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
                if (arrayList17.isEmpty()) {
                    arrayList2 = arrayList28;
                } else {
                    zk7 messagesStorage = getMessagesStorage();
                    String join = TextUtils.join(",", arrayList17);
                    arrayList2 = arrayList28;
                    try {
                        messagesStorage.R(join, arrayList2);
                    } catch (Exception e6) {
                        e = e6;
                        z2 = true;
                        lf4.g(e, z2);
                        size = arrayList2.size();
                        while (i2 < size) {
                        }
                        size2 = arrayList3.size();
                        while (i3 < size2) {
                        }
                        size3 = arrayList4.size();
                        while (i4 < size3) {
                        }
                        size4 = longSparseArray.size();
                        while (i < size4) {
                        }
                        am.f3(new i95(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
            } catch (Exception e7) {
                e = e7;
                arrayList2 = arrayList28;
                arrayList3 = arrayList27;
                i = 0;
                z2 = true;
                lf4.g(e, z2);
                size = arrayList2.size();
                while (i2 < size) {
                }
                size2 = arrayList3.size();
                while (i3 < size2) {
                }
                size3 = arrayList4.size();
                while (i4 < size3) {
                }
                size4 = longSparseArray.size();
                while (i < size4) {
                }
                am.f3(new i95(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
            }
            size = arrayList2.size();
            for (i2 = i; i2 < size; i2++) {
                TLRPC.Chat chat = (TLRPC.Chat) arrayList2.get(i2);
                if (!chat.left && !chat.kicked && chat.migrated_to == null) {
                    cx7 cx7Var4 = (cx7) longSparseArray.get(-chat.id);
                    longSparseArray.remove(-chat.id);
                    if (cx7Var4 != null) {
                        if (!ve2.T(chat) || chat.megagroup) {
                            arrayList12.add(cx7Var4);
                        } else {
                            arrayList15.add(cx7Var4);
                        }
                    }
                }
            }
            size2 = arrayList3.size();
            for (i3 = i; i3 < size2; i3++) {
                TLRPC.User user = (TLRPC.User) arrayList3.get(i3);
                if (!user.deleted) {
                    longSparseArray.remove(user.id);
                }
            }
            size3 = arrayList4.size();
            for (i4 = i; i4 < size3; i4++) {
                longSparseArray.remove(fi3.E(((TLRPC.EncryptedChat) arrayList4.get(i4)).id));
            }
            size4 = longSparseArray.size();
            while (i < size4) {
                if (fi3.y(longSparseArray.keyAt(i))) {
                    arrayList12.remove(longSparseArray.valueAt(i));
                    arrayList15.remove(longSparseArray.valueAt(i));
                } else {
                    arrayList11.remove(longSparseArray.valueAt(i));
                }
                i++;
            }
        } else {
            arrayList2 = arrayList28;
            arrayList3 = arrayList27;
            arrayList4 = arrayList29;
        }
        am.f3(new i95(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        String str;
        Ringtone ringtone;
        if (i2 == -1) {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
            if (uri == null || (ringtone = RingtoneManager.getRingtone(getParentActivity(), uri)) == null) {
                str = null;
            } else {
                str = uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? jh6.M0(2131744930, "SoundDefault") : ringtone.getTitle(getParentActivity());
                ringtone.stop();
            }
            SharedPreferences.Editor edit = getNotificationsSettings().edit();
            int i3 = this.s;
            if (i3 == 1) {
                if (str == null || uri == null) {
                    edit.putString("GlobalSound", "NoSound");
                    edit.putString("GlobalSoundPath", "NoSound");
                } else {
                    edit.putString("GlobalSound", str);
                    edit.putString("GlobalSoundPath", uri.toString());
                }
            } else if (i3 == 0) {
                if (str == null || uri == null) {
                    edit.putString("GroupSound", "NoSound");
                    edit.putString("GroupSoundPath", "NoSound");
                } else {
                    edit.putString("GroupSound", str);
                    edit.putString("GroupSoundPath", uri.toString());
                }
            } else if (i3 == 2) {
                if (str == null || uri == null) {
                    edit.putString("ChannelSound", "NoSound");
                    edit.putString("ChannelSoundPath", "NoSound");
                } else {
                    edit.putString("ChannelSound", str);
                    edit.putString("ChannelSoundPath", uri.toString());
                }
            } else if (i3 == 3) {
                if (str == null || uri == null) {
                    edit.putString("StoriesSound", "NoSound");
                    edit.putString("StoriesSoundPath", "NoSound");
                } else {
                    edit.putString("StoriesSound", str);
                    edit.putString("StoriesSoundPath", uri.toString());
                }
            }
            getNotificationsController().g(i3);
            edit.commit();
            getNotificationsController().b0(i3);
            zf9 L = this.a.L(i);
            if (L != null) {
                this.b.t(L, i);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        r0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        if (this.s == 3) {
            if (getNotificationsSettings().contains("EnableAllStories")) {
                this.n = Boolean.valueOf(getNotificationsSettings().getBoolean("EnableAllStories", true));
                this.r = false;
                this.h = false;
            } else {
                this.n = null;
                this.r = true;
                this.h = true;
            }
        }
        r0(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, ru7.h0);
        getNotificationCenter().n(this, ru7.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        g81 g81Var = this.b;
        if (g81Var != null) {
            g81Var.f();
        }
        getNotificationCenter().b(this, ru7.h0);
        getNotificationCenter().b(this, ru7.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            s0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void p0() {
        ArrayList arrayList;
        if (this.s == 3) {
            rx6.d0(this.currentAccount).P0(true);
            arrayList = new ArrayList(rx6.d0(this.currentAccount).j1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new fk7(this, arrayList, (byte) 26));
    }

    public final void q0(cx7 cx7Var, View view, boolean z) {
        String p = pw7.p(cx7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean k0 = k0(this.currentAccount, cx7Var.d);
        cx7Var.c = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0;
        if (cx7Var.f) {
            cx7Var.f = false;
            edit.putBoolean(j10.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(cx7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, cx7Var);
        } else if (k0) {
            edit.putBoolean(j10.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? bool == null || !bool.booleanValue() : bool != null && bool.booleanValue()) {
                g0(cx7Var, view);
                return;
            }
            edit.putBoolean(j10.i("stories_", p), !z).commit();
        }
        if (view instanceof ajc) {
            ajc ajcVar = (ajc) view;
            ajcVar.f(cx7Var, null, ajcVar.T);
        }
        getNotificationsController().c0(cx7Var.d, 0L, false);
        r0(true);
    }

    public final void r0(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        String string;
        long j;
        Boolean bool;
        this.newRow = -1;
        this.showRow = -1;
        this.importantRow = -1;
        this.messagesRow = -1;
        this.storiesRow = -1;
        this.previewRow = -1;
        this.showSenderRow = -1;
        this.soundRow = -1;
        this.addExceptionRow = -1;
        this.deleteExceptionsRow = -1;
        this.lightColorRow = -1;
        this.popupRow = -1;
        this.vibrateRow = -1;
        this.priorityRow = -1;
        ArrayList arrayList3 = this.I;
        arrayList3.clear();
        ArrayList arrayList4 = this.J;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        SharedPreferences notificationsSettings = getNotificationsSettings();
        int i = this.s;
        if (i != -1) {
            String M0 = jh6.M0(2131747502, null);
            xw7 xw7Var = new xw7(0, true);
            xw7Var.e = M0;
            arrayList4.add(xw7Var);
            if (i == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(xw7.b(101, jh6.M0(2131747497, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    arrayList4.add(xw7.b(ru7.m1, jh6.M0(2131747499, null), this.r && ((bool = this.n) == null || !bool.booleanValue())));
                }
                arrayList4.add(xw7.d(-1, jh6.M0(2131744294, null)));
            } else if (i == 4 || i == 5) {
                this.messagesRow = arrayList4.size();
                String M02 = jh6.M0(2131747498, null);
                String M03 = jh6.M0(!notificationsSettings.getBoolean("EnableReactionsMessages", true) ? 2131747504 : notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false) ? 2131747506 : 2131747505, null);
                boolean z2 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                xw7 xw7Var2 = new xw7(6, true);
                xw7Var2.c = ru7.n1;
                xw7Var2.d = R.drawable.msg_markunread;
                xw7Var2.e = M02;
                xw7Var2.f = M03;
                xw7Var2.i = z2;
                arrayList4.add(xw7Var2);
                this.storiesRow = arrayList4.size();
                String M04 = jh6.M0(2131747495, null);
                String M05 = jh6.M0(!notificationsSettings.getBoolean("EnableReactionsStories", true) ? 2131747504 : notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false) ? 2131747506 : 2131747505, null);
                boolean z3 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                xw7 xw7Var3 = new xw7(6, true);
                xw7Var3.c = ru7.o1;
                xw7Var3.d = R.drawable.msg_stories_saved;
                xw7Var3.e = M04;
                xw7Var3.f = M05;
                xw7Var3.i = z3;
                arrayList4.add(xw7Var3);
                arrayList4.add(xw7.d(-1, null));
            } else {
                int i2 = i == 1 ? 2131747496 : i == 0 ? 2131747500 : 2131747501;
                this.showRow = arrayList4.size();
                arrayList4.add(xw7.b(100, jh6.M0(i2, null), getNotificationsController().v(i)));
                arrayList4.add(xw7.d(-1, null));
            }
            String M06 = jh6.M0(2131745639, null);
            xw7 xw7Var4 = new xw7(0, true);
            xw7Var4.e = M06;
            arrayList4.add(xw7Var4);
            arrayList4.size();
            if (i == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(xw7.b(0, jh6.M0(2131747591, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
            } else if (i == 4 || i == 5) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(xw7.b(0, jh6.M0(2131747591, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            } else {
                boolean z4 = i != 0 ? i != 1 ? i != 2 ? false : notificationsSettings.getBoolean("EnablePreviewChannel", true) : notificationsSettings.getBoolean("EnablePreviewAll", true) : notificationsSettings.getBoolean("EnablePreviewGroup", true);
                this.previewRow = arrayList4.size();
                arrayList4.add(xw7.b(0, jh6.M0(2131748264, null), z4));
            }
            this.soundRow = arrayList4.size();
            String M07 = jh6.M0(2131744933, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M08 = jh6.M0(2131744930, "SoundDefault");
            arrayList = arrayList3;
            if (i == 0) {
                string = notificationsSettings2.getString("GroupSound", M08);
                j = notificationsSettings2.getLong("GroupSoundDocId", 0L);
            } else if (i == 1) {
                string = notificationsSettings2.getString("GlobalSound", M08);
                j = notificationsSettings2.getLong("GlobalSoundDocId", 0L);
            } else if (i == 3) {
                string = notificationsSettings2.getString("StoriesSound", M08);
                j = notificationsSettings2.getLong("StoriesSoundDocId", 0L);
            } else if (i == 4 || i == 5) {
                string = notificationsSettings2.getString("ReactionSound", M08);
                j = notificationsSettings2.getLong("ReactionSoundDocId", 0L);
            } else {
                string = notificationsSettings2.getString("ChannelSound", M08);
                j = notificationsSettings2.getLong("ChannelDocId", 0L);
            }
            long j2 = j;
            if (j2 != 0) {
                TLRPC.Document c = getMediaDataController().A0.c(j2);
                string = c == null ? jh6.M0(2131751638, "CustomSound") : hx7.h0(c, gf4.C(c));
            } else if (string.equals("NoSound")) {
                string = jh6.M0(2131747813, "NoSound");
            } else if (string.equals("Default")) {
                string = jh6.M0(2131744930, "SoundDefault");
            }
            arrayList4.add(xw7.c(3, M07, string));
            if (this.H) {
                this.lightColorRow = arrayList4.size();
                String M09 = jh6.M0(2131748716, "LedColor");
                int h0 = h0();
                xw7 xw7Var5 = new xw7(3, true);
                xw7Var5.e = M09;
                xw7Var5.h = h0;
                arrayList4.add(xw7Var5);
                int i3 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? notificationsSettings.getInt("vibrate_react", 0) : 0 : notificationsSettings.getInt("vibrate_stories", 0) : notificationsSettings.getInt("vibrate_channel", 0) : notificationsSettings.getInt("vibrate_messages", 0) : notificationsSettings.getInt("vibrate_group", 0);
                this.vibrateRow = arrayList4.size();
                String M010 = jh6.M0(2131743188, "Vibrate");
                int[] iArr = this.E;
                arrayList4.add(xw7.c(1, M010, jh6.M0(iArr[Utilities.j(i3, iArr.length - 1, 0)], null)));
                if (i == 1 || i == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(xw7.c(2, jh6.M0(2131746756, "PopupNotification"), i0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(xw7.c(4, jh6.M0(2131747564, "NotificationsImportance"), j0()));
                String M011 = jh6.M0(2131747503, null);
                xw7 xw7Var6 = new xw7(8, true);
                xw7Var6.e = M011;
                xw7Var6.d = 0;
                arrayList4.add(xw7Var6);
            } else {
                String M012 = jh6.M0(2131747494, null);
                xw7 xw7Var7 = new xw7(8, true);
                xw7Var7.e = M012;
                xw7Var7.d = 1;
                arrayList4.add(xw7Var7);
            }
            arrayList4.size();
            arrayList4.add(xw7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i != 4 && i != 5) {
            if (i != -1) {
                this.addExceptionRow = arrayList4.size();
                String M013 = jh6.M0(2131747581, "NotificationsAddAnException");
                xw7 xw7Var8 = new xw7(7, true);
                xw7Var8.c = 6;
                xw7Var8.d = R.drawable.msg_contact_add;
                xw7Var8.e = M013;
                arrayList4.add(xw7Var8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i4 = 0; i4 < this.w.size(); i4++) {
                    cx7 cx7Var = (cx7) this.w.get(i4);
                    xw7 xw7Var9 = new xw7(2, true);
                    xw7Var9.g = cx7Var;
                    arrayList4.add(xw7Var9);
                }
            }
            if (this.x != null) {
                for (int i5 = 0; i5 < this.x.size(); i5++) {
                    cx7 cx7Var2 = (cx7) this.x.get(i5);
                    xw7 xw7Var10 = new xw7(2, true);
                    xw7Var10.g = cx7Var2;
                    arrayList4.add(xw7Var10);
                }
            }
            arrayList4.size();
            if (i != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(xw7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M014 = jh6.M0(2131747573, "NotificationsDeleteAllException");
                xw7 xw7Var11 = new xw7(7, true);
                xw7Var11.c = 7;
                xw7Var11.d = 0;
                xw7Var11.e = M014;
                arrayList4.add(xw7Var11);
            }
        }
        g81 g81Var = this.b;
        if (g81Var != null) {
            if (z) {
                g81Var.E(arrayList, arrayList4);
            } else {
                g81Var.f();
            }
        }
    }

    public final void s0() {
        int hiddenChildCount;
        View X;
        try {
            if (this.a != null) {
                int x0 = jwb.x0(null, jwb.y6, false);
                int x02 = jwb.x0(null, jwb.Xl, false);
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        ye9 ye9Var = this.a;
                        hiddenChildCount = i == 1 ? ye9Var.getHiddenChildCount() : i == 2 ? ye9Var.getCachedChildCount() : ye9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            X = this.a.getChildAt(i2);
                        } else {
                            ye9 ye9Var2 = this.a;
                            X = i == 1 ? ye9Var2.X(i2) : i == 2 ? ye9Var2.Q(i2) : ye9Var2.P(i2);
                        }
                        if (X instanceof ajc) {
                            ajc ajcVar = (ajc) X;
                            ajcVar.b0 = true;
                            ajcVar.R = x0;
                            ajcVar.S = x02;
                            if (i != 0) {
                                ((ajc) X).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
