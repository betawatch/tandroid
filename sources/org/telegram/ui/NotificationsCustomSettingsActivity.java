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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements ut7 {
    public final int[] E;
    public final int[] F;
    public final int[] G;
    public boolean H;
    public final ArrayList I;
    public final ArrayList J;
    public ce9 a;
    public int addExceptionRow;
    public b81 b;
    public j54 c;
    public hw7 d;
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
        this.E = new int[]{2131743210, 2131745039, 2131743209, 2131748467, 2131747496};
        this.F = new int[]{2131747856, 2131747493, 2131747494, 2131754251};
        this.G = new int[]{2131747558, 2131747554, 2131747554, 2131747556, 2131747557, 2131747556};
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
                kw7 kw7Var = (kw7) this.x.get(i2);
                this.y.put(Long.valueOf(kw7Var.d), kw7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                kw7 kw7Var2 = (kw7) this.w.get(i3);
                this.y.put(Long.valueOf(kw7Var2.d), kw7Var2);
            }
        }
        if (z) {
            o0();
        }
    }

    public static boolean d0(int i, long j) {
        SharedPreferences sharedPreferences = qh7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("stories_");
        sb.append(j);
        return sharedPreferences.contains(sb.toString()) ? ez6.v("stories_", j, sharedPreferences, true) : sharedPreferences.contains("EnableAllStories") ? sharedPreferences.getBoolean("EnableAllStories", true) : j0(i, j);
    }

    public static boolean j0(int i, long j) {
        ArrayList arrayList = new ArrayList(yw6.d0(i).j1);
        Collections.sort(arrayList, Comparator$-CC.comparingDouble(new bw7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (ai3.n(((TLRPC.TL_topPeer) arrayList.get(i3)).peer) == j) {
                i2 = i3;
            }
        }
        return i2 >= 0 && i2 >= arrayList.size() + (-5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.I6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.f7));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.m6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        ata ataVar = this.simpleActionBar;
        if (this.s == -1) {
            ataVar.setTitle(fg6.M0(2131747587, "NotificationsExceptions"));
        } else {
            ataVar.setTitle(fg6.M0(2131747599, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 12));
        ArrayList arrayList = this.x;
        byte b2 = 18;
        if (arrayList != null && !arrayList.isEmpty()) {
            hta a = this.simpleActionBar.D().a(0, R.drawable.outline_header_search);
            a.N();
            a.E0 = new u20(this, b2);
            a.setSearchFieldHint(fg6.M0(2131745509, "Search"));
        }
        this.d = new hw7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j54 j54Var = new j54(context, null);
        this.c = j54Var;
        j54Var.setTextSize(18);
        this.c.setText(fg6.M0(2131747890, "NoExceptions"));
        this.c.c();
        ce9 ce9Var = new ce9(context, null);
        this.a = ce9Var;
        ce9Var.y1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new l96(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, n0f.c(-1.0f, -1));
        frameLayout.addView(this.c, n0f.c(-1.0f, -1));
        ce9 ce9Var2 = this.a;
        b81 b81Var = new b81(this, context, b);
        this.b = b81Var;
        ce9Var2.setAdapter(b81Var);
        this.a.setOnItemClickListener(new ir6(this, context));
        dw7 dw7Var = new dw7(this);
        dw7Var.c = (short) 150;
        dw7Var.e = (short) 350;
        dw7Var.f = (short) 0;
        dw7Var.g = (short) 0;
        dw7Var.d = (short) 0;
        dw7Var.C = false;
        dw7Var.i = new OvershootInterpolator(1.1f);
        dw7Var.o = n63.h;
        dw7Var.m = false;
        this.a.setItemAnimator(dw7Var);
        this.a.setOnScrollListener(new wr7(this, b));
        return this.fragmentView;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != yt7.h0) {
            if (i == yt7.U0) {
                o0();
            }
        } else {
            b81 b81Var = this.b;
            if (b81Var != null) {
                b81Var.f();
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
        fw7 fw7Var;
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
                md9 md9Var = (md9) this.a.U(childAt);
                this.a.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0) {
                    ArrayList arrayList3 = this.J;
                    if (S < arrayList3.size()) {
                        fw7Var = (fw7) arrayList3.get(S);
                        boolean z = (fw7Var == null && ((i2 = fw7Var.c) == 102 || i2 == 101 || i2 == 100)) ? true : v;
                        i = md9Var.f;
                        View view = md9Var.a;
                        if (i != 0) {
                            ((vj5) view).a(arrayList2, z);
                        } else if (i == 1) {
                            ((osb) view).e(arrayList2, z);
                        } else if (i == 3) {
                            ((qsb) view).a(arrayList2, z);
                        } else if (i == 5) {
                            ((iub) view).a(arrayList2, z);
                        }
                    }
                }
                fw7Var = null;
                if (fw7Var == null) {
                }
                i = md9Var.f;
                View view2 = md9Var.a;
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
            this.e.addListener(new xw4((Object) this, (byte) 25));
            this.e.setDuration(150L);
            this.e.start();
        }
    }

    public final void f0(kw7 kw7Var, View view) {
        String p = xv7.p(kw7Var.d, 0L, false);
        getNotificationsSettings().edit().remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(kw7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(kw7Var);
        }
        if (j0(this.currentAccount, kw7Var.d)) {
            kw7Var.f = true;
            kw7Var.c = 0;
            this.w.add(kw7Var);
        }
        if (view instanceof ric) {
            ric ricVar = (ric) view;
            ricVar.f(kw7Var, null, ricVar.T);
        }
        getNotificationsController().c0(kw7Var.d, 0L, false);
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
            if (qsb.f[i3] == i) {
                return qsb.e[i3];
            }
        }
        return i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        xb2 xb2Var = new xb2(this, (byte) 5);
        arrayList.add(new swb(this.a, 16, new Class[]{vj5.class, osb.class, qsb.class, iub.class, ric.class, jv7.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        int i = svb.M6;
        arrayList.add(new swb(this.a, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i));
        int i2 = svb.N6;
        arrayList.add(new swb(this.a, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.a, 0, new Class[]{ric.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, xb2Var, svb.n6));
        arrayList.add(new swb(this.a, 0, new Class[]{jv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.a, 0, new Class[]{jv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.a, 262144, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.u6));
        arrayList.add(new swb(this.a, 262144, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.p7));
        arrayList.add(new swb(this.a, 262144, new Class[]{ksb.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, svb.v6));
        return arrayList;
    }

    public final String h0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? 0 : getNotificationsSettings().getInt("popupChannel", 0) : getNotificationsSettings().getInt("popupAll", 0) : getNotificationsSettings().getInt("popupGroup", 0);
        int[] iArr = this.F;
        return fg6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
    }

    public final String i0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? getNotificationsSettings().getInt("priority_react", 1) : 1 : getNotificationsSettings().getInt("priority_stories", 1) : getNotificationsSettings().getInt("priority_channel", 1) : getNotificationsSettings().getInt("priority_messages", 1) : getNotificationsSettings().getInt("priority_group", 1);
        int[] iArr = this.G;
        return fg6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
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
        fw7 fw7Var;
        int i2;
        ie9 adapter;
        hw7 hw7Var;
        kw7 kw7Var;
        ArrayList arrayList;
        boolean z;
        kw7 kw7Var2;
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
        kw7 kw7Var3;
        boolean z8;
        kw7 kw7Var4;
        if (getParentActivity() == null) {
            return;
        }
        if (this.a.getAdapter() == this.b && i >= 0) {
            ArrayList arrayList4 = this.J;
            if (i < arrayList4.size()) {
                fw7Var = (fw7) arrayList4.get(i);
                boolean z9 = true;
                if (fw7Var == null && fw7Var.a == 8) {
                    this.H = !this.H;
                    q0(true);
                    return;
                }
                byte b = 3;
                i2 = this.s;
                if (i2 != 3 && fw7Var != null && (kw7Var4 = fw7Var.g) != null) {
                    sy5 K = sy5.K(this, view);
                    K.i = (byte) 3;
                    K.m(R.drawable.msg_mute, new yv7(this, kw7Var4, view, i, (byte) 5), fg6.M0(2131747539, null), kw7Var4.c <= 0 || kw7Var4.f, false);
                    K.m(R.drawable.msg_unmute, new yv7(this, kw7Var4, view, i, (byte) 0), fg6.M0(2131747536, null), kw7Var4.c > 0 || kw7Var4.f, false);
                    K.m(R.drawable.msg_delete, new yv7(this, kw7Var4, view, i, (byte) 1), fg6.M0(2131751500, "DeleteException"), !kw7Var4.f, true);
                    K.Z(this.a.a1(view, false));
                    K.c0();
                    return;
                }
                HashMap hashMap = this.y;
                if (i2 == 3) {
                    ie9 adapter2 = this.a.getAdapter();
                    hw7 hw7Var2 = this.d;
                    if (adapter2 == hw7Var2) {
                        Object E = hw7Var2.E(i);
                        if (E instanceof kw7) {
                            kw7Var3 = (kw7) E;
                        } else {
                            boolean z10 = E instanceof TLRPC.User;
                            long j = z10 ? ((TLRPC.User) E).id : -((TLRPC.Chat) E).id;
                            if (!hashMap.containsKey(Long.valueOf(j))) {
                                kw7 kw7Var5 = new kw7();
                                kw7Var5.e = true;
                                kw7Var5.d = j;
                                if (z10) {
                                    kw7Var5.d = ((TLRPC.User) E).id;
                                } else {
                                    kw7Var5.d = -((TLRPC.Chat) E).id;
                                }
                                kw7Var3 = kw7Var5;
                                z8 = true;
                                if (kw7Var3 == null) {
                                    sy5 K2 = sy5.K(this, view);
                                    K2.i = (byte) 3;
                                    kw7 kw7Var6 = kw7Var3;
                                    K2.m(R.drawable.msg_mute, new yv7(this, kw7Var6, view, z8, (byte) 2), fg6.M0(2131747539, null), kw7Var3.c <= 0 || kw7Var3.f, false);
                                    K2.m(R.drawable.msg_unmute, new yv7(this, kw7Var6, view, z8, (byte) 3), fg6.M0(2131747536, null), kw7Var6.c > 0 || kw7Var6.f, false);
                                    K2.m(R.drawable.msg_delete, new yv7(this, kw7Var6, view, i, (byte) 4), fg6.M0(2131751500, "DeleteException"), (z8 || kw7Var6.f) ? false : true, true);
                                    K2.Z(this.a.a1(view, false));
                                    K2.c0();
                                    return;
                                }
                                return;
                            }
                            kw7Var3 = (kw7) hashMap.get(Long.valueOf(j));
                        }
                        z8 = false;
                        if (kw7Var3 == null) {
                        }
                    }
                }
                if (this.a.getAdapter() != this.d) {
                    if (fw7Var == null) {
                        return;
                    }
                    if (fw7Var.g == null) {
                        int i4 = fw7Var.c;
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
                            xl3 xl3Var = new xl3(bundle);
                            xl3Var.E2 = new zv7(this);
                            presentFragment(xl3Var);
                            return;
                        }
                        if (i4 == 7) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                            String M0 = fg6.M0(2131747588, "NotificationsDeleteAllExceptionTitle");
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = M0;
                            wdVar.U = fg6.M0(2131747589, "NotificationsDeleteAllExceptionAlert");
                            alertDialog$Builder.j(fg6.M0(2131751556, "Delete"), new zv7(this));
                            alertDialog$Builder.g(fg6.M0(2131752563, "Cancel"), null);
                            showDialog(wdVar);
                            TextView textView = (TextView) wdVar.f(-1);
                            if (textView != null) {
                                qwb.X(textView, svb.q7, null);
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
                            final gg1 gg1Var = new gg1(this, b);
                            Pattern pattern = xj.a;
                            if (getParentActivity() != null) {
                                boolean x = xv7.n(i6).x(0L, null, false, false);
                                String[] strArr = {fg6.M0(2131747532, null), fg6.a0("MuteFor", null, 2131748056, fg6.G(1, "Hours", new Object[0])), fg6.a0("MuteFor", null, 2131748056, fg6.G(2, "Days", new Object[0])), null, fg6.M0(2131747533, null)};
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
                                            qwb.X(textView2, svb.q7, null);
                                            arrayList2 = arrayList5;
                                            qwb.x(textView2, drawable2, svb.p7, null, PorterDuff.Mode.MULTIPLY);
                                        } else {
                                            arrayList2 = arrayList5;
                                            z4 = z11;
                                            drawable = null;
                                            qwb.X(textView2, svb.j5, null);
                                            qwb.x(textView2, drawable2, svb.J5, null, PorterDuff.Mode.MULTIPLY);
                                        }
                                        er8.w(textView2, 1, 16.0f, 1, 1);
                                        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable2, drawable, drawable, drawable);
                                        textView2.setTag(Integer.valueOf(i7));
                                        textView2.setBackgroundDrawable(svb.M0(z4));
                                        int M = ul.M(24.0f);
                                        int M2 = ul.M(24.0f);
                                        int i8 = z4 ? 1 : 0;
                                        textView2.setPadding(M, i8, M2, i8);
                                        textView2.setSingleLine(true);
                                        textView2.setGravity(19);
                                        textView2.setCompoundDrawablePadding(ul.M(26.0f));
                                        textView2.setText(strArr[i7]);
                                        linearLayout.addView(textView2, n0f.r(-1, 48, 51));
                                        final ArrayList arrayList7 = arrayList6;
                                        final boolean z16 = x;
                                        arrayList3 = arrayList2;
                                        View.OnClickListener onClickListener = new View.OnClickListener(i6, z16, i5, this, arrayList3, arrayList7, gg1Var, alertDialog$Builder2) { // from class: yf
                                            public final /* synthetic */ int a;
                                            public final /* synthetic */ int b;
                                            public final /* synthetic */ NotificationsCustomSettingsActivity c;
                                            public final /* synthetic */ ArrayList d;
                                            public final /* synthetic */ ArrayList e;
                                            public final /* synthetic */ gg1 f;
                                            public final /* synthetic */ AlertDialog$Builder h;

                                            {
                                                this.b = i5;
                                                this.c = this;
                                                this.d = arrayList3;
                                                this.e = arrayList7;
                                                this.f = gg1Var;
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
                                                    xv7.n(i10).U(i11, 0);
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
                                                        xv7.n(i10).H(0L, i9, 0L);
                                                        xv7.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                    }
                                                    i9 = currentTime;
                                                    xv7.n(i10).H(0L, i9, 0L);
                                                    xv7.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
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
                                                if (i12 < 0 || !h41.a(notificationsCustomSettingsActivity)) {
                                                    return;
                                                }
                                                h41.z(notificationsCustomSettingsActivity, i12, 0, null).j();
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
                                String M02 = fg6.M0(2131747599, null);
                                wd wdVar2 = alertDialog$Builder2.a;
                                wdVar2.S = M02;
                                alertDialog$Builder2.n(linearLayout);
                                showDialog(wdVar2);
                                return;
                            }
                            return;
                        }
                        if (i4 == 3) {
                            if (view.isEnabled()) {
                                try {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, i2);
                                    presentFragment(new pw7(bundle2, getResourceProvider()));
                                    return;
                                } catch (Exception e) {
                                    if4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        }
                        if (fw7Var.a == 3) {
                            if (view.isEnabled()) {
                                showDialog(xj.t(getParentActivity(), 0L, 0L, this.s, new aw7(this, view, i, (byte) 0), null));
                                return;
                            }
                            return;
                        }
                        float f3 = 4.0f;
                        if (i4 == 2) {
                            if (view.isEnabled()) {
                                Activity parentActivity = getParentActivity();
                                aw7 aw7Var = new aw7(this, view, i, (byte) 1);
                                Pattern pattern2 = xj.a;
                                SharedPreferences sharedPreferences = qh7.s1(uic.t0).Z3;
                                int[] iArr2 = new int[1];
                                if (i2 == 1) {
                                    iArr2[0] = sharedPreferences.getInt("popupAll", 0);
                                } else if (i2 == 0) {
                                    iArr2[0] = sharedPreferences.getInt("popupGroup", 0);
                                } else {
                                    iArr2[0] = sharedPreferences.getInt("popupChannel", 0);
                                }
                                String[] strArr2 = {fg6.M0(2131747856, null), fg6.M0(2131747493, null), fg6.M0(2131747494, null), fg6.M0(2131754251, null)};
                                LinearLayout l = gu2.l(parentActivity, 1);
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(parentActivity);
                                int i9 = 0;
                                for (int i10 = 4; i9 < i10; i10 = 4) {
                                    l99 l99Var = new l99(parentActivity, null);
                                    l99Var.setTag(Integer.valueOf(i9));
                                    float f4 = f3;
                                    l99Var.setPadding(ul.M(f3), 0, ul.M(f4), 0);
                                    xj.a(l99Var, svb.g7, svb.E5, null);
                                    l99Var.b(strArr2[i9], iArr2[0] == i9);
                                    l.addView(l99Var);
                                    l99Var.setOnClickListener(new xf((Object) iArr2, i2, (Object) alertDialog$Builder3, (Object) aw7Var, (byte) 0));
                                    i9++;
                                    f3 = f4;
                                }
                                String M03 = fg6.M0(2131746773, null);
                                wd wdVar3 = alertDialog$Builder3.a;
                                wdVar3.S = M03;
                                alertDialog$Builder3.n(l);
                                alertDialog$Builder3.j(fg6.M0(2131752563, null), null);
                                showDialog(wdVar3);
                                return;
                            }
                            return;
                        }
                        if (i4 == 1) {
                            if (view.isEnabled()) {
                                String str = i2 == 1 ? "vibrate_messages" : i2 == 0 ? "vibrate_group" : i2 == 3 ? "vibrate_stories" : (i2 == 4 || i2 == 5) ? "vibrate_react" : "vibrate_channel";
                                showDialog(xj.V(getParentActivity(), 0L, 0L, str, new l86((Object) this, (Object) view, (Object) str, i, (byte) 15), null));
                                return;
                            }
                            return;
                        }
                        if (i4 == 4) {
                            if (view.isEnabled()) {
                                showDialog(xj.F(getParentActivity(), 0L, 0L, this.s, new aw7(this, view, i, (byte) 2), null));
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
                                    fw7Var.i = true;
                                    z7 = true;
                                } else {
                                    edit2.putBoolean("EnableAllStories", false);
                                    this.n = Boolean.FALSE;
                                    this.r = false;
                                    fw7Var.i = false;
                                    z7 = false;
                                }
                                if (view instanceof osb) {
                                    ((osb) view).setChecked(z7);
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
                                if (view instanceof osb) {
                                    ((osb) view).setChecked(!z6);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i4 == 103 || i4 == 104) {
                            Object[] objArr = !fg6.a0 ? f <= ((float) (view.getMeasuredWidth() - ul.M(76.0f))) : f >= ((float) ul.M(76.0f));
                            SharedPreferences notificationsSettings3 = getNotificationsSettings();
                            int i11 = fw7Var.c;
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
                            LinearLayout j2 = to9.j(context, 1);
                            boolean[] zArr = {notificationsSettings3.getBoolean(str3, false)};
                            l99[] l99VarArr = new l99[2];
                            int i12 = 0;
                            while (i12 < 2) {
                                l99 l99Var2 = new l99(context, getResourceProvider());
                                l99VarArr[i12] = l99Var2;
                                l99Var2.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
                                l99VarArr[i12].a(svb.x0(null, svb.g7, false), svb.x0(null, svb.E5, false));
                                l99VarArr[i12].b(fg6.M0(i12 == 0 ? 2131747524 : 2131747525, null), i12 == 0 ? !zArr[0] ? z9 : false : zArr[0]);
                                l99 l99Var3 = l99VarArr[i12];
                                int i13 = svb.i6;
                                qwb.R(l99Var3, svb.f0(svb.x0(null, i13, false), 2, -1), null, qwb.M(i13), null);
                                j2.addView(l99VarArr[i12]);
                                l99VarArr[i12].setOnClickListener(new oe((Object) zArr, i12, (Object) l99VarArr, (byte) 10));
                                i12++;
                                z9 = z9;
                            }
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                            String M04 = fg6.M0(2131747526, null);
                            wd wdVar4 = alertDialog$Builder4.a;
                            wdVar4.S = M04;
                            alertDialog$Builder4.n(j2);
                            alertDialog$Builder4.g(fg6.M0(2131752563, null), null);
                            alertDialog$Builder4.j(fg6.M0(2131745619, null), new gu((Object) this, (Object) notificationsSettings3, (Object) zArr, str3, (byte) 16));
                            showDialog(wdVar4);
                            return;
                        }
                        return;
                    }
                }
                adapter = this.a.getAdapter();
                hw7Var = this.d;
                if (adapter != hw7Var) {
                    Object E2 = hw7Var.E(i);
                    if (E2 instanceof kw7) {
                        arrayList = this.d.d;
                        kw7Var = (kw7) E2;
                        z3 = false;
                    } else {
                        boolean z19 = E2 instanceof TLRPC.User;
                        long j3 = z19 ? ((TLRPC.User) E2).id : -((TLRPC.Chat) E2).id;
                        if (hashMap.containsKey(Long.valueOf(j3))) {
                            kw7Var = (kw7) hashMap.get(Long.valueOf(j3));
                            z2 = false;
                        } else {
                            kw7 kw7Var7 = new kw7();
                            kw7Var7.d = j3;
                            if (z19) {
                                kw7Var7.d = ((TLRPC.User) E2).id;
                            } else {
                                kw7Var7.d = -((TLRPC.Chat) E2).id;
                            }
                            kw7Var = kw7Var7;
                            z2 = true;
                        }
                        arrayList = this.x;
                        z3 = z2;
                    }
                    z = z3;
                } else {
                    kw7Var = fw7Var.g;
                    if (kw7Var.f) {
                        return;
                    }
                    arrayList = this.x;
                    z = false;
                }
                kw7Var2 = kw7Var;
                ArrayList arrayList9 = arrayList;
                if (kw7Var2 != null) {
                    return;
                }
                long j4 = kw7Var2.d;
                je2 je2Var = new je2(context, this.currentAccount, null, true, new cw7(this, j4, xv7.n(this.currentAccount).x(j4, null, false, false), kw7Var2, z, i, arrayList9), getResourceProvider());
                je2Var.e(j4, 0L, null);
                je2Var.d(this, view, f, f2, false);
                return;
            }
        }
        fw7Var = null;
        boolean z92 = true;
        if (fw7Var == null) {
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
        hw7Var = this.d;
        if (adapter != hw7Var) {
        }
        kw7Var2 = kw7Var;
        ArrayList arrayList92 = arrayList;
        if (kw7Var2 != null) {
        }
    }

    public final void l0(kw7 kw7Var, View view) {
        this.simpleActionBar.x(true);
        p0(kw7Var, view, true);
    }

    public final void m0(kw7 kw7Var, View view) {
        this.simpleActionBar.x(true);
        p0(kw7Var, view, false);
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
                    kw7 kw7Var = new kw7();
                    kw7Var.d = longValue2;
                    arrayList10 = arrayList21;
                    ArrayList arrayList24 = arrayList12;
                    kw7Var.b = ez6.v("custom_", longValue2, notificationsSettings, false);
                    int intValue = ((Integer) next.getValue()).intValue();
                    kw7Var.c = intValue;
                    if (intValue != 0) {
                        Integer num = (Integer) all.get("notifyuntil_" + replace);
                        if (num != null) {
                            kw7Var.a = num.intValue();
                        }
                    }
                    if (ai3.B(longValue2)) {
                        int i5 = (int) (4294967295L & longValue2);
                        TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf(i5));
                        if (a1 == null) {
                            arrayList18.add(Integer.valueOf(i5));
                            longSparseArray.put(longValue2, kw7Var);
                        } else {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(a1.user_id));
                            if (X1 == null) {
                                arrayList16.add(Long.valueOf(a1.user_id));
                                longSparseArray.put(a1.user_id, kw7Var);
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
                        arrayList11.add(kw7Var);
                        arrayList12 = arrayList24;
                    } else if (ai3.D(longValue2)) {
                        TLRPC.User X12 = getMessagesController().X1(A2);
                        if (X12 == null) {
                            arrayList16.add(A2);
                            longSparseArray.put(longValue2, kw7Var);
                        } else if (X12.deleted) {
                            it = it2;
                            arrayList20 = arrayList22;
                            arrayList19 = arrayList9;
                            arrayList14 = arrayList8;
                            arrayList13 = arrayList7;
                            arrayList21 = arrayList10;
                            arrayList12 = arrayList24;
                        }
                        arrayList11.add(kw7Var);
                        arrayList12 = arrayList24;
                    } else {
                        long j2 = -longValue2;
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
                        if (M0 == null) {
                            arrayList17.add(Long.valueOf(j2));
                            longSparseArray.put(longValue2, kw7Var);
                        } else if (!M0.left && !M0.kicked && M0.migrated_to == null) {
                            if (!se2.T(M0) || M0.megagroup) {
                                arrayList12 = arrayList24;
                                arrayList12.add(kw7Var);
                            } else {
                                arrayList15.add(kw7Var);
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
                    kw7 kw7Var2 = new kw7();
                    kw7Var2.d = longValue;
                    kw7Var2.e = true;
                    kw7Var2.c = ((Boolean) next2.getValue()).booleanValue() ? 0 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (ai3.D(longValue)) {
                        TLRPC.User X13 = getMessagesController().X1(A);
                        if (X13 == null) {
                            arrayList16.add(A);
                            longSparseArray.put(longValue, kw7Var2);
                        } else if (!X13.deleted) {
                        }
                        arrayList6 = arrayList25;
                        arrayList6.add(kw7Var2);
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
            Collections.sort(arrayList, Comparator$-CC.comparingDouble(new bw7((byte) 0)));
            int max = Math.max(0, arrayList.size() - 6);
            while (max < arrayList.size()) {
                long n = ai3.n(((TLRPC.TL_topPeer) arrayList.get(max)).peer);
                if (!hashSet.contains(Long.valueOf(n))) {
                    kw7 kw7Var3 = new kw7();
                    kw7Var3.d = n;
                    kw7Var3.e = z;
                    kw7Var3.c = 0;
                    kw7Var3.f = z;
                    if (ai3.D(n)) {
                        TLRPC.User X14 = getMessagesController().X1(Long.valueOf(n));
                        if (X14 == null) {
                            arrayList16.add(Long.valueOf(n));
                            longSparseArray.put(n, kw7Var3);
                        }
                        arrayList5 = arrayList26;
                        arrayList5.add(0, kw7Var3);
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
                            if4.g(e, z2);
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
                            ul.e3(new e85(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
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
                        if4.g(e, z2);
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
                        ul.e3(new e85(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                    try {
                        getMessagesStorage().m0(arrayList16, arrayList3, false);
                    } catch (Exception e5) {
                        e = e5;
                        arrayList2 = arrayList28;
                        z2 = true;
                        if4.g(e, z2);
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
                        ul.e3(new e85(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
                if (arrayList17.isEmpty()) {
                    arrayList2 = arrayList28;
                } else {
                    gk7 messagesStorage = getMessagesStorage();
                    String join = TextUtils.join(",", arrayList17);
                    arrayList2 = arrayList28;
                    try {
                        messagesStorage.R(join, arrayList2);
                    } catch (Exception e6) {
                        e = e6;
                        z2 = true;
                        if4.g(e, z2);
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
                        ul.e3(new e85(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
            } catch (Exception e7) {
                e = e7;
                arrayList2 = arrayList28;
                arrayList3 = arrayList27;
                i = 0;
                z2 = true;
                if4.g(e, z2);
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
                ul.e3(new e85(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
            }
            size = arrayList2.size();
            for (i2 = i; i2 < size; i2++) {
                TLRPC.Chat chat = (TLRPC.Chat) arrayList2.get(i2);
                if (!chat.left && !chat.kicked && chat.migrated_to == null) {
                    kw7 kw7Var4 = (kw7) longSparseArray.get(-chat.id);
                    longSparseArray.remove(-chat.id);
                    if (kw7Var4 != null) {
                        if (!se2.T(chat) || chat.megagroup) {
                            arrayList12.add(kw7Var4);
                        } else {
                            arrayList15.add(kw7Var4);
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
                longSparseArray.remove(ai3.E(((TLRPC.EncryptedChat) arrayList4.get(i4)).id));
            }
            size4 = longSparseArray.size();
            while (i < size4) {
                if (ai3.y(longSparseArray.keyAt(i))) {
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
        ul.e3(new e85(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
    }

    public final void o0() {
        ArrayList arrayList;
        if (this.s == 3) {
            yw6.d0(this.currentAccount).P0(true);
            arrayList = new ArrayList(yw6.d0(this.currentAccount).j1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new sj7(this, arrayList, (byte) 23));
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
                str = uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? fg6.M0(2131744953, "SoundDefault") : ringtone.getTitle(getParentActivity());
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
            ef9 L = this.a.L(i);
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
        getNotificationCenter().n(this, yt7.h0);
        getNotificationCenter().n(this, yt7.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        b81 b81Var = this.b;
        if (b81Var != null) {
            b81Var.f();
        }
        getNotificationCenter().b(this, yt7.h0);
        getNotificationCenter().b(this, yt7.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            r0();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void p0(kw7 kw7Var, View view, boolean z) {
        String p = xv7.p(kw7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean j0 = j0(this.currentAccount, kw7Var.d);
        kw7Var.c = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0;
        if (kw7Var.f) {
            kw7Var.f = false;
            edit.putBoolean(f10.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(kw7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, kw7Var);
        } else if (j0) {
            edit.putBoolean(f10.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? bool == null || !bool.booleanValue() : bool != null && bool.booleanValue()) {
                f0(kw7Var, view);
                return;
            }
            edit.putBoolean(f10.i("stories_", p), !z).commit();
        }
        if (view instanceof ric) {
            ric ricVar = (ric) view;
            ricVar.f(kw7Var, null, ricVar.T);
        }
        getNotificationsController().c0(kw7Var.d, 0L, false);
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
            String M0 = fg6.M0(2131747519, null);
            fw7 fw7Var = new fw7(0, true);
            fw7Var.e = M0;
            arrayList4.add(fw7Var);
            if (i == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(fw7.b(101, fg6.M0(2131747514, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    arrayList4.add(fw7.b(yt7.m1, fg6.M0(2131747516, null), this.r && ((bool = this.n) == null || !bool.booleanValue())));
                }
                arrayList4.add(fw7.d(-1, fg6.M0(2131744317, null)));
            } else if (i == 4 || i == 5) {
                this.messagesRow = arrayList4.size();
                String M02 = fg6.M0(2131747515, null);
                String M03 = fg6.M0(!notificationsSettings.getBoolean("EnableReactionsMessages", true) ? 2131747521 : notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false) ? 2131747523 : 2131747522, null);
                boolean z2 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                fw7 fw7Var2 = new fw7(6, true);
                fw7Var2.c = yt7.n1;
                fw7Var2.d = R.drawable.msg_markunread;
                fw7Var2.e = M02;
                fw7Var2.f = M03;
                fw7Var2.i = z2;
                arrayList4.add(fw7Var2);
                this.storiesRow = arrayList4.size();
                String M04 = fg6.M0(2131747512, null);
                String M05 = fg6.M0(!notificationsSettings.getBoolean("EnableReactionsStories", true) ? 2131747521 : notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false) ? 2131747523 : 2131747522, null);
                boolean z3 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                fw7 fw7Var3 = new fw7(6, true);
                fw7Var3.c = yt7.o1;
                fw7Var3.d = R.drawable.msg_stories_saved;
                fw7Var3.e = M04;
                fw7Var3.f = M05;
                fw7Var3.i = z3;
                arrayList4.add(fw7Var3);
                arrayList4.add(fw7.d(-1, null));
            } else {
                int i2 = i == 1 ? 2131747513 : i == 0 ? 2131747517 : 2131747518;
                this.showRow = arrayList4.size();
                arrayList4.add(fw7.b(100, fg6.M0(i2, null), getNotificationsController().v(i)));
                arrayList4.add(fw7.d(-1, null));
            }
            String M06 = fg6.M0(2131745656, null);
            fw7 fw7Var4 = new fw7(0, true);
            fw7Var4.e = M06;
            arrayList4.add(fw7Var4);
            arrayList4.size();
            if (i == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(fw7.b(0, fg6.M0(2131747608, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
            } else if (i == 4 || i == 5) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(fw7.b(0, fg6.M0(2131747608, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            } else {
                boolean z4 = i != 0 ? i != 1 ? i != 2 ? false : notificationsSettings.getBoolean("EnablePreviewChannel", true) : notificationsSettings.getBoolean("EnablePreviewAll", true) : notificationsSettings.getBoolean("EnablePreviewGroup", true);
                this.previewRow = arrayList4.size();
                arrayList4.add(fw7.b(0, fg6.M0(2131748281, null), z4));
            }
            this.soundRow = arrayList4.size();
            String M07 = fg6.M0(2131744956, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M08 = fg6.M0(2131744953, "SoundDefault");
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
                string = c == null ? fg6.M0(2131751637, "CustomSound") : pw7.g0(c, df4.C(c));
            } else if (string.equals("NoSound")) {
                string = fg6.M0(2131747830, "NoSound");
            } else if (string.equals("Default")) {
                string = fg6.M0(2131744953, "SoundDefault");
            }
            arrayList4.add(fw7.c(3, M07, string));
            if (this.H) {
                this.lightColorRow = arrayList4.size();
                String M09 = fg6.M0(2131748733, "LedColor");
                int g0 = g0();
                fw7 fw7Var5 = new fw7(3, true);
                fw7Var5.e = M09;
                fw7Var5.h = g0;
                arrayList4.add(fw7Var5);
                int i3 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? notificationsSettings.getInt("vibrate_react", 0) : 0 : notificationsSettings.getInt("vibrate_stories", 0) : notificationsSettings.getInt("vibrate_channel", 0) : notificationsSettings.getInt("vibrate_messages", 0) : notificationsSettings.getInt("vibrate_group", 0);
                this.vibrateRow = arrayList4.size();
                String M010 = fg6.M0(2131743211, "Vibrate");
                int[] iArr = this.E;
                arrayList4.add(fw7.c(1, M010, fg6.M0(iArr[Utilities.j(i3, iArr.length - 1, 0)], null)));
                if (i == 1 || i == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(fw7.c(2, fg6.M0(2131746773, "PopupNotification"), h0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(fw7.c(4, fg6.M0(2131747581, "NotificationsImportance"), i0()));
                String M011 = fg6.M0(2131747520, null);
                fw7 fw7Var6 = new fw7(8, true);
                fw7Var6.e = M011;
                fw7Var6.d = 0;
                arrayList4.add(fw7Var6);
            } else {
                String M012 = fg6.M0(2131747511, null);
                fw7 fw7Var7 = new fw7(8, true);
                fw7Var7.e = M012;
                fw7Var7.d = 1;
                arrayList4.add(fw7Var7);
            }
            arrayList4.size();
            arrayList4.add(fw7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i != 4 && i != 5) {
            if (i != -1) {
                this.addExceptionRow = arrayList4.size();
                String M013 = fg6.M0(2131747598, "NotificationsAddAnException");
                fw7 fw7Var8 = new fw7(7, true);
                fw7Var8.c = 6;
                fw7Var8.d = R.drawable.msg_contact_add;
                fw7Var8.e = M013;
                arrayList4.add(fw7Var8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i4 = 0; i4 < this.w.size(); i4++) {
                    kw7 kw7Var = (kw7) this.w.get(i4);
                    fw7 fw7Var9 = new fw7(2, true);
                    fw7Var9.g = kw7Var;
                    arrayList4.add(fw7Var9);
                }
            }
            if (this.x != null) {
                for (int i5 = 0; i5 < this.x.size(); i5++) {
                    kw7 kw7Var2 = (kw7) this.x.get(i5);
                    fw7 fw7Var10 = new fw7(2, true);
                    fw7Var10.g = kw7Var2;
                    arrayList4.add(fw7Var10);
                }
            }
            arrayList4.size();
            if (i != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(fw7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M014 = fg6.M0(2131747590, "NotificationsDeleteAllException");
                fw7 fw7Var11 = new fw7(7, true);
                fw7Var11.c = 7;
                fw7Var11.d = 0;
                fw7Var11.e = M014;
                arrayList4.add(fw7Var11);
            }
        }
        b81 b81Var = this.b;
        if (b81Var != null) {
            if (z) {
                b81Var.E(arrayList, arrayList4);
            } else {
                b81Var.f();
            }
        }
    }

    public final void r0() {
        int hiddenChildCount;
        View X;
        try {
            if (this.a != null) {
                int x0 = svb.x0(null, svb.y6, false);
                int x02 = svb.x0(null, svb.Xl, false);
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        ce9 ce9Var = this.a;
                        hiddenChildCount = i == 1 ? ce9Var.getHiddenChildCount() : i == 2 ? ce9Var.getCachedChildCount() : ce9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            X = this.a.getChildAt(i2);
                        } else {
                            ce9 ce9Var2 = this.a;
                            X = i == 1 ? ce9Var2.X(i2) : i == 2 ? ce9Var2.Q(i2) : ce9Var2.P(i2);
                        }
                        if (X instanceof ric) {
                            ric ricVar = (ric) X;
                            ricVar.b0 = true;
                            ricVar.R = x0;
                            ricVar.S = x02;
                            if (i != 0) {
                                ((ric) X).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
