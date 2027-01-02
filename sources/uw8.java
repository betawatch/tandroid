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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uw8 extends e implements fq7 {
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
    public a89 b;
    public int b0;
    public st c;
    public int c0;
    public AnimatorSet d;
    public int d0;
    public final ave e;
    public boolean e0;
    public final long f;
    public boolean f0;
    public final long h;
    public final boolean n;
    public boolean r;
    public tw8 s;
    public x72 w;
    public int x;
    public int y;

    public uw8(Bundle bundle, ave aveVar) {
        super(bundle);
        this.e = aveVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.b7));
        hashSet.add(Integer.valueOf(eve.a7));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.C6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.m8));
        hashSet.add(Integer.valueOf(eve.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        long j = this.f;
        long j2 = this.h;
        String r = is7.r(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new wq1(this, r, (byte) 5));
        ave aveVar = this.e;
        x72 x72Var = new x72(context, null, false, aveVar);
        this.w = x72Var;
        x72Var.setOccupyStatusBar(!pm.S1());
        if (j >= 0) {
            w8d b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 != null) {
                this.w.setUserAvatar(b2);
                this.simpleActionBar.setTitle(wu2.m(0, b2.first_name, b2.last_name));
            }
        } else if (j2 != 0) {
            xvb g = getMessagesController().m4.g(-j, j2);
            dp4.p(this.w.getAvatarImageView(), g, false, true, aveVar);
            this.simpleActionBar.setTitle(g.title);
        } else {
            jlb O0 = getMessagesController().O0(Long.valueOf(-j));
            this.w.setChatAvatar(O0);
            this.simpleActionBar.setTitle(O0.title);
        }
        sja sjaVar = this.simpleActionBar;
        if (this.n) {
            sjaVar.setSubtitle(md6.M0(2131747427, null));
            this.simpleActionBar.D(1, md6.M0(2131745475, null), null, null);
        } else {
            sjaVar.setSubtitle(md6.M0(2131751607, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        a89 a89Var = new a89(context, null);
        this.b = a89Var;
        a89Var.z1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, f2i.c(-1.0f, -1));
        a89 a89Var2 = this.b;
        st stVar = new st((byte) 26, context, (Object) this);
        this.c = stVar;
        a89Var2.setAdapter(stVar);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new nt((byte) 14));
        this.b.setOnItemClickListener(new ws((fq7) this, context, (Object) r, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ave getResourceProvider() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        w92 w92Var = new w92(this, (byte) 7);
        arrayList.add(new hwe(this.b, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.G6));
        arrayList.add(new hwe(this.b, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.H6));
        arrayList.add(new hwe(this.b, 0, new Class[]{uhf.class}, new String[]{"statusColor"}, (Drawable[]) null, w92Var, eve.s6));
        arrayList.add(new hwe(this.b, 0, new Class[]{uhf.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, w92Var, eve.h6));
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
            str = i == 13 ? uri.equals(Settings.System.DEFAULT_RINGTONE_URI) ? md6.M0(2131751522, null) : ringtone.getTitle(getParentActivity()) : uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? md6.M0(2131744771, null) : ringtone.getTitle(getParentActivity());
            ringtone.stop();
        }
        SharedPreferences.Editor edit = rd7.w1(this.currentAccount).c4.edit();
        String r = is7.r(this.f, this.h, false);
        if (i == 12) {
            if (str != null) {
                edit.putString("sound_" + r, str);
                edit.putString("sound_path_" + r, uri.toString());
            } else {
                edit.putString("sound_" + r, "NoSound");
                edit.putString("sound_path_" + r, "NoSound");
            }
            getNotificationsController().f(this.f, this.h);
        } else if (i == 13) {
            if (str != null) {
                edit.putString("ringtone_" + r, str);
                edit.putString("ringtone_path_" + r, uri.toString());
            } else {
                edit.putString("ringtone_" + r, "NoSound");
                edit.putString("ringtone_path_" + r, "NoSound");
            }
        }
        edit.apply();
        st stVar = this.c;
        if (stVar != null) {
            stVar.g(i == 13 ? this.V : this.K);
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
        if (pth.D(j)) {
            ArrayList arrayList = getMediaDataController().m1;
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                }
                ylc ylcVar = ((z1d) arrayList.get(i2)).peer;
                if ((ylcVar instanceof umc) && ylcVar.user_id == j) {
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
        if (pth.B(j)) {
            this.J = -1;
        } else {
            int i4 = this.d0;
            this.d0 = i4 + 1;
            this.J = i4;
            if (pth.D(j)) {
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.T = i5;
            }
        }
        int i6 = this.d0;
        this.K = i6;
        this.d0 = i6 + 2;
        this.L = i6 + 1;
        if (pth.y(j)) {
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
        if (pth.y(j)) {
            jlb O0 = rd7.w1(this.currentAccount).O0(Long.valueOf(-j));
            if (lc2.T(O0) && !O0.megagroup) {
                z = true;
                if (!pth.B(j) || z) {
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
                if (pth.D(j)) {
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
                boolean A = is7.o(this.currentAccount).A(this.f, null, false, false);
                if (z2) {
                    SharedPreferences sharedPreferences = rd7.w1(this.currentAccount).c4;
                    String r = is7.r(j, j2, false);
                    boolean contains = sharedPreferences.contains("notify2_" + r);
                    int j3 = tm6.j("notify2_", r, sharedPreferences, 0);
                    if (j3 == 0) {
                        if (contains) {
                            this.r = true;
                        } else {
                            this.r = is7.o(this.currentAccount).A(this.f, null, false, false);
                        }
                    } else if (j3 == 1) {
                        this.r = true;
                    } else if (j3 == 2) {
                        this.r = false;
                    } else {
                        this.r = false;
                    }
                } else {
                    this.r = !A;
                }
                jq7.f(this.currentAccount).b(this, jq7.h0);
                return super.onFragmentCreate();
            }
        }
        z = false;
        if (pth.B(j)) {
        }
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.S = -1;
        if (pth.D(j)) {
        }
        int i112 = this.d0;
        this.Y = i112;
        this.Z = i112 + 1;
        int i122 = i112 + 3;
        this.d0 = i122;
        this.a0 = i112 + 2;
        if (z2) {
        }
        boolean A2 = is7.o(this.currentAccount).A(this.f, null, false, false);
        if (z2) {
        }
        jq7.f(this.currentAccount).b(this, jq7.h0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.f0) {
            String r = is7.r(this.f, this.h, false);
            rd7.w1(this.currentAccount).c4.edit().putBoolean("custom_" + r, true).apply();
        }
        jq7.f(this.currentAccount).n(this, jq7.h0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        pm.A3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - pm.M(42.0f)) / 2) + this.mSystemInsets.b, pm.M(6.0f), 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        pm.F2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, f2i.e(42, 42, 53));
        }
        pm.A3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - pm.M(42.0f)) / 2) + this.mSystemInsets.b, pm.M(6.0f), 0);
    }

    public final void u0(String str) {
        this.f0 = true;
        rd7.w1(this.currentAccount).c4.edit().putBoolean("custom_" + str, false).remove("notify2_" + str).apply();
        finishFragment();
        tw8 tw8Var = this.s;
        if (tw8Var != null) {
            tw8Var.y();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, int i2, String str) {
        rd7.w1(this.currentAccount).c4.edit().putInt("smart_max_count_" + str, i).putInt("smart_delay_" + str, i2).apply();
        st stVar = this.c;
        if (stVar != null) {
            stVar.g(this.M);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w0(Context context, String str, View view, int i) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        byte b;
        if (view.isEnabled()) {
            int i2 = this.b0;
            ave aveVar = this.e;
            int i3 = 0;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
                String M0 = md6.M0(2131745630, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.M0(2131745631, null);
                alertDialog$Builder.j(md6.M0(2131745646, null), new rw8(this, str));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    fwe.X(textView, eve.k7, null);
                    return;
                }
                return;
            }
            if (i == this.K) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new zs7(bundle, aveVar));
                return;
            }
            final byte b2 = 1;
            if (i == this.V) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = rd7.w1(this.currentAccount).c4;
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
                    xc4.g(e, true);
                    return;
                }
            }
            if (i == this.L) {
                Activity parentActivity = getParentActivity();
                final Object[] objArr = null == true ? 1 : 0;
                Runnable runnable = new Runnable(this) { // from class: sw8
                    public final /* synthetic */ uw8 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = objArr;
                        uw8 uw8Var = this.b;
                        switch (b3) {
                            case 0:
                                st stVar = uw8Var.c;
                                if (stVar != null) {
                                    stVar.g(uw8Var.L);
                                    break;
                                }
                                break;
                            case 1:
                                st stVar2 = uw8Var.c;
                                if (stVar2 != null) {
                                    stVar2.g(uw8Var.W);
                                    break;
                                }
                                break;
                            case 2:
                                st stVar3 = uw8Var.c;
                                if (stVar3 != null) {
                                    stVar3.g(uw8Var.N);
                                    break;
                                }
                                break;
                            default:
                                st stVar4 = uw8Var.c;
                                if (stVar4 != null) {
                                    stVar4.g(uw8Var.Z);
                                    break;
                                }
                                break;
                        }
                    }
                };
                Pattern pattern = sk.a;
                long j = this.f;
                showDialog(sk.V(parentActivity, j, this.h, j != 0 ? tm6.o(j, "vibrate_") : "vibrate_messages", runnable, this.e));
                return;
            }
            final byte b3 = 3;
            if (i == this.I) {
                ase aseVar = (ase) view;
                boolean z = !aseVar.e.h;
                this.r = z;
                aseVar.setChecked(z);
                int childCount = this.b.getChildCount();
                ArrayList arrayList = new ArrayList();
                while (true) {
                    b = 4;
                    if (i3 >= childCount) {
                        break;
                    }
                    k79 k79Var = (k79) this.b.W(this.b.getChildAt(i3));
                    int i4 = k79Var.f;
                    View view2 = k79Var.a;
                    int b4 = k79Var.b();
                    if (b4 != this.I && b4 != this.b0) {
                        if (i4 == 0) {
                            ((bh5) view2).a(arrayList, this.r);
                        } else if (i4 == 1) {
                            ((tte) view2).a(arrayList, this.r);
                        } else if (i4 == 2) {
                            ((mse) view2).c(arrayList, this.r);
                        } else if (i4 == 3) {
                            ((cse) view2).a(arrayList, this.r);
                        } else if (i4 == 4) {
                            ((t39) view2).b(arrayList, this.r);
                        } else if (i4 == 7 && b4 == this.J) {
                            ((ase) view2).e(arrayList, this.r);
                        }
                    }
                    i3++;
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
                this.d.addListener(new yp8(this, b));
                this.d.setDuration(150L);
                this.d.start();
                return;
            }
            if (i == this.J) {
                ase aseVar2 = (ase) view;
                Switch r3 = aseVar2.e;
                rd7.w1(this.currentAccount).c4.edit().putBoolean(b50.i("content_preview_", str), !r3.h).apply();
                aseVar2.setChecked(!r3.h);
                return;
            }
            if (i == this.W) {
                showDialog(sk.V(getParentActivity(), this.f, this.h, b50.i("calls_vibrate_", str), new Runnable(this) { // from class: sw8
                    public final /* synthetic */ uw8 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b2;
                        uw8 uw8Var = this.b;
                        switch (b32) {
                            case 0:
                                st stVar = uw8Var.c;
                                if (stVar != null) {
                                    stVar.g(uw8Var.L);
                                    break;
                                }
                                break;
                            case 1:
                                st stVar2 = uw8Var.c;
                                if (stVar2 != null) {
                                    stVar2.g(uw8Var.W);
                                    break;
                                }
                                break;
                            case 2:
                                st stVar3 = uw8Var.c;
                                if (stVar3 != null) {
                                    stVar3.g(uw8Var.N);
                                    break;
                                }
                                break;
                            default:
                                st stVar4 = uw8Var.c;
                                if (stVar4 != null) {
                                    stVar4.g(uw8Var.Z);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i == this.N) {
                showDialog(sk.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: sw8
                    public final /* synthetic */ uw8 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = r2;
                        uw8 uw8Var = this.b;
                        switch (b32) {
                            case 0:
                                st stVar = uw8Var.c;
                                if (stVar != null) {
                                    stVar.g(uw8Var.L);
                                    break;
                                }
                                break;
                            case 1:
                                st stVar2 = uw8Var.c;
                                if (stVar2 != null) {
                                    stVar2.g(uw8Var.W);
                                    break;
                                }
                                break;
                            case 2:
                                st stVar3 = uw8Var.c;
                                if (stVar3 != null) {
                                    stVar3.g(uw8Var.N);
                                    break;
                                }
                                break;
                            default:
                                st stVar4 = uw8Var.c;
                                if (stVar4 != null) {
                                    stVar4.g(uw8Var.Z);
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
                        showDialog(sk.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: sw8
                            public final /* synthetic */ uw8 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                uw8 uw8Var = this.b;
                                switch (b32) {
                                    case 0:
                                        st stVar = uw8Var.c;
                                        if (stVar != null) {
                                            stVar.g(uw8Var.L);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        st stVar2 = uw8Var.c;
                                        if (stVar2 != null) {
                                            stVar2.g(uw8Var.W);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        st stVar3 = uw8Var.c;
                                        if (stVar3 != null) {
                                            stVar3.g(uw8Var.N);
                                            break;
                                        }
                                        break;
                                    default:
                                        st stVar4 = uw8Var.c;
                                        if (stVar4 != null) {
                                            stVar4.g(uw8Var.Z);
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
                    rd7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 1).apply();
                    ((t39) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((t39) findViewWithTag).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.R) {
                    rd7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 2).apply();
                    ((t39) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((t39) findViewWithTag2).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.T) {
                    ase aseVar3 = (ase) view;
                    boolean z2 = aseVar3.e.h;
                    boolean z3 = !z2;
                    aseVar3.setChecked(z3);
                    SharedPreferences.Editor edit = rd7.w1(this.currentAccount).c4.edit();
                    if (!this.e0 || z2) {
                        edit.putBoolean("stories_" + str, z3);
                    } else {
                        edit.remove("stories_" + str);
                    }
                    edit.apply();
                    getNotificationsController().i0(this.f, this.h, true);
                    return;
                }
                return;
            }
            if (getParentActivity() != null) {
                SharedPreferences sharedPreferences2 = rd7.w1(this.currentAccount).c4;
                int j2 = tm6.j("smart_max_count_", str, sharedPreferences2, 2);
                int j3 = tm6.j("smart_delay_", str, sharedPreferences2, jq7.J2);
                r9 = j2 != 0 ? j2 : (byte) 2;
                Activity parentActivity2 = getParentActivity();
                rw8 rw8Var = new rw8(this, str);
                Pattern pattern2 = sk.a;
                if (parentActivity2 != null) {
                    int i5 = eve.d5;
                    if (aveVar != null) {
                        v0 = aveVar.f(i5);
                        v02 = aveVar.f(eve.b5);
                        aveVar.f(eve.sj);
                        aveVar.f(eve.wj);
                        aveVar.f(eve.y8);
                        aveVar.f(eve.A8);
                        aveVar.f(eve.c6);
                        v03 = aveVar.f(eve.Bi);
                        v04 = aveVar.f(eve.xi);
                        v05 = aveVar.f(eve.zi);
                    } else {
                        v0 = eve.v0(null, i5, false);
                        v02 = eve.v0(null, eve.b5, false);
                        eve.v0(null, eve.sj, false);
                        eve.v0(null, eve.wj, false);
                        eve.v0(null, eve.y8, false);
                        eve.v0(null, eve.A8, false);
                        eve.v0(null, eve.c6, false);
                        v03 = eve.v0(null, eve.Bi, false);
                        v04 = eve.v0(null, eve.xi, false);
                        v05 = eve.v0(null, eve.zi, false);
                    }
                    int i6 = v04;
                    int i7 = v05;
                    t25 t25Var = new t25(parentActivity2, aveVar);
                    ((ny0) t25Var.a).x0 = false;
                    fk fkVar = new fk(parentActivity2, aveVar);
                    fkVar.setMinValue(0);
                    fkVar.setMaxValue(10);
                    fkVar.setTextColor(v0);
                    fkVar.setValue(r9 - 1);
                    fkVar.setWrapSelectorWheel(false);
                    fkVar.setFormatter(new v83((byte) 29));
                    gk gkVar = new gk(parentActivity2, aveVar);
                    gkVar.setMinValue(0);
                    gkVar.setMaxValue(10);
                    gkVar.setTextColor(v0);
                    gkVar.setValue((j3 / 60) - 1);
                    gkVar.setWrapSelectorWheel(false);
                    gkVar.setFormatter(new wh((byte) (null == true ? 1 : 0)));
                    gt7 gt7Var = new gt7(parentActivity2, aveVar);
                    gt7Var.setMinValue(0);
                    gt7Var.setMaxValue(0);
                    gt7Var.setTextColor(v0);
                    gt7Var.setValue(0);
                    gt7Var.setWrapSelectorWheel(false);
                    gt7Var.setFormatter(new wh(b2));
                    nj njVar = new nj(parentActivity2, fkVar, gkVar, gt7Var, (byte) 5);
                    njVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(parentActivity2);
                    njVar.addView(frameLayout, f2i.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(parentActivity2);
                    textView2.setText(md6.M0(2131747653, null));
                    textView2.setTextColor(v0);
                    sr2.s(textView2, 1, 20.0f);
                    frameLayout.addView(textView2, f2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new s8((byte) 5));
                    LinearLayout linearLayout = new LinearLayout(parentActivity2);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    njVar.addView(linearLayout, f2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    ac acVar = new ac(parentActivity2, (byte) 9);
                    linearLayout.addView(fkVar, f2i.l(0.4f, 0, jq7.s4));
                    linearLayout.addView(gt7Var, f2i.p(0, -2, 0.2f, 16));
                    linearLayout.addView(gkVar, f2i.l(0.4f, 0, jq7.s4));
                    acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(v03);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(pm.o());
                    int M = pm.M(8.0f);
                    acVar.setBackgroundDrawable(eve.h0(M, M, M, M, i6, i7, i7));
                    acVar.setText(md6.M0(2131753820, null));
                    njVar.addView(acVar, f2i.t(-1, 48, 83, 16, 15, 16, 16));
                    wh whVar = new wh((byte) 19);
                    fkVar.setOnValueChangedListener(whVar);
                    gkVar.setOnValueChangedListener(whVar);
                    acVar.setOnClickListener(new xh((Object) fkVar, (Object) gkVar, (Object) rw8Var, (Object) t25Var, (byte) 0));
                    ny0 ny0Var = (ny0) t25Var.a;
                    ny0Var.Q = njVar;
                    ny0Var.show();
                    ny0Var.p0(v02);
                    ny0Var.E(v02);
                }
            }
        }
    }
}
