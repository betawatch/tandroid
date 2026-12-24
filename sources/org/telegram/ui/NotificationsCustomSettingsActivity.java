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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements tw7 {
    public final int[] E;
    public final int[] F;
    public final int[] G;
    public boolean H;
    public final ArrayList I;
    public final ArrayList J;
    public bi9 a;
    public int addExceptionRow;
    public g81 b;
    public a64 c;
    public fz7 d;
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
        this.E = new int[]{2131743090, 2131744950, 2131743089, 2131748392, 2131747414};
        this.F = new int[]{2131747774, 2131747411, 2131747412, 2131754251};
        this.G = new int[]{2131747476, 2131747472, 2131747472, 2131747474, 2131747475, 2131747474};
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
                iz7 iz7Var = (iz7) this.x.get(i2);
                this.y.put(Long.valueOf(iz7Var.d), iz7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                iz7 iz7Var2 = (iz7) this.w.get(i3);
                this.y.put(Long.valueOf(iz7Var2.d), iz7Var2);
            }
        }
        if (z) {
            p0();
        }
    }

    public static boolean d0(int i, long j) {
        SharedPreferences sharedPreferences = pk7.u1(i).Z3;
        StringBuilder sb = new StringBuilder("stories_");
        sb.append(j);
        return sharedPreferences.contains(sb.toString()) ? j47.v("stories_", j, sharedPreferences, true) : sharedPreferences.contains("EnableAllStories") ? sharedPreferences.getBoolean("EnableAllStories", true) : j0(i, j);
    }

    public static boolean j0(int i, long j) {
        ArrayList arrayList = new ArrayList(uz6.e0(i).j1);
        Collections.sort(arrayList, Comparator$-CC.comparingDouble(new zy7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (qi3.n(((TLRPC.TL_topPeer) arrayList.get(i3)).peer) == j) {
                i2 = i3;
            }
        }
        return i2 >= 0 && i2 >= arrayList.size() + (-5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.C6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.Z6));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.g6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        dxa dxaVar = this.simpleActionBar;
        if (this.s == -1) {
            dxaVar.setTitle(wi6.M0(2131747505, "NotificationsExceptions"));
        } else {
            dxaVar.setTitle(wi6.M0(2131747517, "Notifications"));
        }
        byte b2 = 12;
        this.simpleActionBar.setActionBarMenuOnItemClick(new bz5(this, b2));
        ArrayList arrayList = this.x;
        byte b3 = 18;
        if (arrayList != null && !arrayList.isEmpty()) {
            kxa a = this.simpleActionBar.D().a(0, R.drawable.outline_header_search);
            a.N();
            a.E0 = new y20(this, b3);
            a.setSearchFieldHint(wi6.M0(2131745426, "Search"));
        }
        this.d = new fz7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        a64 a64Var = new a64(context, null);
        this.c = a64Var;
        a64Var.setTextSize(18);
        this.c.setText(wi6.M0(2131747808, "NoExceptions"));
        this.c.c();
        bi9 bi9Var = new bi9(context, null);
        this.a = bi9Var;
        bi9Var.z1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new cc6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, n6f.c(-1.0f, -1));
        frameLayout.addView(this.c, n6f.c(-1.0f, -1));
        bi9 bi9Var2 = this.a;
        g81 g81Var = new g81(this, context, b);
        this.b = g81Var;
        bi9Var2.setAdapter(g81Var);
        this.a.setOnItemClickListener(new yo6(this, context, b2));
        bz7 bz7Var = new bz7(this);
        bz7Var.c = (short) 150;
        bz7Var.e = (short) 350;
        bz7Var.f = (short) 0;
        bz7Var.g = (short) 0;
        bz7Var.d = (short) 0;
        bz7Var.C = false;
        bz7Var.i = new OvershootInterpolator(1.1f);
        bz7Var.o = a73.h;
        bz7Var.m = false;
        this.a.setItemAnimator(bz7Var);
        this.a.setOnScrollListener(new eq7(this, (byte) 2));
        return this.fragmentView;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != xw7.h0) {
            if (i == xw7.U0) {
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
    public final void e0() {
        boolean v;
        dz7 dz7Var;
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
                lh9 lh9Var = (lh9) this.a.W(childAt);
                this.a.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    ArrayList arrayList3 = this.J;
                    if (U < arrayList3.size()) {
                        dz7Var = (dz7) arrayList3.get(U);
                        boolean z = (dz7Var == null && ((i2 = dz7Var.c) == 102 || i2 == 101 || i2 == 100)) ? true : v;
                        i = lh9Var.f;
                        View view = lh9Var.a;
                        if (i != 0) {
                            ((jm5) view).a(arrayList2, z);
                        } else if (i == 1) {
                            ((kxb) view).e(arrayList2, z);
                        } else if (i == 3) {
                            ((mxb) view).a(arrayList2, z);
                        } else if (i == 5) {
                            ((fzb) view).a(arrayList2, z);
                        }
                    }
                }
                dz7Var = null;
                if (dz7Var == null) {
                }
                i = lh9Var.f;
                View view2 = lh9Var.a;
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
            this.e.addListener(new xx4((Object) this, (byte) 28));
            this.e.setDuration(150L);
            this.e.start();
        }
    }

    public final void f0(iz7 iz7Var, View view) {
        String p = vy7.p(iz7Var.d, 0L, false);
        getNotificationsSettings().edit().remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(iz7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(iz7Var);
        }
        if (j0(this.currentAccount, iz7Var.d)) {
            iz7Var.f = true;
            iz7Var.c = 0;
            this.w.add(iz7Var);
        }
        if (view instanceof wnc) {
            wnc wncVar = (wnc) view;
            wncVar.f(iz7Var, null, wncVar.T);
        }
        getNotificationsController().c0(iz7Var.d, 0L, false);
        r0(true);
    }

    public final int g0() {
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
            if (mxb.f[i3] == i) {
                return mxb.e[i3];
            }
        }
        return i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ec2 ec2Var = new ec2(this, (byte) 5);
        arrayList.add(new t1c(this.a, 16, new Class[]{jm5.class, kxb.class, mxb.class, fzb.class, wnc.class, iy7.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        int i = p0c.G6;
        arrayList.add(new t1c(this.a, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i));
        int i2 = p0c.H6;
        arrayList.add(new t1c(this.a, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.a, 0, new Class[]{wnc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ec2Var, p0c.h6));
        arrayList.add(new t1c(this.a, 0, new Class[]{iy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.a, 0, new Class[]{iy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.a, 262144, new Class[]{gxb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.o6));
        arrayList.add(new t1c(this.a, 262144, new Class[]{gxb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.j7));
        arrayList.add(new t1c(this.a, 262144, new Class[]{gxb.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.p6));
        return arrayList;
    }

    public final String h0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? 0 : getNotificationsSettings().getInt("popupChannel", 0) : getNotificationsSettings().getInt("popupAll", 0) : getNotificationsSettings().getInt("popupGroup", 0);
        int[] iArr = this.F;
        return wi6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
    }

    public final String i0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? getNotificationsSettings().getInt("priority_react", 1) : 1 : getNotificationsSettings().getInt("priority_stories", 1) : getNotificationsSettings().getInt("priority_channel", 1) : getNotificationsSettings().getInt("priority_messages", 1) : getNotificationsSettings().getInt("priority_group", 1);
        int[] iArr = this.G;
        return wi6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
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
    public final void k0(Context context, View view, int i, float f, float f2) {
        dz7 dz7Var;
        int i2;
        gi9 adapter;
        fz7 fz7Var;
        iz7 iz7Var;
        ArrayList arrayList;
        boolean z;
        iz7 iz7Var2;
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
        iz7 iz7Var3;
        boolean z8;
        iz7 iz7Var4;
        if (getParentActivity() == null) {
            return;
        }
        if (this.a.getAdapter() == this.b && i >= 0) {
            ArrayList arrayList4 = this.J;
            if (i < arrayList4.size()) {
                dz7Var = (dz7) arrayList4.get(i);
                boolean z9 = true;
                if (dz7Var == null && dz7Var.a == 8) {
                    this.H = !this.H;
                    r0(true);
                    return;
                }
                byte b = 3;
                i2 = this.s;
                if (i2 != 3 && dz7Var != null && (iz7Var4 = dz7Var.g) != null) {
                    g16 K = g16.K(this, view);
                    K.i = (byte) 3;
                    K.m(R.drawable.msg_mute, new wy7(this, iz7Var4, view, i, (byte) 5), wi6.M0(2131747457, null), iz7Var4.c <= 0 || iz7Var4.f, false);
                    K.m(R.drawable.msg_unmute, new wy7(this, iz7Var4, view, i, (byte) 0), wi6.M0(2131747454, null), iz7Var4.c > 0 || iz7Var4.f, false);
                    K.m(R.drawable.msg_delete, new wy7(this, iz7Var4, view, i, (byte) 1), wi6.M0(2131751498, "DeleteException"), !iz7Var4.f, true);
                    K.Z(this.a.c1(view, false));
                    K.c0();
                    return;
                }
                HashMap hashMap = this.y;
                if (i2 == 3) {
                    gi9 adapter2 = this.a.getAdapter();
                    fz7 fz7Var2 = this.d;
                    if (adapter2 == fz7Var2) {
                        Object E = fz7Var2.E(i);
                        if (E instanceof iz7) {
                            iz7Var3 = (iz7) E;
                        } else {
                            boolean z10 = E instanceof TLRPC.User;
                            long j = z10 ? ((TLRPC.User) E).id : -((TLRPC.Chat) E).id;
                            if (!hashMap.containsKey(Long.valueOf(j))) {
                                iz7 iz7Var5 = new iz7();
                                iz7Var5.e = true;
                                iz7Var5.d = j;
                                if (z10) {
                                    iz7Var5.d = ((TLRPC.User) E).id;
                                } else {
                                    iz7Var5.d = -((TLRPC.Chat) E).id;
                                }
                                iz7Var3 = iz7Var5;
                                z8 = true;
                                if (iz7Var3 == null) {
                                    g16 K2 = g16.K(this, view);
                                    K2.i = (byte) 3;
                                    iz7 iz7Var6 = iz7Var3;
                                    K2.m(R.drawable.msg_mute, new wy7(this, iz7Var6, view, z8, (byte) 2), wi6.M0(2131747457, null), iz7Var3.c <= 0 || iz7Var3.f, false);
                                    K2.m(R.drawable.msg_unmute, new wy7(this, iz7Var6, view, z8, (byte) 3), wi6.M0(2131747454, null), iz7Var6.c > 0 || iz7Var6.f, false);
                                    K2.m(R.drawable.msg_delete, new wy7(this, iz7Var6, view, i, (byte) 4), wi6.M0(2131751498, "DeleteException"), (z8 || iz7Var6.f) ? false : true, true);
                                    K2.Z(this.a.c1(view, false));
                                    K2.c0();
                                    return;
                                }
                                return;
                            }
                            iz7Var3 = (iz7) hashMap.get(Long.valueOf(j));
                        }
                        z8 = false;
                        if (iz7Var3 == null) {
                        }
                    }
                }
                if (this.a.getAdapter() != this.d) {
                    if (dz7Var == null) {
                        return;
                    }
                    if (dz7Var.g == null) {
                        int i4 = dz7Var.c;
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
                            om3 om3Var = new om3(bundle);
                            om3Var.E2 = new xy7(this);
                            presentFragment(om3Var);
                            return;
                        }
                        if (i4 == 7) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                            String M0 = wi6.M0(2131747506, "NotificationsDeleteAllExceptionTitle");
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            deVar.U = wi6.M0(2131747507, "NotificationsDeleteAllExceptionAlert");
                            alertDialog$Builder.j(wi6.M0(2131751554, "Delete"), new xy7(this));
                            alertDialog$Builder.g(wi6.M0(2131752564, "Cancel"), null);
                            showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                r1c.X(textView, p0c.k7, null);
                                return;
                            }
                            return;
                        }
                        if (i4 == 100 || i4 == 101) {
                            boolean z11 = false;
                            boolean v = getNotificationsController().v(i2);
                            this.a.N(i);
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
                                e0();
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
                            final jg1 jg1Var = new jg1(this, b);
                            Pattern pattern = dk.a;
                            if (getParentActivity() != null) {
                                boolean x = vy7.n(i6).x(0L, null, false, false);
                                String[] strArr = {wi6.M0(2131747450, null), wi6.a0("MuteFor", null, 2131747974, wi6.G(1, "Hours", new Object[0])), wi6.a0("MuteFor", null, 2131747974, wi6.G(2, "Days", new Object[0])), null, wi6.M0(2131747451, null)};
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
                                            r1c.X(textView2, p0c.k7, null);
                                            arrayList2 = arrayList5;
                                            r1c.x(textView2, drawable2, p0c.j7, null, PorterDuff.Mode.MULTIPLY);
                                        } else {
                                            arrayList2 = arrayList5;
                                            z4 = z11;
                                            drawable = null;
                                            r1c.X(textView2, p0c.d5, null);
                                            r1c.x(textView2, drawable2, p0c.D5, null, PorterDuff.Mode.MULTIPLY);
                                        }
                                        vu8.x(textView2, 1, 16.0f, 1, 1);
                                        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable2, drawable, drawable, drawable);
                                        textView2.setTag(Integer.valueOf(i7));
                                        textView2.setBackgroundDrawable(p0c.L0(z4));
                                        int M = bm.M(24.0f);
                                        int M2 = bm.M(24.0f);
                                        int i8 = z4 ? 1 : 0;
                                        textView2.setPadding(M, i8, M2, i8);
                                        textView2.setSingleLine(true);
                                        textView2.setGravity(19);
                                        textView2.setCompoundDrawablePadding(bm.M(26.0f));
                                        textView2.setText(strArr[i7]);
                                        linearLayout.addView(textView2, n6f.r(-1, 48, 51));
                                        final ArrayList arrayList7 = arrayList6;
                                        final boolean z16 = x;
                                        arrayList3 = arrayList2;
                                        View.OnClickListener onClickListener = new View.OnClickListener(i6, z16, i5, this, arrayList3, arrayList7, jg1Var, alertDialog$Builder2) { // from class: eg
                                            public final /* synthetic */ int a;
                                            public final /* synthetic */ int b;
                                            public final /* synthetic */ NotificationsCustomSettingsActivity c;
                                            public final /* synthetic */ ArrayList d;
                                            public final /* synthetic */ ArrayList e;
                                            public final /* synthetic */ jg1 f;
                                            public final /* synthetic */ AlertDialog$Builder h;

                                            {
                                                this.b = i5;
                                                this.c = this;
                                                this.d = arrayList3;
                                                this.e = arrayList7;
                                                this.f = jg1Var;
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
                                                    vy7.n(i10).U(i11, 0);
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
                                                        vy7.n(i10).H(0L, i9, 0L);
                                                        vy7.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                    }
                                                    i9 = currentTime;
                                                    vy7.n(i10).H(0L, i9, 0L);
                                                    vy7.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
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
                                                if (i12 < 0 || !j41.a(notificationsCustomSettingsActivity)) {
                                                    return;
                                                }
                                                j41.z(notificationsCustomSettingsActivity, i12, 0, null).j();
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
                                String M02 = wi6.M0(2131747517, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M02;
                                alertDialog$Builder2.n(linearLayout);
                                showDialog(deVar2);
                                return;
                            }
                            return;
                        }
                        if (i4 == 3) {
                            if (view.isEnabled()) {
                                try {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, i2);
                                    presentFragment(new nz7(bundle2, getResourceProvider()));
                                    return;
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        }
                        if (dz7Var.a == 3) {
                            if (view.isEnabled()) {
                                showDialog(dk.t(getParentActivity(), 0L, 0L, this.s, new yy7(this, view, i, (byte) 0), null));
                                return;
                            }
                            return;
                        }
                        float f3 = 4.0f;
                        if (i4 == 2) {
                            if (view.isEnabled()) {
                                Activity parentActivity = getParentActivity();
                                yy7 yy7Var = new yy7(this, view, i, (byte) 1);
                                Pattern pattern2 = dk.a;
                                SharedPreferences sharedPreferences = pk7.u1(znc.t0).Z3;
                                int[] iArr2 = new int[1];
                                if (i2 == 1) {
                                    iArr2[0] = sharedPreferences.getInt("popupAll", 0);
                                } else if (i2 == 0) {
                                    iArr2[0] = sharedPreferences.getInt("popupGroup", 0);
                                } else {
                                    iArr2[0] = sharedPreferences.getInt("popupChannel", 0);
                                }
                                String[] strArr2 = {wi6.M0(2131747774, null), wi6.M0(2131747411, null), wi6.M0(2131747412, null), wi6.M0(2131754251, null)};
                                LinearLayout k = xu2.k(parentActivity, 1);
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(parentActivity);
                                int i9 = 0;
                                for (int i10 = 4; i9 < i10; i10 = 4) {
                                    kd9 kd9Var = new kd9(parentActivity, null);
                                    kd9Var.setTag(Integer.valueOf(i9));
                                    float f4 = f3;
                                    kd9Var.setPadding(bm.M(f3), 0, bm.M(f4), 0);
                                    dk.a(kd9Var, p0c.a7, p0c.y5, null);
                                    kd9Var.b(strArr2[i9], iArr2[0] == i9);
                                    k.addView(kd9Var);
                                    kd9Var.setOnClickListener(new dg((Object) iArr2, i2, (Object) alertDialog$Builder3, (Object) yy7Var, (byte) 0));
                                    i9++;
                                    f3 = f4;
                                }
                                String M03 = wi6.M0(2131746690, null);
                                de deVar3 = alertDialog$Builder3.a;
                                deVar3.S = M03;
                                alertDialog$Builder3.n(k);
                                alertDialog$Builder3.j(wi6.M0(2131752564, null), null);
                                showDialog(deVar3);
                                return;
                            }
                            return;
                        }
                        if (i4 == 1) {
                            if (view.isEnabled()) {
                                String str = i2 == 1 ? "vibrate_messages" : i2 == 0 ? "vibrate_group" : i2 == 3 ? "vibrate_stories" : (i2 == 4 || i2 == 5) ? "vibrate_react" : "vibrate_channel";
                                showDialog(dk.V(getParentActivity(), 0L, 0L, str, new cb6((Object) this, (Object) view, (Object) str, i, (byte) 14), null));
                                return;
                            }
                            return;
                        }
                        if (i4 == 4) {
                            if (view.isEnabled()) {
                                showDialog(dk.F(getParentActivity(), 0L, 0L, this.s, new yy7(this, view, i, (byte) 2), null));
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
                                    dz7Var.i = true;
                                    z7 = true;
                                } else {
                                    edit2.putBoolean("EnableAllStories", false);
                                    this.n = Boolean.FALSE;
                                    this.r = false;
                                    dz7Var.i = false;
                                    z7 = false;
                                }
                                if (view instanceof kxb) {
                                    ((kxb) view).setChecked(z7);
                                }
                                edit2.commit();
                                boolean z17 = this.r;
                                boolean z18 = this.h;
                                if (z17 != z18 && this.a != null && this.b != null) {
                                    this.h = !z18;
                                    r0(true);
                                }
                                getNotificationsController().b0(i2);
                                e0();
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
                                if (view instanceof kxb) {
                                    ((kxb) view).setChecked(!z6);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i4 == 103 || i4 == 104) {
                            Object[] objArr = !wi6.a0 ? f <= ((float) (view.getMeasuredWidth() - bm.M(76.0f))) : f >= ((float) bm.M(76.0f));
                            SharedPreferences notificationsSettings3 = getNotificationsSettings();
                            int i11 = dz7Var.c;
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
                            LinearLayout i12 = nu9.i(context, 1);
                            boolean[] zArr = {notificationsSettings3.getBoolean(str3, false)};
                            kd9[] kd9VarArr = new kd9[2];
                            int i13 = 0;
                            while (i13 < 2) {
                                kd9 kd9Var2 = new kd9(context, getResourceProvider());
                                kd9VarArr[i13] = kd9Var2;
                                kd9Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                                kd9VarArr[i13].a(p0c.v0(null, p0c.a7, false), p0c.v0(null, p0c.y5, false));
                                kd9VarArr[i13].b(wi6.M0(i13 == 0 ? 2131747442 : 2131747443, null), i13 == 0 ? !zArr[0] ? z9 : false : zArr[0]);
                                kd9 kd9Var3 = kd9VarArr[i13];
                                int i14 = p0c.c6;
                                r1c.R(kd9Var3, p0c.d0(p0c.v0(null, i14, false), 2, -1), null, r1c.M(i14), null);
                                i12.addView(kd9VarArr[i13]);
                                kd9VarArr[i13].setOnClickListener(new ue((Object) zArr, i13, (Object) kd9VarArr, (byte) 10));
                                i13++;
                                z9 = z9;
                            }
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                            String M04 = wi6.M0(2131747444, null);
                            de deVar4 = alertDialog$Builder4.a;
                            deVar4.S = M04;
                            alertDialog$Builder4.n(i12);
                            alertDialog$Builder4.g(wi6.M0(2131752564, null), null);
                            alertDialog$Builder4.j(wi6.M0(2131745536, null), new mu((Object) this, (Object) notificationsSettings3, (Object) zArr, str3, (byte) 16));
                            showDialog(deVar4);
                            return;
                        }
                        return;
                    }
                }
                adapter = this.a.getAdapter();
                fz7Var = this.d;
                if (adapter != fz7Var) {
                    Object E2 = fz7Var.E(i);
                    if (E2 instanceof iz7) {
                        arrayList = this.d.d;
                        iz7Var = (iz7) E2;
                        z3 = false;
                    } else {
                        boolean z19 = E2 instanceof TLRPC.User;
                        long j2 = z19 ? ((TLRPC.User) E2).id : -((TLRPC.Chat) E2).id;
                        if (hashMap.containsKey(Long.valueOf(j2))) {
                            iz7Var = (iz7) hashMap.get(Long.valueOf(j2));
                            z2 = false;
                        } else {
                            iz7 iz7Var7 = new iz7();
                            iz7Var7.d = j2;
                            if (z19) {
                                iz7Var7.d = ((TLRPC.User) E2).id;
                            } else {
                                iz7Var7.d = -((TLRPC.Chat) E2).id;
                            }
                            iz7Var = iz7Var7;
                            z2 = true;
                        }
                        arrayList = this.x;
                        z3 = z2;
                    }
                    z = z3;
                } else {
                    iz7Var = dz7Var.g;
                    if (iz7Var.f) {
                        return;
                    }
                    arrayList = this.x;
                    z = false;
                }
                iz7Var2 = iz7Var;
                ArrayList arrayList9 = arrayList;
                if (iz7Var2 != null) {
                    return;
                }
                long j3 = iz7Var2.d;
                se2 se2Var = new se2(context, this.currentAccount, null, true, new az7(this, j3, vy7.n(this.currentAccount).x(j3, null, false, false), iz7Var2, z, i, arrayList9), getResourceProvider());
                se2Var.e(j3, 0L, null);
                se2Var.d(this, view, f, f2, false);
                return;
            }
        }
        dz7Var = null;
        boolean z92 = true;
        if (dz7Var == null) {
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
        fz7Var = this.d;
        if (adapter != fz7Var) {
        }
        iz7Var2 = iz7Var;
        ArrayList arrayList92 = arrayList;
        if (iz7Var2 != null) {
        }
    }

    public final void l0(iz7 iz7Var, View view) {
        this.simpleActionBar.w(true);
        q0(iz7Var, view, true);
    }

    public final void m0(iz7 iz7Var, View view) {
        this.simpleActionBar.w(true);
        q0(iz7Var, view, false);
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
    public final void n0(ArrayList arrayList) {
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
                    iz7 iz7Var = new iz7();
                    iz7Var.d = longValue2;
                    arrayList10 = arrayList21;
                    ArrayList arrayList24 = arrayList12;
                    iz7Var.b = j47.v("custom_", longValue2, notificationsSettings, false);
                    int intValue = ((Integer) next.getValue()).intValue();
                    iz7Var.c = intValue;
                    if (intValue != 0) {
                        Integer num = (Integer) all.get("notifyuntil_" + replace);
                        if (num != null) {
                            iz7Var.a = num.intValue();
                        }
                    }
                    if (qi3.B(longValue2)) {
                        int i5 = (int) (4294967295L & longValue2);
                        TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf(i5));
                        if (a1 == null) {
                            arrayList18.add(Integer.valueOf(i5));
                            longSparseArray.put(longValue2, iz7Var);
                        } else {
                            TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(a1.user_id));
                            if (Z1 == null) {
                                arrayList16.add(Long.valueOf(a1.user_id));
                                longSparseArray.put(a1.user_id, iz7Var);
                            } else if (Z1.deleted) {
                                it = it2;
                                arrayList20 = arrayList22;
                                arrayList19 = arrayList9;
                                arrayList14 = arrayList8;
                                arrayList13 = arrayList7;
                                arrayList21 = arrayList10;
                                arrayList12 = arrayList24;
                            }
                        }
                        arrayList11.add(iz7Var);
                        arrayList12 = arrayList24;
                    } else if (qi3.D(longValue2)) {
                        TLRPC.User Z12 = getMessagesController().Z1(A2);
                        if (Z12 == null) {
                            arrayList16.add(A2);
                            longSparseArray.put(longValue2, iz7Var);
                        } else if (Z12.deleted) {
                            it = it2;
                            arrayList20 = arrayList22;
                            arrayList19 = arrayList9;
                            arrayList14 = arrayList8;
                            arrayList13 = arrayList7;
                            arrayList21 = arrayList10;
                            arrayList12 = arrayList24;
                        }
                        arrayList11.add(iz7Var);
                        arrayList12 = arrayList24;
                    } else {
                        long j2 = -longValue2;
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
                        if (M0 == null) {
                            arrayList17.add(Long.valueOf(j2));
                            longSparseArray.put(longValue2, iz7Var);
                        } else if (!M0.left && !M0.kicked && M0.migrated_to == null) {
                            if (!bf2.T(M0) || M0.megagroup) {
                                arrayList12 = arrayList24;
                                arrayList12.add(iz7Var);
                            } else {
                                arrayList15.add(iz7Var);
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
                    iz7 iz7Var2 = new iz7();
                    iz7Var2.d = longValue;
                    iz7Var2.e = true;
                    iz7Var2.c = ((Boolean) next2.getValue()).booleanValue() ? 0 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (qi3.D(longValue)) {
                        TLRPC.User Z13 = getMessagesController().Z1(A);
                        if (Z13 == null) {
                            arrayList16.add(A);
                            longSparseArray.put(longValue, iz7Var2);
                        } else if (!Z13.deleted) {
                        }
                        arrayList6 = arrayList25;
                        arrayList6.add(iz7Var2);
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
            Collections.sort(arrayList, Comparator$-CC.comparingDouble(new zy7((byte) 0)));
            int max = Math.max(0, arrayList.size() - 6);
            while (max < arrayList.size()) {
                long n = qi3.n(((TLRPC.TL_topPeer) arrayList.get(max)).peer);
                if (!hashSet.contains(Long.valueOf(n))) {
                    iz7 iz7Var3 = new iz7();
                    iz7Var3.d = n;
                    iz7Var3.e = z;
                    iz7Var3.c = 0;
                    iz7Var3.f = z;
                    if (qi3.D(n)) {
                        TLRPC.User Z14 = getMessagesController().Z1(Long.valueOf(n));
                        if (Z14 == null) {
                            arrayList16.add(Long.valueOf(n));
                            longSparseArray.put(n, iz7Var3);
                        }
                        arrayList5 = arrayList26;
                        arrayList5.add(0, iz7Var3);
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
                            zf4.g(e, z2);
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
                            bm.g3(new la5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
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
                        zf4.g(e, z2);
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
                        bm.g3(new la5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                    try {
                        getMessagesStorage().m0(arrayList16, arrayList3, false);
                    } catch (Exception e5) {
                        e = e5;
                        arrayList2 = arrayList28;
                        z2 = true;
                        zf4.g(e, z2);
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
                        bm.g3(new la5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
                if (arrayList17.isEmpty()) {
                    arrayList2 = arrayList28;
                } else {
                    en7 messagesStorage = getMessagesStorage();
                    String join = TextUtils.join(",", arrayList17);
                    arrayList2 = arrayList28;
                    try {
                        messagesStorage.R(join, arrayList2);
                    } catch (Exception e6) {
                        e = e6;
                        z2 = true;
                        zf4.g(e, z2);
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
                        bm.g3(new la5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
            } catch (Exception e7) {
                e = e7;
                arrayList2 = arrayList28;
                arrayList3 = arrayList27;
                i = 0;
                z2 = true;
                zf4.g(e, z2);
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
                bm.g3(new la5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
            }
            size = arrayList2.size();
            for (i2 = i; i2 < size; i2++) {
                TLRPC.Chat chat = (TLRPC.Chat) arrayList2.get(i2);
                if (!chat.left && !chat.kicked && chat.migrated_to == null) {
                    iz7 iz7Var4 = (iz7) longSparseArray.get(-chat.id);
                    longSparseArray.remove(-chat.id);
                    if (iz7Var4 != null) {
                        if (!bf2.T(chat) || chat.megagroup) {
                            arrayList12.add(iz7Var4);
                        } else {
                            arrayList15.add(iz7Var4);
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
                longSparseArray.remove(qi3.E(((TLRPC.EncryptedChat) arrayList4.get(i4)).id));
            }
            size4 = longSparseArray.size();
            while (i < size4) {
                if (qi3.y(longSparseArray.keyAt(i))) {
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
        bm.g3(new la5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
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
                str = uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? wi6.M0(2131744835, "SoundDefault") : ringtone.getTitle(getParentActivity());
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
            cj9 N = this.a.N(i);
            if (N != null) {
                this.b.t(N, i);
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
        getNotificationCenter().n(this, xw7.h0);
        getNotificationCenter().n(this, xw7.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        g81 g81Var = this.b;
        if (g81Var != null) {
            g81Var.f();
        }
        getNotificationCenter().b(this, xw7.h0);
        getNotificationCenter().b(this, xw7.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            s0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void p0() {
        ArrayList arrayList;
        if (this.s == 3) {
            uz6.e0(this.currentAccount).Q0(true);
            arrayList = new ArrayList(uz6.e0(this.currentAccount).j1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new im7(this, arrayList, (byte) 29));
    }

    public final void q0(iz7 iz7Var, View view, boolean z) {
        String p = vy7.p(iz7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean j0 = j0(this.currentAccount, iz7Var.d);
        iz7Var.c = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0;
        if (iz7Var.f) {
            iz7Var.f = false;
            edit.putBoolean(o40.j("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(iz7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, iz7Var);
        } else if (j0) {
            edit.putBoolean(o40.j("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? bool == null || !bool.booleanValue() : bool != null && bool.booleanValue()) {
                f0(iz7Var, view);
                return;
            }
            edit.putBoolean(o40.j("stories_", p), !z).commit();
        }
        if (view instanceof wnc) {
            wnc wncVar = (wnc) view;
            wncVar.f(iz7Var, null, wncVar.T);
        }
        getNotificationsController().c0(iz7Var.d, 0L, false);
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
            String M0 = wi6.M0(2131747437, null);
            dz7 dz7Var = new dz7(0, true);
            dz7Var.e = M0;
            arrayList4.add(dz7Var);
            if (i == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(dz7.b(101, wi6.M0(2131747432, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    arrayList4.add(dz7.b(xw7.m1, wi6.M0(2131747434, null), this.r && ((bool = this.n) == null || !bool.booleanValue())));
                }
                arrayList4.add(dz7.d(-1, wi6.M0(2131744199, null)));
            } else if (i == 4 || i == 5) {
                this.messagesRow = arrayList4.size();
                String M02 = wi6.M0(2131747433, null);
                String M03 = wi6.M0(!notificationsSettings.getBoolean("EnableReactionsMessages", true) ? 2131747439 : notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false) ? 2131747441 : 2131747440, null);
                boolean z2 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                dz7 dz7Var2 = new dz7(6, true);
                dz7Var2.c = xw7.n1;
                dz7Var2.d = R.drawable.msg_markunread;
                dz7Var2.e = M02;
                dz7Var2.f = M03;
                dz7Var2.i = z2;
                arrayList4.add(dz7Var2);
                this.storiesRow = arrayList4.size();
                String M04 = wi6.M0(2131747430, null);
                String M05 = wi6.M0(!notificationsSettings.getBoolean("EnableReactionsStories", true) ? 2131747439 : notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false) ? 2131747441 : 2131747440, null);
                boolean z3 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                dz7 dz7Var3 = new dz7(6, true);
                dz7Var3.c = xw7.o1;
                dz7Var3.d = R.drawable.msg_stories_saved;
                dz7Var3.e = M04;
                dz7Var3.f = M05;
                dz7Var3.i = z3;
                arrayList4.add(dz7Var3);
                arrayList4.add(dz7.d(-1, null));
            } else {
                int i2 = i == 1 ? 2131747431 : i == 0 ? 2131747435 : 2131747436;
                this.showRow = arrayList4.size();
                arrayList4.add(dz7.b(100, wi6.M0(i2, null), getNotificationsController().v(i)));
                arrayList4.add(dz7.d(-1, null));
            }
            String M06 = wi6.M0(2131745573, null);
            dz7 dz7Var4 = new dz7(0, true);
            dz7Var4.e = M06;
            arrayList4.add(dz7Var4);
            arrayList4.size();
            if (i == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(dz7.b(0, wi6.M0(2131747526, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
            } else if (i == 4 || i == 5) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(dz7.b(0, wi6.M0(2131747526, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            } else {
                boolean z4 = i != 0 ? i != 1 ? i != 2 ? false : notificationsSettings.getBoolean("EnablePreviewChannel", true) : notificationsSettings.getBoolean("EnablePreviewAll", true) : notificationsSettings.getBoolean("EnablePreviewGroup", true);
                this.previewRow = arrayList4.size();
                arrayList4.add(dz7.b(0, wi6.M0(2131748206, null), z4));
            }
            this.soundRow = arrayList4.size();
            String M07 = wi6.M0(2131744838, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M08 = wi6.M0(2131744835, "SoundDefault");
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
                string = c == null ? wi6.M0(2131751635, "CustomSound") : nz7.g0(c, uf4.D(c));
            } else if (string.equals("NoSound")) {
                string = wi6.M0(2131747748, "NoSound");
            } else if (string.equals("Default")) {
                string = wi6.M0(2131744835, "SoundDefault");
            }
            arrayList4.add(dz7.c(3, M07, string));
            if (this.H) {
                this.lightColorRow = arrayList4.size();
                String M09 = wi6.M0(2131748658, "LedColor");
                int g0 = g0();
                dz7 dz7Var5 = new dz7(3, true);
                dz7Var5.e = M09;
                dz7Var5.h = g0;
                arrayList4.add(dz7Var5);
                int i3 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? notificationsSettings.getInt("vibrate_react", 0) : 0 : notificationsSettings.getInt("vibrate_stories", 0) : notificationsSettings.getInt("vibrate_channel", 0) : notificationsSettings.getInt("vibrate_messages", 0) : notificationsSettings.getInt("vibrate_group", 0);
                this.vibrateRow = arrayList4.size();
                String M010 = wi6.M0(2131743091, "Vibrate");
                int[] iArr = this.E;
                arrayList4.add(dz7.c(1, M010, wi6.M0(iArr[Utilities.j(i3, iArr.length - 1, 0)], null)));
                if (i == 1 || i == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(dz7.c(2, wi6.M0(2131746690, "PopupNotification"), h0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(dz7.c(4, wi6.M0(2131747499, "NotificationsImportance"), i0()));
                String M011 = wi6.M0(2131747438, null);
                dz7 dz7Var6 = new dz7(8, true);
                dz7Var6.e = M011;
                dz7Var6.d = 0;
                arrayList4.add(dz7Var6);
            } else {
                String M012 = wi6.M0(2131747429, null);
                dz7 dz7Var7 = new dz7(8, true);
                dz7Var7.e = M012;
                dz7Var7.d = 1;
                arrayList4.add(dz7Var7);
            }
            arrayList4.size();
            arrayList4.add(dz7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i != 4 && i != 5) {
            if (i != -1) {
                this.addExceptionRow = arrayList4.size();
                String M013 = wi6.M0(2131747516, "NotificationsAddAnException");
                dz7 dz7Var8 = new dz7(7, true);
                dz7Var8.c = 6;
                dz7Var8.d = R.drawable.msg_contact_add;
                dz7Var8.e = M013;
                arrayList4.add(dz7Var8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i4 = 0; i4 < this.w.size(); i4++) {
                    iz7 iz7Var = (iz7) this.w.get(i4);
                    dz7 dz7Var9 = new dz7(2, true);
                    dz7Var9.g = iz7Var;
                    arrayList4.add(dz7Var9);
                }
            }
            if (this.x != null) {
                for (int i5 = 0; i5 < this.x.size(); i5++) {
                    iz7 iz7Var2 = (iz7) this.x.get(i5);
                    dz7 dz7Var10 = new dz7(2, true);
                    dz7Var10.g = iz7Var2;
                    arrayList4.add(dz7Var10);
                }
            }
            arrayList4.size();
            if (i != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(dz7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M014 = wi6.M0(2131747508, "NotificationsDeleteAllException");
                dz7 dz7Var11 = new dz7(7, true);
                dz7Var11.c = 7;
                dz7Var11.d = 0;
                dz7Var11.e = M014;
                arrayList4.add(dz7Var11);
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
        View Z;
        try {
            if (this.a != null) {
                int v0 = p0c.v0(null, p0c.s6, false);
                int v02 = p0c.v0(null, p0c.Rl, false);
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        bi9 bi9Var = this.a;
                        hiddenChildCount = i == 1 ? bi9Var.getHiddenChildCount() : i == 2 ? bi9Var.getCachedChildCount() : bi9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.a.getChildAt(i2);
                        } else {
                            bi9 bi9Var2 = this.a;
                            Z = i == 1 ? bi9Var2.Z(i2) : i == 2 ? bi9Var2.S(i2) : bi9Var2.R(i2);
                        }
                        if (Z instanceof wnc) {
                            wnc wncVar = (wnc) Z;
                            wncVar.b0 = true;
                            wncVar.R = v0;
                            wncVar.S = v02;
                            if (i != 0) {
                                ((wnc) Z).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
