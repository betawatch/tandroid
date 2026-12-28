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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements uv7 {
    public final int[] H;
    public final int[] I;
    public final int[] J;
    public boolean K;
    public final ArrayList L;
    public final ArrayList M;
    public kf9 a;
    public int addExceptionRow;
    public q81 b;
    public g64 c;
    public hy7 d;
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
                ky7 ky7Var = (ky7) this.x.get(i2);
                this.y.put(Long.valueOf(ky7Var.d), ky7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ky7 ky7Var2 = (ky7) this.w.get(i3);
                this.y.put(Long.valueOf(ky7Var2.d), ky7Var2);
            }
        }
        if (z) {
            w0();
        }
    }

    public static boolean l0(int i, long j) {
        SharedPreferences sharedPreferences = gj7.w1(i).c4;
        StringBuilder sb = new StringBuilder("stories_");
        sb.append(j);
        return sharedPreferences.contains(sb.toString()) ? ss6.y("stories_", j, sharedPreferences, true) : sharedPreferences.contains("EnableAllStories") ? sharedPreferences.getBoolean("EnableAllStories", true) : r0(i, j);
    }

    public static boolean r0(int i, long j) {
        ArrayList arrayList = new ArrayList(sy6.e0(i).m1);
        Collections.sort(arrayList, Comparator$-CC.comparingDouble(new by7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (fj3.n(((tsc) arrayList.get(i3)).peer) == j) {
                i2 = i3;
            }
        }
        return i2 >= 0 && i2 >= arrayList.size() + (-5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.Z6));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.g6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        mta mtaVar = this.simpleActionBar;
        if (this.s == -1) {
            mtaVar.setTitle(ki6.M0(2131747477, "NotificationsExceptions"));
        } else {
            mtaVar.setTitle(ki6.M0(2131747489, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 12));
        ArrayList arrayList = this.x;
        byte b2 = 18;
        if (arrayList != null && !arrayList.isEmpty()) {
            tta a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
            a.N();
            a.H0 = new s30(this, b2);
            a.setSearchFieldHint(ki6.M0(2131745398, "Search"));
        }
        this.d = new hy7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        g64 g64Var = new g64(context, null);
        this.c = g64Var;
        g64Var.setTextSize(18);
        this.c.setText(ki6.M0(2131747780, "NoExceptions"));
        this.c.c();
        kf9 kf9Var = new kf9(context, null);
        this.a = kf9Var;
        kf9Var.z1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new tb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, nqh.c(-1.0f, -1));
        frameLayout.addView(this.c, nqh.c(-1.0f, -1));
        kf9 kf9Var2 = this.a;
        q81 q81Var = new q81(this, context, b);
        this.b = q81Var;
        kf9Var2.setAdapter(q81Var);
        this.a.setOnItemClickListener(new ln6(this, context, (byte) 14));
        dy7 dy7Var = new dy7(this);
        dy7Var.c = (short) 150;
        dy7Var.e = (short) 350;
        dy7Var.f = (short) 0;
        dy7Var.g = (short) 0;
        dy7Var.d = (short) 0;
        dy7Var.C = false;
        dy7Var.i = new OvershootInterpolator(1.1f);
        dy7Var.o = h63.h;
        dy7Var.m = false;
        this.a.setItemAnimator(dy7Var);
        this.a.setOnScrollListener(new rc7(this, (byte) 4));
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != yv7.h0) {
            if (i == yv7.U0) {
                w0();
            }
        } else {
            q81 q81Var = this.b;
            if (q81Var != null) {
                q81Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        yb2 yb2Var = new yb2(this, (byte) 5);
        arrayList.add(new eke(this.a, 16, new Class[]{zl5.class, xfe.class, zfe.class, rhe.class, y5f.class, kx7.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        int i = aje.G6;
        arrayList.add(new eke(this.a, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i));
        int i2 = aje.H6;
        arrayList.add(new eke(this.a, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.a, 0, new Class[]{y5f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, yb2Var, aje.h6));
        arrayList.add(new eke(this.a, 0, new Class[]{kx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.a, 0, new Class[]{kx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.a, 262144, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.o6));
        arrayList.add(new eke(this.a, 262144, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.j7));
        arrayList.add(new eke(this.a, 262144, new Class[]{tfe.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.p6));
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
    public final void m0() {
        boolean v;
        fy7 fy7Var;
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
                v = bool == null || bool.booleanValue() || !((arrayList = this.x) == null || arrayList.isEmpty());
            } else {
                v = getNotificationsController().v(i3);
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.a.getChildAt(i4);
                ue9 ue9Var = (ue9) this.a.W(childAt);
                this.a.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    ArrayList arrayList3 = this.M;
                    if (U < arrayList3.size()) {
                        fy7Var = (fy7) arrayList3.get(U);
                        boolean z = (fy7Var == null && ((i2 = fy7Var.c) == 102 || i2 == 101 || i2 == 100)) ? true : v;
                        i = ue9Var.f;
                        View view = ue9Var.a;
                        if (i != 0) {
                            ((zl5) view).a(arrayList2, z);
                        } else if (i == 1) {
                            ((xfe) view).e(arrayList2, z);
                        } else if (i == 3) {
                            ((zfe) view).a(arrayList2, z);
                        } else if (i == 5) {
                            ((rhe) view).a(arrayList2, z);
                        }
                    }
                }
                fy7Var = null;
                if (fy7Var == null) {
                }
                i = ue9Var.f;
                View view2 = ue9Var.a;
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
            this.e.addListener(new gx7(this, b));
            this.e.setDuration(150L);
            this.e.start();
        }
    }

    public final void n0(ky7 ky7Var, View view) {
        String p = xx7.p(ky7Var.d, 0L, false);
        getNotificationsSettings().edit().remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(ky7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(ky7Var);
        }
        if (r0(this.currentAccount, ky7Var.d)) {
            ky7Var.f = true;
            ky7Var.c = 0;
            this.w.add(ky7Var);
        }
        if (view instanceof y5f) {
            y5f y5fVar = (y5f) view;
            y5fVar.f(ky7Var, null, y5fVar.W);
        }
        getNotificationsController().c0(ky7Var.d, 0L, false);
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
            if (zfe.f[i3] == i) {
                return zfe.e[i3];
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
                str = uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? ki6.M0(2131744807, "SoundDefault") : ringtone.getTitle(getParentActivity());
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
            kg9 N = this.a.N(i);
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
        getNotificationCenter().n(this, yv7.h0);
        getNotificationCenter().n(this, yv7.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        q81 q81Var = this.b;
        if (q81Var != null) {
            q81Var.f();
        }
        getNotificationCenter().b(this, yv7.h0);
        getNotificationCenter().b(this, yv7.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            z0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final String p0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? 0 : getNotificationsSettings().getInt("popupChannel", 0) : getNotificationsSettings().getInt("popupAll", 0) : getNotificationsSettings().getInt("popupGroup", 0);
        int[] iArr = this.I;
        return ki6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
    }

    public final String q0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? getNotificationsSettings().getInt("priority_react", 1) : 1 : getNotificationsSettings().getInt("priority_stories", 1) : getNotificationsSettings().getInt("priority_channel", 1) : getNotificationsSettings().getInt("priority_messages", 1) : getNotificationsSettings().getInt("priority_group", 1);
        int[] iArr = this.J;
        return ki6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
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
        fy7 fy7Var;
        int i2;
        of9 adapter;
        hy7 hy7Var;
        ky7 ky7Var;
        ArrayList arrayList;
        boolean z;
        ky7 ky7Var2;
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
        ky7 ky7Var3;
        boolean z8;
        ky7 ky7Var4;
        if (getParentActivity() == null) {
            return;
        }
        if (this.a.getAdapter() == this.b && i >= 0) {
            ArrayList arrayList4 = this.M;
            if (i < arrayList4.size()) {
                fy7Var = (fy7) arrayList4.get(i);
                boolean z9 = true;
                if (fy7Var == null && fy7Var.a == 8) {
                    this.K = !this.K;
                    y0(true);
                    return;
                }
                byte b = 3;
                i2 = this.s;
                if (i2 != 3 && fy7Var != null && (ky7Var4 = fy7Var.g) != null) {
                    g16 K = g16.K(this, view);
                    K.i = (byte) 3;
                    K.m(R.drawable.msg_mute, new yx7(this, ky7Var4, view, i, (byte) 5), ki6.M0(2131747429, null), ky7Var4.c <= 0 || ky7Var4.f, false);
                    K.m(R.drawable.msg_unmute, new yx7(this, ky7Var4, view, i, (byte) 0), ki6.M0(2131747426, null), ky7Var4.c > 0 || ky7Var4.f, false);
                    K.m(R.drawable.msg_delete, new yx7(this, ky7Var4, view, i, (byte) 1), ki6.M0(2131751465, "DeleteException"), !ky7Var4.f, true);
                    K.Z(this.a.c1(view, false));
                    K.c0();
                    return;
                }
                HashMap hashMap = this.y;
                if (i2 == 3) {
                    of9 adapter2 = this.a.getAdapter();
                    hy7 hy7Var2 = this.d;
                    if (adapter2 == hy7Var2) {
                        Object E = hy7Var2.E(i);
                        if (E instanceof ky7) {
                            ky7Var3 = (ky7) E;
                        } else {
                            boolean z10 = E instanceof qzc;
                            long j = z10 ? ((qzc) E).id : -((tub) E).id;
                            if (!hashMap.containsKey(Long.valueOf(j))) {
                                ky7 ky7Var5 = new ky7();
                                ky7Var5.e = true;
                                ky7Var5.d = j;
                                if (z10) {
                                    ky7Var5.d = ((qzc) E).id;
                                } else {
                                    ky7Var5.d = -((tub) E).id;
                                }
                                ky7Var3 = ky7Var5;
                                z8 = true;
                                if (ky7Var3 == null) {
                                    g16 K2 = g16.K(this, view);
                                    K2.i = (byte) 3;
                                    ky7 ky7Var6 = ky7Var3;
                                    K2.m(R.drawable.msg_mute, new yx7(this, ky7Var6, view, z8, (byte) 2), ki6.M0(2131747429, null), ky7Var3.c <= 0 || ky7Var3.f, false);
                                    K2.m(R.drawable.msg_unmute, new yx7(this, ky7Var6, view, z8, (byte) 3), ki6.M0(2131747426, null), ky7Var6.c > 0 || ky7Var6.f, false);
                                    K2.m(R.drawable.msg_delete, new yx7(this, ky7Var6, view, i, (byte) 4), ki6.M0(2131751465, "DeleteException"), (z8 || ky7Var6.f) ? false : true, true);
                                    K2.Z(this.a.c1(view, false));
                                    K2.c0();
                                    return;
                                }
                                return;
                            }
                            ky7Var3 = (ky7) hashMap.get(Long.valueOf(j));
                        }
                        z8 = false;
                        if (ky7Var3 == null) {
                        }
                    }
                }
                if (this.a.getAdapter() != this.d) {
                    if (fy7Var == null) {
                        return;
                    }
                    if (fy7Var.g == null) {
                        int i4 = fy7Var.c;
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
                            zm3 zm3Var = new zm3(bundle);
                            zm3Var.H2 = new zx7(this);
                            presentFragment(zm3Var);
                            return;
                        }
                        if (i4 == 7) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                            String M0 = ki6.M0(2131747478, "NotificationsDeleteAllExceptionTitle");
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            zeVar.X = ki6.M0(2131747479, "NotificationsDeleteAllExceptionAlert");
                            alertDialog$Builder.j(ki6.M0(2131751521, "Delete"), new zx7(this));
                            alertDialog$Builder.g(ki6.M0(2131752532, "Cancel"), null);
                            showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, null);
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
                            final qg1 qg1Var = new qg1(this, b);
                            Pattern pattern = qk.a;
                            if (getParentActivity() != null) {
                                boolean x = xx7.n(i6).x(0L, null, false, false);
                                String[] strArr = {ki6.M0(2131747422, null), ki6.a0("MuteFor", null, 2131747946, ki6.G(1, "Hours", new Object[0])), ki6.a0("MuteFor", null, 2131747946, ki6.G(2, "Days", new Object[0])), null, ki6.M0(2131747423, null)};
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
                                            cke.X(textView2, aje.k7, null);
                                            arrayList2 = arrayList5;
                                            cke.x(textView2, drawable2, aje.j7, null, PorterDuff.Mode.MULTIPLY);
                                        } else {
                                            arrayList2 = arrayList5;
                                            z4 = z11;
                                            drawable = null;
                                            cke.X(textView2, aje.d5, null);
                                            cke.x(textView2, drawable2, aje.D5, null, PorterDuff.Mode.MULTIPLY);
                                        }
                                        vs8.x(textView2, 1, 16.0f, 1, 1);
                                        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable2, drawable, drawable, drawable);
                                        textView2.setTag(Integer.valueOf(i7));
                                        textView2.setBackgroundDrawable(aje.L0(z4));
                                        int M = nm.M(24.0f);
                                        int M2 = nm.M(24.0f);
                                        int i8 = z4 ? 1 : 0;
                                        textView2.setPadding(M, i8, M2, i8);
                                        textView2.setSingleLine(true);
                                        textView2.setGravity(19);
                                        textView2.setCompoundDrawablePadding(nm.M(26.0f));
                                        textView2.setText(strArr[i7]);
                                        linearLayout.addView(textView2, nqh.r(-1, 48, 51));
                                        final ArrayList arrayList7 = arrayList6;
                                        final boolean z16 = x;
                                        arrayList3 = arrayList2;
                                        View.OnClickListener onClickListener = new View.OnClickListener(i6, z16, i5, this, arrayList3, arrayList7, qg1Var, alertDialog$Builder2) { // from class: bh
                                            public final /* synthetic */ int a;
                                            public final /* synthetic */ int b;
                                            public final /* synthetic */ NotificationsCustomSettingsActivity c;
                                            public final /* synthetic */ ArrayList d;
                                            public final /* synthetic */ ArrayList e;
                                            public final /* synthetic */ qg1 f;
                                            public final /* synthetic */ AlertDialog$Builder h;

                                            {
                                                this.b = i5;
                                                this.c = this;
                                                this.d = arrayList3;
                                                this.e = arrayList7;
                                                this.f = qg1Var;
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
                                                    xx7.n(i10).U(i11, 0);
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
                                                        xx7.n(i10).H(0L, i9, 0L);
                                                        xx7.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                    }
                                                    i9 = currentTime;
                                                    xx7.n(i10).H(0L, i9, 0L);
                                                    xx7.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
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
                                                if (i12 < 0 || !u41.a(notificationsCustomSettingsActivity)) {
                                                    return;
                                                }
                                                u41.z(notificationsCustomSettingsActivity, i12, 0, null).j();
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
                                String M02 = ki6.M0(2131747489, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M02;
                                alertDialog$Builder2.n(linearLayout);
                                showDialog(zeVar2);
                                return;
                            }
                            return;
                        }
                        if (i4 == 3) {
                            if (view.isEnabled()) {
                                try {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, i2);
                                    presentFragment(new py7(bundle2, getResourceProvider()));
                                    return;
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        }
                        if (fy7Var.a == 3) {
                            if (view.isEnabled()) {
                                showDialog(qk.t(getParentActivity(), 0L, 0L, this.s, new ay7(this, view, i, (byte) 0), null));
                                return;
                            }
                            return;
                        }
                        float f3 = 4.0f;
                        if (i4 == 2) {
                            if (view.isEnabled()) {
                                Activity parentActivity = getParentActivity();
                                ay7 ay7Var = new ay7(this, view, i, (byte) 1);
                                Pattern pattern2 = qk.a;
                                SharedPreferences sharedPreferences = gj7.w1(b6f.w0).c4;
                                int[] iArr2 = new int[1];
                                if (i2 == 1) {
                                    iArr2[0] = sharedPreferences.getInt("popupAll", 0);
                                } else if (i2 == 0) {
                                    iArr2[0] = sharedPreferences.getInt("popupGroup", 0);
                                } else {
                                    iArr2[0] = sharedPreferences.getInt("popupChannel", 0);
                                }
                                String[] strArr2 = {ki6.M0(2131747746, null), ki6.M0(2131747383, null), ki6.M0(2131747384, null), ki6.M0(2131754219, null)};
                                LinearLayout m = rh4.m(parentActivity, 1);
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(parentActivity);
                                int i9 = 0;
                                for (int i10 = 4; i9 < i10; i10 = 4) {
                                    xa9 xa9Var = new xa9(parentActivity, null);
                                    xa9Var.setTag(Integer.valueOf(i9));
                                    float f4 = f3;
                                    xa9Var.setPadding(nm.M(f3), 0, nm.M(f4), 0);
                                    qk.a(xa9Var, aje.a7, aje.y5, null);
                                    xa9Var.b(strArr2[i9], iArr2[0] == i9);
                                    m.addView(xa9Var);
                                    xa9Var.setOnClickListener(new ah((Object) iArr2, i2, (Object) alertDialog$Builder3, (Object) ay7Var, (byte) 0));
                                    i9++;
                                    f3 = f4;
                                }
                                String M03 = ki6.M0(2131746662, null);
                                ze zeVar3 = alertDialog$Builder3.a;
                                zeVar3.V = M03;
                                alertDialog$Builder3.n(m);
                                alertDialog$Builder3.j(ki6.M0(2131752532, null), null);
                                showDialog(zeVar3);
                                return;
                            }
                            return;
                        }
                        if (i4 == 1) {
                            if (view.isEnabled()) {
                                String str = i2 == 1 ? "vibrate_messages" : i2 == 0 ? "vibrate_group" : i2 == 3 ? "vibrate_stories" : (i2 == 4 || i2 == 5) ? "vibrate_react" : "vibrate_channel";
                                showDialog(qk.V(getParentActivity(), 0L, 0L, str, new ua6((Object) this, (Object) view, (Object) str, i, (byte) 14), null));
                                return;
                            }
                            return;
                        }
                        if (i4 == 4) {
                            if (view.isEnabled()) {
                                showDialog(qk.F(getParentActivity(), 0L, 0L, this.s, new ay7(this, view, i, (byte) 2), null));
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
                                    fy7Var.i = true;
                                    z7 = true;
                                } else {
                                    edit2.putBoolean("EnableAllStories", false);
                                    this.n = Boolean.FALSE;
                                    this.r = false;
                                    fy7Var.i = false;
                                    z7 = false;
                                }
                                if (view instanceof xfe) {
                                    ((xfe) view).setChecked(z7);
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
                                if (view instanceof xfe) {
                                    ((xfe) view).setChecked(!z6);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i4 == 103 || i4 == 104) {
                            Object[] objArr = !ki6.a0 ? f <= ((float) (view.getMeasuredWidth() - nm.M(76.0f))) : f >= ((float) nm.M(76.0f));
                            SharedPreferences notificationsSettings3 = getNotificationsSettings();
                            int i11 = fy7Var.c;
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
                            LinearLayout j2 = g59.j(context, 1);
                            boolean[] zArr = {notificationsSettings3.getBoolean(str3, false)};
                            xa9[] xa9VarArr = new xa9[2];
                            int i12 = 0;
                            while (i12 < 2) {
                                xa9 xa9Var2 = new xa9(context, getResourceProvider());
                                xa9VarArr[i12] = xa9Var2;
                                xa9Var2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                                xa9VarArr[i12].a(aje.v0(null, aje.a7, false), aje.v0(null, aje.y5, false));
                                xa9VarArr[i12].b(ki6.M0(i12 == 0 ? 2131747414 : 2131747415, null), i12 == 0 ? !zArr[0] ? z9 : false : zArr[0]);
                                xa9 xa9Var3 = xa9VarArr[i12];
                                int i13 = aje.c6;
                                cke.R(xa9Var3, aje.d0(aje.v0(null, i13, false), 2, -1), null, cke.M(i13), null);
                                j2.addView(xa9VarArr[i12]);
                                xa9VarArr[i12].setOnClickListener(new yf((Object) zArr, i12, (Object) xa9VarArr, (byte) 10));
                                i12++;
                                z9 = z9;
                            }
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                            String M04 = ki6.M0(2131747416, null);
                            ze zeVar4 = alertDialog$Builder4.a;
                            zeVar4.V = M04;
                            alertDialog$Builder4.n(j2);
                            alertDialog$Builder4.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder4.j(ki6.M0(2131745508, null), new yu((Object) this, (Object) notificationsSettings3, (Object) zArr, str3, (byte) 16));
                            showDialog(zeVar4);
                            return;
                        }
                        return;
                    }
                }
                adapter = this.a.getAdapter();
                hy7Var = this.d;
                if (adapter != hy7Var) {
                    Object E2 = hy7Var.E(i);
                    if (E2 instanceof ky7) {
                        arrayList = this.d.d;
                        ky7Var = (ky7) E2;
                        z3 = false;
                    } else {
                        boolean z19 = E2 instanceof qzc;
                        long j3 = z19 ? ((qzc) E2).id : -((tub) E2).id;
                        if (hashMap.containsKey(Long.valueOf(j3))) {
                            ky7Var = (ky7) hashMap.get(Long.valueOf(j3));
                            z2 = false;
                        } else {
                            ky7 ky7Var7 = new ky7();
                            ky7Var7.d = j3;
                            if (z19) {
                                ky7Var7.d = ((qzc) E2).id;
                            } else {
                                ky7Var7.d = -((tub) E2).id;
                            }
                            ky7Var = ky7Var7;
                            z2 = true;
                        }
                        arrayList = this.x;
                        z3 = z2;
                    }
                    z = z3;
                } else {
                    ky7Var = fy7Var.g;
                    if (ky7Var.f) {
                        return;
                    }
                    arrayList = this.x;
                    z = false;
                }
                ky7Var2 = ky7Var;
                ArrayList arrayList9 = arrayList;
                if (ky7Var2 != null) {
                    return;
                }
                long j4 = ky7Var2.d;
                he2 he2Var = new he2(context, this.currentAccount, null, true, new cy7(this, j4, xx7.n(this.currentAccount).x(j4, null, false, false), ky7Var2, z, i, arrayList9), getResourceProvider());
                he2Var.e(j4, 0L, null);
                he2Var.d(this, view, f, f2, false);
                return;
            }
        }
        fy7Var = null;
        boolean z92 = true;
        if (fy7Var == null) {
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
        hy7Var = this.d;
        if (adapter != hy7Var) {
        }
        ky7Var2 = ky7Var;
        ArrayList arrayList92 = arrayList;
        if (ky7Var2 != null) {
        }
    }

    public final void t0(ky7 ky7Var, View view) {
        this.simpleActionBar.y(true);
        x0(ky7Var, view, true);
    }

    public final void u0(ky7 ky7Var, View view) {
        this.simpleActionBar.y(true);
        x0(ky7Var, view, false);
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
                    ky7 ky7Var = new ky7();
                    ky7Var.d = longValue2;
                    arrayList10 = arrayList21;
                    ArrayList arrayList24 = arrayList12;
                    ky7Var.b = ss6.y("custom_", longValue2, notificationsSettings, false);
                    int intValue = ((Integer) next.getValue()).intValue();
                    ky7Var.c = intValue;
                    if (intValue != 0) {
                        Integer num = (Integer) all.get("notifyuntil_" + replace);
                        if (num != null) {
                            ky7Var.a = num.intValue();
                        }
                    }
                    if (fj3.B(longValue2)) {
                        int i5 = (int) (4294967295L & longValue2);
                        TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf(i5));
                        if (c1 == null) {
                            arrayList18.add(Integer.valueOf(i5));
                            longSparseArray.put(longValue2, ky7Var);
                        } else {
                            qzc b2 = getMessagesController().b2(Long.valueOf(c1.user_id));
                            if (b2 == null) {
                                arrayList16.add(Long.valueOf(c1.user_id));
                                longSparseArray.put(c1.user_id, ky7Var);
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
                        arrayList11.add(ky7Var);
                        arrayList12 = arrayList24;
                    } else if (fj3.D(longValue2)) {
                        qzc b22 = getMessagesController().b2(B2);
                        if (b22 == null) {
                            arrayList16.add(B2);
                            longSparseArray.put(longValue2, ky7Var);
                        } else if (b22.deleted) {
                            it = it2;
                            arrayList20 = arrayList22;
                            arrayList19 = arrayList9;
                            arrayList14 = arrayList8;
                            arrayList13 = arrayList7;
                            arrayList21 = arrayList10;
                            arrayList12 = arrayList24;
                        }
                        arrayList11.add(ky7Var);
                        arrayList12 = arrayList24;
                    } else {
                        long j2 = -longValue2;
                        tub O0 = getMessagesController().O0(Long.valueOf(j2));
                        if (O0 == null) {
                            arrayList17.add(Long.valueOf(j2));
                            longSparseArray.put(longValue2, ky7Var);
                        } else if (!O0.left && !O0.kicked && O0.migrated_to == null) {
                            if (!pe2.T(O0) || O0.megagroup) {
                                arrayList12 = arrayList24;
                                arrayList12.add(ky7Var);
                            } else {
                                arrayList15.add(ky7Var);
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
                    ky7 ky7Var2 = new ky7();
                    ky7Var2.d = longValue;
                    ky7Var2.e = true;
                    ky7Var2.c = ((Boolean) next2.getValue()).booleanValue() ? 0 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (fj3.D(longValue)) {
                        qzc b23 = getMessagesController().b2(B);
                        if (b23 == null) {
                            arrayList16.add(B);
                            longSparseArray.put(longValue, ky7Var2);
                        } else if (!b23.deleted) {
                        }
                        arrayList6 = arrayList25;
                        arrayList6.add(ky7Var2);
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
            Collections.sort(arrayList, Comparator$-CC.comparingDouble(new by7((byte) 0)));
            int max = Math.max(0, arrayList.size() - 6);
            while (max < arrayList.size()) {
                long n = fj3.n(((tsc) arrayList.get(max)).peer);
                if (!hashSet.contains(Long.valueOf(n))) {
                    ky7 ky7Var3 = new ky7();
                    ky7Var3.d = n;
                    ky7Var3.e = z;
                    ky7Var3.c = 0;
                    ky7Var3.f = z;
                    if (fj3.D(n)) {
                        qzc b24 = getMessagesController().b2(Long.valueOf(n));
                        if (b24 == null) {
                            arrayList16.add(Long.valueOf(n));
                            longSparseArray.put(n, ky7Var3);
                        }
                        arrayList5 = arrayList26;
                        arrayList5.add(0, ky7Var3);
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
                            tg4.g(e, z2);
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
                            nm.h3(new qb5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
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
                        tg4.g(e, z2);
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
                        nm.h3(new qb5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                    try {
                        getMessagesStorage().n0(arrayList16, arrayList3, false);
                    } catch (Exception e5) {
                        e = e5;
                        arrayList2 = arrayList28;
                        z2 = true;
                        tg4.g(e, z2);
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
                        nm.h3(new qb5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
                if (arrayList17.isEmpty()) {
                    arrayList2 = arrayList28;
                } else {
                    xl7 messagesStorage = getMessagesStorage();
                    String join = TextUtils.join(",", arrayList17);
                    arrayList2 = arrayList28;
                    try {
                        messagesStorage.S(join, arrayList2);
                    } catch (Exception e6) {
                        e = e6;
                        z2 = true;
                        tg4.g(e, z2);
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
                        nm.h3(new qb5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
            } catch (Exception e7) {
                e = e7;
                arrayList2 = arrayList28;
                arrayList3 = arrayList27;
                i = 0;
                z2 = true;
                tg4.g(e, z2);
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
                nm.h3(new qb5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
            }
            size = arrayList2.size();
            for (i2 = i; i2 < size; i2++) {
                tub tubVar = (tub) arrayList2.get(i2);
                if (!tubVar.left && !tubVar.kicked && tubVar.migrated_to == null) {
                    ky7 ky7Var4 = (ky7) longSparseArray.get(-tubVar.id);
                    longSparseArray.remove(-tubVar.id);
                    if (ky7Var4 != null) {
                        if (!pe2.T(tubVar) || tubVar.megagroup) {
                            arrayList12.add(ky7Var4);
                        } else {
                            arrayList15.add(ky7Var4);
                        }
                    }
                }
            }
            size2 = arrayList3.size();
            for (i3 = i; i3 < size2; i3++) {
                qzc qzcVar = (qzc) arrayList3.get(i3);
                if (!qzcVar.deleted) {
                    longSparseArray.remove(qzcVar.id);
                }
            }
            size3 = arrayList4.size();
            for (i4 = i; i4 < size3; i4++) {
                longSparseArray.remove(fj3.E(((TLRPC.EncryptedChat) arrayList4.get(i4)).id));
            }
            size4 = longSparseArray.size();
            while (i < size4) {
                if (fj3.y(longSparseArray.keyAt(i))) {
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
        nm.h3(new qb5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
    }

    public final void w0() {
        ArrayList arrayList;
        if (this.s == 3) {
            sy6.e0(this.currentAccount).Q0(true);
            arrayList = new ArrayList(sy6.e0(this.currentAccount).m1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new wu7(this, arrayList, (byte) 8));
    }

    public final void x0(ky7 ky7Var, View view, boolean z) {
        String p = xx7.p(ky7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean r0 = r0(this.currentAccount, ky7Var.d);
        ky7Var.c = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0;
        if (ky7Var.f) {
            ky7Var.f = false;
            edit.putBoolean(h50.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(ky7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, ky7Var);
        } else if (r0) {
            edit.putBoolean(h50.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? bool == null || !bool.booleanValue() : bool != null && bool.booleanValue()) {
                n0(ky7Var, view);
                return;
            }
            edit.putBoolean(h50.i("stories_", p), !z).commit();
        }
        if (view instanceof y5f) {
            y5f y5fVar = (y5f) view;
            y5fVar.f(ky7Var, null, y5fVar.W);
        }
        getNotificationsController().c0(ky7Var.d, 0L, false);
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
            String M0 = ki6.M0(2131747409, null);
            fy7 fy7Var = new fy7(0, true);
            fy7Var.e = M0;
            arrayList4.add(fy7Var);
            if (i == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(fy7.b(101, ki6.M0(2131747404, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    arrayList4.add(fy7.b(yv7.m1, ki6.M0(2131747406, null), this.r && ((bool = this.n) == null || !bool.booleanValue())));
                }
                arrayList4.add(fy7.d(-1, ki6.M0(2131744171, null)));
            } else if (i == 4 || i == 5) {
                this.messagesRow = arrayList4.size();
                String M02 = ki6.M0(2131747405, null);
                String M03 = ki6.M0(!notificationsSettings.getBoolean("EnableReactionsMessages", true) ? 2131747411 : notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false) ? 2131747413 : 2131747412, null);
                boolean z2 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                fy7 fy7Var2 = new fy7(6, true);
                fy7Var2.c = yv7.n1;
                fy7Var2.d = R.drawable.msg_markunread;
                fy7Var2.e = M02;
                fy7Var2.f = M03;
                fy7Var2.i = z2;
                arrayList4.add(fy7Var2);
                this.storiesRow = arrayList4.size();
                String M04 = ki6.M0(2131747402, null);
                String M05 = ki6.M0(!notificationsSettings.getBoolean("EnableReactionsStories", true) ? 2131747411 : notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false) ? 2131747413 : 2131747412, null);
                boolean z3 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                fy7 fy7Var3 = new fy7(6, true);
                fy7Var3.c = yv7.o1;
                fy7Var3.d = R.drawable.msg_stories_saved;
                fy7Var3.e = M04;
                fy7Var3.f = M05;
                fy7Var3.i = z3;
                arrayList4.add(fy7Var3);
                arrayList4.add(fy7.d(-1, null));
            } else {
                int i2 = i == 1 ? 2131747403 : i == 0 ? 2131747407 : 2131747408;
                this.showRow = arrayList4.size();
                arrayList4.add(fy7.b(100, ki6.M0(i2, null), getNotificationsController().v(i)));
                arrayList4.add(fy7.d(-1, null));
            }
            String M06 = ki6.M0(2131745545, null);
            fy7 fy7Var4 = new fy7(0, true);
            fy7Var4.e = M06;
            arrayList4.add(fy7Var4);
            arrayList4.size();
            if (i == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(fy7.b(0, ki6.M0(2131747498, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
            } else if (i == 4 || i == 5) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(fy7.b(0, ki6.M0(2131747498, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            } else {
                boolean z4 = i != 0 ? i != 1 ? i != 2 ? false : notificationsSettings.getBoolean("EnablePreviewChannel", true) : notificationsSettings.getBoolean("EnablePreviewAll", true) : notificationsSettings.getBoolean("EnablePreviewGroup", true);
                this.previewRow = arrayList4.size();
                arrayList4.add(fy7.b(0, ki6.M0(2131748176, null), z4));
            }
            this.soundRow = arrayList4.size();
            String M07 = ki6.M0(2131744810, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M08 = ki6.M0(2131744807, "SoundDefault");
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
                string = c == null ? ki6.M0(2131751602, "CustomSound") : py7.o0(c, og4.D(c));
            } else if (string.equals("NoSound")) {
                string = ki6.M0(2131747720, "NoSound");
            } else if (string.equals("Default")) {
                string = ki6.M0(2131744807, "SoundDefault");
            }
            arrayList4.add(fy7.c(3, M07, string));
            if (this.K) {
                this.lightColorRow = arrayList4.size();
                String M09 = ki6.M0(2131748628, "LedColor");
                int o0 = o0();
                fy7 fy7Var5 = new fy7(3, true);
                fy7Var5.e = M09;
                fy7Var5.h = o0;
                arrayList4.add(fy7Var5);
                int i3 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? notificationsSettings.getInt("vibrate_react", 0) : 0 : notificationsSettings.getInt("vibrate_stories", 0) : notificationsSettings.getInt("vibrate_channel", 0) : notificationsSettings.getInt("vibrate_messages", 0) : notificationsSettings.getInt("vibrate_group", 0);
                this.vibrateRow = arrayList4.size();
                String M010 = ki6.M0(2131743063, "Vibrate");
                int[] iArr = this.H;
                arrayList4.add(fy7.c(1, M010, ki6.M0(iArr[Utilities.j(i3, iArr.length - 1, 0)], null)));
                if (i == 1 || i == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(fy7.c(2, ki6.M0(2131746662, "PopupNotification"), p0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(fy7.c(4, ki6.M0(2131747471, "NotificationsImportance"), q0()));
                String M011 = ki6.M0(2131747410, null);
                fy7 fy7Var6 = new fy7(8, true);
                fy7Var6.e = M011;
                fy7Var6.d = 0;
                arrayList4.add(fy7Var6);
            } else {
                String M012 = ki6.M0(2131747401, null);
                fy7 fy7Var7 = new fy7(8, true);
                fy7Var7.e = M012;
                fy7Var7.d = 1;
                arrayList4.add(fy7Var7);
            }
            arrayList4.size();
            arrayList4.add(fy7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i != 4 && i != 5) {
            if (i != -1) {
                this.addExceptionRow = arrayList4.size();
                String M013 = ki6.M0(2131747488, "NotificationsAddAnException");
                fy7 fy7Var8 = new fy7(7, true);
                fy7Var8.c = 6;
                fy7Var8.d = R.drawable.msg_contact_add;
                fy7Var8.e = M013;
                arrayList4.add(fy7Var8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i4 = 0; i4 < this.w.size(); i4++) {
                    ky7 ky7Var = (ky7) this.w.get(i4);
                    fy7 fy7Var9 = new fy7(2, true);
                    fy7Var9.g = ky7Var;
                    arrayList4.add(fy7Var9);
                }
            }
            if (this.x != null) {
                for (int i5 = 0; i5 < this.x.size(); i5++) {
                    ky7 ky7Var2 = (ky7) this.x.get(i5);
                    fy7 fy7Var10 = new fy7(2, true);
                    fy7Var10.g = ky7Var2;
                    arrayList4.add(fy7Var10);
                }
            }
            arrayList4.size();
            if (i != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(fy7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M014 = ki6.M0(2131747480, "NotificationsDeleteAllException");
                fy7 fy7Var11 = new fy7(7, true);
                fy7Var11.c = 7;
                fy7Var11.d = 0;
                fy7Var11.e = M014;
                arrayList4.add(fy7Var11);
            }
        }
        q81 q81Var = this.b;
        if (q81Var != null) {
            if (z) {
                q81Var.E(arrayList, arrayList4);
            } else {
                q81Var.f();
            }
        }
    }

    public final void z0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.a != null) {
                int v0 = aje.v0(null, aje.s6, false);
                int v02 = aje.v0(null, aje.Rl, false);
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        kf9 kf9Var = this.a;
                        hiddenChildCount = i == 1 ? kf9Var.getHiddenChildCount() : i == 2 ? kf9Var.getCachedChildCount() : kf9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.a.getChildAt(i2);
                        } else {
                            kf9 kf9Var2 = this.a;
                            Z = i == 1 ? kf9Var2.Z(i2) : i == 2 ? kf9Var2.S(i2) : kf9Var2.R(i2);
                        }
                        if (Z instanceof y5f) {
                            y5f y5fVar = (y5f) Z;
                            y5fVar.e0 = true;
                            y5fVar.U = v0;
                            y5fVar.V = v02;
                            if (i != 0) {
                                ((y5f) Z).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
