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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements r18 {
    public final int[] H;
    public final int[] I;
    public final int[] J;
    public boolean K;
    public final ArrayList L;
    public final ArrayList M;
    public bn9 a;
    public int addExceptionRow;
    public a91 b;
    public v84 c;
    public d48 d;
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
        this.H = new int[]{2131743135, 2131744964, 2131743134, 2131748405, 2131747427};
        this.I = new int[]{2131747787, 2131747424, 2131747425, 2131754251};
        this.J = new int[]{2131747489, 2131747485, 2131747485, 2131747487, 2131747488, 2131747487};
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
                g48 g48Var = (g48) this.x.get(i2);
                this.y.put(Long.valueOf(g48Var.d), g48Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                g48 g48Var2 = (g48) this.w.get(i3);
                this.y.put(Long.valueOf(g48Var2.d), g48Var2);
            }
        }
        if (z) {
            v0();
        }
    }

    public static boolean k0(int i, long j) {
        SharedPreferences sharedPreferences = ep7.s1(i).c4;
        StringBuilder sb = new StringBuilder("stories_");
        sb.append(j);
        return sharedPreferences.contains(sb.toString()) ? ny6.w("stories_", j, sharedPreferences, true) : sharedPreferences.contains("EnableAllStories") ? sharedPreferences.getBoolean("EnableAllStories", true) : q0(i, j);
    }

    public static boolean q0(int i, long j) {
        ArrayList arrayList = new ArrayList(l47.d0(i).m1);
        Collections.sort(arrayList, Comparator$-CC.comparingDouble(new x38((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (gl3.n(((TLRPC.TL_topPeer) arrayList.get(i3)).peer) == j) {
                i2 = i3;
            }
        }
        return i2 >= 0 && i2 >= arrayList.size() + (-5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.Z6));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        z2b z2bVar = this.simpleActionBar;
        if (this.s == -1) {
            z2bVar.setTitle(on6.M0(2131747518, "NotificationsExceptions"));
        } else {
            z2bVar.setTitle(on6.M0(2131747530, "Notifications"));
        }
        byte b2 = 12;
        this.simpleActionBar.setActionBarMenuOnItemClick(new t36(this, b2));
        ArrayList arrayList = this.x;
        byte b3 = 18;
        if (arrayList != null && !arrayList.isEmpty()) {
            g3b a = this.simpleActionBar.C().a(0, R.drawable.outline_header_search);
            a.N();
            a.H0 = new i30(this, b3);
            a.setSearchFieldHint(on6.M0(2131745440, "Search"));
        }
        this.d = new d48(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        v84 v84Var = new v84(context, null);
        this.c = v84Var;
        v84Var.setTextSize(18);
        this.c.setText(on6.M0(2131747821, "NoExceptions"));
        this.c.c();
        bn9 bn9Var = new bn9(context, null);
        this.a = bn9Var;
        bn9Var.y1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new ug6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, zdf.c(-1.0f, -1));
        frameLayout.addView(this.c, zdf.c(-1.0f, -1));
        bn9 bn9Var2 = this.a;
        a91 a91Var = new a91(this, context, b);
        this.b = a91Var;
        bn9Var2.setAdapter(a91Var);
        this.a.setOnItemClickListener(new mt6(this, context, b2));
        z38 z38Var = new z38(this);
        z38Var.c = (short) 150;
        z38Var.e = (short) 350;
        z38Var.f = (short) 0;
        z38Var.g = (short) 0;
        z38Var.d = (short) 0;
        z38Var.C = false;
        z38Var.i = new OvershootInterpolator(1.1f);
        z38Var.o = i83.h;
        z38Var.m = false;
        this.a.setItemAnimator(z38Var);
        this.a.setOnScrollListener(new xu7(this, (byte) 2));
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v18.h0) {
            if (i == v18.U0) {
                v0();
            }
        } else {
            a91 a91Var = this.b;
            if (a91Var != null) {
                a91Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        id2 id2Var = new id2(this, (byte) 5);
        arrayList.add(new o7c(this.a, 16, new Class[]{qq5.class, f3c.class, h3c.class, z4c.class, wtc.class, g38.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        int i = j6c.G6;
        arrayList.add(new o7c(this.a, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i));
        int i2 = j6c.H6;
        arrayList.add(new o7c(this.a, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.a, 0, new Class[]{wtc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, id2Var, j6c.h6));
        arrayList.add(new o7c(this.a, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.a, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.a, 262144, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.o6));
        arrayList.add(new o7c(this.a, 262144, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.j7));
        arrayList.add(new o7c(this.a, 262144, new Class[]{b3c.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, j6c.p6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0() {
        boolean v;
        b48 b48Var;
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
                lm9 lm9Var = (lm9) this.a.W(childAt);
                this.a.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    ArrayList arrayList3 = this.M;
                    if (U < arrayList3.size()) {
                        b48Var = (b48) arrayList3.get(U);
                        boolean z = (b48Var == null && ((i2 = b48Var.c) == 102 || i2 == 101 || i2 == 100)) ? true : v;
                        i = lm9Var.f;
                        View view = lm9Var.a;
                        if (i != 0) {
                            ((qq5) view).a(arrayList2, z);
                        } else if (i == 1) {
                            ((f3c) view).e(arrayList2, z);
                        } else if (i == 3) {
                            ((h3c) view).a(arrayList2, z);
                        } else if (i == 5) {
                            ((z4c) view).a(arrayList2, z);
                        }
                    }
                }
                b48Var = null;
                if (b48Var == null) {
                }
                i = lm9Var.f;
                View view2 = lm9Var.a;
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
            this.e.addListener(new g15((Object) this, (byte) 28));
            this.e.setDuration(150L);
            this.e.start();
        }
    }

    public final void m0(g48 g48Var, View view) {
        String p = t38.p(g48Var.d, 0L, false);
        getNotificationsSettings().edit().remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(g48Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(g48Var);
        }
        if (q0(this.currentAccount, g48Var.d)) {
            g48Var.f = true;
            g48Var.c = 0;
            this.w.add(g48Var);
        }
        if (view instanceof wtc) {
            wtc wtcVar = (wtc) view;
            wtcVar.f(g48Var, null, wtcVar.W);
        }
        getNotificationsController().c0(g48Var.d, 0L, false);
        x0(true);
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
            if (h3c.f[i3] == i) {
                return h3c.e[i3];
            }
        }
        return i;
    }

    public final String o0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? 0 : getNotificationsSettings().getInt("popupChannel", 0) : getNotificationsSettings().getInt("popupAll", 0) : getNotificationsSettings().getInt("popupGroup", 0);
        int[] iArr = this.I;
        return on6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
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
                str = uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? on6.M0(2131744878, "SoundDefault") : ringtone.getTitle(getParentActivity());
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
            co9 N = this.a.N(i);
            if (N != null) {
                this.b.t(N, i);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        x0(true);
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
        x0(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, v18.h0);
        getNotificationCenter().n(this, v18.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        a91 a91Var = this.b;
        if (a91Var != null) {
            a91Var.f();
        }
        getNotificationCenter().b(this, v18.h0);
        getNotificationCenter().b(this, v18.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            y0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final String p0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? getNotificationsSettings().getInt("priority_react", 1) : 1 : getNotificationsSettings().getInt("priority_stories", 1) : getNotificationsSettings().getInt("priority_channel", 1) : getNotificationsSettings().getInt("priority_messages", 1) : getNotificationsSettings().getInt("priority_group", 1);
        int[] iArr = this.J;
        return on6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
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
        b48 b48Var;
        int i2;
        gn9 adapter;
        d48 d48Var;
        g48 g48Var;
        ArrayList arrayList;
        boolean z;
        g48 g48Var2;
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
        g48 g48Var3;
        boolean z8;
        g48 g48Var4;
        if (getParentActivity() == null) {
            return;
        }
        if (this.a.getAdapter() == this.b && i >= 0) {
            ArrayList arrayList4 = this.M;
            if (i < arrayList4.size()) {
                b48Var = (b48) arrayList4.get(i);
                boolean z9 = true;
                if (b48Var == null && b48Var.a == 8) {
                    this.K = !this.K;
                    x0(true);
                    return;
                }
                byte b = 3;
                i2 = this.s;
                if (i2 != 3 && b48Var != null && (g48Var4 = b48Var.g) != null) {
                    y56 K = y56.K(this, view);
                    K.i = (byte) 3;
                    K.m(R.drawable.msg_mute, new u38(this, g48Var4, view, i, (byte) 5), on6.M0(2131747470, null), g48Var4.c <= 0 || g48Var4.f, false);
                    K.m(R.drawable.msg_unmute, new u38(this, g48Var4, view, i, (byte) 0), on6.M0(2131747467, null), g48Var4.c > 0 || g48Var4.f, false);
                    K.m(R.drawable.msg_delete, new u38(this, g48Var4, view, i, (byte) 1), on6.M0(2131751501, "DeleteException"), !g48Var4.f, true);
                    K.Z(this.a.b1(view, false));
                    K.c0();
                    return;
                }
                HashMap hashMap = this.y;
                if (i2 == 3) {
                    gn9 adapter2 = this.a.getAdapter();
                    d48 d48Var2 = this.d;
                    if (adapter2 == d48Var2) {
                        Object E = d48Var2.E(i);
                        if (E instanceof g48) {
                            g48Var3 = (g48) E;
                        } else {
                            boolean z10 = E instanceof TLRPC.User;
                            long j = z10 ? ((TLRPC.User) E).id : -((TLRPC.Chat) E).id;
                            if (!hashMap.containsKey(Long.valueOf(j))) {
                                g48 g48Var5 = new g48();
                                g48Var5.e = true;
                                g48Var5.d = j;
                                if (z10) {
                                    g48Var5.d = ((TLRPC.User) E).id;
                                } else {
                                    g48Var5.d = -((TLRPC.Chat) E).id;
                                }
                                g48Var3 = g48Var5;
                                z8 = true;
                                if (g48Var3 == null) {
                                    y56 K2 = y56.K(this, view);
                                    K2.i = (byte) 3;
                                    g48 g48Var6 = g48Var3;
                                    K2.m(R.drawable.msg_mute, new u38(this, g48Var6, view, z8, (byte) 2), on6.M0(2131747470, null), g48Var3.c <= 0 || g48Var3.f, false);
                                    K2.m(R.drawable.msg_unmute, new u38(this, g48Var6, view, z8, (byte) 3), on6.M0(2131747467, null), g48Var6.c > 0 || g48Var6.f, false);
                                    K2.m(R.drawable.msg_delete, new u38(this, g48Var6, view, i, (byte) 4), on6.M0(2131751501, "DeleteException"), (z8 || g48Var6.f) ? false : true, true);
                                    K2.Z(this.a.b1(view, false));
                                    K2.c0();
                                    return;
                                }
                                return;
                            }
                            g48Var3 = (g48) hashMap.get(Long.valueOf(j));
                        }
                        z8 = false;
                        if (g48Var3 == null) {
                        }
                    }
                }
                if (this.a.getAdapter() != this.d) {
                    if (b48Var == null) {
                        return;
                    }
                    if (b48Var.g == null) {
                        int i4 = b48Var.c;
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
                            bp3 bp3Var = new bp3(bundle);
                            bp3Var.H2 = new v38(this);
                            presentFragment(bp3Var);
                            return;
                        }
                        if (i4 == 7) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                            String M0 = on6.M0(2131747519, "NotificationsDeleteAllExceptionTitle");
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M0;
                            eeVar.X = on6.M0(2131747520, "NotificationsDeleteAllExceptionAlert");
                            alertDialog$Builder.j(on6.M0(2131751557, "Delete"), new v38(this));
                            alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), null);
                            showDialog(eeVar);
                            TextView textView = (TextView) eeVar.d(-1);
                            if (textView != null) {
                                m7c.X(textView, j6c.k7, null);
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
                                x0(true);
                                boolean z14 = this.h;
                                if (z14 != (this.n == null) && this.a != null && this.b != null) {
                                    this.h = !z14;
                                    x0(true);
                                }
                                l0();
                                return;
                            }
                            if (!v) {
                                getNotificationsController().U(i2, 0);
                                x0(true);
                                return;
                            }
                            ArrayList arrayList5 = this.x;
                            ArrayList arrayList6 = this.w;
                            final int i6 = this.currentAccount;
                            final gh1 gh1Var = new gh1(this, b);
                            Pattern pattern = ek.a;
                            if (getParentActivity() != null) {
                                boolean x = t38.n(i6).x(0L, null, false, false);
                                String[] strArr = {on6.M0(2131747463, null), on6.a0("MuteFor", null, 2131747987, on6.G(1, "Hours", new Object[0])), on6.a0("MuteFor", null, 2131747987, on6.G(2, "Days", new Object[0])), null, on6.M0(2131747464, null)};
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
                                            m7c.X(textView2, j6c.k7, null);
                                            arrayList2 = arrayList5;
                                            m7c.x(textView2, drawable2, j6c.j7, null, PorterDuff.Mode.MULTIPLY);
                                        } else {
                                            arrayList2 = arrayList5;
                                            z4 = z11;
                                            drawable = null;
                                            m7c.X(textView2, j6c.d5, null);
                                            m7c.x(textView2, drawable2, j6c.D5, null, PorterDuff.Mode.MULTIPLY);
                                        }
                                        wz8.x(textView2, 1, 16.0f, 1, 1);
                                        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable2, drawable, drawable, drawable);
                                        textView2.setTag(Integer.valueOf(i7));
                                        textView2.setBackgroundDrawable(j6c.K0(z4));
                                        int M = cm.M(24.0f);
                                        int M2 = cm.M(24.0f);
                                        int i8 = z4 ? 1 : 0;
                                        textView2.setPadding(M, i8, M2, i8);
                                        textView2.setSingleLine(true);
                                        textView2.setGravity(19);
                                        textView2.setCompoundDrawablePadding(cm.M(26.0f));
                                        textView2.setText(strArr[i7]);
                                        linearLayout.addView(textView2, zdf.r(-1, 48, 51));
                                        final ArrayList arrayList7 = arrayList6;
                                        final boolean z16 = x;
                                        arrayList3 = arrayList2;
                                        View.OnClickListener onClickListener = new View.OnClickListener(i6, z16, i5, this, arrayList3, arrayList7, gh1Var, alertDialog$Builder2) { // from class: fg
                                            public final /* synthetic */ int a;
                                            public final /* synthetic */ int b;
                                            public final /* synthetic */ NotificationsCustomSettingsActivity c;
                                            public final /* synthetic */ ArrayList d;
                                            public final /* synthetic */ ArrayList e;
                                            public final /* synthetic */ gh1 f;
                                            public final /* synthetic */ AlertDialog$Builder h;

                                            {
                                                this.b = i5;
                                                this.c = this;
                                                this.d = arrayList3;
                                                this.e = arrayList7;
                                                this.f = gh1Var;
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
                                                    t38.n(i10).U(i11, 0);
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
                                                        t38.n(i10).H(0L, i9, 0L);
                                                        t38.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                    }
                                                    i9 = currentTime;
                                                    t38.n(i10).H(0L, i9, 0L);
                                                    t38.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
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
                                                if (i12 < 0 || !d51.a(notificationsCustomSettingsActivity)) {
                                                    return;
                                                }
                                                d51.z(notificationsCustomSettingsActivity, i12, 0, null).j();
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
                                String M02 = on6.M0(2131747530, null);
                                ee eeVar2 = alertDialog$Builder2.a;
                                eeVar2.V = M02;
                                alertDialog$Builder2.n(linearLayout);
                                showDialog(eeVar2);
                                return;
                            }
                            return;
                        }
                        if (i4 == 3) {
                            if (view.isEnabled()) {
                                try {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, i2);
                                    presentFragment(new l48(bundle2, getResourceProvider()));
                                    return;
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        }
                        if (b48Var.a == 3) {
                            if (view.isEnabled()) {
                                showDialog(ek.t(getParentActivity(), 0L, 0L, this.s, new w38(this, view, i, (byte) 0), null));
                                return;
                            }
                            return;
                        }
                        float f3 = 4.0f;
                        if (i4 == 2) {
                            if (view.isEnabled()) {
                                Activity parentActivity = getParentActivity();
                                w38 w38Var = new w38(this, view, i, (byte) 1);
                                Pattern pattern2 = ek.a;
                                SharedPreferences sharedPreferences = ep7.s1(ztc.w0).c4;
                                int[] iArr2 = new int[1];
                                if (i2 == 1) {
                                    iArr2[0] = sharedPreferences.getInt("popupAll", 0);
                                } else if (i2 == 0) {
                                    iArr2[0] = sharedPreferences.getInt("popupGroup", 0);
                                } else {
                                    iArr2[0] = sharedPreferences.getInt("popupChannel", 0);
                                }
                                String[] strArr2 = {on6.M0(2131747787, null), on6.M0(2131747424, null), on6.M0(2131747425, null), on6.M0(2131754251, null)};
                                LinearLayout m = nk4.m(parentActivity, 1);
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(parentActivity);
                                int i9 = 0;
                                for (int i10 = 4; i9 < i10; i10 = 4) {
                                    ji9 ji9Var = new ji9(parentActivity, null);
                                    ji9Var.setTag(Integer.valueOf(i9));
                                    float f4 = f3;
                                    ji9Var.setPadding(cm.M(f3), 0, cm.M(f4), 0);
                                    ek.a(ji9Var, j6c.a7, j6c.y5, null);
                                    ji9Var.b(strArr2[i9], iArr2[0] == i9);
                                    m.addView(ji9Var);
                                    ji9Var.setOnClickListener(new eg((Object) iArr2, i2, (Object) alertDialog$Builder3, (Object) w38Var, (byte) 0));
                                    i9++;
                                    f3 = f4;
                                }
                                String M03 = on6.M0(2131746704, null);
                                ee eeVar3 = alertDialog$Builder3.a;
                                eeVar3.V = M03;
                                alertDialog$Builder3.n(m);
                                alertDialog$Builder3.j(on6.M0(2131752564, null), null);
                                showDialog(eeVar3);
                                return;
                            }
                            return;
                        }
                        if (i4 == 1) {
                            if (view.isEnabled()) {
                                String str = i2 == 1 ? "vibrate_messages" : i2 == 0 ? "vibrate_group" : i2 == 3 ? "vibrate_stories" : (i2 == 4 || i2 == 5) ? "vibrate_react" : "vibrate_channel";
                                showDialog(ek.V(getParentActivity(), 0L, 0L, str, new uf6((Object) this, (Object) view, (Object) str, i, (byte) 16), null));
                                return;
                            }
                            return;
                        }
                        if (i4 == 4) {
                            if (view.isEnabled()) {
                                showDialog(ek.F(getParentActivity(), 0L, 0L, this.s, new w38(this, view, i, (byte) 2), null));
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
                                    b48Var.i = true;
                                    z7 = true;
                                } else {
                                    edit2.putBoolean("EnableAllStories", false);
                                    this.n = Boolean.FALSE;
                                    this.r = false;
                                    b48Var.i = false;
                                    z7 = false;
                                }
                                if (view instanceof f3c) {
                                    ((f3c) view).setChecked(z7);
                                }
                                edit2.commit();
                                boolean z17 = this.r;
                                boolean z18 = this.h;
                                if (z17 != z18 && this.a != null && this.b != null) {
                                    this.h = !z18;
                                    x0(true);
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
                                if (view instanceof f3c) {
                                    ((f3c) view).setChecked(!z6);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i4 == 103 || i4 == 104) {
                            Object[] objArr = !on6.a0 ? f <= ((float) (view.getMeasuredWidth() - cm.M(76.0f))) : f >= ((float) cm.M(76.0f));
                            SharedPreferences notificationsSettings3 = getNotificationsSettings();
                            int i11 = b48Var.c;
                            if (objArr == true) {
                                String str2 = i11 == 103 ? "EnableReactionsMessages" : "EnableReactionsStories";
                                SharedPreferences.Editor edit4 = notificationsSettings3.edit();
                                edit4.putBoolean(str2, !notificationsSettings3.getBoolean(str2, true));
                                edit4.apply();
                                x0(true);
                                getNotificationsController().b0(i2);
                                return;
                            }
                            String str3 = i11 == 103 ? "EnableReactionsMessagesContacts" : "EnableReactionsStoriesContacts";
                            LinearLayout k = le9.k(context, 1);
                            boolean[] zArr = {notificationsSettings3.getBoolean(str3, false)};
                            ji9[] ji9VarArr = new ji9[2];
                            int i12 = 0;
                            while (i12 < 2) {
                                ji9 ji9Var2 = new ji9(context, getResourceProvider());
                                ji9VarArr[i12] = ji9Var2;
                                ji9Var2.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
                                ji9VarArr[i12].a(j6c.v0(null, j6c.a7, false), j6c.v0(null, j6c.y5, false));
                                ji9VarArr[i12].b(on6.M0(i12 == 0 ? 2131747455 : 2131747456, null), i12 == 0 ? !zArr[0] ? z9 : false : zArr[0]);
                                ji9 ji9Var3 = ji9VarArr[i12];
                                int i13 = j6c.c6;
                                m7c.R(ji9Var3, j6c.c0(j6c.v0(null, i13, false), 2, -1), null, m7c.M(i13), null);
                                k.addView(ji9VarArr[i12]);
                                ji9VarArr[i12].setOnClickListener(new ve((Object) zArr, i12, (Object) ji9VarArr, (byte) 10));
                                i12++;
                                z9 = z9;
                            }
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                            String M04 = on6.M0(2131747457, null);
                            ee eeVar4 = alertDialog$Builder4.a;
                            eeVar4.V = M04;
                            alertDialog$Builder4.n(k);
                            alertDialog$Builder4.g(on6.M0(2131752564, null), null);
                            alertDialog$Builder4.j(on6.M0(2131745550, null), new ou((Object) this, (Object) notificationsSettings3, (Object) zArr, str3, (byte) 16));
                            showDialog(eeVar4);
                            return;
                        }
                        return;
                    }
                }
                adapter = this.a.getAdapter();
                d48Var = this.d;
                if (adapter != d48Var) {
                    Object E2 = d48Var.E(i);
                    if (E2 instanceof g48) {
                        arrayList = this.d.d;
                        g48Var = (g48) E2;
                        z3 = false;
                    } else {
                        boolean z19 = E2 instanceof TLRPC.User;
                        long j2 = z19 ? ((TLRPC.User) E2).id : -((TLRPC.Chat) E2).id;
                        if (hashMap.containsKey(Long.valueOf(j2))) {
                            g48Var = (g48) hashMap.get(Long.valueOf(j2));
                            z2 = false;
                        } else {
                            g48 g48Var7 = new g48();
                            g48Var7.d = j2;
                            if (z19) {
                                g48Var7.d = ((TLRPC.User) E2).id;
                            } else {
                                g48Var7.d = -((TLRPC.Chat) E2).id;
                            }
                            g48Var = g48Var7;
                            z2 = true;
                        }
                        arrayList = this.x;
                        z3 = z2;
                    }
                    z = z3;
                } else {
                    g48Var = b48Var.g;
                    if (g48Var.f) {
                        return;
                    }
                    arrayList = this.x;
                    z = false;
                }
                g48Var2 = g48Var;
                ArrayList arrayList9 = arrayList;
                if (g48Var2 != null) {
                    return;
                }
                long j3 = g48Var2.d;
                uf2 uf2Var = new uf2(context, this.currentAccount, null, true, new y38(this, j3, t38.n(this.currentAccount).x(j3, null, false, false), g48Var2, z, i, arrayList9), getResourceProvider());
                uf2Var.e(j3, 0L, null);
                uf2Var.d(this, view, f, f2, false);
                return;
            }
        }
        b48Var = null;
        boolean z92 = true;
        if (b48Var == null) {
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
        d48Var = this.d;
        if (adapter != d48Var) {
        }
        g48Var2 = g48Var;
        ArrayList arrayList92 = arrayList;
        if (g48Var2 != null) {
        }
    }

    public final void s0(g48 g48Var, View view) {
        this.simpleActionBar.w(true);
        w0(g48Var, view, true);
    }

    public final void t0(g48 g48Var, View view) {
        this.simpleActionBar.w(true);
        w0(g48Var, view, false);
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
    public final void u0(ArrayList arrayList) {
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
                    g48 g48Var = new g48();
                    g48Var.d = longValue2;
                    arrayList10 = arrayList21;
                    ArrayList arrayList24 = arrayList12;
                    g48Var.b = ny6.w("custom_", longValue2, notificationsSettings, false);
                    int intValue = ((Integer) next.getValue()).intValue();
                    g48Var.c = intValue;
                    if (intValue != 0) {
                        Integer num = (Integer) all.get("notifyuntil_" + replace);
                        if (num != null) {
                            g48Var.a = num.intValue();
                        }
                    }
                    if (gl3.B(longValue2)) {
                        int i5 = (int) (4294967295L & longValue2);
                        TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf(i5));
                        if (a1 == null) {
                            arrayList18.add(Integer.valueOf(i5));
                            longSparseArray.put(longValue2, g48Var);
                        } else {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(a1.user_id));
                            if (X1 == null) {
                                arrayList16.add(Long.valueOf(a1.user_id));
                                longSparseArray.put(a1.user_id, g48Var);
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
                        arrayList11.add(g48Var);
                        arrayList12 = arrayList24;
                    } else if (gl3.D(longValue2)) {
                        TLRPC.User X12 = getMessagesController().X1(A2);
                        if (X12 == null) {
                            arrayList16.add(A2);
                            longSparseArray.put(longValue2, g48Var);
                        } else if (X12.deleted) {
                            it = it2;
                            arrayList20 = arrayList22;
                            arrayList19 = arrayList9;
                            arrayList14 = arrayList8;
                            arrayList13 = arrayList7;
                            arrayList21 = arrayList10;
                            arrayList12 = arrayList24;
                        }
                        arrayList11.add(g48Var);
                        arrayList12 = arrayList24;
                    } else {
                        long j2 = -longValue2;
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
                        if (M0 == null) {
                            arrayList17.add(Long.valueOf(j2));
                            longSparseArray.put(longValue2, g48Var);
                        } else if (!M0.left && !M0.kicked && M0.migrated_to == null) {
                            if (!dg2.T(M0) || M0.megagroup) {
                                arrayList12 = arrayList24;
                                arrayList12.add(g48Var);
                            } else {
                                arrayList15.add(g48Var);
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
                    g48 g48Var2 = new g48();
                    g48Var2.d = longValue;
                    g48Var2.e = true;
                    g48Var2.c = ((Boolean) next2.getValue()).booleanValue() ? 0 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (gl3.D(longValue)) {
                        TLRPC.User X13 = getMessagesController().X1(A);
                        if (X13 == null) {
                            arrayList16.add(A);
                            longSparseArray.put(longValue, g48Var2);
                        } else if (!X13.deleted) {
                        }
                        arrayList6 = arrayList25;
                        arrayList6.add(g48Var2);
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
            Collections.sort(arrayList, Comparator$-CC.comparingDouble(new x38((byte) 0)));
            int max = Math.max(0, arrayList.size() - 6);
            while (max < arrayList.size()) {
                long n = gl3.n(((TLRPC.TL_topPeer) arrayList.get(max)).peer);
                if (!hashSet.contains(Long.valueOf(n))) {
                    g48 g48Var3 = new g48();
                    g48Var3.d = n;
                    g48Var3.e = z;
                    g48Var3.c = 0;
                    g48Var3.f = z;
                    if (gl3.D(n)) {
                        TLRPC.User X14 = getMessagesController().X1(Long.valueOf(n));
                        if (X14 == null) {
                            arrayList16.add(Long.valueOf(n));
                            longSparseArray.put(n, g48Var3);
                        }
                        arrayList5 = arrayList26;
                        arrayList5.add(0, g48Var3);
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
                            pj4.g(e, z2);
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
                            cm.f3(new se5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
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
                        pj4.g(e, z2);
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
                        cm.f3(new se5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                    try {
                        getMessagesStorage().m0(arrayList16, arrayList3, false);
                    } catch (Exception e5) {
                        e = e5;
                        arrayList2 = arrayList28;
                        z2 = true;
                        pj4.g(e, z2);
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
                        cm.f3(new se5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
                if (arrayList17.isEmpty()) {
                    arrayList2 = arrayList28;
                } else {
                    sr7 messagesStorage = getMessagesStorage();
                    String join = TextUtils.join(",", arrayList17);
                    arrayList2 = arrayList28;
                    try {
                        messagesStorage.R(join, arrayList2);
                    } catch (Exception e6) {
                        e = e6;
                        z2 = true;
                        pj4.g(e, z2);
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
                        cm.f3(new se5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
            } catch (Exception e7) {
                e = e7;
                arrayList2 = arrayList28;
                arrayList3 = arrayList27;
                i = 0;
                z2 = true;
                pj4.g(e, z2);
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
                cm.f3(new se5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
            }
            size = arrayList2.size();
            for (i2 = i; i2 < size; i2++) {
                TLRPC.Chat chat = (TLRPC.Chat) arrayList2.get(i2);
                if (!chat.left && !chat.kicked && chat.migrated_to == null) {
                    g48 g48Var4 = (g48) longSparseArray.get(-chat.id);
                    longSparseArray.remove(-chat.id);
                    if (g48Var4 != null) {
                        if (!dg2.T(chat) || chat.megagroup) {
                            arrayList12.add(g48Var4);
                        } else {
                            arrayList15.add(g48Var4);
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
                longSparseArray.remove(gl3.E(((TLRPC.EncryptedChat) arrayList4.get(i4)).id));
            }
            size4 = longSparseArray.size();
            while (i < size4) {
                if (gl3.y(longSparseArray.keyAt(i))) {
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
        cm.f3(new se5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        ArrayList arrayList;
        if (this.s == 3) {
            l47.d0(this.currentAccount).P0(true);
            arrayList = new ArrayList(l47.d0(this.currentAccount).m1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new j18(this, arrayList, (byte) 6));
    }

    public final void w0(g48 g48Var, View view, boolean z) {
        String p = t38.p(g48Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean q0 = q0(this.currentAccount, g48Var.d);
        g48Var.c = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0;
        if (g48Var.f) {
            g48Var.f = false;
            edit.putBoolean(y40.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(g48Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, g48Var);
        } else if (q0) {
            edit.putBoolean(y40.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? bool == null || !bool.booleanValue() : bool != null && bool.booleanValue()) {
                m0(g48Var, view);
                return;
            }
            edit.putBoolean(y40.i("stories_", p), !z).commit();
        }
        if (view instanceof wtc) {
            wtc wtcVar = (wtc) view;
            wtcVar.f(g48Var, null, wtcVar.W);
        }
        getNotificationsController().c0(g48Var.d, 0L, false);
        x0(true);
    }

    public final void x0(boolean z) {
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
            String M0 = on6.M0(2131747450, null);
            b48 b48Var = new b48(0, true);
            b48Var.e = M0;
            arrayList4.add(b48Var);
            if (i == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(b48.b(101, on6.M0(2131747445, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    arrayList4.add(b48.b(v18.m1, on6.M0(2131747447, null), this.r && ((bool = this.n) == null || !bool.booleanValue())));
                }
                arrayList4.add(b48.d(-1, on6.M0(2131744242, null)));
            } else if (i == 4 || i == 5) {
                this.messagesRow = arrayList4.size();
                String M02 = on6.M0(2131747446, null);
                String M03 = on6.M0(!notificationsSettings.getBoolean("EnableReactionsMessages", true) ? 2131747452 : notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false) ? 2131747454 : 2131747453, null);
                boolean z2 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                b48 b48Var2 = new b48(6, true);
                b48Var2.c = v18.n1;
                b48Var2.d = R.drawable.msg_markunread;
                b48Var2.e = M02;
                b48Var2.f = M03;
                b48Var2.i = z2;
                arrayList4.add(b48Var2);
                this.storiesRow = arrayList4.size();
                String M04 = on6.M0(2131747443, null);
                String M05 = on6.M0(!notificationsSettings.getBoolean("EnableReactionsStories", true) ? 2131747452 : notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false) ? 2131747454 : 2131747453, null);
                boolean z3 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                b48 b48Var3 = new b48(6, true);
                b48Var3.c = v18.o1;
                b48Var3.d = R.drawable.msg_stories_saved;
                b48Var3.e = M04;
                b48Var3.f = M05;
                b48Var3.i = z3;
                arrayList4.add(b48Var3);
                arrayList4.add(b48.d(-1, null));
            } else {
                int i2 = i == 1 ? 2131747444 : i == 0 ? 2131747448 : 2131747449;
                this.showRow = arrayList4.size();
                arrayList4.add(b48.b(100, on6.M0(i2, null), getNotificationsController().v(i)));
                arrayList4.add(b48.d(-1, null));
            }
            String M06 = on6.M0(2131745587, null);
            b48 b48Var4 = new b48(0, true);
            b48Var4.e = M06;
            arrayList4.add(b48Var4);
            arrayList4.size();
            if (i == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(b48.b(0, on6.M0(2131747539, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
            } else if (i == 4 || i == 5) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(b48.b(0, on6.M0(2131747539, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            } else {
                boolean z4 = i != 0 ? i != 1 ? i != 2 ? false : notificationsSettings.getBoolean("EnablePreviewChannel", true) : notificationsSettings.getBoolean("EnablePreviewAll", true) : notificationsSettings.getBoolean("EnablePreviewGroup", true);
                this.previewRow = arrayList4.size();
                arrayList4.add(b48.b(0, on6.M0(2131748219, null), z4));
            }
            this.soundRow = arrayList4.size();
            String M07 = on6.M0(2131744881, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M08 = on6.M0(2131744878, "SoundDefault");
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
                string = c == null ? on6.M0(2131751638, "CustomSound") : l48.n0(c, kj4.C(c));
            } else if (string.equals("NoSound")) {
                string = on6.M0(2131747761, "NoSound");
            } else if (string.equals("Default")) {
                string = on6.M0(2131744878, "SoundDefault");
            }
            arrayList4.add(b48.c(3, M07, string));
            if (this.K) {
                this.lightColorRow = arrayList4.size();
                String M09 = on6.M0(2131748671, "LedColor");
                int n0 = n0();
                b48 b48Var5 = new b48(3, true);
                b48Var5.e = M09;
                b48Var5.h = n0;
                arrayList4.add(b48Var5);
                int i3 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? notificationsSettings.getInt("vibrate_react", 0) : 0 : notificationsSettings.getInt("vibrate_stories", 0) : notificationsSettings.getInt("vibrate_channel", 0) : notificationsSettings.getInt("vibrate_messages", 0) : notificationsSettings.getInt("vibrate_group", 0);
                this.vibrateRow = arrayList4.size();
                String M010 = on6.M0(2131743136, "Vibrate");
                int[] iArr = this.H;
                arrayList4.add(b48.c(1, M010, on6.M0(iArr[Utilities.j(i3, iArr.length - 1, 0)], null)));
                if (i == 1 || i == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(b48.c(2, on6.M0(2131746704, "PopupNotification"), o0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(b48.c(4, on6.M0(2131747512, "NotificationsImportance"), p0()));
                String M011 = on6.M0(2131747451, null);
                b48 b48Var6 = new b48(8, true);
                b48Var6.e = M011;
                b48Var6.d = 0;
                arrayList4.add(b48Var6);
            } else {
                String M012 = on6.M0(2131747442, null);
                b48 b48Var7 = new b48(8, true);
                b48Var7.e = M012;
                b48Var7.d = 1;
                arrayList4.add(b48Var7);
            }
            arrayList4.size();
            arrayList4.add(b48.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i != 4 && i != 5) {
            if (i != -1) {
                this.addExceptionRow = arrayList4.size();
                String M013 = on6.M0(2131747529, "NotificationsAddAnException");
                b48 b48Var8 = new b48(7, true);
                b48Var8.c = 6;
                b48Var8.d = R.drawable.msg_contact_add;
                b48Var8.e = M013;
                arrayList4.add(b48Var8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i4 = 0; i4 < this.w.size(); i4++) {
                    g48 g48Var = (g48) this.w.get(i4);
                    b48 b48Var9 = new b48(2, true);
                    b48Var9.g = g48Var;
                    arrayList4.add(b48Var9);
                }
            }
            if (this.x != null) {
                for (int i5 = 0; i5 < this.x.size(); i5++) {
                    g48 g48Var2 = (g48) this.x.get(i5);
                    b48 b48Var10 = new b48(2, true);
                    b48Var10.g = g48Var2;
                    arrayList4.add(b48Var10);
                }
            }
            arrayList4.size();
            if (i != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(b48.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M014 = on6.M0(2131747521, "NotificationsDeleteAllException");
                b48 b48Var11 = new b48(7, true);
                b48Var11.c = 7;
                b48Var11.d = 0;
                b48Var11.e = M014;
                arrayList4.add(b48Var11);
            }
        }
        a91 a91Var = this.b;
        if (a91Var != null) {
            if (z) {
                a91Var.E(arrayList, arrayList4);
            } else {
                a91Var.f();
            }
        }
    }

    public final void y0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.a != null) {
                int v0 = j6c.v0(null, j6c.s6, false);
                int v02 = j6c.v0(null, j6c.Rl, false);
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        bn9 bn9Var = this.a;
                        hiddenChildCount = i == 1 ? bn9Var.getHiddenChildCount() : i == 2 ? bn9Var.getCachedChildCount() : bn9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.a.getChildAt(i2);
                        } else {
                            bn9 bn9Var2 = this.a;
                            Z = i == 1 ? bn9Var2.Z(i2) : i == 2 ? bn9Var2.S(i2) : bn9Var2.R(i2);
                        }
                        if (Z instanceof wtc) {
                            wtc wtcVar = (wtc) Z;
                            wtcVar.e0 = true;
                            wtcVar.U = v0;
                            wtcVar.V = v02;
                            if (i != 0) {
                                ((wtc) Z).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
