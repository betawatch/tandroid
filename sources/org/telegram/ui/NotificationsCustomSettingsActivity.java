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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements kr7 {
    public final int[] E;
    public final int[] F;
    public final int[] G;
    public boolean H;
    public final ArrayList I;
    public final ArrayList J;
    public ub9 a;
    public int addExceptionRow;
    public j71 b;
    public j44 c;
    public au7 d;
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
        this.E = new int[]{2131743258, 2131745084, 2131743257, 2131748469, 2131747538};
        this.F = new int[]{2131747898, 2131747535, 2131747536, 2131754251};
        this.G = new int[]{2131747600, 2131747596, 2131747596, 2131747598, 2131747599, 2131747598};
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
                du7 du7Var = (du7) this.x.get(i2);
                this.y.put(Long.valueOf(du7Var.d), du7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                du7 du7Var2 = (du7) this.w.get(i3);
                this.y.put(Long.valueOf(du7Var2.d), du7Var2);
            }
        }
        if (z) {
            o0();
        }
    }

    public static boolean d0(int i, long j) {
        SharedPreferences sharedPreferences = fg7.s1(i).X3;
        StringBuilder sb = new StringBuilder("stories_");
        sb.append(j);
        return sharedPreferences.contains(sb.toString()) ? rw6.w("stories_", j, sharedPreferences, true) : sharedPreferences.contains("EnableAllStories") ? sharedPreferences.getBoolean("EnableAllStories", true) : j0(i, j);
    }

    public static boolean j0(int i, long j) {
        ArrayList arrayList = new ArrayList(nv6.d0(i).j1);
        Collections.sort(arrayList, Comparator$-CC.comparingDouble(new tt7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (bh3.n(((TLRPC.TL_topPeer) arrayList.get(i3)).peer) == j) {
                i2 = i3;
            }
        }
        return i2 >= 0 && i2 >= arrayList.size() + (-5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.I6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.f7));
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.y6));
        hashSet.add(Integer.valueOf(etb.m6));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        byte b2 = 0;
        this.f = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        lqa lqaVar = this.simpleActionBar;
        if (this.s == -1) {
            lqaVar.setTitle(ue6.M0(2131747629, "NotificationsExceptions"));
        } else {
            lqaVar.setTitle(ue6.M0(2131747641, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 12));
        ArrayList arrayList = this.x;
        if (arrayList != null && !arrayList.isEmpty()) {
            sqa a = this.simpleActionBar.F().a(0, R.drawable.outline_header_search);
            a.N();
            a.E0 = new b20(this, (byte) 17);
            a.setSearchFieldHint(ue6.M0(2131745554, "Search"));
        }
        this.d = new au7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.c = j44Var;
        j44Var.setTextSize(18);
        this.c.setText(ue6.M0(2131747932, "NoExceptions"));
        this.c.c();
        ub9 ub9Var = new ub9(context, null);
        this.a = ub9Var;
        ub9Var.x1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new a86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, vxe.c(-1.0f, -1));
        frameLayout.addView(this.c, vxe.c(-1.0f, -1));
        ub9 ub9Var2 = this.a;
        j71 j71Var = new j71(this, context, b);
        this.b = j71Var;
        ub9Var2.setAdapter(j71Var);
        this.a.setOnItemClickListener(new wp6(this, context));
        vt7 vt7Var = new vt7(this);
        vt7Var.c = (short) 150;
        vt7Var.e = (short) 350;
        vt7Var.f = (short) 0;
        vt7Var.g = (short) 0;
        vt7Var.d = (short) 0;
        vt7Var.C = false;
        vt7Var.i = new OvershootInterpolator(1.1f);
        vt7Var.o = q53.h;
        vt7Var.m = false;
        this.a.setItemAnimator(vt7Var);
        this.a.setOnScrollListener(new wt7(this, b2));
        return this.fragmentView;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != or7.f0) {
            if (i == or7.S0) {
                o0();
            }
        } else {
            j71 j71Var = this.b;
            if (j71Var != null) {
                j71Var.f();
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
        yt7 yt7Var;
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
                eb9 eb9Var = (eb9) this.a.U(childAt);
                this.a.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0) {
                    ArrayList arrayList3 = this.J;
                    if (S < arrayList3.size()) {
                        yt7Var = (yt7) arrayList3.get(S);
                        boolean z = (yt7Var == null && ((i2 = yt7Var.c) == 102 || i2 == 101 || i2 == 100)) ? true : v;
                        i = eb9Var.f;
                        View view = eb9Var.a;
                        if (i != 0) {
                            ((li5) view).a(arrayList2, z);
                        } else if (i == 1) {
                            ((bqb) view).e(arrayList2, z);
                        } else if (i == 3) {
                            ((dqb) view).a(arrayList2, z);
                        } else if (i == 5) {
                            ((vrb) view).a(arrayList2, z);
                        }
                    }
                }
                yt7Var = null;
                if (yt7Var == null) {
                }
                i = eb9Var.f;
                View view2 = eb9Var.a;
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
            this.e.addListener(new fd5((Object) this, (byte) 21));
            this.e.setDuration(150L);
            this.e.start();
        }
    }

    public final void f0(du7 du7Var, View view) {
        String p = pt7.p(du7Var.d, 0L, false);
        getNotificationsSettings().edit().remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(du7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(du7Var);
        }
        if (j0(this.currentAccount, du7Var.d)) {
            du7Var.f = true;
            du7Var.c = 0;
            this.w.add(du7Var);
        }
        if (view instanceof agc) {
            agc agcVar = (agc) view;
            agcVar.f(du7Var, null, agcVar.T);
        }
        getNotificationsController().c0(du7Var.d, 0L, false);
        q0(true);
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
            if (dqb.f[i3] == i) {
                return dqb.e[i3];
            }
        }
        return i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fb2 fb2Var = new fb2(this, (byte) 5);
        arrayList.add(new eub(this.a, 16, new Class[]{li5.class, bqb.class, dqb.class, vrb.class, agc.class, at7.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
        int i = etb.M6;
        arrayList.add(new eub(this.a, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i));
        int i2 = etb.N6;
        arrayList.add(new eub(this.a, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.a, 0, new Class[]{agc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fb2Var, etb.n6));
        arrayList.add(new eub(this.a, 0, new Class[]{at7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.a, 0, new Class[]{at7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.a, 262144, new Class[]{xpb.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, etb.u6));
        arrayList.add(new eub(this.a, 262144, new Class[]{xpb.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, etb.p7));
        arrayList.add(new eub(this.a, 262144, new Class[]{xpb.class}, new String[]{"imageView"}, (Drawable[]) null, (dub) null, etb.v6));
        return arrayList;
    }

    public final String h0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? 0 : getNotificationsSettings().getInt("popupChannel", 0) : getNotificationsSettings().getInt("popupAll", 0) : getNotificationsSettings().getInt("popupGroup", 0);
        int[] iArr = this.F;
        return ue6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
    }

    public final String i0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? getNotificationsSettings().getInt("priority_react", 1) : 1 : getNotificationsSettings().getInt("priority_stories", 1) : getNotificationsSettings().getInt("priority_channel", 1) : getNotificationsSettings().getInt("priority_messages", 1) : getNotificationsSettings().getInt("priority_group", 1);
        int[] iArr = this.G;
        return ue6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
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
        yt7 yt7Var;
        int i2;
        cc9 adapter;
        au7 au7Var;
        du7 du7Var;
        ArrayList arrayList;
        boolean z;
        du7 du7Var2;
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
        du7 du7Var3;
        boolean z8;
        du7 du7Var4;
        if (getParentActivity() == null) {
            return;
        }
        if (this.a.getAdapter() == this.b && i >= 0) {
            ArrayList arrayList4 = this.J;
            if (i < arrayList4.size()) {
                yt7Var = (yt7) arrayList4.get(i);
                boolean z9 = true;
                if (yt7Var == null && yt7Var.a == 8) {
                    this.H = !this.H;
                    q0(true);
                    return;
                }
                byte b = 3;
                i2 = this.s;
                if (i2 != 3 && yt7Var != null && (du7Var4 = yt7Var.g) != null) {
                    hx5 K = hx5.K(this, view);
                    K.i = (byte) 3;
                    K.m(R.drawable.msg_mute, new qt7(this, du7Var4, view, i, (byte) 5), ue6.M0(2131747581, null), du7Var4.c <= 0 || du7Var4.f, false);
                    K.m(R.drawable.msg_unmute, new qt7(this, du7Var4, view, i, (byte) 0), ue6.M0(2131747578, null), du7Var4.c > 0 || du7Var4.f, false);
                    K.m(R.drawable.msg_delete, new qt7(this, du7Var4, view, i, (byte) 1), ue6.M0(2131751499, "DeleteException"), !du7Var4.f, true);
                    K.Z(this.a.Z0(view, false));
                    K.c0();
                    return;
                }
                HashMap hashMap = this.y;
                if (i2 == 3) {
                    cc9 adapter2 = this.a.getAdapter();
                    au7 au7Var2 = this.d;
                    if (adapter2 == au7Var2) {
                        Object E = au7Var2.E(i);
                        if (E instanceof du7) {
                            du7Var3 = (du7) E;
                        } else {
                            boolean z10 = E instanceof TLRPC.User;
                            long j = z10 ? ((TLRPC.User) E).id : -((TLRPC.Chat) E).id;
                            if (!hashMap.containsKey(Long.valueOf(j))) {
                                du7 du7Var5 = new du7();
                                du7Var5.e = true;
                                du7Var5.d = j;
                                if (z10) {
                                    du7Var5.d = ((TLRPC.User) E).id;
                                } else {
                                    du7Var5.d = -((TLRPC.Chat) E).id;
                                }
                                du7Var3 = du7Var5;
                                z8 = true;
                                if (du7Var3 == null) {
                                    hx5 K2 = hx5.K(this, view);
                                    K2.i = (byte) 3;
                                    du7 du7Var6 = du7Var3;
                                    K2.m(R.drawable.msg_mute, new qt7(this, du7Var6, view, z8, (byte) 2), ue6.M0(2131747581, null), du7Var3.c <= 0 || du7Var3.f, false);
                                    K2.m(R.drawable.msg_unmute, new qt7(this, du7Var6, view, z8, (byte) 3), ue6.M0(2131747578, null), du7Var6.c > 0 || du7Var6.f, false);
                                    K2.m(R.drawable.msg_delete, new qt7(this, du7Var6, view, i, (byte) 4), ue6.M0(2131751499, "DeleteException"), (z8 || du7Var6.f) ? false : true, true);
                                    K2.Z(this.a.Z0(view, false));
                                    K2.c0();
                                    return;
                                }
                                return;
                            }
                            du7Var3 = (du7) hashMap.get(Long.valueOf(j));
                        }
                        z8 = false;
                        if (du7Var3 == null) {
                        }
                    }
                }
                if (this.a.getAdapter() != this.d) {
                    if (yt7Var == null) {
                        return;
                    }
                    if (yt7Var.g == null) {
                        int i4 = yt7Var.c;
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
                            yk3 yk3Var = new yk3(bundle);
                            yk3Var.E2 = new rt7(this);
                            presentFragment(yk3Var);
                            return;
                        }
                        if (i4 == 7) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                            String M0 = ue6.M0(2131747630, "NotificationsDeleteAllExceptionTitle");
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M0;
                            hdVar.U = ue6.M0(2131747631, "NotificationsDeleteAllExceptionAlert");
                            alertDialog$Builder.j(ue6.M0(2131751555, "Delete"), new rt7(this));
                            alertDialog$Builder.g(ue6.M0(2131752562, "Cancel"), null);
                            showDialog(hdVar);
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                cub.X(textView, etb.q7, null);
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
                                q0(true);
                                boolean z14 = this.h;
                                if (z14 != (this.n == null) && this.a != null && this.b != null) {
                                    this.h = !z14;
                                    q0(true);
                                }
                                e0();
                                return;
                            }
                            if (!v) {
                                getNotificationsController().U(i2, 0);
                                q0(true);
                                return;
                            }
                            ArrayList arrayList5 = this.x;
                            ArrayList arrayList6 = this.w;
                            final int i6 = this.currentAccount;
                            final nf1 nf1Var = new nf1(this, b);
                            Pattern pattern = ij.a;
                            if (getParentActivity() != null) {
                                boolean x = pt7.n(i6).x(0L, null, false, false);
                                String[] strArr = {ue6.M0(2131747574, null), ue6.a0("MuteFor", null, 2131748058, ue6.G(1, "Hours", new Object[0])), ue6.a0("MuteFor", null, 2131748058, ue6.G(2, "Days", new Object[0])), null, ue6.M0(2131747575, null)};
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
                                            cub.X(textView2, etb.q7, null);
                                            arrayList2 = arrayList5;
                                            cub.x(textView2, drawable2, etb.p7, null, PorterDuff.Mode.MULTIPLY);
                                        } else {
                                            arrayList2 = arrayList5;
                                            z4 = z11;
                                            drawable = null;
                                            cub.X(textView2, etb.j5, null);
                                            cub.x(textView2, drawable2, etb.J5, null, PorterDuff.Mode.MULTIPLY);
                                        }
                                        zo8.w(textView2, 1, 16.0f, 1, 1);
                                        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable2, drawable, drawable, drawable);
                                        textView2.setTag(Integer.valueOf(i7));
                                        textView2.setBackgroundDrawable(etb.L0(z4));
                                        int M = gl.M(24.0f);
                                        int M2 = gl.M(24.0f);
                                        int i8 = z4 ? 1 : 0;
                                        textView2.setPadding(M, i8, M2, i8);
                                        textView2.setSingleLine(true);
                                        textView2.setGravity(19);
                                        textView2.setCompoundDrawablePadding(gl.M(26.0f));
                                        textView2.setText(strArr[i7]);
                                        linearLayout.addView(textView2, vxe.r(-1, 48, 51));
                                        final ArrayList arrayList7 = arrayList6;
                                        final boolean z16 = x;
                                        arrayList3 = arrayList2;
                                        View.OnClickListener onClickListener = new View.OnClickListener(i6, z16, i5, this, arrayList3, arrayList7, nf1Var, alertDialog$Builder2) { // from class: jf
                                            public final /* synthetic */ int a;
                                            public final /* synthetic */ int b;
                                            public final /* synthetic */ NotificationsCustomSettingsActivity c;
                                            public final /* synthetic */ ArrayList d;
                                            public final /* synthetic */ ArrayList e;
                                            public final /* synthetic */ nf1 f;
                                            public final /* synthetic */ AlertDialog$Builder h;

                                            {
                                                this.b = i5;
                                                this.c = this;
                                                this.d = arrayList3;
                                                this.e = arrayList7;
                                                this.f = nf1Var;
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
                                                    pt7.n(i10).U(i11, 0);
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
                                                        pt7.n(i10).H(0L, i9, 0L);
                                                        pt7.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                    }
                                                    i9 = currentTime;
                                                    pt7.n(i10).H(0L, i9, 0L);
                                                    pt7.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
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
                                                if (i12 < 0 || !p31.a(notificationsCustomSettingsActivity)) {
                                                    return;
                                                }
                                                p31.z(notificationsCustomSettingsActivity, i12, 0, null).j();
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
                                String M02 = ue6.M0(2131747641, null);
                                hd hdVar2 = alertDialog$Builder2.a;
                                hdVar2.S = M02;
                                alertDialog$Builder2.n(linearLayout);
                                showDialog(hdVar2);
                                return;
                            }
                            return;
                        }
                        if (i4 == 3) {
                            if (view.isEnabled()) {
                                try {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, i2);
                                    presentFragment(new iu7(bundle2, getResourceProvider()));
                                    return;
                                } catch (Exception e) {
                                    zd4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        }
                        if (yt7Var.a == 3) {
                            if (view.isEnabled()) {
                                showDialog(ij.t(getParentActivity(), 0L, 0L, this.s, new st7(this, view, i, (byte) 0), null));
                                return;
                            }
                            return;
                        }
                        float f3 = 4.0f;
                        if (i4 == 2) {
                            if (view.isEnabled()) {
                                Activity parentActivity = getParentActivity();
                                st7 st7Var = new st7(this, view, i, (byte) 1);
                                Pattern pattern2 = ij.a;
                                SharedPreferences sharedPreferences = fg7.s1(dgc.t0).X3;
                                int[] iArr2 = new int[1];
                                if (i2 == 1) {
                                    iArr2[0] = sharedPreferences.getInt("popupAll", 0);
                                } else if (i2 == 0) {
                                    iArr2[0] = sharedPreferences.getInt("popupGroup", 0);
                                } else {
                                    iArr2[0] = sharedPreferences.getInt("popupChannel", 0);
                                }
                                String[] strArr2 = {ue6.M0(2131747898, null), ue6.M0(2131747535, null), ue6.M0(2131747536, null), ue6.M0(2131754251, null)};
                                LinearLayout l = nf4.l(parentActivity, 1);
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(parentActivity);
                                int i9 = 0;
                                for (int i10 = 4; i9 < i10; i10 = 4) {
                                    b79 b79Var = new b79(parentActivity, null);
                                    b79Var.setTag(Integer.valueOf(i9));
                                    float f4 = f3;
                                    b79Var.setPadding(gl.M(f3), 0, gl.M(f4), 0);
                                    ij.a(b79Var, etb.g7, etb.E5, null);
                                    b79Var.b(strArr2[i9], iArr2[0] == i9);
                                    l.addView(b79Var);
                                    b79Var.setOnClickListener(new hf((Object) iArr2, i2, (Object) alertDialog$Builder3, (Object) st7Var, (byte) 0));
                                    i9++;
                                    f3 = f4;
                                }
                                String M03 = ue6.M0(2131746815, null);
                                hd hdVar3 = alertDialog$Builder3.a;
                                hdVar3.S = M03;
                                alertDialog$Builder3.n(l);
                                alertDialog$Builder3.j(ue6.M0(2131752562, null), null);
                                showDialog(hdVar3);
                                return;
                            }
                            return;
                        }
                        if (i4 == 1) {
                            if (view.isEnabled()) {
                                String str = i2 == 1 ? "vibrate_messages" : i2 == 0 ? "vibrate_group" : i2 == 3 ? "vibrate_stories" : (i2 == 4 || i2 == 5) ? "vibrate_react" : "vibrate_channel";
                                showDialog(ij.V(getParentActivity(), 0L, 0L, str, new a76((Object) this, (Object) view, (Object) str, i, (byte) 14), null));
                                return;
                            }
                            return;
                        }
                        if (i4 == 4) {
                            if (view.isEnabled()) {
                                showDialog(ij.F(getParentActivity(), 0L, 0L, this.s, new st7(this, view, i, (byte) 2), null));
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
                                    yt7Var.i = true;
                                    z7 = true;
                                } else {
                                    edit2.putBoolean("EnableAllStories", false);
                                    this.n = Boolean.FALSE;
                                    this.r = false;
                                    yt7Var.i = false;
                                    z7 = false;
                                }
                                if (view instanceof bqb) {
                                    ((bqb) view).setChecked(z7);
                                }
                                edit2.commit();
                                boolean z17 = this.r;
                                boolean z18 = this.h;
                                if (z17 != z18 && this.a != null && this.b != null) {
                                    this.h = !z18;
                                    q0(true);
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
                                if (view instanceof bqb) {
                                    ((bqb) view).setChecked(!z6);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i4 == 103 || i4 == 104) {
                            Object[] objArr = !ue6.a0 ? f <= ((float) (view.getMeasuredWidth() - gl.M(76.0f))) : f >= ((float) gl.M(76.0f));
                            SharedPreferences notificationsSettings3 = getNotificationsSettings();
                            int i11 = yt7Var.c;
                            if (objArr == true) {
                                String str2 = i11 == 103 ? "EnableReactionsMessages" : "EnableReactionsStories";
                                SharedPreferences.Editor edit4 = notificationsSettings3.edit();
                                edit4.putBoolean(str2, !notificationsSettings3.getBoolean(str2, true));
                                edit4.apply();
                                q0(true);
                                getNotificationsController().b0(i2);
                                return;
                            }
                            String str3 = i11 == 103 ? "EnableReactionsMessagesContacts" : "EnableReactionsStoriesContacts";
                            LinearLayout i12 = nm9.i(context, 1);
                            boolean[] zArr = {notificationsSettings3.getBoolean(str3, false)};
                            b79[] b79VarArr = new b79[2];
                            int i13 = 0;
                            while (i13 < 2) {
                                b79 b79Var2 = new b79(context, getResourceProvider());
                                b79VarArr[i13] = b79Var2;
                                b79Var2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                                b79VarArr[i13].a(etb.w0(null, etb.g7, false), etb.w0(null, etb.E5, false));
                                b79VarArr[i13].b(ue6.M0(i13 == 0 ? 2131747566 : 2131747567, null), i13 == 0 ? !zArr[0] ? z9 : false : zArr[0]);
                                b79 b79Var3 = b79VarArr[i13];
                                int i14 = etb.i6;
                                cub.R(b79Var3, etb.f0(etb.w0(null, i14, false), 2, -1), null, cub.M(i14), null);
                                i12.addView(b79VarArr[i13]);
                                b79VarArr[i13].setOnClickListener(new zd((Object) zArr, i13, (Object) b79VarArr, (byte) 10));
                                i13++;
                                z9 = z9;
                            }
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                            String M04 = ue6.M0(2131747568, null);
                            hd hdVar4 = alertDialog$Builder4.a;
                            hdVar4.S = M04;
                            alertDialog$Builder4.n(i12);
                            alertDialog$Builder4.g(ue6.M0(2131752562, null), null);
                            alertDialog$Builder4.j(ue6.M0(2131745664, null), new nt((Object) this, (Object) notificationsSettings3, (Object) zArr, str3, (byte) 16));
                            showDialog(hdVar4);
                            return;
                        }
                        return;
                    }
                }
                adapter = this.a.getAdapter();
                au7Var = this.d;
                if (adapter != au7Var) {
                    Object E2 = au7Var.E(i);
                    if (E2 instanceof du7) {
                        arrayList = this.d.d;
                        du7Var = (du7) E2;
                        z3 = false;
                    } else {
                        boolean z19 = E2 instanceof TLRPC.User;
                        long j2 = z19 ? ((TLRPC.User) E2).id : -((TLRPC.Chat) E2).id;
                        if (hashMap.containsKey(Long.valueOf(j2))) {
                            du7Var = (du7) hashMap.get(Long.valueOf(j2));
                            z2 = false;
                        } else {
                            du7 du7Var7 = new du7();
                            du7Var7.d = j2;
                            if (z19) {
                                du7Var7.d = ((TLRPC.User) E2).id;
                            } else {
                                du7Var7.d = -((TLRPC.Chat) E2).id;
                            }
                            du7Var = du7Var7;
                            z2 = true;
                        }
                        arrayList = this.x;
                        z3 = z2;
                    }
                    z = z3;
                } else {
                    du7Var = yt7Var.g;
                    if (du7Var.f) {
                        return;
                    }
                    arrayList = this.x;
                    z = false;
                }
                du7Var2 = du7Var;
                ArrayList arrayList9 = arrayList;
                if (du7Var2 != null) {
                    return;
                }
                long j3 = du7Var2.d;
                rd2 rd2Var = new rd2(context, this.currentAccount, null, true, new ut7(this, j3, pt7.n(this.currentAccount).x(j3, null, false, false), du7Var2, z, i, arrayList9), getResourceProvider());
                rd2Var.e(j3, 0L, null);
                rd2Var.d(this, view, f, f2, false);
                return;
            }
        }
        yt7Var = null;
        boolean z92 = true;
        if (yt7Var == null) {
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
        au7Var = this.d;
        if (adapter != au7Var) {
        }
        du7Var2 = du7Var;
        ArrayList arrayList92 = arrayList;
        if (du7Var2 != null) {
        }
    }

    public final void l0(du7 du7Var, View view) {
        this.simpleActionBar.x(true);
        p0(du7Var, view, true);
    }

    public final void m0(du7 du7Var, View view) {
        this.simpleActionBar.x(true);
        p0(du7Var, view, false);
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
                    du7 du7Var = new du7();
                    du7Var.d = longValue2;
                    arrayList10 = arrayList21;
                    ArrayList arrayList24 = arrayList12;
                    du7Var.b = rw6.w("custom_", longValue2, notificationsSettings, false);
                    int intValue = ((Integer) next.getValue()).intValue();
                    du7Var.c = intValue;
                    if (intValue != 0) {
                        Integer num = (Integer) all.get("notifyuntil_" + replace);
                        if (num != null) {
                            du7Var.a = num.intValue();
                        }
                    }
                    if (bh3.B(longValue2)) {
                        int i5 = (int) (4294967295L & longValue2);
                        TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf(i5));
                        if (a1 == null) {
                            arrayList18.add(Integer.valueOf(i5));
                            longSparseArray.put(longValue2, du7Var);
                        } else {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(a1.user_id));
                            if (X1 == null) {
                                arrayList16.add(Long.valueOf(a1.user_id));
                                longSparseArray.put(a1.user_id, du7Var);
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
                        arrayList11.add(du7Var);
                        arrayList12 = arrayList24;
                    } else if (bh3.D(longValue2)) {
                        TLRPC.User X12 = getMessagesController().X1(A2);
                        if (X12 == null) {
                            arrayList16.add(A2);
                            longSparseArray.put(longValue2, du7Var);
                        } else if (X12.deleted) {
                            it = it2;
                            arrayList20 = arrayList22;
                            arrayList19 = arrayList9;
                            arrayList14 = arrayList8;
                            arrayList13 = arrayList7;
                            arrayList21 = arrayList10;
                            arrayList12 = arrayList24;
                        }
                        arrayList11.add(du7Var);
                        arrayList12 = arrayList24;
                    } else {
                        long j2 = -longValue2;
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
                        if (M0 == null) {
                            arrayList17.add(Long.valueOf(j2));
                            longSparseArray.put(longValue2, du7Var);
                        } else if (!M0.left && !M0.kicked && M0.migrated_to == null) {
                            if (!ae2.T(M0) || M0.megagroup) {
                                arrayList12 = arrayList24;
                                arrayList12.add(du7Var);
                            } else {
                                arrayList15.add(du7Var);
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
                    du7 du7Var2 = new du7();
                    du7Var2.d = longValue;
                    du7Var2.e = true;
                    du7Var2.c = ((Boolean) next2.getValue()).booleanValue() ? 0 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (bh3.D(longValue)) {
                        TLRPC.User X13 = getMessagesController().X1(A);
                        if (X13 == null) {
                            arrayList16.add(A);
                            longSparseArray.put(longValue, du7Var2);
                        } else if (!X13.deleted) {
                        }
                        arrayList6 = arrayList25;
                        arrayList6.add(du7Var2);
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
            Collections.sort(arrayList, Comparator$-CC.comparingDouble(new tt7((byte) 0)));
            int max = Math.max(0, arrayList.size() - 6);
            while (max < arrayList.size()) {
                long n = bh3.n(((TLRPC.TL_topPeer) arrayList.get(max)).peer);
                if (!hashSet.contains(Long.valueOf(n))) {
                    du7 du7Var3 = new du7();
                    du7Var3.d = n;
                    du7Var3.e = z;
                    du7Var3.c = 0;
                    du7Var3.f = z;
                    if (bh3.D(n)) {
                        TLRPC.User X14 = getMessagesController().X1(Long.valueOf(n));
                        if (X14 == null) {
                            arrayList16.add(Long.valueOf(n));
                            longSparseArray.put(n, du7Var3);
                        }
                        arrayList5 = arrayList26;
                        arrayList5.add(0, du7Var3);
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
                            zd4.g(e, z2);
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
                            gl.d3(new u65(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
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
                        zd4.g(e, z2);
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
                        gl.d3(new u65(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                    try {
                        getMessagesStorage().m0(arrayList16, arrayList3, false);
                    } catch (Exception e5) {
                        e = e5;
                        arrayList2 = arrayList28;
                        z2 = true;
                        zd4.g(e, z2);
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
                        gl.d3(new u65(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
                if (arrayList17.isEmpty()) {
                    arrayList2 = arrayList28;
                } else {
                    vi7 messagesStorage = getMessagesStorage();
                    String join = TextUtils.join(",", arrayList17);
                    arrayList2 = arrayList28;
                    try {
                        messagesStorage.R(join, arrayList2);
                    } catch (Exception e6) {
                        e = e6;
                        z2 = true;
                        zd4.g(e, z2);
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
                        gl.d3(new u65(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
            } catch (Exception e7) {
                e = e7;
                arrayList2 = arrayList28;
                arrayList3 = arrayList27;
                i = 0;
                z2 = true;
                zd4.g(e, z2);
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
                gl.d3(new u65(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
            }
            size = arrayList2.size();
            for (i2 = i; i2 < size; i2++) {
                TLRPC.Chat chat = (TLRPC.Chat) arrayList2.get(i2);
                if (!chat.left && !chat.kicked && chat.migrated_to == null) {
                    du7 du7Var4 = (du7) longSparseArray.get(-chat.id);
                    longSparseArray.remove(-chat.id);
                    if (du7Var4 != null) {
                        if (!ae2.T(chat) || chat.megagroup) {
                            arrayList12.add(du7Var4);
                        } else {
                            arrayList15.add(du7Var4);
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
                longSparseArray.remove(bh3.E(((TLRPC.EncryptedChat) arrayList4.get(i4)).id));
            }
            size4 = longSparseArray.size();
            while (i < size4) {
                if (bh3.y(longSparseArray.keyAt(i))) {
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
        gl.d3(new u65(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
    }

    public final void o0() {
        ArrayList arrayList;
        if (this.s == 3) {
            nv6.d0(this.currentAccount).P0(true);
            arrayList = new ArrayList(nv6.d0(this.currentAccount).j1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.c(new cp7(this, arrayList, (byte) 14));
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
                str = uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? ue6.M0(2131744998, "SoundDefault") : ringtone.getTitle(getParentActivity());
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
            zc9 L = this.a.L(i);
            if (L != null) {
                this.b.t(L, i);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        q0(true);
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
        q0(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, or7.f0);
        getNotificationCenter().n(this, or7.S0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        j71 j71Var = this.b;
        if (j71Var != null) {
            j71Var.f();
        }
        getNotificationCenter().b(this, or7.f0);
        getNotificationCenter().b(this, or7.S0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            r0();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void p0(du7 du7Var, View view, boolean z) {
        String p = pt7.p(du7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean j0 = j0(this.currentAccount, du7Var.d);
        du7Var.c = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0;
        if (du7Var.f) {
            du7Var.f = false;
            edit.putBoolean(m00.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(du7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, du7Var);
        } else if (j0) {
            edit.putBoolean(m00.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? bool == null || !bool.booleanValue() : bool != null && bool.booleanValue()) {
                f0(du7Var, view);
                return;
            }
            edit.putBoolean(m00.i("stories_", p), !z).commit();
        }
        if (view instanceof agc) {
            agc agcVar = (agc) view;
            agcVar.f(du7Var, null, agcVar.T);
        }
        getNotificationsController().c0(du7Var.d, 0L, false);
        q0(true);
    }

    public final void q0(boolean z) {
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
            String M0 = ue6.M0(2131747561, null);
            yt7 yt7Var = new yt7(0, true);
            yt7Var.e = M0;
            arrayList4.add(yt7Var);
            if (i == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(yt7.b(101, ue6.M0(2131747556, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    arrayList4.add(yt7.b(or7.m1, ue6.M0(2131747558, null), this.r && ((bool = this.n) == null || !bool.booleanValue())));
                }
                arrayList4.add(yt7.d(-1, ue6.M0(2131744365, null)));
            } else if (i == 4 || i == 5) {
                this.messagesRow = arrayList4.size();
                String M02 = ue6.M0(2131747557, null);
                String M03 = ue6.M0(!notificationsSettings.getBoolean("EnableReactionsMessages", true) ? 2131747563 : notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false) ? 2131747565 : 2131747564, null);
                boolean z2 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                yt7 yt7Var2 = new yt7(6, true);
                yt7Var2.c = or7.n1;
                yt7Var2.d = R.drawable.msg_markunread;
                yt7Var2.e = M02;
                yt7Var2.f = M03;
                yt7Var2.i = z2;
                arrayList4.add(yt7Var2);
                this.storiesRow = arrayList4.size();
                String M04 = ue6.M0(2131747554, null);
                String M05 = ue6.M0(!notificationsSettings.getBoolean("EnableReactionsStories", true) ? 2131747563 : notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false) ? 2131747565 : 2131747564, null);
                boolean z3 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                yt7 yt7Var3 = new yt7(6, true);
                yt7Var3.c = or7.o1;
                yt7Var3.d = R.drawable.msg_stories_saved;
                yt7Var3.e = M04;
                yt7Var3.f = M05;
                yt7Var3.i = z3;
                arrayList4.add(yt7Var3);
                arrayList4.add(yt7.d(-1, null));
            } else {
                int i2 = i == 1 ? 2131747555 : i == 0 ? 2131747559 : 2131747560;
                this.showRow = arrayList4.size();
                arrayList4.add(yt7.b(100, ue6.M0(i2, null), getNotificationsController().v(i)));
                arrayList4.add(yt7.d(-1, null));
            }
            String M06 = ue6.M0(2131745701, null);
            yt7 yt7Var4 = new yt7(0, true);
            yt7Var4.e = M06;
            arrayList4.add(yt7Var4);
            arrayList4.size();
            if (i == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(yt7.b(0, ue6.M0(2131747650, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
            } else if (i == 4 || i == 5) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(yt7.b(0, ue6.M0(2131747650, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            } else {
                boolean z4 = i != 0 ? i != 1 ? i != 2 ? false : notificationsSettings.getBoolean("EnablePreviewChannel", true) : notificationsSettings.getBoolean("EnablePreviewAll", true) : notificationsSettings.getBoolean("EnablePreviewGroup", true);
                this.previewRow = arrayList4.size();
                arrayList4.add(yt7.b(0, ue6.M0(2131748283, null), z4));
            }
            this.soundRow = arrayList4.size();
            String M07 = ue6.M0(2131745001, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M08 = ue6.M0(2131744998, "SoundDefault");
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
                string = c == null ? ue6.M0(2131751636, "CustomSound") : iu7.g0(c, ud4.C(c));
            } else if (string.equals("NoSound")) {
                string = ue6.M0(2131747872, "NoSound");
            } else if (string.equals("Default")) {
                string = ue6.M0(2131744998, "SoundDefault");
            }
            arrayList4.add(yt7.c(3, M07, string));
            if (this.H) {
                this.lightColorRow = arrayList4.size();
                String M09 = ue6.M0(2131748735, "LedColor");
                int g0 = g0();
                yt7 yt7Var5 = new yt7(3, true);
                yt7Var5.e = M09;
                yt7Var5.h = g0;
                arrayList4.add(yt7Var5);
                int i3 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? notificationsSettings.getInt("vibrate_react", 0) : 0 : notificationsSettings.getInt("vibrate_stories", 0) : notificationsSettings.getInt("vibrate_channel", 0) : notificationsSettings.getInt("vibrate_messages", 0) : notificationsSettings.getInt("vibrate_group", 0);
                this.vibrateRow = arrayList4.size();
                String M010 = ue6.M0(2131743259, "Vibrate");
                int[] iArr = this.E;
                arrayList4.add(yt7.c(1, M010, ue6.M0(iArr[Utilities.j(i3, iArr.length - 1, 0)], null)));
                if (i == 1 || i == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(yt7.c(2, ue6.M0(2131746815, "PopupNotification"), h0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(yt7.c(4, ue6.M0(2131747623, "NotificationsImportance"), i0()));
                String M011 = ue6.M0(2131747562, null);
                yt7 yt7Var6 = new yt7(8, true);
                yt7Var6.e = M011;
                yt7Var6.d = 0;
                arrayList4.add(yt7Var6);
            } else {
                String M012 = ue6.M0(2131747553, null);
                yt7 yt7Var7 = new yt7(8, true);
                yt7Var7.e = M012;
                yt7Var7.d = 1;
                arrayList4.add(yt7Var7);
            }
            arrayList4.size();
            arrayList4.add(yt7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i != 4 && i != 5) {
            if (i != -1) {
                this.addExceptionRow = arrayList4.size();
                String M013 = ue6.M0(2131747640, "NotificationsAddAnException");
                yt7 yt7Var8 = new yt7(7, true);
                yt7Var8.c = 6;
                yt7Var8.d = R.drawable.msg_contact_add;
                yt7Var8.e = M013;
                arrayList4.add(yt7Var8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i4 = 0; i4 < this.w.size(); i4++) {
                    du7 du7Var = (du7) this.w.get(i4);
                    yt7 yt7Var9 = new yt7(2, true);
                    yt7Var9.g = du7Var;
                    arrayList4.add(yt7Var9);
                }
            }
            if (this.x != null) {
                for (int i5 = 0; i5 < this.x.size(); i5++) {
                    du7 du7Var2 = (du7) this.x.get(i5);
                    yt7 yt7Var10 = new yt7(2, true);
                    yt7Var10.g = du7Var2;
                    arrayList4.add(yt7Var10);
                }
            }
            arrayList4.size();
            if (i != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(yt7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M014 = ue6.M0(2131747632, "NotificationsDeleteAllException");
                yt7 yt7Var11 = new yt7(7, true);
                yt7Var11.c = 7;
                yt7Var11.d = 0;
                yt7Var11.e = M014;
                arrayList4.add(yt7Var11);
            }
        }
        j71 j71Var = this.b;
        if (j71Var != null) {
            if (z) {
                j71Var.E(arrayList, arrayList4);
            } else {
                j71Var.f();
            }
        }
    }

    public final void r0() {
        int hiddenChildCount;
        View X;
        try {
            if (this.a != null) {
                int w0 = etb.w0(null, etb.y6, false);
                int w02 = etb.w0(null, etb.Zl, false);
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        ub9 ub9Var = this.a;
                        hiddenChildCount = i == 1 ? ub9Var.getHiddenChildCount() : i == 2 ? ub9Var.getCachedChildCount() : ub9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            X = this.a.getChildAt(i2);
                        } else {
                            ub9 ub9Var2 = this.a;
                            X = i == 1 ? ub9Var2.X(i2) : i == 2 ? ub9Var2.Q(i2) : ub9Var2.P(i2);
                        }
                        if (X instanceof agc) {
                            agc agcVar = (agc) X;
                            agcVar.b0 = true;
                            agcVar.R = w0;
                            agcVar.S = w02;
                            if (i != 0) {
                                ((agc) X).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
