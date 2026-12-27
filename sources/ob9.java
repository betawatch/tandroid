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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ob9 extends e implements m28 {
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
    public pn9 b;
    public int b0;
    public mb9 c;
    public int c0;
    public AnimatorSet d;
    public int d0;
    public final bqd e;
    public boolean e0;
    public final long f;
    public boolean f0;
    public final long h;
    public final boolean n;
    public boolean r;
    public nb9 s;
    public vb2 w;
    public int x;
    public int y;

    public ob9(Bundle bundle, bqd bqdVar) {
        super(bundle);
        this.e = bqdVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.b7));
        hashSet.add(Integer.valueOf(fqd.a7));
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.C6));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.m8));
        hashSet.add(Integer.valueOf(fqd.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        long j = this.f;
        long j2 = this.h;
        String p = o48.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new lb9(this, p));
        bqd bqdVar = this.e;
        vb2 vb2Var = new vb2(context, null, false, bqdVar);
        this.w = vb2Var;
        vb2Var.setOccupyStatusBar(!an.S1());
        if (j >= 0) {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 != null) {
                this.w.setUserAvatar(b2);
                this.simpleActionBar.setTitle(a03.m(0, b2.first_name, b2.last_name));
            }
        } else if (j2 != 0) {
            TLRPC.TL_forumTopic g = getMessagesController().m4.g(-j, j2);
            ix4.p(this.w.getAvatarImageView(), g, false, true, bqdVar);
            this.simpleActionBar.setTitle(g.title);
        } else {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
            this.w.setChatAvatar(O0);
            this.simpleActionBar.setTitle(O0.title);
        }
        o3b o3bVar = this.simpleActionBar;
        if (this.n) {
            o3bVar.setSubtitle(oo6.M0(2131747460, null));
            this.simpleActionBar.D(1, oo6.M0(2131745508, null), null, null);
        } else {
            o3bVar.setSubtitle(oo6.M0(2131751607, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        pn9 pn9Var = new pn9(context, null);
        this.b = pn9Var;
        pn9Var.z1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, hyg.c(-1.0f, -1));
        pn9 pn9Var2 = this.b;
        mb9 mb9Var = new mb9(this, context);
        this.c = mb9Var;
        pn9Var2.setAdapter(mb9Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new yt((byte) 14));
        this.b.setOnItemClickListener(new ht((m28) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bqd getResourceProvider() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ae2 ae2Var = new ae2(this, (byte) 7);
        arrayList.add(new jrd(this.b, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.G6));
        arrayList.add(new jrd(this.b, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.H6));
        arrayList.add(new jrd(this.b, 0, new Class[]{wde.class}, new String[]{"statusColor"}, (Drawable[]) null, ae2Var, fqd.s6));
        arrayList.add(new jrd(this.b, 0, new Class[]{wde.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ae2Var, fqd.h6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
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
            str = i == 13 ? uri.equals(Settings.System.DEFAULT_RINGTONE_URI) ? oo6.M0(2131751522, null) : ringtone.getTitle(getParentActivity()) : uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? oo6.M0(2131744807, null) : ringtone.getTitle(getParentActivity());
            ringtone.stop();
        }
        SharedPreferences.Editor edit = wp7.w1(this.currentAccount).c4.edit();
        String p = o48.p(this.f, this.h, false);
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
        mb9 mb9Var = this.c;
        if (mb9Var != null) {
            mb9Var.g(i == 13 ? this.V : this.K);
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
        if (cm3.D(j)) {
            ArrayList arrayList = getMediaDataController().m1;
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                }
                TLRPC.Peer peer = ((l8c) arrayList.get(i2)).peer;
                if ((peer instanceof TLRPC.TL_peerUser) && peer.user_id == j) {
                    this.e0 = i2 < 5;
                } else {
                    i2++;
                }
            }
        }
        this.d0 = 0;
        boolean z2 = this.n;
        if (z2) {
            this.y = 0;
            this.d0 = 2;
            this.H = 1;
            i = 2;
        } else {
            this.y = -1;
            this.H = -1;
            i = 0;
        }
        int i3 = i + 1;
        this.d0 = i3;
        this.x = i;
        long j2 = this.h;
        if (z2 || j2 != 0) {
            this.d0 = i + 2;
            this.I = i3;
        } else {
            this.I = -1;
        }
        this.T = -1;
        if (cm3.B(j)) {
            this.J = -1;
        } else {
            int i4 = this.d0;
            this.d0 = i4 + 1;
            this.J = i4;
            if (cm3.D(j)) {
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.T = i5;
            }
        }
        int i6 = this.d0;
        this.K = i6;
        this.d0 = i6 + 2;
        this.L = i6 + 1;
        if (cm3.y(j)) {
            int i7 = this.d0;
            this.d0 = i7 + 1;
            this.M = i7;
        } else {
            this.M = -1;
        }
        int i8 = this.d0;
        this.N = i8;
        this.d0 = i8 + 2;
        this.O = i8 + 1;
        if (cm3.y(j)) {
            TLRPC.Chat O0 = wp7.w1(this.currentAccount).O0(Long.valueOf(-j));
            if (xg2.T(O0) && !O0.megagroup) {
                z = true;
                if (!cm3.B(j) || z) {
                    this.P = -1;
                    this.Q = -1;
                    this.R = -1;
                    this.S = -1;
                } else {
                    int i9 = this.d0;
                    this.P = i9;
                    this.Q = i9 + 1;
                    this.R = i9 + 2;
                    this.d0 = i9 + 4;
                    this.S = i9 + 3;
                }
                if (cm3.D(j)) {
                    this.U = -1;
                    this.W = -1;
                    this.V = -1;
                    this.X = -1;
                } else {
                    int i10 = this.d0;
                    this.U = i10;
                    this.W = i10 + 1;
                    this.V = i10 + 2;
                    this.d0 = i10 + 4;
                    this.X = i10 + 3;
                }
                int i11 = this.d0;
                this.Y = i11;
                this.Z = i11 + 1;
                int i12 = i11 + 3;
                this.d0 = i12;
                this.a0 = i11 + 2;
                if (z2) {
                    this.b0 = i12;
                    this.d0 = i11 + 5;
                    this.c0 = i11 + 4;
                } else {
                    this.b0 = -1;
                    this.c0 = -1;
                }
                boolean x = o48.n(this.currentAccount).x(this.f, null, false, false);
                if (z2) {
                    SharedPreferences sharedPreferences = wp7.w1(this.currentAccount).c4;
                    String p = o48.p(j, j2, false);
                    boolean contains = sharedPreferences.contains("notify2_" + p);
                    int g = cz6.g("notify2_", p, sharedPreferences, 0);
                    if (g == 0) {
                        if (contains) {
                            this.r = true;
                        } else {
                            this.r = o48.n(this.currentAccount).x(this.f, null, false, false);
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
                q28.f(this.currentAccount).b(this, q28.h0);
                return super.onFragmentCreate();
            }
        }
        z = false;
        if (cm3.B(j)) {
        }
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.S = -1;
        if (cm3.D(j)) {
        }
        int i112 = this.d0;
        this.Y = i112;
        this.Z = i112 + 1;
        int i122 = i112 + 3;
        this.d0 = i122;
        this.a0 = i112 + 2;
        if (z2) {
        }
        boolean x2 = o48.n(this.currentAccount).x(this.f, null, false, false);
        if (z2) {
        }
        q28.f(this.currentAccount).b(this, q28.h0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.f0) {
            String p = o48.p(this.f, this.h, false);
            wp7.w1(this.currentAccount).c4.edit().putBoolean("custom_" + p, true).apply();
        }
        q28.f(this.currentAccount).n(this, q28.h0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        an.A3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - an.M(42.0f)) / 2) + this.mSystemInsets.b, an.M(6.0f), 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        an.F2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, hyg.e(42, 42, 53));
        }
        an.A3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - an.M(42.0f)) / 2) + this.mSystemInsets.b, an.M(6.0f), 0);
    }

    public final void u0(String str) {
        this.f0 = true;
        wp7.w1(this.currentAccount).c4.edit().putBoolean("custom_" + str, false).remove("notify2_" + str).apply();
        finishFragment();
        nb9 nb9Var = this.s;
        if (nb9Var != null) {
            nb9Var.m();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, int i2, String str) {
        wp7.w1(this.currentAccount).c4.edit().putInt("smart_max_count_" + str, i).putInt("smart_delay_" + str, i2).apply();
        mb9 mb9Var = this.c;
        if (mb9Var != null) {
            mb9Var.g(this.M);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w0(Context context, String str, View view, int i) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (view.isEnabled()) {
            int i2 = this.b0;
            bqd bqdVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, context);
                String M0 = oo6.M0(2131745663, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = oo6.M0(2131745664, null);
                alertDialog$Builder.j(oo6.M0(2131745679, null), new jb9(this, str));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                showDialog(dfVar);
                TextView textView = (TextView) dfVar.d(-1);
                if (textView != null) {
                    hrd.X(textView, fqd.k7, null);
                    return;
                }
                return;
            }
            if (i == this.K) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new h58(bundle, bqdVar));
                return;
            }
            final byte b = 1;
            if (i == this.V) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = wp7.w1(this.currentAccount).c4;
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
                    lk4.g(e, true);
                    return;
                }
            }
            if (i == this.L) {
                Activity parentActivity = getParentActivity();
                final Object[] objArr = null == true ? 1 : 0;
                Runnable runnable = new Runnable(this) { // from class: kb9
                    public final /* synthetic */ ob9 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr;
                        ob9 ob9Var = this.b;
                        switch (b2) {
                            case 0:
                                mb9 mb9Var = ob9Var.c;
                                if (mb9Var != null) {
                                    mb9Var.g(ob9Var.L);
                                    break;
                                }
                                break;
                            case 1:
                                mb9 mb9Var2 = ob9Var.c;
                                if (mb9Var2 != null) {
                                    mb9Var2.g(ob9Var.W);
                                    break;
                                }
                                break;
                            case 2:
                                mb9 mb9Var3 = ob9Var.c;
                                if (mb9Var3 != null) {
                                    mb9Var3.g(ob9Var.N);
                                    break;
                                }
                                break;
                            default:
                                mb9 mb9Var4 = ob9Var.c;
                                if (mb9Var4 != null) {
                                    mb9Var4.g(ob9Var.Z);
                                    break;
                                }
                                break;
                        }
                    }
                };
                Pattern pattern = dl.a;
                long j = this.f;
                showDialog(dl.V(parentActivity, j, this.h, j != 0 ? cz6.m(j, "vibrate_") : "vibrate_messages", runnable, this.e));
                return;
            }
            final byte b2 = 3;
            if (i == this.I) {
                cnd cndVar = (cnd) view;
                boolean z = !cndVar.e.h;
                this.r = z;
                cndVar.setChecked(z);
                int childCount = this.b.getChildCount();
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < childCount; i3++) {
                    zm9 zm9Var = (zm9) this.b.W(this.b.getChildAt(i3));
                    int i4 = zm9Var.f;
                    View view2 = zm9Var.a;
                    int b3 = zm9Var.b();
                    if (b3 != this.I && b3 != this.b0) {
                        if (i4 == 0) {
                            ((mr5) view2).a(arrayList, this.r);
                        } else if (i4 == 1) {
                            ((wod) view2).a(arrayList, this.r);
                        } else if (i4 == 2) {
                            ((ond) view2).c(arrayList, this.r);
                        } else if (i4 == 3) {
                            ((end) view2).a(arrayList, this.r);
                        } else if (i4 == 4) {
                            ((xi9) view2).b(arrayList, this.r);
                        } else if (i4 == 7 && b3 == this.J) {
                            ((cnd) view2).e(arrayList, this.r);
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
                this.d.addListener(new f49(this, b2));
                this.d.setDuration(150L);
                this.d.start();
                return;
            }
            if (i == this.J) {
                cnd cndVar2 = (cnd) view;
                Switch r3 = cndVar2.e;
                wp7.w1(this.currentAccount).c4.edit().putBoolean(w50.i("content_preview_", str), !r3.h).apply();
                cndVar2.setChecked(!r3.h);
                return;
            }
            if (i == this.W) {
                showDialog(dl.V(getParentActivity(), this.f, this.h, w50.i("calls_vibrate_", str), new Runnable(this) { // from class: kb9
                    public final /* synthetic */ ob9 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b;
                        ob9 ob9Var = this.b;
                        switch (b22) {
                            case 0:
                                mb9 mb9Var = ob9Var.c;
                                if (mb9Var != null) {
                                    mb9Var.g(ob9Var.L);
                                    break;
                                }
                                break;
                            case 1:
                                mb9 mb9Var2 = ob9Var.c;
                                if (mb9Var2 != null) {
                                    mb9Var2.g(ob9Var.W);
                                    break;
                                }
                                break;
                            case 2:
                                mb9 mb9Var3 = ob9Var.c;
                                if (mb9Var3 != null) {
                                    mb9Var3.g(ob9Var.N);
                                    break;
                                }
                                break;
                            default:
                                mb9 mb9Var4 = ob9Var.c;
                                if (mb9Var4 != null) {
                                    mb9Var4.g(ob9Var.Z);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i == this.N) {
                showDialog(dl.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: kb9
                    public final /* synthetic */ ob9 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = r2;
                        ob9 ob9Var = this.b;
                        switch (b22) {
                            case 0:
                                mb9 mb9Var = ob9Var.c;
                                if (mb9Var != null) {
                                    mb9Var.g(ob9Var.L);
                                    break;
                                }
                                break;
                            case 1:
                                mb9 mb9Var2 = ob9Var.c;
                                if (mb9Var2 != null) {
                                    mb9Var2.g(ob9Var.W);
                                    break;
                                }
                                break;
                            case 2:
                                mb9 mb9Var3 = ob9Var.c;
                                if (mb9Var3 != null) {
                                    mb9Var3.g(ob9Var.N);
                                    break;
                                }
                                break;
                            default:
                                mb9 mb9Var4 = ob9Var.c;
                                if (mb9Var4 != null) {
                                    mb9Var4.g(ob9Var.Z);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i != this.M) {
                if (i == this.Z) {
                    if (getParentActivity() != null) {
                        showDialog(dl.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: kb9
                            public final /* synthetic */ ob9 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                ob9 ob9Var = this.b;
                                switch (b22) {
                                    case 0:
                                        mb9 mb9Var = ob9Var.c;
                                        if (mb9Var != null) {
                                            mb9Var.g(ob9Var.L);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        mb9 mb9Var2 = ob9Var.c;
                                        if (mb9Var2 != null) {
                                            mb9Var2.g(ob9Var.W);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        mb9 mb9Var3 = ob9Var.c;
                                        if (mb9Var3 != null) {
                                            mb9Var3.g(ob9Var.N);
                                            break;
                                        }
                                        break;
                                    default:
                                        mb9 mb9Var4 = ob9Var.c;
                                        if (mb9Var4 != null) {
                                            mb9Var4.g(ob9Var.Z);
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
                if (i == this.Q) {
                    wp7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 1).apply();
                    ((xi9) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((xi9) findViewWithTag).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.R) {
                    wp7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 2).apply();
                    ((xi9) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((xi9) findViewWithTag2).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.T) {
                    cnd cndVar3 = (cnd) view;
                    boolean z2 = cndVar3.e.h;
                    boolean z3 = !z2;
                    cndVar3.setChecked(z3);
                    SharedPreferences.Editor edit = wp7.w1(this.currentAccount).c4.edit();
                    if (!this.e0 || z2) {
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
                SharedPreferences sharedPreferences2 = wp7.w1(this.currentAccount).c4;
                int g = cz6.g("smart_max_count_", str, sharedPreferences2, 2);
                int g2 = cz6.g("smart_delay_", str, sharedPreferences2, q28.J2);
                r9 = g != 0 ? g : (byte) 2;
                Activity parentActivity2 = getParentActivity();
                jb9 jb9Var = new jb9(this, str);
                Pattern pattern2 = dl.a;
                if (parentActivity2 != null) {
                    int i5 = fqd.d5;
                    if (bqdVar != null) {
                        v0 = bqdVar.f(i5);
                        v02 = bqdVar.f(fqd.b5);
                        bqdVar.f(fqd.sj);
                        bqdVar.f(fqd.wj);
                        bqdVar.f(fqd.y8);
                        bqdVar.f(fqd.A8);
                        bqdVar.f(fqd.c6);
                        v03 = bqdVar.f(fqd.Bi);
                        v04 = bqdVar.f(fqd.xi);
                        v05 = bqdVar.f(fqd.zi);
                    } else {
                        v0 = fqd.v0(null, i5, false);
                        v02 = fqd.v0(null, fqd.b5, false);
                        fqd.v0(null, fqd.sj, false);
                        fqd.v0(null, fqd.wj, false);
                        fqd.v0(null, fqd.y8, false);
                        fqd.v0(null, fqd.A8, false);
                        fqd.v0(null, fqd.c6, false);
                        v03 = fqd.v0(null, fqd.Bi, false);
                        v04 = fqd.v0(null, fqd.xi, false);
                        v05 = fqd.v0(null, fqd.zi, false);
                    }
                    int i6 = v04;
                    int i7 = v05;
                    xef xefVar = new xef(parentActivity2, bqdVar);
                    Object obj = xefVar.b;
                    ((d01) obj).x0 = false;
                    nk nkVar = new nk(parentActivity2, bqdVar);
                    nkVar.setMinValue(0);
                    nkVar.setMaxValue(10);
                    nkVar.setTextColor(v0);
                    nkVar.setValue(r9 - 1);
                    nkVar.setWrapSelectorWheel(false);
                    nkVar.setFormatter(new ke3((byte) 29));
                    ok okVar = new ok(parentActivity2, bqdVar);
                    okVar.setMinValue(0);
                    okVar.setMaxValue(10);
                    okVar.setTextColor(v0);
                    okVar.setValue((g2 / 60) - 1);
                    okVar.setWrapSelectorWheel(false);
                    okVar.setFormatter(new vh((byte) 0));
                    o58 o58Var = new o58(parentActivity2, bqdVar);
                    o58Var.setMinValue(0);
                    o58Var.setMaxValue(0);
                    o58Var.setTextColor(v0);
                    o58Var.setValue(0);
                    o58Var.setWrapSelectorWheel(false);
                    o58Var.setFormatter(new vh((byte) 1));
                    uj ujVar = new uj(parentActivity2, nkVar, okVar, o58Var, (byte) 5);
                    ujVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(parentActivity2);
                    ujVar.addView(frameLayout, hyg.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(parentActivity2);
                    textView2.setText(oo6.M0(2131747686, null));
                    textView2.setTextColor(v0);
                    rw2.t(textView2, 1, 20.0f);
                    frameLayout.addView(textView2, hyg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new s8((byte) 5));
                    LinearLayout linearLayout = new LinearLayout(parentActivity2);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    ujVar.addView(linearLayout, hyg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    ac acVar = new ac(parentActivity2, (byte) 5);
                    linearLayout.addView(nkVar, hyg.l(0.4f, 0, q28.s4));
                    linearLayout.addView(o58Var, hyg.p(0, -2, 0.2f, 16));
                    linearLayout.addView(okVar, hyg.l(0.4f, 0, q28.s4));
                    acVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(v03);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(an.o());
                    int M = an.M(8.0f);
                    acVar.setBackgroundDrawable(fqd.h0(M, M, M, M, i6, i7, i7));
                    acVar.setText(oo6.M0(2131753820, null));
                    ujVar.addView(acVar, hyg.t(-1, 48, 83, 16, 15, 16, 16));
                    vh vhVar = new vh((byte) 19);
                    nkVar.setOnValueChangedListener(vhVar);
                    okVar.setOnValueChangedListener(vhVar);
                    acVar.setOnClickListener(new wh((Object) nkVar, (Object) okVar, (Object) jb9Var, (Object) xefVar, (byte) 0));
                    d01 d01Var = (d01) obj;
                    d01Var.Q = ujVar;
                    d01Var.show();
                    d01Var.p0(v02);
                    d01Var.E(v02);
                }
            }
        }
    }
}
