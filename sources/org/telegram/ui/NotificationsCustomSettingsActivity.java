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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements ss7 {
    public final int[] H;
    public final int[] I;
    public final int[] J;
    public boolean K;
    public final ArrayList L;
    public final ArrayList M;
    public rb9 a;
    public int addExceptionRow;
    public f81 b;
    public j44 c;
    public fv7 d;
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
        this.H = new int[]{2131743026, 2131744889, 2131743025, 2131748329, 2131747353};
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
                iv7 iv7Var = (iv7) this.x.get(i2);
                this.y.put(Long.valueOf(iv7Var.d), iv7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                iv7 iv7Var2 = (iv7) this.w.get(i3);
                this.y.put(Long.valueOf(iv7Var2.d), iv7Var2);
            }
        }
        if (z) {
            v0();
        }
    }

    public static boolean k0(int i, long j) {
        SharedPreferences sharedPreferences = gg7.w1(i).c4;
        StringBuilder sb = new StringBuilder("stories_");
        sb.append(j);
        return sharedPreferences.contains(sb.toString()) ? zo6.y("stories_", j, sharedPreferences, true) : sharedPreferences.contains("EnableAllStories") ? sharedPreferences.getBoolean("EnableAllStories", true) : q0(i, j);
    }

    public static boolean q0(int i, long j) {
        ArrayList arrayList = new ArrayList(cw6.e0(i).m1);
        Collections.sort(arrayList, Comparator$-CC.comparingDouble(new zu7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (nth.n(((v1d) arrayList.get(i3)).peer) == j) {
                i2 = i3;
            }
        }
        return i2 >= 0 && i2 >= arrayList.size() + (-5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.Z6));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        poa poaVar = this.simpleActionBar;
        if (this.s == -1) {
            poaVar.setTitle(rf6.M0(2131747444, "NotificationsExceptions"));
        } else {
            poaVar.setTitle(rf6.M0(2131747456, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 13));
        ArrayList arrayList = this.x;
        byte b = 18;
        if (arrayList != null && !arrayList.isEmpty()) {
            woa a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
            a.O();
            a.H0 = new n30(this, b);
            a.setSearchFieldHint(rf6.M0(2131745365, "Search"));
        }
        this.d = new fv7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.c = j44Var;
        j44Var.setTextSize(18);
        this.c.setText(rf6.M0(2131747747, "NoExceptions"));
        this.c.c();
        rb9 rb9Var = new rb9(context, null);
        this.a = rb9Var;
        rb9Var.z1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new l86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, g2i.c(-1.0f, -1));
        frameLayout.addView(this.c, g2i.c(-1.0f, -1));
        rb9 rb9Var2 = this.a;
        f81 f81Var = new f81(this, context, (byte) 2);
        this.b = f81Var;
        rb9Var2.setAdapter(f81Var);
        this.a.setOnItemClickListener(new jk6(this, context, (byte) 14));
        bv7 bv7Var = new bv7(this);
        bv7Var.c = (short) 150;
        bv7Var.e = (short) 350;
        bv7Var.f = (short) 0;
        bv7Var.g = (short) 0;
        bv7Var.d = (short) 0;
        bv7Var.C = false;
        bv7Var.i = new OvershootInterpolator(1.1f);
        bv7Var.o = t43.h;
        bv7Var.m = false;
        this.a.setItemAnimator(bv7Var);
        this.a.setOnScrollListener(new q87(this, (byte) 5));
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ws7.h0) {
            if (i == ws7.U0) {
                v0();
            }
        } else {
            f81 f81Var = this.b;
            if (f81Var != null) {
                f81Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ra2 ra2Var = new ra2(this, (byte) 5);
        arrayList.add(new dwe(this.a, 16, new Class[]{xi5.class, vre.class, xre.class, pte.class, whf.class, iu7.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        int i = ave.G6;
        arrayList.add(new dwe(this.a, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i));
        int i2 = ave.H6;
        arrayList.add(new dwe(this.a, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.a, 0, new Class[]{whf.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ra2Var, ave.h6));
        arrayList.add(new dwe(this.a, 0, new Class[]{iu7.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.a, 0, new Class[]{iu7.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.a, 262144, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.o6));
        arrayList.add(new dwe(this.a, 262144, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.j7));
        arrayList.add(new dwe(this.a, 262144, new Class[]{rre.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.p6));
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
        boolean y;
        dv7 dv7Var;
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
                bb9 bb9Var = (bb9) this.a.W(childAt);
                this.a.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    ArrayList arrayList3 = this.M;
                    if (U < arrayList3.size()) {
                        dv7Var = (dv7) arrayList3.get(U);
                        boolean z = (dv7Var == null && ((i2 = dv7Var.c) == 102 || i2 == 101 || i2 == 100)) ? true : y;
                        i = bb9Var.f;
                        View view = bb9Var.a;
                        if (i != 0) {
                            ((xi5) view).a(arrayList2, z);
                        } else if (i == 1) {
                            ((vre) view).e(arrayList2, z);
                        } else if (i == 3) {
                            ((xre) view).a(arrayList2, z);
                        } else if (i == 5) {
                            ((pte) view).a(arrayList2, z);
                        }
                    }
                }
                dv7Var = null;
                if (dv7Var == null) {
                }
                i = bb9Var.f;
                View view2 = bb9Var.a;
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
            this.e.addListener(new eu7(this, b));
            this.e.setDuration(150L);
            this.e.start();
        }
    }

    public final void m0(iv7 iv7Var, View view) {
        String r = vu7.r(iv7Var.d, 0L, false);
        getNotificationsSettings().edit().remove("stories_" + r).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(iv7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(iv7Var);
        }
        if (q0(this.currentAccount, iv7Var.d)) {
            iv7Var.f = true;
            iv7Var.c = 0;
            this.w.add(iv7Var);
        }
        if (view instanceof whf) {
            whf whfVar = (whf) view;
            whfVar.f(iv7Var, null, whfVar.W);
        }
        getNotificationsController().g0(iv7Var.d, 0L, false);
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
            if (xre.f[i3] == i) {
                return xre.e[i3];
            }
        }
        return i;
    }

    public final String o0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? 0 : getNotificationsSettings().getInt("popupChannel", 0) : getNotificationsSettings().getInt("popupAll", 0) : getNotificationsSettings().getInt("popupGroup", 0);
        int[] iArr = this.I;
        return rf6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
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
                str = uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? rf6.M0(2131744772, "SoundDefault") : ringtone.getTitle(getParentActivity());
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
            getNotificationsController().f0(i3);
            rc9 N = this.a.N(i);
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
        getNotificationCenter().n(this, ws7.h0);
        getNotificationCenter().n(this, ws7.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        f81 f81Var = this.b;
        if (f81Var != null) {
            f81Var.f();
        }
        getNotificationCenter().b(this, ws7.h0);
        getNotificationCenter().b(this, ws7.U0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            y0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final String p0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? getNotificationsSettings().getInt("priority_react", 1) : 1 : getNotificationsSettings().getInt("priority_stories", 1) : getNotificationsSettings().getInt("priority_channel", 1) : getNotificationsSettings().getInt("priority_messages", 1) : getNotificationsSettings().getInt("priority_group", 1);
        int[] iArr = this.J;
        return rf6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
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
    public final void r0(Context context, View view, int i, float f, float f2) {
        dv7 dv7Var;
        int i2;
        vb9 adapter;
        fv7 fv7Var;
        iv7 iv7Var;
        ArrayList arrayList;
        boolean z;
        iv7 iv7Var2;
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
        iv7 iv7Var3;
        boolean z8;
        iv7 iv7Var4;
        if (getParentActivity() == null) {
            return;
        }
        if (this.a.getAdapter() == this.b && i >= 0) {
            ArrayList arrayList4 = this.M;
            if (i < arrayList4.size()) {
                dv7Var = (dv7) arrayList4.get(i);
                boolean z9 = true;
                if (dv7Var == null && dv7Var.a == 8) {
                    this.K = !this.K;
                    x0(true);
                    return;
                }
                byte b = 3;
                i2 = this.s;
                if (i2 != 3 && dv7Var != null && (iv7Var4 = dv7Var.g) != null) {
                    wx5 K = wx5.K(this, view);
                    K.i = (byte) 3;
                    K.m(R.drawable.msg_mute, new wu7(this, iv7Var4, view, i, (byte) 5), rf6.M0(2131747396, null), iv7Var4.c <= 0 || iv7Var4.f, false);
                    K.m(R.drawable.msg_unmute, new wu7(this, iv7Var4, view, i, (byte) 0), rf6.M0(2131747393, null), iv7Var4.c > 0 || iv7Var4.f, false);
                    K.m(R.drawable.msg_delete, new wu7(this, iv7Var4, view, i, (byte) 1), rf6.M0(2131751465, "DeleteException"), !iv7Var4.f, true);
                    K.Z(this.a.c1(view, false));
                    K.c0();
                    return;
                }
                HashMap hashMap = this.y;
                if (i2 == 3) {
                    vb9 adapter2 = this.a.getAdapter();
                    fv7 fv7Var2 = this.d;
                    if (adapter2 == fv7Var2) {
                        Object E = fv7Var2.E(i);
                        if (E instanceof iv7) {
                            iv7Var3 = (iv7) E;
                        } else {
                            boolean z10 = E instanceof s8d;
                            long j = z10 ? ((s8d) E).id : -((iqb) E).id;
                            if (!hashMap.containsKey(Long.valueOf(j))) {
                                iv7 iv7Var5 = new iv7();
                                iv7Var5.e = true;
                                iv7Var5.d = j;
                                if (z10) {
                                    iv7Var5.d = ((s8d) E).id;
                                } else {
                                    iv7Var5.d = -((iqb) E).id;
                                }
                                iv7Var3 = iv7Var5;
                                z8 = true;
                                if (iv7Var3 == null) {
                                    wx5 K2 = wx5.K(this, view);
                                    K2.i = (byte) 3;
                                    iv7 iv7Var6 = iv7Var3;
                                    K2.m(R.drawable.msg_mute, new wu7(this, iv7Var6, view, z8, (byte) 2), rf6.M0(2131747396, null), iv7Var3.c <= 0 || iv7Var3.f, false);
                                    K2.m(R.drawable.msg_unmute, new wu7(this, iv7Var6, view, z8, (byte) 3), rf6.M0(2131747393, null), iv7Var6.c > 0 || iv7Var6.f, false);
                                    K2.m(R.drawable.msg_delete, new wu7(this, iv7Var6, view, i, (byte) 4), rf6.M0(2131751465, "DeleteException"), (z8 || iv7Var6.f) ? false : true, true);
                                    K2.Z(this.a.c1(view, false));
                                    K2.c0();
                                    return;
                                }
                                return;
                            }
                            iv7Var3 = (iv7) hashMap.get(Long.valueOf(j));
                        }
                        z8 = false;
                        if (iv7Var3 == null) {
                        }
                    }
                }
                if (this.a.getAdapter() != this.d) {
                    if (dv7Var == null) {
                        return;
                    }
                    if (dv7Var.g == null) {
                        int i4 = dv7Var.c;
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
                            jl3 jl3Var = new jl3(bundle);
                            jl3Var.H2 = new xu7(this);
                            presentFragment(jl3Var);
                            return;
                        }
                        if (i4 == 7) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                            String M0 = rf6.M0(2131747445, "NotificationsDeleteAllExceptionTitle");
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            bfVar.X = rf6.M0(2131747446, "NotificationsDeleteAllExceptionAlert");
                            alertDialog$Builder.j(rf6.M0(2131751521, "Delete"), new xu7(this));
                            alertDialog$Builder.g(rf6.M0(2131752532, "Cancel"), null);
                            showDialog(bfVar);
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, null);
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
                                getNotificationsController().f0(i2);
                                x0(true);
                                boolean z14 = this.h;
                                if (z14 != (this.n == null) && this.a != null && this.b != null) {
                                    this.h = !z14;
                                    x0(true);
                                }
                                l0();
                                return;
                            }
                            if (!y) {
                                getNotificationsController().X(i2, 0);
                                x0(true);
                                return;
                            }
                            ArrayList arrayList5 = this.x;
                            ArrayList arrayList6 = this.w;
                            final int i6 = this.currentAccount;
                            final bg1 bg1Var = new bg1(this, b);
                            Pattern pattern = sk.a;
                            if (getParentActivity() != null) {
                                boolean A = vu7.o(i6).A(0L, null, false, false);
                                String[] strArr = {rf6.M0(2131747389, null), rf6.a0("MuteFor", null, 2131747913, rf6.G(1, "Hours", new Object[0])), rf6.a0("MuteFor", null, 2131747913, rf6.G(2, "Days", new Object[0])), null, rf6.M0(2131747390, null)};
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
                                            bwe.X(textView2, ave.k7, null);
                                            arrayList2 = arrayList5;
                                            bwe.x(textView2, drawable2, ave.j7, null, PorterDuff.Mode.MULTIPLY);
                                        } else {
                                            arrayList2 = arrayList5;
                                            z4 = z11;
                                            drawable = null;
                                            bwe.X(textView2, ave.d5, null);
                                            bwe.x(textView2, drawable2, ave.D5, null, PorterDuff.Mode.MULTIPLY);
                                        }
                                        qp8.x(textView2, 1, 16.0f, 1, 1);
                                        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable2, drawable, drawable, drawable);
                                        textView2.setTag(Integer.valueOf(i7));
                                        textView2.setBackgroundDrawable(ave.L0(z4));
                                        int M = pm.M(24.0f);
                                        int M2 = pm.M(24.0f);
                                        int i8 = z4 ? 1 : 0;
                                        textView2.setPadding(M, i8, M2, i8);
                                        textView2.setSingleLine(true);
                                        textView2.setGravity(19);
                                        textView2.setCompoundDrawablePadding(pm.M(26.0f));
                                        textView2.setText(strArr[i7]);
                                        linearLayout.addView(textView2, g2i.r(-1, 48, 51));
                                        final ArrayList arrayList7 = arrayList6;
                                        final boolean z16 = A;
                                        arrayList3 = arrayList2;
                                        View.OnClickListener onClickListener = new View.OnClickListener(i6, z16, i5, this, arrayList3, arrayList7, bg1Var, alertDialog$Builder2) { // from class: dh
                                            public final /* synthetic */ int a;
                                            public final /* synthetic */ int b;
                                            public final /* synthetic */ NotificationsCustomSettingsActivity c;
                                            public final /* synthetic */ ArrayList d;
                                            public final /* synthetic */ ArrayList e;
                                            public final /* synthetic */ bg1 f;
                                            public final /* synthetic */ AlertDialog$Builder h;

                                            {
                                                this.b = i5;
                                                this.c = this;
                                                this.d = arrayList3;
                                                this.e = arrayList7;
                                                this.f = bg1Var;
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
                                                    vu7.o(i10).X(i11, 0);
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
                                                        vu7.o(i10).K(0L, i9, 0L);
                                                        vu7.o(i10).X(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                    }
                                                    i9 = currentTime;
                                                    vu7.o(i10).K(0L, i9, 0L);
                                                    vu7.o(i10).X(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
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
                                    A = z5;
                                    arrayList5 = arrayList8;
                                    i5 = i3;
                                    z11 = z4;
                                }
                                String M02 = rf6.M0(2131747456, null);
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
                                    presentFragment(new ov7(bundle2, getResourceProvider()));
                                    return;
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        }
                        if (dv7Var.a == 3) {
                            if (view.isEnabled()) {
                                showDialog(sk.t(getParentActivity(), 0L, 0L, this.s, new yu7(this, view, i, (byte) 0), null));
                                return;
                            }
                            return;
                        }
                        float f3 = 4.0f;
                        if (i4 == 2) {
                            if (view.isEnabled()) {
                                Activity parentActivity = getParentActivity();
                                yu7 yu7Var = new yu7(this, view, i, (byte) 1);
                                Pattern pattern2 = sk.a;
                                SharedPreferences sharedPreferences = gg7.w1(zhf.w0).c4;
                                int[] iArr2 = new int[1];
                                if (i2 == 1) {
                                    iArr2[0] = sharedPreferences.getInt("popupAll", 0);
                                } else if (i2 == 0) {
                                    iArr2[0] = sharedPreferences.getInt("popupGroup", 0);
                                } else {
                                    iArr2[0] = sharedPreferences.getInt("popupChannel", 0);
                                }
                                String[] strArr2 = {rf6.M0(2131747713, null), rf6.M0(2131747350, null), rf6.M0(2131747351, null), rf6.M0(2131754219, null)};
                                LinearLayout n = of4.n(parentActivity, 1);
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(parentActivity);
                                int i9 = 0;
                                for (int i10 = 4; i9 < i10; i10 = 4) {
                                    i79 i79Var = new i79(parentActivity, null);
                                    i79Var.setTag(Integer.valueOf(i9));
                                    float f4 = f3;
                                    i79Var.setPadding(pm.M(f3), 0, pm.M(f4), 0);
                                    sk.a(i79Var, ave.a7, ave.y5, null);
                                    i79Var.b(strArr2[i9], iArr2[0] == i9);
                                    n.addView(i79Var);
                                    i79Var.setOnClickListener(new ch((Object) iArr2, i2, (Object) alertDialog$Builder3, (Object) yu7Var, (byte) 0));
                                    i9++;
                                    f3 = f4;
                                }
                                String M03 = rf6.M0(2131746629, null);
                                bf bfVar3 = alertDialog$Builder3.a;
                                bfVar3.V = M03;
                                alertDialog$Builder3.n(n);
                                alertDialog$Builder3.j(rf6.M0(2131752532, null), null);
                                showDialog(bfVar3);
                                return;
                            }
                            return;
                        }
                        if (i4 == 1) {
                            if (view.isEnabled()) {
                                String str = i2 == 1 ? "vibrate_messages" : i2 == 0 ? "vibrate_group" : i2 == 3 ? "vibrate_stories" : (i2 == 4 || i2 == 5) ? "vibrate_react" : "vibrate_channel";
                                showDialog(sk.V(getParentActivity(), 0L, 0L, str, new l76((Object) this, (Object) view, (Object) str, i, (byte) 14), null));
                                return;
                            }
                            return;
                        }
                        if (i4 == 4) {
                            if (view.isEnabled()) {
                                showDialog(sk.F(getParentActivity(), 0L, 0L, this.s, new yu7(this, view, i, (byte) 2), null));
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
                                    dv7Var.i = true;
                                    z7 = true;
                                } else {
                                    edit2.putBoolean("EnableAllStories", false);
                                    this.n = Boolean.FALSE;
                                    this.r = false;
                                    dv7Var.i = false;
                                    z7 = false;
                                }
                                if (view instanceof vre) {
                                    ((vre) view).setChecked(z7);
                                }
                                edit2.commit();
                                boolean z17 = this.r;
                                boolean z18 = this.h;
                                if (z17 != z18 && this.a != null && this.b != null) {
                                    this.h = !z18;
                                    x0(true);
                                }
                                getNotificationsController().f0(i2);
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
                                getNotificationsController().f0(i2);
                                if (view instanceof vre) {
                                    ((vre) view).setChecked(!z6);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i4 == 103 || i4 == 104) {
                            Object[] objArr = !rf6.a0 ? f <= ((float) (view.getMeasuredWidth() - pm.M(76.0f))) : f >= ((float) pm.M(76.0f));
                            SharedPreferences notificationsSettings3 = getNotificationsSettings();
                            int i11 = dv7Var.c;
                            if (objArr == true) {
                                String str2 = i11 == 103 ? "EnableReactionsMessages" : "EnableReactionsStories";
                                SharedPreferences.Editor edit4 = notificationsSettings3.edit();
                                edit4.putBoolean(str2, !notificationsSettings3.getBoolean(str2, true));
                                edit4.apply();
                                x0(true);
                                getNotificationsController().f0(i2);
                                return;
                            }
                            String str3 = i11 == 103 ? "EnableReactionsMessagesContacts" : "EnableReactionsStoriesContacts";
                            LinearLayout j2 = dd8.j(context, 1);
                            boolean[] zArr = {notificationsSettings3.getBoolean(str3, false)};
                            i79[] i79VarArr = new i79[2];
                            int i12 = 0;
                            while (i12 < 2) {
                                i79 i79Var2 = new i79(context, getResourceProvider());
                                i79VarArr[i12] = i79Var2;
                                i79Var2.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                                i79VarArr[i12].a(ave.v0(null, ave.a7, false), ave.v0(null, ave.y5, false));
                                i79VarArr[i12].b(rf6.M0(i12 == 0 ? 2131747381 : 2131747382, null), i12 == 0 ? !zArr[0] ? z9 : false : zArr[0]);
                                i79 i79Var3 = i79VarArr[i12];
                                int i13 = ave.c6;
                                bwe.R(i79Var3, ave.d0(ave.v0(null, i13, false), 2, -1), null, bwe.M(i13), null);
                                j2.addView(i79VarArr[i12]);
                                i79VarArr[i12].setOnClickListener(new ag((Object) zArr, i12, (Object) i79VarArr, (byte) 10));
                                i12++;
                                z9 = z9;
                            }
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                            String M04 = rf6.M0(2131747383, null);
                            bf bfVar4 = alertDialog$Builder4.a;
                            bfVar4.V = M04;
                            alertDialog$Builder4.n(j2);
                            alertDialog$Builder4.g(rf6.M0(2131752532, null), null);
                            alertDialog$Builder4.j(rf6.M0(2131745475, null), new zu((Object) this, (Object) notificationsSettings3, str3, (Object) zArr, (byte) 16));
                            showDialog(bfVar4);
                            return;
                        }
                        return;
                    }
                }
                adapter = this.a.getAdapter();
                fv7Var = this.d;
                if (adapter != fv7Var) {
                    Object E2 = fv7Var.E(i);
                    if (E2 instanceof iv7) {
                        arrayList = this.d.d;
                        iv7Var = (iv7) E2;
                        z3 = false;
                    } else {
                        boolean z19 = E2 instanceof s8d;
                        long j3 = z19 ? ((s8d) E2).id : -((iqb) E2).id;
                        if (hashMap.containsKey(Long.valueOf(j3))) {
                            iv7Var = (iv7) hashMap.get(Long.valueOf(j3));
                            z2 = false;
                        } else {
                            iv7 iv7Var7 = new iv7();
                            iv7Var7.d = j3;
                            if (z19) {
                                iv7Var7.d = ((s8d) E2).id;
                            } else {
                                iv7Var7.d = -((iqb) E2).id;
                            }
                            iv7Var = iv7Var7;
                            z2 = true;
                        }
                        arrayList = this.x;
                        z3 = z2;
                    }
                    z = z3;
                } else {
                    iv7Var = dv7Var.g;
                    if (iv7Var.f) {
                        return;
                    }
                    arrayList = this.x;
                    z = false;
                }
                iv7Var2 = iv7Var;
                ArrayList arrayList9 = arrayList;
                if (iv7Var2 != null) {
                    return;
                }
                long j4 = iv7Var2.d;
                yc2 yc2Var = new yc2(context, this.currentAccount, null, true, new av7(this, j4, vu7.o(this.currentAccount).A(j4, null, false, false), iv7Var2, z, i, arrayList9), getResourceProvider());
                yc2Var.e(j4, 0L, null);
                yc2Var.d(this, view, f, f2, false);
                return;
            }
        }
        dv7Var = null;
        boolean z92 = true;
        if (dv7Var == null) {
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
        fv7Var = this.d;
        if (adapter != fv7Var) {
        }
        iv7Var2 = iv7Var;
        ArrayList arrayList92 = arrayList;
        if (iv7Var2 != null) {
        }
    }

    public final void s0(iv7 iv7Var, View view) {
        this.simpleActionBar.y(true);
        w0(iv7Var, view, true);
    }

    public final void t0(iv7 iv7Var, View view) {
        this.simpleActionBar.y(true);
        w0(iv7Var, view, false);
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
                    iv7 iv7Var = new iv7();
                    iv7Var.d = longValue2;
                    arrayList10 = arrayList21;
                    ArrayList arrayList24 = arrayList12;
                    iv7Var.b = zo6.y("custom_", longValue2, notificationsSettings, false);
                    int intValue = ((Integer) next.getValue()).intValue();
                    iv7Var.c = intValue;
                    if (intValue != 0) {
                        Integer num = (Integer) all.get("notifyuntil_" + replace);
                        if (num != null) {
                            iv7Var.a = num.intValue();
                        }
                    }
                    if (nth.B(longValue2)) {
                        int i5 = (int) (4294967295L & longValue2);
                        TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf(i5));
                        if (c1 == null) {
                            arrayList18.add(Integer.valueOf(i5));
                            longSparseArray.put(longValue2, iv7Var);
                        } else {
                            s8d b2 = getMessagesController().b2(Long.valueOf(c1.user_id));
                            if (b2 == null) {
                                arrayList16.add(Long.valueOf(c1.user_id));
                                longSparseArray.put(c1.user_id, iv7Var);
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
                        arrayList11.add(iv7Var);
                        arrayList12 = arrayList24;
                    } else if (nth.D(longValue2)) {
                        s8d b22 = getMessagesController().b2(B2);
                        if (b22 == null) {
                            arrayList16.add(B2);
                            longSparseArray.put(longValue2, iv7Var);
                        } else if (b22.deleted) {
                            it = it2;
                            arrayList20 = arrayList22;
                            arrayList19 = arrayList9;
                            arrayList14 = arrayList8;
                            arrayList13 = arrayList7;
                            arrayList21 = arrayList10;
                            arrayList12 = arrayList24;
                        }
                        arrayList11.add(iv7Var);
                        arrayList12 = arrayList24;
                    } else {
                        long j2 = -longValue2;
                        iqb O0 = getMessagesController().O0(Long.valueOf(j2));
                        if (O0 == null) {
                            arrayList17.add(Long.valueOf(j2));
                            longSparseArray.put(longValue2, iv7Var);
                        } else if (!O0.left && !O0.kicked && O0.migrated_to == null) {
                            if (!gd2.T(O0) || O0.megagroup) {
                                arrayList12 = arrayList24;
                                arrayList12.add(iv7Var);
                            } else {
                                arrayList15.add(iv7Var);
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
                    iv7 iv7Var2 = new iv7();
                    iv7Var2.d = longValue;
                    iv7Var2.e = true;
                    iv7Var2.c = ((Boolean) next2.getValue()).booleanValue() ? 0 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (nth.D(longValue)) {
                        s8d b23 = getMessagesController().b2(B);
                        if (b23 == null) {
                            arrayList16.add(B);
                            longSparseArray.put(longValue, iv7Var2);
                        } else if (!b23.deleted) {
                        }
                        arrayList6 = arrayList25;
                        arrayList6.add(iv7Var2);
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
            Collections.sort(arrayList, Comparator$-CC.comparingDouble(new zu7((byte) 0)));
            int max = Math.max(0, arrayList.size() - 6);
            while (max < arrayList.size()) {
                long n = nth.n(((v1d) arrayList.get(max)).peer);
                if (!hashSet.contains(Long.valueOf(n))) {
                    iv7 iv7Var3 = new iv7();
                    iv7Var3.d = n;
                    iv7Var3.e = z;
                    iv7Var3.c = 0;
                    iv7Var3.f = z;
                    if (nth.D(n)) {
                        s8d b24 = getMessagesController().b2(Long.valueOf(n));
                        if (b24 == null) {
                            arrayList16.add(Long.valueOf(n));
                            longSparseArray.put(n, iv7Var3);
                        }
                        arrayList5 = arrayList26;
                        arrayList5.add(0, iv7Var3);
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
                            qe4.g(e, z2);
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
                            pm.h3(new y85(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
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
                        qe4.g(e, z2);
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
                        pm.h3(new y85(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                    try {
                        getMessagesStorage().o0(arrayList16, arrayList3, false);
                    } catch (Exception e5) {
                        e = e5;
                        arrayList2 = arrayList28;
                        z2 = true;
                        qe4.g(e, z2);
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
                        pm.h3(new y85(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
                if (arrayList17.isEmpty()) {
                    arrayList2 = arrayList28;
                } else {
                    wi7 messagesStorage = getMessagesStorage();
                    String join = TextUtils.join(",", arrayList17);
                    arrayList2 = arrayList28;
                    try {
                        messagesStorage.T(join, arrayList2);
                    } catch (Exception e6) {
                        e = e6;
                        z2 = true;
                        qe4.g(e, z2);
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
                        pm.h3(new y85(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
            } catch (Exception e7) {
                e = e7;
                arrayList2 = arrayList28;
                arrayList3 = arrayList27;
                i = 0;
                z2 = true;
                qe4.g(e, z2);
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
                pm.h3(new y85(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
            }
            size = arrayList2.size();
            for (i2 = i; i2 < size; i2++) {
                iqb iqbVar = (iqb) arrayList2.get(i2);
                if (!iqbVar.left && !iqbVar.kicked && iqbVar.migrated_to == null) {
                    iv7 iv7Var4 = (iv7) longSparseArray.get(-iqbVar.id);
                    longSparseArray.remove(-iqbVar.id);
                    if (iv7Var4 != null) {
                        if (!gd2.T(iqbVar) || iqbVar.megagroup) {
                            arrayList12.add(iv7Var4);
                        } else {
                            arrayList15.add(iv7Var4);
                        }
                    }
                }
            }
            size2 = arrayList3.size();
            for (i3 = i; i3 < size2; i3++) {
                s8d s8dVar = (s8d) arrayList3.get(i3);
                if (!s8dVar.deleted) {
                    longSparseArray.remove(s8dVar.id);
                }
            }
            size3 = arrayList4.size();
            for (i4 = i; i4 < size3; i4++) {
                longSparseArray.remove(nth.E(((TLRPC.EncryptedChat) arrayList4.get(i4)).id));
            }
            size4 = longSparseArray.size();
            while (i < size4) {
                if (nth.y(longSparseArray.keyAt(i))) {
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
        pm.h3(new y85(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        ArrayList arrayList;
        if (this.s == 3) {
            cw6.e0(this.currentAccount).Q0(true);
            arrayList = new ArrayList(cw6.e0(this.currentAccount).m1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new dr7(this, arrayList, (byte) 11));
    }

    public final void w0(iv7 iv7Var, View view, boolean z) {
        String r = vu7.r(iv7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean q0 = q0(this.currentAccount, iv7Var.d);
        iv7Var.c = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0;
        if (iv7Var.f) {
            iv7Var.f = false;
            edit.putBoolean(c50.i("stories_", r), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(iv7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, iv7Var);
        } else if (q0) {
            edit.putBoolean(c50.i("stories_", r), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? bool == null || !bool.booleanValue() : bool != null && bool.booleanValue()) {
                m0(iv7Var, view);
                return;
            }
            edit.putBoolean(c50.i("stories_", r), !z).commit();
        }
        if (view instanceof whf) {
            whf whfVar = (whf) view;
            whfVar.f(iv7Var, null, whfVar.W);
        }
        getNotificationsController().g0(iv7Var.d, 0L, false);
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
            String M0 = rf6.M0(2131747376, null);
            dv7 dv7Var = new dv7(0, true);
            dv7Var.e = M0;
            arrayList4.add(dv7Var);
            if (i == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(dv7.b(101, rf6.M0(2131747371, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    arrayList4.add(dv7.b(ws7.m1, rf6.M0(2131747373, null), this.r && ((bool = this.n) == null || !bool.booleanValue())));
                }
                arrayList4.add(dv7.d(-1, rf6.M0(2131744136, null)));
            } else if (i == 4 || i == 5) {
                this.messagesRow = arrayList4.size();
                String M02 = rf6.M0(2131747372, null);
                String M03 = rf6.M0(!notificationsSettings.getBoolean("EnableReactionsMessages", true) ? 2131747378 : notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false) ? 2131747380 : 2131747379, null);
                boolean z2 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                dv7 dv7Var2 = new dv7(6, true);
                dv7Var2.c = ws7.n1;
                dv7Var2.d = R.drawable.msg_markunread;
                dv7Var2.e = M02;
                dv7Var2.f = M03;
                dv7Var2.i = z2;
                arrayList4.add(dv7Var2);
                this.storiesRow = arrayList4.size();
                String M04 = rf6.M0(2131747369, null);
                String M05 = rf6.M0(!notificationsSettings.getBoolean("EnableReactionsStories", true) ? 2131747378 : notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false) ? 2131747380 : 2131747379, null);
                boolean z3 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                dv7 dv7Var3 = new dv7(6, true);
                dv7Var3.c = ws7.o1;
                dv7Var3.d = R.drawable.msg_stories_saved;
                dv7Var3.e = M04;
                dv7Var3.f = M05;
                dv7Var3.i = z3;
                arrayList4.add(dv7Var3);
                arrayList4.add(dv7.d(-1, null));
            } else {
                int i2 = i == 1 ? 2131747370 : i == 0 ? 2131747374 : 2131747375;
                this.showRow = arrayList4.size();
                arrayList4.add(dv7.b(100, rf6.M0(i2, null), getNotificationsController().y(i)));
                arrayList4.add(dv7.d(-1, null));
            }
            String M06 = rf6.M0(2131745512, null);
            dv7 dv7Var4 = new dv7(0, true);
            dv7Var4.e = M06;
            arrayList4.add(dv7Var4);
            arrayList4.size();
            if (i == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(dv7.b(0, rf6.M0(2131747465, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
            } else if (i == 4 || i == 5) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(dv7.b(0, rf6.M0(2131747465, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            } else {
                boolean z4 = i != 0 ? i != 1 ? i != 2 ? false : notificationsSettings.getBoolean("EnablePreviewChannel", true) : notificationsSettings.getBoolean("EnablePreviewAll", true) : notificationsSettings.getBoolean("EnablePreviewGroup", true);
                this.previewRow = arrayList4.size();
                arrayList4.add(dv7.b(0, rf6.M0(2131748143, null), z4));
            }
            this.soundRow = arrayList4.size();
            String M07 = rf6.M0(2131744775, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M08 = rf6.M0(2131744772, "SoundDefault");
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
                string = c == null ? rf6.M0(2131751602, "CustomSound") : ov7.n0(c, le4.D(c));
            } else if (string.equals("NoSound")) {
                string = rf6.M0(2131747687, "NoSound");
            } else if (string.equals("Default")) {
                string = rf6.M0(2131744772, "SoundDefault");
            }
            arrayList4.add(dv7.c(3, M07, string));
            if (this.K) {
                this.lightColorRow = arrayList4.size();
                String M09 = rf6.M0(2131748625, "LedColor");
                int n0 = n0();
                dv7 dv7Var5 = new dv7(3, true);
                dv7Var5.e = M09;
                dv7Var5.h = n0;
                arrayList4.add(dv7Var5);
                int i3 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? notificationsSettings.getInt("vibrate_react", 0) : 0 : notificationsSettings.getInt("vibrate_stories", 0) : notificationsSettings.getInt("vibrate_channel", 0) : notificationsSettings.getInt("vibrate_messages", 0) : notificationsSettings.getInt("vibrate_group", 0);
                this.vibrateRow = arrayList4.size();
                String M010 = rf6.M0(2131743027, "Vibrate");
                int[] iArr = this.H;
                arrayList4.add(dv7.c(1, M010, rf6.M0(iArr[Utilities.j(i3, iArr.length - 1, 0)], null)));
                if (i == 1 || i == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(dv7.c(2, rf6.M0(2131746629, "PopupNotification"), o0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(dv7.c(4, rf6.M0(2131747438, "NotificationsImportance"), p0()));
                String M011 = rf6.M0(2131747377, null);
                dv7 dv7Var6 = new dv7(8, true);
                dv7Var6.e = M011;
                dv7Var6.d = 0;
                arrayList4.add(dv7Var6);
            } else {
                String M012 = rf6.M0(2131747368, null);
                dv7 dv7Var7 = new dv7(8, true);
                dv7Var7.e = M012;
                dv7Var7.d = 1;
                arrayList4.add(dv7Var7);
            }
            arrayList4.size();
            arrayList4.add(dv7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i != 4 && i != 5) {
            if (i != -1) {
                this.addExceptionRow = arrayList4.size();
                String M013 = rf6.M0(2131747455, "NotificationsAddAnException");
                dv7 dv7Var8 = new dv7(7, true);
                dv7Var8.c = 6;
                dv7Var8.d = R.drawable.msg_contact_add;
                dv7Var8.e = M013;
                arrayList4.add(dv7Var8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i4 = 0; i4 < this.w.size(); i4++) {
                    iv7 iv7Var = (iv7) this.w.get(i4);
                    dv7 dv7Var9 = new dv7(2, true);
                    dv7Var9.g = iv7Var;
                    arrayList4.add(dv7Var9);
                }
            }
            if (this.x != null) {
                for (int i5 = 0; i5 < this.x.size(); i5++) {
                    iv7 iv7Var2 = (iv7) this.x.get(i5);
                    dv7 dv7Var10 = new dv7(2, true);
                    dv7Var10.g = iv7Var2;
                    arrayList4.add(dv7Var10);
                }
            }
            arrayList4.size();
            if (i != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(dv7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M014 = rf6.M0(2131747447, "NotificationsDeleteAllException");
                dv7 dv7Var11 = new dv7(7, true);
                dv7Var11.c = 7;
                dv7Var11.d = 0;
                dv7Var11.e = M014;
                arrayList4.add(dv7Var11);
            }
        }
        f81 f81Var = this.b;
        if (f81Var != null) {
            if (z) {
                f81Var.E(arrayList, arrayList4);
            } else {
                f81Var.f();
            }
        }
    }

    public final void y0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.a != null) {
                int v0 = ave.v0(null, ave.s6, false);
                int v02 = ave.v0(null, ave.Rl, false);
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        rb9 rb9Var = this.a;
                        hiddenChildCount = i == 1 ? rb9Var.getHiddenChildCount() : i == 2 ? rb9Var.getCachedChildCount() : rb9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.a.getChildAt(i2);
                        } else {
                            rb9 rb9Var2 = this.a;
                            Z = i == 1 ? rb9Var2.Z(i2) : i == 2 ? rb9Var2.S(i2) : rb9Var2.R(i2);
                        }
                        if (Z instanceof whf) {
                            whf whfVar = (whf) Z;
                            whfVar.e0 = true;
                            whfVar.U = v0;
                            whfVar.V = v02;
                            if (i != 0) {
                                ((whf) Z).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
