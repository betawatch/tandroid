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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nc9 extends e implements a38 {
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
    public oo9 b;
    public int b0;
    public lc9 c;
    public int c0;
    public AnimatorSet d;
    public int d0;
    public final krd e;
    public boolean e0;
    public final long f;
    public boolean f0;
    public final long h;
    public final boolean n;
    public boolean r;
    public mc9 s;
    public wb2 w;
    public int x;
    public int y;

    public nc9(Bundle bundle, krd krdVar) {
        super(bundle);
        this.e = krdVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.b7));
        hashSet.add(Integer.valueOf(ord.a7));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        long j = this.f;
        long j2 = this.h;
        String p = c58.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new kc9(this, p));
        krd krdVar = this.e;
        wb2 wb2Var = new wb2(context, null, false, krdVar);
        this.w = wb2Var;
        wb2Var.setOccupyStatusBar(!an.S1());
        if (j >= 0) {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 != null) {
                this.w.setUserAvatar(b2);
                this.simpleActionBar.setTitle(b03.m(0, b2.first_name, b2.last_name));
            }
        } else if (j2 != 0) {
            TLRPC.TL_forumTopic g = getMessagesController().m4.g(-j, j2);
            jx4.p(this.w.getAvatarImageView(), g, false, true, krdVar);
            this.simpleActionBar.setTitle(g.title);
        } else {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
            this.w.setChatAvatar(O0);
            this.simpleActionBar.setTitle(O0.title);
        }
        n4b n4bVar = this.simpleActionBar;
        if (this.n) {
            n4bVar.setSubtitle(qo6.M0(2131747460, null));
            this.simpleActionBar.D(1, qo6.M0(2131745508, null), null, null);
        } else {
            n4bVar.setSubtitle(qo6.M0(2131751607, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.z1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, tzg.c(-1.0f, -1));
        oo9 oo9Var2 = this.b;
        lc9 lc9Var = new lc9(this, context);
        this.c = lc9Var;
        oo9Var2.setAdapter(lc9Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new yt((byte) 14));
        this.b.setOnItemClickListener(new ht((a38) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final krd getResourceProvider() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        be2 be2Var = new be2(this, (byte) 7);
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.G6));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.H6));
        arrayList.add(new ssd(this.b, 0, new Class[]{ife.class}, new String[]{"statusColor"}, (Drawable[]) null, be2Var, ord.s6));
        arrayList.add(new ssd(this.b, 0, new Class[]{ife.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, be2Var, ord.h6));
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
            str = i == 13 ? uri.equals(Settings.System.DEFAULT_RINGTONE_URI) ? qo6.M0(2131751522, null) : ringtone.getTitle(getParentActivity()) : uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? qo6.M0(2131744807, null) : ringtone.getTitle(getParentActivity());
            ringtone.stop();
        }
        SharedPreferences.Editor edit = kq7.w1(this.currentAccount).c4.edit();
        String p = c58.p(this.f, this.h, false);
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
        lc9 lc9Var = this.c;
        if (lc9Var != null) {
            lc9Var.g(i == 13 ? this.V : this.K);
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
        if (dm3.D(j)) {
            ArrayList arrayList = getMediaDataController().m1;
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                }
                TLRPC.Peer peer = ((t9c) arrayList.get(i2)).peer;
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
        if (dm3.B(j)) {
            this.J = -1;
        } else {
            int i4 = this.d0;
            this.d0 = i4 + 1;
            this.J = i4;
            if (dm3.D(j)) {
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.T = i5;
            }
        }
        int i6 = this.d0;
        this.K = i6;
        this.d0 = i6 + 2;
        this.L = i6 + 1;
        if (dm3.y(j)) {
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
        if (dm3.y(j)) {
            TLRPC.Chat O0 = kq7.w1(this.currentAccount).O0(Long.valueOf(-j));
            if (yg2.T(O0) && !O0.megagroup) {
                z = true;
                if (!dm3.B(j) || z) {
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
                if (dm3.D(j)) {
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
                boolean x = c58.n(this.currentAccount).x(this.f, null, false, false);
                if (z2) {
                    SharedPreferences sharedPreferences = kq7.w1(this.currentAccount).c4;
                    String p = c58.p(j, j2, false);
                    boolean contains = sharedPreferences.contains("notify2_" + p);
                    int g = qz6.g("notify2_", p, sharedPreferences, 0);
                    if (g == 0) {
                        if (contains) {
                            this.r = true;
                        } else {
                            this.r = c58.n(this.currentAccount).x(this.f, null, false, false);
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
                e38.f(this.currentAccount).b(this, e38.h0);
                return super.onFragmentCreate();
            }
        }
        z = false;
        if (dm3.B(j)) {
        }
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.S = -1;
        if (dm3.D(j)) {
        }
        int i112 = this.d0;
        this.Y = i112;
        this.Z = i112 + 1;
        int i122 = i112 + 3;
        this.d0 = i122;
        this.a0 = i112 + 2;
        if (z2) {
        }
        boolean x2 = c58.n(this.currentAccount).x(this.f, null, false, false);
        if (z2) {
        }
        e38.f(this.currentAccount).b(this, e38.h0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.f0) {
            String p = c58.p(this.f, this.h, false);
            kq7.w1(this.currentAccount).c4.edit().putBoolean("custom_" + p, true).apply();
        }
        e38.f(this.currentAccount).n(this, e38.h0);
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
            mk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        an.F2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, tzg.e(42, 42, 53));
        }
        an.A3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - an.M(42.0f)) / 2) + this.mSystemInsets.b, an.M(6.0f), 0);
    }

    public final void u0(String str) {
        this.f0 = true;
        kq7.w1(this.currentAccount).c4.edit().putBoolean("custom_" + str, false).remove("notify2_" + str).apply();
        finishFragment();
        mc9 mc9Var = this.s;
        if (mc9Var != null) {
            mc9Var.m();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, int i2, String str) {
        kq7.w1(this.currentAccount).c4.edit().putInt("smart_max_count_" + str, i).putInt("smart_delay_" + str, i2).apply();
        lc9 lc9Var = this.c;
        if (lc9Var != null) {
            lc9Var.g(this.M);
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
            krd krdVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
                String M0 = qo6.M0(2131745663, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131745664, null);
                alertDialog$Builder.j(qo6.M0(2131745679, null), new ic9(this, str));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                showDialog(dfVar);
                TextView textView = (TextView) dfVar.d(-1);
                if (textView != null) {
                    qsd.X(textView, ord.k7, null);
                    return;
                }
                return;
            }
            if (i == this.K) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new v58(bundle, krdVar));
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
                    SharedPreferences sharedPreferences = kq7.w1(this.currentAccount).c4;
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
                    mk4.g(e, true);
                    return;
                }
            }
            if (i == this.L) {
                Activity parentActivity = getParentActivity();
                final Object[] objArr = null == true ? 1 : 0;
                Runnable runnable = new Runnable(this) { // from class: jc9
                    public final /* synthetic */ nc9 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr;
                        nc9 nc9Var = this.b;
                        switch (b2) {
                            case 0:
                                lc9 lc9Var = nc9Var.c;
                                if (lc9Var != null) {
                                    lc9Var.g(nc9Var.L);
                                    break;
                                }
                                break;
                            case 1:
                                lc9 lc9Var2 = nc9Var.c;
                                if (lc9Var2 != null) {
                                    lc9Var2.g(nc9Var.W);
                                    break;
                                }
                                break;
                            case 2:
                                lc9 lc9Var3 = nc9Var.c;
                                if (lc9Var3 != null) {
                                    lc9Var3.g(nc9Var.N);
                                    break;
                                }
                                break;
                            default:
                                lc9 lc9Var4 = nc9Var.c;
                                if (lc9Var4 != null) {
                                    lc9Var4.g(nc9Var.Z);
                                    break;
                                }
                                break;
                        }
                    }
                };
                Pattern pattern = dl.a;
                long j = this.f;
                showDialog(dl.V(parentActivity, j, this.h, j != 0 ? qz6.m(j, "vibrate_") : "vibrate_messages", runnable, this.e));
                return;
            }
            final byte b2 = 3;
            if (i == this.I) {
                lod lodVar = (lod) view;
                boolean z = !lodVar.e.h;
                this.r = z;
                lodVar.setChecked(z);
                int childCount = this.b.getChildCount();
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < childCount; i3++) {
                    yn9 yn9Var = (yn9) this.b.W(this.b.getChildAt(i3));
                    int i4 = yn9Var.f;
                    View view2 = yn9Var.a;
                    int b3 = yn9Var.b();
                    if (b3 != this.I && b3 != this.b0) {
                        if (i4 == 0) {
                            ((or5) view2).a(arrayList, this.r);
                        } else if (i4 == 1) {
                            ((fqd) view2).a(arrayList, this.r);
                        } else if (i4 == 2) {
                            ((xod) view2).c(arrayList, this.r);
                        } else if (i4 == 3) {
                            ((nod) view2).a(arrayList, this.r);
                        } else if (i4 == 4) {
                            ((xj9) view2).b(arrayList, this.r);
                        } else if (i4 == 7 && b3 == this.J) {
                            ((lod) view2).e(arrayList, this.r);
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
                this.d.addListener(new e59(this, b2));
                this.d.setDuration(150L);
                this.d.start();
                return;
            }
            if (i == this.J) {
                lod lodVar2 = (lod) view;
                Switch r3 = lodVar2.e;
                kq7.w1(this.currentAccount).c4.edit().putBoolean(w50.i("content_preview_", str), !r3.h).apply();
                lodVar2.setChecked(!r3.h);
                return;
            }
            if (i == this.W) {
                showDialog(dl.V(getParentActivity(), this.f, this.h, w50.i("calls_vibrate_", str), new Runnable(this) { // from class: jc9
                    public final /* synthetic */ nc9 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b;
                        nc9 nc9Var = this.b;
                        switch (b22) {
                            case 0:
                                lc9 lc9Var = nc9Var.c;
                                if (lc9Var != null) {
                                    lc9Var.g(nc9Var.L);
                                    break;
                                }
                                break;
                            case 1:
                                lc9 lc9Var2 = nc9Var.c;
                                if (lc9Var2 != null) {
                                    lc9Var2.g(nc9Var.W);
                                    break;
                                }
                                break;
                            case 2:
                                lc9 lc9Var3 = nc9Var.c;
                                if (lc9Var3 != null) {
                                    lc9Var3.g(nc9Var.N);
                                    break;
                                }
                                break;
                            default:
                                lc9 lc9Var4 = nc9Var.c;
                                if (lc9Var4 != null) {
                                    lc9Var4.g(nc9Var.Z);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i == this.N) {
                showDialog(dl.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: jc9
                    public final /* synthetic */ nc9 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = r2;
                        nc9 nc9Var = this.b;
                        switch (b22) {
                            case 0:
                                lc9 lc9Var = nc9Var.c;
                                if (lc9Var != null) {
                                    lc9Var.g(nc9Var.L);
                                    break;
                                }
                                break;
                            case 1:
                                lc9 lc9Var2 = nc9Var.c;
                                if (lc9Var2 != null) {
                                    lc9Var2.g(nc9Var.W);
                                    break;
                                }
                                break;
                            case 2:
                                lc9 lc9Var3 = nc9Var.c;
                                if (lc9Var3 != null) {
                                    lc9Var3.g(nc9Var.N);
                                    break;
                                }
                                break;
                            default:
                                lc9 lc9Var4 = nc9Var.c;
                                if (lc9Var4 != null) {
                                    lc9Var4.g(nc9Var.Z);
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
                        showDialog(dl.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: jc9
                            public final /* synthetic */ nc9 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                nc9 nc9Var = this.b;
                                switch (b22) {
                                    case 0:
                                        lc9 lc9Var = nc9Var.c;
                                        if (lc9Var != null) {
                                            lc9Var.g(nc9Var.L);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        lc9 lc9Var2 = nc9Var.c;
                                        if (lc9Var2 != null) {
                                            lc9Var2.g(nc9Var.W);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        lc9 lc9Var3 = nc9Var.c;
                                        if (lc9Var3 != null) {
                                            lc9Var3.g(nc9Var.N);
                                            break;
                                        }
                                        break;
                                    default:
                                        lc9 lc9Var4 = nc9Var.c;
                                        if (lc9Var4 != null) {
                                            lc9Var4.g(nc9Var.Z);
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
                    kq7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 1).apply();
                    ((xj9) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((xj9) findViewWithTag).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.R) {
                    kq7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 2).apply();
                    ((xj9) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((xj9) findViewWithTag2).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.T) {
                    lod lodVar3 = (lod) view;
                    boolean z2 = lodVar3.e.h;
                    boolean z3 = !z2;
                    lodVar3.setChecked(z3);
                    SharedPreferences.Editor edit = kq7.w1(this.currentAccount).c4.edit();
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
                SharedPreferences sharedPreferences2 = kq7.w1(this.currentAccount).c4;
                int g = qz6.g("smart_max_count_", str, sharedPreferences2, 2);
                int g2 = qz6.g("smart_delay_", str, sharedPreferences2, e38.J2);
                r9 = g != 0 ? g : (byte) 2;
                Activity parentActivity2 = getParentActivity();
                ic9 ic9Var = new ic9(this, str);
                Pattern pattern2 = dl.a;
                if (parentActivity2 != null) {
                    int i5 = ord.d5;
                    if (krdVar != null) {
                        v0 = krdVar.f(i5);
                        v02 = krdVar.f(ord.b5);
                        krdVar.f(ord.sj);
                        krdVar.f(ord.wj);
                        krdVar.f(ord.y8);
                        krdVar.f(ord.A8);
                        krdVar.f(ord.c6);
                        v03 = krdVar.f(ord.Bi);
                        v04 = krdVar.f(ord.xi);
                        v05 = krdVar.f(ord.zi);
                    } else {
                        v0 = ord.v0(null, i5, false);
                        v02 = ord.v0(null, ord.b5, false);
                        ord.v0(null, ord.sj, false);
                        ord.v0(null, ord.wj, false);
                        ord.v0(null, ord.y8, false);
                        ord.v0(null, ord.A8, false);
                        ord.v0(null, ord.c6, false);
                        v03 = ord.v0(null, ord.Bi, false);
                        v04 = ord.v0(null, ord.xi, false);
                        v05 = ord.v0(null, ord.zi, false);
                    }
                    int i6 = v04;
                    int i7 = v05;
                    mgf mgfVar = new mgf(parentActivity2, krdVar);
                    Object obj = mgfVar.b;
                    ((d01) obj).x0 = false;
                    nk nkVar = new nk(parentActivity2, krdVar);
                    nkVar.setMinValue(0);
                    nkVar.setMaxValue(10);
                    nkVar.setTextColor(v0);
                    nkVar.setValue(r9 - 1);
                    nkVar.setWrapSelectorWheel(false);
                    nkVar.setFormatter(new le3((byte) 29));
                    ok okVar = new ok(parentActivity2, krdVar);
                    okVar.setMinValue(0);
                    okVar.setMaxValue(10);
                    okVar.setTextColor(v0);
                    okVar.setValue((g2 / 60) - 1);
                    okVar.setWrapSelectorWheel(false);
                    okVar.setFormatter(new vh((byte) 0));
                    c68 c68Var = new c68(parentActivity2, krdVar);
                    c68Var.setMinValue(0);
                    c68Var.setMaxValue(0);
                    c68Var.setTextColor(v0);
                    c68Var.setValue(0);
                    c68Var.setWrapSelectorWheel(false);
                    c68Var.setFormatter(new vh((byte) 1));
                    uj ujVar = new uj(parentActivity2, nkVar, okVar, c68Var, (byte) 5);
                    ujVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(parentActivity2);
                    ujVar.addView(frameLayout, tzg.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(parentActivity2);
                    textView2.setText(qo6.M0(2131747686, null));
                    textView2.setTextColor(v0);
                    sw2.t(textView2, 1, 20.0f);
                    frameLayout.addView(textView2, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new s8((byte) 5));
                    LinearLayout linearLayout = new LinearLayout(parentActivity2);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    ujVar.addView(linearLayout, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    ac acVar = new ac(parentActivity2, (byte) 5);
                    linearLayout.addView(nkVar, tzg.l(0.4f, 0, e38.s4));
                    linearLayout.addView(c68Var, tzg.p(0, -2, 0.2f, 16));
                    linearLayout.addView(okVar, tzg.l(0.4f, 0, e38.s4));
                    acVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(v03);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(an.o());
                    int M = an.M(8.0f);
                    acVar.setBackgroundDrawable(ord.h0(M, M, M, M, i6, i7, i7));
                    acVar.setText(qo6.M0(2131753820, null));
                    ujVar.addView(acVar, tzg.t(-1, 48, 83, 16, 15, 16, 16));
                    vh vhVar = new vh((byte) 19);
                    nkVar.setOnValueChangedListener(vhVar);
                    okVar.setOnValueChangedListener(vhVar);
                    acVar.setOnClickListener(new wh((Object) nkVar, (Object) okVar, (Object) ic9Var, (Object) mgfVar, (byte) 0));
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
