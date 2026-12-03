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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements zr7 {
    public final int[] E;
    public final int[] F;
    public final int[] G;
    public boolean H;
    public final ArrayList I;
    public final ArrayList J;
    public lc9 a;
    public int addExceptionRow;
    public v71 b;
    public e54 c;
    public pu7 d;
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
        this.E = new int[]{2131743254, 2131745081, 2131743253, 2131748466, 2131747535};
        this.F = new int[]{2131747895, 2131747532, 2131747533, 2131754251};
        this.G = new int[]{2131747597, 2131747593, 2131747593, 2131747595, 2131747596, 2131747595};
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
                su7 su7Var = (su7) this.x.get(i2);
                this.y.put(Long.valueOf(su7Var.d), su7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                su7 su7Var2 = (su7) this.w.get(i3);
                this.y.put(Long.valueOf(su7Var2.d), su7Var2);
            }
        }
        if (z) {
            o0();
        }
    }

    public static boolean d0(int i, long j) {
        SharedPreferences sharedPreferences = yg7.s1(i).X3;
        StringBuilder sb = new StringBuilder("stories_");
        sb.append(j);
        return sharedPreferences.contains(sb.toString()) ? my6.v("stories_", j, sharedPreferences, true) : sharedPreferences.contains("EnableAllStories") ? sharedPreferences.getBoolean("EnableAllStories", true) : j0(i, j);
    }

    public static boolean j0(int i, long j) {
        ArrayList arrayList = new ArrayList(gw6.d0(i).j1);
        Collections.sort(arrayList, Comparator$-CC.comparingDouble(new iu7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (uh3.n(((TLRPC.TL_topPeer) arrayList.get(i3)).peer) == j) {
                i2 = i3;
            }
        }
        return i2 >= 0 && i2 >= arrayList.size() + (-5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.I6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.f7));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.m6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        byte b2 = 0;
        this.f = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        ara araVar = this.simpleActionBar;
        if (this.s == -1) {
            araVar.setTitle(of6.M0(2131747626, "NotificationsExceptions"));
        } else {
            araVar.setTitle(of6.M0(2131747638, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new xv5(this, (byte) 12));
        ArrayList arrayList = this.x;
        if (arrayList != null && !arrayList.isEmpty()) {
            hra a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
            a.N();
            a.E0 = new o20(this, (byte) 17);
            a.setSearchFieldHint(of6.M0(2131745551, "Search"));
        }
        this.d = new pu7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        e54 e54Var = new e54(context, null);
        this.c = e54Var;
        e54Var.setTextSize(18);
        this.c.setText(of6.M0(2131747929, "NoExceptions"));
        this.c.c();
        lc9 lc9Var = new lc9(context, null);
        this.a = lc9Var;
        lc9Var.y1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new u86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, sye.c(-1.0f, -1));
        frameLayout.addView(this.c, sye.c(-1.0f, -1));
        lc9 lc9Var2 = this.a;
        v71 v71Var = new v71(this, context, b);
        this.b = v71Var;
        lc9Var2.setAdapter(v71Var);
        this.a.setOnItemClickListener(new pq6(this, context));
        ku7 ku7Var = new ku7(this);
        ku7Var.c = (short) 150;
        ku7Var.e = (short) 350;
        ku7Var.f = (short) 0;
        ku7Var.g = (short) 0;
        ku7Var.d = (short) 0;
        ku7Var.C = false;
        ku7Var.i = new OvershootInterpolator(1.1f);
        ku7Var.o = j63.h;
        ku7Var.m = false;
        this.a.setItemAnimator(ku7Var);
        this.a.setOnScrollListener(new lu7(this, b2));
        return this.fragmentView;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ds7.f0) {
            if (i == ds7.S0) {
                o0();
            }
        } else {
            v71 v71Var = this.b;
            if (v71Var != null) {
                v71Var.f();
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
        nu7 nu7Var;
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
                vb9 vb9Var = (vb9) this.a.U(childAt);
                this.a.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0) {
                    ArrayList arrayList3 = this.J;
                    if (S < arrayList3.size()) {
                        nu7Var = (nu7) arrayList3.get(S);
                        boolean z = (nu7Var == null && ((i2 = nu7Var.c) == 102 || i2 == 101 || i2 == 100)) ? true : v;
                        i = vb9Var.f;
                        View view = vb9Var.a;
                        if (i != 0) {
                            ((fj5) view).a(arrayList2, z);
                        } else if (i == 1) {
                            ((tqb) view).e(arrayList2, z);
                        } else if (i == 3) {
                            ((vqb) view).a(arrayList2, z);
                        } else if (i == 5) {
                            ((nsb) view).a(arrayList2, z);
                        }
                    }
                }
                nu7Var = null;
                if (nu7Var == null) {
                }
                i = vb9Var.f;
                View view2 = vb9Var.a;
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
            this.e.addListener(new zd5((Object) this, (byte) 21));
            this.e.setDuration(150L);
            this.e.start();
        }
    }

    public final void f0(su7 su7Var, View view) {
        String p = eu7.p(su7Var.d, 0L, false);
        getNotificationsSettings().edit().remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(su7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(su7Var);
        }
        if (j0(this.currentAccount, su7Var.d)) {
            su7Var.f = true;
            su7Var.c = 0;
            this.w.add(su7Var);
        }
        if (view instanceof ugc) {
            ugc ugcVar = (ugc) view;
            ugcVar.f(su7Var, null, ugcVar.T);
        }
        getNotificationsController().c0(su7Var.d, 0L, false);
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
            if (vqb.f[i3] == i) {
                return vqb.e[i3];
            }
        }
        return i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sb2 sb2Var = new sb2(this, (byte) 5);
        arrayList.add(new wub(this.a, 16, new Class[]{fj5.class, tqb.class, vqb.class, nsb.class, ugc.class, pt7.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        int i = wtb.M6;
        arrayList.add(new wub(this.a, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i));
        int i2 = wtb.N6;
        arrayList.add(new wub(this.a, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.a, 0, new Class[]{ugc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, sb2Var, wtb.n6));
        arrayList.add(new wub(this.a, 0, new Class[]{pt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.a, 0, new Class[]{pt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.a, 262144, new Class[]{pqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.u6));
        arrayList.add(new wub(this.a, 262144, new Class[]{pqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.p7));
        arrayList.add(new wub(this.a, 262144, new Class[]{pqb.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.v6));
        return arrayList;
    }

    public final String h0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? 0 : getNotificationsSettings().getInt("popupChannel", 0) : getNotificationsSettings().getInt("popupAll", 0) : getNotificationsSettings().getInt("popupGroup", 0);
        int[] iArr = this.F;
        return of6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
    }

    public final String i0() {
        int i = this.s;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? getNotificationsSettings().getInt("priority_react", 1) : 1 : getNotificationsSettings().getInt("priority_stories", 1) : getNotificationsSettings().getInt("priority_channel", 1) : getNotificationsSettings().getInt("priority_messages", 1) : getNotificationsSettings().getInt("priority_group", 1);
        int[] iArr = this.G;
        return of6.M0(iArr[Utilities.j(i2, iArr.length - 1, 0)], null);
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
        nu7 nu7Var;
        int i2;
        rc9 adapter;
        pu7 pu7Var;
        su7 su7Var;
        ArrayList arrayList;
        boolean z;
        su7 su7Var2;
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
        su7 su7Var3;
        boolean z8;
        su7 su7Var4;
        if (getParentActivity() == null) {
            return;
        }
        if (this.a.getAdapter() == this.b && i >= 0) {
            ArrayList arrayList4 = this.J;
            if (i < arrayList4.size()) {
                nu7Var = (nu7) arrayList4.get(i);
                boolean z9 = true;
                if (nu7Var == null && nu7Var.a == 8) {
                    this.H = !this.H;
                    q0(true);
                    return;
                }
                byte b = 3;
                i2 = this.s;
                if (i2 != 3 && nu7Var != null && (su7Var4 = nu7Var.g) != null) {
                    by5 K = by5.K(this, view);
                    K.i = (byte) 3;
                    K.m(R.drawable.msg_mute, new fu7(this, su7Var4, view, i, (byte) 5), of6.M0(2131747578, null), su7Var4.c <= 0 || su7Var4.f, false);
                    K.m(R.drawable.msg_unmute, new fu7(this, su7Var4, view, i, (byte) 0), of6.M0(2131747575, null), su7Var4.c > 0 || su7Var4.f, false);
                    K.m(R.drawable.msg_delete, new fu7(this, su7Var4, view, i, (byte) 1), of6.M0(2131751499, "DeleteException"), !su7Var4.f, true);
                    K.Z(this.a.Z0(view, false));
                    K.c0();
                    return;
                }
                HashMap hashMap = this.y;
                if (i2 == 3) {
                    rc9 adapter2 = this.a.getAdapter();
                    pu7 pu7Var2 = this.d;
                    if (adapter2 == pu7Var2) {
                        Object E = pu7Var2.E(i);
                        if (E instanceof su7) {
                            su7Var3 = (su7) E;
                        } else {
                            boolean z10 = E instanceof TLRPC.User;
                            long j = z10 ? ((TLRPC.User) E).id : -((TLRPC.Chat) E).id;
                            if (!hashMap.containsKey(Long.valueOf(j))) {
                                su7 su7Var5 = new su7();
                                su7Var5.e = true;
                                su7Var5.d = j;
                                if (z10) {
                                    su7Var5.d = ((TLRPC.User) E).id;
                                } else {
                                    su7Var5.d = -((TLRPC.Chat) E).id;
                                }
                                su7Var3 = su7Var5;
                                z8 = true;
                                if (su7Var3 == null) {
                                    by5 K2 = by5.K(this, view);
                                    K2.i = (byte) 3;
                                    su7 su7Var6 = su7Var3;
                                    K2.m(R.drawable.msg_mute, new fu7(this, su7Var6, view, z8, (byte) 2), of6.M0(2131747578, null), su7Var3.c <= 0 || su7Var3.f, false);
                                    K2.m(R.drawable.msg_unmute, new fu7(this, su7Var6, view, z8, (byte) 3), of6.M0(2131747575, null), su7Var6.c > 0 || su7Var6.f, false);
                                    K2.m(R.drawable.msg_delete, new fu7(this, su7Var6, view, i, (byte) 4), of6.M0(2131751499, "DeleteException"), (z8 || su7Var6.f) ? false : true, true);
                                    K2.Z(this.a.Z0(view, false));
                                    K2.c0();
                                    return;
                                }
                                return;
                            }
                            su7Var3 = (su7) hashMap.get(Long.valueOf(j));
                        }
                        z8 = false;
                        if (su7Var3 == null) {
                        }
                    }
                }
                if (this.a.getAdapter() != this.d) {
                    if (nu7Var == null) {
                        return;
                    }
                    if (nu7Var.g == null) {
                        int i4 = nu7Var.c;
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
                            rl3 rl3Var = new rl3(bundle);
                            rl3Var.E2 = new gu7(this);
                            presentFragment(rl3Var);
                            return;
                        }
                        if (i4 == 7) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                            String M0 = of6.M0(2131747627, "NotificationsDeleteAllExceptionTitle");
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M0;
                            pdVar.U = of6.M0(2131747628, "NotificationsDeleteAllExceptionAlert");
                            alertDialog$Builder.j(of6.M0(2131751555, "Delete"), new gu7(this));
                            alertDialog$Builder.g(of6.M0(2131752562, "Cancel"), null);
                            showDialog(pdVar);
                            TextView textView = (TextView) pdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, null);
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
                            final ag1 ag1Var = new ag1(this, b);
                            Pattern pattern = qj.a;
                            if (getParentActivity() != null) {
                                boolean x = eu7.n(i6).x(0L, null, false, false);
                                String[] strArr = {of6.M0(2131747571, null), of6.a0("MuteFor", null, 2131748055, of6.G(1, "Hours", new Object[0])), of6.a0("MuteFor", null, 2131748055, of6.G(2, "Days", new Object[0])), null, of6.M0(2131747572, null)};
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
                                            uub.X(textView2, wtb.q7, null);
                                            arrayList2 = arrayList5;
                                            uub.x(textView2, drawable2, wtb.p7, null, PorterDuff.Mode.MULTIPLY);
                                        } else {
                                            arrayList2 = arrayList5;
                                            z4 = z11;
                                            drawable = null;
                                            uub.X(textView2, wtb.j5, null);
                                            uub.x(textView2, drawable2, wtb.J5, null, PorterDuff.Mode.MULTIPLY);
                                        }
                                        np8.w(textView2, 1, 16.0f, 1, 1);
                                        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable2, drawable, drawable, drawable);
                                        textView2.setTag(Integer.valueOf(i7));
                                        textView2.setBackgroundDrawable(wtb.L0(z4));
                                        int M = ol.M(24.0f);
                                        int M2 = ol.M(24.0f);
                                        int i8 = z4 ? 1 : 0;
                                        textView2.setPadding(M, i8, M2, i8);
                                        textView2.setSingleLine(true);
                                        textView2.setGravity(19);
                                        textView2.setCompoundDrawablePadding(ol.M(26.0f));
                                        textView2.setText(strArr[i7]);
                                        linearLayout.addView(textView2, sye.r(-1, 48, 51));
                                        final ArrayList arrayList7 = arrayList6;
                                        final boolean z16 = x;
                                        arrayList3 = arrayList2;
                                        View.OnClickListener onClickListener = new View.OnClickListener(i6, z16, i5, this, arrayList3, arrayList7, ag1Var, alertDialog$Builder2) { // from class: rf
                                            public final /* synthetic */ int a;
                                            public final /* synthetic */ int b;
                                            public final /* synthetic */ NotificationsCustomSettingsActivity c;
                                            public final /* synthetic */ ArrayList d;
                                            public final /* synthetic */ ArrayList e;
                                            public final /* synthetic */ ag1 f;
                                            public final /* synthetic */ AlertDialog$Builder h;

                                            {
                                                this.b = i5;
                                                this.c = this;
                                                this.d = arrayList3;
                                                this.e = arrayList7;
                                                this.f = ag1Var;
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
                                                    eu7.n(i10).U(i11, 0);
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
                                                        eu7.n(i10).H(0L, i9, 0L);
                                                        eu7.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                    }
                                                    i9 = currentTime;
                                                    eu7.n(i10).H(0L, i9, 0L);
                                                    eu7.n(i10).U(i11, ConnectionsManager.DEFAULT_DATACENTER_ID);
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
                                                if (i12 < 0 || !b41.a(notificationsCustomSettingsActivity)) {
                                                    return;
                                                }
                                                b41.z(notificationsCustomSettingsActivity, i12, 0, null).j();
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
                                String M02 = of6.M0(2131747638, null);
                                pd pdVar2 = alertDialog$Builder2.a;
                                pdVar2.S = M02;
                                alertDialog$Builder2.n(linearLayout);
                                showDialog(pdVar2);
                                return;
                            }
                            return;
                        }
                        if (i4 == 3) {
                            if (view.isEnabled()) {
                                try {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, i2);
                                    presentFragment(new xu7(bundle2, getResourceProvider()));
                                    return;
                                } catch (Exception e) {
                                    ue4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        }
                        if (nu7Var.a == 3) {
                            if (view.isEnabled()) {
                                showDialog(qj.t(getParentActivity(), 0L, 0L, this.s, new hu7(this, view, i, (byte) 0), null));
                                return;
                            }
                            return;
                        }
                        float f3 = 4.0f;
                        if (i4 == 2) {
                            if (view.isEnabled()) {
                                Activity parentActivity = getParentActivity();
                                hu7 hu7Var = new hu7(this, view, i, (byte) 1);
                                Pattern pattern2 = qj.a;
                                SharedPreferences sharedPreferences = yg7.s1(xgc.t0).X3;
                                int[] iArr2 = new int[1];
                                if (i2 == 1) {
                                    iArr2[0] = sharedPreferences.getInt("popupAll", 0);
                                } else if (i2 == 0) {
                                    iArr2[0] = sharedPreferences.getInt("popupGroup", 0);
                                } else {
                                    iArr2[0] = sharedPreferences.getInt("popupChannel", 0);
                                }
                                String[] strArr2 = {of6.M0(2131747895, null), of6.M0(2131747532, null), of6.M0(2131747533, null), of6.M0(2131754251, null)};
                                LinearLayout m = wt2.m(parentActivity, 1);
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(parentActivity);
                                int i9 = 0;
                                for (int i10 = 4; i9 < i10; i10 = 4) {
                                    s79 s79Var = new s79(parentActivity, null);
                                    s79Var.setTag(Integer.valueOf(i9));
                                    float f4 = f3;
                                    s79Var.setPadding(ol.M(f3), 0, ol.M(f4), 0);
                                    qj.a(s79Var, wtb.g7, wtb.E5, null);
                                    s79Var.b(strArr2[i9], iArr2[0] == i9);
                                    m.addView(s79Var);
                                    s79Var.setOnClickListener(new qf((Object) iArr2, i2, (Object) alertDialog$Builder3, (Object) hu7Var, (byte) 0));
                                    i9++;
                                    f3 = f4;
                                }
                                String M03 = of6.M0(2131746812, null);
                                pd pdVar3 = alertDialog$Builder3.a;
                                pdVar3.S = M03;
                                alertDialog$Builder3.n(m);
                                alertDialog$Builder3.j(of6.M0(2131752562, null), null);
                                showDialog(pdVar3);
                                return;
                            }
                            return;
                        }
                        if (i4 == 1) {
                            if (view.isEnabled()) {
                                String str = i2 == 1 ? "vibrate_messages" : i2 == 0 ? "vibrate_group" : i2 == 3 ? "vibrate_stories" : (i2 == 4 || i2 == 5) ? "vibrate_react" : "vibrate_channel";
                                showDialog(qj.V(getParentActivity(), 0L, 0L, str, new u76((Object) this, (Object) view, (Object) str, i, (byte) 14), null));
                                return;
                            }
                            return;
                        }
                        if (i4 == 4) {
                            if (view.isEnabled()) {
                                showDialog(qj.F(getParentActivity(), 0L, 0L, this.s, new hu7(this, view, i, (byte) 2), null));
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
                                    nu7Var.i = true;
                                    z7 = true;
                                } else {
                                    edit2.putBoolean("EnableAllStories", false);
                                    this.n = Boolean.FALSE;
                                    this.r = false;
                                    nu7Var.i = false;
                                    z7 = false;
                                }
                                if (view instanceof tqb) {
                                    ((tqb) view).setChecked(z7);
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
                                if (view instanceof tqb) {
                                    ((tqb) view).setChecked(!z6);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i4 == 103 || i4 == 104) {
                            Object[] objArr = !of6.a0 ? f <= ((float) (view.getMeasuredWidth() - ol.M(76.0f))) : f >= ((float) ol.M(76.0f));
                            SharedPreferences notificationsSettings3 = getNotificationsSettings();
                            int i11 = nu7Var.c;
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
                            LinearLayout j2 = cn9.j(context, 1);
                            boolean[] zArr = {notificationsSettings3.getBoolean(str3, false)};
                            s79[] s79VarArr = new s79[2];
                            int i12 = 0;
                            while (i12 < 2) {
                                s79 s79Var2 = new s79(context, getResourceProvider());
                                s79VarArr[i12] = s79Var2;
                                s79Var2.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                                s79VarArr[i12].a(wtb.w0(null, wtb.g7, false), wtb.w0(null, wtb.E5, false));
                                s79VarArr[i12].b(of6.M0(i12 == 0 ? 2131747563 : 2131747564, null), i12 == 0 ? !zArr[0] ? z9 : false : zArr[0]);
                                s79 s79Var3 = s79VarArr[i12];
                                int i13 = wtb.i6;
                                uub.R(s79Var3, wtb.f0(wtb.w0(null, i13, false), 2, -1), null, uub.M(i13), null);
                                j2.addView(s79VarArr[i12]);
                                s79VarArr[i12].setOnClickListener(new he((Object) zArr, i12, (Object) s79VarArr, (byte) 10));
                                i12++;
                                z9 = z9;
                            }
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                            String M04 = of6.M0(2131747565, null);
                            pd pdVar4 = alertDialog$Builder4.a;
                            pdVar4.S = M04;
                            alertDialog$Builder4.n(j2);
                            alertDialog$Builder4.g(of6.M0(2131752562, null), null);
                            alertDialog$Builder4.j(of6.M0(2131745661, null), new au((Object) this, (Object) notificationsSettings3, (Object) zArr, str3, (byte) 16));
                            showDialog(pdVar4);
                            return;
                        }
                        return;
                    }
                }
                adapter = this.a.getAdapter();
                pu7Var = this.d;
                if (adapter != pu7Var) {
                    Object E2 = pu7Var.E(i);
                    if (E2 instanceof su7) {
                        arrayList = this.d.d;
                        su7Var = (su7) E2;
                        z3 = false;
                    } else {
                        boolean z19 = E2 instanceof TLRPC.User;
                        long j3 = z19 ? ((TLRPC.User) E2).id : -((TLRPC.Chat) E2).id;
                        if (hashMap.containsKey(Long.valueOf(j3))) {
                            su7Var = (su7) hashMap.get(Long.valueOf(j3));
                            z2 = false;
                        } else {
                            su7 su7Var7 = new su7();
                            su7Var7.d = j3;
                            if (z19) {
                                su7Var7.d = ((TLRPC.User) E2).id;
                            } else {
                                su7Var7.d = -((TLRPC.Chat) E2).id;
                            }
                            su7Var = su7Var7;
                            z2 = true;
                        }
                        arrayList = this.x;
                        z3 = z2;
                    }
                    z = z3;
                } else {
                    su7Var = nu7Var.g;
                    if (su7Var.f) {
                        return;
                    }
                    arrayList = this.x;
                    z = false;
                }
                su7Var2 = su7Var;
                ArrayList arrayList9 = arrayList;
                if (su7Var2 != null) {
                    return;
                }
                long j4 = su7Var2.d;
                ee2 ee2Var = new ee2(context, this.currentAccount, null, true, new ju7(this, j4, eu7.n(this.currentAccount).x(j4, null, false, false), su7Var2, z, i, arrayList9), getResourceProvider());
                ee2Var.e(j4, 0L, null);
                ee2Var.d(this, view, f, f2, false);
                return;
            }
        }
        nu7Var = null;
        boolean z92 = true;
        if (nu7Var == null) {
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
        pu7Var = this.d;
        if (adapter != pu7Var) {
        }
        su7Var2 = su7Var;
        ArrayList arrayList92 = arrayList;
        if (su7Var2 != null) {
        }
    }

    public final void l0(su7 su7Var, View view) {
        this.simpleActionBar.w(true);
        p0(su7Var, view, true);
    }

    public final void m0(su7 su7Var, View view) {
        this.simpleActionBar.w(true);
        p0(su7Var, view, false);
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
                    su7 su7Var = new su7();
                    su7Var.d = longValue2;
                    arrayList10 = arrayList21;
                    ArrayList arrayList24 = arrayList12;
                    su7Var.b = my6.v("custom_", longValue2, notificationsSettings, false);
                    int intValue = ((Integer) next.getValue()).intValue();
                    su7Var.c = intValue;
                    if (intValue != 0) {
                        Integer num = (Integer) all.get("notifyuntil_" + replace);
                        if (num != null) {
                            su7Var.a = num.intValue();
                        }
                    }
                    if (uh3.B(longValue2)) {
                        int i5 = (int) (4294967295L & longValue2);
                        TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf(i5));
                        if (a1 == null) {
                            arrayList18.add(Integer.valueOf(i5));
                            longSparseArray.put(longValue2, su7Var);
                        } else {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(a1.user_id));
                            if (X1 == null) {
                                arrayList16.add(Long.valueOf(a1.user_id));
                                longSparseArray.put(a1.user_id, su7Var);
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
                        arrayList11.add(su7Var);
                        arrayList12 = arrayList24;
                    } else if (uh3.D(longValue2)) {
                        TLRPC.User X12 = getMessagesController().X1(A2);
                        if (X12 == null) {
                            arrayList16.add(A2);
                            longSparseArray.put(longValue2, su7Var);
                        } else if (X12.deleted) {
                            it = it2;
                            arrayList20 = arrayList22;
                            arrayList19 = arrayList9;
                            arrayList14 = arrayList8;
                            arrayList13 = arrayList7;
                            arrayList21 = arrayList10;
                            arrayList12 = arrayList24;
                        }
                        arrayList11.add(su7Var);
                        arrayList12 = arrayList24;
                    } else {
                        long j2 = -longValue2;
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
                        if (M0 == null) {
                            arrayList17.add(Long.valueOf(j2));
                            longSparseArray.put(longValue2, su7Var);
                        } else if (!M0.left && !M0.kicked && M0.migrated_to == null) {
                            if (!ne2.T(M0) || M0.megagroup) {
                                arrayList12 = arrayList24;
                                arrayList12.add(su7Var);
                            } else {
                                arrayList15.add(su7Var);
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
                    su7 su7Var2 = new su7();
                    su7Var2.d = longValue;
                    su7Var2.e = true;
                    su7Var2.c = ((Boolean) next2.getValue()).booleanValue() ? 0 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (uh3.D(longValue)) {
                        TLRPC.User X13 = getMessagesController().X1(A);
                        if (X13 == null) {
                            arrayList16.add(A);
                            longSparseArray.put(longValue, su7Var2);
                        } else if (!X13.deleted) {
                        }
                        arrayList6 = arrayList25;
                        arrayList6.add(su7Var2);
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
            Collections.sort(arrayList, Comparator$-CC.comparingDouble(new iu7((byte) 0)));
            int max = Math.max(0, arrayList.size() - 6);
            while (max < arrayList.size()) {
                long n = uh3.n(((TLRPC.TL_topPeer) arrayList.get(max)).peer);
                if (!hashSet.contains(Long.valueOf(n))) {
                    su7 su7Var3 = new su7();
                    su7Var3.d = n;
                    su7Var3.e = z;
                    su7Var3.c = 0;
                    su7Var3.f = z;
                    if (uh3.D(n)) {
                        TLRPC.User X14 = getMessagesController().X1(Long.valueOf(n));
                        if (X14 == null) {
                            arrayList16.add(Long.valueOf(n));
                            longSparseArray.put(n, su7Var3);
                        }
                        arrayList5 = arrayList26;
                        arrayList5.add(0, su7Var3);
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
                            ue4.g(e, z2);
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
                            ol.d3(new o75(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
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
                        ue4.g(e, z2);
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
                        ol.d3(new o75(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                    try {
                        getMessagesStorage().m0(arrayList16, arrayList3, false);
                    } catch (Exception e5) {
                        e = e5;
                        arrayList2 = arrayList28;
                        z2 = true;
                        ue4.g(e, z2);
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
                        ol.d3(new o75(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
                if (arrayList17.isEmpty()) {
                    arrayList2 = arrayList28;
                } else {
                    oj7 messagesStorage = getMessagesStorage();
                    String join = TextUtils.join(",", arrayList17);
                    arrayList2 = arrayList28;
                    try {
                        messagesStorage.R(join, arrayList2);
                    } catch (Exception e6) {
                        e = e6;
                        z2 = true;
                        ue4.g(e, z2);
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
                        ol.d3(new o75(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
                    }
                }
            } catch (Exception e7) {
                e = e7;
                arrayList2 = arrayList28;
                arrayList3 = arrayList27;
                i = 0;
                z2 = true;
                ue4.g(e, z2);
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
                ol.d3(new o75(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
            }
            size = arrayList2.size();
            for (i2 = i; i2 < size; i2++) {
                TLRPC.Chat chat = (TLRPC.Chat) arrayList2.get(i2);
                if (!chat.left && !chat.kicked && chat.migrated_to == null) {
                    su7 su7Var4 = (su7) longSparseArray.get(-chat.id);
                    longSparseArray.remove(-chat.id);
                    if (su7Var4 != null) {
                        if (!ne2.T(chat) || chat.megagroup) {
                            arrayList12.add(su7Var4);
                        } else {
                            arrayList15.add(su7Var4);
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
                longSparseArray.remove(uh3.E(((TLRPC.EncryptedChat) arrayList4.get(i4)).id));
            }
            size4 = longSparseArray.size();
            while (i < size4) {
                if (uh3.y(longSparseArray.keyAt(i))) {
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
        ol.d3(new o75(this, arrayList3, arrayList2, arrayList4, arrayList11, arrayList12, arrayList30, arrayList31, arrayList15, (byte) 2));
    }

    public final void o0() {
        ArrayList arrayList;
        if (this.s == 3) {
            gw6.d0(this.currentAccount).P0(true);
            arrayList = new ArrayList(gw6.d0(this.currentAccount).j1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.c(new rp7(this, arrayList, (byte) 14));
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
                str = uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? of6.M0(2131744995, "SoundDefault") : ringtone.getTitle(getParentActivity());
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
            od9 L = this.a.L(i);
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
        getNotificationCenter().n(this, ds7.f0);
        getNotificationCenter().n(this, ds7.S0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        v71 v71Var = this.b;
        if (v71Var != null) {
            v71Var.f();
        }
        getNotificationCenter().b(this, ds7.f0);
        getNotificationCenter().b(this, ds7.S0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            r0();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void p0(su7 su7Var, View view, boolean z) {
        String p = eu7.p(su7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean j0 = j0(this.currentAccount, su7Var.d);
        su7Var.c = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0;
        if (su7Var.f) {
            su7Var.f = false;
            edit.putBoolean(z00.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(su7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, su7Var);
        } else if (j0) {
            edit.putBoolean(z00.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? bool == null || !bool.booleanValue() : bool != null && bool.booleanValue()) {
                f0(su7Var, view);
                return;
            }
            edit.putBoolean(z00.i("stories_", p), !z).commit();
        }
        if (view instanceof ugc) {
            ugc ugcVar = (ugc) view;
            ugcVar.f(su7Var, null, ugcVar.T);
        }
        getNotificationsController().c0(su7Var.d, 0L, false);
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
            String M0 = of6.M0(2131747558, null);
            nu7 nu7Var = new nu7(0, true);
            nu7Var.e = M0;
            arrayList4.add(nu7Var);
            if (i == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(nu7.b(101, of6.M0(2131747553, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    arrayList4.add(nu7.b(ds7.m1, of6.M0(2131747555, null), this.r && ((bool = this.n) == null || !bool.booleanValue())));
                }
                arrayList4.add(nu7.d(-1, of6.M0(2131744361, null)));
            } else if (i == 4 || i == 5) {
                this.messagesRow = arrayList4.size();
                String M02 = of6.M0(2131747554, null);
                String M03 = of6.M0(!notificationsSettings.getBoolean("EnableReactionsMessages", true) ? 2131747560 : notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false) ? 2131747562 : 2131747561, null);
                boolean z2 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                nu7 nu7Var2 = new nu7(6, true);
                nu7Var2.c = ds7.n1;
                nu7Var2.d = R.drawable.msg_markunread;
                nu7Var2.e = M02;
                nu7Var2.f = M03;
                nu7Var2.i = z2;
                arrayList4.add(nu7Var2);
                this.storiesRow = arrayList4.size();
                String M04 = of6.M0(2131747551, null);
                String M05 = of6.M0(!notificationsSettings.getBoolean("EnableReactionsStories", true) ? 2131747560 : notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false) ? 2131747562 : 2131747561, null);
                boolean z3 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                nu7 nu7Var3 = new nu7(6, true);
                nu7Var3.c = ds7.o1;
                nu7Var3.d = R.drawable.msg_stories_saved;
                nu7Var3.e = M04;
                nu7Var3.f = M05;
                nu7Var3.i = z3;
                arrayList4.add(nu7Var3);
                arrayList4.add(nu7.d(-1, null));
            } else {
                int i2 = i == 1 ? 2131747552 : i == 0 ? 2131747556 : 2131747557;
                this.showRow = arrayList4.size();
                arrayList4.add(nu7.b(100, of6.M0(i2, null), getNotificationsController().v(i)));
                arrayList4.add(nu7.d(-1, null));
            }
            String M06 = of6.M0(2131745698, null);
            nu7 nu7Var4 = new nu7(0, true);
            nu7Var4.e = M06;
            arrayList4.add(nu7Var4);
            arrayList4.size();
            if (i == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(nu7.b(0, of6.M0(2131747647, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
            } else if (i == 4 || i == 5) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(nu7.b(0, of6.M0(2131747647, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            } else {
                boolean z4 = i != 0 ? i != 1 ? i != 2 ? false : notificationsSettings.getBoolean("EnablePreviewChannel", true) : notificationsSettings.getBoolean("EnablePreviewAll", true) : notificationsSettings.getBoolean("EnablePreviewGroup", true);
                this.previewRow = arrayList4.size();
                arrayList4.add(nu7.b(0, of6.M0(2131748280, null), z4));
            }
            this.soundRow = arrayList4.size();
            String M07 = of6.M0(2131744998, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M08 = of6.M0(2131744995, "SoundDefault");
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
                string = c == null ? of6.M0(2131751636, "CustomSound") : xu7.g0(c, pe4.C(c));
            } else if (string.equals("NoSound")) {
                string = of6.M0(2131747869, "NoSound");
            } else if (string.equals("Default")) {
                string = of6.M0(2131744995, "SoundDefault");
            }
            arrayList4.add(nu7.c(3, M07, string));
            if (this.H) {
                this.lightColorRow = arrayList4.size();
                String M09 = of6.M0(2131748732, "LedColor");
                int g0 = g0();
                nu7 nu7Var5 = new nu7(3, true);
                nu7Var5.e = M09;
                nu7Var5.h = g0;
                arrayList4.add(nu7Var5);
                int i3 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? (i == 4 || i == 5) ? notificationsSettings.getInt("vibrate_react", 0) : 0 : notificationsSettings.getInt("vibrate_stories", 0) : notificationsSettings.getInt("vibrate_channel", 0) : notificationsSettings.getInt("vibrate_messages", 0) : notificationsSettings.getInt("vibrate_group", 0);
                this.vibrateRow = arrayList4.size();
                String M010 = of6.M0(2131743255, "Vibrate");
                int[] iArr = this.E;
                arrayList4.add(nu7.c(1, M010, of6.M0(iArr[Utilities.j(i3, iArr.length - 1, 0)], null)));
                if (i == 1 || i == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(nu7.c(2, of6.M0(2131746812, "PopupNotification"), h0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(nu7.c(4, of6.M0(2131747620, "NotificationsImportance"), i0()));
                String M011 = of6.M0(2131747559, null);
                nu7 nu7Var6 = new nu7(8, true);
                nu7Var6.e = M011;
                nu7Var6.d = 0;
                arrayList4.add(nu7Var6);
            } else {
                String M012 = of6.M0(2131747550, null);
                nu7 nu7Var7 = new nu7(8, true);
                nu7Var7.e = M012;
                nu7Var7.d = 1;
                arrayList4.add(nu7Var7);
            }
            arrayList4.size();
            arrayList4.add(nu7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i != 4 && i != 5) {
            if (i != -1) {
                this.addExceptionRow = arrayList4.size();
                String M013 = of6.M0(2131747637, "NotificationsAddAnException");
                nu7 nu7Var8 = new nu7(7, true);
                nu7Var8.c = 6;
                nu7Var8.d = R.drawable.msg_contact_add;
                nu7Var8.e = M013;
                arrayList4.add(nu7Var8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i4 = 0; i4 < this.w.size(); i4++) {
                    su7 su7Var = (su7) this.w.get(i4);
                    nu7 nu7Var9 = new nu7(2, true);
                    nu7Var9.g = su7Var;
                    arrayList4.add(nu7Var9);
                }
            }
            if (this.x != null) {
                for (int i5 = 0; i5 < this.x.size(); i5++) {
                    su7 su7Var2 = (su7) this.x.get(i5);
                    nu7 nu7Var10 = new nu7(2, true);
                    nu7Var10.g = su7Var2;
                    arrayList4.add(nu7Var10);
                }
            }
            arrayList4.size();
            if (i != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(nu7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M014 = of6.M0(2131747629, "NotificationsDeleteAllException");
                nu7 nu7Var11 = new nu7(7, true);
                nu7Var11.c = 7;
                nu7Var11.d = 0;
                nu7Var11.e = M014;
                arrayList4.add(nu7Var11);
            }
        }
        v71 v71Var = this.b;
        if (v71Var != null) {
            if (z) {
                v71Var.E(arrayList, arrayList4);
            } else {
                v71Var.f();
            }
        }
    }

    public final void r0() {
        int hiddenChildCount;
        View X;
        try {
            if (this.a != null) {
                int w0 = wtb.w0(null, wtb.y6, false);
                int w02 = wtb.w0(null, wtb.Zl, false);
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        lc9 lc9Var = this.a;
                        hiddenChildCount = i == 1 ? lc9Var.getHiddenChildCount() : i == 2 ? lc9Var.getCachedChildCount() : lc9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            X = this.a.getChildAt(i2);
                        } else {
                            lc9 lc9Var2 = this.a;
                            X = i == 1 ? lc9Var2.X(i2) : i == 2 ? lc9Var2.Q(i2) : lc9Var2.P(i2);
                        }
                        if (X instanceof ugc) {
                            ugc ugcVar = (ugc) X;
                            ugcVar.b0 = true;
                            ugcVar.R = w0;
                            ugcVar.S = w02;
                            if (i != 0) {
                                ((ugc) X).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
