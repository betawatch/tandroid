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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements hq7 {
    public final int[] E;
    public final int[] F;
    public final int[] G;
    public boolean H;
    public final ArrayList I;
    public final ArrayList J;
    public ra9 a;
    public int addExceptionRow;
    public y61 b;
    public n34 c;
    public vs7 d;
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
        this.E = new int[]{2131743260, 2131745086, 2131743259, 2131748469, 2131747540};
        this.F = new int[]{2131747900, 2131747537, 2131747538, 2131754251};
        this.G = new int[]{2131747602, 2131747598, 2131747598, 2131747600, 2131747601, 2131747600};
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
                ys7 ys7Var = (ys7) this.x.get(i2);
                this.y.put(Long.valueOf(ys7Var.d), ys7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ys7 ys7Var2 = (ys7) this.w.get(i3);
                this.y.put(Long.valueOf(ys7Var2.d), ys7Var2);
            }
        }
        if (z) {
            n0();
        }
    }

    public static boolean c0(int i, long j) {
        SharedPreferences sharedPreferences = ef7.s1(i).X3;
        StringBuilder sb = new StringBuilder("stories_");
        sb.append(j);
        return sharedPreferences.contains(sb.toString()) ? uv6.w("stories_", j, sharedPreferences, true) : sharedPreferences.contains("EnableAllStories") ? sharedPreferences.getBoolean("EnableAllStories", true) : i0(i, j);
    }

    public static boolean i0(int i, long j) {
        ArrayList arrayList = new ArrayList(qu6.d0(i).j1);
        Collections.sort(arrayList, Comparator$-CC.comparingDouble(new ps7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (ig3.n(((TLRPC.TL_topPeer) arrayList.get(i3)).peer) == j) {
                i2 = i3;
            }
        }
        return i2 >= 0 && i2 >= arrayList.size() + (-5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.I6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.f7));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.m6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        cpa cpaVar = this.simpleActionBar;
        if (this.s == -1) {
            cpaVar.setTitle(xd6.M0(2131747631, "NotificationsExceptions"));
        } else {
            cpaVar.setTitle(xd6.M0(2131747643, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new co5(this, (byte) 13));
        ArrayList arrayList = this.x;
        if (arrayList != null && !arrayList.isEmpty()) {
            kpa a = this.simpleActionBar.u().a(0, R.drawable.outline_header_search);
            a.N();
            a.C0 = new q10(this, (byte) 17);
            a.setSearchFieldHint(xd6.M0(2131745556, "Search"));
        }
        this.d = new vs7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        n34 n34Var = new n34(context, null);
        this.c = n34Var;
        n34Var.setTextSize(18);
        this.c.setText(xd6.M0(2131747934, "NoExceptions"));
        this.c.c();
        ra9 ra9Var = new ra9(context, null);
        this.a = ra9Var;
        ra9Var.u1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new e76(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, rwe.c(-1.0f, -1));
        frameLayout.addView(this.c, rwe.c(-1.0f, -1));
        ra9 ra9Var2 = this.a;
        y61 y61Var = new y61(this, context, b);
        this.b = y61Var;
        ra9Var2.setAdapter(y61Var);
        this.a.setOnItemClickListener(new yo6(this, context));
        rs7 rs7Var = new rs7(this);
        rs7Var.c = (short) 150;
        rs7Var.e = (short) 350;
        rs7Var.f = (short) 0;
        rs7Var.g = (short) 0;
        rs7Var.d = (short) 0;
        rs7Var.C = false;
        rs7Var.i = new OvershootInterpolator(1.1f);
        rs7Var.o = v43.h;
        rs7Var.m = false;
        this.a.setItemAnimator(rs7Var);
        this.a.setOnScrollListener(new dp2(this, (byte) 29));
        return this.fragmentView;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0() {
        boolean v;
        ts7 ts7Var;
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
                ba9 ba9Var = (ba9) this.a.U(childAt);
                this.a.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0) {
                    ArrayList arrayList3 = this.J;
                    if (S < arrayList3.size()) {
                        ts7Var = (ts7) arrayList3.get(S);
                        boolean z = (ts7Var == null && ((i2 = ts7Var.c) == 102 || i2 == 101 || i2 == 100)) ? true : v;
                        i = ba9Var.f;
                        View view = ba9Var.a;
                        if (i != 0) {
                            ((oh5) view).a(arrayList2, z);
                        } else if (i == 1) {
                            ((tob) view).e(arrayList2, z);
                        } else if (i == 3) {
                            ((vob) view).a(arrayList2, z);
                        } else if (i == 5) {
                            ((oqb) view).a(arrayList2, z);
                        }
                    }
                }
                ts7Var = null;
                if (ts7Var == null) {
                }
                i = ba9Var.f;
                View view2 = ba9Var.a;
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
            this.e.addListener(new cf5((Object) this, (byte) 19));
            this.e.setDuration(150L);
            this.e.start();
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != lq7.f0) {
            if (i == lq7.S0) {
                n0();
            }
        } else {
            y61 y61Var = this.b;
            if (y61Var != null) {
                y61Var.f();
            }
        }
    }

    public final void e0(ys7 ys7Var, View view) {
        String p = ls7.p(ys7Var.d, 0L, false);
        getNotificationsSettings().edit().remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(ys7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(ys7Var);
        }
        if (i0(this.currentAccount, ys7Var.d)) {
            ys7Var.f = true;
            ys7Var.c = 0;
            this.w.add(ys7Var);
        }
        if (view instanceof tec) {
            tec tecVar = (tec) view;
            tecVar.f(ys7Var, null, tecVar.T);
        }
        getNotificationsController().c0(ys7Var.d, 0L, false);
        p0(true);
    }

    public final int f0() {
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
            if (vob.f[i3] == i) {
                return vob.e[i3];
            }
        }
        return i;
    }

    public final String g0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? 0 : getNotificationsSettings().getInt("popupChannel", 0) : getNotificationsSettings().getInt("popupAll", 0) : getNotificationsSettings().getInt("popupGroup", 0);
        int[] iArr = this.F;
        return xd6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ra9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        la2 la2Var = new la2(this, (byte) 5);
        arrayList.add(new xsb(this.a, 16, new Class[]{oh5.class, tob.class, vob.class, oqb.class, tec.class, wr7.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        int i = xrb.M6;
        arrayList.add(new xsb(this.a, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i));
        int i2 = xrb.N6;
        arrayList.add(new xsb(this.a, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.a, 0, new Class[]{tec.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, la2Var, xrb.n6));
        arrayList.add(new xsb(this.a, 0, new Class[]{wr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.a, 0, new Class[]{wr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.a, 262144, new Class[]{pob.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.u6));
        arrayList.add(new xsb(this.a, 262144, new Class[]{pob.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.p7));
        arrayList.add(new xsb(this.a, 262144, new Class[]{pob.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, xrb.v6));
        return arrayList;
    }

    public final String h0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? getNotificationsSettings().getInt("priority_react", 1) : 1 : getNotificationsSettings().getInt("priority_stories", 1) : getNotificationsSettings().getInt("priority_channel", 1) : getNotificationsSettings().getInt("priority_messages", 1) : getNotificationsSettings().getInt("priority_group", 1);
        int[] iArr = this.G;
        return xd6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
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
    public final void j0(Context context, View view, int i, float f, float f2) {
        ts7 ts7Var;
        int i2;
        xa9 adapter;
        vs7 vs7Var;
        ys7 ys7Var;
        ArrayList arrayList;
        boolean z;
        ys7 ys7Var2;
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
        ys7 ys7Var3;
        boolean z8;
        ys7 ys7Var4;
        if (getParentActivity() == null) {
            return;
        }
        if (this.a.getAdapter() == this.b && i >= 0) {
            ArrayList arrayList4 = this.J;
            if (i < arrayList4.size()) {
                ts7Var = (ts7) arrayList4.get(i);
                boolean z9 = true;
                if (ts7Var == null && ts7Var.a == 8) {
                    this.H = !this.H;
                    p0(true);
                    return;
                }
                byte b = 3;
                i2 = this.s;
                if (i2 != 3 && ts7Var != null && (ys7Var4 = ts7Var.g) != null) {
                    jw5 K = jw5.K(this, view);
                    K.i = (byte) 3;
                    K.m(R.drawable.msg_mute, new ms7(this, ys7Var4, view, i, (byte) 5), xd6.M0(2131747583, null), ys7Var4.c <= 0 || ys7Var4.f, false);
                    K.m(R.drawable.msg_unmute, new ms7(this, ys7Var4, view, i, (byte) 0), xd6.M0(2131747580, null), ys7Var4.c > 0 || ys7Var4.f, false);
                    K.m(R.drawable.msg_delete, new ms7(this, ys7Var4, view, i, (byte) 1), xd6.M0(2131751499, "DeleteException"), !ys7Var4.f, true);
                    K.Z(this.a.Y0(view, false));
                    K.c0();
                    return;
                }
                HashMap hashMap = this.y;
                if (i2 == 3) {
                    xa9 adapter2 = this.a.getAdapter();
                    vs7 vs7Var2 = this.d;
                    if (adapter2 == vs7Var2) {
                        Object E = vs7Var2.E(i);
                        if (E instanceof ys7) {
                            ys7Var3 = (ys7) E;
                        } else {
                            boolean z10 = E instanceof TLRPC.User;
                            long j = z10 ? ((TLRPC.User) E).id : -((TLRPC.Chat) E).id;
                            if (!hashMap.containsKey(Long.valueOf(j))) {
                                ys7 ys7Var5 = new ys7();
                                ys7Var5.e = true;
                                ys7Var5.d = j;
                                if (z10) {
                                    ys7Var5.d = ((TLRPC.User) E).id;
                                } else {
                                    ys7Var5.d = -((TLRPC.Chat) E).id;
                                }
                                ys7Var3 = ys7Var5;
                                z8 = true;
                                if (ys7Var3 == null) {
                                    jw5 K2 = jw5.K(this, view);
                                    K2.i = (byte) 3;
                                    ys7 ys7Var6 = ys7Var3;
                                    K2.m(R.drawable.msg_mute, new ms7(this, ys7Var6, view, z8, (byte) 2), xd6.M0(2131747583, null), ys7Var3.c <= 0 || ys7Var3.f, false);
                                    K2.m(R.drawable.msg_unmute, new ms7(this, ys7Var6, view, z8, (byte) 3), xd6.M0(2131747580, null), ys7Var6.c > 0 || ys7Var6.f, false);
                                    K2.m(R.drawable.msg_delete, new ms7(this, ys7Var6, view, i, (byte) 4), xd6.M0(2131751499, "DeleteException"), (z8 || ys7Var6.f) ? false : true, true);
                                    K2.Z(this.a.Y0(view, false));
                                    K2.c0();
                                    return;
                                }
                                return;
                            }
                            ys7Var3 = (ys7) hashMap.get(Long.valueOf(j));
                        }
                        z8 = false;
                        if (ys7Var3 == null) {
                        }
                    }
                }
                if (this.a.getAdapter() != this.d) {
                    if (ts7Var == null) {
                        return;
                    }
                    if (ts7Var.g == null) {
                        int i4 = ts7Var.c;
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
                            gk3 gk3Var = new gk3(bundle);
                            gk3Var.E2 = new ns7(this);
                            presentFragment(gk3Var);
                            return;
                        }
                        if (i4 == 7) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                            String M0 = xd6.M0(2131747632, "NotificationsDeleteAllExceptionTitle");
                            id idVar = alertDialog$Builder.a;
                            idVar.S = M0;
                            idVar.U = xd6.M0(2131747633, "NotificationsDeleteAllExceptionAlert");
                            alertDialog$Builder.j(xd6.M0(2131751555, "Delete"), new ns7(this));
                            alertDialog$Builder.g(xd6.M0(2131752562, "Cancel"), null);
                            showDialog(idVar);
                            TextView textView = (TextView) idVar.c(-1);
                            if (textView != null) {
                                vsb.X(textView, xrb.q7, null);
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
                                p0(true);
                                boolean z14 = this.h;
                                if (z14 != (this.n == null) && this.a != null && this.b != null) {
                                    this.h = !z14;
                                    p0(true);
                                }
                                d0();
                                return;
                            }
                            if (!v) {
                                getNotificationsController().U(i2, 0);
                                p0(true);
                                return;
                            }
                            ArrayList arrayList5 = this.x;
                            ArrayList arrayList6 = this.w;
                            final int i6 = this.currentAccount;
                            final bf1 bf1Var = new bf1(this, b);
                            Pattern pattern = jj.a;
                            if (getParentActivity() != null) {
                                boolean x = ls7.n(i6).x(0L, null, false, false);
                                String[] strArr = {xd6.M0(2131747576, null), xd6.a0("MuteFor", null, 2131748058, xd6.G(1, "Hours", new Object[0])), xd6.a0("MuteFor", null, 2131748058, xd6.G(2, "Days", new Object[0])), null, xd6.M0(2131747577, null)};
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
                                            vsb.X(textView2, xrb.q7, null);
                                            arrayList2 = arrayList5;
                                            vsb.x(textView2, drawable2, xrb.p7, null, PorterDuff.Mode.MULTIPLY);
                                        } else {
                                            arrayList2 = arrayList5;
                                            z4 = z11;
                                            drawable = null;
                                            vsb.X(textView2, xrb.j5, null);
                                            vsb.x(textView2, drawable2, xrb.J5, null, PorterDuff.Mode.MULTIPLY);
                                        }
                                        tn8.w(textView2, 1, 16.0f, 1, 1);
                                        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable2, drawable, drawable, drawable);
                                        textView2.setTag(Integer.valueOf(i7));
                                        textView2.setBackgroundDrawable(xrb.L0(z4));
                                        int M = hl.M(24.0f);
                                        int M2 = hl.M(24.0f);
                                        int i8 = z4 ? 1 : 0;
                                        textView2.setPadding(M, i8, M2, i8);
                                        textView2.setSingleLine(true);
                                        textView2.setGravity(19);
                                        textView2.setCompoundDrawablePadding(hl.M(26.0f));
                                        textView2.setText(strArr[i7]);
                                        linearLayout.addView(textView2, rwe.r(-1, 48, 51));
                                        final ArrayList arrayList7 = arrayList6;
                                        final boolean z16 = x;
                                        arrayList3 = arrayList2;
                                        View.OnClickListener onClickListener = new View.OnClickListener(i6, z16, i5, this, arrayList3, arrayList7, bf1Var, alertDialog$Builder2) { // from class: kf
                                            public final /* synthetic */ int a;
                                            public final /* synthetic */ int b;
                                            public final /* synthetic */ NotificationsCustomSettingsActivity c;
                                            public final /* synthetic */ ArrayList d;
                                            public final /* synthetic */ ArrayList e;
                                            public final /* synthetic */ bf1 f;
                                            public final /* synthetic */ AlertDialog$Builder h;

                                            {
                                                this.b = i5;
                                                this.c = this;
                                                this.d = arrayList3;
                                                this.e = arrayList7;
                                                this.f = bf1Var;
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
                                                    ls7.n(i10).U(i11, 0);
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
                                                        ls7.n(i10).H(0L, i9, 0L);
                                                        ls7.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                    }
                                                    i9 = currentTime;
                                                    ls7.n(i10).H(0L, i9, 0L);
                                                    ls7.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                }
                                                this.f.a(intValue);
                                                this.h.a.M0.run();
                                                if (intValue == 0) {
                                                    i12 = 4;
                                                } else if (intValue == 1) {
                                                    i12 = 0;
                                                } else if (intValue == 2) {
                                                    i12 = 2;
                                                } else if (intValue != 4) {
                                                    i12 = -1;
                                                }
                                                if (i12 < 0 || !e31.a(notificationsCustomSettingsActivity)) {
                                                    return;
                                                }
                                                e31.z(notificationsCustomSettingsActivity, i12, 0, null).j();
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
                                String M02 = xd6.M0(2131747643, null);
                                id idVar2 = alertDialog$Builder2.a;
                                idVar2.S = M02;
                                alertDialog$Builder2.n(linearLayout);
                                showDialog(idVar2);
                                return;
                            }
                            return;
                        }
                        if (i4 == 3) {
                            if (view.isEnabled()) {
                                try {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, i2);
                                    presentFragment(new dt7(bundle2, getResourceProvider()));
                                    return;
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        }
                        if (ts7Var.a == 3) {
                            if (view.isEnabled()) {
                                showDialog(jj.t(getParentActivity(), 0L, 0L, this.s, new os7(this, view, i, (byte) 0), null));
                                return;
                            }
                            return;
                        }
                        float f3 = 4.0f;
                        if (i4 == 2) {
                            if (view.isEnabled()) {
                                Activity parentActivity = getParentActivity();
                                os7 os7Var = new os7(this, view, i, (byte) 1);
                                Pattern pattern2 = jj.a;
                                SharedPreferences sharedPreferences = ef7.s1(wec.t0).X3;
                                int[] iArr2 = new int[1];
                                if (i2 == 1) {
                                    iArr2[0] = sharedPreferences.getInt("popupAll", 0);
                                } else if (i2 == 0) {
                                    iArr2[0] = sharedPreferences.getInt("popupGroup", 0);
                                } else {
                                    iArr2[0] = sharedPreferences.getInt("popupChannel", 0);
                                }
                                String[] strArr2 = {xd6.M0(2131747900, null), xd6.M0(2131747537, null), xd6.M0(2131747538, null), xd6.M0(2131754251, null)};
                                LinearLayout l = se4.l(parentActivity, 1);
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(parentActivity);
                                int i9 = 0;
                                for (int i10 = 4; i9 < i10; i10 = 4) {
                                    x59 x59Var = new x59(parentActivity, null);
                                    x59Var.setTag(Integer.valueOf(i9));
                                    float f4 = f3;
                                    x59Var.setPadding(hl.M(f3), 0, hl.M(f4), 0);
                                    jj.a(x59Var, xrb.g7, xrb.E5, null);
                                    x59Var.b(strArr2[i9], iArr2[0] == i9);
                                    l.addView(x59Var);
                                    x59Var.setOnClickListener(new jf((Object) iArr2, i2, (Object) alertDialog$Builder3, (Object) os7Var, (byte) 0));
                                    i9++;
                                    f3 = f4;
                                }
                                String M03 = xd6.M0(2131746817, null);
                                id idVar3 = alertDialog$Builder3.a;
                                idVar3.S = M03;
                                alertDialog$Builder3.n(l);
                                alertDialog$Builder3.j(xd6.M0(2131752562, null), null);
                                showDialog(idVar3);
                                return;
                            }
                            return;
                        }
                        if (i4 == 1) {
                            if (view.isEnabled()) {
                                String str = i2 == 1 ? "vibrate_messages" : i2 == 0 ? "vibrate_group" : i2 == 3 ? "vibrate_stories" : (i2 == 4 || i2 == 5) ? "vibrate_react" : "vibrate_channel";
                                showDialog(jj.V(getParentActivity(), 0L, 0L, str, new d66((Object) this, (Object) view, (Object) str, i, (byte) 13), null));
                                return;
                            }
                            return;
                        }
                        if (i4 == 4) {
                            if (view.isEnabled()) {
                                showDialog(jj.F(getParentActivity(), 0L, 0L, this.s, new os7(this, view, i, (byte) 2), null));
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
                                    ts7Var.i = true;
                                    z7 = true;
                                } else {
                                    edit2.putBoolean("EnableAllStories", false);
                                    this.n = Boolean.FALSE;
                                    this.r = false;
                                    ts7Var.i = false;
                                    z7 = false;
                                }
                                if (view instanceof tob) {
                                    ((tob) view).setChecked(z7);
                                }
                                edit2.commit();
                                boolean z17 = this.r;
                                boolean z18 = this.h;
                                if (z17 != z18 && this.a != null && this.b != null) {
                                    this.h = !z18;
                                    p0(true);
                                }
                                getNotificationsController().b0(i2);
                                d0();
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
                                if (view instanceof tob) {
                                    ((tob) view).setChecked(!z6);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i4 == 103 || i4 == 104) {
                            Object[] objArr = !xd6.a0 ? f <= ((float) (view.getMeasuredWidth() - hl.M(76.0f))) : f >= ((float) hl.M(76.0f));
                            SharedPreferences notificationsSettings3 = getNotificationsSettings();
                            int i11 = ts7Var.c;
                            if (objArr == true) {
                                String str2 = i11 == 103 ? "EnableReactionsMessages" : "EnableReactionsStories";
                                SharedPreferences.Editor edit4 = notificationsSettings3.edit();
                                edit4.putBoolean(str2, !notificationsSettings3.getBoolean(str2, true));
                                edit4.apply();
                                p0(true);
                                getNotificationsController().b0(i2);
                                return;
                            }
                            String str3 = i11 == 103 ? "EnableReactionsMessagesContacts" : "EnableReactionsStoriesContacts";
                            LinearLayout i12 = jl9.i(context, 1);
                            boolean[] zArr = {notificationsSettings3.getBoolean(str3, false)};
                            x59[] x59VarArr = new x59[2];
                            int i13 = 0;
                            while (i13 < 2) {
                                x59 x59Var2 = new x59(context, getResourceProvider());
                                x59VarArr[i13] = x59Var2;
                                x59Var2.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
                                x59VarArr[i13].a(xrb.w0(null, xrb.g7, false), xrb.w0(null, xrb.E5, false));
                                x59VarArr[i13].b(xd6.M0(i13 == 0 ? 2131747568 : 2131747569, null), i13 == 0 ? !zArr[0] ? z9 : false : zArr[0]);
                                x59 x59Var3 = x59VarArr[i13];
                                int i14 = xrb.i6;
                                vsb.R(x59Var3, xrb.f0(xrb.w0(null, i14, false), 2, -1), null, vsb.M(i14), null);
                                i12.addView(x59VarArr[i13]);
                                x59VarArr[i13].setOnClickListener(new ae((Object) zArr, i13, (Object) x59VarArr, (byte) 10));
                                i13++;
                                z9 = z9;
                            }
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                            String M04 = xd6.M0(2131747570, null);
                            id idVar4 = alertDialog$Builder4.a;
                            idVar4.S = M04;
                            alertDialog$Builder4.n(i12);
                            alertDialog$Builder4.g(xd6.M0(2131752562, null), null);
                            alertDialog$Builder4.j(xd6.M0(2131745666, null), new ot((Object) this, (Object) notificationsSettings3, (Object) zArr, str3, (byte) 16));
                            showDialog(idVar4);
                            return;
                        }
                        return;
                    }
                }
                adapter = this.a.getAdapter();
                vs7Var = this.d;
                if (adapter != vs7Var) {
                    Object E2 = vs7Var.E(i);
                    if (E2 instanceof ys7) {
                        arrayList = this.d.d;
                        ys7Var = (ys7) E2;
                        z3 = false;
                    } else {
                        boolean z19 = E2 instanceof TLRPC.User;
                        long j2 = z19 ? ((TLRPC.User) E2).id : -((TLRPC.Chat) E2).id;
                        if (hashMap.containsKey(Long.valueOf(j2))) {
                            ys7Var = (ys7) hashMap.get(Long.valueOf(j2));
                            z2 = false;
                        } else {
                            ys7 ys7Var7 = new ys7();
                            ys7Var7.d = j2;
                            if (z19) {
                                ys7Var7.d = ((TLRPC.User) E2).id;
                            } else {
                                ys7Var7.d = -((TLRPC.Chat) E2).id;
                            }
                            ys7Var = ys7Var7;
                            z2 = true;
                        }
                        arrayList = this.x;
                        z3 = z2;
                    }
                    z = z3;
                } else {
                    ys7Var = ts7Var.g;
                    if (ys7Var.f) {
                        return;
                    }
                    arrayList = this.x;
                    z = false;
                }
                ys7Var2 = ys7Var;
                ArrayList arrayList9 = arrayList;
                if (ys7Var2 != null) {
                    return;
                }
                long j3 = ys7Var2.d;
                xc2 xc2Var = new xc2(context, this.currentAccount, null, true, new qs7(this, j3, ls7.n(this.currentAccount).x(j3, null, false, false), ys7Var2, z, i, arrayList9), getResourceProvider());
                xc2Var.e(j3, 0L, null);
                xc2Var.d(this, view, f, f2, false);
                return;
            }
        }
        ts7Var = null;
        boolean z92 = true;
        if (ts7Var == null) {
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
        vs7Var = this.d;
        if (adapter != vs7Var) {
        }
        ys7Var2 = ys7Var;
        ArrayList arrayList92 = arrayList;
        if (ys7Var2 != null) {
        }
    }

    public final void k0(ys7 ys7Var, View view) {
        this.simpleActionBar.o(true);
        o0(ys7Var, view, true);
    }

    public final void l0(ys7 ys7Var, View view) {
        this.simpleActionBar.o(true);
        o0(ys7Var, view, false);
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
    public final void m0(ArrayList arrayList) {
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
                    ys7 ys7Var = new ys7();
                    ys7Var.d = longValue2;
                    arrayList10 = arrayList21;
                    ArrayList arrayList24 = arrayList12;
                    ys7Var.b = uv6.w("custom_", longValue2, notificationsSettings, false);
                    int intValue = ((Integer) next.getValue()).intValue();
                    ys7Var.c = intValue;
                    if (intValue != 0) {
                        Integer num = (Integer) all.get("notifyuntil_" + replace);
                        if (num != null) {
                            ys7Var.a = num.intValue();
                        }
                    }
                    if (ig3.B(longValue2)) {
                        int i5 = (int) (4294967295L & longValue2);
                        TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf(i5));
                        if (a1 == null) {
                            arrayList18.add(Integer.valueOf(i5));
                            longSparseArray.put(longValue2, ys7Var);
                        } else {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(a1.user_id));
                            if (X1 == null) {
                                arrayList16.add(Long.valueOf(a1.user_id));
                                longSparseArray.put(a1.user_id, ys7Var);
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
                        arrayList11.add(ys7Var);
                        arrayList12 = arrayList24;
                    } else if (ig3.D(longValue2)) {
                        TLRPC.User X12 = getMessagesController().X1(A2);
                        if (X12 == null) {
                            arrayList16.add(A2);
                            longSparseArray.put(longValue2, ys7Var);
                        } else if (X12.deleted) {
                            it = it2;
                            arrayList20 = arrayList22;
                            arrayList19 = arrayList9;
                            arrayList14 = arrayList8;
                            arrayList13 = arrayList7;
                            arrayList21 = arrayList10;
                            arrayList12 = arrayList24;
                        }
                        arrayList11.add(ys7Var);
                        arrayList12 = arrayList24;
                    } else {
                        long j2 = -longValue2;
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
                        if (M0 == null) {
                            arrayList17.add(Long.valueOf(j2));
                            longSparseArray.put(longValue2, ys7Var);
                        } else if (!M0.left && !M0.kicked && M0.migrated_to == null) {
                            if (!gd2.T(M0) || M0.megagroup) {
                                arrayList12 = arrayList24;
                                arrayList12.add(ys7Var);
                            } else {
                                arrayList15.add(ys7Var);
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
                    ys7 ys7Var2 = new ys7();
                    ys7Var2.d = longValue;
                    ys7Var2.e = true;
                    ys7Var2.c = ((Boolean) next2.getValue()).booleanValue() ? 0 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (ig3.D(longValue)) {
                        TLRPC.User X13 = getMessagesController().X1(A);
                        if (X13 == null) {
                            arrayList16.add(A);
                            longSparseArray.put(longValue, ys7Var2);
                        } else if (!X13.deleted) {
                        }
                        arrayList6 = arrayList25;
                        arrayList6.add(ys7Var2);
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
            Collections.sort(arrayList, Comparator$-CC.comparingDouble(new ps7((byte) 0)));
            int max = Math.max(0, arrayList.size() - 6);
            while (max < arrayList.size()) {
                long n = ig3.n(((TLRPC.TL_topPeer) arrayList.get(max)).peer);
                if (!hashSet.contains(Long.valueOf(n))) {
                    ys7 ys7Var3 = new ys7();
                    ys7Var3.d = n;
                    ys7Var3.e = z;
                    ys7Var3.c = 0;
                    ys7Var3.f = z;
                    if (ig3.D(n)) {
                        TLRPC.User X14 = getMessagesController().X1(Long.valueOf(n));
                        if (X14 == null) {
                            arrayList16.add(Long.valueOf(n));
                            longSparseArray.put(n, ys7Var3);
                        }
                        arrayList5 = arrayList26;
                        arrayList5.add(0, ys7Var3);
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
                            ed4.g(e, z2);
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
                            hl.d3(new x55(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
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
                        ed4.g(e, z2);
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
                        hl.d3(new x55(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                    try {
                        getMessagesStorage().m0(arrayList16, arrayList3, false);
                    } catch (Exception e5) {
                        e = e5;
                        arrayList2 = arrayList28;
                        z2 = true;
                        ed4.g(e, z2);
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
                        hl.d3(new x55(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
                if (arrayList17.isEmpty()) {
                    arrayList2 = arrayList28;
                } else {
                    uh7 messagesStorage = getMessagesStorage();
                    String join = TextUtils.join(",", arrayList17);
                    arrayList2 = arrayList28;
                    try {
                        messagesStorage.R(join, arrayList2);
                    } catch (Exception e6) {
                        e = e6;
                        z2 = true;
                        ed4.g(e, z2);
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
                        hl.d3(new x55(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
            } catch (Exception e7) {
                e = e7;
                arrayList2 = arrayList28;
                arrayList3 = arrayList27;
                i = 0;
                z2 = true;
                ed4.g(e, z2);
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
                hl.d3(new x55(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
            }
            size = arrayList2.size();
            for (i2 = i; i2 < size; i2++) {
                TLRPC.Chat chat = (TLRPC.Chat) arrayList2.get(i2);
                if (!chat.left && !chat.kicked && chat.migrated_to == null) {
                    ys7 ys7Var4 = (ys7) longSparseArray.get(-chat.id);
                    longSparseArray.remove(-chat.id);
                    if (ys7Var4 != null) {
                        if (!gd2.T(chat) || chat.megagroup) {
                            arrayList12.add(ys7Var4);
                        } else {
                            arrayList15.add(ys7Var4);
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
                longSparseArray.remove(ig3.E(((TLRPC.EncryptedChat) arrayList4.get(i4)).id));
            }
            size4 = longSparseArray.size();
            while (i < size4) {
                if (ig3.y(longSparseArray.keyAt(i))) {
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
        hl.d3(new x55(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
    }

    public final void n0() {
        ArrayList arrayList;
        if (this.s == 3) {
            qu6.d0(this.currentAccount).P0(true);
            arrayList = new ArrayList(qu6.d0(this.currentAccount).j1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.c(new co7(this, arrayList, (byte) 14));
    }

    public final void o0(ys7 ys7Var, View view, boolean z) {
        String p = ls7.p(ys7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean i0 = i0(this.currentAccount, ys7Var.d);
        ys7Var.c = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0;
        if (ys7Var.f) {
            ys7Var.f = false;
            edit.putBoolean(b00.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(ys7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, ys7Var);
        } else if (i0) {
            edit.putBoolean(b00.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? bool == null || !bool.booleanValue() : bool != null && bool.booleanValue()) {
                e0(ys7Var, view);
                return;
            }
            edit.putBoolean(b00.i("stories_", p), !z).commit();
        }
        if (view instanceof tec) {
            tec tecVar = (tec) view;
            tecVar.f(ys7Var, null, tecVar.T);
        }
        getNotificationsController().c0(ys7Var.d, 0L, false);
        p0(true);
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
                str = uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? xd6.M0(2131745000, "SoundDefault") : ringtone.getTitle(getParentActivity());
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
            ub9 L = this.a.L(i);
            if (L != null) {
                this.b.t(L, i);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        p0(true);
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
        p0(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, lq7.f0);
        getNotificationCenter().n(this, lq7.S0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        y61 y61Var = this.b;
        if (y61Var != null) {
            y61Var.f();
        }
        getNotificationCenter().b(this, lq7.f0);
        getNotificationCenter().b(this, lq7.S0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            q0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void p0(boolean z) {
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
            String M0 = xd6.M0(2131747563, null);
            ts7 ts7Var = new ts7(0, true);
            ts7Var.e = M0;
            arrayList4.add(ts7Var);
            if (i == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(ts7.b(101, xd6.M0(2131747558, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    arrayList4.add(ts7.b(lq7.m1, xd6.M0(2131747560, null), this.r && ((bool = this.n) == null || !bool.booleanValue())));
                }
                arrayList4.add(ts7.d(-1, xd6.M0(2131744367, null)));
            } else if (i == 4 || i == 5) {
                this.messagesRow = arrayList4.size();
                String M02 = xd6.M0(2131747559, null);
                String M03 = xd6.M0(!notificationsSettings.getBoolean("EnableReactionsMessages", true) ? 2131747565 : notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false) ? 2131747567 : 2131747566, null);
                boolean z2 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                ts7 ts7Var2 = new ts7(6, true);
                ts7Var2.c = lq7.n1;
                ts7Var2.d = R.drawable.msg_markunread;
                ts7Var2.e = M02;
                ts7Var2.f = M03;
                ts7Var2.i = z2;
                arrayList4.add(ts7Var2);
                this.storiesRow = arrayList4.size();
                String M04 = xd6.M0(2131747556, null);
                String M05 = xd6.M0(!notificationsSettings.getBoolean("EnableReactionsStories", true) ? 2131747565 : notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false) ? 2131747567 : 2131747566, null);
                boolean z3 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                ts7 ts7Var3 = new ts7(6, true);
                ts7Var3.c = lq7.o1;
                ts7Var3.d = R.drawable.msg_stories_saved;
                ts7Var3.e = M04;
                ts7Var3.f = M05;
                ts7Var3.i = z3;
                arrayList4.add(ts7Var3);
                arrayList4.add(ts7.d(-1, null));
            } else {
                int i2 = i == 1 ? 2131747557 : i == 0 ? 2131747561 : 2131747562;
                this.showRow = arrayList4.size();
                arrayList4.add(ts7.b(100, xd6.M0(i2, null), getNotificationsController().v(i)));
                arrayList4.add(ts7.d(-1, null));
            }
            String M06 = xd6.M0(2131745703, null);
            ts7 ts7Var4 = new ts7(0, true);
            ts7Var4.e = M06;
            arrayList4.add(ts7Var4);
            arrayList4.size();
            if (i == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(ts7.b(0, xd6.M0(2131747652, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
            } else if (i == 4 || i == 5) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(ts7.b(0, xd6.M0(2131747652, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            } else {
                boolean z4 = i != 0 ? i != 1 ? i != 2 ? false : notificationsSettings.getBoolean("EnablePreviewChannel", true) : notificationsSettings.getBoolean("EnablePreviewAll", true) : notificationsSettings.getBoolean("EnablePreviewGroup", true);
                this.previewRow = arrayList4.size();
                arrayList4.add(ts7.b(0, xd6.M0(2131748283, null), z4));
            }
            this.soundRow = arrayList4.size();
            String M07 = xd6.M0(2131745003, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M08 = xd6.M0(2131745000, "SoundDefault");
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
                string = c == null ? xd6.M0(2131751636, "CustomSound") : dt7.f0(c, zc4.C(c));
            } else if (string.equals("NoSound")) {
                string = xd6.M0(2131747874, "NoSound");
            } else if (string.equals("Default")) {
                string = xd6.M0(2131745000, "SoundDefault");
            }
            arrayList4.add(ts7.c(3, M07, string));
            if (this.H) {
                this.lightColorRow = arrayList4.size();
                String M09 = xd6.M0(2131748735, "LedColor");
                int f0 = f0();
                ts7 ts7Var5 = new ts7(3, true);
                ts7Var5.e = M09;
                ts7Var5.h = f0;
                arrayList4.add(ts7Var5);
                int i3 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? notificationsSettings.getInt("vibrate_react", 0) : 0 : notificationsSettings.getInt("vibrate_stories", 0) : notificationsSettings.getInt("vibrate_channel", 0) : notificationsSettings.getInt("vibrate_messages", 0) : notificationsSettings.getInt("vibrate_group", 0);
                this.vibrateRow = arrayList4.size();
                String M010 = xd6.M0(2131743261, "Vibrate");
                int[] iArr = this.E;
                arrayList4.add(ts7.c(1, M010, xd6.M0(iArr[Utilities.j(i3, iArr.length - 1, 0)], null)));
                if (i == 1 || i == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(ts7.c(2, xd6.M0(2131746817, "PopupNotification"), g0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(ts7.c(4, xd6.M0(2131747625, "NotificationsImportance"), h0()));
                String M011 = xd6.M0(2131747564, null);
                ts7 ts7Var6 = new ts7(8, true);
                ts7Var6.e = M011;
                ts7Var6.d = 0;
                arrayList4.add(ts7Var6);
            } else {
                String M012 = xd6.M0(2131747555, null);
                ts7 ts7Var7 = new ts7(8, true);
                ts7Var7.e = M012;
                ts7Var7.d = 1;
                arrayList4.add(ts7Var7);
            }
            arrayList4.size();
            arrayList4.add(ts7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i != 4 && i != 5) {
            if (i != -1) {
                this.addExceptionRow = arrayList4.size();
                String M013 = xd6.M0(2131747642, "NotificationsAddAnException");
                ts7 ts7Var8 = new ts7(7, true);
                ts7Var8.c = 6;
                ts7Var8.d = R.drawable.msg_contact_add;
                ts7Var8.e = M013;
                arrayList4.add(ts7Var8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i4 = 0; i4 < this.w.size(); i4++) {
                    ys7 ys7Var = (ys7) this.w.get(i4);
                    ts7 ts7Var9 = new ts7(2, true);
                    ts7Var9.g = ys7Var;
                    arrayList4.add(ts7Var9);
                }
            }
            if (this.x != null) {
                for (int i5 = 0; i5 < this.x.size(); i5++) {
                    ys7 ys7Var2 = (ys7) this.x.get(i5);
                    ts7 ts7Var10 = new ts7(2, true);
                    ts7Var10.g = ys7Var2;
                    arrayList4.add(ts7Var10);
                }
            }
            arrayList4.size();
            if (i != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(ts7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M014 = xd6.M0(2131747634, "NotificationsDeleteAllException");
                ts7 ts7Var11 = new ts7(7, true);
                ts7Var11.c = 7;
                ts7Var11.d = 0;
                ts7Var11.e = M014;
                arrayList4.add(ts7Var11);
            }
        }
        y61 y61Var = this.b;
        if (y61Var != null) {
            if (z) {
                y61Var.E(arrayList, arrayList4);
            } else {
                y61Var.f();
            }
        }
    }

    public final void q0() {
        int hiddenChildCount;
        View X;
        try {
            if (this.a != null) {
                int w0 = xrb.w0(null, xrb.y6, false);
                int w02 = xrb.w0(null, xrb.Zl, false);
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        ra9 ra9Var = this.a;
                        hiddenChildCount = i == 1 ? ra9Var.getHiddenChildCount() : i == 2 ? ra9Var.getCachedChildCount() : ra9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            X = this.a.getChildAt(i2);
                        } else {
                            ra9 ra9Var2 = this.a;
                            X = i == 1 ? ra9Var2.X(i2) : i == 2 ? ra9Var2.Q(i2) : ra9Var2.P(i2);
                        }
                        if (X instanceof tec) {
                            tec tecVar = (tec) X;
                            tecVar.b0 = true;
                            tecVar.R = w0;
                            tecVar.S = w02;
                            if (i != 0) {
                                ((tec) X).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
