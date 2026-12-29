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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements ax7 {
    public final int[] H;
    public final int[] I;
    public final int[] J;
    public boolean K;
    public final ArrayList L;
    public final ArrayList M;
    public ch9 a;
    public int addExceptionRow;
    public r81 b;
    public h64 c;
    public nz7 d;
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
        this.H = new int[]{2131743028, 2131744889, 2131743027, 2131748329, 2131747353};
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
                qz7 qz7Var = (qz7) this.x.get(i2);
                this.y.put(Long.valueOf(qz7Var.d), qz7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                qz7 qz7Var2 = (qz7) this.w.get(i3);
                this.y.put(Long.valueOf(qz7Var2.d), qz7Var2);
            }
        }
        if (z) {
            w0();
        }
    }

    public static boolean l0(int i, long j) {
        SharedPreferences sharedPreferences = mk7.w1(i).c4;
        StringBuilder sb = new StringBuilder("stories_");
        sb.append(j);
        return sharedPreferences.contains(sb.toString()) ? zt6.y("stories_", j, sharedPreferences, true) : sharedPreferences.contains("EnableAllStories") ? sharedPreferences.getBoolean("EnableAllStories", true) : r0(i, j);
    }

    public static boolean r0(int i, long j) {
        ArrayList arrayList = new ArrayList(zz6.e0(i).m1);
        Collections.sort(arrayList, Comparator$-CC.comparingDouble(new hz7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (gj3.n(((mvc) arrayList.get(i3)).peer) == j) {
                i2 = i3;
            }
        }
        return i2 >= 0 && i2 >= arrayList.size() + (-5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.Z6));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        gva gvaVar = this.simpleActionBar;
        if (this.s == -1) {
            gvaVar.setTitle(fj6.M0(2131747444, "NotificationsExceptions"));
        } else {
            gvaVar.setTitle(fj6.M0(2131747456, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new gz5(this, (byte) 12));
        ArrayList arrayList = this.x;
        byte b2 = 18;
        if (arrayList != null && !arrayList.isEmpty()) {
            nva a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
            a.O();
            a.H0 = new s30(this, b2);
            a.setSearchFieldHint(fj6.M0(2131745365, "Search"));
        }
        this.d = new nz7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        h64 h64Var = new h64(context, null);
        this.c = h64Var;
        h64Var.setTextSize(18);
        this.c.setText(fj6.M0(2131747747, "NoExceptions"));
        this.c.c();
        ch9 ch9Var = new ch9(context, null);
        this.a = ch9Var;
        ch9Var.z1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new xb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, euh.c(-1.0f, -1));
        frameLayout.addView(this.c, euh.c(-1.0f, -1));
        ch9 ch9Var2 = this.a;
        r81 r81Var = new r81(this, context, b);
        this.b = r81Var;
        ch9Var2.setAdapter(r81Var);
        this.a.setOnItemClickListener(new ao6(this, context, (byte) 15));
        jz7 jz7Var = new jz7(this);
        jz7Var.c = (short) 150;
        jz7Var.e = (short) 350;
        jz7Var.f = (short) 0;
        jz7Var.g = (short) 0;
        jz7Var.d = (short) 0;
        jz7Var.C = false;
        jz7Var.i = new OvershootInterpolator(1.1f);
        jz7Var.o = i63.h;
        jz7Var.m = false;
        this.a.setItemAnimator(jz7Var);
        this.a.setOnScrollListener(new xd7(this, (byte) 4));
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ex7.h0) {
            if (i == ex7.U0) {
                w0();
            }
        } else {
            r81 r81Var = this.b;
            if (r81Var != null) {
                r81Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        zb2 zb2Var = new zb2(this, (byte) 5);
        arrayList.add(new cne(this.a, 16, new Class[]{bm5.class, tie.class, vie.class, nke.class, q9f.class, qy7.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        int i = yle.G6;
        arrayList.add(new cne(this.a, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i));
        int i2 = yle.H6;
        arrayList.add(new cne(this.a, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.a, 0, new Class[]{q9f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, zb2Var, yle.h6));
        arrayList.add(new cne(this.a, 0, new Class[]{qy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.a, 0, new Class[]{qy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.o6));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.j7));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.p6));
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
        lz7 lz7Var;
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
                mg9 mg9Var = (mg9) this.a.W(childAt);
                this.a.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    ArrayList arrayList3 = this.M;
                    if (U < arrayList3.size()) {
                        lz7Var = (lz7) arrayList3.get(U);
                        boolean z = (lz7Var == null && ((i2 = lz7Var.c) == 102 || i2 == 101 || i2 == 100)) ? true : v;
                        i = mg9Var.f;
                        View view = mg9Var.a;
                        if (i != 0) {
                            ((bm5) view).a(arrayList2, z);
                        } else if (i == 1) {
                            ((tie) view).e(arrayList2, z);
                        } else if (i == 3) {
                            ((vie) view).a(arrayList2, z);
                        } else if (i == 5) {
                            ((nke) view).a(arrayList2, z);
                        }
                    }
                }
                lz7Var = null;
                if (lz7Var == null) {
                }
                i = mg9Var.f;
                View view2 = mg9Var.a;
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
            this.e.addListener(new my7(this, b));
            this.e.setDuration(150L);
            this.e.start();
        }
    }

    public final void n0(qz7 qz7Var, View view) {
        String p = dz7.p(qz7Var.d, 0L, false);
        getNotificationsSettings().edit().remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(qz7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(qz7Var);
        }
        if (r0(this.currentAccount, qz7Var.d)) {
            qz7Var.f = true;
            qz7Var.c = 0;
            this.w.add(qz7Var);
        }
        if (view instanceof q9f) {
            q9f q9fVar = (q9f) view;
            q9fVar.f(qz7Var, null, q9fVar.W);
        }
        getNotificationsController().c0(qz7Var.d, 0L, false);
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
            if (vie.f[i3] == i) {
                return vie.e[i3];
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
                str = uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? fj6.M0(2131744774, "SoundDefault") : ringtone.getTitle(getParentActivity());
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
            ci9 N = this.a.N(i);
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
        getNotificationCenter().n(this, ex7.h0);
        getNotificationCenter().n(this, ex7.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        r81 r81Var = this.b;
        if (r81Var != null) {
            r81Var.f();
        }
        getNotificationCenter().b(this, ex7.h0);
        getNotificationCenter().b(this, ex7.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            z0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final String p0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? 0 : getNotificationsSettings().getInt("popupChannel", 0) : getNotificationsSettings().getInt("popupAll", 0) : getNotificationsSettings().getInt("popupGroup", 0);
        int[] iArr = this.I;
        return fj6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
    }

    public final String q0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? getNotificationsSettings().getInt("priority_react", 1) : 1 : getNotificationsSettings().getInt("priority_stories", 1) : getNotificationsSettings().getInt("priority_channel", 1) : getNotificationsSettings().getInt("priority_messages", 1) : getNotificationsSettings().getInt("priority_group", 1);
        int[] iArr = this.J;
        return fj6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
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
        lz7 lz7Var;
        int i2;
        gh9 adapter;
        nz7 nz7Var;
        qz7 qz7Var;
        ArrayList arrayList;
        boolean z;
        qz7 qz7Var2;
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
        qz7 qz7Var3;
        boolean z8;
        qz7 qz7Var4;
        if (getParentActivity() == null) {
            return;
        }
        if (this.a.getAdapter() == this.b && i >= 0) {
            ArrayList arrayList4 = this.M;
            if (i < arrayList4.size()) {
                lz7Var = (lz7) arrayList4.get(i);
                boolean z9 = true;
                if (lz7Var == null && lz7Var.a == 8) {
                    this.K = !this.K;
                    y0(true);
                    return;
                }
                byte b = 3;
                i2 = this.s;
                if (i2 != 3 && lz7Var != null && (qz7Var4 = lz7Var.g) != null) {
                    h16 K = h16.K(this, view);
                    K.i = (byte) 3;
                    K.m(R.drawable.msg_mute, new ez7(this, qz7Var4, view, i, (byte) 5), fj6.M0(2131747396, null), qz7Var4.c <= 0 || qz7Var4.f, false);
                    K.m(R.drawable.msg_unmute, new ez7(this, qz7Var4, view, i, (byte) 0), fj6.M0(2131747393, null), qz7Var4.c > 0 || qz7Var4.f, false);
                    K.m(R.drawable.msg_delete, new ez7(this, qz7Var4, view, i, (byte) 1), fj6.M0(2131751465, "DeleteException"), !qz7Var4.f, true);
                    K.Z(this.a.c1(view, false));
                    K.c0();
                    return;
                }
                HashMap hashMap = this.y;
                if (i2 == 3) {
                    gh9 adapter2 = this.a.getAdapter();
                    nz7 nz7Var2 = this.d;
                    if (adapter2 == nz7Var2) {
                        Object E = nz7Var2.E(i);
                        if (E instanceof qz7) {
                            qz7Var3 = (qz7) E;
                        } else {
                            boolean z10 = E instanceof k2d;
                            long j = z10 ? ((k2d) E).id : -((bxb) E).id;
                            if (!hashMap.containsKey(Long.valueOf(j))) {
                                qz7 qz7Var5 = new qz7();
                                qz7Var5.e = true;
                                qz7Var5.d = j;
                                if (z10) {
                                    qz7Var5.d = ((k2d) E).id;
                                } else {
                                    qz7Var5.d = -((bxb) E).id;
                                }
                                qz7Var3 = qz7Var5;
                                z8 = true;
                                if (qz7Var3 == null) {
                                    h16 K2 = h16.K(this, view);
                                    K2.i = (byte) 3;
                                    qz7 qz7Var6 = qz7Var3;
                                    K2.m(R.drawable.msg_mute, new ez7(this, qz7Var6, view, z8, (byte) 2), fj6.M0(2131747396, null), qz7Var3.c <= 0 || qz7Var3.f, false);
                                    K2.m(R.drawable.msg_unmute, new ez7(this, qz7Var6, view, z8, (byte) 3), fj6.M0(2131747393, null), qz7Var6.c > 0 || qz7Var6.f, false);
                                    K2.m(R.drawable.msg_delete, new ez7(this, qz7Var6, view, i, (byte) 4), fj6.M0(2131751465, "DeleteException"), (z8 || qz7Var6.f) ? false : true, true);
                                    K2.Z(this.a.c1(view, false));
                                    K2.c0();
                                    return;
                                }
                                return;
                            }
                            qz7Var3 = (qz7) hashMap.get(Long.valueOf(j));
                        }
                        z8 = false;
                        if (qz7Var3 == null) {
                        }
                    }
                }
                if (this.a.getAdapter() != this.d) {
                    if (lz7Var == null) {
                        return;
                    }
                    if (lz7Var.g == null) {
                        int i4 = lz7Var.c;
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
                            an3 an3Var = new an3(bundle);
                            an3Var.H2 = new fz7(this);
                            presentFragment(an3Var);
                            return;
                        }
                        if (i4 == 7) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                            String M0 = fj6.M0(2131747445, "NotificationsDeleteAllExceptionTitle");
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            zeVar.X = fj6.M0(2131747446, "NotificationsDeleteAllExceptionAlert");
                            alertDialog$Builder.j(fj6.M0(2131751521, "Delete"), new fz7(this));
                            alertDialog$Builder.g(fj6.M0(2131752532, "Cancel"), null);
                            showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, null);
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
                            final rg1 rg1Var = new rg1(this, b);
                            Pattern pattern = qk.a;
                            if (getParentActivity() != null) {
                                boolean x = dz7.n(i6).x(0L, null, false, false);
                                String[] strArr = {fj6.M0(2131747389, null), fj6.a0("MuteFor", null, 2131747913, fj6.G(1, "Hours", new Object[0])), fj6.a0("MuteFor", null, 2131747913, fj6.G(2, "Days", new Object[0])), null, fj6.M0(2131747390, null)};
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
                                            ane.X(textView2, yle.k7, null);
                                            arrayList2 = arrayList5;
                                            ane.x(textView2, drawable2, yle.j7, null, PorterDuff.Mode.MULTIPLY);
                                        } else {
                                            arrayList2 = arrayList5;
                                            z4 = z11;
                                            drawable = null;
                                            ane.X(textView2, yle.d5, null);
                                            ane.x(textView2, drawable2, yle.D5, null, PorterDuff.Mode.MULTIPLY);
                                        }
                                        nu8.x(textView2, 1, 16.0f, 1, 1);
                                        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable2, drawable, drawable, drawable);
                                        textView2.setTag(Integer.valueOf(i7));
                                        textView2.setBackgroundDrawable(yle.L0(z4));
                                        int M = nm.M(24.0f);
                                        int M2 = nm.M(24.0f);
                                        int i8 = z4 ? 1 : 0;
                                        textView2.setPadding(M, i8, M2, i8);
                                        textView2.setSingleLine(true);
                                        textView2.setGravity(19);
                                        textView2.setCompoundDrawablePadding(nm.M(26.0f));
                                        textView2.setText(strArr[i7]);
                                        linearLayout.addView(textView2, euh.r(-1, 48, 51));
                                        final ArrayList arrayList7 = arrayList6;
                                        final boolean z16 = x;
                                        arrayList3 = arrayList2;
                                        View.OnClickListener onClickListener = new View.OnClickListener(i6, z16, i5, this, arrayList3, arrayList7, rg1Var, alertDialog$Builder2) { // from class: bh
                                            public final /* synthetic */ int a;
                                            public final /* synthetic */ int b;
                                            public final /* synthetic */ NotificationsCustomSettingsActivity c;
                                            public final /* synthetic */ ArrayList d;
                                            public final /* synthetic */ ArrayList e;
                                            public final /* synthetic */ rg1 f;
                                            public final /* synthetic */ AlertDialog$Builder h;

                                            {
                                                this.b = i5;
                                                this.c = this;
                                                this.d = arrayList3;
                                                this.e = arrayList7;
                                                this.f = rg1Var;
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
                                                    dz7.n(i10).U(i11, 0);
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
                                                        dz7.n(i10).H(0L, i9, 0L);
                                                        dz7.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                    }
                                                    i9 = currentTime;
                                                    dz7.n(i10).H(0L, i9, 0L);
                                                    dz7.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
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
                                                if (i12 < 0 || !v41.a(notificationsCustomSettingsActivity)) {
                                                    return;
                                                }
                                                v41.z(notificationsCustomSettingsActivity, i12, 0, null).j();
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
                                String M02 = fj6.M0(2131747456, null);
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
                                    presentFragment(new vz7(bundle2, getResourceProvider()));
                                    return;
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        }
                        if (lz7Var.a == 3) {
                            if (view.isEnabled()) {
                                showDialog(qk.t(getParentActivity(), 0L, 0L, this.s, new gz7(this, view, i, (byte) 0), null));
                                return;
                            }
                            return;
                        }
                        float f3 = 4.0f;
                        if (i4 == 2) {
                            if (view.isEnabled()) {
                                Activity parentActivity = getParentActivity();
                                gz7 gz7Var = new gz7(this, view, i, (byte) 1);
                                Pattern pattern2 = qk.a;
                                SharedPreferences sharedPreferences = mk7.w1(t9f.w0).c4;
                                int[] iArr2 = new int[1];
                                if (i2 == 1) {
                                    iArr2[0] = sharedPreferences.getInt("popupAll", 0);
                                } else if (i2 == 0) {
                                    iArr2[0] = sharedPreferences.getInt("popupGroup", 0);
                                } else {
                                    iArr2[0] = sharedPreferences.getInt("popupChannel", 0);
                                }
                                String[] strArr2 = {fj6.M0(2131747713, null), fj6.M0(2131747350, null), fj6.M0(2131747351, null), fj6.M0(2131754219, null)};
                                LinearLayout m = sh4.m(parentActivity, 1);
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(parentActivity);
                                int i9 = 0;
                                for (int i10 = 4; i9 < i10; i10 = 4) {
                                    qc9 qc9Var = new qc9(parentActivity, null);
                                    qc9Var.setTag(Integer.valueOf(i9));
                                    float f4 = f3;
                                    qc9Var.setPadding(nm.M(f3), 0, nm.M(f4), 0);
                                    qk.a(qc9Var, yle.a7, yle.y5, null);
                                    qc9Var.b(strArr2[i9], iArr2[0] == i9);
                                    m.addView(qc9Var);
                                    qc9Var.setOnClickListener(new ah((Object) iArr2, i2, (Object) alertDialog$Builder3, (Object) gz7Var, (byte) 0));
                                    i9++;
                                    f3 = f4;
                                }
                                String M03 = fj6.M0(2131746629, null);
                                ze zeVar3 = alertDialog$Builder3.a;
                                zeVar3.V = M03;
                                alertDialog$Builder3.n(m);
                                alertDialog$Builder3.j(fj6.M0(2131752532, null), null);
                                showDialog(zeVar3);
                                return;
                            }
                            return;
                        }
                        if (i4 == 1) {
                            if (view.isEnabled()) {
                                String str = i2 == 1 ? "vibrate_messages" : i2 == 0 ? "vibrate_group" : i2 == 3 ? "vibrate_stories" : (i2 == 4 || i2 == 5) ? "vibrate_react" : "vibrate_channel";
                                showDialog(qk.V(getParentActivity(), 0L, 0L, str, new ya6((Object) this, (Object) view, (Object) str, i, (byte) 14), null));
                                return;
                            }
                            return;
                        }
                        if (i4 == 4) {
                            if (view.isEnabled()) {
                                showDialog(qk.F(getParentActivity(), 0L, 0L, this.s, new gz7(this, view, i, (byte) 2), null));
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
                                    lz7Var.i = true;
                                    z7 = true;
                                } else {
                                    edit2.putBoolean("EnableAllStories", false);
                                    this.n = Boolean.FALSE;
                                    this.r = false;
                                    lz7Var.i = false;
                                    z7 = false;
                                }
                                if (view instanceof tie) {
                                    ((tie) view).setChecked(z7);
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
                                if (view instanceof tie) {
                                    ((tie) view).setChecked(!z6);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i4 == 103 || i4 == 104) {
                            Object[] objArr = !fj6.a0 ? f <= ((float) (view.getMeasuredWidth() - nm.M(76.0f))) : f >= ((float) nm.M(76.0f));
                            SharedPreferences notificationsSettings3 = getNotificationsSettings();
                            int i11 = lz7Var.c;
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
                            LinearLayout j2 = y69.j(context, 1);
                            boolean[] zArr = {notificationsSettings3.getBoolean(str3, false)};
                            qc9[] qc9VarArr = new qc9[2];
                            int i12 = 0;
                            while (i12 < 2) {
                                qc9 qc9Var2 = new qc9(context, getResourceProvider());
                                qc9VarArr[i12] = qc9Var2;
                                qc9Var2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                                qc9VarArr[i12].a(yle.v0(null, yle.a7, false), yle.v0(null, yle.y5, false));
                                qc9VarArr[i12].b(fj6.M0(i12 == 0 ? 2131747381 : 2131747382, null), i12 == 0 ? !zArr[0] ? z9 : false : zArr[0]);
                                qc9 qc9Var3 = qc9VarArr[i12];
                                int i13 = yle.c6;
                                ane.R(qc9Var3, yle.d0(yle.v0(null, i13, false), 2, -1), null, ane.M(i13), null);
                                j2.addView(qc9VarArr[i12]);
                                qc9VarArr[i12].setOnClickListener(new yf((Object) zArr, i12, (Object) qc9VarArr, (byte) 10));
                                i12++;
                                z9 = z9;
                            }
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                            String M04 = fj6.M0(2131747383, null);
                            ze zeVar4 = alertDialog$Builder4.a;
                            zeVar4.V = M04;
                            alertDialog$Builder4.n(j2);
                            alertDialog$Builder4.g(fj6.M0(2131752532, null), null);
                            alertDialog$Builder4.j(fj6.M0(2131745475, null), new yu((Object) this, (Object) notificationsSettings3, (Object) zArr, str3, (byte) 16));
                            showDialog(zeVar4);
                            return;
                        }
                        return;
                    }
                }
                adapter = this.a.getAdapter();
                nz7Var = this.d;
                if (adapter != nz7Var) {
                    Object E2 = nz7Var.E(i);
                    if (E2 instanceof qz7) {
                        arrayList = this.d.d;
                        qz7Var = (qz7) E2;
                        z3 = false;
                    } else {
                        boolean z19 = E2 instanceof k2d;
                        long j3 = z19 ? ((k2d) E2).id : -((bxb) E2).id;
                        if (hashMap.containsKey(Long.valueOf(j3))) {
                            qz7Var = (qz7) hashMap.get(Long.valueOf(j3));
                            z2 = false;
                        } else {
                            qz7 qz7Var7 = new qz7();
                            qz7Var7.d = j3;
                            if (z19) {
                                qz7Var7.d = ((k2d) E2).id;
                            } else {
                                qz7Var7.d = -((bxb) E2).id;
                            }
                            qz7Var = qz7Var7;
                            z2 = true;
                        }
                        arrayList = this.x;
                        z3 = z2;
                    }
                    z = z3;
                } else {
                    qz7Var = lz7Var.g;
                    if (qz7Var.f) {
                        return;
                    }
                    arrayList = this.x;
                    z = false;
                }
                qz7Var2 = qz7Var;
                ArrayList arrayList9 = arrayList;
                if (qz7Var2 != null) {
                    return;
                }
                long j4 = qz7Var2.d;
                ie2 ie2Var = new ie2(context, this.currentAccount, null, true, new iz7(this, j4, dz7.n(this.currentAccount).x(j4, null, false, false), qz7Var2, z, i, arrayList9), getResourceProvider());
                ie2Var.e(j4, 0L, null);
                ie2Var.d(this, view, f, f2, false);
                return;
            }
        }
        lz7Var = null;
        boolean z92 = true;
        if (lz7Var == null) {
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
        nz7Var = this.d;
        if (adapter != nz7Var) {
        }
        qz7Var2 = qz7Var;
        ArrayList arrayList92 = arrayList;
        if (qz7Var2 != null) {
        }
    }

    public final void t0(qz7 qz7Var, View view) {
        this.simpleActionBar.y(true);
        x0(qz7Var, view, true);
    }

    public final void u0(qz7 qz7Var, View view) {
        this.simpleActionBar.y(true);
        x0(qz7Var, view, false);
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
                    qz7 qz7Var = new qz7();
                    qz7Var.d = longValue2;
                    arrayList10 = arrayList21;
                    ArrayList arrayList24 = arrayList12;
                    qz7Var.b = zt6.y("custom_", longValue2, notificationsSettings, false);
                    int intValue = ((Integer) next.getValue()).intValue();
                    qz7Var.c = intValue;
                    if (intValue != 0) {
                        Integer num = (Integer) all.get("notifyuntil_" + replace);
                        if (num != null) {
                            qz7Var.a = num.intValue();
                        }
                    }
                    if (gj3.B(longValue2)) {
                        int i5 = (int) (4294967295L & longValue2);
                        TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf(i5));
                        if (c1 == null) {
                            arrayList18.add(Integer.valueOf(i5));
                            longSparseArray.put(longValue2, qz7Var);
                        } else {
                            k2d b2 = getMessagesController().b2(Long.valueOf(c1.user_id));
                            if (b2 == null) {
                                arrayList16.add(Long.valueOf(c1.user_id));
                                longSparseArray.put(c1.user_id, qz7Var);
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
                        arrayList11.add(qz7Var);
                        arrayList12 = arrayList24;
                    } else if (gj3.D(longValue2)) {
                        k2d b22 = getMessagesController().b2(B2);
                        if (b22 == null) {
                            arrayList16.add(B2);
                            longSparseArray.put(longValue2, qz7Var);
                        } else if (b22.deleted) {
                            it = it2;
                            arrayList20 = arrayList22;
                            arrayList19 = arrayList9;
                            arrayList14 = arrayList8;
                            arrayList13 = arrayList7;
                            arrayList21 = arrayList10;
                            arrayList12 = arrayList24;
                        }
                        arrayList11.add(qz7Var);
                        arrayList12 = arrayList24;
                    } else {
                        long j2 = -longValue2;
                        bxb O0 = getMessagesController().O0(Long.valueOf(j2));
                        if (O0 == null) {
                            arrayList17.add(Long.valueOf(j2));
                            longSparseArray.put(longValue2, qz7Var);
                        } else if (!O0.left && !O0.kicked && O0.migrated_to == null) {
                            if (!qe2.T(O0) || O0.megagroup) {
                                arrayList12 = arrayList24;
                                arrayList12.add(qz7Var);
                            } else {
                                arrayList15.add(qz7Var);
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
                    qz7 qz7Var2 = new qz7();
                    qz7Var2.d = longValue;
                    qz7Var2.e = true;
                    qz7Var2.c = ((Boolean) next2.getValue()).booleanValue() ? 0 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (gj3.D(longValue)) {
                        k2d b23 = getMessagesController().b2(B);
                        if (b23 == null) {
                            arrayList16.add(B);
                            longSparseArray.put(longValue, qz7Var2);
                        } else if (!b23.deleted) {
                        }
                        arrayList6 = arrayList25;
                        arrayList6.add(qz7Var2);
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
            Collections.sort(arrayList, Comparator$-CC.comparingDouble(new hz7((byte) 0)));
            int max = Math.max(0, arrayList.size() - 6);
            while (max < arrayList.size()) {
                long n = gj3.n(((mvc) arrayList.get(max)).peer);
                if (!hashSet.contains(Long.valueOf(n))) {
                    qz7 qz7Var3 = new qz7();
                    qz7Var3.d = n;
                    qz7Var3.e = z;
                    qz7Var3.c = 0;
                    qz7Var3.f = z;
                    if (gj3.D(n)) {
                        k2d b24 = getMessagesController().b2(Long.valueOf(n));
                        if (b24 == null) {
                            arrayList16.add(Long.valueOf(n));
                            longSparseArray.put(n, qz7Var3);
                        }
                        arrayList5 = arrayList26;
                        arrayList5.add(0, qz7Var3);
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
                            ug4.g(e, z2);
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
                            nm.h3(new sb5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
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
                        ug4.g(e, z2);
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
                        nm.h3(new sb5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                    try {
                        getMessagesStorage().o0(arrayList16, arrayList3, false);
                    } catch (Exception e5) {
                        e = e5;
                        arrayList2 = arrayList28;
                        z2 = true;
                        ug4.g(e, z2);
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
                        nm.h3(new sb5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
                if (arrayList17.isEmpty()) {
                    arrayList2 = arrayList28;
                } else {
                    cn7 messagesStorage = getMessagesStorage();
                    String join = TextUtils.join(",", arrayList17);
                    arrayList2 = arrayList28;
                    try {
                        messagesStorage.T(join, arrayList2);
                    } catch (Exception e6) {
                        e = e6;
                        z2 = true;
                        ug4.g(e, z2);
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
                        nm.h3(new sb5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
            } catch (Exception e7) {
                e = e7;
                arrayList2 = arrayList28;
                arrayList3 = arrayList27;
                i = 0;
                z2 = true;
                ug4.g(e, z2);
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
                nm.h3(new sb5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
            }
            size = arrayList2.size();
            for (i2 = i; i2 < size; i2++) {
                bxb bxbVar = (bxb) arrayList2.get(i2);
                if (!bxbVar.left && !bxbVar.kicked && bxbVar.migrated_to == null) {
                    qz7 qz7Var4 = (qz7) longSparseArray.get(-bxbVar.id);
                    longSparseArray.remove(-bxbVar.id);
                    if (qz7Var4 != null) {
                        if (!qe2.T(bxbVar) || bxbVar.megagroup) {
                            arrayList12.add(qz7Var4);
                        } else {
                            arrayList15.add(qz7Var4);
                        }
                    }
                }
            }
            size2 = arrayList3.size();
            for (i3 = i; i3 < size2; i3++) {
                k2d k2dVar = (k2d) arrayList3.get(i3);
                if (!k2dVar.deleted) {
                    longSparseArray.remove(k2dVar.id);
                }
            }
            size3 = arrayList4.size();
            for (i4 = i; i4 < size3; i4++) {
                longSparseArray.remove(gj3.E(((TLRPC.EncryptedChat) arrayList4.get(i4)).id));
            }
            size4 = longSparseArray.size();
            while (i < size4) {
                if (gj3.y(longSparseArray.keyAt(i))) {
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
        nm.h3(new sb5(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
    }

    public final void w0() {
        ArrayList arrayList;
        if (this.s == 3) {
            zz6.e0(this.currentAccount).Q0(true);
            arrayList = new ArrayList(zz6.e0(this.currentAccount).m1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new lv7(this, arrayList, (byte) 11));
    }

    public final void x0(qz7 qz7Var, View view, boolean z) {
        String p = dz7.p(qz7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean r0 = r0(this.currentAccount, qz7Var.d);
        qz7Var.c = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0;
        if (qz7Var.f) {
            qz7Var.f = false;
            edit.putBoolean(h50.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(qz7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, qz7Var);
        } else if (r0) {
            edit.putBoolean(h50.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? bool == null || !bool.booleanValue() : bool != null && bool.booleanValue()) {
                n0(qz7Var, view);
                return;
            }
            edit.putBoolean(h50.i("stories_", p), !z).commit();
        }
        if (view instanceof q9f) {
            q9f q9fVar = (q9f) view;
            q9fVar.f(qz7Var, null, q9fVar.W);
        }
        getNotificationsController().c0(qz7Var.d, 0L, false);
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
            String M0 = fj6.M0(2131747376, null);
            lz7 lz7Var = new lz7(0, true);
            lz7Var.e = M0;
            arrayList4.add(lz7Var);
            if (i == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(lz7.b(101, fj6.M0(2131747371, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    arrayList4.add(lz7.b(ex7.m1, fj6.M0(2131747373, null), this.r && ((bool = this.n) == null || !bool.booleanValue())));
                }
                arrayList4.add(lz7.d(-1, fj6.M0(2131744138, null)));
            } else if (i == 4 || i == 5) {
                this.messagesRow = arrayList4.size();
                String M02 = fj6.M0(2131747372, null);
                String M03 = fj6.M0(!notificationsSettings.getBoolean("EnableReactionsMessages", true) ? 2131747378 : notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false) ? 2131747380 : 2131747379, null);
                boolean z2 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                lz7 lz7Var2 = new lz7(6, true);
                lz7Var2.c = ex7.n1;
                lz7Var2.d = R.drawable.msg_markunread;
                lz7Var2.e = M02;
                lz7Var2.f = M03;
                lz7Var2.i = z2;
                arrayList4.add(lz7Var2);
                this.storiesRow = arrayList4.size();
                String M04 = fj6.M0(2131747369, null);
                String M05 = fj6.M0(!notificationsSettings.getBoolean("EnableReactionsStories", true) ? 2131747378 : notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false) ? 2131747380 : 2131747379, null);
                boolean z3 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                lz7 lz7Var3 = new lz7(6, true);
                lz7Var3.c = ex7.o1;
                lz7Var3.d = R.drawable.msg_stories_saved;
                lz7Var3.e = M04;
                lz7Var3.f = M05;
                lz7Var3.i = z3;
                arrayList4.add(lz7Var3);
                arrayList4.add(lz7.d(-1, null));
            } else {
                int i2 = i == 1 ? 2131747370 : i == 0 ? 2131747374 : 2131747375;
                this.showRow = arrayList4.size();
                arrayList4.add(lz7.b(100, fj6.M0(i2, null), getNotificationsController().v(i)));
                arrayList4.add(lz7.d(-1, null));
            }
            String M06 = fj6.M0(2131745512, null);
            lz7 lz7Var4 = new lz7(0, true);
            lz7Var4.e = M06;
            arrayList4.add(lz7Var4);
            arrayList4.size();
            if (i == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(lz7.b(0, fj6.M0(2131747465, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
            } else if (i == 4 || i == 5) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(lz7.b(0, fj6.M0(2131747465, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            } else {
                boolean z4 = i != 0 ? i != 1 ? i != 2 ? false : notificationsSettings.getBoolean("EnablePreviewChannel", true) : notificationsSettings.getBoolean("EnablePreviewAll", true) : notificationsSettings.getBoolean("EnablePreviewGroup", true);
                this.previewRow = arrayList4.size();
                arrayList4.add(lz7.b(0, fj6.M0(2131748143, null), z4));
            }
            this.soundRow = arrayList4.size();
            String M07 = fj6.M0(2131744777, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M08 = fj6.M0(2131744774, "SoundDefault");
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
                string = c == null ? fj6.M0(2131751602, "CustomSound") : vz7.o0(c, pg4.D(c));
            } else if (string.equals("NoSound")) {
                string = fj6.M0(2131747687, "NoSound");
            } else if (string.equals("Default")) {
                string = fj6.M0(2131744774, "SoundDefault");
            }
            arrayList4.add(lz7.c(3, M07, string));
            if (this.K) {
                this.lightColorRow = arrayList4.size();
                String M09 = fj6.M0(2131748625, "LedColor");
                int o0 = o0();
                lz7 lz7Var5 = new lz7(3, true);
                lz7Var5.e = M09;
                lz7Var5.h = o0;
                arrayList4.add(lz7Var5);
                int i3 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? notificationsSettings.getInt("vibrate_react", 0) : 0 : notificationsSettings.getInt("vibrate_stories", 0) : notificationsSettings.getInt("vibrate_channel", 0) : notificationsSettings.getInt("vibrate_messages", 0) : notificationsSettings.getInt("vibrate_group", 0);
                this.vibrateRow = arrayList4.size();
                String M010 = fj6.M0(2131743029, "Vibrate");
                int[] iArr = this.H;
                arrayList4.add(lz7.c(1, M010, fj6.M0(iArr[Utilities.j(i3, iArr.length - 1, 0)], null)));
                if (i == 1 || i == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(lz7.c(2, fj6.M0(2131746629, "PopupNotification"), p0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(lz7.c(4, fj6.M0(2131747438, "NotificationsImportance"), q0()));
                String M011 = fj6.M0(2131747377, null);
                lz7 lz7Var6 = new lz7(8, true);
                lz7Var6.e = M011;
                lz7Var6.d = 0;
                arrayList4.add(lz7Var6);
            } else {
                String M012 = fj6.M0(2131747368, null);
                lz7 lz7Var7 = new lz7(8, true);
                lz7Var7.e = M012;
                lz7Var7.d = 1;
                arrayList4.add(lz7Var7);
            }
            arrayList4.size();
            arrayList4.add(lz7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i != 4 && i != 5) {
            if (i != -1) {
                this.addExceptionRow = arrayList4.size();
                String M013 = fj6.M0(2131747455, "NotificationsAddAnException");
                lz7 lz7Var8 = new lz7(7, true);
                lz7Var8.c = 6;
                lz7Var8.d = R.drawable.msg_contact_add;
                lz7Var8.e = M013;
                arrayList4.add(lz7Var8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i4 = 0; i4 < this.w.size(); i4++) {
                    qz7 qz7Var = (qz7) this.w.get(i4);
                    lz7 lz7Var9 = new lz7(2, true);
                    lz7Var9.g = qz7Var;
                    arrayList4.add(lz7Var9);
                }
            }
            if (this.x != null) {
                for (int i5 = 0; i5 < this.x.size(); i5++) {
                    qz7 qz7Var2 = (qz7) this.x.get(i5);
                    lz7 lz7Var10 = new lz7(2, true);
                    lz7Var10.g = qz7Var2;
                    arrayList4.add(lz7Var10);
                }
            }
            arrayList4.size();
            if (i != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(lz7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M014 = fj6.M0(2131747447, "NotificationsDeleteAllException");
                lz7 lz7Var11 = new lz7(7, true);
                lz7Var11.c = 7;
                lz7Var11.d = 0;
                lz7Var11.e = M014;
                arrayList4.add(lz7Var11);
            }
        }
        r81 r81Var = this.b;
        if (r81Var != null) {
            if (z) {
                r81Var.E(arrayList, arrayList4);
            } else {
                r81Var.f();
            }
        }
    }

    public final void z0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.a != null) {
                int v0 = yle.v0(null, yle.s6, false);
                int v02 = yle.v0(null, yle.Rl, false);
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        ch9 ch9Var = this.a;
                        hiddenChildCount = i == 1 ? ch9Var.getHiddenChildCount() : i == 2 ? ch9Var.getCachedChildCount() : ch9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.a.getChildAt(i2);
                        } else {
                            ch9 ch9Var2 = this.a;
                            Z = i == 1 ? ch9Var2.Z(i2) : i == 2 ? ch9Var2.S(i2) : ch9Var2.R(i2);
                        }
                        if (Z instanceof q9f) {
                            q9f q9fVar = (q9f) Z;
                            q9fVar.e0 = true;
                            q9fVar.U = v0;
                            q9fVar.V = v02;
                            if (i != 0) {
                                ((q9f) Z).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
