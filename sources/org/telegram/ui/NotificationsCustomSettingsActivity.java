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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements fq7 {
    public final int[] H;
    public final int[] I;
    public final int[] J;
    public boolean K;
    public final ArrayList L;
    public final ArrayList M;
    public a89 a;
    public int addExceptionRow;
    public z71 b;
    public q24 c;
    public ss7 d;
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
        this.H = new int[]{2131742964, 2131744889, 2131742963, 2131748329, 2131747353};
        this.I = new int[]{2131747713, 2131747350, 2131747351, 2131754219};
        this.J = new int[]{2131747415, 2131747411, 2131747411, 2131747413, 2131747414, 2131747413};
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
                vs7 vs7Var = (vs7) this.x.get(i2);
                this.y.put(Long.valueOf(vs7Var.d), vs7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                vs7 vs7Var2 = (vs7) this.w.get(i3);
                this.y.put(Long.valueOf(vs7Var2.d), vs7Var2);
            }
        }
        if (z) {
            w0();
        }
    }

    public static boolean j0(int i, long j) {
        SharedPreferences sharedPreferences = rd7.w1(i).c4;
        StringBuilder sb = new StringBuilder("stories_");
        sb.append(j);
        return sharedPreferences.contains(sb.toString()) ? tm6.z("stories_", j, sharedPreferences, true) : sharedPreferences.contains("EnableAllStories") ? sharedPreferences.getBoolean("EnableAllStories", true) : r0(i, j);
    }

    public static boolean r0(int i, long j) {
        ArrayList arrayList = new ArrayList(ut6.e0(i).m1);
        Collections.sort(arrayList, Comparator$-CC.comparingDouble(new ms7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (pth.n(((z1d) arrayList.get(i3)).peer) == j) {
                i2 = i3;
            }
        }
        return i2 >= 0 && i2 >= arrayList.size() + (-5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.C6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.Z6));
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.s6));
        hashSet.add(Integer.valueOf(eve.g6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        sja sjaVar = this.simpleActionBar;
        if (this.s == -1) {
            sjaVar.setTitle(md6.M0(2131747444, "NotificationsExceptions"));
        } else {
            sjaVar.setTitle(md6.M0(2131747456, "Notifications"));
        }
        byte b = 14;
        this.simpleActionBar.setActionBarMenuOnItemClick(new kn5(this, b));
        ArrayList arrayList = this.x;
        byte b2 = 18;
        if (arrayList != null && !arrayList.isEmpty()) {
            zja a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
            a.O();
            a.H0 = new m30(this, b2);
            a.setSearchFieldHint(md6.M0(2131745365, "Search"));
        }
        this.d = new ss7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        q24 q24Var = new q24(context, null);
        this.c = q24Var;
        q24Var.setTextSize(18);
        this.c.setText(md6.M0(2131747747, "NoExceptions"));
        this.c.c();
        a89 a89Var = new a89(context, null);
        this.a = a89Var;
        a89Var.z1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new h66(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, f2i.c(-1.0f, -1));
        frameLayout.addView(this.c, f2i.c(-1.0f, -1));
        a89 a89Var2 = this.a;
        z71 z71Var = new z71(this, context, (byte) 3);
        this.b = z71Var;
        a89Var2.setAdapter(z71Var);
        this.a.setOnItemClickListener(new fi6(this, context, b));
        os7 os7Var = new os7(this);
        os7Var.c = (short) 150;
        os7Var.e = (short) 350;
        os7Var.f = (short) 0;
        os7Var.g = (short) 0;
        os7Var.d = (short) 0;
        os7Var.C = false;
        os7Var.i = new OvershootInterpolator(1.1f);
        os7Var.o = q33.h;
        os7Var.m = false;
        this.a.setItemAnimator(os7Var);
        this.a.setOnScrollListener(new d67(this, (byte) 5));
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != jq7.h0) {
            if (i == jq7.U0) {
                w0();
            }
        } else {
            z71 z71Var = this.b;
            if (z71Var != null) {
                z71Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        w92 w92Var = new w92(this, (byte) 5);
        arrayList.add(new hwe(this.a, 16, new Class[]{bh5.class, ase.class, cse.class, tte.class, vhf.class, vr7.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
        int i = eve.G6;
        arrayList.add(new hwe(this.a, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i));
        int i2 = eve.H6;
        arrayList.add(new hwe(this.a, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(this.a, 0, new Class[]{vhf.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, w92Var, eve.h6));
        arrayList.add(new hwe(this.a, 0, new Class[]{vr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.a, 0, new Class[]{vr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(this.a, 262144, new Class[]{wre.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.o6));
        arrayList.add(new hwe(this.a, 262144, new Class[]{wre.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.j7));
        arrayList.add(new hwe(this.a, 262144, new Class[]{wre.class}, new String[]{"imageView"}, (Drawable[]) null, (gwe) null, eve.p6));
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
    public final void k0() {
        boolean y;
        qs7 qs7Var;
        int i;
        int i2;
        ArrayList arrayList;
        boolean isEmpty = this.x.isEmpty();
        int i3 = this.s;
        if (isEmpty || i3 == 3) {
            int childCount = this.a.getChildCount();
            ArrayList arrayList2 = new ArrayList();
            byte b = 1;
            if (i3 == 3) {
                Boolean bool = this.n;
                y = bool == null || bool.booleanValue() || !((arrayList = this.x) == null || arrayList.isEmpty());
            } else {
                y = getNotificationsController().y(i3);
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.a.getChildAt(i4);
                k79 k79Var = (k79) this.a.W(childAt);
                this.a.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    ArrayList arrayList3 = this.M;
                    if (U < arrayList3.size()) {
                        qs7Var = (qs7) arrayList3.get(U);
                        boolean z = (qs7Var == null && ((i2 = qs7Var.c) == 102 || i2 == 101 || i2 == 100)) ? true : y;
                        i = k79Var.f;
                        View view = k79Var.a;
                        if (i != 0) {
                            ((bh5) view).a(arrayList2, z);
                        } else if (i == 1) {
                            ((ase) view).e(arrayList2, z);
                        } else if (i == 3) {
                            ((cse) view).a(arrayList2, z);
                        } else if (i == 5) {
                            ((tte) view).a(arrayList2, z);
                        }
                    }
                }
                qs7Var = null;
                if (qs7Var == null) {
                }
                i = k79Var.f;
                View view2 = k79Var.a;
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
            this.e.addListener(new rr7(this, b));
            this.e.setDuration(150L);
            this.e.start();
        }
    }

    public final void l0(vs7 vs7Var, View view) {
        String r = is7.r(vs7Var.d, 0L, false);
        getNotificationsSettings().edit().remove("stories_" + r).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(vs7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(vs7Var);
        }
        if (r0(this.currentAccount, vs7Var.d)) {
            vs7Var.f = true;
            vs7Var.c = 0;
            this.w.add(vs7Var);
        }
        if (view instanceof vhf) {
            vhf vhfVar = (vhf) view;
            vhfVar.f(vs7Var, null, vhfVar.W);
        }
        getNotificationsController().i0(vs7Var.d, 0L, false);
        y0(true);
    }

    public final int m0() {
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
            if (cse.f[i3] == i) {
                return cse.e[i3];
            }
        }
        return i;
    }

    public final String n0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? 0 : getNotificationsSettings().getInt("popupChannel", 0) : getNotificationsSettings().getInt("popupAll", 0) : getNotificationsSettings().getInt("popupGroup", 0);
        int[] iArr = this.I;
        return md6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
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
                str = uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? md6.M0(2131744771, "SoundDefault") : ringtone.getTitle(getParentActivity());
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
            getNotificationsController().h0(i3);
            z89 N = this.a.N(i);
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
        getNotificationCenter().n(this, jq7.h0);
        getNotificationCenter().n(this, jq7.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        z71 z71Var = this.b;
        if (z71Var != null) {
            z71Var.f();
        }
        getNotificationCenter().b(this, jq7.h0);
        getNotificationCenter().b(this, jq7.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            z0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final String p0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? getNotificationsSettings().getInt("priority_react", 1) : 1 : getNotificationsSettings().getInt("priority_stories", 1) : getNotificationsSettings().getInt("priority_channel", 1) : getNotificationsSettings().getInt("priority_messages", 1) : getNotificationsSettings().getInt("priority_group", 1);
        int[] iArr = this.J;
        return md6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:312:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x07e4  */
    /* JADX WARN: Removed duplicated region for block: B:320:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:334:0x07d6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0(Context context, View view, int i, float f, float f2) {
        qs7 qs7Var;
        int i2;
        d89 adapter;
        ss7 ss7Var;
        vs7 vs7Var;
        ArrayList arrayList;
        boolean z;
        vs7 vs7Var2;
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
        vs7 vs7Var3;
        boolean z8;
        vs7 vs7Var4;
        if (getParentActivity() == null) {
            return;
        }
        if (this.a.getAdapter() == this.b && i >= 0) {
            ArrayList arrayList4 = this.M;
            if (i < arrayList4.size()) {
                qs7Var = (qs7) arrayList4.get(i);
                boolean z9 = true;
                char c = 1;
                if (qs7Var == null && qs7Var.a == 8) {
                    this.K = !this.K;
                    y0(true);
                    return;
                }
                byte b = 3;
                i2 = this.s;
                if (i2 != 3 && qs7Var != null && (vs7Var4 = qs7Var.g) != null) {
                    uv5 K = uv5.K(this, view);
                    K.i = (byte) 3;
                    K.m(R.drawable.msg_mute, new js7(this, vs7Var4, view, i, (byte) 5), md6.M0(2131747396, null), vs7Var4.c <= 0 || vs7Var4.f, false);
                    K.m(R.drawable.msg_unmute, new js7(this, vs7Var4, view, i, (byte) 0), md6.M0(2131747393, null), vs7Var4.c > 0 || vs7Var4.f, false);
                    K.m(R.drawable.msg_delete, new js7(this, vs7Var4, view, i, (byte) 1), md6.M0(2131751465, "DeleteException"), !vs7Var4.f, true);
                    K.Z(this.a.c1(view, false));
                    K.c0();
                    return;
                }
                HashMap hashMap = this.y;
                if (i2 == 3) {
                    d89 adapter2 = this.a.getAdapter();
                    ss7 ss7Var2 = this.d;
                    if (adapter2 == ss7Var2) {
                        Object E = ss7Var2.E(i);
                        if (E instanceof vs7) {
                            vs7Var3 = (vs7) E;
                        } else {
                            boolean z10 = E instanceof w8d;
                            long j = z10 ? ((w8d) E).id : -((jlb) E).id;
                            if (!hashMap.containsKey(Long.valueOf(j))) {
                                vs7 vs7Var5 = new vs7();
                                vs7Var5.e = true;
                                vs7Var5.d = j;
                                if (z10) {
                                    vs7Var5.d = ((w8d) E).id;
                                } else {
                                    vs7Var5.d = -((jlb) E).id;
                                }
                                vs7Var3 = vs7Var5;
                                z8 = true;
                                if (vs7Var3 == null) {
                                    uv5 K2 = uv5.K(this, view);
                                    K2.i = (byte) 3;
                                    vs7 vs7Var6 = vs7Var3;
                                    K2.m(R.drawable.msg_mute, new js7(this, vs7Var6, view, z8, (byte) 2), md6.M0(2131747396, null), vs7Var3.c <= 0 || vs7Var3.f, false);
                                    K2.m(R.drawable.msg_unmute, new js7(this, vs7Var6, view, z8, (byte) 3), md6.M0(2131747393, null), vs7Var6.c > 0 || vs7Var6.f, false);
                                    K2.m(R.drawable.msg_delete, new js7(this, vs7Var6, view, i, (byte) 4), md6.M0(2131751465, "DeleteException"), (z8 || vs7Var6.f) ? false : true, true);
                                    K2.Z(this.a.c1(view, false));
                                    K2.c0();
                                    return;
                                }
                                return;
                            }
                            vs7Var3 = (vs7) hashMap.get(Long.valueOf(j));
                        }
                        z8 = false;
                        if (vs7Var3 == null) {
                        }
                    }
                }
                if (this.a.getAdapter() != this.d) {
                    if (qs7Var == null) {
                        return;
                    }
                    if (qs7Var.g == null) {
                        int i4 = qs7Var.c;
                        byte b2 = 2;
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
                            dk3 dk3Var = new dk3(bundle);
                            dk3Var.H2 = new ks7(this);
                            presentFragment(dk3Var);
                            return;
                        }
                        if (i4 == 7) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                            String M0 = md6.M0(2131747445, "NotificationsDeleteAllExceptionTitle");
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            bfVar.X = md6.M0(2131747446, "NotificationsDeleteAllExceptionAlert");
                            alertDialog$Builder.j(md6.M0(2131751521, "Delete"), new ks7(this));
                            alertDialog$Builder.g(md6.M0(2131752532, "Cancel"), null);
                            showDialog(bfVar);
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                fwe.X(textView, eve.k7, null);
                                return;
                            }
                            return;
                        }
                        if (i4 == 100 || i4 == 101) {
                            boolean z11 = false;
                            boolean y = getNotificationsController().y(i2);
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
                                getNotificationsController().h0(i2);
                                y0(true);
                                boolean z14 = this.h;
                                if (z14 != (this.n == null) && this.a != null && this.b != null) {
                                    this.h = !z14;
                                    y0(true);
                                }
                                k0();
                                return;
                            }
                            if (!y) {
                                getNotificationsController().Z(i2, 0);
                                y0(true);
                                return;
                            }
                            ArrayList arrayList5 = this.x;
                            ArrayList arrayList6 = this.w;
                            final int i6 = this.currentAccount;
                            final vf1 vf1Var = new vf1(this, b);
                            Pattern pattern = sk.a;
                            if (getParentActivity() != null) {
                                boolean A = is7.o(i6).A(0L, null, false, false);
                                String[] strArr = {md6.M0(2131747389, null), md6.a0("MuteFor", null, 2131747913, md6.G(1, "Hours", new Object[0])), md6.a0("MuteFor", null, 2131747913, md6.G(2, "Days", new Object[0])), null, md6.M0(2131747390, null)};
                                int[] iArr = {R.drawable.notifications_on, R.drawable.notifications_mute1h, R.drawable.notifications_mute2d, R.drawable.notifications_settings, R.drawable.notifications_off};
                                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                                linearLayout.setOrientation(1);
                                final AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                int i7 = 0;
                                while (i7 < 5) {
                                    if (strArr[i7] == null) {
                                        boolean z15 = A;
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
                                            fwe.X(textView2, eve.k7, null);
                                            arrayList2 = arrayList5;
                                            fwe.x(textView2, drawable2, eve.j7, null, PorterDuff.Mode.MULTIPLY);
                                        } else {
                                            arrayList2 = arrayList5;
                                            z4 = z11;
                                            drawable = null;
                                            fwe.X(textView2, eve.d5, null);
                                            fwe.x(textView2, drawable2, eve.D5, null, PorterDuff.Mode.MULTIPLY);
                                        }
                                        qm8.x(textView2, 1, 16.0f, 1, 1);
                                        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable2, drawable, drawable, drawable);
                                        textView2.setTag(Integer.valueOf(i7));
                                        textView2.setBackgroundDrawable(eve.L0(z4));
                                        boolean z16 = z4;
                                        textView2.setPadding(pm.M(24.0f), z16 ? 1 : 0, pm.M(24.0f), z16 ? 1 : 0);
                                        textView2.setSingleLine(true);
                                        textView2.setGravity(19);
                                        textView2.setCompoundDrawablePadding(pm.M(26.0f));
                                        textView2.setText(strArr[i7]);
                                        linearLayout.addView(textView2, f2i.r(-1, 48, 51));
                                        final ArrayList arrayList7 = arrayList6;
                                        final boolean z17 = A;
                                        arrayList3 = arrayList2;
                                        View.OnClickListener onClickListener = new View.OnClickListener(i6, z17, i5, this, arrayList3, arrayList7, vf1Var, alertDialog$Builder2) { // from class: fh
                                            public final /* synthetic */ int a;
                                            public final /* synthetic */ int b;
                                            public final /* synthetic */ NotificationsCustomSettingsActivity c;
                                            public final /* synthetic */ ArrayList d;
                                            public final /* synthetic */ ArrayList e;
                                            public final /* synthetic */ vf1 f;
                                            public final /* synthetic */ AlertDialog$Builder h;

                                            {
                                                this.b = i5;
                                                this.c = this;
                                                this.d = arrayList3;
                                                this.e = arrayList7;
                                                this.f = vf1Var;
                                                this.h = alertDialog$Builder2;
                                            }

                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view2) {
                                                int i8;
                                                int intValue = ((Integer) view2.getTag()).intValue();
                                                int i9 = this.a;
                                                int i10 = this.b;
                                                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.c;
                                                int i11 = 3;
                                                if (intValue == 0) {
                                                    is7.o(i9).Z(i10, 0);
                                                } else if (intValue == 3) {
                                                    notificationsCustomSettingsActivity.presentFragment(new NotificationsCustomSettingsActivity(i10, this.d, this.e, false));
                                                } else {
                                                    int currentTime = ConnectionsManager.getInstance(i9).getCurrentTime();
                                                    if (intValue == 1) {
                                                        currentTime += 3600;
                                                    } else if (intValue == 2) {
                                                        currentTime += 172800;
                                                    } else if (intValue == 4) {
                                                        i8 = Integer.MAX_VALUE;
                                                        is7.o(i9).M(0L, i8, 0L);
                                                        is7.o(i9).Z(i10, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                    }
                                                    i8 = currentTime;
                                                    is7.o(i9).M(0L, i8, 0L);
                                                    is7.o(i9).Z(i10, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                }
                                                this.f.a(intValue);
                                                this.h.a.M0.run();
                                                if (intValue == 0) {
                                                    i11 = 4;
                                                } else if (intValue == 1) {
                                                    i11 = 0;
                                                } else if (intValue == 2) {
                                                    i11 = 2;
                                                } else if (intValue != 4) {
                                                    i11 = -1;
                                                }
                                                if (i11 < 0 || !d41.a(notificationsCustomSettingsActivity)) {
                                                    return;
                                                }
                                                d41.z(notificationsCustomSettingsActivity, i11, 0, null).j();
                                            }
                                        };
                                        i3 = i5;
                                        z5 = z17;
                                        arrayList6 = arrayList7;
                                        textView2.setOnClickListener(onClickListener);
                                    }
                                    i7++;
                                    ArrayList arrayList8 = arrayList3;
                                    A = z5;
                                    arrayList5 = arrayList8;
                                    i5 = i3;
                                    z11 = z4;
                                }
                                String M02 = md6.M0(2131747456, null);
                                bf bfVar2 = alertDialog$Builder2.a;
                                bfVar2.V = M02;
                                alertDialog$Builder2.n(linearLayout);
                                showDialog(bfVar2);
                                return;
                            }
                            return;
                        }
                        if (i4 == 3) {
                            if (view.isEnabled()) {
                                try {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, i2);
                                    presentFragment(new zs7(bundle2, getResourceProvider()));
                                    return;
                                } catch (Exception e) {
                                    xc4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        }
                        if (qs7Var.a == 3) {
                            if (view.isEnabled()) {
                                showDialog(sk.t(getParentActivity(), 0L, 0L, this.s, new ls7(this, view, i, (byte) 0), null));
                                return;
                            }
                            return;
                        }
                        float f3 = 4.0f;
                        if (i4 == 2) {
                            if (view.isEnabled()) {
                                Activity parentActivity = getParentActivity();
                                ls7 ls7Var = new ls7(this, view, i, c == true ? 1 : 0);
                                Pattern pattern2 = sk.a;
                                SharedPreferences sharedPreferences = rd7.w1(yhf.w0).c4;
                                int[] iArr2 = new int[1];
                                if (i2 == 1) {
                                    iArr2[0] = sharedPreferences.getInt("popupAll", 0);
                                } else if (i2 == 0) {
                                    iArr2[0] = sharedPreferences.getInt("popupGroup", 0);
                                } else {
                                    iArr2[0] = sharedPreferences.getInt("popupChannel", 0);
                                }
                                String[] strArr2 = {md6.M0(2131747713, null), md6.M0(2131747350, null), md6.M0(2131747351, null), md6.M0(2131754219, null)};
                                LinearLayout n = vd4.n(parentActivity, 1);
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(parentActivity);
                                int i8 = 0;
                                for (int i9 = 4; i8 < i9; i9 = 4) {
                                    u39 u39Var = new u39(parentActivity, null);
                                    u39Var.setTag(Integer.valueOf(i8));
                                    float f4 = f3;
                                    u39Var.setPadding(pm.M(f3), 0, pm.M(f4), 0);
                                    sk.a(u39Var, eve.a7, eve.y5, null);
                                    u39Var.b(strArr2[i8], iArr2[0] == i8);
                                    n.addView(u39Var);
                                    u39Var.setOnClickListener(new eh((Object) iArr2, i2, (Object) alertDialog$Builder3, (Object) ls7Var, (byte) 0));
                                    i8++;
                                    f3 = f4;
                                }
                                String M03 = md6.M0(2131746629, null);
                                bf bfVar3 = alertDialog$Builder3.a;
                                bfVar3.V = M03;
                                alertDialog$Builder3.n(n);
                                alertDialog$Builder3.j(md6.M0(2131752532, null), null);
                                showDialog(bfVar3);
                                return;
                            }
                            return;
                        }
                        if (i4 == 1) {
                            if (view.isEnabled()) {
                                String str = i2 == 1 ? "vibrate_messages" : i2 == 0 ? "vibrate_group" : i2 == 3 ? "vibrate_stories" : (i2 == 4 || i2 == 5) ? "vibrate_react" : "vibrate_channel";
                                showDialog(sk.V(getParentActivity(), 0L, 0L, str, new g56((Object) this, (Object) view, (Object) str, i, (byte) 14), null));
                                return;
                            }
                            return;
                        }
                        if (i4 == 4) {
                            if (view.isEnabled()) {
                                showDialog(sk.F(getParentActivity(), 0L, 0L, this.s, new ls7(this, view, i, b2), null));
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
                                    qs7Var.i = true;
                                    z7 = true;
                                } else {
                                    edit2.putBoolean("EnableAllStories", false);
                                    this.n = Boolean.FALSE;
                                    this.r = false;
                                    qs7Var.i = false;
                                    z7 = false;
                                }
                                if (view instanceof ase) {
                                    ((ase) view).setChecked(z7);
                                }
                                edit2.commit();
                                boolean z18 = this.r;
                                boolean z19 = this.h;
                                if (z18 != z19 && this.a != null && this.b != null) {
                                    this.h = !z19;
                                    y0(true);
                                }
                                getNotificationsController().h0(i2);
                                k0();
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
                                getNotificationsController().h0(i2);
                                if (view instanceof ase) {
                                    ((ase) view).setChecked(!z6);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i4 == 103 || i4 == 104) {
                            Object[] objArr = !md6.a0 ? f <= ((float) (view.getMeasuredWidth() - pm.M(76.0f))) : f >= ((float) pm.M(76.0f));
                            SharedPreferences notificationsSettings3 = getNotificationsSettings();
                            int i10 = qs7Var.c;
                            if (objArr == true) {
                                String str2 = i10 == 103 ? "EnableReactionsMessages" : "EnableReactionsStories";
                                SharedPreferences.Editor edit4 = notificationsSettings3.edit();
                                edit4.putBoolean(str2, !notificationsSettings3.getBoolean(str2, true));
                                edit4.apply();
                                y0(true);
                                getNotificationsController().h0(i2);
                                return;
                            }
                            String str3 = i10 == 103 ? "EnableReactionsMessagesContacts" : "EnableReactionsStoriesContacts";
                            LinearLayout j2 = s98.j(context, 1);
                            boolean[] zArr = {notificationsSettings3.getBoolean(str3, false)};
                            u39[] u39VarArr = new u39[2];
                            int i11 = 0;
                            while (i11 < 2) {
                                u39 u39Var2 = new u39(context, getResourceProvider());
                                u39VarArr[i11] = u39Var2;
                                u39Var2.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                                u39VarArr[i11].a(eve.v0(null, eve.a7, false), eve.v0(null, eve.y5, false));
                                u39VarArr[i11].b(md6.M0(i11 == 0 ? 2131747381 : 2131747382, null), i11 == 0 ? !zArr[0] ? z9 : false : zArr[0]);
                                u39 u39Var3 = u39VarArr[i11];
                                int i12 = eve.c6;
                                fwe.R(u39Var3, eve.d0(eve.v0(null, i12, false), 2, -1), null, fwe.M(i12), null);
                                j2.addView(u39VarArr[i11]);
                                u39VarArr[i11].setOnClickListener(new ag((Object) zArr, i11, (Object) u39VarArr, (byte) 10));
                                i11++;
                                z9 = z9;
                            }
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                            String M04 = md6.M0(2131747383, null);
                            bf bfVar4 = alertDialog$Builder4.a;
                            bfVar4.V = M04;
                            alertDialog$Builder4.n(j2);
                            alertDialog$Builder4.g(md6.M0(2131752532, null), null);
                            alertDialog$Builder4.j(md6.M0(2131745475, null), new zu((Object) this, (Object) notificationsSettings3, str3, (Object) zArr, (byte) 16));
                            showDialog(bfVar4);
                            return;
                        }
                        return;
                    }
                }
                adapter = this.a.getAdapter();
                ss7Var = this.d;
                if (adapter != ss7Var) {
                    Object E2 = ss7Var.E(i);
                    if (E2 instanceof vs7) {
                        arrayList = this.d.d;
                        vs7Var = (vs7) E2;
                        z3 = false;
                    } else {
                        boolean z20 = E2 instanceof w8d;
                        long j3 = z20 ? ((w8d) E2).id : -((jlb) E2).id;
                        if (hashMap.containsKey(Long.valueOf(j3))) {
                            vs7Var = (vs7) hashMap.get(Long.valueOf(j3));
                            z2 = false;
                        } else {
                            vs7 vs7Var7 = new vs7();
                            vs7Var7.d = j3;
                            if (z20) {
                                vs7Var7.d = ((w8d) E2).id;
                            } else {
                                vs7Var7.d = -((jlb) E2).id;
                            }
                            vs7Var = vs7Var7;
                            z2 = true;
                        }
                        arrayList = this.x;
                        z3 = z2;
                    }
                    z = z3;
                } else {
                    vs7Var = qs7Var.g;
                    if (vs7Var.f) {
                        return;
                    }
                    arrayList = this.x;
                    z = false;
                }
                vs7Var2 = vs7Var;
                ArrayList arrayList9 = arrayList;
                if (vs7Var2 != null) {
                    return;
                }
                long j4 = vs7Var2.d;
                dc2 dc2Var = new dc2(context, this.currentAccount, null, true, new ns7(this, j4, is7.o(this.currentAccount).A(j4, null, false, false), vs7Var2, z, i, arrayList9), getResourceProvider());
                dc2Var.e(j4, 0L, null);
                dc2Var.d(this, view, f, f2, false);
                return;
            }
        }
        qs7Var = null;
        boolean z92 = true;
        char c2 = 1;
        if (qs7Var == null) {
        }
        byte b3 = 3;
        i2 = this.s;
        if (i2 != 3) {
        }
        HashMap hashMap2 = this.y;
        if (i2 == 3) {
        }
        if (this.a.getAdapter() != this.d) {
        }
        adapter = this.a.getAdapter();
        ss7Var = this.d;
        if (adapter != ss7Var) {
        }
        vs7Var2 = vs7Var;
        ArrayList arrayList92 = arrayList;
        if (vs7Var2 != null) {
        }
    }

    public final void t0(vs7 vs7Var, View view) {
        this.simpleActionBar.y(true);
        x0(vs7Var, view, true);
    }

    public final void u0(vs7 vs7Var, View view) {
        this.simpleActionBar.y(true);
        x0(vs7Var, view, false);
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
        Long B;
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
                Long B2 = Utilities.B(replace);
                ArrayList arrayList23 = arrayList13;
                arrayList8 = arrayList14;
                long longValue2 = B2.longValue();
                if (longValue2 == 0 || longValue2 == j) {
                    arrayList10 = arrayList21;
                    arrayList7 = arrayList23;
                } else {
                    arrayList7 = arrayList23;
                    vs7 vs7Var = new vs7();
                    vs7Var.d = longValue2;
                    arrayList10 = arrayList21;
                    ArrayList arrayList24 = arrayList12;
                    vs7Var.b = tm6.z("custom_", longValue2, notificationsSettings, false);
                    int intValue = ((Integer) next.getValue()).intValue();
                    vs7Var.c = intValue;
                    if (intValue != 0) {
                        Integer num = (Integer) all.get("notifyuntil_" + replace);
                        if (num != null) {
                            vs7Var.a = num.intValue();
                        }
                    }
                    if (pth.B(longValue2)) {
                        int i5 = (int) (4294967295L & longValue2);
                        eub c1 = getMessagesController().c1(Integer.valueOf(i5));
                        if (c1 == null) {
                            arrayList18.add(Integer.valueOf(i5));
                            longSparseArray.put(longValue2, vs7Var);
                        } else {
                            w8d b2 = getMessagesController().b2(Long.valueOf(c1.user_id));
                            if (b2 == null) {
                                arrayList16.add(Long.valueOf(c1.user_id));
                                longSparseArray.put(c1.user_id, vs7Var);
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
                        arrayList11.add(vs7Var);
                        arrayList12 = arrayList24;
                    } else if (pth.D(longValue2)) {
                        w8d b22 = getMessagesController().b2(B2);
                        if (b22 == null) {
                            arrayList16.add(B2);
                            longSparseArray.put(longValue2, vs7Var);
                        } else if (b22.deleted) {
                            it = it2;
                            arrayList20 = arrayList22;
                            arrayList19 = arrayList9;
                            arrayList14 = arrayList8;
                            arrayList13 = arrayList7;
                            arrayList21 = arrayList10;
                            arrayList12 = arrayList24;
                        }
                        arrayList11.add(vs7Var);
                        arrayList12 = arrayList24;
                    } else {
                        long j2 = -longValue2;
                        jlb O0 = getMessagesController().O0(Long.valueOf(j2));
                        if (O0 == null) {
                            arrayList17.add(Long.valueOf(j2));
                            longSparseArray.put(longValue2, vs7Var);
                        } else if (!O0.left && !O0.kicked && O0.migrated_to == null) {
                            if (!lc2.T(O0) || O0.megagroup) {
                                arrayList12 = arrayList24;
                                arrayList12.add(vs7Var);
                            } else {
                                arrayList15.add(vs7Var);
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
                    B = Utilities.B(key2.substring(8));
                    longValue = B.longValue();
                } catch (Exception unused) {
                }
                if (longValue != 0 && longValue != j) {
                    vs7 vs7Var2 = new vs7();
                    vs7Var2.d = longValue;
                    vs7Var2.e = true;
                    vs7Var2.c = ((Boolean) next2.getValue()).booleanValue() ? 0 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (pth.D(longValue)) {
                        w8d b23 = getMessagesController().b2(B);
                        if (b23 == null) {
                            arrayList16.add(B);
                            longSparseArray.put(longValue, vs7Var2);
                        } else if (!b23.deleted) {
                        }
                        arrayList6 = arrayList25;
                        arrayList6.add(vs7Var2);
                        hashSet.add(B);
                        arrayList25 = arrayList6;
                    }
                }
            }
            arrayList6 = arrayList25;
            arrayList25 = arrayList6;
        }
        ArrayList arrayList30 = arrayList25;
        if (arrayList != null) {
            Collections.sort(arrayList, Comparator$-CC.comparingDouble(new ms7((byte) 0)));
            int max = Math.max(0, arrayList.size() - 6);
            while (max < arrayList.size()) {
                long n = pth.n(((z1d) arrayList.get(max)).peer);
                if (!hashSet.contains(Long.valueOf(n))) {
                    vs7 vs7Var3 = new vs7();
                    vs7Var3.d = n;
                    vs7Var3.e = z;
                    vs7Var3.c = 0;
                    vs7Var3.f = z;
                    if (pth.D(n)) {
                        w8d b24 = getMessagesController().b2(Long.valueOf(n));
                        if (b24 == null) {
                            arrayList16.add(Long.valueOf(n));
                            longSparseArray.put(n, vs7Var3);
                        }
                        arrayList5 = arrayList26;
                        arrayList5.add(0, vs7Var3);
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
                            getMessagesStorage().X(TextUtils.join(",", arrayList18), arrayList4, arrayList16);
                        } catch (Exception e) {
                            e = e;
                            arrayList2 = arrayList28;
                            arrayList3 = arrayList27;
                            z2 = true;
                            i = 0;
                            xc4.g(e, z2);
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
                            pm.h3(new c75(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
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
                        xc4.g(e, z2);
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
                        pm.h3(new c75(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                    try {
                        getMessagesStorage().o0(arrayList16, arrayList3, false);
                    } catch (Exception e5) {
                        e = e5;
                        arrayList2 = arrayList28;
                        z2 = true;
                        xc4.g(e, z2);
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
                        pm.h3(new c75(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
                if (arrayList17.isEmpty()) {
                    arrayList2 = arrayList28;
                } else {
                    hg7 messagesStorage = getMessagesStorage();
                    String join = TextUtils.join(",", arrayList17);
                    arrayList2 = arrayList28;
                    try {
                        messagesStorage.T(join, arrayList2);
                    } catch (Exception e6) {
                        e = e6;
                        z2 = true;
                        xc4.g(e, z2);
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
                        pm.h3(new c75(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
            } catch (Exception e7) {
                e = e7;
                arrayList2 = arrayList28;
                arrayList3 = arrayList27;
                i = 0;
                z2 = true;
                xc4.g(e, z2);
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
                pm.h3(new c75(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
            }
            size = arrayList2.size();
            for (i2 = i; i2 < size; i2++) {
                jlb jlbVar = (jlb) arrayList2.get(i2);
                if (!jlbVar.left && !jlbVar.kicked && jlbVar.migrated_to == null) {
                    vs7 vs7Var4 = (vs7) longSparseArray.get(-jlbVar.id);
                    longSparseArray.remove(-jlbVar.id);
                    if (vs7Var4 != null) {
                        if (!lc2.T(jlbVar) || jlbVar.megagroup) {
                            arrayList12.add(vs7Var4);
                        } else {
                            arrayList15.add(vs7Var4);
                        }
                    }
                }
            }
            size2 = arrayList3.size();
            for (i3 = i; i3 < size2; i3++) {
                w8d w8dVar = (w8d) arrayList3.get(i3);
                if (!w8dVar.deleted) {
                    longSparseArray.remove(w8dVar.id);
                }
            }
            size3 = arrayList4.size();
            for (i4 = i; i4 < size3; i4++) {
                longSparseArray.remove(pth.E(((eub) arrayList4.get(i4)).id));
            }
            size4 = longSparseArray.size();
            while (i < size4) {
                if (pth.y(longSparseArray.keyAt(i))) {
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
        pm.h3(new c75(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
    }

    public final void w0() {
        ArrayList arrayList;
        if (this.s == 3) {
            ut6.e0(this.currentAccount).Q0(true);
            arrayList = new ArrayList(ut6.e0(this.currentAccount).m1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new qo7(this, arrayList, (byte) 11));
    }

    public final void x0(vs7 vs7Var, View view, boolean z) {
        String r = is7.r(vs7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean r0 = r0(this.currentAccount, vs7Var.d);
        vs7Var.c = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0;
        if (vs7Var.f) {
            vs7Var.f = false;
            edit.putBoolean(b50.i("stories_", r), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(vs7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, vs7Var);
        } else if (r0) {
            edit.putBoolean(b50.i("stories_", r), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? bool == null || !bool.booleanValue() : bool != null && bool.booleanValue()) {
                l0(vs7Var, view);
                return;
            }
            edit.putBoolean(b50.i("stories_", r), !z).commit();
        }
        if (view instanceof vhf) {
            vhf vhfVar = (vhf) view;
            vhfVar.f(vs7Var, null, vhfVar.W);
        }
        getNotificationsController().i0(vs7Var.d, 0L, false);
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
            String M0 = md6.M0(2131747376, null);
            qs7 qs7Var = new qs7(0, true);
            qs7Var.e = M0;
            arrayList4.add(qs7Var);
            if (i == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(qs7.b(101, md6.M0(2131747371, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    arrayList4.add(qs7.b(jq7.m1, md6.M0(2131747373, null), this.r && ((bool = this.n) == null || !bool.booleanValue())));
                }
                arrayList4.add(qs7.d(-1, md6.M0(2131744101, null)));
            } else if (i == 4 || i == 5) {
                this.messagesRow = arrayList4.size();
                String M02 = md6.M0(2131747372, null);
                String M03 = md6.M0(!notificationsSettings.getBoolean("EnableReactionsMessages", true) ? 2131747378 : notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false) ? 2131747380 : 2131747379, null);
                boolean z2 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                qs7 qs7Var2 = new qs7(6, true);
                qs7Var2.c = jq7.n1;
                qs7Var2.d = R.drawable.msg_markunread;
                qs7Var2.e = M02;
                qs7Var2.f = M03;
                qs7Var2.i = z2;
                arrayList4.add(qs7Var2);
                this.storiesRow = arrayList4.size();
                String M04 = md6.M0(2131747369, null);
                String M05 = md6.M0(!notificationsSettings.getBoolean("EnableReactionsStories", true) ? 2131747378 : notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false) ? 2131747380 : 2131747379, null);
                boolean z3 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                qs7 qs7Var3 = new qs7(6, true);
                qs7Var3.c = jq7.o1;
                qs7Var3.d = R.drawable.msg_stories_saved;
                qs7Var3.e = M04;
                qs7Var3.f = M05;
                qs7Var3.i = z3;
                arrayList4.add(qs7Var3);
                arrayList4.add(qs7.d(-1, null));
            } else {
                int i2 = i == 1 ? 2131747370 : i == 0 ? 2131747374 : 2131747375;
                this.showRow = arrayList4.size();
                arrayList4.add(qs7.b(100, md6.M0(i2, null), getNotificationsController().y(i)));
                arrayList4.add(qs7.d(-1, null));
            }
            String M06 = md6.M0(2131745512, null);
            qs7 qs7Var4 = new qs7(0, true);
            qs7Var4.e = M06;
            arrayList4.add(qs7Var4);
            arrayList4.size();
            if (i == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(qs7.b(0, md6.M0(2131747465, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
            } else if (i == 4 || i == 5) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(qs7.b(0, md6.M0(2131747465, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            } else {
                boolean z4 = i != 0 ? i != 1 ? i != 2 ? false : notificationsSettings.getBoolean("EnablePreviewChannel", true) : notificationsSettings.getBoolean("EnablePreviewAll", true) : notificationsSettings.getBoolean("EnablePreviewGroup", true);
                this.previewRow = arrayList4.size();
                arrayList4.add(qs7.b(0, md6.M0(2131748143, null), z4));
            }
            this.soundRow = arrayList4.size();
            String M07 = md6.M0(2131744774, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M08 = md6.M0(2131744771, "SoundDefault");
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
                dsb c = getMediaDataController().D0.c(j2);
                string = c == null ? md6.M0(2131751602, "CustomSound") : zs7.m0(c, sc4.D(c));
            } else if (string.equals("NoSound")) {
                string = md6.M0(2131747687, "NoSound");
            } else if (string.equals("Default")) {
                string = md6.M0(2131744771, "SoundDefault");
            }
            arrayList4.add(qs7.c(3, M07, string));
            if (this.K) {
                this.lightColorRow = arrayList4.size();
                String M09 = md6.M0(2131748625, "LedColor");
                int m0 = m0();
                qs7 qs7Var5 = new qs7(3, true);
                qs7Var5.e = M09;
                qs7Var5.h = m0;
                arrayList4.add(qs7Var5);
                int i3 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? notificationsSettings.getInt("vibrate_react", 0) : 0 : notificationsSettings.getInt("vibrate_stories", 0) : notificationsSettings.getInt("vibrate_channel", 0) : notificationsSettings.getInt("vibrate_messages", 0) : notificationsSettings.getInt("vibrate_group", 0);
                this.vibrateRow = arrayList4.size();
                String M010 = md6.M0(2131742965, "Vibrate");
                int[] iArr = this.H;
                arrayList4.add(qs7.c(1, M010, md6.M0(iArr[Utilities.j(i3, iArr.length - 1, 0)], null)));
                if (i == 1 || i == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(qs7.c(2, md6.M0(2131746629, "PopupNotification"), n0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(qs7.c(4, md6.M0(2131747438, "NotificationsImportance"), p0()));
                String M011 = md6.M0(2131747377, null);
                qs7 qs7Var6 = new qs7(8, true);
                qs7Var6.e = M011;
                qs7Var6.d = 0;
                arrayList4.add(qs7Var6);
            } else {
                String M012 = md6.M0(2131747368, null);
                qs7 qs7Var7 = new qs7(8, true);
                qs7Var7.e = M012;
                qs7Var7.d = 1;
                arrayList4.add(qs7Var7);
            }
            arrayList4.size();
            arrayList4.add(qs7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i != 4 && i != 5) {
            if (i != -1) {
                this.addExceptionRow = arrayList4.size();
                String M013 = md6.M0(2131747455, "NotificationsAddAnException");
                qs7 qs7Var8 = new qs7(7, true);
                qs7Var8.c = 6;
                qs7Var8.d = R.drawable.msg_contact_add;
                qs7Var8.e = M013;
                arrayList4.add(qs7Var8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i4 = 0; i4 < this.w.size(); i4++) {
                    vs7 vs7Var = (vs7) this.w.get(i4);
                    qs7 qs7Var9 = new qs7(2, true);
                    qs7Var9.g = vs7Var;
                    arrayList4.add(qs7Var9);
                }
            }
            if (this.x != null) {
                for (int i5 = 0; i5 < this.x.size(); i5++) {
                    vs7 vs7Var2 = (vs7) this.x.get(i5);
                    qs7 qs7Var10 = new qs7(2, true);
                    qs7Var10.g = vs7Var2;
                    arrayList4.add(qs7Var10);
                }
            }
            arrayList4.size();
            if (i != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(qs7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M014 = md6.M0(2131747447, "NotificationsDeleteAllException");
                qs7 qs7Var11 = new qs7(7, true);
                qs7Var11.c = 7;
                qs7Var11.d = 0;
                qs7Var11.e = M014;
                arrayList4.add(qs7Var11);
            }
        }
        z71 z71Var = this.b;
        if (z71Var != null) {
            if (z) {
                z71Var.E(arrayList, arrayList4);
            } else {
                z71Var.f();
            }
        }
    }

    public final void z0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.a != null) {
                int v0 = eve.v0(null, eve.s6, false);
                int v02 = eve.v0(null, eve.Rl, false);
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        a89 a89Var = this.a;
                        hiddenChildCount = i == 1 ? a89Var.getHiddenChildCount() : i == 2 ? a89Var.getCachedChildCount() : a89Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.a.getChildAt(i2);
                        } else {
                            a89 a89Var2 = this.a;
                            Z = i == 1 ? a89Var2.Z(i2) : i == 2 ? a89Var2.S(i2) : a89Var2.R(i2);
                        }
                        if (Z instanceof vhf) {
                            vhf vhfVar = (vhf) Z;
                            vhfVar.e0 = true;
                            vhfVar.U = v0;
                            vhfVar.V = v02;
                            if (i != 0) {
                                ((vhf) Z).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
