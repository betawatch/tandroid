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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements a38 {
    public final int[] H;
    public final int[] I;
    public final int[] J;
    public boolean K;
    public final ArrayList L;
    public final ArrayList M;
    public oo9 a;
    public int addExceptionRow;
    public v91 b;
    public w94 c;
    public n58 d;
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
        this.H = new int[]{2131743062, 2131744922, 2131743061, 2131748362, 2131747386};
        this.I = new int[]{2131747746, 2131747383, 2131747384, 2131754219};
        this.J = new int[]{2131747448, 2131747444, 2131747444, 2131747446, 2131747447, 2131747446};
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
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.s = i;
        this.w = arrayList2;
        this.x = arrayList;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                q58 q58Var = (q58) this.x.get(i2);
                this.y.put(Long.valueOf(q58Var.d), q58Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                q58 q58Var2 = (q58) this.w.get(i3);
                this.y.put(Long.valueOf(q58Var2.d), q58Var2);
            }
        }
        if (z) {
            w0();
        }
    }

    public static boolean l0(int i, long j) {
        SharedPreferences sharedPreferences = kq7.w1(i).c4;
        StringBuilder sb = new StringBuilder("stories_");
        sb.append(j);
        return sharedPreferences.contains(sb.toString()) ? qz6.x("stories_", j, sharedPreferences, true) : sharedPreferences.contains("EnableAllStories") ? sharedPreferences.getBoolean("EnableAllStories", true) : r0(i, j);
    }

    public static boolean r0(int i, long j) {
        ArrayList arrayList = new ArrayList(q57.e0(i).m1);
        Collections.sort(arrayList, Comparator$-CC.comparingDouble(new g58((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (dm3.n(((t9c) arrayList.get(i3)).peer) == j) {
                i2 = i3;
            }
        }
        return i2 >= 0 && i2 >= arrayList.size() + (-5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.Z6));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        n4b n4bVar = this.simpleActionBar;
        if (this.s == -1) {
            n4bVar.setTitle(qo6.M0(2131747477, "NotificationsExceptions"));
        } else {
            n4bVar.setTitle(qo6.M0(2131747489, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 12));
        ArrayList arrayList = this.x;
        byte b2 = 18;
        if (arrayList != null && !arrayList.isEmpty()) {
            u4b a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
            a.N();
            a.H0 = new h40(this, b2);
            a.setSearchFieldHint(qo6.M0(2131745398, "Search"));
        }
        this.d = new n58(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        w94 w94Var = new w94(context, null);
        this.c = w94Var;
        w94Var.setTextSize(18);
        this.c.setText(qo6.M0(2131747780, "NoExceptions"));
        this.c.c();
        oo9 oo9Var = new oo9(context, null);
        this.a = oo9Var;
        oo9Var.z1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new xh6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, tzg.c(-1.0f, -1));
        frameLayout.addView(this.c, tzg.c(-1.0f, -1));
        oo9 oo9Var2 = this.a;
        v91 v91Var = new v91(this, context, b);
        this.b = v91Var;
        oo9Var2.setAdapter(v91Var);
        this.a.setOnItemClickListener(new tt6(this, context, (byte) 14));
        i58 i58Var = new i58(this);
        i58Var.c = (short) 150;
        i58Var.e = (short) 350;
        i58Var.f = (short) 0;
        i58Var.g = (short) 0;
        i58Var.d = (short) 0;
        i58Var.C = false;
        i58Var.i = new OvershootInterpolator(1.1f);
        i58Var.o = d93.h;
        i58Var.m = false;
        this.a.setItemAnimator(i58Var);
        this.a.setOnScrollListener(new bk7(this, (byte) 3));
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != e38.h0) {
            if (i == e38.U0) {
                w0();
            }
        } else {
            v91 v91Var = this.b;
            if (v91Var != null) {
                v91Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        be2 be2Var = new be2(this, (byte) 5);
        arrayList.add(new ssd(this.a, 16, new Class[]{or5.class, lod.class, nod.class, fqd.class, jfe.class, p48.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        int i = ord.G6;
        arrayList.add(new ssd(this.a, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i));
        int i2 = ord.H6;
        arrayList.add(new ssd(this.a, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.a, 0, new Class[]{jfe.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, be2Var, ord.h6));
        arrayList.add(new ssd(this.a, 0, new Class[]{p48.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.a, 0, new Class[]{p48.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.a, 262144, new Class[]{hod.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.o6));
        arrayList.add(new ssd(this.a, 262144, new Class[]{hod.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.j7));
        arrayList.add(new ssd(this.a, 262144, new Class[]{hod.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.p6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m0() {
        boolean v;
        l58 l58Var;
        int i;
        int i2;
        ArrayList arrayList;
        boolean isEmpty = this.x.isEmpty();
        int i3 = this.s;
        if (isEmpty || i3 == 3) {
            int childCount = this.a.getChildCount();
            ArrayList arrayList2 = new ArrayList();
            byte b = 0;
            if (i3 == 3) {
                Boolean bool = this.n;
                v = bool == null || bool.booleanValue() || !((arrayList = this.x) == null || arrayList.isEmpty());
            } else {
                v = getNotificationsController().v(i3);
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.a.getChildAt(i4);
                yn9 yn9Var = (yn9) this.a.W(childAt);
                this.a.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    ArrayList arrayList3 = this.M;
                    if (U < arrayList3.size()) {
                        l58Var = (l58) arrayList3.get(U);
                        boolean z = (l58Var == null && ((i2 = l58Var.c) == 102 || i2 == 101 || i2 == 100)) ? true : v;
                        i = yn9Var.f;
                        View view = yn9Var.a;
                        if (i != 0) {
                            ((or5) view).a(arrayList2, z);
                        } else if (i == 1) {
                            ((lod) view).e(arrayList2, z);
                        } else if (i == 3) {
                            ((nod) view).a(arrayList2, z);
                        } else if (i == 5) {
                            ((fqd) view).a(arrayList2, z);
                        }
                    }
                }
                l58Var = null;
                if (l58Var == null) {
                }
                i = yn9Var.f;
                View view2 = yn9Var.a;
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
            this.e.addListener(new j58(this, b));
            this.e.setDuration(150L);
            this.e.start();
        }
    }

    public final void n0(q58 q58Var, View view) {
        String p = c58.p(q58Var.d, 0L, false);
        getNotificationsSettings().edit().remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(q58Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(q58Var);
        }
        if (r0(this.currentAccount, q58Var.d)) {
            q58Var.f = true;
            q58Var.c = 0;
            this.w.add(q58Var);
        }
        if (view instanceof jfe) {
            jfe jfeVar = (jfe) view;
            jfeVar.f(q58Var, null, jfeVar.W);
        }
        getNotificationsController().c0(q58Var.d, 0L, false);
        y0(true);
    }

    public final int o0() {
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
            if (nod.f[i3] == i) {
                return nod.e[i3];
            }
        }
        return i;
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
                str = uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? qo6.M0(2131744807, "SoundDefault") : ringtone.getTitle(getParentActivity());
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
            pp9 N = this.a.N(i);
            if (N != null) {
                this.b.t(N, i);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        y0(true);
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
        y0(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, e38.h0);
        getNotificationCenter().n(this, e38.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        v91 v91Var = this.b;
        if (v91Var != null) {
            v91Var.f();
        }
        getNotificationCenter().b(this, e38.h0);
        getNotificationCenter().b(this, e38.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            z0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final String p0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? 0 : getNotificationsSettings().getInt("popupChannel", 0) : getNotificationsSettings().getInt("popupAll", 0) : getNotificationsSettings().getInt("popupGroup", 0);
        int[] iArr = this.I;
        return qo6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
    }

    public final String q0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? getNotificationsSettings().getInt("priority_react", 1) : 1 : getNotificationsSettings().getInt("priority_stories", 1) : getNotificationsSettings().getInt("priority_channel", 1) : getNotificationsSettings().getInt("priority_messages", 1) : getNotificationsSettings().getInt("priority_group", 1);
        int[] iArr = this.J;
        return qo6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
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
    public final void s0(Context context, View view, int i, float f, float f2) {
        l58 l58Var;
        int i2;
        to9 adapter;
        n58 n58Var;
        q58 q58Var;
        ArrayList arrayList;
        boolean z;
        q58 q58Var2;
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
        q58 q58Var3;
        boolean z8;
        q58 q58Var4;
        if (getParentActivity() == null) {
            return;
        }
        if (this.a.getAdapter() == this.b && i >= 0) {
            ArrayList arrayList4 = this.M;
            if (i < arrayList4.size()) {
                l58Var = (l58) arrayList4.get(i);
                boolean z9 = true;
                if (l58Var == null && l58Var.a == 8) {
                    this.K = !this.K;
                    y0(true);
                    return;
                }
                byte b = 3;
                i2 = this.s;
                if (i2 != 3 && l58Var != null && (q58Var4 = l58Var.g) != null) {
                    y66 K = y66.K(this, view);
                    K.i = (byte) 3;
                    K.m(R.drawable.msg_mute, new d58(this, q58Var4, view, i, (byte) 5), qo6.M0(2131747429, null), q58Var4.c <= 0 || q58Var4.f, false);
                    K.m(R.drawable.msg_unmute, new d58(this, q58Var4, view, i, (byte) 0), qo6.M0(2131747426, null), q58Var4.c > 0 || q58Var4.f, false);
                    K.m(R.drawable.msg_delete, new d58(this, q58Var4, view, i, (byte) 1), qo6.M0(2131751465, "DeleteException"), !q58Var4.f, true);
                    K.Z(this.a.c1(view, false));
                    K.c0();
                    return;
                }
                HashMap hashMap = this.y;
                if (i2 == 3) {
                    to9 adapter2 = this.a.getAdapter();
                    n58 n58Var2 = this.d;
                    if (adapter2 == n58Var2) {
                        Object E = n58Var2.E(i);
                        if (E instanceof q58) {
                            q58Var3 = (q58) E;
                        } else {
                            boolean z10 = E instanceof TLRPC.User;
                            long j = z10 ? ((TLRPC.User) E).id : -((TLRPC.Chat) E).id;
                            if (!hashMap.containsKey(Long.valueOf(j))) {
                                q58 q58Var5 = new q58();
                                q58Var5.e = true;
                                q58Var5.d = j;
                                if (z10) {
                                    q58Var5.d = ((TLRPC.User) E).id;
                                } else {
                                    q58Var5.d = -((TLRPC.Chat) E).id;
                                }
                                q58Var3 = q58Var5;
                                z8 = true;
                                if (q58Var3 == null) {
                                    y66 K2 = y66.K(this, view);
                                    K2.i = (byte) 3;
                                    q58 q58Var6 = q58Var3;
                                    K2.m(R.drawable.msg_mute, new d58(this, q58Var6, view, z8, (byte) 2), qo6.M0(2131747429, null), q58Var3.c <= 0 || q58Var3.f, false);
                                    K2.m(R.drawable.msg_unmute, new d58(this, q58Var6, view, z8, (byte) 3), qo6.M0(2131747426, null), q58Var6.c > 0 || q58Var6.f, false);
                                    K2.m(R.drawable.msg_delete, new d58(this, q58Var6, view, i, (byte) 4), qo6.M0(2131751465, "DeleteException"), (z8 || q58Var6.f) ? false : true, true);
                                    K2.Z(this.a.c1(view, false));
                                    K2.c0();
                                    return;
                                }
                                return;
                            }
                            q58Var3 = (q58) hashMap.get(Long.valueOf(j));
                        }
                        z8 = false;
                        if (q58Var3 == null) {
                        }
                    }
                }
                if (this.a.getAdapter() != this.d) {
                    if (l58Var == null) {
                        return;
                    }
                    if (l58Var.g == null) {
                        int i4 = l58Var.c;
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
                            zp3 zp3Var = new zp3(bundle);
                            zp3Var.H2 = new e58(this);
                            presentFragment(zp3Var);
                            return;
                        }
                        if (i4 == 7) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                            String M0 = qo6.M0(2131747478, "NotificationsDeleteAllExceptionTitle");
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            dfVar.X = qo6.M0(2131747479, "NotificationsDeleteAllExceptionAlert");
                            alertDialog$Builder.j(qo6.M0(2131751521, "Delete"), new e58(this));
                            alertDialog$Builder.g(qo6.M0(2131752532, "Cancel"), null);
                            showDialog(dfVar);
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                qsd.X(textView, ord.k7, null);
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
                                y0(true);
                                boolean z14 = this.h;
                                if (z14 != (this.n == null) && this.a != null && this.b != null) {
                                    this.h = !z14;
                                    y0(true);
                                }
                                m0();
                                return;
                            }
                            if (!v) {
                                getNotificationsController().U(i2, 0);
                                y0(true);
                                return;
                            }
                            ArrayList arrayList5 = this.x;
                            ArrayList arrayList6 = this.w;
                            final int i6 = this.currentAccount;
                            final yh1 yh1Var = new yh1(this, b);
                            Pattern pattern = dl.a;
                            if (getParentActivity() != null) {
                                boolean x = c58.n(i6).x(0L, null, false, false);
                                String[] strArr = {qo6.M0(2131747422, null), qo6.a0("MuteFor", null, 2131747946, qo6.G(1, "Hours", new Object[0])), qo6.a0("MuteFor", null, 2131747946, qo6.G(2, "Days", new Object[0])), null, qo6.M0(2131747423, null)};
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
                                            qsd.X(textView2, ord.k7, null);
                                            arrayList2 = arrayList5;
                                            qsd.x(textView2, drawable2, ord.j7, null, PorterDuff.Mode.MULTIPLY);
                                        } else {
                                            arrayList2 = arrayList5;
                                            z4 = z11;
                                            drawable = null;
                                            qsd.X(textView2, ord.d5, null);
                                            qsd.x(textView2, drawable2, ord.D5, null, PorterDuff.Mode.MULTIPLY);
                                        }
                                        g19.x(textView2, 1, 16.0f, 1, 1);
                                        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable2, drawable, drawable, drawable);
                                        textView2.setTag(Integer.valueOf(i7));
                                        textView2.setBackgroundDrawable(ord.L0(z4));
                                        int M = an.M(24.0f);
                                        int M2 = an.M(24.0f);
                                        int i8 = z4 ? 1 : 0;
                                        textView2.setPadding(M, i8, M2, i8);
                                        textView2.setSingleLine(true);
                                        textView2.setGravity(19);
                                        textView2.setCompoundDrawablePadding(an.M(26.0f));
                                        textView2.setText(strArr[i7]);
                                        linearLayout.addView(textView2, tzg.r(-1, 48, 51));
                                        final ArrayList arrayList7 = arrayList6;
                                        final boolean z16 = x;
                                        arrayList3 = arrayList2;
                                        View.OnClickListener onClickListener = new View.OnClickListener(i6, z16, i5, this, arrayList3, arrayList7, yh1Var, alertDialog$Builder2) { // from class: eh
                                            public final /* synthetic */ int a;
                                            public final /* synthetic */ int b;
                                            public final /* synthetic */ NotificationsCustomSettingsActivity c;
                                            public final /* synthetic */ ArrayList d;
                                            public final /* synthetic */ ArrayList e;
                                            public final /* synthetic */ yh1 f;
                                            public final /* synthetic */ AlertDialog$Builder h;

                                            {
                                                this.b = i5;
                                                this.c = this;
                                                this.d = arrayList3;
                                                this.e = arrayList7;
                                                this.f = yh1Var;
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
                                                    c58.n(i10).U(i11, 0);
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
                                                        c58.n(i10).H(0L, i9, 0L);
                                                        c58.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                    }
                                                    i9 = currentTime;
                                                    c58.n(i10).H(0L, i9, 0L);
                                                    c58.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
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
                                                if (i12 < 0 || !x51.a(notificationsCustomSettingsActivity)) {
                                                    return;
                                                }
                                                x51.z(notificationsCustomSettingsActivity, i12, 0, null).j();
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
                                String M02 = qo6.M0(2131747489, null);
                                df dfVar2 = alertDialog$Builder2.a;
                                dfVar2.V = M02;
                                alertDialog$Builder2.n(linearLayout);
                                showDialog(dfVar2);
                                return;
                            }
                            return;
                        }
                        if (i4 == 3) {
                            if (view.isEnabled()) {
                                try {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, i2);
                                    presentFragment(new v58(bundle2, getResourceProvider()));
                                    return;
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        }
                        if (l58Var.a == 3) {
                            if (view.isEnabled()) {
                                showDialog(dl.t(getParentActivity(), 0L, 0L, this.s, new f58(this, view, i, (byte) 0), null));
                                return;
                            }
                            return;
                        }
                        float f3 = 4.0f;
                        if (i4 == 2) {
                            if (view.isEnabled()) {
                                Activity parentActivity = getParentActivity();
                                f58 f58Var = new f58(this, view, i, (byte) 1);
                                Pattern pattern2 = dl.a;
                                SharedPreferences sharedPreferences = kq7.w1(mfe.w0).c4;
                                int[] iArr2 = new int[1];
                                if (i2 == 1) {
                                    iArr2[0] = sharedPreferences.getInt("popupAll", 0);
                                } else if (i2 == 0) {
                                    iArr2[0] = sharedPreferences.getInt("popupGroup", 0);
                                } else {
                                    iArr2[0] = sharedPreferences.getInt("popupChannel", 0);
                                }
                                String[] strArr2 = {qo6.M0(2131747746, null), qo6.M0(2131747383, null), qo6.M0(2131747384, null), qo6.M0(2131754219, null)};
                                LinearLayout m = kl4.m(parentActivity, 1);
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(parentActivity);
                                int i9 = 0;
                                for (int i10 = 4; i9 < i10; i10 = 4) {
                                    yj9 yj9Var = new yj9(parentActivity, null);
                                    yj9Var.setTag(Integer.valueOf(i9));
                                    float f4 = f3;
                                    yj9Var.setPadding(an.M(f3), 0, an.M(f4), 0);
                                    dl.a(yj9Var, ord.a7, ord.y5, null);
                                    yj9Var.b(strArr2[i9], iArr2[0] == i9);
                                    m.addView(yj9Var);
                                    yj9Var.setOnClickListener(new dh((Object) iArr2, i2, (Object) alertDialog$Builder3, (Object) f58Var, (byte) 0));
                                    i9++;
                                    f3 = f4;
                                }
                                String M03 = qo6.M0(2131746662, null);
                                df dfVar3 = alertDialog$Builder3.a;
                                dfVar3.V = M03;
                                alertDialog$Builder3.n(m);
                                alertDialog$Builder3.j(qo6.M0(2131752532, null), null);
                                showDialog(dfVar3);
                                return;
                            }
                            return;
                        }
                        if (i4 == 1) {
                            if (view.isEnabled()) {
                                String str = i2 == 1 ? "vibrate_messages" : i2 == 0 ? "vibrate_group" : i2 == 3 ? "vibrate_stories" : (i2 == 4 || i2 == 5) ? "vibrate_react" : "vibrate_channel";
                                showDialog(dl.V(getParentActivity(), 0L, 0L, str, new wg6((Object) this, (Object) view, (Object) str, i, (byte) 14), null));
                                return;
                            }
                            return;
                        }
                        if (i4 == 4) {
                            if (view.isEnabled()) {
                                showDialog(dl.F(getParentActivity(), 0L, 0L, this.s, new f58(this, view, i, (byte) 2), null));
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
                                    l58Var.i = true;
                                    z7 = true;
                                } else {
                                    edit2.putBoolean("EnableAllStories", false);
                                    this.n = Boolean.FALSE;
                                    this.r = false;
                                    l58Var.i = false;
                                    z7 = false;
                                }
                                if (view instanceof lod) {
                                    ((lod) view).setChecked(z7);
                                }
                                edit2.commit();
                                boolean z17 = this.r;
                                boolean z18 = this.h;
                                if (z17 != z18 && this.a != null && this.b != null) {
                                    this.h = !z18;
                                    y0(true);
                                }
                                getNotificationsController().b0(i2);
                                m0();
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
                                if (view instanceof lod) {
                                    ((lod) view).setChecked(!z6);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i4 == 103 || i4 == 104) {
                            Object[] objArr = !qo6.a0 ? f <= ((float) (view.getMeasuredWidth() - an.M(76.0f))) : f >= ((float) an.M(76.0f));
                            SharedPreferences notificationsSettings3 = getNotificationsSettings();
                            int i11 = l58Var.c;
                            if (objArr == true) {
                                String str2 = i11 == 103 ? "EnableReactionsMessages" : "EnableReactionsStories";
                                SharedPreferences.Editor edit4 = notificationsSettings3.edit();
                                edit4.putBoolean(str2, !notificationsSettings3.getBoolean(str2, true));
                                edit4.apply();
                                y0(true);
                                getNotificationsController().b0(i2);
                                return;
                            }
                            String str3 = i11 == 103 ? "EnableReactionsMessagesContacts" : "EnableReactionsStoriesContacts";
                            LinearLayout j2 = de9.j(context, 1);
                            boolean[] zArr = {notificationsSettings3.getBoolean(str3, false)};
                            yj9[] yj9VarArr = new yj9[2];
                            int i12 = 0;
                            while (i12 < 2) {
                                yj9 yj9Var2 = new yj9(context, getResourceProvider());
                                yj9VarArr[i12] = yj9Var2;
                                yj9Var2.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                                yj9VarArr[i12].a(ord.v0(null, ord.a7, false), ord.v0(null, ord.y5, false));
                                yj9VarArr[i12].b(qo6.M0(i12 == 0 ? 2131747414 : 2131747415, null), i12 == 0 ? !zArr[0] ? z9 : false : zArr[0]);
                                yj9 yj9Var3 = yj9VarArr[i12];
                                int i13 = ord.c6;
                                qsd.R(yj9Var3, ord.d0(ord.v0(null, i13, false), 2, -1), null, qsd.M(i13), null);
                                j2.addView(yj9VarArr[i12]);
                                yj9VarArr[i12].setOnClickListener(new vf((Object) zArr, i12, (Object) yj9VarArr, (byte) 10));
                                i12++;
                                z9 = z9;
                            }
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                            String M04 = qo6.M0(2131747416, null);
                            df dfVar4 = alertDialog$Builder4.a;
                            dfVar4.V = M04;
                            alertDialog$Builder4.n(j2);
                            alertDialog$Builder4.g(qo6.M0(2131752532, null), null);
                            alertDialog$Builder4.j(qo6.M0(2131745508, null), new mv((Object) this, (Object) notificationsSettings3, (Object) zArr, str3, (byte) 16));
                            showDialog(dfVar4);
                            return;
                        }
                        return;
                    }
                }
                adapter = this.a.getAdapter();
                n58Var = this.d;
                if (adapter != n58Var) {
                    Object E2 = n58Var.E(i);
                    if (E2 instanceof q58) {
                        arrayList = this.d.d;
                        q58Var = (q58) E2;
                        z3 = false;
                    } else {
                        boolean z19 = E2 instanceof TLRPC.User;
                        long j3 = z19 ? ((TLRPC.User) E2).id : -((TLRPC.Chat) E2).id;
                        if (hashMap.containsKey(Long.valueOf(j3))) {
                            q58Var = (q58) hashMap.get(Long.valueOf(j3));
                            z2 = false;
                        } else {
                            q58 q58Var7 = new q58();
                            q58Var7.d = j3;
                            if (z19) {
                                q58Var7.d = ((TLRPC.User) E2).id;
                            } else {
                                q58Var7.d = -((TLRPC.Chat) E2).id;
                            }
                            q58Var = q58Var7;
                            z2 = true;
                        }
                        arrayList = this.x;
                        z3 = z2;
                    }
                    z = z3;
                } else {
                    q58Var = l58Var.g;
                    if (q58Var.f) {
                        return;
                    }
                    arrayList = this.x;
                    z = false;
                }
                q58Var2 = q58Var;
                ArrayList arrayList9 = arrayList;
                if (q58Var2 != null) {
                    return;
                }
                long j4 = q58Var2.d;
                pg2 pg2Var = new pg2(context, this.currentAccount, null, true, new h58(this, j4, c58.n(this.currentAccount).x(j4, null, false, false), q58Var2, z, i, arrayList9), getResourceProvider());
                pg2Var.e(j4, 0L, null);
                pg2Var.d(this, view, f, f2, false);
                return;
            }
        }
        l58Var = null;
        boolean z92 = true;
        if (l58Var == null) {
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
        n58Var = this.d;
        if (adapter != n58Var) {
        }
        q58Var2 = q58Var;
        ArrayList arrayList92 = arrayList;
        if (q58Var2 != null) {
        }
    }

    public final void t0(q58 q58Var, View view) {
        this.simpleActionBar.y(true);
        x0(q58Var, view, true);
    }

    public final void u0(q58 q58Var, View view) {
        this.simpleActionBar.y(true);
        x0(q58Var, view, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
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
    public final void v0(ArrayList arrayList) {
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
                    q58 q58Var = new q58();
                    q58Var.d = longValue2;
                    arrayList10 = arrayList21;
                    ArrayList arrayList24 = arrayList12;
                    q58Var.b = qz6.x("custom_", longValue2, notificationsSettings, false);
                    int intValue = ((Integer) next.getValue()).intValue();
                    q58Var.c = intValue;
                    if (intValue != 0) {
                        Integer num = (Integer) all.get("notifyuntil_" + replace);
                        if (num != null) {
                            q58Var.a = num.intValue();
                        }
                    }
                    if (dm3.B(longValue2)) {
                        int i5 = (int) (4294967295L & longValue2);
                        TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf(i5));
                        if (c1 == null) {
                            arrayList18.add(Integer.valueOf(i5));
                            longSparseArray.put(longValue2, q58Var);
                        } else {
                            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(c1.user_id));
                            if (b2 == null) {
                                arrayList16.add(Long.valueOf(c1.user_id));
                                longSparseArray.put(c1.user_id, q58Var);
                            } else if (b2.deleted) {
                                it = it2;
                                arrayList20 = arrayList22;
                                arrayList19 = arrayList9;
                                arrayList14 = arrayList8;
                                arrayList13 = arrayList7;
                                arrayList21 = arrayList10;
                                arrayList12 = arrayList24;
                            }
                        }
                        arrayList11.add(q58Var);
                        arrayList12 = arrayList24;
                    } else if (dm3.D(longValue2)) {
                        TLRPC.User b22 = getMessagesController().b2(A2);
                        if (b22 == null) {
                            arrayList16.add(A2);
                            longSparseArray.put(longValue2, q58Var);
                        } else if (b22.deleted) {
                            it = it2;
                            arrayList20 = arrayList22;
                            arrayList19 = arrayList9;
                            arrayList14 = arrayList8;
                            arrayList13 = arrayList7;
                            arrayList21 = arrayList10;
                            arrayList12 = arrayList24;
                        }
                        arrayList11.add(q58Var);
                        arrayList12 = arrayList24;
                    } else {
                        long j2 = -longValue2;
                        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j2));
                        if (O0 == null) {
                            arrayList17.add(Long.valueOf(j2));
                            longSparseArray.put(longValue2, q58Var);
                        } else if (!O0.left && !O0.kicked && O0.migrated_to == null) {
                            if (!yg2.T(O0) || O0.megagroup) {
                                arrayList12 = arrayList24;
                                arrayList12.add(q58Var);
                            } else {
                                arrayList15.add(q58Var);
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
                    q58 q58Var2 = new q58();
                    q58Var2.d = longValue;
                    q58Var2.e = true;
                    q58Var2.c = ((Boolean) next2.getValue()).booleanValue() ? 0 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (dm3.D(longValue)) {
                        TLRPC.User b23 = getMessagesController().b2(A);
                        if (b23 == null) {
                            arrayList16.add(A);
                            longSparseArray.put(longValue, q58Var2);
                        } else if (!b23.deleted) {
                        }
                        arrayList6 = arrayList25;
                        arrayList6.add(q58Var2);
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
            Collections.sort(arrayList, Comparator$-CC.comparingDouble(new g58((byte) 0)));
            int max = Math.max(0, arrayList.size() - 6);
            while (max < arrayList.size()) {
                long n = dm3.n(((t9c) arrayList.get(max)).peer);
                if (!hashSet.contains(Long.valueOf(n))) {
                    q58 q58Var3 = new q58();
                    q58Var3.d = n;
                    q58Var3.e = z;
                    q58Var3.c = 0;
                    q58Var3.f = z;
                    if (dm3.D(n)) {
                        TLRPC.User b24 = getMessagesController().b2(Long.valueOf(n));
                        if (b24 == null) {
                            arrayList16.add(Long.valueOf(n));
                            longSparseArray.put(n, q58Var3);
                        }
                        arrayList5 = arrayList26;
                        arrayList5.add(0, q58Var3);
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
                            getMessagesStorage().W(TextUtils.join(",", arrayList18), arrayList4, arrayList16);
                        } catch (Exception e) {
                            e = e;
                            arrayList2 = arrayList28;
                            arrayList3 = arrayList27;
                            z2 = true;
                            i = 0;
                            mk4.g(e, z2);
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
                            an.h3(new vf5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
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
                        mk4.g(e, z2);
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
                        an.h3(new vf5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                    try {
                        getMessagesStorage().n0(arrayList16, arrayList3, false);
                    } catch (Exception e5) {
                        e = e5;
                        arrayList2 = arrayList28;
                        z2 = true;
                        mk4.g(e, z2);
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
                        an.h3(new vf5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
                if (arrayList17.isEmpty()) {
                    arrayList2 = arrayList28;
                } else {
                    at7 messagesStorage = getMessagesStorage();
                    String join = TextUtils.join(",", arrayList17);
                    arrayList2 = arrayList28;
                    try {
                        messagesStorage.S(join, arrayList2);
                    } catch (Exception e6) {
                        e = e6;
                        z2 = true;
                        mk4.g(e, z2);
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
                        an.h3(new vf5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
            } catch (Exception e7) {
                e = e7;
                arrayList2 = arrayList28;
                arrayList3 = arrayList27;
                i = 0;
                z2 = true;
                mk4.g(e, z2);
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
                an.h3(new vf5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
            }
            size = arrayList2.size();
            for (i2 = i; i2 < size; i2++) {
                TLRPC.Chat chat = (TLRPC.Chat) arrayList2.get(i2);
                if (!chat.left && !chat.kicked && chat.migrated_to == null) {
                    q58 q58Var4 = (q58) longSparseArray.get(-chat.id);
                    longSparseArray.remove(-chat.id);
                    if (q58Var4 != null) {
                        if (!yg2.T(chat) || chat.megagroup) {
                            arrayList12.add(q58Var4);
                        } else {
                            arrayList15.add(q58Var4);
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
                longSparseArray.remove(dm3.E(((TLRPC.EncryptedChat) arrayList4.get(i4)).id));
            }
            size4 = longSparseArray.size();
            while (i < size4) {
                if (dm3.y(longSparseArray.keyAt(i))) {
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
        an.h3(new vf5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
    }

    public final void w0() {
        ArrayList arrayList;
        if (this.s == 3) {
            q57.e0(this.currentAccount).Q0(true);
            arrayList = new ArrayList(q57.e0(this.currentAccount).m1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new y18(this, arrayList, (byte) 9));
    }

    public final void x0(q58 q58Var, View view, boolean z) {
        String p = c58.p(q58Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean r0 = r0(this.currentAccount, q58Var.d);
        q58Var.c = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0;
        if (q58Var.f) {
            q58Var.f = false;
            edit.putBoolean(w50.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(q58Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, q58Var);
        } else if (r0) {
            edit.putBoolean(w50.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? bool == null || !bool.booleanValue() : bool != null && bool.booleanValue()) {
                n0(q58Var, view);
                return;
            }
            edit.putBoolean(w50.i("stories_", p), !z).commit();
        }
        if (view instanceof jfe) {
            jfe jfeVar = (jfe) view;
            jfeVar.f(q58Var, null, jfeVar.W);
        }
        getNotificationsController().c0(q58Var.d, 0L, false);
        y0(true);
    }

    public final void y0(boolean z) {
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
        ArrayList arrayList3 = this.L;
        arrayList3.clear();
        ArrayList arrayList4 = this.M;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        SharedPreferences notificationsSettings = getNotificationsSettings();
        int i = this.s;
        if (i != -1) {
            String M0 = qo6.M0(2131747409, null);
            l58 l58Var = new l58(0, true);
            l58Var.e = M0;
            arrayList4.add(l58Var);
            if (i == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(l58.b(101, qo6.M0(2131747404, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    arrayList4.add(l58.b(e38.m1, qo6.M0(2131747406, null), this.r && ((bool = this.n) == null || !bool.booleanValue())));
                }
                arrayList4.add(l58.d(-1, qo6.M0(2131744171, null)));
            } else if (i == 4 || i == 5) {
                this.messagesRow = arrayList4.size();
                String M02 = qo6.M0(2131747405, null);
                String M03 = qo6.M0(!notificationsSettings.getBoolean("EnableReactionsMessages", true) ? 2131747411 : notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false) ? 2131747413 : 2131747412, null);
                boolean z2 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                l58 l58Var2 = new l58(6, true);
                l58Var2.c = e38.n1;
                l58Var2.d = R.drawable.msg_markunread;
                l58Var2.e = M02;
                l58Var2.f = M03;
                l58Var2.i = z2;
                arrayList4.add(l58Var2);
                this.storiesRow = arrayList4.size();
                String M04 = qo6.M0(2131747402, null);
                String M05 = qo6.M0(!notificationsSettings.getBoolean("EnableReactionsStories", true) ? 2131747411 : notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false) ? 2131747413 : 2131747412, null);
                boolean z3 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                l58 l58Var3 = new l58(6, true);
                l58Var3.c = e38.o1;
                l58Var3.d = R.drawable.msg_stories_saved;
                l58Var3.e = M04;
                l58Var3.f = M05;
                l58Var3.i = z3;
                arrayList4.add(l58Var3);
                arrayList4.add(l58.d(-1, null));
            } else {
                int i2 = i == 1 ? 2131747403 : i == 0 ? 2131747407 : 2131747408;
                this.showRow = arrayList4.size();
                arrayList4.add(l58.b(100, qo6.M0(i2, null), getNotificationsController().v(i)));
                arrayList4.add(l58.d(-1, null));
            }
            String M06 = qo6.M0(2131745545, null);
            l58 l58Var4 = new l58(0, true);
            l58Var4.e = M06;
            arrayList4.add(l58Var4);
            arrayList4.size();
            if (i == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(l58.b(0, qo6.M0(2131747498, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
            } else if (i == 4 || i == 5) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(l58.b(0, qo6.M0(2131747498, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            } else {
                boolean z4 = i != 0 ? i != 1 ? i != 2 ? false : notificationsSettings.getBoolean("EnablePreviewChannel", true) : notificationsSettings.getBoolean("EnablePreviewAll", true) : notificationsSettings.getBoolean("EnablePreviewGroup", true);
                this.previewRow = arrayList4.size();
                arrayList4.add(l58.b(0, qo6.M0(2131748176, null), z4));
            }
            this.soundRow = arrayList4.size();
            String M07 = qo6.M0(2131744810, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M08 = qo6.M0(2131744807, "SoundDefault");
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
                TLRPC.Document c = getMediaDataController().D0.c(j2);
                string = c == null ? qo6.M0(2131751602, "CustomSound") : v58.o0(c, hk4.D(c));
            } else if (string.equals("NoSound")) {
                string = qo6.M0(2131747720, "NoSound");
            } else if (string.equals("Default")) {
                string = qo6.M0(2131744807, "SoundDefault");
            }
            arrayList4.add(l58.c(3, M07, string));
            if (this.K) {
                this.lightColorRow = arrayList4.size();
                String M09 = qo6.M0(2131748628, "LedColor");
                int o0 = o0();
                l58 l58Var5 = new l58(3, true);
                l58Var5.e = M09;
                l58Var5.h = o0;
                arrayList4.add(l58Var5);
                int i3 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? notificationsSettings.getInt("vibrate_react", 0) : 0 : notificationsSettings.getInt("vibrate_stories", 0) : notificationsSettings.getInt("vibrate_channel", 0) : notificationsSettings.getInt("vibrate_messages", 0) : notificationsSettings.getInt("vibrate_group", 0);
                this.vibrateRow = arrayList4.size();
                String M010 = qo6.M0(2131743063, "Vibrate");
                int[] iArr = this.H;
                arrayList4.add(l58.c(1, M010, qo6.M0(iArr[Utilities.j(i3, iArr.length - 1, 0)], null)));
                if (i == 1 || i == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(l58.c(2, qo6.M0(2131746662, "PopupNotification"), p0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(l58.c(4, qo6.M0(2131747471, "NotificationsImportance"), q0()));
                String M011 = qo6.M0(2131747410, null);
                l58 l58Var6 = new l58(8, true);
                l58Var6.e = M011;
                l58Var6.d = 0;
                arrayList4.add(l58Var6);
            } else {
                String M012 = qo6.M0(2131747401, null);
                l58 l58Var7 = new l58(8, true);
                l58Var7.e = M012;
                l58Var7.d = 1;
                arrayList4.add(l58Var7);
            }
            arrayList4.size();
            arrayList4.add(l58.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i != 4 && i != 5) {
            if (i != -1) {
                this.addExceptionRow = arrayList4.size();
                String M013 = qo6.M0(2131747488, "NotificationsAddAnException");
                l58 l58Var8 = new l58(7, true);
                l58Var8.c = 6;
                l58Var8.d = R.drawable.msg_contact_add;
                l58Var8.e = M013;
                arrayList4.add(l58Var8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i4 = 0; i4 < this.w.size(); i4++) {
                    q58 q58Var = (q58) this.w.get(i4);
                    l58 l58Var9 = new l58(2, true);
                    l58Var9.g = q58Var;
                    arrayList4.add(l58Var9);
                }
            }
            if (this.x != null) {
                for (int i5 = 0; i5 < this.x.size(); i5++) {
                    q58 q58Var2 = (q58) this.x.get(i5);
                    l58 l58Var10 = new l58(2, true);
                    l58Var10.g = q58Var2;
                    arrayList4.add(l58Var10);
                }
            }
            arrayList4.size();
            if (i != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(l58.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M014 = qo6.M0(2131747480, "NotificationsDeleteAllException");
                l58 l58Var11 = new l58(7, true);
                l58Var11.c = 7;
                l58Var11.d = 0;
                l58Var11.e = M014;
                arrayList4.add(l58Var11);
            }
        }
        v91 v91Var = this.b;
        if (v91Var != null) {
            if (z) {
                v91Var.E(arrayList, arrayList4);
            } else {
                v91Var.f();
            }
        }
    }

    public final void z0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.a != null) {
                int v0 = ord.v0(null, ord.s6, false);
                int v02 = ord.v0(null, ord.Rl, false);
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        oo9 oo9Var = this.a;
                        hiddenChildCount = i == 1 ? oo9Var.getHiddenChildCount() : i == 2 ? oo9Var.getCachedChildCount() : oo9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.a.getChildAt(i2);
                        } else {
                            oo9 oo9Var2 = this.a;
                            Z = i == 1 ? oo9Var2.Z(i2) : i == 2 ? oo9Var2.S(i2) : oo9Var2.R(i2);
                        }
                        if (Z instanceof jfe) {
                            jfe jfeVar = (jfe) Z;
                            jfeVar.e0 = true;
                            jfeVar.U = v0;
                            jfeVar.V = v02;
                            if (i != 0) {
                                ((jfe) Z).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
