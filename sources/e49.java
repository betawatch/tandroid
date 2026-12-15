// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class e49 extends e implements nv7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public FrameLayout a;
    public int a0;
    public dg9 b;
    public boolean b0;
    public c49 c;
    public boolean c0;
    public AnimatorSet d;
    public final yxb e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public d49 s;
    public aa2 w;
    public int x;
    public int y;

    public e49(Bundle bundle, yxb yxbVar) {
        super(bundle);
        this.e = yxbVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.O7));
        hashSet.add(Integer.valueOf(cyb.N7));
        hashSet.add(Integer.valueOf(cyb.M7));
        hashSet.add(Integer.valueOf(cyb.L7));
        hashSet.add(Integer.valueOf(cyb.K7));
        hashSet.add(Integer.valueOf(cyb.J7));
        hashSet.add(Integer.valueOf(cyb.I7));
        hashSet.add(Integer.valueOf(cyb.D7));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.t6));
        hashSet.add(Integer.valueOf(cyb.b7));
        hashSet.add(Integer.valueOf(cyb.a7));
        hashSet.add(Integer.valueOf(cyb.v6));
        hashSet.add(Integer.valueOf(cyb.C6));
        hashSet.add(Integer.valueOf(cyb.F6));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.c6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.m8));
        hashSet.add(Integer.valueOf(cyb.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        long j = this.f;
        long j2 = this.h;
        String p = px7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new b49(this, p));
        yxb yxbVar = this.e;
        aa2 aa2Var = new aa2(context, null, false, yxbVar);
        this.w = aa2Var;
        aa2Var.setOccupyStatusBar(!bm.R1());
        if (j >= 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
            if (X1 != null) {
                this.w.setUserAvatar(X1);
                this.simpleActionBar.setTitle(by2.m(0, X1.first_name, X1.last_name));
            }
        } else if (j2 != 0) {
            TLRPC.TL_forumTopic f = getMessagesController().j4.f(-j, j2);
            os4.p(this.w.getAvatarImageView(), f, false, true, yxbVar);
            this.simpleActionBar.setTitle(f.title);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
            this.w.setChatAvatar(M0);
            this.simpleActionBar.setTitle(M0.title);
        }
        bva bvaVar = this.simpleActionBar;
        if (this.n) {
            bvaVar.setSubtitle(hi6.M0(2131747537, null));
            this.simpleActionBar.C(1, hi6.M0(2131745586, null), null, null);
        } else {
            bvaVar.setSubtitle(hi6.M0(2131751643, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        dg9 dg9Var = new dg9(context, null);
        this.b = dg9Var;
        dg9Var.y1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, h3f.c(-1.0f, -1));
        dg9 dg9Var2 = this.b;
        c49 c49Var = new c49(this, context);
        this.c = c49Var;
        dg9Var2.setAdapter(c49Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new ys((byte) 14));
        this.b.setOnItemClickListener(new is((nv7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final yxb getResourceProvider() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = new fc2(this, (byte) 7);
        arrayList.add(new gzb(this.b, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.G6));
        arrayList.add(new gzb(this.b, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.H6));
        arrayList.add(new gzb(this.b, 0, new Class[]{zkc.class}, new String[]{"statusColor"}, (Drawable[]) null, fc2Var, cyb.s6));
        arrayList.add(new gzb(this.b, 0, new Class[]{zkc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fc2Var, cyb.h6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0(String str) {
        this.c0 = true;
        lj7.s1(this.currentAccount).Z3.edit().putBoolean("custom_" + str, false).remove("notify2_" + str).apply();
        finishFragment();
        d49 d49Var = this.s;
        if (d49Var != null) {
            d49Var.f();
        }
    }

    public final void o0(int i, int i2, String str) {
        lj7.s1(this.currentAccount).Z3.edit().putInt("smart_max_count_" + str, i).putInt("smart_delay_" + str, i2).apply();
        c49 c49Var = this.c;
        if (c49Var != null) {
            c49Var.g(this.J);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        Ringtone ringtone;
        if (i2 != -1 || intent == null) {
            return;
        }
        Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
        String str = null;
        if (uri != null && (ringtone = RingtoneManager.getRingtone(a.b, uri)) != null) {
            str = i == 13 ? uri.equals(Settings.System.DEFAULT_RINGTONE_URI) ? hi6.M0(2131751558, null) : ringtone.getTitle(getParentActivity()) : uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? hi6.M0(2131744914, null) : ringtone.getTitle(getParentActivity());
            ringtone.stop();
        }
        SharedPreferences.Editor edit = lj7.s1(this.currentAccount).Z3.edit();
        String p = px7.p(this.f, this.h, false);
        if (i == 12) {
            if (str != null) {
                edit.putString("sound_" + p, str);
                edit.putString("sound_path_" + p, uri.toString());
            } else {
                edit.putString("sound_" + p, "NoSound");
                edit.putString("sound_path_" + p, "NoSound");
            }
            getNotificationsController().f(this.f, this.h);
        } else if (i == 13) {
            if (str != null) {
                edit.putString("ringtone_" + p, str);
                edit.putString("ringtone_path_" + p, uri.toString());
            } else {
                edit.putString("ringtone_" + p, "NoSound");
                edit.putString("ringtone_path_" + p, "NoSound");
            }
        }
        edit.apply();
        c49 c49Var = this.c;
        if (c49Var != null) {
            c49Var.g(i == 13 ? this.S : this.H);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010e  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        int i;
        boolean z;
        long j = this.f;
        if (si3.D(j)) {
            ArrayList arrayList = getMediaDataController().j1;
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                }
                TLRPC.Peer peer = ((TLRPC.TL_topPeer) arrayList.get(i2)).peer;
                if ((peer instanceof TLRPC.TL_peerUser) && peer.user_id == j) {
                    this.b0 = i2 < 5;
                } else {
                    i2++;
                }
            }
        }
        this.a0 = 0;
        boolean z2 = this.n;
        if (z2) {
            this.y = 0;
            this.a0 = 2;
            this.E = 1;
            i = 2;
        } else {
            this.y = -1;
            this.E = -1;
            i = 0;
        }
        int i3 = i + 1;
        this.a0 = i3;
        this.x = i;
        long j2 = this.h;
        if (z2 || j2 != 0) {
            this.a0 = i + 2;
            this.F = i3;
        } else {
            this.F = -1;
        }
        this.Q = -1;
        if (si3.B(j)) {
            this.G = -1;
        } else {
            int i4 = this.a0;
            this.a0 = i4 + 1;
            this.G = i4;
            if (si3.D(j)) {
                int i5 = this.a0;
                this.a0 = i5 + 1;
                this.Q = i5;
            }
        }
        int i6 = this.a0;
        this.H = i6;
        this.a0 = i6 + 2;
        this.I = i6 + 1;
        if (si3.y(j)) {
            int i7 = this.a0;
            this.a0 = i7 + 1;
            this.J = i7;
        } else {
            this.J = -1;
        }
        int i8 = this.a0;
        this.K = i8;
        this.a0 = i8 + 2;
        this.L = i8 + 1;
        if (si3.y(j)) {
            TLRPC.Chat M0 = lj7.s1(this.currentAccount).M0(Long.valueOf(-j));
            if (bf2.T(M0) && !M0.megagroup) {
                z = true;
                if (!si3.B(j) || z) {
                    this.M = -1;
                    this.N = -1;
                    this.O = -1;
                    this.P = -1;
                } else {
                    int i9 = this.a0;
                    this.M = i9;
                    this.N = i9 + 1;
                    this.O = i9 + 2;
                    this.a0 = i9 + 4;
                    this.P = i9 + 3;
                }
                if (si3.D(j)) {
                    this.R = -1;
                    this.T = -1;
                    this.S = -1;
                    this.U = -1;
                } else {
                    int i10 = this.a0;
                    this.R = i10;
                    this.T = i10 + 1;
                    this.S = i10 + 2;
                    this.a0 = i10 + 4;
                    this.U = i10 + 3;
                }
                int i11 = this.a0;
                this.V = i11;
                this.W = i11 + 1;
                int i12 = i11 + 3;
                this.a0 = i12;
                this.X = i11 + 2;
                if (z2) {
                    this.Y = i12;
                    this.a0 = i11 + 5;
                    this.Z = i11 + 4;
                } else {
                    this.Y = -1;
                    this.Z = -1;
                }
                boolean x = px7.n(this.currentAccount).x(this.f, null, false, false);
                if (z2) {
                    SharedPreferences sharedPreferences = lj7.s1(this.currentAccount).Z3;
                    String p = px7.p(j, j2, false);
                    boolean contains = sharedPreferences.contains("notify2_" + p);
                    int g = d37.g("notify2_", p, sharedPreferences, 0);
                    if (g == 0) {
                        if (contains) {
                            this.r = true;
                        } else {
                            this.r = px7.n(this.currentAccount).x(this.f, null, false, false);
                        }
                    } else if (g == 1) {
                        this.r = true;
                    } else if (g == 2) {
                        this.r = false;
                    } else {
                        this.r = false;
                    }
                } else {
                    this.r = !x;
                }
                rv7.f(this.currentAccount).b(this, rv7.h0);
                return super.onFragmentCreate();
            }
        }
        z = false;
        if (si3.B(j)) {
        }
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        if (si3.D(j)) {
        }
        int i112 = this.a0;
        this.V = i112;
        this.W = i112 + 1;
        int i122 = i112 + 3;
        this.a0 = i122;
        this.X = i112 + 2;
        if (z2) {
        }
        boolean x2 = px7.n(this.currentAccount).x(this.f, null, false, false);
        if (z2) {
        }
        rv7.f(this.currentAccount).b(this, rv7.h0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = px7.p(this.f, this.h, false);
            lj7.s1(this.currentAccount).Z3.edit().putBoolean("custom_" + p, true).apply();
        }
        rv7.f(this.currentAccount).n(this, rv7.h0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        bm.y3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - bm.M(42.0f)) / 2) + this.mSystemInsets.b, bm.M(6.0f), 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        bm.E2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, h3f.e(42, 42, 53));
        }
        bm.y3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - bm.M(42.0f)) / 2) + this.mSystemInsets.b, bm.M(6.0f), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p0(Context context, String str, View view, int i) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (view.isEnabled()) {
            int i2 = this.Y;
            yxb yxbVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
                String M0 = hi6.M0(2131745741, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = hi6.M0(2131745742, null);
                alertDialog$Builder.j(hi6.M0(2131745757, null), new z39(this, str));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    ezb.X(textView, cyb.k7, null);
                    return;
                }
                return;
            }
            if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new hy7(bundle, yxbVar));
                return;
            }
            final byte b = 1;
            if (i == this.S) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = lj7.s1(this.currentAccount).Z3;
                    Uri uri = Settings.System.DEFAULT_NOTIFICATION_URI;
                    String path = uri != null ? uri.getPath() : null;
                    String string = sharedPreferences.getString("ringtone_path_" + str, path);
                    if (string != null && !string.equals("NoSound")) {
                        parcelable = string.equals(path) ? uri : Uri.parse(string);
                    }
                    intent.putExtra("android.intent.extra.ringtone.EXISTING_URI", parcelable);
                    startActivityForResult(intent, 13);
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            }
            if (i == this.I) {
                Activity parentActivity = getParentActivity();
                final Object[] objArr = null == true ? 1 : 0;
                Runnable runnable = new Runnable(this) { // from class: a49
                    public final /* synthetic */ e49 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr;
                        e49 e49Var = this.b;
                        switch (b2) {
                            case 0:
                                c49 c49Var = e49Var.c;
                                if (c49Var != null) {
                                    c49Var.g(e49Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                c49 c49Var2 = e49Var.c;
                                if (c49Var2 != null) {
                                    c49Var2.g(e49Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                c49 c49Var3 = e49Var.c;
                                if (c49Var3 != null) {
                                    c49Var3.g(e49Var.K);
                                    break;
                                }
                                break;
                            default:
                                c49 c49Var4 = e49Var.c;
                                if (c49Var4 != null) {
                                    c49Var4.g(e49Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                };
                Pattern pattern = dk.a;
                long j = this.f;
                showDialog(dk.V(parentActivity, j, this.h, j != 0 ? d37.n(j, "vibrate_") : "vibrate_messages", runnable, this.e));
                return;
            }
            final byte b2 = 3;
            if (i == this.F) {
                avb avbVar = (avb) view;
                boolean z = !avbVar.e.h;
                this.r = z;
                avbVar.setChecked(z);
                int childCount = this.b.getChildCount();
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < childCount; i3++) {
                    nf9 nf9Var = (nf9) this.b.V(this.b.getChildAt(i3));
                    int i4 = nf9Var.f;
                    View view2 = nf9Var.a;
                    int b3 = nf9Var.b();
                    if (b3 != this.F && b3 != this.Y) {
                        if (i4 == 0) {
                            ((vl5) view2).a(arrayList, this.r);
                        } else if (i4 == 1) {
                            ((uwb) view2).a(arrayList, this.r);
                        } else if (i4 == 2) {
                            ((mvb) view2).c(arrayList, this.r);
                        } else if (i4 == 3) {
                            ((cvb) view2).a(arrayList, this.r);
                        } else if (i4 == 4) {
                            ((kb9) view2).b(arrayList, this.r);
                        } else if (i4 == 7 && b3 == this.G) {
                            ((avb) view2).e(arrayList, this.r);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                AnimatorSet animatorSet = this.d;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.d = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.d.addListener(new z09(this, b));
                this.d.setDuration(150L);
                this.d.start();
                return;
            }
            if (i == this.G) {
                avb avbVar2 = (avb) view;
                Switch r3 = avbVar2.e;
                lj7.s1(this.currentAccount).Z3.edit().putBoolean(o40.j("content_preview_", str), !r3.h).apply();
                avbVar2.setChecked(!r3.h);
                return;
            }
            if (i == this.T) {
                showDialog(dk.V(getParentActivity(), this.f, this.h, o40.j("calls_vibrate_", str), new Runnable(this) { // from class: a49
                    public final /* synthetic */ e49 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b;
                        e49 e49Var = this.b;
                        switch (b22) {
                            case 0:
                                c49 c49Var = e49Var.c;
                                if (c49Var != null) {
                                    c49Var.g(e49Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                c49 c49Var2 = e49Var.c;
                                if (c49Var2 != null) {
                                    c49Var2.g(e49Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                c49 c49Var3 = e49Var.c;
                                if (c49Var3 != null) {
                                    c49Var3.g(e49Var.K);
                                    break;
                                }
                                break;
                            default:
                                c49 c49Var4 = e49Var.c;
                                if (c49Var4 != null) {
                                    c49Var4.g(e49Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i == this.K) {
                showDialog(dk.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: a49
                    public final /* synthetic */ e49 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = r2;
                        e49 e49Var = this.b;
                        switch (b22) {
                            case 0:
                                c49 c49Var = e49Var.c;
                                if (c49Var != null) {
                                    c49Var.g(e49Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                c49 c49Var2 = e49Var.c;
                                if (c49Var2 != null) {
                                    c49Var2.g(e49Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                c49 c49Var3 = e49Var.c;
                                if (c49Var3 != null) {
                                    c49Var3.g(e49Var.K);
                                    break;
                                }
                                break;
                            default:
                                c49 c49Var4 = e49Var.c;
                                if (c49Var4 != null) {
                                    c49Var4.g(e49Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i != this.J) {
                if (i == this.W) {
                    if (getParentActivity() != null) {
                        showDialog(dk.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: a49
                            public final /* synthetic */ e49 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                e49 e49Var = this.b;
                                switch (b22) {
                                    case 0:
                                        c49 c49Var = e49Var.c;
                                        if (c49Var != null) {
                                            c49Var.g(e49Var.I);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        c49 c49Var2 = e49Var.c;
                                        if (c49Var2 != null) {
                                            c49Var2.g(e49Var.T);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        c49 c49Var3 = e49Var.c;
                                        if (c49Var3 != null) {
                                            c49Var3.g(e49Var.K);
                                            break;
                                        }
                                        break;
                                    default:
                                        c49 c49Var4 = e49Var.c;
                                        if (c49Var4 != null) {
                                            c49Var4.g(e49Var.W);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, this.e));
                        return;
                    }
                    return;
                }
                if (i == this.N) {
                    lj7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 1).apply();
                    ((kb9) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((kb9) findViewWithTag).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.O) {
                    lj7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 2).apply();
                    ((kb9) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((kb9) findViewWithTag2).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.Q) {
                    avb avbVar3 = (avb) view;
                    boolean z2 = avbVar3.e.h;
                    boolean z3 = !z2;
                    avbVar3.setChecked(z3);
                    SharedPreferences.Editor edit = lj7.s1(this.currentAccount).Z3.edit();
                    if (!this.b0 || z2) {
                        edit.putBoolean("stories_" + str, z3);
                    } else {
                        edit.remove("stories_" + str);
                    }
                    edit.apply();
                    getNotificationsController().c0(this.f, this.h, true);
                    return;
                }
                return;
            }
            if (getParentActivity() != null) {
                SharedPreferences sharedPreferences2 = lj7.s1(this.currentAccount).Z3;
                int g = d37.g("smart_max_count_", str, sharedPreferences2, 2);
                int g2 = d37.g("smart_delay_", str, sharedPreferences2, rv7.J2);
                r9 = g != 0 ? g : (byte) 2;
                Activity parentActivity2 = getParentActivity();
                z39 z39Var = new z39(this, str);
                Pattern pattern2 = dk.a;
                if (parentActivity2 != null) {
                    int i5 = cyb.d5;
                    if (yxbVar != null) {
                        v0 = yxbVar.f(i5);
                        v02 = yxbVar.f(cyb.b5);
                        yxbVar.f(cyb.sj);
                        yxbVar.f(cyb.wj);
                        yxbVar.f(cyb.y8);
                        yxbVar.f(cyb.A8);
                        yxbVar.f(cyb.c6);
                        v03 = yxbVar.f(cyb.Bi);
                        v04 = yxbVar.f(cyb.xi);
                        v05 = yxbVar.f(cyb.zi);
                    } else {
                        v0 = cyb.v0(null, i5, false);
                        v02 = cyb.v0(null, cyb.b5, false);
                        cyb.v0(null, cyb.sj, false);
                        cyb.v0(null, cyb.wj, false);
                        cyb.v0(null, cyb.y8, false);
                        cyb.v0(null, cyb.A8, false);
                        cyb.v0(null, cyb.c6, false);
                        v03 = cyb.v0(null, cyb.Bi, false);
                        v04 = cyb.v0(null, cyb.xi, false);
                        v05 = cyb.v0(null, cyb.zi, false);
                    }
                    int i6 = v04;
                    int i7 = v05;
                    akd akdVar = new akd(parentActivity2, yxbVar);
                    Object obj = akdVar.a;
                    ((vy0) obj).u0 = false;
                    nj njVar = new nj(parentActivity2, yxbVar);
                    njVar.setMinValue(0);
                    njVar.setMaxValue(10);
                    njVar.setTextColor(v0);
                    njVar.setValue(r9 - 1);
                    njVar.setWrapSelectorWheel(false);
                    njVar.setFormatter(new e((byte) 28));
                    oj ojVar = new oj(parentActivity2, yxbVar);
                    ojVar.setMinValue(0);
                    ojVar.setMaxValue(10);
                    ojVar.setTextColor(v0);
                    ojVar.setValue((g2 / 60) - 1);
                    ojVar.setWrapSelectorWheel(false);
                    ojVar.setFormatter(new e((byte) 29));
                    oy7 oy7Var = new oy7(parentActivity2, yxbVar);
                    oy7Var.setMinValue(0);
                    oy7Var.setMaxValue(0);
                    oy7Var.setTextColor(v0);
                    oy7Var.setValue(0);
                    oy7Var.setWrapSelectorWheel(false);
                    oy7Var.setFormatter(new vg((byte) (null == true ? 1 : 0)));
                    ui uiVar = new ui(parentActivity2, njVar, ojVar, oy7Var, (byte) 5);
                    uiVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(parentActivity2);
                    uiVar.addView(frameLayout, h3f.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(parentActivity2);
                    textView2.setText(hi6.M0(2131747763, null));
                    textView2.setTextColor(v0);
                    zu2.r(textView2, 1, 20.0f);
                    frameLayout.addView(textView2, h3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new s8((byte) 5));
                    LinearLayout linearLayout = new LinearLayout(parentActivity2);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    uiVar.addView(linearLayout, h3f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    ac acVar = new ac(parentActivity2, (byte) 5);
                    linearLayout.addView(njVar, h3f.l(0.4f, 0, rv7.s4));
                    linearLayout.addView(oy7Var, h3f.p(0, -2, 0.2f, 16));
                    linearLayout.addView(ojVar, h3f.l(0.4f, 0, rv7.s4));
                    acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(v03);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(bm.o());
                    int M = bm.M(8.0f);
                    acVar.setBackgroundDrawable(cyb.g0(M, M, M, M, i6, i7, i7));
                    acVar.setText(hi6.M0(2131753852, null));
                    uiVar.addView(acVar, h3f.t(-1, 48, 83, 16, 15, 16, 16));
                    vg vgVar = new vg((byte) 18);
                    njVar.setOnValueChangedListener(vgVar);
                    ojVar.setOnValueChangedListener(vgVar);
                    acVar.setOnClickListener(new wg((Object) njVar, (Object) ojVar, (Object) z39Var, (Object) akdVar, (byte) 0));
                    vy0 vy0Var = (vy0) obj;
                    vy0Var.N = uiVar;
                    vy0Var.show();
                    vy0Var.o0(v02);
                    vy0Var.H(v02);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
