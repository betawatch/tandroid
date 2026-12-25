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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements r28 {
    public final int[] H;
    public final int[] I;
    public final int[] J;
    public boolean K;
    public final ArrayList L;
    public final ArrayList M;
    public un9 a;
    public int addExceptionRow;
    public z91 b;
    public aa4 c;
    public e58 d;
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
                h58 h58Var = (h58) this.x.get(i2);
                this.y.put(Long.valueOf(h58Var.d), h58Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                h58 h58Var2 = (h58) this.w.get(i3);
                this.y.put(Long.valueOf(h58Var2.d), h58Var2);
            }
        }
        if (z) {
            w0();
        }
    }

    public static boolean k0(int i, long j) {
        SharedPreferences sharedPreferences = cq7.w1(i).c4;
        StringBuilder sb = new StringBuilder("stories_");
        sb.append(j);
        return sharedPreferences.contains(sb.toString()) ? jz6.x("stories_", j, sharedPreferences, true) : sharedPreferences.contains("EnableAllStories") ? sharedPreferences.getBoolean("EnableAllStories", true) : q0(i, j);
    }

    public static boolean q0(int i, long j) {
        ArrayList arrayList = new ArrayList(i57.e0(i).m1);
        Collections.sort(arrayList, Comparator$-CC.comparingDouble(new x48((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (im3.n(((TLRPC.TL_topPeer) arrayList.get(i3)).peer) == j) {
                i2 = i3;
            }
        }
        return i2 >= 0 && i2 >= arrayList.size() + (-5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.Z6));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.g6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        v3b v3bVar = this.simpleActionBar;
        if (this.s == -1) {
            v3bVar.setTitle(uo6.M0(2131747477, "NotificationsExceptions"));
        } else {
            v3bVar.setTitle(uo6.M0(2131747489, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 12));
        ArrayList arrayList = this.x;
        byte b2 = 18;
        if (arrayList != null && !arrayList.isEmpty()) {
            c4b a = this.simpleActionBar.F().a(0, R.drawable.outline_header_search);
            a.N();
            a.H0 = new j40(this, b2);
            a.setSearchFieldHint(uo6.M0(2131745398, "Search"));
        }
        this.d = new e58(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        aa4 aa4Var = new aa4(context, null);
        this.c = aa4Var;
        aa4Var.setTextSize(18);
        this.c.setText(uo6.M0(2131747780, "NoExceptions"));
        this.c.c();
        un9 un9Var = new un9(context, null);
        this.a = un9Var;
        un9Var.z1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new bi6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, eff.c(-1.0f, -1));
        frameLayout.addView(this.c, eff.c(-1.0f, -1));
        un9 un9Var2 = this.a;
        z91 z91Var = new z91(this, context, b);
        this.b = z91Var;
        un9Var2.setAdapter(z91Var);
        this.a.setOnItemClickListener(new tu6(this, context, (byte) 13));
        z48 z48Var = new z48(this);
        z48Var.c = (short) 150;
        z48Var.e = (short) 350;
        z48Var.f = (short) 0;
        z48Var.g = (short) 0;
        z48Var.d = (short) 0;
        z48Var.C = false;
        z48Var.i = new OvershootInterpolator(1.1f);
        z48Var.o = k93.h;
        z48Var.m = false;
        this.a.setItemAnimator(z48Var);
        this.a.setOnScrollListener(new wj7(this, (byte) 3));
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v28.h0) {
            if (i == v28.U0) {
                w0();
            }
        } else {
            z91 z91Var = this.b;
            if (z91Var != null) {
                z91Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ie2 ie2Var = new ie2(this, (byte) 5);
        arrayList.add(new h8c(this.a, 16, new Class[]{tr5.class, a4c.class, c4c.class, u5c.class, vuc.class, g48.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        int i = d7c.G6;
        arrayList.add(new h8c(this.a, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i));
        int i2 = d7c.H6;
        arrayList.add(new h8c(this.a, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.a, 0, new Class[]{vuc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ie2Var, d7c.h6));
        arrayList.add(new h8c(this.a, 0, new Class[]{g48.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.a, 0, new Class[]{g48.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.a, 262144, new Class[]{w3c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.o6));
        arrayList.add(new h8c(this.a, 262144, new Class[]{w3c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.j7));
        arrayList.add(new h8c(this.a, 262144, new Class[]{w3c.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.p6));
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
    public final void l0() {
        boolean v;
        c58 c58Var;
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
                en9 en9Var = (en9) this.a.W(childAt);
                this.a.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    ArrayList arrayList3 = this.M;
                    if (U < arrayList3.size()) {
                        c58Var = (c58) arrayList3.get(U);
                        boolean z = (c58Var == null && ((i2 = c58Var.c) == 102 || i2 == 101 || i2 == 100)) ? true : v;
                        i = en9Var.f;
                        View view = en9Var.a;
                        if (i != 0) {
                            ((tr5) view).a(arrayList2, z);
                        } else if (i == 1) {
                            ((a4c) view).e(arrayList2, z);
                        } else if (i == 3) {
                            ((c4c) view).a(arrayList2, z);
                        } else if (i == 5) {
                            ((u5c) view).a(arrayList2, z);
                        }
                    }
                }
                c58Var = null;
                if (c58Var == null) {
                }
                i = en9Var.f;
                View view2 = en9Var.a;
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
            this.e.addListener(new a58(this, b));
            this.e.setDuration(150L);
            this.e.start();
        }
    }

    public final void m0(h58 h58Var, View view) {
        String p = t48.p(h58Var.d, 0L, false);
        getNotificationsSettings().edit().remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(h58Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(h58Var);
        }
        if (q0(this.currentAccount, h58Var.d)) {
            h58Var.f = true;
            h58Var.c = 0;
            this.w.add(h58Var);
        }
        if (view instanceof vuc) {
            vuc vucVar = (vuc) view;
            vucVar.f(h58Var, null, vucVar.W);
        }
        getNotificationsController().c0(h58Var.d, 0L, false);
        y0(true);
    }

    public final int n0() {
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
            if (c4c.f[i3] == i) {
                return c4c.e[i3];
            }
        }
        return i;
    }

    public final String o0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? 0 : getNotificationsSettings().getInt("popupChannel", 0) : getNotificationsSettings().getInt("popupAll", 0) : getNotificationsSettings().getInt("popupGroup", 0);
        int[] iArr = this.I;
        return uo6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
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
                str = uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? uo6.M0(2131744807, "SoundDefault") : ringtone.getTitle(getParentActivity());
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
            vo9 N = this.a.N(i);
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
        getNotificationCenter().n(this, v28.h0);
        getNotificationCenter().n(this, v28.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        z91 z91Var = this.b;
        if (z91Var != null) {
            z91Var.f();
        }
        getNotificationCenter().b(this, v28.h0);
        getNotificationCenter().b(this, v28.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            z0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final String p0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? getNotificationsSettings().getInt("priority_react", 1) : 1 : getNotificationsSettings().getInt("priority_stories", 1) : getNotificationsSettings().getInt("priority_channel", 1) : getNotificationsSettings().getInt("priority_messages", 1) : getNotificationsSettings().getInt("priority_group", 1);
        int[] iArr = this.J;
        return uo6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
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
    public final void r0(Context context, View view, int i, float f, float f2) {
        c58 c58Var;
        int i2;
        zn9 adapter;
        e58 e58Var;
        h58 h58Var;
        ArrayList arrayList;
        boolean z;
        h58 h58Var2;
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
        h58 h58Var3;
        boolean z8;
        h58 h58Var4;
        if (getParentActivity() == null) {
            return;
        }
        if (this.a.getAdapter() == this.b && i >= 0) {
            ArrayList arrayList4 = this.M;
            if (i < arrayList4.size()) {
                c58Var = (c58) arrayList4.get(i);
                boolean z9 = true;
                if (c58Var == null && c58Var.a == 8) {
                    this.K = !this.K;
                    y0(true);
                    return;
                }
                byte b = 3;
                i2 = this.s;
                if (i2 != 3 && c58Var != null && (h58Var4 = c58Var.g) != null) {
                    d76 K = d76.K(this, view);
                    K.i = (byte) 3;
                    K.m(R.drawable.msg_mute, new u48(this, h58Var4, view, i, (byte) 5), uo6.M0(2131747429, null), h58Var4.c <= 0 || h58Var4.f, false);
                    K.m(R.drawable.msg_unmute, new u48(this, h58Var4, view, i, (byte) 0), uo6.M0(2131747426, null), h58Var4.c > 0 || h58Var4.f, false);
                    K.m(R.drawable.msg_delete, new u48(this, h58Var4, view, i, (byte) 1), uo6.M0(2131751465, "DeleteException"), !h58Var4.f, true);
                    K.Z(this.a.c1(view, false));
                    K.c0();
                    return;
                }
                HashMap hashMap = this.y;
                if (i2 == 3) {
                    zn9 adapter2 = this.a.getAdapter();
                    e58 e58Var2 = this.d;
                    if (adapter2 == e58Var2) {
                        Object E = e58Var2.E(i);
                        if (E instanceof h58) {
                            h58Var3 = (h58) E;
                        } else {
                            boolean z10 = E instanceof TLRPC.User;
                            long j = z10 ? ((TLRPC.User) E).id : -((TLRPC.Chat) E).id;
                            if (!hashMap.containsKey(Long.valueOf(j))) {
                                h58 h58Var5 = new h58();
                                h58Var5.e = true;
                                h58Var5.d = j;
                                if (z10) {
                                    h58Var5.d = ((TLRPC.User) E).id;
                                } else {
                                    h58Var5.d = -((TLRPC.Chat) E).id;
                                }
                                h58Var3 = h58Var5;
                                z8 = true;
                                if (h58Var3 == null) {
                                    d76 K2 = d76.K(this, view);
                                    K2.i = (byte) 3;
                                    h58 h58Var6 = h58Var3;
                                    K2.m(R.drawable.msg_mute, new u48(this, h58Var6, view, z8, (byte) 2), uo6.M0(2131747429, null), h58Var3.c <= 0 || h58Var3.f, false);
                                    K2.m(R.drawable.msg_unmute, new u48(this, h58Var6, view, z8, (byte) 3), uo6.M0(2131747426, null), h58Var6.c > 0 || h58Var6.f, false);
                                    K2.m(R.drawable.msg_delete, new u48(this, h58Var6, view, i, (byte) 4), uo6.M0(2131751465, "DeleteException"), (z8 || h58Var6.f) ? false : true, true);
                                    K2.Z(this.a.c1(view, false));
                                    K2.c0();
                                    return;
                                }
                                return;
                            }
                            h58Var3 = (h58) hashMap.get(Long.valueOf(j));
                        }
                        z8 = false;
                        if (h58Var3 == null) {
                        }
                    }
                }
                if (this.a.getAdapter() != this.d) {
                    if (c58Var == null) {
                        return;
                    }
                    if (c58Var.g == null) {
                        int i4 = c58Var.c;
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
                            eq3 eq3Var = new eq3(bundle);
                            eq3Var.H2 = new v48(this);
                            presentFragment(eq3Var);
                            return;
                        }
                        if (i4 == 7) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                            String M0 = uo6.M0(2131747478, "NotificationsDeleteAllExceptionTitle");
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            efVar.X = uo6.M0(2131747479, "NotificationsDeleteAllExceptionAlert");
                            alertDialog$Builder.j(uo6.M0(2131751521, "Delete"), new v48(this));
                            alertDialog$Builder.g(uo6.M0(2131752532, "Cancel"), null);
                            showDialog(efVar);
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                f8c.X(textView, d7c.k7, null);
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
                                l0();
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
                            final ci1 ci1Var = new ci1(this, b);
                            Pattern pattern = el.a;
                            if (getParentActivity() != null) {
                                boolean x = t48.n(i6).x(0L, null, false, false);
                                String[] strArr = {uo6.M0(2131747422, null), uo6.a0("MuteFor", null, 2131747946, uo6.G(1, "Hours", new Object[0])), uo6.a0("MuteFor", null, 2131747946, uo6.G(2, "Days", new Object[0])), null, uo6.M0(2131747423, null)};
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
                                            f8c.X(textView2, d7c.k7, null);
                                            arrayList2 = arrayList5;
                                            f8c.x(textView2, drawable2, d7c.j7, null, PorterDuff.Mode.MULTIPLY);
                                        } else {
                                            arrayList2 = arrayList5;
                                            z4 = z11;
                                            drawable = null;
                                            f8c.X(textView2, d7c.d5, null);
                                            f8c.x(textView2, drawable2, d7c.D5, null, PorterDuff.Mode.MULTIPLY);
                                        }
                                        k09.x(textView2, 1, 16.0f, 1, 1);
                                        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable2, drawable, drawable, drawable);
                                        textView2.setTag(Integer.valueOf(i7));
                                        textView2.setBackgroundDrawable(d7c.L0(z4));
                                        int M = cn.M(24.0f);
                                        int M2 = cn.M(24.0f);
                                        int i8 = z4 ? 1 : 0;
                                        textView2.setPadding(M, i8, M2, i8);
                                        textView2.setSingleLine(true);
                                        textView2.setGravity(19);
                                        textView2.setCompoundDrawablePadding(cn.M(26.0f));
                                        textView2.setText(strArr[i7]);
                                        linearLayout.addView(textView2, eff.r(-1, 48, 51));
                                        final ArrayList arrayList7 = arrayList6;
                                        final boolean z16 = x;
                                        arrayList3 = arrayList2;
                                        View.OnClickListener onClickListener = new View.OnClickListener(i6, z16, i5, this, arrayList3, arrayList7, ci1Var, alertDialog$Builder2) { // from class: fh
                                            public final /* synthetic */ int a;
                                            public final /* synthetic */ int b;
                                            public final /* synthetic */ NotificationsCustomSettingsActivity c;
                                            public final /* synthetic */ ArrayList d;
                                            public final /* synthetic */ ArrayList e;
                                            public final /* synthetic */ ci1 f;
                                            public final /* synthetic */ AlertDialog$Builder h;

                                            {
                                                this.b = i5;
                                                this.c = this;
                                                this.d = arrayList3;
                                                this.e = arrayList7;
                                                this.f = ci1Var;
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
                                                    t48.n(i10).U(i11, 0);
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
                                                        t48.n(i10).H(0L, i9, 0L);
                                                        t48.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                    }
                                                    i9 = currentTime;
                                                    t48.n(i10).H(0L, i9, 0L);
                                                    t48.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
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
                                                if (i12 < 0 || !b61.a(notificationsCustomSettingsActivity)) {
                                                    return;
                                                }
                                                b61.z(notificationsCustomSettingsActivity, i12, 0, null).j();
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
                                String M02 = uo6.M0(2131747489, null);
                                ef efVar2 = alertDialog$Builder2.a;
                                efVar2.V = M02;
                                alertDialog$Builder2.n(linearLayout);
                                showDialog(efVar2);
                                return;
                            }
                            return;
                        }
                        if (i4 == 3) {
                            if (view.isEnabled()) {
                                try {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, i2);
                                    presentFragment(new m58(bundle2, getResourceProvider()));
                                    return;
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        }
                        if (c58Var.a == 3) {
                            if (view.isEnabled()) {
                                showDialog(el.t(getParentActivity(), 0L, 0L, this.s, new w48(this, view, i, (byte) 0), null));
                                return;
                            }
                            return;
                        }
                        float f3 = 4.0f;
                        if (i4 == 2) {
                            if (view.isEnabled()) {
                                Activity parentActivity = getParentActivity();
                                w48 w48Var = new w48(this, view, i, (byte) 1);
                                Pattern pattern2 = el.a;
                                SharedPreferences sharedPreferences = cq7.w1(yuc.w0).c4;
                                int[] iArr2 = new int[1];
                                if (i2 == 1) {
                                    iArr2[0] = sharedPreferences.getInt("popupAll", 0);
                                } else if (i2 == 0) {
                                    iArr2[0] = sharedPreferences.getInt("popupGroup", 0);
                                } else {
                                    iArr2[0] = sharedPreferences.getInt("popupChannel", 0);
                                }
                                String[] strArr2 = {uo6.M0(2131747746, null), uo6.M0(2131747383, null), uo6.M0(2131747384, null), uo6.M0(2131754219, null)};
                                LinearLayout m = pl4.m(parentActivity, 1);
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(parentActivity);
                                int i9 = 0;
                                for (int i10 = 4; i9 < i10; i10 = 4) {
                                    dj9 dj9Var = new dj9(parentActivity, null);
                                    dj9Var.setTag(Integer.valueOf(i9));
                                    float f4 = f3;
                                    dj9Var.setPadding(cn.M(f3), 0, cn.M(f4), 0);
                                    el.a(dj9Var, d7c.a7, d7c.y5, null);
                                    dj9Var.b(strArr2[i9], iArr2[0] == i9);
                                    m.addView(dj9Var);
                                    dj9Var.setOnClickListener(new eh((Object) iArr2, i2, (Object) alertDialog$Builder3, (Object) w48Var, (byte) 0));
                                    i9++;
                                    f3 = f4;
                                }
                                String M03 = uo6.M0(2131746662, null);
                                ef efVar3 = alertDialog$Builder3.a;
                                efVar3.V = M03;
                                alertDialog$Builder3.n(m);
                                alertDialog$Builder3.j(uo6.M0(2131752532, null), null);
                                showDialog(efVar3);
                                return;
                            }
                            return;
                        }
                        if (i4 == 1) {
                            if (view.isEnabled()) {
                                String str = i2 == 1 ? "vibrate_messages" : i2 == 0 ? "vibrate_group" : i2 == 3 ? "vibrate_stories" : (i2 == 4 || i2 == 5) ? "vibrate_react" : "vibrate_channel";
                                showDialog(el.V(getParentActivity(), 0L, 0L, str, new bh6((Object) this, (Object) view, (Object) str, i, (byte) 14), null));
                                return;
                            }
                            return;
                        }
                        if (i4 == 4) {
                            if (view.isEnabled()) {
                                showDialog(el.F(getParentActivity(), 0L, 0L, this.s, new w48(this, view, i, (byte) 2), null));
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
                                    c58Var.i = true;
                                    z7 = true;
                                } else {
                                    edit2.putBoolean("EnableAllStories", false);
                                    this.n = Boolean.FALSE;
                                    this.r = false;
                                    c58Var.i = false;
                                    z7 = false;
                                }
                                if (view instanceof a4c) {
                                    ((a4c) view).setChecked(z7);
                                }
                                edit2.commit();
                                boolean z17 = this.r;
                                boolean z18 = this.h;
                                if (z17 != z18 && this.a != null && this.b != null) {
                                    this.h = !z18;
                                    y0(true);
                                }
                                getNotificationsController().b0(i2);
                                l0();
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
                                if (view instanceof a4c) {
                                    ((a4c) view).setChecked(!z6);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i4 == 103 || i4 == 104) {
                            Object[] objArr = !uo6.a0 ? f <= ((float) (view.getMeasuredWidth() - cn.M(76.0f))) : f >= ((float) cn.M(76.0f));
                            SharedPreferences notificationsSettings3 = getNotificationsSettings();
                            int i11 = c58Var.c;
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
                            LinearLayout j2 = hd9.j(context, 1);
                            boolean[] zArr = {notificationsSettings3.getBoolean(str3, false)};
                            dj9[] dj9VarArr = new dj9[2];
                            int i12 = 0;
                            while (i12 < 2) {
                                dj9 dj9Var2 = new dj9(context, getResourceProvider());
                                dj9VarArr[i12] = dj9Var2;
                                dj9Var2.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                                dj9VarArr[i12].a(d7c.v0(null, d7c.a7, false), d7c.v0(null, d7c.y5, false));
                                dj9VarArr[i12].b(uo6.M0(i12 == 0 ? 2131747414 : 2131747415, null), i12 == 0 ? !zArr[0] ? z9 : false : zArr[0]);
                                dj9 dj9Var3 = dj9VarArr[i12];
                                int i13 = d7c.c6;
                                f8c.R(dj9Var3, d7c.d0(d7c.v0(null, i13, false), 2, -1), null, f8c.M(i13), null);
                                j2.addView(dj9VarArr[i12]);
                                dj9VarArr[i12].setOnClickListener(new wf((Object) zArr, i12, (Object) dj9VarArr, (byte) 10));
                                i12++;
                                z9 = z9;
                            }
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                            String M04 = uo6.M0(2131747416, null);
                            ef efVar4 = alertDialog$Builder4.a;
                            efVar4.V = M04;
                            alertDialog$Builder4.n(j2);
                            alertDialog$Builder4.g(uo6.M0(2131752532, null), null);
                            alertDialog$Builder4.j(uo6.M0(2131745508, null), new ov((Object) this, (Object) notificationsSettings3, (Object) zArr, str3, (byte) 16));
                            showDialog(efVar4);
                            return;
                        }
                        return;
                    }
                }
                adapter = this.a.getAdapter();
                e58Var = this.d;
                if (adapter != e58Var) {
                    Object E2 = e58Var.E(i);
                    if (E2 instanceof h58) {
                        arrayList = this.d.d;
                        h58Var = (h58) E2;
                        z3 = false;
                    } else {
                        boolean z19 = E2 instanceof TLRPC.User;
                        long j3 = z19 ? ((TLRPC.User) E2).id : -((TLRPC.Chat) E2).id;
                        if (hashMap.containsKey(Long.valueOf(j3))) {
                            h58Var = (h58) hashMap.get(Long.valueOf(j3));
                            z2 = false;
                        } else {
                            h58 h58Var7 = new h58();
                            h58Var7.d = j3;
                            if (z19) {
                                h58Var7.d = ((TLRPC.User) E2).id;
                            } else {
                                h58Var7.d = -((TLRPC.Chat) E2).id;
                            }
                            h58Var = h58Var7;
                            z2 = true;
                        }
                        arrayList = this.x;
                        z3 = z2;
                    }
                    z = z3;
                } else {
                    h58Var = c58Var.g;
                    if (h58Var.f) {
                        return;
                    }
                    arrayList = this.x;
                    z = false;
                }
                h58Var2 = h58Var;
                ArrayList arrayList9 = arrayList;
                if (h58Var2 != null) {
                    return;
                }
                long j4 = h58Var2.d;
                wg2 wg2Var = new wg2(context, this.currentAccount, null, true, new y48(this, j4, t48.n(this.currentAccount).x(j4, null, false, false), h58Var2, z, i, arrayList9), getResourceProvider());
                wg2Var.e(j4, 0L, null);
                wg2Var.d(this, view, f, f2, false);
                return;
            }
        }
        c58Var = null;
        boolean z92 = true;
        if (c58Var == null) {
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
        e58Var = this.d;
        if (adapter != e58Var) {
        }
        h58Var2 = h58Var;
        ArrayList arrayList92 = arrayList;
        if (h58Var2 != null) {
        }
    }

    public final void s0(h58 h58Var, View view) {
        this.simpleActionBar.z(true);
        x0(h58Var, view, true);
    }

    public final void t0(h58 h58Var, View view) {
        this.simpleActionBar.z(true);
        x0(h58Var, view, false);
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
                    h58 h58Var = new h58();
                    h58Var.d = longValue2;
                    arrayList10 = arrayList21;
                    ArrayList arrayList24 = arrayList12;
                    h58Var.b = jz6.x("custom_", longValue2, notificationsSettings, false);
                    int intValue = ((Integer) next.getValue()).intValue();
                    h58Var.c = intValue;
                    if (intValue != 0) {
                        Integer num = (Integer) all.get("notifyuntil_" + replace);
                        if (num != null) {
                            h58Var.a = num.intValue();
                        }
                    }
                    if (im3.B(longValue2)) {
                        int i5 = (int) (4294967295L & longValue2);
                        TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf(i5));
                        if (c1 == null) {
                            arrayList18.add(Integer.valueOf(i5));
                            longSparseArray.put(longValue2, h58Var);
                        } else {
                            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(c1.user_id));
                            if (b2 == null) {
                                arrayList16.add(Long.valueOf(c1.user_id));
                                longSparseArray.put(c1.user_id, h58Var);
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
                        arrayList11.add(h58Var);
                        arrayList12 = arrayList24;
                    } else if (im3.D(longValue2)) {
                        TLRPC.User b22 = getMessagesController().b2(A2);
                        if (b22 == null) {
                            arrayList16.add(A2);
                            longSparseArray.put(longValue2, h58Var);
                        } else if (b22.deleted) {
                            it = it2;
                            arrayList20 = arrayList22;
                            arrayList19 = arrayList9;
                            arrayList14 = arrayList8;
                            arrayList13 = arrayList7;
                            arrayList21 = arrayList10;
                            arrayList12 = arrayList24;
                        }
                        arrayList11.add(h58Var);
                        arrayList12 = arrayList24;
                    } else {
                        long j2 = -longValue2;
                        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j2));
                        if (O0 == null) {
                            arrayList17.add(Long.valueOf(j2));
                            longSparseArray.put(longValue2, h58Var);
                        } else if (!O0.left && !O0.kicked && O0.migrated_to == null) {
                            if (!fh2.T(O0) || O0.megagroup) {
                                arrayList12 = arrayList24;
                                arrayList12.add(h58Var);
                            } else {
                                arrayList15.add(h58Var);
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
                    h58 h58Var2 = new h58();
                    h58Var2.d = longValue;
                    h58Var2.e = true;
                    h58Var2.c = ((Boolean) next2.getValue()).booleanValue() ? 0 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (im3.D(longValue)) {
                        TLRPC.User b23 = getMessagesController().b2(A);
                        if (b23 == null) {
                            arrayList16.add(A);
                            longSparseArray.put(longValue, h58Var2);
                        } else if (!b23.deleted) {
                        }
                        arrayList6 = arrayList25;
                        arrayList6.add(h58Var2);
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
            Collections.sort(arrayList, Comparator$-CC.comparingDouble(new x48((byte) 0)));
            int max = Math.max(0, arrayList.size() - 6);
            while (max < arrayList.size()) {
                long n = im3.n(((TLRPC.TL_topPeer) arrayList.get(max)).peer);
                if (!hashSet.contains(Long.valueOf(n))) {
                    h58 h58Var3 = new h58();
                    h58Var3.d = n;
                    h58Var3.e = z;
                    h58Var3.c = 0;
                    h58Var3.f = z;
                    if (im3.D(n)) {
                        TLRPC.User b24 = getMessagesController().b2(Long.valueOf(n));
                        if (b24 == null) {
                            arrayList16.add(Long.valueOf(n));
                            longSparseArray.put(n, h58Var3);
                        }
                        arrayList5 = arrayList26;
                        arrayList5.add(0, h58Var3);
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
                            rk4.g(e, z2);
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
                            cn.g3(new yf5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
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
                        rk4.g(e, z2);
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
                        cn.g3(new yf5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                    try {
                        getMessagesStorage().m0(arrayList16, arrayList3, false);
                    } catch (Exception e5) {
                        e = e5;
                        arrayList2 = arrayList28;
                        z2 = true;
                        rk4.g(e, z2);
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
                        cn.g3(new yf5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
                if (arrayList17.isEmpty()) {
                    arrayList2 = arrayList28;
                } else {
                    qs7 messagesStorage = getMessagesStorage();
                    String join = TextUtils.join(",", arrayList17);
                    arrayList2 = arrayList28;
                    try {
                        messagesStorage.R(join, arrayList2);
                    } catch (Exception e6) {
                        e = e6;
                        z2 = true;
                        rk4.g(e, z2);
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
                        cn.g3(new yf5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
            } catch (Exception e7) {
                e = e7;
                arrayList2 = arrayList28;
                arrayList3 = arrayList27;
                i = 0;
                z2 = true;
                rk4.g(e, z2);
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
                cn.g3(new yf5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
            }
            size = arrayList2.size();
            for (i2 = i; i2 < size; i2++) {
                TLRPC.Chat chat = (TLRPC.Chat) arrayList2.get(i2);
                if (!chat.left && !chat.kicked && chat.migrated_to == null) {
                    h58 h58Var4 = (h58) longSparseArray.get(-chat.id);
                    longSparseArray.remove(-chat.id);
                    if (h58Var4 != null) {
                        if (!fh2.T(chat) || chat.megagroup) {
                            arrayList12.add(h58Var4);
                        } else {
                            arrayList15.add(h58Var4);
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
                longSparseArray.remove(im3.E(((TLRPC.EncryptedChat) arrayList4.get(i4)).id));
            }
            size4 = longSparseArray.size();
            while (i < size4) {
                if (im3.y(longSparseArray.keyAt(i))) {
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
        cn.g3(new yf5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
    }

    public final void w0() {
        ArrayList arrayList;
        if (this.s == 3) {
            i57.e0(this.currentAccount).Q0(true);
            arrayList = new ArrayList(i57.e0(this.currentAccount).m1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new t18(this, arrayList, (byte) 8));
    }

    public final void x0(h58 h58Var, View view, boolean z) {
        String p = t48.p(h58Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean q0 = q0(this.currentAccount, h58Var.d);
        h58Var.c = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0;
        if (h58Var.f) {
            h58Var.f = false;
            edit.putBoolean(y50.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(h58Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, h58Var);
        } else if (q0) {
            edit.putBoolean(y50.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? bool == null || !bool.booleanValue() : bool != null && bool.booleanValue()) {
                m0(h58Var, view);
                return;
            }
            edit.putBoolean(y50.i("stories_", p), !z).commit();
        }
        if (view instanceof vuc) {
            vuc vucVar = (vuc) view;
            vucVar.f(h58Var, null, vucVar.W);
        }
        getNotificationsController().c0(h58Var.d, 0L, false);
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
            String M0 = uo6.M0(2131747409, null);
            c58 c58Var = new c58(0, true);
            c58Var.e = M0;
            arrayList4.add(c58Var);
            if (i == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(c58.b(101, uo6.M0(2131747404, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    arrayList4.add(c58.b(v28.m1, uo6.M0(2131747406, null), this.r && ((bool = this.n) == null || !bool.booleanValue())));
                }
                arrayList4.add(c58.d(-1, uo6.M0(2131744171, null)));
            } else if (i == 4 || i == 5) {
                this.messagesRow = arrayList4.size();
                String M02 = uo6.M0(2131747405, null);
                String M03 = uo6.M0(!notificationsSettings.getBoolean("EnableReactionsMessages", true) ? 2131747411 : notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false) ? 2131747413 : 2131747412, null);
                boolean z2 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                c58 c58Var2 = new c58(6, true);
                c58Var2.c = v28.n1;
                c58Var2.d = R.drawable.msg_markunread;
                c58Var2.e = M02;
                c58Var2.f = M03;
                c58Var2.i = z2;
                arrayList4.add(c58Var2);
                this.storiesRow = arrayList4.size();
                String M04 = uo6.M0(2131747402, null);
                String M05 = uo6.M0(!notificationsSettings.getBoolean("EnableReactionsStories", true) ? 2131747411 : notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false) ? 2131747413 : 2131747412, null);
                boolean z3 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                c58 c58Var3 = new c58(6, true);
                c58Var3.c = v28.o1;
                c58Var3.d = R.drawable.msg_stories_saved;
                c58Var3.e = M04;
                c58Var3.f = M05;
                c58Var3.i = z3;
                arrayList4.add(c58Var3);
                arrayList4.add(c58.d(-1, null));
            } else {
                int i2 = i == 1 ? 2131747403 : i == 0 ? 2131747407 : 2131747408;
                this.showRow = arrayList4.size();
                arrayList4.add(c58.b(100, uo6.M0(i2, null), getNotificationsController().v(i)));
                arrayList4.add(c58.d(-1, null));
            }
            String M06 = uo6.M0(2131745545, null);
            c58 c58Var4 = new c58(0, true);
            c58Var4.e = M06;
            arrayList4.add(c58Var4);
            arrayList4.size();
            if (i == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(c58.b(0, uo6.M0(2131747498, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
            } else if (i == 4 || i == 5) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(c58.b(0, uo6.M0(2131747498, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            } else {
                boolean z4 = i != 0 ? i != 1 ? i != 2 ? false : notificationsSettings.getBoolean("EnablePreviewChannel", true) : notificationsSettings.getBoolean("EnablePreviewAll", true) : notificationsSettings.getBoolean("EnablePreviewGroup", true);
                this.previewRow = arrayList4.size();
                arrayList4.add(c58.b(0, uo6.M0(2131748176, null), z4));
            }
            this.soundRow = arrayList4.size();
            String M07 = uo6.M0(2131744810, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M08 = uo6.M0(2131744807, "SoundDefault");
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
                string = c == null ? uo6.M0(2131751602, "CustomSound") : m58.n0(c, mk4.D(c));
            } else if (string.equals("NoSound")) {
                string = uo6.M0(2131747720, "NoSound");
            } else if (string.equals("Default")) {
                string = uo6.M0(2131744807, "SoundDefault");
            }
            arrayList4.add(c58.c(3, M07, string));
            if (this.K) {
                this.lightColorRow = arrayList4.size();
                String M09 = uo6.M0(2131748628, "LedColor");
                int n0 = n0();
                c58 c58Var5 = new c58(3, true);
                c58Var5.e = M09;
                c58Var5.h = n0;
                arrayList4.add(c58Var5);
                int i3 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? notificationsSettings.getInt("vibrate_react", 0) : 0 : notificationsSettings.getInt("vibrate_stories", 0) : notificationsSettings.getInt("vibrate_channel", 0) : notificationsSettings.getInt("vibrate_messages", 0) : notificationsSettings.getInt("vibrate_group", 0);
                this.vibrateRow = arrayList4.size();
                String M010 = uo6.M0(2131743063, "Vibrate");
                int[] iArr = this.H;
                arrayList4.add(c58.c(1, M010, uo6.M0(iArr[Utilities.j(i3, iArr.length - 1, 0)], null)));
                if (i == 1 || i == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(c58.c(2, uo6.M0(2131746662, "PopupNotification"), o0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(c58.c(4, uo6.M0(2131747471, "NotificationsImportance"), p0()));
                String M011 = uo6.M0(2131747410, null);
                c58 c58Var6 = new c58(8, true);
                c58Var6.e = M011;
                c58Var6.d = 0;
                arrayList4.add(c58Var6);
            } else {
                String M012 = uo6.M0(2131747401, null);
                c58 c58Var7 = new c58(8, true);
                c58Var7.e = M012;
                c58Var7.d = 1;
                arrayList4.add(c58Var7);
            }
            arrayList4.size();
            arrayList4.add(c58.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i != 4 && i != 5) {
            if (i != -1) {
                this.addExceptionRow = arrayList4.size();
                String M013 = uo6.M0(2131747488, "NotificationsAddAnException");
                c58 c58Var8 = new c58(7, true);
                c58Var8.c = 6;
                c58Var8.d = R.drawable.msg_contact_add;
                c58Var8.e = M013;
                arrayList4.add(c58Var8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i4 = 0; i4 < this.w.size(); i4++) {
                    h58 h58Var = (h58) this.w.get(i4);
                    c58 c58Var9 = new c58(2, true);
                    c58Var9.g = h58Var;
                    arrayList4.add(c58Var9);
                }
            }
            if (this.x != null) {
                for (int i5 = 0; i5 < this.x.size(); i5++) {
                    h58 h58Var2 = (h58) this.x.get(i5);
                    c58 c58Var10 = new c58(2, true);
                    c58Var10.g = h58Var2;
                    arrayList4.add(c58Var10);
                }
            }
            arrayList4.size();
            if (i != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(c58.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M014 = uo6.M0(2131747480, "NotificationsDeleteAllException");
                c58 c58Var11 = new c58(7, true);
                c58Var11.c = 7;
                c58Var11.d = 0;
                c58Var11.e = M014;
                arrayList4.add(c58Var11);
            }
        }
        z91 z91Var = this.b;
        if (z91Var != null) {
            if (z) {
                z91Var.E(arrayList, arrayList4);
            } else {
                z91Var.f();
            }
        }
    }

    public final void z0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.a != null) {
                int v0 = d7c.v0(null, d7c.s6, false);
                int v02 = d7c.v0(null, d7c.Rl, false);
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        un9 un9Var = this.a;
                        hiddenChildCount = i == 1 ? un9Var.getHiddenChildCount() : i == 2 ? un9Var.getCachedChildCount() : un9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.a.getChildAt(i2);
                        } else {
                            un9 un9Var2 = this.a;
                            Z = i == 1 ? un9Var2.Z(i2) : i == 2 ? un9Var2.S(i2) : un9Var2.R(i2);
                        }
                        if (Z instanceof vuc) {
                            vuc vucVar = (vuc) Z;
                            vucVar.e0 = true;
                            vucVar.U = v0;
                            vucVar.V = v02;
                            if (i != 0) {
                                ((vuc) Z).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
