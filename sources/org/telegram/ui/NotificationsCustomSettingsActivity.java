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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements ap7 {
    public final int[] E;
    public final int[] F;
    public final int[] G;
    public boolean H;
    public final ArrayList I;
    public final ArrayList J;
    public l99 a;
    public int addExceptionRow;
    public y61 b;
    public k34 c;
    public nr7 d;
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
                qr7 qr7Var = (qr7) this.x.get(i2);
                this.y.put(Long.valueOf(qr7Var.d), qr7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                qr7 qr7Var2 = (qr7) this.w.get(i3);
                this.y.put(Long.valueOf(qr7Var2.d), qr7Var2);
            }
        }
        if (z) {
            m0();
        }
    }

    public static boolean b0(int i, long j) {
        SharedPreferences sharedPreferences = ce7.s1(i).X3;
        StringBuilder sb = new StringBuilder("stories_");
        sb.append(j);
        return sharedPreferences.contains(sb.toString()) ? uv6.v("stories_", j, sharedPreferences, true) : sharedPreferences.contains("EnableAllStories") ? sharedPreferences.getBoolean("EnableAllStories", true) : h0(i, j);
    }

    public static boolean h0(int i, long j) {
        ArrayList arrayList = new ArrayList(ot6.d0(i).j1);
        Collections.sort(arrayList, Comparator$-CC.comparingDouble(new hr7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (fg3.n(((TLRPC.TL_topPeer) arrayList.get(i3)).peer) == j) {
                i2 = i3;
            }
        }
        return i2 >= 0 && i2 >= arrayList.size() + (-5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.I6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.f7));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.m6));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0() {
        boolean v;
        lr7 lr7Var;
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
                v89 v89Var = (v89) this.a.U(childAt);
                this.a.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0) {
                    ArrayList arrayList3 = this.J;
                    if (S < arrayList3.size()) {
                        lr7Var = (lr7) arrayList3.get(S);
                        boolean z = (lr7Var == null && ((i2 = lr7Var.c) == 102 || i2 == 101 || i2 == 100)) ? true : v;
                        i = v89Var.f;
                        View view = v89Var.a;
                        if (i != 0) {
                            ((kg5) view).a(arrayList2, z);
                        } else if (i == 1) {
                            ((lnb) view).e(arrayList2, z);
                        } else if (i == 3) {
                            ((nnb) view).a(arrayList2, z);
                        } else if (i == 5) {
                            ((gpb) view).a(arrayList2, z);
                        }
                    }
                }
                lr7Var = null;
                if (lr7Var == null) {
                }
                i = v89Var.f;
                View view2 = v89Var.a;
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
            this.e.addListener(new yd5((Object) this, (byte) 19));
            this.e.setDuration(150L);
            this.e.start();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        vna vnaVar = this.simpleActionBar;
        if (this.s == -1) {
            vnaVar.setTitle(sc6.M0(2131747631, "NotificationsExceptions"));
        } else {
            vnaVar.setTitle(sc6.M0(2131747643, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ym5(this, (byte) 13));
        ArrayList arrayList = this.x;
        if (arrayList != null && !arrayList.isEmpty()) {
            doa a = this.simpleActionBar.v().a(0, R.drawable.outline_header_search);
            a.N();
            a.C0 = new q10(this, (byte) 17);
            a.setSearchFieldHint(sc6.M0(2131745556, "Search"));
        }
        this.d = new nr7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        k34 k34Var = new k34(context, null);
        this.c = k34Var;
        k34Var.setTextSize(18);
        this.c.setText(sc6.M0(2131747934, "NoExceptions"));
        this.c.c();
        l99 l99Var = new l99(context, null);
        this.a = l99Var;
        l99Var.u1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new a66(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, que.c(-1.0f, -1));
        frameLayout.addView(this.c, que.c(-1.0f, -1));
        l99 l99Var2 = this.a;
        y61 y61Var = new y61(this, context, b);
        this.b = y61Var;
        l99Var2.setAdapter(y61Var);
        this.a.setOnItemClickListener(new wn6(this, context));
        jr7 jr7Var = new jr7(this);
        jr7Var.c = (short) 150;
        jr7Var.e = (short) 350;
        jr7Var.f = (short) 0;
        jr7Var.g = (short) 0;
        jr7Var.d = (short) 0;
        jr7Var.C = false;
        jr7Var.i = new OvershootInterpolator(1.1f);
        jr7Var.o = t43.h;
        jr7Var.m = false;
        this.a.setItemAnimator(jr7Var);
        this.a.setOnScrollListener(new cp2(this, (byte) 29));
        return this.fragmentView;
    }

    public final void d0(qr7 qr7Var, View view) {
        String p = dr7.p(qr7Var.d, 0L, false);
        getNotificationsSettings().edit().remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(qr7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(qr7Var);
        }
        if (h0(this.currentAccount, qr7Var.d)) {
            qr7Var.f = true;
            qr7Var.c = 0;
            this.w.add(qr7Var);
        }
        if (view instanceof mdc) {
            mdc mdcVar = (mdc) view;
            mdcVar.f(qr7Var, null, mdcVar.T);
        }
        getNotificationsController().c0(qr7Var.d, 0L, false);
        o0(true);
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ep7.f0) {
            if (i == ep7.S0) {
                m0();
            }
        } else {
            y61 y61Var = this.b;
            if (y61Var != null) {
                y61Var.f();
            }
        }
    }

    public final int e0() {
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
            if (nnb.f[i3] == i) {
                return nnb.e[i3];
            }
        }
        return i;
    }

    public final String f0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? 0 : getNotificationsSettings().getInt("popupChannel", 0) : getNotificationsSettings().getInt("popupAll", 0) : getNotificationsSettings().getInt("popupGroup", 0);
        int[] iArr = this.F;
        return sc6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
    }

    public final String g0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? getNotificationsSettings().getInt("priority_react", 1) : 1 : getNotificationsSettings().getInt("priority_stories", 1) : getNotificationsSettings().getInt("priority_channel", 1) : getNotificationsSettings().getInt("priority_messages", 1) : getNotificationsSettings().getInt("priority_group", 1);
        int[] iArr = this.G;
        return sc6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ka2 ka2Var = new ka2(this, (byte) 5);
        arrayList.add(new prb(this.a, 16, new Class[]{kg5.class, lnb.class, nnb.class, gpb.class, mdc.class, pq7.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        int i = pqb.M6;
        arrayList.add(new prb(this.a, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i));
        int i2 = pqb.N6;
        arrayList.add(new prb(this.a, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.a, 0, new Class[]{mdc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ka2Var, pqb.n6));
        arrayList.add(new prb(this.a, 0, new Class[]{pq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.a, 0, new Class[]{pq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.a, 262144, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.u6));
        arrayList.add(new prb(this.a, 262144, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.p7));
        arrayList.add(new prb(this.a, 262144, new Class[]{hnb.class}, new String[]{"imageView"}, (Drawable[]) null, (orb) null, pqb.v6));
        return arrayList;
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
    public final void i0(Context context, View view, int i, float f, float f2) {
        lr7 lr7Var;
        int i2;
        r99 adapter;
        nr7 nr7Var;
        qr7 qr7Var;
        ArrayList arrayList;
        boolean z;
        qr7 qr7Var2;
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
        qr7 qr7Var3;
        boolean z8;
        qr7 qr7Var4;
        if (getParentActivity() == null) {
            return;
        }
        if (this.a.getAdapter() == this.b && i >= 0) {
            ArrayList arrayList4 = this.J;
            if (i < arrayList4.size()) {
                lr7Var = (lr7) arrayList4.get(i);
                boolean z9 = true;
                if (lr7Var == null && lr7Var.a == 8) {
                    this.H = !this.H;
                    o0(true);
                    return;
                }
                byte b = 3;
                i2 = this.s;
                if (i2 != 3 && lr7Var != null && (qr7Var4 = lr7Var.g) != null) {
                    gv5 K = gv5.K(this, view);
                    K.i = (byte) 3;
                    K.m(R.drawable.msg_mute, new er7(this, qr7Var4, view, i, (byte) 5), sc6.M0(2131747583, null), qr7Var4.c <= 0 || qr7Var4.f, false);
                    K.m(R.drawable.msg_unmute, new er7(this, qr7Var4, view, i, (byte) 0), sc6.M0(2131747580, null), qr7Var4.c > 0 || qr7Var4.f, false);
                    K.m(R.drawable.msg_delete, new er7(this, qr7Var4, view, i, (byte) 1), sc6.M0(2131751499, "DeleteException"), !qr7Var4.f, true);
                    K.Z(this.a.Y0(view, false));
                    K.c0();
                    return;
                }
                HashMap hashMap = this.y;
                if (i2 == 3) {
                    r99 adapter2 = this.a.getAdapter();
                    nr7 nr7Var2 = this.d;
                    if (adapter2 == nr7Var2) {
                        Object E = nr7Var2.E(i);
                        if (E instanceof qr7) {
                            qr7Var3 = (qr7) E;
                        } else {
                            boolean z10 = E instanceof TLRPC.User;
                            long j = z10 ? ((TLRPC.User) E).id : -((TLRPC.Chat) E).id;
                            if (!hashMap.containsKey(Long.valueOf(j))) {
                                qr7 qr7Var5 = new qr7();
                                qr7Var5.e = true;
                                qr7Var5.d = j;
                                if (z10) {
                                    qr7Var5.d = ((TLRPC.User) E).id;
                                } else {
                                    qr7Var5.d = -((TLRPC.Chat) E).id;
                                }
                                qr7Var3 = qr7Var5;
                                z8 = true;
                                if (qr7Var3 == null) {
                                    gv5 K2 = gv5.K(this, view);
                                    K2.i = (byte) 3;
                                    qr7 qr7Var6 = qr7Var3;
                                    K2.m(R.drawable.msg_mute, new er7(this, qr7Var6, view, z8, (byte) 2), sc6.M0(2131747583, null), qr7Var3.c <= 0 || qr7Var3.f, false);
                                    K2.m(R.drawable.msg_unmute, new er7(this, qr7Var6, view, z8, (byte) 3), sc6.M0(2131747580, null), qr7Var6.c > 0 || qr7Var6.f, false);
                                    K2.m(R.drawable.msg_delete, new er7(this, qr7Var6, view, i, (byte) 4), sc6.M0(2131751499, "DeleteException"), (z8 || qr7Var6.f) ? false : true, true);
                                    K2.Z(this.a.Y0(view, false));
                                    K2.c0();
                                    return;
                                }
                                return;
                            }
                            qr7Var3 = (qr7) hashMap.get(Long.valueOf(j));
                        }
                        z8 = false;
                        if (qr7Var3 == null) {
                        }
                    }
                }
                if (this.a.getAdapter() != this.d) {
                    if (lr7Var == null) {
                        return;
                    }
                    if (lr7Var.g == null) {
                        int i4 = lr7Var.c;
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
                            dk3Var.E2 = new fr7(this);
                            presentFragment(dk3Var);
                            return;
                        }
                        if (i4 == 7) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                            String M0 = sc6.M0(2131747632, "NotificationsDeleteAllExceptionTitle");
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M0;
                            hdVar.U = sc6.M0(2131747633, "NotificationsDeleteAllExceptionAlert");
                            alertDialog$Builder.j(sc6.M0(2131751555, "Delete"), new fr7(this));
                            alertDialog$Builder.g(sc6.M0(2131752562, "Cancel"), null);
                            showDialog(hdVar);
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                nrb.X(textView, pqb.q7, null);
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
                                o0(true);
                                boolean z14 = this.h;
                                if (z14 != (this.n == null) && this.a != null && this.b != null) {
                                    this.h = !z14;
                                    o0(true);
                                }
                                c0();
                                return;
                            }
                            if (!v) {
                                getNotificationsController().U(i2, 0);
                                o0(true);
                                return;
                            }
                            ArrayList arrayList5 = this.x;
                            ArrayList arrayList6 = this.w;
                            final int i6 = this.currentAccount;
                            final bf1 bf1Var = new bf1(this, b);
                            Pattern pattern = ij.a;
                            if (getParentActivity() != null) {
                                boolean x = dr7.n(i6).x(0L, null, false, false);
                                String[] strArr = {sc6.M0(2131747576, null), sc6.a0("MuteFor", null, 2131748058, sc6.G(1, "Hours", new Object[0])), sc6.a0("MuteFor", null, 2131748058, sc6.G(2, "Days", new Object[0])), null, sc6.M0(2131747577, null)};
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
                                            nrb.X(textView2, pqb.q7, null);
                                            arrayList2 = arrayList5;
                                            nrb.x(textView2, drawable2, pqb.p7, null, PorterDuff.Mode.MULTIPLY);
                                        } else {
                                            arrayList2 = arrayList5;
                                            z4 = z11;
                                            drawable = null;
                                            nrb.X(textView2, pqb.j5, null);
                                            nrb.x(textView2, drawable2, pqb.J5, null, PorterDuff.Mode.MULTIPLY);
                                        }
                                        km8.w(textView2, 1, 16.0f, 1, 1);
                                        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable2, drawable, drawable, drawable);
                                        textView2.setTag(Integer.valueOf(i7));
                                        textView2.setBackgroundDrawable(pqb.L0(z4));
                                        int M = gl.M(24.0f);
                                        int M2 = gl.M(24.0f);
                                        int i8 = z4 ? 1 : 0;
                                        textView2.setPadding(M, i8, M2, i8);
                                        textView2.setSingleLine(true);
                                        textView2.setGravity(19);
                                        textView2.setCompoundDrawablePadding(gl.M(26.0f));
                                        textView2.setText(strArr[i7]);
                                        linearLayout.addView(textView2, que.r(-1, 48, 51));
                                        final ArrayList arrayList7 = arrayList6;
                                        final boolean z16 = x;
                                        arrayList3 = arrayList2;
                                        View.OnClickListener onClickListener = new View.OnClickListener(i6, z16, i5, this, arrayList3, arrayList7, bf1Var, alertDialog$Builder2) { // from class: jf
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
                                                    dr7.n(i10).U(i11, 0);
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
                                                        dr7.n(i10).H(0L, i9, 0L);
                                                        dr7.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                    }
                                                    i9 = currentTime;
                                                    dr7.n(i10).H(0L, i9, 0L);
                                                    dr7.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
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
                                String M02 = sc6.M0(2131747643, null);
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
                                    presentFragment(new vr7(bundle2, getResourceProvider()));
                                    return;
                                } catch (Exception e) {
                                    yc4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        }
                        if (lr7Var.a == 3) {
                            if (view.isEnabled()) {
                                showDialog(ij.t(getParentActivity(), 0L, 0L, this.s, new gr7(this, view, i, (byte) 0), null));
                                return;
                            }
                            return;
                        }
                        float f3 = 4.0f;
                        if (i4 == 2) {
                            if (view.isEnabled()) {
                                Activity parentActivity = getParentActivity();
                                gr7 gr7Var = new gr7(this, view, i, (byte) 1);
                                Pattern pattern2 = ij.a;
                                SharedPreferences sharedPreferences = ce7.s1(pdc.t0).X3;
                                int[] iArr2 = new int[1];
                                if (i2 == 1) {
                                    iArr2[0] = sharedPreferences.getInt("popupAll", 0);
                                } else if (i2 == 0) {
                                    iArr2[0] = sharedPreferences.getInt("popupGroup", 0);
                                } else {
                                    iArr2[0] = sharedPreferences.getInt("popupChannel", 0);
                                }
                                String[] strArr2 = {sc6.M0(2131747900, null), sc6.M0(2131747537, null), sc6.M0(2131747538, null), sc6.M0(2131754251, null)};
                                LinearLayout m = ks2.m(parentActivity, 1);
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(parentActivity);
                                int i9 = 0;
                                for (int i10 = 4; i9 < i10; i10 = 4) {
                                    r49 r49Var = new r49(parentActivity, null);
                                    r49Var.setTag(Integer.valueOf(i9));
                                    float f4 = f3;
                                    r49Var.setPadding(gl.M(f3), 0, gl.M(f4), 0);
                                    ij.a(r49Var, pqb.g7, pqb.E5, null);
                                    r49Var.b(strArr2[i9], iArr2[0] == i9);
                                    m.addView(r49Var);
                                    r49Var.setOnClickListener(new hf((Object) iArr2, i2, (Object) alertDialog$Builder3, (Object) gr7Var, (byte) 0));
                                    i9++;
                                    f3 = f4;
                                }
                                String M03 = sc6.M0(2131746817, null);
                                hd hdVar3 = alertDialog$Builder3.a;
                                hdVar3.S = M03;
                                alertDialog$Builder3.n(m);
                                alertDialog$Builder3.j(sc6.M0(2131752562, null), null);
                                showDialog(hdVar3);
                                return;
                            }
                            return;
                        }
                        if (i4 == 1) {
                            if (view.isEnabled()) {
                                String str = i2 == 1 ? "vibrate_messages" : i2 == 0 ? "vibrate_group" : i2 == 3 ? "vibrate_stories" : (i2 == 4 || i2 == 5) ? "vibrate_react" : "vibrate_channel";
                                showDialog(ij.V(getParentActivity(), 0L, 0L, str, new a56((Object) this, (Object) view, (Object) str, i, (byte) 13), null));
                                return;
                            }
                            return;
                        }
                        if (i4 == 4) {
                            if (view.isEnabled()) {
                                showDialog(ij.F(getParentActivity(), 0L, 0L, this.s, new gr7(this, view, i, (byte) 2), null));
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
                                    lr7Var.i = true;
                                    z7 = true;
                                } else {
                                    edit2.putBoolean("EnableAllStories", false);
                                    this.n = Boolean.FALSE;
                                    this.r = false;
                                    lr7Var.i = false;
                                    z7 = false;
                                }
                                if (view instanceof lnb) {
                                    ((lnb) view).setChecked(z7);
                                }
                                edit2.commit();
                                boolean z17 = this.r;
                                boolean z18 = this.h;
                                if (z17 != z18 && this.a != null && this.b != null) {
                                    this.h = !z18;
                                    o0(true);
                                }
                                getNotificationsController().b0(i2);
                                c0();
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
                                if (view instanceof lnb) {
                                    ((lnb) view).setChecked(!z6);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i4 == 103 || i4 == 104) {
                            Object[] objArr = !sc6.a0 ? f <= ((float) (view.getMeasuredWidth() - gl.M(76.0f))) : f >= ((float) gl.M(76.0f));
                            SharedPreferences notificationsSettings3 = getNotificationsSettings();
                            int i11 = lr7Var.c;
                            if (objArr == true) {
                                String str2 = i11 == 103 ? "EnableReactionsMessages" : "EnableReactionsStories";
                                SharedPreferences.Editor edit4 = notificationsSettings3.edit();
                                edit4.putBoolean(str2, !notificationsSettings3.getBoolean(str2, true));
                                edit4.apply();
                                o0(true);
                                getNotificationsController().b0(i2);
                                return;
                            }
                            String str3 = i11 == 103 ? "EnableReactionsMessagesContacts" : "EnableReactionsStoriesContacts";
                            LinearLayout j2 = ck9.j(context, 1);
                            boolean[] zArr = {notificationsSettings3.getBoolean(str3, false)};
                            r49[] r49VarArr = new r49[2];
                            int i12 = 0;
                            while (i12 < 2) {
                                r49 r49Var2 = new r49(context, getResourceProvider());
                                r49VarArr[i12] = r49Var2;
                                r49Var2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                                r49VarArr[i12].a(pqb.w0(null, pqb.g7, false), pqb.w0(null, pqb.E5, false));
                                r49VarArr[i12].b(sc6.M0(i12 == 0 ? 2131747568 : 2131747569, null), i12 == 0 ? !zArr[0] ? z9 : false : zArr[0]);
                                r49 r49Var3 = r49VarArr[i12];
                                int i13 = pqb.i6;
                                nrb.R(r49Var3, pqb.f0(pqb.w0(null, i13, false), 2, -1), null, nrb.M(i13), null);
                                j2.addView(r49VarArr[i12]);
                                r49VarArr[i12].setOnClickListener(new zd((Object) zArr, i12, (Object) r49VarArr, (byte) 10));
                                i12++;
                                z9 = z9;
                            }
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                            String M04 = sc6.M0(2131747570, null);
                            hd hdVar4 = alertDialog$Builder4.a;
                            hdVar4.S = M04;
                            alertDialog$Builder4.n(j2);
                            alertDialog$Builder4.g(sc6.M0(2131752562, null), null);
                            alertDialog$Builder4.j(sc6.M0(2131745666, null), new ot((Object) this, (Object) notificationsSettings3, (Object) zArr, str3, (byte) 16));
                            showDialog(hdVar4);
                            return;
                        }
                        return;
                    }
                }
                adapter = this.a.getAdapter();
                nr7Var = this.d;
                if (adapter != nr7Var) {
                    Object E2 = nr7Var.E(i);
                    if (E2 instanceof qr7) {
                        arrayList = this.d.d;
                        qr7Var = (qr7) E2;
                        z3 = false;
                    } else {
                        boolean z19 = E2 instanceof TLRPC.User;
                        long j3 = z19 ? ((TLRPC.User) E2).id : -((TLRPC.Chat) E2).id;
                        if (hashMap.containsKey(Long.valueOf(j3))) {
                            qr7Var = (qr7) hashMap.get(Long.valueOf(j3));
                            z2 = false;
                        } else {
                            qr7 qr7Var7 = new qr7();
                            qr7Var7.d = j3;
                            if (z19) {
                                qr7Var7.d = ((TLRPC.User) E2).id;
                            } else {
                                qr7Var7.d = -((TLRPC.Chat) E2).id;
                            }
                            qr7Var = qr7Var7;
                            z2 = true;
                        }
                        arrayList = this.x;
                        z3 = z2;
                    }
                    z = z3;
                } else {
                    qr7Var = lr7Var.g;
                    if (qr7Var.f) {
                        return;
                    }
                    arrayList = this.x;
                    z = false;
                }
                qr7Var2 = qr7Var;
                ArrayList arrayList9 = arrayList;
                if (qr7Var2 != null) {
                    return;
                }
                long j4 = qr7Var2.d;
                wc2 wc2Var = new wc2(context, this.currentAccount, null, true, new ir7(this, j4, dr7.n(this.currentAccount).x(j4, null, false, false), qr7Var2, z, i, arrayList9), getResourceProvider());
                wc2Var.e(j4, 0L, null);
                wc2Var.d(this, view, f, f2, false);
                return;
            }
        }
        lr7Var = null;
        boolean z92 = true;
        if (lr7Var == null) {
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
        nr7Var = this.d;
        if (adapter != nr7Var) {
        }
        qr7Var2 = qr7Var;
        ArrayList arrayList92 = arrayList;
        if (qr7Var2 != null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(qr7 qr7Var, View view) {
        this.simpleActionBar.o(true);
        n0(qr7Var, view, true);
    }

    public final void k0(qr7 qr7Var, View view) {
        this.simpleActionBar.o(true);
        n0(qr7Var, view, false);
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
    public final void l0(ArrayList arrayList) {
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
                    qr7 qr7Var = new qr7();
                    qr7Var.d = longValue2;
                    arrayList10 = arrayList21;
                    ArrayList arrayList24 = arrayList12;
                    qr7Var.b = uv6.v("custom_", longValue2, notificationsSettings, false);
                    int intValue = ((Integer) next.getValue()).intValue();
                    qr7Var.c = intValue;
                    if (intValue != 0) {
                        Integer num = (Integer) all.get("notifyuntil_" + replace);
                        if (num != null) {
                            qr7Var.a = num.intValue();
                        }
                    }
                    if (fg3.B(longValue2)) {
                        int i5 = (int) (4294967295L & longValue2);
                        TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf(i5));
                        if (a1 == null) {
                            arrayList18.add(Integer.valueOf(i5));
                            longSparseArray.put(longValue2, qr7Var);
                        } else {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(a1.user_id));
                            if (X1 == null) {
                                arrayList16.add(Long.valueOf(a1.user_id));
                                longSparseArray.put(a1.user_id, qr7Var);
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
                        arrayList11.add(qr7Var);
                        arrayList12 = arrayList24;
                    } else if (fg3.D(longValue2)) {
                        TLRPC.User X12 = getMessagesController().X1(A2);
                        if (X12 == null) {
                            arrayList16.add(A2);
                            longSparseArray.put(longValue2, qr7Var);
                        } else if (X12.deleted) {
                            it = it2;
                            arrayList20 = arrayList22;
                            arrayList19 = arrayList9;
                            arrayList14 = arrayList8;
                            arrayList13 = arrayList7;
                            arrayList21 = arrayList10;
                            arrayList12 = arrayList24;
                        }
                        arrayList11.add(qr7Var);
                        arrayList12 = arrayList24;
                    } else {
                        long j2 = -longValue2;
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
                        if (M0 == null) {
                            arrayList17.add(Long.valueOf(j2));
                            longSparseArray.put(longValue2, qr7Var);
                        } else if (!M0.left && !M0.kicked && M0.migrated_to == null) {
                            if (!fd2.T(M0) || M0.megagroup) {
                                arrayList12 = arrayList24;
                                arrayList12.add(qr7Var);
                            } else {
                                arrayList15.add(qr7Var);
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
                    qr7 qr7Var2 = new qr7();
                    qr7Var2.d = longValue;
                    qr7Var2.e = true;
                    qr7Var2.c = ((Boolean) next2.getValue()).booleanValue() ? 0 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (fg3.D(longValue)) {
                        TLRPC.User X13 = getMessagesController().X1(A);
                        if (X13 == null) {
                            arrayList16.add(A);
                            longSparseArray.put(longValue, qr7Var2);
                        } else if (!X13.deleted) {
                        }
                        arrayList6 = arrayList25;
                        arrayList6.add(qr7Var2);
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
            Collections.sort(arrayList, Comparator$-CC.comparingDouble(new hr7((byte) 0)));
            int max = Math.max(0, arrayList.size() - 6);
            while (max < arrayList.size()) {
                long n = fg3.n(((TLRPC.TL_topPeer) arrayList.get(max)).peer);
                if (!hashSet.contains(Long.valueOf(n))) {
                    qr7 qr7Var3 = new qr7();
                    qr7Var3.d = n;
                    qr7Var3.e = z;
                    qr7Var3.c = 0;
                    qr7Var3.f = z;
                    if (fg3.D(n)) {
                        TLRPC.User X14 = getMessagesController().X1(Long.valueOf(n));
                        if (X14 == null) {
                            arrayList16.add(Long.valueOf(n));
                            longSparseArray.put(n, qr7Var3);
                        }
                        arrayList5 = arrayList26;
                        arrayList5.add(0, qr7Var3);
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
                            yc4.g(e, z2);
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
                            gl.d3(new u45(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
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
                        yc4.g(e, z2);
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
                        gl.d3(new u45(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                    try {
                        getMessagesStorage().m0(arrayList16, arrayList3, false);
                    } catch (Exception e5) {
                        e = e5;
                        arrayList2 = arrayList28;
                        z2 = true;
                        yc4.g(e, z2);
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
                        gl.d3(new u45(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
                if (arrayList17.isEmpty()) {
                    arrayList2 = arrayList28;
                } else {
                    rg7 messagesStorage = getMessagesStorage();
                    String join = TextUtils.join(",", arrayList17);
                    arrayList2 = arrayList28;
                    try {
                        messagesStorage.R(join, arrayList2);
                    } catch (Exception e6) {
                        e = e6;
                        z2 = true;
                        yc4.g(e, z2);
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
                        gl.d3(new u45(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
            } catch (Exception e7) {
                e = e7;
                arrayList2 = arrayList28;
                arrayList3 = arrayList27;
                i = 0;
                z2 = true;
                yc4.g(e, z2);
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
                gl.d3(new u45(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
            }
            size = arrayList2.size();
            for (i2 = i; i2 < size; i2++) {
                TLRPC.Chat chat = (TLRPC.Chat) arrayList2.get(i2);
                if (!chat.left && !chat.kicked && chat.migrated_to == null) {
                    qr7 qr7Var4 = (qr7) longSparseArray.get(-chat.id);
                    longSparseArray.remove(-chat.id);
                    if (qr7Var4 != null) {
                        if (!fd2.T(chat) || chat.megagroup) {
                            arrayList12.add(qr7Var4);
                        } else {
                            arrayList15.add(qr7Var4);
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
                longSparseArray.remove(fg3.E(((TLRPC.EncryptedChat) arrayList4.get(i4)).id));
            }
            size4 = longSparseArray.size();
            while (i < size4) {
                if (fg3.y(longSparseArray.keyAt(i))) {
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
        gl.d3(new u45(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
    }

    public final void m0() {
        ArrayList arrayList;
        if (this.s == 3) {
            ot6.d0(this.currentAccount).P0(true);
            arrayList = new ArrayList(ot6.d0(this.currentAccount).j1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.c(new an7(this, arrayList, (byte) 13));
    }

    public final void n0(qr7 qr7Var, View view, boolean z) {
        String p = dr7.p(qr7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean h0 = h0(this.currentAccount, qr7Var.d);
        qr7Var.c = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0;
        if (qr7Var.f) {
            qr7Var.f = false;
            edit.putBoolean(b00.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(qr7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, qr7Var);
        } else if (h0) {
            edit.putBoolean(b00.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? bool == null || !bool.booleanValue() : bool != null && bool.booleanValue()) {
                d0(qr7Var, view);
                return;
            }
            edit.putBoolean(b00.i("stories_", p), !z).commit();
        }
        if (view instanceof mdc) {
            mdc mdcVar = (mdc) view;
            mdcVar.f(qr7Var, null, mdcVar.T);
        }
        getNotificationsController().c0(qr7Var.d, 0L, false);
        o0(true);
    }

    public final void o0(boolean z) {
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
            String M0 = sc6.M0(2131747563, null);
            lr7 lr7Var = new lr7(0, true);
            lr7Var.e = M0;
            arrayList4.add(lr7Var);
            if (i == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(lr7.b(101, sc6.M0(2131747558, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    arrayList4.add(lr7.b(ep7.m1, sc6.M0(2131747560, null), this.r && ((bool = this.n) == null || !bool.booleanValue())));
                }
                arrayList4.add(lr7.d(-1, sc6.M0(2131744367, null)));
            } else if (i == 4 || i == 5) {
                this.messagesRow = arrayList4.size();
                String M02 = sc6.M0(2131747559, null);
                String M03 = sc6.M0(!notificationsSettings.getBoolean("EnableReactionsMessages", true) ? 2131747565 : notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false) ? 2131747567 : 2131747566, null);
                boolean z2 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                lr7 lr7Var2 = new lr7(6, true);
                lr7Var2.c = ep7.n1;
                lr7Var2.d = R.drawable.msg_markunread;
                lr7Var2.e = M02;
                lr7Var2.f = M03;
                lr7Var2.i = z2;
                arrayList4.add(lr7Var2);
                this.storiesRow = arrayList4.size();
                String M04 = sc6.M0(2131747556, null);
                String M05 = sc6.M0(!notificationsSettings.getBoolean("EnableReactionsStories", true) ? 2131747565 : notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false) ? 2131747567 : 2131747566, null);
                boolean z3 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                lr7 lr7Var3 = new lr7(6, true);
                lr7Var3.c = ep7.o1;
                lr7Var3.d = R.drawable.msg_stories_saved;
                lr7Var3.e = M04;
                lr7Var3.f = M05;
                lr7Var3.i = z3;
                arrayList4.add(lr7Var3);
                arrayList4.add(lr7.d(-1, null));
            } else {
                int i2 = i == 1 ? 2131747557 : i == 0 ? 2131747561 : 2131747562;
                this.showRow = arrayList4.size();
                arrayList4.add(lr7.b(100, sc6.M0(i2, null), getNotificationsController().v(i)));
                arrayList4.add(lr7.d(-1, null));
            }
            String M06 = sc6.M0(2131745703, null);
            lr7 lr7Var4 = new lr7(0, true);
            lr7Var4.e = M06;
            arrayList4.add(lr7Var4);
            arrayList4.size();
            if (i == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(lr7.b(0, sc6.M0(2131747652, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
            } else if (i == 4 || i == 5) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(lr7.b(0, sc6.M0(2131747652, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            } else {
                boolean z4 = i != 0 ? i != 1 ? i != 2 ? false : notificationsSettings.getBoolean("EnablePreviewChannel", true) : notificationsSettings.getBoolean("EnablePreviewAll", true) : notificationsSettings.getBoolean("EnablePreviewGroup", true);
                this.previewRow = arrayList4.size();
                arrayList4.add(lr7.b(0, sc6.M0(2131748283, null), z4));
            }
            this.soundRow = arrayList4.size();
            String M07 = sc6.M0(2131745003, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M08 = sc6.M0(2131745000, "SoundDefault");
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
                string = c == null ? sc6.M0(2131751636, "CustomSound") : vr7.e0(c, tc4.C(c));
            } else if (string.equals("NoSound")) {
                string = sc6.M0(2131747874, "NoSound");
            } else if (string.equals("Default")) {
                string = sc6.M0(2131745000, "SoundDefault");
            }
            arrayList4.add(lr7.c(3, M07, string));
            if (this.H) {
                this.lightColorRow = arrayList4.size();
                String M09 = sc6.M0(2131748735, "LedColor");
                int e0 = e0();
                lr7 lr7Var5 = new lr7(3, true);
                lr7Var5.e = M09;
                lr7Var5.h = e0;
                arrayList4.add(lr7Var5);
                int i3 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? notificationsSettings.getInt("vibrate_react", 0) : 0 : notificationsSettings.getInt("vibrate_stories", 0) : notificationsSettings.getInt("vibrate_channel", 0) : notificationsSettings.getInt("vibrate_messages", 0) : notificationsSettings.getInt("vibrate_group", 0);
                this.vibrateRow = arrayList4.size();
                String M010 = sc6.M0(2131743261, "Vibrate");
                int[] iArr = this.E;
                arrayList4.add(lr7.c(1, M010, sc6.M0(iArr[Utilities.j(i3, iArr.length - 1, 0)], null)));
                if (i == 1 || i == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(lr7.c(2, sc6.M0(2131746817, "PopupNotification"), f0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(lr7.c(4, sc6.M0(2131747625, "NotificationsImportance"), g0()));
                String M011 = sc6.M0(2131747564, null);
                lr7 lr7Var6 = new lr7(8, true);
                lr7Var6.e = M011;
                lr7Var6.d = 0;
                arrayList4.add(lr7Var6);
            } else {
                String M012 = sc6.M0(2131747555, null);
                lr7 lr7Var7 = new lr7(8, true);
                lr7Var7.e = M012;
                lr7Var7.d = 1;
                arrayList4.add(lr7Var7);
            }
            arrayList4.size();
            arrayList4.add(lr7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i != 4 && i != 5) {
            if (i != -1) {
                this.addExceptionRow = arrayList4.size();
                String M013 = sc6.M0(2131747642, "NotificationsAddAnException");
                lr7 lr7Var8 = new lr7(7, true);
                lr7Var8.c = 6;
                lr7Var8.d = R.drawable.msg_contact_add;
                lr7Var8.e = M013;
                arrayList4.add(lr7Var8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i4 = 0; i4 < this.w.size(); i4++) {
                    qr7 qr7Var = (qr7) this.w.get(i4);
                    lr7 lr7Var9 = new lr7(2, true);
                    lr7Var9.g = qr7Var;
                    arrayList4.add(lr7Var9);
                }
            }
            if (this.x != null) {
                for (int i5 = 0; i5 < this.x.size(); i5++) {
                    qr7 qr7Var2 = (qr7) this.x.get(i5);
                    lr7 lr7Var10 = new lr7(2, true);
                    lr7Var10.g = qr7Var2;
                    arrayList4.add(lr7Var10);
                }
            }
            arrayList4.size();
            if (i != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(lr7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M014 = sc6.M0(2131747634, "NotificationsDeleteAllException");
                lr7 lr7Var11 = new lr7(7, true);
                lr7Var11.c = 7;
                lr7Var11.d = 0;
                lr7Var11.e = M014;
                arrayList4.add(lr7Var11);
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

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        String str;
        Ringtone ringtone;
        if (i2 == -1) {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
            if (uri == null || (ringtone = RingtoneManager.getRingtone(getParentActivity(), uri)) == null) {
                str = null;
            } else {
                str = uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? sc6.M0(2131745000, "SoundDefault") : ringtone.getTitle(getParentActivity());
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
            na9 L = this.a.L(i);
            if (L != null) {
                this.b.t(L, i);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        o0(true);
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
        o0(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, ep7.f0);
        getNotificationCenter().n(this, ep7.S0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        y61 y61Var = this.b;
        if (y61Var != null) {
            y61Var.f();
        }
        getNotificationCenter().b(this, ep7.f0);
        getNotificationCenter().b(this, ep7.S0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            p0();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void p0() {
        int hiddenChildCount;
        View X;
        try {
            if (this.a != null) {
                int w0 = pqb.w0(null, pqb.y6, false);
                int w02 = pqb.w0(null, pqb.Zl, false);
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        l99 l99Var = this.a;
                        hiddenChildCount = i == 1 ? l99Var.getHiddenChildCount() : i == 2 ? l99Var.getCachedChildCount() : l99Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            X = this.a.getChildAt(i2);
                        } else {
                            l99 l99Var2 = this.a;
                            X = i == 1 ? l99Var2.X(i2) : i == 2 ? l99Var2.Q(i2) : l99Var2.P(i2);
                        }
                        if (X instanceof mdc) {
                            mdc mdcVar = (mdc) X;
                            mdcVar.b0 = true;
                            mdcVar.R = w0;
                            mdcVar.S = w02;
                            if (i != 0) {
                                ((mdc) X).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
